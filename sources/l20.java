// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class l20 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l20(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        c20 c20Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n20 n20Var = (n20) obj;
                n20Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        de4 de4Var = n20Var.c;
                        if (de4Var != null) {
                            de4Var.h.b(33, -1, 0).b();
                        }
                        n20Var.a();
                        n20Var.b(1);
                        break;
                    } else if (i == 1) {
                        n20Var.b(2);
                        de4 de4Var2 = n20Var.c;
                        if (de4Var2 != null) {
                            de4Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        g19.q(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((c20Var = n20Var.d) == null || c20Var.a != 1)) {
                    n20Var.b(4);
                    break;
                } else {
                    de4 de4Var3 = n20Var.c;
                    if (de4Var3 != null) {
                        de4Var3.h.b(33, 0, 0).b();
                    }
                    n20Var.b(3);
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
