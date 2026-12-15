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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                AccessibilityManager accessibilityManager = g17Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            g17Var.dismiss();
                            break;
                        }
                    } else {
                        yt4 yt4Var = g17Var.j0;
                        if (yt4Var != null && (playbackStateCompat = g17Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    yt4Var.M().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    yt4Var.M().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                yt4Var.M().a.play();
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
                        p27 p27Var = g17Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        p27Var.getClass();
                        p27.j(i2);
                    }
                    g17Var.dismiss();
                    break;
                }
                break;
            case 1:
                g17Var.dismiss();
                break;
            case 2:
                yt4 yt4Var2 = g17Var.j0;
                if (yt4Var2 != null && (sessionActivity = ((a) yt4Var2.b).a.getSessionActivity()) != null) {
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
                boolean z = g17Var.v0;
                g17Var.v0 = !z;
                if (!z) {
                    g17Var.V.setVisibility(0);
                }
                g17Var.B0 = g17Var.v0 ? g17Var.C0 : g17Var.D0;
                g17Var.t(true);
                break;
        }
    }
}
