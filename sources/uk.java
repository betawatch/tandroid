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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        switch (this.a) {
            case 0:
                vk vkVar = (vk) this.b;
                vkVar.c.execute(new tk(vkVar, (byte) 2));
                break;
            case 1:
                ((yp) this.b).k();
                break;
            case 2:
                f10 f10Var = (f10) this.b;
                if (!isInitialStickyBroadcast()) {
                    f10Var.n(c10.b(context, intent, (z00) f10Var.w, (AudioDeviceInfo) f10Var.s, f10Var.m()));
                    break;
                }
                break;
            case 3:
                ep1 ep1Var = new ep1(this, (byte) 23);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ep1Var.run();
                    break;
                } else {
                    ((b52) this.b).K.postDelayed(ep1Var, 1000L);
                    break;
                }
            case 4:
                ((ot3) this.b).g();
                break;
            case 5:
                if (l21.a) {
                    zf4.b("file system changed");
                }
                ya5 ya5Var = new ya5(this, (byte) 19);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ya5Var.run();
                    break;
                } else {
                    bm.h3(ya5Var, 1000L);
                    break;
                }
            case 6:
                bm.g3(new sz5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 11));
                break;
            case 7:
                a.d.post(new v86(this, (byte) 8));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((z17) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = lwe.a(intent)) != null) {
                    ((hw6) ((pr4) ((z57) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((ly2) this.b).b).execute(new im7(this, context, (byte) 7));
                break;
            case 11:
                ((qh3) this.b).c();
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
                    ltb ltbVar = (ltb) this.b;
                    zo8 zo8Var = ltbVar.f;
                    if (zo8Var == null) {
                        zo8Var = ltbVar.e;
                    }
                    if (zo8Var != null) {
                        zo8Var.a.z0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
