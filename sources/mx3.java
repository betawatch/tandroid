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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mx3 extends View {
    public final trb E;
    public ggc F;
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
    public final mm x;
    public final mm y;

    public mx3(Context context, trb trbVar) {
        super(context);
        this.a = hl.M(hl.P1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        v43 v43Var = v43.h;
        this.x = new mm(125L, this, v43Var);
        this.y = new mm(125L, this, v43Var);
        this.G = -1;
        this.H = true;
        this.E = trbVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = xrb.h5;
        trb trbVar = this.E;
        xrb.A1(xrb.v0(i, trbVar), this.c);
        xrb.A1(xrb.v0(i, trbVar), this.d);
        tr2.b.setColorFilter(new PorterDuffColorFilter(xrb.v0(xrb.Ef, trbVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        mx3 mx3Var = this;
        int measuredWidth = mx3Var.getMeasuredWidth();
        int measuredHeight = mx3Var.getMeasuredHeight() - hl.M(2.0f);
        Drawable drawable = mx3Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = mx3Var.h - hl.M(9.0f);
        int measuredHeight2 = mx3Var.getMeasuredHeight() - hl.M(6.34f);
        int M2 = hl.M(9.0f) + mx3Var.h;
        int measuredHeight3 = mx3Var.getMeasuredHeight();
        Drawable drawable2 = mx3Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (mx3Var.e != null) {
            boolean z2 = mx3Var.f;
            trb trbVar = mx3Var.E;
            int[] iArr = mx3Var.n;
            mm mmVar = mx3Var.x;
            Paint paint = mx3Var.s;
            Drawable[] drawableArr = mx3Var.b;
            RectF rectF = mx3Var.w;
            float f = 1.0f;
            int i = mx3Var.a;
            if (!z2) {
                float e = mmVar.e(false, iArr[0]);
                float f2 = i;
                int M3 = hl.M(5.0f);
                float f3 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f2 * e) + hl.M((e * 4.0f) + 5.0f)), f3, r4 + i, i2);
                rectF.inset(hl.M(-2.0f), hl.M(-2.0f));
                paint.setColor(xrb.v0(xrb.i6, trbVar));
                canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = hl.M((i3 << 2) + 5) + (i * i3);
                        float min = ((1.0f - (Math.min(0.5f, Math.abs(i3 - e)) * 2.0f)) * 0.1f) + 0.9f;
                        canvas.save();
                        float f4 = f2 / 2.0f;
                        canvas.scale(min, min, M4 + f4, f4 + f3);
                        drawable3.setBounds(M4, M3, M4 + i, i2);
                        drawable3.draw(canvas);
                        canvas.restore();
                    }
                }
                return;
            }
            int i4 = 0;
            while (i4 < 2) {
                float e2 = (i4 == 0 ? mmVar : mx3Var.y).e(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -e2));
                rectF.set((int) ((i * (e2 + f)) + hl.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), hl.V1(max, ((hl.M(f) + i) * i4) + hl.M(3.0f), (mx3Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(hl.M(-2.0f), hl.M(max * (-2.0f)));
                paint.setColor(xrb.p1(hl.S1(f, 0.5f, max), xrb.v0(xrb.i6, trbVar)));
                canvas.drawRoundRect(rectF, hl.M(4.0f), hl.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = hl.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((hl.M(f) + i) * i4) + hl.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                mx3Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(hl.M(5.0f), (getMeasuredHeight() - i) / 2, hl.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(hl.M(8.45f) + i, hl.M(2.0f), jl9.v(8.45f, i, 1), getMeasuredHeight() - hl.M(6.0f), xrb.j0);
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
            hl.X3(this);
            ggc ggcVar = this.F;
            if (ggcVar != null) {
                ggcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(ggc ggcVar) {
        this.F = ggcVar;
    }
}
