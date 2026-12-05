// default package

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.media.AudioDeviceInfo;
import android.view.KeyEvent;
import j$.util.Objects;
import java.util.concurrent.Executor;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ik extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ik(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        byte b = 2;
        switch (this.a) {
            case 0:
                jk jkVar = (jk) this.b;
                jkVar.c.execute(new hk(jkVar, (byte) 2));
                break;
            case 1:
                ((lp) this.b).k();
                break;
            case 2:
                u00 u00Var = (u00) this.b;
                if (!isInitialStickyBroadcast()) {
                    u00Var.n(r00.b(context, intent, (o00) u00Var.w, (AudioDeviceInfo) u00Var.s, u00Var.m()));
                    break;
                }
                break;
            case 3:
                bp1 bp1Var = new bp1(this, (byte) 23);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    bp1Var.run();
                    break;
                } else {
                    ((c52) this.b).K.postDelayed(bp1Var, 1000L);
                    break;
                }
            case 4:
                ((os3) this.b).g();
                break;
            case 5:
                if (e21.a) {
                    ef4.b("file system changed");
                }
                xc5 xc5Var = new xc5(this, (byte) 15);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    xc5Var.run();
                    break;
                } else {
                    pl.f3(xc5Var, 1000L);
                    break;
                }
            case 6:
                pl.e3(new yw5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 11));
                break;
            case 7:
                a.d.post(new ka6(this, (byte) 6));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((xy6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = jqe.a(intent)) != null) {
                    ((gt6) ((yi4) ((y27) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((vx2) this.b).b).execute(new mj7(this, context, b));
                break;
            case 11:
                ((wg3) this.b).c();
                break;
            case 12:
                try {
                    ((IntentSender) this.b).sendIntent(context, 0, null, null, null);
                    break;
                } catch (IntentSender.SendIntentException unused) {
                    return;
                }
            default:
                if ("org.telegram.utils.pip.ACTION".equals(intent.getAction())) {
                    hob hobVar = (hob) this.b;
                    zk8 zk8Var = hobVar.f;
                    if (zk8Var == null) {
                        zk8Var = hobVar.e;
                    }
                    if (zk8Var != null) {
                        zk8Var.a.D0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
