// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class k8i {
    public static EditTextBoldCursor a(Context context, ave aveVar, String str, String str2) {
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        editTextBoldCursor.setTextSize(1, 18.0f);
        fwe.X(editTextBoldCursor, eve.d5, aveVar);
        editTextBoldCursor.setHintText(str);
        fwe.l(editTextBoldCursor, 34, eve.B6, aveVar);
        fwe.l(editTextBoldCursor, 35, eve.F6, aveVar);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setFocusable(true);
        editTextBoldCursor.setTransformHintToHeaderOnFocus(false);
        editTextBoldCursor.setTransformHintToHeader(true);
        if (str2 == null) {
            str2 = "";
        }
        editTextBoldCursor.setText(str2);
        fwe.F(editTextBoldCursor, eve.e6, eve.f6, eve.j7, aveVar);
        editTextBoldCursor.setImeOptions(5);
        editTextBoldCursor.setBackgroundDrawable(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        fwe.C(editTextBoldCursor, eve.fg, aveVar);
        fwe.l(editTextBoldCursor, 36, eve.gg, aveVar);
        return editTextBoldCursor;
    }

    public static uv5 b(uv5 uv5Var, e eVar, final u76 u76Var, final boolean z) {
        yrc yrcVar;
        zi9 zi9Var = (zi9) u76Var.d;
        bxb bxbVar = (zi9Var == null || (yrcVar = zi9Var.a) == null) ? null : yrcVar.type;
        final byte b = 1;
        if (bxbVar == null) {
            final byte b2 = 0;
            uv5Var.b(R.drawable.media_link_24, md6.M0(2131752150, null), new Runnable() { // from class: vi9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    boolean z2 = z;
                    u76 u76Var2 = u76Var;
                    switch (b3) {
                        case 0:
                            k8i.i(u76Var2, z2);
                            break;
                        default:
                            k8i.h(u76Var2, z2);
                            break;
                    }
                }
            }, false);
            uv5Var.b(R.drawable.msg_copy, md6.M0(2131751690, null), new Runnable() { // from class: vi9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b;
                    boolean z2 = z;
                    u76 u76Var2 = u76Var;
                    switch (b3) {
                        case 0:
                            k8i.i(u76Var2, z2);
                            break;
                        default:
                            k8i.h(u76Var2, z2);
                            break;
                    }
                }
            }, false);
            uv5Var.b(R.drawable.left_status_profile, md6.M0(2131745527, null), new pq6((Object) eVar, (Object) u76Var, z, (byte) 20), false);
            uv5Var.c0();
            return uv5Var;
        }
        if (bxbVar instanceof ixb) {
            i(u76Var, z);
            return null;
        }
        if (bxbVar instanceof exb) {
            h(u76Var, z);
            return null;
        }
        if (bxbVar instanceof kxb) {
            ((ni9) u76Var.f).t3(true);
            k(eVar, z, new wi9(u76Var, (byte) 2));
        }
        return null;
    }

    public static uv5 c(uv5 uv5Var, e eVar, final Context context, final ave aveVar, final yq yqVar, final boolean z) {
        int i = yqVar.b;
        zic w = yqVar.w();
        qkc qkcVar = (w == null || i < 0 || i >= w.buttons.size()) ? null : w.buttons.get(i);
        bxb bxbVar = qkcVar == null ? null : qkcVar.type;
        if (bxbVar == null) {
            final byte b = 0;
            uv5Var.b(R.drawable.media_link_24, md6.M0(2131752150, null), new Runnable() { // from class: xi9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = b;
                    boolean z2 = z;
                    yq yqVar2 = yqVar;
                    ave aveVar2 = aveVar;
                    Context context2 = context;
                    switch (b2) {
                        case 0:
                            k8i.e(context2, aveVar2, yqVar2, z2);
                            break;
                        default:
                            k8i.d(context2, aveVar2, yqVar2, z2);
                            break;
                    }
                }
            }, false);
            final byte b2 = 1;
            uv5Var.b(R.drawable.msg_copy, md6.M0(2131751690, null), new Runnable() { // from class: xi9
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    boolean z2 = z;
                    yq yqVar2 = yqVar;
                    ave aveVar2 = aveVar;
                    Context context2 = context;
                    switch (b22) {
                        case 0:
                            k8i.e(context2, aveVar2, yqVar2, z2);
                            break;
                        default:
                            k8i.d(context2, aveVar2, yqVar2, z2);
                            break;
                    }
                }
            }, false);
            uv5Var.b(R.drawable.left_status_profile, md6.M0(2131745527, null), new fb7(eVar, (Object) context, (Object) aveVar, (Object) yqVar, z, (byte) 17), false);
            uv5Var.c0();
            return uv5Var;
        }
        if (bxbVar instanceof ixb) {
            e(context, aveVar, yqVar, z);
            return null;
        }
        if (bxbVar instanceof exb) {
            d(context, aveVar, yqVar, z);
            return null;
        }
        if (bxbVar instanceof kxb) {
            f(eVar, context, aveVar, yqVar, z);
        }
        return null;
    }

    public static void d(Context context, ave aveVar, yq yqVar, boolean z) {
        boolean r = yqVar.r();
        int i = yqVar.b;
        zic w = yqVar.w();
        qkc qkcVar = (w == null || i < 0 || i >= w.buttons.size()) ? null : w.buttons.get(i);
        bxb bxbVar = qkcVar == null ? null : qkcVar.type;
        g(context, aveVar, yqVar, z, md6.M0(r ? 2131745530 : 2131745534, null), md6.M0(2131745538, null), bxbVar instanceof exb ? ((exb) bxbVar).copy_text : "", new ui9(yqVar, (byte) 2));
    }

    public static void e(Context context, ave aveVar, yq yqVar, boolean z) {
        boolean r = yqVar.r();
        int i = yqVar.b;
        zic w = yqVar.w();
        qkc qkcVar = (w == null || i < 0 || i >= w.buttons.size()) ? null : w.buttons.get(i);
        bxb bxbVar = qkcVar == null ? null : qkcVar.type;
        g(context, aveVar, yqVar, z, md6.M0(r ? 2131745529 : 2131745533, null), md6.M0(2131745536, null), bxbVar instanceof ixb ? ((ixb) bxbVar).url : "http://", new ui9(yqVar, (byte) 0));
    }

    public static void f(e eVar, Context context, ave aveVar, yq yqVar, boolean z) {
        boolean r = yqVar.r();
        byte b = 1;
        LinearLayout j = s98.j(context, 1);
        int i = 0;
        j.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
        String M0 = md6.M0(2131745537, null);
        int i2 = yqVar.b;
        zic w = yqVar.w();
        qkc qkcVar = (w == null || i2 < 0 || i2 >= w.buttons.size()) ? null : w.buttons.get(i2);
        EditTextBoldCursor a = a(context, aveVar, M0, qkcVar == null ? "" : gqg.l(qkcVar.text));
        j.addView(a, f2i.o(-1, 64));
        uc7 uc7Var = new uc7(a, eVar, z, yqVar, (byte) 12);
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, aveVar, context) : new gf(0, aveVar, context);
        String M02 = md6.M0(r ? 2131745528 : 2131745532, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M02;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(md6.M0(2131747363, null), new vh(r, (Object) uc7Var, (Object) a, (Object) yqVar, (byte) 7));
        if (r) {
            alertDialog$Builder.h(md6.M0(2131745535, null), new jx8((Object) uc7Var, (byte) 15));
            String M03 = md6.M0(2131751521, null);
            ui9 ui9Var = new ui9(yqVar, b);
            bfVar.t0 = M03;
            bfVar.u0 = ui9Var;
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            bfVar.K0 = true;
            i = -4;
        } else {
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
        }
        j(alertDialog$Builder, a, i, aveVar);
    }

    public static void g(Context context, ave aveVar, yq yqVar, boolean z, String str, String str2, String str3, ui9 ui9Var) {
        LinearLayout j = s98.j(context, 1);
        j.setPadding(pm.M(24.0f), 0, pm.M(24.0f), 0);
        String M0 = md6.M0(2131745537, null);
        int i = yqVar.b;
        zic w = yqVar.w();
        qkc qkcVar = (w == null || i < 0 || i >= w.buttons.size()) ? null : w.buttons.get(i);
        EditTextBoldCursor a = a(context, aveVar, M0, qkcVar == null ? "" : gqg.l(qkcVar.text));
        EditTextBoldCursor a2 = a(context, aveVar, str2, str3);
        j.addView(a, f2i.o(-1, 64));
        j.addView(a2, f2i.o(-1, 64));
        AlertDialog$Builder alertDialog$Builder = z ? new AlertDialog$Builder(0, aveVar, context) : new gf(0, aveVar, context);
        alertDialog$Builder.a.V = str;
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(md6.M0(2131747363, null), new k78((Object) a, (Object) a2, (Object) ui9Var, (byte) 7));
        if (yqVar.r()) {
            alertDialog$Builder.h(md6.M0(2131751521, null), new ui9(yqVar, (byte) 3));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
        }
        if (!TextUtils.isEmpty(a.getText())) {
            a = a2;
        }
        j(alertDialog$Builder, a, yqVar.r() ? -3 : 0, aveVar);
    }

    public static void h(u76 u76Var, boolean z) {
        yrc yrcVar;
        zi9 zi9Var = (zi9) u76Var.d;
        bxb bxbVar = (zi9Var == null || (yrcVar = zi9Var.a) == null) ? null : yrcVar.type;
        boolean z2 = bxbVar instanceof exb;
        String l = z2 ? ((exb) bxbVar).copy_text : gqg.l((qrc) u76Var.e);
        ((ni9) u76Var.f).t3(false);
        ((kg9) u76Var.c).J(md6.M0(z2 ? 2131745530 : 2131745534, null), md6.M0(2131745538, null), l, false, !z, new wi9(u76Var, (byte) 1));
    }

    public static void i(u76 u76Var, boolean z) {
        yrc yrcVar;
        zi9 zi9Var = (zi9) u76Var.d;
        bxb bxbVar = (zi9Var == null || (yrcVar = zi9Var.a) == null) ? null : yrcVar.type;
        boolean z2 = bxbVar instanceof ixb;
        String str = z2 ? ((ixb) bxbVar).url : "http://";
        ((ni9) u76Var.f).t3(false);
        ((kg9) u76Var.c).J(md6.M0(z2 ? 2131745529 : 2131745533, null), md6.M0(2131745536, null), str, true, !z, new wi9(u76Var, (byte) 0));
    }

    public static void j(AlertDialog$Builder alertDialog$Builder, EditTextBoldCursor editTextBoldCursor, int i, ave aveVar) {
        bf bfVar = alertDialog$Builder.a;
        bfVar.setOnShowListener(new cf4(editTextBoldCursor, (byte) 1));
        bfVar.r(250L);
        if (i == 0 || !(bfVar.d(i) instanceof TextView)) {
            return;
        }
        fwe.X((TextView) bfVar.d(i), eve.k7, aveVar);
    }

    public static void k(e eVar, boolean z, yi9 yi9Var) {
        if (eVar == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("checkCanWrite", false);
        bundle.putInt("dialogsType", 4);
        dk3 dk3Var = new dk3(bundle);
        dk3Var.H2 = new jx8((Object) yi9Var, (byte) 14);
        if (!z) {
            eVar.presentFragment(dk3Var);
            return;
        }
        th0 th0Var = new th0();
        th0Var.a = true;
        eVar.showAsSheet(dk3Var, th0Var);
    }
}
