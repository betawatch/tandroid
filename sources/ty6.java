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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ty6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yy6 b;

    public /* synthetic */ ty6(yy6 yy6Var, byte b) {
        this.a = b;
        this.b = yy6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        yy6 yy6Var = this.b;
        switch (b) {
            case 0:
                Context context = yy6Var.s;
                AccessibilityManager accessibilityManager = yy6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            yy6Var.dismiss();
                            break;
                        }
                    } else {
                        tp4 tp4Var = yy6Var.j0;
                        if (tp4Var != null && (playbackStateCompat = yy6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    tp4Var.a0().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    tp4Var.a0().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                tp4Var.a0().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(ty6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (yy6Var.r.g()) {
                        i07 i07Var = yy6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        i07Var.getClass();
                        i07.j(i2);
                    }
                    yy6Var.dismiss();
                    break;
                }
                break;
            case 1:
                yy6Var.dismiss();
                break;
            case 2:
                tp4 tp4Var2 = yy6Var.j0;
                if (tp4Var2 != null && (sessionActivity = ((a) tp4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        yy6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = yy6Var.v0;
                yy6Var.v0 = !z;
                if (!z) {
                    yy6Var.V.setVisibility(0);
                }
                yy6Var.B0 = yy6Var.v0 ? yy6Var.C0 : yy6Var.D0;
                yy6Var.t(true);
                break;
        }
    }
}
