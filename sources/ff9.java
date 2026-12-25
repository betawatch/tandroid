// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf1 b;

    public /* synthetic */ ff9(jf1 jf1Var, byte b) {
        this.a = b;
        this.b = jf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        vh0 vh0Var;
        byte b = this.a;
        gf9 gf9Var = null;
        jf1 jf1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) jf1Var.b).get() != null && ((ztb) jf1Var.f) != null && !((AtomicBoolean) jf1Var.c).get()) {
                    TextureView textureView = ((ztb) jf1Var.f).getTextureView();
                    if (textureView != null) {
                        int width = textureView.getWidth();
                        int height = textureView.getHeight();
                        if (width > 720 || height > 720) {
                            float f = width;
                            float f2 = height;
                            float min = Math.min(720.0f / f, 720.0f / f2);
                            width = (int) (f * min);
                            height = (int) (f2 * min);
                        }
                        int max = Math.max(1, width);
                        int max2 = Math.max(1, height);
                        Bitmap bitmap = (Bitmap) jf1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) jf1Var.g).getHeight()) {
                            jf1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) jf1Var.g);
                        Bitmap bitmap2 = (Bitmap) jf1Var.g;
                        String str = (String) jf1Var.a;
                        if (bitmap2 != null && (vh0Var = (vh0) ((AtomicReference) jf1Var.b).get()) != null && vh0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            z63 z63Var = new z63((byte) 9);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            z63Var.d = bitmap2;
                            lf0 lf0Var = (lf0) z63Var.b;
                            lf0Var.a = width3;
                            lf0Var.b = height3;
                            SparseArray h = vh0Var.h(z63Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                uh0 uh0Var = (uh0) h.valueAt(i2);
                                String str2 = uh0Var.b;
                                Point[] pointArr = uh0Var.e;
                                if (str2 != null) {
                                    String trim = str2.trim();
                                    if (!trim.startsWith(str)) {
                                        if (!trim.startsWith("https://" + str)) {
                                            if (!trim.startsWith("http://" + str)) {
                                            }
                                        }
                                    }
                                    PointF[] pointFArr = new PointF[pointArr.length];
                                    for (int i3 = 0; i3 < pointArr.length; i3++) {
                                        Point point = pointArr[i3];
                                        pointFArr[i3] = new PointF(point.x / width2, point.y / height2);
                                    }
                                    gf9Var = new gf9(trim, pointFArr);
                                }
                            }
                        }
                        gf9 gf9Var2 = (gf9) jf1Var.e;
                        if ((gf9Var2 != null) == (gf9Var != null)) {
                            if (gf9Var != null && gf9Var2 != null) {
                                PointF[] pointFArr2 = gf9Var.b;
                                PointF[] pointFArr3 = gf9Var2.b;
                                if (TextUtils.equals(gf9Var.a, gf9Var2.a)) {
                                    if (pointFArr2 != pointFArr3) {
                                        if (pointFArr2.length == pointFArr3.length) {
                                            while (i < pointFArr2.length) {
                                                i = (Math.abs(pointFArr2[i].x - pointFArr3[i].x) <= 0.001f && Math.abs(pointFArr2[i].y - pointFArr3[i].y) <= 0.001f) ? i + 1 : 0;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        jf1Var.e = gf9Var;
                        cn.g3(new x39(jf1Var, gf9Var, (byte) 24));
                    }
                    if (!((AtomicBoolean) jf1Var.c).get()) {
                        Utilities.e.a((ff9) jf1Var.h);
                        Utilities.e.c((ff9) jf1Var.h, jf1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((ftb) jf1Var.d).a(null);
                break;
        }
    }
}
