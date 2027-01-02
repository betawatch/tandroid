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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tx3 extends View {
    public final ave H;
    public qjf I;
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
    public final un x;
    public final un y;

    public tx3(Context context, ave aveVar) {
        super(context);
        this.a = pm.M(pm.S1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        q33 q33Var = q33.h;
        this.x = new un(125L, this, q33Var);
        this.y = new un(125L, this, q33Var);
        this.J = -1;
        this.K = true;
        this.H = aveVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = eve.b5;
        ave aveVar = this.H;
        eve.B1(eve.u0(i, aveVar), this.c);
        eve.B1(eve.u0(i, aveVar), this.d);
        ar2.b.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.yf, aveVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        tx3 tx3Var = this;
        int measuredWidth = tx3Var.getMeasuredWidth();
        int measuredHeight = tx3Var.getMeasuredHeight() - pm.M(2.0f);
        Drawable drawable = tx3Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = tx3Var.h - pm.M(9.0f);
        int measuredHeight2 = tx3Var.getMeasuredHeight() - pm.M(6.34f);
        int M2 = pm.M(9.0f) + tx3Var.h;
        int measuredHeight3 = tx3Var.getMeasuredHeight();
        Drawable drawable2 = tx3Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (tx3Var.e != null) {
            boolean z2 = tx3Var.f;
            ave aveVar = tx3Var.H;
            int[] iArr = tx3Var.n;
            un unVar = tx3Var.x;
            Paint paint = tx3Var.s;
            Drawable[] drawableArr = tx3Var.b;
            RectF rectF = tx3Var.w;
            float f = 1.0f;
            int i = tx3Var.a;
            if (!z2) {
                float f2 = unVar.f(false, iArr[0]);
                float f3 = i;
                int M3 = pm.M(5.0f);
                float f4 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f3 * f2) + pm.M((f2 * 4.0f) + 5.0f)), f4, r4 + i, i2);
                rectF.inset(pm.M(-2.0f), pm.M(-2.0f));
                paint.setColor(eve.u0(eve.c6, aveVar));
                canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = pm.M((i3 << 2) + 5) + (i * i3);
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
                float f6 = (i4 == 0 ? unVar : tx3Var.y).f(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -f6));
                rectF.set((int) ((i * (f6 + f)) + pm.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), pm.Y1(max, ((pm.M(f) + i) * i4) + pm.M(3.0f), (tx3Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(pm.M(-2.0f), pm.M(max * (-2.0f)));
                paint.setColor(eve.q1(pm.V1(f, 0.5f, max), eve.u0(eve.c6, aveVar)));
                canvas.drawRoundRect(rectF, pm.M(4.0f), pm.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = pm.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((pm.M(f) + i) * i4) + pm.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                tx3Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(pm.M(5.0f), (getMeasuredHeight() - i) / 2, pm.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(pm.M(8.45f) + i, pm.M(2.0f), s98.u(8.45f, i, 1), getMeasuredHeight() - pm.M(6.0f), eve.h0);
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
            pm.c4(this);
            qjf qjfVar = this.I;
            if (qjfVar != null) {
                qjfVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(qjf qjfVar) {
        this.I = qjfVar;
    }
}
