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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ti2 implements n83, ie2, qw9, ja4, ka4, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public ti2(byte b) {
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
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var != null) {
            ti2Var.A();
        }
    }

    @Override // ka4
    public final void B() {
        ((ka4) this.c).B();
    }

    public final void C(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            v();
            ((ti2) this.c).C(i - 64);
        }
    }

    @Override // n83
    public final long D(long j, long j2) {
        mj2 mj2Var = (mj2) this.c;
        return dkc.f(mj2Var.e, j + this.b, true);
    }

    @Override // n83
    public final boolean N() {
        return true;
    }

    @Override // n83
    public final long S() {
        return 0L;
    }

    @Override // n83
    public final long V(long j) {
        return ((mj2) this.c).a;
    }

    @Override // n83
    public final long W(long j, long j2) {
        return ((mj2) this.c).a;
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

    @Override // ka4
    public final p9c a0(int i, int i2) {
        return ((ka4) this.c).a0(i, i2);
    }

    @Override // ja4
    public final void b(int i, int i2, byte[] bArr) {
        ((hd3) this.c).d(bArr, i, i2, false);
    }

    @Override // ja4
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((hd3) this.c).c(bArr, 0, i2, z);
    }

    @Override // ja4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((hd3) this.c).d(bArr, i, i2, z);
    }

    @Override // n83
    public final long e(long j) {
        return ((mj2) this.c).e[(int) j] - this.b;
    }

    @Override // ja4
    public final long f() {
        return ((hd3) this.c).f() - this.b;
    }

    @Override // ja4
    public final void g(int i) {
        ((hd3) this.c).a(i, false);
    }

    @Override // ja4
    public final long getLength() {
        return ((hd3) this.c).c - this.b;
    }

    @Override // ja4
    public final long getPosition() {
        return ((hd3) this.c).d - this.b;
    }

    @Override // ie2
    public final void h() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        r7c r7cVar = new r7c(bundle);
        r7cVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        r7cVar.e = profileActivity.n5;
        profileActivity.presentFragment(r7cVar);
    }

    @Override // ie2
    public final void i() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        boolean z = !profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null);
        profileActivity.getNotificationsController().G(this.b, profileActivity.g1, z);
        if (profileActivity.fragmentView != null) {
            h41.A(profileActivity, z, null).j();
        }
        profileActivity.Z3();
        profileActivity.l4(true);
    }

    @Override // ja4
    public final void j() {
        ((hd3) this.c).f = 0;
    }

    @Override // n83
    public final long k(long j, long j2) {
        return ((mj2) this.c).d[(int) j];
    }

    @Override // qw9
    public final void l(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((dv9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // ka4
    public final void l0(c6a c6aVar) {
        ((ka4) this.c).l0(new u7b(this, c6aVar, c6aVar));
    }

    @Override // ie2
    public final void m() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = ez6.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new a29(k, profileActivity.A0));
        }
    }

    @Override // ja4
    public final void n(int i) {
        ((hd3) this.c).l(i, false);
    }

    @Override // ie2
    public final void o() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = qh7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(xv7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + xv7.p(j, profileActivity.g1, false), z2).apply();
        if (h41.a(profileActivity)) {
            h41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 9:
                int statusCode = exc instanceof to ? ((to) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((vg9) ((ou9) this.c).d).c.d.iterator();
                while (it.hasNext()) {
                    ((and) it.next()).b(j, statusCode, null);
                }
                break;
            case 10:
                ((cbf) this.c).b.set(this.b);
                break;
            case 11:
                ((cbf) this.c).b.set(this.b);
                break;
            default:
                ((AtomicLong) ((bec) this.c).c).set(this.b);
                break;
        }
    }

    @Override // n83
    public final long p(long j, long j2) {
        return 0L;
    }

    @Override // qw9
    public final void q(MediaFormat mediaFormat) {
        ((dv9) this.c).n(mediaFormat, true);
    }

    @Override // ie2
    public final void r(int i) {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        if (i == 0) {
            if (profileActivity.getMessagesController().p2(this.b, profileActivity.g1, null)) {
                i();
            }
            if (h41.a(profileActivity)) {
                h41.z(profileActivity, 4, i, profileActivity.A0).j();
                return;
            }
            return;
        }
        RectF rectF = ProfileActivity.s7;
        profileActivity.getNotificationsController().H(this.b, i, profileActivity.g1);
        if (h41.a(profileActivity)) {
            h41.z(profileActivity, 5, i, profileActivity.A0).j();
        }
        profileActivity.Z3();
        profileActivity.l4(true);
    }

    @Override // d93
    public final int read(byte[] bArr, int i, int i2) {
        return ((hd3) this.c).read(bArr, i, i2);
    }

    @Override // ja4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((hd3) this.c).c(bArr, i, i2, false);
    }

    public final int s(int i) {
        ti2 ti2Var = (ti2) this.c;
        if (ti2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + ti2Var.s(i - 64);
    }

    @Override // n83
    public final long t(long j, long j2) {
        return -9223372036854775807L;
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

    @Override // n83
    public final p99 u(long j) {
        return new p99(((mj2) this.c).c[(int) j], r6.b[r7], null);
    }

    public final void v() {
        if (((ti2) this.c) == null) {
            this.c = new ti2((byte) 0);
        }
    }

    public final void w(ap7 ap7Var) {
        this.b++;
        Thread thread = new Thread(ap7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(ap7Var);
        thread.start();
    }

    public final boolean x(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        v();
        return ((ti2) this.c).x(i - 64);
    }

    public final void y(int i, boolean z) {
        if (i >= 64) {
            v();
            ((ti2) this.c).y(i - 64, z);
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
        if (z2 || ((ti2) this.c) != null) {
            v();
            ((ti2) this.c).y(0, z2);
        }
    }

    public final boolean z(int i) {
        if (i >= 64) {
            v();
            return ((ti2) this.c).z(i - 64);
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
            if (ti2Var.x(0)) {
                C(63);
            }
            ((ti2) this.c).z(0);
        }
        return z;
    }

    @Override // ie2
    public final void dismiss() {
    }

    public /* synthetic */ ti2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public ti2(hd3 hd3Var, long j) {
        this.a = (byte) 7;
        this.c = hd3Var;
        u4f.f(hd3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ ti2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
