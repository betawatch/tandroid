// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class uy6 implements IBinder.DeathRecipient {
    public final ss6 a = new ss6(this);
    public qc3 b;
    public ts6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ pp e;

    public uy6(pp ppVar, byte b) {
        this.d = b;
        this.e = ppVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        pp ppVar = this.e;
        switch (b) {
            case 0:
                xy6 xy6Var = (xy6) ppVar;
                xy6Var.m0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                xy6Var.r();
                xy6Var.q(false);
                break;
            default:
                sz6 sz6Var = (sz6) ppVar;
                sz6Var.c0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                sz6Var.f();
                sz6Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                xy6 xy6Var = (xy6) this.e;
                xy6Var.l0 = playbackStateCompat;
                xy6Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        pp ppVar = this.e;
        switch (b) {
            case 0:
                xy6 xy6Var = (xy6) ppVar;
                sp4 sp4Var = xy6Var.j0;
                if (sp4Var != null) {
                    sp4Var.g0(xy6Var.k0);
                    xy6Var.j0 = null;
                    break;
                }
                break;
            default:
                sz6 sz6Var = (sz6) ppVar;
                sp4 sp4Var2 = sz6Var.a0;
                if (sp4Var2 != null) {
                    sp4Var2.g0(sz6Var.b0);
                    sz6Var.a0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        qc3 qc3Var = this.b;
        if (qc3Var != null) {
            Message obtainMessage = qc3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            qc3 qc3Var = new qc3(this, handler.getLooper());
            this.b = qc3Var;
            qc3Var.b = true;
        } else {
            qc3 qc3Var2 = this.b;
            if (qc3Var2 != null) {
                qc3Var2.b = false;
                qc3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
