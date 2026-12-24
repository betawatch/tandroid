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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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

    /* JADX WARN: Removed duplicated region for block: B:182:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011d A[Catch: Exception -> 0x0179, TRY_LEAVE, TryCatch #5 {Exception -> 0x0179, blocks: (B:37:0x0117, B:39:0x011d, B:43:0x0165, B:42:0x015e, B:49:0x0156, B:47:0x0131), top: B:36:0x0117, inners: #8 }] */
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
        tr5 tr5Var;
        tr5 tr5Var2;
        File o0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        byte b = 15;
        int i2 = 0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = null;
        r15 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                om3 om3Var = (om3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    vy7.n(znc.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                int i6 = i4;
                if (j41.a(om3Var)) {
                    j41.z(om3Var, i6, 0, null).j();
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
                        cc6 cc6Var = oVar.v0[0].d;
                        if (pxVar != null) {
                            i2 = bm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        cc6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                s11.u(oVar.M, str3);
                return;
            case 2:
                yg1 yg1Var = (yg1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    s11.q(yg1Var.a.n.getParentActivity(), str4, true);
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
                zv1 zv1Var = (zv1) this.b;
                String str5 = (String) this.c;
                bm.g(str5);
                j41.b0(zv1Var).i(wi6.a0(null, null, 2131750840, str5)).j();
                return;
            case 4:
                ((r63) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                rk4 rk4Var = (rk4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    vk4 vk4Var = rk4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = vk4.t0;
                    vk4Var.g(str6);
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
                kf5 kf5Var = (kf5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                jg5 jg5Var = kf5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    jg5Var.j5 = num;
                    jg5Var.H1(true, true);
                    jg5Var.j5 = null;
                    bm.g3(new d33(kf5Var, intValue, b));
                    return;
                }
                return;
            case 7:
                jb8 jb8Var = (jb8) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                jb8Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!jb8.p1(tL_secureRequiredType.type)) {
                    if (jb8.o1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    jb8Var.I1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                jb8Var.I1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                zh8 zh8Var = (zh8) this.b;
                am amVar = (am) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", amVar.c(false)));
                        if (bm.G3()) {
                            Toast.makeText(zh8Var.o1.getParentActivity(), wi6.M0(2131743671, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((v09) this.b).a((Context) this.c, i);
                return;
            case 10:
                f0a f0aVar = (f0a) this.b;
                ((e0a) this.c).a(i);
                ((z30) f0aVar.c).f();
                return;
            case 11:
                jka jkaVar = (jka) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new j41(jkaVar.c, null).i(wi6.M0(2131743671, null)).j();
                return;
            case 12:
                goa goaVar = (goa) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = goaVar.g;
                ArrayList arrayList5 = goaVar.c;
                if (i != 0) {
                    foa foaVar = new foa();
                    foaVar.a = i - 1;
                    foaVar.b = arrayList4;
                    arrayList5.add(foaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(foaVar.a);
                    } else {
                        StringBuilder m = o40.m(string, "|");
                        m.append(foaVar.a);
                        sb = m.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder m2 = o40.m(sb, ",");
                        m2.append(Math.round(((eoa) arrayList4.get(i7)).a));
                        m2.append(",");
                        m2.append(Math.round(((eoa) arrayList4.get(i7)).b));
                        sb = m2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    foa foaVar2 = (foa) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(foaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < foaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        eoa eoaVar = (eoa) foaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(eoaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(eoaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((foaVar2.c / goaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                osa osaVar = (osa) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    osaVar.a.e1(str7);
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
            case 14:
                mwa mwaVar = (mwa) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = mwaVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                o0c o0cVar = (o0c) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (o0cVar.G == null) {
                            themeActivity.getMessagesController().M4(o0cVar, null);
                            xw7.e().k(xw7.A4, o0cVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().P2 + "/addtheme/" + o0cVar.G.slug;
                        themeActivity.showDialog(new tpa(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            tr5Var = ((e) themeActivity).parentLayout;
                            if (tr5Var != null) {
                                p0c.q(o0cVar, true, false);
                                tr5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) tr5Var2).V(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), o0cVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new t3c(o0cVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = wi6.M0(2131751440, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = wi6.M0(2131751441, "DeleteThemeAlert");
                            alertDialog$Builder.j(wi6.M0(2131751554, "Delete"), new n2a(f0Var, o0cVar, b));
                            alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                            de deVar = alertDialog$Builder.a;
                            themeActivity.showDialog(deVar);
                            TextView textView = (TextView) deVar.d(-1);
                            if (textView != null) {
                                r1c.X(textView, p0c.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (o0cVar.b == null && o0cVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = p0c.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(yef.c(i10));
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
                            zf4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(bm.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            zf4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = o0cVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(uf4.B(4), uf4.s(str2));
                            if (bm.E(o0, file)) {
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
                                zf4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = o0cVar.d;
                        o0 = str9 != null ? p0c.o0(str9) : new File(o0cVar.b);
                    }
                    str2 = o0cVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(uf4.B(4), uf4.s(str2));
                    try {
                        if (bm.E(o0, file)) {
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
                            } catch (Exception unused4) {
                                intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                            }
                        } else {
                            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(file));
                        }
                        themeActivity.startActivityForResult(Intent.createChooser(intent, wi6.M0(2131745043, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        zf4.g(e6, true);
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
