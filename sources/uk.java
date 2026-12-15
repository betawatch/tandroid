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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class uk extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        byte b = 9;
        switch (this.a) {
            case 0:
                vk vkVar = (vk) this.b;
                vkVar.c.execute(new tk(vkVar, (byte) 2));
                break;
            case 1:
                ((yp) this.b).k();
                break;
            case 2:
                e10 e10Var = (e10) this.b;
                if (!isInitialStickyBroadcast()) {
                    e10Var.n(b10.b(context, intent, (y00) e10Var.w, (AudioDeviceInfo) e10Var.s, e10Var.m()));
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
                ((lt3) this.b).g();
                break;
            case 5:
                if (o21.a) {
                    cg4.b("file system changed");
                }
                ra5 ra5Var = new ra5(this, (byte) 19);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ra5Var.run();
                    break;
                } else {
                    bm.g3(ra5Var, 1000L);
                    break;
                }
            case 6:
                bm.f3(new uz5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", b));
                break;
            case 7:
                a.d.post(new g76(this, b));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((w07) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = hte.a(intent)) != null) {
                    ((gv6) ((xl4) ((x47) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((oy2) this.b).b).execute(new il7(this, context, (byte) 5));
                break;
            case 11:
                ((sh3) this.b).c();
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
                    frb frbVar = (frb) this.b;
                    jn8 jn8Var = frbVar.f;
                    if (jn8Var == null) {
                        jn8Var = frbVar.e;
                    }
                    if (jn8Var != null) {
                        jn8Var.a.D2(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
