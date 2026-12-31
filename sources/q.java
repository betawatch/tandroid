// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class q implements zjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ q(Context context, wue wueVar, EditTextBoldCursor editTextBoldCursor) {
        this.a = (byte) 4;
        this.d = context;
        this.c = wueVar;
        this.b = editTextBoldCursor;
    }

    @Override // zjf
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
                final wue wueVar = (wue) obj3;
                Context context = (Context) obj4;
                y0 y0Var = (y0) obj;
                ikb ikbVar = y0Var.e;
                if (!(ikbVar instanceof kkb)) {
                    return Boolean.FALSE;
                }
                final kkb kkbVar = (kkb) ikbVar;
                wx5 I = wx5.I(a1Var.c, wueVar, y0Var);
                I.Z(ave.Z(pm.M(12.0f), ave.u0(ave.X5, wueVar)));
                I.l(R.drawable.msg_edit, rf6.M0(2131754993, null), new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        kkb kkbVar2 = kkbVar;
                        wue wueVar2 = wueVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), wueVar2);
                                r0Var.d2 = kkbVar2;
                                r0Var.b2 = Long.valueOf(kkbVar2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(rf6.M0(2131754993, null));
                                r0Var.a2.setText(rf6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, a1Var2.getContext());
                                String M0 = rf6.M0(2131754995, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M0;
                                bfVar.X = rf6.M0(2131754994, null);
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new n(a1Var2, kkbVar2, (byte) 0));
                                alertDialog$Builder.c(-1);
                                alertDialog$Builder.o();
                                break;
                        }
                    }
                }, kkbVar.creator);
                I.b(R.drawable.msg_share, rf6.M0(2131754980, null), new ic7(a1Var, kkbVar, context, wueVar, (byte) 5), false);
                I.m(R.drawable.msg_delete, new cf2(a1Var, kkbVar, (byte) 15), rf6.M0(2131754982, null), !kkbVar.creator, true);
                boolean z2 = kkbVar.creator;
                String M0 = rf6.M0(2131754995, null);
                final char c4 = c == true ? 1 : 0;
                I.m(R.drawable.msg_delete, new Runnable() { // from class: f
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = c4;
                        kkb kkbVar2 = kkbVar;
                        wue wueVar2 = wueVar;
                        a1 a1Var2 = a1Var;
                        switch (b3) {
                            case 0:
                                r0 r0Var = new r0(a1Var2.getContext(), wueVar2);
                                r0Var.d2 = kkbVar2;
                                r0Var.b2 = Long.valueOf(kkbVar2.emoji_id);
                                r0Var.W0();
                                r0Var.U1.setText(r0Var.d2.title);
                                r0Var.V1.setText(r0Var.d2.prompt);
                                r0Var.X1.a(r0Var.d2.author_id != 0, false);
                                r0Var.n1.setTitle(rf6.M0(2131754993, null));
                                r0Var.a2.setText(rf6.M0(2131754976, null));
                                r0Var.V0();
                                r0Var.h2.O(false);
                                r0Var.f2 = new g(a1Var2, (byte) 2);
                                r0Var.show();
                                break;
                            default:
                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar2, a1Var2.getContext());
                                String M02 = rf6.M0(2131754995, null);
                                bf bfVar = alertDialog$Builder.a;
                                bfVar.V = M02;
                                bfVar.X = rf6.M0(2131754994, null);
                                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                                alertDialog$Builder.j(rf6.M0(2131751521, null), new n(a1Var2, kkbVar2, (byte) 0));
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
                z77 z77Var = ((rm8) obj4).b;
                return mm8.d(view, (String) obj2, (String) obj3, z77Var.I0(), z77Var);
            case 2:
                g38 g38Var = (g38) obj2;
                boolean[] zArr = (boolean[]) obj3;
                w28 w28Var = (w28) obj4;
                jy0 jy0Var = w28Var.c;
                Integer num = (Integer) obj;
                c38 c38Var = g38Var.v0;
                do5 do5Var = g38Var.m1;
                if (num.intValue() == 0) {
                    zArr[0] = false;
                    g38Var.F0(null, new tw4((Object) g38Var, (byte) 27));
                    return Boolean.TRUE;
                }
                if (num.intValue() == 5) {
                    zArr[0] = false;
                    l6i.c(R.raw.permission_request_location, 2131746834, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, new String[]{"android.permission.ACCESS_COARSE_LOCATION"}, new va(new va(new i75((Object) g38Var, (Object) w28Var, (byte) 20), z, (byte) 10), c3 == true ? 1 : 0, (byte) 11));
                    return Boolean.FALSE;
                }
                if (num.intValue() == 6) {
                    hd1 hd1Var = g38Var.Q1;
                    if (hd1Var != null) {
                        hd1Var.a();
                    }
                    return Boolean.TRUE;
                }
                if (num.intValue() == 2) {
                    w28Var.dismiss();
                    neb nebVar = ((sdb) g38Var).k2;
                    nebVar.g1.P.b(true);
                    nebVar.v();
                    nebVar.s(true);
                    nebVar.d(true);
                    return Boolean.TRUE;
                }
                byte b3 = 3;
                if (num.intValue() == 1) {
                    zArr[0] = false;
                    u5a u5aVar = new u5a(g38Var.getContext(), false, null, new i87(g38Var, (byte) 9), new j63());
                    u5aVar.n(new j28(g38Var, b3));
                    u5aVar.show();
                    return Boolean.TRUE;
                }
                if (num.intValue() == 3) {
                    g38Var.V1 = true;
                    g38Var.U(g38Var.c0(true));
                    return Boolean.TRUE;
                }
                if (num.intValue() != 4) {
                    return Boolean.FALSE;
                }
                if (!zhf.h(g38Var.l1).p()) {
                    try {
                        jy0Var.performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    new j41(jy0Var, do5Var).Q(R.raw.star_premium_2, 36, pm.S2(rf6.M0(2131744049, null), -1, 2, new j28(g38Var, c2 == true ? 1 : 0), null)).k(true);
                    return Boolean.FALSE;
                }
                int i = 0;
                for (int i2 = 0; i2 < c38Var.getChildCount(); i2++) {
                    if (c38Var.getChildAt(i2) instanceof da6) {
                        i++;
                    }
                }
                if (i >= 3) {
                    new j41(jy0Var, do5Var).I(R.raw.linkbroken, rf6.M0(2131744052, null), rf6.G(3, "StoryLinkLimitMessage", new Object[0])).k(true);
                    return Boolean.FALSE;
                }
                zArr[0] = false;
                g38Var.E0(null);
                w28Var.dismiss();
                return Boolean.TRUE;
            case 3:
                rb9 rb9Var = (rb9) obj2;
                zjf zjfVar = (zjf) obj3;
                SparseIntArray sparseIntArray = (SparseIntArray) obj4;
                View view2 = (View) obj;
                try {
                    if (view2.getParent() != rb9Var) {
                        return Boolean.FALSE;
                    }
                    Boolean bool = (Boolean) zjfVar.a(view2);
                    boolean booleanValue = bool.booleanValue();
                    rc9 W = rb9Var.W(view2);
                    if (W != null) {
                        sparseIntArray.put(W.f, booleanValue ? 1 : 0);
                    }
                    return bool;
                } catch (Exception unused2) {
                    return Boolean.FALSE;
                }
            default:
                wue wueVar2 = (wue) obj3;
                Long l = (Long) obj;
                TextView textView = new TextView((Context) obj4);
                textView.setGravity(17);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(pm.o());
                int i3 = ave.xi;
                bwe.X(textView, i3, wueVar2);
                ShapeDrawable Z = ave.Z(pm.M(13.0f), ave.q1(0.15f, ave.u0(i3, wueVar2)));
                xve K = bwe.K(0.15f, i3);
                textView.setBackground(Z);
                bwe.j(textView, Z, K, null, wueVar2);
                textView.setText(n2b.Z0(n2b.S0(l.longValue()) + " 💎", 0.75f));
                u8i.a(textView);
                textView.setOnClickListener(new su8((EditTextBoldCursor) obj2, l, (byte) 16));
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
