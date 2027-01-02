// default package

import android.content.Context;
import android.media.AudioManager;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class gb6 implements fq7 {
    public static gb6 Q;
    public int H;
    public volatile boolean I;
    public volatile boolean J;
    public boolean L;
    public Runnable M;
    public Runnable N;
    public ArrayList O;
    public ArrayList P;
    public final i0d a;
    public final long b;
    public final int c;
    public final Context d;
    public final int e;
    public final j0c f;
    public final boolean h;
    public boolean n;
    public lwb s;
    public boolean x;
    public pwb y;
    public boolean r = false;
    public boolean w = false;
    public float K = 1.0f;

    public gb6(Context context, int i, i0d i0dVar, long j, int i2, boolean z, j0c j0cVar, boolean z2) {
        this.d = context;
        this.e = i;
        this.f = j0cVar;
        this.a = i0dVar;
        this.b = j;
        this.c = i2;
        this.h = z;
        this.n = z2;
        xc4.b("[LivePlayer] setup to call " + j0cVar.id);
        jq7.f(i).a(this, jq7.y2);
    }

    public static gb6 g(Context context, int i, i0d i0dVar, long j, int i2, boolean z, j0c j0cVar, boolean z2, boolean z3) {
        gb6 zp9Var;
        if (!z || z2) {
            zp9Var = new zp9(context, i, i0dVar, j, i2, z, j0cVar, z2, z3);
        } else {
            zp9Var = new fq9(context, i, i0dVar, j, i2, true, j0cVar, false);
            fq9.c0.add(zp9Var);
            AudioManager audioManager = (AudioManager) context.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        }
        zp9Var.n();
        return zp9Var;
    }

    public final void A() {
        this.M = null;
        if (this.w) {
            return;
        }
        z(a.o());
        rje rjeVar = new rje();
        rjeVar.call = this.f;
        int i = this.H;
        rjeVar.sources.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.e).sendRequest(rjeVar, new fb6(this, i, (byte) 0));
    }

    public final void B() {
        this.N = null;
        if (this.w) {
            return;
        }
        eke ekeVar = new eke();
        ekeVar.call = this.f;
        ConnectionsManager.getInstance(this.e).sendRequest(ekeVar, new db6(this, (byte) 1));
    }

    public final void C(boolean z) {
        if (this.w || this.r == z) {
            return;
        }
        if (this.n && z) {
            return;
        }
        this.r = z;
        jq7.f(this.e).k(jq7.H2, Long.valueOf(j()));
    }

    public final void E(boolean z) {
        if (this.w) {
            z = false;
        }
        if (this.L != z) {
            this.L = z;
            Runnable runnable = this.M;
            if (!z) {
                if (runnable != null) {
                    pm.r(runnable);
                    this.M = null;
                }
                Runnable runnable2 = this.N;
                if (runnable2 != null) {
                    pm.r(runnable2);
                    this.N = null;
                    return;
                }
                return;
            }
            if (runnable != null) {
                pm.r(runnable);
            }
            eb6 eb6Var = new eb6(this, (byte) 1);
            this.M = eb6Var;
            pm.i3(eb6Var, 4000L);
            Runnable runnable3 = this.N;
            if (runnable3 != null) {
                pm.r(runnable3);
            }
            eb6 eb6Var2 = new eb6(this, (byte) 2);
            this.N = eb6Var2;
            pm.i3(eb6Var2, o() ? 5000 : 20000);
        }
    }

    public final void F(float f) {
        bh8 bh8Var;
        float l = Utilities.l(f);
        kb6 kb6Var = kb6.H;
        if (kb6Var != null && kb6Var.b == this && (bh8Var = kb6Var.a) != null && bh8Var.f() && kb6Var.a.c != 0) {
            kb6 kb6Var2 = kb6.H;
            l = (kb6Var2 == null || !kb6Var2.y) ? 1.0f : 0.0f;
        }
        xc4.b("setVolume(" + l + ")");
        if (Math.abs(l - this.K) >= 0.01f) {
            this.K = l;
            if (this.w) {
                return;
            }
            a();
        }
    }

    public final void G() {
        q7d q7dVar = new q7d();
        int i = this.e;
        q7dVar.peer = rd7.w1(i).C1(this.b);
        l0d l0dVar = new l0d();
        q7dVar.story = l0dVar;
        l0dVar.id = this.c;
        rd7.w1(i).S1().b0(q7dVar);
        h();
    }

    public abstract void a();

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    public abstract void d();

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.y2) {
            long longValue = ((Long) objArr[0]).longValue();
            lwb lwbVar = (lwb) objArr[1];
            if (this.b == longValue) {
                dj0.a(this.s, lwbVar);
                this.s = lwbVar;
                jq7.f(this.e).k(jq7.H2, Long.valueOf(lwbVar.id));
            }
        }
    }

    public final boolean e() {
        if (this.s == null || o()) {
            return false;
        }
        return !this.s.messages_enabled;
    }

    public final void h() {
        if (this.w) {
            return;
        }
        this.w = true;
        E(false);
        int i = this.e;
        jq7.f(i).n(this, jq7.y2);
        xc4.b("[LivePlayer] destroyed");
        if (this.x) {
            pke pkeVar = new pke();
            pkeVar.call = this.f;
            pkeVar.source = this.H;
            ConnectionsManager.getInstance(i).sendRequest(pkeVar, new db6(this, (byte) 3));
        }
        t();
        if (Q == this) {
            Q = null;
            jq7.f(i).k(jq7.H2, Long.valueOf(j()));
        }
    }

    public final boolean i(j0c j0cVar) {
        j0c j0cVar2 = this.f;
        return j0cVar2 == j0cVar || j0cVar2.id == j0cVar.id;
    }

    public final long j() {
        lwb lwbVar = this.s;
        if (lwbVar != null) {
            return lwbVar.id;
        }
        j0c j0cVar = this.f;
        if (j0cVar != null) {
            return j0cVar.id;
        }
        return 0L;
    }

    public final int k() {
        lwb lwbVar = this.s;
        return (lwbVar == null || (lwbVar.flags & 16) == 0) ? ConnectionsManager.DEFAULT_DATACENTER_ID : lwbVar.stream_dc_id;
    }

    public final ylc l() {
        lwb lwbVar = this.s;
        if (lwbVar == null) {
            return null;
        }
        return lwbVar.default_send_as;
    }

    public final long m() {
        lwb lwbVar = this.s;
        if (lwbVar == null) {
            return 0L;
        }
        return lwbVar.send_paid_messages_stars;
    }

    public void n() {
        if (this.w) {
            return;
        }
        int nextInt = (Utilities.b.nextInt() & ConnectionsManager.DEFAULT_DATACENTER_ID) | 1;
        s(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": " + nextInt + ", \"ssrc-groups\": []}");
    }

    public final boolean o() {
        lwb lwbVar = this.s;
        if (lwbVar != null && lwbVar.creator) {
            return true;
        }
        long j = this.b;
        int i = this.e;
        return j >= 0 ? yhf.h(i).e() == j : lc2.w(14, rd7.w1(i).O0(Long.valueOf(-j)));
    }

    public final boolean p() {
        return !this.w && this.r;
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return false;
    }

    public final void s(int i, String str) {
        this.H = i;
        this.I = true;
        nke nkeVar = new nke();
        boolean z = !this.n;
        nkeVar.muted = z;
        nkeVar.video_stopped = z;
        nkeVar.call = this.f;
        vpb vpbVar = new vpb();
        nkeVar.params = vpbVar;
        vpbVar.data = str;
        b3c b3cVar = new b3c();
        nkeVar.join_as = b3cVar;
        b3cVar.user_id = yhf.h(l5.a(this.e).a).e();
        ConnectionsManager.getInstance(this.e).sendRequest(nkeVar, new fb6(this, i, (byte) 1));
    }

    public abstract void t();

    public abstract void x();

    public abstract void y(vpb vpbVar, boolean z);

    public abstract void z(boolean z);

    public void H() {
    }

    public void f() {
    }

    public void u() {
    }

    public void v() {
    }

    public void D(boolean z) {
    }

    public void w(bvb bvbVar) {
    }
}
