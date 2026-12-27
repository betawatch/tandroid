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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class l77 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q77 b;

    public /* synthetic */ l77(q77 q77Var, byte b) {
        this.a = b;
        this.b = q77Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        q77 q77Var = this.b;
        switch (b) {
            case 0:
                Context context = q77Var.s;
                AccessibilityManager accessibilityManager = q77Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            q77Var.dismiss();
                            break;
                        }
                    } else {
                        si4 si4Var = q77Var.m0;
                        if (si4Var != null && (playbackStateCompat = q77Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    si4Var.o().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    si4Var.o().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                si4Var.o().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(l77.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (q77Var.r.g()) {
                        z87 z87Var = q77Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        z87Var.getClass();
                        z87.j(i2);
                    }
                    q77Var.dismiss();
                    break;
                }
                break;
            case 1:
                q77Var.dismiss();
                break;
            case 2:
                si4 si4Var2 = q77Var.m0;
                if (si4Var2 != null && (sessionActivity = ((a) si4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        q77Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = q77Var.y0;
                q77Var.y0 = !z;
                if (!z) {
                    q77Var.Y.setVisibility(0);
                }
                q77Var.E0 = q77Var.y0 ? q77Var.F0 : q77Var.G0;
                q77Var.t(true);
                break;
        }
    }
}
