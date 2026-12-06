// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ti8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r41 b;

    public /* synthetic */ ti8(r41 r41Var, byte b) {
        this.a = b;
        this.b = r41Var;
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
        r41 r41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) r41Var.c;
                rj8 rj8Var = photoViewer.F2;
                if (rj8Var != null) {
                    inc incVar = photoViewer.G2;
                    if (rj8Var.e != incVar) {
                        rj8Var.c = false;
                        rj8Var.d = false;
                        if (rj8Var.b) {
                            rj8Var.a++;
                            rj8Var.b = false;
                        }
                        rj8Var.setImageResource(R.color.transparent);
                    }
                    if (incVar != null) {
                        x84 x84Var = incVar.d;
                        if (x84Var != null) {
                            try {
                                x84Var.y1();
                                or4 or4Var = x84Var.S;
                                if (or4Var != null && (wn2Var = or4Var.L) != null) {
                                    int i = wn2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = incVar.U() - incVar.S();
                        if (!rj8Var.c && !rj8Var.d && !rj8Var.b && U < 5250.0f) {
                            Uri uri = incVar.G;
                            int i2 = rj8Var.a + 1;
                            rj8Var.a = i2;
                            Utilities.e.b(new ta5((Object) rj8Var, (Object) uri, i2, (byte) 24));
                            rj8Var.b = true;
                        }
                    }
                    rj8Var.e = incVar;
                    break;
                }
                break;
            case 1:
                rj8 rj8Var2 = ((PhotoViewer) r41Var.c).F2;
                int i3 = rj8.r;
                rj8Var2.a();
                break;
            default:
                rj8 rj8Var3 = ((PhotoViewer) r41Var.c).F2;
                int i4 = rj8.r;
                rj8Var3.a();
                break;
        }
    }
}
