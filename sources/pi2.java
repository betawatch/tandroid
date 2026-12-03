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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pi2 implements j83, ee2, yu9, ga4, ha4, OnFailureListener {
    public final /* synthetic */ byte a;
    public long b;
    public Object c;

    public pi2(byte b) {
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
            return ((pi2) this.c).A(i - 64);
        }
        long j = 1 << i;
        long j2 = this.b;
        boolean z = (j2 & j) != 0;
        long j3 = j2 & (~j);
        this.b = j3;
        long j4 = j - 1;
        this.b = (j3 & j4) | Long.rotateRight(j3 & (~j4), 1);
        pi2 pi2Var = (pi2) this.c;
        if (pi2Var != null) {
            if (pi2Var.y(0)) {
                D(63);
            }
            ((pi2) this.c).A(0);
        }
        return z;
    }

    @Override // ha4
    public final void B() {
        ((ha4) this.c).B();
    }

    public final void C() {
        this.b = 0L;
        pi2 pi2Var = (pi2) this.c;
        if (pi2Var != null) {
            pi2Var.C();
        }
    }

    public final void D(int i) {
        if (i < 64) {
            this.b |= 1 << i;
        } else {
            u();
            ((pi2) this.c).D(i - 64);
        }
    }

    @Override // j83
    public final boolean H() {
        return true;
    }

    @Override // j83
    public final long Q() {
        return 0L;
    }

    @Override // j83
    public final long W(long j) {
        return ((ij2) this.c).a;
    }

    @Override // j83
    public final long Y(long j, long j2) {
        return ((ij2) this.c).a;
    }

    public final void a(int i) {
        if (i < 64) {
            this.b &= ~(1 << i);
            return;
        }
        pi2 pi2Var = (pi2) this.c;
        if (pi2Var != null) {
            pi2Var.a(i - 64);
        }
    }

    @Override // ga4
    public final void b(int i, int i2, byte[] bArr) {
        ((cd3) this.c).d(bArr, i, i2, false);
    }

    @Override // ga4
    public final boolean c(byte[] bArr, int i, int i2, boolean z) {
        return ((cd3) this.c).c(bArr, 0, i2, z);
    }

    @Override // ga4
    public final boolean d(byte[] bArr, int i, int i2, boolean z) {
        return ((cd3) this.c).d(bArr, i, i2, z);
    }

    @Override // ga4
    public final long e() {
        return ((cd3) this.c).e() - this.b;
    }

    @Override // ha4
    public final v7c e0(int i, int i2) {
        return ((ha4) this.c).e0(i, i2);
    }

    @Override // j83
    public final long f(long j) {
        return ((ij2) this.c).e[(int) j] - this.b;
    }

    @Override // ga4
    public final void g(int i) {
        ((cd3) this.c).a(i, false);
    }

    @Override // ga4
    public final long getLength() {
        return ((cd3) this.c).c - this.b;
    }

    @Override // ga4
    public final long getPosition() {
        return ((cd3) this.c).d - this.b;
    }

    @Override // ga4
    public final void h() {
        ((cd3) this.c).f = 0;
    }

    @Override // ee2
    public final void i() {
        Bundle bundle = new Bundle();
        bundle.putLong("dialog_id", this.b);
        x5c x5cVar = new x5c(bundle);
        x5cVar.d = new ArrayList();
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        x5cVar.e = profileActivity.n5;
        profileActivity.presentFragment(x5cVar);
    }

    @Override // ee2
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

    @Override // j83
    public final long k(long j, long j2) {
        return ((ij2) this.c).d[(int) j];
    }

    @Override // j83
    public final long l(long j, long j2) {
        return 0L;
    }

    @Override // yu9
    public final void m(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ((nt9) this.c).q(true, byteBuffer, bufferInfo, -this.b);
    }

    @Override // ha4
    public final void m0(k4a k4aVar) {
        ((ha4) this.c).m0(new x5b(this, k4aVar, k4aVar));
    }

    @Override // ga4
    public final void n(int i) {
        ((cd3) this.c).l(i, false);
    }

    @Override // j83
    public final long o(long j, long j2) {
        return -9223372036854775807L;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        switch (this.a) {
            case 9:
                int statusCode = exc instanceof oo ? ((oo) exc).getStatusCode() : 13;
                long j = this.b;
                Iterator it = ((ff9) ((ys9) this.c).d).c.d.iterator();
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
                ((AtomicLong) ((qib) this.c).c).set(this.b);
                break;
        }
    }

    @Override // ee2
    public final void p() {
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        long j = this.b;
        if (j != 0) {
            Bundle k = x07.k(j, "dialog_id");
            k.putLong("topic_id", profileActivity.g1);
            profileActivity.presentFragment(new k09(k, profileActivity.A0));
        }
    }

    @Override // ee2
    public final void q() {
        int i;
        ProfileActivity profileActivity = (ProfileActivity) this.c;
        i = ((e) profileActivity).currentAccount;
        SharedPreferences sharedPreferences = ah7.s1(i).Z3;
        StringBuilder sb = new StringBuilder("sound_enabled_");
        long j = this.b;
        sb.append(fu7.p(j, profileActivity.g1, false));
        boolean z = sharedPreferences.getBoolean(sb.toString(), true);
        boolean z2 = !z;
        sharedPreferences.edit().putBoolean("sound_enabled_" + fu7.p(j, profileActivity.g1, false), z2).apply();
        if (c41.a(profileActivity)) {
            c41.S(z ? 1 : 0, profileActivity.A0, profileActivity).j();
        }
    }

    @Override // yu9
    public final void r(MediaFormat mediaFormat) {
        ((nt9) this.c).n(mediaFormat, true);
    }

    @Override // z83
    public final int read(byte[] bArr, int i, int i2) {
        return ((cd3) this.c).read(bArr, i, i2);
    }

    @Override // ga4
    public final void readFully(byte[] bArr, int i, int i2) {
        ((cd3) this.c).c(bArr, i, i2, false);
    }

    @Override // ee2
    public final void s(int i) {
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

    public final int t(int i) {
        pi2 pi2Var = (pi2) this.c;
        if (pi2Var == null) {
            long j = this.b;
            return i >= 64 ? Long.bitCount(j) : Long.bitCount(j & ((1 << i) - 1));
        }
        if (i < 64) {
            return Long.bitCount(this.b & ((1 << i) - 1));
        }
        return Long.bitCount(this.b) + pi2Var.t(i - 64);
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (((pi2) this.c) == null) {
                    return Long.toBinaryString(this.b);
                }
                return ((pi2) this.c).toString() + "xx" + Long.toBinaryString(this.b);
            default:
                return super.toString();
        }
    }

    public final void u() {
        if (((pi2) this.c) == null) {
            this.c = new pi2((byte) 0);
        }
    }

    @Override // j83
    public final x79 v(long j) {
        return new x79(((ij2) this.c).c[(int) j], r6.b[r7], null);
    }

    @Override // j83
    public final long w(long j, long j2) {
        ij2 ij2Var = (ij2) this.c;
        return hic.f(ij2Var.e, j + this.b, true);
    }

    public final void x(jo7 jo7Var) {
        this.b++;
        Thread thread = new Thread(jo7Var);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.b + ")");
        ((List) this.c).add(jo7Var);
        thread.start();
    }

    public final boolean y(int i) {
        if (i < 64) {
            return (this.b & (1 << i)) != 0;
        }
        u();
        return ((pi2) this.c).y(i - 64);
    }

    public final void z(int i, boolean z) {
        if (i >= 64) {
            u();
            ((pi2) this.c).z(i - 64, z);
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
        if (z2 || ((pi2) this.c) != null) {
            u();
            ((pi2) this.c).z(0, z2);
        }
    }

    @Override // ee2
    public final void dismiss() {
    }

    public /* synthetic */ pi2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    public pi2(cd3 cd3Var, long j) {
        this.a = (byte) 7;
        this.c = cd3Var;
        v2f.f(cd3Var.d >= j);
        this.b = j;
    }

    public /* synthetic */ pi2(long j, Object obj, byte b) {
        this.a = b;
        this.b = j;
        this.c = obj;
    }
}
