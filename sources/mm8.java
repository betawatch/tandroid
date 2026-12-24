// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class mm8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t41 b;

    public /* synthetic */ mm8(t41 t41Var, byte b) {
        this.a = b;
        this.b = t41Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lo2 lo2Var;
        byte b = this.a;
        t41 t41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) t41Var.c;
                ln8 ln8Var = photoViewer.F2;
                if (ln8Var != null) {
                    ctc ctcVar = photoViewer.G2;
                    if (ln8Var.e != ctcVar) {
                        ln8Var.c = false;
                        ln8Var.d = false;
                        if (ln8Var.b) {
                            ln8Var.a++;
                            ln8Var.b = false;
                        }
                        ln8Var.setImageResource(R.color.transparent);
                    }
                    if (ctcVar != null) {
                        o94 o94Var = ctcVar.d;
                        if (o94Var != null) {
                            try {
                                o94Var.y1();
                                is4 is4Var = o94Var.S;
                                if (is4Var != null && (lo2Var = is4Var.L) != null) {
                                    int i = lo2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = ctcVar.U() - ctcVar.S();
                        if (!ln8Var.c && !ln8Var.d && !ln8Var.b && U < 5250.0f) {
                            Uri uri = ctcVar.G;
                            int i2 = ln8Var.a + 1;
                            ln8Var.a = i2;
                            Utilities.e.b(new ga5((Object) ln8Var, (Object) uri, i2, (byte) 26));
                            ln8Var.b = true;
                        }
                    }
                    ln8Var.e = ctcVar;
                    break;
                }
                break;
            case 1:
                ln8 ln8Var2 = ((PhotoViewer) t41Var.c).F2;
                int i3 = ln8.r;
                ln8Var2.a();
                break;
            default:
                ln8 ln8Var3 = ((PhotoViewer) t41Var.c).F2;
                int i4 = ln8.r;
                ln8Var3.a();
                break;
        }
    }
}
