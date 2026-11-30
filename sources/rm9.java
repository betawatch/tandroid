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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public abstract class rm9 {
    public static EditTextBoldCursor a(Context context, trb trbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        vsb.X(editTextBoldCursor, xrb.j5, trbVar);
        editTextBoldCursor.setHintText(str);
        vsb.l(editTextBoldCursor, 34, xrb.H6, trbVar);
        vsb.l(editTextBoldCursor, 35, xrb.L6, trbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        vsb.F(editTextBoldCursor, xrb.k6, xrb.l6, xrb.p7, trbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        vsb.C(editTextBoldCursor, xrb.lg, trbVar);
        vsb.l(editTextBoldCursor, 36, xrb.mg, trbVar);
        return editTextBoldCursor;
    }

    public static jw5 b(jw5 jw5Var, e eVar, final dm9 dm9Var, final boolean z) {
        TL_iv.textButton textbutton;
        sm9 sm9Var = dm9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (sm9Var == null || (textbutton = sm9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            jw5Var.b(R.drawable.media_link_24, xd6.M0(2131752183, null), new Runnable() { // from class: nm9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    dm9 dm9Var2 = dm9Var;
                    switch (b3) {
                        case 0:
                            rm9.i(dm9Var2, z2);
                            break;
                        default:
                            rm9.h(dm9Var2, z2);
                            break;
                    }
                }
            }, false);
            jw5Var.b(R.drawable.msg_copy, xd6.M0(2131751724, null), new Runnable() { // from class: nm9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    dm9 dm9Var2 = dm9Var;
                    switch (b3) {
                        case 0:
                            rm9.i(dm9Var2, z2);
                            break;
                        default:
                            rm9.h(dm9Var2, z2);
                            break;
                    }
                }
            }, false);
            jw5Var.b(R.drawable.left_status_profile, xd6.M0(2131745718, null), new bu6((Object) eVar, (Object) dm9Var, z, (byte) 18), false);
            jw5Var.c0();
            return jw5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(dm9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(dm9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            dm9Var.f.n3(true);
            k(eVar, z, new om9(dm9Var, (byte) 2));
        }
        return null;
    }

    public static jw5 c(jw5 jw5Var, e eVar, final Context context, final trb trbVar, final bm9 bm9Var, final boolean z) {
        int i = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            jw5Var.b(R.drawable.media_link_24, xd6.M0(2131752183, null), new Runnable() { // from class: pm9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    bm9 bm9Var2 = bm9Var;
                    trb trbVar2 = trbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            rm9.e(context2, trbVar2, bm9Var2, z2);
                            break;
                        default:
                            rm9.d(context2, trbVar2, bm9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            jw5Var.b(R.drawable.msg_copy, xd6.M0(2131751724, null), new Runnable() { // from class: pm9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    bm9 bm9Var2 = bm9Var;
                    trb trbVar2 = trbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            rm9.e(context2, trbVar2, bm9Var2, z2);
                            break;
                        default:
                            rm9.d(context2, trbVar2, bm9Var2, z2);
                            break;
                    }
                }
            }, false);
            jw5Var.b(R.drawable.left_status_profile, xd6.M0(2131745718, null), new fd7(eVar, (Object) context, (Object) trbVar, (Object) bm9Var, z, (byte) 17), false);
            jw5Var.c0();
            return jw5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, trbVar, bm9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, trbVar, bm9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, trbVar, bm9Var, z);
        }
        return null;
    }

    public static void d(Context context, trb trbVar, bm9 bm9Var, boolean z) {
        boolean c = bm9Var.c();
        int i = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, trbVar, bm9Var, z, xd6.M0(c ? 2131745721 : 2131745725, null), xd6.M0(2131745729, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new mm9(bm9Var, (byte) 2));
    }

    public static void e(Context context, trb trbVar, bm9 bm9Var, boolean z) {
        boolean c = bm9Var.c();
        int i = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, trbVar, bm9Var, z, xd6.M0(c ? 2131745720 : 2131745724, null), xd6.M0(2131745727, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new mm9(bm9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, trb trbVar, bm9 bm9Var, boolean z) {
        boolean c = bm9Var.c();
        LinearLayout i = jl9.i(context, 1);
        int i2 = 0;
        i.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
        String M0 = xd6.M0(2131745728, null);
        int i3 = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, trbVar, M0, pageButton == null ? "" : cq9.l(pageButton.text));
        i.addView(a, rwe.o(-1, 64));
        vd7 vd7Var = new vd7((Object) a, (Object) eVar, z, (Object) bm9Var, (byte) 11);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, trbVar, context) : new nd(0, trbVar, context);
        String M02 = xd6.M0(c ? 2131745719 : 2131745723, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(xd6.M0(2131747550, null), new ag(c, (Object) vd7Var, (Object) a, (Object) bm9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(xd6.M0(2131745726, null), new pi9(vd7Var, (byte) 5));
            String M03 = xd6.M0(2131751555, null);
            mm9 mm9Var = new mm9(bm9Var, (byte) 1);
            idVar.q0 = M03;
            idVar.r0 = mm9Var;
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            idVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i2, trbVar);
    }

    public static void g(Context context, trb trbVar, bm9 bm9Var, boolean z, String str, String str2, String str3, mm9 mm9Var) {
        LinearLayout i = jl9.i(context, 1);
        i.setPadding(hl.M(24.0f), 0, hl.M(24.0f), 0);
        String M0 = xd6.M0(2131745728, null);
        int i2 = bm9Var.b;
        TL_iv.pageBlockButtonRow d = bm9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, trbVar, M0, pageButton == null ? "" : cq9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, trbVar, str2, str3);
        i.addView(a, rwe.o(-1, 64));
        i.addView(a2, rwe.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, trbVar, context) : new nd(0, trbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(xd6.M0(2131747550, null), new u78((Object) a, (Object) a2, (Object) mm9Var, (byte) 7));
        if (bm9Var.c()) {
            alertDialog$Builder.h(xd6.M0(2131751555, null), new mm9(bm9Var, (byte) 3));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, bm9Var.c() ? -3 : 0, trbVar);
    }

    public static void h(dm9 dm9Var, boolean z) {
        TL_iv.textButton textbutton;
        sm9 sm9Var = dm9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (sm9Var == null || (textbutton = sm9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : cq9.l(dm9Var.e);
        dm9Var.f.n3(false);
        dm9Var.a.I(xd6.M0(z2 ? 2131745721 : 2131745725, null), xd6.M0(2131745729, null), l, false, !z, new om9(dm9Var, (byte) 1));
    }

    public static void i(dm9 dm9Var, boolean z) {
        TL_iv.textButton textbutton;
        sm9 sm9Var = dm9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (sm9Var == null || (textbutton = sm9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        dm9Var.f.n3(false);
        dm9Var.a.I(xd6.M0(z2 ? 2131745720 : 2131745724, null), xd6.M0(2131745727, null), str, true, !z, new om9(dm9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, trb trbVar) {
        id idVar = alertDialog$Builder.a;
        idVar.setOnShowListener(new hf4(editTextBoldCursor, (byte) 1));
        idVar.q(250L);
        if (i == 0 || !(idVar.c(i) instanceof TextView)) {
            return;
        }
        vsb.X((TextView) idVar.c(i), xrb.q7, trbVar);
    }

    public static void k(e eVar, boolean z, qm9 qm9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        gk3 gk3Var = new gk3(bundle);
        gk3Var.E2 = new pi9(qm9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(gk3Var);
            return;
        }
        bg0 bg0Var = new bg0();
        bg0Var.a = true;
        eVar.showAsSheet(gk3Var, bg0Var);
    }
}
