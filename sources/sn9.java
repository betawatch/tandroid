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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class sn9 implements el7 {
    public boolean E;
    public int F;
    public int G;
    public TLObject H;
    public boolean J;
    public w41 K;
    public gl7 L;
    public String M;
    public boolean N;
    public yn9 O;
    public float P;
    public int Q;
    public float R;
    public int S;
    public int V;
    public int W;
    public int X;
    public View Y;
    public final wo9 a;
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
    public boolean T = true;
    public boolean U = true;

    public sn9(wo9 wo9Var, Rect rect, int i) {
        this.a = wo9Var;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        dqb[] dqbVarArr = (dqb[]) spanned.getSpans(0, spanned.length(), dqb.class);
        if (dqbVarArr == null || dqbVarArr.length == 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Arrays.sort(dqbVarArr, new lb2(spanned, (byte) 1));
        for (dqb dqbVar : dqbVarArr) {
            int spanStart = spanned.getSpanStart(dqbVar);
            int spanEnd = spanned.getSpanEnd(dqbVar);
            if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                String str = dqbVar.a;
                if (str == null) {
                    str = "";
                }
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
            }
        }
        return spannableStringBuilder;
    }

    public static void n(SpannableStringBuilder spannableStringBuilder, vo9 vo9Var, vo9[] vo9VarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (vo9Var != null && (staticLayout2 = vo9Var.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
            return;
        }
        if (vo9VarArr != null) {
            for (vo9 vo9Var2 : vo9VarArr) {
                if (vo9Var2 != null && (staticLayout = vo9Var2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append('\n');
                    }
                    spannableStringBuilder.append(i0(staticLayout.getText()));
                }
            }
        }
    }

    public float B() {
        return 1.0f;
    }

    public void C(int i, Rect rect) {
        int i2 = this.b.left;
        float f = this.P;
        rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
    }

    public int D() {
        return 0;
    }

    public CharSequence E() {
        return null;
    }

    public CharSequence F(int i) {
        return null;
    }

    public final RectF G() {
        wo9 wo9Var = this.a;
        float textY = wo9Var.E.getTextY() + this.P;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(hl.M(4.0f) + (wo9Var.E.getTextX() - wo9Var.S), f, ((wo9Var.E.getTextX() + wo9Var.C) + wo9Var.T) - hl.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
    }

    public final boolean H() {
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

    public int I() {
        return 0;
    }

    public int J() {
        Rect rect = this.b;
        return hl.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public iqb[] N() {
        return null;
    }

    public final boolean O(int i) {
        return this.r != null && i == 0 && H();
    }

    public final boolean P(int i) {
        return this.r == null || i != 0 || p();
    }

    public final boolean Q(int i) {
        return (this.r == null || i != 0) && (this instanceof yn9);
    }

    public boolean R() {
        return false;
    }

    public final boolean S() {
        int indexOf;
        wo9 wo9Var = this.a;
        if (wo9Var.h.isEmpty() || (indexOf = wo9Var.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < wo9Var.h.size(); i++) {
            pn9 pn9Var = (pn9) wo9Var.h.get(i);
            if (indexOf >= pn9Var.a && indexOf <= pn9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean T() {
        yn9 yn9Var = this.O;
        if (yn9Var == null) {
            return true;
        }
        if (yn9Var.Z.open) {
            return yn9Var.T();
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

    @Override // el7
    public Layout a() {
        return null;
    }

    public void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        iqb[] N = N();
        if (N != null) {
            for (iqb iqbVar : N) {
                if (iqbVar instanceof vo9) {
                    vo9 vo9Var = (vo9) iqbVar;
                    vo9Var.c = i - vo9Var.f;
                    vo9Var.d = i2;
                    vo9Var.e = i3;
                }
            }
        }
    }

    public final void b(boolean z) {
        b0(z);
    }

    public final void b0(boolean z) {
        View view = this.Y;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    public final void c0(TLObject tLObject, boolean z) {
        this.H = tLObject;
        if (this.r == null) {
            CheckBoxBase checkBoxBase = new CheckBoxBase(20, this.a.D, null);
            this.r = checkBoxBase;
            checkBoxBase.h(xrb.Yl, xrb.z5, xrb.k7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(hl.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(String str) {
        String str2;
        wo9 wo9Var = this.a;
        wo9Var.x.setTextSize(hl.M(qia.S0));
        Layout a = a();
        CharSequence text = a == null ? null : a.getText();
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (to9 to9Var : (to9[]) ((Spanned) text).getSpans(0, 1, to9.class)) {
                if (TLObject.hasFlag(to9Var.b, 16)) {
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
            boolean H = wo9Var.H();
            Rect rect = this.b;
            i = Math.max(H ? rect.right : rect.left, hl.M(wo9Var.M + 4));
        }
        this.d = new StaticLayout(str2, wo9Var.x, i, wo9Var.H() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, false);
        this.f = hl.M(wo9Var.M + 4);
        this.h = 0;
        for (int i2 = 0; i2 < this.d.getLineCount(); i2++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i2));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i2));
        }
        h0();
    }

    @Override // el7
    public final boolean e() {
        return this.N;
    }

    public void e0() {
        this.R = this.P;
        this.S = this.Q;
        this.U = this.T;
    }

    @Override // el7
    public final View f() {
        return null;
    }

    public final void f0() {
        if (p()) {
            wo9 wo9Var = this.a;
            if (!ef7.s1(wo9Var.a).D4()) {
                new io8(43, wo9Var.D, wo9Var.E.getContext()).show();
                return;
            }
            boolean z = !H();
            TLObject tLObject = this.H;
            if (tLObject instanceof TL_iv.PageListItem) {
                ((TL_iv.PageListItem) tLObject).checked = z;
            } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                ((TL_iv.PageListOrderedItem) tLObject).checked = z;
            }
            View view = wo9Var.Q;
            if (view != null) {
                this.r.a = view;
            }
            this.r.f(-1, z, true);
            View view2 = wo9Var.Q;
            if (view2 != null) {
                view2.invalidate();
            }
            View view3 = wo9Var.Q;
            if (view3 != null) {
                view3.performHapticFeedback(3, 2);
            }
            wo9Var.F.M1(wo9Var.E, new x68((byte) 5, (Object) this, z));
        }
    }

    @Override // el7
    public final String g() {
        return this.M;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0073 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g0(MotionEvent motionEvent) {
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
                wo9 wo9Var = this.a;
                if (actionMasked == 0) {
                    if (contains && p()) {
                        this.J = true;
                        w41 w41Var2 = this.K;
                        if (w41Var2 == null && (view2 = wo9Var.Q) != null) {
                            w41Var2 = new w41(view2);
                            this.K = w41Var2;
                        }
                        if (w41Var2 != null) {
                            w41Var2.c(true);
                        }
                        View view3 = wo9Var.Q;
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
                                f0();
                            }
                            view = wo9Var.Q;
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
                        view = wo9Var.Q;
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
            return Z(motionEvent);
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }

    public final void h0() {
        StaticLayout staticLayout = this.d;
        Rect rect = this.b;
        wo9 wo9Var = this.a;
        if (staticLayout != null) {
            if (a() == null || a().getLineCount() <= 0 || this.d.getLineCount() <= 0) {
                this.e = (Math.min(hl.M(wo9Var.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            } else {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            }
        }
        if (this.r != null) {
            if (a() == null || a().getLineCount() <= 0) {
                this.s = (Math.min(hl.M(wo9Var.M + 14), (J() - rect.top) - rect.bottom) - hl.M(20.0f)) / 2.0f;
            } else {
                this.s = (a().getLineBaseline(0) + I()) - (hl.M(20.0f) * 0.7f);
            }
        }
    }

    public final void o(View view) {
        View view2 = this.Y;
        if (view2 == view) {
            return;
        }
        if (view2 != null) {
            W();
            CheckBoxBase checkBoxBase = this.r;
            if (checkBoxBase != null) {
                checkBoxBase.l = false;
            }
            this.Y = null;
        }
        this.Y = view;
        CheckBoxBase checkBoxBase2 = this.r;
        if (checkBoxBase2 != null) {
            checkBoxBase2.a = view;
            checkBoxBase2.l = true;
        }
        U();
    }

    public final boolean p() {
        wo9 wo9Var;
        fc2 fc2Var;
        zb2 zb2Var;
        return (this.r == null || this.H == null || (fc2Var = (wo9Var = this.a).E) == null || (zb2Var = wo9Var.F) == null || !zb2Var.w0(fc2Var)) ? false : true;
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
        wo9 wo9Var = this.a;
        boolean H = wo9Var.H();
        TextPaint textPaint = wo9Var.x;
        float M = (((wo9Var.C + wo9Var.T) - hl.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(hl.M(qia.S0));
            textPaint.setColor(xrb.v0(wo9Var.D() ? xrb.Wc : xrb.Vc, wo9Var.D));
            canvas.save();
            if (!this.x && !this.y) {
                float O2 = hl.O(5.0f);
                if (H) {
                    O = (this.n + M) - hl.O(0.5f);
                    f2 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + hl.O(0.5f);
                    f2 = this.n;
                }
                canvas.drawCircle(O - f2, (this.e + this.d.getLineBaseline(0)) - (hl.M(qia.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                canvas.translate(((hl.M(0.0f) + M) - this.f) + (this.r != null ? hl.M(26.0f) : 0), this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((hl.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            int M2 = H ? (int) (M + hl.M(6.0f)) : -hl.M(26.0f);
            this.I.set(M2 - hl.M(6.0f), this.s - hl.M(6.0f), hl.M(6.0f) + hl.M(20.0f) + M2, this.s + hl.M(20.0f) + hl.M(6.0f));
            View view = wo9Var.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            w41 w41Var = this.K;
            float a = w41Var != null ? w41Var.a(0.1f) : 1.0f;
            canvas.save();
            canvas.scale(a, a, hl.M(10.0f) + M2, this.s + hl.M(10.0f));
            this.r.e(M2, (int) this.s, hl.M(20.0f), hl.M(20.0f));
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
        vo9 vo9Var;
        dm dmVar;
        iqb[] N = N();
        if (N == null) {
            return false;
        }
        boolean z = false;
        for (iqb iqbVar : N) {
            if ((iqbVar instanceof vo9) && (dmVar = (vo9Var = (vo9) iqbVar).F) != null && !dmVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(vo9Var.c, vo9Var.d - this.P);
                hm.drawAnimatedEmojis(canvas, vo9Var.b, vo9Var.F, 0.0f, vo9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        gl7 gl7Var = this.L;
        if (gl7Var != null && gl7Var.h && gl7Var.d(this) >= 0) {
            if (!gl7Var.i(this)) {
                return;
            }
            if (gl7Var.g(this)) {
                s(canvas, gl7Var.g(this) ? gl7Var.e : -1, gl7Var.g(this) ? gl7Var.f : 0.0f);
                return;
            }
            float c = gl7Var.c(this);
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

    public boolean v(CharacterStyle characterStyle, int i, kn9 kn9Var) {
        iqb[] N = N();
        if (N != null) {
            for (iqb iqbVar : N) {
                if (iqbVar instanceof vo9) {
                    if (((vo9) iqbVar).o(characterStyle, kn9Var)) {
                        Rect rect = this.b;
                        kn9Var.e = rect.left - r4.f;
                        kn9Var.f = i + rect.top;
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
            C(i - (checkBoxBase == null ? 0 : 1), rect);
        } else {
            int i2 = this.b.left;
            float f = this.P;
            rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
        }
        wo9 wo9Var = this.a;
        int i3 = -wo9Var.S;
        int i4 = wo9Var.C + wo9Var.T;
        int min = Math.min(i4, Math.max(rect.left, i3));
        rect.left = min;
        rect.right = Math.max(min, Math.min(rect.right, i4));
    }

    public final CharSequence y(int i) {
        StaticLayout staticLayout;
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase == null || i != 0) {
            return F(i - (checkBoxBase == null ? 0 : 1));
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
        m(spannableStringBuilder);
        return spannableStringBuilder.length() > 0 ? spannableStringBuilder : xd6.M0(2131754899, null);
    }

    public CharSequence z() {
        int i = this.F;
        String M0 = i == 0 ? null : xd6.M0(i, null);
        int i2 = this.G;
        String M02 = i2 != 0 ? xd6.M0(i2, null) : null;
        return TextUtils.isEmpty(M0) ? M02 : TextUtils.isEmpty(M02) ? M0 : TextUtils.concat(M0, ", ", M02);
    }

    public void U() {
    }

    public void W() {
    }

    public void X(Canvas canvas) {
    }

    public void m(SpannableStringBuilder spannableStringBuilder) {
    }
}
