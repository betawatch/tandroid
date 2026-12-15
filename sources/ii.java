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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ii implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ii(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:177:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011e A[Catch: Exception -> 0x017a, TRY_LEAVE, TryCatch #5 {Exception -> 0x017a, blocks: (B:39:0x0118, B:41:0x011e, B:45:0x0166, B:44:0x015f, B:51:0x0157, B:49:0x0132), top: B:38:0x0118, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x00dc -> B:27:0x00fd). Please report as a decompilation issue!!! */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        String sb;
        fr5 fr5Var;
        fr5 fr5Var2;
        File n0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = null;
        r14 = null;
        r14 = null;
        r14 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                om3 om3Var = (om3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    px7.n(dlc.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                int i6 = i4;
                if (m41.a(om3Var)) {
                    m41.z(om3Var, i6, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                px pxVar = oVar.L;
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
                    bm.g(str3);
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
                        nb6 nb6Var = oVar.v0[0].d;
                        if (pxVar != null) {
                            i2 = bm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        nb6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                v11.u(oVar.M, str3);
                return;
            case 2:
                bh1 bh1Var = (bh1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    v11.q(bh1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    bm.g(str4);
                    return;
                }
                return;
            case 3:
                gw1 gw1Var = (gw1) this.b;
                String str5 = (String) this.c;
                bm.g(str5);
                m41.b0(gw1Var).i(hi6.a0(null, null, 2131750843, str5)).j();
                return;
            case 4:
                ((w63) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                uk4 uk4Var = (uk4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    yk4 yk4Var = uk4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = yk4.t0;
                    yk4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        bm.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                we5 we5Var = (we5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                uf5 uf5Var = we5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    uf5Var.j5 = num;
                    uf5Var.G1(true, true);
                    uf5Var.j5 = null;
                    bm.f3(new f33((Object) we5Var, intValue, (byte) 16));
                    return;
                }
                return;
            case 7:
                r98 r98Var = (r98) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                r98Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!r98.p1(tL_secureRequiredType.type)) {
                    if (r98.o1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    r98Var.I1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                r98Var.I1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                hg8 hg8Var = (hg8) this.b;
                am amVar = (am) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", amVar.c(false)));
                        if (bm.F3()) {
                            Toast.makeText(hg8Var.o1.getParentActivity(), hi6.M0(2131743750, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        bg4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((dz8) this.b).a((Context) this.c, i);
                return;
            case 10:
                iy9 iy9Var = (iy9) this.b;
                ((hy9) this.c).a(i);
                ((z30) iy9Var.c).f();
                return;
            case 11:
                kia kiaVar = (kia) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new m41(kiaVar.c, null).i(hi6.M0(2131743750, null)).j();
                return;
            case 12:
                fma fmaVar = (fma) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = fmaVar.g;
                ArrayList arrayList5 = fmaVar.c;
                if (i != 0) {
                    ema emaVar = new ema();
                    emaVar.a = i - 1;
                    emaVar.b = arrayList4;
                    arrayList5.add(emaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(emaVar.a);
                    } else {
                        StringBuilder m = o40.m(string, "|");
                        m.append(emaVar.a);
                        sb = m.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder m2 = o40.m(sb, ",");
                        m2.append(Math.round(((dma) arrayList4.get(i7)).a));
                        m2.append(",");
                        m2.append(Math.round(((dma) arrayList4.get(i7)).b));
                        sb = m2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    ema emaVar2 = (ema) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(emaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < emaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        dma dmaVar = (dma) emaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(dmaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(dmaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((emaVar2.c / fmaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                sqa sqaVar = (sqa) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    sqaVar.a.c1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    bm.g(str7);
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                byb bybVar = (byb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (bybVar.G == null) {
                            themeActivity.getMessagesController().K4(bybVar, null);
                            rv7.e().k(rv7.x4, bybVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + bybVar.G.slug;
                        themeActivity.showDialog(new tna(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            fr5Var = ((e) themeActivity).parentLayout;
                            if (fr5Var != null) {
                                cyb.q(bybVar, true, false);
                                fr5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) fr5Var2).V(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), bybVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new f1c(bybVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = hi6.M0(2131751443, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = hi6.M0(2131751444, "DeleteThemeAlert");
                            alertDialog$Builder.j(hi6.M0(2131751557, "Delete"), new x0a(f0Var, bybVar, (byte) 15));
                            alertDialog$Builder.g(hi6.M0(2131752564, "Cancel"), null);
                            de deVar = alertDialog$Builder.a;
                            themeActivity.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                ezb.X(textView, cyb.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (bybVar.b == null && bybVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = cyb.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(pbf.c(i10));
                            sb3.append("=");
                            sb3.append(iArr[i10]);
                            sb3.append("\n");
                        }
                        n0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(n0);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } catch (Exception e3) {
                            bg4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(bm.j1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            bg4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = bybVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(wf4.A(4), wf4.r(str2));
                            if (bm.E(n0, file)) {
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
                                bg4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = bybVar.d;
                        n0 = str9 != null ? cyb.n0(str9) : new File(bybVar.b);
                    }
                    str2 = bybVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(wf4.A(4), wf4.r(str2));
                    try {
                        if (bm.E(n0, file)) {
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, hi6.M0(2131745093, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        bg4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ ii(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
