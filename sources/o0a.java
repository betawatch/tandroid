// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class o0a {
    public static EditTextBoldCursor a(Context context, h8c h8cVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        n9c.X(editTextBoldCursor, l8c.d5, h8cVar);
        editTextBoldCursor.setHintText(str);
        n9c.l(editTextBoldCursor, 34, l8c.B6, h8cVar);
        n9c.l(editTextBoldCursor, 35, l8c.F6, h8cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        n9c.F(editTextBoldCursor, l8c.e6, l8c.f6, l8c.j7, h8cVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        n9c.C(editTextBoldCursor, l8c.fg, h8cVar);
        n9c.l(editTextBoldCursor, 36, l8c.gg, h8cVar);
        return editTextBoldCursor;
    }

    public static g76 b(g76 g76Var, e eVar, final a0a a0aVar, final boolean z) {
        TL_iv.textButton textbutton;
        p0a p0aVar = a0aVar.d;
        TL_keyboard.InlineButtonType inlineButtonType = (p0aVar == null || (textbutton = p0aVar.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            g76Var.b(R.drawable.media_link_24, xo6.M0(2131752150, null), new Runnable() { // from class: k0a
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    a0a a0aVar2 = a0aVar;
                    switch (b3) {
                        case 0:
                            o0a.i(a0aVar2, z2);
                            break;
                        default:
                            o0a.h(a0aVar2, z2);
                            break;
                    }
                }
            }, false);
            g76Var.b(R.drawable.msg_copy, xo6.M0(2131751690, null), new Runnable() { // from class: k0a
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    a0a a0aVar2 = a0aVar;
                    switch (b3) {
                        case 0:
                            o0a.i(a0aVar2, z2);
                            break;
                        default:
                            o0a.h(a0aVar2, z2);
                            break;
                    }
                }
            }, false);
            g76Var.b(R.drawable.left_status_profile, xo6.M0(2131745557, null), new f57((Object) eVar, (Object) a0aVar, z, (byte) 20), false);
            g76Var.c0();
            return g76Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(a0aVar, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(a0aVar, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            a0aVar.f.s3(true);
            k(eVar, z, new l0a(a0aVar, (byte) 2));
        }
        return null;
    }

    public static g76 c(g76 g76Var, e eVar, final Context context, final h8c h8cVar, final yz9 yz9Var, final boolean z) {
        int i = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            g76Var.b(R.drawable.media_link_24, xo6.M0(2131752150, null), new Runnable() { // from class: m0a
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    yz9 yz9Var2 = yz9Var;
                    h8c h8cVar2 = h8cVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            o0a.e(context2, h8cVar2, yz9Var2, z2);
                            break;
                        default:
                            o0a.d(context2, h8cVar2, yz9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            g76Var.b(R.drawable.msg_copy, xo6.M0(2131751690, null), new Runnable() { // from class: m0a
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    yz9 yz9Var2 = yz9Var;
                    h8c h8cVar2 = h8cVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            o0a.e(context2, h8cVar2, yz9Var2, z2);
                            break;
                        default:
                            o0a.d(context2, h8cVar2, yz9Var2, z2);
                            break;
                    }
                }
            }, false);
            g76Var.b(R.drawable.left_status_profile, xo6.M0(2131745557, null), new oo7(eVar, (Object) context, (Object) h8cVar, (Object) yz9Var, z, (byte) 17), false);
            g76Var.c0();
            return g76Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, h8cVar, yz9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, h8cVar, yz9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, h8cVar, yz9Var, z);
        }
        return null;
    }

    public static void d(Context context, h8c h8cVar, yz9 yz9Var, boolean z) {
        boolean c = yz9Var.c();
        int i = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, h8cVar, yz9Var, z, xo6.M0(c ? 2131745560 : 2131745564, null), xo6.M0(2131745568, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new j0a(yz9Var, (byte) 2));
    }

    public static void e(Context context, h8c h8cVar, yz9 yz9Var, boolean z) {
        boolean c = yz9Var.c();
        int i = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, h8cVar, yz9Var, z, xo6.M0(c ? 2131745559 : 2131745563, null), xo6.M0(2131745566, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new j0a(yz9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, h8c h8cVar, yz9 yz9Var, boolean z) {
        boolean c = yz9Var.c();
        LinearLayout j = dg9.j(context, 1);
        int i = 0;
        j.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        String M0 = xo6.M0(2131745567, null);
        int i2 = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, h8cVar, M0, pageButton == null ? "" : y3a.l(pageButton.text));
        j.addView(a, mgf.o(-1, 64));
        sp7 sp7Var = new sp7((Object) a, (Object) eVar, z, (Object) yz9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, h8cVar, context) : new kf(0, h8cVar, context);
        String M02 = xo6.M0(c ? 2131745558 : 2131745562, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(xo6.M0(2131747393, null), new vh(c, (Object) sp7Var, (Object) a, (Object) yz9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(xo6.M0(2131745565, null), new jk9((Object) sp7Var, (byte) 10));
            String M03 = xo6.M0(2131751521, null);
            j0a j0aVar = new j0a(yz9Var, (byte) 1);
            efVar.t0 = M03;
            efVar.u0 = j0aVar;
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
            efVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i, h8cVar);
    }

    public static void g(Context context, h8c h8cVar, yz9 yz9Var, boolean z, String str, String str2, String str3, j0a j0aVar) {
        LinearLayout j = dg9.j(context, 1);
        j.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        String M0 = xo6.M0(2131745567, null);
        int i = yz9Var.b;
        TL_iv.pageBlockButtonRow d = yz9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, h8cVar, M0, pageButton == null ? "" : y3a.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, h8cVar, str2, str3);
        j.addView(a, mgf.o(-1, 64));
        j.addView(a2, mgf.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, h8cVar, context) : new kf(0, h8cVar, context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(xo6.M0(2131747393, null), new kl8((Object) a, (Object) a2, (Object) j0aVar, (byte) 7));
        if (yz9Var.c()) {
            alertDialog$Builder.h(xo6.M0(2131751521, null), new j0a(yz9Var, (byte) 3));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, yz9Var.c() ? -3 : 0, h8cVar);
    }

    public static void h(a0a a0aVar, boolean z) {
        TL_iv.textButton textbutton;
        p0a p0aVar = a0aVar.d;
        TL_keyboard.InlineButtonType inlineButtonType = (p0aVar == null || (textbutton = p0aVar.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : y3a.l(a0aVar.e);
        a0aVar.f.s3(false);
        a0aVar.a.J(xo6.M0(z2 ? 2131745560 : 2131745564, null), xo6.M0(2131745568, null), l, false, !z, new l0a(a0aVar, (byte) 1));
    }

    public static void i(a0a a0aVar, boolean z) {
        TL_iv.textButton textbutton;
        p0a p0aVar = a0aVar.d;
        TL_keyboard.InlineButtonType inlineButtonType = (p0aVar == null || (textbutton = p0aVar.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        a0aVar.f.s3(false);
        a0aVar.a.J(xo6.M0(z2 ? 2131745559 : 2131745563, null), xo6.M0(2131745566, null), str, true, !z, new l0a(a0aVar, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, h8c h8cVar) {
        ef efVar = alertDialog$Builder.a;
        efVar.setOnShowListener(new ym4(editTextBoldCursor, (byte) 1));
        efVar.r(250L);
        if (i == 0 || !(efVar.d(i) instanceof TextView)) {
            return;
        }
        n9c.X((TextView) efVar.d(i), l8c.k7, h8cVar);
    }

    public static void k(e eVar, boolean z, n0a n0aVar) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        gq3 gq3Var = new gq3(bundle);
        gq3Var.H2 = new jk9((Object) n0aVar, (byte) 9);
        if (!z) {
            eVar.presentFragment(gq3Var);
            return;
        }
        wi0 wi0Var = new wi0();
        wi0Var.a = true;
        eVar.showAsSheet(gq3Var, wi0Var);
    }
}
