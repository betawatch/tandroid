// default package

import android.graphics.BitmapShader;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class er5 {
    public Paint A;
    private Path B;
    public boolean a;
    public float b;
    public long c;
    public int d;
    public BitmapShader e;
    public sm f;
    public k79 g;
    public int[] h;
    public BitmapShader i;
    public Drawable j;
    public BitmapShader k;
    public Drawable l;
    public Drawable m;
    public BitmapShader n;
    public Drawable o;
    public float p;
    public float q;
    public BitmapShader r;
    public float s;
    public float t;
    public float u;
    public float v;
    public boolean w;
    public Drawable x;
    public RectF y;
    public ColorFilter z;

    public final void c() {
        this.f = null;
        this.g = null;
        for (int i = 0; i < 4; i++) {
            int[] iArr = this.h;
            iArr[i] = iArr[i];
        }
        this.j = null;
        this.i = null;
        this.l = null;
        this.k = null;
        this.m = null;
        this.n = null;
        this.e = null;
        this.o = null;
        this.x = null;
        this.z = null;
    }

    public final void d(Rect rect) {
        if (rect != null) {
            this.u = rect.left;
            this.v = rect.top;
            this.t = rect.width();
            this.s = rect.height();
        }
    }
}
