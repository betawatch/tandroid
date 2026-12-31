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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cj(Object obj, Object obj2, byte b) {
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
        duc ducVar;
        String sb;
        fo5 fo5Var;
        fo5 fo5Var2;
        File o0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        duc ducVar2 = null;
        r10 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                jl3 jl3Var = (jl3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    vu7.o(zhf.w0).W(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (j41.a(jl3Var)) {
                    j41.z(jl3Var, i4, 0, null).j();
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
                        l86 l86Var = lVar.y0[0].d;
                        if (wxVar != null) {
                            i2 = pm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        l86Var.g1(i3, i2);
                        lVar.j(null);
                        return;
                    }
                }
                j4h.u(lVar.P, str3);
                return;
            case 2:
                pg1 pg1Var = (pg1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    j4h.q(pg1Var.a.n.getParentActivity(), str4, true);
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
                wu1 wu1Var = (wu1) this.b;
                String str5 = (String) this.c;
                pm.g(str5);
                j41.b0(wu1Var).i(rf6.a0(null, null, 2131750807, str5)).j();
                return;
            case 4:
                ((k43) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                ej4 ej4Var = (ej4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    hj4 hj4Var = ((fj4) ej4Var.b).w;
                    SpannableStringBuilder[] spannableStringBuilderArr = hj4.w0;
                    hj4Var.g(str6);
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
                aa2 aa2Var = (aa2) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                rd5 rd5Var = (rd5) aa2Var.c;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    rd5Var.m5 = num;
                    rd5Var.H1(true, true);
                    rd5Var.m5 = null;
                    pm.h3(new w03((Object) aa2Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                x68 x68Var = (x68) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                x68Var.getClass();
                duc ducVar3 = new duc();
                suc sucVar = (suc) arrayList3.get(i);
                ducVar3.type = sucVar;
                if (!x68.w1(sucVar)) {
                    if (x68.v1(ducVar3.type)) {
                        ducVar = new duc();
                        ducVar.type = suc.a;
                    }
                    x68Var.P1(ducVar3, ducVar2, new ArrayList(), ducVar2 != null);
                    return;
                }
                ducVar3.selfie_required = true;
                ducVar3.translation_required = true;
                ducVar = new duc();
                ducVar.type = suc.r;
                ducVar2 = ducVar3;
                ducVar3 = ducVar;
                x68Var.P1(ducVar3, ducVar2, new ArrayList(), ducVar2 != null);
                return;
            case 8:
                vc8 vc8Var = (vc8) this.b;
                om omVar = (om) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", omVar.c(false)));
                        if (pm.H3()) {
                            Toast.makeText(vc8Var.r1.getParentActivity(), rf6.M0(2131743607, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((kv8) this.b).a((Context) this.c, i);
                return;
            case 10:
                lt9 lt9Var = (lt9) this.b;
                switch (((gp9) this.c).a) {
                    case 3:
                        vqg.b.b(i == 0 ? it9.b : it9.c);
                        break;
                    case 4:
                        vqg.c.b(ft9.values()[i]);
                        break;
                    case 5:
                        vqg.d.b(i == 0 ? gt9.b : gt9.c);
                        break;
                    default:
                        bv5 bv5Var = vqg.e;
                        int i6 = lt9.d[i];
                        synchronized (bv5Var) {
                            bv5Var.b = i6;
                            bv5Var.a = true;
                            pfa.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((o40) lt9Var.c).f();
                return;
            case 11:
                jb1 jb1Var = (jb1) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new j41(jb1Var.c, null).i(rf6.M0(2131743607, null)).j();
                return;
            case 12:
                pga pgaVar = (pga) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = pgaVar.g;
                ArrayList arrayList5 = pgaVar.c;
                if (i != 0) {
                    oga ogaVar = new oga();
                    ogaVar.a = i - 1;
                    ogaVar.b = arrayList4;
                    arrayList5.add(ogaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(ogaVar.a);
                    } else {
                        StringBuilder l = c50.l(string, "|");
                        l.append(ogaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = c50.l(sb, ",");
                        l2.append(Math.round(((nga) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((nga) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    oga ogaVar2 = (oga) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(ogaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < ogaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        nga ngaVar = (nga) ogaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(ngaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(ngaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((ogaVar2.c / pgaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                m59 m59Var = (m59) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    ((tla) m59Var.b).f1(str7);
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
                aoa aoaVar = (aoa) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = aoaVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                c0 c0Var = (c0) this.b;
                zue zueVar = (zue) this.c;
                ThemeActivity themeActivity = c0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (zueVar.J == null) {
                            themeActivity.getMessagesController().O4(zueVar, null);
                            ws7.e().k(ws7.B4, zueVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + zueVar.J.slug;
                        themeActivity.showDialog(new bia(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            fo5Var = ((e) themeActivity).parentLayout;
                            if (fo5Var != null) {
                                ave.q(zueVar, true, false);
                                fo5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) fo5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), zueVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new uxe(zueVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = rf6.M0(2131751407, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = rf6.M0(2131751408, "DeleteThemeAlert");
                            alertDialog$Builder.j(rf6.M0(2131751521, "Delete"), new zs9((Object) c0Var, (Object) zueVar, (byte) 17));
                            alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                            bf bfVar = alertDialog$Builder.a;
                            themeActivity.showDialog(bfVar);
                            TextView textView = (TextView) bfVar.d(-1);
                            if (textView != null) {
                                bwe.X(textView, ave.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (zueVar.b == null && zueVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = ave.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(vci.c(i10));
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
                            qe4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(pm.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            qe4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = zueVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(le4.B(4), le4.s(str2));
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
                                qe4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = zueVar.d;
                        o0 = str9 != null ? ave.o0(str9) : new File(zueVar.b);
                    }
                    str2 = zueVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(le4.B(4), le4.s(str2));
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, rf6.M0(2131744982, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        qe4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ cj(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
