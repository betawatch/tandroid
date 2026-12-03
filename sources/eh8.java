// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class eh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l41 b;

    public /* synthetic */ eh8(l41 l41Var, byte b) {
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
                        t84 t84Var = mlcVar.d;
                        if (t84Var != null) {
                            try {
                                t84Var.y1();
                                dr4 dr4Var = t84Var.S;
                                if (dr4Var != null && (sn2Var = dr4Var.L) != null) {
                                    int i = sn2Var.c;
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
                            Utilities.e.c(new ea5((Object) ci8Var, (Object) uri, i2, (byte) 24));
                            ci8Var.b = true;
                        }
                    }
                    ci8Var.e = mlcVar;
                    break;
                }
                break;
            case 1:
                ci8 ci8Var2 = ((PhotoViewer) l41Var.c).F2;
                int i3 = ci8.r;
                ci8Var2.a();
                break;
            default:
                ci8 ci8Var3 = ((PhotoViewer) l41Var.c).F2;
                int i4 = ci8.r;
                ci8Var3.a();
                break;
        }
    }
}
