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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class l69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd1 b;

    public /* synthetic */ l69(rd1 rd1Var, byte b) {
        this.a = b;
        this.b = rd1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        ig0 ig0Var;
        byte b = this.a;
        m69 m69Var = null;
        rd1 rd1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) rd1Var.b).get() != null && ((gjb) rd1Var.f) != null && !((AtomicBoolean) rd1Var.c).get()) {
                    TextureView textureView = ((gjb) rd1Var.f).getTextureView();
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
                        if (bitmap2 != null && (ig0Var = (ig0) ((AtomicReference) rd1Var.b).get()) != null && ig0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            wo3 wo3Var = new wo3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            wo3Var.d = bitmap2;
                            zd0 zd0Var = (zd0) wo3Var.b;
                            zd0Var.a = width3;
                            zd0Var.b = height3;
                            SparseArray h = ig0Var.h(wo3Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                hg0 hg0Var = (hg0) h.valueAt(i2);
                                String str2 = hg0Var.b;
                                Point[] pointArr = hg0Var.e;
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
                                    m69Var = new m69(trim, pointFArr);
                                }
                            }
                        }
                        m69 m69Var2 = (m69) rd1Var.e;
                        if ((m69Var2 != null) == (m69Var != null)) {
                            if (m69Var != null && m69Var2 != null) {
                                PointF[] pointFArr2 = m69Var.b;
                                PointF[] pointFArr3 = m69Var2.b;
                                if (TextUtils.equals(m69Var.a, m69Var2.a)) {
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
                        rd1Var.e = m69Var;
                        am.f3(new iz8(rd1Var, m69Var, (byte) 9));
                    }
                    if (!((AtomicBoolean) rd1Var.c).get()) {
                        Utilities.e.a((l69) rd1Var.h);
                        Utilities.e.c((l69) rd1Var.h, rd1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((kib) rd1Var.d).a(null);
                break;
        }
    }
}
