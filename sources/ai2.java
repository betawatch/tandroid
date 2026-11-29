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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ai2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final wqb b;
    public final tf1 c;
    public final yh2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final vh2 r;
    public View s;
    public final zh2 w;
    public final df0 x;
    public final rc0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ai2(Context context, int i, int i2, boolean z, wqb wqbVar) {
        super(context);
        this.b = wqbVar;
        this.E = i;
        this.I = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            yh2 yh2Var = new yh2(this, context, b2);
            this.d = yh2Var;
            op7.i(yh2Var);
            yh2Var.setEllipsizeByGradient(true);
            yh2Var.setRightPadding(hm.L(8.0f));
            yh2Var.getDrawable().r(true, false);
            yh2Var.setTag(Integer.valueOf(brb.v0((i == 1 || i == 5) ? brb.j5 : brb.G6, wqbVar)));
            yh2Var.setTextSize(hm.L(16.0f));
            if (i == 7) {
                yh2Var.setTypeface(hm.o());
            }
            if (i == 3) {
                yh2Var.setGravity(19);
                addView(yh2Var, dve.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                yh2Var.setPadding(0, 0, 0, hm.L(3.0f));
            } else {
                yh2Var.setRightPadding(hm.L(i2));
                yh2Var.setGravity((nd6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = nd6.a0;
                    addView(yh2Var, dve.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = nd6.a0;
                    addView(yh2Var, dve.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = yh2Var;
        } else {
            tf1 tf1Var = new tf1(b, context, this);
            this.c = tf1Var;
            op7.i(tf1Var);
            tf1Var.setTag(Integer.valueOf(brb.v0((i == 1 || i == 5) ? brb.j5 : brb.G6, wqbVar)));
            tf1Var.setTextSize(1, 16.0f);
            tf1Var.setLines(1);
            tf1Var.setMaxLines(1);
            tf1Var.setSingleLine(true);
            tf1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                tf1Var.setTypeface(hm.o());
            }
            if (i == 3) {
                tf1Var.setGravity(19);
                addView(tf1Var, dve.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                tf1Var.setPadding(0, 0, 0, hm.L(3.0f));
            } else {
                tf1Var.setGravity((nd6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = nd6.a0;
                    addView(tf1Var, dve.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = nd6.a0;
                    addView(tf1Var, dve.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = tf1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? brb.m5 : brb.I6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((nd6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            vh2 vh2Var = new vh2(21, wqbVar, context);
            this.r = vh2Var;
            this.h = vh2Var;
            vh2Var.setDrawUnchecked(true);
            vh2Var.a(true, false);
            vh2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = nd6.a0;
            addView(vh2Var, dve.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(wqbVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = nd6.a0;
                addView(checkBoxSquare, dve.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, dve.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = nd6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, dve.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, dve.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            zh2 zh2Var = new zh2(this, context, R.drawable.msg_folders_groups);
            this.w = zh2Var;
            addView(zh2Var, dve.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            zh2 zh2Var2 = new zh2(this, context, 0);
            this.w = zh2Var2;
            addView(zh2Var2, dve.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new rc0((wqb) null);
            df0 df0Var = new df0(context);
            this.x = df0Var;
            df0Var.setRoundRadius(hm.L(17.0f));
            addView(df0Var, dve.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        vh2 vh2Var = this.r;
        return vh2Var != null ? vh2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        vh2 vh2Var = this.r;
        if (vh2Var != null) {
            vh2Var.a(z, z2);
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
                int i = brb.i6;
                wqb wqbVar = this.b;
                hg0 f0 = brb.f0(brb.v0(i, wqbVar), 2, -1);
                wrb M = asb.M(i);
                view2.setBackground(f0);
                asb.j(view2, f0, null, M, wqbVar);
                addView(this.J, dve.e(-1, -1, op7.D1));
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
            addView(view4, dve.e(56, -1, nd6.a0 ? 5 : 3));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            yh2 yh2Var = this.d;
            yh2Var.c(uw3.m(charSequence, yh2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        vh2 vh2Var = this.r;
        if (vh2Var != null) {
            vh2Var.a(z, z3);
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
        this.s.setTranslationX(nd6.a0 ? (view.getRight() - f) - hm.L(20.0f) : view.getLeft() + f + hm.L(4.0f));
    }

    public final void g() {
        boolean z = this.I;
        wqb wqbVar = this.b;
        byte b = this.E;
        if (z) {
            asb.U(this.d, (b == 1 || b == 5) ? brb.j5 : brb.G6, wqbVar);
        } else {
            int i = (b == 1 || b == 5) ? brb.j5 : brb.G6;
            tf1 tf1Var = this.c;
            asb.X(tf1Var, i, wqbVar);
            asb.G(tf1Var, (b == 1 || b == 5) ? brb.k5 : brb.J6, wqbVar);
        }
        asb.X(this.f, (b == 1 || b == 5) ? brb.m5 : brb.I6, wqbVar);
    }

    public jo getAnimatedTextView() {
        return this.d;
    }

    public vh2 getCheckBoxRound() {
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
            int L = hm.L(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.E == 7) {
                L += hm.L(39.0f);
            }
            wqb wqbVar = this.b;
            Paint d = wqbVar != null ? wqbVar.d("paintDivider") : null;
            if (d == null) {
                d = brb.j0;
            }
            Paint paint = d;
            float f = nd6.a0 ? 0.0f : L;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!nd6.a0) {
                L = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - L, getMeasuredHeight() - 1, paint);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        yh2 yh2Var = this.d;
        if (yh2Var != null) {
            accessibilityNodeInfo.setText(yh2Var.getText());
        } else {
            tf1 tf1Var = this.c;
            if (tf1Var != null) {
                accessibilityNodeInfo.setText(tf1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(hm.L(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - hm.L(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(hm.L(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(f), TLObject.FLAG_30));
            setMeasuredDimension(hm.L(29.0f) + view2.getMeasuredWidth(), hm.L(50.0f));
        } else if (this.H) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(50.0f) + (this.G ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - hm.L(a() ? 60.0f : 34.0f);
            if (this.I) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= hm.L(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            zh2 zh2Var = this.w;
            if (zh2Var != null) {
                zh2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = b10.A(11.0f, zh2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(um8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(um8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            df0 df0Var = this.x;
            if (df0Var != null) {
                df0Var.measure(View.MeasureSpec.makeMeasureSpec(hm.L(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(hm.L(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(f2), TLObject.FLAG_30));
        }
        View view3 = this.J;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.J.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.K;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L(16.0f), TLObject.FLAG_30));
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
            asb.x(this, mutate, brb.G6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, dve.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(r53.h).start();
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
        tf1 tf1Var = this.c;
        if (z2) {
            tf1Var.setLines(0);
            tf1Var.setMaxLines(0);
            tf1Var.setSingleLine(false);
            tf1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            tf1Var.setLines(1);
            tf1Var.setMaxLines(1);
            tf1Var.setSingleLine(true);
            tf1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = hm.L(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.G = z;
    }

    public void setPad(int i) {
        int L = hm.L(i * 40 * (nd6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(L);
        }
        float f = L;
        this.e.setTranslationX(f);
        df0 df0Var = this.x;
        if (df0Var != null) {
            df0Var.setTranslationX(f);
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
            yh2 yh2Var = this.d;
            asb.q(yh2Var);
            yh2Var.setTextColor(i);
            return;
        }
        tf1 tf1Var = this.c;
        asb.q(tf1Var);
        tf1Var.setTextColor(i);
        byte b = this.E;
        int i2 = (b == 1 || b == 5) ? brb.k5 : brb.J6;
        if (tf1Var.getLinkTextColors() != null) {
            int defaultColor = tf1Var.getLinkTextColors().getDefaultColor();
            wqb wqbVar = this.b;
            if (defaultColor == brb.v0(i2, wqbVar)) {
                asb.G(tf1Var, i2, wqbVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        rc0 rc0Var = this.y;
        rc0Var.k(tLObject);
        this.x.g(tLObject, rc0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? nec.r((TLRPC.User) tLObject) : rw2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == ye7.t1(aec.t0).M3) {
            r = nd6.M0(2131752403, null);
        }
        if (!this.I) {
            this.c.setText(r);
        } else {
            yh2 yh2Var = this.d;
            yh2Var.setText(uw3.m(r, yh2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public ai2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public ai2(int i, wqb wqbVar, Context context) {
        this(context, i, 17, false, wqbVar);
    }
}
