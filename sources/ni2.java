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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ni2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final wie b;
    public final kg1 c;
    public final li2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final ji2 r;
    public View s;
    public final mi2 w;
    public final cg0 x;
    public final sd0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ni2(int i, int i2, wie wieVar, Context context, boolean z) {
        super(context);
        this.b = wieVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            li2 li2Var = new li2(this, context, b2);
            this.d = li2Var;
            yv7.i(li2Var);
            li2Var.setEllipsizeByGradient(true);
            li2Var.setRightPadding(nm.M(8.0f));
            li2Var.getDrawable().r(true, false);
            li2Var.setTag(Integer.valueOf(aje.u0((i == 1 || i == 5) ? aje.d5 : aje.A6, wieVar)));
            li2Var.setTextSize(nm.M(16.0f));
            if (i == 7) {
                li2Var.setTypeface(nm.o());
            }
            if (i == 3) {
                li2Var.setGravity(19);
                addView(li2Var, nqh.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                li2Var.setPadding(0, 0, 0, nm.M(3.0f));
            } else {
                li2Var.setRightPadding(nm.M(i2));
                li2Var.setGravity((ki6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = ki6.a0;
                    addView(li2Var, nqh.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = ki6.a0;
                    addView(li2Var, nqh.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = li2Var;
        } else {
            kg1 kg1Var = new kg1(b, context, this);
            this.c = kg1Var;
            yv7.i(kg1Var);
            kg1Var.setTag(Integer.valueOf(aje.u0((i == 1 || i == 5) ? aje.d5 : aje.A6, wieVar)));
            kg1Var.setTextSize(1, 16.0f);
            kg1Var.setLines(1);
            kg1Var.setMaxLines(1);
            kg1Var.setSingleLine(true);
            kg1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                kg1Var.setTypeface(nm.o());
            }
            if (i == 3) {
                kg1Var.setGravity(19);
                addView(kg1Var, nqh.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                kg1Var.setPadding(0, 0, 0, nm.M(3.0f));
            } else {
                kg1Var.setGravity((ki6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = ki6.a0;
                    addView(kg1Var, nqh.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = ki6.a0;
                    addView(kg1Var, nqh.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = kg1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? aje.g5 : aje.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((ki6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, nqh.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            ji2 ji2Var = new ji2(21, wieVar, context);
            this.r = ji2Var;
            this.h = ji2Var;
            ji2Var.setDrawUnchecked(true);
            ji2Var.a(true, false);
            ji2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = ki6.a0;
            addView(ji2Var, nqh.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(wieVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = ki6.a0;
                addView(checkBoxSquare, nqh.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, nqh.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = ki6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, nqh.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, nqh.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            mi2 mi2Var = new mi2(this, context, R.drawable.msg_folders_groups);
            this.w = mi2Var;
            addView(mi2Var, nqh.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            mi2 mi2Var2 = new mi2(this, context, 0);
            this.w = mi2Var2;
            addView(mi2Var2, nqh.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new sd0((wie) null);
            cg0 cg0Var = new cg0(context);
            this.x = cg0Var;
            cg0Var.setRoundRadius(nm.M(17.0f));
            addView(cg0Var, nqh.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        ji2 ji2Var = this.r;
        return ji2Var != null ? ji2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        ji2 ji2Var = this.r;
        if (ji2Var != null) {
            ji2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(o81 o81Var, s sVar) {
        View view = this.M;
        if (o81Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = aje.c6;
                wie wieVar = this.b;
                wu9 d0 = aje.d0(aje.u0(i, wieVar), 2, -1);
                yje M = cke.M(i);
                view2.setBackground(d0);
                cke.j(view2, d0, null, M, wieVar);
                addView(this.M, nqh.e(-1, -1, yv7.D1));
            }
            this.M.setOnClickListener(o81Var);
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
            addView(view4, nqh.e(56, -1, ki6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            li2 li2Var = this.d;
            li2Var.c(nz3.m(charSequence, li2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        ji2 ji2Var = this.r;
        if (ji2Var != null) {
            ji2Var.a(z, z3);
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
        this.s.setTranslationX(ki6.a0 ? (view.getRight() - f) - nm.M(20.0f) : view.getLeft() + f + nm.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        wie wieVar = this.b;
        byte b = this.H;
        if (z) {
            cke.U(this.d, (b == 1 || b == 5) ? aje.d5 : aje.A6, wieVar);
        } else {
            int i = (b == 1 || b == 5) ? aje.d5 : aje.A6;
            kg1 kg1Var = this.c;
            cke.X(kg1Var, i, wieVar);
            cke.G(kg1Var, (b == 1 || b == 5) ? aje.e5 : aje.D6, wieVar);
        }
        cke.X(this.f, (b == 1 || b == 5) ? aje.g5 : aje.C6, wieVar);
    }

    public vo getAnimatedTextView() {
        return this.d;
    }

    public ji2 getCheckBoxRound() {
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
            wie wieVar = this.b;
            Paint c = wieVar != null ? wieVar.c("paintDivider") : null;
            if (c == null) {
                c = aje.h0;
            }
            Paint paint = c;
            float f = ki6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!ki6.a0) {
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
        li2 li2Var = this.d;
        if (li2Var != null) {
            accessibilityNodeInfo.setText(li2Var.getText());
        } else {
            kg1 kg1Var = this.c;
            if (kg1Var != null) {
                accessibilityNodeInfo.setText(kg1Var.getText());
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
            mi2 mi2Var = this.w;
            if (mi2Var != null) {
                mi2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = mq1.h(11.0f, mi2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(vs8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(vs8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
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
            cke.x(this, mutate, aje.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, nqh.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(h63.h).start();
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
        kg1 kg1Var = this.c;
        if (z2) {
            kg1Var.setLines(0);
            kg1Var.setMaxLines(0);
            kg1Var.setSingleLine(false);
            kg1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            kg1Var.setLines(1);
            kg1Var.setMaxLines(1);
            kg1Var.setSingleLine(true);
            kg1Var.setEllipsize(TextUtils.TruncateAt.END);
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
        int M = nm.M(i * 40 * (ki6.a0 ? -1 : 1));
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
            li2 li2Var = this.d;
            cke.q(li2Var);
            li2Var.setTextColor(i);
            return;
        }
        kg1 kg1Var = this.c;
        cke.q(kg1Var);
        kg1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? aje.e5 : aje.D6;
        if (kg1Var.getLinkTextColors() != null) {
            int defaultColor = kg1Var.getLinkTextColors().getDefaultColor();
            wie wieVar = this.b;
            if (defaultColor == aje.u0(i2, wieVar)) {
                cke.G(kg1Var, i2, wieVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        sd0 sd0Var = this.y;
        sd0Var.n(tLObject);
        this.x.g(tLObject, sd0Var);
        boolean z = tLObject instanceof qzc;
        String r = z ? n6f.r((qzc) tLObject) : hx2.p(tLObject);
        if (z && ((qzc) tLObject).id == gj7.w1(b6f.w0).R3) {
            r = ki6.M0(2131752397, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            li2 li2Var = this.d;
            li2Var.setText(nz3.m(r, li2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public ni2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public ni2(int i, wie wieVar, Context context) {
        this(i, 17, wieVar, context, false);
    }
}
