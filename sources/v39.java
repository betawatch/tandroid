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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class v39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd1 b;

    public /* synthetic */ v39(hd1 hd1Var, byte b) {
        this.a = b;
        this.b = hd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        yf0 yf0Var;
        byte b = this.a;
        w39 w39Var = null;
        hd1 hd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) hd1Var.b).get() != null && ((tgb) hd1Var.f) != null && !((AtomicBoolean) hd1Var.c).get()) {
                    TextureView textureView = ((tgb) hd1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) hd1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) hd1Var.g).getHeight()) {
                            hd1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) hd1Var.g);
                        Bitmap bitmap2 = (Bitmap) hd1Var.g;
                        String str = (String) hd1Var.a;
                        if (bitmap2 != null && (yf0Var = (yf0) ((AtomicReference) hd1Var.b).get()) != null && yf0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            oo3 oo3Var = new oo3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            oo3Var.d = bitmap2;
                            pd0 pd0Var = (pd0) oo3Var.b;
                            pd0Var.a = width3;
                            pd0Var.b = height3;
                            SparseArray h = yf0Var.h(oo3Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                xf0 xf0Var = (xf0) h.valueAt(i2);
                                String str2 = xf0Var.b;
                                Point[] pointArr = xf0Var.e;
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
                                    w39Var = new w39(trim, pointFArr);
                                }
                            }
                        }
                        w39 w39Var2 = (w39) hd1Var.e;
                        if ((w39Var2 != null) == (w39Var != null)) {
                            if (w39Var != null && w39Var2 != null) {
                                PointF[] pointFArr2 = w39Var.b;
                                PointF[] pointFArr3 = w39Var2.b;
                                if (TextUtils.equals(w39Var.a, w39Var2.a)) {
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
                        hd1Var.e = w39Var;
                        pl.e3(new ns8(hd1Var, w39Var, (byte) 26));
                    }
                    if (!((AtomicBoolean) hd1Var.c).get()) {
                        Utilities.e.a((v39) hd1Var.h);
                        Utilities.e.c((v39) hd1Var.h, hd1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((yfb) hd1Var.d).a(null);
                break;
        }
    }
}
