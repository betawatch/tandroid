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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oi2 implements i83, de2, fw9, fa4, ga4, OnFailureListener {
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

    public final void A() {
        this.b = 0L;
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var != null) {
            oi2Var.A();
        }
    }

    @Override // ga4
    public final void B() {
        ((ga4) this.c).B();
    }

    @Override // i83
    public final long C(long j, long j2) {
        hj2 hj2Var = (hj2) this.c;
        return wjc.f(hj2Var.e, j + this.b, true);
    }

    public final void D(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            t();
            ((oi2) this.c).D(i - 64);
        }
    }

    @Override // i83
    public final boolean N() {
        return true;
    }

    @Override // i83
    public final long S() {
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
    public final j9c e0(int i, int i2) {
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

    @Override // de2
    public final void h() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        l7c l7cVar = new l7c(bundle);
        l7cVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        l7cVar.e = profileActivity.n5;
        profileActivity.presentFragment(l7cVar);
    }

    @Override // fa4
    public final void i() {
        ((bd3) this.c).f = 0;
    }

    @Override // de2
    public final void j() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            c41.A(profileActivity, z, null).j();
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

    @Override // fw9
    public final void m(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((su9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // ga4
    public final void m0(s5a s5aVar) {
        ((ga4) this.c).m0(new l7b(this, s5aVar, s5aVar));
    }

    @Override // fa4
    public final void n(int i) {
        ((bd3) this.c).l(i, false);
    }

    @Override // de2
    public final void o() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = wx6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new r19(k, profileActivity.A0));
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 9:
                int statusCode = exc instanceof oo ? ((oo) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((kg9) ((du9) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((vmd) it.next()).b(j, statusCode, null);
                }
                break;
            case 10:
                ((waf) this.c).b.set(this.b);
                break;
            case 11:
                ((waf) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((dkb) this.c).c).set(this.b);
                break;
        }
    }

    @Override // de2
    public final void p() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = kh7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(qv7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + qv7.p(j, profileActivity.g1, false), z2).apply();
        if (c41.a(profileActivity)) {
            c41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override // fw9
    public final void q(MediaFormat mediaFormat) {
        ((su9) this.c).n(mediaFormat, true);
    }

    @Override // de2
    public final void r(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                j();
            }
            if (c41.a(profileActivity)) {
                c41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.a7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (c41.a(profileActivity)) {
            c41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.P3();
        profileActivity.b4(true);
    }

    @Override // y83
    public final int read(byte[] bArr, int i, int i2) {
        return ((bd3) this.c).read(bArr, i, i2);
    }

    @Override // fa4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((bd3) this.c).c(bArr, i, i2, false);
    }

    public final int s(int i) {
        oi2 oi2Var = (oi2) this.c;
        if (oi2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + oi2Var.s(i - 64);
    }

    public final void t() {
        if (((oi2) this.c) == null) {
            this.c = new oi2((byte) 0);
        }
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

    @Override // i83
    public final long u(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // i83
    public final g99 v(long j) {
        return new g99(((hj2) this.c).c[(int) j], r6.b[r7], null);
    }

    public final void w(uo7 uo7Var) {
        this.b++;
        Thread thread = new Thread(uo7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(uo7Var);
        thread.start();
    }

    public final boolean x(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        t();
        return ((oi2) this.c).x(i - 64);
    }

    public final void y(int i, boolean z) {
        if (i >= 64) {
            t();
            ((oi2) this.c).y(i - 64, z);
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
            t();
            ((oi2) this.c).y(0, z2);
        }
    }

    public final boolean z(int i) {
        if (i >= 64) {
            t();
            return ((oi2) this.c).z(i - 64);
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
            if (oi2Var.x(0)) {
                D(63);
            }
            ((oi2) this.c).z(0);
        }
        return z;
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
        q4f.f(bd3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ oi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
