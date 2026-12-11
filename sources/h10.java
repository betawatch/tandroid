// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class h10 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        x00 x00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                k10 k10Var = (k10) obj;
                k10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        k94 k94Var = k10Var.c;
                        if (k94Var != null) {
                            k94Var.h.b(33, -1, 0).b();
                        }
                        k10Var.a();
                        k10Var.b(1);
                        break;
                    } else if (i == 1) {
                        k10Var.b(2);
                        k94 k94Var2 = k10Var.c;
                        if (k94Var2 != null) {
                            k94Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        j10.p(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((x00Var = k10Var.d) == null || x00Var.a != 1)) {
                    k10Var.b(4);
                    break;
                } else {
                    k94 k94Var3 = k10Var.c;
                    if (k94Var3 != null) {
                        k94Var3.h.b(33, 0, 0).b();
                    }
                    k10Var.b(3);
                    break;
                }
                break;
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                if (i != 1) {
                    mediaController.W = false;
                    break;
                }
                break;
        }
    }
}
