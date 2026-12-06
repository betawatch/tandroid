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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ni2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final nvb b;
    public final ag1 c;
    public final li2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final ii2 r;
    public View s;
    public final mi2 w;
    public final gf0 x;
    public final uc0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ni2(Context context, int i, int i2, boolean z, nvb nvbVar) {
        super(context);
        this.b = nvbVar;
        this.E = i;
        this.I = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            li2 li2Var = new li2(this, context, b2);
            this.d = li2Var;
            yt7.i(li2Var);
            li2Var.setEllipsizeByGradient(true);
            li2Var.setRightPadding(ul.M(8.0f));
            li2Var.getDrawable().r(true, false);
            li2Var.setTag(Integer.valueOf(svb.w0((i == 1 || i == 5) ? svb.j5 : svb.G6, nvbVar)));
            li2Var.setTextSize(ul.M(16.0f));
            if (i == 7) {
                li2Var.setTypeface(ul.o());
            }
            if (i == 3) {
                li2Var.setGravity(19);
                addView(li2Var, n0f.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                li2Var.setPadding(0, 0, 0, ul.M(3.0f));
            } else {
                li2Var.setRightPadding(ul.M(i2));
                li2Var.setGravity((fg6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = fg6.a0;
                    addView(li2Var, n0f.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = fg6.a0;
                    addView(li2Var, n0f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = li2Var;
        } else {
            ag1 ag1Var = new ag1(b, context, this);
            this.c = ag1Var;
            yt7.i(ag1Var);
            ag1Var.setTag(Integer.valueOf(svb.w0((i == 1 || i == 5) ? svb.j5 : svb.G6, nvbVar)));
            ag1Var.setTextSize(1, 16.0f);
            ag1Var.setLines(1);
            ag1Var.setMaxLines(1);
            ag1Var.setSingleLine(true);
            ag1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                ag1Var.setTypeface(ul.o());
            }
            if (i == 3) {
                ag1Var.setGravity(19);
                addView(ag1Var, n0f.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                ag1Var.setPadding(0, 0, 0, ul.M(3.0f));
            } else {
                ag1Var.setGravity((fg6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = fg6.a0;
                    addView(ag1Var, n0f.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = fg6.a0;
                    addView(ag1Var, n0f.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = ag1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? svb.m5 : svb.I6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((fg6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            ii2 ii2Var = new ii2(21, nvbVar, context);
            this.r = ii2Var;
            this.h = ii2Var;
            ii2Var.setDrawUnchecked(true);
            ii2Var.a(true, false);
            ii2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = fg6.a0;
            addView(ii2Var, n0f.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(nvbVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = fg6.a0;
                addView(checkBoxSquare, n0f.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, n0f.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = fg6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, n0f.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, n0f.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            mi2 mi2Var = new mi2(this, context, R.drawable.msg_folders_groups);
            this.w = mi2Var;
            addView(mi2Var, n0f.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            mi2 mi2Var2 = new mi2(this, context, 0);
            this.w = mi2Var2;
            addView(mi2Var2, n0f.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new uc0((nvb) null);
            gf0 gf0Var = new gf0(context);
            this.x = gf0Var;
            gf0Var.setRoundRadius(ul.M(17.0f));
            addView(gf0Var, n0f.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        ii2 ii2Var = this.r;
        return ii2Var != null ? ii2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        ii2 ii2Var = this.r;
        if (ii2Var != null) {
            ii2Var.a(z, z2);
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
                int i = svb.i6;
                nvb nvbVar = this.b;
                kg0 f0 = svb.f0(svb.w0(i, nvbVar), 2, -1);
                mwb M = qwb.M(i);
                view2.setBackground(f0);
                qwb.j(view2, f0, null, M, nvbVar);
                addView(this.J, n0f.e(-1, -1, yt7.D1));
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
            addView(view4, n0f.e(56, -1, fg6.a0 ? 5 : 3));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            li2 li2Var = this.d;
            li2Var.c(yx3.m(charSequence, li2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        ii2 ii2Var = this.r;
        if (ii2Var != null) {
            ii2Var.a(z, z3);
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
        this.s.setTranslationX(fg6.a0 ? (view.getRight() - f) - ul.M(20.0f) : view.getLeft() + f + ul.M(4.0f));
    }

    public final void g() {
        boolean z = this.I;
        nvb nvbVar = this.b;
        byte b = this.E;
        if (z) {
            qwb.U(this.d, (b == 1 || b == 5) ? svb.j5 : svb.G6, nvbVar);
        } else {
            int i = (b == 1 || b == 5) ? svb.j5 : svb.G6;
            ag1 ag1Var = this.c;
            qwb.X(ag1Var, i, nvbVar);
            qwb.G(ag1Var, (b == 1 || b == 5) ? svb.k5 : svb.J6, nvbVar);
        }
        qwb.X(this.f, (b == 1 || b == 5) ? svb.m5 : svb.I6, nvbVar);
    }

    public ao getAnimatedTextView() {
        return this.d;
    }

    public ii2 getCheckBoxRound() {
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
            int M = ul.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.E == 7) {
                M += ul.M(39.0f);
            }
            nvb nvbVar = this.b;
            Paint e = nvbVar != null ? nvbVar.e("paintDivider") : null;
            if (e == null) {
                e = svb.j0;
            }
            Paint paint = e;
            float f = fg6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!fg6.a0) {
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
            ag1 ag1Var = this.c;
            if (ag1Var != null) {
                accessibilityNodeInfo.setText(ag1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(ul.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - ul.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(ul.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(f), TLObject.FLAG_30));
            setMeasuredDimension(ul.M(29.0f) + view2.getMeasuredWidth(), ul.M(50.0f));
        } else if (this.H) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(50.0f) + (this.G ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - ul.M(a() ? 60.0f : 34.0f);
            if (this.I) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= ul.M(34.0f);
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
                measuredWidth2 = f10.A(11.0f, mi2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(er8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(er8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            gf0 gf0Var = this.x;
            if (gf0Var != null) {
                gf0Var.measure(View.MeasureSpec.makeMeasureSpec(ul.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(ul.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.J;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.J.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.K;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(ul.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(16.0f), TLObject.FLAG_30));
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
            qwb.x(this, mutate, svb.G6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, n0f.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(n63.h).start();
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
        ag1 ag1Var = this.c;
        if (z2) {
            ag1Var.setLines(0);
            ag1Var.setMaxLines(0);
            ag1Var.setSingleLine(false);
            ag1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            ag1Var.setLines(1);
            ag1Var.setMaxLines(1);
            ag1Var.setSingleLine(true);
            ag1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = ul.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.G = z;
    }

    public void setPad(int i) {
        int M = ul.M(i * 40 * (fg6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        gf0 gf0Var = this.x;
        if (gf0Var != null) {
            gf0Var.setTranslationX(f);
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
            li2 li2Var = this.d;
            qwb.q(li2Var);
            li2Var.setTextColor(i);
            return;
        }
        ag1 ag1Var = this.c;
        qwb.q(ag1Var);
        ag1Var.setTextColor(i);
        byte b = this.E;
        int i2 = (b == 1 || b == 5) ? svb.k5 : svb.J6;
        if (ag1Var.getLinkTextColors() != null) {
            int defaultColor = ag1Var.getLinkTextColors().getDefaultColor();
            nvb nvbVar = this.b;
            if (defaultColor == svb.w0(i2, nvbVar)) {
                qwb.G(ag1Var, i2, nvbVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        uc0 uc0Var = this.y;
        uc0Var.k(tLObject);
        this.x.g(tLObject, uc0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? ijc.r((TLRPC.User) tLObject) : nx2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == qh7.s1(uic.t0).O3) {
            r = fg6.M0(2131752428, null);
        }
        if (!this.I) {
            this.c.setText(r);
        } else {
            li2 li2Var = this.d;
            li2Var.setText(yx3.m(r, li2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public ni2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public ni2(int i, nvb nvbVar, Context context) {
        this(context, i, 17, false, nvbVar);
    }
}
