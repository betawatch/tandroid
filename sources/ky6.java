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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class ky6 {
    public final /* synthetic */ byte a;
    public final Object b;
    public boolean c;
    public WeakReference d;
    public final MediaSession.Callback e;
    public Handler f;

    public ky6(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new Object();
                this.e = new jy6(this, (byte) 1);
                this.d = new WeakReference(null);
                break;
            default:
                this.b = new Object();
                this.e = new jy6(this, (byte) 0);
                this.d = new WeakReference(null);
                break;
        }
    }

    private boolean j(Intent intent) {
        ny6 ny6Var;
        c1 c1Var;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT < 27) {
            synchronized (this.b) {
                ny6Var = (ny6) this.d.get();
                c1Var = (c1) this.f;
            }
            if (ny6Var != null && c1Var != null && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 0) {
                zz6 c = ny6Var.c();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    b(ny6Var, c1Var);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    b(ny6Var, c1Var);
                    return true;
                }
                if (!this.c) {
                    this.c = true;
                    c1Var.sendMessageDelayed(c1Var.obtainMessage(1, c), ViewConfiguration.getDoubleTapTimeout());
                    return true;
                }
                c1Var.removeMessages(1);
                this.c = false;
                hi8 hi8Var = ny6Var.g;
                if (((hi8Var == null ? 0L : hi8Var.e) & 32) != 0) {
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

    public final void a(ly6 ly6Var, Handler handler) {
        if (this.c) {
            this.c = false;
            handler.removeMessages(1);
            PlaybackStateCompat playbackStateCompat = ly6Var.f;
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

    public final void b(ny6 ny6Var, Handler handler) {
        if (this.c) {
            this.c = false;
            handler.removeMessages(1);
            hi8 hi8Var = ny6Var.g;
            long j = hi8Var == null ? 0L : hi8Var.e;
            boolean z = hi8Var != null && hi8Var.a == 3;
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

    public final void c0(ly6 ly6Var, Handler handler) {
        synchronized (this.b) {
            this.d = new WeakReference(ly6Var);
            c1 c1Var = (c1) this.f;
            if (c1Var != null) {
                c1Var.removeCallbacksAndMessages(null);
            }
            this.f = handler != null ? new c1((Object) this, handler.getLooper(), (byte) 12) : null;
        }
    }

    public final void d0(ny6 ny6Var, Handler handler) {
        synchronized (this.b) {
            this.d = new WeakReference(ny6Var);
            c1 c1Var = (c1) this.f;
            if (c1Var != null) {
                c1Var.removeCallbacksAndMessages(null);
            }
            this.f = new c1((Object) this, handler.getLooper(), (byte) 11);
        }
    }

    public boolean i(Intent intent) {
        ly6 ly6Var;
        c1 c1Var;
        KeyEvent keyEvent;
        switch (this.a) {
            case 0:
                return j(intent);
            default:
                if (Build.VERSION.SDK_INT >= 27) {
                    return false;
                }
                synchronized (this.b) {
                    ly6Var = (ly6) this.d.get();
                    c1Var = (c1) this.f;
                }
                if (ly6Var == null || c1Var == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
                    return false;
                }
                a07 c = ly6Var.c();
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 79 && keyCode != 85) {
                    a(ly6Var, c1Var);
                    return false;
                }
                if (keyEvent.getRepeatCount() != 0) {
                    a(ly6Var, c1Var);
                } else if (this.c) {
                    c1Var.removeMessages(1);
                    this.c = false;
                    PlaybackStateCompat playbackStateCompat = ly6Var.f;
                    if (((playbackStateCompat == null ? 0L : playbackStateCompat.e) & 32) != 0) {
                        S();
                    }
                } else {
                    this.c = true;
                    c1Var.sendMessageDelayed(c1Var.obtainMessage(1, c), ViewConfiguration.getDoubleTapTimeout());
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

    public void E(xt6 xt6Var) {
    }

    public void J(float f) {
    }

    public void K(g49 g49Var) {
    }

    public void L(g49 g49Var) {
    }

    public void c(xt6 xt6Var) {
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

    public void d(xt6 xt6Var, int i) {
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
