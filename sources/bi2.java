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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class bi2 implements p73, qd2, hu9, m94, n94, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public bi2(byte b) {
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

    @Override // p73
    public final d79 A(long j) {
        return new d79(((ui2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // n94
    public final void B() {
        ((n94) this.c).B();
    }

    public final void C(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            t();
            ((bi2) this.c).C(i - 64);
        }
    }

    @Override // p73
    public final long K(long j, long j2) {
        ui2 ui2Var = (ui2) this.c;
        return jhc.f(ui2Var.e, j + this.b, true);
    }

    @Override // p73
    public final boolean U() {
        return true;
    }

    @Override // p73
    public final long Z() {
        return 0L;
    }

    public final void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        bi2 bi2Var = (bi2) this.c;
        if (bi2Var != null) {
            bi2Var.a(i - 64);
        }
    }

    @Override // m94
    public final void b(int i, int i2, byte[] bArr) {
        ((ic3) this.c).d(bArr, i, i2, false);
    }

    @Override // p73
    public final long b0(long j) {
        return ((ui2) this.c).a;
    }

    @Override // m94
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((ic3) this.c).c(bArr, 0, i2, z);
    }

    @Override // n94
    public final a7c c0(int i, int i2) {
        return ((n94) this.c).c0(i, i2);
    }

    @Override // m94
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((ic3) this.c).d(bArr, i, i2, z);
    }

    @Override // m94
    public final long e() {
        return ((ic3) this.c).e() - this.b;
    }

    @Override // p73
    public final long f(long j) {
        return ((ui2) this.c).e[(int) j] - this.b;
    }

    @Override // n94
    public final void f0(t3a t3aVar) {
        ((n94) this.c).f0(new d5b(this, t3aVar, t3aVar));
    }

    @Override // m94
    public final void g(int i) {
        ((ic3) this.c).a(i, false);
    }

    @Override // p73
    public final long g0(long j, long j2) {
        return ((ui2) this.c).a;
    }

    @Override // m94
    public final long getLength() {
        return ((ic3) this.c).c - this.b;
    }

    @Override // m94
    public final long getPosition() {
        return ((ic3) this.c).d - this.b;
    }

    @Override // qd2
    public final void h() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        c5c c5cVar = new c5c(bundle);
        c5cVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        c5cVar.e = profileActivity.n5;
        profileActivity.presentFragment(c5cVar);
    }

    @Override // qd2
    public final void i() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            p31.A(profileActivity, z, null).j();
        }
        profileActivity.O3();
        profileActivity.a4(true);
    }

    @Override // p73
    public final long j(long j, long j2) {
        return ((ui2) this.c).d[(int) j];
    }

    @Override // m94
    public final void k() {
        ((ic3) this.c).f = 0;
    }

    @Override // p73
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override // hu9
    public final void m(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((ws9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // m94
    public final void n(int i) {
        ((ic3) this.c).l(i, false);
    }

    @Override // qd2
    public final void o() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = sw6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new rz8(k, profileActivity.A0));
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 9:
                int statusCode = exc instanceof zn ? ((zn) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((oe9) ((gs9) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((fkd) it.next()).b(j, statusCode, null);
                }
                break;
            case 10:
                ((h8f) this.c).b.set(this.b);
                break;
            case 11:
                ((h8f) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((pob) this.c).c).set(this.b);
                break;
        }
    }

    @Override // qd2
    public final void p() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = fg7.s1(i).X3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(ot7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + ot7.p(j, profileActivity.g1, false), z2).apply();
        if (p31.a(profileActivity)) {
            p31.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override // hu9
    public final void q(MediaFormat mediaFormat) {
        ((ws9) this.c).n(mediaFormat, true);
    }

    @Override // qd2
    public final void r(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                i();
            }
            if (p31.a(profileActivity)) {
                p31.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.Z6;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (p31.a(profileActivity)) {
            p31.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.O3();
        profileActivity.a4(true);
    }

    @Override // f83
    public final int read(byte[] bArr, int i, int i2) {
        return ((ic3) this.c).read(bArr, i, i2);
    }

    @Override // m94
    public final void readFully(byte[] bArr, int i, int i2) {
        ((ic3) this.c).c(bArr, i, i2, false);
    }

    public final int s(int i) {
        bi2 bi2Var = (bi2) this.c;
        if (bi2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + bi2Var.s(i - 64);
    }

    public final void t() {
        if (((bi2) this.c) == null) {
            this.c = new bi2((byte) 0);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((bi2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((bi2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public final void u(tn7 tn7Var) {
        this.b++;
        Thread thread = new Thread(tn7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(tn7Var);
        thread.start();
    }

    @Override // p73
    public final long v(long j, long j2) {
        return -9223372036854775807L;
    }

    public final boolean w(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        t();
        return ((bi2) this.c).w(i - 64);
    }

    public final void x(int i, boolean z) {
        if (i >= 64) {
            t();
            ((bi2) this.c).x(i - 64, z);
            return;
        }
        long j = this.b;
        boolean z2 = (Long.MIN_VALUE & j) != 0;
        long j2 = (1 << i) - 1;
        this.b = (j & j2) | ((j & (~j2)) << 1);
        if (z) {
            C(i);
        } else {
            a(i);
        }
        if (z2 || ((bi2) this.c) != null) {
            t();
            ((bi2) this.c).x(0, z2);
        }
    }

    public final boolean y(int i) {
        if (i >= 64) {
            t();
            return ((bi2) this.c).y(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        bi2 bi2Var = (bi2) this.c;
        if (bi2Var != null) {
            if (bi2Var.w(0)) {
                C(63);
            }
            ((bi2) this.c).y(0);
        }
        return z;
    }

    public final void z() {
        this.b = 0L;
        bi2 bi2Var = (bi2) this.c;
        if (bi2Var != null) {
            bi2Var.z();
        }
    }

    @Override // qd2
    public final void dismiss() {
    }

    public /* synthetic */ bi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public bi2(ic3 ic3Var, long j) {
        this.a = (byte) 7;
        this.c = ic3Var;
        x1f.f(ic3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ bi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
