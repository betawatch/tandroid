// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class sk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ sk8(w41 w41Var, byte b) {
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
        no2 no2Var;
        byte b = this.a;
        w41 w41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) w41Var.c;
                sl8 sl8Var = photoViewer.F2;
                if (sl8Var != null) {
                    tpc tpcVar = photoViewer.G2;
                    if (sl8Var.e != tpcVar) {
                        sl8Var.c = false;
                        sl8Var.d = false;
                        if (sl8Var.b) {
                            sl8Var.a++;
                            sl8Var.b = false;
                        }
                        sl8Var.setImageResource(R.color.transparent);
                    }
                    if (tpcVar != null) {
                        q94 q94Var = tpcVar.d;
                        if (q94Var != null) {
                            try {
                                q94Var.y1();
                                hs4 hs4Var = q94Var.S;
                                if (hs4Var != null && (no2Var = hs4Var.L) != null) {
                                    int i = no2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = tpcVar.U() - tpcVar.S();
                        if (!sl8Var.c && !sl8Var.d && !sl8Var.b && U < 5250.0f) {
                            Uri uri = tpcVar.G;
                            int i2 = sl8Var.a + 1;
                            sl8Var.a = i2;
                            Utilities.e.b(new vc5((Object) sl8Var, (Object) uri, i2, (byte) 27));
                            sl8Var.b = true;
                        }
                    }
                    sl8Var.e = tpcVar;
                    break;
                }
                break;
            case 1:
                sl8 sl8Var2 = ((PhotoViewer) w41Var.c).F2;
                int i3 = sl8.r;
                sl8Var2.a();
                break;
            default:
                sl8 sl8Var3 = ((PhotoViewer) w41Var.c).F2;
                int i4 = sl8.r;
                sl8Var3.a();
                break;
        }
    }
}
