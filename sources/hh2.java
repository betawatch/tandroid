// default package

import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.util.SparseLongArray;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class hh2 implements v63, e45, xc2, ut9, smf, x94, y94, mq6, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public hh2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                break;
            case 3:
                this.c = new Matrix();
                break;
            case 5:
                this.c = DesugarCollections.synchronizedList(new ArrayList());
                break;
            case 11:
                this.c = new SparseLongArray();
                break;
            default:
                this.b = 0L;
                break;
        }
    }

    @Override // xc2
    public final void A() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().J(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            j41.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    public final int B(int i) {
        hh2 hh2Var = (hh2) this.c;
        if (hh2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + hh2Var.B(i - 64);
    }

    public final void C() {
        if (((hh2) this.c) == null) {
            this.c = new hh2((byte) 0);
        }
    }

    public final void D(do7 do7Var) {
        this.b++;
        Thread thread = new Thread(do7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(do7Var);
        thread.start();
    }

    @Override // y94
    public final m8f D1(int i, int i2) {
        return ((y94) this.c).D1(i, i2);
    }

    public final boolean E(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        C();
        return ((hh2) this.c).E(i - 64);
    }

    @Override // v63
    public final boolean F() {
        return true;
    }

    public final void G(int i, boolean z) {
        if (i >= 64) {
            C();
            ((hh2) this.c).G(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            K(i);
        } else {
            x(i);
        }
        if (z2 || ((hh2) this.c) != null) {
            C();
            ((hh2) this.c).G(0, z2);
        }
    }

    public final boolean H(int i) {
        if (i >= 64) {
            C();
            return ((hh2) this.c).H(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        hh2 hh2Var = (hh2) this.c;
        if (hh2Var != null) {
            if (hh2Var.E(0)) {
                K(63);
            }
            ((hh2) this.c).H(0);
        }
        return z;
    }

    @Override // xc2
    public final void I() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle i = dd8.i(j, "dialog_id");
            i.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new d09(i, profileActivity.D0));
        }
    }

    public final void J() {
        this.b = 0L;
        hh2 hh2Var = (hh2) this.c;
        if (hh2Var != null) {
            hh2Var.J();
        }
    }

    public final void K(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            C();
            ((hh2) this.c).K(i - 64);
        }
    }

    @Override // e45
    public final void L(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    public final void M(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                String str = pjf.a;
                if (sparseLongArray.size() == 0) {
                    c85.o();
                    return;
                }
                long j3 = Long.MAX_VALUE;
                for (int i2 = 0; i2 < sparseLongArray.size(); i2++) {
                    j3 = Math.min(j3, sparseLongArray.valueAt(i2));
                }
                this.b = j3;
            }
        }
    }

    @Override // xc2
    public final void O() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = gg7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(vu7.r(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + vu7.r(j, profileActivity.j1, false), z2).apply();
        if (j41.a(profileActivity)) {
            j41.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override // y94
    public final void O0() {
        ((y94) this.c).O0();
    }

    @Override // xc2
    public final void Q(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                A();
            }
            if (j41.a(profileActivity)) {
                j41.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().K(this.b, i, profileActivity.j1);
        if (j41.a(profileActivity)) {
            j41.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // y94
    public final void S1(a3a a3aVar) {
        ((y94) this.c).S1(new f3b(this, a3aVar, a3aVar));
    }

    @Override // v63
    public final long a(long j) {
        return ((bi2) this.c).e[(int) j] - this.b;
    }

    @Override // x94
    public final void c(int i, int i2, byte[] bArr) {
        ((ec3) this.c).f(bArr, i, i2, false);
    }

    @Override // smf
    public final void d(kmf kmfVar) {
        ((mpa) this.c).e.execute(new s2a((Object) this, (Object) kmfVar, (byte) 26));
    }

    @Override // x94
    public final boolean e(byte[] bArr, int i, int i2, boolean z) {
        return ((ec3) this.c).e(bArr, 0, i2, z);
    }

    @Override // x94
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((ec3) this.c).f(bArr, i, i2, z);
    }

    @Override // smf
    public final void g(int i, int i2) {
        ((mpa) this.c).e.execute(new nu((Object) this, i, i2, (byte) 14));
    }

    @Override // v63
    public final long g0() {
        return 0L;
    }

    @Override // x94
    public final long getLength() {
        return ((ec3) this.c).c - this.b;
    }

    @Override // x94
    public final long getPosition() {
        return ((ec3) this.c).d - this.b;
    }

    @Override // smf
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((mpa) this.c).k = true;
        }
        this.b = j;
        ((mpa) this.c).e.execute(new lp2((Object) this, j, z, (byte) 3));
    }

    @Override // x94
    public final long i() {
        return ((ec3) this.c).i() - this.b;
    }

    @Override // mq6
    public final xk8 j() {
        return xk8.d;
    }

    @Override // smf
    public final void k(float f) {
        ((mpa) this.c).e.execute(new tu(this, f, (byte) 7));
    }

    @Override // x94
    public final void l(int i) {
        ((ec3) this.c).a(i, false);
    }

    @Override // v63
    public final long m(long j, long j2) {
        return ((bi2) this.c).d[(int) j];
    }

    @Override // v63
    public final long n(long j, long j2) {
        return 0L;
    }

    @Override // v63
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 12:
                int statusCode = exc instanceof pp ? ((pp) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((ie9) ((qqf) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((mng) it.next()).b(j, statusCode, null);
                }
                break;
            case 13:
                ((ibi) this.c).b.set(this.b);
                break;
            case 14:
                ((ibi) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((mqg) this.c).b).set(this.b);
                break;
        }
    }

    @Override // xc2
    public final void p() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        o6f o6fVar = new o6f(bundle);
        o6fVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        o6fVar.e = profileActivity.w5;
        profileActivity.presentFragment(o6fVar);
    }

    @Override // mq6
    public final long q() {
        return this.b;
    }

    @Override // v63
    public final long q0(long j) {
        return ((bi2) this.c).a;
    }

    @Override // v63
    public final n79 r(long j) {
        return new n79(((bi2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // v63
    public final long r0(long j, long j2) {
        return ((bi2) this.c).a;
    }

    @Override // l73
    public final int read(byte[] bArr, int i, int i2) {
        return ((ec3) this.c).read(bArr, i, i2);
    }

    @Override // x94
    public final void readFully(byte[] bArr, int i, int i2) {
        ((ec3) this.c).e(bArr, i, i2, false);
    }

    @Override // mq6
    public final boolean s() {
        return false;
    }

    @Override // x94
    public final void t() {
        ((ec3) this.c).f = 0;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((hh2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((hh2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // ut9
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((ds9) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // x94
    public final void v(int i) {
        ((ec3) this.c).j(i, false);
    }

    @Override // smf
    public final void v1() {
        ((mpa) this.c).e.execute(new d5a(this, (byte) 26));
    }

    @Override // ut9
    public final void w(MediaFormat mediaFormat) {
        ((ds9) this.c).o(mediaFormat, true);
    }

    public final void x(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        hh2 hh2Var = (hh2) this.c;
        if (hh2Var != null) {
            hh2Var.x(i - 64);
        }
    }

    @Override // v63
    public final long y(long j, long j2) {
        bi2 bi2Var = (bi2) this.c;
        return pjf.f(bi2Var.e, j + this.b, true);
    }

    @Override // e45
    public final long z() {
        return this.b;
    }

    @Override // xc2
    public final void dismiss() {
    }

    @Override // smf
    public final void p0() {
    }

    @Override // mq6
    public final void b(xk8 xk8Var) {
    }

    public /* synthetic */ hh2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public hh2(ec3 ec3Var, long j) {
        this.a = (byte) 9;
        this.c = ec3Var;
        a7i.f(ec3Var.d >= j);
        this.b = j;
    }

    public hh2(mpa mpaVar) {
        this.a = (byte) 8;
        this.c = mpaVar;
    }

    public /* synthetic */ hh2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
