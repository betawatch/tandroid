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
import org.telegram.ui.Components.CheckBoxSquare;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oi2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final ule b;
    public final lg1 c;
    public final mi2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final ki2 r;
    public View s;
    public final ni2 w;
    public final cg0 x;
    public final sd0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public oi2(int i, int i2, ule uleVar, Context context, boolean z) {
        super(context);
        this.b = uleVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            mi2 mi2Var = new mi2(this, context, b2);
            this.d = mi2Var;
            ex7.i(mi2Var);
            mi2Var.setEllipsizeByGradient(true);
            mi2Var.setRightPadding(nm.M(8.0f));
            mi2Var.getDrawable().r(true, false);
            mi2Var.setTag(Integer.valueOf(yle.u0((i == 1 || i == 5) ? yle.d5 : yle.A6, uleVar)));
            mi2Var.setTextSize(nm.M(16.0f));
            if (i == 7) {
                mi2Var.setTypeface(nm.o());
            }
            if (i == 3) {
                mi2Var.setGravity(19);
                addView(mi2Var, euh.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                mi2Var.setPadding(0, 0, 0, nm.M(3.0f));
            } else {
                mi2Var.setRightPadding(nm.M(i2));
                mi2Var.setGravity((fj6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = fj6.a0;
                    addView(mi2Var, euh.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = fj6.a0;
                    addView(mi2Var, euh.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = mi2Var;
        } else {
            lg1 lg1Var = new lg1(b, context, this);
            this.c = lg1Var;
            ex7.i(lg1Var);
            lg1Var.setTag(Integer.valueOf(yle.u0((i == 1 || i == 5) ? yle.d5 : yle.A6, uleVar)));
            lg1Var.setTextSize(1, 16.0f);
            lg1Var.setLines(1);
            lg1Var.setMaxLines(1);
            lg1Var.setSingleLine(true);
            lg1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                lg1Var.setTypeface(nm.o());
            }
            if (i == 3) {
                lg1Var.setGravity(19);
                addView(lg1Var, euh.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                lg1Var.setPadding(0, 0, 0, nm.M(3.0f));
            } else {
                lg1Var.setGravity((fj6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = fj6.a0;
                    addView(lg1Var, euh.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = fj6.a0;
                    addView(lg1Var, euh.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = lg1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? yle.g5 : yle.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fj6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, euh.d(-2, -1.0f, (fj6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            ki2 ki2Var = new ki2(21, uleVar, context);
            this.r = ki2Var;
            this.h = ki2Var;
            ki2Var.setDrawUnchecked(true);
            ki2Var.a(true, false);
            ki2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = fj6.a0;
            addView(ki2Var, euh.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(uleVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = fj6.a0;
                addView(checkBoxSquare, euh.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, euh.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = fj6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, euh.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, euh.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            ni2 ni2Var = new ni2(this, context, R.drawable.msg_folders_groups);
            this.w = ni2Var;
            addView(ni2Var, euh.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            ni2 ni2Var2 = new ni2(this, context, 0);
            this.w = ni2Var2;
            addView(ni2Var2, euh.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new sd0((ule) null);
            cg0 cg0Var = new cg0(context);
            this.x = cg0Var;
            cg0Var.setRoundRadius(nm.M(17.0f));
            addView(cg0Var, euh.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        ki2 ki2Var = this.r;
        return ki2Var != null ? ki2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.r;
        if (ki2Var != null) {
            ki2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(p81 p81Var, s sVar) {
        View view = this.M;
        if (p81Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = yle.c6;
                ule uleVar = this.b;
                qw9 d0 = yle.d0(yle.u0(i, uleVar), 2, -1);
                wme M = ane.M(i);
                view2.setBackground(d0);
                ane.j(view2, d0, null, M, uleVar);
                addView(this.M, euh.e(-1, -1, ex7.D1));
            }
            this.M.setOnClickListener(p81Var);
        } else if (view != null) {
            removeView(view);
            this.M = null;
        }
        View view3 = this.N;
        if (sVar == null) {
            if (view3 != null) {
                removeView(view3);
                this.N = null;
                return;
            }
            return;
        }
        if (view3 == null) {
            View view4 = new View(getContext());
            this.N = view4;
            addView(view4, euh.e(56, -1, fj6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            mi2 mi2Var = this.d;
            mi2Var.c(oz3.m(charSequence, mi2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        ki2 ki2Var = this.r;
        if (ki2Var != null) {
            ki2Var.a(z, z3);
        } else {
            this.n.a(z, z3);
        }
        this.f.setText(str);
        this.J = z2;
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
        this.s.setTranslationX(fj6.a0 ? (view.getRight() - f) - nm.M(20.0f) : view.getLeft() + f + nm.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        ule uleVar = this.b;
        byte b = this.H;
        if (z) {
            ane.U(this.d, (b == 1 || b == 5) ? yle.d5 : yle.A6, uleVar);
        } else {
            int i = (b == 1 || b == 5) ? yle.d5 : yle.A6;
            lg1 lg1Var = this.c;
            ane.X(lg1Var, i, uleVar);
            ane.G(lg1Var, (b == 1 || b == 5) ? yle.e5 : yle.D6, uleVar);
        }
        ane.X(this.f, (b == 1 || b == 5) ? yle.g5 : yle.C6, uleVar);
    }

    public vo getAnimatedTextView() {
        return this.d;
    }

    public ki2 getCheckBoxRound() {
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
        if (this.J) {
            int M = nm.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += nm.M(39.0f);
            }
            ule uleVar = this.b;
            Paint c = uleVar != null ? uleVar.c("paintDivider") : null;
            if (c == null) {
                c = yle.h0;
            }
            Paint paint = c;
            float f = fj6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!fj6.a0) {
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
        mi2 mi2Var = this.d;
        if (mi2Var != null) {
            accessibilityNodeInfo.setText(mi2Var.getText());
        } else {
            lg1 lg1Var = this.c;
            if (lg1Var != null) {
                accessibilityNodeInfo.setText(lg1Var.getText());
            }
        }
        accessibilityNodeInfo.setChecked(b());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        View view = this.h;
        byte b = this.I;
        View view2 = this.e;
        TextView textView = this.f;
        byte b2 = this.H;
        if (b2 == 3) {
            textView.measure(View.MeasureSpec.makeMeasureSpec(nm.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - nm.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(nm.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(f), TLObject.FLAG_30));
            setMeasuredDimension(nm.M(29.0f) + view2.getMeasuredWidth(), nm.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - nm.M(a() ? 60.0f : 34.0f);
            if (this.L) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= nm.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            ni2 ni2Var = this.w;
            if (ni2Var != null) {
                ni2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = oq1.h(11.0f, ni2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(nu8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(nu8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            cg0 cg0Var = this.x;
            if (cg0Var != null) {
                cg0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(nm.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(nm.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(nm.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(16.0f), TLObject.FLAG_30));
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
            ane.x(this, mutate, yle.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, euh.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(i63.h).start();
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
        if (this.L) {
            return;
        }
        this.K = z;
        View view = this.e;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        View view2 = this.h;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) view2.getLayoutParams();
        boolean z2 = this.K;
        lg1 lg1Var = this.c;
        if (z2) {
            lg1Var.setLines(0);
            lg1Var.setMaxLines(0);
            lg1Var.setSingleLine(false);
            lg1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            lg1Var.setLines(1);
            lg1Var.setMaxLines(1);
            lg1Var.setSingleLine(true);
            lg1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = nm.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.J = z;
    }

    public void setPad(int i) {
        int M = nm.M(i * 40 * (fj6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        cg0 cg0Var = this.x;
        if (cg0Var != null) {
            cg0Var.setTranslationX(f);
        }
        View view2 = this.M;
        if (view2 != null) {
            view2.setTranslationX(f);
        }
        View view3 = this.N;
        if (view3 != null) {
            view3.setTranslationX(f);
        }
    }

    public void setTextColor(int i) {
        if (this.L) {
            mi2 mi2Var = this.d;
            ane.q(mi2Var);
            mi2Var.setTextColor(i);
            return;
        }
        lg1 lg1Var = this.c;
        ane.q(lg1Var);
        lg1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? yle.e5 : yle.D6;
        if (lg1Var.getLinkTextColors() != null) {
            int defaultColor = lg1Var.getLinkTextColors().getDefaultColor();
            ule uleVar = this.b;
            if (defaultColor == yle.u0(i2, uleVar)) {
                ane.G(lg1Var, i2, uleVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        sd0 sd0Var = this.y;
        sd0Var.n(tLObject);
        this.x.g(tLObject, sd0Var);
        boolean z = tLObject instanceof k2d;
        String r = z ? faf.r((k2d) tLObject) : jx2.p(tLObject);
        if (z && ((k2d) tLObject).id == mk7.w1(t9f.w0).R3) {
            r = fj6.M0(2131752397, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            mi2 mi2Var = this.d;
            mi2Var.setText(oz3.m(r, mi2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public oi2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public oi2(int i, ule uleVar, Context context) {
        this(i, 17, uleVar, context, false);
    }
}
