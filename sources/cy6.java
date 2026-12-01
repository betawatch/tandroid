// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class cy6 implements IBinder.DeathRecipient {
    public final as6 a = new as6(this);
    public xb3 b;
    public bs6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ cp e;

    public cy6(cp cpVar, byte b) {
        this.d = b;
        this.e = cpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        cp cpVar = this.e;
        switch (b) {
            case 0:
                fy6 fy6Var = (fy6) cpVar;
                fy6Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                fy6Var.r();
                fy6Var.q(false);
                break;
            default:
                az6 az6Var = (az6) cpVar;
                az6Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                az6Var.f();
                az6Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                fy6 fy6Var = (fy6) this.e;
                fy6Var.l0 = playbackStateCompat;
                fy6Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        cp cpVar = this.e;
        switch (b) {
            case 0:
                fy6 fy6Var = (fy6) cpVar;
                ap4 ap4Var = fy6Var.j0;
                if (ap4Var != null) {
                    ap4Var.g0(fy6Var.k0);
                    fy6Var.j0 = null;
                    break;
                }
                break;
            default:
                az6 az6Var = (az6) cpVar;
                ap4 ap4Var2 = az6Var.a0;
                if (ap4Var2 != null) {
                    ap4Var2.g0(az6Var.b0);
                    az6Var.a0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        xb3 xb3Var = this.b;
        if (xb3Var != null) {
            Message obtainMessage = xb3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            xb3 xb3Var = new xb3(this, handler.getLooper());
            this.b = xb3Var;
            xb3Var.b = true;
        } else {
            xb3 xb3Var2 = this.b;
            if (xb3Var2 != null) {
                xb3Var2.b = false;
                xb3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
