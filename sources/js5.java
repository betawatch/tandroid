// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class js5 {
    public boolean a;
    public float b;
    public float c;
    public int d;
    public StaticLayout e;
    public Bitmap f;
    public int g;
    public int h;
    public int i;
    public long j;
    public float k;
    public float l;
    public final /* synthetic */ ks5 m;

    public js5(ks5 ks5Var) {
        this.m = ks5Var;
    }

    public final void a(int i, boolean z) {
        ArrayList arrayList;
        ks5 ks5Var = this.m;
        ArrayList arrayList2 = ks5Var.g;
        HashMap hashMap = ks5Var.c;
        RectF rectF = ks5Var.d;
        srd srdVar = Utilities.c;
        this.j = Math.abs(srdVar.nextLong() % 2250) + 2250;
        this.k = (Math.abs(srdVar.nextFloat()) * 0.45f) + 0.6f;
        String str = r2e.a[Math.abs(((int) srdVar.nextLong()) % 49)];
        if (str.length() > 7) {
            this.k *= 0.6f;
        } else if (str.length() > 5) {
            this.k *= 0.75f;
        }
        StaticLayout staticLayout = new StaticLayout(str, ks5Var.a, cn.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.e = staticLayout;
        if (staticLayout.getLineCount() <= 0) {
            this.i = 0;
            this.h = 0;
            this.g = 0;
        } else {
            this.g = (int) this.e.getLineLeft(0);
            this.h = (int) this.e.getLineWidth(0);
            this.i = this.e.getHeight();
        }
        Bitmap bitmap = (Bitmap) hashMap.get(str);
        this.f = bitmap;
        if (bitmap == null) {
            this.f = Bitmap.createBitmap(Math.max(1, this.h - Math.max(0, this.g)), Math.max(1, this.i), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.f);
            canvas.translate(-this.g, 0.0f);
            this.e.draw(canvas);
            hashMap.put(str, this.f);
        }
        float f = this.h / 4.0f;
        float f2 = rectF.left + f;
        float f3 = rectF.right - f;
        if (i % 2 == 0) {
            f3 = rectF.centerX() - (this.h / 2.0f);
        } else {
            f2 = rectF.centerX() + (this.h / 2.0f);
        }
        float f4 = f3 - f2;
        float abs = Math.abs(((int) srdVar.nextLong()) % f4) + f2;
        float abs2 = Math.abs(((int) srdVar.nextLong()) % rectF.height()) + rectF.top;
        int i2 = 0;
        float f5 = 0.0f;
        while (i2 < 10) {
            srd srdVar2 = Utilities.c;
            float abs3 = Math.abs(((int) srdVar2.nextLong()) % f4) + f2;
            float abs4 = Math.abs(((int) srdVar2.nextLong()) % rectF.height()) + rectF.top;
            float f6 = 2.1474836E9f;
            int i3 = 0;
            while (i3 < arrayList2.size()) {
                js5 js5Var = (js5) arrayList2.get(i3);
                if (js5Var.a) {
                    arrayList = arrayList2;
                    float min = Math.min(Math.abs(((((this.k / ks5Var.b) * js5Var.h) * 1.1f) + js5Var.b) - abs3), Math.abs(js5Var.b - abs3));
                    float f7 = js5Var.c - abs4;
                    float f8 = (f7 * f7) + (min * min);
                    if (f8 < f6) {
                        f6 = f8;
                    }
                } else {
                    arrayList = arrayList2;
                }
                i3++;
                arrayList2 = arrayList;
            }
            ArrayList arrayList3 = arrayList2;
            if (f6 > f5) {
                abs2 = abs4;
                f5 = f6;
                abs = abs3;
            }
            i2++;
            arrayList2 = arrayList3;
        }
        this.b = abs;
        this.c = abs2;
        rectF.centerX();
        rectF.centerY();
        srd srdVar3 = Utilities.c;
        this.d = (int) (((srdVar3.nextInt(50) + 50) / 100.0f) * 255.0f);
        this.l = z ? Math.abs((srdVar3.nextFloat() % 1.0f) * 0.9f) : 0.0f;
        this.a = true;
    }
}
