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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class c12 extends FrameLayout implements qb4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final cyb b;
    public final km0 c;
    public final tm0 d;
    public final y37[] e;
    public final b12[] f;
    public i61 h;
    public j61 n;
    public int r;

    public c12(Context context, cyb cybVar, km0 km0Var, tm0 tm0Var) {
        super(context);
        this.a = new String[]{ki6.M0(2131753938, null), ki6.M0(2131754810, null), ki6.M0(2131754837, null), ki6.M0(2131754785, null), ki6.M0(2131754799, null), ki6.M0(2131754773, null), ki6.M0(2131754774, null)};
        this.e = new y37[7];
        this.f = new b12[7];
        this.r = 83;
        this.d = tm0Var;
        this.c = km0Var;
        this.b = cybVar;
    }

    public final void a() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            y37[] y37VarArr = this.e;
            if (i >= y37VarArr.length) {
                return;
            }
            y37 y37Var = y37VarArr[i];
            if (y37Var != null) {
                kw1 kw1Var = (kw1) y37Var.b;
                float f2 = ((on0) y37Var.c).e;
                float f3 = ((on0) y37Var.d).e;
                kw1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                kw1Var.setAlpha(f2);
                kw1Var.setScaleX(bm.U1(0.7f, 1.0f, f2));
                kw1Var.setScaleY(bm.U1(0.7f, 1.0f, f2));
                if (i != 0) {
                    kw1Var.setTranslationY(((1.0f - f2) * bm.M(80.0f)) - f);
                }
                f += (bm.M((f3 * 10.0f) + 10.0f) + bm.M(44.0f)) * f2;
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
        y37 y37Var = this.e[i];
        if (y37Var != null) {
            ((kw1) y37Var.b).a(i2, z);
            ((on0) y37Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        y37 y37Var = this.e[1];
        if (y37Var != null) {
            ((kw1) y37Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        y37[] y37VarArr = this.e;
        y37 y37Var = y37VarArr[i];
        if (y37Var != null || z) {
            if (y37Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = f73.h;
                    j = 300;
                } else {
                    interpolator = vo.a;
                    j = 280;
                }
                on0 on0Var = new on0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = f73.h;
                    j2 = 300;
                } else {
                    interpolator2 = vo.a;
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
                cyb cybVar = this.b;
                kw1 kw1Var = new kw1(context, cybVar);
                jw1 d = jw1.d(context, this.d, this.c, cybVar, i8, i7);
                kw1Var.b = d;
                kw1Var.addView(d, l3f.e(i2, i2, 80));
                d.setIconPadding(bm.M(2.0f));
                v9f.b(kw1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                kw1Var.setPivotX(bm.M(f));
                kw1Var.setPivotY(bm.M(f + 8.0f));
                kw1Var.setVisibility(8);
                kw1Var.setContentDescription(this.a[i]);
                kw1Var.setOnClickListener(new lb(this, i, b));
                kw1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: a12
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        on1 on1Var;
                        boolean z3;
                        j61 j61Var = c12.this.n;
                        if (j61Var == null) {
                            return false;
                        }
                        gw1 gw1Var = ((om1) j61Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            on1Var = new on1(gw1Var, (byte) 1);
                            z3 = true;
                        } else if (b2 == 3) {
                            on1Var = new on1(gw1Var, (byte) 2);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            on1Var = new on1(gw1Var, (byte) 3);
                            z3 = 2;
                        }
                        Activity parentActivity = gw1Var.getParentActivity();
                        ir5 parentLayout = gw1Var.getParentLayout();
                        uu1 uu1Var = gw1Var.m1;
                        cyb resourceProvider = gw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(bm.M(200.0f));
                        c8Var.k(!z3 ? ki6.M0(2131746014, null) : z3 ? ki6.M0(2131746016, null) : ki6.M0(2131746015, null), R.drawable.msg_seen, null);
                        c8Var.setOnClickListener(new xn3(on1Var, (byte) 7));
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
                        ktc.b(view, uu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + bm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (bm.R1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(uu1Var, 51, (int) width, (int) measuredHeight);
                        gw1Var.i9 = o8Var;
                        gw1Var.w6(gw1Var.y1, false);
                        gw1Var.i9.setOnDismissListener(new z6(gw1Var, (byte) 2));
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
                    v03 v03Var = kw1Var.c;
                    if (v03Var != null) {
                        v03Var.setReverse(true);
                    }
                }
                addView(kw1Var, l3f.e(i2, i2 + 8, this.r));
                y37VarArr[i] = new y37(kw1Var, on0Var, on0Var2, false, (byte) 18);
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
            ((on0) y37VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(i61 i61Var) {
        this.h = i61Var;
    }

    public void setOnLongClickListener(j61 j61Var) {
        this.n = j61Var;
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            y37[] y37VarArr = this.e;
            if (i2 >= y37VarArr.length || y37VarArr[i2] == null) {
                return;
            }
            if (i3 == 1 || i3 == 2) {
                a();
            }
        }
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}
