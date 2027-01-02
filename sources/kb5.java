// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kb5 {
    public final int a;
    public hw3 c;
    public en d;
    public boolean e;
    public boolean f;
    public long g;
    public String l;
    public final Drawable[] b = new Drawable[6];
    public final qg2 h = new qg2((byte) 21);
    public final HashSet i = new HashSet();
    public boolean j = false;
    public final wa2 k = new wa2(this, 1);
    public final RectF m = new RectF();

    public kb5(int i) {
        int i2 = 0;
        this.a = i;
        while (true) {
            Drawable[] drawableArr = this.b;
            if (i2 >= drawableArr.length) {
                this.g = System.currentTimeMillis();
                return;
            } else {
                drawableArr[i2] = lw3.g(vb5.X0());
                i2++;
            }
        }
    }

    public final void a() {
        boolean isEmpty = this.i.isEmpty();
        boolean z = !isEmpty;
        if (this.j != z) {
            this.j = z;
            en enVar = this.d;
            wa2 wa2Var = this.k;
            if (isEmpty) {
                if (enVar != null) {
                    enVar.n(wa2Var);
                }
            } else if (enVar != null) {
                enVar.a(wa2Var);
            }
        }
    }

    public final boolean b(Canvas canvas, RectF rectF, float f) {
        long j;
        float f2;
        float M = pm.M(6.0f);
        RectF rectF2 = this.m;
        rectF2.set(rectF);
        float f3 = -M;
        rectF2.inset(f3, f3);
        canvas.saveLayerAlpha(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom, jq7.d4, 31);
        long currentTimeMillis = (this.a * 45) + System.currentTimeMillis();
        long j2 = currentTimeMillis - this.g;
        float f4 = j2 / 180.0f;
        float min = Math.min(1.0f, f4);
        boolean z = this.f;
        Drawable[] drawableArr = this.b;
        boolean z2 = false;
        if (!z || this.d == null || this.c == null || !this.e) {
            j = j2;
            canvas.save();
            rectF2.set(rectF);
            rectF2.offset(0.0f, (rectF.height() + M) * (min - 1.0f));
            canvas.translate(rectF2.left, rectF2.top);
            drawableArr[1].setBounds(0, 0, (int) rectF2.width(), (int) rectF2.height());
            drawableArr[1].setAlpha(jq7.K1);
            drawableArr[1].draw(canvas);
            drawableArr[1].setAlpha(jq7.d4);
            canvas.restore();
        } else {
            rectF2.set(rectF);
            rectF2.offset(0.0f, (min - 1.0f) * (rectF.height() + M));
            if (f < 1.0f) {
                canvas.save();
                f2 = 0.0f;
                j = j2;
                this.c.setBounds(0, 0, (int) rectF2.width(), (int) rectF2.height());
                canvas.translate(rectF2.left, rectF2.top);
                this.c.setAlpha((int) ((1.0f - f) * 255.0f));
                this.c.draw(canvas);
                this.c.setAlpha(jq7.d4);
                canvas.restore();
            } else {
                j = j2;
                f2 = 0.0f;
            }
            if (f > f2) {
                canvas.save();
                rectF2.inset(pm.M(-4.0f), pm.M(-4.0f));
                this.d.setBounds(0, 0, (int) rectF2.width(), (int) rectF2.height());
                canvas.translate(rectF2.left, rectF2.top);
                this.d.setAlpha((int) (f * 255.0f));
                this.d.draw(canvas);
                this.d.setAlpha(jq7.d4);
                canvas.restore();
            }
        }
        rectF2.set(rectF);
        rectF2.offset(0.0f, (rectF.height() + M) * min);
        canvas.save();
        canvas.translate(rectF2.left, rectF2.top);
        drawableArr[0].setBounds(0, 0, (int) rectF2.width(), (int) rectF2.height());
        drawableArr[0].setAlpha(jq7.K1);
        drawableArr[0].draw(canvas);
        drawableArr[0].setAlpha(jq7.d4);
        canvas.restore();
        if (f4 >= 1.0f) {
            if (this.f && this.e) {
                z2 = true;
            } else {
                this.g = currentTimeMillis - (j % 180);
                int i = 0;
                while (i < drawableArr.length - 1) {
                    int i2 = i + 1;
                    drawableArr[i] = drawableArr[i2];
                    i = i2;
                }
                drawableArr[drawableArr.length - 1] = lw3.g(vb5.X0());
                if (this.f) {
                    this.e = true;
                }
            }
        }
        rectF2.set(rectF);
        float f5 = (int) f3;
        rectF2.inset(f5, f5);
        float f6 = rectF2.left;
        float f7 = rectF2.top;
        rectF2.set(f6, f7, rectF2.right, f7 + M);
        qg2 qg2Var = this.h;
        qg2Var.l(canvas, rectF2, 1, 1.0f);
        rectF2.set(rectF);
        rectF2.inset(f5, f5);
        float f8 = rectF2.left;
        float f9 = rectF2.bottom;
        rectF2.set(f8, f9 - M, rectF2.right, f9);
        qg2Var.l(canvas, rectF2, 3, 1.0f);
        canvas.restore();
        return !z2;
    }

    public final void c() {
        dsb dsbVar;
        if (this.d == null || this.l == null) {
            return;
        }
        int k = yhf.k();
        m5c m5cVar = new m5c();
        m5cVar.short_name = "StaticEmoji";
        jpd n0 = ut6.e0(k).n0(m5cVar, 0, false, true, new ik3(this, (byte) 17));
        if (n0 != null) {
            String replace = this.l.replace("️", "");
            ArrayList<dsb> arrayList = n0.documents;
            int size = arrayList.size();
            int i = 0;
            while (true) {
                dsbVar = null;
                if (i >= size) {
                    break;
                }
                dsb dsbVar2 = arrayList.get(i);
                i++;
                dsb dsbVar3 = dsbVar2;
                if (TextUtils.equals(n57.W(dsbVar3, null, null).replace("️", ""), replace)) {
                    dsbVar = dsbVar3;
                    break;
                }
            }
            if (dsbVar != null) {
                en enVar = this.d;
                enVar.e = dsbVar;
                enVar.i(false);
            } else {
                xc4.d("emoji \"" + this.l + "\" not found in addemoji/" + m5cVar.short_name);
            }
        }
    }
}
