// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class k00 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k00(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        a00 a00Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                n00 n00Var = (n00) obj;
                n00Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        j84 j84Var = n00Var.c;
                        if (j84Var != null) {
                            j84Var.h.b(33, -1, 0).b();
                        }
                        n00Var.a();
                        n00Var.b(1);
                        break;
                    } else if (i == 1) {
                        n00Var.b(2);
                        j84 j84Var2 = n00Var.c;
                        if (j84Var2 != null) {
                            j84Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        m00.p(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((a00Var = n00Var.d) == null || a00Var.a != 1)) {
                    n00Var.b(4);
                    break;
                } else {
                    j84 j84Var3 = n00Var.c;
                    if (j84Var3 != null) {
                        j84Var3.h.b(33, 0, 0).b();
                    }
                    n00Var.b(3);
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
