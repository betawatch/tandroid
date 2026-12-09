// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ glc b;

    public /* synthetic */ ro0(glc glcVar, byte b) {
        this.a = b;
        this.b = glcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(null);
                break;
            case 1:
                glcVar.a(null);
                break;
            case 2:
                bm.f3(new ro0(glcVar, b2));
                break;
            case 3:
                i81.i0 = false;
                long n0 = i81.n0(hf4.k(4), 5);
                long n02 = i81.n0(hf4.k(4), 4);
                long n03 = i81.n0(hf4.k(100), 0) + i81.n0(hf4.k(0), 0);
                long n04 = i81.n0(hf4.k(101), 0) + i81.n0(hf4.k(2), 0);
                long n05 = i81.n0(hf4.k(5), 1) + i81.n0(hf4.k(3), 1);
                long n06 = i81.n0(hf4.k(5), 2) + i81.n0(hf4.k(3), 2);
                long n07 = i81.n0(hf4.k(4), 3) + i81.n0(new File(hf4.k(4), "acache"), 0);
                long n08 = i81.n0(hf4.k(1), 0);
                long n09 = i81.n0(hf4.k(6), 0);
                long n010 = i81.n0(bm.Q0(), 1);
                boolean z = o21.a;
                long j = n0 + n02 + n04 + n08 + n03 + n05 + n06 + n07 + n09 + n010;
                i81.k0 = Long.valueOf(j);
                i81.j0 = System.currentTimeMillis();
                if (!i81.i0) {
                    bm.f3(new qf(glcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (glcVar != null) {
                    glcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (glcVar != null) {
                    glcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (glcVar != null) {
                    glcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (glcVar != null) {
                    glcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (glcVar != null) {
                    glcVar.a(null);
                    break;
                }
                break;
            case 9:
                glcVar.a(null);
                break;
            case 10:
                if (glcVar != null) {
                    glcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (glcVar != null) {
                    glcVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                glcVar.a(Boolean.TRUE);
                break;
            case 13:
                glcVar.a(LaunchActivity.S());
                break;
            case 14:
                glcVar.a("Wallet engine is closed");
                break;
            case 15:
                glcVar.a(null);
                break;
            default:
                glcVar.a(null);
                break;
        }
    }
}
