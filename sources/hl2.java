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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class hl2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final z6c b;
    public final wh1 c;
    public final fl2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final dl2 r;
    public View s;
    public final gl2 w;
    public final yg0 x;
    public final le0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public hl2(int i, int i2, z6c z6cVar, Context context, boolean z) {
        super(context);
        this.b = z6cVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            fl2 fl2Var = new fl2(this, context, b2);
            this.d = fl2Var;
            v28.i(fl2Var);
            fl2Var.setEllipsizeByGradient(true);
            fl2Var.setRightPadding(cn.M(8.0f));
            fl2Var.getDrawable().r(true, false);
            fl2Var.setTag(Integer.valueOf(d7c.u0((i == 1 || i == 5) ? d7c.d5 : d7c.A6, z6cVar)));
            fl2Var.setTextSize(cn.M(16.0f));
            if (i == 7) {
                fl2Var.setTypeface(cn.o());
            }
            if (i == 3) {
                fl2Var.setGravity(19);
                addView(fl2Var, eff.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                fl2Var.setPadding(0, 0, 0, cn.M(3.0f));
            } else {
                fl2Var.setRightPadding(cn.M(i2));
                fl2Var.setGravity((uo6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = uo6.a0;
                    addView(fl2Var, eff.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = uo6.a0;
                    addView(fl2Var, eff.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = fl2Var;
        } else {
            wh1 wh1Var = new wh1(b, context, this);
            this.c = wh1Var;
            v28.i(wh1Var);
            wh1Var.setTag(Integer.valueOf(d7c.u0((i == 1 || i == 5) ? d7c.d5 : d7c.A6, z6cVar)));
            wh1Var.setTextSize(1, 16.0f);
            wh1Var.setLines(1);
            wh1Var.setMaxLines(1);
            wh1Var.setSingleLine(true);
            wh1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                wh1Var.setTypeface(cn.o());
            }
            if (i == 3) {
                wh1Var.setGravity(19);
                addView(wh1Var, eff.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                wh1Var.setPadding(0, 0, 0, cn.M(3.0f));
            } else {
                wh1Var.setGravity((uo6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = uo6.a0;
                    addView(wh1Var, eff.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = uo6.a0;
                    addView(wh1Var, eff.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = wh1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? d7c.g5 : d7c.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((uo6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, eff.d(-2, -1.0f, (uo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            dl2 dl2Var = new dl2(21, z6cVar, context);
            this.r = dl2Var;
            this.h = dl2Var;
            dl2Var.setDrawUnchecked(true);
            dl2Var.a(true, false);
            dl2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = uo6.a0;
            addView(dl2Var, eff.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(z6cVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = uo6.a0;
                addView(checkBoxSquare, eff.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, eff.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = uo6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, eff.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, eff.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            gl2 gl2Var = new gl2(this, context, R.drawable.msg_folders_groups);
            this.w = gl2Var;
            addView(gl2Var, eff.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            gl2 gl2Var2 = new gl2(this, context, 0);
            this.w = gl2Var2;
            addView(gl2Var2, eff.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new le0((z6c) null);
            yg0 yg0Var = new yg0(context);
            this.x = yg0Var;
            yg0Var.setRoundRadius(cn.M(17.0f));
            addView(yg0Var, eff.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        dl2 dl2Var = this.r;
        return dl2Var != null ? dl2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        dl2 dl2Var = this.r;
        if (dl2Var != null) {
            dl2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(x91 x91Var, s sVar) {
        View view = this.M;
        if (x91Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = d7c.c6;
                z6c z6cVar = this.b;
                k3a d0 = d7c.d0(d7c.u0(i, z6cVar), 2, -1);
                b8c M = f8c.M(i);
                view2.setBackground(d0);
                f8c.j(view2, d0, null, M, z6cVar);
                addView(this.M, eff.e(-1, -1, v28.D1));
            }
            this.M.setOnClickListener(x91Var);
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
            addView(view4, eff.e(56, -1, uo6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            fl2 fl2Var = this.d;
            fl2Var.c(s24.m(charSequence, fl2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        dl2 dl2Var = this.r;
        if (dl2Var != null) {
            dl2Var.a(z, z3);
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
        this.s.setTranslationX(uo6.a0 ? (view.getRight() - f) - cn.M(20.0f) : view.getLeft() + f + cn.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        z6c z6cVar = this.b;
        byte b = this.H;
        if (z) {
            f8c.U(this.d, (b == 1 || b == 5) ? d7c.d5 : d7c.A6, z6cVar);
        } else {
            int i = (b == 1 || b == 5) ? d7c.d5 : d7c.A6;
            wh1 wh1Var = this.c;
            f8c.X(wh1Var, i, z6cVar);
            f8c.G(wh1Var, (b == 1 || b == 5) ? d7c.e5 : d7c.D6, z6cVar);
        }
        f8c.X(this.f, (b == 1 || b == 5) ? d7c.g5 : d7c.C6, z6cVar);
    }

    public kp getAnimatedTextView() {
        return this.d;
    }

    public dl2 getCheckBoxRound() {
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
            int M = cn.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += cn.M(39.0f);
            }
            z6c z6cVar = this.b;
            Paint c = z6cVar != null ? z6cVar.c("paintDivider") : null;
            if (c == null) {
                c = d7c.h0;
            }
            Paint paint = c;
            float f = uo6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!uo6.a0) {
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
        fl2 fl2Var = this.d;
        if (fl2Var != null) {
            accessibilityNodeInfo.setText(fl2Var.getText());
        } else {
            wh1 wh1Var = this.c;
            if (wh1Var != null) {
                accessibilityNodeInfo.setText(wh1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(cn.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - cn.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(cn.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(f), TLObject.FLAG_30));
            setMeasuredDimension(cn.M(29.0f) + view2.getMeasuredWidth(), cn.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cn.M(a() ? 60.0f : 34.0f);
            if (this.L) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= cn.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            gl2 gl2Var = this.w;
            if (gl2Var != null) {
                gl2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = bs1.h(11.0f, gl2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(k09.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(k09.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            yg0 yg0Var = this.x;
            if (yg0Var != null) {
                yg0Var.measure(View.MeasureSpec.makeMeasureSpec(cn.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(cn.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(16.0f), TLObject.FLAG_30));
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
            f8c.x(this, mutate, d7c.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, eff.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(k93.h).start();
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
        wh1 wh1Var = this.c;
        if (z2) {
            wh1Var.setLines(0);
            wh1Var.setMaxLines(0);
            wh1Var.setSingleLine(false);
            wh1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            wh1Var.setLines(1);
            wh1Var.setMaxLines(1);
            wh1Var.setSingleLine(true);
            wh1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = cn.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.J = z;
    }

    public void setPad(int i) {
        int M = cn.M(i * 40 * (uo6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        yg0 yg0Var = this.x;
        if (yg0Var != null) {
            yg0Var.setTranslationX(f);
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
            fl2 fl2Var = this.d;
            f8c.q(fl2Var);
            fl2Var.setTextColor(i);
            return;
        }
        wh1 wh1Var = this.c;
        f8c.q(wh1Var);
        wh1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? d7c.e5 : d7c.D6;
        if (wh1Var.getLinkTextColors() != null) {
            int defaultColor = wh1Var.getLinkTextColors().getDefaultColor();
            z6c z6cVar = this.b;
            if (defaultColor == d7c.u0(i2, z6cVar)) {
                f8c.G(wh1Var, i2, z6cVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        le0 le0Var = this.y;
        le0Var.k(tLObject);
        this.x.g(tLObject, le0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? lvc.r((TLRPC.User) tLObject) : h03.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == cq7.w1(yuc.w0).R3) {
            r = uo6.M0(2131752397, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            fl2 fl2Var = this.d;
            fl2Var.setText(s24.m(r, fl2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public hl2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public hl2(int i, z6c z6cVar, Context context) {
        this(i, 17, z6cVar, context, false);
    }
}
