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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class g27 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l27 b;

    public /* synthetic */ g27(l27 l27Var, byte b) {
        this.a = b;
        this.b = l27Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        l27 l27Var = this.b;
        switch (b) {
            case 0:
                Context context = l27Var.s;
                AccessibilityManager accessibilityManager = l27Var.E0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            l27Var.dismiss();
                            break;
                        }
                    } else {
                        xq4 xq4Var = l27Var.j0;
                        if (xq4Var != null && (playbackStateCompat = l27Var.l0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    xq4Var.f0().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    xq4Var.f0().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                xq4Var.f0().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(g27.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (l27Var.r.g()) {
                        u37 u37Var = l27Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        u37Var.getClass();
                        u37.j(i2);
                    }
                    l27Var.dismiss();
                    break;
                }
                break;
            case 1:
                l27Var.dismiss();
                break;
            case 2:
                xq4 xq4Var2 = l27Var.j0;
                if (xq4Var2 != null && (sessionActivity = ((a) xq4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        l27Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = l27Var.v0;
                l27Var.v0 = !z;
                if (!z) {
                    l27Var.V.setVisibility(0);
                }
                l27Var.B0 = l27Var.v0 ? l27Var.C0 : l27Var.D0;
                l27Var.t(true);
                break;
        }
    }
}
