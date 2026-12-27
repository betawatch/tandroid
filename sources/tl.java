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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                sq1 sq1Var = new sq1(this, b);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    sq1Var.run();
                    break;
                } else {
                    ((y62) this.b).N.postDelayed(sq1Var, 1000L);
                    break;
                }
            case 4:
                ((bx3) this.b).g();
                break;
            case 5:
                if (z31.a) {
                    lk4.b("file system changed");
                }
                kb5 kb5Var = new kb5(this, b);
                if (!"android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    kb5Var.run();
                    break;
                } else {
                    an.i3(kb5Var, 1000L);
                    break;
                }
            case 6:
                an.h3(new a56((Object) this, (Object) (intent.getStringExtra("mode") != null ? intent.getStringExtra("mode") : "toggle"), (Object) (intent.getStringExtra("style") != null ? intent.getStringExtra("style") : "reveal"), (byte) 12));
                break;
            case 7:
                a.d.post(new k46(this, (byte) 14));
                break;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((e77) this.b).dismiss();
                    break;
                }
                break;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = kog.a(intent)) != null) {
                    ((p17) ((yo4) ((eb7) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    break;
                }
                break;
            case 10:
                ((Executor) ((n03) this.b).b).execute(new qq7(this, context, (byte) 16));
                break;
            case 11:
                ((el3) this.b).c();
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
                    vzb vzbVar = (vzb) this.b;
                    hu8 hu8Var = vzbVar.f;
                    if (hu8Var == null) {
                        hu8Var = vzbVar.e;
                    }
                    if (hu8Var != null) {
                        hu8Var.a.H0(intent.getIntExtra("action_id", -1));
                        break;
                    }
                }
                break;
        }
    }
}
