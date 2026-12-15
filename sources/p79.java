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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud1 b;

    public /* synthetic */ p79(ud1 ud1Var, byte b) {
        this.a = b;
        this.b = ud1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        jg0 jg0Var;
        byte b = this.a;
        q79 q79Var = null;
        ud1 ud1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) ud1Var.a).get() != null && ((zkb) ud1Var.f) != null && !((AtomicBoolean) ud1Var.b).get()) {
                    TextureView textureView = ((zkb) ud1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) ud1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) ud1Var.g).getHeight()) {
                            ud1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) ud1Var.g);
                        Bitmap bitmap2 = (Bitmap) ud1Var.g;
                        String str = (String) ud1Var.e;
                        if (bitmap2 != null && (jg0Var = (jg0) ((AtomicReference) ud1Var.a).get()) != null && jg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            lp3 lp3Var = new lp3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            lp3Var.d = bitmap2;
                            ae0 ae0Var = (ae0) lp3Var.b;
                            ae0Var.a = width3;
                            ae0Var.b = height3;
                            SparseArray h = jg0Var.h(lp3Var);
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
                                    q79Var = new q79(trim, pointFArr);
                                }
                            }
                        }
                        q79 q79Var2 = (q79) ud1Var.d;
                        if ((q79Var2 != null) == (q79Var != null)) {
                            if (q79Var != null && q79Var2 != null) {
                                PointF[] pointFArr2 = q79Var.b;
                                PointF[] pointFArr3 = q79Var2.b;
                                if (TextUtils.equals(q79Var.a, q79Var2.a)) {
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
                        ud1Var.d = q79Var;
                        bm.f3(new wz8((Object) ud1Var, (Object) q79Var, (byte) 10));
                    }
                    if (!((AtomicBoolean) ud1Var.b).get()) {
                        Utilities.e.a((p79) ud1Var.h);
                        Utilities.e.c((p79) ud1Var.h, ud1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((ekb) ud1Var.c).a(null);
                break;
        }
    }
}
