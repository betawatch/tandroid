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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ez6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz6 b;

    public /* synthetic */ ez6(jz6 jz6Var, byte b) {
        this.a = b;
        this.b = jz6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        jz6 jz6Var = this.b;
        switch (b) {
            case 0:
                Context context = jz6Var.s;
                AccessibilityManager accessibilityManager = jz6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            jz6Var.dismiss();
                            break;
                        }
                    } else {
                        cq4 cq4Var = jz6Var.j0;
                        if (cq4Var != null && (playbackStateCompat = jz6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    cq4Var.a0().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    cq4Var.a0().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                cq4Var.a0().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(ez6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (jz6Var.r.g()) {
                        t07 t07Var = jz6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        t07Var.getClass();
                        t07.j(i2);
                    }
                    jz6Var.dismiss();
                    break;
                }
                break;
            case 1:
                jz6Var.dismiss();
                break;
            case 2:
                cq4 cq4Var2 = jz6Var.j0;
                if (cq4Var2 != null && (sessionActivity = ((a) cq4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        jz6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = jz6Var.v0;
                jz6Var.v0 = !z;
                if (!z) {
                    jz6Var.V.setVisibility(0);
                }
                jz6Var.B0 = jz6Var.v0 ? jz6Var.C0 : jz6Var.D0;
                jz6Var.t(true);
                break;
        }
    }
}
