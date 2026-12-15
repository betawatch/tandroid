// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class i10 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        y00 y00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                k10 k10Var = (k10) obj;
                k10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        aa4 aa4Var = k10Var.c;
                        if (aa4Var != null) {
                            aa4Var.h.b(33, -1, 0).b();
                        }
                        k10Var.a();
                        k10Var.b(1);
                        break;
                    } else if (i == 1) {
                        k10Var.b(2);
                        aa4 aa4Var2 = k10Var.c;
                        if (aa4Var2 != null) {
                            aa4Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        ct8.q(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((y00Var = k10Var.d) == null || y00Var.a != 1)) {
                    k10Var.b(4);
                    break;
                } else {
                    aa4 aa4Var3 = k10Var.c;
                    if (aa4Var3 != null) {
                        aa4Var3.h.b(33, 0, 0).b();
                    }
                    k10Var.b(3);
                    break;
                }
                break;
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (i != 1) {
                    mediaController.W = false;
                    break;
                }
                break;
        }
    }
}
