// default package

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r7b {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final l69 d;
    public final e36 e;
    public q7b f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final p7b m = new p7b(this, 0);

    /* JADX WARN: Multi-variable type inference failed */
    public r7b(int i, l69 l69Var, int i2, int i3) {
        double d = 1.0d / ((int) an.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = l69Var;
        e36 e36Var = new e36((byte) 2, l69Var.getContext(), this);
        this.e = e36Var;
        e36Var.setSurfaceTextureListener(new j46(this, (byte) 3));
        e36Var.setOpaque(false);
        l69Var.addView(e36Var);
    }

    public static r7b d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view == null) {
            return null;
        }
        HashMap hashMap = n;
        if (hashMap == null) {
            hashMap = new HashMap();
            n = hashMap;
        }
        r7b r7bVar = (r7b) hashMap.get(Integer.valueOf(i));
        if (r7bVar == null) {
            int o = pwa.o();
            if (o == 1) {
                Point point = an.q;
                min = Math.min(900, (int) (((point.x + point.y) / 2.0f) * 0.8f));
            } else if (o != 2) {
                Point point2 = an.q;
                min = Math.min(720, (int) (((point2.x + point2.y) / 2.0f) * 0.7f));
            } else {
                Point point3 = an.q;
                min = Math.min(1280, (int) (((point3.x + point3.y) / 2.0f) * 1.0f));
            }
            if (viewGroup == null) {
                return null;
            }
            HashMap hashMap2 = n;
            Integer valueOf = Integer.valueOf(i);
            l69 l69Var = new l69(viewGroup.getContext(), (byte) 10);
            viewGroup.addView(l69Var);
            r7b r7bVar2 = new r7b(i, l69Var, min, min);
            hashMap2.put(valueOf, r7bVar2);
            r7bVar = r7bVar2;
        }
        r7bVar.a(view);
        return r7bVar;
    }

    public static r7b e(View view) {
        Activity X = an.X(view.getContext());
        ViewGroup viewGroup = null;
        if (X != null) {
            View rootView = X.findViewById(R.id.content).getRootView();
            if (rootView instanceof ViewGroup) {
                viewGroup = (ViewGroup) rootView;
            }
        }
        return d(0, view, viewGroup);
    }

    public static void f(boolean z) {
        q7b q7bVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (r7b r7bVar : hashMap.values()) {
                if (!r7bVar.c && (q7bVar = r7bVar.f) != null) {
                    q7bVar.b = z;
                }
            }
        }
    }

    public final void a(View view) {
        if (this.i) {
            return;
        }
        ArrayList arrayList = this.j;
        if (arrayList.contains(view)) {
            return;
        }
        arrayList.add(view);
        int i = this.l;
        this.l = i + 1;
        this.k.put(view, Integer.valueOf(i));
    }

    public final void b(View view) {
        this.j.remove(view);
        this.k.remove(view);
        if (this.i) {
            return;
        }
        p7b p7bVar = this.m;
        an.r(p7bVar);
        an.i3(p7bVar, 30L);
    }

    public final void c(Canvas canvas, View view, int i, int i2, float f, boolean z) {
        if (canvas == null || view == null) {
            return;
        }
        canvas.save();
        Integer num = (Integer) this.k.get(view);
        if (num == null) {
            num = 0;
        }
        int i3 = this.g;
        int i4 = this.h;
        if (i > i3 || i2 > i4) {
            float max = Math.max(i / i3, i2 / i4);
            canvas.scale(max, max);
        }
        if (num.intValue() % 4 == 1) {
            canvas.rotate(180.0f, i3 / 2.0f, i4 / 2.0f);
        }
        if (num.intValue() % 4 == 2) {
            canvas.scale(-1.0f, 1.0f, i3 / 2.0f, i4 / 2.0f);
        }
        if (num.intValue() % 4 == 3) {
            canvas.scale(1.0f, -1.0f, i3 / 2.0f, i4 / 2.0f);
        }
        e36 e36Var = this.e;
        if (z) {
            Bitmap bitmap = e36Var.getBitmap();
            if (bitmap != null) {
                Paint paint = new Paint(7);
                paint.setColor(-1);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                bitmap.recycle();
            }
        } else {
            e36Var.setAlpha(f);
            e36Var.draw(canvas);
        }
        canvas.restore();
    }
}
