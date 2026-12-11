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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class pq9 {
    public static EditTextBoldCursor a(Context context, ewb ewbVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        hxb.X(editTextBoldCursor, jwb.j5, ewbVar);
        editTextBoldCursor.setHintText(str);
        hxb.l(editTextBoldCursor, 34, jwb.H6, ewbVar);
        hxb.l(editTextBoldCursor, 35, jwb.L6, ewbVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        hxb.F(editTextBoldCursor, jwb.k6, jwb.l6, jwb.p7, ewbVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        hxb.C(editTextBoldCursor, jwb.lg, ewbVar);
        hxb.l(editTextBoldCursor, 36, jwb.mg, ewbVar);
        return editTextBoldCursor;
    }

    public static uz5 b(uz5 uz5Var, e eVar, final bq9 bq9Var, final boolean z) {
        TL_iv.textButton textbutton;
        qq9 qq9Var = bq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (qq9Var == null || (textbutton = qq9Var.a) == null) ? null : textbutton.type;
        final byte b = 1;
        if (inlineButtonType == null) {
            final byte b2 = 0;
            uz5Var.b(R.drawable.media_link_24, jh6.M0(2131752185, null), new Runnable() { // from class: lq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    bq9 bq9Var2 = bq9Var;
                    switch (b3) {
                        case 0:
                            pq9.i(bq9Var2, z2);
                            break;
                        default:
                            pq9.h(bq9Var2, z2);
                            break;
                    }
                }
            }, false);
            uz5Var.b(R.drawable.msg_copy, jh6.M0(2131751726, null), new Runnable() { // from class: lq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    bq9 bq9Var2 = bq9Var;
                    switch (b3) {
                        case 0:
                            pq9.i(bq9Var2, z2);
                            break;
                        default:
                            pq9.h(bq9Var2, z2);
                            break;
                    }
                }
            }, false);
            uz5Var.b(R.drawable.left_status_profile, jh6.M0(2131745654, null), new jx6((Object) eVar, (Object) bq9Var, z, (byte) 19), false);
            uz5Var.c0();
            return uz5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            i(bq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            h(bq9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            bq9Var.f.r3(true);
            k(eVar, z, new mq9(bq9Var, (byte) 2));
        }
        return null;
    }

    public static uz5 c(uz5 uz5Var, e eVar, final Context context, final ewb ewbVar, final zp9 zp9Var, final boolean z) {
        int i = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        if (inlineButtonType == null) {
            final byte b = 0;
            uz5Var.b(R.drawable.media_link_24, jh6.M0(2131752185, null), new Runnable() { // from class: nq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    zp9 zp9Var2 = zp9Var;
                    ewb ewbVar2 = ewbVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            pq9.e(context2, ewbVar2, zp9Var2, z2);
                            break;
                        default:
                            pq9.d(context2, ewbVar2, zp9Var2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            uz5Var.b(R.drawable.msg_copy, jh6.M0(2131751726, null), new Runnable() { // from class: nq9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    zp9 zp9Var2 = zp9Var;
                    ewb ewbVar2 = ewbVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            pq9.e(context2, ewbVar2, zp9Var2, z2);
                            break;
                        default:
                            pq9.d(context2, ewbVar2, zp9Var2, z2);
                            break;
                    }
                }
            }, false);
            uz5Var.b(R.drawable.left_status_profile, jh6.M0(2131745654, null), new ig7(eVar, (Object) context, (Object) ewbVar, (Object) zp9Var, z, (byte) 17), false);
            uz5Var.c0();
            return uz5Var;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            e(context, ewbVar, zp9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy) {
            d(context, ewbVar, zp9Var, z);
            return null;
        }
        if (inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUserProfile) {
            f(eVar, context, ewbVar, zp9Var, z);
        }
        return null;
    }

    public static void d(Context context, ewb ewbVar, zp9 zp9Var, boolean z) {
        boolean c = zp9Var.c();
        int i = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, ewbVar, zp9Var, z, jh6.M0(c ? 2131745657 : 2131745661, null), jh6.M0(2131745665, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : "", new kq9(zp9Var, (byte) 2));
    }

    public static void e(Context context, ewb ewbVar, zp9 zp9Var, boolean z) {
        boolean c = zp9Var.c();
        int i = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        TL_keyboard.InlineButtonType inlineButtonType = pageButton == null ? null : pageButton.type;
        g(context, ewbVar, zp9Var, z, jh6.M0(c ? 2131745656 : 2131745660, null), jh6.M0(2131745663, null), inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://", new kq9(zp9Var, (byte) 0));
    }

    public static void f(e eVar, Context context, ewb ewbVar, zp9 zp9Var, boolean z) {
        boolean c = zp9Var.c();
        LinearLayout j = gp9.j(context, 1);
        int i = 0;
        j.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
        String M0 = jh6.M0(2131745664, null);
        int i2 = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i2 < 0 || i2 >= d.buttons.size()) ? null : d.buttons.get(i2);
        EditTextBoldCursor a = a(context, ewbVar, M0, pageButton == null ? "" : zt9.l(pageButton.text));
        j.addView(a, b1f.o(-1, 64));
        nh7 nh7Var = new nh7((Object) a, (Object) eVar, z, (Object) zp9Var, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, ewbVar, context) : new he(0, ewbVar, context);
        String M02 = jh6.M0(c ? 2131745655 : 2131745659, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(jh6.M0(2131747489, null), new tg(c, (Object) nh7Var, (Object) a, (Object) zp9Var, (byte) 7));
        if (c) {
            alertDialog$Builder.h(jh6.M0(2131745662, null), new hj9(nh7Var, (byte) 6));
            String M03 = jh6.M0(2131751557, null);
            kq9 kq9Var = new kq9(zp9Var, (byte) 1);
            ceVar.q0 = M03;
            ceVar.r0 = kq9Var;
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            ceVar.H0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        }
        j(alertDialog$Builder, a, i, ewbVar);
    }

    public static void g(Context context, ewb ewbVar, zp9 zp9Var, boolean z, String str, String str2, String str3, kq9 kq9Var) {
        LinearLayout j = gp9.j(context, 1);
        j.setPadding(am.M(24.0f), 0, am.M(24.0f), 0);
        String M0 = jh6.M0(2131745664, null);
        int i = zp9Var.b;
        TL_iv.pageBlockButtonRow d = zp9Var.d();
        TL_keyboard.PageButton pageButton = (d == null || i < 0 || i >= d.buttons.size()) ? null : d.buttons.get(i);
        EditTextBoldCursor a = a(context, ewbVar, M0, pageButton == null ? "" : zt9.l(pageButton.text));
        EditTextBoldCursor a2 = a(context, ewbVar, str2, str3);
        j.addView(a, b1f.o(-1, 64));
        j.addView(a2, b1f.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, ewbVar, context) : new he(0, ewbVar, context);
        alertDialog$Builder.a.S = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(jh6.M0(2131747489, null), new zb8((Object) a, (Object) a2, (Object) kq9Var, (byte) 7));
        if (zp9Var.c()) {
            alertDialog$Builder.h(jh6.M0(2131751557, null), new kq9(zp9Var, (byte) 3));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        } else {
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, zp9Var.c() ? -3 : 0, ewbVar);
    }

    public static void h(bq9 bq9Var, boolean z) {
        TL_iv.textButton textbutton;
        qq9 qq9Var = bq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (qq9Var == null || (textbutton = qq9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeCopy;
        String l = z2 ? ((TL_keyboard.TL_inlineButtonTypeCopy) inlineButtonType).copy_text : zt9.l(bq9Var.e);
        bq9Var.f.r3(false);
        bq9Var.a.J(jh6.M0(z2 ? 2131745657 : 2131745661, null), jh6.M0(2131745665, null), l, false, !z, new mq9(bq9Var, (byte) 1));
    }

    public static void i(bq9 bq9Var, boolean z) {
        TL_iv.textButton textbutton;
        qq9 qq9Var = bq9Var.d;
        TL_keyboard.InlineButtonType inlineButtonType = (qq9Var == null || (textbutton = qq9Var.a) == null) ? null : textbutton.type;
        boolean z2 = inlineButtonType instanceof TL_keyboard.TL_inlineButtonTypeUrl;
        String str = z2 ? ((TL_keyboard.TL_inlineButtonTypeUrl) inlineButtonType).url : "http://";
        bq9Var.f.r3(false);
        bq9Var.a.J(jh6.M0(z2 ? 2131745656 : 2131745660, null), jh6.M0(2131745663, null), str, true, !z, new mq9(bq9Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, ewb ewbVar) {
        ce ceVar = alertDialog$Builder.a;
        ceVar.setOnShowListener(new ph4(editTextBoldCursor, (byte) 1));
        ceVar.r(250L);
        if (i == 0 || !(ceVar.d(i) instanceof TextView)) {
            return;
        }
        hxb.X((TextView) ceVar.d(i), jwb.q7, ewbVar);
    }

    public static void k(e eVar, boolean z, oq9 oq9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        am3 am3Var = new am3(bundle);
        am3Var.E2 = new hj9(oq9Var, (byte) 5);
        if (!z) {
            eVar.presentFragment(am3Var);
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        eVar.showAsSheet(am3Var, kh0Var);
    }
}
