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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f17 b;

    public /* synthetic */ a17(f17 f17Var, byte b) {
        this.a = b;
        this.b = f17Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        f17 f17Var = this.b;
        switch (b) {
            case 0:
                Context context = f17Var.s;
                AccessibilityManager accessibilityManager = f17Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            f17Var.dismiss();
                            break;
                        }
                    } else {
                        xt4 xt4Var = f17Var.j0;
                        if (xt4Var != null && (playbackStateCompat = f17Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    xt4Var.M().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    xt4Var.M().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                xt4Var.M().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(a17.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (f17Var.r.g()) {
                        o27 o27Var = f17Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        o27Var.getClass();
                        o27.j(i2);
                    }
                    f17Var.dismiss();
                    break;
                }
                break;
            case 1:
                f17Var.dismiss();
                break;
            case 2:
                xt4 xt4Var2 = f17Var.j0;
                if (xt4Var2 != null && (sessionActivity = ((a) xt4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        f17Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = f17Var.v0;
                f17Var.v0 = !z;
                if (!z) {
                    f17Var.V.setVisibility(0);
                }
                f17Var.B0 = f17Var.v0 ? f17Var.C0 : f17Var.D0;
                f17Var.t(true);
                break;
        }
    }
}
