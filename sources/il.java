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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class il extends BroadcastReceiver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ il(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent a;
        switch (this.a) {
            case 0:
                jl jlVar = (jl) this.b;
                jlVar.c.execute(new hl(jlVar, (byte) 2));
                break;
            case 1:
                ((mq) this.b).k();
                break;
            case 2:
                n10 n10Var = (n10) this.b;
                if (!isInitialStickyBroadcast()) {
                    n10Var.p(k10.b(context, intent, (h10) n10Var.w, (AudioDeviceInfo) n10Var.s, n10Var.o()));
                    break;
                }
                break;
            case 3:
                ko1 ko1Var = new ko1(this, (byte) 25);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ko1Var.run();
                    break;
                } else {
                    ((l32) this.b).N.postDelayed(ko1Var, 1000L);
                    break;
                }
            case 4:
                ((cr3) this.b).g();
                break;
            case 5:
                if (i21.a) {
                    xc4.b("file system changed");
                }
                c55 c55Var = new c55(this, (byte) 23);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    c55Var.run();
                    break;
                } else {
                    pm.i3(c55Var, 1000L);
                    break;
                }
            case 6:
                pm.h3(new vt5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 13));
                break;
            case 7:
                a.d.post(new rw5(this, (byte) 14));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((xv6) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = vsh.a(intent)) != null) {
                    ((fq6) ((mq6) ((yz6) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((jv2) this.b).b).execute(new kd7(this, context, (byte) 19));
                break;
            case 11:
                ((pf3) this.b).c();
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
                    seb sebVar = (seb) this.b;
                    bh8 bh8Var = sebVar.f;
                    if (bh8Var == null) {
                        bh8Var = sebVar.e;
                    }
                    if (bh8Var != null) {
                        bh8Var.a.v0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
