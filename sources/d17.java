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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d17 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i17 b;

    public /* synthetic */ d17(i17 i17Var, byte b) {
        this.a = b;
        this.b = i17Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        i17 i17Var = this.b;
        switch (b) {
            case 0:
                Context context = i17Var.s;
                AccessibilityManager accessibilityManager = i17Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            i17Var.dismiss();
                            break;
                        }
                    } else {
                        yt4 yt4Var = i17Var.j0;
                        if (yt4Var != null && (playbackStateCompat = i17Var.l0) != null) {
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
                                obtain.setClassName(d17.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (i17Var.r.g()) {
                        r27 r27Var = i17Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        r27Var.getClass();
                        r27.j(i2);
                    }
                    i17Var.dismiss();
                    break;
                }
                break;
            case 1:
                i17Var.dismiss();
                break;
            case 2:
                yt4 yt4Var2 = i17Var.j0;
                if (yt4Var2 != null && (sessionActivity = ((a) yt4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        i17Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = i17Var.v0;
                i17Var.v0 = !z;
                if (!z) {
                    i17Var.V.setVisibility(0);
                }
                i17Var.B0 = i17Var.v0 ? i17Var.C0 : i17Var.D0;
                i17Var.t(true);
                break;
        }
    }
}
