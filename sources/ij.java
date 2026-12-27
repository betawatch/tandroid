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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ij(Object obj, Object obj2, byte b) {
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
        e8c e8cVar;
        e8c e8cVar2;
        String sb;
        yw5 yw5Var;
        yw5 yw5Var2;
        File o0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        e8c e8cVar3 = null;
        r10 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                zp3 zp3Var = (zp3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    c58.n(mfe.w0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (x51.a(zp3Var)) {
                    x51.z(zp3Var, i4, 0, null).j();
                    return;
                }
                return;
            case 1:
                o oVar = (o) this.b;
                String str3 = (String) this.c;
                qy qyVar = oVar.O;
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
                    an.g(str3);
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
                        xh6 xh6Var = oVar.y0[0].d;
                        if (qyVar != null) {
                            i2 = an.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        xh6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                g31.u(oVar.P, str3);
                return;
            case 2:
                ni1 ni1Var = (ni1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    g31.q(ni1Var.a.n.getParentActivity(), str4, true);
                    return;
                }
                if (i == 1) {
                    if (str4.startsWith("mailto:")) {
                        str4 = str4.substring(7);
                    } else if (str4.startsWith("tel:")) {
                        str4 = str4.substring(4);
                    }
                    an.g(str4);
                    return;
                }
                return;
            case 3:
                rx1 rx1Var = (rx1) this.b;
                String str5 = (String) this.c;
                an.g(str5);
                x51.b0(rx1Var).i(qo6.a0(null, null, 2131750807, str5)).j();
                return;
            case 4:
                ((u83) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                kp4 kp4Var = (kp4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    op4 op4Var = kp4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = op4.w0;
                    op4Var.g(str6);
                    return;
                } else {
                    if (i == 1) {
                        if (str6.startsWith("mailto:")) {
                            str6 = str6.substring(7);
                        } else if (str6.startsWith("tel:")) {
                            str6 = str6.substring(4);
                        }
                        an.g(str6);
                        return;
                    }
                    return;
                }
            case 6:
                rk5 rk5Var = (rk5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                pl5 pl5Var = rk5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    pl5Var.m5 = num;
                    pl5Var.H1(true, true);
                    pl5Var.m5 = null;
                    an.h3(new f53((Object) rk5Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                rh8 rh8Var = (rh8) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                rh8Var.getClass();
                try {
                    e8cVar = new e8c();
                    try {
                        e8cVar.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    e8cVar = null;
                }
                if (!rh8.w1(e8cVar.type)) {
                    if (rh8.v1(e8cVar.type)) {
                        e8cVar2 = new e8c();
                        e8cVar2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    rh8Var.P1(e8cVar, e8cVar3, new ArrayList(), e8cVar3 != null);
                    return;
                }
                e8cVar.selfie_required = true;
                e8cVar.translation_required = true;
                e8cVar2 = new e8c();
                e8cVar2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                e8cVar3 = e8cVar;
                e8cVar = e8cVar2;
                rh8Var.P1(e8cVar, e8cVar3, new ArrayList(), e8cVar3 != null);
                return;
            case 8:
                io8 io8Var = (io8) this.b;
                zm zmVar = (zm) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zmVar.c(false)));
                        if (an.H3()) {
                            Toast.makeText(io8Var.r1.getParentActivity(), qo6.M0(2131743643, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((i79) this.b).a((Context) this.c, i);
                return;
            case 10:
                z6a z6aVar = (z6a) this.b;
                switch (((jv9) this.c).a) {
                    case 4:
                        dpf.b.b(i == 0 ? w6a.b : w6a.c);
                        break;
                    case 5:
                        dpf.c.b(s6a.values()[i]);
                        break;
                    case 6:
                        dpf.d.b(i == 0 ? t6a.b : t6a.c);
                        break;
                    default:
                        y36 y36Var = dpf.e;
                        int i6 = z6a.d[i];
                        synchronized (y36Var) {
                            y36Var.b = i6;
                            y36Var.a = true;
                            pua.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((i50) z6aVar.c).f();
                return;
            case 11:
                tra traVar = (tra) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new x51(traVar.c, null).i(qo6.M0(2131743643, null)).j();
                return;
            case 12:
                ova ovaVar = (ova) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = ovaVar.g;
                ArrayList arrayList5 = ovaVar.c;
                if (i != 0) {
                    nva nvaVar = new nva();
                    nvaVar.a = i - 1;
                    nvaVar.b = arrayList4;
                    arrayList5.add(nvaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(nvaVar.a);
                    } else {
                        StringBuilder l = w50.l(string, "|");
                        l.append(nvaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = w50.l(sb, ",");
                        l2.append(Math.round(((mva) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((mva) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    nva nvaVar2 = (nva) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(nvaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < nvaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        mva mvaVar = (mva) nvaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(mvaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(mvaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((nvaVar2.c / ovaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                xza xzaVar = (xza) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    xzaVar.a.e1(str7);
                    return;
                }
                if (i == 1) {
                    if (str7.startsWith("mailto:")) {
                        str7 = str7.substring(7);
                    } else if (str7.startsWith("tel:")) {
                        str7 = str7.substring(4);
                    }
                    an.g(str7);
                    return;
                }
                return;
            case 14:
                w3b w3bVar = (w3b) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = w3bVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                nrd nrdVar = (nrd) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (nrdVar.J == null) {
                            themeActivity.getMessagesController().Q4(nrdVar, null);
                            e38.e().k(e38.B4, nrdVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + nrdVar.J.slug;
                        themeActivity.showDialog(new bxa(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            yw5Var = ((e) themeActivity).parentLayout;
                            if (yw5Var != null) {
                                ord.q(nrdVar, true, false);
                                yw5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) yw5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), nrdVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new tud(nrdVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = qo6.M0(2131751407, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = qo6.M0(2131751408, "DeleteThemeAlert");
                            alertDialog$Builder.j(qo6.M0(2131751521, "Delete"), new m6a((Object) f0Var, (Object) nrdVar, (byte) 17));
                            alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                            df dfVar = alertDialog$Builder.a;
                            themeActivity.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                qsd.X(textView, ord.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (nrdVar.b == null && nrdVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = ord.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(j9h.c(i10));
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
                            mk4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(an.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            mk4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = nrdVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(hk4.B(4), hk4.s(str2));
                            if (an.E(o0, file)) {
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
                                mk4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = nrdVar.d;
                        o0 = str9 != null ? ord.o0(str9) : new File(nrdVar.b);
                    }
                    str2 = nrdVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(hk4.B(4), hk4.s(str2));
                    try {
                        if (an.E(o0, file)) {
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, qo6.M0(2131745015, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        mk4.g(e6, true);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ ij(Object obj, ArrayList arrayList, byte b) {
        this.a = b;
        this.c = obj;
        this.b = arrayList;
    }
}
