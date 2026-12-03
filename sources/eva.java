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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class eva {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final sw8 d;
    public final pu5 e;
    public dva f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final cva m = new cva(this, 0);

    /* JADX WARN: Multi-variable type inference failed */
    public eva(int i, sw8 sw8Var, int i2, int i3) {
        double d = 1.0d / ((int) ol.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = sw8Var;
        pu5 pu5Var = new pu5((byte) 2, sw8Var.getContext(), this);
        this.e = pu5Var;
        pu5Var.setSurfaceTextureListener(new rv5(this, (byte) 3));
        pu5Var.setOpaque(false);
        sw8Var.addView(pu5Var);
    }

    public static eva d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view == null) {
            return null;
        }
        HashMap hashMap = n;
        if (hashMap == null) {
            hashMap = new HashMap();
            n = hashMap;
        }
        eva evaVar = (eva) hashMap.get(Integer.valueOf(i));
        if (evaVar == null) {
            int o = mka.o();
            if (o == 1) {
                Point point = ol.q;
                min = Math.min(900, (int) (((point.x + point.y) / 2.0f) * 0.8f));
            } else if (o != 2) {
                Point point2 = ol.q;
                min = Math.min(720, (int) (((point2.x + point2.y) / 2.0f) * 0.7f));
            } else {
                Point point3 = ol.q;
                min = Math.min(1280, (int) (((point3.x + point3.y) / 2.0f) * 1.0f));
            }
            if (viewGroup == null) {
                return null;
            }
            HashMap hashMap2 = n;
            Integer valueOf = Integer.valueOf(i);
            sw8 sw8Var = new sw8(viewGroup.getContext(), (byte) 10);
            viewGroup.addView(sw8Var);
            eva evaVar2 = new eva(i, sw8Var, min, min);
            hashMap2.put(valueOf, evaVar2);
            evaVar = evaVar2;
        }
        evaVar.a(view);
        return evaVar;
    }

    public static eva e(View view) {
        Activity X = ol.X(view.getContext());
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
        dva dvaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (eva evaVar : hashMap.values()) {
                if (!evaVar.c && (dvaVar = evaVar.f) != null) {
                    dvaVar.b = z;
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
        cva cvaVar = this.m;
        ol.r(cvaVar);
        ol.e3(cvaVar, 30L);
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
        pu5 pu5Var = this.e;
        if (z) {
            Bitmap bitmap = pu5Var.getBitmap();
            if (bitmap != null) {
                Paint paint = new Paint(7);
                paint.setColor(-1);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                bitmap.recycle();
            }
        } else {
            pu5Var.setAlpha(f);
            pu5Var.draw(canvas);
        }
        canvas.restore();
    }
}
