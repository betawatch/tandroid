// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class pk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w41 b;

    public /* synthetic */ pk8(w41 w41Var, byte b) {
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
                pl8 pl8Var = photoViewer.F2;
                if (pl8Var != null) {
                    mpc mpcVar = photoViewer.G2;
                    if (pl8Var.e != mpcVar) {
                        pl8Var.c = false;
                        pl8Var.d = false;
                        if (pl8Var.b) {
                            pl8Var.a++;
                            pl8Var.b = false;
                        }
                        pl8Var.setImageResource(R.color.transparent);
                    }
                    if (mpcVar != null) {
                        o94 o94Var = mpcVar.d;
                        if (o94Var != null) {
                            try {
                                o94Var.y1();
                                fs4 fs4Var = o94Var.S;
                                if (fs4Var != null && (no2Var = fs4Var.L) != null) {
                                    int i = no2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = mpcVar.U() - mpcVar.S();
                        if (!pl8Var.c && !pl8Var.d && !pl8Var.b && U < 5250.0f) {
                            Uri uri = mpcVar.G;
                            int i2 = pl8Var.a + 1;
                            pl8Var.a = i2;
                            Utilities.e.b(new tc5((Object) pl8Var, (Object) uri, i2, (byte) 26));
                            pl8Var.b = true;
                        }
                    }
                    pl8Var.e = mpcVar;
                    break;
                }
                break;
            case 1:
                pl8 pl8Var2 = ((PhotoViewer) w41Var.c).F2;
                int i3 = pl8.r;
                pl8Var2.a();
                break;
            default:
                pl8 pl8Var3 = ((PhotoViewer) w41Var.c).F2;
                int i4 = pl8.r;
                pl8Var3.a();
                break;
        }
    }
}
