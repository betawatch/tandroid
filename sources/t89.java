// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class t89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w89 b;

    public /* synthetic */ t89(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        zg0 zg0Var;
        byte b = this.a;
        u89 u89Var = null;
        w89 w89Var = this.b;
        switch (b) {
            case 0:
                if (w89Var.a.get() != null && ((xkb) w89Var.f) != null && !((AtomicBoolean) w89Var.b).get()) {
                    TextureView textureView = ((xkb) w89Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) w89Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) w89Var.g).getHeight()) {
                            w89Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) w89Var.g);
                        Bitmap bitmap2 = (Bitmap) w89Var.g;
                        String str = (String) w89Var.e;
                        if (bitmap2 != null && (zg0Var = (zg0) w89Var.a.get()) != null && zg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            cl2 cl2Var = new cl2((byte) 12);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            cl2Var.d = bitmap2;
                            qe0 qe0Var = (qe0) cl2Var.b;
                            qe0Var.a = width3;
                            qe0Var.b = height3;
                            SparseArray h = zg0Var.h(cl2Var);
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
                                    u89Var = new u89(trim, pointFArr);
                                }
                            }
                        }
                        u89 u89Var2 = (u89) w89Var.d;
                        if ((u89Var2 != null) == (u89Var != null)) {
                            if (u89Var != null && u89Var2 != null) {
                                PointF[] pointFArr2 = u89Var.b;
                                PointF[] pointFArr3 = u89Var2.b;
                                if (TextUtils.equals(u89Var.a, u89Var2.a)) {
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
                        w89Var.d = u89Var;
                        nm.h3(new zw8(w89Var, u89Var, (byte) 29));
                    }
                    if (!((AtomicBoolean) w89Var.b).get()) {
                        Utilities.e.a((t89) w89Var.h);
                        Utilities.e.c((t89) w89Var.h, w89Var.d());
                        break;
                    }
                }
                break;
            default:
                ((dkb) w89Var.c).a(null);
                break;
        }
    }
}
