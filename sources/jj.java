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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        dx5 dx5Var;
        dx5 dx5Var2;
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
                eq3 eq3Var = (eq3) this.c;
                int i4 = i == 0 ? 0 : i == 1 ? 1 : i == 2 ? 2 : 3;
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    t48.n(yuc.w0).T(((Long) arrayList.get(i5)).longValue(), i4, 0L);
                }
                if (b61.a(eq3Var)) {
                    b61.z(eq3Var, i4, 0, null).j();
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
                        bi6 bi6Var = oVar.y0[0].d;
                        if (syVar != null) {
                            i2 = cn.M(32.0f);
                        } else {
                            i3 = 0;
                        }
                        bi6Var.g1(i3, i2);
                        oVar.j(null);
                        return;
                    }
                }
                k31.u(oVar.P, str3);
                return;
            case 2:
                ri1 ri1Var = (ri1) this.b;
                String str4 = (String) this.c;
                if (i == 0) {
                    k31.q(ri1Var.a.n.getParentActivity(), str4, true);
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
                wx1 wx1Var = (wx1) this.b;
                String str5 = (String) this.c;
                cn.g(str5);
                b61.b0(wx1Var).i(uo6.a0(null, null, 2131750807, str5)).j();
                return;
            case 4:
                ((b93) this.b).h((Integer[][]) this.c, i);
                return;
            case 5:
                qp4 qp4Var = (qp4) this.b;
                String str6 = (String) this.c;
                if (i == 0) {
                    vp4 vp4Var = qp4Var.a.w;
                    SpannableStringBuilder[] spannableStringBuilderArr = vp4.w0;
                    vp4Var.g(str6);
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
                wk5 wk5Var = (wk5) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ul5 ul5Var = wk5Var.b;
                if (VoIPService.getSharedInstance() != null) {
                    Integer num = (Integer) arrayList2.get(i);
                    int intValue = num.intValue();
                    ul5Var.m5 = num;
                    ul5Var.H1(true, true);
                    ul5Var.m5 = null;
                    cn.g3(new l53((Object) wk5Var, intValue, (byte) 15));
                    return;
                }
                return;
            case 7:
                wg8 wg8Var = (wg8) this.c;
                ArrayList arrayList3 = (ArrayList) this.b;
                wg8Var.getClass();
                try {
                    tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                    try {
                        tL_secureRequiredType.type = (TLRPC.SecureValueType) ((Class) arrayList3.get(i)).newInstance();
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    tL_secureRequiredType = null;
                }
                if (!wg8.w1(tL_secureRequiredType.type)) {
                    if (wg8.v1(tL_secureRequiredType.type)) {
                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                    }
                    wg8Var.P1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                    return;
                }
                tL_secureRequiredType.selfie_required = true;
                tL_secureRequiredType.translation_required = true;
                tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                tL_secureRequiredType3 = tL_secureRequiredType;
                tL_secureRequiredType = tL_secureRequiredType2;
                wg8Var.P1(tL_secureRequiredType, tL_secureRequiredType3, new ArrayList(), tL_secureRequiredType3 != null);
                return;
            case 8:
                mn8 mn8Var = (mn8) this.b;
                bn bnVar = (bn) this.c;
                if (i == 0) {
                    try {
                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", bnVar.c(false)));
                        if (cn.G3()) {
                            Toast.makeText(mn8Var.r1.getParentActivity(), uo6.M0(2131743643, null), 0).show();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                return;
            case 9:
                ((o69) this.b).a((Context) this.c, i);
                return;
            case 10:
                g6a g6aVar = (g6a) this.b;
                switch (((ou9) this.c).a) {
                    case 4:
                        n4e.b.b(i == 0 ? d6a.b : d6a.c);
                        break;
                    case 5:
                        n4e.c.b(z5a.values()[i]);
                        break;
                    case 6:
                        n4e.d.b(i == 0 ? a6a.b : a6a.c);
                        break;
                    default:
                        d46 d46Var = n4e.e;
                        int i6 = g6a.d[i];
                        synchronized (d46Var) {
                            d46Var.b = i6;
                            d46Var.a = true;
                            xta.a.edit().putInt("round_video_video_bitrate", i6).apply();
                            break;
                        }
                }
                ((k50) g6aVar.c).f();
                return;
            case 11:
                bra braVar = (bra) this.b;
                ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", (String) this.c));
                new b61(braVar.c, null).i(uo6.M0(2131743643, null)).j();
                return;
            case 12:
                wua wuaVar = (wua) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                SharedPreferences sharedPreferences = wuaVar.g;
                ArrayList arrayList5 = wuaVar.c;
                if (i != 0) {
                    vua vuaVar = new vua();
                    vuaVar.a = i - 1;
                    vuaVar.b = arrayList4;
                    arrayList5.add(vuaVar);
                    String string = sharedPreferences.getString("moretemplates", null);
                    if (string == null) {
                        sb = String.valueOf(vuaVar.a);
                    } else {
                        StringBuilder l = y50.l(string, "|");
                        l.append(vuaVar.a);
                        sb = l.toString();
                    }
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        StringBuilder l2 = y50.l(sb, ",");
                        l2.append(Math.round(((uua) arrayList4.get(i7)).a));
                        l2.append(",");
                        l2.append(Math.round(((uua) arrayList4.get(i7)).b));
                        sb = l2.toString();
                    }
                    sharedPreferences.edit().putString("moretemplates", sb).apply();
                    return;
                }
                StringBuilder sb2 = new StringBuilder("[");
                for (int i8 = 0; i8 < arrayList5.size(); i8++) {
                    vua vuaVar2 = (vua) arrayList5.get(i8);
                    if (i8 > 0) {
                        sb2.append(",\n");
                    }
                    sb2.append("\t{\n\t\t\"shape\": ");
                    sb2.append(vuaVar2.a);
                    sb2.append(",\n\t\t\"points\": [");
                    for (int i9 = 0; i9 < vuaVar2.b.size(); i9++) {
                        if (i9 > 0) {
                            sb2.append(",");
                        }
                        uua uuaVar = (uua) vuaVar2.b.get(i9);
                        sb2.append("[");
                        sb2.append(Math.round(uuaVar.a));
                        sb2.append(",");
                        sb2.append(Math.round(uuaVar.b));
                        sb2.append("]");
                    }
                    sb2.append("],\n\t\t\"freq\": ");
                    sb2.append(Math.round(((vuaVar2.c / wuaVar.a) * 100.0f) * 100.0f) / 100.0f);
                    sb2.append("\n\t}");
                }
                sb2.append("\n]");
                Log.i("shapedetector", sb2.toString());
                return;
            case 13:
                fza fzaVar = (fza) this.b;
                String str7 = (String) this.c;
                if (i == 0) {
                    fzaVar.a.e1(str7);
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
                e3b e3bVar = (e3b) this.c;
                ArrayList arrayList6 = (ArrayList) this.b;
                Activity parentActivity = e3bVar.getParentActivity();
                if (parentActivity instanceof LaunchActivity) {
                    ((LaunchActivity) parentActivity).P0(((Integer) arrayList6.get(i)).intValue());
                    return;
                }
                return;
            default:
                f0 f0Var = (f0) this.b;
                c7c c7cVar = (c7c) this.c;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if (i == 0) {
                        if (c7cVar.J == null) {
                            themeActivity.getMessagesController().P4(c7cVar, null);
                            v28.e().k(v28.B4, c7cVar, null);
                            return;
                        }
                        String str8 = "https://" + themeActivity.getMessagesController().S2 + "/addtheme/" + c7cVar.J.slug;
                        themeActivity.showDialog(new jwa(themeActivity.getParentActivity(), null, str8, false, str8, false, null));
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            dx5Var = ((e) themeActivity).parentLayout;
                            if (dx5Var != null) {
                                d7c.q(c7cVar, true, false);
                                dx5Var2 = ((e) themeActivity).parentLayout;
                                ((ActionBarLayout) dx5Var2).W(true, true);
                                new ThemeEditorView().d(themeActivity.getParentActivity(), c7cVar);
                                return;
                            }
                            return;
                        }
                        if (i == 3) {
                            themeActivity.presentFragment(new hac(c7cVar, null, false));
                            return;
                        }
                        if (themeActivity.getParentActivity() != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                            alertDialog$Builder.a.V = uo6.M0(2131751407, "DeleteThemeTitle");
                            alertDialog$Builder.a.X = uo6.M0(2131751408, "DeleteThemeAlert");
                            alertDialog$Builder.j(uo6.M0(2131751521, "Delete"), new l8a((Object) f0Var, (Object) c7cVar, (byte) 16));
                            alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                            ef efVar = alertDialog$Builder.a;
                            themeActivity.showDialog(efVar);
                            TextView textView = (TextView) efVar.d(-1);
                            if (textView != null) {
                                f8c.X(textView, d7c.k7, null);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (c7cVar.b == null && c7cVar.d == null) {
                        StringBuilder sb3 = new StringBuilder();
                        int[] iArr = d7c.Zl;
                        for (int i10 = 0; i10 < iArr.length; i10++) {
                            sb3.append(nof.c(i10));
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
                            rk4.g(e3, true);
                        }
                        try {
                            fileOutputStream.write(cn.k1(sb3.toString()));
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e = e4;
                            fileOutputStream2 = fileOutputStream;
                            rk4.g(e, true);
                            if (fileOutputStream2 != null) {
                                fileOutputStream2.close();
                            }
                            str2 = c7cVar.a;
                            if (!str2.endsWith(".attheme")) {
                            }
                            file = new File(mk4.B(4), mk4.s(str2));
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
                                rk4.g(e5, true);
                                throw th;
                            }
                        }
                    } else {
                        String str9 = c7cVar.d;
                        o0 = str9 != null ? d7c.o0(str9) : new File(c7cVar.b);
                    }
                    str2 = c7cVar.a;
                    if (!str2.endsWith(".attheme")) {
                        str2 = str2.concat(".attheme");
                    }
                    file = new File(mk4.B(4), mk4.s(str2));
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
                        themeActivity.startActivityForResult(Intent.createChooser(intent, uo6.M0(2131745015, "ShareFile")), 500);
                        return;
                    } catch (Exception e6) {
                        rk4.g(e6, true);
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
