// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d19 b;

    public /* synthetic */ a19(d19 d19Var, byte b) {
        this.a = b;
        this.b = d19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ag0 ag0Var;
        byte b = this.a;
        b19 b19Var = null;
        d19 d19Var = this.b;
        switch (b) {
            case 0:
                if (d19Var.a.get() != null && ((xdb) d19Var.f) != null && !((AtomicBoolean) d19Var.b).get()) {
                    TextureView textureView = ((xdb) d19Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) d19Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) d19Var.g).getHeight()) {
                            d19Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) d19Var.g);
                        Bitmap bitmap2 = (Bitmap) d19Var.g;
                        String str = (String) d19Var.e;
                        if (bitmap2 != null && (ag0Var = (ag0) d19Var.a.get()) != null && ag0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            wn3 wn3Var = new wn3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            wn3Var.d = bitmap2;
                            rd0 rd0Var = (rd0) wn3Var.b;
                            rd0Var.a = width3;
                            rd0Var.b = height3;
                            SparseArray h = ag0Var.h(wn3Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                zf0 zf0Var = (zf0) h.valueAt(i2);
                                String str2 = zf0Var.b;
                                Point[] pointArr = zf0Var.e;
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
                                    b19Var = new b19(trim, pointFArr);
                                }
                            }
                        }
                        b19 b19Var2 = (b19) d19Var.d;
                        if ((b19Var2 != null) == (b19Var != null)) {
                            if (b19Var != null && b19Var2 != null) {
                                PointF[] pointFArr2 = b19Var.b;
                                PointF[] pointFArr3 = b19Var2.b;
                                if (TextUtils.equals(b19Var.a, b19Var2.a)) {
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
                        d19Var.d = b19Var;
                        hm.c3(new lr8(d19Var, b19Var, (byte) 22));
                    }
                    if (!((AtomicBoolean) d19Var.b).get()) {
                        Utilities.e.a((a19) d19Var.h);
                        Utilities.e.d((a19) d19Var.h, d19Var.d());
                        break;
                    }
                }
                break;
            default:
                ((ddb) d19Var.c).a(null);
                break;
        }
    }
}
