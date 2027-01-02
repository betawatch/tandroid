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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gg2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final ave b;
    public final qf1 c;
    public final eg2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final cg2 r;
    public View s;
    public final fg2 w;
    public final vf0 x;
    public final md0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public gg2(int i, int i2, ave aveVar, Context context, boolean z) {
        super(context);
        this.b = aveVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            eg2 eg2Var = new eg2(this, context, b2);
            this.d = eg2Var;
            jq7.i(eg2Var);
            eg2Var.setEllipsizeByGradient(true);
            eg2Var.setRightPadding(pm.M(8.0f));
            eg2Var.getDrawable().r(true, false);
            eg2Var.setTag(Integer.valueOf(eve.u0((i == 1 || i == 5) ? eve.d5 : eve.A6, aveVar)));
            eg2Var.setTextSize(pm.M(16.0f));
            if (i == 7) {
                eg2Var.setTypeface(pm.o());
            }
            if (i == 3) {
                eg2Var.setGravity(19);
                addView(eg2Var, f2i.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                eg2Var.setPadding(0, 0, 0, pm.M(3.0f));
            } else {
                eg2Var.setRightPadding(pm.M(i2));
                eg2Var.setGravity((md6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = md6.a0;
                    addView(eg2Var, f2i.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = md6.a0;
                    addView(eg2Var, f2i.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = eg2Var;
        } else {
            qf1 qf1Var = new qf1(b, context, this);
            this.c = qf1Var;
            jq7.i(qf1Var);
            qf1Var.setTag(Integer.valueOf(eve.u0((i == 1 || i == 5) ? eve.d5 : eve.A6, aveVar)));
            qf1Var.setTextSize(1, 16.0f);
            qf1Var.setLines(1);
            qf1Var.setMaxLines(1);
            qf1Var.setSingleLine(true);
            qf1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                qf1Var.setTypeface(pm.o());
            }
            if (i == 3) {
                qf1Var.setGravity(19);
                addView(qf1Var, f2i.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                qf1Var.setPadding(0, 0, 0, pm.M(3.0f));
            } else {
                qf1Var.setGravity((md6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = md6.a0;
                    addView(qf1Var, f2i.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = md6.a0;
                    addView(qf1Var, f2i.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = qf1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? eve.g5 : eve.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((md6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, f2i.d(-2, -1.0f, (md6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            cg2 cg2Var = new cg2(21, aveVar, context);
            this.r = cg2Var;
            this.h = cg2Var;
            cg2Var.setDrawUnchecked(true);
            cg2Var.a(true, false);
            cg2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = md6.a0;
            addView(cg2Var, f2i.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(aveVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = md6.a0;
                addView(checkBoxSquare, f2i.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, f2i.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = md6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, f2i.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, f2i.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            fg2 fg2Var = new fg2(this, context, R.drawable.msg_folders_groups);
            this.w = fg2Var;
            addView(fg2Var, f2i.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            fg2 fg2Var2 = new fg2(this, context, 0);
            this.w = fg2Var2;
            addView(fg2Var2, f2i.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new md0((ave) null);
            vf0 vf0Var = new vf0(context);
            this.x = vf0Var;
            vf0Var.setRoundRadius(pm.M(17.0f));
            addView(vf0Var, f2i.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        cg2 cg2Var = this.r;
        return cg2Var != null ? cg2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        cg2 cg2Var = this.r;
        if (cg2Var != null) {
            cg2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(x71 x71Var, s sVar) {
        View view = this.M;
        if (x71Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = eve.c6;
                ave aveVar = this.b;
                km9 d0 = eve.d0(eve.u0(i, aveVar), 2, -1);
                bwe M = fwe.M(i);
                view2.setBackground(d0);
                fwe.j(view2, d0, null, M, aveVar);
                addView(this.M, f2i.e(-1, -1, jq7.D1));
            }
            this.M.setOnClickListener(x71Var);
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
            addView(view4, f2i.e(56, -1, md6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            eg2 eg2Var = this.d;
            eg2Var.c(lw3.m(charSequence, eg2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        cg2 cg2Var = this.r;
        if (cg2Var != null) {
            cg2Var.a(z, z3);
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
        this.s.setTranslationX(md6.a0 ? (view.getRight() - f) - pm.M(20.0f) : view.getLeft() + f + pm.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        ave aveVar = this.b;
        byte b = this.H;
        if (z) {
            fwe.U(this.d, (b == 1 || b == 5) ? eve.d5 : eve.A6, aveVar);
        } else {
            int i = (b == 1 || b == 5) ? eve.d5 : eve.A6;
            qf1 qf1Var = this.c;
            fwe.X(qf1Var, i, aveVar);
            fwe.G(qf1Var, (b == 1 || b == 5) ? eve.e5 : eve.D6, aveVar);
        }
        fwe.X(this.f, (b == 1 || b == 5) ? eve.g5 : eve.C6, aveVar);
    }

    public xo getAnimatedTextView() {
        return this.d;
    }

    public cg2 getCheckBoxRound() {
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
            ave aveVar = this.b;
            Paint c = aveVar != null ? aveVar.c("paintDivider") : null;
            if (c == null) {
                c = eve.h0;
            }
            Paint paint = c;
            float f = md6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!md6.a0) {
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
        eg2 eg2Var = this.d;
        if (eg2Var != null) {
            accessibilityNodeInfo.setText(eg2Var.getText());
        } else {
            qf1 qf1Var = this.c;
            if (qf1Var != null) {
                accessibilityNodeInfo.setText(qf1Var.getText());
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
            fg2 fg2Var = this.w;
            if (fg2Var != null) {
                fg2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = op1.h(11.0f, fg2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(qm8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(qm8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            vf0 vf0Var = this.x;
            if (vf0Var != null) {
                vf0Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(34.0f), TLObject.FLAG_30));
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
            fwe.x(this, mutate, eve.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, f2i.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(q33.h).start();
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
        qf1 qf1Var = this.c;
        if (z2) {
            qf1Var.setLines(0);
            qf1Var.setMaxLines(0);
            qf1Var.setSingleLine(false);
            qf1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            qf1Var.setLines(1);
            qf1Var.setMaxLines(1);
            qf1Var.setSingleLine(true);
            qf1Var.setEllipsize(TextUtils.TruncateAt.END);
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
        int M = pm.M(i * 40 * (md6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        vf0 vf0Var = this.x;
        if (vf0Var != null) {
            vf0Var.setTranslationX(f);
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
            eg2 eg2Var = this.d;
            fwe.q(eg2Var);
            eg2Var.setTextColor(i);
            return;
        }
        qf1 qf1Var = this.c;
        fwe.q(qf1Var);
        qf1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? eve.e5 : eve.D6;
        if (qf1Var.getLinkTextColors() != null) {
            int defaultColor = qf1Var.getLinkTextColors().getDefaultColor();
            ave aveVar = this.b;
            if (defaultColor == eve.u0(i2, aveVar)) {
                fwe.G(qf1Var, i2, aveVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        md0 md0Var = this.y;
        md0Var.n(tLObject);
        this.x.h(tLObject, md0Var);
        boolean z = tLObject instanceof w8d;
        String r = z ? hif.r((w8d) tLObject) : wu2.p(tLObject);
        if (z && ((w8d) tLObject).id == rd7.w1(yhf.w0).R3) {
            r = md6.M0(2131752397, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            eg2 eg2Var = this.d;
            eg2Var.setText(lw3.m(r, eg2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public gg2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public gg2(int i, ave aveVar, Context context) {
        this(i, 17, aveVar, context, false);
    }
}
