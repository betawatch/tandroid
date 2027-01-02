// default package

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class i4g {
    public float f;
    public float g;
    public Bitmap h;
    public boolean i;
    public int j;
    public Bitmap k;
    public int l;
    public float m;
    public int a = jq7.d4;
    public final RectF b = new RectF();
    public final Matrix c = new Matrix();
    public final Matrix d = new Matrix();
    public float e = 1.0f;
    public final r4g n = new r4g((byte) 1);
    public final s4g o = new s4g();
    public final r4g p = new r4g((byte) 0);
    public final lq8 q = new lq8((byte) 23);

    public final Bitmap a() {
        Bitmap bitmap = this.h;
        float f = this.m;
        r4g r4gVar = this.p;
        kkf kkfVar = r4gVar.a;
        int round = Math.round(65535.0f * f);
        if (r4gVar.c == null || kkfVar.c(bitmap) || round != r4gVar.b) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = r4gVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || r4gVar.c.getHeight() != height) {
                Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                r4gVar.c = createBitmap;
                createBitmap.setHasAlpha(false);
            }
            Utilities.applyMultiply(bitmap, r4gVar.c, f);
            kkfVar.f(bitmap);
            r4gVar.b = round;
        }
        return r4gVar.c;
    }

    public final int b() {
        int i = this.j;
        float f = this.m;
        return Color.rgb((int) Math.floor((Color.red(i) * f) + 0.5f), (int) Math.floor((Color.green(i) * f) + 0.5f), (int) Math.floor((Color.blue(i) * f) + 0.5f));
    }

    public final Bitmap c() {
        Bitmap bitmap = this.k;
        lq8 lq8Var = this.q;
        kkf kkfVar = (kkf) lq8Var.b;
        if (((Bitmap) lq8Var.c) == null || kkfVar.c(bitmap)) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Bitmap bitmap2 = (Bitmap) lq8Var.c;
            if (bitmap2 == null || bitmap2.getWidth() != width || ((Bitmap) lq8Var.c).getHeight() != height) {
                lq8Var.c = Bitmap.createBitmap(width, height, Bitmap.Config.ALPHA_8);
            }
            Utilities.applyAlphaInvert(bitmap, (Bitmap) lq8Var.c, jq7.d4);
            kkfVar.f(bitmap);
        }
        return (Bitmap) lq8Var.c;
    }

    public final Bitmap d() {
        Bitmap bitmap = this.h;
        int i = this.l;
        r4g r4gVar = this.n;
        kkf kkfVar = r4gVar.a;
        if (r4gVar.c == null || kkfVar.c(bitmap) || i != r4gVar.b) {
            Bitmap bitmap2 = r4gVar.c;
            if (bitmap2 == null || bitmap2.getWidth() != bitmap.getWidth() || r4gVar.c.getHeight() != bitmap.getHeight()) {
                r4gVar.c = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            }
            Utilities.applySoftLight(bitmap, r4gVar.c, i);
            kkfVar.f(bitmap);
            r4gVar.b = i;
        }
        return r4gVar.c;
    }

    public final int e() {
        int i = this.j;
        int i2 = this.l;
        s4g s4gVar = this.o;
        if (!s4gVar.f || i != s4gVar.c || i2 != s4gVar.d) {
            if (s4gVar.a == null) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                s4gVar.a = Bitmap.createBitmap(1, 1, config);
                s4gVar.b = Bitmap.createBitmap(1, 1, config);
            }
            s4gVar.a.setPixel(0, 0, i);
            Utilities.applySoftLight(s4gVar.a, s4gVar.b, i2);
            s4gVar.e = s4gVar.b.getPixel(0, 0) | (-16777216);
            s4gVar.c = i;
            s4gVar.d = i2;
            s4gVar.f = true;
        }
        return s4gVar.e;
    }
}
