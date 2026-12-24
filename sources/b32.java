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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b32 extends FrameLayout implements hg4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final h8c b;
    public final bo0 c;
    public final ko0 d;
    public final bb7[] e;
    public final a32[] f;
    public z71 h;
    public a81 n;
    public int r;

    public b32(Context context, h8c h8cVar, bo0 bo0Var, ko0 ko0Var) {
        super(context);
        this.a = new String[]{xo6.M0(2131753906, null), xo6.M0(2131754810, null), xo6.M0(2131754837, null), xo6.M0(2131754785, null), xo6.M0(2131754799, null), xo6.M0(2131754773, null), xo6.M0(2131754774, null)};
        this.e = new bb7[7];
        this.f = new a32[7];
        this.r = 83;
        this.d = ko0Var;
        this.c = bo0Var;
        this.b = h8cVar;
    }

    public final void a() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            bb7[] bb7VarArr = this.e;
            if (i >= bb7VarArr.length) {
                return;
            }
            bb7 bb7Var = bb7VarArr[i];
            if (bb7Var != null) {
                cy1 cy1Var = (cy1) bb7Var.b;
                float f2 = ((fp0) bb7Var.c).e;
                float f3 = ((fp0) bb7Var.d).e;
                cy1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                cy1Var.setAlpha(f2);
                cy1Var.setScaleX(cn.V1(0.7f, 1.0f, f2));
                cy1Var.setScaleY(cn.V1(0.7f, 1.0f, f2));
                if (i != 0) {
                    cy1Var.setTranslationY(((1.0f - f2) * cn.M(80.0f)) - f);
                }
                f += (cn.M((f3 * 10.0f) + 10.0f) + cn.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final a32 b(int i) {
        a32[] a32VarArr = this.f;
        if (a32VarArr[i] == null) {
            a32 a32Var = new a32();
            a32Var.a = 0;
            a32Var.b = false;
            a32Var.c = true;
            a32VarArr[i] = a32Var;
        }
        return a32VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        bb7 bb7Var = this.e[i];
        if (bb7Var != null) {
            ((cy1) bb7Var.b).a(i2, z);
            ((fp0) bb7Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        bb7 bb7Var = this.e[1];
        if (bb7Var != null) {
            ((cy1) bb7Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        bb7[] bb7VarArr = this.e;
        bb7 bb7Var = bb7VarArr[i];
        if (bb7Var != null || z) {
            if (bb7Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = m93.h;
                    j = 300;
                } else {
                    interpolator = wp.a;
                    j = 280;
                }
                fp0 fp0Var = new fp0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = m93.h;
                    j2 = 300;
                } else {
                    interpolator2 = wp.a;
                    j2 = 280;
                }
                fp0 fp0Var2 = new fp0(i6, this, interpolator2, j2, false);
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
                h8c h8cVar = this.b;
                cy1 cy1Var = new cy1(context, h8cVar);
                by1 d = by1.d(context, this.d, this.c, h8cVar, i8, i7);
                cy1Var.b = d;
                cy1Var.addView(d, mgf.e(i2, i2, 80));
                d.setIconPadding(cn.M(2.0f));
                anf.b(cy1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                cy1Var.setPivotX(cn.M(f));
                cy1Var.setPivotY(cn.M(f + 8.0f));
                cy1Var.setVisibility(8);
                cy1Var.setContentDescription(this.a[i]);
                cy1Var.setOnClickListener(new lb(this, i, b));
                cy1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: z22
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        xo1 xo1Var;
                        boolean z3;
                        a81 a81Var = b32.this.n;
                        if (a81Var == null) {
                            return false;
                        }
                        yx1 yx1Var = ((ho1) a81Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            xo1Var = new xo1(yx1Var, (byte) 2);
                            z3 = true;
                        } else if (b2 == 3) {
                            xo1Var = new xo1(yx1Var, (byte) 3);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            xo1Var = new xo1(yx1Var, (byte) 4);
                            z3 = 2;
                        }
                        Activity parentActivity = yx1Var.getParentActivity();
                        hx5 parentLayout = yx1Var.getParentLayout();
                        lw1 lw1Var = yx1Var.q1;
                        h8c resourceProvider = yx1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(cn.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(cn.M(200.0f));
                        c8Var.k(!z3 ? xo6.M0(2131745933, null) : z3 ? xo6.M0(2131745935, null) : xo6.M0(2131745934, null), R.drawable.msg_seen, null);
                        c8Var.setOnClickListener(new qr3(xo1Var, (byte) 8));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(R.style.PopupContextAnimation);
                        o8Var.setFocusable(true);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                        o8Var.setInputMethodMode(2);
                        o8Var.setSoftInputMode(0);
                        o8Var.getContentView().setFocusableInTouchMode(true);
                        PointF pointF = new PointF();
                        c6d.b(view, lw1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + cn.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (cn.S1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(lw1Var, 51, (int) width, (int) measuredHeight);
                        yx1Var.o9 = o8Var;
                        yx1Var.D6(yx1Var.C1, false);
                        yx1Var.o9.setOnDismissListener(new z6(yx1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    by1 by1Var = cy1Var.b;
                    by1Var.h = -1.0f;
                    by1Var.a();
                }
                if (i == 1) {
                    cy1Var.d = true;
                    c33 c33Var = cy1Var.c;
                    if (c33Var != null) {
                        c33Var.setReverse(true);
                    }
                }
                addView(cy1Var, mgf.e(i2, i2 + 8, this.r));
                bb7VarArr[i] = new bb7(cy1Var, fp0Var, fp0Var2, false, (byte) 21);
                a32 a32Var = this.f[i];
                if (a32Var != null) {
                    cy1Var.a(a32Var.a, false);
                    fp0Var.a(false, false);
                    fp0Var2.a(a32Var.a > 0, false);
                    cy1Var.c(a32Var.b, false);
                    cy1Var.b(a32Var.c, false);
                }
                a();
            }
            ((fp0) bb7VarArr[i].c).a(z, z2);
        }
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public void setGravity(int i) {
        this.r = i;
    }

    public void setOnClickListener(z71 z71Var) {
        this.h = z71Var;
    }

    public void setOnLongClickListener(a81 a81Var) {
        this.n = a81Var;
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            bb7[] bb7VarArr = this.e;
            if (i2 >= bb7VarArr.length || bb7VarArr[i2] == null) {
                return;
            }
            if (i3 == 1 || i3 == 2) {
                a();
            }
        }
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }
}
