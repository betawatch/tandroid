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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef1 b;

    public /* synthetic */ af9(ef1 ef1Var, byte b) {
        this.a = b;
        this.b = ef1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        sh0 sh0Var;
        byte b = this.a;
        bf9 bf9Var = null;
        ef1 ef1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) ef1Var.b).get() != null && ((stb) ef1Var.f) != null && !((AtomicBoolean) ef1Var.c).get()) {
                    TextureView textureView = ((stb) ef1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) ef1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) ef1Var.g).getHeight()) {
                            ef1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) ef1Var.g);
                        Bitmap bitmap2 = (Bitmap) ef1Var.g;
                        String str = (String) ef1Var.a;
                        if (bitmap2 != null && (sh0Var = (sh0) ((AtomicReference) ef1Var.b).get()) != null && sh0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            s63 s63Var = new s63((byte) 9);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            s63Var.d = bitmap2;
                            jf0 jf0Var = (jf0) s63Var.b;
                            jf0Var.a = width3;
                            jf0Var.b = height3;
                            SparseArray h = sh0Var.h(s63Var);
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
                                    bf9Var = new bf9(trim, pointFArr);
                                }
                            }
                        }
                        bf9 bf9Var2 = (bf9) ef1Var.e;
                        if ((bf9Var2 != null) == (bf9Var != null)) {
                            if (bf9Var != null && bf9Var2 != null) {
                                PointF[] pointFArr2 = bf9Var.b;
                                PointF[] pointFArr3 = bf9Var2.b;
                                if (TextUtils.equals(bf9Var.a, bf9Var2.a)) {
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
                        ef1Var.e = bf9Var;
                        an.h3(new s39(ef1Var, bf9Var, (byte) 24));
                    }
                    if (!((AtomicBoolean) ef1Var.c).get()) {
                        Utilities.e.a((af9) ef1Var.h);
                        Utilities.e.c((af9) ef1Var.h, ef1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((wsb) ef1Var.d).a(null);
                break;
        }
    }
}
