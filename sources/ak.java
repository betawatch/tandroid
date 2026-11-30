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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ak extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ak(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        switch (this.a) {
            case 0:
                bk bkVar = (bk) this.b;
                bkVar.c.execute(new zj(bkVar, (byte) 2));
                break;
            case 1:
                ((yo) this.b).k();
                break;
            case 2:
                uz uzVar = (uz) this.b;
                if (!isInitialStickyBroadcast()) {
                    uzVar.k(rz.b(context, intent, (nz) uzVar.w, (AudioDeviceInfo) uzVar.s, uzVar.j()));
                    break;
                }
                break;
            case 3:
                io1 io1Var = new io1(this, (byte) 21);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    io1Var.run();
                    break;
                } else {
                    ((z32) this.b).r.postDelayed(io1Var, 1000L);
                    break;
                }
            case 4:
                ((yq3) this.b).g();
                break;
            case 5:
                if (g11.a) {
                    ed4.b("file system changed");
                }
                ub5 ub5Var = new ub5(this, (byte) 12);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ub5Var.run();
                    break;
                } else {
                    hl.e3(ub5Var, 1000L);
                    break;
                }
            case 6:
                hl.d3(new ou5((Object) this, (Object) (intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle"), (Object) (intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal"), (byte) 11));
                break;
            case 7:
                a.d.post(new hb6(this, (byte) 3));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((vw6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = pme.a(intent)) != null) {
                    ((er6) ((bj4) ((v07) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((jw2) this.b).b).execute(new ya7(this, context, (byte) 29));
                break;
            case 11:
                ((kf3) this.b).c();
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
                    vkb vkbVar = (vkb) this.b;
                    wh8 wh8Var = vkbVar.f;
                    if (wh8Var == null) {
                        wh8Var = vkbVar.e;
                    }
                    if (wh8Var != null) {
                        wh8Var.a.B0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
