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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jj(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x0480  */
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
        hx5 hx5Var;
        hx5 hx5Var2;
        File o0;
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
                gq3 gq3Var = (gq3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    h58.n(hwc.w0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (d61.a(gq3Var)) {
                    d61.z(gq3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                sy syVar = oVar.O;
                if (oVar.P == null || oVar.y0[0].c.I == null) {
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
                    cn.g(str3);
                    return;
                }
                int lastIndexOf = str3.lastIndexOf(35);
                if (lastIndexOf != -1) {
                    boolean isEmpty = TextUtils.isEmpty(oVar.y0[0].c.I.cached_page.url);
                    m[] mVarArr = oVar.y0;
                    String lowerCase = !isEmpty ? mVarArr[0].c.I.cached_page.url.toLowerCase() : mVarArr[0].c.I.url.toLowerCase();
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
                        di6 di6Var = oVar.y0[0].d;
                        if (syVar != null) {
                            i2 = cn.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        di6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                m31.u(oVar.P, str3);
                return;
            case 2:
                ti1 ti1Var = (ti1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    m31.q(ti1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    cn.g(str4);
                    return;
                }
                return;
            case 3:
                yx1 yx1Var = (yx1) this.b;
                String str5 = (String) this.c;
                cn.g(str5);
                d61.b0(yx1Var).i(xo6.a0(null, null, 2131750807, str5)).j();
                return;
            case 4:
                ((d93) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                sp4 sp4Var = (sp4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    xp4 xp4Var = sp4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = xp4.w0;
                    xp4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        cn.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                al5 al5Var = (al5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                yl5 yl5Var = al5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    yl5Var.m5 = num;
                    yl5Var.H1(true, true);
                    yl5Var.m5 = null;
                    cn.g3(new n53((Object) al5Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                wh8 wh8Var = (wh8) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                wh8Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!wh8.w1(tL_secureRequiredType.type)) {
                    if (wh8.v1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    wh8Var.P1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                wh8Var.P1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                mo8 mo8Var = (mo8) this.b;
                bn bnVar = (bn) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", bnVar.c(false)));
                        if (cn.G3()) {
                            Toast.makeText(mo8Var.r1.getParentActivity(), xo6.M0(2131743640, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((m79) this.b).a((Context) this.c, i);
                return;
            case 10:
                g7a g7aVar = (g7a) this.b;
                switch (((ov9) this.c).a) {
                    case 4:
                        s5e.b.b(i == 0 ? d7a.b : d7a.c);
                        break;
                    case 5:
                        s5e.c.b(z6a.values()[i]);
                        break;
                    case 6:
                        s5e.d.b(i == 0 ? a7a.b : a7a.c);
                        break;
                    default:
                        g46 g46Var = s5e.e;
                        int i6 = g7a.d[i];
                        synchronized (g46Var) {
                            g46Var.b = i6;
                            g46Var.a = true;
                            xua.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((k50) g7aVar.c).f();
                return;
            case 11:
                bsa bsaVar = (bsa) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new d61(bsaVar.c, null).i(xo6.M0(2131743640, null)).j();
                return;
            case 12:
                wva wvaVar = (wva) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = wvaVar.g;
                ArrayList arrayList5 = wvaVar.c;
                if (i != 0) {
                    vva vvaVar = new vva();
                    vvaVar.a = i - 1;
                    vvaVar.b = arrayList4;
                    arrayList5.add(vvaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(vvaVar.a);
                    } else {
                        StringBuilder l = y50.l(string, "|");
                        l.append(vvaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = y50.l(sb, ",");
                        l2.append(Math.round(((uva) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((uva) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    vva vvaVar2 = (vva) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(vvaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < vvaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        uva uvaVar = (uva) vvaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(uvaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(uvaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((vvaVar2.c / wvaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                f0b f0bVar = (f0b) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    f0bVar.a.e1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    cn.g(str7);
                    return;
                }
                return;
            case 14:
                e4b e4bVar = (e4b) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = e4bVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                k8c k8cVar = (k8c) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (k8cVar.J == null) {
                            themeActivity.getMessagesController().O4(k8cVar, null);
                            j38.e().k(j38.B4, k8cVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + k8cVar.J.slug;
                        themeActivity.showDialog(new jxa(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            hx5Var = ((e) themeActivity).parentLayout;
                            if (hx5Var != null) {
                                l8c.q(k8cVar, true, false);
                                hx5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) hx5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), k8cVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new qbc(k8cVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = xo6.M0(2131751407, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = xo6.M0(2131751408, "DeleteThemeAlert");
                            alertDialog$Builder.j(xo6.M0(2131751521, "Delete"), new l9a((Object) f0Var, (Object) k8cVar, (byte) 16));
                            alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
                            ef efVar = alertDialog$Builder.a;
                            themeActivity.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                n9c.X(textView, l8c.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (k8cVar.b == null && k8cVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = l8c.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(tpf.c(i10));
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
                            tk4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(cn.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            tk4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = k8cVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(ok4.B(4), ok4.s(str2));
                            if (cn.E(o0, file)) {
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
                                tk4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = k8cVar.d;
                        o0 = str9 != null ? l8c.o0(str9) : new File(k8cVar.b);
                    }
                    str2 = k8cVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(ok4.B(4), ok4.s(str2));
                    try {
                        if (cn.E(o0, file)) {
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, xo6.M0(2131745012, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        tk4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ jj(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
