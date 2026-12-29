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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i27 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n27 b;

    public /* synthetic */ i27(n27 n27Var, byte b) {
        this.a = b;
        this.b = n27Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                Context context = n27Var.s;
                AccessibilityManager accessibilityManager = n27Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            n27Var.dismiss();
                            break;
                        }
                    } else {
                        kf4 kf4Var = n27Var.m0;
                        if (kf4Var != null && (playbackStateCompat = n27Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    kf4Var.L().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    kf4Var.L().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                kf4Var.L().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(i27.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (n27Var.r.g()) {
                        x37 x37Var = n27Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        x37Var.getClass();
                        x37.j(i2);
                    }
                    n27Var.dismiss();
                    break;
                }
                break;
            case 1:
                n27Var.dismiss();
                break;
            case 2:
                kf4 kf4Var2 = n27Var.m0;
                if (kf4Var2 != null && (sessionActivity = ((a) kf4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        n27Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = n27Var.y0;
                n27Var.y0 = !z;
                if (!z) {
                    n27Var.Y.setVisibility(0);
                }
                n27Var.E0 = n27Var.y0 ? n27Var.F0 : n27Var.G0;
                n27Var.t(true);
                break;
        }
    }
}
