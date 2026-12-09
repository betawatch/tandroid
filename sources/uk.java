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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        byte b = 10;
        switch (this.a) {
            case 0:
                vk vkVar = (vk) this.b;
                vkVar.c.execute(new tk(vkVar, (byte) 2));
                break;
            case 1:
                ((xp) this.b).k();
                break;
            case 2:
                e10 e10Var = (e10) this.b;
                if (!isInitialStickyBroadcast()) {
                    e10Var.n(b10.b(context, intent, (y00) e10Var.w, (AudioDeviceInfo) e10Var.s, e10Var.m()));
                    break;
                }
                break;
            case 3:
                wj1 wj1Var = new wj1(this, (byte) 25);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    wj1Var.run();
                    break;
                } else {
                    ((l52) this.b).K.postDelayed(wj1Var, 1000L);
                    break;
                }
            case 4:
                ((ws3) this.b).g();
                break;
            case 5:
                if (o21.a) {
                    mf4.b("file system changed");
                }
                k75 k75Var = new k75(this, (byte) 19);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    k75Var.run();
                    break;
                } else {
                    bm.g3(k75Var, 1000L);
                    break;
                }
            case 6:
                bm.f3(new ry5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", b));
                break;
            case 7:
                a.d.post(new l66(this, b));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((h07) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = hre.a(intent)) != null) {
                    ((ru6) ((wr3) ((i47) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((fy2) this.b).b).execute(new sk7(this, context, (byte) 5));
                break;
            case 11:
                ((hh3) this.b).c();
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
                    lpb lpbVar = (lpb) this.b;
                    nm8 nm8Var = lpbVar.f;
                    if (nm8Var == null) {
                        nm8Var = lpbVar.e;
                    }
                    if (nm8Var != null) {
                        nm8Var.a.L0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
