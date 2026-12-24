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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd1 b;

    public /* synthetic */ n99(rd1 rd1Var, byte b) {
        this.a = b;
        this.b = rd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        jg0 jg0Var;
        byte b = this.a;
        o99 o99Var = null;
        rd1 rd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) rd1Var.b).get() != null && ((cnb) rd1Var.f) != null && !((AtomicBoolean) rd1Var.c).get()) {
                    TextureView textureView = ((cnb) rd1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) rd1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) rd1Var.g).getHeight()) {
                            rd1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) rd1Var.g);
                        Bitmap bitmap2 = (Bitmap) rd1Var.g;
                        String str = (String) rd1Var.a;
                        if (bitmap2 != null && (jg0Var = (jg0) ((AtomicReference) rd1Var.b).get()) != null && jg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            ue3 ue3Var = new ue3((byte) 5);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            ue3Var.d = bitmap2;
                            ae0 ae0Var = (ae0) ue3Var.b;
                            ae0Var.a = width3;
                            ae0Var.b = height3;
                            SparseArray h = jg0Var.h(ue3Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                ig0 ig0Var = (ig0) h.valueAt(i2);
                                String str2 = ig0Var.b;
                                Point[] pointArr = ig0Var.e;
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
                                    o99Var = new o99(trim, pointFArr);
                                }
                            }
                        }
                        o99 o99Var2 = (o99) rd1Var.e;
                        if ((o99Var2 != null) == (o99Var != null)) {
                            if (o99Var != null && o99Var2 != null) {
                                PointF[] pointFArr2 = o99Var.b;
                                PointF[] pointFArr3 = o99Var2.b;
                                if (TextUtils.equals(o99Var.a, o99Var2.a)) {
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
                        rd1Var.e = o99Var;
                        bm.g3(new d09(rd1Var, o99Var, (byte) 15));
                    }
                    if (!((AtomicBoolean) rd1Var.c).get()) {
                        Utilities.e.a((n99) rd1Var.h);
                        Utilities.e.c((n99) rd1Var.h, rd1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((hmb) rd1Var.d).a(null);
                break;
        }
    }
}
