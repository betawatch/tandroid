// default package

import android.view.WindowManager;
import java.util.Arrays;
import java.util.Locale;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SecretMediaViewer b;

    public /* synthetic */ cga(SecretMediaViewer secretMediaViewer, byte b) {
        this.a = b;
        this.b = secretMediaViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Locale locale;
        String format;
        byte b = this.a;
        byte b2 = 4;
        SecretMediaViewer secretMediaViewer = this.b;
        switch (b) {
            case 0:
                secretMediaViewer.M0 = null;
                secretMediaViewer.o0 = (byte) 0;
                secretMediaViewer.e.setLayerType(0, null);
                secretMediaViewer.e.setVisibility(4);
                secretMediaViewer.s = false;
                secretMediaViewer.P = null;
                secretMediaViewer.O = false;
                secretMediaViewer.j();
                cn.h3(new cga(secretMediaViewer, b2), 50L);
                break;
            case 1:
                wga wgaVar = secretMediaViewer.e;
                if (wgaVar != null) {
                    wgaVar.setLayerType(0, null);
                    secretMediaViewer.e.setVisibility(4);
                    secretMediaViewer.o0 = (byte) 0;
                    secretMediaViewer.s = false;
                    secretMediaViewer.P = null;
                    secretMediaViewer.O = false;
                    secretMediaViewer.j();
                    cn.h3(new cga(secretMediaViewer, b2), 50L);
                    secretMediaViewer.e.setScaleX(1.0f);
                    secretMediaViewer.e.setScaleY(1.0f);
                    break;
                }
                break;
            case 2:
                ys8 ys8Var = secretMediaViewer.H;
                if (ys8Var != null) {
                    long S = ys8Var.S();
                    long U = secretMediaViewer.H.U();
                    if (U == -9223372036854775807L) {
                        S = 0;
                        U = 0;
                    }
                    if (U > 0) {
                        u2d u2dVar = secretMediaViewer.S;
                        if (!u2dVar.f) {
                            u2dVar.h(false, S / U);
                            secretMediaViewer.T.invalidate();
                        }
                    }
                    int[] iArr = secretMediaViewer.l1;
                    Arrays.fill(iArr, 0);
                    int[] iArr2 = secretMediaViewer.m1;
                    Arrays.fill(iArr2, 0);
                    ys8 ys8Var2 = secretMediaViewer.H;
                    if (ys8Var2 != null) {
                        long max = Math.max(0L, ys8Var2.S()) / 1000;
                        long max2 = Math.max(0L, secretMediaViewer.H.U()) / 1000;
                        iArr[0] = (int) (max / 60);
                        iArr[1] = (int) (max % 60);
                        iArr2[0] = (int) (max2 / 60);
                        iArr2[1] = (int) (max2 % 60);
                    }
                    int i = iArr[0];
                    if (i >= 60) {
                        locale = Locale.ROOT;
                        format = String.format(locale, "%02d:%02d:%02d", Integer.valueOf(i / 60), Integer.valueOf(iArr[0] % 60), Integer.valueOf(iArr[1]));
                    } else {
                        locale = Locale.ROOT;
                        format = String.format(locale, "%02d:%02d", Integer.valueOf(i), Integer.valueOf(iArr[1]));
                    }
                    int i2 = iArr2[0];
                    String format2 = i2 >= 60 ? String.format(locale, "%02d:%02d:%02d", Integer.valueOf(i2 / 60), Integer.valueOf(iArr2[0] % 60), Integer.valueOf(iArr2[1])) : String.format(locale, "%02d:%02d", Integer.valueOf(i2), Integer.valueOf(iArr2[1]));
                    secretMediaViewer.U.l(format + " / " + format2, false);
                    if (secretMediaViewer.H.c0()) {
                        cn.h3(secretMediaViewer.k1, 17L);
                        break;
                    }
                }
                break;
            case 3:
                secretMediaViewer.n(false, true);
                break;
            default:
                zz5 zz5Var = secretMediaViewer.k0;
                if (zz5Var != null) {
                    zz5Var.a();
                    secretMediaViewer.k0 = null;
                }
                secretMediaViewer.h.f0(null);
                try {
                    if (secretMediaViewer.d.getParent() != null) {
                        ((WindowManager) secretMediaViewer.b.getSystemService("window")).removeView(secretMediaViewer.d);
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                secretMediaViewer.l0 = false;
                break;
        }
    }

    public /* synthetic */ cga(SecretMediaViewer secretMediaViewer, du8 du8Var, byte b) {
        this.a = b;
        this.b = secretMediaViewer;
    }
}
