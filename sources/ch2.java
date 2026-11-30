// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ch2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final trb b;
    public final ve1 c;
    public final ah2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final yg2 r;
    public View s;
    public final bh2 w;
    public final de0 x;
    public final rb0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ch2(Context context, int i, int i2, boolean z, trb trbVar) {
        super(context);
        this.b = trbVar;
        this.E = i;
        this.I = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            ah2 ah2Var = new ah2(this, context, b2);
            this.d = ah2Var;
            lq7.i(ah2Var);
            ah2Var.setEllipsizeByGradient(true);
            ah2Var.setRightPadding(hl.M(8.0f));
            ah2Var.getDrawable().r(true, false);
            ah2Var.setTag(Integer.valueOf(xrb.v0((i == 1 || i == 5) ? xrb.j5 : xrb.G6, trbVar)));
            ah2Var.setTextSize(hl.M(16.0f));
            if (i == 7) {
                ah2Var.setTypeface(hl.o());
            }
            if (i == 3) {
                ah2Var.setGravity(19);
                addView(ah2Var, rwe.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                ah2Var.setPadding(0, 0, 0, hl.M(3.0f));
            } else {
                ah2Var.setRightPadding(hl.M(i2));
                ah2Var.setGravity((xd6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = xd6.a0;
                    addView(ah2Var, rwe.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = xd6.a0;
                    addView(ah2Var, rwe.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = ah2Var;
        } else {
            ve1 ve1Var = new ve1(b, context, this);
            this.c = ve1Var;
            lq7.i(ve1Var);
            ve1Var.setTag(Integer.valueOf(xrb.v0((i == 1 || i == 5) ? xrb.j5 : xrb.G6, trbVar)));
            ve1Var.setTextSize(1, 16.0f);
            ve1Var.setLines(1);
            ve1Var.setMaxLines(1);
            ve1Var.setSingleLine(true);
            ve1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                ve1Var.setTypeface(hl.o());
            }
            if (i == 3) {
                ve1Var.setGravity(19);
                addView(ve1Var, rwe.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                ve1Var.setPadding(0, 0, 0, hl.M(3.0f));
            } else {
                ve1Var.setGravity((xd6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = xd6.a0;
                    addView(ve1Var, rwe.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = xd6.a0;
                    addView(ve1Var, rwe.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = ve1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? xrb.m5 : xrb.I6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((xd6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, rwe.d(-2, -1.0f, (xd6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            yg2 yg2Var = new yg2(21, trbVar, context);
            this.r = yg2Var;
            this.h = yg2Var;
            yg2Var.setDrawUnchecked(true);
            yg2Var.a(true, false);
            yg2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = xd6.a0;
            addView(yg2Var, rwe.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(trbVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = xd6.a0;
                addView(checkBoxSquare, rwe.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, rwe.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = xd6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, rwe.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, rwe.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            bh2 bh2Var = new bh2(this, context, R.drawable.msg_folders_groups);
            this.w = bh2Var;
            addView(bh2Var, rwe.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            bh2 bh2Var2 = new bh2(this, context, 0);
            this.w = bh2Var2;
            addView(bh2Var2, rwe.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new rb0((trb) null);
            de0 de0Var = new de0(context);
            this.x = de0Var;
            de0Var.setRoundRadius(hl.M(17.0f));
            addView(de0Var, rwe.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        yg2 yg2Var = this.r;
        return yg2Var != null ? yg2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        yg2 yg2Var = this.r;
        if (yg2Var != null) {
            yg2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(k1 k1Var, t tVar) {
        View view = this.J;
        if (k1Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.J = view2;
                int i = xrb.i6;
                trb trbVar = this.b;
                hf0 f0 = xrb.f0(xrb.v0(i, trbVar), 2, -1);
                rsb M = vsb.M(i);
                view2.setBackground(f0);
                vsb.j(view2, f0, null, M, trbVar);
                addView(this.J, rwe.e(-1, -1, lq7.D1));
            }
            this.J.setOnClickListener(k1Var);
        } else if (view != null) {
            removeView(view);
            this.J = null;
        }
        View view3 = this.K;
        if (tVar == null) {
            if (view3 != null) {
                removeView(view3);
                this.K = null;
                return;
            }
            return;
        }
        if (view3 == null) {
            View view4 = new View(getContext());
            this.K = view4;
            addView(view4, rwe.e(56, -1, xd6.a0 ? 5 : 3));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            ah2 ah2Var = this.d;
            ah2Var.c(bw3.m(charSequence, ah2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        yg2 yg2Var = this.r;
        if (yg2Var != null) {
            yg2Var.a(z, z3);
        } else {
            this.n.a(z, z3);
        }
        this.f.setText(str);
        this.G = z2;
        setWillNotDraw(!z2);
    }

    public final void f() {
        float f;
        View view = this.e;
        if (this.s == null) {
            return;
        }
        try {
            f = view.getMeasuredWidth();
        } catch (Exception unused) {
            f = 0.0f;
        }
        this.s.setTranslationX(xd6.a0 ? (view.getRight() - f) - hl.M(20.0f) : view.getLeft() + f + hl.M(4.0f));
    }

    public final void g() {
        boolean z = this.I;
        trb trbVar = this.b;
        byte b = this.E;
        if (z) {
            vsb.U(this.d, (b == 1 || b == 5) ? xrb.j5 : xrb.G6, trbVar);
        } else {
            int i = (b == 1 || b == 5) ? xrb.j5 : xrb.G6;
            ve1 ve1Var = this.c;
            vsb.X(ve1Var, i, trbVar);
            vsb.G(ve1Var, (b == 1 || b == 5) ? xrb.k5 : xrb.J6, trbVar);
        }
        vsb.X(this.f, (b == 1 || b == 5) ? xrb.m5 : xrb.I6, trbVar);
    }

    public in getAnimatedTextView() {
        return this.d;
    }

    public yg2 getCheckBoxRound() {
        return this.r;
    }

    public View getCheckBoxView() {
        return this.h;
    }

    public TextView getTextView() {
        return this.c;
    }

    public TextView getValueTextView() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.G) {
            int M = hl.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.E == 7) {
                M += hl.M(39.0f);
            }
            trb trbVar = this.b;
            Paint d = trbVar != null ? trbVar.d("paintDivider") : null;
            if (d == null) {
                d = xrb.j0;
            }
            Paint paint = d;
            float f = xd6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!xd6.a0) {
                M = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - M, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        ah2 ah2Var = this.d;
        if (ah2Var != null) {
            accessibilityNodeInfo.setText(ah2Var.getText());
        } else {
            ve1 ve1Var = this.c;
            if (ve1Var != null) {
                accessibilityNodeInfo.setText(ve1Var.getText());
            }
        }
        accessibilityNodeInfo.setChecked(b());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        View view = this.h;
        byte b = this.F;
        View view2 = this.e;
        TextView textView = this.f;
        byte b2 = this.E;
        if (b2 == 3) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(hl.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - hl.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(hl.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(f), TLObject.FLAG_30));
            setMeasuredDimension(hl.M(29.0f) + view2.getMeasuredWidth(), hl.M(50.0f));
        } else if (this.H) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(50.0f) + (this.G ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - hl.M(a() ? 60.0f : 34.0f);
            if (this.I) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= hl.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            bh2 bh2Var = this.w;
            if (bh2Var != null) {
                bh2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = b00.A(11.0f, bh2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(tn8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(tn8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            de0 de0Var = this.x;
            if (de0Var != null) {
                de0Var.measure(View.MeasureSpec.makeMeasureSpec(hl.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(hl.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.J;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.J.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.K;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(hl.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(hl.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(16.0f), TLObject.FLAG_30));
        }
    }

    public void setCollapsed(Boolean bool) {
        View view = this.s;
        if (bool == null) {
            if (view != null) {
                removeView(view);
                this.s = null;
                return;
            }
            return;
        }
        if (view == null) {
            this.s = new View(getContext());
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
            vsb.x(this, mutate, xrb.G6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, rwe.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(v43.h).start();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.e.setAlpha(z ? 1.0f : 0.5f);
        this.f.setAlpha(z ? 1.0f : 0.5f);
        this.h.setAlpha(z ? 1.0f : 0.5f);
    }

    public void setIcon(int i) {
        this.r.setIcon(i);
    }

    public void setMultiline(boolean z) {
        if (this.I) {
            return;
        }
        this.H = z;
        View view = this.e;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        View view2 = this.h;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
        boolean z2 = this.H;
        ve1 ve1Var = this.c;
        if (z2) {
            ve1Var.setLines(0);
            ve1Var.setMaxLines(0);
            ve1Var.setSingleLine(false);
            ve1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            ve1Var.setLines(1);
            ve1Var.setMaxLines(1);
            ve1Var.setSingleLine(true);
            ve1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = hl.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.G = z;
    }

    public void setPad(int i) {
        int M = hl.M(i * 40 * (xd6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        de0 de0Var = this.x;
        if (de0Var != null) {
            de0Var.setTranslationX(f);
        }
        View view2 = this.J;
        if (view2 != null) {
            view2.setTranslationX(f);
        }
        View view3 = this.K;
        if (view3 != null) {
            view3.setTranslationX(f);
        }
    }

    public void setTextColor(int i) {
        if (this.I) {
            ah2 ah2Var = this.d;
            vsb.q(ah2Var);
            ah2Var.setTextColor(i);
            return;
        }
        ve1 ve1Var = this.c;
        vsb.q(ve1Var);
        ve1Var.setTextColor(i);
        byte b = this.E;
        int i2 = (b == 1 || b == 5) ? xrb.k5 : xrb.J6;
        if (ve1Var.getLinkTextColors() != null) {
            int defaultColor = ve1Var.getLinkTextColors().getDefaultColor();
            trb trbVar = this.b;
            if (defaultColor == xrb.v0(i2, trbVar)) {
                vsb.G(ve1Var, i2, trbVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        rb0 rb0Var = this.y;
        rb0Var.k(tLObject);
        this.x.g(tLObject, rb0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? jfc.r((TLRPC.User) tLObject) : wv2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == ef7.s1(wec.t0).M3) {
            r = xd6.M0(2131752427, null);
        }
        if (!this.I) {
            this.c.setText(r);
        } else {
            ah2 ah2Var = this.d;
            ah2Var.setText(bw3.m(r, ah2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public ch2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public ch2(int i, trb trbVar, Context context) {
        this(context, i, 17, false, trbVar);
    }
}
