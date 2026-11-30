// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cw6 implements IBinder.DeathRecipient {
    public final zp6 a = new zp6(this);
    public ab3 b;
    public aq6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ dp e;

    public cw6(dp dpVar, byte b) {
        this.d = b;
        this.e = dpVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        dp dpVar = this.e;
        switch (b) {
            case 0:
                fw6 fw6Var = (fw6) dpVar;
                fw6Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                fw6Var.r();
                fw6Var.q(false);
                break;
            default:
                ax6 ax6Var = (ax6) dpVar;
                ax6Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                ax6Var.f();
                ax6Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                fw6 fw6Var = (fw6) this.e;
                fw6Var.l0 = playbackStateCompat;
                fw6Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        dp dpVar = this.e;
        switch (b) {
            case 0:
                fw6 fw6Var = (fw6) dpVar;
                rn4 rn4Var = fw6Var.j0;
                if (rn4Var != null) {
                    rn4Var.e0(fw6Var.k0);
                    fw6Var.j0 = null;
                    break;
                }
                break;
            default:
                ax6 ax6Var = (ax6) dpVar;
                rn4 rn4Var2 = ax6Var.a0;
                if (rn4Var2 != null) {
                    rn4Var2.e0(ax6Var.b0);
                    ax6Var.a0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        ab3 ab3Var = this.b;
        if (ab3Var != null) {
            Message obtainMessage = ab3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            ab3 ab3Var = new ab3(this, handler.getLooper());
            this.b = ab3Var;
            ab3Var.b = true;
        } else {
            ab3 ab3Var2 = this.b;
            if (ab3Var2 != null) {
                ab3Var2.b = false;
                ab3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
