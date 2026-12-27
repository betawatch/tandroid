// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class qy8 extends no9 {
    public final Context c;
    public final /* synthetic */ sy8 d;

    public qy8(sy8 sy8Var, Context context) {
        this.d = sy8Var;
        this.c = context;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        int i;
        int b = pp9Var.b();
        sy8 sy8Var = this.d;
        if (b == sy8Var.m0 || b == sy8Var.y0 || b == sy8Var.z0) {
            return !sy8Var.M;
        }
        if (!sy8Var.M || b < (i = sy8Var.r0) || b >= sy8Var.H + i) {
            if (b != sy8Var.s0 && b != sy8Var.v0 && b != sy8Var.w0 && (sy8Var.R != 0 || b != sy8Var.x0)) {
                return false;
            }
        } else if (b - i < sy8Var.y) {
            return false;
        }
        return true;
    }

    @Override // to9
    public final int b() {
        return this.d.B0;
    }

    @Override // to9
    public final int d(int i) {
        sy8 sy8Var = this.d;
        if (i == sy8Var.l0 || i == sy8Var.q0 || i == sy8Var.u0) {
            return 0;
        }
        if (i == sy8Var.p0) {
            return 1;
        }
        if (i == sy8Var.t0 || i == sy8Var.A0 || i == sy8Var.o0) {
            return 2;
        }
        if (i == sy8Var.s0) {
            return 3;
        }
        if (i == sy8Var.m0) {
            return 4;
        }
        if (i == sy8Var.n0) {
            return 7;
        }
        return (i == sy8Var.v0 || i == sy8Var.w0 || i == sy8Var.x0 || i == sy8Var.y0 || i == sy8Var.z0) ? 6 : 5;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        sy8 sy8Var = this.d;
        byte b = sy8Var.R;
        boolean z = sy8Var.h0;
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 == 0) {
            or5 or5Var = (or5) view;
            if (i == sy8Var.l0) {
                or5Var.setText(qo6.M0(z ? sy8Var.D0 != null ? 2131743521 : 2131743501 : 2131746729, null));
                return;
            }
            if (i != sy8Var.q0) {
                if (i == sy8Var.u0) {
                    or5Var.setText(qo6.M0(2131745051, null));
                    return;
                }
                return;
            } else if (b == 1) {
                or5Var.setText(qo6.M0(2131746011, null));
                return;
            } else {
                or5Var.setText(qo6.M0(z ? 2131743519 : 2131754199, null));
                return;
            }
        }
        if (i2 == 6) {
            lod lodVar = (lod) view;
            lodVar.setEnabled(!sy8Var.M);
            lodVar.getCheckBox().setAlpha(!sy8Var.M ? 1.0f : 0.6f);
            if (i == sy8Var.y0) {
                lodVar.f(qo6.M0(2131743540, null), sy8Var.L, true);
                lodVar.e(null, true);
                return;
            }
            if (i == sy8Var.z0) {
                lodVar.f(qo6.M0(2131743539, null), sy8Var.N, false);
                lodVar.e(null, true);
                return;
            }
            if (i == sy8Var.v0) {
                lodVar.f(qo6.M0(2131746742, null), sy8Var.K, (sy8Var.w0 == -1 && sy8Var.x0 == -1) ? false : true);
                lodVar.e(null, true);
                return;
            } else if (i == sy8Var.w0) {
                lodVar.f(qo6.M0(2131746730, null), sy8Var.O, sy8Var.x0 != -1);
                lodVar.e(null, true);
                return;
            } else {
                if (i == sy8Var.x0) {
                    lodVar.f(qo6.M0(2131746728, null), sy8Var.P, false);
                    lodVar.e(null, b == 0);
                    return;
                }
                return;
            }
        }
        Context context = this.c;
        if (i2 != 2) {
            if (i2 == 3) {
                hod hodVar = (hod) view;
                hodVar.g(-1, ord.k6);
                Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
                Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
                int i3 = ord.H6;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                qsd.x(hodVar, drawable, i3, null, mode);
                qsd.x(hodVar, drawable2, ord.e7, null, mode);
                hodVar.p(qo6.M0(z ? 2131743515 : 2131754464, null), new kr2(drawable, drawable2), false);
                return;
            }
            return;
        }
        xod xodVar = (xod) view;
        xodVar.setFixedSize(0);
        qsd.Z(xodVar, context, R.drawable.greydivider_bottom, ord.V6);
        if (i == sy8Var.o0) {
            xodVar.setText(qo6.M0(2131754465, null));
            return;
        }
        if (i == sy8Var.A0) {
            xodVar.setFixedSize(12);
            xodVar.setText(null);
            return;
        }
        int i4 = sy8Var.n - sy8Var.H;
        if (i4 <= 0) {
            xodVar.setText(qo6.M0(z ? 2131743555 : 2131754462, null));
        } else if (z) {
            xodVar.setText(qo6.H(',', "TodoNewTaskInfo", i4));
        } else {
            xodVar.setText(qo6.a0("AddAnOptionInfo", null, 2131754463, qo6.G(i4, "Option", new Object[0])));
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        sy8 sy8Var = this.d;
        boolean z = sy8Var.g0;
        if (i != 0) {
            Context context = this.c;
            if (i == 1) {
                view = new iva(context, (de9) null);
            } else if (i != 2) {
                byte b = 3;
                if (i != 3) {
                    byte b2 = 7;
                    if (i == 4) {
                        ny8 ny8Var = new ny8(this, context, z ? 1 : 0);
                        ny8Var.e();
                        qsd.h(ord.X5, null, ny8Var);
                        ny8Var.d(new f10(this, ny8Var, b2));
                        view = ny8Var;
                    } else if (i == 6) {
                        View lodVar = new lod(context);
                        qsd.h(ord.X5, null, lodVar);
                        view = lodVar;
                    } else if (i != 7) {
                        py8 py8Var = new py8(this, context, z ? 1 : 0, new pw6(sy8Var, (byte) 27));
                        qsd.h(ord.X5, null, py8Var);
                        py8Var.d(new f10(this, py8Var, (byte) 9));
                        py8Var.setShowNextButton(true);
                        EditTextBoldCursor textView = py8Var.getTextView();
                        textView.setImeOptions(textView.getImeOptions() | 5);
                        textView.setOnEditorActionListener(new ch(this, py8Var, b));
                        textView.setOnKeyListener(new y6(py8Var, (byte) 5));
                        view = py8Var;
                    } else {
                        oy8 oy8Var = new oy8(this, context, z ? 1 : 0);
                        oy8Var.e();
                        qsd.h(ord.X5, null, oy8Var);
                        oy8Var.d(new f10(this, oy8Var, (byte) 8));
                        view = oy8Var;
                    }
                } else {
                    View hodVar = new hod(context);
                    qsd.h(ord.X5, null, hodVar);
                    view = hodVar;
                }
            } else {
                view = new xod(context);
            }
        } else {
            View or5Var = new or5(this.c, ord.F6, 21, 15, false, null);
            qsd.h(ord.X5, null, or5Var);
            view = or5Var;
        }
        return qz6.h(view, view, -1, -2);
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        sy8 sy8Var = this.d;
        boolean z = sy8Var.h0;
        int i = pp9Var.f;
        View view = pp9Var.a;
        if (i == 4) {
            vy8 vy8Var = (vy8) view;
            vy8Var.setTag(1);
            e10 e10Var = vy8Var.d;
            CharSequence charSequence = sy8Var.I;
            vy8Var.o(charSequence != null ? charSequence : "", qo6.M0(z ? 2131743500 : 2131746012, null), false);
            vy8Var.setTag(null);
            vy8Var.setEnabled(!sy8Var.M);
            e10Var.setEnabled(!sy8Var.M);
            qsd.Y(e10Var, qsd.K(sy8Var.M ? 0.6f : 1.0f, ord.A6), sy8Var.getResourceProvider());
            sy8Var.B0(pp9Var.b(), view);
            return;
        }
        if (i != 5) {
            if (i == 7) {
                vy8 vy8Var2 = (vy8) view;
                vy8Var2.setTag(1);
                CharSequence charSequence2 = sy8Var.J;
                vy8Var2.o(charSequence2 != null ? charSequence2 : "", qo6.M0(2131754467, null), false);
                vy8Var2.setTag(null);
                sy8Var.B0(pp9Var.b(), view);
                return;
            }
            return;
        }
        int b = pp9Var.b();
        vy8 vy8Var3 = (vy8) view;
        vy8Var3.setTag(1);
        e10 e10Var2 = vy8Var3.d;
        int i2 = b - sy8Var.r0;
        boolean z2 = !sy8Var.M || i2 >= sy8Var.y;
        e10Var2.setEnabled(z2);
        qsd.Y(e10Var2, qsd.K(z2 ? 1.0f : 0.6f, ord.A6), sy8Var.getResourceProvider());
        vy8Var3.o(sy8Var.w[i2], qo6.M0(z ? 2131743502 : 2131747339, null), true);
        vy8Var3.setTag(null);
        ImageView imageView = vy8Var3.f;
        if (imageView != null) {
            imageView.setVisibility(z2 ? 0 : 8);
        }
        ImageView imageView2 = vy8Var3.h;
        if (imageView2 != null) {
            imageView2.setAlpha(z2 ? 1.0f : 0.45f);
        }
        if (!sy8Var.j0 && sy8Var.k0 == b) {
            EditTextBoldCursor textView = vy8Var3.getTextView();
            textView.requestFocus();
            an.J3(textView);
            sy8Var.j0 = false;
            sy8Var.k0 = -1;
        }
        sy8Var.B0(b, view);
    }

    @Override // to9
    public final void z(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i == 4 || i == 5) {
            EditTextBoldCursor textView = ((vy8) pp9Var.a).getTextView();
            if (textView.isFocused()) {
                sy8 sy8Var = this.d;
                if (sy8Var.g0) {
                    czb czbVar = sy8Var.U;
                    if (czbVar != null) {
                        czbVar.f();
                    }
                    sy8Var.u0(true);
                }
                sy8Var.f0 = null;
                textView.clearFocus();
                an.x1(textView);
            }
        }
    }
}
