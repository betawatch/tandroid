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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ti2 implements j83, x65, ge2, zx9, taf, xb4, yb4, ct6, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public ti2(byte b) {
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

    public final int A(int i) {
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + ti2Var.A(i - 64);
    }

    @Override // x65
    public final long B() {
        return this.b;
    }

    @Override // j83
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // j83
    public final cb9 D(long j) {
        return new cb9(((mj2) this.c).c[(int) j], r6.b[r7], null);
    }

    public final void E() {
        if (((ti2) this.c) == null) {
            this.c = new ti2((byte) 0);
        }
    }

    public final void F(dr7 dr7Var) {
        this.b++;
        Thread thread = new Thread(dr7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(dr7Var);
        thread.start();
    }

    @Override // j83
    public final boolean F0() {
        return true;
    }

    public final boolean G(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        E();
        return ((ti2) this.c).G(i - 64);
    }

    public final void H(int i, boolean z) {
        if (i >= 64) {
            E();
            ((ti2) this.c).H(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            K(i);
        } else {
            a(i);
        }
        if (z2 || ((ti2) this.c) != null) {
            E();
            ((ti2) this.c).H(0, z2);
        }
    }

    public final boolean I(int i) {
        if (i >= 64) {
            E();
            return ((ti2) this.c).I(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var != null) {
            if (ti2Var.G(0)) {
                K(63);
            }
            ((ti2) this.c).I(0);
        }
        return z;
    }

    @Override // taf
    public final void I0() {
        ((jua) this.c).e.execute(new i7a(this, (byte) 27));
    }

    public final void J() {
        this.b = 0L;
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var != null) {
            ti2Var.J();
        }
    }

    public final void K(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            E();
            ((ti2) this.c).K(i - 64);
        }
    }

    public final void L(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                String str = t7f.a;
                if (sparseLongArray.size() == 0) {
                    ua5.n();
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

    @Override // j83
    public final long L0() {
        return 0L;
    }

    @Override // j83
    public final long M0(long j) {
        return ((mj2) this.c).a;
    }

    @Override // x65
    public final void W(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override // yb4
    public final axe X0(int i, int i2) {
        return ((yb4) this.c).X0(i, i2);
    }

    @Override // yb4
    public final void Z0(f7a f7aVar) {
        ((yb4) this.c).Z0(new k8b(this, f7aVar, f7aVar));
    }

    public final void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var != null) {
            ti2Var.a(i - 64);
        }
    }

    @Override // j83
    public final long b(long j) {
        return ((mj2) this.c).e[(int) j] - this.b;
    }

    @Override // taf
    public final void d(laf lafVar) {
        ((jua) this.c).e.execute(new mda((Object) this, (Object) lafVar, (byte) 21));
    }

    @Override // xb4
    public final void e(int i, int i2, byte[] bArr) {
        ((sd3) this.c).i(bArr, i, i2, false);
    }

    @Override // taf
    public final void f(int i, int i2) {
        ((jua) this.c).e.execute(new mu((Object) this, i, i2, (byte) 14));
    }

    @Override // xb4
    public final boolean g(byte[] bArr, int i, int i2, boolean z) {
        return ((sd3) this.c).g(bArr, 0, i2, z);
    }

    @Override // xb4
    public final long getLength() {
        return ((sd3) this.c).c - this.b;
    }

    @Override // xb4
    public final long getPosition() {
        return ((sd3) this.c).d - this.b;
    }

    @Override // taf
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((jua) this.c).k = true;
        }
        this.b = j;
        ((jua) this.c).e.execute(new zq2((Object) this, j, z, (byte) 3));
    }

    @Override // j83
    public final long h1(long j, long j2) {
        return ((mj2) this.c).a;
    }

    @Override // xb4
    public final boolean i(byte[] bArr, int i, int i2, boolean z) {
        return ((sd3) this.c).i(bArr, i, i2, z);
    }

    @Override // ct6
    public final zn8 j() {
        return zn8.d;
    }

    @Override // taf
    public final void k(float f) {
        ((jua) this.c).e.execute(new su(this, f, (byte) 7));
    }

    @Override // xb4
    public final long l() {
        return ((sd3) this.c).l() - this.b;
    }

    @Override // xb4
    public final void m(int i) {
        ((sd3) this.c).a(i, false);
    }

    @Override // ge2
    public final void n() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ave aveVar = new ave(bundle);
        aveVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        aveVar.e = profileActivity.w5;
        profileActivity.presentFragment(aveVar);
    }

    @Override // yb4
    public final void n0() {
        ((yb4) this.c).n0();
    }

    @Override // ct6
    public final long o() {
        return this.b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 12:
                int statusCode = exc instanceof np ? ((np) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((ai9) ((y7g) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((dcg) it.next()).b(j, statusCode, null);
                }
                break;
            case 13:
                ((b0i) this.c).b.set(this.b);
                break;
            case 14:
                ((b0i) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((uyh) this.c).b).set(this.b);
                break;
        }
    }

    @Override // ge2
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            u41.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // j83
    public final long p0(long j, long j2) {
        mj2 mj2Var = (mj2) this.c;
        return t7f.f(mj2Var.e, j + this.b, true);
    }

    @Override // j83
    public final long q(long j, long j2) {
        return ((mj2) this.c).d[(int) j];
    }

    @Override // ge2
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = ss6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new r39(k, profileActivity.D0));
        }
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        return ((sd3) this.c).read(bArr, i, i2);
    }

    @Override // xb4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((sd3) this.c).g(bArr, i, i2, false);
    }

    @Override // ct6
    public final boolean s() {
        return false;
    }

    @Override // xb4
    public final void t() {
        ((sd3) this.c).f = 0;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((ti2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((ti2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // zx9
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((iw9) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // xb4
    public final void v(int i) {
        ((sd3) this.c).h(i, false);
    }

    @Override // ge2
    public final void w() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = gj7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(xx7.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + xx7.p(j, profileActivity.j1, false), z2).apply();
        if (u41.a(profileActivity)) {
            u41.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override // j83
    public final long x(long j, long j2) {
        return 0L;
    }

    @Override // zx9
    public final void y(MediaFormat mediaFormat) {
        ((iw9) this.c).o(mediaFormat, true);
    }

    @Override // ge2
    public final void z(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                p();
            }
            if (u41.a(profileActivity)) {
                u41.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (u41.a(profileActivity)) {
            u41.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // ge2
    public final void dismiss() {
    }

    @Override // taf
    public final void o0() {
    }

    @Override // ct6
    public final void c(zn8 zn8Var) {
    }

    public /* synthetic */ ti2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public ti2(sd3 sd3Var, long j) {
        this.a = (byte) 9;
        this.c = sd3Var;
        evh.f(sd3Var.d >= j);
        this.b = j;
    }

    public ti2(jua juaVar) {
        this.a = (byte) 8;
        this.c = juaVar;
    }

    public /* synthetic */ ti2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
