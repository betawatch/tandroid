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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class nz9 {
    public static EditTextBoldCursor a(Context context, z6c z6cVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        f8c.X(editTextBoldCursor, d7c.d5, z6cVar);
        editTextBoldCursor.setHintText(str);
        f8c.l(editTextBoldCursor, 34, d7c.B6, z6cVar);
        f8c.l(editTextBoldCursor, 35, d7c.F6, z6cVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        f8c.F(editTextBoldCursor, d7c.e6, d7c.f6, d7c.j7, z6cVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        f8c.C(editTextBoldCursor, d7c.fg, z6cVar);
        f8c.l(editTextBoldCursor, 36, d7c.gg, z6cVar);
        return editTextBoldCursor;
    }

    public static d76 b(d76 d76Var, e eVar, final zy9 zy9Var, final boolean z) {
        TL_iv.textButton textbutton;
        oz9 oz9Var = zy9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (oz9Var == null || (textbutton = oz9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            d76Var.b(R.drawable.media_link_24, uo6.M0(2131752150, null), new Runnable() { // from class: jz9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    zy9 zy9Var2 = zy9Var;
                    switch (b3) {
                        case 0:
                            nz9.i(zy9Var2, z2);
                            break;
                        default:
                            nz9.h(zy9Var2, z2);
                            break;
                    }
                }
            }, false);
            d76Var.b(R.drawable.msg_copy, uo6.M0(2131751690, null), new Runnable() { // from class: jz9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    zy9 zy9Var2 = zy9Var;
                    switch (b3) {
                        case 0:
                            nz9.i(zy9Var2, z2);
                            break;
                        default:
                            nz9.h(zy9Var2, z2);
                            break;
                    }
                }
            }, false);
            d76Var.b(R.drawable.left_status_profile, uo6.M0(2131745560, null), new r47((Object) eVar, (Object) zy9Var, z, (byte) 20), false);
            d76Var.c0();
            return d76Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(zy9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(zy9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            zy9Var.f.t3(true);
            k(eVar, z, new kz9(zy9Var, (byte) 2));
        }
        return null;
    }

    public static d76 c(d76 d76Var, e eVar, final Context context, final z6c z6cVar, final xy9 xy9Var, final boolean z) {
        int i = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            d76Var.b(R.drawable.media_link_24, uo6.M0(2131752150, null), new Runnable() { // from class: lz9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    xy9 xy9Var2 = xy9Var;
                    z6c z6cVar2 = z6cVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            nz9.e(context2, z6cVar2, xy9Var2, z2);
                            break;
                        default:
                            nz9.d(context2, z6cVar2, xy9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            d76Var.b(R.drawable.msg_copy, uo6.M0(2131751690, null), new Runnable() { // from class: lz9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    xy9 xy9Var2 = xy9Var;
                    z6c z6cVar2 = z6cVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            nz9.e(context2, z6cVar2, xy9Var2, z2);
                            break;
                        default:
                            nz9.d(context2, z6cVar2, xy9Var2, z2);
                            break;
                    }
                }
            }, false);
            d76Var.b(R.drawable.left_status_profile, uo6.M0(2131745560, null), new bo7(eVar, (Object) context, (Object) z6cVar, (Object) xy9Var, z, (byte) 17), false);
            d76Var.c0();
            return d76Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, z6cVar, xy9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, z6cVar, xy9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, z6cVar, xy9Var, z);
        }
        return null;
    }

    public static void d(Context context, z6c z6cVar, xy9 xy9Var, boolean z) {
        boolean c = xy9Var.c();
        int i = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, z6cVar, xy9Var, z, uo6.M0(c ? 2131745563 : 2131745567, null), uo6.M0(2131745571, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new iz9(xy9Var, (byte) 2));
    }

    public static void e(Context context, z6c z6cVar, xy9 xy9Var, boolean z) {
        boolean c = xy9Var.c();
        int i = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, z6cVar, xy9Var, z, uo6.M0(c ? 2131745562 : 2131745566, null), uo6.M0(2131745569, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new iz9(xy9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, z6c z6cVar, xy9 xy9Var, boolean z) {
        boolean c = xy9Var.c();
        LinearLayout j = hd9.j(context, 1);
        int i = 0;
        j.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        String M0 = uo6.M0(2131745570, null);
        int i2 = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, z6cVar, M0, pageButton == null ? "" : x2a.l(pageButton.text));
        j.addView(a, eff.o(-1, 64));
        fp7 fp7Var = new fp7(a, eVar, z, xy9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, z6cVar, context) : new kf(0, z6cVar, context);
        String M02 = uo6.M0(c ? 2131745561 : 2131745565, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(uo6.M0(2131747396, null), new vh(c, (Object) fp7Var, (Object) a, (Object) xy9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(uo6.M0(2131745568, null), new zj9((Object) fp7Var, (byte) 9));
            String M03 = uo6.M0(2131751521, null);
            iz9 iz9Var = new iz9(xy9Var, (byte) 1);
            efVar.t0 = M03;
            efVar.u0 = iz9Var;
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
            efVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i, z6cVar);
    }

    public static void g(Context context, z6c z6cVar, xy9 xy9Var, boolean z, String str, String str2, String str3, iz9 iz9Var) {
        LinearLayout j = hd9.j(context, 1);
        j.setPadding(cn.M(24.0f), 0, cn.M(24.0f), 0);
        String M0 = uo6.M0(2131745570, null);
        int i = xy9Var.b;
        TL_iv.pageBlockButtonRow d = xy9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, z6cVar, M0, pageButton == null ? "" : x2a.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, z6cVar, str2, str3);
        j.addView(a, eff.o(-1, 64));
        j.addView(a2, eff.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, z6cVar, context) : new kf(0, z6cVar, context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(uo6.M0(2131747396, null), new jk8((Object) a, (Object) a2, (Object) iz9Var, (byte) 7));
        if (xy9Var.c()) {
            alertDialog$Builder.h(uo6.M0(2131751521, null), new iz9(xy9Var, (byte) 3));
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, xy9Var.c() ? -3 : 0, z6cVar);
    }

    public static void h(zy9 zy9Var, boolean z) {
        TL_iv.textButton textbutton;
        oz9 oz9Var = zy9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (oz9Var == null || (textbutton = oz9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : x2a.l(zy9Var.e);
        zy9Var.f.t3(false);
        zy9Var.a.J(uo6.M0(z2 ? 2131745563 : 2131745567, null), uo6.M0(2131745571, null), l, false, !z, new kz9(zy9Var, (byte) 1));
    }

    public static void i(zy9 zy9Var, boolean z) {
        TL_iv.textButton textbutton;
        oz9 oz9Var = zy9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (oz9Var == null || (textbutton = oz9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        zy9Var.f.t3(false);
        zy9Var.a.J(uo6.M0(z2 ? 2131745562 : 2131745566, null), uo6.M0(2131745569, null), str, true, !z, new kz9(zy9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, z6c z6cVar) {
        ef efVar = alertDialog$Builder.a;
        efVar.setOnShowListener(new wm4(editTextBoldCursor, (byte) 1));
        efVar.r(250L);
        if (i == 0 || !(efVar.d(i) instanceof TextView)) {
            return;
        }
        f8c.X((TextView) efVar.d(i), d7c.k7, z6cVar);
    }

    public static void k(e eVar, boolean z, mz9 mz9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        eq3 eq3Var = new eq3(bundle);
        eq3Var.H2 = new zj9((Object) mz9Var, (byte) 8);
        if (!z) {
            eVar.presentFragment(eq3Var);
            return;
        }
        wi0 wi0Var = new wi0();
        wi0Var.a = true;
        eVar.showAsSheet(eq3Var, wi0Var);
    }
}
