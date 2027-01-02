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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dw6 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw6 b;

    public /* synthetic */ dw6(iw6 iw6Var, byte b) {
        this.a = b;
        this.b = iw6Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        PlaybackStateCompat playbackStateCompat;
        PendingIntent sessionActivity;
        byte b = this.a;
        int i = 0;
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                Context context = iw6Var.s;
                AccessibilityManager accessibilityManager = iw6Var.H0;
                int id = view.getId();
                if (id != 16908313 && id != 16908314) {
                    if (id != R.id.mr_control_playback_ctrl) {
                        if (id == R.id.mr_close) {
                            iw6Var.dismiss();
                            break;
                        }
                    } else {
                        cu3 cu3Var = iw6Var.m0;
                        if (cu3Var != null && (playbackStateCompat = iw6Var.o0) != null) {
                            if (playbackStateCompat.a == 3) {
                                long j = playbackStateCompat.e;
                                if ((514 & j) != 0) {
                                    cu3Var.y().a.pause();
                                    i = R.string.mr_controller_pause;
                                } else if ((j & 1) != 0) {
                                    cu3Var.y().a.stop();
                                    i = R.string.mr_controller_stop;
                                }
                            } else if ((playbackStateCompat.e & 516) != 0) {
                                cu3Var.y().a.play();
                                i = R.string.mr_controller_play;
                            }
                            if (accessibilityManager != null && accessibilityManager.isEnabled() && i != 0) {
                                AccessibilityEvent obtain = AccessibilityEvent.obtain(TLObject.FLAG_14);
                                obtain.setPackageName(context.getPackageName());
                                obtain.setClassName(dw6.class.getName());
                                obtain.getText().add(context.getString(i));
                                accessibilityManager.sendAccessibilityEvent(obtain);
                                break;
                            }
                        }
                    }
                } else {
                    if (iw6Var.r.g()) {
                        sx6 sx6Var = iw6Var.h;
                        int i2 = id == 16908313 ? 2 : 1;
                        sx6Var.getClass();
                        sx6.j(i2);
                    }
                    iw6Var.dismiss();
                    break;
                }
                break;
            case 1:
                iw6Var.dismiss();
                break;
            case 2:
                cu3 cu3Var2 = iw6Var.m0;
                if (cu3Var2 != null && (sessionActivity = ((a) cu3Var2.b).a.getSessionActivity()) != null) {
                    try {
                        sessionActivity.send();
                        iw6Var.dismiss();
                        break;
                    } catch (PendingIntent.CanceledException unused) {
                        Log.e("MediaRouteCtrlDialog", sessionActivity + " was not sent, it had been canceled.");
                        return;
                    }
                }
                break;
            default:
                boolean z = iw6Var.y0;
                iw6Var.y0 = !z;
                if (!z) {
                    iw6Var.Y.setVisibility(0);
                }
                iw6Var.E0 = iw6Var.y0 ? iw6Var.F0 : iw6Var.G0;
                iw6Var.t(true);
                break;
        }
    }
}
