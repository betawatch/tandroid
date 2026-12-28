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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd1 b;

    public /* synthetic */ a79(wd1 wd1Var, byte b) {
        this.a = b;
        this.b = wd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        zg0 zg0Var;
        byte b = this.a;
        b79 b79Var = null;
        wd1 wd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) wd1Var.b).get() != null && ((cjb) wd1Var.f) != null && !((AtomicBoolean) wd1Var.c).get()) {
                    TextureView textureView = ((cjb) wd1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) wd1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) wd1Var.g).getHeight()) {
                            wd1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) wd1Var.g);
                        Bitmap bitmap2 = (Bitmap) wd1Var.g;
                        String str = (String) wd1Var.a;
                        if (bitmap2 != null && (zg0Var = (zg0) ((AtomicReference) wd1Var.b).get()) != null && zg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            bl2 bl2Var = new bl2((byte) 12);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            bl2Var.d = bitmap2;
                            qe0 qe0Var = (qe0) bl2Var.b;
                            qe0Var.a = width3;
                            qe0Var.b = height3;
                            SparseArray h = zg0Var.h(bl2Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                yg0 yg0Var = (yg0) h.valueAt(i2);
                                String str2 = yg0Var.b;
                                Point[] pointArr = yg0Var.e;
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
                                    b79Var = new b79(trim, pointFArr);
                                }
                            }
                        }
                        b79 b79Var2 = (b79) wd1Var.e;
                        if ((b79Var2 != null) == (b79Var != null)) {
                            if (b79Var != null && b79Var2 != null) {
                                PointF[] pointFArr2 = b79Var.b;
                                PointF[] pointFArr3 = b79Var2.b;
                                if (TextUtils.equals(b79Var.a, b79Var2.a)) {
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
                        wd1Var.e = b79Var;
                        nm.h3(new fw8(wd1Var, b79Var, (byte) 24));
                    }
                    if (!((AtomicBoolean) wd1Var.c).get()) {
                        Utilities.e.a((a79) wd1Var.h);
                        Utilities.e.c((a79) wd1Var.h, wd1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((iib) wd1Var.d).a(null);
                break;
        }
    }
}
