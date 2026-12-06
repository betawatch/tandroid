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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ok extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ok(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        byte b = 2;
        switch (this.a) {
            case 0:
                pk pkVar = (pk) this.b;
                pkVar.c.execute(new nk(pkVar, (byte) 2));
                break;
            case 1:
                ((qp) this.b).k();
                break;
            case 2:
                z00 z00Var = (z00) this.b;
                if (!isInitialStickyBroadcast()) {
                    z00Var.n(w00.b(context, intent, (t00) z00Var.w, (AudioDeviceInfo) z00Var.s, z00Var.m()));
                    break;
                }
                break;
            case 3:
                hp1 hp1Var = new hp1(this, (byte) 23);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    hp1Var.run();
                    break;
                } else {
                    ((h52) this.b).K.postDelayed(hp1Var, 1000L);
                    break;
                }
            case 4:
                ((ss3) this.b).g();
                break;
            case 5:
                if (j21.a) {
                    if4.b("file system changed");
                }
                dd5 dd5Var = new dd5(this, (byte) 15);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    dd5Var.run();
                    break;
                } else {
                    ul.f3(dd5Var, 1000L);
                    break;
                }
            case 6:
                ul.e3(new dx5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 11));
                break;
            case 7:
                a.d.post(new pa6(this, (byte) 6));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((cz6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = oqe.a(intent)) != null) {
                    ((mt6) ((kt4) ((e37) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((ay2) this.b).b).execute(new sj7(this, context, b));
                break;
            case 11:
                ((ch3) this.b).c();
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
                    pob pobVar = (pob) this.b;
                    gl8 gl8Var = pobVar.f;
                    if (gl8Var == null) {
                        gl8Var = pobVar.e;
                    }
                    if (gl8Var != null) {
                        gl8Var.a.L0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
