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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        w6c w6cVar;
        w6c w6cVar2;
        String sb;
        ww5 ww5Var;
        ww5 ww5Var2;
        File o0;
        String str2;
        File file;
        Throwable th;
        FileOutputStream fileOutputStream;
        int i2 = 0;
        w6c w6cVar3 = null;
        r10 = null;
        FileOutputStream fileOutputStream2 = null;
        int i3 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.b;
                yp3 yp3Var = (yp3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    o48.n(aee.w0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (w51.a(yp3Var)) {
                    w51.z(yp3Var, i4, 0, null).j();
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
                        vh6 vh6Var = oVar.y0[0].d;
                        if (qyVar != null) {
                            i2 = an.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        vh6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                f31.u(oVar.P, str3);
                return;
            case 2:
                mi1 mi1Var = (mi1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    f31.q(mi1Var.a.n.getParentActivity(), str4, true);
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
                qx1 qx1Var = (qx1) this.b;
                String str5 = (String) this.c;
                an.g(str5);
                w51.b0(qx1Var).i(oo6.a0(null, null, 2131750807, str5)).j();
                return;
            case 4:
                ((t83) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                jp4 jp4Var = (jp4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    np4 np4Var = jp4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = np4.w0;
                    np4Var.g(str6);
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
                pk5 pk5Var = (pk5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                nl5 nl5Var = pk5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    nl5Var.m5 = num;
                    nl5Var.H1(true, true);
                    nl5Var.m5 = null;
                    an.h3(new e53((Object) pk5Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                rg8 rg8Var = (rg8) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                rg8Var.getClass();
                try {
                    w6cVar = new w6c();
                    try {
                        w6cVar.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    w6cVar = null;
                }
                if (!rg8.w1(w6cVar.type)) {
                    if (rg8.v1(w6cVar.type)) {
                        w6cVar2 = new w6c();
                        w6cVar2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    rg8Var.P1(w6cVar, w6cVar3, new ArrayList(), w6cVar3 != null);
                    return;
                }
                w6cVar.selfie_required = true;
                w6cVar.translation_required = true;
                w6cVar2 = new w6c();
                w6cVar2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                w6cVar3 = w6cVar;
                w6cVar = w6cVar2;
                rg8Var.P1(w6cVar, w6cVar3, new ArrayList(), w6cVar3 != null);
                return;
            case 8:
                in8 in8Var = (in8) this.b;
                zm zmVar = (zm) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", zmVar.c(false)));
                        if (an.H3()) {
                            Toast.makeText(in8Var.r1.getParentActivity(), oo6.M0(2131743643, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        lk4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((j69) this.b).a((Context) this.c, i);
                return;
            case 10:
                z5a z5aVar = (z5a) this.b;
                switch (((ku9) this.c).a) {
                    case 4:
                        pnf.b.b(i == 0 ? w5a.b : w5a.c);
                        break;
                    case 5:
                        pnf.c.b(s5a.values()[i]);
                        break;
                    case 6:
                        pnf.d.b(i == 0 ? t5a.b : t5a.c);
                        break;
                    default:
                        w36 w36Var = pnf.e;
                        int i6 = z5a.d[i];
                        synchronized (w36Var) {
                            w36Var.b = i6;
                            w36Var.a = true;
                            pta.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((i50) z5aVar.c).f();
                return;
            case 11:
                uqa uqaVar = (uqa) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new w51(uqaVar.c, null).i(oo6.M0(2131743643, null)).j();
                return;
            case 12:
                oua ouaVar = (oua) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = ouaVar.g;
                ArrayList arrayList5 = ouaVar.c;
                if (i != 0) {
                    nua nuaVar = new nua();
                    nuaVar.a = i - 1;
                    nuaVar.b = arrayList4;
                    arrayList5.add(nuaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(nuaVar.a);
                    } else {
                        StringBuilder l = w50.l(string, "|");
                        l.append(nuaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = w50.l(sb, ",");
                        l2.append(Math.round(((mua) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((mua) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    nua nuaVar2 = (nua) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(nuaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < nuaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        mua muaVar = (mua) nuaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(muaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(muaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((nuaVar2.c / ouaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                yya yyaVar = (yya) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    yyaVar.a.e1(str7);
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
                x2b x2bVar = (x2b) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = x2bVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                eqd eqdVar = (eqd) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (eqdVar.J == null) {
                            themeActivity.getMessagesController().Q4(eqdVar, null);
                            q28.e().k(q28.B4, eqdVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + eqdVar.J.slug;
                        themeActivity.showDialog(new bwa(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            ww5Var = ((e) themeActivity).parentLayout;
                            if (ww5Var != null) {
                                fqd.q(eqdVar, true, false);
                                ww5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) ww5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), eqdVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new jtd(eqdVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = oo6.M0(2131751407, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = oo6.M0(2131751408, "DeleteThemeAlert");
                            alertDialog$Builder.j(oo6.M0(2131751521, "Delete"), new m5a((Object) f0Var, (Object) eqdVar, (byte) 17));
                            alertDialog$Builder.g(oo6.M0(2131752532, "Cancel"), null);
                            df dfVar = alertDialog$Builder.a;
                            themeActivity.showDialog(dfVar);
                            TextView textView = (TextView) dfVar.d(-1);
                            if (textView != null) {
                                hrd.X(textView, fqd.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (eqdVar.b == null && eqdVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = fqd.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(v7h.c(i10));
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
                            lk4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(an.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            lk4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = eqdVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(gk4.B(4), gk4.s(str2));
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
                                lk4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = eqdVar.d;
                        o0 = str9 != null ? fqd.o0(str9) : new File(eqdVar.b);
                    }
                    str2 = eqdVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(gk4.B(4), gk4.s(str2));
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, oo6.M0(2131745015, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        lk4.g(e6, true);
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
