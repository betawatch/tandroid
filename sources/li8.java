// default package

import android.R;
import android.net.Uri;
import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class li8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m41 b;

    public /* synthetic */ li8(m41 m41Var, byte b) {
        this.a = b;
        this.b = m41Var;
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
        m41 m41Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) m41Var.c;
                jj8 jj8Var = photoViewer.F2;
                if (jj8Var != null) {
                    bnc bncVar = photoViewer.G2;
                    if (jj8Var.e != bncVar) {
                        jj8Var.c = false;
                        jj8Var.d = false;
                        if (jj8Var.b) {
                            jj8Var.a++;
                            jj8Var.b = false;
                        }
                        jj8Var.setImageResource(R.color.transparent);
                    }
                    if (bncVar != null) {
                        t84 t84Var = bncVar.d;
                        if (t84Var != null) {
                            try {
                                t84Var.y1();
                                mr4 mr4Var = t84Var.S;
                                if (mr4Var != null && (sn2Var = mr4Var.L) != null) {
                                    int i = sn2Var.c;
                                    if (i != 6) {
                                        break;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                        }
                        long U = bncVar.U() - bncVar.S();
                        if (!jj8Var.c && !jj8Var.d && !jj8Var.b && U < 5250.0f) {
                            Uri uri = bncVar.G;
                            int i2 = jj8Var.a + 1;
                            jj8Var.a = i2;
                            Utilities.e.b(new na5((Object) jj8Var, (Object) uri, i2, (byte) 24));
                            jj8Var.b = true;
                        }
                    }
                    jj8Var.e = bncVar;
                    break;
                }
                break;
            case 1:
                jj8 jj8Var2 = ((PhotoViewer) m41Var.c).F2;
                int i3 = jj8.r;
                jj8Var2.a();
                break;
            default:
                jj8 jj8Var3 = ((PhotoViewer) m41Var.c).F2;
                int i4 = jj8.r;
                jj8Var3.a();
                break;
        }
    }
}
