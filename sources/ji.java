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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ji implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ji(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011a A[Catch: Exception -> 0x0174, TRY_LEAVE, TryCatch #9 {Exception -> 0x0174, blocks: (B:37:0x0114, B:39:0x011a, B:43:0x0160, B:42:0x0159, B:49:0x0151, B:47:0x012c), top: B:36:0x0114, inners: #12 }] */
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
        aw5 aw5Var;
        aw5 aw5Var2;
        File n0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        byte b = 16;
        int i2 = 0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = null;
        r11 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                bp3 bp3Var = (bp3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    t38.n(ztc.w0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                int i6 = i4;
                if (d51.a(bp3Var)) {
                    d51.z(bp3Var, i6, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                rx rxVar = oVar.O;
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
                    cm.g(str3);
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
                        ug6 ug6Var = oVar.y0[0].d;
                        if (rxVar != null) {
                            i2 = cm.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        ug6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                l21.u(oVar.P, str3);
                return;
            case 2:
                vh1 vh1Var = (vh1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    l21.q(vh1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    cm.g(str4);
                    return;
                }
                return;
            case 3:
                zw1 zw1Var = (zw1) this.b;
                String str5 = (String) this.c;
                cm.g(str5);
                d51.b0(zw1Var).i(on6.a0(null, null, 2131750843, str5)).j();
                return;
            case 4:
                ((z73) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                lo4 lo4Var = (lo4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    po4 po4Var = lo4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = po4.w0;
                    po4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        cm.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                sj5 sj5Var = (sj5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                rk5 rk5Var = sj5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    rk5Var.m5 = num;
                    rk5Var.G1(true, true);
                    rk5Var.m5 = null;
                    cm.f3(new k43(sj5Var, intValue, b));
                    return;
                }
                return;
            case 7:
                lg8 lg8Var = (lg8) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                lg8Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!lg8.w1(tL_secureRequiredType.type)) {
                    if (lg8.v1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    lg8Var.P1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                lg8Var.P1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                an8 an8Var = (an8) this.b;
                bm bmVar = (bm) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", bmVar.c(false)));
                        if (cm.F3()) {
                            Toast.makeText(an8Var.r1.getParentActivity(), on6.M0(2131743714, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((z59) this.b).a((Context) this.c, i);
                return;
            case 10:
                s5a s5aVar = (s5a) this.b;
                switch (((xt9) this.c).a) {
                    case 4:
                        d3e.b.b(i == 0 ? p5a.b : p5a.c);
                        break;
                    case 5:
                        d3e.c.b(l5a.values()[i]);
                        break;
                    case 6:
                        d3e.d.b(i == 0 ? m5a.b : m5a.c);
                        break;
                    default:
                        z26 z26Var = d3e.e;
                        int i7 = s5a.d[i];
                        synchronized (z26Var) {
                            z26Var.b = i7;
                            z26Var.a = true;
                            gta.a.edit().putInt("round_video_video_bitrate", i7).apply();
                            break;
                        }
                }
                ((j40) s5aVar.c).f();
                return;
            case 11:
                kqa kqaVar = (kqa) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new d51(kqaVar.c, null).i(on6.M0(2131743714, null)).j();
                return;
            case 12:
                gua guaVar = (gua) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = guaVar.g;
                ArrayList arrayList5 = guaVar.c;
                if (i != 0) {
                    fua fuaVar = new fua();
                    fuaVar.a = i - 1;
                    fuaVar.b = arrayList4;
                    arrayList5.add(fuaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(fuaVar.a);
                    } else {
                        StringBuilder l = y40.l(string, "|");
                        l.append(fuaVar.a);
                        sb = l.toString();
                    }
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        StringBuilder l2 = y40.l(sb, ",");
                        l2.append(Math.round(((eua) arrayList4.get(i8)).a));
                        l2.append(",");
                        l2.append(Math.round(((eua) arrayList4.get(i8)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                    fua fuaVar2 = (fua) arrayList5.get(i9);
                    if (i9 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(fuaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i10 = 0; i10 < fuaVar2.b.size(); i10++) {
                        if (i10 > 0) {
                            sb2.append(",");
                        }
                        eua euaVar = (eua) fuaVar2.b.get(i10);
                        sb2.append("[");
                        sb2.append(Math.round(euaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(euaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((fuaVar2.c / guaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                oya oyaVar = (oya) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    oyaVar.a.d1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    cm.g(str7);
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                i6c i6cVar = (i6c) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (i6cVar.J == null) {
                            themeActivity.getMessagesController().K4(i6cVar, null);
                            v18.e().k(v18.x4, i6cVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + i6cVar.J.slug;
                        themeActivity.showDialog(new tva(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            aw5Var = ((e) themeActivity).parentLayout;
                            if (aw5Var != null) {
                                j6c.q(i6cVar, true, false);
                                aw5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) aw5Var2).V(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), i6cVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new o9c(i6cVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = on6.M0(2131751443, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = on6.M0(2131751444, "DeleteThemeAlert");
                            alertDialog$Builder.j(on6.M0(2131751557, "Delete"), new g8a(f0Var, i6cVar, b));
                            alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                            ee eeVar = alertDialog$Builder.a;
                            themeActivity.showDialog(eeVar);
                            TextView textView = (TextView) eeVar.d(-1);
                            if (textView != null) {
                                m7c.X(textView, j6c.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (i6cVar.b == null && i6cVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = j6c.Zl;
                        for (int i11 = 0; i11 < iArr.length; i11++) {
                            sb3.append(gnf.c(i11));
                            sb3.append("=");
                            sb3.append(iArr[i11]);
                            sb3.append("\n");
                        }
                        n0 = new File(a.h(), "default_theme.attheme");
                        try {
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(n0);
                                } catch (Exception e2) {
                                    e = e2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } catch (Exception e3) {
                            pj4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(cm.j1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            pj4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = i6cVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(kj4.A(4), kj4.r(str2));
                            if (cm.E(n0, file)) {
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
                                pj4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = i6cVar.d;
                        n0 = str9 != null ? j6c.n0(str9) : new File(i6cVar.b);
                    }
                    str2 = i6cVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(kj4.A(4), kj4.r(str2));
                    try {
                        if (cm.E(n0, file)) {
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, on6.M0(2131745057, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        pj4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ ji(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
