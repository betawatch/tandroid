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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ((it3) this.b).g();
                break;
            case 5:
                if (o21.a) {
                    zf4.b("file system changed");
                }
                ub5 ub5Var = new ub5(this, (byte) 18);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ub5Var.run();
                    break;
                } else {
                    bm.g3(ub5Var, 1000L);
                    break;
                }
            case 6:
                bm.f3(new pz5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", b));
                break;
            case 7:
                a.d.post(new d86(this, b));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((q07) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = tse.a(intent)) != null) {
                    ((av6) ((ul4) ((r47) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((oy2) this.b).b).execute(new cl7(this, context, (byte) 4));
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
                    sqb sqbVar = (sqb) this.b;
                    dn8 dn8Var = sqbVar.f;
                    if (dn8Var == null) {
                        dn8Var = sqbVar.e;
                    }
                    if (dn8Var != null) {
                        dn8Var.a.D2(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
