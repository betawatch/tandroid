// default package

import android.media.AudioManager;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class r10 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r10(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        i10 i10Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t10 t10Var = (t10) obj;
                t10Var.getClass();
                if (i != -3 && i != -2) {
                    if (i == -1) {
                        o84 o84Var = t10Var.c;
                        if (o84Var != null) {
                            o84Var.h.b(33, -1, 0).b();
                        }
                        t10Var.a();
                        t10Var.b(1);
                        break;
                    } else if (i == 1) {
                        t10Var.b(2);
                        o84 o84Var2 = t10Var.c;
                        if (o84Var2 != null) {
                            o84Var2.h.b(33, 1, 0).b();
                            break;
                        }
                    } else {
                        qp8.q(i, "Unknown focus change type: ", "AudioFocusManager");
                        break;
                    }
                } else if (i != -2 && ((i10Var = t10Var.d) == null || i10Var.a != 1)) {
                    t10Var.b(4);
                    break;
                } else {
                    o84 o84Var3 = t10Var.c;
                    if (o84Var3 != null) {
                        o84Var3.h.b(33, 0, 0).b();
                    }
                    t10Var.b(3);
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
