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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ii2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final rtb b;
    public final uf1 c;
    public final gi2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final di2 r;
    public View s;
    public final hi2 w;
    public final af0 x;
    public final oc0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ii2(Context context, int i, int i2, boolean z, rtb rtbVar) {
        super(context);
        this.b = rtbVar;
        this.E = i;
        this.I = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            gi2 gi2Var = new gi2(this, context, b2);
            this.d = gi2Var;
            ds7.i(gi2Var);
            gi2Var.setEllipsizeByGradient(true);
            gi2Var.setRightPadding(ol.M(8.0f));
            gi2Var.getDrawable().r(true, false);
            gi2Var.setTag(Integer.valueOf(wtb.v0((i == 1 || i == 5) ? wtb.j5 : wtb.G6, rtbVar)));
            gi2Var.setTextSize(ol.M(16.0f));
            if (i == 7) {
                gi2Var.setTypeface(ol.o());
            }
            if (i == 3) {
                gi2Var.setGravity(19);
                addView(gi2Var, sye.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                gi2Var.setPadding(0, 0, 0, ol.M(3.0f));
            } else {
                gi2Var.setRightPadding(ol.M(i2));
                gi2Var.setGravity((of6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = of6.a0;
                    addView(gi2Var, sye.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = of6.a0;
                    addView(gi2Var, sye.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = gi2Var;
        } else {
            uf1 uf1Var = new uf1(b, context, this);
            this.c = uf1Var;
            ds7.i(uf1Var);
            uf1Var.setTag(Integer.valueOf(wtb.v0((i == 1 || i == 5) ? wtb.j5 : wtb.G6, rtbVar)));
            uf1Var.setTextSize(1, 16.0f);
            uf1Var.setLines(1);
            uf1Var.setMaxLines(1);
            uf1Var.setSingleLine(true);
            uf1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                uf1Var.setTypeface(ol.o());
            }
            if (i == 3) {
                uf1Var.setGravity(19);
                addView(uf1Var, sye.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                uf1Var.setPadding(0, 0, 0, ol.M(3.0f));
            } else {
                uf1Var.setGravity((of6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = of6.a0;
                    addView(uf1Var, sye.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = of6.a0;
                    addView(uf1Var, sye.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = uf1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? wtb.m5 : wtb.I6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((of6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, sye.d(-2, -1.0f, (of6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            di2 di2Var = new di2(21, rtbVar, context);
            this.r = di2Var;
            this.h = di2Var;
            di2Var.setDrawUnchecked(true);
            di2Var.a(true, false);
            di2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = of6.a0;
            addView(di2Var, sye.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(rtbVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = of6.a0;
                addView(checkBoxSquare, sye.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, sye.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = of6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, sye.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, sye.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            hi2 hi2Var = new hi2(this, context, R.drawable.msg_folders_groups);
            this.w = hi2Var;
            addView(hi2Var, sye.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            hi2 hi2Var2 = new hi2(this, context, 0);
            this.w = hi2Var2;
            addView(hi2Var2, sye.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new oc0((rtb) null);
            af0 af0Var = new af0(context);
            this.x = af0Var;
            af0Var.setRoundRadius(ol.M(17.0f));
            addView(af0Var, sye.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        di2 di2Var = this.r;
        return di2Var != null ? di2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        di2 di2Var = this.r;
        if (di2Var != null) {
            di2Var.a(z, z2);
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
                int i = wtb.i6;
                rtb rtbVar = this.b;
                eg0 f0 = wtb.f0(wtb.v0(i, rtbVar), 2, -1);
                qub M = uub.M(i);
                view2.setBackground(f0);
                uub.j(view2, f0, null, M, rtbVar);
                addView(this.J, sye.e(-1, -1, ds7.D1));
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
            addView(view4, sye.e(56, -1, of6.a0 ? 5 : 3));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            gi2 gi2Var = this.d;
            gi2Var.c(sx3.m(charSequence, gi2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        di2 di2Var = this.r;
        if (di2Var != null) {
            di2Var.a(z, z3);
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
        this.s.setTranslationX(of6.a0 ? (view.getRight() - f) - ol.M(20.0f) : view.getLeft() + f + ol.M(4.0f));
    }

    public final void g() {
        boolean z = this.I;
        rtb rtbVar = this.b;
        byte b = this.E;
        if (z) {
            uub.U(this.d, (b == 1 || b == 5) ? wtb.j5 : wtb.G6, rtbVar);
        } else {
            int i = (b == 1 || b == 5) ? wtb.j5 : wtb.G6;
            uf1 uf1Var = this.c;
            uub.X(uf1Var, i, rtbVar);
            uub.G(uf1Var, (b == 1 || b == 5) ? wtb.k5 : wtb.J6, rtbVar);
        }
        uub.X(this.f, (b == 1 || b == 5) ? wtb.m5 : wtb.I6, rtbVar);
    }

    public un getAnimatedTextView() {
        return this.d;
    }

    public di2 getCheckBoxRound() {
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
            int M = ol.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.E == 7) {
                M += ol.M(39.0f);
            }
            rtb rtbVar = this.b;
            Paint e = rtbVar != null ? rtbVar.e("paintDivider") : null;
            if (e == null) {
                e = wtb.j0;
            }
            Paint paint = e;
            float f = of6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!of6.a0) {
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
        gi2 gi2Var = this.d;
        if (gi2Var != null) {
            accessibilityNodeInfo.setText(gi2Var.getText());
        } else {
            uf1 uf1Var = this.c;
            if (uf1Var != null) {
                accessibilityNodeInfo.setText(uf1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(ol.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - ol.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(ol.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(f), TLObject.FLAG_30));
            setMeasuredDimension(ol.M(29.0f) + view2.getMeasuredWidth(), ol.M(50.0f));
        } else if (this.H) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(50.0f) + (this.G ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ol.M(a() ? 60.0f : 34.0f);
            if (this.I) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= ol.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            hi2 hi2Var = this.w;
            if (hi2Var != null) {
                hi2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = z00.A(11.0f, hi2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(np8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(np8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            af0 af0Var = this.x;
            if (af0Var != null) {
                af0Var.measure(View.MeasureSpec.makeMeasureSpec(ol.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(ol.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ol.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.J;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.J.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.K;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(ol.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ol.M(16.0f), TLObject.FLAG_30));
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
            uub.x(this, mutate, wtb.G6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, sye.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(j63.h).start();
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
        uf1 uf1Var = this.c;
        if (z2) {
            uf1Var.setLines(0);
            uf1Var.setMaxLines(0);
            uf1Var.setSingleLine(false);
            uf1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            uf1Var.setLines(1);
            uf1Var.setMaxLines(1);
            uf1Var.setSingleLine(true);
            uf1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = ol.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.G = z;
    }

    public void setPad(int i) {
        int M = ol.M(i * 40 * (of6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        af0 af0Var = this.x;
        if (af0Var != null) {
            af0Var.setTranslationX(f);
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
            gi2 gi2Var = this.d;
            uub.q(gi2Var);
            gi2Var.setTextColor(i);
            return;
        }
        uf1 uf1Var = this.c;
        uub.q(uf1Var);
        uf1Var.setTextColor(i);
        byte b = this.E;
        int i2 = (b == 1 || b == 5) ? wtb.k5 : wtb.J6;
        if (uf1Var.getLinkTextColors() != null) {
            int defaultColor = uf1Var.getLinkTextColors().getDefaultColor();
            rtb rtbVar = this.b;
            if (defaultColor == wtb.v0(i2, rtbVar)) {
                uub.G(uf1Var, i2, rtbVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        oc0 oc0Var = this.y;
        oc0Var.k(tLObject);
        this.x.g(tLObject, oc0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? lhc.r((TLRPC.User) tLObject) : ix2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == yg7.s1(xgc.t0).M3) {
            r = of6.M0(2131752427, null);
        }
        if (!this.I) {
            this.c.setText(r);
        } else {
            gi2 gi2Var = this.d;
            gi2Var.setText(sx3.m(r, gi2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public ii2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public ii2(int i, rtb rtbVar, Context context) {
        this(context, i, 17, false, rtbVar);
    }
}
