// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class lm9 implements ck7 {
    public boolean E;
    public int F;
    public int G;
    public TLObject H;
    public boolean J;
    public w41 K;
    public ek7 L;
    public rm9 M;
    public float N;
    public int O;
    public float P;
    public int Q;
    public int T;
    public int U;
    public int V;
    public View W;
    public final pn9 a;
    public final Rect b;
    public final int c;
    public StaticLayout d;
    public float e;
    public int f;
    public int h;
    public int n;
    public CheckBoxBase r;
    public float s;
    public int w;
    public boolean x;
    public boolean y;
    public final RectF I = new RectF();
    public boolean R = true;
    public boolean S = true;

    public lm9(pn9 pn9Var, Rect rect, int i) {
        this.a = pn9Var;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence g0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        vob[] vobVarArr = (vob[]) spanned.getSpans(0, spanned.length(), vob.class);
        if (vobVarArr == null || vobVarArr.length == 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Arrays.sort(vobVarArr, new kb2(spanned, (byte) 1));
        for (vob vobVar : vobVarArr) {
            int spanStart = spanned.getSpanStart(vobVar);
            int spanEnd = spanned.getSpanEnd(vobVar);
            if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                String str = vobVar.a;
                if (str == null) {
                    str = "";
                }
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
            }
        }
        return spannableStringBuilder;
    }

    public static void k(SpannableStringBuilder spannableStringBuilder, on9 on9Var, on9[] on9VarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (on9Var != null && (staticLayout2 = on9Var.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(g0(staticLayout2.getText()));
            return;
        }
        if (on9VarArr != null) {
            for (on9 on9Var2 : on9VarArr) {
                if (on9Var2 != null && (staticLayout = on9Var2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append('\n');
                    }
                    spannableStringBuilder.append(g0(staticLayout.getText()));
                }
            }
        }
    }

    public int A() {
        return 0;
    }

    public CharSequence C() {
        return null;
    }

    public CharSequence D(int i) {
        return null;
    }

    public final RectF E() {
        pn9 pn9Var = this.a;
        float textY = pn9Var.E.getTextY() + this.N;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(gl.M(4.0f) + (pn9Var.E.getTextX() - pn9Var.S), f, ((pn9Var.E.getTextX() + pn9Var.C) + pn9Var.T) - gl.M(4.0f), ((H() + f) - rect.top) - rect.bottom);
    }

    public final boolean F() {
        TLObject tLObject = this.H;
        if (tLObject instanceof TL_iv.PageListItem) {
            return ((TL_iv.PageListItem) tLObject).checked;
        }
        if (tLObject instanceof TL_iv.PageListOrderedItem) {
            return ((TL_iv.PageListOrderedItem) tLObject).checked;
        }
        CheckBoxBase checkBoxBase = this.r;
        return checkBoxBase != null && checkBoxBase.q;
    }

    public int G() {
        return 0;
    }

    public int H() {
        Rect rect = this.b;
        return gl.M(62.0f) + rect.top + rect.bottom;
    }

    public int I() {
        return J();
    }

    public int J() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public apb[] K() {
        return null;
    }

    public final boolean L(int i) {
        return this.r != null && i == 0 && F();
    }

    public final boolean N(int i) {
        return this.r == null || i != 0 || n();
    }

    public final boolean O(int i) {
        return (this.r == null || i != 0) && (this instanceof rm9);
    }

    public boolean P() {
        return false;
    }

    public final boolean Q() {
        int indexOf;
        pn9 pn9Var = this.a;
        if (pn9Var.h.isEmpty() || (indexOf = pn9Var.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < pn9Var.h.size(); i++) {
            im9 im9Var = (im9) pn9Var.h.get(i);
            if (indexOf >= im9Var.a && indexOf <= im9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean R() {
        rm9 rm9Var = this.M;
        if (rm9Var == null) {
            return true;
        }
        if (rm9Var.X.open) {
            return rm9Var.R();
        }
        return false;
    }

    public boolean T(int i, View view) {
        return false;
    }

    public void W(Canvas canvas, int i, float f) {
        V(canvas);
    }

    public boolean X(MotionEvent motionEvent) {
        return false;
    }

    public void Y(int i, int i2, int i3) {
        this.T = i;
        this.U = i2;
        this.V = i3;
        apb[] K = K();
        if (K != null) {
            for (apb apbVar : K) {
                if (apbVar instanceof on9) {
                    on9 on9Var = (on9) apbVar;
                    on9Var.c = i - on9Var.f;
                    on9Var.d = i2;
                    on9Var.e = i3;
                }
            }
        }
    }

    public final void Z(boolean z) {
        View view = this.W;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    @Override // ck7
    public Layout a() {
        return null;
    }

    public final void a0(TLObject tLObject, boolean z) {
        this.H = tLObject;
        if (this.r == null) {
            CheckBoxBase checkBoxBase = new CheckBoxBase(20, this.a.D, null);
            this.r = checkBoxBase;
            checkBoxBase.h(pqb.Yl, pqb.z5, pqb.k7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(gl.M(5.0f));
        }
        this.r.f(-1, z, false);
        f0();
    }

    public final void b(boolean z) {
        Z(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b0(String str) {
        String str2;
        pn9 pn9Var = this.a;
        pn9Var.x.setTextSize(gl.M(kha.S0));
        Layout a = a();
        CharSequence text = a == null ? null : a.getText();
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (mn9 mn9Var : (mn9[]) ((Spanned) text).getSpans(0, 1, mn9.class)) {
                if (TLObject.hasFlag(mn9Var.b, 16)) {
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                    str2 = spannableString;
                    break;
                }
            }
        }
        str2 = str;
        int i = this.n;
        if (i <= 0) {
            boolean H = pn9Var.H();
            Rect rect = this.b;
            i = Math.max(H ? rect.right : rect.left, gl.M(pn9Var.M + 4));
        }
        this.d = new StaticLayout(str2, pn9Var.x, i, pn9Var.H() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, false);
        this.f = gl.M(pn9Var.M + 4);
        this.h = 0;
        for (int i2 = 0; i2 < this.d.getLineCount(); i2++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i2));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i2));
        }
        f0();
    }

    public void c0() {
        this.P = this.N;
        this.Q = this.O;
        this.S = this.R;
    }

    public final void d0() {
        if (n()) {
            pn9 pn9Var = this.a;
            if (!ce7.s1(pn9Var.a).D4()) {
                new an8(43, pn9Var.D, pn9Var.E.getContext()).show();
                return;
            }
            boolean z = !F();
            TLObject tLObject = this.H;
            if (tLObject instanceof TL_iv.PageListItem) {
                ((TL_iv.PageListItem) tLObject).checked = z;
            } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                ((TL_iv.PageListOrderedItem) tLObject).checked = z;
            }
            View view = pn9Var.Q;
            if (view != null) {
                this.r.a = view;
            }
            this.r.f(-1, z, true);
            View view2 = pn9Var.Q;
            if (view2 != null) {
                view2.invalidate();
            }
            View view3 = pn9Var.Q;
            if (view3 != null) {
                view3.performHapticFeedback(3, 2);
            }
            pn9Var.F.M1(pn9Var.E, new q58((byte) 5, (Object) this, z));
        }
    }

    @Override // ck7
    public final View e() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0073 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e0(MotionEvent motionEvent) {
        boolean z;
        w41 w41Var;
        View view;
        View view2;
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (this.r != null) {
                int actionMasked = motionEvent.getActionMasked();
                boolean contains = this.I.contains(motionEvent.getX(), motionEvent.getY());
                pn9 pn9Var = this.a;
                if (actionMasked == 0) {
                    if (contains && n()) {
                        this.J = true;
                        w41 w41Var2 = this.K;
                        if (w41Var2 == null && (view2 = pn9Var.Q) != null) {
                            w41Var2 = new w41(view2);
                            this.K = w41Var2;
                        }
                        if (w41Var2 != null) {
                            w41Var2.c(true);
                        }
                        View view3 = pn9Var.Q;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        return true;
                    }
                } else if (this.J) {
                    if (actionMasked != 2) {
                        if (actionMasked != 1) {
                            if (actionMasked == 3) {
                            }
                        } else if (contains) {
                            z = true;
                            this.J = false;
                            w41Var = this.K;
                            if (w41Var != null) {
                                w41Var.c(false);
                            }
                            if (z) {
                                d0();
                            }
                            view = pn9Var.Q;
                            if (view != null) {
                                view.invalidate();
                            }
                        }
                        z = false;
                        this.J = false;
                        w41Var = this.K;
                        if (w41Var != null) {
                        }
                        if (z) {
                        }
                        view = pn9Var.Q;
                        if (view != null) {
                        }
                    } else if (!contains) {
                        this.J = false;
                        w41 w41Var3 = this.K;
                        if (w41Var3 != null) {
                            w41Var3.c(false);
                        }
                    }
                    return true;
                }
            }
            return X(motionEvent);
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }

    public final void f0() {
        StaticLayout staticLayout = this.d;
        Rect rect = this.b;
        pn9 pn9Var = this.a;
        if (staticLayout != null) {
            if (a() == null || a().getLineCount() <= 0 || this.d.getLineCount() <= 0) {
                this.e = (Math.min(gl.M(pn9Var.M + 14), (H() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            } else {
                this.e = (a().getLineBaseline(0) + G()) - this.d.getLineBaseline(0);
            }
        }
        if (this.r != null) {
            if (a() == null || a().getLineCount() <= 0) {
                this.s = (Math.min(gl.M(pn9Var.M + 14), (H() - rect.top) - rect.bottom) - gl.M(20.0f)) / 2.0f;
            } else {
                this.s = (a().getLineBaseline(0) + G()) - (gl.M(20.0f) * 0.7f);
            }
        }
    }

    public final void m(View view) {
        View view2 = this.W;
        if (view2 == view) {
            return;
        }
        if (view2 != null) {
            U();
            CheckBoxBase checkBoxBase = this.r;
            if (checkBoxBase != null) {
                checkBoxBase.l = false;
            }
            this.W = null;
        }
        this.W = view;
        CheckBoxBase checkBoxBase2 = this.r;
        if (checkBoxBase2 != null) {
            checkBoxBase2.a = view;
            checkBoxBase2.l = true;
        }
        S();
    }

    public final boolean n() {
        pn9 pn9Var;
        ec2 ec2Var;
        yb2 yb2Var;
        return (this.r == null || this.H == null || (ec2Var = (pn9Var = this.a).E) == null || (yb2Var = pn9Var.F) == null || !yb2Var.w0(ec2Var)) ? false : true;
    }

    public void o(ArrayList arrayList) {
        arrayList.add(this);
    }

    public void p(Canvas canvas) {
        q(canvas, TLObject.FLAG_31, 0.0f);
    }

    public final void q(Canvas canvas, int i, float f) {
        float O;
        float f2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        pn9 pn9Var = this.a;
        boolean H = pn9Var.H();
        TextPaint textPaint = pn9Var.x;
        float M = (((pn9Var.C + pn9Var.T) - gl.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(gl.M(kha.S0));
            textPaint.setColor(pqb.v0(pn9Var.D() ? pqb.Wc : pqb.Vc, pn9Var.D));
            canvas.save();
            if (!this.x && !this.y) {
                float O2 = gl.O(5.0f);
                if (H) {
                    O = (this.n + M) - gl.O(0.5f);
                    f2 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + gl.O(0.5f);
                    f2 = this.n;
                }
                canvas.drawCircle(O - f2, (this.e + this.d.getLineBaseline(0)) - (gl.M(kha.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                canvas.translate(((gl.M(0.0f) + M) - this.f) + (this.r != null ? gl.M(26.0f) : 0), this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((gl.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            int M2 = H ? (int) (M + gl.M(6.0f)) : -gl.M(26.0f);
            this.I.set(M2 - gl.M(6.0f), this.s - gl.M(6.0f), gl.M(6.0f) + gl.M(20.0f) + M2, this.s + gl.M(20.0f) + gl.M(6.0f));
            View view = pn9Var.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            w41 w41Var = this.K;
            float a = w41Var != null ? w41Var.a(0.1f) : 1.0f;
            canvas.save();
            canvas.scale(a, a, gl.M(10.0f) + M2, this.s + gl.M(10.0f));
            this.r.e(M2, (int) this.s, gl.M(20.0f), gl.M(20.0f));
            this.r.a(canvas);
            canvas.restore();
        }
        if (i == Integer.MIN_VALUE) {
            V(canvas);
        } else {
            W(canvas, i, f);
        }
        canvas.restore();
    }

    public boolean r(Canvas canvas, ColorFilter colorFilter) {
        on9 on9Var;
        cm cmVar;
        apb[] K = K();
        if (K == null) {
            return false;
        }
        boolean z = false;
        for (apb apbVar : K) {
            if ((apbVar instanceof on9) && (cmVar = (on9Var = (on9) apbVar).F) != null && !cmVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(on9Var.c, on9Var.d - this.N);
                gm.drawAnimatedEmojis(canvas, on9Var.b, on9Var.F, 0.0f, on9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void s(Canvas canvas) {
        ek7 ek7Var = this.L;
        if (ek7Var != null && ek7Var.h && ek7Var.d(this) >= 0) {
            if (!ek7Var.i(this)) {
                return;
            }
            if (ek7Var.g(this)) {
                q(canvas, ek7Var.g(this) ? ek7Var.e : -1, ek7Var.g(this) ? ek7Var.f : 0.0f);
                return;
            }
            float c = ek7Var.c(this);
            if (c <= 0.0f) {
                return;
            }
            if (c < 1.0f) {
                Rect rect = this.b;
                int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, rect.left + this.c + rect.right, H(), (int) (c * 255.0f));
                p(canvas);
                canvas.restoreToCount(saveLayerAlpha);
                return;
            }
        }
        p(canvas);
    }

    public boolean t(CharacterStyle characterStyle, int i, dm9 dm9Var) {
        apb[] K = K();
        if (K != null) {
            for (apb apbVar : K) {
                if (apbVar instanceof on9) {
                    if (((on9) apbVar).o(characterStyle, dm9Var)) {
                        Rect rect = this.b;
                        dm9Var.e = rect.left - r4.f;
                        dm9Var.f = i + rect.top;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean u() {
        return I() >= J();
    }

    public final void v(int i, Rect rect) {
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase == null || i != 0) {
            z(i - (checkBoxBase == null ? 0 : 1), rect);
        } else {
            int i2 = this.b.left;
            float f = this.N;
            rect.set(i2, (int) f, this.c + i2, (int) (f + H()));
        }
        pn9 pn9Var = this.a;
        int i3 = -pn9Var.S;
        int i4 = pn9Var.C + pn9Var.T;
        int min = Math.min(i4, Math.max(rect.left, i3));
        rect.left = min;
        rect.right = Math.max(min, Math.min(rect.right, i4));
    }

    public final CharSequence w(int i) {
        StaticLayout staticLayout;
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase == null || i != 0) {
            return D(i - (checkBoxBase == null ? 0 : 1));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence text = (!this.x || (staticLayout = this.d) == null) ? null : staticLayout.getText();
        CharSequence x = x();
        if (!TextUtils.isEmpty(text)) {
            spannableStringBuilder.append(text).append(' ');
        }
        if (!TextUtils.isEmpty(x)) {
            spannableStringBuilder.append(x).append(", ");
        }
        j(spannableStringBuilder);
        return spannableStringBuilder.length() > 0 ? spannableStringBuilder : sc6.M0(2131754899, null);
    }

    public CharSequence x() {
        int i = this.F;
        String M0 = i == 0 ? null : sc6.M0(i, null);
        int i2 = this.G;
        String M02 = i2 != 0 ? sc6.M0(i2, null) : null;
        return TextUtils.isEmpty(M0) ? M02 : TextUtils.isEmpty(M02) ? M0 : TextUtils.concat(M0, ", ", M02);
    }

    public float y() {
        return 1.0f;
    }

    public void z(int i, Rect rect) {
        int i2 = this.b.left;
        float f = this.N;
        rect.set(i2, (int) f, this.c + i2, (int) (f + H()));
    }

    public void S() {
    }

    public void U() {
    }

    public void V(Canvas canvas) {
    }

    public void j(SpannableStringBuilder spannableStringBuilder) {
    }
}
