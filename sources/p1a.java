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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class p1a implements nw7 {
    public boolean H;
    public int I;
    public int J;
    public TLObject K;
    public boolean M;
    public v71 N;
    public pw7 O;
    public String P;
    public boolean Q;
    public v1a R;
    public float S;
    public int T;
    public float U;
    public int V;
    public int Y;
    public int Z;
    public final t2a a;
    public int a0;
    public final Rect b;
    public View b0;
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
    public final RectF L = new RectF();
    public boolean W = true;
    public boolean X = true;

    public p1a(t2a t2aVar, Rect rect, int i) {
        this.a = t2aVar;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        r6c[] r6cVarArr = (r6c[]) spanned.getSpans(0, spanned.length(), r6c.class);
        if (r6cVarArr == null || r6cVarArr.length == 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Arrays.sort(r6cVarArr, new mo(spanned, (byte) 2));
        for (r6c r6cVar : r6cVarArr) {
            int spanStart = spanned.getSpanStart(r6cVar);
            int spanEnd = spanned.getSpanEnd(r6cVar);
            if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                String str = r6cVar.a;
                if (str == null) {
                    str = "";
                }
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
            }
        }
        return spannableStringBuilder;
    }

    public static void m(SpannableStringBuilder spannableStringBuilder, s2a s2aVar, s2a[] s2aVarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (s2aVar != null && (staticLayout2 = s2aVar.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
            return;
        }
        if (s2aVarArr != null) {
            for (s2a s2aVar2 : s2aVarArr) {
                if (s2aVar2 != null && (staticLayout = s2aVar2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append('\n');
                    }
                    spannableStringBuilder.append(i0(staticLayout.getText()));
                }
            }
        }
    }

    public float A() {
        return 1.0f;
    }

    public void B(int i, Rect rect) {
        int i2 = this.b.left;
        float f = this.S;
        rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
    }

    public int C() {
        return 0;
    }

    public CharSequence D() {
        return null;
    }

    public CharSequence E(int i) {
        return null;
    }

    public final RectF F() {
        t2a t2aVar = this.a;
        float textY = t2aVar.E.getTextY() + this.S;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(cn.M(4.0f) + (t2aVar.E.getTextX() - t2aVar.S), f, ((t2aVar.E.getTextX() + t2aVar.C) + t2aVar.T) - cn.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
    }

    public final boolean H() {
        TLObject tLObject = this.K;
        if (tLObject instanceof TL_iv.PageListItem) {
            return ((TL_iv.PageListItem) tLObject).checked;
        }
        if (tLObject instanceof TL_iv.PageListOrderedItem) {
            return ((TL_iv.PageListOrderedItem) tLObject).checked;
        }
        CheckBoxBase checkBoxBase = this.r;
        return checkBoxBase != null && checkBoxBase.q;
    }

    public int I() {
        return 0;
    }

    public int J() {
        Rect rect = this.b;
        return cn.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public w6c[] M() {
        return null;
    }

    public final boolean N(int i) {
        return this.r != null && i == 0 && H();
    }

    public final boolean O(int i) {
        return this.r == null || i != 0 || p();
    }

    public final boolean P(int i) {
        return (this.r == null || i != 0) && (this instanceof v1a);
    }

    public boolean Q() {
        return false;
    }

    public final boolean R() {
        int indexOf;
        t2a t2aVar = this.a;
        if (t2aVar.h.isEmpty() || (indexOf = t2aVar.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < t2aVar.h.size(); i++) {
            m1a m1aVar = (m1a) t2aVar.h.get(i);
            if (indexOf >= m1aVar.a && indexOf <= m1aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean T() {
        v1a v1aVar = this.R;
        if (v1aVar == null) {
            return true;
        }
        if (v1aVar.c0.open) {
            return v1aVar.T();
        }
        return false;
    }

    public boolean V(int i, View view) {
        return false;
    }

    public void Y(Canvas canvas, int i, float f) {
        X(canvas);
    }

    public boolean Z(MotionEvent motionEvent) {
        return false;
    }

    @Override // nw7
    public Layout a() {
        return null;
    }

    public void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        w6c[] M = M();
        if (M != null) {
            for (w6c w6cVar : M) {
                if (w6cVar instanceof s2a) {
                    s2a s2aVar = (s2a) w6cVar;
                    s2aVar.c = i - s2aVar.f;
                    s2aVar.d = i2;
                    s2aVar.e = i3;
                }
            }
        }
    }

    public final void b(boolean z) {
        b0(z);
    }

    public final void b0(boolean z) {
        View view = this.b0;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    public final void c0(TLObject tLObject, boolean z) {
        this.K = tLObject;
        if (this.r == null) {
            CheckBoxBase checkBoxBase = new CheckBoxBase(20, this.a.D, null);
            this.r = checkBoxBase;
            checkBoxBase.h(l8c.Ql, l8c.t5, l8c.e7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(cn.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(String str) {
        String str2;
        t2a t2aVar = this.a;
        t2aVar.x.setTextSize(cn.M(yxa.S0));
        Layout a = a();
        CharSequence text = a == null ? null : a.getText();
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (q2a q2aVar : (q2a[]) ((Spanned) text).getSpans(0, 1, q2a.class)) {
                if (TLObject.hasFlag(q2aVar.b, 16)) {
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
            boolean H = t2aVar.H();
            Rect rect = this.b;
            i = Math.max(H ? rect.right : rect.left, cn.M(t2aVar.M + 4));
        }
        this.d = new StaticLayout(str2, t2aVar.x, i, t2aVar.H() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, false);
        this.f = cn.M(t2aVar.M + 4);
        this.h = 0;
        for (int i2 = 0; i2 < this.d.getLineCount(); i2++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i2));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i2));
        }
        h0();
    }

    @Override // nw7
    public final boolean e() {
        return this.Q;
    }

    public void e0() {
        this.U = this.S;
        this.V = this.T;
        this.X = this.W;
    }

    @Override // nw7
    public final View f() {
        return null;
    }

    public final void f0() {
        if (p()) {
            t2a t2aVar = this.a;
            if (!pq7.v1(t2aVar.a).I4()) {
                new z19(43, t2aVar.D, t2aVar.E.getContext()).show();
                return;
            }
            boolean z = !H();
            TLObject tLObject = this.K;
            if (tLObject instanceof TL_iv.PageListItem) {
                ((TL_iv.PageListItem) tLObject).checked = z;
            } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                ((TL_iv.PageListOrderedItem) tLObject).checked = z;
            }
            View view = t2aVar.Q;
            if (view != null) {
                this.r.a = view;
            }
            this.r.f(-1, z, true);
            View view2 = t2aVar.Q;
            if (view2 != null) {
                view2.invalidate();
            }
            View view3 = t2aVar.Q;
            if (view3 != null) {
                view3.performHapticFeedback(3, 2);
            }
            t2aVar.F.U(t2aVar.E, new ad8((byte) 6, (Object) this, z));
        }
    }

    @Override // nw7
    public final String g() {
        return this.P;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0073 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g0(MotionEvent motionEvent) {
        boolean z;
        v71 v71Var;
        View view;
        View view2;
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (this.r != null) {
                int actionMasked = motionEvent.getActionMasked();
                boolean contains = this.L.contains(motionEvent.getX(), motionEvent.getY());
                t2a t2aVar = this.a;
                if (actionMasked == 0) {
                    if (contains && p()) {
                        this.M = true;
                        v71 v71Var2 = this.N;
                        if (v71Var2 == null && (view2 = t2aVar.Q) != null) {
                            v71Var2 = new v71(view2);
                            this.N = v71Var2;
                        }
                        if (v71Var2 != null) {
                            v71Var2.c(true);
                        }
                        View view3 = t2aVar.Q;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        return true;
                    }
                } else if (this.M) {
                    if (actionMasked != 2) {
                        if (actionMasked != 1) {
                            if (actionMasked == 3) {
                            }
                        } else if (contains) {
                            z = true;
                            this.M = false;
                            v71Var = this.N;
                            if (v71Var != null) {
                                v71Var.c(false);
                            }
                            if (z) {
                                f0();
                            }
                            view = t2aVar.Q;
                            if (view != null) {
                                view.invalidate();
                            }
                        }
                        z = false;
                        this.M = false;
                        v71Var = this.N;
                        if (v71Var != null) {
                        }
                        if (z) {
                        }
                        view = t2aVar.Q;
                        if (view != null) {
                        }
                    } else if (!contains) {
                        this.M = false;
                        v71 v71Var3 = this.N;
                        if (v71Var3 != null) {
                            v71Var3.c(false);
                        }
                    }
                    return true;
                }
            }
            return Z(motionEvent);
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }

    public final void h0() {
        StaticLayout staticLayout = this.d;
        Rect rect = this.b;
        t2a t2aVar = this.a;
        if (staticLayout != null) {
            if (a() == null || a().getLineCount() <= 0 || this.d.getLineCount() <= 0) {
                this.e = (Math.min(cn.M(t2aVar.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            } else {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            }
        }
        if (this.r != null) {
            if (a() == null || a().getLineCount() <= 0) {
                this.s = (Math.min(cn.M(t2aVar.M + 14), (J() - rect.top) - rect.bottom) - cn.M(20.0f)) / 2.0f;
            } else {
                this.s = (a().getLineBaseline(0) + I()) - (cn.M(20.0f) * 0.7f);
            }
        }
    }

    public final void o(View view) {
        View view2 = this.b0;
        if (view2 == view) {
            return;
        }
        if (view2 != null) {
            W();
            CheckBoxBase checkBoxBase = this.r;
            if (checkBoxBase != null) {
                checkBoxBase.l = false;
            }
            this.b0 = null;
        }
        this.b0 = view;
        CheckBoxBase checkBoxBase2 = this.r;
        if (checkBoxBase2 != null) {
            checkBoxBase2.a = view;
            checkBoxBase2.l = true;
        }
        U();
    }

    public final boolean p() {
        t2a t2aVar;
        eg2 eg2Var;
        xf2 xf2Var;
        return (this.r == null || this.K == null || (eg2Var = (t2aVar = this.a).E) == null || (xf2Var = t2aVar.F) == null || !xf2Var.s0(eg2Var)) ? false : true;
    }

    public void q(ArrayList arrayList) {
        arrayList.add(this);
    }

    public void r(Canvas canvas) {
        s(canvas, TLObject.FLAG_31, 0.0f);
    }

    public final void s(Canvas canvas, int i, float f) {
        float O;
        float f2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        t2a t2aVar = this.a;
        boolean H = t2aVar.H();
        TextPaint textPaint = t2aVar.x;
        float M = (((t2aVar.C + t2aVar.T) - cn.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(cn.M(yxa.S0));
            textPaint.setColor(l8c.u0(t2aVar.D() ? l8c.Qc : l8c.Pc, t2aVar.D));
            canvas.save();
            if (!this.x && !this.y) {
                float O2 = cn.O(5.0f);
                if (H) {
                    O = (this.n + M) - cn.O(0.5f);
                    f2 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + cn.O(0.5f);
                    f2 = this.n;
                }
                canvas.drawCircle(O - f2, (this.e + this.d.getLineBaseline(0)) - (cn.M(yxa.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                canvas.translate(((cn.M(0.0f) + M) - this.f) + (this.r != null ? cn.M(26.0f) : 0), this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((cn.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            int M2 = H ? (int) (M + cn.M(6.0f)) : -cn.M(26.0f);
            this.L.set(M2 - cn.M(6.0f), this.s - cn.M(6.0f), cn.M(6.0f) + cn.M(20.0f) + M2, this.s + cn.M(20.0f) + cn.M(6.0f));
            View view = t2aVar.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            v71 v71Var = this.N;
            float a = v71Var != null ? v71Var.a(0.1f) : 1.0f;
            canvas.save();
            canvas.scale(a, a, cn.M(10.0f) + M2, this.s + cn.M(10.0f));
            this.r.e(M2, (int) this.s, cn.M(20.0f), cn.M(20.0f));
            this.r.a(canvas);
            canvas.restore();
        }
        if (i == Integer.MIN_VALUE) {
            X(canvas);
        } else {
            Y(canvas, i, f);
        }
        canvas.restore();
    }

    public boolean t(Canvas canvas, ColorFilter colorFilter) {
        s2a s2aVar;
        yn ynVar;
        w6c[] M = M();
        if (M == null) {
            return false;
        }
        boolean z = false;
        for (w6c w6cVar : M) {
            if ((w6cVar instanceof s2a) && (ynVar = (s2aVar = (s2a) w6cVar).I) != null && !ynVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(s2aVar.c, s2aVar.d - this.S);
                co.drawAnimatedEmojis(canvas, s2aVar.b, s2aVar.I, 0.0f, s2aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        pw7 pw7Var = this.O;
        if (pw7Var != null && pw7Var.h && pw7Var.d(this) >= 0) {
            if (!pw7Var.i(this)) {
                return;
            }
            if (pw7Var.g(this)) {
                s(canvas, pw7Var.g(this) ? pw7Var.e : -1, pw7Var.g(this) ? pw7Var.f : 0.0f);
                return;
            }
            float c = pw7Var.c(this);
            if (c <= 0.0f) {
                return;
            }
            if (c < 1.0f) {
                Rect rect = this.b;
                int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, rect.left + this.c + rect.right, J(), (int) (c * 255.0f));
                r(canvas);
                canvas.restoreToCount(saveLayerAlpha);
                return;
            }
        }
        r(canvas);
    }

    public boolean v(CharacterStyle characterStyle, int i, h1a h1aVar) {
        w6c[] M = M();
        if (M != null) {
            for (w6c w6cVar : M) {
                if (w6cVar instanceof s2a) {
                    if (((s2a) w6cVar).o(characterStyle, h1aVar)) {
                        Rect rect = this.b;
                        h1aVar.e = rect.left - r4.f;
                        h1aVar.f = i + rect.top;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean w() {
        return K() >= L();
    }

    public final void x(int i, Rect rect) {
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase == null || i != 0) {
            B(i - (checkBoxBase == null ? 0 : 1), rect);
        } else {
            int i2 = this.b.left;
            float f = this.S;
            rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
        }
        t2a t2aVar = this.a;
        int i3 = -t2aVar.S;
        int i4 = t2aVar.C + t2aVar.T;
        int min = Math.min(i4, Math.max(rect.left, i3));
        rect.left = min;
        rect.right = Math.max(min, Math.min(rect.right, i4));
    }

    public final CharSequence y(int i) {
        StaticLayout staticLayout;
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase == null || i != 0) {
            return E(i - (checkBoxBase == null ? 0 : 1));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence text = (!this.x || (staticLayout = this.d) == null) ? null : staticLayout.getText();
        CharSequence z = z();
        if (!TextUtils.isEmpty(text)) {
            spannableStringBuilder.append(text).append(' ');
        }
        if (!TextUtils.isEmpty(z)) {
            spannableStringBuilder.append(z).append(", ");
        }
        l(spannableStringBuilder);
        return spannableStringBuilder.length() > 0 ? spannableStringBuilder : xo6.M0(2131754899, null);
    }

    public CharSequence z() {
        int i = this.I;
        String M0 = i == 0 ? null : xo6.M0(i, null);
        int i2 = this.J;
        String M02 = i2 != 0 ? xo6.M0(i2, null) : null;
        return TextUtils.isEmpty(M0) ? M02 : TextUtils.isEmpty(M02) ? M0 : TextUtils.concat(M0, ", ", M02);
    }

    public void U() {
    }

    public void W() {
    }

    public void X(Canvas canvas) {
    }

    public void l(SpannableStringBuilder spannableStringBuilder) {
    }
}
