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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bc7 extends View implements xxb {
    public final ArrayList a;
    public float b;
    public final ayb c;
    public final Paint d;
    public int e;
    public int f;
    public Drawable h;
    public float n;
    public float r;
    public final RectF s;
    public zmc w;

    public bc7(Context context, ayb aybVar) {
        super(context);
        this.a = new ArrayList();
        this.d = new Paint(1);
        this.n = bm.M(14.0f);
        this.r = bm.M(0.0f);
        this.s = new RectF();
        this.c = aybVar;
        b();
    }

    public final void a(int i, String str) {
        this.a.add(new ac7(i, str));
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.ye));
    }

    public final void b() {
        int[] iArr;
        boolean o = eyb.I.o();
        Paint paint = this.d;
        if (o) {
            this.e = -1862270977;
            this.f = -1325400065;
            paint.setColor(285212671);
            return;
        }
        int i = eyb.ye;
        ayb aybVar = this.c;
        int u0 = eyb.u0(i, aybVar);
        if ((aybVar instanceof ew1) && (((ew1) aybVar).m() instanceof yn7) && (iArr = ((yn7) ((ew1) aybVar).m()).a) != null) {
            u0 = bm.x0(bm.x0(iArr[0], iArr[1]), bm.x0(iArr[2], iArr[3]));
        }
        this.e = eyb.b(-1606201797, u0);
        this.f = eyb.b(-448573893, u0);
        paint.setColor(eyb.b(814980216, u0));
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
                    bm.Y1(f - floor, ((ac7) arrayList.get(floor)).c, ((ac7) arrayList.get(ceil)).c, rectF);
                } else {
                    rectF.set(((ac7) arrayList.get(floor)).c);
                }
            } else if (z2) {
                rectF.set(((ac7) arrayList.get(ceil)).c);
            }
            Drawable drawable = this.h;
            if (drawable != null) {
                drawable.draw(canvas);
            }
            if (z || z2) {
                canvas.drawRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), this.d);
            }
            for (int i = 0; i < arrayList.size(); i++) {
                ac7 ac7Var = (ac7) arrayList.get(i);
                ac7Var.b.c(ac7Var.c.left + this.n, getMeasuredHeight() / 2.0f, 1.0f, hp2.f(1.0f - Math.abs(f - i), this.e, this.f), canvas);
            }
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        byte b;
        zmc zmcVar;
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
                if (((ac7) arrayList.get(i)).d.contains(x, y)) {
                    b = ((ac7) arrayList.get(i)).a;
                    break;
                }
                i++;
            }
            if (motionEvent.getAction() == 0) {
                if (b != -1) {
                    return true;
                }
            } else if (motionEvent.getAction() == 1 && b != -1 && (zmcVar = this.w) != null) {
                zmcVar.a(Integer.valueOf(b));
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
        this.n = bm.M(14.0f);
        float f = 0.0f;
        this.r = bm.M(0.0f);
        int i3 = 0;
        while (true) {
            arrayList = this.a;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (i3 > 0) {
                f += this.r;
            }
            f += ((ac7) arrayList.get(i3)).b.j() + this.n + this.n;
            i3++;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float M = (measuredHeight - bm.M(26.0f)) / 2.0f;
        float M2 = (bm.M(26.0f) + measuredHeight) / 2.0f;
        float f2 = measuredWidth;
        float f3 = (f2 - f) / 2.0f;
        float f4 = f3;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            float j = ((ac7) arrayList.get(i4)).b.j() + this.n + this.n;
            ((ac7) arrayList.get(i4)).c.set(f4, M, f4 + j, M2);
            ((ac7) arrayList.get(i4)).d.set(((ac7) arrayList.get(i4)).c);
            ((ac7) arrayList.get(i4)).d.inset((-this.r) / 2.0f, -M);
            f4 += j + this.r;
        }
        Drawable drawable = this.h;
        if (drawable != null) {
            Rect rect = bm.Q;
            drawable.getPadding(rect);
            int i5 = measuredHeight / 2;
            this.h.setBounds((((int) f3) - bm.M(3.0f)) - rect.left, (i5 - bm.M(16.0f)) - rect.top, bm.M(3.0f) + ((int) ((f2 + f) / 2.0f)) + rect.right, bm.M(16.0f) + i5 + rect.bottom);
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        this.h = drawable;
    }

    public void setOnTabClick(zmc zmcVar) {
        this.w = zmcVar;
    }

    public void setSelectedTab(float f) {
        this.b = f;
        invalidate();
    }

    @Override // xxb
    public final void updateColors() {
        try {
            b();
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
