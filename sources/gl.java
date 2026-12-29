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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                jp1 jp1Var = new jp1(this, (byte) 25);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    jp1Var.run();
                    break;
                } else {
                    ((c52) this.b).N.postDelayed(jp1Var, 1000L);
                    break;
                }
            case 4:
                ((bu3) this.b).g();
                break;
            case 5:
                if (z21.a) {
                    ug4.b("file system changed");
                }
                s45 s45Var = new s45(this, (byte) 27);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    s45Var.run();
                    break;
                } else {
                    nm.i3(s45Var, 1000L);
                    break;
                }
            case 6:
                nm.h3(new hz5(this, intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle", intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal", (byte) 13));
                break;
            case 7:
                a.d.post(new yy5(this, (byte) 18));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((c27) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = lkh.a(intent)) != null) {
                    ((mw6) ((cf3) ((d67) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((wx2) this.b).b).execute(new fk7(this, context, (byte) 19));
                break;
            case 11:
                ((ji3) this.b).c();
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
                    lrb lrbVar = (lrb) this.b;
                    po8 po8Var = lrbVar.f;
                    if (po8Var == null) {
                        po8Var = lrbVar.e;
                    }
                    if (po8Var != null) {
                        po8Var.a.m0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
