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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class il extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ il(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        switch (this.a) {
            case 0:
                jl jlVar = (jl) this.b;
                jlVar.c.execute(new hl(jlVar, (byte) 2));
                break;
            case 1:
                ((mq) this.b).k();
                break;
            case 2:
                o10 o10Var = (o10) this.b;
                if (!isInitialStickyBroadcast()) {
                    o10Var.p(l10.b(context, intent, (i10) o10Var.w, (AudioDeviceInfo) o10Var.s, o10Var.o()));
                    break;
                }
                break;
            case 3:
                ro1 ro1Var = new ro1(this, (byte) 25);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ro1Var.run();
                    break;
                } else {
                    ((y32) this.b).N.postDelayed(ro1Var, 1000L);
                    break;
                }
            case 4:
                ((ls3) this.b).g();
                break;
            case 5:
                if (n21.a) {
                    qe4.b("file system changed");
                }
                u65 u65Var = new u65(this, (byte) 24);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    u65Var.run();
                    break;
                } else {
                    pm.i3(u65Var, 1000L);
                    break;
                }
            case 6:
                pm.h3(new vv5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 13));
                break;
            case 7:
                a.d.post(new zv5(this, (byte) 15));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((fy6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = xsh.a(intent)) != null) {
                    ((os6) ((bn3) ((g27) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((hw2) this.b).b).execute(new zf7(this, context, (byte) 19));
                break;
            case 11:
                ((rg3) this.b).c();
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
                    akb akbVar = (akb) this.b;
                    vj8 vj8Var = akbVar.f;
                    if (vj8Var == null) {
                        vj8Var = akbVar.e;
                    }
                    if (vj8Var != null) {
                        vj8Var.a.z0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
