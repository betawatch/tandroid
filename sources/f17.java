// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class f17 implements IBinder.DeathRecipient {
    public final ev6 a = new ev6(this);
    public md3 b;
    public fv6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ dq e;

    public f17(dq dqVar, byte b) {
        this.d = b;
        this.e = dqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        dq dqVar = this.e;
        switch (b) {
            case 0:
                i17 i17Var = (i17) dqVar;
                i17Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                i17Var.r();
                i17Var.q(false);
                break;
            default:
                d27 d27Var = (d27) dqVar;
                d27Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                d27Var.f();
                d27Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                i17 i17Var = (i17) this.e;
                i17Var.l0 = playbackStateCompat;
                i17Var.q(false);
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
                i17 i17Var = (i17) dqVar;
                yt4 yt4Var = i17Var.j0;
                if (yt4Var != null) {
                    yt4Var.l0(i17Var.k0);
                    i17Var.j0 = null;
                    break;
                }
                break;
            default:
                d27 d27Var = (d27) dqVar;
                yt4 yt4Var2 = d27Var.a0;
                if (yt4Var2 != null) {
                    yt4Var2.l0(d27Var.b0);
                    d27Var.a0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        md3 md3Var = this.b;
        if (md3Var != null) {
            Message obtainMessage = md3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            md3 md3Var = new md3(this, handler.getLooper());
            this.b = md3Var;
            md3Var.b = true;
        } else {
            md3 md3Var2 = this.b;
            if (md3Var2 != null) {
                md3Var2.b = false;
                md3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
