// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class by6 implements IBinder.DeathRecipient {
    public final zr6 a = new zr6(this);
    public xb3 b;
    public as6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ cp e;

    public by6(cp cpVar, byte b) {
        this.d = b;
        this.e = cpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        cp cpVar = this.e;
        switch (b) {
            case 0:
                ey6 ey6Var = (ey6) cpVar;
                ey6Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                ey6Var.r();
                ey6Var.q(false);
                break;
            default:
                zy6 zy6Var = (zy6) cpVar;
                zy6Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                zy6Var.f();
                zy6Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                ey6 ey6Var = (ey6) this.e;
                ey6Var.l0 = playbackStateCompat;
                ey6Var.q(false);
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
                ey6 ey6Var = (ey6) cpVar;
                zo4 zo4Var = ey6Var.j0;
                if (zo4Var != null) {
                    zo4Var.g0(ey6Var.k0);
                    ey6Var.j0 = null;
                    break;
                }
                break;
            default:
                zy6 zy6Var = (zy6) cpVar;
                zo4 zo4Var2 = zy6Var.a0;
                if (zo4Var2 != null) {
                    zo4Var2.g0(zy6Var.b0);
                    zy6Var.a0 = null;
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
