// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class qx8 extends on9 {
    public final Context c;
    public final /* synthetic */ sx8 d;

    public qx8(sx8 sx8Var, Context context) {
        this.d = sx8Var;
        this.c = context;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i;
        int b = qo9Var.b();
        sx8 sx8Var = this.d;
        if (b == sx8Var.m0 || b == sx8Var.y0 || b == sx8Var.z0) {
            return !sx8Var.M;
        }
        if (!sx8Var.M || b < (i = sx8Var.r0) || b >= sx8Var.H + i) {
            if (b != sx8Var.s0 && b != sx8Var.v0 && b != sx8Var.w0 && (sx8Var.R != 0 || b != sx8Var.x0)) {
                return false;
            }
        } else if (b - i < sx8Var.y) {
            return false;
        }
        return true;
    }

    @Override // un9
    public final int b() {
        return this.d.B0;
    }

    @Override // un9
    public final int d(int i) {
        sx8 sx8Var = this.d;
        if (i == sx8Var.l0 || i == sx8Var.q0 || i == sx8Var.u0) {
            return 0;
        }
        if (i == sx8Var.p0) {
            return 1;
        }
        if (i == sx8Var.t0 || i == sx8Var.A0 || i == sx8Var.o0) {
            return 2;
        }
        if (i == sx8Var.s0) {
            return 3;
        }
        if (i == sx8Var.m0) {
            return 4;
        }
        if (i == sx8Var.n0) {
            return 7;
        }
        return (i == sx8Var.v0 || i == sx8Var.w0 || i == sx8Var.x0 || i == sx8Var.y0 || i == sx8Var.z0) ? 6 : 5;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        sx8 sx8Var = this.d;
        byte b = sx8Var.R;
        boolean z = sx8Var.h0;
        int i2 = qo9Var.f;
        View view = qo9Var.a;
        if (i2 == 0) {
            mr5 mr5Var = (mr5) view;
            if (i == sx8Var.l0) {
                mr5Var.setText(oo6.M0(z ? sx8Var.D0 != null ? 2131743521 : 2131743501 : 2131746729, null));
                return;
            }
            if (i != sx8Var.q0) {
                if (i == sx8Var.u0) {
                    mr5Var.setText(oo6.M0(2131745051, null));
                    return;
                }
                return;
            } else if (b == 1) {
                mr5Var.setText(oo6.M0(2131746011, null));
                return;
            } else {
                mr5Var.setText(oo6.M0(z ? 2131743519 : 2131754199, null));
                return;
            }
        }
        if (i2 == 6) {
            cnd cndVar = (cnd) view;
            cndVar.setEnabled(!sx8Var.M);
            cndVar.getCheckBox().setAlpha(!sx8Var.M ? 1.0f : 0.6f);
            if (i == sx8Var.y0) {
                cndVar.f(oo6.M0(2131743540, null), sx8Var.L, true);
                cndVar.e(null, true);
                return;
            }
            if (i == sx8Var.z0) {
                cndVar.f(oo6.M0(2131743539, null), sx8Var.N, false);
                cndVar.e(null, true);
                return;
            }
            if (i == sx8Var.v0) {
                cndVar.f(oo6.M0(2131746742, null), sx8Var.K, (sx8Var.w0 == -1 && sx8Var.x0 == -1) ? false : true);
                cndVar.e(null, true);
                return;
            } else if (i == sx8Var.w0) {
                cndVar.f(oo6.M0(2131746730, null), sx8Var.O, sx8Var.x0 != -1);
                cndVar.e(null, true);
                return;
            } else {
                if (i == sx8Var.x0) {
                    cndVar.f(oo6.M0(2131746728, null), sx8Var.P, false);
                    cndVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                ymd ymdVar = (ymd) view;
                ymdVar.g(-1, fqd.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = fqd.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                hrd.x(ymdVar, drawable, i3, null, mode);
                hrd.x(ymdVar, drawable2, fqd.e7, null, mode);
                ymdVar.p(oo6.M0(z ? 2131743515 : 2131754464, null), new jr2(drawable, drawable2), false);
                return;
            }
            return;
        }
        ond ondVar = (ond) view;
        ondVar.setFixedSize(0);
        hrd.Z(ondVar, context, R.drawable.greydivider_bottom, fqd.V6);
        if (i == sx8Var.o0) {
            ondVar.setText(oo6.M0(2131754465, null));
            return;
        }
        if (i == sx8Var.A0) {
            ondVar.setFixedSize(12);
            ondVar.setText(null);
            return;
        }
        int i4 = sx8Var.n - sx8Var.H;
        if (i4 <= 0) {
            ondVar.setText(oo6.M0(z ? 2131743555 : 2131754462, null));
        } else if (z) {
            ondVar.setText(oo6.H(',', "TodoNewTaskInfo", i4));
        } else {
            ondVar.setText(oo6.a0("AddAnOptionInfo", null, 2131754463, oo6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        sx8 sx8Var = this.d;
        boolean z = sx8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new iua(context, (dd9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        nx8 nx8Var = new nx8(this, context, z ? 1 : 0);
                        nx8Var.e();
                        hrd.h(fqd.X5, null, nx8Var);
                        nx8Var.d(new f10(this, nx8Var, b2));
                        view = nx8Var;
                    } else if (i == 6) {
                        View cndVar = new cnd(context);
                        hrd.h(fqd.X5, null, cndVar);
                        view = cndVar;
                    } else if (i != 7) {
                        px8 px8Var = new px8(this, context, z ? 1 : 0, new nw6(sx8Var, (byte) 27));
                        hrd.h(fqd.X5, null, px8Var);
                        px8Var.d(new f10(this, px8Var, (byte) 9));
                        px8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = px8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new ch(this, px8Var, b));
                        textView.setOnKeyListener(new y6(px8Var, (byte) 5));
                        view = px8Var;
                    } else {
                        ox8 ox8Var = new ox8(this, context, z ? 1 : 0);
                        ox8Var.e();
                        hrd.h(fqd.X5, null, ox8Var);
                        ox8Var.d(new f10(this, ox8Var, (byte) 8));
                        view = ox8Var;
                    }
                } else {
                    View ymdVar = new ymd(context);
                    hrd.h(fqd.X5, null, ymdVar);
                    view = ymdVar;
                }
            } else {
                view = new ond(context);
            }
        } else {
            View mr5Var = new mr5(this.c, fqd.F6, 21, 15, false, null);
            hrd.h(fqd.X5, null, mr5Var);
            view = mr5Var;
        }
        return cz6.h(view, view, -1, -2);
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        sx8 sx8Var = this.d;
        boolean z = sx8Var.h0;
        int i = qo9Var.f;
        View view = qo9Var.a;
        if (i == 4) {
            vx8 vx8Var = (vx8) view;
            vx8Var.setTag(1);
            e10 e10Var = vx8Var.d;
            CharSequence charSequence = sx8Var.I;
            vx8Var.o(charSequence != null ? charSequence : "", oo6.M0(z ? 2131743500 : 2131746012, null), false);
            vx8Var.setTag(null);
            vx8Var.setEnabled(!sx8Var.M);
            e10Var.setEnabled(!sx8Var.M);
            hrd.Y(e10Var, hrd.K(sx8Var.M ? 0.6f : 1.0f, fqd.A6), sx8Var.getResourceProvider());
            sx8Var.B0(qo9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                vx8 vx8Var2 = (vx8) view;
                vx8Var2.setTag(1);
                CharSequence charSequence2 = sx8Var.J;
                vx8Var2.o(charSequence2 != null ? charSequence2 : "", oo6.M0(2131754467, null), false);
                vx8Var2.setTag(null);
                sx8Var.B0(qo9Var.b(), view);
                return;
            }
            return;
        }
        int b = qo9Var.b();
        vx8 vx8Var3 = (vx8) view;
        vx8Var3.setTag(1);
        e10 e10Var2 = vx8Var3.d;
        int i2 = b - sx8Var.r0;
        boolean z2 = !sx8Var.M || i2 >= sx8Var.y;
        e10Var2.setEnabled(z2);
        hrd.Y(e10Var2, hrd.K(z2 ? 1.0f : 0.6f, fqd.A6), sx8Var.getResourceProvider());
        vx8Var3.o(sx8Var.w[i2], oo6.M0(z ? 2131743502 : 2131747339, null), true);
        vx8Var3.setTag(null);
        ImageView imageView = vx8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = vx8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!sx8Var.j0 && sx8Var.k0 == b) {
            EditTextBoldCursor textView = vx8Var3.getTextView();
            textView.requestFocus();
            an.J3(textView);
            sx8Var.j0 = false;
            sx8Var.k0 = -1;
        }
        sx8Var.B0(b, view);
    }

    @Override // un9
    public final void z(qo9 qo9Var) {
        int i = qo9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((vx8) qo9Var.a).getTextView();
            if (textView.isFocused()) {
                sx8 sx8Var = this.d;
                if (sx8Var.g0) {
                    vxb vxbVar = sx8Var.U;
                    if (vxbVar != null) {
                        vxbVar.f();
                    }
                    sx8Var.u0(true);
                }
                sx8Var.f0 = null;
                textView.clearFocus();
                an.x1(textView);
            }
        }
    }
}
