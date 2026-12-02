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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class jy3 extends View {
    public final atb E;
    public ohc F;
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
    public final lm x;
    public final lm y;

    public jy3(Context context, atb atbVar) {
        super(context);
        this.a = gl.M(gl.P1() ? 40.0f : 32.0f);
        this.b = new Drawable[11];
        this.n = new int[]{0, 0};
        this.r = new int[]{0, 0};
        this.s = new Paint(1);
        this.w = new RectF();
        q53 q53Var = q53.h;
        this.x = new lm(125L, this, q53Var);
        this.y = new lm(125L, this, q53Var);
        this.G = -1;
        this.H = true;
        this.E = atbVar;
        this.c = getResources().getDrawable(R.drawable.stickers_back_all);
        this.d = getResources().getDrawable(R.drawable.stickers_back_arrow);
        a();
    }

    public final void a() {
        int i = etb.h5;
        atb atbVar = this.E;
        etb.A1(etb.v0(i, atbVar), this.c);
        etb.A1(etb.v0(i, atbVar), this.d);
        ms2.b.setColorFilter(new PorterDuffColorFilter(etb.v0(etb.Ef, atbVar), PorterDuff.Mode.SRC_IN));
    }

    public String getEmoji() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        jy3 jy3Var = this;
        int measuredWidth = jy3Var.getMeasuredWidth();
        int measuredHeight = jy3Var.getMeasuredHeight() - gl.M(2.0f);
        Drawable drawable = jy3Var.c;
        boolean z = 0;
        drawable.setBounds(0, 0, measuredWidth, measuredHeight);
        drawable.draw(canvas);
        int M = jy3Var.h - gl.M(9.0f);
        int measuredHeight2 = jy3Var.getMeasuredHeight() - gl.M(6.34f);
        int M2 = gl.M(9.0f) + jy3Var.h;
        int measuredHeight3 = jy3Var.getMeasuredHeight();
        Drawable drawable2 = jy3Var.d;
        drawable2.setBounds(M, measuredHeight2, M2, measuredHeight3);
        drawable2.draw(canvas);
        if (jy3Var.e != null) {
            boolean z2 = jy3Var.f;
            atb atbVar = jy3Var.E;
            int[] iArr = jy3Var.n;
            lm lmVar = jy3Var.x;
            Paint paint = jy3Var.s;
            Drawable[] drawableArr = jy3Var.b;
            RectF rectF = jy3Var.w;
            float f = 1.0f;
            int i = jy3Var.a;
            if (!z2) {
                float e = lmVar.e(false, iArr[0]);
                float f2 = i;
                int M3 = gl.M(5.0f);
                float f3 = M3;
                int i2 = M3 + i;
                rectF.set((int) ((f2 * e) + gl.M((e * 4.0f) + 5.0f)), f3, r4 + i, i2);
                rectF.inset(gl.M(-2.0f), gl.M(-2.0f));
                paint.setColor(etb.v0(etb.i6, atbVar));
                canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
                for (int i3 = 0; i3 < 6; i3++) {
                    Drawable drawable3 = drawableArr[i3];
                    if (drawable3 != null) {
                        int M4 = gl.M((i3 << 2) + 5) + (i * i3);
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
                float e2 = (i4 == 0 ? lmVar : jy3Var.y).e(z, iArr[i4]);
                int i5 = z;
                float max = Math.max(0.0f, Math.min(f, -e2));
                rectF.set((int) ((i * (e2 + f)) + gl.M((r6 * 4.0f) + (Math.max(0.0f, Math.min(f, r6)) * 3.0f) + 5.0f)), gl.V1(max, ((gl.M(f) + i) * i4) + gl.M(3.0f), (jy3Var.getMeasuredHeight() - i) / 2), r6 + i, r9 + i);
                rectF.inset(gl.M(-2.0f), gl.M(max * (-2.0f)));
                paint.setColor(etb.p1(gl.S1(f, 0.5f, max), etb.v0(etb.i6, atbVar)));
                canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
                int i6 = i5;
                while (i6 < 5) {
                    i6++;
                    int i7 = (i4 * 5) + i6;
                    int M5 = gl.M((i6 << 2) + 8) + (i * i6);
                    int M6 = ((gl.M(f) + i) * i4) + gl.M(3.0f);
                    drawableArr[i7].setBounds(M5, M6, M5 + i, M6 + i);
                    drawableArr[i7].draw(canvas);
                    f = f;
                }
                i4++;
                jy3Var = this;
                z = i5;
            }
            char c = z;
            drawableArr[c].setBounds(gl.M(5.0f), (getMeasuredHeight() - i) / 2, gl.M(5.0f) + i, (getMeasuredHeight() + i) / 2);
            drawableArr[c].draw(canvas);
            canvas.drawRect(gl.M(8.45f) + i, gl.M(2.0f), nm9.v(8.45f, i, 1), getMeasuredHeight() - gl.M(6.0f), etb.j0);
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
            gl.X3(this);
            ohc ohcVar = this.F;
            if (ohcVar != null) {
                ohcVar.a(Integer.valueOf(iArr[0]), Integer.valueOf(iArr[1]));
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

    public void setOnSelectionUpdateListener(ohc ohcVar) {
        this.F = ohcVar;
    }
}
