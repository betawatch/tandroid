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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
        gr5 gr5Var;
        gr5 gr5Var2;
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
                    qx7.n(glc.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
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
                        ob6 ob6Var = oVar.v0[0].d;
                        if (pxVar != null) {
                            i2 = bm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        ob6Var.g1(i3, i2);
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
                m41.b0(gw1Var).i(ii6.a0(null, null, 2131750843, str5)).j();
                return;
            case 4:
                ((w63) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                vk4 vk4Var = (vk4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    zk4 zk4Var = vk4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = zk4.t0;
                    zk4Var.g(str6);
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
                xe5 xe5Var = (xe5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                vf5 vf5Var = xe5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    vf5Var.j5 = num;
                    vf5Var.G1(true, true);
                    vf5Var.j5 = null;
                    bm.f3(new f33((Object) xe5Var, intValue, (byte) 16));
                    return;
                }
                return;
            case 7:
                s98 s98Var = (s98) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                s98Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!s98.p1(tL_secureRequiredType.type)) {
                    if (s98.o1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    s98Var.I1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                s98Var.I1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                ig8 ig8Var = (ig8) this.b;
                am amVar = (am) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", amVar.c(false)));
                        if (bm.F3()) {
                            Toast.makeText(ig8Var.o1.getParentActivity(), ii6.M0(2131743750, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        cg4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((ez8) this.b).a((Context) this.c, i);
                return;
            case 10:
                jy9 jy9Var = (jy9) this.b;
                ((iy9) this.c).a(i);
                ((z30) jy9Var.c).f();
                return;
            case 11:
                lia liaVar = (lia) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new m41(liaVar.c, null).i(ii6.M0(2131743750, null)).j();
                return;
            case 12:
                gma gmaVar = (gma) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = gmaVar.g;
                ArrayList arrayList5 = gmaVar.c;
                if (i != 0) {
                    fma fmaVar = new fma();
                    fmaVar.a = i - 1;
                    fmaVar.b = arrayList4;
                    arrayList5.add(fmaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(fmaVar.a);
                    } else {
                        StringBuilder m = o40.m(string, "|");
                        m.append(fmaVar.a);
                        sb = m.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder m2 = o40.m(sb, ",");
                        m2.append(Math.round(((ema) arrayList4.get(i7)).a));
                        m2.append(",");
                        m2.append(Math.round(((ema) arrayList4.get(i7)).b));
                        sb = m2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    fma fmaVar2 = (fma) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(fmaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < fmaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        ema emaVar = (ema) fmaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(emaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(emaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((fmaVar2.c / gmaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                tqa tqaVar = (tqa) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    tqaVar.a.c1(str7);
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
                dyb dybVar = (dyb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (dybVar.G == null) {
                            themeActivity.getMessagesController().K4(dybVar, null);
                            sv7.e().k(sv7.x4, dybVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + dybVar.G.slug;
                        themeActivity.showDialog(new una(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            gr5Var = ((e) themeActivity).parentLayout;
                            if (gr5Var != null) {
                                eyb.q(dybVar, true, false);
                                gr5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) gr5Var2).V(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), dybVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new h1c(dybVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = ii6.M0(2131751443, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = ii6.M0(2131751444, "DeleteThemeAlert");
                            alertDialog$Builder.j(ii6.M0(2131751557, "Delete"), new y0a(f0Var, dybVar, (byte) 15));
                            alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
                            de deVar = alertDialog$Builder.a;
                            themeActivity.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                gzb.X(textView, eyb.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (dybVar.b == null && dybVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = eyb.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(rbf.c(i10));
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
                            cg4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(bm.j1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            cg4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = dybVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(xf4.A(4), xf4.r(str2));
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
                                cg4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = dybVar.d;
                        n0 = str9 != null ? eyb.n0(str9) : new File(dybVar.b);
                    }
                    str2 = dybVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(xf4.A(4), xf4.r(str2));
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, ii6.M0(2131745093, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        cg4.g(e6, true);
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
