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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff1 b;

    public /* synthetic */ ag9(ff1 ff1Var, byte b) {
        this.a = b;
        this.b = ff1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        sh0 sh0Var;
        byte b = this.a;
        bg9 bg9Var = null;
        ff1 ff1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) ff1Var.b).get() != null && ((rub) ff1Var.f) != null && !((AtomicBoolean) ff1Var.c).get()) {
                    TextureView textureView = ((rub) ff1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) ff1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) ff1Var.g).getHeight()) {
                            ff1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) ff1Var.g);
                        Bitmap bitmap2 = (Bitmap) ff1Var.g;
                        String str = (String) ff1Var.a;
                        if (bitmap2 != null && (sh0Var = (sh0) ((AtomicReference) ff1Var.b).get()) != null && sh0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            t63 t63Var = new t63((byte) 9);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            t63Var.d = bitmap2;
                            jf0 jf0Var = (jf0) t63Var.b;
                            jf0Var.a = width3;
                            jf0Var.b = height3;
                            SparseArray h = sh0Var.h(t63Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                rh0 rh0Var = (rh0) h.valueAt(i2);
                                String str2 = rh0Var.b;
                                Point[] pointArr = rh0Var.e;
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
                                    bg9Var = new bg9(trim, pointFArr);
                                }
                            }
                        }
                        bg9 bg9Var2 = (bg9) ff1Var.e;
                        if ((bg9Var2 != null) == (bg9Var != null)) {
                            if (bg9Var != null && bg9Var2 != null) {
                                PointF[] pointFArr2 = bg9Var.b;
                                PointF[] pointFArr3 = bg9Var2.b;
                                if (TextUtils.equals(bg9Var.a, bg9Var2.a)) {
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
                        ff1Var.e = bg9Var;
                        an.h3(new g49(ff1Var, bg9Var, (byte) 27));
                    }
                    if (!((AtomicBoolean) ff1Var.c).get()) {
                        Utilities.e.a((ag9) ff1Var.h);
                        Utilities.e.c((ag9) ff1Var.h, ff1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((vtb) ff1Var.d).a(null);
                break;
        }
    }
}
