// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class k39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n39 b;

    public /* synthetic */ k39(n39 n39Var, byte b) {
        this.a = b;
        this.b = n39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        tg0 tg0Var;
        byte b = this.a;
        l39 l39Var = null;
        n39 n39Var = this.b;
        switch (b) {
            case 0:
                if (n39Var.a.get() != null && ((tdb) n39Var.f) != null && !((AtomicBoolean) n39Var.b).get()) {
                    TextureView textureView = ((tdb) n39Var.f).getTextureView();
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
                        Bitmap bitmap = (Bitmap) n39Var.g;
                        if (bitmap == null || max != bitmap.getWidth() || max2 != ((Bitmap) n39Var.g).getHeight()) {
                            n39Var.g = Bitmap.createBitmap(max, max2, Bitmap.Config.ARGB_8888);
                        }
                        textureView.getBitmap((Bitmap) n39Var.g);
                        Bitmap bitmap2 = (Bitmap) n39Var.g;
                        String str = (String) n39Var.e;
                        if (bitmap2 != null && (tg0Var = (tg0) n39Var.a.get()) != null && tg0Var.b.k()) {
                            int width2 = bitmap2.getWidth();
                            int height2 = bitmap2.getHeight();
                            oh2 oh2Var = new oh2((byte) 15);
                            int width3 = bitmap2.getWidth();
                            int height3 = bitmap2.getHeight();
                            oh2Var.d = bitmap2;
                            le0 le0Var = (le0) oh2Var.b;
                            le0Var.a = width3;
                            le0Var.b = height3;
                            SparseArray h = tg0Var.h(oh2Var);
                            for (int i2 = 0; i2 < h.size(); i2++) {
                                sg0 sg0Var = (sg0) h.valueAt(i2);
                                String str2 = sg0Var.b;
                                Point[] pointArr = sg0Var.e;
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
                                    l39Var = new l39(trim, pointFArr);
                                }
                            }
                        }
                        l39 l39Var2 = (l39) n39Var.d;
                        if ((l39Var2 != null) == (l39Var != null)) {
                            if (l39Var != null && l39Var2 != null) {
                                PointF[] pointFArr2 = l39Var.b;
                                PointF[] pointFArr3 = l39Var2.b;
                                if (TextUtils.equals(l39Var.a, l39Var2.a)) {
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
                        n39Var.d = l39Var;
                        pm.h3(new as8(n39Var, l39Var, (byte) 29));
                    }
                    if (!((AtomicBoolean) n39Var.b).get()) {
                        Utilities.e.a((k39) n39Var.h);
                        Utilities.e.c((k39) n39Var.h, n39Var.d());
                        break;
                    }
                }
                break;
            default:
                ((ycb) n39Var.c).a(null);
                break;
        }
    }
}
