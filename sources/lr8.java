// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n51 b;

    public /* synthetic */ lr8(n51 n51Var, byte b) {
        this.a = b;
        this.b = n51Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        rp2 rp2Var;
        byte b = this.a;
        n51 n51Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) n51Var.c;
                ks8 ks8Var = photoViewer.I2;
                if (ks8Var != null) {
                    b0d b0dVar = photoViewer.J2;
                    if (ks8Var.e != b0dVar) {
                        ks8Var.c = false;
                        ks8Var.d = false;
                        if (ks8Var.b) {
                            ks8Var.a++;
                            ks8Var.b = false;
                        }
                        ks8Var.setImageResource(R.color.transparent);
                    }
                    if (b0dVar != null) {
                        vc4 vc4Var = b0dVar.d;
                        if (vc4Var != null) {
                            try {
                                vc4Var.B1();
                                ew4 ew4Var = vc4Var.S;
                                if (ew4Var != null && (rp2Var = ew4Var.L) != null) {
                                    int i = rp2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = b0dVar.U() - b0dVar.S();
                        if (!ks8Var.c && !ks8Var.d && !ks8Var.b && U < 5250.0f) {
                            Uri uri = b0dVar.J;
                            int i2 = ks8Var.a + 1;
                            ks8Var.a = i2;
                            Utilities.e.b(new rh5((Object) ks8Var, (Object) uri, i2, (byte) 27));
                            ks8Var.b = true;
                        }
                    }
                    ks8Var.e = b0dVar;
                    break;
                }
                break;
            case 1:
                ks8 ks8Var2 = ((PhotoViewer) n51Var.c).I2;
                int i3 = ks8.r;
                ks8Var2.a();
                break;
            default:
                ks8 ks8Var3 = ((PhotoViewer) n51Var.c).I2;
                int i4 = ks8.r;
                ks8Var3.a();
                break;
        }
    }
}
