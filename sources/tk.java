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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class tk extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        switch (this.a) {
            case 0:
                uk ukVar = (uk) this.b;
                ukVar.c.execute(new sk(ukVar, (byte) 2));
                break;
            case 1:
                ((xp) this.b).k();
                break;
            case 2:
                d10 d10Var = (d10) this.b;
                if (!isInitialStickyBroadcast()) {
                    d10Var.n(a10.b(context, intent, (x00) d10Var.w, (AudioDeviceInfo) d10Var.s, d10Var.m()));
                    break;
                }
                break;
            case 3:
                jp1 jp1Var = new jp1(this, (byte) 23);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    jp1Var.run();
                    break;
                } else {
                    ((h52) this.b).K.postDelayed(jp1Var, 1000L);
                    break;
                }
            case 4:
                ((us3) this.b).g();
                break;
            case 5:
                if (o21.a) {
                    lf4.b("file system changed");
                }
                cb5 cb5Var = new cb5(this, (byte) 17);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    cb5Var.run();
                    break;
                } else {
                    am.g3(cb5Var, 1000L);
                    break;
                }
            case 6:
                am.f3(new ty5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 9));
                break;
            case 7:
                a.d.post(new s76(this, (byte) 8));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((vz6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = zqe.a(intent)) != null) {
                    ((fu6) ((dd3) ((w37) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((cy2) this.b).b).execute(new fk7(this, context, (byte) 5));
                break;
            case 11:
                ((gh3) this.b).c();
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
                    hpb hpbVar = (hpb) this.b;
                    dm8 dm8Var = hpbVar.f;
                    if (dm8Var == null) {
                        dm8Var = hpbVar.e;
                    }
                    if (dm8Var != null) {
                        dm8Var.a.L0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
