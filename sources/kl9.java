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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class kl9 {
    public static EditTextBoldCursor a(Context context, kqb kqbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        nrb.X(editTextBoldCursor, pqb.j5, kqbVar);
        editTextBoldCursor.setHintText(str);
        nrb.l(editTextBoldCursor, 34, pqb.H6, kqbVar);
        nrb.l(editTextBoldCursor, 35, pqb.L6, kqbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        nrb.F(editTextBoldCursor, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        nrb.C(editTextBoldCursor, pqb.lg, kqbVar);
        nrb.l(editTextBoldCursor, 36, pqb.mg, kqbVar);
        return editTextBoldCursor;
    }

    public static gv5 b(gv5 gv5Var, e eVar, final wk9 wk9Var, final boolean z) {
        TL_iv.textButton textbutton;
        ll9 ll9Var = wk9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ll9Var == null || (textbutton = ll9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            gv5Var.b(R.drawable.media_link_24, sc6.M0(2131752183, null), new Runnable() { // from class: gl9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    wk9 wk9Var2 = wk9Var;
                    switch (b3) {
                        case 0:
                            kl9.i(wk9Var2, z2);
                            break;
                        default:
                            kl9.h(wk9Var2, z2);
                            break;
                    }
                }
            }, false);
            gv5Var.b(R.drawable.msg_copy, sc6.M0(2131751724, null), new Runnable() { // from class: gl9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    wk9 wk9Var2 = wk9Var;
                    switch (b3) {
                        case 0:
                            kl9.i(wk9Var2, z2);
                            break;
                        default:
                            kl9.h(wk9Var2, z2);
                            break;
                    }
                }
            }, false);
            gv5Var.b(R.drawable.left_status_profile, sc6.M0(2131745718, null), new zs6((Object) eVar, (Object) wk9Var, z, (byte) 18), false);
            gv5Var.c0();
            return gv5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(wk9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(wk9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            wk9Var.f.n3(true);
            k(eVar, z, new hl9(wk9Var, (byte) 2));
        }
        return null;
    }

    public static gv5 c(gv5 gv5Var, e eVar, final Context context, final kqb kqbVar, final uk9 uk9Var, final boolean z) {
        int i = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            gv5Var.b(R.drawable.media_link_24, sc6.M0(2131752183, null), new Runnable() { // from class: il9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    uk9 uk9Var2 = uk9Var;
                    kqb kqbVar2 = kqbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            kl9.e(context2, kqbVar2, uk9Var2, z2);
                            break;
                        default:
                            kl9.d(context2, kqbVar2, uk9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            gv5Var.b(R.drawable.msg_copy, sc6.M0(2131751724, null), new Runnable() { // from class: il9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    uk9 uk9Var2 = uk9Var;
                    kqb kqbVar2 = kqbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            kl9.e(context2, kqbVar2, uk9Var2, z2);
                            break;
                        default:
                            kl9.d(context2, kqbVar2, uk9Var2, z2);
                            break;
                    }
                }
            }, false);
            gv5Var.b(R.drawable.left_status_profile, sc6.M0(2131745718, null), new dc7(eVar, (Object) context, (Object) kqbVar, (Object) uk9Var, z, (byte) 17), false);
            gv5Var.c0();
            return gv5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, kqbVar, uk9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, kqbVar, uk9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, kqbVar, uk9Var, z);
        }
        return null;
    }

    public static void d(Context context, kqb kqbVar, uk9 uk9Var, boolean z) {
        boolean c = uk9Var.c();
        int i = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, kqbVar, uk9Var, z, sc6.M0(c ? 2131745721 : 2131745725, null), sc6.M0(2131745729, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new fl9(uk9Var, (byte) 2));
    }

    public static void e(Context context, kqb kqbVar, uk9 uk9Var, boolean z) {
        boolean c = uk9Var.c();
        int i = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, kqbVar, uk9Var, z, sc6.M0(c ? 2131745720 : 2131745724, null), sc6.M0(2131745727, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new fl9(uk9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, kqb kqbVar, uk9 uk9Var, boolean z) {
        boolean c = uk9Var.c();
        LinearLayout j = ck9.j(context, 1);
        int i = 0;
        j.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = sc6.M0(2131745728, null);
        int i2 = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, kqbVar, M0, pageButton == null ? "" : uo9.l(pageButton.text));
        j.addView(a, que.o(-1, 64));
        tc7 tc7Var = new tc7((Object) a, (Object) eVar, z, (Object) uk9Var, (byte) 11);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, kqbVar, context) : new md(0, kqbVar, context);
        String M02 = sc6.M0(c ? 2131745719 : 2131745723, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(sc6.M0(2131747550, null), new zf(c, (Object) tc7Var, (Object) a, (Object) uk9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(sc6.M0(2131745726, null), new ud9(tc7Var, (byte) 6));
            String M03 = sc6.M0(2131751555, null);
            fl9 fl9Var = new fl9(uk9Var, (byte) 1);
            hdVar.q0 = M03;
            hdVar.r0 = fl9Var;
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
            hdVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i, kqbVar);
    }

    public static void g(Context context, kqb kqbVar, uk9 uk9Var, boolean z, String str, String str2, String str3, fl9 fl9Var) {
        LinearLayout j = ck9.j(context, 1);
        j.setPadding(gl.M(24.0f), 0, gl.M(24.0f), 0);
        String M0 = sc6.M0(2131745728, null);
        int i = uk9Var.b;
        TL_iv.pageBlockButtonRow d = uk9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, kqbVar, M0, pageButton == null ? "" : uo9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, kqbVar, str2, str3);
        j.addView(a, que.o(-1, 64));
        j.addView(a2, que.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, kqbVar, context) : new md(0, kqbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(sc6.M0(2131747550, null), new n68((Object) a, (Object) a2, (Object) fl9Var, (byte) 7));
        if (uk9Var.c()) {
            alertDialog$Builder.h(sc6.M0(2131751555, null), new fl9(uk9Var, (byte) 3));
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, uk9Var.c() ? -3 : 0, kqbVar);
    }

    public static void h(wk9 wk9Var, boolean z) {
        TL_iv.textButton textbutton;
        ll9 ll9Var = wk9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ll9Var == null || (textbutton = ll9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : uo9.l(wk9Var.e);
        wk9Var.f.n3(false);
        wk9Var.a.I(sc6.M0(z2 ? 2131745721 : 2131745725, null), sc6.M0(2131745729, null), l, false, !z, new hl9(wk9Var, (byte) 1));
    }

    public static void i(wk9 wk9Var, boolean z) {
        TL_iv.textButton textbutton;
        ll9 ll9Var = wk9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (ll9Var == null || (textbutton = ll9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        wk9Var.f.n3(false);
        wk9Var.a.I(sc6.M0(z2 ? 2131745720 : 2131745724, null), sc6.M0(2131745727, null), str, true, !z, new hl9(wk9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, kqb kqbVar) {
        hd hdVar = alertDialog$Builder.a;
        hdVar.setOnShowListener(new bf4(editTextBoldCursor, (byte) 1));
        hdVar.q(250L);
        if (i == 0 || !(hdVar.c(i) instanceof TextView)) {
            return;
        }
        nrb.X((TextView) hdVar.c(i), pqb.q7, kqbVar);
    }

    public static void k(e eVar, boolean z, jl9 jl9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        dk3 dk3Var = new dk3(bundle);
        dk3Var.E2 = new ud9(jl9Var, (byte) 5);
        if (!z) {
            eVar.presentFragment(dk3Var);
            return;
        }
        bg0 bg0Var = new bg0();
        bg0Var.a = true;
        eVar.showAsSheet(dk3Var, bg0Var);
    }
}
