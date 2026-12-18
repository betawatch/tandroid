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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class me9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ le1 b;

    public /* synthetic */ me9(le1 le1Var, byte b) {
        this.a = b;
        this.b = le1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ug0 ug0Var;
        byte b = this.a;
        ne9 ne9Var = null;
        le1 le1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) le1Var.a).get() != null && ((wsb) le1Var.f) != null && !((AtomicBoolean) le1Var.b).get()) {
                    TextureView textureView = ((wsb) le1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) le1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) le1Var.g).getHeight()) {
                            le1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) le1Var.g);
                        Bitmap bitmap2 = (Bitmap) le1Var.g;
                        String str = (String) le1Var.e;
                        if (bitmap2 != null && (ug0Var = (ug0) ((AtomicReference) le1Var.a).get()) != null && ug0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            re3 re3Var = new re3((byte) 8);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            re3Var.d = bitmap2;
                            le0 le0Var = (le0) re3Var.b;
                            le0Var.a = width3;
                            le0Var.b = height3;
                            SparseArray h = ug0Var.h(re3Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                tg0 tg0Var = (tg0) h.valueAt(i2);
                                String str2 = tg0Var.b;
                                Point[] pointArr = tg0Var.e;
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
                                    ne9Var = new ne9(trim, pointFArr);
                                }
                            }
                        }
                        ne9 ne9Var2 = (ne9) le1Var.d;
                        if ((ne9Var2 != null) == (ne9Var != null)) {
                            if (ne9Var != null && ne9Var2 != null) {
                                PointF[] pointFArr2 = ne9Var.b;
                                PointF[] pointFArr3 = ne9Var2.b;
                                if (TextUtils.equals(ne9Var.a, ne9Var2.a)) {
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
                        le1Var.d = ne9Var;
                        cm.f3(new k39(le1Var, ne9Var, (byte) 23));
                    }
                    if (!((AtomicBoolean) le1Var.b).get()) {
                        Utilities.e.a((me9) le1Var.h);
                        Utilities.e.c((me9) le1Var.h, le1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((asb) le1Var.c).a(null);
                break;
        }
    }
}
