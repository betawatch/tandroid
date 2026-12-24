// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class i27 implements IBinder.DeathRecipient {
    public final fw6 a = new fw6(this);
    public hd3 b;
    public gw6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ dq e;

    public i27(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                l27 l27Var = (l27) dqVar;
                l27Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                l27Var.r();
                l27Var.q(false);
                break;
            default:
                g37 g37Var = (g37) dqVar;
                g37Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                g37Var.f();
                g37Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                l27 l27Var = (l27) this.e;
                l27Var.l0 = playbackStateCompat;
                l27Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                l27 l27Var = (l27) dqVar;
                xq4 xq4Var = l27Var.j0;
                if (xq4Var != null) {
                    xq4Var.o0(l27Var.k0);
                    l27Var.j0 = null;
                    break;
                }
                break;
            default:
                g37 g37Var = (g37) dqVar;
                xq4 xq4Var2 = g37Var.a0;
                if (xq4Var2 != null) {
                    xq4Var2.o0(g37Var.b0);
                    g37Var.a0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        hd3 hd3Var = this.b;
        if (hd3Var != null) {
            Message obtainMessage = hd3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            hd3 hd3Var = new hd3(this, handler.getLooper());
            this.b = hd3Var;
            hd3Var.b = true;
        } else {
            hd3 hd3Var2 = this.b;
            if (hd3Var2 != null) {
                hd3Var2.b = false;
                hd3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
