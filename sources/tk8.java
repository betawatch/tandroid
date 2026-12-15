// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ tk8(w41 w41Var, byte b) {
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
                tl8 tl8Var = photoViewer.F2;
                if (tl8Var != null) {
                    vpc vpcVar = photoViewer.G2;
                    if (tl8Var.e != vpcVar) {
                        tl8Var.c = false;
                        tl8Var.d = false;
                        if (tl8Var.b) {
                            tl8Var.a++;
                            tl8Var.b = false;
                        }
                        tl8Var.setImageResource(R.color.transparent);
                    }
                    if (vpcVar != null) {
                        r94 r94Var = vpcVar.d;
                        if (r94Var != null) {
                            try {
                                r94Var.y1();
                                is4 is4Var = r94Var.S;
                                if (is4Var != null && (no2Var = is4Var.L) != null) {
                                    int i = no2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = vpcVar.U() - vpcVar.S();
                        if (!tl8Var.c && !tl8Var.d && !tl8Var.b && U < 5250.0f) {
                            Uri uri = vpcVar.G;
                            int i2 = tl8Var.a + 1;
                            tl8Var.a = i2;
                            Utilities.e.b(new wc5((Object) tl8Var, (Object) uri, i2, (byte) 27));
                            tl8Var.b = true;
                        }
                    }
                    tl8Var.e = vpcVar;
                    break;
                }
                break;
            case 1:
                tl8 tl8Var2 = ((PhotoViewer) w41Var.c).F2;
                int i3 = tl8.r;
                tl8Var2.a();
                break;
            default:
                tl8 tl8Var3 = ((PhotoViewer) w41Var.c).F2;
                int i4 = tl8.r;
                tl8Var3.a();
                break;
        }
    }
}
