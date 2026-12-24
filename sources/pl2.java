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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pl2 implements ob3, fb5, xg2, p7a, d1d, uf4, vf4, i07, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public pl2(byte b) {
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

    @Override // p7a
    public final void A(MediaFormat mediaFormat) {
        ((z5a) this.c).o(mediaFormat, true);
    }

    @Override // vf4
    public final void A1(iha ihaVar) {
        ((vf4) this.c).A1(new vjb(this, ihaVar, ihaVar));
    }

    public final void B(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        pl2 pl2Var = (pl2) this.c;
        if (pl2Var != null) {
            pl2Var.B(i - 64);
        }
    }

    @Override // ob3
    public final long B0(long j, long j2) {
        im2 im2Var = (im2) this.c;
        return ayc.f(im2Var.e, j + this.b, true);
    }

    public final int C(int i) {
        pl2 pl2Var = (pl2) this.c;
        if (pl2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + pl2Var.C(i - 64);
    }

    public final void D() {
        if (((pl2) this.c) == null) {
            this.c = new pl2((byte) 0);
        }
    }

    public final void E(ly7 ly7Var) {
        this.b++;
        Thread thread = new Thread(ly7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(ly7Var);
        thread.start();
    }

    public final boolean F(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        D();
        return ((pl2) this.c).F(i - 64);
    }

    public final void G(int i, boolean z) {
        if (i >= 64) {
            D();
            ((pl2) this.c).G(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            J(i);
        } else {
            B(i);
        }
        if (z2 || ((pl2) this.c) != null) {
            D();
            ((pl2) this.c).G(0, z2);
        }
    }

    public final boolean H(int i) {
        if (i >= 64) {
            D();
            return ((pl2) this.c).H(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        pl2 pl2Var = (pl2) this.c;
        if (pl2Var != null) {
            if (pl2Var.F(0)) {
                J(63);
            }
            ((pl2) this.c).H(0);
        }
        return z;
    }

    public final void I() {
        this.b = 0L;
        pl2 pl2Var = (pl2) this.c;
        if (pl2Var != null) {
            pl2Var.I();
        }
    }

    public final void J(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            D();
            ((pl2) this.c).J(i - 64);
        }
    }

    @Override // ob3
    public final long K(long j, long j2) {
        return -9223372036854775807L;
    }

    public final void L(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                String str = ayc.a;
                if (sparseLongArray.size() == 0) {
                    ff5.o();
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

    @Override // ob3
    public final ik9 M(long j) {
        return new ik9(((im2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // ob3
    public final long O1() {
        return 0L;
    }

    @Override // ob3
    public final long W1(long j) {
        return ((im2) this.c).a;
    }

    @Override // ob3
    public final long Y1(long j, long j2) {
        return ((im2) this.c).a;
    }

    @Override // xg2
    public final void a() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        wkc wkcVar = new wkc(bundle);
        wkcVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        wkcVar.e = profileActivity.w5;
        profileActivity.presentFragment(wkcVar);
    }

    @Override // vf4
    public final void a0() {
        ((vf4) this.c).a0();
    }

    @Override // d1d
    public final void c(v0d v0dVar) {
        ((r5b) this.c).e.execute(new aha((Object) this, (Object) v0dVar, (byte) 26));
    }

    @Override // ob3
    public final long d(long j) {
        return ((im2) this.c).e[(int) j] - this.b;
    }

    @Override // uf4
    public final void e(int i, int i2, byte[] bArr) {
        ((xg3) this.c).h(bArr, i, i2, false);
    }

    @Override // uf4
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((xg3) this.c).f(bArr, 0, i2, z);
    }

    @Override // d1d
    public final void f0() {
        ((r5b) this.c).e.execute(new fka(this, (byte) 24));
    }

    @Override // d1d
    public final void g(int i, int i2) {
        ((r5b) this.c).e.execute(new cv((Object) this, i, i2, (byte) 15));
    }

    @Override // uf4
    public final long getLength() {
        return ((xg3) this.c).c - this.b;
    }

    @Override // uf4
    public final long getPosition() {
        return ((xg3) this.c).d - this.b;
    }

    @Override // uf4
    public final boolean h(byte[] bArr, int i, int i2, boolean z) {
        return ((xg3) this.c).h(bArr, i, i2, z);
    }

    @Override // d1d
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((r5b) this.c).k = true;
        }
        this.b = j;
        ((r5b) this.c).e.execute(new wt2((Object) this, j, z, (byte) 3));
    }

    @Override // i07
    public final ow8 j() {
        return ow8.d;
    }

    @Override // d1d
    public final void k(float f) {
        ((r5b) this.c).e.execute(new iv(this, f, (byte) 7));
    }

    @Override // ob3
    public final long l(long j, long j2) {
        return ((im2) this.c).d[(int) j];
    }

    @Override // uf4
    public final long m() {
        return ((xg3) this.c).m() - this.b;
    }

    @Override // uf4
    public final void n(int i) {
        ((xg3) this.c).a(i, false);
    }

    @Override // vf4
    public final vmc n1(int i, int i2) {
        return ((vf4) this.c).n1(i, i2);
    }

    @Override // fb5
    public final long o() {
        return this.b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 12:
                int statusCode = exc instanceof cq ? ((cq) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((lr9) ((g5e) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((o2e) it.next()).b(j, statusCode, null);
                }
                break;
            case 13:
                ((nqf) this.c).b.set(this.b);
                break;
            case 14:
                ((nqf) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((s8b) this.c).c).set(this.b);
                break;
        }
    }

    @Override // i07
    public final long p() {
        return this.b;
    }

    @Override // xg2
    public final void q() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().s2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            d61.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // xg2
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle i = yz6.i(j, "dialog_id");
            i.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new rc9(i, profileActivity.D0));
        }
    }

    @Override // ec3
    public final int read(byte[] bArr, int i, int i2) {
        return ((xg3) this.c).read(bArr, i, i2);
    }

    @Override // uf4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((xg3) this.c).f(bArr, i, i2, false);
    }

    @Override // i07
    public final boolean s() {
        return false;
    }

    @Override // uf4
    public final void t() {
        ((xg3) this.c).f = 0;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((pl2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((pl2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // ob3
    public final long u(long j, long j2) {
        return 0L;
    }

    @Override // uf4
    public final void v(int i) {
        ((xg3) this.c).i(i, false);
    }

    @Override // xg2
    public final void w() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = pq7.v1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(h58.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + h58.p(j, profileActivity.j1, false), z2).apply();
        if (d61.a(profileActivity)) {
            d61.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override // ob3
    public final boolean w1() {
        return true;
    }

    @Override // xg2
    public final void x(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().s2(this.b, profileActivity.j1, null)) {
                q();
            }
            if (d61.a(profileActivity)) {
                d61.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (d61.a(profileActivity)) {
            d61.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // p7a
    public final void y(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((z5a) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // fb5
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override // d1d
    public final void W() {
    }

    @Override // xg2
    public final void dismiss() {
    }

    @Override // i07
    public final void b(ow8 ow8Var) {
    }

    public /* synthetic */ pl2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public pl2(xg3 xg3Var, long j) {
        this.a = (byte) 9;
        this.c = xg3Var;
        alf.f(xg3Var.d >= j);
        this.b = j;
    }

    public pl2(r5b r5bVar) {
        this.a = (byte) 8;
        this.c = r5bVar;
    }

    public /* synthetic */ pl2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
