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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
        jq5 jq5Var;
        jq5 jq5Var2;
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
                bm3 bm3Var = (bm3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    cx7.n(njc.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                int i6 = i4;
                if (m41.a(bm3Var)) {
                    m41.z(bm3Var, i6, 0, null).j();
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
                        ra6 ra6Var = oVar.v0[0].d;
                        if (pxVar != null) {
                            i2 = bm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        ra6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                v11.u(oVar.M, str3);
                return;
            case 2:
                zg1 zg1Var = (zg1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    v11.q(zg1Var.a.n.getParentActivity(), str4, true);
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
                kw1 kw1Var = (kw1) this.b;
                String str5 = (String) this.c;
                bm.g(str5);
                m41.b0(kw1Var).i(kh6.a0(null, null, 2131750842, str5)).j();
                return;
            case 4:
                ((k63) this.b).h((Integer[][]) this.c, i);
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
                        bm.g(str6);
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
                    bm.f3(new v23((Object) zd5Var, intValue, (byte) 16));
                    return;
                }
                return;
            case 7:
                w88 w88Var = (w88) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                w88Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!w88.o1(tL_secureRequiredType.type)) {
                    if (w88.n1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    w88Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                w88Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                lf8 lf8Var = (lf8) this.b;
                am amVar = (am) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", amVar.c(false)));
                        if (bm.F3()) {
                            Toast.makeText(lf8Var.o1.getParentActivity(), kh6.M0(2131743780, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((iy8) this.b).a((Context) this.c, i);
                return;
            case 10:
                ix9 ix9Var = (ix9) this.b;
                ((hx9) this.c).a(i);
                ((wy0) ix9Var.c).f();
                return;
            case 11:
                fha fhaVar = (fha) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new m41(fhaVar.c, null).i(kh6.M0(2131743780, null)).j();
                return;
            case 12:
                zka zkaVar = (zka) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = zkaVar.g;
                ArrayList arrayList5 = zkaVar.c;
                if (i != 0) {
                    yka ykaVar = new yka();
                    ykaVar.a = i - 1;
                    ykaVar.b = arrayList4;
                    arrayList5.add(ykaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(ykaVar.a);
                    } else {
                        StringBuilder l = k10.l(string, "|");
                        l.append(ykaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = k10.l(sb, ",");
                        l2.append(Math.round(((xka) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((xka) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    yka ykaVar2 = (yka) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(ykaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < ykaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        xka xkaVar = (xka) ykaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(xkaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(xkaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((ykaVar2.c / zkaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                npa npaVar = (npa) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    npaVar.a.c1(str7);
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
                mwb mwbVar = (mwb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (mwbVar.G == null) {
                            themeActivity.getMessagesController().K4(mwbVar, null);
                            dv7.e().k(dv7.x4, mwbVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + mwbVar.G.slug;
                        themeActivity.showDialog(new nma(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            jq5Var = ((e) themeActivity).parentLayout;
                            if (jq5Var != null) {
                                nwb.t(mwbVar, true, false);
                                jq5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) jq5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), mwbVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new mzb(mwbVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = kh6.M0(2131751442, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = kh6.M0(2131751443, "DeleteThemeAlert");
                            alertDialog$Builder.j(kh6.M0(2131751556, "Delete"), new v7a(f0Var, mwbVar, (byte) 12));
                            alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), null);
                            de deVar = alertDialog$Builder.a;
                            themeActivity.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                lxb.X(textView, nwb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (mwbVar.b == null && mwbVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = nwb.fm;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(s9f.c(i10));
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
                            mf4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(bm.j1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            mf4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = mwbVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(hf4.A(4), hf4.r(str2));
                            if (bm.E(p0, file)) {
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
                                mf4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = mwbVar.d;
                        p0 = str9 != null ? nwb.p0(str9) : new File(mwbVar.b);
                    }
                    str2 = mwbVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(hf4.A(4), hf4.r(str2));
                    try {
                        if (bm.E(p0, file)) {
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, kh6.M0(2131745123, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        mf4.g(e6, true);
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
