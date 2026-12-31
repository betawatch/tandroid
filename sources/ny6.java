// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ny6 implements IBinder.DeathRecipient {
    public final ms6 a = new ms6(this);
    public mb3 b;
    public ns6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ rq e;

    public ny6(rq rqVar, byte b) {
        this.d = b;
        this.e = rqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        rq rqVar = this.e;
        switch (b) {
            case 0:
                qy6 qy6Var = (qy6) rqVar;
                qy6Var.p0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                qy6Var.r();
                qy6Var.q(false);
                break;
            default:
                lz6 lz6Var = (lz6) rqVar;
                lz6Var.f0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                lz6Var.f();
                lz6Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                qy6 qy6Var = (qy6) this.e;
                qy6Var.o0 = playbackStateCompat;
                qy6Var.q(false);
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
                qy6 qy6Var = (qy6) rqVar;
                nw3 nw3Var = qy6Var.m0;
                if (nw3Var != null) {
                    nw3Var.d0(qy6Var.n0);
                    qy6Var.m0 = null;
                    break;
                }
                break;
            default:
                lz6 lz6Var = (lz6) rqVar;
                nw3 nw3Var2 = lz6Var.d0;
                if (nw3Var2 != null) {
                    nw3Var2.d0(lz6Var.e0);
                    lz6Var.d0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        mb3 mb3Var = this.b;
        if (mb3Var != null) {
            Message obtainMessage = mb3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            mb3 mb3Var = new mb3(this, handler.getLooper());
            this.b = mb3Var;
            mb3Var.b = true;
        } else {
            mb3 mb3Var2 = this.b;
            if (mb3Var2 != null) {
                mb3Var2.b = false;
                mb3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
