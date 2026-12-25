// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                        ie4 ie4Var = p20Var.c;
                        if (ie4Var != null) {
                            ie4Var.h.b(33, -1, 0).b();
                        }
                        p20Var.a();
                        p20Var.b(1);
                        break;
                    } else if (i == 1) {
                        p20Var.b(2);
                        ie4 ie4Var2 = p20Var.c;
                        if (ie4Var2 != null) {
                            ie4Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        k09.q(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((e20Var = p20Var.d) == null || e20Var.a != 1)) {
                    p20Var.b(4);
                    break;
                } else {
                    ie4 ie4Var3 = p20Var.c;
                    if (ie4Var3 != null) {
                        ie4Var3.h.b(33, 0, 0).b();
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
