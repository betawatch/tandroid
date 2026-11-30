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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ThemeEditorView;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oh(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118 A[Catch: Exception -> 0x0172, TRY_LEAVE, TryCatch #12 {Exception -> 0x0172, blocks: (B:37:0x0112, B:39:0x0118, B:43:0x015e, B:42:0x0157, B:49:0x014f, B:47:0x012a), top: B:36:0x0112, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        String sb;
        zm5 zm5Var;
        zm5 zm5Var2;
        File p0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = null;
        r10 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                gk3 gk3Var = (gk3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ls7.n(wec.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (e31.a(gk3Var)) {
                    e31.z(gk3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                sw swVar = oVar.L;
                if (oVar.M == null || oVar.v0[0].c.F == null) {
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
                    hl.g(str3);
                    return;
                }
                int lastIndexOf = str3.lastIndexOf(35);
                if (lastIndexOf != -1) {
                    boolean isEmpty = TextUtils.isEmpty(oVar.v0[0].c.F.cached_page.url);
                    m[] mVarArr = oVar.v0;
                    String lowerCase = !isEmpty ? mVarArr[0].c.F.cached_page.url.toLowerCase() : mVarArr[0].c.F.url.toLowerCase();
                    try {
                        str = URLDecoder.decode(str3.substring(lastIndexOf + 1), "UTF-8");
                    } catch (Exception unused) {
                        str = "";
                    }
                    if (str3.toLowerCase().contains(lowerCase)) {
                        if (!TextUtils.isEmpty(str)) {
                            oVar.T(str, true);
                            return;
                        }
                        e76 e76Var = oVar.v0[0].d;
                        if (swVar != null) {
                            i2 = hl.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        e76Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                n01.u(oVar.M, str3);
                return;
            case 2:
                qf1 qf1Var = (qf1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    n01.q(qf1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    hl.g(str4);
                    return;
                }
                return;
            case 3:
                cv1 cv1Var = (cv1) this.b;
                String str5 = (String) this.c;
                hl.g(str5);
                e31.b0(cv1Var).i(xd6.a0(null, null, 2131750841, str5)).j();
                return;
            case 4:
                ((m43) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                xh4 xh4Var = (xh4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    ci4 ci4Var = xh4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = ci4.t0;
                    ci4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        hl.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                na5 na5Var = (na5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                lb5 lb5Var = na5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    lb5Var.n5 = num;
                    lb5Var.M1(true, true);
                    lb5Var.n5 = null;
                    hl.d3(new tl3((Object) na5Var, intValue, (byte) 14));
                    return;
                }
                return;
            case 7:
                g48 g48Var = (g48) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                g48Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!g48.n1(tL_secureRequiredType.type)) {
                    if (g48.m1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    g48Var.G1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                g48Var.G1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                wa8 wa8Var = (wa8) this.b;
                gl glVar = (gl) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", glVar.c(false)));
                        if (hl.D3()) {
                            Toast.makeText(wa8Var.s1.getParentActivity(), xd6.M0(2131743839, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((st8) this.b).a((Context) this.c, i);
                return;
            case 10:
                bt9 bt9Var = (bt9) this.b;
                switch (((vd8) this.c).a) {
                    case 25:
                        gmd.d.b(i == 0 ? ys9.b : ys9.c);
                        break;
                    case 26:
                        gmd.e.b(us9.values()[i]);
                        break;
                    case 27:
                        gmd.f.b(i == 0 ? vs9.b : vs9.c);
                        break;
                    default:
                        nt5 nt5Var = gmd.g;
                        int i6 = bt9.d[i];
                        synchronized (nt5Var) {
                            nt5Var.b = i6;
                            nt5Var.a = true;
                            sfa.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((ox0) bt9Var.c).f();
                return;
            case 11:
                yca ycaVar = (yca) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new e31(ycaVar.c, null).i(xd6.M0(2131743839, null)).j();
                return;
            case 12:
                qga qgaVar = (qga) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = qgaVar.g;
                ArrayList arrayList5 = qgaVar.c;
                if (i != 0) {
                    pga pgaVar = new pga();
                    pgaVar.a = i - 1;
                    pgaVar.b = arrayList4;
                    arrayList5.add(pgaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(pgaVar.a);
                    } else {
                        StringBuilder l = b00.l(string, "|");
                        l.append(pgaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = b00.l(sb, ",");
                        l2.append(Math.round(((oga) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((oga) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    pga pgaVar2 = (pga) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(pgaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < pgaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        oga ogaVar = (oga) pgaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(ogaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(ogaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((pgaVar2.c / qgaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                cla claVar = (cla) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    claVar.a.Y0(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    hl.g(str7);
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                wrb wrbVar = (wrb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (wrbVar.G == null) {
                            themeActivity.getMessagesController().J4(wrbVar, null);
                            lq7.e().k(lq7.v4, wrbVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + wrbVar.G.slug;
                        themeActivity.showDialog(new dia(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            zm5Var = ((e) themeActivity).parentLayout;
                            if (zm5Var != null) {
                                xrb.t(wrbVar, true, false);
                                zm5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) zm5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), wrbVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new vub(wrbVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = xd6.M0(2131751441, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = xd6.M0(2131751442, "DeleteThemeAlert");
                            alertDialog$Builder.j(xd6.M0(2131751555, "Delete"), new r0a(f0Var, wrbVar, (byte) 12));
                            alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
                            id idVar = alertDialog$Builder.a;
                            themeActivity.showDialog(idVar);
                            TextView textView = (TextView) idVar.c(-1);
                            if (textView != null) {
                                vsb.X(textView, xrb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (wrbVar.b == null && wrbVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = xrb.hm;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(w4f.c(i10));
                            sb3.append("=");
                            sb3.append(iArr[i10]);
                            sb3.append("\n");
                        }
                        p0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(p0);
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e3) {
                            ed4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(hl.h1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            ed4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = wrbVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(zc4.A(4), zc4.r(str2));
                            if (hl.E(p0, file)) {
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
                                ed4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = wrbVar.d;
                        p0 = str9 != null ? xrb.p0(str9) : new File(wrbVar.b);
                    }
                    str2 = wrbVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(zc4.A(4), zc4.r(str2));
                    try {
                        if (hl.E(p0, file)) {
                            return;
                        }
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/xml");
                        if (Build.VERSION.SDK_INT >= 24) {
                            try {
                                Activity parentActivity = themeActivity.getParentActivity();
                                StringBuilder sb4 = new StringBuilder();
                                a.d();
                                sb4.append("org.telegram.messenger.beta");
                                sb4.append(".provider");
                                intent.putExtra("android.intent.extra.STREAM", FileProvider.c(parentActivity, sb4.toString(), file));
                                intent.setFlags(1);
                            } catch (Exception unused4) {
                                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                            }
                        } else {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                        themeActivity.startActivityForResult(Intent.createChooser(intent, xd6.M0(2131745179, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        ed4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ oh(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
