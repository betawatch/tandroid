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
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class bs9 implements fp7 {
    public boolean H;
    public int I;
    public int J;
    public TLObject K;
    public boolean M;
    public l61 N;
    public hp7 O;
    public String P;
    public boolean Q;
    public hs9 R;
    public float S;
    public int T;
    public float U;
    public int V;
    public int Y;
    public int Z;
    public final ft9 a;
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

    public bs9(ft9 ft9Var, Rect rect, int i) {
        this.a = ft9Var;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        hhe[] hheVarArr = (hhe[]) spanned.getSpans(0, spanned.length(), hhe.class);
        if (hheVarArr == null || hheVarArr.length == 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Arrays.sort(hheVarArr, new wn(spanned, (byte) 2));
        for (hhe hheVar : hheVarArr) {
            int spanStart = spanned.getSpanStart(hheVar);
            int spanEnd = spanned.getSpanEnd(hheVar);
            if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                String str = hheVar.a;
                if (str == null) {
                    str = "";
                }
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
            }
        }
        return spannableStringBuilder;
    }

    public static void m(SpannableStringBuilder spannableStringBuilder, et9 et9Var, et9[] et9VarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (et9Var != null && (staticLayout2 = et9Var.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
            return;
        }
        if (et9VarArr != null) {
            for (et9 et9Var2 : et9VarArr) {
                if (et9Var2 != null && (staticLayout = et9Var2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        ft9 ft9Var = this.a;
        float textY = ft9Var.E.getTextY() + this.S;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(nm.M(4.0f) + (ft9Var.E.getTextX() - ft9Var.S), f, ((ft9Var.E.getTextX() + ft9Var.C) + ft9Var.T) - nm.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
    }

    public final boolean G() {
        TLObject tLObject = this.K;
        if (tLObject instanceof hhc) {
            return ((hhc) tLObject).checked;
        }
        if (tLObject instanceof mhc) {
            return ((mhc) tLObject).checked;
        }
        CheckBoxBase checkBoxBase = this.r;
        return checkBoxBase != null && checkBoxBase.q;
    }

    public int I() {
        return 0;
    }

    public int J() {
        Rect rect = this.b;
        return nm.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public mhe[] M() {
        return null;
    }

    public final boolean N(int i) {
        return this.r != null && i == 0 && G();
    }

    public final boolean O(int i) {
        return this.r == null || i != 0 || p();
    }

    public final boolean P(int i) {
        return (this.r == null || i != 0) && (this instanceof hs9);
    }

    public boolean Q() {
        return false;
    }

    public final boolean R() {
        int indexOf;
        ft9 ft9Var = this.a;
        if (ft9Var.h.isEmpty() || (indexOf = ft9Var.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < ft9Var.h.size(); i++) {
            yr9 yr9Var = (yr9) ft9Var.h.get(i);
            if (indexOf >= yr9Var.a && indexOf <= yr9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean S() {
        hs9 hs9Var = this.R;
        if (hs9Var == null) {
            return true;
        }
        if (hs9Var.c0.open) {
            return hs9Var.S();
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

    @Override // fp7
    public Layout a() {
        return null;
    }

    public void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        mhe[] M = M();
        if (M != null) {
            for (mhe mheVar : M) {
                if (mheVar instanceof et9) {
                    et9 et9Var = (et9) mheVar;
                    et9Var.c = i - et9Var.f;
                    et9Var.d = i2;
                    et9Var.e = i3;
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
            checkBoxBase.h(aje.Ql, aje.t5, aje.e7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(nm.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(String str) {
        String str2;
        ft9 ft9Var = this.a;
        ft9Var.x.setTextSize(nm.M(fna.S0));
        Layout a = a();
        CharSequence text = a == null ? null : a.getText();
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (ct9 ct9Var : (ct9[]) ((Spanned) text).getSpans(0, 1, ct9.class)) {
                if (TLObject.hasFlag(ct9Var.b, 16)) {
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
            boolean H = ft9Var.H();
            Rect rect = this.b;
            i = Math.max(H ? rect.right : rect.left, nm.M(ft9Var.M + 4));
        }
        this.d = new StaticLayout(str2, ft9Var.x, i, ft9Var.H() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, false);
        this.f = nm.M(ft9Var.M + 4);
        this.h = 0;
        for (int i2 = 0; i2 < this.d.getLineCount(); i2++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i2));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i2));
        }
        h0();
    }

    @Override // fp7
    public final boolean e() {
        return this.Q;
    }

    public void e0() {
        this.U = this.S;
        this.V = this.T;
        this.X = this.W;
    }

    @Override // fp7
    public final View f() {
        return null;
    }

    public final void f0() {
        if (p()) {
            ft9 ft9Var = this.a;
            if (!gj7.w1(ft9Var.a).K4()) {
                new lt8(43, ft9Var.D, ft9Var.E.getContext()).show();
                return;
            }
            boolean z = !G();
            TLObject tLObject = this.K;
            if (tLObject instanceof hhc) {
                ((hhc) tLObject).checked = z;
            } else if (tLObject instanceof mhc) {
                ((mhc) tLObject).checked = z;
            }
            View view = ft9Var.Q;
            if (view != null) {
                this.r.a = view;
            }
            this.r.f(-1, z, true);
            View view2 = ft9Var.Q;
            if (view2 != null) {
                view2.invalidate();
            }
            View view3 = ft9Var.Q;
            if (view3 != null) {
                view3.performHapticFeedback(3, 2);
            }
            ft9Var.F.U1(ft9Var.E, new dc8((Object) this, z, (byte) 5));
        }
    }

    @Override // fp7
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
        l61 l61Var;
        View view;
        View view2;
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (this.r != null) {
                int actionMasked = motionEvent.getActionMasked();
                boolean contains = this.L.contains(motionEvent.getX(), motionEvent.getY());
                ft9 ft9Var = this.a;
                if (actionMasked == 0) {
                    if (contains && p()) {
                        this.M = true;
                        l61 l61Var2 = this.N;
                        if (l61Var2 == null && (view2 = ft9Var.Q) != null) {
                            l61Var2 = new l61(view2);
                            this.N = l61Var2;
                        }
                        if (l61Var2 != null) {
                            l61Var2.c(true);
                        }
                        View view3 = ft9Var.Q;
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
                            l61Var = this.N;
                            if (l61Var != null) {
                                l61Var.c(false);
                            }
                            if (z) {
                                f0();
                            }
                            view = ft9Var.Q;
                            if (view != null) {
                                view.invalidate();
                            }
                        }
                        z = false;
                        this.M = false;
                        l61Var = this.N;
                        if (l61Var != null) {
                        }
                        if (z) {
                        }
                        view = ft9Var.Q;
                        if (view != null) {
                        }
                    } else if (!contains) {
                        this.M = false;
                        l61 l61Var3 = this.N;
                        if (l61Var3 != null) {
                            l61Var3.c(false);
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
        ft9 ft9Var = this.a;
        if (staticLayout != null) {
            if (a() == null || a().getLineCount() <= 0 || this.d.getLineCount() <= 0) {
                this.e = (Math.min(nm.M(ft9Var.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            } else {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            }
        }
        if (this.r != null) {
            if (a() == null || a().getLineCount() <= 0) {
                this.s = (Math.min(nm.M(ft9Var.M + 14), (J() - rect.top) - rect.bottom) - nm.M(20.0f)) / 2.0f;
            } else {
                this.s = (a().getLineBaseline(0) + I()) - (nm.M(20.0f) * 0.7f);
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
        ft9 ft9Var;
        od2 od2Var;
        hd2 hd2Var;
        return (this.r == null || this.K == null || (od2Var = (ft9Var = this.a).E) == null || (hd2Var = ft9Var.F) == null || !hd2Var.x0(od2Var)) ? false : true;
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
        ft9 ft9Var = this.a;
        boolean H = ft9Var.H();
        TextPaint textPaint = ft9Var.x;
        float M = (((ft9Var.C + ft9Var.T) - nm.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(nm.M(fna.S0));
            textPaint.setColor(aje.u0(ft9Var.D() ? aje.Qc : aje.Pc, ft9Var.D));
            canvas.save();
            if (!this.x && !this.y) {
                float O2 = nm.O(5.0f);
                if (H) {
                    O = (this.n + M) - nm.O(0.5f);
                    f2 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + nm.O(0.5f);
                    f2 = this.n;
                }
                canvas.drawCircle(O - f2, (this.e + this.d.getLineBaseline(0)) - (nm.M(fna.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                canvas.translate(((nm.M(0.0f) + M) - this.f) + (this.r != null ? nm.M(26.0f) : 0), this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((nm.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            int M2 = H ? (int) (M + nm.M(6.0f)) : -nm.M(26.0f);
            this.L.set(M2 - nm.M(6.0f), this.s - nm.M(6.0f), nm.M(6.0f) + nm.M(20.0f) + M2, this.s + nm.M(20.0f) + nm.M(6.0f));
            View view = ft9Var.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            l61 l61Var = this.N;
            float a = l61Var != null ? l61Var.a(0.1f) : 1.0f;
            canvas.save();
            canvas.scale(a, a, nm.M(10.0f) + M2, this.s + nm.M(10.0f));
            this.r.e(M2, (int) this.s, nm.M(20.0f), nm.M(20.0f));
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
        et9 et9Var;
        jn jnVar;
        mhe[] M = M();
        if (M == null) {
            return false;
        }
        boolean z = false;
        for (mhe mheVar : M) {
            if ((mheVar instanceof et9) && (jnVar = (et9Var = (et9) mheVar).I) != null && !jnVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(et9Var.c, et9Var.d - this.S);
                nn.drawAnimatedEmojis(canvas, et9Var.b, et9Var.I, 0.0f, et9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        hp7 hp7Var = this.O;
        if (hp7Var != null && hp7Var.h && hp7Var.d(this) >= 0) {
            if (!hp7Var.i(this)) {
                return;
            }
            if (hp7Var.g(this)) {
                s(canvas, hp7Var.g(this) ? hp7Var.e : -1, hp7Var.g(this) ? hp7Var.f : 0.0f);
                return;
            }
            float c = hp7Var.c(this);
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

    public boolean v(CharacterStyle characterStyle, int i, tr9 tr9Var) {
        mhe[] M = M();
        if (M != null) {
            for (mhe mheVar : M) {
                if (mheVar instanceof et9) {
                    if (((et9) mheVar).o(characterStyle, tr9Var)) {
                        Rect rect = this.b;
                        tr9Var.e = rect.left - r4.f;
                        tr9Var.f = i + rect.top;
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
        ft9 ft9Var = this.a;
        int i3 = -ft9Var.S;
        int i4 = ft9Var.C + ft9Var.T;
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
        return spannableStringBuilder.length() > 0 ? spannableStringBuilder : ki6.M0(2131754899, null);
    }

    public CharSequence z() {
        int i = this.I;
        String M0 = i == 0 ? null : ki6.M0(i, null);
        int i2 = this.J;
        String M02 = i2 != 0 ? ki6.M0(i2, null) : null;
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
