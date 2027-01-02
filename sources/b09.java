// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class b09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e09 b;

    public /* synthetic */ b09(e09 e09Var, byte b) {
        this.a = b;
        this.b = e09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        sg0 sg0Var;
        byte b = this.a;
        c09 c09Var = null;
        e09 e09Var = this.b;
        switch (b) {
            case 0:
                if (e09Var.a.get() != null && ((k8b) e09Var.f) != null && !((AtomicBoolean) e09Var.b).get()) {
                    TextureView textureView = ((k8b) e09Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) e09Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) e09Var.g).getHeight()) {
                            e09Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) e09Var.g);
                        Bitmap bitmap2 = (Bitmap) e09Var.g;
                        String str = (String) e09Var.e;
                        if (bitmap2 != null && (sg0Var = (sg0) e09Var.a.get()) != null && sg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            qg2 qg2Var = new qg2((byte) 16);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            qg2Var.d = bitmap2;
                            ke0 ke0Var = (ke0) qg2Var.b;
                            ke0Var.a = width3;
                            ke0Var.b = height3;
                            SparseArray q = sg0Var.q(qg2Var);
                            for (int i2 = 0; i2 < q.size(); i2++) {
                                rg0 rg0Var = (rg0) q.valueAt(i2);
                                String str2 = rg0Var.b;
                                Point[] pointArr = rg0Var.e;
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
                                    c09Var = new c09(trim, pointFArr);
                                }
                            }
                        }
                        c09 c09Var2 = (c09) e09Var.d;
                        if ((c09Var2 != null) == (c09Var != null)) {
                            if (c09Var != null && c09Var2 != null) {
                                PointF[] pointFArr2 = c09Var.b;
                                PointF[] pointFArr3 = c09Var2.b;
                                if (TextUtils.equals(c09Var.a, c09Var2.a)) {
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
                        e09Var.d = c09Var;
                        pm.h3(new xo8(e09Var, c09Var, (byte) 29));
                    }
                    if (!((AtomicBoolean) e09Var.b).get()) {
                        Utilities.e.a((b09) e09Var.h);
                        Utilities.e.c((b09) e09Var.h, e09Var.d());
                        break;
                    }
                }
                break;
            default:
                ((o7b) e09Var.c).a(null);
                break;
        }
    }
}
