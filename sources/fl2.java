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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fl2 implements fb3, ya5, ng2, j6a, tie, mf4, nf4, mz6, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public fl2(byte b) {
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
        if (((fl2) this.c) == null) {
            this.c = new fl2((byte) 0);
        }
    }

    @Override // j6a
    public final void B(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((r4a) this.c).r(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // fb3
    public final long B0(long j, long j2) {
        yl2 yl2Var = (yl2) this.c;
        return ufe.f(yl2Var.e, j + this.b, true);
    }

    @Override // fb3
    public final long C(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // j6a
    public final void D(MediaFormat mediaFormat) {
        ((r4a) this.c).o(mediaFormat, true);
    }

    @Override // nf4
    public final m4e D0(int i, int i2) {
        return ((nf4) this.c).D0(i, i2);
    }

    public final void E(tx7 tx7Var) {
        this.b++;
        Thread thread = new Thread(tx7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(tx7Var);
        thread.start();
    }

    @Override // nf4
    public final void E0(bga bgaVar) {
        ((nf4) this.c).E0(new pib(this, bgaVar, bgaVar));
    }

    public final boolean F(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        A();
        return ((fl2) this.c).F(i - 64);
    }

    public final void G(int i, boolean z) {
        if (i >= 64) {
            A();
            ((fl2) this.c).G(i - 64, z);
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
        if (z2 || ((fl2) this.c) != null) {
            A();
            ((fl2) this.c).G(0, z2);
        }
    }

    public final boolean H(int i) {
        if (i >= 64) {
            A();
            return ((fl2) this.c).H(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        fl2 fl2Var = (fl2) this.c;
        if (fl2Var != null) {
            if (fl2Var.F(0)) {
                K(63);
            }
            ((fl2) this.c).H(0);
        }
        return z;
    }

    @Override // ya5
    public final void I(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    public final void J() {
        this.b = 0L;
        fl2 fl2Var = (fl2) this.c;
        if (fl2Var != null) {
            fl2Var.J();
        }
    }

    public final void K(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            A();
            ((fl2) this.c).K(i - 64);
        }
    }

    public final void L(int i, long j) {
        SparseLongArray sparseLongArray = (SparseLongArray) this.c;
        long j2 = sparseLongArray.get(i, -9223372036854775807L);
        if (j2 == -9223372036854775807L || j > j2) {
            sparseLongArray.put(i, j);
            if (j2 == -9223372036854775807L || j2 == this.b) {
                String str = ufe.a;
                if (sparseLongArray.size() == 0) {
                    we5.n();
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

    @Override // fb3
    public final dj9 N(long j) {
        return new dj9(((yl2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // fb3
    public final long R1() {
        return 0L;
    }

    @Override // nf4
    public final void S() {
        ((nf4) this.c).S();
    }

    @Override // fb3
    public final long Z1(long j) {
        return ((yl2) this.c).a;
    }

    @Override // mf4
    public final void b(int i, int i2, byte[] bArr) {
        ((og3) this.c).e(bArr, i, i2, false);
    }

    @Override // fb3
    public final long b2(long j, long j2) {
        return ((yl2) this.c).a;
    }

    @Override // tie
    public final void c(lie lieVar) {
        ((l4b) this.c).e.execute(new oma((Object) this, (Object) lieVar, (byte) 21));
    }

    @Override // mf4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((og3) this.c).d(bArr, 0, i2, z);
    }

    @Override // mf4
    public final boolean e(byte[] bArr, int i, int i2, boolean z) {
        return ((og3) this.c).e(bArr, i, i2, z);
    }

    @Override // fb3
    public final long f(long j) {
        return ((yl2) this.c).e[(int) j] - this.b;
    }

    @Override // ya5
    public final long g() {
        return this.b;
    }

    @Override // mf4
    public final long getLength() {
        return ((og3) this.c).c - this.b;
    }

    @Override // mf4
    public final long getPosition() {
        return ((og3) this.c).d - this.b;
    }

    @Override // mf4
    public final long h() {
        return ((og3) this.c).h() - this.b;
    }

    @Override // tie
    public final void i(int i, int i2) {
        ((l4b) this.c).e.execute(new av((Object) this, i, i2, (byte) 14));
    }

    @Override // tie
    public final void j(long j, boolean z) {
        if (j == 0) {
            ((l4b) this.c).k = true;
        }
        this.b = j;
        ((l4b) this.c).e.execute(new nt2((Object) this, j, z, (byte) 3));
    }

    @Override // mz6
    public final jv8 k() {
        return jv8.d;
    }

    @Override // tie
    public final void l(float f) {
        ((l4b) this.c).e.execute(new gv(this, f, (byte) 7));
    }

    @Override // mf4
    public final void m(int i) {
        ((og3) this.c).a(i, false);
    }

    @Override // ng2
    public final void n() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        n2e n2eVar = new n2e(bundle);
        n2eVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        n2eVar.e = profileActivity.w5;
        profileActivity.presentFragment(n2eVar);
    }

    @Override // mz6
    public final long o() {
        return this.b;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 12:
                int statusCode = exc instanceof aq ? ((aq) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((gq9) ((ymf) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((gkf) it.next()).b(j, statusCode, null);
                }
                break;
            case 13:
                ((e8h) this.c).b.set(this.b);
                break;
            case 14:
                ((e8h) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((m7b) this.c).c).set(this.b);
                break;
        }
    }

    @Override // ng2
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.j1, z);
        if (profileActivity.fragmentView != null) {
            w51.A(profileActivity, z, null).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    @Override // mz6
    public final boolean q() {
        return false;
    }

    @Override // tie
    public final void q0() {
        ((l4b) this.c).e.execute(new xia(this, (byte) 24));
    }

    @Override // ng2
    public final void r() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle j2 = cz6.j(j, "dialog_id");
            j2.putLong("topic_id", profileActivity.j1);
            profileActivity.presentFragment(new ob9(j2, profileActivity.D0));
        }
    }

    @Override // vb3
    public final int read(byte[] bArr, int i, int i2) {
        return ((og3) this.c).read(bArr, i, i2);
    }

    @Override // mf4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((og3) this.c).d(bArr, i, i2, false);
    }

    @Override // mf4
    public final void s() {
        ((og3) this.c).f = 0;
    }

    @Override // fb3
    public final boolean s1() {
        return true;
    }

    @Override // fb3
    public final long t(long j, long j2) {
        return ((yl2) this.c).d[(int) j];
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((fl2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((fl2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    @Override // mf4
    public final void u(int i) {
        ((og3) this.c).j(i, false);
    }

    @Override // ng2
    public final void v() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = wp7.w1(i).c4;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(o48.p(j, profileActivity.j1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + o48.p(j, profileActivity.j1, false), z2).apply();
        if (w51.a(profileActivity)) {
            w51.S(z ? 1 : 0, profileActivity.D0, profileActivity).j();
        }
    }

    @Override // ng2
    public final void w(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().t2(this.b, profileActivity.j1, null)) {
                p();
            }
            if (w51.a(profileActivity)) {
                w51.z(profileActivity, 4, i, profileActivity.D0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.o7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.j1);
        if (w51.a(profileActivity)) {
            w51.z(profileActivity, 5, i, profileActivity.D0).j();
        }
        profileActivity.m4();
        profileActivity.y4(true);
    }

    public final void x(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        fl2 fl2Var = (fl2) this.c;
        if (fl2Var != null) {
            fl2Var.x(i - 64);
        }
    }

    @Override // fb3
    public final long y(long j, long j2) {
        return 0L;
    }

    public final int z(int i) {
        fl2 fl2Var = (fl2) this.c;
        if (fl2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + fl2Var.z(i - 64);
    }

    @Override // ng2
    public final void dismiss() {
    }

    @Override // tie
    public final void j0() {
    }

    @Override // mz6
    public final void a(jv8 jv8Var) {
    }

    public /* synthetic */ fl2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public fl2(og3 og3Var, long j) {
        this.a = (byte) 9;
        this.c = og3Var;
        v2h.f(og3Var.d >= j);
        this.b = j;
    }

    public fl2(l4b l4bVar) {
        this.a = (byte) 8;
        this.c = l4bVar;
    }

    public /* synthetic */ fl2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
