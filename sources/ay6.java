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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ay6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy6 b;

    public /* synthetic */ ay6(fy6 fy6Var, byte b) {
        this.a = b;
        this.b = fy6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        fy6 fy6Var = this.b;
        switch (b) {
            case 0:
                Context context = fy6Var.s;
                AccessibilityManager accessibilityManager = fy6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            fy6Var.dismiss();
                            break;
                        }
                    } else {
                        ap4 ap4Var = fy6Var.j0;
                        if (ap4Var != null && (playbackStateCompat = fy6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    ap4Var.a0().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    ap4Var.a0().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                ap4Var.a0().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(ay6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (fy6Var.r.g()) {
                        pz6 pz6Var = fy6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        pz6Var.getClass();
                        pz6.j(i2);
                    }
                    fy6Var.dismiss();
                    break;
                }
                break;
            case 1:
                fy6Var.dismiss();
                break;
            case 2:
                ap4 ap4Var2 = fy6Var.j0;
                if (ap4Var2 != null && (sessionActivity = ((a) ap4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        fy6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = fy6Var.v0;
                fy6Var.v0 = !z;
                if (!z) {
                    fy6Var.V.setVisibility(0);
                }
                fy6Var.B0 = fy6Var.v0 ? fy6Var.C0 : fy6Var.D0;
                fy6Var.t(true);
                break;
        }
    }
}
