// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nh5 {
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
    public final /* synthetic */ oh5 m;

    public nh5(oh5 oh5Var) {
        this.m = oh5Var;
    }

    public final void a(int i, boolean z) {
        ArrayList arrayList;
        oh5 oh5Var = this.m;
        ArrayList arrayList2 = oh5Var.g;
        HashMap hashMap = oh5Var.c;
        RectF rectF = oh5Var.d;
        ocg ocgVar = Utilities.c;
        this.j = Math.abs(ocgVar.nextLong() % 2250) + 2250;
        this.k = (Math.abs(ocgVar.nextFloat()) * 0.45f) + 0.6f;
        String str = rng.a[Math.abs(((int) ocgVar.nextLong()) % 49)];
        if (str.length() > 7) {
            this.k *= 0.6f;
        } else if (str.length() > 5) {
            this.k *= 0.75f;
        }
        StaticLayout staticLayout = new StaticLayout(str, oh5Var.a, pm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
        float abs = Math.abs(((int) ocgVar.nextLong()) % f4) + f2;
        float abs2 = Math.abs(((int) ocgVar.nextLong()) % rectF.height()) + rectF.top;
        int i2 = 0;
        float f5 = 0.0f;
        while (i2 < 10) {
            ocg ocgVar2 = Utilities.c;
            float abs3 = Math.abs(((int) ocgVar2.nextLong()) % f4) + f2;
            float abs4 = Math.abs(((int) ocgVar2.nextLong()) % rectF.height()) + rectF.top;
            float f6 = 2.1474836E9f;
            int i3 = 0;
            while (i3 < arrayList2.size()) {
                nh5 nh5Var = (nh5) arrayList2.get(i3);
                if (nh5Var.a) {
                    arrayList = arrayList2;
                    float min = Math.min(Math.abs(((((this.k / oh5Var.b) * nh5Var.h) * 1.1f) + nh5Var.b) - abs3), Math.abs(nh5Var.b - abs3));
                    float f7 = nh5Var.c - abs4;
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
        ocg ocgVar3 = Utilities.c;
        this.d = (int) (((ocgVar3.nextInt(50) + 50) / 100.0f) * 255.0f);
        this.l = z ? Math.abs((ocgVar3.nextFloat() % 1.0f) * 0.9f) : 0.0f;
        this.a = true;
    }
}
