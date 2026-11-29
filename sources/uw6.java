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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class uw6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw6 b;

    public /* synthetic */ uw6(zw6 zw6Var, byte b) {
        this.a = b;
        this.b = zw6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        zw6 zw6Var = this.b;
        switch (b) {
            case 0:
                Context context = zw6Var.s;
                AccessibilityManager accessibilityManager = zw6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            zw6Var.dismiss();
                            break;
                        }
                    } else {
                        do4 do4Var = zw6Var.j0;
                        if (do4Var != null && (playbackStateCompat = zw6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    do4Var.a0().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    do4Var.a0().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                do4Var.a0().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(uw6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (zw6Var.r.g()) {
                        iy6 iy6Var = zw6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        iy6Var.getClass();
                        iy6.j(i2);
                    }
                    zw6Var.dismiss();
                    break;
                }
                break;
            case 1:
                zw6Var.dismiss();
                break;
            case 2:
                do4 do4Var2 = zw6Var.j0;
                if (do4Var2 != null && (sessionActivity = ((a) do4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        zw6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = zw6Var.v0;
                zw6Var.v0 = !z;
                if (!z) {
                    zw6Var.V.setVisibility(0);
                }
                zw6Var.B0 = zw6Var.v0 ? zw6Var.C0 : zw6Var.D0;
                zw6Var.t(true);
                break;
        }
    }
}
