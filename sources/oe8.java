// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oe8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n41 b;

    public /* synthetic */ oe8(n41 n41Var, byte b) {
        this.a = b;
        this.b = n41Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        nl2 nl2Var;
        byte b = this.a;
        n41 n41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) n41Var.c;
                lf8 lf8Var = photoViewer.I2;
                if (lf8Var != null) {
                    aof aofVar = photoViewer.J2;
                    if (lf8Var.e != aofVar) {
                        lf8Var.c = false;
                        lf8Var.d = false;
                        if (lf8Var.b) {
                            lf8Var.a++;
                            lf8Var.b = false;
                        }
                        lf8Var.setImageResource(R.color.transparent);
                    }
                    if (aofVar != null) {
                        m64 m64Var = aofVar.d;
                        if (m64Var != null) {
                            try {
                                m64Var.B1();
                                wo4 wo4Var = m64Var.S;
                                if (wo4Var != null && (nl2Var = wo4Var.L) != null) {
                                    int i = nl2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = aofVar.U() - aofVar.S();
                        if (!lf8Var.c && !lf8Var.d && !lf8Var.b && U < 5250.0f) {
                            Uri uri = aofVar.J;
                            int i2 = lf8Var.a + 1;
                            lf8Var.a = i2;
                            Utilities.e.b(new x65((Object) lf8Var, (Object) uri, i2, (byte) 26));
                            lf8Var.b = true;
                        }
                    }
                    lf8Var.e = aofVar;
                    break;
                }
                break;
            case 1:
                lf8 lf8Var2 = ((PhotoViewer) n41Var.c).I2;
                int i3 = lf8.r;
                lf8Var2.a();
                break;
            default:
                lf8 lf8Var3 = ((PhotoViewer) n41Var.c).I2;
                int i4 = lf8.r;
                lf8Var3.a();
                break;
        }
    }
}
