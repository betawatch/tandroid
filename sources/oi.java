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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oi implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oi(Object obj, Object obj2, byte b) {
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
        qm5 qm5Var;
        qm5 qm5Var2;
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
                bl3 bl3Var = (bl3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    nr7.n(aec.t0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (d41.a(bl3Var)) {
                    d41.z(bl3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                sx sxVar = oVar.L;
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
                    hm.g(str3);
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
                        v66 v66Var = oVar.v0[0].d;
                        if (sxVar != null) {
                            i2 = hm.L(32.0f);
                        } else {
                            i3 = 0;
                        }
                        v66Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                m11.u(oVar.M, str3);
                return;
            case 2:
                og1 og1Var = (og1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    m11.q(og1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    hm.g(str4);
                    return;
                }
                return;
            case 3:
                zv1 zv1Var = (zv1) this.b;
                String str5 = (String) this.c;
                hm.g(str5);
                d41.b0(zv1Var).i(nd6.a0(null, null, 2131750817, str5)).j();
                return;
            case 4:
                ((i53) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                ai4 ai4Var = (ai4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    fi4 fi4Var = ai4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = fi4.t0;
                    fi4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        hm.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                ea5 ea5Var = (ea5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                db5 db5Var = ea5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    db5Var.n5 = num;
                    db5Var.M1(true, true);
                    db5Var.n5 = null;
                    hm.c3(new om3((Object) ea5Var, intValue, (byte) 14));
                    return;
                }
                return;
            case 7:
                j38 j38Var = (j38) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                j38Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!j38.o1(tL_secureRequiredType.type)) {
                    if (j38.n1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    j38Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                j38Var.H1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                aa8 aa8Var = (aa8) this.b;
                gm gmVar = (gm) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", gmVar.c(false)));
                        if (hm.C3()) {
                            Toast.makeText(aa8Var.s1.getParentActivity(), nd6.M0(2131743815, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        fd4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((ts8) this.b).a((Context) this.c, i);
                return;
            case 10:
                cs9 cs9Var = (cs9) this.b;
                switch (((vr8) this.c).a) {
                    case 20:
                        zkd.d.b(i == 0 ? zr9.b : zr9.c);
                        break;
                    case 21:
                        zkd.e.b(vr9.values()[i]);
                        break;
                    case 22:
                        zkd.f.b(i == 0 ? wr9.b : wr9.c);
                        break;
                    default:
                        ft5 ft5Var = zkd.g;
                        int i6 = cs9.d[i];
                        synchronized (ft5Var) {
                            ft5Var.b = i6;
                            ft5Var.a = true;
                            sea.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((ny0) cs9Var.c).f();
                return;
            case 11:
                yba ybaVar = (yba) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new d41(ybaVar.c, null).i(nd6.M0(2131743815, null)).j();
                return;
            case 12:
                qfa qfaVar = (qfa) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = qfaVar.g;
                ArrayList arrayList5 = qfaVar.c;
                if (i != 0) {
                    pfa pfaVar = new pfa();
                    pfaVar.a = i - 1;
                    pfaVar.b = arrayList4;
                    arrayList5.add(pfaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(pfaVar.a);
                    } else {
                        StringBuilder l = b10.l(string, "|");
                        l.append(pfaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = b10.l(sb, ",");
                        l2.append(Math.round(((ofa) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((ofa) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    pfa pfaVar2 = (pfa) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(pfaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < pfaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        ofa ofaVar = (ofa) pfaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(ofaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(ofaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((pfaVar2.c / qfaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                dka dkaVar = (dka) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    dkaVar.a.Y0(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    hm.g(str7);
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                arb arbVar = (arb) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (arbVar.G == null) {
                            themeActivity.getMessagesController().K4(arbVar, null);
                            op7.e().k(op7.v4, arbVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().N2 + "/addtheme/" + arbVar.G.slug;
                        themeActivity.showDialog(new dha(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            qm5Var = ((e) themeActivity).parentLayout;
                            if (qm5Var != null) {
                                brb.t(arbVar, true, false);
                                qm5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) qm5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), arbVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new aub(arbVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.S = nd6.M0(2131751417, "DeleteThemeTitle");
                            alertDialog$Builder.a.U = nd6.M0(2131751418, "DeleteThemeAlert");
                            alertDialog$Builder.j(nd6.M0(2131751531, "Delete"), new sz9(f0Var, arbVar, (byte) 12));
                            alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                            ie ieVar = alertDialog$Builder.a;
                            themeActivity.showDialog(ieVar);
                            TextView textView = (TextView) ieVar.c(-1);
                            if (textView != null) {
                                asb.X(textView, brb.q7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (arbVar.b == null && arbVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = brb.hm;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(n3f.c(i10));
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
                            fd4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(hm.g1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            fd4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = arbVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(ad4.z(4), ad4.q(str2));
                            if (hm.E(p0, file)) {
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
                                fd4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = arbVar.d;
                        p0 = str9 != null ? brb.p0(str9) : new File(arbVar.b);
                    }
                    str2 = arbVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(ad4.z(4), ad4.q(str2));
                    try {
                        if (hm.E(p0, file)) {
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, nd6.M0(2131745155, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        fd4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ oi(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
