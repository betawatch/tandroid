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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hk extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        switch (this.a) {
            case 0:
                ik ikVar = (ik) this.b;
                ikVar.c.execute(new gk(ikVar, (byte) 2));
                break;
            case 1:
                ((kp) this.b).k();
                break;
            case 2:
                t00 t00Var = (t00) this.b;
                if (!isInitialStickyBroadcast()) {
                    t00Var.n(q00.b(context, intent, (n00) t00Var.w, (AudioDeviceInfo) t00Var.s, t00Var.m()));
                    break;
                }
                break;
            case 3:
                ap1 ap1Var = new ap1(this, (byte) 23);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ap1Var.run();
                    break;
                } else {
                    ((c52) this.b).K.postDelayed(ap1Var, 1000L);
                    break;
                }
            case 4:
                ((ms3) this.b).g();
                break;
            case 5:
                if (d21.a) {
                    ue4.b("file system changed");
                }
                qc5 qc5Var = new qc5(this, (byte) 14);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    qc5Var.run();
                    break;
                } else {
                    ol.e3(qc5Var, 1000L);
                    break;
                }
            case 6:
                ol.d3(new ow5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 10));
                break;
            case 7:
                a.d.post(new pc6(this, (byte) 5));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((ky6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = toe.a(intent)) != null) {
                    ((us6) ((bo4) ((m27) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((vx2) this.b).b).execute(new vc7(this, context, (byte) 29));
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
                    tmb tmbVar = (tmb) this.b;
                    rj8 rj8Var = tmbVar.f;
                    if (rj8Var == null) {
                        rj8Var = tmbVar.e;
                    }
                    if (rj8Var != null) {
                        rj8Var.a.C0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
