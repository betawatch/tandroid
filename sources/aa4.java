// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class aa4 {
    public final View a;
    public final Bitmap b;
    public boolean c;
    public final Paint d = new Paint(2);
    public float e;

    public aa4(View view, Bitmap bitmap) {
        this.a = view;
        this.b = bitmap;
    }

    public static aa4 a(View view) {
        if (view.getVisibility() != 0 || view.getAlpha() <= 0.0f) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        if (width <= 0 || height <= 0 || width * height > 4000000) {
            return null;
        }
        try {
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            float alpha = view.getAlpha();
            view.setAlpha(1.0f);
            view.draw(canvas);
            view.setAlpha(alpha);
            return new aa4(view, createBitmap);
        } catch (Throwable unused) {
            return null;
        }
    }
}
