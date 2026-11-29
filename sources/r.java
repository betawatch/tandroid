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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r implements sfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r(Context context, wqb wqbVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = wqbVar;
        this.b = editTextBoldCursor;
    }

    @Override // sfc
    public final Object a(Object obj) {
        byte b = this.a;
        byte b2 = 17;
        final byte b3 = 0;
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
                final wqb wqbVar = (wqb) obj3;
                Context context = (Context) obj4;
                z0 z0Var = (z0) obj;
                TL_aicompose.AiComposeTone aiComposeTone = z0Var.e;
                if (!(aiComposeTone instanceof TL_aicompose.TL_aiComposeTone)) {
                    return Boolean.FALSE;
                }
                final TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone;
                bw5 G = bw5.G(b1Var.c, wqbVar, z0Var);
                G.X(brb.b0(hm.L(12.0f), brb.v0(brb.d6, wqbVar)));
                G.k(R.drawable.msg_edit, nd6.M0(2131754993, null), new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = b3;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        wqb wqbVar2 = wqbVar;
                        b1 b1Var2 = b1Var;
                        switch (b4) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), wqbVar2);
                                s0Var.e2 = tL_aiComposeTone2;
                                s0Var.c2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.b1();
                                s0Var.V1.setText(s0Var.e2.title);
                                s0Var.W1.setText(s0Var.e2.prompt);
                                s0Var.Y1.a(s0Var.e2.author_id != 0, false);
                                s0Var.o1.setTitle(nd6.M0(2131754993, null));
                                s0Var.b2.setText(nd6.M0(2131754976, null));
                                s0Var.a1();
                                s0Var.i2.O(false);
                                s0Var.g2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, b1Var2.getContext());
                                String M0 = nd6.M0(2131754995, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M0;
                                ieVar.U = nd6.M0(2131754994, null);
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.j(nd6.M0(2131751531, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, tL_aiComposeTone.creator);
                G.b(R.drawable.msg_share, nd6.M0(2131754980, null), new rb7(b1Var, tL_aiComposeTone, context, wqbVar, (byte) 5), false);
                G.l(R.drawable.msg_delete, new bg2(b1Var, tL_aiComposeTone, (byte) 15), nd6.M0(2131754982, null), !tL_aiComposeTone.creator, true);
                boolean z2 = tL_aiComposeTone.creator;
                String M0 = nd6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                G.l(R.drawable.msg_delete, new Runnable() { // from class: g
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b4 = c4;
                        TL_aicompose.TL_aiComposeTone tL_aiComposeTone2 = tL_aiComposeTone;
                        wqb wqbVar2 = wqbVar;
                        b1 b1Var2 = b1Var;
                        switch (b4) {
                            case 0:
                                s0 s0Var = new s0(b1Var2.getContext(), wqbVar2);
                                s0Var.e2 = tL_aiComposeTone2;
                                s0Var.c2 = Long.valueOf(tL_aiComposeTone2.emoji_id);
                                s0Var.b1();
                                s0Var.V1.setText(s0Var.e2.title);
                                s0Var.W1.setText(s0Var.e2.prompt);
                                s0Var.Y1.a(s0Var.e2.author_id != 0, false);
                                s0Var.o1.setTitle(nd6.M0(2131754993, null));
                                s0Var.b2.setText(nd6.M0(2131754976, null));
                                s0Var.a1();
                                s0Var.i2.O(false);
                                s0Var.g2 = new h(b1Var2, (byte) 2);
                                s0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, b1Var2.getContext());
                                String M02 = nd6.M0(2131754995, null);
                                ie ieVar = alertDialog$Builder.a;
                                ieVar.S = M02;
                                ieVar.U = nd6.M0(2131754994, null);
                                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                                alertDialog$Builder.j(nd6.M0(2131751531, null), new o(b1Var2, tL_aiComposeTone2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, M0, z2, true);
                G.a0();
                return Boolean.TRUE;
            case 1:
                View view = (View) obj;
                s67 s67Var = ((tj8) obj4).b;
                return oj8.d(view, (String) obj2, (String) obj3, s67Var.F0(), s67Var);
            case 2:
                mz7 mz7Var = (mz7) obj2;
                boolean[] zArr = (boolean[]) obj3;
                az7 az7Var = (az7) obj4;
                dy0 dy0Var = az7Var.c;
                Integer num = (Integer) obj;
                hz7 hz7Var = mz7Var.H0;
                om5 om5Var = mz7Var.w1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    mz7Var.K0(null, new iv4((Object) mz7Var, (byte) 25));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    wye.c(R.raw.permission_request_location, 2131746997, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new sa((byte) 10, new sa((byte) 9, new i45(mz7Var, az7Var, b2), z), c3 == true ? 1 : 0));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    id1 id1Var = mz7Var.a2;
                    if (id1Var != null) {
                        id1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    az7Var.dismiss();
                    seb sebVar = ((wdb) mz7Var).u2;
                    sebVar.d1.M.b(true);
                    sebVar.v();
                    sebVar.s(true);
                    sebVar.d(true);
                    return Boolean.TRUE;
                }
                byte b4 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    k4a k4aVar = new k4a(mz7Var.getContext(), false, null, new nk7(mz7Var, (byte) 8), new f73());
                    k4aVar.n(new oy7(mz7Var, b4));
                    k4aVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    mz7Var.f2 = true;
                    mz7Var.a0(mz7Var.i0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!aec.h(mz7Var.v1).p()) {
                    try {
                        dy0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new d41(dy0Var, om5Var).Q(R.raw.star_premium_2, 36, hm.N2(nd6.M0(2131744257, null), -1, 2, new oy7(mz7Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < hz7Var.getChildCount(); i2++) {
                    if (hz7Var.getChildAt(i2) instanceof q86) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new d41(dy0Var, om5Var).I(R.raw.linkbroken, nd6.M0(2131744260, null), nd6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                mz7Var.J0(null);
                az7Var.dismiss();
                return Boolean.TRUE;
            case 3:
                u99 u99Var = (u99) obj2;
                sfc sfcVar = (sfc) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != u99Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) sfcVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    xa9 U = u99Var.U(view2);
                    if (U != null) {
                        sparseIntArray.put(U.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                wqb wqbVar2 = (wqb) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(hm.o());
                int i3 = brb.Fi;
                asb.X(textView, i3, wqbVar2);
                ShapeDrawable b0 = brb.b0(hm.L(13.0f), brb.p1(0.15f, brb.v0(i3, wqbVar2)));
                wrb K = asb.K(0.15f, i3);
                textView.setBackground(b0);
                asb.j(textView, b0, K, null, wqbVar2);
                textView.setText(h2b.R0(h2b.K0(l.longValue()) + " 💎", 0.75f));
                s1f.a(textView);
                textView.setOnClickListener(new y09((EditTextBoldCursor) obj2, l, (byte) 13));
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
