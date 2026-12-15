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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class jj2 implements e93, h55, re2, ny9, db4, eb4, OnFailureListener {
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
            s();
            ((jj2) this.c).A(i - 64);
        }
    }

    @Override // e93
    public final long A0(long j, long j2) {
        ck2 ck2Var = (ck2) this.c;
        return pmc.f(ck2Var.e, j + this.b, true);
    }

    @Override // eb4
    public final void C() {
        ((eb4) this.c).C();
    }

    @Override // e93
    public final long F(long j, long j2) {
        return 0L;
    }

    @Override // e93
    public final long P1() {
        return 0L;
    }

    @Override // e93
    public final long T(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // e93
    public final qb9 V(long j) {
        return new qb9(((ck2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // e93
    public final long Z1(long j) {
        return ((ck2) this.c).a;
    }

    public final void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        jj2 jj2Var = (jj2) this.c;
        if (jj2Var != null) {
            jj2Var.a(i - 64);
        }
    }

    @Override // db4
    public final void b(int i, int i2, byte[] bArr) {
        ((yd3) this.c).f(bArr, i, i2, false);
    }

    @Override // e93
    public final long c(long j) {
        return ((ck2) this.c).e[(int) j] - this.b;
    }

    @Override // db4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((yd3) this.c).d(bArr, 0, i2, z);
    }

    @Override // h55
    public final long e() {
        return this.b;
    }

    @Override // db4
    public final boolean f(byte[] bArr, int i, int i2, boolean z) {
        return ((yd3) this.c).f(bArr, i, i2, z);
    }

    @Override // db4
    public final long g() {
        return ((yd3) this.c).g() - this.b;
    }

    @Override // e93
    public final long g2(long j, long j2) {
        return ((ck2) this.c).a;
    }

    @Override // db4
    public final long getLength() {
        return ((yd3) this.c).c - this.b;
    }

    @Override // db4
    public final long getPosition() {
        return ((yd3) this.c).d - this.b;
    }

    @Override // db4
    public final void h(int i) {
        ((yd3) this.c).a(i, false);
    }

    @Override // db4
    public final void i() {
        ((yd3) this.c).f = 0;
    }

    @Override // e93
    public final boolean i1() {
        return true;
    }

    @Override // re2
    public final void j() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        hac hacVar = new hac(bundle);
        hacVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        hacVar.e = profileActivity.n5;
        profileActivity.presentFragment(hacVar);
    }

    @Override // re2
    public final void k() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            m41.A(profileActivity, z, null).j();
        }
        profileActivity.a4();
        profileActivity.m4(true);
    }

    @Override // re2
    public final void l() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = e37.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new f49(k, profileActivity.A0));
        }
    }

    @Override // h55
    public final void m(int i, int i2, float f, float f2, Matrix matrix) {
        matrix.set((Matrix) this.c);
    }

    @Override // eb4
    public final fcc m0(int i, int i2) {
        return ((eb4) this.c).m0(i, i2);
    }

    @Override // ny9
    public final void n(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((ax9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // db4
    public final void o(int i) {
        ((yd3) this.c).l(i, false);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 10:
                int statusCode = exc instanceof bp ? ((bp) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((vi9) ((cn9) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((qpd) it.next()).b(j, statusCode, null);
                }
                break;
            case 11:
                ((sdf) this.c).b.set(this.b);
                break;
            case 12:
                ((sdf) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((sgc) this.c).c).set(this.b);
                break;
        }
    }

    @Override // re2
    public final void p() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = mj7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(qx7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + qx7.p(j, profileActivity.g1, false), z2).apply();
        if (m41.a(profileActivity)) {
            m41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override // ny9
    public final void q(MediaFormat mediaFormat) {
        ((ax9) this.c).n(mediaFormat, true);
    }

    public final int r(int i) {
        jj2 jj2Var = (jj2) this.c;
        if (jj2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + jj2Var.r(i - 64);
    }

    @Override // u93
    public final int read(byte[] bArr, int i, int i2) {
        return ((yd3) this.c).read(bArr, i, i2);
    }

    @Override // db4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((yd3) this.c).d(bArr, i, i2, false);
    }

    public final void s() {
        if (((jj2) this.c) == null) {
            this.c = new jj2((byte) 0);
        }
    }

    @Override // re2
    public final void t(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                k();
            }
            if (m41.a(profileActivity)) {
                m41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.s7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (m41.a(profileActivity)) {
            m41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.a4();
        profileActivity.m4(true);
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

    public final void u(uq7 uq7Var) {
        this.b++;
        Thread thread = new Thread(uq7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(uq7Var);
        thread.start();
    }

    public final boolean v(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        s();
        return ((jj2) this.c).v(i - 64);
    }

    public final void w(int i, boolean z) {
        if (i >= 64) {
            s();
            ((jj2) this.c).w(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            A(i);
        } else {
            a(i);
        }
        if (z2 || ((jj2) this.c) != null) {
            s();
            ((jj2) this.c).w(0, z2);
        }
    }

    @Override // eb4
    public final void w0(y7a y7aVar) {
        ((eb4) this.c).w0(new cab(this, y7aVar, y7aVar));
    }

    public final boolean x(int i) {
        if (i >= 64) {
            s();
            return ((jj2) this.c).x(i - 64);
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
            if (jj2Var.v(0)) {
                A(63);
            }
            ((jj2) this.c).x(0);
        }
        return z;
    }

    @Override // e93
    public final long y(long j, long j2) {
        return ((ck2) this.c).d[(int) j];
    }

    public final void z() {
        this.b = 0L;
        jj2 jj2Var = (jj2) this.c;
        if (jj2Var != null) {
            jj2Var.z();
        }
    }

    @Override // re2
    public final void dismiss() {
    }

    public /* synthetic */ jj2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public jj2(yd3 yd3Var, long j) {
        this.a = (byte) 8;
        this.c = yd3Var;
        m7f.f(yd3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ jj2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
