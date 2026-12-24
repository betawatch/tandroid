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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class g87 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l87 b;

    public /* synthetic */ g87(l87 l87Var, byte b) {
        this.a = b;
        this.b = l87Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        l87 l87Var = this.b;
        switch (b) {
            case 0:
                Context context = l87Var.s;
                AccessibilityManager accessibilityManager = l87Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            l87Var.dismiss();
                            break;
                        }
                    } else {
                        aj4 aj4Var = l87Var.m0;
                        if (aj4Var != null && (playbackStateCompat = l87Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    aj4Var.o().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    aj4Var.o().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                aj4Var.o().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(g87.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (l87Var.r.g()) {
                        v97 v97Var = l87Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        v97Var.getClass();
                        v97.j(i2);
                    }
                    l87Var.dismiss();
                    break;
                }
                break;
            case 1:
                l87Var.dismiss();
                break;
            case 2:
                aj4 aj4Var2 = l87Var.m0;
                if (aj4Var2 != null && (sessionActivity = ((a) aj4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        l87Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = l87Var.y0;
                l87Var.y0 = !z;
                if (!z) {
                    l87Var.Y.setVisibility(0);
                }
                l87Var.E0 = l87Var.y0 ? l87Var.F0 : l87Var.G0;
                l87Var.t(true);
                break;
        }
    }
}
