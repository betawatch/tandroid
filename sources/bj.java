// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.c0;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bj(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118 A[Catch: Exception -> 0x0172, TRY_LEAVE, TryCatch #10 {Exception -> 0x0172, blocks: (B:37:0x0112, B:39:0x0118, B:43:0x015e, B:42:0x0157, B:49:0x014f, B:47:0x012a), top: B:36:0x0112, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        vtc vtcVar;
        String sb;
        hm5 hm5Var;
        hm5 hm5Var2;
        File o0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        vtc vtcVar2 = null;
        r10 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                dk3 dk3Var = (dk3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    is7.o(yhf.w0).Y(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (d41.a(dk3Var)) {
                    d41.z(dk3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                l lVar = (l) this.b;
                String str3 = (String) this.c;
                wx wxVar = lVar.O;
                if (lVar.P == null || lVar.y0[0].c.I == null) {
                    return;
                }
                if (i != 0) {
                    if (i != 1 || str3 == null) {
                        return;
                    }
                    if (str3.startsWith("mailto:")) {
                        str3 = str3.substring(7);
                    } else if (str3.startsWith("tel:")) {
                        str3 = str3.substring(4);
                    }
                    pm.g(str3);
                    return;
                }
                int lastIndexOf = str3.lastIndexOf(35);
                if (lastIndexOf != -1) {
                    boolean isEmpty = TextUtils.isEmpty(lVar.y0[0].c.I.cached_page.url);
                    k[] kVarArr = lVar.y0;
                    String lowerCase = !isEmpty ? kVarArr[0].c.I.cached_page.url.toLowerCase() : kVarArr[0].c.I.url.toLowerCase();
                    try {
                        str = URLDecoder.decode(str3.substring(lastIndexOf + 1), "UTF-8");
                    } catch (Exception unused) {
                        str = "";
                    }
                    if (str3.toLowerCase().contains(lowerCase)) {
                        if (!TextUtils.isEmpty(str)) {
                            lVar.T(str, true);
                            return;
                        }
                        h66 h66Var = lVar.y0[0].d;
                        if (wxVar != null) {
                            i2 = pm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        h66Var.g1(i3, i2);
                        lVar.j(null);
                        return;
                    }
                }
                i4h.u(lVar.P, str3);
                return;
            case 2:
                jg1 jg1Var = (jg1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    i4h.q(jg1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    pm.g(str4);
                    return;
                }
                return;
            case 3:
                ku1 ku1Var = (ku1) this.b;
                String str5 = (String) this.c;
                pm.g(str5);
                d41.b0(ku1Var).i(md6.a0(null, null, 2131750807, str5)).j();
                return;
            case 4:
                ((h33) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                se3 se3Var = (se3) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    oh4 oh4Var = ((mh4) se3Var.b).w;
                    SpannableStringBuilder[] spannableStringBuilderArr = oh4.w0;
                    oh4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        pm.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                wq1 wq1Var = (wq1) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                vb5 vb5Var = (vb5) wq1Var.c;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    vb5Var.m5 = num;
                    vb5Var.H1(true, true);
                    vb5Var.m5 = null;
                    pm.h3(new wz2((Object) wq1Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                i48 i48Var = (i48) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                i48Var.getClass();
                vtc vtcVar3 = new vtc();
                kuc kucVar = (kuc) arrayList3.get(i);
                vtcVar3.type = kucVar;
                if (!i48.w1(kucVar)) {
                    if (i48.v1(vtcVar3.type)) {
                        vtcVar = new vtc();
                        vtcVar.type = kuc.a;
                    }
                    i48Var.P1(vtcVar3, vtcVar2, new ArrayList(), vtcVar2 != null);
                    return;
                }
                vtcVar3.selfie_required = true;
                vtcVar3.translation_required = true;
                vtcVar = new vtc();
                vtcVar.type = kuc.r;
                vtcVar2 = vtcVar3;
                vtcVar3 = vtcVar;
                i48Var.P1(vtcVar3, vtcVar2, new ArrayList(), vtcVar2 != null);
                return;
            case 8:
                ea8 ea8Var = (ea8) this.b;
                om omVar = (om) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", omVar.c(false)));
                        if (pm.H3()) {
                            Toast.makeText(ea8Var.r1.getParentActivity(), md6.M0(2131743545, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((hs8) this.b).a((Context) this.c, i);
                return;
            case 10:
                cp9 cp9Var = (cp9) this.b;
                switch (((bl9) this.c).a) {
                    case 3:
                        oqg.b.b(i == 0 ? zo9.b : zo9.c);
                        break;
                    case 4:
                        oqg.c.b(wo9.values()[i]);
                        break;
                    case 5:
                        oqg.d.b(i == 0 ? xo9.b : xo9.c);
                        break;
                    default:
                        ct5 ct5Var = oqg.e;
                        int i6 = cp9.d[i];
                        synchronized (ct5Var) {
                            ct5Var.b = i6;
                            ct5Var.a = true;
                            dba.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((n40) cp9Var.c).f();
                return;
            case 11:
                db1 db1Var = (db1) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new d41(db1Var.c, null).i(md6.M0(2131743545, null)).j();
                return;
            case 12:
                bca bcaVar = (bca) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = bcaVar.g;
                ArrayList arrayList5 = bcaVar.c;
                if (i != 0) {
                    aca acaVar = new aca();
                    acaVar.a = i - 1;
                    acaVar.b = arrayList4;
                    arrayList5.add(acaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(acaVar.a);
                    } else {
                        StringBuilder l = b50.l(string, "|");
                        l.append(acaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = b50.l(sb, ",");
                        l2.append(Math.round(((zba) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((zba) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    aca acaVar2 = (aca) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(acaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < acaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        zba zbaVar = (zba) acaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(zbaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(zbaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((acaVar2.c / bcaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                i88 i88Var = (i88) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    ((yga) i88Var.b).f1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    pm.g(str7);
                    return;
                }
                return;
            case 14:
                eja ejaVar = (eja) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = ejaVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                c0 c0Var = (c0) this.b;
                dve dveVar = (dve) this.c;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (dveVar.J == null) {
                            themeActivity.getMessagesController().O4(dveVar, null);
                            jq7.e().k(jq7.B4, dveVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + dveVar.J.slug;
                        themeActivity.showDialog(new lda(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            hm5Var = ((e) themeActivity).parentLayout;
                            if (hm5Var != null) {
                                eve.q(dveVar, true, false);
                                hm5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) hm5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), dveVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new yxe(dveVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = md6.M0(2131751407, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = md6.M0(2131751408, "DeleteThemeAlert");
                            alertDialog$Builder.j(md6.M0(2131751521, "Delete"), new qo9((Object) c0Var, (Object) dveVar, (byte) 17));
                            alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
                            bf bfVar = alertDialog$Builder.a;
                            themeActivity.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                fwe.X(textView, eve.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (dveVar.b == null && dveVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = eve.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(aei.c(i10));
                            sb3.append("=");
                            sb3.append(iArr[i10]);
                            sb3.append("\n");
                        }
                        o0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(o0);
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e3) {
                            xc4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(pm.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            xc4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = dveVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(sc4.B(4), sc4.s(str2));
                            if (pm.E(o0, file)) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileOutputStream2 = fileOutputStream;
                            if (fileOutputStream2 == null) {
                                throw th;
                            }
                            try {
                                fileOutputStream2.close();
                                throw th;
                            } catch (Exception e5) {
                                xc4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = dveVar.d;
                        o0 = str9 != null ? eve.o0(str9) : new File(dveVar.b);
                    }
                    str2 = dveVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(sc4.B(4), sc4.s(str2));
                    try {
                        if (pm.E(o0, file)) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/xml");
                        if (Build.VERSION.SDK_INT >= 24) {
                            try {
                                Activity parentActivity2 = themeActivity.getParentActivity();
                                StringBuilder sb4 = new StringBuilder();
                                a.d();
                                sb4.append("org.telegram.messenger.beta");
                                sb4.append(".provider");
                                intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity2, sb4.toString(), file));
                                intent.setFlags(1);
                            } catch (Exception unused2) {
                                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                            }
                        } else {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                        themeActivity.startActivityForResult(Intent.createChooser(intent, md6.M0(2131744982, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        xc4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ bj(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
