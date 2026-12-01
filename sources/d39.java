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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc1 b;

    public /* synthetic */ d39(uc1 uc1Var, byte b) {
        this.a = b;
        this.b = uc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        kf0 kf0Var;
        byte b = this.a;
        e39 e39Var = null;
        uc1 uc1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) uc1Var.b).get() != null && ((zfb) uc1Var.f) != null && !((AtomicBoolean) uc1Var.c).get()) {
                    TextureView textureView = ((zfb) uc1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) uc1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) uc1Var.g).getHeight()) {
                            uc1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) uc1Var.g);
                        Bitmap bitmap2 = (Bitmap) uc1Var.g;
                        String str = (String) uc1Var.a;
                        if (bitmap2 != null && (kf0Var = (kf0) ((AtomicReference) uc1Var.b).get()) != null && kf0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            vn3 vn3Var = new vn3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            vn3Var.d = bitmap2;
                            bd0 bd0Var = (bd0) vn3Var.b;
                            bd0Var.a = width3;
                            bd0Var.b = height3;
                            SparseArray h = kf0Var.h(vn3Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                jf0 jf0Var = (jf0) h.valueAt(i2);
                                String str2 = jf0Var.b;
                                Point[] pointArr = jf0Var.e;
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
                                    e39Var = new e39(trim, pointFArr);
                                }
                            }
                        }
                        e39 e39Var2 = (e39) uc1Var.e;
                        if ((e39Var2 != null) == (e39Var != null)) {
                            if (e39Var != null && e39Var2 != null) {
                                PointF[] pointFArr2 = e39Var.b;
                                PointF[] pointFArr3 = e39Var2.b;
                                if (TextUtils.equals(e39Var.a, e39Var2.a)) {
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
                        uc1Var.e = e39Var;
                        gl.d3(new is8(uc1Var, e39Var, (byte) 25));
                    }
                    if (!((AtomicBoolean) uc1Var.c).get()) {
                        Utilities.e.a((d39) uc1Var.h);
                        Utilities.e.d((d39) uc1Var.h, uc1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((efb) uc1Var.d).a(null);
                break;
        }
    }
}
