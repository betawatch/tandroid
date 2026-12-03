// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m41 b;

    public /* synthetic */ eh8(m41 m41Var, byte b) {
        this.a = b;
        this.b = m41Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        tn2 tn2Var;
        byte b = this.a;
        m41 m41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) m41Var.c;
                ci8 ci8Var = photoViewer.F2;
                if (ci8Var != null) {
                    mlc mlcVar = photoViewer.G2;
                    if (ci8Var.e != mlcVar) {
                        ci8Var.c = false;
                        ci8Var.d = false;
                        if (ci8Var.b) {
                            ci8Var.a++;
                            ci8Var.b = false;
                        }
                        ci8Var.setImageResource(R.color.transparent);
                    }
                    if (mlcVar != null) {
                        u84 u84Var = mlcVar.d;
                        if (u84Var != null) {
                            try {
                                u84Var.y1();
                                er4 er4Var = u84Var.S;
                                if (er4Var != null && (tn2Var = er4Var.L) != null) {
                                    int i = tn2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = mlcVar.U() - mlcVar.S();
                        if (!ci8Var.c && !ci8Var.d && !ci8Var.b && U < 5250.0f) {
                            Uri uri = mlcVar.G;
                            int i2 = ci8Var.a + 1;
                            ci8Var.a = i2;
                            Utilities.e.b(new fa5((Object) ci8Var, (Object) uri, i2, (byte) 24));
                            ci8Var.b = true;
                        }
                    }
                    ci8Var.e = mlcVar;
                    break;
                }
                break;
            case 1:
                ci8 ci8Var2 = ((PhotoViewer) m41Var.c).F2;
                int i3 = ci8.r;
                ci8Var2.a();
                break;
            default:
                ci8 ci8Var3 = ((PhotoViewer) m41Var.c).F2;
                int i4 = ci8.r;
                ci8Var3.a();
                break;
        }
    }
}
