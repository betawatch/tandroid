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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements hfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r(Context context, kqb kqbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = kqbVar;
        this.b = editTextBoldCursor;
    }

    @Override // hfc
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
                final b1 b1Var = (b1) obj2;
                final kqb kqbVar = (kqb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (!(aiComposeTone instanceof TL_aicompose.TL_aiComposeTone)) {
                    return Boolean.FALSE;
                }
                final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                gv5 I = gv5.I(b1Var.c, kqbVar, z0Var);
                I.Z(pqb.b0(gl.M(12.0f), pqb.v0(pqb.d6, kqbVar)));
                I.l(R.drawable.msg_edit, sc6.M0(2131754993, null), new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        kqb kqbVar2 = kqbVar;
                        b1 b1Var2 = b1Var;
                        switch (b3) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), kqbVar2);
                                s0Var.e2 = tL_aiComposeTone2;
                                s0Var.c2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.b1();
                                s0Var.V1.setText(s0Var.e2.title);
                                s0Var.W1.setText(s0Var.e2.prompt);
                                s0Var.Y1.a(s0Var.e2.author_id != 0, false);
                                s0Var.o1.setTitle(sc6.M0(2131754993, null));
                                s0Var.b2.setText(sc6.M0(2131754976, null));
                                s0Var.a1();
                                s0Var.i2.O(false);
                                s0Var.g2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, b1Var2.getContext());
                                String M0 = sc6.M0(2131754995, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M0;
                                hdVar.U = sc6.M0(2131754994, null);
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, tL_aiComposeTone.creator);
                I.b(R.drawable.msg_share, sc6.M0(2131754980, null), new va7(b1Var, tL_aiComposeTone, context, kqbVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new ef2(b1Var, tL_aiComposeTone, (byte) 15), sc6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                boolean z2 = tL_aiComposeTone.creator;
                String M0 = sc6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = c4;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        kqb kqbVar2 = kqbVar;
                        b1 b1Var2 = b1Var;
                        switch (b3) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), kqbVar2);
                                s0Var.e2 = tL_aiComposeTone2;
                                s0Var.c2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.b1();
                                s0Var.V1.setText(s0Var.e2.title);
                                s0Var.W1.setText(s0Var.e2.prompt);
                                s0Var.Y1.a(s0Var.e2.author_id != 0, false);
                                s0Var.o1.setTitle(sc6.M0(2131754993, null));
                                s0Var.b2.setText(sc6.M0(2131754976, null));
                                s0Var.a1();
                                s0Var.i2.O(false);
                                s0Var.g2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar2, b1Var2.getContext());
                                String M02 = sc6.M0(2131754995, null);
                                hd hdVar = alertDialog$Builder.a;
                                hdVar.S = M02;
                                hdVar.U = sc6.M0(2131754994, null);
                                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                                alertDialog$Builder.j(sc6.M0(2131751555, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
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
                y57 y57Var = ((jj8) obj4).b;
                return ej8.d(view, (String) obj2, (String) obj3, y57Var.F0(), y57Var);
            case 2:
                az7 az7Var = (az7) obj2;
                boolean[] zArr = (boolean[]) obj3;
                py7 py7Var = (py7) obj4;
                ex0 ex0Var = py7Var.c;
                Integer num = (Integer) obj;
                vy7 vy7Var = az7Var.B0;
                tl5 tl5Var = az7Var.q1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    az7Var.K0(null, new vu4((Object) az7Var, (byte) 25));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    kye.c(R.raw.permission_request_location, 2131747021, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new ra((byte) 10, new ra((byte) 9, new s45(az7Var, py7Var, (byte) 16), z), c3 == true ? 1 : 0));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    ic1 ic1Var = az7Var.U1;
                    if (ic1Var != null) {
                        ic1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    py7Var.dismiss();
                    jeb jebVar = ((ndb) az7Var).o2;
                    jebVar.d1.M.b(true);
                    jebVar.v();
                    jebVar.s(true);
                    jebVar.d(true);
                    return Boolean.TRUE;
                }
                byte b3 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    c4a c4aVar = new c4a(az7Var.getContext(), false, null, new sj7(az7Var, (byte) 8), new g63());
                    c4aVar.n(new dy7(az7Var, b3));
                    c4aVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    az7Var.Z1 = true;
                    az7Var.a0(az7Var.i0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!pdc.h(az7Var.p1).p()) {
                    try {
                        ex0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new e31(ex0Var, tl5Var).Q(R.raw.star_premium_2, 36, gl.O2(sc6.M0(2131744281, null), -1, 2, new dy7(az7Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < vy7Var.getChildCount(); i2++) {
                    if (vy7Var.getChildAt(i2) instanceof v76) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new e31(ex0Var, tl5Var).I(R.raw.linkbroken, sc6.M0(2131744284, null), sc6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                az7Var.J0(null);
                py7Var.dismiss();
                return Boolean.TRUE;
            case 3:
                l99 l99Var = (l99) obj2;
                hfc hfcVar = (hfc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != l99Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) hfcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    na9 U = l99Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                kqb kqbVar2 = (kqb) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(gl.o());
                int i3 = pqb.Fi;
                nrb.X(textView, i3, kqbVar2);
                ShapeDrawable b0 = pqb.b0(gl.M(13.0f), pqb.p1(0.15f, pqb.v0(i3, kqbVar2)));
                jrb K = nrb.K(0.15f, i3);
                textView.setBackground(b0);
                nrb.j(textView, b0, K, null, kqbVar2);
                textView.setText(b2b.Q0(b2b.J0(l.longValue()) + " 💎", 0.75f));
                g1f.a(textView);
                textView.setOnClickListener(new sz8((EditTextBoldCursor) obj2, l, (byte) 14));
                return textView;
        }
    }

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
