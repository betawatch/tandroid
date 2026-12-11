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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d07 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i07 b;

    public /* synthetic */ d07(i07 i07Var, byte b) {
        this.a = b;
        this.b = i07Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        i07 i07Var = this.b;
        switch (b) {
            case 0:
                Context context = i07Var.s;
                AccessibilityManager accessibilityManager = i07Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            i07Var.dismiss();
                            break;
                        }
                    } else {
                        it4 it4Var = i07Var.j0;
                        if (it4Var != null && (playbackStateCompat = i07Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    it4Var.D().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    it4Var.D().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                it4Var.D().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(d07.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (i07Var.r.g()) {
                        r17 r17Var = i07Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        r17Var.getClass();
                        r17.j(i2);
                    }
                    i07Var.dismiss();
                    break;
                }
                break;
            case 1:
                i07Var.dismiss();
                break;
            case 2:
                it4 it4Var2 = i07Var.j0;
                if (it4Var2 != null && (sessionActivity = ((a) it4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        i07Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = i07Var.v0;
                i07Var.v0 = !z;
                if (!z) {
                    i07Var.V.setVisibility(0);
                }
                i07Var.B0 = i07Var.v0 ? i07Var.C0 : i07Var.D0;
                i07Var.t(true);
                break;
        }
    }
}
