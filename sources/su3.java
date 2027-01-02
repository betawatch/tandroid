// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Looper;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.EditText;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Stack;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class su3 extends EditText {
    public static Boolean d0;
    public int H;
    public ln I;
    public PorterDuffColorFilter J;
    public boolean K;
    public Layout L;
    public int M;
    public final ru3 N;
    public final Rect O;
    public boolean P;
    public int Q;
    public Integer R;
    public float S;
    public final boolean T;
    public lp7 U;
    public int V;
    public int W;
    public final ArrayList a;
    public boolean[] a0;
    public final Stack b;
    public boolean b0;
    public ArrayList c;
    public boolean c0;
    public boolean d;
    public boolean e;
    public final fm0 f;
    public boolean h;
    private Path n;
    public int r;
    public int s;
    public float w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su3(Context context) {
        super(context, null, 0, R.style.EditTextNoBackgroundStyle);
        String str;
        boolean z = false;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = new Stack();
        this.c = new ArrayList();
        byte b = 1;
        this.e = true;
        this.n = new Path();
        this.K = true;
        this.L = null;
        this.N = new ru3(this, (byte) 2);
        this.O = new Rect();
        Boolean bool = d0;
        if (bool == null) {
            String str2 = Build.MANUFACTURER;
            if ((str2 == null || (!str2.toLowerCase().contains("honor") && !str2.toLowerCase().contains("huawei") && !str2.toLowerCase().contains("alps") && !str2.toLowerCase().contains("vivo") && !str2.toLowerCase().contains("oppo") && !str2.toLowerCase().contains("oneplus") && !str2.toLowerCase().contains("realme"))) && ((str = Build.MODEL) == null || !str.toLowerCase().contains("mediapad"))) {
                z = true;
            }
            bool = Boolean.valueOf(z);
            d0 = bool;
        }
        this.T = bool.booleanValue();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            this.f = new fm0(this, arrayList, new ur3(this, b));
        }
    }

    public final void d() {
        int i;
        int i2;
        CharSequence text = getLayout() != null ? getLayout().getText() : null;
        boolean z = text instanceof Spannable;
        ru3 ru3Var = this.N;
        boolean z2 = false;
        if (z) {
            Spannable spannable = (Spannable) text;
            for (vte vteVar : (vte[]) spannable.getSpans(0, spannable.length(), vte.class)) {
                int spanStart = spannable.getSpanStart(vteVar);
                int spanEnd = spannable.getSpanEnd(vteVar);
                if (vteVar.b() && ((spanStart > (i = this.r) && spanEnd < this.s) || ((i > spanStart && i < spanEnd) || ((i2 = this.s) > spanStart && i2 < spanEnd)))) {
                    removeCallbacks(ru3Var);
                    this.y = false;
                    z2 = true;
                    break;
                }
            }
        }
        if (!this.d || z2 || this.y) {
            return;
        }
        this.y = true;
        postDelayed(ru3Var, 10000L);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        fm0 fm0Var;
        int paddingTop = getPaddingTop() - getScrollY();
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            z = false;
        } else {
            int size = arrayList.size();
            z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z29 z29Var = (z29) obj;
                uc4 uc4Var = z29Var.e.N;
                boolean z3 = z29Var.b() && z29Var.g.contains(motionEvent.getX(), motionEvent.getY() - ((float) paddingTop));
                if (motionEvent.getAction() == 0) {
                    if (uc4Var != null) {
                        uc4Var.d(z3);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (uc4Var != null && uc4Var.c && z3) {
                        z29Var.e.e = !r5.e;
                        g(true);
                        z = true;
                    }
                    if (uc4Var != null) {
                        uc4Var.d(false);
                    }
                } else if (motionEvent.getAction() == 3 && uc4Var != null) {
                    uc4Var.d(false);
                }
                z = (uc4Var != null && uc4Var.c) || z;
            }
        }
        if (!z) {
            if (this.e && (fm0Var = this.f) != null && ((GestureDetector) ((ya3) fm0Var.d).b).onTouchEvent(motionEvent)) {
                if (motionEvent.getActionMasked() == 1) {
                    MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
                    super.dispatchTouchEvent(obtain);
                    obtain.recycle();
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (!super.dispatchTouchEvent(motionEvent) && !z2) {
                return false;
            }
        }
        return true;
    }

    public int e() {
        return en.f();
    }

    public final void f() {
        Editable text = getText();
        if (text != null) {
            for (vte vteVar : (vte[]) text.getSpans(0, text.length(), vte.class)) {
                if (vteVar.b()) {
                    boolean z = this.d;
                    ute uteVar = vteVar.b;
                    if (z) {
                        uteVar.a |= 512;
                    } else {
                        uteVar.a &= -513;
                    }
                }
            }
        }
        h();
    }

    public final void g(boolean z) {
        if (this.b0) {
            this.c0 = true;
            return;
        }
        int i = 0;
        int length = (getLayout() == null || getLayout().getText() == null) ? 0 : getLayout().getText().length();
        if (z || this.V != length) {
            this.W = 2;
            this.V = length;
        }
        if (this.W > 0) {
            boolean[] zArr = this.a0;
            if (zArr == null) {
                zArr = new boolean[1];
                this.a0 = zArr;
            }
            zArr[0] = false;
            this.c0 = false;
            this.b0 = true;
            this.c = d39.f(this, getLayout(), this.c, this.a0);
            if (this.c0) {
                this.c = d39.f(this, getLayout(), this.c, this.a0);
            }
            this.b0 = false;
            this.c0 = false;
            if (this.a0[0]) {
                float textSize = getTextSize();
                setTextSize(0, 1.0f + textSize);
                setTextSize(0, textSize);
            }
            this.W--;
            if (getLayout() != null && getLayout().getText() != null) {
                i = getLayout().getText().length();
            }
            this.V = i;
        }
    }

    public float getOffsetY() {
        return this.S;
    }

    public CharSequence getTextToUse() {
        Editable text = getText();
        if (text == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        b39[] b39VarArr = (b39[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), b39.class);
        for (int length = b39VarArr.length - 1; length >= 0; length--) {
            b39 b39Var = b39VarArr[length];
            int spanStart = spannableStringBuilder.getSpanStart(b39Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(b39Var);
            spannableStringBuilder.removeSpan(b39Var);
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public final void h() {
        su3 su3Var;
        ln lnVar;
        ln lnVar2;
        ArrayList arrayList = this.a;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.b;
        stack.addAll(arrayList);
        arrayList.clear();
        if (this.d) {
            invalidate();
            return;
        }
        Layout layout = getLayout();
        if (layout == null || !(layout.getText() instanceof Spannable)) {
            su3Var = this;
        } else {
            if (this.K && (lnVar2 = this.I) != null) {
                ArrayList arrayList2 = lnVar2.a;
                for (int i = 0; i < arrayList2.size(); i++) {
                    ((kn) arrayList2.get(i)).d.recordPositions = false;
                }
            }
            ArrayList arrayList3 = this.c;
            short s = wna.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout2 = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i2 = measuredWidth;
            su3Var = this;
            wna.a(su3Var, layout2, 0, i2, (Spanned) getText(), stack, arrayList, arrayList3);
            if (su3Var.K && (lnVar = su3Var.I) != null) {
                ArrayList arrayList4 = lnVar.a;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ((kn) arrayList4.get(i3)).d.recordPositions = true;
                }
            }
        }
        su3Var.invalidate();
    }

    public final void i(wna wnaVar, float f, float f2) {
        if (this.d) {
            return;
        }
        this.w = f;
        this.x = f2;
        this.y = false;
        removeCallbacks(this.N);
        j(true, false);
        wnaVar.q = new ru3(this, (byte) 0);
        float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wna) obj).j(f, f2, sqrt, false);
        }
    }

    public final void j(boolean z, boolean z2) {
        this.d = z;
        Editable text = getText();
        if (text != null) {
            for (vte vteVar : (vte[]) text.getSpans(0, text.length(), vte.class)) {
                if (vteVar.b()) {
                    ute uteVar = vteVar.b;
                    if (z) {
                        uteVar.a |= 512;
                    } else {
                        uteVar.a &= -513;
                    }
                }
            }
        }
        this.h = true;
        setText(text, TextView.BufferType.EDITABLE);
        setSelection(this.r, this.s);
        this.h = false;
        if (z2) {
            h();
        }
    }

    public final void k(boolean z) {
        if (this.K) {
            int length = (getLayout() == null || getLayout().getText() == null) ? 0 : getLayout().getText().length();
            if (!z && this.L == getLayout() && this.M == length) {
                return;
            }
            this.I = pn.update(e(), this, this.I, getLayout());
            this.L = getLayout();
            this.M = length;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        k(true);
        g(false);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.N);
        pn.release(this, this.I);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        if (this.P && getScrollY() != 0) {
            canvas.clipRect(-pm.M(3.0f), (getScrollY() - super.getExtendedPaddingTop()) - this.S, getMeasuredWidth(), ((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.S);
        }
        int paddingLeft = getPaddingLeft();
        ArrayList arrayList = this.a;
        int i = 0;
        if (!arrayList.isEmpty()) {
            this.n.rewind();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Rect bounds = ((wna) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top, bounds.right + paddingLeft, bounds.bottom, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
        }
        g(false);
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            z29 z29Var = (z29) this.c.get(i3);
            int width = getWidth();
            int i4 = this.H;
            getPaint();
            z29Var.a(canvas, width, i4);
        }
        k(false);
        boolean z = this.T;
        if (z) {
            lp7 lp7Var = this.U;
            if (lp7Var == null) {
                lp7Var = new lp7();
                this.U = lp7Var;
            }
            lp7Var.a = canvas;
            super.onDraw(lp7Var);
        } else {
            super.onDraw(canvas);
        }
        if (this.K && this.I != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), 0.0f);
            pn.drawAnimatedEmojis(canvas, getLayout(), this.I, 0.0f, arrayList, computeVerticalScrollOffset() - pm.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, this.J);
            canvas.restore();
        }
        canvas.restore();
        if (arrayList.isEmpty()) {
            return;
        }
        if (((wna) arrayList.get(0)).f()) {
            canvas.save();
            canvas.clipPath(this.n);
            this.n.rewind();
            ((wna) arrayList.get(0)).e(this.n);
            canvas.clipPath(this.n);
            canvas.translate(0.0f, -getPaddingTop());
            if (z) {
                lp7 lp7Var2 = this.U;
                if (lp7Var2 == null) {
                    lp7Var2 = new lp7();
                    this.U = lp7Var2;
                }
                lp7Var2.a = canvas;
                super.onDraw(lp7Var2);
            } else {
                super.onDraw(canvas);
            }
            canvas.restore();
        }
        int scrollY = (int) ((getScrollY() - super.getExtendedPaddingTop()) - this.S);
        int width2 = getWidth();
        int scrollY2 = (int) (((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.S);
        Rect rect = this.O;
        rect.set(0, scrollY, width2, scrollY2);
        canvas.save();
        canvas.clipRect(rect);
        canvas.translate(paddingLeft, 0.0f);
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            wna wnaVar = (wna) obj2;
            Rect bounds2 = wnaVar.getBounds();
            int i5 = rect.top;
            int i6 = bounds2.bottom;
            if ((i5 <= i6 && rect.bottom >= bounds2.top) || (bounds2.top <= rect.bottom && i6 >= i5)) {
                wnaVar.h(wnaVar.y ? this.H : getPaint().getColor());
                wnaVar.draw(canvas);
            }
        }
        canvas.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g(false);
    }

    @Override // android.widget.TextView
    public void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        if (this.h) {
            return;
        }
        this.r = i;
        this.s = i2;
        d();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        r10 = r10 - r9;
        r6.r += r10;
        r6.s += r10;
        i(r4, r8, r7);
     */
    @Override // android.widget.TextView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        if (!this.h) {
            f();
            try {
                Layout layout = getLayout();
                if ((charSequence instanceof Spannable) && layout != null) {
                    int lineForOffset = layout.getLineForOffset(i);
                    int primaryHorizontal = (int) layout.getPrimaryHorizontal(i);
                    int lineTop = (int) ((layout.getLineTop(lineForOffset) + layout.getLineBottom(lineForOffset)) / 2.0f);
                    ArrayList arrayList = this.a;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        Object obj = arrayList.get(i4);
                        i4++;
                        wna wnaVar = (wna) obj;
                        if (wnaVar.getBounds().contains(primaryHorizontal, lineTop)) {
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        k(true);
        g(true);
        invalidate();
    }

    public void setClipToPadding(boolean z) {
        this.P = z;
    }

    public void setEmojiColor(Integer num) {
        this.R = num;
        this.J = new PorterDuffColorFilter(num == null ? this.Q : num.intValue(), PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void setOffsetY(float f) {
        this.S = f;
        invalidate();
    }

    public void setShouldRevealSpoilersByTouch(boolean z) {
        this.e = z;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!this.h) {
            this.d = false;
            Stack stack = this.b;
            if (stack != null) {
                stack.clear();
            }
        }
        super.setText(charSequence, bufferType);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        this.Q = i;
        super.setTextColor(i);
        Integer num = this.R;
        if (num != null) {
            i = num.intValue();
        }
        this.J = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }
}
