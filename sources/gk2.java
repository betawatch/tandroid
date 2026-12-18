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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class gk2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final f6c b;
    public final ah1 c;
    public final ek2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final ck2 r;
    public View s;
    public final fk2 w;
    public final xf0 x;
    public final ld0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public gk2(Context context, int i, int i2, boolean z, f6c f6cVar) {
        super(context);
        this.b = f6cVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            ek2 ek2Var = new ek2(this, context, b2);
            this.d = ek2Var;
            v18.i(ek2Var);
            ek2Var.setEllipsizeByGradient(true);
            ek2Var.setRightPadding(cm.M(8.0f));
            ek2Var.getDrawable().r(true, false);
            ek2Var.setTag(Integer.valueOf(j6c.u0((i == 1 || i == 5) ? j6c.d5 : j6c.A6, f6cVar)));
            ek2Var.setTextSize(cm.M(16.0f));
            if (i == 7) {
                ek2Var.setTypeface(cm.o());
            }
            if (i == 3) {
                ek2Var.setGravity(19);
                addView(ek2Var, zdf.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                ek2Var.setPadding(0, 0, 0, cm.M(3.0f));
            } else {
                ek2Var.setRightPadding(cm.M(i2));
                ek2Var.setGravity((on6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = on6.a0;
                    addView(ek2Var, zdf.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = on6.a0;
                    addView(ek2Var, zdf.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = ek2Var;
        } else {
            ah1 ah1Var = new ah1(b, context, this);
            this.c = ah1Var;
            v18.i(ah1Var);
            ah1Var.setTag(Integer.valueOf(j6c.u0((i == 1 || i == 5) ? j6c.d5 : j6c.A6, f6cVar)));
            ah1Var.setTextSize(1, 16.0f);
            ah1Var.setLines(1);
            ah1Var.setMaxLines(1);
            ah1Var.setSingleLine(true);
            ah1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                ah1Var.setTypeface(cm.o());
            }
            if (i == 3) {
                ah1Var.setGravity(19);
                addView(ah1Var, zdf.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                ah1Var.setPadding(0, 0, 0, cm.M(3.0f));
            } else {
                ah1Var.setGravity((on6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = on6.a0;
                    addView(ah1Var, zdf.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = on6.a0;
                    addView(ah1Var, zdf.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = ah1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? j6c.g5 : j6c.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((on6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, zdf.d(-2, -1.0f, (on6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            ck2 ck2Var = new ck2(21, f6cVar, context);
            this.r = ck2Var;
            this.h = ck2Var;
            ck2Var.setDrawUnchecked(true);
            ck2Var.a(true, false);
            ck2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = on6.a0;
            addView(ck2Var, zdf.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(f6cVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = on6.a0;
                addView(checkBoxSquare, zdf.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, zdf.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = on6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, zdf.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, zdf.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            fk2 fk2Var = new fk2(this, context, R.drawable.msg_folders_groups);
            this.w = fk2Var;
            addView(fk2Var, zdf.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            fk2 fk2Var2 = new fk2(this, context, 0);
            this.w = fk2Var2;
            addView(fk2Var2, zdf.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new ld0((f6c) null);
            xf0 xf0Var = new xf0(context);
            this.x = xf0Var;
            xf0Var.setRoundRadius(cm.M(17.0f));
            addView(xf0Var, zdf.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        ck2 ck2Var = this.r;
        return ck2Var != null ? ck2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        ck2 ck2Var = this.r;
        if (ck2Var != null) {
            ck2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(j1 j1Var, s sVar) {
        View view = this.M;
        if (j1Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = j6c.c6;
                f6c f6cVar = this.b;
                w2a c0 = j6c.c0(j6c.u0(i, f6cVar), 2, -1);
                i7c M = m7c.M(i);
                view2.setBackground(c0);
                m7c.j(view2, c0, null, M, f6cVar);
                addView(this.M, zdf.e(-1, -1, v18.D1));
            }
            this.M.setOnClickListener(j1Var);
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
            addView(view4, zdf.e(56, -1, on6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            ek2 ek2Var = this.d;
            ek2Var.c(m14.m(charSequence, ek2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        ck2 ck2Var = this.r;
        if (ck2Var != null) {
            ck2Var.a(z, z3);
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
        this.s.setTranslationX(on6.a0 ? (view.getRight() - f) - cm.M(20.0f) : view.getLeft() + f + cm.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        f6c f6cVar = this.b;
        byte b = this.H;
        if (z) {
            m7c.U(this.d, (b == 1 || b == 5) ? j6c.d5 : j6c.A6, f6cVar);
        } else {
            int i = (b == 1 || b == 5) ? j6c.d5 : j6c.A6;
            ah1 ah1Var = this.c;
            m7c.X(ah1Var, i, f6cVar);
            m7c.G(ah1Var, (b == 1 || b == 5) ? j6c.e5 : j6c.D6, f6cVar);
        }
        m7c.X(this.f, (b == 1 || b == 5) ? j6c.g5 : j6c.C6, f6cVar);
    }

    public ko getAnimatedTextView() {
        return this.d;
    }

    public ck2 getCheckBoxRound() {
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
            int M = cm.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += cm.M(39.0f);
            }
            f6c f6cVar = this.b;
            Paint c = f6cVar != null ? f6cVar.c("paintDivider") : null;
            if (c == null) {
                c = j6c.h0;
            }
            Paint paint = c;
            float f = on6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!on6.a0) {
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
        ek2 ek2Var = this.d;
        if (ek2Var != null) {
            accessibilityNodeInfo.setText(ek2Var.getText());
        } else {
            ah1 ah1Var = this.c;
            if (ah1Var != null) {
                accessibilityNodeInfo.setText(ah1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(cm.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - cm.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(cm.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(f), TLObject.FLAG_30));
            setMeasuredDimension(cm.M(29.0f) + view2.getMeasuredWidth(), cm.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cm.M(a() ? 60.0f : 34.0f);
            if (this.L) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= cm.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            fk2 fk2Var = this.w;
            if (fk2Var != null) {
                fk2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = fr1.h(11.0f, fk2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(wz8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(wz8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            xf0 xf0Var = this.x;
            if (xf0Var != null) {
                xf0Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(cm.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(cm.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(cm.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(16.0f), TLObject.FLAG_30));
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
            m7c.x(this, mutate, j6c.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, zdf.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(i83.h).start();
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
        ah1 ah1Var = this.c;
        if (z2) {
            ah1Var.setLines(0);
            ah1Var.setMaxLines(0);
            ah1Var.setSingleLine(false);
            ah1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            ah1Var.setLines(1);
            ah1Var.setMaxLines(1);
            ah1Var.setSingleLine(true);
            ah1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = cm.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.J = z;
    }

    public void setPad(int i) {
        int M = cm.M(i * 40 * (on6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        xf0 xf0Var = this.x;
        if (xf0Var != null) {
            xf0Var.setTranslationX(f);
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
            ek2 ek2Var = this.d;
            m7c.q(ek2Var);
            ek2Var.setTextColor(i);
            return;
        }
        ah1 ah1Var = this.c;
        m7c.q(ah1Var);
        ah1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? j6c.e5 : j6c.D6;
        if (ah1Var.getLinkTextColors() != null) {
            int defaultColor = ah1Var.getLinkTextColors().getDefaultColor();
            f6c f6cVar = this.b;
            if (defaultColor == j6c.u0(i2, f6cVar)) {
                m7c.G(ah1Var, i2, f6cVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        ld0 ld0Var = this.y;
        ld0Var.k(tLObject);
        this.x.g(tLObject, ld0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? muc.r((TLRPC.User) tLObject) : gz2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == ep7.s1(ztc.w0).R3) {
            r = on6.M0(2131752429, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            ek2 ek2Var = this.d;
            ek2Var.setText(m14.m(r, ek2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public gk2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public gk2(int i, f6c f6cVar, Context context) {
        this(context, i, 17, false, f6cVar);
    }
}
