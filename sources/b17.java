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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class b17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g17 b;

    public /* synthetic */ b17(g17 g17Var, byte b) {
        this.a = b;
        this.b = g17Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        g17 g17Var = this.b;
        switch (b) {
            case 0:
                Context context = g17Var.s;
                AccessibilityManager accessibilityManager = g17Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            g17Var.dismiss();
                            break;
                        }
                    } else {
                        jf4 jf4Var = g17Var.m0;
                        if (jf4Var != null && (playbackStateCompat = g17Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    jf4Var.L().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    jf4Var.L().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                jf4Var.L().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(b17.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (g17Var.r.g()) {
                        q27 q27Var = g17Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        q27Var.getClass();
                        q27.j(i2);
                    }
                    g17Var.dismiss();
                    break;
                }
                break;
            case 1:
                g17Var.dismiss();
                break;
            case 2:
                jf4 jf4Var2 = g17Var.m0;
                if (jf4Var2 != null && (sessionActivity = ((a) jf4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        g17Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = g17Var.y0;
                g17Var.y0 = !z;
                if (!z) {
                    g17Var.Y.setVisibility(0);
                }
                g17Var.E0 = g17Var.y0 ? g17Var.F0 : g17Var.G0;
                g17Var.t(true);
                break;
        }
    }
}
