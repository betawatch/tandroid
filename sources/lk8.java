// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lk8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e51 b;

    public /* synthetic */ lk8(e51 e51Var, byte b) {
        this.a = b;
        this.b = e51Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x005b, code lost:
    
        if (r1 != 7) goto L28;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        wn2 wn2Var;
        byte b = this.a;
        e51 e51Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) e51Var.c;
                il8 il8Var = photoViewer.I2;
                if (il8Var != null) {
                    ccf ccfVar = photoViewer.J2;
                    if (il8Var.e != ccfVar) {
                        il8Var.c = false;
                        il8Var.d = false;
                        if (il8Var.b) {
                            il8Var.a++;
                            il8Var.b = false;
                        }
                        il8Var.setImageResource(R.color.transparent);
                    }
                    if (ccfVar != null) {
                        ea4 ea4Var = ccfVar.d;
                        if (ea4Var != null) {
                            try {
                                ea4Var.B1();
                                dt4 dt4Var = ea4Var.S;
                                if (dt4Var != null && (wn2Var = dt4Var.L) != null) {
                                    int i = wn2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = ccfVar.U() - ccfVar.S();
                        if (!il8Var.c && !il8Var.d && !il8Var.b && U < 5250.0f) {
                            Uri uri = ccfVar.J;
                            int i2 = il8Var.a + 1;
                            il8Var.a = i2;
                            Utilities.e.b(new lb5((Object) il8Var, (Object) uri, i2, (byte) 26));
                            il8Var.b = true;
                        }
                    }
                    il8Var.e = ccfVar;
                    break;
                }
                break;
            case 1:
                il8 il8Var2 = ((PhotoViewer) e51Var.c).I2;
                int i3 = il8.r;
                il8Var2.a();
                break;
            default:
                il8 il8Var3 = ((PhotoViewer) e51Var.c).I2;
                int i4 = il8.r;
                il8Var3.a();
                break;
        }
    }
}
