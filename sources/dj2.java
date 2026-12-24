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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dj2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final k0c b;
    public final dg1 c;
    public final bj2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final yi2 r;
    public View s;
    public final cj2 w;
    public final mf0 x;
    public final ad0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public dj2(int i, int i2, k0c k0cVar, Context context, boolean z) {
        super(context);
        this.b = k0cVar;
        this.E = i;
        this.I = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            bj2 bj2Var = new bj2(this, context, b2);
            this.d = bj2Var;
            xw7.i(bj2Var);
            bj2Var.setEllipsizeByGradient(true);
            bj2Var.setRightPadding(bm.M(8.0f));
            bj2Var.getDrawable().r(true, false);
            bj2Var.setTag(Integer.valueOf(p0c.u0((i == 1 || i == 5) ? p0c.d5 : p0c.A6, k0cVar)));
            bj2Var.setTextSize(bm.M(16.0f));
            if (i == 7) {
                bj2Var.setTypeface(bm.o());
            }
            if (i == 3) {
                bj2Var.setGravity(19);
                addView(bj2Var, n6f.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                bj2Var.setPadding(0, 0, 0, bm.M(3.0f));
            } else {
                bj2Var.setRightPadding(bm.M(i2));
                bj2Var.setGravity((wi6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = wi6.a0;
                    addView(bj2Var, n6f.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = wi6.a0;
                    addView(bj2Var, n6f.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = bj2Var;
        } else {
            dg1 dg1Var = new dg1(b, context, this);
            this.c = dg1Var;
            xw7.i(dg1Var);
            dg1Var.setTag(Integer.valueOf(p0c.u0((i == 1 || i == 5) ? p0c.d5 : p0c.A6, k0cVar)));
            dg1Var.setTextSize(1, 16.0f);
            dg1Var.setLines(1);
            dg1Var.setMaxLines(1);
            dg1Var.setSingleLine(true);
            dg1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                dg1Var.setTypeface(bm.o());
            }
            if (i == 3) {
                dg1Var.setGravity(19);
                addView(dg1Var, n6f.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                dg1Var.setPadding(0, 0, 0, bm.M(3.0f));
            } else {
                dg1Var.setGravity((wi6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = wi6.a0;
                    addView(dg1Var, n6f.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = wi6.a0;
                    addView(dg1Var, n6f.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = dg1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? p0c.g5 : p0c.C6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((wi6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, n6f.d(-2, -1.0f, (wi6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            yi2 yi2Var = new yi2(21, k0cVar, context);
            this.r = yi2Var;
            this.h = yi2Var;
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(true, false);
            yi2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = wi6.a0;
            addView(yi2Var, n6f.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(k0cVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = wi6.a0;
                addView(checkBoxSquare, n6f.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, n6f.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = wi6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, n6f.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, n6f.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            cj2 cj2Var = new cj2(this, context, R.drawable.msg_folders_groups);
            this.w = cj2Var;
            addView(cj2Var, n6f.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            cj2 cj2Var2 = new cj2(this, context, 0);
            this.w = cj2Var2;
            addView(cj2Var2, n6f.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new ad0((k0c) null);
            mf0 mf0Var = new mf0(context);
            this.x = mf0Var;
            mf0Var.setRoundRadius(bm.M(17.0f));
            addView(mf0Var, n6f.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        yi2 yi2Var = this.r;
        return yi2Var != null ? yi2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        yi2 yi2Var = this.r;
        if (yi2Var != null) {
            yi2Var.a(z, z2);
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
                int i = p0c.c6;
                k0c k0cVar = this.b;
                tx9 d0 = p0c.d0(p0c.u0(i, k0cVar), 2, -1);
                n1c M = r1c.M(i);
                view2.setBackground(d0);
                r1c.j(view2, d0, null, M, k0cVar);
                addView(this.J, n6f.e(-1, -1, xw7.D1));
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
            addView(view4, n6f.e(56, -1, wi6.a0 ? 5 : 3));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            bj2 bj2Var = this.d;
            bj2Var.c(sy3.m(charSequence, bj2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        yi2 yi2Var = this.r;
        if (yi2Var != null) {
            yi2Var.a(z, z3);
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
        this.s.setTranslationX(wi6.a0 ? (view.getRight() - f) - bm.M(20.0f) : view.getLeft() + f + bm.M(4.0f));
    }

    public final void g() {
        boolean z = this.I;
        k0c k0cVar = this.b;
        byte b = this.E;
        if (z) {
            r1c.U(this.d, (b == 1 || b == 5) ? p0c.d5 : p0c.A6, k0cVar);
        } else {
            int i = (b == 1 || b == 5) ? p0c.d5 : p0c.A6;
            dg1 dg1Var = this.c;
            r1c.X(dg1Var, i, k0cVar);
            r1c.G(dg1Var, (b == 1 || b == 5) ? p0c.e5 : p0c.D6, k0cVar);
        }
        r1c.X(this.f, (b == 1 || b == 5) ? p0c.g5 : p0c.C6, k0cVar);
    }

    public jo getAnimatedTextView() {
        return this.d;
    }

    public yi2 getCheckBoxRound() {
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
            k0c k0cVar = this.b;
            Paint c = k0cVar != null ? k0cVar.c("paintDivider") : null;
            if (c == null) {
                c = p0c.h0;
            }
            Paint paint = c;
            float f = wi6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!wi6.a0) {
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
        bj2 bj2Var = this.d;
        if (bj2Var != null) {
            accessibilityNodeInfo.setText(bj2Var.getText());
        } else {
            dg1 dg1Var = this.c;
            if (dg1Var != null) {
                accessibilityNodeInfo.setText(dg1Var.getText());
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
            cj2 cj2Var = this.w;
            if (cj2Var != null) {
                cj2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = xr1.k(11.0f, cj2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(vu8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(vu8.g(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            mf0 mf0Var = this.x;
            if (mf0Var != null) {
                mf0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(34.0f), TLObject.FLAG_30));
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
            r1c.x(this, mutate, p0c.A6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, n6f.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(a73.h).start();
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
        dg1 dg1Var = this.c;
        if (z2) {
            dg1Var.setLines(0);
            dg1Var.setMaxLines(0);
            dg1Var.setSingleLine(false);
            dg1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            dg1Var.setLines(1);
            dg1Var.setMaxLines(1);
            dg1Var.setSingleLine(true);
            dg1Var.setEllipsize(TextUtils.TruncateAt.END);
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
        int M = bm.M(i * 40 * (wi6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        mf0 mf0Var = this.x;
        if (mf0Var != null) {
            mf0Var.setTranslationX(f);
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
            bj2 bj2Var = this.d;
            r1c.q(bj2Var);
            bj2Var.setTextColor(i);
            return;
        }
        dg1 dg1Var = this.c;
        r1c.q(dg1Var);
        dg1Var.setTextColor(i);
        byte b = this.E;
        int i2 = (b == 1 || b == 5) ? p0c.e5 : p0c.D6;
        if (dg1Var.getLinkTextColors() != null) {
            int defaultColor = dg1Var.getLinkTextColors().getDefaultColor();
            k0c k0cVar = this.b;
            if (defaultColor == p0c.u0(i2, k0cVar)) {
                r1c.G(dg1Var, i2, k0cVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        ad0 ad0Var = this.y;
        ad0Var.k(tLObject);
        this.x.g(tLObject, ad0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? moc.r((TLRPC.User) tLObject) : yx2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == pk7.u1(znc.t0).O3) {
            r = wi6.M0(2131752429, null);
        }
        if (!this.I) {
            this.c.setText(r);
        } else {
            bj2 bj2Var = this.d;
            bj2Var.setText(sy3.m(r, bj2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public dj2(Context context, int i) {
        this(i, 17, null, context, false);
    }

    public dj2(int i, k0c k0cVar, Context context) {
        this(i, 17, k0cVar, context, false);
    }
}
