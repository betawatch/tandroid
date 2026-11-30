// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o31 b;

    public /* synthetic */ jf8(o31 o31Var, byte b) {
        this.a = b;
        this.b = o31Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        lm2 lm2Var;
        byte b = this.a;
        o31 o31Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) o31Var.c;
                hg8 hg8Var = photoViewer.F2;
                if (hg8Var != null) {
                    jjc jjcVar = photoViewer.G2;
                    if (hg8Var.e != jjcVar) {
                        hg8Var.c = false;
                        hg8Var.d = false;
                        if (hg8Var.b) {
                            hg8Var.a++;
                            hg8Var.b = false;
                        }
                        hg8Var.setImageResource(R.color.transparent);
                    }
                    if (jjcVar != null) {
                        d74 d74Var = jjcVar.d;
                        if (d74Var != null) {
                            try {
                                d74Var.y1();
                                np4 np4Var = d74Var.S;
                                if (np4Var != null && (lm2Var = np4Var.L) != null) {
                                    int i = lm2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = jjcVar.U() - jjcVar.S();
                        if (!hg8Var.c && !hg8Var.d && !hg8Var.b && U < 5250.0f) {
                            Uri uri = jjcVar.G;
                            int i2 = hg8Var.a + 1;
                            hg8Var.a = i2;
                            Utilities.e.c(new m85((Object) hg8Var, (Object) uri, i2, (byte) 23));
                            hg8Var.b = true;
                        }
                    }
                    hg8Var.e = jjcVar;
                    break;
                }
                break;
            case 1:
                hg8 hg8Var2 = ((PhotoViewer) o31Var.c).F2;
                int i3 = hg8.r;
                hg8Var2.a();
                break;
            default:
                hg8 hg8Var3 = ((PhotoViewer) o31Var.c).F2;
                int i4 = hg8.r;
                hg8Var3.a();
                break;
        }
    }
}
