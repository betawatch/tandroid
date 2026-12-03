// default package

import android.content.SharedPreferences;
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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oi2 implements i83, de2, xu9, fa4, ga4, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public oi2(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                break;
            case 3:
            default:
                this.b = 0L;
                break;
            case 4:
                this.c = DesugarCollections.synchronizedList(new ArrayList());
                break;
        }
    }

    public final boolean A(int i) {
        if (i >= 64) {
            u();
            return ((oi2) this.c).A(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var != null) {
            if (oi2Var.y(0)) {
                D(63);
            }
            ((oi2) this.c).A(0);
        }
        return z;
    }

    @Override // ga4
    public final void B() {
        ((ga4) this.c).B();
    }

    public final void C() {
        this.b = 0L;
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var != null) {
            oi2Var.C();
        }
    }

    public final void D(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            u();
            ((oi2) this.c).D(i - 64);
        }
    }

    @Override // i83
    public final boolean H() {
        return true;
    }

    @Override // i83
    public final long Q() {
        return 0L;
    }

    @Override // i83
    public final long W(long j) {
        return ((hj2) this.c).a;
    }

    @Override // i83
    public final long Y(long j, long j2) {
        return ((hj2) this.c).a;
    }

    public final void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var != null) {
            oi2Var.a(i - 64);
        }
    }

    @Override // fa4
    public final void b(int i, int i2, byte[] bArr) {
        ((bd3) this.c).d(bArr, i, i2, false);
    }

    @Override // fa4
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((bd3) this.c).c(bArr, 0, i2, z);
    }

    @Override // fa4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((bd3) this.c).d(bArr, i, i2, z);
    }

    @Override // fa4
    public final long e() {
        return ((bd3) this.c).e() - this.b;
    }

    @Override // ga4
    public final u7c e0(int i, int i2) {
        return ((ga4) this.c).e0(i, i2);
    }

    @Override // i83
    public final long f(long j) {
        return ((hj2) this.c).e[(int) j] - this.b;
    }

    @Override // fa4
    public final void g(int i) {
        ((bd3) this.c).a(i, false);
    }

    @Override // fa4
    public final long getLength() {
        return ((bd3) this.c).c - this.b;
    }

    @Override // fa4
    public final long getPosition() {
        return ((bd3) this.c).d - this.b;
    }

    @Override // fa4
    public final void h() {
        ((bd3) this.c).f = 0;
    }

    @Override // de2
    public final void i() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        w5c w5cVar = new w5c(bundle);
        w5cVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        w5cVar.e = profileActivity.n5;
        profileActivity.presentFragment(w5cVar);
    }

    @Override // de2
    public final void j() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            b41.A(profileActivity, z, null).j();
        }
        profileActivity.P3();
        profileActivity.b4(true);
    }

    @Override // i83
    public final long k(long j, long j2) {
        return ((hj2) this.c).d[(int) j];
    }

    @Override // i83
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override // xu9
    public final void m(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((mt9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // ga4
    public final void m0(j4a j4aVar) {
        ((ga4) this.c).m0(new w5b(this, j4aVar, j4aVar));
    }

    @Override // fa4
    public final void n(int i) {
        ((bd3) this.c).l(i, false);
    }

    @Override // i83
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 9:
                int statusCode = exc instanceof no ? ((no) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((ef9) ((xs9) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((fld) it.next()).b(j, statusCode, null);
                }
                break;
            case 10:
                ((h9f) this.c).b.set(this.b);
                break;
            case 11:
                ((h9f) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((pib) this.c).c).set(this.b);
                break;
        }
    }

    @Override // de2
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = my6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new i09(k, profileActivity.A0));
        }
    }

    @Override // de2
    public final void q() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = yg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(eu7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + eu7.p(j, profileActivity.g1, false), z2).apply();
        if (b41.a(profileActivity)) {
            b41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override // xu9
    public final void r(MediaFormat mediaFormat) {
        ((mt9) this.c).n(mediaFormat, true);
    }

    @Override // y83
    public final int read(byte[] bArr, int i, int i2) {
        return ((bd3) this.c).read(bArr, i, i2);
    }

    @Override // fa4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((bd3) this.c).c(bArr, i, i2, false);
    }

    @Override // de2
    public final void s(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                j();
            }
            if (b41.a(profileActivity)) {
                b41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.Z6;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (b41.a(profileActivity)) {
            b41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.P3();
        profileActivity.b4(true);
    }

    public final int t(int i) {
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + oi2Var.t(i - 64);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((oi2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((oi2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public final void u() {
        if (((oi2) this.c) == null) {
            this.c = new oi2((byte) 0);
        }
    }

    @Override // i83
    public final w79 v(long j) {
        return new w79(((hj2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // i83
    public final long w(long j, long j2) {
        hj2 hj2Var = (hj2) this.c;
        return gic.f(hj2Var.e, j + this.b, true);
    }

    public final void x(io7 io7Var) {
        this.b++;
        Thread thread = new Thread(io7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(io7Var);
        thread.start();
    }

    public final boolean y(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        u();
        return ((oi2) this.c).y(i - 64);
    }

    public final void z(int i, boolean z) {
        if (i >= 64) {
            u();
            ((oi2) this.c).z(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            D(i);
        } else {
            a(i);
        }
        if (z2 || ((oi2) this.c) != null) {
            u();
            ((oi2) this.c).z(0, z2);
        }
    }

    @Override // de2
    public final void dismiss() {
    }

    public /* synthetic */ oi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public oi2(bd3 bd3Var, long j) {
        this.a = (byte) 7;
        this.c = bd3Var;
        v2f.f(bd3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ oi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
