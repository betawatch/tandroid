// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
                        i84 i84Var = n00Var.c;
                        if (i84Var != null) {
                            i84Var.h.b(33, -1, 0).b();
                        }
                        n00Var.a();
                        n00Var.b(1);
                        break;
                    } else if (i == 1) {
                        n00Var.b(2);
                        i84 i84Var2 = n00Var.c;
                        if (i84Var2 != null) {
                            i84Var2.h.b(33, 1, 0).b();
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
                    i84 i84Var3 = n00Var.c;
                    if (i84Var3 != null) {
                        i84Var3.h.b(33, 0, 0).b();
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
