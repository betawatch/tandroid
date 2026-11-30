// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class be8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o31 b;

    public /* synthetic */ be8(o31 o31Var, byte b) {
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
        km2 km2Var;
        byte b = this.a;
        o31 o31Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) o31Var.c;
                ze8 ze8Var = photoViewer.F2;
                if (ze8Var != null) {
                    bic bicVar = photoViewer.G2;
                    if (ze8Var.e != bicVar) {
                        ze8Var.c = false;
                        ze8Var.d = false;
                        if (ze8Var.b) {
                            ze8Var.a++;
                            ze8Var.b = false;
                        }
                        ze8Var.setImageResource(R.color.transparent);
                    }
                    if (bicVar != null) {
                        b74 b74Var = bicVar.d;
                        if (b74Var != null) {
                            try {
                                b74Var.y1();
                                ip4 ip4Var = b74Var.S;
                                if (ip4Var != null && (km2Var = ip4Var.L) != null) {
                                    int i = km2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = bicVar.U() - bicVar.S();
                        if (!ze8Var.c && !ze8Var.d && !ze8Var.b && U < 5250.0f) {
                            Uri uri = bicVar.G;
                            int i2 = ze8Var.a + 1;
                            ze8Var.a = i2;
                            Utilities.e.c(new i75((Object) ze8Var, (Object) uri, i2, (byte) 23));
                            ze8Var.b = true;
                        }
                    }
                    ze8Var.e = bicVar;
                    break;
                }
                break;
            case 1:
                ze8 ze8Var2 = ((PhotoViewer) o31Var.c).F2;
                int i3 = ze8.r;
                ze8Var2.a();
                break;
            default:
                ze8 ze8Var3 = ((PhotoViewer) o31Var.c).F2;
                int i4 = ze8.r;
                ze8Var3.a();
                break;
        }
    }
}
