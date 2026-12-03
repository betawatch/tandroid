// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l41 b;

    public /* synthetic */ dh8(l41 l41Var, byte b) {
        this.a = b;
        this.b = l41Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        sn2 sn2Var;
        byte b = this.a;
        l41 l41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) l41Var.c;
                bi8 bi8Var = photoViewer.F2;
                if (bi8Var != null) {
                    llc llcVar = photoViewer.G2;
                    if (bi8Var.e != llcVar) {
                        bi8Var.c = false;
                        bi8Var.d = false;
                        if (bi8Var.b) {
                            bi8Var.a++;
                            bi8Var.b = false;
                        }
                        bi8Var.setImageResource(R.color.transparent);
                    }
                    if (llcVar != null) {
                        t84 t84Var = llcVar.d;
                        if (t84Var != null) {
                            try {
                                t84Var.y1();
                                cr4 cr4Var = t84Var.S;
                                if (cr4Var != null && (sn2Var = cr4Var.L) != null) {
                                    int i = sn2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = llcVar.U() - llcVar.S();
                        if (!bi8Var.c && !bi8Var.d && !bi8Var.b && U < 5250.0f) {
                            Uri uri = llcVar.G;
                            int i2 = bi8Var.a + 1;
                            bi8Var.a = i2;
                            Utilities.e.c(new da5((Object) bi8Var, (Object) uri, i2, (byte) 24));
                            bi8Var.b = true;
                        }
                    }
                    bi8Var.e = llcVar;
                    break;
                }
                break;
            case 1:
                bi8 bi8Var2 = ((PhotoViewer) l41Var.c).F2;
                int i3 = bi8.r;
                bi8Var2.a();
                break;
            default:
                bi8 bi8Var3 = ((PhotoViewer) l41Var.c).F2;
                int i4 = bi8.r;
                bi8Var3.a();
                break;
        }
    }
}
