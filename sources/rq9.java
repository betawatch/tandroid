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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class rq9 implements fn7 {
    public boolean E;
    public int F;
    public int G;
    public TLObject H;
    public boolean J;
    public u51 K;
    public hn7 L;
    public String M;
    public boolean N;
    public xq9 O;
    public float P;
    public int Q;
    public float R;
    public int S;
    public int V;
    public int W;
    public int X;
    public View Y;
    public final vr9 a;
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

    public rq9(vr9 vr9Var, Rect rect, int i) {
        this.a = vr9Var;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        rtb[] rtbVarArr = (rtb[]) spanned.getSpans(0, spanned.length(), rtb.class);
        if (rtbVarArr == null || rtbVarArr.length == 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Arrays.sort(rtbVarArr, new ym(spanned, (byte) 2));
        for (rtb rtbVar : rtbVarArr) {
            int spanStart = spanned.getSpanStart(rtbVar);
            int spanEnd = spanned.getSpanEnd(rtbVar);
            if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                String str = rtbVar.a;
                if (str == null) {
                    str = "";
                }
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
            }
        }
        return spannableStringBuilder;
    }

    public static void n(SpannableStringBuilder spannableStringBuilder, ur9 ur9Var, ur9[] ur9VarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (ur9Var != null && (staticLayout2 = ur9Var.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
            return;
        }
        if (ur9VarArr != null) {
            for (ur9 ur9Var2 : ur9VarArr) {
                if (ur9Var2 != null && (staticLayout = ur9Var2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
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
        vr9 vr9Var = this.a;
        float textY = vr9Var.E.getTextY() + this.P;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(pl.M(4.0f) + (vr9Var.E.getTextX() - vr9Var.S), f, ((vr9Var.E.getTextX() + vr9Var.C) + vr9Var.T) - pl.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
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
        return pl.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public wtb[] M() {
        return null;
    }

    public final boolean N(int i) {
        return this.r != null && i == 0 && H();
    }

    public final boolean P(int i) {
        return this.r == null || i != 0 || p();
    }

    public final boolean Q(int i) {
        return (this.r == null || i != 0) && (this instanceof xq9);
    }

    public boolean R() {
        return false;
    }

    public final boolean S() {
        int indexOf;
        vr9 vr9Var = this.a;
        if (vr9Var.h.isEmpty() || (indexOf = vr9Var.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < vr9Var.h.size(); i++) {
            oq9 oq9Var = (oq9) vr9Var.h.get(i);
            if (indexOf >= oq9Var.a && indexOf <= oq9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean T() {
        xq9 xq9Var = this.O;
        if (xq9Var == null) {
            return true;
        }
        if (xq9Var.Z.open) {
            return xq9Var.T();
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

    @Override // fn7
    public Layout a() {
        return null;
    }

    public void a0(int i, int i2, int i3) {
        this.V = i;
        this.W = i2;
        this.X = i3;
        wtb[] M = M();
        if (M != null) {
            for (wtb wtbVar : M) {
                if (wtbVar instanceof ur9) {
                    ur9 ur9Var = (ur9) wtbVar;
                    ur9Var.c = i - ur9Var.f;
                    ur9Var.d = i2;
                    ur9Var.e = i3;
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
            checkBoxBase.h(lvb.Yl, lvb.z5, lvb.k7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(pl.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(String str) {
        String str2;
        vr9 vr9Var = this.a;
        vr9Var.x.setTextSize(pl.M(tla.R0));
        Layout a = a();
        CharSequence text = a == null ? null : a.getText();
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (sr9 sr9Var : (sr9[]) ((Spanned) text).getSpans(0, 1, sr9.class)) {
                if (TLObject.hasFlag(sr9Var.b, 16)) {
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
            boolean H = vr9Var.H();
            Rect rect = this.b;
            i = Math.max(H ? rect.right : rect.left, pl.M(vr9Var.M + 4));
        }
        this.d = new StaticLayout(str2, vr9Var.x, i, vr9Var.H() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, false);
        this.f = pl.M(vr9Var.M + 4);
        this.h = 0;
        for (int i2 = 0; i2 < this.d.getLineCount(); i2++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i2));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i2));
        }
        h0();
    }

    @Override // fn7
    public final boolean e() {
        return this.N;
    }

    public void e0() {
        this.R = this.P;
        this.S = this.Q;
        this.U = this.T;
    }

    @Override // fn7
    public final View f() {
        return null;
    }

    public final void f0() {
        if (p()) {
            vr9 vr9Var = this.a;
            if (!kh7.s1(vr9Var.a).E4()) {
                new mr8(43, vr9Var.D, vr9Var.E.getContext()).show();
                return;
            }
            boolean z = !H();
            TLObject tLObject = this.H;
            if (tLObject instanceof TL_iv.PageListItem) {
                ((TL_iv.PageListItem) tLObject).checked = z;
            } else if (tLObject instanceof TL_iv.PageListOrderedItem) {
                ((TL_iv.PageListOrderedItem) tLObject).checked = z;
            }
            View view = vr9Var.Q;
            if (view != null) {
                this.r.a = view;
            }
            this.r.f(-1, z, true);
            View view2 = vr9Var.Q;
            if (view2 != null) {
                view2.invalidate();
            }
            View view3 = vr9Var.Q;
            if (view3 != null) {
                view3.performHapticFeedback(3, 2);
            }
            vr9Var.F.N1(vr9Var.E, new z98((byte) 5, (Object) this, z));
        }
    }

    @Override // fn7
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
        u51 u51Var;
        View view;
        View view2;
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (this.r != null) {
                int actionMasked = motionEvent.getActionMasked();
                boolean contains = this.I.contains(motionEvent.getX(), motionEvent.getY());
                vr9 vr9Var = this.a;
                if (actionMasked == 0) {
                    if (contains && p()) {
                        this.J = true;
                        u51 u51Var2 = this.K;
                        if (u51Var2 == null && (view2 = vr9Var.Q) != null) {
                            u51Var2 = new u51(view2);
                            this.K = u51Var2;
                        }
                        if (u51Var2 != null) {
                            u51Var2.c(true);
                        }
                        View view3 = vr9Var.Q;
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
                            u51Var = this.K;
                            if (u51Var != null) {
                                u51Var.c(false);
                            }
                            if (z) {
                                f0();
                            }
                            view = vr9Var.Q;
                            if (view != null) {
                                view.invalidate();
                            }
                        }
                        z = false;
                        this.J = false;
                        u51Var = this.K;
                        if (u51Var != null) {
                        }
                        if (z) {
                        }
                        view = vr9Var.Q;
                        if (view != null) {
                        }
                    } else if (!contains) {
                        this.J = false;
                        u51 u51Var3 = this.K;
                        if (u51Var3 != null) {
                            u51Var3.c(false);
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
        vr9 vr9Var = this.a;
        if (staticLayout != null) {
            if (a() == null || a().getLineCount() <= 0 || this.d.getLineCount() <= 0) {
                this.e = (Math.min(pl.M(vr9Var.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            } else {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            }
        }
        if (this.r != null) {
            if (a() == null || a().getLineCount() <= 0) {
                this.s = (Math.min(pl.M(vr9Var.M + 14), (J() - rect.top) - rect.bottom) - pl.M(20.0f)) / 2.0f;
            } else {
                this.s = (a().getLineBaseline(0) + I()) - (pl.M(20.0f) * 0.7f);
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
        vr9 vr9Var;
        ld2 ld2Var;
        fd2 fd2Var;
        return (this.r == null || this.H == null || (ld2Var = (vr9Var = this.a).E) == null || (fd2Var = vr9Var.F) == null || !fd2Var.v0(ld2Var)) ? false : true;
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
        vr9 vr9Var = this.a;
        boolean H = vr9Var.H();
        TextPaint textPaint = vr9Var.x;
        float M = (((vr9Var.C + vr9Var.T) - pl.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(pl.M(tla.R0));
            textPaint.setColor(lvb.v0(vr9Var.D() ? lvb.Wc : lvb.Vc, vr9Var.D));
            canvas.save();
            if (!this.x && !this.y) {
                float O2 = pl.O(5.0f);
                if (H) {
                    O = (this.n + M) - pl.O(0.5f);
                    f2 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + pl.O(0.5f);
                    f2 = this.n;
                }
                canvas.drawCircle(O - f2, (this.e + this.d.getLineBaseline(0)) - (pl.M(tla.R0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                canvas.translate(((pl.M(0.0f) + M) - this.f) + (this.r != null ? pl.M(26.0f) : 0), this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((pl.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            int M2 = H ? (int) (M + pl.M(6.0f)) : -pl.M(26.0f);
            this.I.set(M2 - pl.M(6.0f), this.s - pl.M(6.0f), pl.M(6.0f) + pl.M(20.0f) + M2, this.s + pl.M(20.0f) + pl.M(6.0f));
            View view = vr9Var.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            u51 u51Var = this.K;
            float a = u51Var != null ? u51Var.a(0.1f) : 1.0f;
            canvas.save();
            canvas.scale(a, a, pl.M(10.0f) + M2, this.s + pl.M(10.0f));
            this.r.e(M2, (int) this.s, pl.M(20.0f), pl.M(20.0f));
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
        ur9 ur9Var;
        lm lmVar;
        wtb[] M = M();
        if (M == null) {
            return false;
        }
        boolean z = false;
        for (wtb wtbVar : M) {
            if ((wtbVar instanceof ur9) && (lmVar = (ur9Var = (ur9) wtbVar).F) != null && !lmVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(ur9Var.c, ur9Var.d - this.P);
                pm.drawAnimatedEmojis(canvas, ur9Var.b, ur9Var.F, 0.0f, ur9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        hn7 hn7Var = this.L;
        if (hn7Var != null && hn7Var.h && hn7Var.d(this) >= 0) {
            if (!hn7Var.i(this)) {
                return;
            }
            if (hn7Var.g(this)) {
                s(canvas, hn7Var.g(this) ? hn7Var.e : -1, hn7Var.g(this) ? hn7Var.f : 0.0f);
                return;
            }
            float c = hn7Var.c(this);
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

    public boolean v(CharacterStyle characterStyle, int i, jq9 jq9Var) {
        wtb[] M = M();
        if (M != null) {
            for (wtb wtbVar : M) {
                if (wtbVar instanceof ur9) {
                    if (((ur9) wtbVar).o(characterStyle, jq9Var)) {
                        Rect rect = this.b;
                        jq9Var.e = rect.left - r4.f;
                        jq9Var.f = i + rect.top;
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
            float f = this.P;
            rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
        }
        vr9 vr9Var = this.a;
        int i3 = -vr9Var.S;
        int i4 = vr9Var.C + vr9Var.T;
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
        l(spannableStringBuilder);
        return spannableStringBuilder.length() > 0 ? spannableStringBuilder : ag6.M0(2131754899, null);
    }

    public CharSequence z() {
        int i = this.F;
        String M0 = i == 0 ? null : ag6.M0(i, null);
        int i2 = this.G;
        String M02 = i2 != 0 ? ag6.M0(i2, null) : null;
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
