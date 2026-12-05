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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fz3 extends View {
    public final hvb E;
    public yjc F;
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
    public final um x;
    public final um y;

    public fz3(Context context, hvb hvbVar) {
        super(context);
        this.a = pl.M(pl.Q1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        j63 j63Var = j63.h;
        this.x = new um(125L, this, j63Var);
        this.y = new um(125L, this, j63Var);
        this.G = -1;
        this.H = true;
        this.E = hvbVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = lvb.h5;
        hvb hvbVar = this.E;
        lvb.A1(lvb.v0(i, hvbVar), this.c);
        lvb.A1(lvb.v0(i, hvbVar), this.d);
        ft2.b.setColorFilter(new PorterDuffColorFilter(lvb.v0(lvb.Ef, hvbVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        fz3 fz3Var = this;
        int measuredWidth = fz3Var.getMeasuredWidth();
        int measuredHeight = fz3Var.getMeasuredHeight() - pl.M(2.0f);
        Drawable drawable = fz3Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = fz3Var.h - pl.M(9.0f);
        int measuredHeight2 = fz3Var.getMeasuredHeight() - pl.M(6.34f);
        int M2 = pl.M(9.0f) + fz3Var.h;
        int measuredHeight3 = fz3Var.getMeasuredHeight();
        Drawable drawable2 = fz3Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (fz3Var.e != null) {
            boolean z2 = fz3Var.f;
            hvb hvbVar = fz3Var.E;
            int[] iArr = fz3Var.n;
            um umVar = fz3Var.x;
            Paint paint = fz3Var.s;
            Drawable[] drawableArr = fz3Var.b;
            RectF rectF = fz3Var.w;
            float f = 1.0f;
            int i = fz3Var.a;
            if (!z2) {
                float e = umVar.e(false, iArr[0]);
                float f2 = i;
                int M3 = pl.M(5.0f);
                float f3 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f2 * e) + pl.M((e * 4.0f) + 5.0f)), f3, r4 + i, i2);
                rectF.inset(pl.M(-2.0f), pl.M(-2.0f));
                paint.setColor(lvb.v0(lvb.i6, hvbVar));
                canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = pl.M((i3 << 2) + 5) + (i * i3);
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
                float e2 = (i4 == 0 ? umVar : fz3Var.y).e(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -e2));
                rectF.set((int) ((i * (e2 + f)) + pl.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), pl.W1(max, ((pl.M(f) + i) * i4) + pl.M(3.0f), (fz3Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(pl.M(-2.0f), pl.M(max * (-2.0f)));
                paint.setColor(lvb.p1(pl.T1(f, 0.5f, max), lvb.v0(lvb.i6, hvbVar)));
                canvas.drawRoundRect(rectF, pl.M(4.0f), pl.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = pl.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((pl.M(f) + i) * i4) + pl.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                fz3Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(pl.M(5.0f), (getMeasuredHeight() - i) / 2, pl.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(pl.M(8.45f) + i, pl.M(2.0f), io9.v(8.45f, i, 1), getMeasuredHeight() - pl.M(6.0f), lvb.j0);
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
            pl.Y3(this);
            yjc yjcVar = this.F;
            if (yjcVar != null) {
                yjcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(yjc yjcVar) {
        this.F = yjcVar;
    }
}
