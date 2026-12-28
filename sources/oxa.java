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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oxa {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final am8 d;
    public final rx5 e;
    public nxa f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final mxa m = new mxa(this, 0);

    /* JADX WARN: Multi-variable type inference failed */
    public oxa(int i, am8 am8Var, int i2, int i3) {
        double d = 1.0d / ((int) nm.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = am8Var;
        rx5 rx5Var = new rx5((byte) 2, am8Var.getContext(), this);
        this.e = rx5Var;
        rx5Var.setSurfaceTextureListener(new yy5(this, (byte) 4));
        rx5Var.setOpaque(false);
        am8Var.addView(rx5Var);
    }

    public static oxa d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view == null) {
            return null;
        }
        HashMap hashMap = n;
        if (hashMap == null) {
            hashMap = new HashMap();
            n = hashMap;
        }
        oxa oxaVar = (oxa) hashMap.get(Integer.valueOf(i));
        if (oxaVar == null) {
            int o = fna.o();
            if (o == 1) {
                Point point = nm.q;
                min = Math.min(900, (int) (((point.x + point.y) / 2.0f) * 0.8f));
            } else if (o != 2) {
                Point point2 = nm.q;
                min = Math.min(720, (int) (((point2.x + point2.y) / 2.0f) * 0.7f));
            } else {
                Point point3 = nm.q;
                min = Math.min(1280, (int) (((point3.x + point3.y) / 2.0f) * 1.0f));
            }
            if (viewGroup == null) {
                return null;
            }
            HashMap hashMap2 = n;
            Integer valueOf = Integer.valueOf(i);
            am8 am8Var = new am8(viewGroup.getContext(), (byte) 15);
            viewGroup.addView(am8Var);
            oxa oxaVar2 = new oxa(i, am8Var, min, min);
            hashMap2.put(valueOf, oxaVar2);
            oxaVar = oxaVar2;
        }
        oxaVar.a(view);
        return oxaVar;
    }

    public static oxa e(View view) {
        Activity X = nm.X(view.getContext());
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
        nxa nxaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (oxa oxaVar : hashMap.values()) {
                if (!oxaVar.c && (nxaVar = oxaVar.f) != null) {
                    nxaVar.b = z;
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
        mxa mxaVar = this.m;
        nm.r(mxaVar);
        nm.i3(mxaVar, 30L);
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
        rx5 rx5Var = this.e;
        if (z) {
            Bitmap bitmap = rx5Var.getBitmap();
            if (bitmap != null) {
                Paint paint = new Paint(7);
                paint.setColor(-1);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                bitmap.recycle();
            }
        } else {
            rx5Var.setAlpha(f);
            rx5Var.draw(canvas);
        }
        canvas.restore();
    }
}
