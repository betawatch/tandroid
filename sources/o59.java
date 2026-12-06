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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md1 b;

    public /* synthetic */ o59(md1 md1Var, byte b) {
        this.a = b;
        this.b = md1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        dg0 dg0Var;
        byte b = this.a;
        p59 p59Var = null;
        md1 md1Var = this.b;
        switch (b) {
            case 0:
                if (((AtomicReference) md1Var.b).get() != null && ((pib) md1Var.f) != null && !((AtomicBoolean) md1Var.c).get()) {
                    TextureView textureView = ((pib) md1Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) md1Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) md1Var.g).getHeight()) {
                            md1Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) md1Var.g);
                        Bitmap bitmap2 = (Bitmap) md1Var.g;
                        String str = (String) md1Var.a;
                        if (bitmap2 != null && (dg0Var = (dg0) ((AtomicReference) md1Var.b).get()) != null && dg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            uo3 uo3Var = new uo3((byte) 4);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            uo3Var.d = bitmap2;
                            ud0 ud0Var = (ud0) uo3Var.b;
                            ud0Var.a = width3;
                            ud0Var.b = height3;
                            SparseArray h = dg0Var.h(uo3Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                cg0 cg0Var = (cg0) h.valueAt(i2);
                                String str2 = cg0Var.b;
                                Point[] pointArr = cg0Var.e;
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
                                    p59Var = new p59(trim, pointFArr);
                                }
                            }
                        }
                        p59 p59Var2 = (p59) md1Var.e;
                        if ((p59Var2 != null) == (p59Var != null)) {
                            if (p59Var != null && p59Var2 != null) {
                                PointF[] pointFArr2 = p59Var.b;
                                PointF[] pointFArr3 = p59Var2.b;
                                if (TextUtils.equals(p59Var.a, p59Var2.a)) {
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
                        md1Var.e = p59Var;
                        ul.e3(new zy8(md1Var, p59Var, (byte) 6));
                    }
                    if (!((AtomicBoolean) md1Var.c).get()) {
                        Utilities.e.a((o59) md1Var.h);
                        Utilities.e.c((o59) md1Var.h, md1Var.d());
                        break;
                    }
                }
                break;
            default:
                ((vhb) md1Var.d).a(null);
                break;
        }
    }
}
