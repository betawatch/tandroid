// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class mz6 implements IBinder.DeathRecipient {
    public final kt6 a = new kt6(this);
    public vc3 b;
    public lt6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ vp e;

    public mz6(vp vpVar, byte b) {
        this.d = b;
        this.e = vpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        vp vpVar = this.e;
        switch (b) {
            case 0:
                pz6 pz6Var = (pz6) vpVar;
                pz6Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                pz6Var.r();
                pz6Var.q(false);
                break;
            default:
                k07 k07Var = (k07) vpVar;
                k07Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                k07Var.f();
                k07Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                pz6 pz6Var = (pz6) this.e;
                pz6Var.l0 = playbackStateCompat;
                pz6Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        vp vpVar = this.e;
        switch (b) {
            case 0:
                pz6 pz6Var = (pz6) vpVar;
                et4 et4Var = pz6Var.j0;
                if (et4Var != null) {
                    et4Var.T(pz6Var.k0);
                    pz6Var.j0 = null;
                    break;
                }
                break;
            default:
                k07 k07Var = (k07) vpVar;
                et4 et4Var2 = k07Var.a0;
                if (et4Var2 != null) {
                    et4Var2.T(k07Var.b0);
                    k07Var.a0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        vc3 vc3Var = this.b;
        if (vc3Var != null) {
            Message obtainMessage = vc3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            vc3 vc3Var = new vc3(this, handler.getLooper());
            this.b = vc3Var;
            vc3Var.b = true;
        } else {
            vc3 vc3Var2 = this.b;
            if (vc3Var2 != null) {
                vc3Var2.b = false;
                vc3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
