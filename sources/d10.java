// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class d10 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        t00 t00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                g10 g10Var = (g10) obj;
                g10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        h94 h94Var = g10Var.c;
                        if (h94Var != null) {
                            h94Var.h.b(33, -1, 0).b();
                        }
                        g10Var.a();
                        g10Var.b(1);
                        break;
                    } else if (i == 1) {
                        g10Var.b(2);
                        h94 h94Var2 = g10Var.c;
                        if (h94Var2 != null) {
                            h94Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        f10.p(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((t00Var = g10Var.d) == null || t00Var.a != 1)) {
                    g10Var.b(4);
                    break;
                } else {
                    h94 h94Var3 = g10Var.c;
                    if (h94Var3 != null) {
                        h94Var3.h.b(33, 0, 0).b();
                    }
                    g10Var.b(3);
                    break;
                }
                break;
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (i != 1) {
                    mediaController.W = false;
                    break;
                }
                break;
        }
    }
}
