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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class jl2 extends FrameLayout {
    public final byte H;
    public final byte I;
    public boolean J;
    public boolean K;
    public final boolean L;
    public View M;
    public View N;
    public int a;
    public final h8c b;
    public final yh1 c;
    public final hl2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final fl2 r;
    public View s;
    public final il2 w;
    public final yg0 x;
    public final le0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public jl2(int i, int i2, h8c h8cVar, Context context, boolean z) {
        super(context);
        this.b = h8cVar;
        this.H = i;
        this.L = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            hl2 hl2Var = new hl2(this, context, b2);
            this.d = hl2Var;
            j38.i(hl2Var);
            hl2Var.setEllipsizeByGradient(true);
            hl2Var.setRightPadding(cn.M(8.0f));
            hl2Var.getDrawable().r(true, false);
            hl2Var.setTag(Integer.valueOf(l8c.u0((i == 1 || i == 5) ? l8c.d5 : l8c.A6, h8cVar)));
            hl2Var.setTextSize(cn.M(16.0f));
            if (i == 7) {
                hl2Var.setTypeface(cn.o());
            }
            if (i == 3) {
                hl2Var.setGravity(19);
                addView(hl2Var, mgf.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                hl2Var.setPadding(0, 0, 0, cn.M(3.0f));
            } else {
                hl2Var.setRightPadding(cn.M(i2));
                hl2Var.setGravity((xo6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = xo6.a0;
                    addView(hl2Var, mgf.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = xo6.a0;
                    addView(hl2Var, mgf.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = hl2Var;
        } else {
            yh1 yh1Var = new yh1(b, context, this);
            this.c = yh1Var;
            j38.i(yh1Var);
            yh1Var.setTag(Integer.valueOf(l8c.u0((i == 1 || i == 5) ? l8c.d5 : l8c.A6, h8cVar)));
            yh1Var.setTextSize(1, 16.0f);
            yh1Var.setLines(1);
            yh1Var.setMaxLines(1);
            yh1Var.setSingleLine(true);
            yh1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                yh1Var.setTypeface(cn.o());
            }
            if (i == 3) {
                yh1Var.setGravity(19);
                addView(yh1Var, mgf.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                yh1Var.setPadding(0, 0, 0, cn.M(3.0f));
            } else {
                yh1Var.setGravity((xo6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = xo6.a0;
                    addView(yh1Var, mgf.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = xo6.a0;
                    addView(yh1Var, mgf.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = yh1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? l8c.g5 : l8c.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((xo6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, mgf.d(-2, -1.0f, (xo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            fl2 fl2Var = new fl2(21, h8cVar, context);
            this.r = fl2Var;
            this.h = fl2Var;
            fl2Var.setDrawUnchecked(true);
            fl2Var.a(true, false);
            fl2Var.setDrawBackgroundAsArc(10);
            this.I = (byte) 21;
            boolean z7 = xo6.a0;
            addView(fl2Var, mgf.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(h8cVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.I = (byte) 18;
            if (i == 5) {
                boolean z8 = xo6.a0;
                addView(checkBoxSquare, mgf.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, mgf.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = xo6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, mgf.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, mgf.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            il2 il2Var = new il2(this, context, R.drawable.msg_folders_groups);
            this.w = il2Var;
            addView(il2Var, mgf.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            il2 il2Var2 = new il2(this, context, 0);
            this.w = il2Var2;
            addView(il2Var2, mgf.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new le0((h8c) null);
            yg0 yg0Var = new yg0(context);
            this.x = yg0Var;
            yg0Var.setRoundRadius(cn.M(17.0f));
            addView(yg0Var, mgf.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.H;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        fl2 fl2Var = this.r;
        return fl2Var != null ? fl2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        fl2 fl2Var = this.r;
        if (fl2Var != null) {
            fl2Var.a(z, z2);
        } else {
            this.n.a(z, z2);
        }
    }

    public final void d(z91 z91Var, s sVar) {
        View view = this.M;
        if (z91Var != null) {
            if (view == null) {
                View view2 = new View(getContext());
                this.M = view2;
                int i = l8c.c6;
                h8c h8cVar = this.b;
                l4a d0 = l8c.d0(l8c.u0(i, h8cVar), 2, -1);
                j9c M = n9c.M(i);
                view2.setBackground(d0);
                n9c.j(view2, d0, null, M, h8cVar);
                addView(this.M, mgf.e(-1, -1, j38.D1));
            }
            this.M.setOnClickListener(z91Var);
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
            addView(view4, mgf.e(56, -1, xo6.a0 ? 5 : 3));
        }
        this.N.setOnClickListener(sVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.L) {
            hl2 hl2Var = this.d;
            hl2Var.c(u24.m(charSequence, hl2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        fl2 fl2Var = this.r;
        if (fl2Var != null) {
            fl2Var.a(z, z3);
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
        this.s.setTranslationX(xo6.a0 ? (view.getRight() - f) - cn.M(20.0f) : view.getLeft() + f + cn.M(4.0f));
    }

    public final void g() {
        boolean z = this.L;
        h8c h8cVar = this.b;
        byte b = this.H;
        if (z) {
            n9c.U(this.d, (b == 1 || b == 5) ? l8c.d5 : l8c.A6, h8cVar);
        } else {
            int i = (b == 1 || b == 5) ? l8c.d5 : l8c.A6;
            yh1 yh1Var = this.c;
            n9c.X(yh1Var, i, h8cVar);
            n9c.G(yh1Var, (b == 1 || b == 5) ? l8c.e5 : l8c.D6, h8cVar);
        }
        n9c.X(this.f, (b == 1 || b == 5) ? l8c.g5 : l8c.C6, h8cVar);
    }

    public kp getAnimatedTextView() {
        return this.d;
    }

    public fl2 getCheckBoxRound() {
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
            h8c h8cVar = this.b;
            Paint c = h8cVar != null ? h8cVar.c("paintDivider") : null;
            if (c == null) {
                c = l8c.h0;
            }
            Paint paint = c;
            float f = xo6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!xo6.a0) {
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
        hl2 hl2Var = this.d;
        if (hl2Var != null) {
            accessibilityNodeInfo.setText(hl2Var.getText());
        } else {
            yh1 yh1Var = this.c;
            if (yh1Var != null) {
                accessibilityNodeInfo.setText(yh1Var.getText());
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
            il2 il2Var = this.w;
            if (il2Var != null) {
                il2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = ds1.h(11.0f, il2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(j19.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(j19.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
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
            n9c.x(this, mutate, l8c.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, mgf.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(m93.h).start();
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
        yh1 yh1Var = this.c;
        if (z2) {
            yh1Var.setLines(0);
            yh1Var.setMaxLines(0);
            yh1Var.setSingleLine(false);
            yh1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            yh1Var.setLines(1);
            yh1Var.setMaxLines(1);
            yh1Var.setSingleLine(true);
            yh1Var.setEllipsize(TextUtils.TruncateAt.END);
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
        int M = cn.M(i * 40 * (xo6.a0 ? -1 : 1));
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
            hl2 hl2Var = this.d;
            n9c.q(hl2Var);
            hl2Var.setTextColor(i);
            return;
        }
        yh1 yh1Var = this.c;
        n9c.q(yh1Var);
        yh1Var.setTextColor(i);
        byte b = this.H;
        int i2 = (b == 1 || b == 5) ? l8c.e5 : l8c.D6;
        if (yh1Var.getLinkTextColors() != null) {
            int defaultColor = yh1Var.getLinkTextColors().getDefaultColor();
            h8c h8cVar = this.b;
            if (defaultColor == l8c.u0(i2, h8cVar)) {
                n9c.G(yh1Var, i2, h8cVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        le0 le0Var = this.y;
        le0Var.k(tLObject);
        this.x.g(tLObject, le0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? uwc.r((TLRPC.User) tLObject) : j03.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == pq7.v1(hwc.w0).R3) {
            r = xo6.M0(2131752397, null);
        }
        if (!this.L) {
            this.c.setText(r);
        } else {
            hl2 hl2Var = this.d;
            hl2Var.setText(u24.m(r, hl2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public jl2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public jl2(int i, h8c h8cVar, Context context) {
        this(i, 17, h8cVar, context, false);
    }
}
