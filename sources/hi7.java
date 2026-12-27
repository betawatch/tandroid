// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hi7 extends View implements ypd {
    public final ArrayList a;
    public float b;
    public final bqd c;
    public final Paint d;
    public int e;
    public int f;
    public Drawable h;
    public float n;
    public float r;
    public final RectF s;
    public ege w;

    public hi7(Context context, bqd bqdVar) {
        super(context);
        this.a = new ArrayList();
        this.d = new Paint(1);
        this.n = an.M(14.0f);
        this.r = an.M(0.0f);
        this.s = new RectF();
        this.c = bqdVar;
        b();
    }

    public final void a(int i, String str) {
        this.a.add(new gi7(i, str));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.ye));
    }

    public final void b() {
        int[] iArr;
        boolean o = fqd.I.o();
        Paint paint = this.d;
        if (o) {
            this.e = -1862270977;
            this.f = -1325400065;
            paint.setColor(285212671);
            return;
        }
        int i = fqd.ye;
        bqd bqdVar = this.c;
        int u0 = fqd.u0(i, bqdVar);
        if ((bqdVar instanceof ox1) && (((ox1) bqdVar).m() instanceof lu7) && (iArr = ((lu7) ((ox1) bqdVar).m()).a) != null) {
            u0 = an.y0(an.y0(iArr[0], iArr[1]), an.y0(iArr[2], iArr[3]));
        }
        this.e = fqd.b(-1606201797, u0);
        this.f = fqd.b(-448573893, u0);
        paint.setColor(fqd.b(814980216, u0));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList = this.a;
        if (arrayList.size() > 1) {
            float f = this.b;
            double d = f;
            int floor = (int) Math.floor(d);
            boolean z = floor >= 0 && floor < arrayList.size();
            int ceil = (int) Math.ceil(d);
            boolean z2 = ceil >= 0 && ceil < arrayList.size();
            RectF rectF = this.s;
            if (z) {
                if (z2) {
                    an.Z1(f - floor, ((gi7) arrayList.get(floor)).c, ((gi7) arrayList.get(ceil)).c, rectF);
                } else {
                    rectF.set(((gi7) arrayList.get(floor)).c);
                }
            } else if (z2) {
                rectF.set(((gi7) arrayList.get(ceil)).c);
            }
            Drawable drawable = this.h;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            if (z || z2) {
                canvas.drawRoundRect(rectF, an.M(13.0f), an.M(13.0f), this.d);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                gi7 gi7Var = (gi7) arrayList.get(i);
                gi7Var.b.c(gi7Var.c.left + this.n, getMeasuredHeight() / 2.0f, 1.0f, fr2.f(1.0f - Math.abs(f - i), this.e, this.f), canvas);
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b;
        ege egeVar;
        ArrayList arrayList = this.a;
        if (arrayList.size() > 1) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            while (true) {
                if (i >= arrayList.size()) {
                    b = -1;
                    break;
                }
                if (((gi7) arrayList.get(i)).d.contains(x, y)) {
                    b = ((gi7) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                if (b != -1) {
                    return true;
                }
            } else if (motionEvent.getAction() == 1 && b != -1 && (egeVar = this.w) != null) {
                egeVar.a(Integer.valueOf(b));
            }
        }
        return false;
    }

    public int getColor() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        ArrayList arrayList;
        super.onMeasure(i, i2);
        this.n = an.M(14.0f);
        float f = 0.0f;
        this.r = an.M(0.0f);
        int i3 = 0;
        while (true) {
            arrayList = this.a;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                f += this.r;
            }
            f += ((gi7) arrayList.get(i3)).b.j() + this.n + this.n;
            i3++;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float M = (measuredHeight - an.M(26.0f)) / 2.0f;
        float M2 = (an.M(26.0f) + measuredHeight) / 2.0f;
        float f2 = measuredWidth;
        float f3 = (f2 - f) / 2.0f;
        float f4 = f3;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            float j = ((gi7) arrayList.get(i4)).b.j() + this.n + this.n;
            ((gi7) arrayList.get(i4)).c.set(f4, M, f4 + j, M2);
            ((gi7) arrayList.get(i4)).d.set(((gi7) arrayList.get(i4)).c);
            ((gi7) arrayList.get(i4)).d.inset((-this.r) / 2.0f, -M);
            f4 += j + this.r;
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            Rect rect = an.Q;
            drawable.getPadding(rect);
            int i5 = measuredHeight / 2;
            this.h.setBounds((((int) f3) - an.M(3.0f)) - rect.left, (i5 - an.M(16.0f)) - rect.top, an.M(3.0f) + ((int) ((f2 + f) / 2.0f)) + rect.right, an.M(16.0f) + i5 + rect.bottom);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.h = drawable;
    }

    public void setOnTabClick(ege egeVar) {
        this.w = egeVar;
    }

    public void setSelectedTab(float f) {
        this.b = f;
        invalidate();
    }

    @Override // ypd
    public final void updateColors() {
        try {
            b();
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }
}
