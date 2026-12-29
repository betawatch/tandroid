// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f51 b;

    public /* synthetic */ dm8(f51 f51Var, byte b) {
        this.a = b;
        this.b = f51Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        xn2 xn2Var;
        byte b = this.a;
        f51 f51Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) f51Var.c;
                an8 an8Var = photoViewer.I2;
                if (an8Var != null) {
                    yff yffVar = photoViewer.J2;
                    if (an8Var.e != yffVar) {
                        an8Var.c = false;
                        an8Var.d = false;
                        if (an8Var.b) {
                            an8Var.a++;
                            an8Var.b = false;
                        }
                        an8Var.setImageResource(R.color.transparent);
                    }
                    if (yffVar != null) {
                        fa4 fa4Var = yffVar.d;
                        if (fa4Var != null) {
                            try {
                                fa4Var.B1();
                                et4 et4Var = fa4Var.S;
                                if (et4Var != null && (xn2Var = et4Var.L) != null) {
                                    int i = xn2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = yffVar.U() - yffVar.S();
                        if (!an8Var.c && !an8Var.d && !an8Var.b && U < 5250.0f) {
                            Uri uri = yffVar.J;
                            int i2 = an8Var.a + 1;
                            an8Var.a = i2;
                            Utilities.e.b(new nb5((Object) an8Var, (Object) uri, i2, (byte) 26));
                            an8Var.b = true;
                        }
                    }
                    an8Var.e = yffVar;
                    break;
                }
                break;
            case 1:
                an8 an8Var2 = ((PhotoViewer) f51Var.c).I2;
                int i3 = an8.r;
                an8Var2.a();
                break;
            default:
                an8 an8Var3 = ((PhotoViewer) f51Var.c).I2;
                int i4 = an8.r;
                an8Var3.a();
                break;
        }
    }
}
