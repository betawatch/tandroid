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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sy6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy6 b;

    public /* synthetic */ sy6(xy6 xy6Var, byte b) {
        this.a = b;
        this.b = xy6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        xy6 xy6Var = this.b;
        switch (b) {
            case 0:
                Context context = xy6Var.s;
                AccessibilityManager accessibilityManager = xy6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            xy6Var.dismiss();
                            break;
                        }
                    } else {
                        sp4 sp4Var = xy6Var.j0;
                        if (sp4Var != null && (playbackStateCompat = xy6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    sp4Var.a0().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    sp4Var.a0().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                sp4Var.a0().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(sy6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (xy6Var.r.g()) {
                        h07 h07Var = xy6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        h07Var.getClass();
                        h07.j(i2);
                    }
                    xy6Var.dismiss();
                    break;
                }
                break;
            case 1:
                xy6Var.dismiss();
                break;
            case 2:
                sp4 sp4Var2 = xy6Var.j0;
                if (sp4Var2 != null && (sessionActivity = ((a) sp4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        xy6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = xy6Var.v0;
                xy6Var.v0 = !z;
                if (!z) {
                    xy6Var.V.setVisibility(0);
                }
                xy6Var.B0 = xy6Var.v0 ? xy6Var.C0 : xy6Var.D0;
                xy6Var.t(true);
                break;
        }
    }
}
