// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class i87 implements IBinder.DeathRecipient {
    public final i27 a = new i27(this);
    public fg3 b;
    public j27 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ er e;

    public i87(er erVar, byte b) {
        this.d = b;
        this.e = erVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        er erVar = this.e;
        switch (b) {
            case 0:
                l87 l87Var = (l87) erVar;
                l87Var.p0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                l87Var.r();
                l87Var.q(false);
                break;
            default:
                g97 g97Var = (g97) erVar;
                g97Var.f0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                g97Var.f();
                g97Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                l87 l87Var = (l87) this.e;
                l87Var.o0 = playbackStateCompat;
                l87Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        er erVar = this.e;
        switch (b) {
            case 0:
                l87 l87Var = (l87) erVar;
                aj4 aj4Var = l87Var.m0;
                if (aj4Var != null) {
                    aj4Var.G(l87Var.n0);
                    l87Var.m0 = null;
                    break;
                }
                break;
            default:
                g97 g97Var = (g97) erVar;
                aj4 aj4Var2 = g97Var.d0;
                if (aj4Var2 != null) {
                    aj4Var2.G(g97Var.e0);
                    g97Var.d0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        fg3 fg3Var = this.b;
        if (fg3Var != null) {
            Message obtainMessage = fg3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            fg3 fg3Var = new fg3(this, handler.getLooper());
            this.b = fg3Var;
            fg3Var.b = true;
        } else {
            fg3 fg3Var2 = this.b;
            if (fg3Var2 != null) {
                fg3Var2.b = false;
                fg3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
