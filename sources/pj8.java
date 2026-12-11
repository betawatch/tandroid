// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class pj8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ pj8(w41 w41Var, byte b) {
        this.a = b;
        this.b = w41Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bo2 bo2Var;
        byte b = this.a;
        w41 w41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) w41Var.c;
                pk8 pk8Var = photoViewer.F2;
                if (pk8Var != null) {
                    tnc tncVar = photoViewer.G2;
                    if (pk8Var.e != tncVar) {
                        pk8Var.c = false;
                        pk8Var.d = false;
                        if (pk8Var.b) {
                            pk8Var.a++;
                            pk8Var.b = false;
                        }
                        pk8Var.setImageResource(R.color.transparent);
                    }
                    if (tncVar != null) {
                        a94 a94Var = tncVar.d;
                        if (a94Var != null) {
                            try {
                                a94Var.y1();
                                sr4 sr4Var = a94Var.S;
                                if (sr4Var != null && (bo2Var = sr4Var.L) != null) {
                                    int i = bo2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = tncVar.U() - tncVar.S();
                        if (!pk8Var.c && !pk8Var.d && !pk8Var.b && U < 5250.0f) {
                            Uri uri = tncVar.G;
                            int i2 = pk8Var.a + 1;
                            pk8Var.a = i2;
                            Utilities.e.b(new yb5((Object) pk8Var, (Object) uri, i2, (byte) 26));
                            pk8Var.b = true;
                        }
                    }
                    pk8Var.e = tncVar;
                    break;
                }
                break;
            case 1:
                pk8 pk8Var2 = ((PhotoViewer) w41Var.c).F2;
                int i3 = pk8.r;
                pk8Var2.a();
                break;
            default:
                pk8 pk8Var3 = ((PhotoViewer) w41Var.c).F2;
                int i4 = pk8.r;
                pk8Var3.a();
                break;
        }
    }
}
