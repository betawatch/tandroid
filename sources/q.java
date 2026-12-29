// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements vbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q(Context context, ule uleVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = uleVar;
        this.b = editTextBoldCursor;
    }

    @Override // vbf
    public final Object a(Object obj) {
        byte b = this.a;
        final byte b2 = 0;
        boolean z = true;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        Object obj2 = this.b;
        Object obj3 = this.c;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                final a1 a1Var = (a1) obj2;
                final ule uleVar = (ule) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                srb srbVar = y0Var.e;
                if (!(srbVar instanceof urb)) {
                    return Boolean.FALSE;
                }
                final urb urbVar = (urb) srbVar;
                h16 I = h16.I(a1Var.c, uleVar, y0Var);
                I.Z(yle.Z(nm.M(12.0f), yle.u0(yle.X5, uleVar)));
                I.l(R.drawable.msg_edit, fj6.M0(2131754993, null), new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        urb urbVar2 = urbVar;
                        ule uleVar2 = uleVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), uleVar2);
                                r0Var.d2 = urbVar2;
                                r0Var.b2 = Long.valueOf(urbVar2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(fj6.M0(2131754993, null));
                                r0Var.a2.setText(fj6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, a1Var2.getContext());
                                String M0 = fj6.M0(2131754995, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M0;
                                zeVar.X = fj6.M0(2131754994, null);
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder.j(fj6.M0(2131751521, null), new n(a1Var2, urbVar2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, urbVar.creator);
                I.b(R.drawable.msg_share, fj6.M0(2131754980, null), new jg7(a1Var, urbVar, context, uleVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new pg2(a1Var, urbVar, (byte) 15), fj6.M0(2131754982, null), !urbVar.creator, true);
                boolean z2 = urbVar.creator;
                String M0 = fj6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = c4;
                        urb urbVar2 = urbVar;
                        ule uleVar2 = uleVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), uleVar2);
                                r0Var.d2 = urbVar2;
                                r0Var.b2 = Long.valueOf(urbVar2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(fj6.M0(2131754993, null));
                                r0Var.a2.setText(fj6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar2, a1Var2.getContext());
                                String M02 = fj6.M0(2131754995, null);
                                ze zeVar = alertDialog$Builder.a;
                                zeVar.V = M02;
                                zeVar.X = fj6.M0(2131754994, null);
                                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                                alertDialog$Builder.j(fj6.M0(2131751521, null), new n(a1Var2, urbVar2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, M0, z2, true);
                I.c0();
                return Boolean.TRUE;
            case 1:
                View view = (View) obj;
                dc7 dc7Var = ((lr8) obj4).b;
                return gr8.d(view, (String) obj2, (String) obj3, dc7Var.I0(), dc7Var);
            case 2:
                q78 q78Var = (q78) obj2;
                boolean[] zArr = (boolean[]) obj3;
                g78 g78Var = (g78) obj4;
                uy0 uy0Var = g78Var.c;
                Integer num = (Integer) obj;
                m78 m78Var = q78Var.v0;
                jr5 jr5Var = q78Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    q78Var.F0(null, new jz4((Object) q78Var, (byte) 27));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    gyh.c(R.raw.permission_request_location, 2131746834, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ta(new ta(new ca5((Object) q78Var, (Object) g78Var, (byte) 20), z, (byte) 10), c3 == true ? 1 : 0, (byte) 11));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    wd1 wd1Var = q78Var.Q1;
                    if (wd1Var != null) {
                        wd1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    g78Var.dismiss();
                    rlb rlbVar = ((wkb) q78Var).k2;
                    rlbVar.g1.P.b(true);
                    rlbVar.v();
                    rlbVar.s(true);
                    rlbVar.d(true);
                    return Boolean.TRUE;
                }
                byte b3 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    uba ubaVar = new uba(q78Var.getContext(), false, null, new mc7(q78Var, (byte) 9), new y73());
                    ubaVar.m(new t68(q78Var, b3));
                    ubaVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    q78Var.V1 = true;
                    q78Var.U(q78Var.c0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!t9f.h(q78Var.l1).p()) {
                    try {
                        uy0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new v41(uy0Var, jr5Var).Q(R.raw.star_premium_2, 36, nm.S2(fj6.M0(2131744051, null), -1, 2, new t68(q78Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < m78Var.getChildCount(); i2++) {
                    if (m78Var.getChildAt(i2) instanceof rd6) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new v41(uy0Var, jr5Var).I(R.raw.linkbroken, fj6.M0(2131744054, null), fj6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                q78Var.E0(null);
                g78Var.dismiss();
                return Boolean.TRUE;
            case 3:
                ch9 ch9Var = (ch9) obj2;
                vbf vbfVar = (vbf) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != ch9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) vbfVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    ci9 W = ch9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                ule uleVar2 = (ule) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(nm.o());
                int i3 = yle.xi;
                ane.X(textView, i3, uleVar2);
                ShapeDrawable Z = yle.Z(nm.M(13.0f), yle.q1(0.15f, yle.u0(i3, uleVar2)));
                wme K = ane.K(0.15f, i3);
                textView.setBackground(Z);
                ane.j(textView, Z, K, null, uleVar2);
                textView.setText(l9b.Z0(l9b.S0(l.longValue()) + " 💎", 0.75f));
                u0i.a(textView);
                textView.setOnClickListener(new rz8((EditTextBoldCursor) obj2, l, (byte) 17));
                return textView;
        }
    }

    public /* synthetic */ q(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
