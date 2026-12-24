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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v02 extends FrameLayout implements nb4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final k0c b;
    public final jm0 c;
    public final sm0 d;
    public final b57[] e;
    public final u02[] f;
    public f61 h;
    public g61 n;
    public int r;

    public v02(Context context, k0c k0cVar, jm0 jm0Var, sm0 sm0Var) {
        super(context);
        this.a = new String[]{wi6.M0(2131753938, null), wi6.M0(2131754810, null), wi6.M0(2131754837, null), wi6.M0(2131754785, null), wi6.M0(2131754799, null), wi6.M0(2131754773, null), wi6.M0(2131754774, null)};
        this.e = new b57[7];
        this.f = new u02[7];
        this.r = 83;
        this.d = sm0Var;
        this.c = jm0Var;
        this.b = k0cVar;
    }

    public final void a() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            b57[] b57VarArr = this.e;
            if (i >= b57VarArr.length) {
                return;
            }
            b57 b57Var = b57VarArr[i];
            if (b57Var != null) {
                dw1 dw1Var = (dw1) b57Var.b;
                float f2 = ((mn0) b57Var.c).e;
                float f3 = ((mn0) b57Var.d).e;
                dw1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                dw1Var.setAlpha(f2);
                dw1Var.setScaleX(bm.V1(0.7f, 1.0f, f2));
                dw1Var.setScaleY(bm.V1(0.7f, 1.0f, f2));
                if (i != 0) {
                    dw1Var.setTranslationY(((1.0f - f2) * bm.M(80.0f)) - f);
                }
                f += (bm.M((f3 * 10.0f) + 10.0f) + bm.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final u02 b(int i) {
        u02[] u02VarArr = this.f;
        if (u02VarArr[i] == null) {
            u02 u02Var = new u02();
            u02Var.a = 0;
            u02Var.b = false;
            u02Var.c = true;
            u02VarArr[i] = u02Var;
        }
        return u02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        b57 b57Var = this.e[i];
        if (b57Var != null) {
            ((dw1) b57Var.b).a(i2, z);
            ((mn0) b57Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        b57 b57Var = this.e[1];
        if (b57Var != null) {
            ((dw1) b57Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        b57[] b57VarArr = this.e;
        b57 b57Var = b57VarArr[i];
        if (b57Var != null || z) {
            if (b57Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = a73.h;
                    j = 300;
                } else {
                    interpolator = vo.a;
                    j = 280;
                }
                mn0 mn0Var = new mn0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = a73.h;
                    j2 = 300;
                } else {
                    interpolator2 = vo.a;
                    j2 = 280;
                }
                mn0 mn0Var2 = new mn0(i6, this, interpolator2, j2, false);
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
                k0c k0cVar = this.b;
                dw1 dw1Var = new dw1(context, k0cVar);
                cw1 d = cw1.d(context, this.d, this.c, k0cVar, i8, i7);
                dw1Var.b = d;
                dw1Var.addView(d, n6f.e(i2, i2, 80));
                d.setIconPadding(bm.M(2.0f));
                bdf.b(dw1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                dw1Var.setPivotX(bm.M(f));
                dw1Var.setPivotY(bm.M(f + 8.0f));
                dw1Var.setVisibility(8);
                dw1Var.setContentDescription(this.a[i]);
                dw1Var.setOnClickListener(new lb(this, i, b));
                dw1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: t02
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        an1 an1Var;
                        boolean z3;
                        g61 g61Var = v02.this.n;
                        if (g61Var == null) {
                            return false;
                        }
                        zv1 zv1Var = ((km1) g61Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            an1Var = new an1(zv1Var, (byte) 2);
                            z3 = true;
                        } else if (b2 == 3) {
                            an1Var = new an1(zv1Var, (byte) 3);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            an1Var = new an1(zv1Var, (byte) 4);
                            z3 = 2;
                        }
                        Activity parentActivity = zv1Var.getParentActivity();
                        tr5 parentLayout = zv1Var.getParentLayout();
                        nu1 nu1Var = zv1Var.n1;
                        k0c resourceProvider = zv1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(bm.M(200.0f));
                        c8Var.k(!z3 ? wi6.M0(2131745964, null) : z3 ? wi6.M0(2131745966, null) : wi6.M0(2131745965, null), R.drawable.msg_seen, null);
                        c8Var.setOnClickListener(new xn3(an1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        rwc.b(view, nu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + bm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (bm.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(nu1Var, 51, (int) width, (int) measuredHeight);
                        zv1Var.k9 = o8Var;
                        zv1Var.w6(zv1Var.z1, false);
                        zv1Var.k9.setOnDismissListener(new z6(zv1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    cw1 cw1Var = dw1Var.b;
                    cw1Var.h = -1.0f;
                    cw1Var.a();
                }
                if (i == 1) {
                    dw1Var.d = true;
                    s03 s03Var = dw1Var.c;
                    if (s03Var != null) {
                        s03Var.setReverse(true);
                    }
                }
                addView(dw1Var, n6f.e(i2, i2 + 8, this.r));
                b57VarArr[i] = new b57(dw1Var, mn0Var, mn0Var2, false, (byte) 18);
                u02 u02Var = this.f[i];
                if (u02Var != null) {
                    dw1Var.a(u02Var.a, false);
                    mn0Var.a(false, false);
                    mn0Var2.a(u02Var.a > 0, false);
                    dw1Var.c(u02Var.b, false);
                    dw1Var.b(u02Var.c, false);
                }
                a();
            }
            ((mn0) b57VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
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

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            b57[] b57VarArr = this.e;
            if (i2 >= b57VarArr.length || b57VarArr[i2] == null) {
                return;
            }
            if (i3 == 1 || i3 == 2) {
                a();
            }
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }
}
