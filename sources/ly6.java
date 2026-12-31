// default package

import android.app.PendingIntent;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.a;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ly6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy6 b;

    public /* synthetic */ ly6(qy6 qy6Var, byte b) {
        this.a = b;
        this.b = qy6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                Context context = qy6Var.s;
                AccessibilityManager accessibilityManager = qy6Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            qy6Var.dismiss();
                            break;
                        }
                    } else {
                        nw3 nw3Var = qy6Var.m0;
                        if (nw3Var != null && (playbackStateCompat = qy6Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    nw3Var.P().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    nw3Var.P().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                nw3Var.P().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(ly6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (qy6Var.r.g()) {
                        zz6 zz6Var = qy6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        zz6Var.getClass();
                        zz6.j(i2);
                    }
                    qy6Var.dismiss();
                    break;
                }
                break;
            case 1:
                qy6Var.dismiss();
                break;
            case 2:
                nw3 nw3Var2 = qy6Var.m0;
                if (nw3Var2 != null && (sessionActivity = ((a) nw3Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        qy6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = qy6Var.y0;
                qy6Var.y0 = !z;
                if (!z) {
                    qy6Var.Y.setVisibility(0);
                }
                qy6Var.E0 = qy6Var.y0 ? qy6Var.F0 : qy6Var.G0;
                qy6Var.t(true);
                break;
        }
    }
}
