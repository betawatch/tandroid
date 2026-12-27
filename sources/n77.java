// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n77 implements IBinder.DeathRecipient {
    public final n17 a = new n17(this);
    public wf3 b;
    public o17 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ cr e;

    public n77(cr crVar, byte b) {
        this.d = b;
        this.e = crVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        cr crVar = this.e;
        switch (b) {
            case 0:
                q77 q77Var = (q77) crVar;
                q77Var.p0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                q77Var.r();
                q77Var.q(false);
                break;
            default:
                l87 l87Var = (l87) crVar;
                l87Var.f0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                l87Var.f();
                l87Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                q77 q77Var = (q77) this.e;
                q77Var.o0 = playbackStateCompat;
                q77Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        cr crVar = this.e;
        switch (b) {
            case 0:
                q77 q77Var = (q77) crVar;
                si4 si4Var = q77Var.m0;
                if (si4Var != null) {
                    si4Var.D(q77Var.n0);
                    q77Var.m0 = null;
                    break;
                }
                break;
            default:
                l87 l87Var = (l87) crVar;
                si4 si4Var2 = l87Var.d0;
                if (si4Var2 != null) {
                    si4Var2.D(l87Var.e0);
                    l87Var.d0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        wf3 wf3Var = this.b;
        if (wf3Var != null) {
            Message obtainMessage = wf3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            wf3 wf3Var = new wf3(this, handler.getLooper());
            this.b = wf3Var;
            wf3Var.b = true;
        } else {
            wf3 wf3Var2 = this.b;
            if (wf3Var2 != null) {
                wf3Var2.b = false;
                wf3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
