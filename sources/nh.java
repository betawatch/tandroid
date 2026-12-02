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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        wn5 wn5Var;
        wn5 wn5Var2;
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
                yk3 yk3Var = (yk3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    pt7.n(dgc.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (p31.a(yk3Var)) {
                    p31.z(yk3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                rw rwVar = oVar.L;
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
                        a86 a86Var = oVar.v0[0].d;
                        if (rwVar != null) {
                            i2 = gl.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        a86Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                y01.u(oVar.M, str3);
                return;
            case 2:
                cg1 cg1Var = (cg1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    y01.q(cg1Var.a.n.getParentActivity(), str4, true);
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
                ov1 ov1Var = (ov1) this.b;
                String str5 = (String) this.c;
                gl.g(str5);
                p31.b0(ov1Var).i(ue6.a0(null, null, 2131750841, str5)).j();
                return;
            case 4:
                ((h53) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                vi4 vi4Var = (vi4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    zi4 zi4Var = vi4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = zi4.t0;
                    zi4Var.g(str6);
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
                kb5 kb5Var = (kb5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                jc5 jc5Var = kb5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    jc5Var.j5 = num;
                    jc5Var.G1(true, true);
                    jc5Var.j5 = null;
                    gl.d3(new lm3((Object) kb5Var, intValue, (byte) 14));
                    return;
                }
                return;
            case 7:
                l58 l58Var = (l58) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                l58Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!l58.o1(tL_secureRequiredType.type)) {
                    if (l58.n1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    l58Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                l58Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                bc8 bc8Var = (bc8) this.b;
                fl flVar = (fl) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", flVar.c(false)));
                        if (gl.D3()) {
                            Toast.makeText(bc8Var.o1.getParentActivity(), ue6.M0(2131743834, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((xu8) this.b).a((Context) this.c, i);
                return;
            case 10:
                eu9 eu9Var = (eu9) this.b;
                switch (((af8) this.c).a) {
                    case 25:
                        lnd.d.b(i == 0 ? bu9.b : bu9.c);
                        break;
                    case 26:
                        lnd.e.b(xt9.values()[i]);
                        break;
                    case 27:
                        lnd.f.b(i == 0 ? yt9.b : yt9.c);
                        break;
                    default:
                        ku5 ku5Var = lnd.g;
                        int i6 = eu9.d[i];
                        synchronized (ku5Var) {
                            ku5Var.b = i6;
                            ku5Var.a = true;
                            xga.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((zx0) eu9Var.c).f();
                return;
            case 11:
                dea deaVar = (dea) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new p31(deaVar.c, null).i(ue6.M0(2131743834, null)).j();
                return;
            case 12:
                vha vhaVar = (vha) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = vhaVar.g;
                ArrayList arrayList5 = vhaVar.c;
                if (i != 0) {
                    uha uhaVar = new uha();
                    uhaVar.a = i - 1;
                    uhaVar.b = arrayList4;
                    arrayList5.add(uhaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(uhaVar.a);
                    } else {
                        StringBuilder l = m00.l(string, "|");
                        l.append(uhaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = m00.l(sb, ",");
                        l2.append(Math.round(((tha) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((tha) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    uha uhaVar2 = (uha) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(uhaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < uhaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        tha thaVar = (tha) uhaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(thaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(thaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((uhaVar2.c / vhaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                ima imaVar = (ima) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    imaVar.a.Y0(str7);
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
                dtb dtbVar = (dtb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (dtbVar.G == null) {
                            themeActivity.getMessagesController().J4(dtbVar, null);
                            or7.e().k(or7.v4, dtbVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + dtbVar.G.slug;
                        themeActivity.showDialog(new jja(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            wn5Var = ((e) themeActivity).parentLayout;
                            if (wn5Var != null) {
                                etb.t(dtbVar, true, false);
                                wn5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) wn5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), dtbVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new cwb(dtbVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = ue6.M0(2131751441, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = ue6.M0(2131751442, "DeleteThemeAlert");
                            alertDialog$Builder.j(ue6.M0(2131751555, "Delete"), new u1a(f0Var, dtbVar, (byte) 12));
                            alertDialog$Builder.g(ue6.M0(2131752562, "Cancel"), null);
                            hd hdVar = alertDialog$Builder.a;
                            themeActivity.showDialog(hdVar);
                            TextView textView = (TextView) hdVar.c(-1);
                            if (textView != null) {
                                cub.X(textView, etb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (dtbVar.b == null && dtbVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = etb.hm;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(a6f.c(i10));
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
                            zd4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(gl.h1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            zd4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = dtbVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(ud4.A(4), ud4.r(str2));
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
                                zd4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = dtbVar.d;
                        p0 = str9 != null ? etb.p0(str9) : new File(dtbVar.b);
                    }
                    str2 = dtbVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(ud4.A(4), ud4.r(str2));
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, ue6.M0(2131745174, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        zd4.g(e6, true);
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
