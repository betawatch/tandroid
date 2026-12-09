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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class p07 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u07 b;

    public /* synthetic */ p07(u07 u07Var, byte b) {
        this.a = b;
        this.b = u07Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        u07 u07Var = this.b;
        switch (b) {
            case 0:
                Context context = u07Var.s;
                AccessibilityManager accessibilityManager = u07Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            u07Var.dismiss();
                            break;
                        }
                    } else {
                        kt4 kt4Var = u07Var.j0;
                        if (kt4Var != null && (playbackStateCompat = u07Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    kt4Var.D().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    kt4Var.D().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                kt4Var.D().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(p07.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (u07Var.r.g()) {
                        d27 d27Var = u07Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        d27Var.getClass();
                        d27.j(i2);
                    }
                    u07Var.dismiss();
                    break;
                }
                break;
            case 1:
                u07Var.dismiss();
                break;
            case 2:
                kt4 kt4Var2 = u07Var.j0;
                if (kt4Var2 != null && (sessionActivity = ((a) kt4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        u07Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = u07Var.v0;
                u07Var.v0 = !z;
                if (!z) {
                    u07Var.V.setVisibility(0);
                }
                u07Var.B0 = u07Var.v0 ? u07Var.C0 : u07Var.D0;
                u07Var.t(true);
                break;
        }
    }
}
