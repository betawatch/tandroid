// default package

import android.content.SharedPreferences;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import com.google.android.gms.tasks.OnFailureListener;
import j$.util.DesugarCollections;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class jj2 implements z83, s55, re2, j0a, ab4, bb4, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public jj2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                break;
            case 3:
                this.c = new Matrix();
                break;
            case 4:
            default:
                this.b = 0L;
                break;
            case 5:
                this.c = DesugarCollections.synchronizedList(new ArrayList());
                break;
        }
    }

    public final void A(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            r();
            ((jj2) this.c).A(i - 64);
        }
    }

    @Override // z83
    public final long I(long j, long j2) {
        return 0L;
    }

    @Override // z83
    public final boolean I1() {
        return true;
    }

    @Override // z83
    public final long K0(long j, long j2) {
        ck2 ck2Var = (ck2) this.c;
        return spc.f(ck2Var.e, j + this.b, true);
    }

    @Override // z83
    public final long R(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // z83
    public final od9 T(long j) {
        return new od9(((ck2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // z83
    public final long a(long j) {
        return ((ck2) this.c).e[(int) j] - this.b;
    }

    @Override // ab4
    public final void b(int i, int i2, byte[] bArr) {
        ((sd3) this.c).d(bArr, i, i2, false);
    }

    @Override // ab4
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((sd3) this.c).c(bArr, 0, i2, z);
    }

    @Override // z83
    public final long c2() {
        return 0L;
    }

    @Override // ab4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((sd3) this.c).d(bArr, i, i2, z);
    }

    @Override // ab4
    public final long e() {
        return ((sd3) this.c).e() - this.b;
    }

    @Override // ab4
    public final void f(int i) {
        ((sd3) this.c).a(i, false);
    }

    @Override // re2
    public final void g() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        ycc yccVar = new ycc(bundle);
        yccVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        yccVar.e = profileActivity.o5;
        profileActivity.presentFragment(yccVar);
    }

    @Override // ab4
    public final long getLength() {
        return ((sd3) this.c).c - this.b;
    }

    @Override // ab4
    public final long getPosition() {
        return ((sd3) this.c).d - this.b;
    }

    @Override // s55
    public final long h() {
        return this.b;
    }

    @Override // ab4
    public final void i() {
        ((sd3) this.c).f = 0;
    }

    @Override // ab4
    public final void j(int i) {
        ((sd3) this.c).m(i, false);
    }

    @Override // bb4
    public final void j0() {
        ((bb4) this.c).j0();
    }

    @Override // j0a
    public final void k(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((xy9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // re2
    public final void l() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().r2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            j41.A(profileActivity, z, null).j();
        }
        profileActivity.c4();
        profileActivity.o4(true);
    }

    @Override // z83
    public final long l2(long j) {
        return ((ck2) this.c).a;
    }

    @Override // j0a
    public final void m(MediaFormat mediaFormat) {
        ((xy9) this.c).n(mediaFormat, true);
    }

    @Override // re2
    public final void n() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = j47.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new b69(k, profileActivity.A0));
        }
    }

    @Override // z83
    public final long n2(long j, long j2) {
        return ((ck2) this.c).a;
    }

    @Override // re2
    public final void o() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = pk7.u1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(vy7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + vy7.p(j, profileActivity.g1, false), z2).apply();
        if (j41.a(profileActivity)) {
            j41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 10:
                int statusCode = exc instanceof bp ? ((bp) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((sk9) ((on9) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((atd) it.next()).b(j, statusCode, null);
                }
                break;
            case 11:
                ((chf) this.c).b.set(this.b);
                break;
            case 12:
                ((chf) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((zob) this.c).c).set(this.b);
                break;
        }
    }

    public final void p(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        jj2 jj2Var = (jj2) this.c;
        if (jj2Var != null) {
            jj2Var.p(i - 64);
        }
    }

    public final int q(int i) {
        jj2 jj2Var = (jj2) this.c;
        if (jj2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + jj2Var.q(i - 64);
    }

    public final void r() {
        if (((jj2) this.c) == null) {
            this.c = new jj2((byte) 0);
        }
    }

    @Override // bb4
    public final wec r0(int i, int i2) {
        return ((bb4) this.c).r0(i, i2);
    }

    @Override // p93
    public final int read(byte[] bArr, int i, int i2) {
        return ((sd3) this.c).read(bArr, i, i2);
    }

    @Override // ab4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((sd3) this.c).c(bArr, i, i2, false);
    }

    public final void s(yr7 yr7Var) {
        this.b++;
        Thread thread = new Thread(yr7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(yr7Var);
        thread.start();
    }

    @Override // re2
    public final void t(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().r2(this.b, profileActivity.g1, null)) {
                l();
            }
            if (j41.a(profileActivity)) {
                j41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.g7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (j41.a(profileActivity)) {
            j41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.c4();
        profileActivity.o4(true);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((jj2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((jj2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public final boolean u(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        r();
        return ((jj2) this.c).u(i - 64);
    }

    @Override // bb4
    public final void u0(v9a v9aVar) {
        ((bb4) this.c).u0(new xbb(this, v9aVar, v9aVar));
    }

    public final void v(int i, boolean z) {
        if (i >= 64) {
            r();
            ((jj2) this.c).v(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            A(i);
        } else {
            p(i);
        }
        if (z2 || ((jj2) this.c) != null) {
            r();
            ((jj2) this.c).v(0, z2);
        }
    }

    public final boolean w(int i) {
        if (i >= 64) {
            r();
            return ((jj2) this.c).w(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        jj2 jj2Var = (jj2) this.c;
        if (jj2Var != null) {
            if (jj2Var.u(0)) {
                A(63);
            }
            ((jj2) this.c).w(0);
        }
        return z;
    }

    @Override // z83
    public final long x(long j, long j2) {
        return ((ck2) this.c).d[(int) j];
    }

    public final void y() {
        this.b = 0L;
        jj2 jj2Var = (jj2) this.c;
        if (jj2Var != null) {
            jj2Var.y();
        }
    }

    @Override // s55
    public final void z(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override // re2
    public final void dismiss() {
    }

    public /* synthetic */ jj2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public jj2(sd3 sd3Var, long j) {
        this.a = (byte) 8;
        this.c = sd3Var;
        vaf.f(sd3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ jj2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
