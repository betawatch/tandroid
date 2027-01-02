// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gn {
    public static int m;
    public en a;
    public Rect b;
    public ArrayList c;
    public View d;
    public long e;
    public boolean f;
    public boolean g;
    public int h;
    public boolean i;
    public ImageReceiver j;
    public int k;
    public long l;

    public static gn a(en enVar, boolean z, boolean z2) {
        int i = yhf.w0;
        gn gnVar = new gn();
        gnVar.b = new Rect();
        gnVar.c = new ArrayList();
        gnVar.g = true;
        gnVar.k = -1;
        gnVar.a = enVar;
        gnVar.f = z;
        gnVar.h = i;
        gnVar.i = z2;
        gnVar.e = System.currentTimeMillis();
        if (z2 && a3i.e(4112)) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            gnVar.j = imageReceiver;
            if (z) {
                imageReceiver.b = true;
            }
        }
        return gnVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0189 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas) {
        float f;
        Rect rect = this.b;
        ImageReceiver imageReceiver = this.j;
        ArrayList arrayList = this.c;
        boolean z = this.f;
        if (z) {
            long currentTimeMillis = System.currentTimeMillis();
            if (arrayList.size() < 12) {
                long j = currentTimeMillis - this.e;
                if (j < 1500 && j > 200 && currentTimeMillis - this.l > 50 && ((int) Utilities.c.nextLong()) % 6 == 0) {
                    fn fnVar = new fn(this);
                    fnVar.a();
                    arrayList.add(fnVar);
                    this.l = currentTimeMillis;
                }
            }
        } else if (this.g) {
            for (int i = 0; i < 7; i++) {
                fn fnVar2 = new fn(this);
                fnVar2.a();
                arrayList.add(fnVar2);
            }
        }
        if (imageReceiver != null && this.i && (imageReceiver.x() == null || !imageReceiver.x().w())) {
            if (z) {
                canvas.save();
                canvas.translate(rect.width() / 3.0f, 0.0f);
                imageReceiver.g(canvas);
                canvas.restore();
            } else {
                imageReceiver.g(canvas);
            }
        }
        canvas.save();
        canvas.translate(rect.left, rect.top);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            fn fnVar3 = (fn) arrayList.get(i2);
            float min = (Math.min(40.0f, 1000.0f / pm.r) / fnVar3.i) + fnVar3.h;
            fnVar3.h = min;
            float i3 = Utilities.i(min, 1.0f, 0.0f);
            fnVar3.h = i3;
            q33 q33Var = q33.g;
            float interpolation = q33Var.getInterpolation(i3);
            float V1 = pm.V1(fnVar3.a, fnVar3.c, interpolation);
            gn gnVar = fnVar3.l;
            en enVar = gnVar.a;
            float f2 = fnVar3.h;
            float V12 = f2 < 0.3f ? pm.V1(fnVar3.b, fnVar3.d, q33Var.getInterpolation(f2 / 0.3f)) : pm.V1(fnVar3.d, fnVar3.e, q33.i.getInterpolation((f2 - 0.3f) / 0.7f));
            float V13 = pm.V1(fnVar3.f, fnVar3.g, interpolation);
            if (!gnVar.f) {
                float height = gnVar.b.height() * 0.8f;
                if (V12 > height) {
                    f = 1.0f - Utilities.i((V12 - height) / pm.M(16.0f), 1.0f, 0.0f);
                    float f3 = (V13 / 2.0f) * f;
                    canvas.save();
                    if (fnVar3.j) {
                        canvas.scale(-1.0f, 1.0f, V1, V12);
                    }
                    canvas.rotate(fnVar3.k, V1, V12);
                    enVar.setAlpha((int) (Utilities.i(fnVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
                    enVar.setBounds((int) (V1 - f3), (int) (V12 - f3), (int) (V1 + f3), (int) (V12 + f3));
                    enVar.draw(canvas);
                    enVar.setAlpha(jq7.d4);
                    canvas.restore();
                    if (((fn) arrayList.get(i2)).h < 1.0f) {
                        arrayList.remove(i2);
                        i2--;
                    }
                    i2++;
                }
            }
            f = 1.0f;
            float f32 = (V13 / 2.0f) * f;
            canvas.save();
            if (fnVar3.j) {
            }
            canvas.rotate(fnVar3.k, V1, V12);
            enVar.setAlpha((int) (Utilities.i(fnVar3.h / 0.2f, 1.0f, 0.0f) * f * 255.0f));
            enVar.setBounds((int) (V1 - f32), (int) (V12 - f32), (int) (V1 + f32), (int) (V12 + f32));
            enVar.draw(canvas);
            enVar.setAlpha(jq7.d4);
            canvas.restore();
            if (((fn) arrayList.get(i2)).h < 1.0f) {
            }
            i2++;
        }
        canvas.restore();
        View view = this.d;
        if (view != null) {
            view.invalidate();
        }
        this.g = false;
    }

    public final boolean c() {
        return System.currentTimeMillis() - this.e > 2500;
    }

    public final void d(View view) {
        this.a.o(view);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.J();
            imageReceiver.f();
        }
    }

    public final void e(int i, int i2, int i3, int i4) {
        Rect rect = this.b;
        rect.set(i, i2, i3, i4);
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver != null) {
            imageReceiver.h0(rect);
        }
    }

    public final void f(View view) {
        boolean z;
        boolean z2;
        tfb tfbVar;
        dsb dsbVar;
        boolean z3 = this.f;
        int i = this.h;
        en enVar = this.a;
        enVar.b(view);
        this.d = view;
        ImageReceiver imageReceiver = this.j;
        if (imageReceiver == null || !this.i) {
            return;
        }
        imageReceiver.H();
        dsb dsbVar2 = enVar.e;
        jpd jpdVar = null;
        String W = n57.W(dsbVar2, null, null);
        if (W == null || (tfbVar = (tfb) ut6.e0(i).r.get(W)) == null || (dsbVar = tfbVar.around_animation) == null) {
            z = true;
            z2 = false;
        } else {
            if (z3) {
                StringBuilder sb = new StringBuilder();
                int i2 = m;
                m = i2 + 1;
                imageReceiver.y1 = dja.k(sb, i2, " ");
                int f = pw3.f();
                dsb dsbVar3 = tfbVar.around_animation;
                z = true;
                imageReceiver.b0(vo5.b(tfbVar.around_animation), f + "_" + f + "_pcache_compress", null, null, dsbVar3, 0);
            } else {
                vo5 b = vo5.b(dsbVar);
                String a = w59.a();
                dsb dsbVar4 = tfbVar.around_animation;
                z = true;
                imageReceiver.b0(b, a, null, null, dsbVar4, 0);
            }
            z2 = z;
        }
        if (!z2) {
            String str = yhf.h(i).h0;
            if (str != null && (jpdVar = ut6.e0(i).r0(str)) == null) {
                jpdVar = ut6.e0(i).p0(str);
            }
            if (jpdVar != null) {
                int i3 = this.k;
                if (i3 < 0) {
                    i3 = Math.abs(((int) Utilities.c.nextLong()) % jpdVar.documents.size());
                    this.k = i3;
                }
                if (z3) {
                    StringBuilder sb2 = new StringBuilder();
                    int i4 = m;
                    m = i4 + 1;
                    imageReceiver.y1 = dja.k(sb2, i4, " ");
                    int f2 = pw3.f();
                    imageReceiver.b0(vo5.b(jpdVar.documents.get(this.k)), f2 + "_" + f2 + "_pcache_compress", null, null, jpdVar.documents.get(this.k), 0);
                } else {
                    imageReceiver.b0(vo5.b(jpdVar.documents.get(i3)), "60_60", null, null, jpdVar.documents.get(this.k), 0);
                }
                z2 = z;
            }
        }
        if (!z2) {
            imageReceiver.e0(new n39(R.raw.custom_emoji_reaction, pm.M(60.0f), pm.M(60.0f), false, null));
            return;
        }
        if (imageReceiver.x() != null) {
            imageReceiver.x().J(0, false, z);
        }
        imageReceiver.L(0);
    }
}
