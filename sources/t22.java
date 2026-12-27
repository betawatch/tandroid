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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t22 extends FrameLayout implements zf4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final bqd b;
    public final xn0 c;
    public final go0 d;
    public final fa7[] e;
    public final s22[] f;
    public s71 h;
    public t71 n;
    public int r;

    public t22(Context context, bqd bqdVar, xn0 xn0Var, go0 go0Var) {
        super(context);
        this.a = new String[]{oo6.M0(2131753906, null), oo6.M0(2131754810, null), oo6.M0(2131754837, null), oo6.M0(2131754785, null), oo6.M0(2131754799, null), oo6.M0(2131754773, null), oo6.M0(2131754774, null)};
        this.e = new fa7[7];
        this.f = new s22[7];
        this.r = 83;
        this.d = go0Var;
        this.c = xn0Var;
        this.b = bqdVar;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            fa7[] fa7VarArr = this.e;
            if (i2 >= fa7VarArr.length || fa7VarArr[i2] == null) {
                return;
            }
            if (i3 == 1 || i3 == 2) {
                a();
            }
        }
    }

    public final void a() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            fa7[] fa7VarArr = this.e;
            if (i >= fa7VarArr.length) {
                return;
            }
            fa7 fa7Var = fa7VarArr[i];
            if (fa7Var != null) {
                ux1 ux1Var = (ux1) fa7Var.b;
                float f2 = ((bp0) fa7Var.c).e;
                float f3 = ((bp0) fa7Var.d).e;
                ux1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                ux1Var.setAlpha(f2);
                ux1Var.setScaleX(an.V1(0.7f, 1.0f, f2));
                ux1Var.setScaleY(an.V1(0.7f, 1.0f, f2));
                if (i != 0) {
                    ux1Var.setTranslationY(((1.0f - f2) * an.M(80.0f)) - f);
                }
                f += (an.M((f3 * 10.0f) + 10.0f) + an.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final s22 b(int i) {
        s22[] s22VarArr = this.f;
        if (s22VarArr[i] == null) {
            s22 s22Var = new s22();
            s22Var.a = 0;
            s22Var.b = false;
            s22Var.c = true;
            s22VarArr[i] = s22Var;
        }
        return s22VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        fa7 fa7Var = this.e[i];
        if (fa7Var != null) {
            ((ux1) fa7Var.b).a(i2, z);
            ((bp0) fa7Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        fa7 fa7Var = this.e[1];
        if (fa7Var != null) {
            ((ux1) fa7Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        fa7[] fa7VarArr = this.e;
        fa7 fa7Var = fa7VarArr[i];
        if (fa7Var != null || z) {
            if (fa7Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = c93.h;
                    j = 300;
                } else {
                    interpolator = up.a;
                    j = 280;
                }
                bp0 bp0Var = new bp0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = c93.h;
                    j2 = 300;
                } else {
                    interpolator2 = up.a;
                    j2 = 280;
                }
                bp0 bp0Var2 = new bp0(i6, this, interpolator2, j2, false);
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
                bqd bqdVar = this.b;
                ux1 ux1Var = new ux1(context, bqdVar);
                tx1 d = tx1.d(context, this.d, this.c, bqdVar, i8, i7);
                ux1Var.b = d;
                ux1Var.addView(d, hyg.e(i2, i2, 80));
                d.setIconPadding(an.M(2.0f));
                y4h.b(ux1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                ux1Var.setPivotX(an.M(f));
                ux1Var.setPivotY(an.M(f + 8.0f));
                ux1Var.setVisibility(8);
                ux1Var.setContentDescription(this.a[i]);
                ux1Var.setOnClickListener(new lb(this, i, b));
                ux1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: r22
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        qo1 qo1Var;
                        boolean z3;
                        t71 t71Var = t22.this.n;
                        if (t71Var == null) {
                            return false;
                        }
                        qx1 qx1Var = ((ao1) t71Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            qo1Var = new qo1(qx1Var, (byte) 2);
                            z3 = true;
                        } else if (b2 == 3) {
                            qo1Var = new qo1(qx1Var, (byte) 3);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            qo1Var = new qo1(qx1Var, (byte) 4);
                            z3 = 2;
                        }
                        Activity parentActivity = qx1Var.getParentActivity();
                        ww5 parentLayout = qx1Var.getParentLayout();
                        dw1 dw1Var = qx1Var.q1;
                        bqd resourceProvider = qx1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(an.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(an.M(200.0f));
                        c8Var.k(!z3 ? oo6.M0(2131745936, null) : z3 ? oo6.M0(2131745938, null) : oo6.M0(2131745937, null), R.drawable.msg_seen, null);
                        c8Var.setOnClickListener(new ir3(qo1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        tne.b(view, dw1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + an.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (an.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(dw1Var, 51, (int) width, (int) measuredHeight);
                        qx1Var.p9 = o8Var;
                        qx1Var.E6(qx1Var.C1, false);
                        qx1Var.p9.setOnDismissListener(new z6(qx1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    tx1 tx1Var = ux1Var.b;
                    tx1Var.h = -1.0f;
                    tx1Var.a();
                }
                if (i == 1) {
                    ux1Var.d = true;
                    t23 t23Var = ux1Var.c;
                    if (t23Var != null) {
                        t23Var.setReverse(true);
                    }
                }
                addView(ux1Var, hyg.e(i2, i2 + 8, this.r));
                fa7VarArr[i] = new fa7(ux1Var, bp0Var, bp0Var2, false, (byte) 21);
                s22 s22Var = this.f[i];
                if (s22Var != null) {
                    ux1Var.a(s22Var.a, false);
                    bp0Var.a(false, false);
                    bp0Var2.a(s22Var.a > 0, false);
                    ux1Var.c(s22Var.b, false);
                    ux1Var.b(s22Var.c, false);
                }
                a();
            }
            ((bp0) fa7VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(s71 s71Var) {
        this.h = s71Var;
    }

    public void setOnLongClickListener(t71 t71Var) {
        this.n = t71Var;
    }

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
