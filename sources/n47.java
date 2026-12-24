// default package

import android.content.Intent;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class n47 {
    public final /* synthetic */ byte a;
    public final Object b;
    public boolean c;
    public WeakReference d;
    public final MediaSession.Callback e;
    public Handler f;

    public n47(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new Object();
                this.e = new m47(this, (byte) 1);
                this.d = new WeakReference(null);
                break;
            default:
                this.b = new Object();
                this.e = new m47(this, (byte) 0);
                this.d = new WeakReference(null);
                break;
        }
    }

    private boolean j(Intent intent) {
        q47 q47Var;
        d1 d1Var;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.b) {
                q47Var = (q47) this.d.get();
                d1Var = (d1) this.f;
            }
            if (q47Var != null && d1Var != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                a67 c = q47Var.c();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    b(q47Var, d1Var);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    b(q47Var, d1Var);
                    return true;
                }
                if (!this.c) {
                    this.c = true;
                    d1Var.sendMessageDelayed(d1Var.obtainMessage(1, c), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                d1Var.removeMessages(1);
                this.c = false;
                fq8 fq8Var = q47Var.g;
                if (((fq8Var == null ? 0L : fq8Var.e) & 32) != 0) {
                    S();
                }
                return true;
            }
        }
        return false;
    }

    public void A(String str, Bundle bundle) {
        byte b = this.a;
    }

    public void G(long j) {
        byte b = this.a;
    }

    public void M(int i) {
        byte b = this.a;
    }

    public void P(int i) {
        byte b = this.a;
    }

    public void S() {
        byte b = this.a;
    }

    public void V() {
        byte b = this.a;
    }

    public void Y(long j) {
        byte b = this.a;
    }

    public final void a(o47 o47Var, Handler handler) {
        if (this.c) {
            this.c = false;
            handler.removeMessages(1);
            PlaybackStateCompat playbackStateCompat = o47Var.f;
            long j = playbackStateCompat == null ? 0L : playbackStateCompat.e;
            boolean z = playbackStateCompat != null && playbackStateCompat.a == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z) {
                if (z3) {
                    k();
                }
            } else if (z2) {
                n();
            }
        }
    }

    public final void b(q47 q47Var, Handler handler) {
        if (this.c) {
            this.c = false;
            handler.removeMessages(1);
            fq8 fq8Var = q47Var.g;
            long j = fq8Var == null ? 0L : fq8Var.e;
            boolean z = fq8Var != null && fq8Var.a == 3;
            boolean z2 = (516 & j) != 0;
            boolean z3 = (j & 514) != 0;
            if (z) {
                if (z3) {
                    k();
                }
            } else if (z2) {
                n();
            }
        }
    }

    public final void c0(o47 o47Var, Handler handler) {
        synchronized (this.b) {
            this.d = new WeakReference(o47Var);
            d1 d1Var = (d1) this.f;
            if (d1Var != null) {
                d1Var.removeCallbacksAndMessages(null);
            }
            this.f = handler != null ? new d1((Object) this, handler.getLooper(), (byte) 12) : null;
        }
    }

    public final void d0(q47 q47Var, Handler handler) {
        synchronized (this.b) {
            this.d = new WeakReference(q47Var);
            d1 d1Var = (d1) this.f;
            if (d1Var != null) {
                d1Var.removeCallbacksAndMessages(null);
            }
            this.f = new d1((Object) this, handler.getLooper(), (byte) 11);
        }
    }

    public boolean i(Intent intent) {
        o47 o47Var;
        d1 d1Var;
        KeyEvent keyEvent;
        switch (this.a) {
            case 0:
                return j(intent);
            default:
                if (Build.VERSION.SDK_INT >= 27) {
                    return false;
                }
                synchronized (this.b) {
                    o47Var = (o47) this.d.get();
                    d1Var = (d1) this.f;
                }
                if (o47Var == null || d1Var == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                    return false;
                }
                b67 c = o47Var.c();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    a(o47Var, d1Var);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    a(o47Var, d1Var);
                } else if (this.c) {
                    d1Var.removeMessages(1);
                    this.c = false;
                    PlaybackStateCompat playbackStateCompat = o47Var.f;
                    if (((playbackStateCompat == null ? 0L : playbackStateCompat.e) & 32) != 0) {
                        S();
                    }
                } else {
                    this.c = true;
                    d1Var.sendMessageDelayed(d1Var.obtainMessage(1, c), ViewConfiguration.getDoubleTapTimeout());
                }
                return true;
        }
    }

    public void k() {
        byte b = this.a;
    }

    public void n() {
        byte b = this.a;
    }

    public void q(String str, Bundle bundle) {
        byte b = this.a;
    }

    public void x(String str, Bundle bundle) {
        byte b = this.a;
    }

    private void T() {
    }

    private void U() {
    }

    private void W() {
    }

    private void X() {
    }

    private void l() {
    }

    private void m() {
    }

    private void o() {
    }

    private void p() {
    }

    public void F() {
    }

    public void b0() {
    }

    public void h() {
    }

    public void w() {
    }

    private void H(long j) {
    }

    private void I(long j) {
    }

    private void N(int i) {
    }

    private void O(int i) {
    }

    private void Q(int i) {
    }

    private void R(int i) {
    }

    private void Z(long j) {
    }

    private void a0(long j) {
    }

    public void E(xz6 xz6Var) {
    }

    public void J(float f) {
    }

    public void K(vd9 vd9Var) {
    }

    public void L(vd9 vd9Var) {
    }

    public void c(xz6 xz6Var) {
    }

    public void f(String str) {
    }

    public void t(String str) {
    }

    private void B(String str, Bundle bundle) {
    }

    private void C(String str, Bundle bundle) {
    }

    private void r(String str, Bundle bundle) {
    }

    private void s(String str, Bundle bundle) {
    }

    private void y(String str, Bundle bundle) {
    }

    private void z(String str, Bundle bundle) {
    }

    public void D(Uri uri, Bundle bundle) {
    }

    public void d(xz6 xz6Var, int i) {
    }

    public void g(String str, Bundle bundle) {
    }

    public void u(String str, Bundle bundle) {
    }

    public void v(Uri uri, Bundle bundle) {
    }

    public void e(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}
