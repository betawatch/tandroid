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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mk2 implements ka3, w95, tf2, b6a, syc, qe4, re4, xy6, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public mk2(byte b) {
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

    @Override // w95
    public final void A(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override // tf2
    public final void B(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.j1, null)) {
                q();
            }
            if (d51.a(profileActivity)) {
                d51.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.v7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (d51.a(profileActivity)) {
            d51.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.h4();
        profileActivity.t4(true);
    }

    @Override // ka3
    public final long C(long j, long j2) {
        return 0L;
    }

    public final void D() {
        if (((mk2) this.c) == null) {
            this.c = new mk2((byte) 0);
        }
    }

    public final void E(ax7 ax7Var) {
        this.b++;
        Thread thread = new Thread(ax7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(ax7Var);
        thread.start();
    }

    @Override // re4
    public final void E0() {
        ((re4) this.c).E0();
    }

    public final boolean F(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        D();
        return ((mk2) this.c).F(i - 64);
    }

    public final void G(int i, boolean z) {
        if (i >= 64) {
            D();
            ((mk2) this.c).G(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            J(i);
        } else {
            x(i);
        }
        if (z2 || ((mk2) this.c) != null) {
            D();
            ((mk2) this.c).G(0, z2);
        }
    }

    @Override // ka3
    public final boolean G0() {
        return true;
    }

    public final boolean H(int i) {
        if (i >= 64) {
            D();
            return ((mk2) this.c).H(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        mk2 mk2Var = (mk2) this.c;
        if (mk2Var != null) {
            if (mk2Var.F(0)) {
                J(63);
            }
            ((mk2) this.c).H(0);
        }
        return z;
    }

    public final void I() {
        this.b = 0L;
        mk2 mk2Var = (mk2) this.c;
        if (mk2Var != null) {
            mk2Var.I();
        }
    }

    @Override // re4
    public final rkc I1(int i, int i2) {
        return ((re4) this.c).I1(i, i2);
    }

    public final void J(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            D();
            ((mk2) this.c).J(i - 64);
        }
    }

    public final void K(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                String str = ovc.a;
                if (sparseLongArray.size() == 0) {
                    wd5.o();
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

    @Override // ka3
    public final long M(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // ka3
    public final oi9 O(long j) {
        return new oi9(((fl2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // ka3
    public final long O0() {
        return 0L;
    }

    @Override // re4
    public final void S1(sfa sfaVar) {
        ((re4) this.c).S1(new xhb(this, sfaVar, sfaVar));
    }

    @Override // tf2
    public final void a() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        sic sicVar = new sic(bundle);
        sicVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        sicVar.e = profileActivity.q5;
        profileActivity.presentFragment(sicVar);
    }

    @Override // syc
    public final void c(kyc kycVar) {
        ((v3b) this.c).e.execute(new gka((Object) this, (Object) kycVar, (byte) 18));
    }

    @Override // ka3
    public final long d(long j) {
        return ((fl2) this.c).e[(int) j] - this.b;
    }

    @Override // qe4
    public final void e(int i, int i2, byte[] bArr) {
        ((tf3) this.c).l(bArr, i, i2, false);
    }

    @Override // qe4
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((tf3) this.c).f(bArr, 0, i2, z);
    }

    @Override // syc
    public final void g(int i, int i2) {
        ((v3b) this.c).e.execute(new cu((Object) this, i, i2, (byte) 15));
    }

    @Override // syc
    public final void g0() {
        ((v3b) this.c).e.execute(new cla(this, (byte) 21));
    }

    @Override // qe4
    public final long getLength() {
        return ((tf3) this.c).c - this.b;
    }

    @Override // qe4
    public final long getPosition() {
        return ((tf3) this.c).d - this.b;
    }

    @Override // w95
    public final long h() {
        return this.b;
    }

    @Override // syc
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((v3b) this.c).k = true;
        }
        this.b = j;
        ((v3b) this.c).e.execute(new ts2((Object) this, j, z, (byte) 3));
    }

    @Override // xy6
    public final bv8 j() {
        return bv8.d;
    }

    @Override // syc
    public final void k(float f) {
        ((v3b) this.c).e.execute(new iu(this, f, (byte) 7));
    }

    @Override // qe4
    public final boolean l(byte[] bArr, int i, int i2, boolean z) {
        return ((tf3) this.c).l(bArr, i, i2, z);
    }

    @Override // qe4
    public final long m() {
        return ((tf3) this.c).m() - this.b;
    }

    @Override // qe4
    public final void n(int i) {
        ((tf3) this.c).a(i, false);
    }

    @Override // ka3
    public final long n0(long j, long j2) {
        fl2 fl2Var = (fl2) this.c;
        return ovc.f(fl2Var.e, j + this.b, true);
    }

    @Override // ka3
    public final long n1(long j) {
        return ((fl2) this.c).a;
    }

    @Override // ka3
    public final long o(long j, long j2) {
        return ((fl2) this.c).d[(int) j];
    }

    @Override // ka3
    public final long o1(long j, long j2) {
        return ((fl2) this.c).a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 12:
                int statusCode = exc instanceof cp ? ((cp) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((tp9) ((r2e) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((a0e) it.next()).b(j, statusCode, null);
                }
                break;
            case 13:
                ((aof) this.c).b.set(this.b);
                break;
            case 14:
                ((aof) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((jzf) this.c).b).set(this.b);
                break;
        }
    }

    @Override // xy6
    public final long p() {
        return this.b;
    }

    @Override // tf2
    public final void q() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            d51.A(profileActivity, z, null).j();
        }
        profileActivity.h4();
        profileActivity.t4(true);
    }

    @Override // xy6
    public final boolean r() {
        return false;
    }

    @Override // ab3
    public final int read(byte[] bArr, int i, int i2) {
        return ((tf3) this.c).read(bArr, i, i2);
    }

    @Override // qe4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((tf3) this.c).f(bArr, i, i2, false);
    }

    @Override // tf2
    public final void s() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle i = ny6.i(j, "dialog_id");
            i.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new za9(i, profileActivity.D0));
        }
    }

    @Override // qe4
    public final void t() {
        ((tf3) this.c).f = 0;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((mk2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((mk2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // b6a
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((k4a) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // qe4
    public final void v(int i) {
        ((tf3) this.c).h(i, false);
    }

    @Override // tf2
    public final void w() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = ep7.s1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(t38.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + t38.p(j, profileActivity.j1, false), z2).apply();
        if (d51.a(profileActivity)) {
            d51.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    public final void x(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        mk2 mk2Var = (mk2) this.c;
        if (mk2Var != null) {
            mk2Var.x(i - 64);
        }
    }

    @Override // b6a
    public final void y(MediaFormat mediaFormat) {
        ((k4a) this.c).n(mediaFormat, true);
    }

    public final int z(int i) {
        mk2 mk2Var = (mk2) this.c;
        if (mk2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + mk2Var.z(i - 64);
    }

    @Override // syc
    public final void Z() {
    }

    @Override // tf2
    public final void dismiss() {
    }

    @Override // xy6
    public final void b(bv8 bv8Var) {
    }

    public /* synthetic */ mk2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public mk2(tf3 tf3Var, long j) {
        this.a = (byte) 9;
        this.c = tf3Var;
        nif.f(tf3Var.d >= j);
        this.b = j;
    }

    public mk2(v3b v3bVar) {
        this.a = (byte) 8;
        this.c = v3bVar;
    }

    public /* synthetic */ mk2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
