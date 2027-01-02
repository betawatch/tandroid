// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class q10 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        h10 h10Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s10 s10Var = (s10) obj;
                s10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        w64 w64Var = s10Var.c;
                        if (w64Var != null) {
                            w64Var.h.b(33, -1, 0).b();
                        }
                        s10Var.a();
                        s10Var.b(1);
                        break;
                    } else if (i == 1) {
                        s10Var.b(2);
                        w64 w64Var2 = s10Var.c;
                        if (w64Var2 != null) {
                            w64Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        qm8.q(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((h10Var = s10Var.d) == null || h10Var.a != 1)) {
                    s10Var.b(4);
                    break;
                } else {
                    w64 w64Var3 = s10Var.c;
                    if (w64Var3 != null) {
                        w64Var3.h.b(33, 0, 0).b();
                    }
                    s10Var.b(3);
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
