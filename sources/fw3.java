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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class fw3 extends EditText {
    public static Boolean a0;
    public int E;
    public lm F;
    public PorterDuffColorFilter G;
    public boolean H;
    public Layout I;
    public int J;
    public final ew3 K;
    public final Rect L;
    public boolean M;
    public int N;
    public Integer O;
    public float P;
    public final boolean Q;
    public vs7 R;
    public int S;
    public int T;
    public boolean[] U;
    public boolean V;
    public boolean W;
    public final ArrayList a;
    public final Stack b;
    public ArrayList c;
    public boolean d;
    public boolean e;
    public final ll0 f;
    public boolean h;
    private Path n;
    public int r;
    public int s;
    public float w;
    public float x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw3(Context context) {
        super(context, null, 0, R.style.EditTextNoBackgroundStyle);
        String str;
        boolean z = false;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = new Stack();
        this.c = new ArrayList();
        this.e = true;
        this.n = new Path();
        this.H = true;
        this.I = null;
        this.K = new ew3(this, (byte) 2);
        this.L = new Rect();
        Boolean bool = a0;
        if (bool == null) {
            String str2 = Build.MANUFACTURER;
            if ((str2 == null || (!str2.toLowerCase().contains("honor") && !str2.toLowerCase().contains("huawei") && !str2.toLowerCase().contains("alps") && !str2.toLowerCase().contains("vivo") && !str2.toLowerCase().contains("oppo") && !str2.toLowerCase().contains("oneplus") && !str2.toLowerCase().contains("realme"))) && ((str = Build.MODEL) == null || !str.toLowerCase().contains("mediapad"))) {
                z = true;
            }
            bool = Boolean.valueOf(z);
            a0 = bool;
        }
        this.Q = bool.booleanValue();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            this.f = new ll0(this, arrayList, new dv2(this, (byte) 29));
        }
    }

    public final void d() {
        int i;
        int i2;
        CharSequence text = getLayout() != null ? getLayout().getText() : null;
        boolean z = text instanceof Spannable;
        ew3 ew3Var = this.K;
        boolean z2 = false;
        if (z) {
            Spannable spannable = (Spannable) text;
            for (dub dubVar : (dub[]) spannable.getSpans(0, spannable.length(), dub.class)) {
                int spanStart = spannable.getSpanStart(dubVar);
                int spanEnd = spannable.getSpanEnd(dubVar);
                if (dubVar.b() && ((spanStart > (i = this.r) && spanEnd < this.s) || ((i > spanStart && i < spanEnd) || ((i2 = this.s) > spanStart && i2 < spanEnd)))) {
                    removeCallbacks(ew3Var);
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
        postDelayed(ew3Var, 10000L);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        ll0 ll0Var;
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
                g89 g89Var = (g89) obj;
                bf4 bf4Var = g89Var.e.K;
                boolean z3 = g89Var.b() && g89Var.g.contains(motionEvent.getX(), motionEvent.getY() - ((float) paddingTop));
                if (motionEvent.getAction() == 0) {
                    if (bf4Var != null) {
                        bf4Var.d(z3);
                    }
                } else if (motionEvent.getAction() == 1) {
                    if (bf4Var != null && bf4Var.c && z3) {
                        g89Var.e.e = !r5.e;
                        g(true);
                        z = true;
                    }
                    if (bf4Var != null) {
                        bf4Var.d(false);
                    }
                } else if (motionEvent.getAction() == 3 && bf4Var != null) {
                    bf4Var.d(false);
                }
                z = (bf4Var != null && bf4Var.c) || z;
            }
        }
        if (!z) {
            if (this.e && (ll0Var = this.f) != null && ((GestureDetector) ((or3) ll0Var.d).a).onTouchEvent(motionEvent)) {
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
        return em.f();
    }

    public final void f() {
        Editable text = getText();
        if (text != null) {
            for (dub dubVar : (dub[]) text.getSpans(0, text.length(), dub.class)) {
                if (dubVar.b()) {
                    boolean z = this.d;
                    cub cubVar = dubVar.b;
                    if (z) {
                        cubVar.a |= 512;
                    } else {
                        cubVar.a &= -513;
                    }
                }
            }
        }
        h();
    }

    public final void g(boolean z) {
        if (this.V) {
            this.W = true;
            return;
        }
        int i = 0;
        int length = (getLayout() == null || getLayout().getText() == null) ? 0 : getLayout().getText().length();
        if (z || this.S != length) {
            this.T = 2;
            this.S = length;
        }
        if (this.T > 0) {
            boolean[] zArr = this.U;
            if (zArr == null) {
                zArr = new boolean[1];
                this.U = zArr;
            }
            zArr[0] = false;
            this.W = false;
            this.V = true;
            this.c = k89.f(this, getLayout(), this.c, this.U);
            if (this.W) {
                this.c = k89.f(this, getLayout(), this.c, this.U);
            }
            this.V = false;
            this.W = false;
            if (this.U[0]) {
                float textSize = getTextSize();
                setTextSize(0, 1.0f + textSize);
                setTextSize(0, textSize);
            }
            this.T--;
            if (getLayout() != null && getLayout().getText() != null) {
                i = getLayout().getText().length();
            }
            this.S = i;
        }
    }

    public float getOffsetY() {
        return this.P;
    }

    public CharSequence getTextToUse() {
        Editable text = getText();
        if (text == null) {
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(text);
        i89[] i89VarArr = (i89[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), i89.class);
        for (int length = i89VarArr.length - 1; length >= 0; length--) {
            i89 i89Var = i89VarArr[length];
            int spanStart = spannableStringBuilder.getSpanStart(i89Var);
            int spanEnd = spannableStringBuilder.getSpanEnd(i89Var);
            spannableStringBuilder.removeSpan(i89Var);
            spannableStringBuilder.delete(spanStart, spanEnd);
        }
        return spannableStringBuilder;
    }

    public final void h() {
        fw3 fw3Var;
        lm lmVar;
        lm lmVar2;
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
            fw3Var = this;
        } else {
            if (this.H && (lmVar2 = this.F) != null) {
                ArrayList arrayList2 = lmVar2.a;
                for (int i = 0; i < arrayList2.size(); i++) {
                    ((km) arrayList2.get(i)).d.recordPositions = false;
                }
            }
            ArrayList arrayList3 = this.c;
            short s = swa.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout2 = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i2 = measuredWidth;
            fw3Var = this;
            swa.a(fw3Var, layout2, 0, i2, (Spanned) getText(), stack, arrayList, arrayList3);
            if (fw3Var.H && (lmVar = fw3Var.F) != null) {
                ArrayList arrayList4 = lmVar.a;
                for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                    ((km) arrayList4.get(i3)).d.recordPositions = true;
                }
            }
        }
        fw3Var.invalidate();
    }

    public final void i(swa swaVar, float f, float f2) {
        if (this.d) {
            return;
        }
        this.w = f;
        this.x = f2;
        this.y = false;
        removeCallbacks(this.K);
        j(true, false);
        swaVar.q = new ew3(this, (byte) 0);
        float sqrt = (float) Math.sqrt(Math.pow(getHeight(), 2.0d) + Math.pow(getWidth(), 2.0d));
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((swa) obj).k(f, f2, sqrt, false);
        }
    }

    public final void j(boolean z, boolean z2) {
        this.d = z;
        Editable text = getText();
        if (text != null) {
            for (dub dubVar : (dub[]) text.getSpans(0, text.length(), dub.class)) {
                if (dubVar.b()) {
                    cub cubVar = dubVar.b;
                    if (z) {
                        cubVar.a |= 512;
                    } else {
                        cubVar.a &= -513;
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
        if (this.H) {
            int length = (getLayout() == null || getLayout().getText() == null) ? 0 : getLayout().getText().length();
            if (!z && this.I == getLayout() && this.J == length) {
                return;
            }
            this.F = pm.update(e(), this, this.F, getLayout());
            this.I = getLayout();
            this.J = length;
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
        removeCallbacks(this.K);
        pm.release(this, this.F);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        if (this.M && getScrollY() != 0) {
            canvas.clipRect(-pl.M(3.0f), (getScrollY() - super.getExtendedPaddingTop()) - this.P, getMeasuredWidth(), ((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.P);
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
                Rect bounds = ((swa) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top, bounds.right + paddingLeft, bounds.bottom, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
        }
        g(false);
        for (int i3 = 0; i3 < this.c.size(); i3++) {
            g89 g89Var = (g89) this.c.get(i3);
            int width = getWidth();
            int i4 = this.E;
            getPaint();
            g89Var.a(canvas, width, i4);
        }
        k(false);
        boolean z = this.Q;
        if (z) {
            vs7 vs7Var = this.R;
            if (vs7Var == null) {
                vs7Var = new vs7();
                this.R = vs7Var;
            }
            vs7Var.a = canvas;
            super.onDraw(vs7Var);
        } else {
            super.onDraw(canvas);
        }
        if (this.H && this.F != null) {
            canvas.save();
            canvas.translate(getPaddingLeft(), 0.0f);
            pm.drawAnimatedEmojis(canvas, getLayout(), this.F, 0.0f, arrayList, computeVerticalScrollOffset() - pl.M(6.0f), computeVerticalScrollOffset() + computeVerticalScrollExtent(), 0.0f, 1.0f, this.G);
            canvas.restore();
        }
        canvas.restore();
        if (arrayList.isEmpty()) {
            return;
        }
        if (((swa) arrayList.get(0)).f()) {
            canvas.save();
            canvas.clipPath(this.n);
            this.n.rewind();
            ((swa) arrayList.get(0)).e(this.n);
            canvas.clipPath(this.n);
            canvas.translate(0.0f, -getPaddingTop());
            if (z) {
                vs7 vs7Var2 = this.R;
                if (vs7Var2 == null) {
                    vs7Var2 = new vs7();
                    this.R = vs7Var2;
                }
                vs7Var2.a = canvas;
                super.onDraw(vs7Var2);
            } else {
                super.onDraw(canvas);
            }
            canvas.restore();
        }
        int scrollY = (int) ((getScrollY() - super.getExtendedPaddingTop()) - this.P);
        int width2 = getWidth();
        int scrollY2 = (int) (((getScrollY() + getMeasuredHeight()) + super.getExtendedPaddingBottom()) - this.P);
        Rect rect = this.L;
        rect.set(0, scrollY, width2, scrollY2);
        canvas.save();
        canvas.clipRect(rect);
        canvas.translate(paddingLeft, 0.0f);
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            swa swaVar = (swa) obj2;
            Rect bounds2 = swaVar.getBounds();
            int i5 = rect.top;
            int i6 = bounds2.bottom;
            if ((i5 <= i6 && rect.bottom >= bounds2.top) || (bounds2.top <= rect.bottom && i6 >= i5)) {
                swaVar.i(swaVar.y ? this.E : getPaint().getColor());
                swaVar.draw(canvas);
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
                        swa swaVar = (swa) obj;
                        if (swaVar.getBounds().contains(primaryHorizontal, lineTop)) {
                            break;
                        }
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        k(true);
        g(true);
        invalidate();
    }

    public void setClipToPadding(boolean z) {
        this.M = z;
    }

    public void setEmojiColor(Integer num) {
        this.O = num;
        this.G = new PorterDuffColorFilter(num == null ? this.N : num.intValue(), PorterDuff.Mode.SRC_IN);
        invalidate();
    }

    public void setOffsetY(float f) {
        this.P = f;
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
        this.N = i;
        super.setTextColor(i);
        Integer num = this.O;
        if (num != null) {
            i = num.intValue();
        }
        this.G = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }
}
