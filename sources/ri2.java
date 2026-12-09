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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ri2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final iwb b;
    public final eg1 c;
    public final pi2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final mi2 r;
    public View s;
    public final qi2 w;
    public final lf0 x;
    public final zc0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public ri2(Context context, int i, int i2, boolean z, iwb iwbVar) {
        super(context);
        this.b = iwbVar;
        this.E = i;
        this.I = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            pi2 pi2Var = new pi2(this, context, b2);
            this.d = pi2Var;
            dv7.i(pi2Var);
            pi2Var.setEllipsizeByGradient(true);
            pi2Var.setRightPadding(bm.M(8.0f));
            pi2Var.getDrawable().r(true, false);
            pi2Var.setTag(Integer.valueOf(nwb.w0((i == 1 || i == 5) ? nwb.j5 : nwb.G6, iwbVar)));
            pi2Var.setTextSize(bm.M(16.0f));
            if (i == 7) {
                pi2Var.setTypeface(bm.o());
            }
            if (i == 3) {
                pi2Var.setGravity(19);
                addView(pi2Var, k1f.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                pi2Var.setPadding(0, 0, 0, bm.M(3.0f));
            } else {
                pi2Var.setRightPadding(bm.M(i2));
                pi2Var.setGravity((kh6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = kh6.a0;
                    addView(pi2Var, k1f.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = kh6.a0;
                    addView(pi2Var, k1f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = pi2Var;
        } else {
            eg1 eg1Var = new eg1(b, context, this);
            this.c = eg1Var;
            dv7.i(eg1Var);
            eg1Var.setTag(Integer.valueOf(nwb.w0((i == 1 || i == 5) ? nwb.j5 : nwb.G6, iwbVar)));
            eg1Var.setTextSize(1, 16.0f);
            eg1Var.setLines(1);
            eg1Var.setMaxLines(1);
            eg1Var.setSingleLine(true);
            eg1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                eg1Var.setTypeface(bm.o());
            }
            if (i == 3) {
                eg1Var.setGravity(19);
                addView(eg1Var, k1f.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                eg1Var.setPadding(0, 0, 0, bm.M(3.0f));
            } else {
                eg1Var.setGravity((kh6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = kh6.a0;
                    addView(eg1Var, k1f.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = kh6.a0;
                    addView(eg1Var, k1f.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = eg1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? nwb.m5 : nwb.I6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((kh6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, k1f.d(-2, -1.0f, (kh6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            mi2 mi2Var = new mi2(21, iwbVar, context);
            this.r = mi2Var;
            this.h = mi2Var;
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(true, false);
            mi2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = kh6.a0;
            addView(mi2Var, k1f.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(iwbVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = kh6.a0;
                addView(checkBoxSquare, k1f.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, k1f.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = kh6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, k1f.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, k1f.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            qi2 qi2Var = new qi2(this, context, R.drawable.msg_folders_groups);
            this.w = qi2Var;
            addView(qi2Var, k1f.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            qi2 qi2Var2 = new qi2(this, context, 0);
            this.w = qi2Var2;
            addView(qi2Var2, k1f.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new zc0((iwb) null);
            lf0 lf0Var = new lf0(context);
            this.x = lf0Var;
            lf0Var.setRoundRadius(bm.M(17.0f));
            addView(lf0Var, k1f.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        mi2 mi2Var = this.r;
        return mi2Var != null ? mi2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        mi2 mi2Var = this.r;
        if (mi2Var != null) {
            mi2Var.a(z, z2);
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
                int i = nwb.i6;
                iwb iwbVar = this.b;
                pg0 f0 = nwb.f0(nwb.w0(i, iwbVar), 2, -1);
                hxb M = lxb.M(i);
                view2.setBackground(f0);
                lxb.j(view2, f0, null, M, iwbVar);
                addView(this.J, k1f.e(-1, -1, dv7.D1));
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
            addView(view4, k1f.e(56, -1, kh6.a0 ? 5 : 3));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            pi2 pi2Var = this.d;
            pi2Var.c(dy3.m(charSequence, pi2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        mi2 mi2Var = this.r;
        if (mi2Var != null) {
            mi2Var.a(z, z3);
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
        this.s.setTranslationX(kh6.a0 ? (view.getRight() - f) - bm.M(20.0f) : view.getLeft() + f + bm.M(4.0f));
    }

    public final void g() {
        boolean z = this.I;
        iwb iwbVar = this.b;
        byte b = this.E;
        if (z) {
            lxb.U(this.d, (b == 1 || b == 5) ? nwb.j5 : nwb.G6, iwbVar);
        } else {
            int i = (b == 1 || b == 5) ? nwb.j5 : nwb.G6;
            eg1 eg1Var = this.c;
            lxb.X(eg1Var, i, iwbVar);
            lxb.G(eg1Var, (b == 1 || b == 5) ? nwb.k5 : nwb.J6, iwbVar);
        }
        lxb.X(this.f, (b == 1 || b == 5) ? nwb.m5 : nwb.I6, iwbVar);
    }

    public io getAnimatedTextView() {
        return this.d;
    }

    public mi2 getCheckBoxRound() {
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
            int M = bm.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.E == 7) {
                M += bm.M(39.0f);
            }
            iwb iwbVar = this.b;
            Paint e = iwbVar != null ? iwbVar.e("paintDivider") : null;
            if (e == null) {
                e = nwb.j0;
            }
            Paint paint = e;
            float f = kh6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!kh6.a0) {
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
        pi2 pi2Var = this.d;
        if (pi2Var != null) {
            accessibilityNodeInfo.setText(pi2Var.getText());
        } else {
            eg1 eg1Var = this.c;
            if (eg1Var != null) {
                accessibilityNodeInfo.setText(eg1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(bm.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - bm.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(f), TLObject.FLAG_30));
            setMeasuredDimension(bm.M(29.0f) + view2.getMeasuredWidth(), bm.M(50.0f));
        } else if (this.H) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(50.0f) + (this.G ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - bm.M(a() ? 60.0f : 34.0f);
            if (this.I) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= bm.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            qi2 qi2Var = this.w;
            if (qi2Var != null) {
                qi2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = k10.A(11.0f, qi2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(js8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(js8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            lf0 lf0Var = this.x;
            if (lf0Var != null) {
                lf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(bm.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.J;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.J.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.K;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(16.0f), TLObject.FLAG_30));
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
            lxb.x(this, mutate, nwb.G6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, k1f.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t63.h).start();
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
        eg1 eg1Var = this.c;
        if (z2) {
            eg1Var.setLines(0);
            eg1Var.setMaxLines(0);
            eg1Var.setSingleLine(false);
            eg1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            eg1Var.setLines(1);
            eg1Var.setMaxLines(1);
            eg1Var.setSingleLine(true);
            eg1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = bm.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.G = z;
    }

    public void setPad(int i) {
        int M = bm.M(i * 40 * (kh6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        lf0 lf0Var = this.x;
        if (lf0Var != null) {
            lf0Var.setTranslationX(f);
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
            pi2 pi2Var = this.d;
            lxb.q(pi2Var);
            pi2Var.setTextColor(i);
            return;
        }
        eg1 eg1Var = this.c;
        lxb.q(eg1Var);
        eg1Var.setTextColor(i);
        byte b = this.E;
        int i2 = (b == 1 || b == 5) ? nwb.k5 : nwb.J6;
        if (eg1Var.getLinkTextColors() != null) {
            int defaultColor = eg1Var.getLinkTextColors().getDefaultColor();
            iwb iwbVar = this.b;
            if (defaultColor == nwb.w0(i2, iwbVar)) {
                lxb.G(eg1Var, i2, iwbVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        zc0 zc0Var = this.y;
        zc0Var.k(tLObject);
        this.x.g(tLObject, zc0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? bkc.r((TLRPC.User) tLObject) : sx2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == xi7.s1(njc.t0).O3) {
            r = kh6.M0(2131752428, null);
        }
        if (!this.I) {
            this.c.setText(r);
        } else {
            pi2 pi2Var = this.d;
            pi2Var.setText(dy3.m(r, pi2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public ri2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public ri2(int i, iwb iwbVar, Context context) {
        this(context, i, 17, false, iwbVar);
    }
}
