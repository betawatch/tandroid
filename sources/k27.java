// default package

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k27 implements IBinder.DeathRecipient {
    public final kw6 a = new kw6(this);
    public bd3 b;
    public lw6 c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ pq e;

    public k27(pq pqVar, byte b) {
        this.d = b;
        this.e = pqVar;
    }

    public final void a(MediaMetadataCompat mediaMetadataCompat) {
        byte b = this.d;
        pq pqVar = this.e;
        switch (b) {
            case 0:
                n27 n27Var = (n27) pqVar;
                n27Var.p0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                n27Var.r();
                n27Var.q(false);
                break;
            default:
                i37 i37Var = (i37) pqVar;
                i37Var.f0 = mediaMetadataCompat != null ? mediaMetadataCompat.a() : null;
                i37Var.f();
                i37Var.k();
                break;
        }
    }

    public final void b(PlaybackStateCompat playbackStateCompat) {
        switch (this.d) {
            case 0:
                n27 n27Var = (n27) this.e;
                n27Var.o0 = playbackStateCompat;
                n27Var.q(false);
                break;
        }
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        e(8, null, null);
    }

    public final void d() {
        byte b = this.d;
        pq pqVar = this.e;
        switch (b) {
            case 0:
                n27 n27Var = (n27) pqVar;
                kf4 kf4Var = n27Var.m0;
                if (kf4Var != null) {
                    kf4Var.W(n27Var.n0);
                    n27Var.m0 = null;
                    break;
                }
                break;
            default:
                i37 i37Var = (i37) pqVar;
                kf4 kf4Var2 = i37Var.d0;
                if (kf4Var2 != null) {
                    kf4Var2.W(i37Var.e0);
                    i37Var.d0 = null;
                    break;
                }
                break;
        }
    }

    public final void e(int i, Object obj, Bundle bundle) {
        bd3 bd3Var = this.b;
        if (bd3Var != null) {
            Message obtainMessage = bd3Var.obtainMessage(i, obj);
            obtainMessage.setData(bundle);
            obtainMessage.sendToTarget();
        }
    }

    public final void f(Handler handler) {
        if (handler != null) {
            bd3 bd3Var = new bd3(this, handler.getLooper());
            this.b = bd3Var;
            bd3Var.b = true;
        } else {
            bd3 bd3Var2 = this.b;
            if (bd3Var2 != null) {
                bd3Var2.b = false;
                bd3Var2.removeCallbacksAndMessages(null);
                this.b = null;
            }
        }
    }

    public final void c(PlaybackStateCompat playbackStateCompat) {
    }
}
