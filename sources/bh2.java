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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bh2 extends FrameLayout {
    public final byte E;
    public final byte F;
    public boolean G;
    public boolean H;
    public final boolean I;
    public View J;
    public View K;
    public int a;
    public final kqb b;
    public final ve1 c;
    public final zg2 d;
    public final View e;
    public final TextView f;
    public final View h;
    public final CheckBoxSquare n;
    public final xg2 r;
    public View s;
    public final ah2 w;
    public final de0 x;
    public final rb0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public bh2(Context context, int i, int i2, boolean z, kqb kqbVar) {
        super(context);
        this.b = kqbVar;
        this.E = i;
        this.I = z;
        byte b = 2;
        byte b2 = 0;
        boolean z2 = true;
        if (z) {
            zg2 zg2Var = new zg2(this, context, b2);
            this.d = zg2Var;
            ep7.i(zg2Var);
            zg2Var.setEllipsizeByGradient(true);
            zg2Var.setRightPadding(gl.M(8.0f));
            zg2Var.getDrawable().r(true, false);
            zg2Var.setTag(Integer.valueOf(pqb.v0((i == 1 || i == 5) ? pqb.j5 : pqb.G6, kqbVar)));
            zg2Var.setTextSize(gl.M(16.0f));
            if (i == 7) {
                zg2Var.setTypeface(gl.o());
            }
            if (i == 3) {
                zg2Var.setGravity(19);
                addView(zg2Var, que.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                zg2Var.setPadding(0, 0, 0, gl.M(3.0f));
            } else {
                zg2Var.setRightPadding(gl.M(i2));
                zg2Var.setGravity((sc6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z3 = sc6.a0;
                    addView(zg2Var, que.d(-1, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 8 : 29, 0.0f, z3 ? 29 : 8, 0.0f));
                } else {
                    int i3 = a() ? 56 : 46;
                    i3 = i == 7 ? i3 + 39 : i3;
                    boolean z4 = sc6.a0;
                    addView(zg2Var, que.d(-1, -2.0f, (z4 ? 5 : 3) | 16, z4 ? i2 : (i2 - 17) + i3, 0.0f, z4 ? (i2 - 17) + i3 : i2, 0.0f));
                }
            }
            this.e = zg2Var;
        } else {
            ve1 ve1Var = new ve1(b, context, this);
            this.c = ve1Var;
            ep7.i(ve1Var);
            ve1Var.setTag(Integer.valueOf(pqb.v0((i == 1 || i == 5) ? pqb.j5 : pqb.G6, kqbVar)));
            ve1Var.setTextSize(1, 16.0f);
            ve1Var.setLines(1);
            ve1Var.setMaxLines(1);
            ve1Var.setSingleLine(true);
            ve1Var.setEllipsize(TextUtils.TruncateAt.END);
            if (i == 7) {
                ve1Var.setTypeface(gl.o());
            }
            if (i == 3) {
                ve1Var.setGravity(19);
                addView(ve1Var, que.d(-1, -2.0f, 19, 29.0f, 0.0f, 0.0f, 0.0f));
                ve1Var.setPadding(0, 0, 0, gl.M(3.0f));
            } else {
                ve1Var.setGravity((sc6.a0 ? 5 : 3) | 16);
                if (i == 2) {
                    boolean z5 = sc6.a0;
                    addView(ve1Var, que.d(-1, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 8 : 29, 0.0f, z5 ? 29 : 8, 0.0f));
                } else {
                    int i4 = a() ? 56 : 46;
                    i4 = i == 7 ? i4 + 39 : i4;
                    int i5 = a() ? -2 : -1;
                    boolean z6 = sc6.a0;
                    addView(ve1Var, que.d(i5, -2.0f, (z6 ? 5 : 3) | 16, z6 ? i2 : (i2 - 17) + i4, 0.0f, z6 ? (i2 - 17) + i4 : i2, 0.0f));
                }
            }
            this.e = ve1Var;
        }
        TextView textView = new TextView(context);
        this.f = textView;
        textView.setTag(Integer.valueOf((i == 1 || i == 5) ? pqb.m5 : pqb.I6));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((sc6.a0 ? 3 : 5) | 16);
        float f = i2;
        addView(textView, que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        if (a()) {
            xg2 xg2Var = new xg2(21, kqbVar, context);
            this.r = xg2Var;
            this.h = xg2Var;
            xg2Var.setDrawUnchecked(true);
            xg2Var.a(true, false);
            xg2Var.setDrawBackgroundAsArc(10);
            this.F = (byte) 21;
            boolean z7 = sc6.a0;
            addView(xg2Var, que.d(21, 21.0f, (z7 ? 5 : 3) | 48, z7 ? 0 : i2, 16.0f, z7 ? i2 : 0, 0.0f));
        } else {
            if (i != 1 && i != 5) {
                z2 = false;
            }
            CheckBoxSquare checkBoxSquare = new CheckBoxSquare(kqbVar, context, z2);
            this.n = checkBoxSquare;
            this.h = checkBoxSquare;
            this.F = (byte) 18;
            if (i == 5) {
                boolean z8 = sc6.a0;
                addView(checkBoxSquare, que.d(18, 18.0f, (z8 ? 5 : 3) | 16, z8 ? 0 : i2, 0.0f, z8 ? i2 : 0, 0.0f));
            } else if (i == 3) {
                addView(checkBoxSquare, que.d(18, 18.0f, 51, 0.0f, 15.0f, 0.0f, 0.0f));
            } else {
                boolean z9 = sc6.a0;
                if (i == 2) {
                    addView(checkBoxSquare, que.d(18, 18.0f, (z9 ? 5 : 3) | 48, 0.0f, 15.0f, 0.0f, 0.0f));
                } else {
                    addView(checkBoxSquare, que.d(18, 18.0f, (z9 ? 5 : 3) | 48, z9 ? 0 : i2, 16.0f, z9 ? i2 : 0, 0.0f));
                }
            }
        }
        if (i == 6) {
            ah2 ah2Var = new ah2(this, context, R.drawable.msg_folders_groups);
            this.w = ah2Var;
            addView(ah2Var, que.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 8) {
            ah2 ah2Var2 = new ah2(this, context, 0);
            this.w = ah2Var2;
            addView(ah2Var2, que.i(-2.0f, -2.0f, 8388629, f, 0.0f, i2 - 11, 0.0f));
        } else if (i == 7) {
            this.y = new rb0((kqb) null);
            de0 de0Var = new de0(context);
            this.x = de0Var;
            de0Var.setRoundRadius(gl.M(17.0f));
            addView(de0Var, que.i(34.0f, 34.0f, 8388627, 56.0f, 0.0f, 0.0f, 0.0f));
        }
        g();
    }

    public final boolean a() {
        byte b = this.E;
        return b == 4 || b == 8 || b == 6 || b == 7;
    }

    public final boolean b() {
        xg2 xg2Var = this.r;
        return xg2Var != null ? xg2Var.a.q : this.n.h;
    }

    public final void c(boolean z, boolean z2) {
        xg2 xg2Var = this.r;
        if (xg2Var != null) {
            xg2Var.a(z, z2);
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
                int i = pqb.i6;
                kqb kqbVar = this.b;
                hf0 f0 = pqb.f0(pqb.v0(i, kqbVar), 2, -1);
                jrb M = nrb.M(i);
                view2.setBackground(f0);
                nrb.j(view2, f0, null, M, kqbVar);
                addView(this.J, que.e(-1, -1, ep7.D1));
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
            addView(view4, que.e(56, -1, sc6.a0 ? 5 : 3));
        }
        this.K.setOnClickListener(tVar);
    }

    public final void e(CharSequence charSequence, String str, boolean z, boolean z2, boolean z3) {
        if (this.I) {
            zg2 zg2Var = this.d;
            zg2Var.c(yv3.m(charSequence, zg2Var.getPaint().getFontMetricsInt(), false, null, 0), z3, true);
        } else {
            this.c.setText(charSequence);
        }
        xg2 xg2Var = this.r;
        if (xg2Var != null) {
            xg2Var.a(z, z3);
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
        this.s.setTranslationX(sc6.a0 ? (view.getRight() - f) - gl.M(20.0f) : view.getLeft() + f + gl.M(4.0f));
    }

    public final void g() {
        boolean z = this.I;
        kqb kqbVar = this.b;
        byte b = this.E;
        if (z) {
            nrb.U(this.d, (b == 1 || b == 5) ? pqb.j5 : pqb.G6, kqbVar);
        } else {
            int i = (b == 1 || b == 5) ? pqb.j5 : pqb.G6;
            ve1 ve1Var = this.c;
            nrb.X(ve1Var, i, kqbVar);
            nrb.G(ve1Var, (b == 1 || b == 5) ? pqb.k5 : pqb.J6, kqbVar);
        }
        nrb.X(this.f, (b == 1 || b == 5) ? pqb.m5 : pqb.I6, kqbVar);
    }

    public hn getAnimatedTextView() {
        return this.d;
    }

    public xg2 getCheckBoxRound() {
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
            int M = gl.M(a() ? 60.0f : 20.0f) + ((int) Math.abs(this.e.getTranslationX()));
            if (this.E == 7) {
                M += gl.M(39.0f);
            }
            kqb kqbVar = this.b;
            Paint d = kqbVar != null ? kqbVar.d("paintDivider") : null;
            if (d == null) {
                d = pqb.j0;
            }
            Paint paint = d;
            float f = sc6.a0 ? 0.0f : M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (!sc6.a0) {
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
        zg2 zg2Var = this.d;
        if (zg2Var != null) {
            accessibilityNodeInfo.setText(zg2Var.getText());
        } else {
            ve1 ve1Var = this.c;
            if (ve1Var != null) {
                accessibilityNodeInfo.setText(ve1Var.getText());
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
            textView.measure(View.MeasureSpec.makeMeasureSpec(gl.M(10.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
            view2.measure(View.MeasureSpec.makeMeasureSpec(size - gl.M(34.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_31));
            float f = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(gl.M(f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(f), TLObject.FLAG_30));
            setMeasuredDimension(gl.M(29.0f) + view2.getMeasuredWidth(), gl.M(50.0f));
        } else if (this.H) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), 0);
        } else {
            setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(50.0f) + (this.G ? 1 : 0));
            int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - gl.M(a() ? 60.0f : 34.0f);
            if (this.I) {
                measuredWidth += (int) this.d.getRightPadding();
            }
            if (b2 == 7) {
                measuredWidth -= gl.M(34.0f);
            }
            if (textView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                measuredWidth -= ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).rightMargin;
            }
            int i3 = measuredWidth / 2;
            textView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            int measuredWidth2 = textView.getMeasuredWidth();
            ah2 ah2Var = this.w;
            if (ah2Var != null) {
                ah2Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
                measuredWidth2 = b00.A(11.0f, ah2Var.getMeasuredWidth(), measuredWidth2);
            }
            if (view2.getLayoutParams().width == -1) {
                view2.measure(km8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            } else {
                view2.measure(km8.f(8.0f, (measuredWidth - ((int) Math.abs(view2.getTranslationX()))) - measuredWidth2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            }
            de0 de0Var = this.x;
            if (de0Var != null) {
                de0Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(34.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(34.0f), TLObject.FLAG_30));
            }
            float f2 = b;
            view.measure(View.MeasureSpec.makeMeasureSpec(gl.M(f2), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(f2), TLObject.FLAG_30));
        }
        View view3 = this.J;
        if (view3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            this.J.measure(View.MeasureSpec.makeMeasureSpec((size - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        }
        View view4 = this.K;
        if (view4 != null) {
            view4.measure(View.MeasureSpec.makeMeasureSpec(gl.M(56.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
        }
        View view5 = this.s;
        if (view5 != null) {
            view5.measure(View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(16.0f), TLObject.FLAG_30));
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
            nrb.x(this, mutate, pqb.G6, this.b, PorterDuff.Mode.MULTIPLY);
            this.s.setBackground(mutate);
            addView(this.s, que.e(16, 16, 16));
        }
        f();
        this.s.animate().cancel();
        this.s.animate().rotation(bool.booleanValue() ? 0.0f : 180.0f).setDuration(340L).setInterpolator(t43.h).start();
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
        ve1 ve1Var = this.c;
        if (z2) {
            ve1Var.setLines(0);
            ve1Var.setMaxLines(0);
            ve1Var.setSingleLine(false);
            ve1Var.setEllipsize(null);
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 16;
            layoutParams2.topMargin = 0;
        } else {
            ve1Var.setLines(1);
            ve1Var.setMaxLines(1);
            ve1Var.setSingleLine(true);
            ve1Var.setEllipsize(TextUtils.TruncateAt.END);
            view.setPadding(0, 0, 0, 0);
            layoutParams.height = -1;
            layoutParams.topMargin = 0;
            layoutParams2.gravity = (layoutParams2.gravity & 7) | 48;
            layoutParams2.topMargin = gl.M(15.0f);
        }
        view.setLayoutParams(layoutParams);
        view2.setLayoutParams(layoutParams2);
    }

    public void setNeedDivider(boolean z) {
        this.G = z;
    }

    public void setPad(int i) {
        int M = gl.M(i * 40 * (sc6.a0 ? -1 : 1));
        View view = this.h;
        if (view != null) {
            view.setTranslationX(M);
        }
        float f = M;
        this.e.setTranslationX(f);
        de0 de0Var = this.x;
        if (de0Var != null) {
            de0Var.setTranslationX(f);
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
            zg2 zg2Var = this.d;
            nrb.q(zg2Var);
            zg2Var.setTextColor(i);
            return;
        }
        ve1 ve1Var = this.c;
        nrb.q(ve1Var);
        ve1Var.setTextColor(i);
        byte b = this.E;
        int i2 = (b == 1 || b == 5) ? pqb.k5 : pqb.J6;
        if (ve1Var.getLinkTextColors() != null) {
            int defaultColor = ve1Var.getLinkTextColors().getDefaultColor();
            kqb kqbVar = this.b;
            if (defaultColor == pqb.v0(i2, kqbVar)) {
                nrb.G(ve1Var, i2, kqbVar);
            }
        }
    }

    public void setUserOrChat(TLObject tLObject) {
        rb0 rb0Var = this.y;
        rb0Var.k(tLObject);
        this.x.g(tLObject, rb0Var);
        boolean z = tLObject instanceof TLRPC.User;
        String r = z ? cec.r((TLRPC.User) tLObject) : uv2.o(tLObject);
        if (z && ((TLRPC.User) tLObject).id == ce7.s1(pdc.t0).M3) {
            r = sc6.M0(2131752427, null);
        }
        if (!this.I) {
            this.c.setText(r);
        } else {
            zg2 zg2Var = this.d;
            zg2Var.setText(yv3.m(r, zg2Var.getPaint().getFontMetricsInt(), false, null, 0));
        }
    }

    public bh2(Context context, int i) {
        this(context, i, 17, false, null);
    }

    public bh2(int i, kqb kqbVar, Context context) {
        this(context, i, 17, false, kqbVar);
    }
}
