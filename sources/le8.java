// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n41 b;

    public /* synthetic */ le8(n41 n41Var, byte b) {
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
        in2 in2Var;
        byte b = this.a;
        n41 n41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) n41Var.c;
                jf8 jf8Var = photoViewer.F2;
                if (jf8Var != null) {
                    mic micVar = photoViewer.G2;
                    if (jf8Var.e != micVar) {
                        jf8Var.c = false;
                        jf8Var.d = false;
                        if (jf8Var.b) {
                            jf8Var.a++;
                            jf8Var.b = false;
                        }
                        jf8Var.setImageResource(R.color.transparent);
                    }
                    if (micVar != null) {
                        v74 v74Var = micVar.d;
                        if (v74Var != null) {
                            try {
                                v74Var.y1();
                                np4 np4Var = v74Var.S;
                                if (np4Var != null && (in2Var = np4Var.L) != null) {
                                    int i = in2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = micVar.U() - micVar.S();
                        if (!jf8Var.c && !jf8Var.d && !jf8Var.b && U < 5250.0f) {
                            Uri uri = micVar.G;
                            int i2 = jf8Var.a + 1;
                            jf8Var.a = i2;
                            Utilities.e.c(new d85((Object) jf8Var, (Object) uri, i2, (byte) 23));
                            jf8Var.b = true;
                        }
                    }
                    jf8Var.e = micVar;
                    break;
                }
                break;
            case 1:
                jf8 jf8Var2 = ((PhotoViewer) n41Var.c).F2;
                int i3 = jf8.r;
                jf8Var2.a();
                break;
            default:
                jf8 jf8Var3 = ((PhotoViewer) n41Var.c).F2;
                int i4 = jf8.r;
                jf8Var3.a();
                break;
        }
    }
}
