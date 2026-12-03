// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import org.telegram.messenger.a;
import ru.noties.jlatexmath.JLatexMathAndroid;
import ru.noties.jlatexmath.JLatexMathDrawable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class o36 {
    public static volatile boolean e = false;
    public final Bitmap a;
    public final int b;
    public final int c;
    public final int d;

    public o36(Bitmap bitmap, int i, int i2, int i3) {
        this.a = bitmap;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public static o36 a(String str, float f, boolean z) {
        if (str != null && !str.isEmpty()) {
            try {
                if (!e) {
                    synchronized (o36.class) {
                        try {
                            if (!e) {
                                JLatexMathAndroid.init(a.b);
                                e = true;
                            }
                        } finally {
                        }
                    }
                }
                JLatexMathDrawable build = JLatexMathDrawable.builder(str).textSize(f).build();
                int intrinsicWidth = build.getIntrinsicWidth();
                int intrinsicHeight = build.getIntrinsicHeight();
                if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                    Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ALPHA_8);
                    int i = 0;
                    build.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                    build.draw(new Canvas(createBitmap));
                    if (z) {
                        try {
                            i = build.icon().getIconDepth();
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                    }
                    return new o36(createBitmap, intrinsicWidth, intrinsicHeight, i);
                }
            } catch (Throwable th2) {
                ve4.g(th2, true);
            }
        }
        return null;
    }
}
