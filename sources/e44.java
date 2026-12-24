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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e44 extends View {
    public final h8c H;
    public dyc I;
    public int J;
    public boolean K;
    public long L;
    public boolean M;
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
    public final io x;
    public final io y;

    public e44(Context context, h8c h8cVar) {
        super(context);
        this.a = cn.M(cn.S1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        m93 m93Var = m93.h;
        this.x = new io(125L, this, m93Var);
        this.y = new io(125L, this, m93Var);
        this.J = -1;
        this.K = true;
        this.H = h8cVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = l8c.b5;
        h8c h8cVar = this.H;
        l8c.B1(l8c.u0(i, h8cVar), this.c);
        l8c.B1(l8c.u0(i, h8cVar), this.d);
        iw2.b.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.yf, h8cVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        e44 e44Var = this;
        int measuredWidth = e44Var.getMeasuredWidth();
        int measuredHeight = e44Var.getMeasuredHeight() - cn.M(2.0f);
        Drawable drawable = e44Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = e44Var.h - cn.M(9.0f);
        int measuredHeight2 = e44Var.getMeasuredHeight() - cn.M(6.34f);
        int M2 = cn.M(9.0f) + e44Var.h;
        int measuredHeight3 = e44Var.getMeasuredHeight();
        Drawable drawable2 = e44Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (e44Var.e != null) {
            boolean z2 = e44Var.f;
            h8c h8cVar = e44Var.H;
            int[] iArr = e44Var.n;
            io ioVar = e44Var.x;
            Paint paint = e44Var.s;
            Drawable[] drawableArr = e44Var.b;
            RectF rectF = e44Var.w;
            float f = 1.0f;
            int i = e44Var.a;
            if (!z2) {
                float f2 = ioVar.f(false, iArr[0]);
                float f3 = i;
                int M3 = cn.M(5.0f);
                float f4 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f3 * f2) + cn.M((f2 * 4.0f) + 5.0f)), f4, r4 + i, i2);
                rectF.inset(cn.M(-2.0f), cn.M(-2.0f));
                paint.setColor(l8c.u0(l8c.c6, h8cVar));
                canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = cn.M((i3 << 2) + 5) + (i * i3);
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
                float f6 = (i4 == 0 ? ioVar : e44Var.y).f(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -f6));
                rectF.set((int) ((i * (f6 + f)) + cn.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), cn.Y1(max, ((cn.M(f) + i) * i4) + cn.M(3.0f), (e44Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(cn.M(-2.0f), cn.M(max * (-2.0f)));
                paint.setColor(l8c.q1(cn.V1(f, 0.5f, max), l8c.u0(l8c.c6, h8cVar)));
                canvas.drawRoundRect(rectF, cn.M(4.0f), cn.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = cn.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((cn.M(f) + i) * i4) + cn.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                e44Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(cn.M(5.0f), (getMeasuredHeight() - i) / 2, cn.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(cn.M(8.45f) + i, cn.M(2.0f), dg9.w(8.45f, i, 1), getMeasuredHeight() - cn.M(6.0f), l8c.h0);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        if (this.M) {
            this.M = false;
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
            if (drawableArr[i4].getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY()) || ((i3 = this.J) != -1 && ((i4 == 0 || ((i3 == 0 && i4 >= 1 && i4 <= 5) || (i3 == 1 && i4 >= 6 && i4 <= 10))) && ((int) motionEvent.getX()) >= drawableArr[i4].getBounds().left && ((int) motionEvent.getX()) <= drawableArr[i4].getBounds().right))) {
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
            this.J = -1;
            this.L = System.currentTimeMillis();
            this.K = iArr[0] == iArr[1];
        }
        int i5 = iArr[0];
        int[] iArr2 = this.r;
        iArr2[0] = i5;
        iArr2[1] = iArr[1];
        boolean z = System.currentTimeMillis() - this.L > 300 && motionEvent.getAction() == 2;
        if (i4 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
        } else if (i4 >= 1 && i4 <= 5 && ((i2 = this.J) == -1 || i2 == 0)) {
            this.J = 0;
            int i6 = i4 - 1;
            iArr[0] = i6;
            if (iArr[1] == -1 || (this.K && z)) {
                iArr[1] = i6;
            }
        } else if (i4 >= 6 && i4 <= 10 && ((i = this.J) == -1 || i == 1)) {
            this.J = 1;
            int i7 = i4 - 6;
            iArr[1] = i7;
            if (iArr[0] == -1 || (this.K && z)) {
                iArr[0] = i7;
            }
        }
        if (iArr2[0] != iArr[0] || iArr2[1] != iArr[1]) {
            cn.b4(this);
            dyc dycVar = this.I;
            if (dycVar != null) {
                dycVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
            }
        }
        invalidate();
        if (motionEvent.getAction() == 1) {
            this.J = -1;
        }
        return true;
    }

    public void setArrowX(int i) {
        this.h = i;
        invalidate();
    }

    public void setOnSelectionUpdateListener(dyc dycVar) {
        this.I = dycVar;
    }
}
