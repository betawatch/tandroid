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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh(Object obj, Object obj2, byte b) {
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
        vl5 vl5Var;
        vl5 vl5Var2;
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
                dk3 dk3Var = (dk3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    dr7.n(pdc.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (e31.a(dk3Var)) {
                    e31.z(dk3Var, i4, 0, null).j();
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
                    gl.g(str3);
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
                        a66 a66Var = oVar.v0[0].d;
                        if (swVar != null) {
                            i2 = gl.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        a66Var.g1(i3, i2);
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
                    gl.g(str4);
                    return;
                }
                return;
            case 3:
                cv1 cv1Var = (cv1) this.b;
                String str5 = (String) this.c;
                gl.g(str5);
                e31.b0(cv1Var).i(sc6.a0(null, null, 2131750841, str5)).j();
                return;
            case 4:
                ((k43) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                rh4 rh4Var = (rh4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    vh4 vh4Var = rh4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = vh4.t0;
                    vh4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        gl.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                j95 j95Var = (j95) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ha5 ha5Var = j95Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    ha5Var.n5 = num;
                    ha5Var.M1(true, true);
                    ha5Var.n5 = null;
                    gl.d3(new rl3((Object) j95Var, intValue, (byte) 14));
                    return;
                }
                return;
            case 7:
                z28 z28Var = (z28) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                z28Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!z28.n1(tL_secureRequiredType.type)) {
                    if (z28.m1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    z28Var.G1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                z28Var.G1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                p98 p98Var = (p98) this.b;
                fl flVar = (fl) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", flVar.c(false)));
                        if (gl.D3()) {
                            Toast.makeText(p98Var.s1.getParentActivity(), sc6.M0(2131743839, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((js8) this.b).a((Context) this.c, i);
                return;
            case 10:
                ur9 ur9Var = (ur9) this.b;
                switch (((q09) this.c).a) {
                    case 14:
                        mkd.d.b(i == 0 ? rr9.b : rr9.c);
                        break;
                    case 15:
                        mkd.e.b(nr9.values()[i]);
                        break;
                    case 16:
                        mkd.f.b(i == 0 ? or9.b : or9.c);
                        break;
                    default:
                        ks5 ks5Var = mkd.g;
                        int i6 = ur9.d[i];
                        synchronized (ks5Var) {
                            ks5Var.b = i6;
                            ks5Var.a = true;
                            mea.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((ox0) ur9Var.c).f();
                return;
            case 11:
                sba sbaVar = (sba) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new e31(sbaVar.c, null).i(sc6.M0(2131743839, null)).j();
                return;
            case 12:
                kfa kfaVar = (kfa) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = kfaVar.g;
                ArrayList arrayList5 = kfaVar.c;
                if (i != 0) {
                    jfa jfaVar = new jfa();
                    jfaVar.a = i - 1;
                    jfaVar.b = arrayList4;
                    arrayList5.add(jfaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(jfaVar.a);
                    } else {
                        StringBuilder l = b00.l(string, "|");
                        l.append(jfaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = b00.l(sb, ",");
                        l2.append(Math.round(((ifa) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((ifa) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    jfa jfaVar2 = (jfa) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(jfaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < jfaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        ifa ifaVar = (ifa) jfaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(ifaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(ifaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((jfaVar2.c / kfaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                wja wjaVar = (wja) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    wjaVar.a.Y0(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    gl.g(str7);
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                oqb oqbVar = (oqb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (oqbVar.G == null) {
                            themeActivity.getMessagesController().J4(oqbVar, null);
                            ep7.e().k(ep7.v4, oqbVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + oqbVar.G.slug;
                        themeActivity.showDialog(new xga(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            vl5Var = ((e) themeActivity).parentLayout;
                            if (vl5Var != null) {
                                pqb.t(oqbVar, true, false);
                                vl5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) vl5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), oqbVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new ntb(oqbVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = sc6.M0(2131751441, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = sc6.M0(2131751442, "DeleteThemeAlert");
                            alertDialog$Builder.j(sc6.M0(2131751555, "Delete"), new kz9(f0Var, oqbVar, (byte) 12));
                            alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
                            hd hdVar = alertDialog$Builder.a;
                            themeActivity.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                nrb.X(textView, pqb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (oqbVar.b == null && oqbVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = pqb.hm;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(b3f.c(i10));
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
                            yc4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(gl.h1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            yc4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = oqbVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(tc4.A(4), tc4.r(str2));
                            if (gl.E(p0, file)) {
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
                                yc4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = oqbVar.d;
                        p0 = str9 != null ? pqb.p0(str9) : new File(oqbVar.b);
                    }
                    str2 = oqbVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(tc4.A(4), tc4.r(str2));
                    try {
                        if (gl.E(p0, file)) {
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, sc6.M0(2131745179, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        yc4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ nh(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
