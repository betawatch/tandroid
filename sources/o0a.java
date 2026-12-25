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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class o0a implements zv7 {
    public boolean H;
    public int I;
    public int J;
    public TLObject K;
    public boolean M;
    public t71 N;
    public bw7 O;
    public String P;
    public boolean Q;
    public u0a R;
    public float S;
    public int T;
    public float U;
    public int V;
    public int Y;
    public int Z;
    public final s1a a;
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

    public o0a(s1a s1aVar, Rect rect, int i) {
        this.a = s1aVar;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        k5c[] k5cVarArr = (k5c[]) spanned.getSpans(0, spanned.length(), k5c.class);
        if (k5cVarArr == null || k5cVarArr.length == 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Arrays.sort(k5cVarArr, new mo(spanned, (byte) 2));
        for (k5c k5cVar : k5cVarArr) {
            int spanStart = spanned.getSpanStart(k5cVar);
            int spanEnd = spanned.getSpanEnd(k5cVar);
            if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                String str = k5cVar.a;
                if (str == null) {
                    str = "";
                }
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
            }
        }
        return spannableStringBuilder;
    }

    public static void m(SpannableStringBuilder spannableStringBuilder, r1a r1aVar, r1a[] r1aVarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (r1aVar != null && (staticLayout2 = r1aVar.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
            return;
        }
        if (r1aVarArr != null) {
            for (r1a r1aVar2 : r1aVarArr) {
                if (r1aVar2 != null && (staticLayout = r1aVar2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        s1a s1aVar = this.a;
        float textY = s1aVar.E.getTextY() + this.S;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(cn.M(4.0f) + (s1aVar.E.getTextX() - s1aVar.S), f, ((s1aVar.E.getTextX() + s1aVar.C) + s1aVar.T) - cn.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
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

    public p5c[] M() {
        return null;
    }

    public final boolean N(int i) {
        return this.r != null && i == 0 && H();
    }

    public final boolean O(int i) {
        return this.r == null || i != 0 || p();
    }

    public final boolean P(int i) {
        return (this.r == null || i != 0) && (this instanceof u0a);
    }

    public boolean Q() {
        return false;
    }

    public final boolean R() {
        int indexOf;
        s1a s1aVar = this.a;
        if (s1aVar.h.isEmpty() || (indexOf = s1aVar.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < s1aVar.h.size(); i++) {
            l0a l0aVar = (l0a) s1aVar.h.get(i);
            if (indexOf >= l0aVar.a && indexOf <= l0aVar.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean T() {
        u0a u0aVar = this.R;
        if (u0aVar == null) {
            return true;
        }
        if (u0aVar.c0.open) {
            return u0aVar.T();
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

    @Override // zv7
    public Layout a() {
        return null;
    }

    public void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        p5c[] M = M();
        if (M != null) {
            for (p5c p5cVar : M) {
                if (p5cVar instanceof r1a) {
                    r1a r1aVar = (r1a) p5cVar;
                    r1aVar.c = i - r1aVar.f;
                    r1aVar.d = i2;
                    r1aVar.e = i3;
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
            checkBoxBase.h(d7c.Ql, d7c.t5, d7c.e7);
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
        s1a s1aVar = this.a;
        s1aVar.x.setTextSize(cn.M(xwa.S0));
        Layout a = a();
        CharSequence text = a == null ? null : a.getText();
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (p1a p1aVar : (p1a[]) ((Spanned) text).getSpans(0, 1, p1a.class)) {
                if (TLObject.hasFlag(p1aVar.b, 16)) {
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
            boolean H = s1aVar.H();
            Rect rect = this.b;
            i = Math.max(H ? rect.right : rect.left, cn.M(s1aVar.M + 4));
        }
        this.d = new StaticLayout(str2, s1aVar.x, i, s1aVar.H() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, false);
        this.f = cn.M(s1aVar.M + 4);
        this.h = 0;
        for (int i2 = 0; i2 < this.d.getLineCount(); i2++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i2));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i2));
        }
        h0();
    }

    @Override // zv7
    public final boolean e() {
        return this.Q;
    }

    public void e0() {
        this.U = this.S;
        this.V = this.T;
        this.X = this.W;
    }

    @Override // zv7
    public final View f() {
        return null;
    }

    public final void f0() {
        if (p()) {
            s1a s1aVar = this.a;
            if (!cq7.w1(s1aVar.a).J4()) {
                new a19(43, s1aVar.D, s1aVar.E.getContext()).show();
                return;
            }
            boolean z = !H();
            TLObject tLObject = this.K;
            if (tLObject instanceof TL_iv.PageListItem) {
                ((TL_iv.PageListItem) tLObject).checked = z;
            } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                ((TL_iv.PageListOrderedItem) tLObject).checked = z;
            }
            View view = s1aVar.Q;
            if (view != null) {
                this.r.a = view;
            }
            this.r.f(-1, z, true);
            View view2 = s1aVar.Q;
            if (view2 != null) {
                view2.invalidate();
            }
            View view3 = s1aVar.Q;
            if (view3 != null) {
                view3.performHapticFeedback(3, 2);
            }
            s1aVar.F.K1(s1aVar.E, new mj8((byte) 5, (Object) this, z));
        }
    }

    @Override // zv7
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
        t71 t71Var;
        View view;
        View view2;
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (this.r != null) {
                int actionMasked = motionEvent.getActionMasked();
                boolean contains = this.L.contains(motionEvent.getX(), motionEvent.getY());
                s1a s1aVar = this.a;
                if (actionMasked == 0) {
                    if (contains && p()) {
                        this.M = true;
                        t71 t71Var2 = this.N;
                        if (t71Var2 == null && (view2 = s1aVar.Q) != null) {
                            t71Var2 = new t71(view2);
                            this.N = t71Var2;
                        }
                        if (t71Var2 != null) {
                            t71Var2.c(true);
                        }
                        View view3 = s1aVar.Q;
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
                            t71Var = this.N;
                            if (t71Var != null) {
                                t71Var.c(false);
                            }
                            if (z) {
                                f0();
                            }
                            view = s1aVar.Q;
                            if (view != null) {
                                view.invalidate();
                            }
                        }
                        z = false;
                        this.M = false;
                        t71Var = this.N;
                        if (t71Var != null) {
                        }
                        if (z) {
                        }
                        view = s1aVar.Q;
                        if (view != null) {
                        }
                    } else if (!contains) {
                        this.M = false;
                        t71 t71Var3 = this.N;
                        if (t71Var3 != null) {
                            t71Var3.c(false);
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
        s1a s1aVar = this.a;
        if (staticLayout != null) {
            if (a() == null || a().getLineCount() <= 0 || this.d.getLineCount() <= 0) {
                this.e = (Math.min(cn.M(s1aVar.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            } else {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            }
        }
        if (this.r != null) {
            if (a() == null || a().getLineCount() <= 0) {
                this.s = (Math.min(cn.M(s1aVar.M + 14), (J() - rect.top) - rect.bottom) - cn.M(20.0f)) / 2.0f;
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
        s1a s1aVar;
        dg2 dg2Var;
        wf2 wf2Var;
        return (this.r == null || this.K == null || (dg2Var = (s1aVar = this.a).E) == null || (wf2Var = s1aVar.F) == null || !wf2Var.r0(dg2Var)) ? false : true;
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
        s1a s1aVar = this.a;
        boolean H = s1aVar.H();
        TextPaint textPaint = s1aVar.x;
        float M = (((s1aVar.C + s1aVar.T) - cn.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(cn.M(xwa.S0));
            textPaint.setColor(d7c.u0(s1aVar.D() ? d7c.Qc : d7c.Pc, s1aVar.D));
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
                canvas.drawCircle(O - f2, (this.e + this.d.getLineBaseline(0)) - (cn.M(xwa.S0) * 0.35f), O2 / 2.0f, textPaint);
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
            View view = s1aVar.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            t71 t71Var = this.N;
            float a = t71Var != null ? t71Var.a(0.1f) : 1.0f;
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
        r1a r1aVar;
        yn ynVar;
        p5c[] M = M();
        if (M == null) {
            return false;
        }
        boolean z = false;
        for (p5c p5cVar : M) {
            if ((p5cVar instanceof r1a) && (ynVar = (r1aVar = (r1a) p5cVar).I) != null && !ynVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(r1aVar.c, r1aVar.d - this.S);
                co.drawAnimatedEmojis(canvas, r1aVar.b, r1aVar.I, 0.0f, r1aVar.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        bw7 bw7Var = this.O;
        if (bw7Var != null && bw7Var.h && bw7Var.d(this) >= 0) {
            if (!bw7Var.i(this)) {
                return;
            }
            if (bw7Var.g(this)) {
                s(canvas, bw7Var.g(this) ? bw7Var.e : -1, bw7Var.g(this) ? bw7Var.f : 0.0f);
                return;
            }
            float c = bw7Var.c(this);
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

    public boolean v(CharacterStyle characterStyle, int i, g0a g0aVar) {
        p5c[] M = M();
        if (M != null) {
            for (p5c p5cVar : M) {
                if (p5cVar instanceof r1a) {
                    if (((r1a) p5cVar).o(characterStyle, g0aVar)) {
                        Rect rect = this.b;
                        g0aVar.e = rect.left - r4.f;
                        g0aVar.f = i + rect.top;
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
        s1a s1aVar = this.a;
        int i3 = -s1aVar.S;
        int i4 = s1aVar.C + s1aVar.T;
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
        return spannableStringBuilder.length() > 0 ? spannableStringBuilder : uo6.M0(2131754899, null);
    }

    public CharSequence z() {
        int i = this.I;
        String M0 = i == 0 ? null : uo6.M0(i, null);
        int i2 = this.J;
        String M02 = i2 != 0 ? uo6.M0(i2, null) : null;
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
