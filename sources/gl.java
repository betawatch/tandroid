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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gl extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        byte b = 16;
        switch (this.a) {
            case 0:
                hl hlVar = (hl) this.b;
                hlVar.c.execute(new fl(hlVar, (byte) 2));
                break;
            case 1:
                ((kq) this.b).k();
                break;
            case 2:
                t10 t10Var = (t10) this.b;
                if (!isInitialStickyBroadcast()) {
                    t10Var.p(q10.b(context, intent, (n10) t10Var.w, (AudioDeviceInfo) t10Var.s, t10Var.o()));
                    break;
                }
                break;
            case 3:
                ep1 ep1Var = new ep1(this, (byte) 25);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ep1Var.run();
                    break;
                } else {
                    ((b52) this.b).N.postDelayed(ep1Var, 1000L);
                    break;
                }
            case 4:
                ((au3) this.b).g();
                break;
            case 5:
                if (y21.a) {
                    tg4.b("file system changed");
                }
                r45 r45Var = new r45(this, (byte) 27);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    r45Var.run();
                    break;
                } else {
                    nm.i3(r45Var, 1000L);
                    break;
                }
            case 6:
                nm.h3(new oz5((Object) this, (Object) (intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle"), (Object) (intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal"), (byte) 12));
                break;
            case 7:
                a.d.post(new xy5(this, b));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((v07) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = sgh.a(intent)) != null) {
                    ((gv6) ((bf3) ((v47) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((ux2) this.b).b).execute(new yj7(this, context, b));
                break;
            case 11:
                ((ii3) this.b).c();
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
                    epb epbVar = (epb) this.b;
                    xm8 xm8Var = epbVar.f;
                    if (xm8Var == null) {
                        xm8Var = epbVar.e;
                    }
                    if (xm8Var != null) {
                        xm8Var.a.l0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
