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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class al2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final krd b;
    public final sh1 c;
    public final yk2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final wk2 r;
    public View s;
    public final zk2 w;
    public final vg0 x;
    public final je0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public al2(int i, int i2, krd krdVar, Context context, boolean z) {
        super(context);
        this.b = krdVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            yk2 yk2Var = new yk2(this, context, b2);
            this.d = yk2Var;
            e38.i(yk2Var);
            yk2Var.setEllipsizeByGradient(true);
            yk2Var.setRightPadding(an.M(8.0f));
            yk2Var.getDrawable().r(true, false);
            yk2Var.setTag(Integer.valueOf(ord.u0((i == 1 || i == 5) ? ord.d5 : ord.A6, krdVar)));
            yk2Var.setTextSize(an.M(16.0f));
            if (i == 7) {
                yk2Var.setTypeface(an.o());
            }
            if (i == 3) {
                yk2Var.setGravity(19);
                addView(yk2Var, tzg.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                yk2Var.setPadding(0, 0, 0, an.M(3.0f));
            } else {
                yk2Var.setRightPadding(an.M(i2));
                yk2Var.setGravity((qo6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = qo6.a0;
                    addView(yk2Var, tzg.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = qo6.a0;
                    addView(yk2Var, tzg.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = yk2Var;
        } else {
            sh1 sh1Var = new sh1(b, context, this);
            this.c = sh1Var;
            e38.i(sh1Var);
            sh1Var.setTag(Integer.valueOf(ord.u0((i == 1 || i == 5) ? ord.d5 : ord.A6, krdVar)));
            sh1Var.setTextSize(1, 16.0f);
            sh1Var.setLines(1);
            sh1Var.setMaxLines(1);
            sh1Var.setSingleLine(true);
            sh1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                sh1Var.setTypeface(an.o());
            }
            if (i == 3) {
                sh1Var.setGravity(19);
                addView(sh1Var, tzg.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                sh1Var.setPadding(0, 0, 0, an.M(3.0f));
            } else {
                sh1Var.setGravity((qo6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = qo6.a0;
                    addView(sh1Var, tzg.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = qo6.a0;
                    addView(sh1Var, tzg.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = sh1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? ord.g5 : ord.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((qo6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, tzg.d(-2, -1.0f, (qo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            wk2 wk2Var = new wk2(21, krdVar, context);
            this.r = wk2Var;
            this.h = wk2Var;
            wk2Var.setDrawUnchecked(true);
            wk2Var.a(true, false);
            wk2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = qo6.a0;
            addView(wk2Var, tzg.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(krdVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = qo6.a0;
                addView(checkBoxSquare, tzg.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, tzg.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = qo6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, tzg.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, tzg.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            zk2 zk2Var = new zk2(this, context, R.drawable.msg_folders_groups);
            this.w = zk2Var;
            addView(zk2Var, tzg.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            zk2 zk2Var2 = new zk2(this, context, 0);
            this.w = zk2Var2;
            addView(zk2Var2, tzg.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new je0((krd) null);
            vg0 vg0Var = new vg0(context);
            this.x = vg0Var;
            vg0Var.setRoundRadius(an.M(17.0f));
            addView(vg0Var, tzg.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        wk2 wk2Var = this.r;
        return wk2Var != null ? wk2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        wk2 wk2Var = this.r;
        if (wk2Var != null) {
            wk2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(t91 t91Var, s sVar) {
        View view = this.M;
        if (t91Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = ord.c6;
                krd krdVar = this.b;
                e4a d0 = ord.d0(ord.u0(i, krdVar), 2, -1);
                msd M = qsd.M(i);
                view2.setBackground(d0);
                qsd.j(view2, d0, null, M, krdVar);
                addView(this.M, tzg.e(-1, -1, e38.D1));
            }
            this.M.setOnClickListener(t91Var);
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
            addView(view4, tzg.e(56, -1, qo6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            yk2 yk2Var = this.d;
            yk2Var.c(p24.m(charSequence, yk2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        wk2 wk2Var = this.r;
        if (wk2Var != null) {
            wk2Var.a(z, z3);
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
        this.s.setTranslationX(qo6.a0 ? (view.getRight() - f) - an.M(20.0f) : view.getLeft() + f + an.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        krd krdVar = this.b;
        byte b = this.H;
        if (z) {
            qsd.U(this.d, (b == 1 || b == 5) ? ord.d5 : ord.A6, krdVar);
        } else {
            int i = (b == 1 || b == 5) ? ord.d5 : ord.A6;
            sh1 sh1Var = this.c;
            qsd.X(sh1Var, i, krdVar);
            qsd.G(sh1Var, (b == 1 || b == 5) ? ord.e5 : ord.D6, krdVar);
        }
        qsd.X(this.f, (b == 1 || b == 5) ? ord.g5 : ord.C6, krdVar);
    }

    public ip getAnimatedTextView() {
        return this.d;
    }

    public wk2 getCheckBoxRound() {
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
            int M = an.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.H == 7) {
                M += an.M(39.0f);
            }
            krd krdVar = this.b;
            Paint c = krdVar != null ? krdVar.c("paintDivider") : null;
            if (c == null) {
                c = ord.h0;
            }
            Paint paint = c;
            float f = qo6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!qo6.a0) {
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
        yk2 yk2Var = this.d;
        if (yk2Var != null) {
            accessibilityNodeInfo.setText(yk2Var.getText());
        } else {
            sh1 sh1Var = this.c;
            if (sh1Var != null) {
                accessibilityNodeInfo.setText(sh1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(an.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - an.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(an.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(f), TLObject.FLAG_30));
            setMeasuredDimension(an.M(29.0f) + view2.getMeasuredWidth(), an.M(50.0f));
        } else if (this.K) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(50.0f) + (this.J ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(a() ? 60.0f : 34.0f);
            if (this.L) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= an.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            zk2 zk2Var = this.w;
            if (zk2Var != null) {
                zk2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = xr1.h(11.0f, zk2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(g19.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(g19.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            vg0 vg0Var = this.x;
            if (vg0Var != null) {
                vg0Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(an.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.M;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.M.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.N;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(an.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(an.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(16.0f), TLObject.FLAG_30));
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
            qsd.x(this, mutate, ord.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, tzg.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(d93.h).start();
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
        sh1 sh1Var = this.c;
        if (z2) {
            sh1Var.setLines(0);
            sh1Var.setMaxLines(0);
            sh1Var.setSingleLine(false);
            sh1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            sh1Var.setLines(1);
            sh1Var.setMaxLines(1);
            sh1Var.setSingleLine(true);
            sh1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = an.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.J = z;
    }

    public void setPad(int i) {
        int M = an.M(i * 40 * (qo6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        vg0 vg0Var = this.x;
        if (vg0Var != null) {
            vg0Var.setTranslationX(f);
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
            yk2 yk2Var = this.d;
            qsd.q(yk2Var);
            yk2Var.setTextColor(i);
            return;
        }
        sh1 sh1Var = this.c;
        qsd.q(sh1Var);
        sh1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? ord.e5 : ord.D6;
        if (sh1Var.getLinkTextColors() != null) {
            int defaultColor = sh1Var.getLinkTextColors().getDefaultColor();
            krd krdVar = this.b;
            if (defaultColor == ord.u0(i2, krdVar)) {
                qsd.G(sh1Var, i2, krdVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        je0 je0Var = this.y;
        je0Var.k(tLObject);
        this.x.g(tLObject, je0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? zfe.r((TLRPC.User) tLObject) : b03.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == kq7.w1(mfe.w0).R3) {
            r = qo6.M0(2131752397, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            yk2 yk2Var = this.d;
            yk2Var.setText(p24.m(r, yk2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public al2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public al2(int i, krd krdVar, Context context) {
        this(i, 17, krdVar, context, false);
    }
}
