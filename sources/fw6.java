// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fw6 implements IBinder.DeathRecipient {
    public final dq6 a = new dq6(this);
    public ha3 b;
    public eq6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ rq e;

    public fw6(rq rqVar, byte b) {
        this.d = b;
        this.e = rqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        rq rqVar = this.e;
        switch (b) {
            case 0:
                iw6 iw6Var = (iw6) rqVar;
                iw6Var.p0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                iw6Var.r();
                iw6Var.q(false);
                break;
            default:
                dx6 dx6Var = (dx6) rqVar;
                dx6Var.f0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                dx6Var.f();
                dx6Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                iw6 iw6Var = (iw6) this.e;
                iw6Var.o0 = playbackStateCompat;
                iw6Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        rq rqVar = this.e;
        switch (b) {
            case 0:
                iw6 iw6Var = (iw6) rqVar;
                cu3 cu3Var = iw6Var.m0;
                if (cu3Var != null) {
                    cu3Var.S(iw6Var.n0);
                    iw6Var.m0 = null;
                    break;
                }
                break;
            default:
                dx6 dx6Var = (dx6) rqVar;
                cu3 cu3Var2 = dx6Var.d0;
                if (cu3Var2 != null) {
                    cu3Var2.S(dx6Var.e0);
                    dx6Var.d0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        ha3 ha3Var = this.b;
        if (ha3Var != null) {
            Message obtainMessage = ha3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            ha3 ha3Var = new ha3(this, handler.getLooper());
            this.b = ha3Var;
            ha3Var.b = true;
        } else {
            ha3 ha3Var2 = this.b;
            if (ha3Var2 != null) {
                ha3Var2.b = false;
                ha3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
