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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class u39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd1 b;

    public /* synthetic */ u39(gd1 gd1Var, byte b) {
        this.a = b;
        this.b = gd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        xf0 xf0Var;
        byte b = this.a;
        v39 v39Var = null;
        gd1 gd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) gd1Var.b).get() != null && ((sgb) gd1Var.f) != null && !((AtomicBoolean) gd1Var.c).get()) {
                    TextureView textureView = ((sgb) gd1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) gd1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) gd1Var.g).getHeight()) {
                            gd1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) gd1Var.g);
                        Bitmap bitmap2 = (Bitmap) gd1Var.g;
                        String str = (String) gd1Var.a;
                        if (bitmap2 != null && (xf0Var = (xf0) ((AtomicReference) gd1Var.b).get()) != null && xf0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            no3 no3Var = new no3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            no3Var.d = bitmap2;
                            od0 od0Var = (od0) no3Var.b;
                            od0Var.a = width3;
                            od0Var.b = height3;
                            SparseArray h = xf0Var.h(no3Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                wf0 wf0Var = (wf0) h.valueAt(i2);
                                String str2 = wf0Var.b;
                                Point[] pointArr = wf0Var.e;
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
                                    v39Var = new v39(trim, pointFArr);
                                }
                            }
                        }
                        v39 v39Var2 = (v39) gd1Var.e;
                        if ((v39Var2 != null) == (v39Var != null)) {
                            if (v39Var != null && v39Var2 != null) {
                                PointF[] pointFArr2 = v39Var.b;
                                PointF[] pointFArr3 = v39Var2.b;
                                if (TextUtils.equals(v39Var.a, v39Var2.a)) {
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
                        gd1Var.e = v39Var;
                        ol.d3(new ms8(gd1Var, v39Var, (byte) 26));
                    }
                    if (!((AtomicBoolean) gd1Var.c).get()) {
                        Utilities.e.a((u39) gd1Var.h);
                        Utilities.e.d((u39) gd1Var.h, gd1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((yfb) gd1Var.d).a(null);
                break;
        }
    }
}
