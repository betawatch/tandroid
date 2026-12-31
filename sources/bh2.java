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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bh2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final wue b;
    public final wf1 c;
    public final zg2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final xg2 r;
    public View s;
    public final ah2 w;
    public final wf0 x;
    public final nd0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public bh2(int i, int i2, wue wueVar, Context context, boolean z) {
        super(context);
        this.b = wueVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            zg2 zg2Var = new zg2(this, context, b2);
            this.d = zg2Var;
            ws7.i(zg2Var);
            zg2Var.setEllipsizeByGradient(true);
            zg2Var.setRightPadding(pm.M(8.0f));
            zg2Var.getDrawable().r(true, false);
            zg2Var.setTag(Integer.valueOf(ave.u0((i == 1 || i == 5) ? ave.d5 : ave.A6, wueVar)));
            zg2Var.setTextSize(pm.M(16.0f));
            if (i == 7) {
                zg2Var.setTypeface(pm.o());
            }
            if (i == 3) {
                zg2Var.setGravity(19);
                addView(zg2Var, g2i.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                zg2Var.setPadding(0, 0, 0, pm.M(3.0f));
            } else {
                zg2Var.setRightPadding(pm.M(i2));
                zg2Var.setGravity((rf6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = rf6.a0;
                    addView(zg2Var, g2i.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = rf6.a0;
                    addView(zg2Var, g2i.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = zg2Var;
        } else {
            wf1 wf1Var = new wf1(b, context, this);
            this.c = wf1Var;
            ws7.i(wf1Var);
            wf1Var.setTag(Integer.valueOf(ave.u0((i == 1 || i == 5) ? ave.d5 : ave.A6, wueVar)));
            wf1Var.setTextSize(1, 16.0f);
            wf1Var.setLines(1);
            wf1Var.setMaxLines(1);
            wf1Var.setSingleLine(true);
            wf1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                wf1Var.setTypeface(pm.o());
            }
            if (i == 3) {
                wf1Var.setGravity(19);
                addView(wf1Var, g2i.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                wf1Var.setPadding(0, 0, 0, pm.M(3.0f));
            } else {
                wf1Var.setGravity((rf6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = rf6.a0;
                    addView(wf1Var, g2i.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = rf6.a0;
                    addView(wf1Var, g2i.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = wf1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? ave.g5 : ave.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((rf6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, g2i.d(-2, -1.0f, (rf6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            xg2 xg2Var = new xg2(21, wueVar, context);
            this.r = xg2Var;
            this.h = xg2Var;
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(true, false);
            xg2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = rf6.a0;
            addView(xg2Var, g2i.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(wueVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = rf6.a0;
                addView(checkBoxSquare, g2i.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, g2i.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = rf6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, g2i.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, g2i.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            ah2 ah2Var = new ah2(this, context, R.drawable.msg_folders_groups);
            this.w = ah2Var;
            addView(ah2Var, g2i.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            ah2 ah2Var2 = new ah2(this, context, 0);
            this.w = ah2Var2;
            addView(ah2Var2, g2i.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new nd0((wue) null);
            wf0 wf0Var = new wf0(context);
            this.x = wf0Var;
            wf0Var.setRoundRadius(pm.M(17.0f));
            addView(wf0Var, g2i.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        xg2 xg2Var = this.r;
        return xg2Var != null ? xg2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.r;
        if (xg2Var != null) {
            xg2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(d81 d81Var, s sVar) {
        View view = this.M;
        if (d81Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = ave.c6;
                wue wueVar = this.b;
                rq9 d0 = ave.d0(ave.u0(i, wueVar), 2, -1);
                xve M = bwe.M(i);
                view2.setBackground(d0);
                bwe.j(view2, d0, null, M, wueVar);
                addView(this.M, g2i.e(-1, -1, ws7.D1));
            }
            this.M.setOnClickListener(d81Var);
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
            addView(view4, g2i.e(56, -1, rf6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            zg2 zg2Var = this.d;
            zg2Var.c(wx3.m(charSequence, zg2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        xg2 xg2Var = this.r;
        if (xg2Var != null) {
            xg2Var.a(z, z3);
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
        this.s.setTranslationX(rf6.a0 ? (view.getRight() - f) - pm.M(20.0f) : view.getLeft() + f + pm.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        wue wueVar = this.b;
        byte b = this.H;
        if (z) {
            bwe.U(this.d, (b == 1 || b == 5) ? ave.d5 : ave.A6, wueVar);
        } else {
            int i = (b == 1 || b == 5) ? ave.d5 : ave.A6;
            wf1 wf1Var = this.c;
            bwe.X(wf1Var, i, wueVar);
            bwe.G(wf1Var, (b == 1 || b == 5) ? ave.e5 : ave.D6, wueVar);
        }
        bwe.X(this.f, (b == 1 || b == 5) ? ave.g5 : ave.C6, wueVar);
    }

    public xo getAnimatedTextView() {
        return this.d;
    }

    public xg2 getCheckBoxRound() {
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
            int M = pm.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += pm.M(39.0f);
            }
            wue wueVar = this.b;
            Paint c = wueVar != null ? wueVar.c("paintDivider") : null;
            if (c == null) {
                c = ave.h0;
            }
            Paint paint = c;
            float f = rf6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!rf6.a0) {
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
        zg2 zg2Var = this.d;
        if (zg2Var != null) {
            accessibilityNodeInfo.setText(zg2Var.getText());
        } else {
            wf1 wf1Var = this.c;
            if (wf1Var != null) {
                accessibilityNodeInfo.setText(wf1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(pm.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - pm.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(pm.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(f), TLObject.FLAG_30));
            setMeasuredDimension(pm.M(29.0f) + view2.getMeasuredWidth(), pm.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - pm.M(a() ? 60.0f : 34.0f);
            if (this.L) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= pm.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            ah2 ah2Var = this.w;
            if (ah2Var != null) {
                ah2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = vp1.h(11.0f, ah2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(qp8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(qp8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            wf0 wf0Var = this.x;
            if (wf0Var != null) {
                wf0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(pm.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(pm.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(16.0f), TLObject.FLAG_30));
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
            bwe.x(this, mutate, ave.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, g2i.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t43.h).start();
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
        wf1 wf1Var = this.c;
        if (z2) {
            wf1Var.setLines(0);
            wf1Var.setMaxLines(0);
            wf1Var.setSingleLine(false);
            wf1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            wf1Var.setLines(1);
            wf1Var.setMaxLines(1);
            wf1Var.setSingleLine(true);
            wf1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = pm.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.J = z;
    }

    public void setPad(int i) {
        int M = pm.M(i * 40 * (rf6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        wf0 wf0Var = this.x;
        if (wf0Var != null) {
            wf0Var.setTranslationX(f);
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
            zg2 zg2Var = this.d;
            bwe.q(zg2Var);
            zg2Var.setTextColor(i);
            return;
        }
        wf1 wf1Var = this.c;
        bwe.q(wf1Var);
        wf1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? ave.e5 : ave.D6;
        if (wf1Var.getLinkTextColors() != null) {
            int defaultColor = wf1Var.getLinkTextColors().getDefaultColor();
            wue wueVar = this.b;
            if (defaultColor == ave.u0(i2, wueVar)) {
                bwe.G(wf1Var, i2, wueVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        nd0 nd0Var = this.y;
        nd0Var.n(tLObject);
        this.x.g(tLObject, nd0Var);
        boolean z = tLObject instanceof s8d;
        String r = z ? iif.r((s8d) tLObject) : uv2.p(tLObject);
        if (z && ((s8d) tLObject).id == gg7.w1(zhf.w0).R3) {
            r = rf6.M0(2131752397, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            zg2 zg2Var = this.d;
            zg2Var.setText(wx3.m(r, zg2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public bh2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public bh2(int i, wue wueVar, Context context) {
        this(i, 17, wueVar, context, false);
    }
}
