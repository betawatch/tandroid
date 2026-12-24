// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c04 extends View {
    public final k0c E;
    public vpc F;
    public int G;
    public boolean H;
    public long I;
    public boolean J;
    public final int a;
    public final Drawable[] b;
    public final Drawable c;
    public final Drawable d;
    public String e;
    public boolean f;
    public int h;
    public final int[] n;
    public final int[] r;
    public final Paint s;
    public final RectF w;
    public final gn x;
    public final gn y;

    public c04(Context context, k0c k0cVar) {
        super(context);
        this.a = bm.M(bm.S1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        a73 a73Var = a73.h;
        this.x = new gn(125L, this, a73Var);
        this.y = new gn(125L, this, a73Var);
        this.G = -1;
        this.H = true;
        this.E = k0cVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = p0c.b5;
        k0c k0cVar = this.E;
        p0c.A1(p0c.u0(i, k0cVar), this.c);
        p0c.A1(p0c.u0(i, k0cVar), this.d);
        xt2.b.setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.yf, k0cVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        c04 c04Var = this;
        int measuredWidth = c04Var.getMeasuredWidth();
        int measuredHeight = c04Var.getMeasuredHeight() - bm.M(2.0f);
        Drawable drawable = c04Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = c04Var.h - bm.M(9.0f);
        int measuredHeight2 = c04Var.getMeasuredHeight() - bm.M(6.34f);
        int M2 = bm.M(9.0f) + c04Var.h;
        int measuredHeight3 = c04Var.getMeasuredHeight();
        Drawable drawable2 = c04Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (c04Var.e != null) {
            boolean z2 = c04Var.f;
            k0c k0cVar = c04Var.E;
            int[] iArr = c04Var.n;
            gn gnVar = c04Var.x;
            Paint paint = c04Var.s;
            Drawable[] drawableArr = c04Var.b;
            RectF rectF = c04Var.w;
            float f = 1.0f;
            int i = c04Var.a;
            if (!z2) {
                float f2 = gnVar.f(false, iArr[0]);
                float f3 = i;
                int M3 = bm.M(5.0f);
                float f4 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f3 * f2) + bm.M((f2 * 4.0f) + 5.0f)), f4, r4 + i, i2);
                rectF.inset(bm.M(-2.0f), bm.M(-2.0f));
                paint.setColor(p0c.u0(p0c.c6, k0cVar));
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = bm.M((i3 << 2) + 5) + (i * i3);
                        float min = ((1.0f - (Math.min(0.5f, Math.abs(i3 - f2)) * 2.0f)) * 0.1f) + 0.9f;
                        canvas.save();
                        float f5 = f3 / 2.0f;
                        canvas.scale(min, min, M4 + f5, f5 + f4);
                        drawable3.setBounds(M4, M3, M4 + i, i2);
                        drawable3.draw(canvas);
                        canvas.restore();
                    }
                }
                return;
            }
            int i4 = 0;
            while (i4 < 2) {
                float f6 = (i4 == 0 ? gnVar : c04Var.y).f(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -f6));
                rectF.set((int) ((i * (f6 + f)) + bm.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), bm.Y1(max, ((bm.M(f) + i) * i4) + bm.M(3.0f), (c04Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(bm.M(-2.0f), bm.M(max * (-2.0f)));
                paint.setColor(p0c.p1(bm.V1(f, 0.5f, max), p0c.u0(p0c.c6, k0cVar)));
                canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = bm.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((bm.M(f) + i) * i4) + bm.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                c04Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(bm.M(5.0f), (getMeasuredHeight() - i) / 2, bm.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(bm.M(8.45f) + i, bm.M(2.0f), nu9.w(8.45f, i, 1), getMeasuredHeight() - bm.M(6.0f), p0c.h0);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.J) {
            this.J = false;
            return false;
        }
        if (!this.f) {
            return super.onTouchEvent(motionEvent);
        }
        int i4 = 0;
        while (true) {
            Drawable[] drawableArr = this.b;
            if (i4 >= drawableArr.length) {
                i4 = -1;
                break;
            }
            if (drawableArr[i4].getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) || ((i3 = this.G) != -1 && ((i4 == 0 || ((i3 == 0 && i4 >= 1 && i4 <= 5) || (i3 == 1 && i4 >= 6 && i4 <= 10))) && ((int) motionEvent.getX()) >= drawableArr[i4].getBounds().left && ((int) motionEvent.getX()) <= drawableArr[i4].getBounds().right))) {
                break;
            }
            i4++;
        }
        if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2 && motionEvent.getAction() != 1) {
            return false;
        }
        int action = motionEvent.getAction();
        int[] iArr = this.n;
        if (action == 0) {
            this.G = -1;
            this.I = System.currentTimeMillis();
            this.H = iArr[0] == iArr[1];
        }
        int i5 = iArr[0];
        int[] iArr2 = this.r;
        iArr2[0] = i5;
        iArr2[1] = iArr[1];
        boolean z = System.currentTimeMillis() - this.I > 300 && motionEvent.getAction() == 2;
        if (i4 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
        } else if (i4 >= 1 && i4 <= 5 && ((i2 = this.G) == -1 || i2 == 0)) {
            this.G = 0;
            int i6 = i4 - 1;
            iArr[0] = i6;
            if (iArr[1] == -1 || (this.H && z)) {
                iArr[1] = i6;
            }
        } else if (i4 >= 6 && i4 <= 10 && ((i = this.G) == -1 || i == 1)) {
            this.G = 1;
            int i7 = i4 - 6;
            iArr[1] = i7;
            if (iArr[0] == -1 || (this.H && z)) {
                iArr[0] = i7;
            }
        }
        if (iArr2[0] != iArr[0] || iArr2[1] != iArr[1]) {
            bm.b4(this);
            vpc vpcVar = this.F;
            if (vpcVar != null) {
                vpcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
            }
        }
        invalidate();
        if (motionEvent.getAction() == 1) {
            this.G = -1;
        }
        return true;
    }

    public void setArrowX(int i) {
        this.h = i;
        invalidate();
    }

    public void setOnSelectionUpdateListener(vpc vpcVar) {
        this.F = vpcVar;
    }
}
