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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class jz1 extends FrameLayout implements s84 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final ave b;
    public final sm0 c;
    public final bn0 d;
    public final yy6[] e;
    public final iz1[] f;
    public y51 h;
    public z51 n;
    public int r;

    public jz1(Context context, ave aveVar, sm0 sm0Var, bn0 bn0Var) {
        super(context);
        this.a = new String[]{md6.M0(2131753906, null), md6.M0(2131754810, null), md6.M0(2131754837, null), md6.M0(2131754785, null), md6.M0(2131754799, null), md6.M0(2131754773, null), md6.M0(2131754774, null)};
        this.e = new yy6[7];
        this.f = new iz1[7];
        this.r = 83;
        this.d = bn0Var;
        this.c = sm0Var;
        this.b = aveVar;
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            yy6[] yy6VarArr = this.e;
            if (i2 >= yy6VarArr.length || yy6VarArr[i2] == null) {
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
            yy6[] yy6VarArr = this.e;
            if (i >= yy6VarArr.length) {
                return;
            }
            yy6 yy6Var = yy6VarArr[i];
            if (yy6Var != null) {
                ou1 ou1Var = (ou1) yy6Var.b;
                float f2 = ((wn0) yy6Var.c).e;
                float f3 = ((wn0) yy6Var.d).e;
                ou1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                ou1Var.setAlpha(f2);
                ou1Var.setScaleX(pm.V1(0.7f, 1.0f, f2));
                ou1Var.setScaleY(pm.V1(0.7f, 1.0f, f2));
                if (i != 0) {
                    ou1Var.setTranslationY(((1.0f - f2) * pm.M(80.0f)) - f);
                }
                f += (pm.M((f3 * 10.0f) + 10.0f) + pm.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final iz1 b(int i) {
        iz1[] iz1VarArr = this.f;
        if (iz1VarArr[i] == null) {
            iz1 iz1Var = new iz1();
            iz1Var.a = 0;
            iz1Var.b = false;
            iz1Var.c = true;
            iz1VarArr[i] = iz1Var;
        }
        return iz1VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        yy6 yy6Var = this.e[i];
        if (yy6Var != null) {
            ((ou1) yy6Var.b).a(i2, z);
            ((wn0) yy6Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        yy6 yy6Var = this.e[1];
        if (yy6Var != null) {
            ((ou1) yy6Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        yy6[] yy6VarArr = this.e;
        yy6 yy6Var = yy6VarArr[i];
        if (yy6Var != null || z) {
            if (yy6Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = q33.h;
                    j = 300;
                } else {
                    interpolator = jp.a;
                    j = 280;
                }
                wn0 wn0Var = new wn0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = q33.h;
                    j2 = 300;
                } else {
                    interpolator2 = jp.a;
                    j2 = 280;
                }
                wn0 wn0Var2 = new wn0(i6, this, interpolator2, j2, false);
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
                ave aveVar = this.b;
                ou1 ou1Var = new ou1(context, aveVar);
                nu1 d = nu1.d(context, this.d, this.c, aveVar, i8, i7);
                ou1Var.b = d;
                ou1Var.addView(d, f2i.e(i2, i2, 80));
                d.setIconPadding(pm.M(2.0f));
                bai.b(ou1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                ou1Var.setPivotX(pm.M(f));
                ou1Var.setPivotY(pm.M(f + 8.0f));
                ou1Var.setVisibility(8);
                ou1Var.setContentDescription(this.a[i]);
                ou1Var.setOnClickListener(new lb(this, i, b));
                ou1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: hz1
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        hm1 hm1Var;
                        boolean z3;
                        z51 z51Var = jz1.this.n;
                        if (z51Var == null) {
                            return false;
                        }
                        ku1 ku1Var = ((ql1) z51Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            hm1Var = new hm1(ku1Var, (byte) 2);
                            z3 = true;
                        } else if (b2 == 3) {
                            hm1Var = new hm1(ku1Var, (byte) 3);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            hm1Var = new hm1(ku1Var, (byte) 4);
                            z3 = 2;
                        }
                        Activity parentActivity = ku1Var.getParentActivity();
                        hm5 parentLayout = ku1Var.getParentLayout();
                        it1 it1Var = ku1Var.q1;
                        ave resourceProvider = ku1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(pm.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(pm.M(200.0f));
                        c8Var.k(!z3 ? md6.M0(2131745903, null) : z3 ? md6.M0(2131745905, null) : md6.M0(2131745904, null), R.drawable.msg_seen, null);
                        c8Var.setOnClickListener(new ll3(hm1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        vrf.b(view, it1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + pm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (pm.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(it1Var, 51, (int) width, (int) measuredHeight);
                        ku1Var.p9 = o8Var;
                        ku1Var.E6(ku1Var.C1, false);
                        ku1Var.p9.setOnDismissListener(new a7(ku1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    nu1 nu1Var = ou1Var.b;
                    nu1Var.h = -1.0f;
                    nu1Var.a();
                }
                if (i == 1) {
                    ou1Var.d = true;
                    mx2 mx2Var = ou1Var.c;
                    if (mx2Var != null) {
                        mx2Var.setReverse(true);
                    }
                }
                addView(ou1Var, f2i.e(i2, i2 + 8, this.r));
                yy6VarArr[i] = new yy6(ou1Var, wn0Var, wn0Var2, false, (byte) 24);
                iz1 iz1Var = this.f[i];
                if (iz1Var != null) {
                    ou1Var.a(iz1Var.a, false);
                    wn0Var.a(false, false);
                    wn0Var2.a(iz1Var.a > 0, false);
                    ou1Var.c(iz1Var.b, false);
                    ou1Var.b(iz1Var.c, false);
                }
                a();
            }
            ((wn0) yy6VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(y51 y51Var) {
        this.h = y51Var;
    }

    public void setOnLongClickListener(z51 z51Var) {
        this.n = z51Var;
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
