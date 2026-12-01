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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class lua {
    public static HashMap n;
    public final double a;
    public final double b;
    public final boolean c;
    public final bw8 d;
    public final ut5 e;
    public kua f;
    public final int g;
    public final int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public final HashMap k = new HashMap();
    public int l = 0;
    public final jua m = new jua(this, 0);

    /* JADX WARN: Multi-variable type inference failed */
    public lua(int i, bw8 bw8Var, int i2, int i3) {
        double d = 1.0d / ((int) gl.r);
        this.a = d;
        this.b = d * 4.0d;
        this.c = i;
        this.g = i2;
        this.h = i3;
        this.d = bw8Var;
        ut5 ut5Var = new ut5((byte) 2, bw8Var.getContext(), this);
        this.e = ut5Var;
        ut5Var.setSurfaceTextureListener(new wu5(this, (byte) 3));
        ut5Var.setOpaque(false);
        bw8Var.addView(ut5Var);
    }

    public static lua d(int i, View view, ViewGroup viewGroup) {
        int min;
        if (view == null) {
            return null;
        }
        HashMap hashMap = n;
        if (hashMap == null) {
            hashMap = new HashMap();
            n = hashMap;
        }
        lua luaVar = (lua) hashMap.get(Integer.valueOf(i));
        if (luaVar == null) {
            int o = wja.o();
            if (o == 1) {
                Point point = gl.q;
                min = Math.min(900, (int) (((point.x + point.y) / 2.0f) * 0.8f));
            } else if (o != 2) {
                Point point2 = gl.q;
                min = Math.min(720, (int) (((point2.x + point2.y) / 2.0f) * 0.7f));
            } else {
                Point point3 = gl.q;
                min = Math.min(1280, (int) (((point3.x + point3.y) / 2.0f) * 1.0f));
            }
            if (viewGroup == null) {
                return null;
            }
            HashMap hashMap2 = n;
            Integer valueOf = Integer.valueOf(i);
            bw8 bw8Var = new bw8(viewGroup.getContext(), (byte) 10);
            viewGroup.addView(bw8Var);
            lua luaVar2 = new lua(i, bw8Var, min, min);
            hashMap2.put(valueOf, luaVar2);
            luaVar = luaVar2;
        }
        luaVar.a(view);
        return luaVar;
    }

    public static lua e(View view) {
        Activity X = gl.X(view.getContext());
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
        kua kuaVar;
        HashMap hashMap = n;
        if (hashMap != null) {
            for (lua luaVar : hashMap.values()) {
                if (!luaVar.c && (kuaVar = luaVar.f) != null) {
                    kuaVar.b = z;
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
        jua juaVar = this.m;
        gl.r(juaVar);
        gl.e3(juaVar, 30L);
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
        ut5 ut5Var = this.e;
        if (z) {
            Bitmap bitmap = ut5Var.getBitmap();
            if (bitmap != null) {
                Paint paint = new Paint(7);
                paint.setColor(-1);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                bitmap.recycle();
            }
        } else {
            ut5Var.setAlpha(f);
            ut5Var.draw(canvas);
        }
        canvas.restore();
    }
}
