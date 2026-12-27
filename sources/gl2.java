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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gl2 implements gb3, za5, og2, i7a, ike, nf4, of4, a07, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public gl2(byte b) {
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

    public final void A() {
        if (((gl2) this.c) == null) {
            this.c = new gl2((byte) 0);
        }
    }

    @Override // i7a
    public final void B(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((q5a) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // gb3
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // gb3
    public final long C0(long j, long j2) {
        zl2 zl2Var = (zl2) this.c;
        return ghe.f(zl2Var.e, j + this.b, true);
    }

    @Override // i7a
    public final void D(MediaFormat mediaFormat) {
        ((q5a) this.c).o(mediaFormat, true);
    }

    public final void E(hy7 hy7Var) {
        this.b++;
        Thread thread = new Thread(hy7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(hy7Var);
        thread.start();
    }

    @Override // of4
    public final z5e E0(int i, int i2) {
        return ((of4) this.c).E0(i, i2);
    }

    public final boolean F(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        A();
        return ((gl2) this.c).F(i - 64);
    }

    @Override // of4
    public final void F0(aha ahaVar) {
        ((of4) this.c).F0(new ojb(this, ahaVar, ahaVar));
    }

    public final void G(int i, boolean z) {
        if (i >= 64) {
            A();
            ((gl2) this.c).G(i - 64, z);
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
        if (z2 || ((gl2) this.c) != null) {
            A();
            ((gl2) this.c).G(0, z2);
        }
    }

    public final boolean H(int i) {
        if (i >= 64) {
            A();
            return ((gl2) this.c).H(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        gl2 gl2Var = (gl2) this.c;
        if (gl2Var != null) {
            if (gl2Var.F(0)) {
                K(63);
            }
            ((gl2) this.c).H(0);
        }
        return z;
    }

    @Override // za5
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    public final void J() {
        this.b = 0L;
        gl2 gl2Var = (gl2) this.c;
        if (gl2Var != null) {
            gl2Var.J();
        }
    }

    public final void K(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            A();
            ((gl2) this.c).K(i - 64);
        }
    }

    public final void L(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                String str = ghe.a;
                if (sparseLongArray.size() == 0) {
                    ye5.p();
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

    @Override // gb3
    public final dk9 N(long j) {
        return new dk9(((zl2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // gb3
    public final long R1() {
        return 0L;
    }

    @Override // of4
    public final void S() {
        ((of4) this.c).S();
    }

    @Override // gb3
    public final long Z1(long j) {
        return ((zl2) this.c).a;
    }

    @Override // nf4
    public final void b(int i, int i2, byte[] bArr) {
        ((pg3) this.c).e(bArr, i, i2, false);
    }

    @Override // gb3
    public final long b2(long j, long j2) {
        return ((zl2) this.c).a;
    }

    @Override // ike
    public final void c(ake akeVar) {
        ((k5b) this.c).e.execute(new tja((Object) this, (Object) akeVar, (byte) 24));
    }

    @Override // nf4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((pg3) this.c).d(bArr, 0, i2, z);
    }

    @Override // nf4
    public final boolean e(byte[] bArr, int i, int i2, boolean z) {
        return ((pg3) this.c).e(bArr, i, i2, z);
    }

    @Override // gb3
    public final long f(long j) {
        return ((zl2) this.c).e[(int) j] - this.b;
    }

    @Override // za5
    public final long g() {
        return this.b;
    }

    @Override // nf4
    public final long getLength() {
        return ((pg3) this.c).c - this.b;
    }

    @Override // nf4
    public final long getPosition() {
        return ((pg3) this.c).d - this.b;
    }

    @Override // nf4
    public final long h() {
        return ((pg3) this.c).h() - this.b;
    }

    @Override // ike
    public final void i(int i, int i2) {
        ((k5b) this.c).e.execute(new av((Object) this, i, i2, (byte) 14));
    }

    @Override // ike
    public final void j(long j, boolean z) {
        if (j == 0) {
            ((k5b) this.c).k = true;
        }
        this.b = j;
        ((k5b) this.c).e.execute(new ot2((Object) this, j, z, (byte) 3));
    }

    @Override // a07
    public final jw8 k() {
        return jw8.d;
    }

    @Override // ike
    public final void l(float f) {
        ((k5b) this.c).e.execute(new gv(this, f, (byte) 7));
    }

    @Override // nf4
    public final void m(int i) {
        ((pg3) this.c).a(i, false);
    }

    @Override // og2
    public final void n() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        a4e a4eVar = new a4e(bundle);
        a4eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        a4eVar.e = profileActivity.w5;
        profileActivity.presentFragment(a4eVar);
    }

    @Override // a07
    public final long o() {
        return this.b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 12:
                int statusCode = exc instanceof aq ? ((aq) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((fr9) ((nof) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((vlf) it.next()).b(j, statusCode, null);
                }
                break;
            case 13:
                ((t9h) this.c).b.set(this.b);
                break;
            case 14:
                ((t9h) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((l8b) this.c).c).set(this.b);
                break;
        }
    }

    @Override // og2
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            x51.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // a07
    public final boolean q() {
        return false;
    }

    @Override // ike
    public final void q0() {
        ((k5b) this.c).e.execute(new yja(this, (byte) 24));
    }

    @Override // og2
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle j2 = qz6.j(j, "dialog_id");
            j2.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new nc9(j2, profileActivity.D0));
        }
    }

    @Override // wb3
    public final int read(byte[] bArr, int i, int i2) {
        return ((pg3) this.c).read(bArr, i, i2);
    }

    @Override // nf4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((pg3) this.c).d(bArr, i, i2, false);
    }

    @Override // nf4
    public final void s() {
        ((pg3) this.c).f = 0;
    }

    @Override // gb3
    public final long t(long j, long j2) {
        return ((zl2) this.c).d[(int) j];
    }

    @Override // gb3
    public final boolean t1() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((gl2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((gl2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // nf4
    public final void u(int i) {
        ((pg3) this.c).j(i, false);
    }

    @Override // og2
    public final void v() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = kq7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(c58.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + c58.p(j, profileActivity.j1, false), z2).apply();
        if (x51.a(profileActivity)) {
            x51.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override // og2
    public final void w(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                p();
            }
            if (x51.a(profileActivity)) {
                x51.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (x51.a(profileActivity)) {
            x51.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    public final void x(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        gl2 gl2Var = (gl2) this.c;
        if (gl2Var != null) {
            gl2Var.x(i - 64);
        }
    }

    @Override // gb3
    public final long y(long j, long j2) {
        return 0L;
    }

    public final int z(int i) {
        gl2 gl2Var = (gl2) this.c;
        if (gl2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + gl2Var.z(i - 64);
    }

    @Override // og2
    public final void dismiss() {
    }

    @Override // ike
    public final void i0() {
    }

    @Override // a07
    public final void a(jw8 jw8Var) {
    }

    public /* synthetic */ gl2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public gl2(pg3 pg3Var, long j) {
        this.a = (byte) 9;
        this.c = pg3Var;
        i4h.f(pg3Var.d >= j);
        this.b = j;
    }

    public gl2(k5b k5bVar) {
        this.a = (byte) 8;
        this.c = k5bVar;
    }

    public /* synthetic */ gl2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
