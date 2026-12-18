// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n10 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        e10 e10Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p10 p10Var = (p10) obj;
                p10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        fd4 fd4Var = p10Var.c;
                        if (fd4Var != null) {
                            fd4Var.h.b(33, -1, 0).b();
                        }
                        p10Var.a();
                        p10Var.b(1);
                        break;
                    } else if (i == 1) {
                        p10Var.b(2);
                        fd4 fd4Var2 = p10Var.c;
                        if (fd4Var2 != null) {
                            fd4Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        wz8.q(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((e10Var = p10Var.d) == null || e10Var.a != 1)) {
                    p10Var.b(4);
                    break;
                } else {
                    fd4 fd4Var3 = p10Var.c;
                    if (fd4Var3 != null) {
                        fd4Var3.h.b(33, 0, 0).b();
                    }
                    p10Var.b(3);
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
