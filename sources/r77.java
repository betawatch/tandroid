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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class r77 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w77 b;

    public /* synthetic */ r77(w77 w77Var, byte b) {
        this.a = b;
        this.b = w77Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        w77 w77Var = this.b;
        switch (b) {
            case 0:
                Context context = w77Var.s;
                AccessibilityManager accessibilityManager = w77Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            w77Var.dismiss();
                            break;
                        }
                    } else {
                        yi4 yi4Var = w77Var.m0;
                        if (yi4Var != null && (playbackStateCompat = w77Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    yi4Var.o().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    yi4Var.o().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                yi4Var.o().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(r77.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (w77Var.r.g()) {
                        g97 g97Var = w77Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        g97Var.getClass();
                        g97.j(i2);
                    }
                    w77Var.dismiss();
                    break;
                }
                break;
            case 1:
                w77Var.dismiss();
                break;
            case 2:
                yi4 yi4Var2 = w77Var.m0;
                if (yi4Var2 != null && (sessionActivity = ((a) yi4Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        w77Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = w77Var.y0;
                w77Var.y0 = !z;
                if (!z) {
                    w77Var.Y.setVisibility(0);
                }
                w77Var.E0 = w77Var.y0 ? w77Var.F0 : w77Var.G0;
                w77Var.t(true);
                break;
        }
    }
}
