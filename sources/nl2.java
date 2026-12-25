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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nl2 implements mb3, db5, vg2, p6a, rzc, sf4, tf4, tz6, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public nl2(byte b) {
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

    @Override // p6a
    public final void A(MediaFormat mediaFormat) {
        ((y4a) this.c).o(mediaFormat, true);
    }

    @Override // mb3
    public final long A0(long j, long j2) {
        gm2 gm2Var = (gm2) this.c;
        return swc.f(gm2Var.e, j + this.b, true);
    }

    public final void B(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        nl2 nl2Var = (nl2) this.c;
        if (nl2Var != null) {
            nl2Var.B(i - 64);
        }
    }

    public final int C(int i) {
        nl2 nl2Var = (nl2) this.c;
        if (nl2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + nl2Var.C(i - 64);
    }

    public final void D() {
        if (((nl2) this.c) == null) {
            this.c = new nl2((byte) 0);
        }
    }

    public final void E(xx7 xx7Var) {
        this.b++;
        Thread thread = new Thread(xx7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(xx7Var);
        thread.start();
    }

    public final boolean F(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        D();
        return ((nl2) this.c).F(i - 64);
    }

    public final void G(int i, boolean z) {
        if (i >= 64) {
            D();
            ((nl2) this.c).G(i - 64, z);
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
        if (z2 || ((nl2) this.c) != null) {
            D();
            ((nl2) this.c).G(0, z2);
        }
    }

    public final boolean H(int i) {
        if (i >= 64) {
            D();
            return ((nl2) this.c).H(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        nl2 nl2Var = (nl2) this.c;
        if (nl2Var != null) {
            if (nl2Var.F(0)) {
                J(63);
            }
            ((nl2) this.c).H(0);
        }
        return z;
    }

    public final void I() {
        this.b = 0L;
        nl2 nl2Var = (nl2) this.c;
        if (nl2Var != null) {
            nl2Var.I();
        }
    }

    public final void J(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            D();
            ((nl2) this.c).J(i - 64);
        }
    }

    @Override // mb3
    public final long K(long j, long j2) {
        return -9223372036854775807L;
    }

    public final void L(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                String str = swc.a;
                if (sparseLongArray.size() == 0) {
                    bf5.n();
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

    @Override // mb3
    public final ij9 M(long j) {
        return new ij9(((gm2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // mb3
    public final long O1() {
        return 0L;
    }

    @Override // mb3
    public final long W1(long j) {
        return ((gm2) this.c).a;
    }

    @Override // mb3
    public final long Y1(long j, long j2) {
        return ((gm2) this.c).a;
    }

    @Override // tf4
    public final void Z() {
        ((tf4) this.c).Z();
    }

    @Override // vg2
    public final void a() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        mjc mjcVar = new mjc(bundle);
        mjcVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        mjcVar.e = profileActivity.w5;
        profileActivity.presentFragment(mjcVar);
    }

    @Override // rzc
    public final void c(jzc jzcVar) {
        ((s4b) this.c).e.execute(new yka((Object) this, (Object) jzcVar, (byte) 22));
    }

    @Override // mb3
    public final long d(long j) {
        return ((gm2) this.c).e[(int) j] - this.b;
    }

    @Override // sf4
    public final void e(int i, int i2, byte[] bArr) {
        ((vg3) this.c).h(bArr, i, i2, false);
    }

    @Override // rzc
    public final void e0() {
        ((s4b) this.c).e.execute(new kia(this, (byte) 26));
    }

    @Override // sf4
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((vg3) this.c).f(bArr, 0, i2, z);
    }

    @Override // rzc
    public final void g(int i, int i2) {
        ((s4b) this.c).e.execute(new cv((Object) this, i, i2, (byte) 15));
    }

    @Override // sf4
    public final long getLength() {
        return ((vg3) this.c).c - this.b;
    }

    @Override // sf4
    public final long getPosition() {
        return ((vg3) this.c).d - this.b;
    }

    @Override // sf4
    public final boolean h(byte[] bArr, int i, int i2, boolean z) {
        return ((vg3) this.c).h(bArr, i, i2, z);
    }

    @Override // rzc
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((s4b) this.c).k = true;
        }
        this.b = j;
        ((s4b) this.c).e.execute(new ut2((Object) this, j, z, (byte) 3));
    }

    @Override // tz6
    public final ov8 j() {
        return ov8.d;
    }

    @Override // rzc
    public final void k(float f) {
        ((s4b) this.c).e.execute(new iv(this, f, (byte) 7));
    }

    @Override // mb3
    public final long l(long j, long j2) {
        return ((gm2) this.c).d[(int) j];
    }

    @Override // sf4
    public final long m() {
        return ((vg3) this.c).m() - this.b;
    }

    @Override // tf4
    public final llc m1(int i, int i2) {
        return ((tf4) this.c).m1(i, i2);
    }

    @Override // sf4
    public final void n(int i) {
        ((vg3) this.c).a(i, false);
    }

    @Override // db5
    public final long o() {
        return this.b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 12:
                int statusCode = exc instanceof cq ? ((cq) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((lq9) ((x3e) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((f1e) it.next()).b(j, statusCode, null);
                }
                break;
            case 13:
                ((epf) this.c).b.set(this.b);
                break;
            case 14:
                ((epf) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((t7b) this.c).c).set(this.b);
                break;
        }
    }

    @Override // tz6
    public final long p() {
        return this.b;
    }

    @Override // vg2
    public final void q() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            b61.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // vg2
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle j2 = jz6.j(j, "dialog_id");
            j2.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new sb9(j2, profileActivity.D0));
        }
    }

    @Override // cc3
    public final int read(byte[] bArr, int i, int i2) {
        return ((vg3) this.c).read(bArr, i, i2);
    }

    @Override // sf4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((vg3) this.c).f(bArr, i, i2, false);
    }

    @Override // tz6
    public final boolean s() {
        return false;
    }

    @Override // sf4
    public final void t() {
        ((vg3) this.c).f = 0;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((nl2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((nl2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // mb3
    public final long u(long j, long j2) {
        return 0L;
    }

    @Override // sf4
    public final void v(int i) {
        ((vg3) this.c).i(i, false);
    }

    @Override // mb3
    public final boolean v1() {
        return true;
    }

    @Override // vg2
    public final void w() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = cq7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(t48.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + t48.p(j, profileActivity.j1, false), z2).apply();
        if (b61.a(profileActivity)) {
            b61.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override // vg2
    public final void x(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                q();
            }
            if (b61.a(profileActivity)) {
                b61.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (b61.a(profileActivity)) {
            b61.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // p6a
    public final void y(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((y4a) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // db5
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override // tf4
    public final void z1(iga igaVar) {
        ((tf4) this.c).z1(new wib(this, igaVar, igaVar));
    }

    @Override // rzc
    public final void W() {
    }

    @Override // vg2
    public final void dismiss() {
    }

    @Override // tz6
    public final void b(ov8 ov8Var) {
    }

    public /* synthetic */ nl2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public nl2(vg3 vg3Var, long j) {
        this.a = (byte) 9;
        this.c = vg3Var;
        tjf.f(vg3Var.d >= j);
        this.b = j;
    }

    public nl2(s4b s4bVar) {
        this.a = (byte) 8;
        this.c = s4bVar;
    }

    public /* synthetic */ nl2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
