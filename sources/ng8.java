// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ng8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z31 b;

    public /* synthetic */ ng8(z31 z31Var, byte b) {
        this.a = b;
        this.b = z31Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        en2 en2Var;
        byte b = this.a;
        z31 z31Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) z31Var.c;
                lh8 lh8Var = photoViewer.F2;
                if (lh8Var != null) {
                    okc okcVar = photoViewer.G2;
                    if (lh8Var.e != okcVar) {
                        lh8Var.c = false;
                        lh8Var.d = false;
                        if (lh8Var.b) {
                            lh8Var.a++;
                            lh8Var.b = false;
                        }
                        lh8Var.setImageResource(R.color.transparent);
                    }
                    if (okcVar != null) {
                        z74 z74Var = okcVar.d;
                        if (z74Var != null) {
                            try {
                                z74Var.y1();
                                kq4 kq4Var = z74Var.S;
                                if (kq4Var != null && (en2Var = kq4Var.L) != null) {
                                    int i = en2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = okcVar.U() - okcVar.S();
                        if (!lh8Var.c && !lh8Var.d && !lh8Var.b && U < 5250.0f) {
                            Uri uri = okcVar.G;
                            int i2 = lh8Var.a + 1;
                            lh8Var.a = i2;
                            Utilities.e.c(new k95((Object) lh8Var, (Object) uri, i2, (byte) 23));
                            lh8Var.b = true;
                        }
                    }
                    lh8Var.e = okcVar;
                    break;
                }
                break;
            case 1:
                lh8 lh8Var2 = ((PhotoViewer) z31Var.c).F2;
                int i3 = lh8.r;
                lh8Var2.a();
                break;
            default:
                lh8 lh8Var3 = ((PhotoViewer) z31Var.c).F2;
                int i4 = lh8.r;
                lh8Var3.a();
                break;
        }
    }
}
