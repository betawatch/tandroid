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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i67 extends View implements xue {
    public final ArrayList a;
    public float b;
    public final ave c;
    public final Paint d;
    public int e;
    public int f;
    public Drawable h;
    public float n;
    public float r;
    public final RectF s;
    public xjf w;

    public i67(Context context, ave aveVar) {
        super(context);
        this.a = new ArrayList();
        this.d = new Paint(1);
        this.n = pm.M(14.0f);
        this.r = pm.M(0.0f);
        this.s = new RectF();
        this.c = aveVar;
        b();
    }

    public final void a(int i, String str) {
        this.a.add(new h67(i, str));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.ye));
    }

    public final void b() {
        int[] iArr;
        boolean o = eve.I.o();
        Paint paint = this.d;
        if (o) {
            this.e = -1862270977;
            this.f = -1325400065;
            paint.setColor(285212671);
            return;
        }
        int i = eve.ye;
        ave aveVar = this.c;
        int u0 = eve.u0(i, aveVar);
        if ((aveVar instanceof iu1) && (((iu1) aveVar).m() instanceof gi7) && (iArr = ((gi7) ((iu1) aveVar).m()).a) != null) {
            u0 = pm.y0(pm.y0(iArr[0], iArr[1]), pm.y0(iArr[2], iArr[3]));
        }
        this.e = eve.b(-1606201797, u0);
        this.f = eve.b(-448573893, u0);
        paint.setColor(eve.b(814980216, u0));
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
                    pm.Z1(f - floor, ((h67) arrayList.get(floor)).c, ((h67) arrayList.get(ceil)).c, rectF);
                } else {
                    rectF.set(((h67) arrayList.get(floor)).c);
                }
            } else if (z2) {
                rectF.set(((h67) arrayList.get(ceil)).c);
            }
            Drawable drawable = this.h;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            if (z || z2) {
                canvas.drawRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), this.d);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                h67 h67Var = (h67) arrayList.get(i);
                h67Var.b.c(h67Var.c.left + this.n, getMeasuredHeight() / 2.0f, 1.0f, im2.f(1.0f - Math.abs(f - i), this.e, this.f), canvas);
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b;
        xjf xjfVar;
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
                if (((h67) arrayList.get(i)).d.contains(x, y)) {
                    b = ((h67) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                if (b != -1) {
                    return true;
                }
            } else if (motionEvent.getAction() == 1 && b != -1 && (xjfVar = this.w) != null) {
                xjfVar.a(Integer.valueOf(b));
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
        this.n = pm.M(14.0f);
        float f = 0.0f;
        this.r = pm.M(0.0f);
        int i3 = 0;
        while (true) {
            arrayList = this.a;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                f += this.r;
            }
            f += ((h67) arrayList.get(i3)).b.j() + this.n + this.n;
            i3++;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float M = (measuredHeight - pm.M(26.0f)) / 2.0f;
        float M2 = (pm.M(26.0f) + measuredHeight) / 2.0f;
        float f2 = measuredWidth;
        float f3 = (f2 - f) / 2.0f;
        float f4 = f3;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            float j = ((h67) arrayList.get(i4)).b.j() + this.n + this.n;
            ((h67) arrayList.get(i4)).c.set(f4, M, f4 + j, M2);
            ((h67) arrayList.get(i4)).d.set(((h67) arrayList.get(i4)).c);
            ((h67) arrayList.get(i4)).d.inset((-this.r) / 2.0f, -M);
            f4 += j + this.r;
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            Rect rect = pm.Q;
            drawable.getPadding(rect);
            int i5 = measuredHeight / 2;
            this.h.setBounds((((int) f3) - pm.M(3.0f)) - rect.left, (i5 - pm.M(16.0f)) - rect.top, pm.M(3.0f) + ((int) ((f2 + f) / 2.0f)) + rect.right, pm.M(16.0f) + i5 + rect.bottom);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.h = drawable;
    }

    public void setOnTabClick(xjf xjfVar) {
        this.w = xjfVar;
    }

    public void setSelectedTab(float f) {
        this.b = f;
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        try {
            b();
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
