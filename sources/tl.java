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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tl extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        byte b = 25;
        switch (this.a) {
            case 0:
                ul ulVar = (ul) this.b;
                ulVar.c.execute(new sl(ulVar, (byte) 2));
                break;
            case 1:
                ((xq) this.b).k();
                break;
            case 2:
                i20 i20Var = (i20) this.b;
                if (!isInitialStickyBroadcast()) {
                    i20Var.p(f20.b(context, intent, (c20) i20Var.w, (AudioDeviceInfo) i20Var.s, i20Var.o()));
                    break;
                }
                break;
            case 3:
                tq1 tq1Var = new tq1(this, b);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    tq1Var.run();
                    break;
                } else {
                    ((z62) this.b).N.postDelayed(tq1Var, 1000L);
                    break;
                }
            case 4:
                ((cx3) this.b).g();
                break;
            case 5:
                if (a41.a) {
                    mk4.b("file system changed");
                }
                lb5 lb5Var = new lb5(this, b);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    lb5Var.run();
                    break;
                } else {
                    an.i3(lb5Var, 1000L);
                    break;
                }
            case 6:
                an.h3(new c56((Object) this, (Object) (intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle"), (Object) (intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal"), (byte) 12));
                break;
            case 7:
                a.d.post(new m46(this, (byte) 14));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((s77) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = ypg.a(intent)) != null) {
                    ((d27) ((zo4) ((sb7) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((o03) this.b).b).execute(new vq7(this, context, (byte) 17));
                break;
            case 11:
                ((fl3) this.b).c();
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
                    c1c c1cVar = (c1c) this.b;
                    hv8 hv8Var = c1cVar.f;
                    if (hv8Var == null) {
                        hv8Var = c1cVar.e;
                    }
                    if (hv8Var != null) {
                        hv8Var.a.H0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
