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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hi(Object obj, Object obj2, byte b) {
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
        iq5 iq5Var;
        iq5 iq5Var2;
        File p0;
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
                am3 am3Var = (am3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    pw7.n(djc.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                int i6 = i4;
                if (m41.a(am3Var)) {
                    m41.z(am3Var, i6, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                ox oxVar = oVar.L;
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
                    am.g(str3);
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
                        pa6 pa6Var = oVar.v0[0].d;
                        if (oxVar != null) {
                            i2 = am.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        pa6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                v11.u(oVar.M, str3);
                return;
            case 2:
                xg1 xg1Var = (xg1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    v11.q(xg1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    am.g(str4);
                    return;
                }
                return;
            case 3:
                hw1 hw1Var = (hw1) this.b;
                String str5 = (String) this.c;
                am.g(str5);
                m41.b0(hw1Var).i(jh6.a0(null, null, 2131750843, str5)).j();
                return;
            case 4:
                ((i63) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                gk4 gk4Var = (gk4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    kk4 kk4Var = gk4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = kk4.t0;
                    kk4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        am.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                zd5 zd5Var = (zd5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                xe5 xe5Var = zd5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    xe5Var.j5 = num;
                    xe5Var.G1(true, true);
                    xe5Var.j5 = null;
                    am.f3(new t23((Object) zd5Var, intValue, (byte) 16));
                    return;
                }
                return;
            case 7:
                m88 m88Var = (m88) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                m88Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!m88.p1(tL_secureRequiredType.type)) {
                    if (m88.o1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    m88Var.I1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                m88Var.I1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                cf8 cf8Var = (cf8) this.b;
                zl zlVar = (zl) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zlVar.c(false)));
                        if (am.F3()) {
                            Toast.makeText(cf8Var.o1.getParentActivity(), jh6.M0(2131743766, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        lf4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((zx8) this.b).a((Context) this.c, i);
                return;
            case 10:
                zw9 zw9Var = (zw9) this.b;
                ((yw9) this.c).a(i);
                ((z30) zw9Var.c).f();
                return;
            case 11:
                xga xgaVar = (xga) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new m41(xgaVar.c, null).i(jh6.M0(2131743766, null)).j();
                return;
            case 12:
                ska skaVar = (ska) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = skaVar.g;
                ArrayList arrayList5 = skaVar.c;
                if (i != 0) {
                    rka rkaVar = new rka();
                    rkaVar.a = i - 1;
                    rkaVar.b = arrayList4;
                    arrayList5.add(rkaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(rkaVar.a);
                    } else {
                        StringBuilder l = j10.l(string, "|");
                        l.append(rkaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = j10.l(sb, ",");
                        l2.append(Math.round(((qka) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((qka) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    rka rkaVar2 = (rka) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(rkaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < rkaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        qka qkaVar = (qka) rkaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(qkaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(qkaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((rkaVar2.c / skaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                gpa gpaVar = (gpa) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    gpaVar.a.c1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    am.g(str7);
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                iwb iwbVar = (iwb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (iwbVar.G == null) {
                            themeActivity.getMessagesController().K4(iwbVar, null);
                            ru7.e().k(ru7.x4, iwbVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + iwbVar.G.slug;
                        themeActivity.showDialog(new gma(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            iq5Var = ((e) themeActivity).parentLayout;
                            if (iq5Var != null) {
                                jwb.t(iwbVar, true, false);
                                iq5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) iq5Var2).V(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), iwbVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new hzb(iwbVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = jh6.M0(2131751443, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = jh6.M0(2131751444, "DeleteThemeAlert");
                            alertDialog$Builder.j(jh6.M0(2131751557, "Delete"), new n4a(f0Var, iwbVar, (byte) 13));
                            alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                            ce ceVar = alertDialog$Builder.a;
                            themeActivity.showDialog(ceVar);
                            TextView textView = (TextView) ceVar.d(-1);
                            if (textView != null) {
                                hxb.X(textView, jwb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (iwbVar.b == null && iwbVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = jwb.fm;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(j9f.c(i10));
                            sb3.append("=");
                            sb3.append(iArr[i10]);
                            sb3.append("\n");
                        }
                        p0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(p0);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Exception e2) {
                                e = e2;
                            }
                        } catch (Exception e3) {
                            lf4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(am.j1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            lf4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = iwbVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(gf4.A(4), gf4.r(str2));
                            if (am.E(p0, file)) {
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
                                lf4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = iwbVar.d;
                        p0 = str9 != null ? jwb.p0(str9) : new File(iwbVar.b);
                    }
                    str2 = iwbVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(gf4.A(4), gf4.r(str2));
                    try {
                        if (am.E(p0, file)) {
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, jh6.M0(2131745109, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        lf4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ hi(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
