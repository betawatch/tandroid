// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class n20 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        e20 e20Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p20 p20Var = (p20) obj;
                p20Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        ke4 ke4Var = p20Var.c;
                        if (ke4Var != null) {
                            ke4Var.h.b(33, -1, 0).b();
                        }
                        p20Var.a();
                        p20Var.b(1);
                        break;
                    } else if (i == 1) {
                        p20Var.b(2);
                        ke4 ke4Var2 = p20Var.c;
                        if (ke4Var2 != null) {
                            ke4Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        j19.q(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((e20Var = p20Var.d) == null || e20Var.a != 1)) {
                    p20Var.b(4);
                    break;
                } else {
                    ke4 ke4Var3 = p20Var.c;
                    if (ke4Var3 != null) {
                        ke4Var3.h.b(33, 0, 0).b();
                    }
                    p20Var.b(3);
                    break;
                }
                break;
            default:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (i != 1) {
                    mediaController.Z = false;
                    break;
                }
                break;
        }
    }
}
