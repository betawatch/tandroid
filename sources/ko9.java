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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public abstract class ko9 {
    public static EditTextBoldCursor a(Context context, stb stbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        uub.X(editTextBoldCursor, wtb.j5, stbVar);
        editTextBoldCursor.setHintText(str);
        uub.l(editTextBoldCursor, 34, wtb.H6, stbVar);
        uub.l(editTextBoldCursor, 35, wtb.L6, stbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        uub.F(editTextBoldCursor, wtb.k6, wtb.l6, wtb.p7, stbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        uub.C(editTextBoldCursor, wtb.lg, stbVar);
        uub.l(editTextBoldCursor, 36, wtb.mg, stbVar);
        return editTextBoldCursor;
    }

    public static dy5 b(dy5 dy5Var, e eVar, final wn9 wn9Var, final boolean z) {
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (lo9Var == null || (textbutton = lo9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            dy5Var.b(R.drawable.media_link_24, qf6.M0(2131752183, null), new Runnable() { // from class: go9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    wn9 wn9Var2 = wn9Var;
                    switch (b3) {
                        case 0:
                            ko9.i(wn9Var2, z2);
                            break;
                        default:
                            ko9.h(wn9Var2, z2);
                            break;
                    }
                }
            }, false);
            dy5Var.b(R.drawable.msg_copy, qf6.M0(2131751724, null), new Runnable() { // from class: go9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    wn9 wn9Var2 = wn9Var;
                    switch (b3) {
                        case 0:
                            ko9.i(wn9Var2, z2);
                            break;
                        default:
                            ko9.h(wn9Var2, z2);
                            break;
                    }
                }
            }, false);
            dy5Var.b(R.drawable.left_status_profile, qf6.M0(2131745710, null), new tv6((Object) eVar, (Object) wn9Var, z, (byte) 18), false);
            dy5Var.c0();
            return dy5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(wn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(wn9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            wn9Var.f.r3(true);
            k(eVar, z, new ho9(wn9Var, (byte) 2));
        }
        return null;
    }

    public static dy5 c(dy5 dy5Var, e eVar, final Context context, final stb stbVar, final un9 un9Var, final boolean z) {
        int i = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            dy5Var.b(R.drawable.media_link_24, qf6.M0(2131752183, null), new Runnable() { // from class: io9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    un9 un9Var2 = un9Var;
                    stb stbVar2 = stbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            ko9.e(context2, stbVar2, un9Var2, z2);
                            break;
                        default:
                            ko9.d(context2, stbVar2, un9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            dy5Var.b(R.drawable.msg_copy, qf6.M0(2131751724, null), new Runnable() { // from class: io9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    un9 un9Var2 = un9Var;
                    stb stbVar2 = stbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            ko9.e(context2, stbVar2, un9Var2, z2);
                            break;
                        default:
                            ko9.d(context2, stbVar2, un9Var2, z2);
                            break;
                    }
                }
            }, false);
            dy5Var.b(R.drawable.left_status_profile, qf6.M0(2131745710, null), new af7(eVar, (Object) context, (Object) stbVar, (Object) un9Var, z, (byte) 17), false);
            dy5Var.c0();
            return dy5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, stbVar, un9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, stbVar, un9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, stbVar, un9Var, z);
        }
        return null;
    }

    public static void d(Context context, stb stbVar, un9 un9Var, boolean z) {
        boolean c = un9Var.c();
        int i = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, stbVar, un9Var, z, qf6.M0(c ? 2131745713 : 2131745717, null), qf6.M0(2131745721, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new fo9(un9Var, (byte) 2));
    }

    public static void e(Context context, stb stbVar, un9 un9Var, boolean z) {
        boolean c = un9Var.c();
        int i = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, stbVar, un9Var, z, qf6.M0(c ? 2131745712 : 2131745716, null), qf6.M0(2131745719, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new fo9(un9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, stb stbVar, un9 un9Var, boolean z) {
        boolean c = un9Var.c();
        LinearLayout i = ep9.i(context, 1);
        int i2 = 0;
        i.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
        String M0 = qf6.M0(2131745720, null);
        int i3 = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i3 < 0 || i3 >= d.buttons.size()) ? null : d.buttons.get(i3);
        EditTextBoldCursor a = a(context, stbVar, M0, pageButton == null ? "" : wr9.l(pageButton.text));
        i.addView(a, sye.o(-1, 64));
        rf7 rf7Var = new rf7((Object) a, (Object) eVar, z, (Object) un9Var, (byte) 11);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, stbVar, context) : new vd(0, stbVar, context);
        String M02 = qf6.M0(c ? 2131745711 : 2131745715, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M02;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(qf6.M0(2131747545, null), new ig(c, (Object) rf7Var, (Object) a, (Object) un9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(qf6.M0(2131745718, null), new jk9(rf7Var, (byte) 5));
            String M03 = qf6.M0(2131751555, null);
            fo9 fo9Var = new fo9(un9Var, (byte) 1);
            qdVar.q0 = M03;
            qdVar.r0 = fo9Var;
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
            qdVar.K0 = true;
            i2 = -4;
        } else {
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        }
        j(alertDialog$Builder, a, i2, stbVar);
    }

    public static void g(Context context, stb stbVar, un9 un9Var, boolean z, String str, String str2, String str3, fo9 fo9Var) {
        LinearLayout i = ep9.i(context, 1);
        i.setPadding(pl.M(24.0f), 0, pl.M(24.0f), 0);
        String M0 = qf6.M0(2131745720, null);
        int i2 = un9Var.b;
        TL_iv.pageBlockButtonRow d = un9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, stbVar, M0, pageButton == null ? "" : wr9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, stbVar, str2, str3);
        i.addView(a, sye.o(-1, 64));
        i.addView(a2, sye.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, stbVar, context) : new vd(0, stbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(i);
        alertDialog$Builder.j(qf6.M0(2131747545, null), new o98((Object) a, (Object) a2, (Object) fo9Var, (byte) 7));
        if (un9Var.c()) {
            alertDialog$Builder.h(qf6.M0(2131751555, null), new fo9(un9Var, (byte) 3));
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        } else {
            alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, un9Var.c() ? -3 : 0, stbVar);
    }

    public static void h(wn9 wn9Var, boolean z) {
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (lo9Var == null || (textbutton = lo9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : wr9.l(wn9Var.e);
        wn9Var.f.r3(false);
        wn9Var.a.J(qf6.M0(z2 ? 2131745713 : 2131745717, null), qf6.M0(2131745721, null), l, false, !z, new ho9(wn9Var, (byte) 1));
    }

    public static void i(wn9 wn9Var, boolean z) {
        TL_iv.textButton textbutton;
        lo9 lo9Var = wn9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (lo9Var == null || (textbutton = lo9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        wn9Var.f.r3(false);
        wn9Var.a.J(qf6.M0(z2 ? 2131745712 : 2131745716, null), qf6.M0(2131745719, null), str, true, !z, new ho9(wn9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, stb stbVar) {
        qd qdVar = alertDialog$Builder.a;
        qdVar.setOnShowListener(new yg4(editTextBoldCursor, (byte) 1));
        qdVar.q(250L);
        if (i == 0 || !(qdVar.c(i) instanceof TextView)) {
            return;
        }
        uub.X((TextView) qdVar.c(i), wtb.q7, stbVar);
    }

    public static void k(e eVar, boolean z, jo9 jo9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        sl3 sl3Var = new sl3(bundle);
        sl3Var.E2 = new jk9(jo9Var, (byte) 4);
        if (!z) {
            eVar.presentFragment(sl3Var);
            return;
        }
        zg0 zg0Var = new zg0();
        zg0Var.a = true;
        eVar.showAsSheet(sl3Var, zg0Var);
    }
}
