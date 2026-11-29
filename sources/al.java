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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class al extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ al(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        switch (this.a) {
            case 0:
                bl blVar = (bl) this.b;
                blVar.c.execute(new zk(blVar, (byte) 2));
                break;
            case 1:
                ((yp) this.b).k();
                break;
            case 2:
                u00 u00Var = (u00) this.b;
                if (!isInitialStickyBroadcast()) {
                    u00Var.l(r00.b(context, intent, (o00) u00Var.w, (AudioDeviceInfo) u00Var.s, u00Var.k()));
                    break;
                }
                break;
            case 3:
                zo1 zo1Var = new zo1(this, (byte) 23);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    zo1Var.run();
                    break;
                } else {
                    ((v42) this.b).r.postDelayed(zo1Var, 1000L);
                    break;
                }
            case 4:
                ((sr3) this.b).g();
                break;
            case 5:
                if (f21.a) {
                    fd4.b("file system changed");
                }
                na5 na5Var = new na5(this, (byte) 15);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    na5Var.run();
                    break;
                } else {
                    hm.d3(na5Var, 1000L);
                    break;
                }
            case 6:
                hm.c3(new gu5((Object) this, (Object) (intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle"), (Object) (intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal"), (byte) 11));
                break;
            case 7:
                a.d.post(new z76(this, (byte) 6));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((mw6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = ile.a(intent)) != null) {
                    ((vq6) ((dj4) ((n07) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((ex2) this.b).b).execute(new sa7(this, context, (byte) 29));
                break;
            case 11:
                ((gg3) this.b).c();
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
                    yjb yjbVar = (yjb) this.b;
                    xg8 xg8Var = yjbVar.f;
                    if (xg8Var == null) {
                        xg8Var = yjbVar.e;
                    }
                    if (xg8Var != null) {
                        xg8Var.a.B0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
