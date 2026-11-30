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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class aw6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw6 b;

    public /* synthetic */ aw6(fw6 fw6Var, byte b) {
        this.a = b;
        this.b = fw6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        fw6 fw6Var = this.b;
        switch (b) {
            case 0:
                Context context = fw6Var.s;
                AccessibilityManager accessibilityManager = fw6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            fw6Var.dismiss();
                            break;
                        }
                    } else {
                        rn4 rn4Var = fw6Var.j0;
                        if (rn4Var != null && (playbackStateCompat = fw6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    rn4Var.Y().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    rn4Var.Y().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                rn4Var.Y().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(aw6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (fw6Var.r.g()) {
                        px6 px6Var = fw6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        px6Var.getClass();
                        px6.j(i2);
                    }
                    fw6Var.dismiss();
                    break;
                }
                break;
            case 1:
                fw6Var.dismiss();
                break;
            case 2:
                rn4 rn4Var2 = fw6Var.j0;
                if (rn4Var2 != null && (sessionActivity = ((a) rn4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        fw6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = fw6Var.v0;
                fw6Var.v0 = !z;
                if (!z) {
                    fw6Var.V.setVisibility(0);
                }
                fw6Var.B0 = fw6Var.v0 ? fw6Var.C0 : fw6Var.D0;
                fw6Var.t(true);
                break;
        }
    }
}
