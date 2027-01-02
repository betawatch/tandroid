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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mg2 implements r53, i25, cc2, lp9, smf, f84, g84, go6, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public mg2(byte b) {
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
        if (((mg2) this.c) == null) {
            this.c = new mg2((byte) 0);
        }
    }

    public final void B(ol7 ol7Var) {
        this.b++;
        Thread thread = new Thread(ol7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(ol7Var);
        thread.start();
    }

    public final boolean C(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        A();
        return ((mg2) this.c).C(i - 64);
    }

    @Override // cc2
    public final void D() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = rd7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(is7.r(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + is7.r(j, profileActivity.j1, false), z2).apply();
        if (d41.a(profileActivity)) {
            d41.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override // g84
    public final p8f D1(int i, int i2) {
        return ((g84) this.c).D1(i, i2);
    }

    @Override // i25
    public final void E(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override // cc2
    public final void F(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                y();
            }
            if (d41.a(profileActivity)) {
                d41.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().M(this.b, i, profileActivity.j1);
        if (d41.a(profileActivity)) {
            d41.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    public final void G(int i, boolean z) {
        if (i >= 64) {
            A();
            ((mg2) this.c).G(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            J(i);
        } else {
            a(i);
        }
        if (z2 || ((mg2) this.c) != null) {
            A();
            ((mg2) this.c).G(0, z2);
        }
    }

    public final boolean H(int i) {
        if (i >= 64) {
            A();
            return ((mg2) this.c).H(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        mg2 mg2Var = (mg2) this.c;
        if (mg2Var != null) {
            if (mg2Var.C(0)) {
                J(63);
            }
            ((mg2) this.c).H(0);
        }
        return z;
    }

    public final void I() {
        this.b = 0L;
        mg2 mg2Var = (mg2) this.c;
        if (mg2Var != null) {
            mg2Var.I();
        }
    }

    @Override // g84
    public final void I1(qy9 qy9Var) {
        ((g84) this.c).I1(new gya(this, qy9Var, qy9Var));
    }

    public final void J(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            A();
            ((mg2) this.c).J(i - 64);
        }
    }

    @Override // g84
    public final void J0() {
        ((g84) this.c).J0();
    }

    public final void K(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                String str = ojf.a;
                if (sparseLongArray.size() == 0) {
                    g65.o();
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

    @Override // r53
    public final long T(long j, long j2) {
        fh2 fh2Var = (fh2) this.c;
        return ojf.f(fh2Var.e, j + this.b, true);
    }

    public final void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        mg2 mg2Var = (mg2) this.c;
        if (mg2Var != null) {
            mg2Var.a(i - 64);
        }
    }

    @Override // f84
    public final void b(int i, int i2, byte[] bArr) {
        ((ab3) this.c).j(bArr, i, i2, false);
    }

    @Override // smf
    public final void b0() {
        ((pka) this.c).e.execute(new j1a(this, (byte) 25));
    }

    @Override // r53
    public final long c(long j) {
        return ((fh2) this.c).e[(int) j] - this.b;
    }

    @Override // smf
    public final void d(kmf kmfVar) {
        ((pka) this.c).e.execute(new iy9((Object) this, (Object) kmfVar, (byte) 26));
    }

    @Override // lp9
    public final void d0(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((vn9) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // r53
    public final boolean e0() {
        return true;
    }

    @Override // f84
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((ab3) this.c).f(bArr, 0, i2, z);
    }

    @Override // go6
    public final di8 g() {
        return di8.d;
    }

    @Override // r53
    public final long g0() {
        return 0L;
    }

    @Override // f84
    public final long getLength() {
        return ((ab3) this.c).c - this.b;
    }

    @Override // f84
    public final long getPosition() {
        return ((ab3) this.c).d - this.b;
    }

    @Override // smf
    public final void h(int i, int i2) {
        ((pka) this.c).e.execute(new nu((Object) this, i, i2, (byte) 14));
    }

    @Override // r53
    public final long h0(long j) {
        return ((fh2) this.c).a;
    }

    @Override // smf
    public final void i(long j, boolean z) {
        if (j == 0) {
            ((pka) this.c).k = true;
        }
        this.b = j;
        ((pka) this.c).e.execute(new po2((Object) this, j, z, (byte) 3));
    }

    @Override // f84
    public final boolean j(byte[] bArr, int i, int i2, boolean z) {
        return ((ab3) this.c).j(bArr, i, i2, z);
    }

    @Override // r53
    public final long j0(long j, long j2) {
        return ((fh2) this.c).a;
    }

    @Override // f84
    public final long k() {
        return ((ab3) this.c).k() - this.b;
    }

    @Override // r53
    public final long l(long j, long j2) {
        return ((fh2) this.c).d[(int) j];
    }

    @Override // smf
    public final void m(float f) {
        ((pka) this.c).e.execute(new tu(this, f, (byte) 7));
    }

    @Override // r53
    public final long n(long j, long j2) {
        return 0L;
    }

    @Override // i25
    public final long o() {
        return this.b;
    }

    @Override // lp9
    public final void o0(MediaFormat mediaFormat) {
        ((vn9) this.c).o(mediaFormat, true);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 12:
                int statusCode = exc instanceof pp ? ((pp) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((pa9) ((mlf) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((hng) it.next()).b(j, statusCode, null);
                }
                break;
            case 13:
                ((cbi) this.c).b.set(this.b);
                break;
            case 14:
                ((cbi) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((slg) this.c).b).set(this.b);
                break;
        }
    }

    @Override // r53
    public final long p(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // f84
    public final void q(int i) {
        ((ab3) this.c).a(i, false);
    }

    @Override // go6
    public final long r() {
        return this.b;
    }

    @Override // h63
    public final int read(byte[] bArr, int i, int i2) {
        return ((ab3) this.c).read(bArr, i, i2);
    }

    @Override // f84
    public final void readFully(byte[] bArr, int i, int i2) {
        ((ab3) this.c).f(bArr, i, i2, false);
    }

    @Override // r53
    public final z39 s(long j) {
        return new z39(((fh2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // go6
    public final boolean t() {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((mg2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((mg2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // f84
    public final void u() {
        ((ab3) this.c).f = 0;
    }

    @Override // f84
    public final void v(int i) {
        ((ab3) this.c).h(i, false);
    }

    @Override // cc2
    public final void w() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        q6f q6fVar = new q6f(bundle);
        q6fVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        q6fVar.e = profileActivity.w5;
        profileActivity.presentFragment(q6fVar);
    }

    public final int x(int i) {
        mg2 mg2Var = (mg2) this.c;
        if (mg2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + mg2Var.x(i - 64);
    }

    @Override // cc2
    public final void y() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().L(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            d41.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // cc2
    public final void z() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle i = s98.i(j, "dialog_id");
            i.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new uw8(i, profileActivity.D0));
        }
    }

    @Override // smf
    public final void N() {
    }

    @Override // cc2
    public final void dismiss() {
    }

    @Override // go6
    public final void e(di8 di8Var) {
    }

    public /* synthetic */ mg2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public mg2(ab3 ab3Var, long j) {
        this.a = (byte) 9;
        this.c = ab3Var;
        d7i.f(ab3Var.d >= j);
        this.b = j;
    }

    public mg2(pka pkaVar) {
        this.a = (byte) 8;
        this.c = pkaVar;
    }

    public /* synthetic */ mg2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
