// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class c12 extends FrameLayout implements za4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final ewb b;
    public final km0 c;
    public final tm0 d;
    public final x27[] e;
    public final b12[] f;
    public f61 h;
    public g61 n;
    public int r;

    public c12(Context context, ewb ewbVar, km0 km0Var, tm0 tm0Var) {
        super(context);
        this.a = new String[]{jh6.M0(2131753938, null), jh6.M0(2131754810, null), jh6.M0(2131754837, null), jh6.M0(2131754785, null), jh6.M0(2131754799, null), jh6.M0(2131754773, null), jh6.M0(2131754774, null)};
        this.e = new x27[7];
        this.f = new b12[7];
        this.r = 83;
        this.d = tm0Var;
        this.c = km0Var;
        this.b = ewbVar;
    }

    public final void a() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            x27[] x27VarArr = this.e;
            if (i >= x27VarArr.length) {
                return;
            }
            x27 x27Var = x27VarArr[i];
            if (x27Var != null) {
                kw1 kw1Var = (kw1) x27Var.b;
                float f2 = ((on0) x27Var.c).e;
                float f3 = ((on0) x27Var.d).e;
                kw1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                kw1Var.setAlpha(f2);
                kw1Var.setScaleX(am.U1(0.7f, 1.0f, f2));
                kw1Var.setScaleY(am.U1(0.7f, 1.0f, f2));
                if (i != 0) {
                    kw1Var.setTranslationY(((1.0f - f2) * am.M(80.0f)) - f);
                }
                f += (am.M((f3 * 10.0f) + 10.0f) + am.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final b12 b(int i) {
        b12[] b12VarArr = this.f;
        if (b12VarArr[i] == null) {
            b12 b12Var = new b12();
            b12Var.a = 0;
            b12Var.b = false;
            b12Var.c = true;
            b12VarArr[i] = b12Var;
        }
        return b12VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        x27 x27Var = this.e[i];
        if (x27Var != null) {
            ((kw1) x27Var.b).a(i2, z);
            ((on0) x27Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        x27 x27Var = this.e[1];
        if (x27Var != null) {
            ((kw1) x27Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        x27[] x27VarArr = this.e;
        x27 x27Var = x27VarArr[i];
        if (x27Var != null || z) {
            if (x27Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = r63.h;
                    j = 300;
                } else {
                    interpolator = uo.a;
                    j = 280;
                }
                on0 on0Var = new on0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = r63.h;
                    j2 = 300;
                } else {
                    interpolator2 = uo.a;
                    j2 = 280;
                }
                on0 on0Var2 = new on0(i6, this, interpolator2, j2, false);
                if (i == 0) {
                    i2 = 50;
                    i3 = 32;
                } else {
                    i2 = 56;
                    i3 = 48;
                }
                int i7 = i3;
                Context context = getContext();
                int i8 = s[i];
                ewb ewbVar = this.b;
                kw1 kw1Var = new kw1(context, ewbVar);
                jw1 d = jw1.d(context, this.d, this.c, ewbVar, i8, i7);
                kw1Var.b = d;
                kw1Var.addView(d, b1f.e(i2, i2, 80));
                d.setIconPadding(am.M(2.0f));
                n7f.b(kw1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                kw1Var.setPivotX(am.M(f));
                kw1Var.setPivotY(am.M(f + 8.0f));
                kw1Var.setVisibility(8);
                kw1Var.setContentDescription(this.a[i]);
                kw1Var.setOnClickListener(new kb(this, i, b));
                kw1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: a12
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        pn1 pn1Var;
                        boolean z3;
                        g61 g61Var = c12.this.n;
                        if (g61Var == null) {
                            return false;
                        }
                        hw1 hw1Var = ((pm1) g61Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            pn1Var = new pn1(hw1Var, (byte) 1);
                            z3 = true;
                        } else if (b2 == 3) {
                            pn1Var = new pn1(hw1Var, (byte) 2);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            pn1Var = new pn1(hw1Var, (byte) 3);
                            z3 = 2;
                        }
                        Activity parentActivity = hw1Var.getParentActivity();
                        iq5 parentLayout = hw1Var.getParentLayout();
                        vu1 vu1Var = hw1Var.m1;
                        ewb resourceProvider = hw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(am.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(am.M(200.0f));
                        c8Var.k(!z3 ? jh6.M0(2131746030, null) : z3 ? jh6.M0(2131746032, null) : jh6.M0(2131746031, null), R.drawable.msg_seen, null);
                        c8Var.setOnClickListener(new kn3(pn1Var, (byte) 7));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), TLObject.FLAG_31));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        frc.b(view, vu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + am.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (am.R1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(vu1Var, 51, (int) width, (int) measuredHeight);
                        hw1Var.i9 = o8Var;
                        hw1Var.y6(hw1Var.y1, false);
                        hw1Var.i9.setOnDismissListener(new z6(hw1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    jw1 jw1Var = kw1Var.b;
                    jw1Var.h = -1.0f;
                    jw1Var.a();
                }
                if (i == 1) {
                    kw1Var.d = true;
                    i03 i03Var = kw1Var.c;
                    if (i03Var != null) {
                        i03Var.setReverse(true);
                    }
                }
                addView(kw1Var, b1f.e(i2, i2 + 8, this.r));
                x27VarArr[i] = new x27(kw1Var, on0Var, on0Var2, false, (byte) 18);
                b12 b12Var = this.f[i];
                if (b12Var != null) {
                    kw1Var.a(b12Var.a, false);
                    on0Var.a(false, false);
                    on0Var2.a(b12Var.a > 0, false);
                    kw1Var.c(b12Var.b, false);
                    kw1Var.b(b12Var.c, false);
                }
                a();
            }
            ((on0) x27VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            x27[] x27VarArr = this.e;
            if (i2 >= x27VarArr.length || x27VarArr[i2] == null) {
                return;
            }
            if (i3 == 1 || i3 == 2) {
                a();
            }
        }
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(f61 f61Var) {
        this.h = f61Var;
    }

    public void setOnLongClickListener(g61 g61Var) {
        this.n = g61Var;
    }

    @Override // za4
    public final void I(float f, int i) {
    }
}
