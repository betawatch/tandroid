// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements dxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q(Context context, z6c z6cVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = z6cVar;
        this.b = editTextBoldCursor;
    }

    @Override // dxc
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
                final z6c z6cVar = (z6c) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = y0Var.e;
                if (!(aiComposeTone instanceof TL_aicompose.TL_aiComposeTone)) {
                    return Boolean.FALSE;
                }
                final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                d76 I = d76.I(a1Var.c, z6cVar, y0Var);
                I.Z(d7c.Z(cn.M(12.0f), d7c.u0(d7c.X5, z6cVar)));
                I.l(R.drawable.msg_edit, uo6.M0(2131754993, null), new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        z6c z6cVar2 = z6cVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), z6cVar2);
                                r0Var.d2 = tL_aiComposeTone2;
                                r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(uo6.M0(2131754993, null));
                                r0Var.a2.setText(uo6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, a1Var2.getContext());
                                String M0 = uo6.M0(2131754995, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M0;
                                efVar.X = uo6.M0(2131754994, null);
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(uo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, tL_aiComposeTone.creator);
                I.b(R.drawable.msg_share, uo6.M0(2131754980, null), new xl7(a1Var, tL_aiComposeTone, context, z6cVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new hj2(a1Var, tL_aiComposeTone, (byte) 15), uo6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                boolean z2 = tL_aiComposeTone.creator;
                String M0 = uo6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = c4;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        z6c z6cVar2 = z6cVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), z6cVar2);
                                r0Var.d2 = tL_aiComposeTone2;
                                r0Var.b2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(uo6.M0(2131754993, null));
                                r0Var.a2.setText(uo6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar2, a1Var2.getContext());
                                String M02 = uo6.M0(2131754995, null);
                                ef efVar = alertDialog$Builder.a;
                                efVar.V = M02;
                                efVar.X = uo6.M0(2131754994, null);
                                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                                alertDialog$Builder.j(uo6.M0(2131751521, null), new n(a1Var2, tL_aiComposeTone2, (byte) 0));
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
                qh7 qh7Var = ((ix8) obj4).b;
                return dx8.d(view, (String) obj2, (String) obj3, qh7Var.I0(), qh7Var);
            case 2:
                xc8 xc8Var = (xc8) obj2;
                boolean[] zArr = (boolean[]) obj3;
                nc8 nc8Var = (nc8) obj4;
                yz0 yz0Var = nc8Var.c;
                Integer num = (Integer) obj;
                tc8 tc8Var = xc8Var.v0;
                bx5 bx5Var = xc8Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    xc8Var.F0(null, new m35((Object) xc8Var, (byte) 27));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    zif.c(R.raw.permission_request_location, 2131746867, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va((byte) 11, new va((byte) 10, new fe5((Object) xc8Var, (Object) nc8Var, (byte) 21), z), c3 == true ? 1 : 0));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    if1 if1Var = xc8Var.Q1;
                    if (if1Var != null) {
                        if1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    nc8Var.dismiss();
                    uub uubVar = ((ytb) xc8Var).k2;
                    uubVar.g1.P.b(true);
                    uubVar.v();
                    uubVar.s(true);
                    uubVar.d(true);
                    return Boolean.TRUE;
                }
                byte b3 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    cja cjaVar = new cja(xc8Var.getContext(), false, null, new bi7(xc8Var, (byte) 9), new ab3());
                    cjaVar.m(new zb8(xc8Var, b3));
                    cjaVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    xc8Var.V1 = true;
                    xc8Var.U(xc8Var.c0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!yuc.h(xc8Var.l1).p()) {
                    try {
                        yz0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new b61(yz0Var, bx5Var).Q(R.raw.star_premium_2, 36, cn.R2(uo6.M0(2131744085, null), -1, 2, new zb8(xc8Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < tc8Var.getChildCount(); i2++) {
                    if (tc8Var.getChildAt(i2) instanceof wj6) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new b61(yz0Var, bx5Var).I(R.raw.linkbroken, uo6.M0(2131744088, null), uo6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                xc8Var.E0(null);
                nc8Var.dismiss();
                return Boolean.TRUE;
            case 3:
                un9 un9Var = (un9) obj2;
                dxc dxcVar = (dxc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != un9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) dxcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    vo9 W = un9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                z6c z6cVar2 = (z6c) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(cn.o());
                int i3 = d7c.xi;
                f8c.X(textView, i3, z6cVar2);
                ShapeDrawable Z = d7c.Z(cn.M(13.0f), d7c.q1(0.15f, d7c.u0(i3, z6cVar2)));
                b8c K = f8c.K(0.15f, i3);
                textView.setBackground(Z);
                f8c.j(textView, Z, K, null, z6cVar2);
                textView.setText(eib.Z0(eib.S0(l.longValue()) + " 💎", 0.75f));
                slf.a(textView);
                textView.setOnClickListener(new t59((EditTextBoldCursor) obj2, l, (byte) 17));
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
