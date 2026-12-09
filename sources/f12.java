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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class f12 extends FrameLayout implements ab4 {
    public static final int[] s = {R.drawable.msg_input_attach2, R.drawable.pagedown, R.drawable.mentionbutton, R.drawable.reactionbutton, R.drawable.menu_poll_notify, R.drawable.pagedown, R.drawable.pagedown};
    public final String[] a;
    public final iwb b;
    public final jm0 c;
    public final sm0 d;
    public final j37[] e;
    public final e12[] f;
    public f61 h;
    public g61 n;
    public int r;

    public f12(Context context, iwb iwbVar, jm0 jm0Var, sm0 sm0Var) {
        super(context);
        this.a = new String[]{kh6.M0(2131753938, null), kh6.M0(2131754810, null), kh6.M0(2131754837, null), kh6.M0(2131754785, null), kh6.M0(2131754799, null), kh6.M0(2131754773, null), kh6.M0(2131754774, null)};
        this.e = new j37[7];
        this.f = new e12[7];
        this.r = 83;
        this.d = sm0Var;
        this.c = jm0Var;
        this.b = iwbVar;
    }

    public final void a() {
        float f = 0.0f;
        int i = 0;
        while (true) {
            j37[] j37VarArr = this.e;
            if (i >= j37VarArr.length) {
                return;
            }
            j37 j37Var = j37VarArr[i];
            if (j37Var != null) {
                nw1 nw1Var = (nw1) j37Var.b;
                float f2 = ((nn0) j37Var.c).e;
                float f3 = ((nn0) j37Var.d).e;
                nw1Var.setVisibility(f2 > 0.0f ? 0 : 8);
                nw1Var.setAlpha(f2);
                nw1Var.setScaleX(bm.U1(0.7f, 1.0f, f2));
                nw1Var.setScaleY(bm.U1(0.7f, 1.0f, f2));
                if (i != 0) {
                    nw1Var.setTranslationY(((1.0f - f2) * bm.M(80.0f)) - f);
                }
                f += (bm.M((f3 * 10.0f) + 10.0f) + bm.M(44.0f)) * f2;
            }
            i++;
        }
    }

    public final e12 b(int i) {
        e12[] e12VarArr = this.f;
        if (e12VarArr[i] == null) {
            e12 e12Var = new e12();
            e12Var.a = 0;
            e12Var.b = false;
            e12Var.c = true;
            e12VarArr[i] = e12Var;
        }
        return e12VarArr[i];
    }

    public final void c(int i, int i2, boolean z) {
        b(i).a = i2;
        j37 j37Var = this.e[i];
        if (j37Var != null) {
            ((nw1) j37Var.b).a(i2, z);
            ((nn0) j37Var.d).a(i2 > 0, z);
        }
    }

    public final void d(boolean z) {
        b(1).b = z;
        j37 j37Var = this.e[1];
        if (j37Var != null) {
            ((nw1) j37Var.b).c(z, true);
        }
    }

    public final void e(final int i, boolean z, boolean z2) {
        Interpolator interpolator;
        long j;
        Interpolator interpolator2;
        long j2;
        int i2;
        int i3;
        j37[] j37VarArr = this.e;
        j37 j37Var = j37VarArr[i];
        if (j37Var != null || z) {
            if (j37Var == null) {
                int i4 = i << 16;
                int i5 = i4 | 1;
                if (i == 0) {
                    interpolator = t63.h;
                    j = 300;
                } else {
                    interpolator = uo.a;
                    j = 280;
                }
                nn0 nn0Var = new nn0(i5, this, interpolator, j, false);
                byte b = 2;
                int i6 = i4 | 2;
                if (i == 0) {
                    interpolator2 = t63.h;
                    j2 = 300;
                } else {
                    interpolator2 = uo.a;
                    j2 = 280;
                }
                nn0 nn0Var2 = new nn0(i6, this, interpolator2, j2, false);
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
                iwb iwbVar = this.b;
                nw1 nw1Var = new nw1(context, iwbVar);
                mw1 d = mw1.d(context, this.d, this.c, iwbVar, i8, i7);
                nw1Var.b = d;
                nw1Var.addView(d, k1f.e(i2, i2, 80));
                d.setIconPadding(bm.M(2.0f));
                w7f.b(nw1Var, 0.13f, 2.0f);
                float f = i2 / 2.0f;
                nw1Var.setPivotX(bm.M(f));
                nw1Var.setPivotY(bm.M(f + 8.0f));
                nw1Var.setVisibility(8);
                nw1Var.setContentDescription(this.a[i]);
                nw1Var.setOnClickListener(new lb(this, i, b));
                nw1Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: d12
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        sn1 sn1Var;
                        boolean z3;
                        g61 g61Var = f12.this.n;
                        if (g61Var == null) {
                            return false;
                        }
                        kw1 kw1Var = ((sm1) g61Var).b;
                        byte b2 = i;
                        if (b2 == 2) {
                            sn1Var = new sn1(kw1Var, (byte) 1);
                            z3 = true;
                        } else if (b2 == 3) {
                            sn1Var = new sn1(kw1Var, (byte) 2);
                            z3 = false;
                        } else {
                            if (b2 != 4) {
                                return false;
                            }
                            sn1Var = new sn1(kw1Var, (byte) 3);
                            z3 = 2;
                        }
                        Activity parentActivity = kw1Var.getParentActivity();
                        jq5 parentLayout = kw1Var.getParentLayout();
                        yu1 yu1Var = kw1Var.m1;
                        iwb resourceProvider = kw1Var.getResourceProvider();
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(parentActivity, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setMinimumWidth(bm.M(200.0f));
                        c8 c8Var = new c8(0, resourceProvider, parentActivity, true, true);
                        c8Var.setMinimumWidth(bm.M(200.0f));
                        c8Var.k(!z3 ? kh6.M0(2131746038, null) : z3 ? kh6.M0(2131746040, null) : kh6.M0(2131746039, null), R.drawable.msg_seen, null);
                        c8Var.setOnClickListener(new ln3(sn1Var, (byte) 7));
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
                        prc.b(view, yu1Var, pointF);
                        float width = ((pointF.x + view.getWidth()) - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) + bm.M(8.0f);
                        float measuredHeight = pointF.y - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        if (bm.R1()) {
                            ViewGroup view2 = parentLayout.getView();
                            width += view2.getX() + view2.getPaddingLeft();
                            measuredHeight += view2.getY() + view2.getPaddingTop();
                        }
                        o8Var.showAtLocation(yu1Var, 51, (int) width, (int) measuredHeight);
                        kw1Var.i9 = o8Var;
                        kw1Var.x6(kw1Var.y1, false);
                        kw1Var.i9.setOnDismissListener(new z6(kw1Var, (byte) 2));
                        try {
                            view.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        return true;
                    }
                });
                if (i == 6) {
                    mw1 mw1Var = nw1Var.b;
                    mw1Var.h = -1.0f;
                    mw1Var.a();
                }
                if (i == 1) {
                    nw1Var.d = true;
                    l03 l03Var = nw1Var.c;
                    if (l03Var != null) {
                        l03Var.setReverse(true);
                    }
                }
                addView(nw1Var, k1f.e(i2, i2 + 8, this.r));
                j37VarArr[i] = new j37(nw1Var, nn0Var, nn0Var2, false, (byte) 18);
                e12 e12Var = this.f[i];
                if (e12Var != null) {
                    nw1Var.a(e12Var.a, false);
                    nn0Var.a(false, false);
                    nn0Var2.a(e12Var.a > 0, false);
                    nw1Var.c(e12Var.b, false);
                    nw1Var.b(e12Var.c, false);
                }
                a();
            }
            ((nn0) j37VarArr[i].c).a(z, z2);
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

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        int i2 = i >> 16;
        int i3 = i & 65535;
        if (i2 >= 0) {
            j37[] j37VarArr = this.e;
            if (i2 >= j37VarArr.length || j37VarArr[i2] == null) {
                return;
            }
            if (i3 == 1 || i3 == 2) {
                a();
            }
        }
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
