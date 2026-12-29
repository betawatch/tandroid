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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a12 extends FrameLayout implements lc4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final ule b;
    public final bn0 c;
    public final kn0 d;
    public final d57[] e;
    public final z02[] f;
    public q61 h;
    public r61 n;
    public int r;

    public a12(Context context, ule uleVar, bn0 bn0Var, kn0 kn0Var) {
        super(context);
        this.a = new String[]{fj6.M0(2131753906, null), fj6.M0(2131754810, null), fj6.M0(2131754837, null), fj6.M0(2131754785, null), fj6.M0(2131754799, null), fj6.M0(2131754773, null), fj6.M0(2131754774, null)};
        this.e = new d57[7];
        this.f = new z02[7];
        this.r = 83;
        this.d = kn0Var;
        this.c = bn0Var;
        this.b = uleVar;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            d57[] d57VarArr = this.e;
            if (i2 >= d57VarArr.length || d57VarArr[i2] == null) {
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
            d57[] d57VarArr = this.e;
            if (i >= d57VarArr.length) {
                return;
            }
            d57 d57Var = d57VarArr[i];
            if (d57Var != null) {
                cw1 cw1Var = (cw1) d57Var.b;
                float f2 = ((fo0) d57Var.c).e;
                float f3 = ((fo0) d57Var.d).e;
                cw1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                cw1Var.setAlpha(f2);
                cw1Var.setScaleX(nm.V1(0.7f, 1.0f, f2));
                cw1Var.setScaleY(nm.V1(0.7f, 1.0f, f2));
                if (i != 0) {
                    cw1Var.setTranslationY(((1.0f - f2) * nm.M(80.0f)) - f);
                }
                f += (nm.M((f3 * 10.0f) + 10.0f) + nm.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final z02 b(int i) {
        z02[] z02VarArr = this.f;
        if (z02VarArr[i] == null) {
            z02 z02Var = new z02();
            z02Var.a = 0;
            z02Var.b = false;
            z02Var.c = true;
            z02VarArr[i] = z02Var;
        }
        return z02VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        d57 d57Var = this.e[i];
        if (d57Var != null) {
            ((cw1) d57Var.b).a(i2, z);
            ((fo0) d57Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        d57 d57Var = this.e[1];
        if (d57Var != null) {
            ((cw1) d57Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        d57[] d57VarArr = this.e;
        d57 d57Var = d57VarArr[i];
        if (d57Var != null || z) {
            if (d57Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = i63.h;
                    j = 300;
                } else {
                    interpolator = hp.a;
                    j = 280;
                }
                fo0 fo0Var = new fo0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = i63.h;
                    j2 = 300;
                } else {
                    interpolator2 = hp.a;
                    j2 = 280;
                }
                fo0 fo0Var2 = new fo0(i6, this, interpolator2, j2, false);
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
                ule uleVar = this.b;
                cw1 cw1Var = new cw1(context, uleVar);
                bw1 d = bw1.d(context, this.d, this.c, uleVar, i8, i7);
                cw1Var.b = d;
                cw1Var.addView(d, euh.e(i2, i2, 80));
                d.setIconPadding(nm.M(2.0f));
                u0i.b(cw1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                cw1Var.setPivotX(nm.M(f));
                cw1Var.setPivotY(nm.M(f + 8.0f));
                cw1Var.setVisibility(8);
                cw1Var.setContentDescription(this.a[i]);
                cw1Var.setOnClickListener(new jb(this, i, b));
                cw1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: y02
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        hn1 hn1Var;
                        boolean z3;
                        r61 r61Var = a12.this.n;
                        if (r61Var == null) {
                            return false;
                        }
                        yv1 yv1Var = ((rm1) r61Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            hn1Var = new hn1(yv1Var, (byte) 2);
                            z3 = true;
                        } else if (b2 == 3) {
                            hn1Var = new hn1(yv1Var, (byte) 3);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            hn1Var = new hn1(yv1Var, (byte) 4);
                            z3 = 2;
                        }
                        Activity parentActivity = yv1Var.getParentActivity();
                        lr5 parentLayout = yv1Var.getParentLayout();
                        qu1 qu1Var = yv1Var.q1;
                        ule resourceProvider = yv1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(nm.M(200.0f));
                        a8 a8Var = new a8(0, resourceProvider, parentActivity, true, true);
                        a8Var.setMinimumWidth(nm.M(200.0f));
                        a8Var.k(!z3 ? fj6.M0(2131745903, null) : z3 ? fj6.M0(2131745905, null) : fj6.M0(2131745904, null), R.drawable.msg_seen, null);
                        a8Var.setOnClickListener(new ko3(hn1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        m8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                        m8Var.setInputMethodMode(2);
                        m8Var.setSoftInputMode(0);
                        m8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        tjf.b(view, qu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + nm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (nm.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        m8Var.showAtLocation(qu1Var, 51, (int) width, (int) measuredHeight);
                        yv1Var.p9 = m8Var;
                        yv1Var.E6(yv1Var.C1, false);
                        yv1Var.p9.setOnDismissListener(new y6(yv1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    bw1 bw1Var = cw1Var.b;
                    bw1Var.h = -1.0f;
                    bw1Var.a();
                }
                if (i == 1) {
                    cw1Var.d = true;
                    b03 b03Var = cw1Var.c;
                    if (b03Var != null) {
                        b03Var.setReverse(true);
                    }
                }
                addView(cw1Var, euh.e(i2, i2 + 8, this.r));
                d57VarArr[i] = new d57(cw1Var, fo0Var, fo0Var2, false, (byte) 23);
                z02 z02Var = this.f[i];
                if (z02Var != null) {
                    cw1Var.a(z02Var.a, false);
                    fo0Var.a(false, false);
                    fo0Var2.a(z02Var.a > 0, false);
                    cw1Var.c(z02Var.b, false);
                    cw1Var.b(z02Var.c, false);
                }
                a();
            }
            ((fo0) d57VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(q61 q61Var) {
        this.h = q61Var;
    }

    public void setOnLongClickListener(r61 r61Var) {
        this.n = r61Var;
    }

    @Override // lc4
    public final void V(float f, int i) {
    }
}
