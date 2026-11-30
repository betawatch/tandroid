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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cx6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx6 b;

    public /* synthetic */ cx6(hx6 hx6Var, byte b) {
        this.a = b;
        this.b = hx6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        hx6 hx6Var = this.b;
        switch (b) {
            case 0:
                Context context = hx6Var.s;
                AccessibilityManager accessibilityManager = hx6Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            hx6Var.dismiss();
                            break;
                        }
                    } else {
                        wn4 wn4Var = hx6Var.j0;
                        if (wn4Var != null && (playbackStateCompat = hx6Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    wn4Var.Y().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    wn4Var.Y().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                wn4Var.Y().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(cx6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (hx6Var.r.g()) {
                        qy6 qy6Var = hx6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        qy6Var.getClass();
                        qy6.j(i2);
                    }
                    hx6Var.dismiss();
                    break;
                }
                break;
            case 1:
                hx6Var.dismiss();
                break;
            case 2:
                wn4 wn4Var2 = hx6Var.j0;
                if (wn4Var2 != null && (sessionActivity = ((a) wn4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        hx6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = hx6Var.v0;
                hx6Var.v0 = !z;
                if (!z) {
                    hx6Var.V.setVisibility(0);
                }
                hx6Var.B0 = hx6Var.v0 ? hx6Var.C0 : hx6Var.D0;
                hx6Var.t(true);
                break;
        }
    }
}
