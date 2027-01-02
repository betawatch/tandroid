// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Vibrator;
import android.telephony.PhoneNumberUtils;
import android.telephony.TelephonyManager;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Base64;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import org.json.JSONArray;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class i48 extends e implements fq7 {
    public TextView A0;
    public HashMap A1;
    public tte B0;
    public HashMap B1;
    public tte C0;
    public final HashMap C1;
    public uba D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public vz0 F1;
    public TextView G0;
    public boolean G1;
    public wdd H;
    public TextView H0;
    public final o38 H1;
    public final vtc I;
    public TextView I0;
    public String I1;
    public vtc J;
    public q24 J0;
    public xp7 J1;
    public ArrayList K;
    public mse K0;
    public u38 K1;
    public final ytc L;
    public mse L0;
    public vz0 L1;
    public final ytc M;
    public ImageView M0;
    public byte M1;
    public oed N;
    public TextView N0;
    public final mla[] N1;
    public dhd O;
    public TextView O0;
    public bf O1;
    public t7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public fw2 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public fw2 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public tte V;
    public f12 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public hse Y;
    public final ArrayList Y0;
    public hse Z;
    public final HashMap Z0;
    public String a;
    public hse a0;
    public final HashMap a1;
    public final int b;
    public tte b0;
    public final HashMap b1;
    public long c;
    public EditTextBoldCursor[] c0;
    public HashMap c1;
    public final String d;
    public ViewGroup[] d0;
    public boolean d1;
    public final String e;
    public EditTextBoldCursor[] e0;
    public boolean e1;
    public boolean f;
    public ScrollView f0;
    public long f1;
    public LinearLayout g0;
    public byte[] g1;
    public final String h;
    public LinearLayout h0;
    public String h1;
    public LinearLayout i0;
    public byte[] i1;
    public LinearLayout j0;
    public boolean j1;
    public LinearLayout k0;
    public boolean k1;
    public LinearLayout l0;
    public i48 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public bh5 n0;
    public cy9 n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public uba p0;
    public cy9 p1;
    public uba q0;
    public cy9 q1;
    public final String r;
    public mse r0;
    public final HashMap r1;
    public String s;
    public mse s0;
    public final HashMap s1;
    public mse t0;
    public final HashMap t1;
    public mse u0;
    public final HashMap u1;
    public tte v0;
    public final HashMap v1;
    public String w;
    public int w0;
    public final HashMap w1;
    public String x;
    public final boolean[] x0;
    public final HashMap x1;
    public final int[] y;
    public boolean y0;
    public final HashMap y1;
    public boolean z0;
    public final HashMap z1;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public i48(int i, long j, String str, String str2, String str3, String str4, String str5, wdd wddVar, oed oedVar) {
        this(i, wddVar, oedVar, (vtc) null, (ytc) null, (vtc) null, (ytc) null, (HashMap) null, (HashMap) null);
        int i2;
        String q1;
        String str6;
        String str7;
        String str8;
        this.c = j;
        this.d = str3;
        this.e = str4;
        this.h = str;
        this.r = str2;
        this.n = str5;
        if (i != 0 || wddVar.errors.isEmpty()) {
            return;
        }
        try {
            Collections.sort(wddVar.errors, new wv6(this));
            int size = wddVar.errors.size();
            int i3 = 0;
            while (i3 < size) {
                ztc ztcVar = wddVar.errors.get(i3);
                byte[] bArr = null;
                if (ztcVar instanceof euc) {
                    euc eucVar = (euc) ztcVar;
                    q1 = q1(eucVar.type);
                    str6 = eucVar.text;
                    bArr = eucVar.file_hash;
                    str7 = null;
                    str8 = "front";
                } else if (ztcVar instanceof fuc) {
                    fuc fucVar = (fuc) ztcVar;
                    q1 = q1(fucVar.type);
                    str6 = fucVar.text;
                    bArr = fucVar.file_hash;
                    str7 = null;
                    str8 = "reverse";
                } else if (ztcVar instanceof guc) {
                    guc gucVar = (guc) ztcVar;
                    q1 = q1(gucVar.type);
                    str6 = gucVar.text;
                    bArr = gucVar.file_hash;
                    str7 = null;
                    str8 = "selfie";
                } else {
                    if (ztcVar instanceof huc) {
                        huc hucVar = (huc) ztcVar;
                        q1 = q1(hucVar.type);
                        str6 = hucVar.text;
                        bArr = hucVar.file_hash;
                        str7 = null;
                    } else if (ztcVar instanceof iuc) {
                        iuc iucVar = (iuc) ztcVar;
                        q1 = q1(iucVar.type);
                        str6 = iucVar.text;
                        str7 = null;
                    } else {
                        if (ztcVar instanceof cuc) {
                            cuc cucVar = (cuc) ztcVar;
                            q1 = q1(cucVar.type);
                            str6 = cucVar.text;
                            bArr = cucVar.file_hash;
                            str7 = null;
                        } else if (ztcVar instanceof duc) {
                            duc ducVar = (duc) ztcVar;
                            q1 = q1(ducVar.type);
                            str6 = ducVar.text;
                            str7 = null;
                        } else if (ztcVar instanceof auc) {
                            auc aucVar = (auc) ztcVar;
                            q1 = q1(aucVar.type);
                            str6 = aucVar.text;
                            bArr = aucVar.hash;
                            str7 = null;
                            str8 = "error_all";
                        } else {
                            if (ztcVar instanceof buc) {
                                buc bucVar = (buc) ztcVar;
                                int i4 = 0;
                                while (i4 < wddVar.values.size()) {
                                    itc itcVar = wddVar.values.get(i4).data;
                                    if (itcVar == null || !Arrays.equals(itcVar.data_hash, bucVar.data_hash)) {
                                        i4++;
                                        size = size;
                                    } else {
                                        q1 = q1(bucVar.type);
                                        str6 = bucVar.text;
                                        String str9 = bucVar.field;
                                        bArr = bucVar.data_hash;
                                        str7 = str9;
                                        str8 = "data";
                                    }
                                }
                            }
                            i2 = size;
                            i3++;
                            size = i2;
                        }
                        str8 = "files";
                    }
                    str8 = "translation";
                }
                HashMap hashMap = (HashMap) this.y1.get(q1);
                if (hashMap == null) {
                    hashMap = new HashMap();
                    i2 = size;
                    this.y1.put(q1, hashMap);
                    this.z1.put(q1, str6);
                } else {
                    i2 = size;
                }
                String encodeToString = bArr != null ? Base64.encodeToString(bArr, 2) : "";
                switch (str8.hashCode()) {
                    case -1840647503:
                        if (!str8.equals("translation")) {
                            break;
                        } else if (bArr == null) {
                            hashMap.put("translation_all", str6);
                            break;
                        } else {
                            hashMap.put("translation" + encodeToString, str6);
                            break;
                        }
                    case -906020504:
                        if (!str8.equals("selfie")) {
                            break;
                        } else {
                            hashMap.put("selfie" + encodeToString, str6);
                            break;
                        }
                    case 3076010:
                        if (str8.equals("data") && str7 != null) {
                            hashMap.put(str7, str6);
                            break;
                        }
                        break;
                    case 97434231:
                        if (!str8.equals("files")) {
                            break;
                        } else if (bArr == null) {
                            hashMap.put("files_all", str6);
                            break;
                        } else {
                            hashMap.put("files" + encodeToString, str6);
                            break;
                        }
                    case 97705513:
                        if (!str8.equals("front")) {
                            break;
                        } else {
                            hashMap.put("front" + encodeToString, str6);
                            break;
                        }
                    case 329856746:
                        if (!str8.equals("error_all")) {
                            break;
                        } else {
                            hashMap.put("error_all", str6);
                            break;
                        }
                    case 1099846370:
                        if (!str8.equals("reverse")) {
                            break;
                        } else {
                            hashMap.put("reverse" + encodeToString, str6);
                            break;
                        }
                }
                i3++;
                size = i2;
            }
        } catch (Exception unused) {
        }
    }

    public static boolean a1(byte[] bArr, Long l) {
        if (bArr == null || bArr.length != 32) {
            return false;
        }
        int i = 0;
        for (byte b : bArr) {
            i += b & 255;
        }
        if (i % jq7.d4 != 239) {
            return false;
        }
        return l == null || Utilities.g(Utilities.o((long) bArr.length, bArr, 0)) == l.longValue();
    }

    public static void a2(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    fwe.l(editTextBoldCursor, 30, eve.A6, null);
                    if (z) {
                        fwe.l(editTextBoldCursor, 34, eve.B6, null);
                        fwe.l(editTextBoldCursor, 35, eve.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            fwe.F(editTextBoldCursor, eve.e6, eve.f6, eve.j7, null);
                            if (editTextBoldCursor.getPaddingLeft() != paddingLeft || editTextBoldCursor.getPaddingTop() != paddingTop || editTextBoldCursor.getPaddingRight() != paddingRight || editTextBoldCursor.getPaddingBottom() != paddingBottom) {
                                editTextBoldCursor.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                            }
                        }
                    }
                }
            }
        }
    }

    public static String i1(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr2 == null || bArr2.length != 32 || bArr3 == null || bArr3.length != 32) {
            return null;
        }
        byte[] s = Utilities.s(bArr2, bArr3);
        byte[] bArr4 = new byte[32];
        System.arraycopy(s, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(s, 32, bArr5, 0, 16);
        int length = bArr.length;
        byte[] bArr6 = new byte[length];
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        Utilities.b(bArr6, bArr4, bArr5, 0, length, 0, 0);
        if (!Arrays.equals(Utilities.o(length, bArr6, 0), bArr3)) {
            return null;
        }
        int i = bArr6[0] & 255;
        return new String(bArr6, i, length - i);
    }

    public static String o1(cy9 cy9Var) {
        byte[] bArr;
        if (cy9Var == null) {
            return "";
        }
        ktc ktcVar = cy9Var.b;
        if (ktcVar != null && (bArr = ktcVar.file_hash) != null) {
            return Base64.encodeToString(bArr, 2);
        }
        byte[] bArr2 = cy9Var.f;
        return bArr2 != null ? Base64.encodeToString(bArr2, 2) : "";
    }

    public static int p1(String str) {
        str.getClass();
        switch (str) {
            case "residence_country_code":
                return 26;
            case "last_name_native":
            case "last_name":
                return 22;
            case "gender":
                return 24;
            case "street_line1":
                return 29;
            case "street_line2":
                return 30;
            case "first_name":
            case "first_name_native":
                return 20;
            case "city":
                return 32;
            case "state":
                return 33;
            case "middle_name":
            case "middle_name_native":
                return 21;
            case "expiry_date":
                return 28;
            case "document_no":
                return 27;
            case "birth_date":
                return 23;
            case "country_code":
                return 25;
            case "post_code":
                return 31;
            default:
                return 100;
        }
    }

    public static String q1(kuc kucVar) {
        return kucVar == kuc.r ? "personal_details" : kucVar == kuc.h ? "passport" : kucVar == kuc.f ? "internal_passport" : kucVar == kuc.c ? "driver_license" : kucVar == kuc.e ? "identity_card" : kucVar == kuc.y ? "utility_bill" : kucVar == kuc.a ? "address" : kucVar == kuc.b ? "bank_statement" : kucVar == kuc.w ? "rental_agreement" : kucVar == kuc.x ? "temporary_registration" : kucVar == kuc.n ? "passport_registration" : kucVar == kuc.d ? "email" : kucVar == kuc.s ? "phone" : "";
    }

    public static byte[] r1() {
        byte[] bArr = new byte[32];
        Utilities.b.nextBytes(bArr);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            i += bArr[i2] & 255;
        }
        int i3 = i % jq7.d4;
        if (i3 != 239) {
            int i4 = jq7.O3 - i3;
            int nextInt = Utilities.b.nextInt(32);
            int i5 = (bArr[nextInt] & 255) + i4;
            if (i5 < 255) {
                i5 += jq7.d4;
            }
            bArr[nextInt] = (byte) (i5 % jq7.d4);
        }
        return bArr;
    }

    public static String s1(kuc kucVar) {
        return kucVar == kuc.h ? md6.M0(2131754671, null) : kucVar == kuc.c ? md6.M0(2131754676, null) : kucVar == kuc.e ? md6.M0(2131754673, null) : kucVar == kuc.y ? md6.M0(2131754666, null) : kucVar == kuc.b ? md6.M0(2131754677, null) : kucVar == kuc.w ? md6.M0(2131754668, null) : kucVar == kuc.f ? md6.M0(2131754672, null) : kucVar == kuc.n ? md6.M0(2131754670, null) : kucVar == kuc.x ? md6.M0(2131754667, null) : kucVar == kuc.s ? md6.M0(2131754669, null) : kucVar == kuc.d ? md6.M0(2131754675, null) : "";
    }

    public static boolean v1(kuc kucVar) {
        return kucVar == kuc.y || kucVar == kuc.b || kucVar == kuc.n || kucVar == kuc.x || kucVar == kuc.w;
    }

    public static boolean w1(kuc kucVar) {
        return kucVar == kuc.c || kucVar == kuc.h || kucVar == kuc.f || kucVar == kuc.e;
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new jwd((byte) 17), new f38(this, (byte) 0), 10), this.classGuid);
            return;
        }
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        alertDialog$Builder.g(md6.M0(2131745598, null), new e38(this, (byte) 4));
        String M0 = md6.M0(2131745599, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131745601, null);
        showDialog(bfVar);
    }

    public final void B1() {
        mef mefVar = new mef(this.currentAccount, 0, this.N);
        mefVar.b0 = true;
        presentFragment(mefVar);
    }

    public final /* synthetic */ void C1(pgd pgdVar) {
        oed oedVar = this.N;
        oedVar.email_unconfirmed_pattern = pgdVar.email_pattern;
        presentFragment(new mef(this.currentAccount, 4, oedVar));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        vtc vtcVar;
        vtc vtcVar2;
        vtc vtcVar3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            utc utcVar = this.H.required_types.get(i3);
            if (utcVar instanceof vtc) {
                vtcVar = (vtc) utcVar;
            } else {
                if (utcVar instanceof wtc) {
                    wtc wtcVar = (wtc) utcVar;
                    if (wtcVar.types.isEmpty()) {
                        continue;
                    } else {
                        utc utcVar2 = wtcVar.types.get(0);
                        if (utcVar2 instanceof vtc) {
                            vtc vtcVar4 = (vtc) utcVar2;
                            int size2 = wtcVar.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    vtcVar = vtcVar4;
                                    break;
                                }
                                utc utcVar3 = wtcVar.types.get(i4);
                                if (utcVar3 instanceof vtc) {
                                    vtc vtcVar5 = (vtc) utcVar3;
                                    if (t1(vtcVar5, true) != null) {
                                        vtcVar = vtcVar5;
                                        break;
                                    }
                                }
                                i4++;
                            }
                        } else {
                            continue;
                        }
                    }
                } else {
                    continue;
                }
            }
            ytc t1 = t1(vtcVar, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                h48 h48Var = (h48) hashMap2.get(vtcVar);
                if (h48Var == null && (vtcVar2 = (vtc) hashMap.get(vtcVar)) != null) {
                    h48Var = (h48) hashMap2.get(vtcVar2);
                }
                pm.E3(h48Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(vtcVar.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                h48 h48Var2 = (h48) hashMap2.get(vtcVar);
                if (h48Var2 == null && (vtcVar3 = (vtc) hashMap.get(vtcVar)) != null) {
                    h48Var2 = (h48) hashMap2.get(vtcVar3);
                }
                pm.E3(h48Var2);
                return;
            }
            boolean z = vtcVar.selfie_required;
            boolean z2 = vtcVar.translation_required;
            p38 p38Var = new p38();
            p38Var.a = t1;
            p38Var.b = z;
            p38Var.c = z2;
            arrayList2.add(p38Var);
        }
        Y1(false, true);
        rvd rvdVar = new rvd();
        rvdVar.value_hashes = new ArrayList<>();
        rvdVar.bot_id = this.c;
        rvdVar.scope = this.h;
        String str = this.r;
        rvdVar.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            p38 p38Var2 = (p38) arrayList2.get(i5);
            ytc ytcVar = p38Var2.a;
            JSONObject jSONObject2 = new JSONObject();
            rtc rtcVar = ytcVar.plain_data;
            if (rtcVar == null) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    itc itcVar = ytcVar.data;
                    if (itcVar != null) {
                        byte[] j1 = j1(itcVar.secret, itcVar.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(ytcVar.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (ytcVar.files.isEmpty()) {
                        i = size3;
                        i2 = i5;
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = ytcVar.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            ktc ktcVar = (ktc) ytcVar.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(ktcVar.secret, ktcVar.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(ktcVar.file_hash, 2));
                                    jSONObject4.put("secret", Base64.encodeToString(j12, 2));
                                    jSONArray.put(jSONObject4);
                                    i6++;
                                    size4 = i7;
                                    size3 = i;
                                    i5 = i2;
                                } catch (Exception unused2) {
                                }
                            } catch (Exception unused3) {
                            }
                        }
                        i = size3;
                        i2 = i5;
                        jSONObject3.put("files", jSONArray);
                    }
                    jtc jtcVar = ytcVar.front_side;
                    if (jtcVar instanceof ktc) {
                        ktc ktcVar2 = (ktc) jtcVar;
                        byte[] j13 = j1(ktcVar2.secret, ktcVar2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(ktcVar2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    jtc jtcVar2 = ytcVar.reverse_side;
                    if (jtcVar2 instanceof ktc) {
                        ktc ktcVar3 = (ktc) jtcVar2;
                        byte[] j14 = j1(ktcVar3.secret, ktcVar3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(ktcVar3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (p38Var2.b) {
                        jtc jtcVar3 = ytcVar.selfie;
                        if (jtcVar3 instanceof ktc) {
                            ktc ktcVar4 = (ktc) jtcVar3;
                            byte[] j15 = j1(ktcVar4.secret, ktcVar4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(ktcVar4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (p38Var2.c && !ytcVar.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = ytcVar.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            ktc ktcVar5 = (ktc) ytcVar.translation.get(i8);
                            byte[] j16 = j1(ktcVar5.secret, ktcVar5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(ktcVar5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(ytcVar.type), jSONObject3);
                } catch (Exception unused4) {
                }
                juc jucVar = new juc();
                jucVar.type = ytcVar.type;
                jucVar.hash = ytcVar.hash;
                rvdVar.value_hashes.add(jucVar);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            } else if (rtcVar instanceof stc) {
            } else if (rtcVar instanceof ttc) {
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            juc jucVar2 = new juc();
            jucVar2.type = ytcVar.type;
            jucVar2.hash = ytcVar.hash;
            rvdVar.value_hashes.add(jucVar2);
            i5 = i2 + 1;
            arrayList2 = arrayList;
            size3 = i;
        }
        JSONObject jSONObject9 = new JSONObject();
        try {
            jSONObject9.put("secure_data", jSONObject);
        } catch (Exception unused5) {
        }
        Object obj = this.d;
        if (obj != null) {
            try {
                jSONObject9.put("payload", obj);
            } catch (Exception unused6) {
            }
        }
        Object obj2 = this.e;
        if (obj2 != null) {
            try {
                jSONObject9.put("nonce", obj2);
            } catch (Exception unused7) {
            }
        }
        ll2 l1 = l1(pm.k1(jSONObject9.toString()));
        htc htcVar = new htc();
        rvdVar.credentials = htcVar;
        htcVar.hash = (byte[]) l1.e;
        htcVar.data = (byte[]) l1.d;
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", ""), 0)));
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, rSAPublicKey);
            rvdVar.credentials.secret = cipher.doFinal((byte[]) l1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            xc4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(rvdVar, new f38(this, b)), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(String str, boolean z) {
        byte[] bArr;
        byte[] c;
        rlc rlcVar;
        zwd zwdVar = new zwd();
        if (z) {
            c = this.S0;
        } else {
            if (!(this.N.current_algo instanceof slc)) {
                bArr = null;
                z38 z38Var = new z38(this, z, bArr, zwdVar, str);
                oed oedVar = this.N;
                rlcVar = oedVar.current_algo;
                if (rlcVar instanceof slc) {
                    bvb bvbVar = new bvb();
                    bvbVar.text = "PASSWORD_HASH_INVALID";
                    z38Var.run(null, bvbVar);
                    return;
                }
                yyb d = x8i.d(bArr, oedVar.srp_id, oedVar.srp_B, (slc) rlcVar);
                zwdVar.password = d;
                if (d != null) {
                    ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(zwdVar, z38Var, 10), this.classGuid);
                    return;
                } else {
                    bvb bvbVar2 = new bvb();
                    bvbVar2.text = "ALGO_INVALID";
                    z38Var.run(null, bvbVar2);
                    return;
                }
            }
            c = x8i.c(pm.k1(str), (slc) this.N.current_algo);
        }
        bArr = c;
        z38 z38Var2 = new z38(this, z, bArr, zwdVar, str);
        oed oedVar2 = this.N;
        rlcVar = oedVar2.current_algo;
        if (rlcVar instanceof slc) {
        }
    }

    public final /* synthetic */ void F1(cy9 cy9Var, int i) {
        String str = cy9Var.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            cy9 cy9Var2 = this.n1;
            if (cy9Var2 != null) {
                g48 g48Var = (g48) hashMap.remove(cy9Var2);
                if (g48Var != null) {
                    this.k0.removeView(g48Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            cy9 cy9Var3 = this.p1;
            if (cy9Var3 != null) {
                g48 g48Var2 = (g48) hashMap.remove(cy9Var3);
                if (g48Var2 != null) {
                    this.i0.removeView(g48Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            cy9 cy9Var4 = this.q1;
            if (cy9Var4 != null) {
                g48 g48Var3 = (g48) hashMap.remove(cy9Var4);
                if (g48Var3 != null) {
                    this.j0.removeView(g48Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, cy9Var);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        sc4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(cy9Var, i);
        e2(i);
    }

    public final /* synthetic */ void G1(bvb bvbVar, String str, vz0 vz0Var, TLObject tLObject, lyd lydVar) {
        if (bvbVar != null) {
            sk.c0(this.currentAccount, bvbVar, this, lydVar, str);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str);
        i48 i48Var = new i48(7, this.H, this.N, this.I, (ytc) null, (vtc) null, (ytc) null, hashMap, (HashMap) null);
        i48Var.currentAccount = this.currentAccount;
        i48Var.i1 = this.i1;
        i48Var.g1 = this.g1;
        i48Var.F1 = vz0Var;
        i48Var.O = (dhd) tLObject;
        presentFragment(i48Var, true);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new f38(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        bf bfVar = this.O1;
        if (bfVar == null) {
            return;
        }
        try {
            bfVar.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        this.O1 = null;
    }

    public final void J1() {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.O1 != null) {
            return;
        }
        bf bfVar = new bf(3, null, getParentActivity());
        this.O1 = bfVar;
        bfVar.m0 = false;
        bfVar.show();
    }

    public final void K1(View view) {
        if (view == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        pm.E3(view);
        T1(view);
    }

    public final void L1(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        if (z) {
            this.c0[0].setText("");
        }
        pm.E3(this.c0[0]);
    }

    public final void M1(boolean z) {
        String obj;
        if (z) {
            obj = null;
        } else {
            obj = this.c0[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                L1(false);
                return;
            }
            Y1(true, true);
        }
        Utilities.e.b(new pq6((Object) this, z, (Object) obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        kuc kucVar = kuc.s;
        if (u1(kucVar)) {
            arrayList.add(md6.M0(2131754669, null));
            arrayList2.add(kucVar);
        }
        kuc kucVar2 = kuc.d;
        if (u1(kucVar2)) {
            arrayList.add(md6.M0(2131754675, null));
            arrayList2.add(kucVar2);
        }
        kuc kucVar3 = kuc.r;
        if (u1(kucVar3)) {
            arrayList.add(md6.M0(2131754674, null));
            arrayList2.add(kucVar3);
        }
        kuc kucVar4 = kuc.h;
        if (u1(kucVar4)) {
            arrayList.add(md6.M0(2131754671, null));
            arrayList2.add(kucVar4);
        }
        kuc kucVar5 = kuc.f;
        if (u1(kucVar5)) {
            arrayList.add(md6.M0(2131754672, null));
            arrayList2.add(kucVar5);
        }
        kuc kucVar6 = kuc.n;
        if (u1(kucVar6)) {
            arrayList.add(md6.M0(2131754670, null));
            arrayList2.add(kucVar6);
        }
        kuc kucVar7 = kuc.x;
        if (u1(kucVar7)) {
            arrayList.add(md6.M0(2131754667, null));
            arrayList2.add(kucVar7);
        }
        kuc kucVar8 = kuc.e;
        if (u1(kucVar8)) {
            arrayList.add(md6.M0(2131754673, null));
            arrayList2.add(kucVar8);
        }
        kuc kucVar9 = kuc.c;
        if (u1(kucVar9)) {
            arrayList.add(md6.M0(2131754676, null));
            arrayList2.add(kucVar9);
        }
        kuc kucVar10 = kuc.a;
        if (u1(kucVar10)) {
            arrayList.add(md6.M0(2131754678, null));
            arrayList2.add(kucVar10);
        }
        kuc kucVar11 = kuc.y;
        if (u1(kucVar11)) {
            arrayList.add(md6.M0(2131754666, null));
            arrayList2.add(kucVar11);
        }
        kuc kucVar12 = kuc.b;
        if (u1(kucVar12)) {
            arrayList.add(md6.M0(2131754677, null));
            arrayList2.add(kucVar12);
        }
        kuc kucVar13 = kuc.w;
        if (u1(kucVar13)) {
            arrayList.add(md6.M0(2131754668, null));
            arrayList2.add(kucVar13);
        }
        if (getParentActivity() == null || arrayList.isEmpty()) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131747028, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new bj((Object) this, arrayList2, (byte) 7));
        showDialog(bfVar);
    }

    public final void O1() {
        int size;
        if (getParentActivity() == null) {
            return;
        }
        byte b = this.W0;
        ArrayList arrayList = this.m1;
        int i = 1;
        if (b == 0 && arrayList.size() >= 20) {
            X1(md6.M0(R.string.AppName, null), md6.a0("PassportUploadMaxReached", null, 2131746983, md6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        f12 f12Var = this.V0;
        byte b2 = this.W0;
        f12Var.b3 = b2 == 1;
        if (b2 != 0) {
            if (b2 == 4) {
                size = this.o1.size();
            }
            f12Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.V0.v0();
            showDialog(this.V0);
        }
        size = arrayList.size();
        i = 20 - size;
        f12Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.V0.v0();
        showDialog(this.V0);
    }

    public final void P1(vtc vtcVar, vtc vtcVar2, ArrayList arrayList, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        int size = arrayList != null ? arrayList.size() : 0;
        kuc kucVar = vtcVar.type;
        kuc kucVar2 = vtcVar2 != null ? vtcVar2.type : null;
        int i = kucVar == kuc.r ? 1 : kucVar == kuc.a ? 2 : kucVar == kuc.s ? 3 : kucVar == kuc.d ? 4 : -1;
        if (i != -1) {
            HashMap hashMap3 = this.y1;
            HashMap hashMap4 = !z ? (HashMap) hashMap3.get(q1(kucVar)) : null;
            HashMap hashMap5 = (HashMap) hashMap3.get(q1(kucVar2));
            ytc t1 = t1(vtcVar, false);
            ytc t12 = t1(vtcVar2, false);
            HashMap hashMap6 = hashMap4;
            wdd wddVar = this.H;
            int i2 = i;
            oed oedVar = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(vtcVar);
            if (vtcVar2 != null) {
                hashMap = hashMap5;
                hashMap2 = (HashMap) hashMap7.get(vtcVar2);
            } else {
                hashMap = hashMap5;
                hashMap2 = null;
            }
            i48 i48Var = new i48(i2, wddVar, oedVar, vtcVar, t1, vtcVar2, t12, hashMap8, hashMap2);
            i48Var.F1 = new vz0(this, kucVar, z, size);
            i48Var.currentAccount = this.currentAccount;
            i48Var.i1 = this.i1;
            i48Var.g1 = this.g1;
            i48Var.c = this.c;
            i48Var.A1 = hashMap6;
            i48Var.z0 = z;
            i48Var.B1 = hashMap;
            i48Var.K = arrayList;
            if (i2 == 4) {
                i48Var.h1 = this.h1;
            }
            presentFragment(i48Var);
        }
    }

    public final void Q0(final cy9 cy9Var, final int i) {
        String M0;
        String str;
        String v;
        byte b = 4;
        if (i == 1) {
            this.n1 = cy9Var;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(cy9Var);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = cy9Var;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = cy9Var;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(cy9Var);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final g48 g48Var = new g48(this, getParentActivity());
        g48Var.setTag(cy9Var);
        km9 L0 = eve.L0(true);
        bwe M = fwe.M(eve.X5);
        bwe M2 = fwe.M(eve.c6);
        g48Var.setBackground(L0);
        fwe.j(g48Var, L0, M, M2, null);
        this.r1.put(cy9Var, g48Var);
        String o1 = o1(cy9Var);
        if (i == 1) {
            M0 = md6.M0(2131746995, null);
            this.k0.addView(g48Var, f2i.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = md6.M0(2131753901, null);
            this.l0.addView(g48Var, f2i.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            kuc kucVar = this.J.type;
            M0 = (kucVar == kuc.h || kucVar == kuc.f) ? md6.M0(2131747042, null) : md6.M0(2131747100, null);
            this.i0.addView(g48Var, f2i.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = md6.M0(2131747004, null);
            this.j0.addView(g48Var, f2i.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = md6.M0(2131753901, null);
            this.h0.addView(g48Var, f2i.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = g48Var.b;
        if (hashMap == null || (v = (String) hashMap.get(str)) == null) {
            v = md6.v(cy9Var.b.date);
        } else {
            fwe.X(textView, eve.j7, null);
            this.C1.put(str, "");
        }
        g48Var.a.setText(M0);
        textView.setText(v);
        vf0 vf0Var = g48Var.c;
        vf0Var.getClass();
        vo5 vo5Var = new vo5();
        vo5Var.h = cy9Var;
        vf0Var.l(vo5Var, "48_48", null, null, null, null, 0, null);
        g48Var.f = cy9Var;
        g48Var.a(false);
        g48Var.setOnClickListener(new lb(this, i, b));
        final String str2 = str;
        g48Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: g38
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                final i48 i48Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i48Var.getParentActivity());
                final byte b2 = i;
                bf bfVar = alertDialog$Builder.a;
                if (b2 == 1) {
                    bfVar.X = md6.M0(2131747114, null);
                } else {
                    bfVar.X = md6.M0(2131747116, null);
                }
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                bfVar.V = md6.M0(R.string.AppName, null);
                String M02 = md6.M0(2131747363, null);
                final g48 g48Var2 = g48Var;
                final cy9 cy9Var2 = cy9Var;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new te() { // from class: i38
                    @Override // te
                    public final void r(bf bfVar2, int i2) {
                        i48Var.x1(cy9Var2, b2, g48Var2, str3);
                    }
                });
                i48Var.showDialog(bfVar);
                return true;
            }
        });
    }

    public final void Q1(int i) {
        if (i == 0) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                return;
            }
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = pm.r0(null, false);
                if (r0 != null) {
                    if (Build.VERSION.SDK_INT >= 24) {
                        Activity parentActivity = getParentActivity();
                        a.d();
                        intent.putExtra("output", FileProvider.c(parentActivity, "org.telegram.messenger.beta.provider", r0));
                        intent.addFlags(2);
                        intent.addFlags(1);
                    } else {
                        intent.putExtra("output", Uri.fromFile(r0));
                    }
                    this.U0 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public final void R0(ktc ktcVar, int i) {
        byte[] bArr = ktcVar.secret;
        byte[] bArr2 = ktcVar.file_hash;
        byte[] s = Utilities.s(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(s, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(s, 32, bArr4, 0, 16);
        Q0(new cy9(new dy9(bArr3, bArr4), ktcVar, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && this.I.type == kuc.r) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i < editTextBoldCursorArr.length) {
                    if (i != 5 && i != 8 && i != 4 && i != 6 && editTextBoldCursorArr[i].length() > 0) {
                        z = false;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            z2 = z;
        }
        Utilities.e.b(new oq6(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jtc jtcVar = (jtc) arrayList.get(i);
            if (jtcVar instanceof ktc) {
                R0((ktc) jtcVar, 0);
            }
        }
    }

    public final void S1(vtc vtcVar) {
        if (vtcVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (vtcVar.type == this.H.values.get(i).type) {
                    this.H.values.remove(i);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final h48 T0(Context context, vtc vtcVar, ArrayList arrayList, boolean z, boolean z2) {
        String M0;
        String str;
        String str2;
        String str3;
        vtc vtcVar2;
        String str4;
        vtc vtcVar3;
        String str5;
        ytc t1;
        String M02;
        int size = arrayList != null ? arrayList.size() : 0;
        h48 h48Var = new h48(context);
        int i = this.b;
        int i2 = i == 8 ? 21 : 51;
        TextView textView = new TextView(context);
        h48Var.a = textView;
        vtc vtcVar4 = null;
        fwe.X(textView, eve.A6, null);
        qm8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((md6.a0 ? 5 : 3) | 16);
        boolean z3 = md6.a0;
        h48Var.addView(textView, f2i.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? i2 : 21, 10.0f, z3 ? 21 : i2, 0.0f));
        TextView textView2 = new TextView(context);
        h48Var.b = textView2;
        fwe.X(textView2, eve.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(md6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z4 = md6.a0;
        h48Var.addView(textView2, f2i.d(-2, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i2 : 21, 35.0f, z4 ? 21 : i2, 0.0f));
        ImageView imageView = new ImageView(context);
        h48Var.c = imageView;
        fwe.s(imageView, eve.vi, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageResource(R.drawable.sticker_added);
        h48Var.addView(imageView, f2i.d(-2, -2.0f, (md6.a0 ? 3 : 5) | 48, 21.0f, 25.0f, 21.0f, 0.0f));
        km9 L0 = eve.L0(true);
        bwe M = fwe.M(eve.X5);
        bwe M2 = fwe.M(eve.c6);
        h48Var.setBackground(L0);
        fwe.j(h48Var, L0, M, M2, null);
        kuc kucVar = vtcVar.type;
        if (kucVar == kuc.r) {
            if (arrayList == null || arrayList.isEmpty()) {
                M02 = md6.M0(2131747023, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M02 = s1(((vtc) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M02 = md6.a0("PassportTwoDocuments", null, 2131746986, s1(((vtc) arrayList.get(0)).type), s1(((vtc) arrayList.get(1)).type));
                    }
                }
                M02 = md6.M0(2131747097, null);
            }
            h48Var.a(M02, !z2);
        } else if (kucVar == kuc.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                M0 = md6.M0(2131747134, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M0 = s1(((vtc) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M0 = md6.a0("PassportTwoDocuments", null, 2131746986, s1(((vtc) arrayList.get(0)).type), s1(((vtc) arrayList.get(1)).type));
                    }
                }
                M0 = md6.M0(2131747005, null);
            }
            h48Var.a(M0, !z2);
        } else if (kucVar == kuc.s) {
            h48Var.a(md6.M0(2131747020, null), !z2);
        } else if (kucVar == kuc.d) {
            h48Var.a(md6.M0(2131747107, null), !z2);
        }
        LinearLayout linearLayout = this.g0;
        if (i == 8) {
            linearLayout.addView(h48Var, linearLayout.getChildCount() - 5, f2i.o(-1, -2));
        } else {
            linearLayout.addView(h48Var, f2i.o(-1, -2));
        }
        h48Var.setOnClickListener(new m63(this, vtcVar, arrayList, z));
        this.u1.put(vtcVar, h48Var);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.t1;
        hashMap2.put(vtcVar, hashMap);
        ytc t12 = t1(vtcVar, false);
        if (t12 != null) {
            rtc rtcVar = t12.plain_data;
            if (rtcVar instanceof stc) {
                str = ((stc) rtcVar).email;
            } else if (rtcVar instanceof ttc) {
                str = ((ttc) rtcVar).phone;
            } else {
                itc itcVar = t12.data;
                if (itcVar != null) {
                    str2 = i1(itcVar.data, j1(itcVar.secret, itcVar.data_hash), t12.data.data_hash);
                    str = null;
                    if (arrayList != null || arrayList.isEmpty()) {
                        str3 = str;
                        vtcVar2 = vtcVar;
                        str4 = str2;
                        vtcVar3 = null;
                        str5 = null;
                    } else {
                        int size2 = arrayList.size();
                        int i3 = 0;
                        boolean z5 = false;
                        String str6 = null;
                        while (i3 < size2) {
                            vtc vtcVar5 = (vtc) arrayList.get(i3);
                            hashMap2.put(vtcVar5, new HashMap());
                            this.v1.put(vtcVar5, vtcVar);
                            String str7 = str;
                            if (!z5 && (t1 = t1(vtcVar5, false)) != null) {
                                itc itcVar2 = t1.data;
                                if (itcVar2 != null) {
                                    str6 = i1(itcVar2.data, j1(itcVar2.secret, itcVar2.data_hash), t1.data.data_hash);
                                }
                                vtcVar4 = vtcVar5;
                                z5 = true;
                            }
                            i3++;
                            str = str7;
                        }
                        str3 = str;
                        if (vtcVar4 == null) {
                            vtcVar4 = (vtc) arrayList.get(0);
                        }
                        vtcVar2 = vtcVar;
                        str4 = str2;
                        str5 = str6;
                        vtcVar3 = vtcVar4;
                    }
                    W1(vtcVar2, str3, str4, vtcVar3, str5, z, size);
                    return h48Var;
                }
            }
            str2 = null;
            if (arrayList != null) {
            }
            str3 = str;
            vtcVar2 = vtcVar;
            str4 = str2;
            vtcVar3 = null;
            str5 = null;
            W1(vtcVar2, str3, str4, vtcVar3, str5, z, size);
            return h48Var;
        }
        str = null;
        str2 = null;
        if (arrayList != null) {
        }
        str3 = str;
        vtcVar2 = vtcVar;
        str4 = str2;
        vtcVar3 = null;
        str5 = null;
        W1(vtcVar2, str3, str4, vtcVar3, str5, z, size);
        return h48Var;
    }

    public final void T1(View view) {
        while (view != null) {
            if (this.g0.indexOfChild(view) >= 0) {
                this.f0.smoothScrollTo(0, view.getTop() - ((this.f0.getMeasuredHeight() - view.getMeasuredHeight()) / 2));
                return;
            }
            view = (View) view.getParent();
        }
    }

    public final void U0(ArrayList arrayList) {
        this.o1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            jtc jtcVar = (jtc) arrayList.get(i);
            if (jtcVar instanceof ktc) {
                R0((ktc) jtcVar, 4);
            }
        }
    }

    public final void U1(HashMap hashMap, EditTextBoldCursor editTextBoldCursor, String str) {
        CharSequence charSequence;
        CharSequence charSequence2;
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            switch (str) {
                case "residence_country_code":
                    this.w = str2;
                    CharSequence charSequence3 = (String) this.c1.get(str2);
                    if (charSequence3 != null) {
                        editTextBoldCursor.setText(charSequence3);
                        break;
                    }
                    break;
                case "gender":
                    if (!"male".equals(str2)) {
                        if ("female".equals(str2)) {
                            this.x = str2;
                            editTextBoldCursor.setText(md6.M0(2131747101, null));
                            break;
                        }
                    } else {
                        this.x = str2;
                        editTextBoldCursor.setText(md6.M0(2131747040, null));
                        break;
                    }
                    break;
                case "expiry_date":
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    int[] iArr = this.y;
                    if (!isEmpty) {
                        String[] split = str2.split("\\.");
                        if (split.length == 3) {
                            iArr[0] = Utilities.A(split[2]).intValue();
                            iArr[1] = Utilities.A(split[1]).intValue();
                            iArr[2] = Utilities.A(split[0]).intValue();
                            editTextBoldCursor.setText(str2);
                            break;
                        }
                    }
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    editTextBoldCursor.setText(md6.M0(2131747026, null));
                    break;
                case "country_code":
                    this.s = str2;
                    CharSequence charSequence4 = (String) this.c1.get(str2);
                    if (charSequence4 != null) {
                        editTextBoldCursor.setText(charSequence4);
                        break;
                    }
                    break;
                default:
                    editTextBoldCursor.setText(str2);
                    break;
            }
        }
        HashMap hashMap2 = this.A1;
        HashMap hashMap3 = this.C1;
        if (hashMap2 != null && (charSequence2 = (String) hashMap2.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence2);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
            return;
        }
        HashMap hashMap4 = this.B1;
        if (hashMap4 == null || (charSequence = (String) hashMap4.get(str)) == null) {
            return;
        }
        editTextBoldCursor.setErrorText(charSequence);
        hashMap3.put(str, editTextBoldCursor.getText().toString());
    }

    public final void V0(boolean z) {
        if (this.k1) {
            return;
        }
        String str = this.n;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = this.b;
        if (isEmpty) {
            if (this.G1) {
                if (z || (!this.j1 && (i == 5 || i == 0))) {
                    getParentActivity().setResult(z ? -1 : 0);
                }
                this.k1 = true;
                return;
            }
            return;
        }
        if (z) {
            i4h.r(getParentActivity(), Uri.parse(str + "&tg_passport=success"), true, true);
        } else if (!this.j1 && (i == 5 || i == 0)) {
            i4h.r(getParentActivity(), Uri.parse(str + "&tg_passport=cancel"), true, true);
        }
        this.k1 = true;
    }

    public final void V1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.P.setVisibility(8);
        }
        byte b = this.M1;
        mla[] mlaVarArr = this.N1;
        mla mlaVar = mlaVarArr[b];
        mla mlaVar2 = mlaVarArr[i];
        this.M1 = i;
        byte b2 = 0;
        mlaVar2.m(bundle, false);
        mlaVar2.j();
        if (!z) {
            mlaVar2.setTranslationX(0.0f);
            mlaVar2.setVisibility(0);
            if (mlaVar != mlaVar2) {
                mlaVar.setVisibility(8);
                return;
            }
            return;
        }
        Point point = pm.q;
        mlaVar2.setTranslationX(point.x);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(mlaVar, "translationX", -point.x), ObjectAnimator.ofFloat(mlaVar2, "translationX", 0.0f));
        animatorSet.addListener(new t38((Object) mlaVar2, (View) mlaVar, b2));
        animatorSet.start();
    }

    public final boolean W0(boolean z) {
        String str = this.a;
        if (str == null || str.equals(n1())) {
            return false;
        }
        byte b = 1;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(md6.M0(2131747112, null), new e38(this, b));
            alertDialog$Builder.g(md6.M0(2131752532, null), null);
            String M0 = md6.M0(2131751328, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131747111, null);
            showDialog(bfVar);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:255:0x032c, code lost:
    
        if (r4.equals("residence_country_code") != false) goto L180;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0244 A[Catch: all -> 0x0262, TryCatch #1 {all -> 0x0262, blocks: (B:188:0x023a, B:189:0x023e, B:191:0x0244, B:193:0x0250, B:196:0x0258), top: B:187:0x023a, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x026c A[Catch: Exception -> 0x0375, TryCatch #5 {Exception -> 0x0375, blocks: (B:275:0x020e, B:200:0x0269, B:202:0x026c, B:205:0x0276, B:268:0x0264, B:281:0x0225, B:188:0x023a, B:189:0x023e, B:191:0x0244, B:193:0x0250, B:196:0x0258), top: B:274:0x020e, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x04ee  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(vtc vtcVar, String str, String str2, vtc vtcVar2, String str3, boolean z, int i) {
        boolean z2;
        h48 h48Var;
        int i2;
        boolean z3;
        StringBuilder sb;
        kuc kucVar;
        kuc kucVar2;
        kuc kucVar3;
        String[] strArr;
        String[] strArr2;
        int i3;
        int i4;
        int i5;
        String[] strArr3;
        String str4;
        HashMap hashMap;
        JSONObject jSONObject;
        int i6;
        int i7;
        String str5;
        HashMap hashMap2;
        JSONObject jSONObject2;
        Iterator<String> keys;
        String sb2;
        vtc vtcVar3;
        HashMap hashMap3;
        vtc vtcVar4;
        HashMap hashMap4;
        kuc kucVar4;
        boolean z4;
        boolean z5;
        h48 h48Var2;
        String str6 = str2;
        kuc kucVar5 = kuc.a;
        kuc kucVar6 = kuc.r;
        kuc kucVar7 = kuc.d;
        kuc kucVar8 = kuc.s;
        h48 h48Var3 = (h48) this.u1.get(vtcVar);
        if (h48Var3 != null) {
            z2 = true;
        } else {
            if (this.b != 8) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (vtcVar2 != null) {
                arrayList.add(vtcVar2);
            }
            View childAt = this.g0.getChildAt(r0.getChildCount() - 6);
            if (childAt instanceof h48) {
                ((h48) childAt).setNeedDivider(true);
            }
            z2 = true;
            h48Var3 = T0(getParentActivity(), vtcVar, arrayList, true, true);
            c2();
        }
        h48 h48Var4 = h48Var3;
        HashMap hashMap5 = (HashMap) this.t1.get(vtcVar);
        HashMap hashMap6 = vtcVar2 != null ? (HashMap) this.t1.get(vtcVar2) : null;
        ytc t1 = t1(vtcVar, z2);
        ytc t12 = t1(vtcVar2, z2);
        if (str6 == null || this.c1 != null) {
            h48Var = h48Var4;
            i2 = 2;
            this.c1 = null;
        } else {
            this.c1 = new HashMap();
            try {
                i2 = 2;
                try {
                    boolean z6 = z2;
                    try {
                        h48Var = h48Var4;
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                String[] split = readLine.split(";");
                                this.c1.put(split[z6 ? 1 : 0], split[2]);
                            }
                            bufferedReader.close();
                        } catch (Exception e) {
                            e = e;
                            z2 = z6 ? 1 : 0;
                            xc4.g(e, z2);
                            if (str == null) {
                            }
                            if (z) {
                            }
                            if (vtcVar2 == null) {
                            }
                            if (hashMap3 != null) {
                            }
                            kucVar4 = vtcVar3.type;
                            if (kucVar4 != kucVar3) {
                            }
                            h48Var2.setValue(sb2);
                            fwe.X(h48Var2.b, z5 ? eve.j7 : eve.t6, null);
                            h48Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : vtcVar4 != null) || (vtcVar4 != null && t12 == null)) ? z3 : z4);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        h48Var = h48Var4;
                    }
                } catch (Exception e3) {
                    e = e3;
                    h48Var = h48Var4;
                }
            } catch (Exception e4) {
                e = e4;
                h48Var = h48Var4;
                i2 = 2;
            }
        }
        if (str == null) {
            kuc kucVar9 = vtcVar.type;
            if (kucVar9 == kucVar8) {
                sb2 = x98.g().f("+".concat(str));
            } else if (kucVar9 == kucVar7) {
                sb2 = str;
            } else {
                kucVar3 = kucVar6;
                kucVar = kucVar7;
                kucVar2 = kucVar8;
                z3 = false;
                sb2 = null;
            }
            kucVar3 = kucVar6;
            kucVar = kucVar7;
            kucVar2 = kucVar8;
            z3 = false;
        } else {
            if (this.b == 8 || vtcVar2 == null || (TextUtils.isEmpty(str3) && t12 == null)) {
                z3 = false;
                sb = null;
            } else {
                sb = new StringBuilder();
                if (i > 1) {
                    sb.append(s1(vtcVar2.type));
                } else if (TextUtils.isEmpty(str3)) {
                    z3 = false;
                    sb.append(md6.M0(2131747108, null));
                }
                z3 = false;
            }
            if (str6 == null && str3 == null) {
                kucVar3 = kucVar6;
                kucVar = kucVar7;
                kucVar2 = kucVar8;
            } else {
                if (hashMap5 == null) {
                    return;
                }
                hashMap5.clear();
                kuc kucVar10 = vtcVar.type;
                kucVar = kucVar7;
                kucVar2 = kucVar8;
                String str7 = "middle_name_native";
                if (kucVar10 == kucVar6) {
                    int i8 = this.b;
                    if (i8 != 0 || z) {
                        kucVar3 = kucVar6;
                        int i9 = i8 == 8 ? vtcVar2 != null ? 8 : 8 : 8;
                        strArr2 = null;
                        if (i8 != 0 || (i8 == i9 && vtcVar2 != null)) {
                            strArr = new String[i2];
                            strArr[z3 ? 1 : 0] = "document_no";
                            strArr[1] = "expiry_date";
                            if (strArr2 == null || strArr != null) {
                                StringBuilder sb3 = sb;
                                String[] strArr4 = strArr;
                                i4 = z3 ? 1 : 0;
                                JSONObject jSONObject3 = null;
                                String[] strArr5 = null;
                                while (i4 < 2) {
                                    if (i4 == 0) {
                                        if (str6 != null) {
                                            try {
                                                jSONObject3 = new JSONObject(str6);
                                                i5 = i4;
                                                strArr3 = strArr2;
                                                jSONObject = jSONObject3;
                                                if (strArr3 != null && jSONObject != null) {
                                                    try {
                                                        keys = jSONObject.keys();
                                                        while (keys.hasNext()) {
                                                            Iterator<String> it = keys;
                                                            String next = keys.next();
                                                            if (i5 == 0) {
                                                                hashMap5.put(next, jSONObject.getString(next));
                                                            } else {
                                                                hashMap6.put(next, jSONObject.getString(next));
                                                            }
                                                            keys = it;
                                                        }
                                                    } catch (Throwable th) {
                                                        xc4.g(th, true);
                                                    }
                                                    i6 = z3 ? 1 : 0;
                                                    while (i6 < strArr3.length) {
                                                        if (jSONObject.has(strArr3[i6])) {
                                                            StringBuilder sb4 = sb3 == null ? new StringBuilder() : sb3;
                                                            i7 = i6;
                                                            try {
                                                                String string = jSONObject.getString(strArr3[i7]);
                                                                if (string == null || TextUtils.isEmpty(string)) {
                                                                    str5 = str7;
                                                                    hashMap2 = hashMap5;
                                                                } else {
                                                                    hashMap2 = hashMap5;
                                                                    if ("first_name_native".equals(strArr3[i7]) || str7.equals(strArr3[i7]) || "last_name_native".equals(strArr3[i7])) {
                                                                        str5 = str7;
                                                                    } else {
                                                                        if (sb4.length() > 0) {
                                                                            if ("last_name".equals(strArr3[i7]) || "last_name_native".equals(strArr3[i7]) || "middle_name".equals(strArr3[i7]) || str7.equals(strArr3[i7])) {
                                                                                sb4.append(" ");
                                                                            } else {
                                                                                sb4.append(", ");
                                                                            }
                                                                        }
                                                                        String str8 = strArr3[i7];
                                                                        str5 = str7;
                                                                        int hashCode = str8.hashCode();
                                                                        jSONObject2 = jSONObject;
                                                                        if (hashCode != -2006252145) {
                                                                            if (hashCode != -1249512767) {
                                                                                if (hashCode == 1481071862 && str8.equals("country_code")) {
                                                                                    String str9 = (String) this.c1.get(string);
                                                                                    if (str9 != null) {
                                                                                        sb4.append(str9);
                                                                                    }
                                                                                }
                                                                            } else if (str8.equals("gender")) {
                                                                                if ("male".equals(string)) {
                                                                                    sb4.append(md6.M0(2131747040, null));
                                                                                } else if ("female".equals(string)) {
                                                                                    sb4.append(md6.M0(2131747101, null));
                                                                                }
                                                                            }
                                                                            sb4.append(string);
                                                                        }
                                                                        sb3 = sb4;
                                                                    }
                                                                }
                                                                jSONObject2 = jSONObject;
                                                                sb3 = sb4;
                                                            } catch (Exception unused) {
                                                                sb = sb4;
                                                            }
                                                        } else {
                                                            i7 = i6;
                                                            str5 = str7;
                                                            hashMap2 = hashMap5;
                                                            jSONObject2 = jSONObject;
                                                        }
                                                        i6 = i7 + 1;
                                                        hashMap5 = hashMap2;
                                                        str7 = str5;
                                                        jSONObject = jSONObject2;
                                                    }
                                                }
                                                str4 = str7;
                                                hashMap = hashMap5;
                                                strArr5 = strArr3;
                                                jSONObject3 = jSONObject;
                                                i4 = i5 + 1;
                                                str6 = str2;
                                                hashMap5 = hashMap;
                                                str7 = str4;
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        i5 = i4;
                                        strArr3 = strArr5;
                                        jSONObject = jSONObject3;
                                        if (strArr3 != null) {
                                            keys = jSONObject.keys();
                                            while (keys.hasNext()) {
                                            }
                                            i6 = z3 ? 1 : 0;
                                            while (i6 < strArr3.length) {
                                            }
                                        }
                                        str4 = str7;
                                        hashMap = hashMap5;
                                        strArr5 = strArr3;
                                        jSONObject3 = jSONObject;
                                        i4 = i5 + 1;
                                        str6 = str2;
                                        hashMap5 = hashMap;
                                        str7 = str4;
                                    } else if (hashMap6 == null) {
                                        str4 = str7;
                                        hashMap = hashMap5;
                                        i5 = i4;
                                        i4 = i5 + 1;
                                        str6 = str2;
                                        hashMap5 = hashMap;
                                        str7 = str4;
                                    } else {
                                        if (str3 != null) {
                                            jSONObject3 = new JSONObject(str3);
                                            i5 = i4;
                                            strArr3 = strArr4;
                                            jSONObject = jSONObject3;
                                            if (strArr3 != null) {
                                            }
                                            str4 = str7;
                                            hashMap = hashMap5;
                                            strArr5 = strArr3;
                                            jSONObject3 = jSONObject;
                                            i4 = i5 + 1;
                                            str6 = str2;
                                            hashMap5 = hashMap;
                                            str7 = str4;
                                        }
                                        i5 = i4;
                                        strArr3 = strArr5;
                                        jSONObject = jSONObject3;
                                        if (strArr3 != null) {
                                        }
                                        str4 = str7;
                                        hashMap = hashMap5;
                                        strArr5 = strArr3;
                                        jSONObject3 = jSONObject;
                                        i4 = i5 + 1;
                                        str6 = str2;
                                        hashMap5 = hashMap;
                                        str7 = str4;
                                    }
                                }
                                sb = sb3;
                            }
                        }
                        strArr = null;
                        if (strArr2 == null) {
                        }
                        StringBuilder sb32 = sb;
                        String[] strArr42 = strArr;
                        i4 = z3 ? 1 : 0;
                        JSONObject jSONObject32 = null;
                        String[] strArr52 = null;
                        while (i4 < 2) {
                        }
                        sb = sb32;
                    } else {
                        kucVar3 = kucVar6;
                    }
                    String[] strArr6 = new String[10];
                    strArr6[z3 ? 1 : 0] = "first_name";
                    strArr6[1] = "middle_name";
                    strArr6[i2] = "last_name";
                    strArr6[3] = "first_name_native";
                    strArr6[4] = "middle_name_native";
                    strArr6[5] = "last_name_native";
                    strArr2 = strArr6;
                    strArr2[6] = "birth_date";
                    strArr2[7] = "gender";
                    strArr2[8] = "country_code";
                    strArr2[9] = "residence_country_code";
                    if (i8 != 0) {
                    }
                    strArr = new String[i2];
                    strArr[z3 ? 1 : 0] = "document_no";
                    strArr[1] = "expiry_date";
                    if (strArr2 == null) {
                    }
                    StringBuilder sb322 = sb;
                    String[] strArr422 = strArr;
                    i4 = z3 ? 1 : 0;
                    JSONObject jSONObject322 = null;
                    String[] strArr522 = null;
                    while (i4 < 2) {
                    }
                    sb = sb322;
                } else {
                    kucVar3 = kucVar6;
                    if (kucVar10 == kucVar5) {
                        int i10 = this.b;
                        if (i10 != 0 || z) {
                            i3 = (i10 == 8 && vtcVar2 == null) ? 6 : 6;
                        }
                        String[] strArr7 = new String[i3];
                        strArr7[z3 ? 1 : 0] = "street_line1";
                        strArr7[1] = "street_line2";
                        strArr7[2] = "post_code";
                        strArr7[3] = "city";
                        strArr7[4] = "state";
                        strArr7[5] = "country_code";
                        strArr2 = strArr7;
                        strArr = null;
                        if (strArr2 == null) {
                        }
                        StringBuilder sb3222 = sb;
                        String[] strArr4222 = strArr;
                        i4 = z3 ? 1 : 0;
                        JSONObject jSONObject3222 = null;
                        String[] strArr5222 = null;
                        while (i4 < 2) {
                        }
                        sb = sb3222;
                    }
                    strArr = null;
                    strArr2 = null;
                    if (strArr2 == null) {
                    }
                    StringBuilder sb32222 = sb;
                    String[] strArr42222 = strArr;
                    i4 = z3 ? 1 : 0;
                    JSONObject jSONObject32222 = null;
                    String[] strArr52222 = null;
                    while (i4 < 2) {
                    }
                    sb = sb32222;
                }
            }
            if (sb != null) {
                sb2 = sb.toString();
            }
            sb2 = null;
        }
        if (z) {
            vtcVar3 = vtcVar;
            hashMap3 = (HashMap) this.y1.get(q1(vtcVar3.type));
        } else {
            vtcVar3 = vtcVar;
            hashMap3 = null;
        }
        if (vtcVar2 == null) {
            vtcVar4 = vtcVar2;
            hashMap4 = (HashMap) this.y1.get(q1(vtcVar4.type));
        } else {
            vtcVar4 = vtcVar2;
            hashMap4 = null;
        }
        if ((hashMap3 != null || hashMap3.size() <= 0) && (hashMap4 == null || hashMap4.size() <= 0)) {
            kucVar4 = vtcVar3.type;
            if (kucVar4 != kucVar3) {
                if (TextUtils.isEmpty(sb2)) {
                    if (vtcVar4 == null) {
                        sb2 = md6.M0(2131747022, null);
                    } else if (this.b == 8) {
                        sb2 = md6.M0(2131747108, null);
                    } else if (i == 1) {
                        kuc kucVar11 = vtcVar4.type;
                        if (kucVar11 == kuc.h) {
                            sb2 = md6.M0(2131747092, null);
                        } else if (kucVar11 == kuc.f) {
                            sb2 = md6.M0(2131747093, null);
                        } else if (kucVar11 == kuc.c) {
                            sb2 = md6.M0(2131747095, null);
                        } else if (kucVar11 == kuc.e) {
                            sb2 = md6.M0(2131747094, null);
                        }
                    } else {
                        sb2 = md6.M0(2131747096, null);
                    }
                    z5 = z3;
                    h48Var2 = h48Var;
                }
                z4 = true;
                z5 = z3;
                h48Var2 = h48Var;
            } else {
                if (kucVar4 == kucVar5) {
                    if (TextUtils.isEmpty(sb2)) {
                        if (vtcVar4 == null) {
                            sb2 = md6.M0(2131747131, null);
                        } else if (this.b == 8) {
                            sb2 = md6.M0(2131747108, null);
                        } else {
                            z4 = true;
                            if (i == 1) {
                                kuc kucVar12 = vtcVar4.type;
                                if (kucVar12 == kuc.w) {
                                    sb2 = md6.M0(2131747157, null);
                                } else if (kucVar12 == kuc.y) {
                                    sb2 = md6.M0(2131747153, null);
                                } else if (kucVar12 == kuc.n) {
                                    sb2 = md6.M0(2131747143, null);
                                } else if (kucVar12 == kuc.x) {
                                    sb2 = md6.M0(2131747141, null);
                                } else if (kucVar12 == kuc.b) {
                                    sb2 = md6.M0(2131747155, null);
                                }
                            } else {
                                sb2 = md6.M0(2131747132, null);
                            }
                        }
                        z5 = z3;
                        h48Var2 = h48Var;
                    }
                    z4 = true;
                } else {
                    z4 = true;
                    if (kucVar4 == kucVar2) {
                        if (TextUtils.isEmpty(sb2)) {
                            sb2 = md6.M0(2131747019, null);
                        }
                    } else if (kucVar4 == kucVar && TextUtils.isEmpty(sb2)) {
                        sb2 = md6.M0(2131747105, null);
                    }
                }
                z5 = z3;
                h48Var2 = h48Var;
            }
            h48Var2.setValue(sb2);
            fwe.X(h48Var2.b, z5 ? eve.j7 : eve.t6, null);
            h48Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : vtcVar4 != null) || (vtcVar4 != null && t12 == null)) ? z3 : z4);
        }
        sb2 = !z ? (String) this.z1.get(q1(vtcVar3.type)) : null;
        if (sb2 == null) {
            sb2 = (String) this.z1.get(q1(vtcVar4.type));
        }
        h48Var2 = h48Var;
        z5 = true;
        z4 = true;
        h48Var2.setValue(sb2);
        fwe.X(h48Var2.b, z5 ? eve.j7 : eve.t6, null);
        h48Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : vtcVar4 != null) || (vtcVar4 != null && t12 == null)) ? z3 : z4);
    }

    public final void X0(EditTextBoldCursor editTextBoldCursor, String str, Editable editable, boolean z) {
        String str2;
        String str3;
        String str4;
        HashMap hashMap = this.C1;
        if (hashMap == null || (str2 = (String) hashMap.get(str)) == null) {
            editTextBoldCursor.setErrorText(null);
        } else if (TextUtils.equals(str2, editable)) {
            HashMap hashMap2 = this.A1;
            if (hashMap2 == null || (str4 = (String) hashMap2.get(str)) == null) {
                HashMap hashMap3 = this.B1;
                if (hashMap3 != null && (str3 = (String) hashMap3.get(str)) != null) {
                    editTextBoldCursor.setErrorText(str3);
                }
            } else {
                editTextBoldCursor.setErrorText(str4);
            }
        } else {
            editTextBoldCursor.setErrorText(null);
        }
        String str5 = z ? "error_document_all" : "error_all";
        if (hashMap == null || !hashMap.containsKey(str5)) {
            return;
        }
        hashMap.remove(str5);
        b1(false);
    }

    public final void X1(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x01e3, code lost:
    
        if (r7 != 5) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0253, code lost:
    
        if (r9 > 24) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x025c, code lost:
    
        if (r9 < 2) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x026b, code lost:
    
        if (r9 < 2) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0274, code lost:
    
        if (r9 > 10) goto L183;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Y0() {
        EditTextBoldCursor[] editTextBoldCursorArr;
        boolean z;
        View view;
        vtc vtcVar = this.J;
        HashMap hashMap = this.C1;
        if (vtcVar != null) {
            if (hashMap.containsKey("error_all") || hashMap.containsKey("error_document_all")) {
                K1(this.t0);
                return true;
            }
            tte tteVar = this.V;
            HashMap hashMap2 = this.r1;
            if (tteVar != null) {
                ArrayList arrayList = this.m1;
                if (arrayList.isEmpty()) {
                    K1(this.V);
                    return true;
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    cy9 cy9Var = (cy9) arrayList.get(i);
                    if (hashMap.containsKey("files" + o1(cy9Var))) {
                        K1((View) hashMap2.get(cy9Var));
                        return true;
                    }
                }
            }
            if (hashMap.containsKey("files_all") || hashMap.containsKey("translation_all")) {
                K1(this.r0);
                return true;
            }
            View view2 = this.Y;
            if (view2 != null) {
                if (this.p1 == null) {
                    K1(view2);
                    return true;
                }
                if (hashMap.containsKey("front" + o1(this.p1))) {
                    K1((View) hashMap2.get(this.p1));
                    return true;
                }
            }
            kuc kucVar = this.J.type;
            if ((kucVar == kuc.e || kucVar == kuc.c) && (view = this.Z) != null) {
                if (this.q1 == null) {
                    K1(view);
                    return true;
                }
                if (hashMap.containsKey("reverse" + o1(this.q1))) {
                    K1((View) hashMap2.get(this.q1));
                    return true;
                }
            }
            View view3 = this.a0;
            if (view3 != null && this.c != 0) {
                if (this.n1 == null) {
                    K1(view3);
                    return true;
                }
                if (hashMap.containsKey("selfie" + o1(this.n1))) {
                    K1((View) hashMap2.get(this.n1));
                    return true;
                }
            }
            if (this.b0 != null && this.c != 0) {
                ArrayList arrayList2 = this.o1;
                if (arrayList2.isEmpty()) {
                    K1(this.b0);
                    return true;
                }
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    cy9 cy9Var2 = (cy9) arrayList2.get(i2);
                    if (hashMap.containsKey("translation" + o1(cy9Var2))) {
                        K1((View) hashMap2.get(cy9Var2));
                        return true;
                    }
                }
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                editTextBoldCursorArr = this.c0;
            } else {
                mse mseVar = this.u0;
                editTextBoldCursorArr = (mseVar == null || mseVar.getVisibility() != 0) ? null : this.e0;
            }
            if (editTextBoldCursorArr != null) {
                int i4 = 0;
                while (i4 < editTextBoldCursorArr.length) {
                    boolean z2 = !TextUtils.isEmpty(editTextBoldCursorArr[i4].A0);
                    if (!hashMap.isEmpty()) {
                        kuc kucVar2 = this.I.type;
                        String str = "country_code";
                        if (kucVar2 != kuc.r) {
                            if (kucVar2 == kuc.a) {
                                if (i4 == 0) {
                                    str = "street_line1";
                                } else if (i4 == 1) {
                                    str = "street_line2";
                                } else if (i4 == 2) {
                                    str = "post_code";
                                } else if (i4 == 3) {
                                    str = "city";
                                } else if (i4 == 4) {
                                    str = "state";
                                }
                                if (str != null) {
                                }
                            }
                            str = null;
                            if (str != null) {
                            }
                        } else if (i3 == 0) {
                            switch (i4) {
                                case 0:
                                    str = "first_name";
                                    break;
                                case 1:
                                    str = "middle_name";
                                    break;
                                case 2:
                                    str = "last_name";
                                    break;
                                case 3:
                                    str = "birth_date";
                                    break;
                                case 4:
                                    str = "gender";
                                    break;
                                case 5:
                                    break;
                                case 6:
                                    str = "residence_country_code";
                                    break;
                                case 7:
                                    str = "document_no";
                                    break;
                                case 8:
                                    str = "expiry_date";
                                    break;
                                default:
                                    str = null;
                                    break;
                            }
                            if (str != null) {
                                String str2 = (String) hashMap.get(str);
                                if (!TextUtils.isEmpty(str2) && str2.equals(editTextBoldCursorArr[i4].getText().toString())) {
                                    z2 = true;
                                }
                            }
                        } else {
                            if (i4 == 0) {
                                str = "first_name_native";
                            } else if (i4 != 1) {
                                if (i4 == 2) {
                                    str = "last_name_native";
                                }
                                str = null;
                            } else {
                                str = "middle_name_native";
                            }
                            if (str != null) {
                            }
                        }
                    }
                    if (!this.z0 || this.J == null || i4 >= 7) {
                        if (!z2) {
                            int length = editTextBoldCursorArr[i4].length();
                            int i5 = this.b;
                            if (i5 != 1) {
                                if (i5 == 2) {
                                    if (i4 == 1) {
                                        continue;
                                    } else if (i4 != 3) {
                                        if (i4 == 4) {
                                            if (!"US".equals(this.s)) {
                                                continue;
                                            }
                                        } else if (i4 == 2) {
                                            if (length >= 2) {
                                            }
                                            z = false;
                                            z2 = true;
                                        }
                                    }
                                }
                                z = false;
                            } else if (i4 == 8) {
                                continue;
                            } else {
                                if ((i3 == 0 && (i4 == 0 || i4 == 2 || i4 == 1)) || (i3 == 1 && (i4 == 0 || i4 == 1 || i4 == 2))) {
                                    if (length > 255) {
                                        z2 = true;
                                    }
                                    if ((i3 == 0 && i4 == 1) || (i3 == 1 && i4 == 1)) {
                                        z = true;
                                    }
                                } else if (i4 == 7) {
                                }
                                z = false;
                            }
                            if (!z2 && !z && length == 0) {
                                z2 = true;
                            }
                        }
                        if (z2) {
                            K1(editTextBoldCursorArr[i4]);
                            return true;
                        }
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    public final void Y1(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.Q;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        byte b = 1;
        byte b2 = 0;
        if (z && this.P != null) {
            this.Q = new AnimatorSet();
            if (z2) {
                this.R.setVisibility(0);
                this.P.setEnabled(false);
                AnimatorSet animatorSet2 = this.Q;
                View contentView = this.P.getContentView();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(contentView, (Property<View, Float>) property, 0.1f);
                View contentView2 = this.P.getContentView();
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(contentView2, (Property<View, Float>) property2, 0.1f);
                View contentView3 = this.P.getContentView();
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<fw2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<fw2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<fw2, Float>) property3, 1.0f));
            } else {
                this.P.getContentView().setVisibility(0);
                this.P.setEnabled(true);
                AnimatorSet animatorSet3 = this.Q;
                fw2 fw2Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fw2Var, (Property<fw2, Float>) property4, 0.1f);
                fw2 fw2Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fw2Var2, (Property<fw2, Float>) property5, 0.1f);
                fw2 fw2Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(fw2Var3, (Property<fw2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property6, 1.0f));
            }
            this.Q.addListener(new s38(this, z2, b2));
            this.Q.setDuration(150L);
            this.Q.start();
            return;
        }
        if (this.S != null) {
            this.Q = new AnimatorSet();
            if (z2) {
                this.T.setVisibility(0);
                this.U.setEnabled(false);
                AnimatorSet animatorSet4 = this.Q;
                TextView textView = this.S;
                Property property7 = View.SCALE_X;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property7, 0.1f);
                TextView textView2 = this.S;
                Property property8 = View.SCALE_Y;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property8, 0.1f);
                TextView textView3 = this.S;
                Property property9 = View.ALPHA;
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.T, (Property<fw2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<fw2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<fw2, Float>) property9, 1.0f));
            } else {
                this.S.setVisibility(0);
                this.U.setEnabled(true);
                AnimatorSet animatorSet5 = this.Q;
                fw2 fw2Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(fw2Var4, (Property<fw2, Float>) property10, 0.1f);
                fw2 fw2Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(fw2Var5, (Property<fw2, Float>) property11, 0.1f);
                fw2 fw2Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(fw2Var6, (Property<fw2, Float>) property12, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property12, 1.0f));
            }
            this.Q.addListener(new s38(this, z2, b));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str = (String) this.c1.get(this.w);
            String str2 = (String) yda.n().get(this.w);
            int i = 0;
            if (!this.I.native_names || TextUtils.isEmpty(this.w) || "EN".equals(str2)) {
                if (this.u0.getVisibility() != 8) {
                    this.u0.setVisibility(8);
                    this.n0.setVisibility(8);
                    this.X.setVisibility(8);
                    while (true) {
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                        if (i >= editTextBoldCursorArr2.length) {
                            break;
                        }
                        ((View) editTextBoldCursorArr2[i].getParent()).setVisibility(8);
                        i++;
                    }
                    if (((this.c == 0 && this.J != null) || this.L == null || this.z0) && this.M == null) {
                        fwe.Z(this.q0, getParentActivity(), R.drawable.greydivider_bottom, eve.V6);
                        return;
                    } else {
                        fwe.Z(this.q0, getParentActivity(), R.drawable.greydivider, eve.V6);
                        return;
                    }
                }
                return;
            }
            byte b = 2;
            if (this.u0.getVisibility() != 0) {
                this.u0.setVisibility(0);
                this.n0.setVisibility(0);
                this.X.setVisibility(0);
                int i2 = 0;
                while (true) {
                    editTextBoldCursorArr = this.e0;
                    if (i2 >= editTextBoldCursorArr.length) {
                        break;
                    }
                    ((View) editTextBoldCursorArr[i2].getParent()).setVisibility(0);
                    i2++;
                }
                if (editTextBoldCursorArr[0].length() == 0 && this.e0[1].length() == 0 && this.e0[2].length() == 0) {
                    int i3 = 0;
                    while (true) {
                        boolean[] zArr = this.x0;
                        if (i3 >= zArr.length) {
                            break;
                        }
                        if (zArr[i3]) {
                            this.e0[0].setText(this.c0[0].getText());
                            this.e0[1].setText(this.c0[1].getText());
                            this.e0[2].setText(this.c0[2].getText());
                            break;
                        }
                        i3++;
                    }
                }
                fwe.Z(this.q0, getParentActivity(), R.drawable.greydivider, eve.V6);
            }
            this.u0.setText(md6.a0("PassportNativeInfo", null, 2131747030, str));
            String K0 = str2 != null ? md6.K0("PassportLanguage_".concat(str2)) : null;
            bh5 bh5Var = this.n0;
            if (K0 != null) {
                bh5Var.setText(md6.a0("PassportNativeHeaderLang", null, 2131747031, K0));
            } else {
                bh5Var.setText(md6.M0(2131747032, null));
            }
            for (int i4 = 0; i4 < 3; i4++) {
                if (i4 == 0) {
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr3[i4].setHintText(md6.M0(2131747036, null));
                    } else {
                        editTextBoldCursorArr3[i4].setHintText(md6.a0("PassportNameCountry", null, 2131747034, str));
                    }
                } else if (i4 == 1) {
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr4[i4].setHintText(md6.M0(2131747039, null));
                    } else {
                        editTextBoldCursorArr4[i4].setHintText(md6.a0("PassportMidnameCountry", null, 2131747038, str));
                    }
                } else if (i4 == 2) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr5[i4].setHintText(md6.M0(2131746990, null));
                    } else {
                        editTextBoldCursorArr5[i4].setHintText(md6.a0("PassportSurnameCountry", null, 2131746989, str));
                    }
                }
            }
            if (z) {
                pm.h3(new b38(this, b));
            }
        }
    }

    public final void Z1(boolean z, String str, xp7 xp7Var, u38 u38Var, vz0 vz0Var) {
        boolean z2;
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z3 = (telephonyManager.getSimState() == 1 || telephonyManager.getPhoneType() == 0) ? false : true;
        if (getParentActivity() == null || !z3) {
            z2 = true;
        } else {
            z2 = getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            if (z) {
                this.Q1.clear();
                if (!z2) {
                    this.Q1.add("android.permission.READ_PHONE_STATE");
                }
                if (!this.Q1.isEmpty()) {
                    if (getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.a.V = md6.M0(R.string.AppName, null);
                        alertDialog$Builder.j(md6.M0(2131747363, null), null);
                        String M0 = md6.M0(2131754228, null);
                        bf bfVar = alertDialog$Builder.a;
                        bfVar.X = M0;
                        this.P1 = showDialog(bfVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = u38Var;
                    this.J1 = xp7Var;
                    this.L1 = vz0Var;
                    return;
                }
            }
        }
        lyd lydVar = new lyd();
        lydVar.phone_number = str;
        jpb jpbVar = new jpb();
        lydVar.settings = jpbVar;
        jpbVar.allow_flashcall = z3 && z2;
        jpbVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (lydVar.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z4 = i21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (lydVar.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                jpb jpbVar2 = lydVar.settings;
                if (isEmpty) {
                    jpbVar2.unknown_number = true;
                    jpbVar2.current_number = false;
                } else {
                    jpbVar2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    jpb jpbVar3 = lydVar.settings;
                    if (!jpbVar3.current_number) {
                        jpbVar3.allow_flashcall = false;
                    }
                }
            } catch (Exception e) {
                lydVar.settings.allow_flashcall = false;
                xc4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(lydVar, new cv0((Object) this, str, (Object) vz0Var, (Object) lydVar, (byte) 12), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.y7));
        hashSet.add(Integer.valueOf(eve.x7));
        hashSet.add(Integer.valueOf(eve.vi));
        hashSet.add(Integer.valueOf(eve.C6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
    }

    public final void b1(boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        String str2;
        if (this.t0 != null) {
            HashMap hashMap = this.A1;
            HashMap hashMap2 = this.C1;
            if (hashMap == null || (!(z || hashMap2.containsKey("error_all")) || (str2 = (String) this.A1.get("error_all")) == null)) {
                spannableStringBuilder = null;
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str2);
                if (z) {
                    hashMap2.put("error_all", "");
                }
            }
            if (this.B1 != null && ((z || hashMap2.containsKey("error_document_all")) && (str = (String) this.B1.get("error_all")) != null)) {
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = new SpannableStringBuilder(str);
                } else {
                    spannableStringBuilder.append((CharSequence) "\n\n").append((CharSequence) str);
                }
                if (z) {
                    hashMap2.put("error_document_all", "");
                }
            }
            if (spannableStringBuilder != null) {
                spannableStringBuilder.setSpan(new to4(eve.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        vtc vtcVar = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (vtcVar != null) {
            aVar.setTitle(s1(vtcVar.type));
        } else {
            aVar.setTitle(md6.M0(2131747024, null));
        }
        e2(2);
        e2(3);
        e2(1);
        e2(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [ave, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v42 */
    public final void c1(Context context) {
        long j;
        ?? r9;
        byte b;
        String str;
        byte b2;
        String str2;
        CharSequence charSequence;
        kuc kucVar;
        String str3;
        String str4;
        String str5;
        this.c1 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        mse mseVar = new mse(context);
        this.t0 = mseVar;
        int i = eve.V6;
        fwe.Z(mseVar, context, R.drawable.greydivider_top, i);
        this.t0.setPadding(0, pm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, f2i.o(-1, -2));
        b1(true);
        vtc vtcVar = this.J;
        if (vtcVar != null) {
            kuc kucVar2 = vtcVar.type;
            kuc kucVar3 = kuc.x;
            kuc kucVar4 = kuc.n;
            j = 0;
            kuc kucVar5 = kuc.y;
            kuc kucVar6 = kuc.b;
            kuc kucVar7 = kuc.w;
            if (kucVar2 == kucVar7) {
                this.actionBar.setTitle(md6.M0(2131754668, null));
            } else if (kucVar2 == kucVar6) {
                this.actionBar.setTitle(md6.M0(2131754677, null));
            } else if (kucVar2 == kucVar5) {
                this.actionBar.setTitle(md6.M0(2131754666, null));
            } else if (kucVar2 == kucVar4) {
                this.actionBar.setTitle(md6.M0(2131754670, null));
            } else if (kucVar2 == kucVar3) {
                this.actionBar.setTitle(md6.M0(2131754667, null));
            }
            bh5 bh5Var = new bh5(context);
            this.n0 = bh5Var;
            bh5Var.setText(md6.M0(2131747108, null));
            bh5 bh5Var2 = this.n0;
            int i2 = eve.X5;
            fwe.h(i2, null, bh5Var2);
            this.g0.addView(this.n0, f2i.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, f2i.o(-1, -2));
            tte tteVar = new tte(context);
            this.V = tteVar;
            km9 L0 = eve.L0(true);
            bwe M = fwe.M(i2);
            int i3 = eve.c6;
            bwe M2 = fwe.M(i3);
            tteVar.setBackground(L0);
            fwe.j(tteVar, L0, M, M2, null);
            this.g0.addView(this.V, f2i.o(-1, -2));
            this.V.setOnClickListener(new a38(this, (byte) 7));
            mse mseVar2 = new mse(context);
            this.r0 = mseVar2;
            fwe.Z(mseVar2, context, R.drawable.greydivider, i);
            if (this.c != 0) {
                String M0 = md6.M0(2131747159, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                kuc kucVar8 = this.J.type;
                if (kucVar8 == kucVar7) {
                    String M02 = md6.M0(2131747157, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (kucVar8 == kucVar5) {
                    String M03 = md6.M0(2131747153, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (kucVar8 == kucVar4) {
                    String M04 = md6.M0(2131747143, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (kucVar8 == kucVar3) {
                    String M05 = md6.M0(2131747141, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (kucVar8 == kucVar6) {
                    String M06 = md6.M0(2131747155, null);
                    this.D1 = M06;
                    str2 = M06;
                } else {
                    this.D1 = "";
                    str2 = "";
                }
            }
            HashMap hashMap = this.B1;
            HashMap hashMap2 = this.C1;
            if (hashMap == null || (str5 = (String) hashMap.get("files_all")) == null) {
                charSequence = "\n\n";
                kucVar = kucVar6;
                str3 = str2;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) this.D1);
                charSequence = "\n\n";
                kucVar = kucVar6;
                spannableStringBuilder.setSpan(new to4(eve.j7, null), 0, str5.length(), 33);
                hashMap2.put("files_all", "");
                str3 = spannableStringBuilder;
            }
            this.r0.setText(str3);
            this.g0.addView(this.r0, f2i.o(-1, -2));
            if (this.J.translation_required) {
                bh5 bh5Var3 = new bh5(context);
                this.n0 = bh5Var3;
                bh5Var3.setText(md6.M0(2131746987, null));
                fwe.h(i2, null, this.n0);
                this.g0.addView(this.n0, f2i.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, f2i.o(-1, -2));
                tte tteVar2 = new tte(context);
                this.b0 = tteVar2;
                km9 L02 = eve.L0(true);
                bwe M3 = fwe.M(i2);
                bwe M4 = fwe.M(i3);
                tteVar2.setBackground(L02);
                fwe.j(tteVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, f2i.o(-1, -2));
                this.b0.setOnClickListener(new a38(this, (byte) 8));
                mse mseVar3 = new mse(context);
                this.s0 = mseVar3;
                fwe.Z(mseVar3, context, R.drawable.greydivider, i);
                if (this.c != 0) {
                    String M07 = md6.M0(2131747135, null);
                    this.E1 = M07;
                    str4 = M07;
                } else {
                    kuc kucVar9 = this.J.type;
                    if (kucVar9 == kucVar7) {
                        String M08 = md6.M0(2131747140, null);
                        this.E1 = M08;
                        str4 = M08;
                    } else if (kucVar9 == kucVar5) {
                        String M09 = md6.M0(2131747138, null);
                        this.E1 = M09;
                        str4 = M09;
                    } else if (kucVar9 == kucVar4) {
                        String M010 = md6.M0(2131747137, null);
                        this.E1 = M010;
                        str4 = M010;
                    } else if (kucVar9 == kucVar3) {
                        String M011 = md6.M0(2131747136, null);
                        this.E1 = M011;
                        str4 = M011;
                    } else if (kucVar9 == kucVar) {
                        String M012 = md6.M0(2131747139, null);
                        this.E1 = M012;
                        str4 = M012;
                    } else {
                        this.E1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap3 = this.B1;
                String str6 = str4;
                if (hashMap3 != null) {
                    String str7 = (String) hashMap3.get("translation_all");
                    str6 = str4;
                    if (str7 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                        spannableStringBuilder2.append(charSequence);
                        spannableStringBuilder2.append((CharSequence) this.E1);
                        spannableStringBuilder2.setSpan(new to4(eve.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, f2i.o(-1, -2));
            }
            r9 = 0;
        } else {
            j = 0;
            r9 = 0;
            this.actionBar.setTitle(md6.M0(2131747134, null));
        }
        bh5 bh5Var4 = new bh5(context);
        this.n0 = bh5Var4;
        bh5Var4.setText(md6.M0(2131747133, r9));
        fwe.h(eve.X5, r9, this.n0);
        this.g0.addView(this.n0, f2i.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        int i4 = 0;
        while (true) {
            b = 10;
            if (i4 >= 6) {
                break;
            }
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i4] = editTextBoldCursor;
            k38 k38Var = new k38(context, editTextBoldCursor, (byte) 0);
            k38Var.setWillNotDraw(false);
            this.g0.addView(k38Var, f2i.o(-1, -2));
            int i5 = eve.X5;
            fwe.h(i5, null, k38Var);
            if (i4 == 5) {
                View view = new View(context);
                this.W = view;
                fwe.h(i5, null, view);
                this.g0.addView(this.W, f2i.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                k38Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i4].setTag(Integer.valueOf(i4));
            this.c0[i4].setSupportRtlHint(true);
            this.c0[i4].setTextSize(1, 16.0f);
            fwe.A(this.c0[i4], eve.B6, null);
            fwe.z(this.c0[i4], eve.F6, null);
            this.c0[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i4];
            int i6 = eve.A6;
            fwe.X(editTextBoldCursor2, i6, null);
            this.c0[i4].setBackgroundDrawable(null);
            fwe.v(this.c0[i4], i6, null);
            this.c0[i4].setCursorSize(pm.M(20.0f));
            this.c0[i4].setCursorWidth(1.5f);
            fwe.F(this.c0[i4], eve.e6, eve.f6, eve.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new c38(this, (byte) 2));
                this.c0[i4].setInputType(0);
                this.c0[i4].setFocusable(false);
            } else {
                editTextBoldCursorArr[i4].setInputType(16385);
                this.c0[i4].setImeOptions(268435461);
            }
            byte b3 = 3;
            if (i4 == 0) {
                this.c0[i4].setHintText(md6.M0(2131746992, null));
                str = "street_line1";
            } else if (i4 == 1) {
                this.c0[i4].setHintText(md6.M0(2131746991, null));
                str = "street_line2";
            } else if (i4 == 2) {
                this.c0[i4].setHintText(md6.M0(2131747012, null));
                str = "post_code";
            } else if (i4 == 3) {
                this.c0[i4].setHintText(md6.M0(2131747127, null));
                str = "city";
            } else if (i4 == 4) {
                this.c0[i4].setHintText(md6.M0(2131746993, null));
                str = "state";
            } else if (i4 == 5) {
                this.c0[i4].setHintText(md6.M0(2131747126, null));
                str = "country_code";
            } else {
                i4++;
            }
            U1(this.w1, this.c0[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new l38(this, editTextBoldCursor, str));
                b2 = 0;
                this.c0[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                b2 = 0;
                editTextBoldCursorArr2[i4].addTextChangedListener(new m38(this, editTextBoldCursor, str, b2));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i4].setPadding(b2, b2, b2, b2);
            this.c0[i4].setGravity((md6.a0 ? 5 : 3) | 16);
            k38Var.addView(this.c0[i4], f2i.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i4].setOnEditorActionListener(new d38(this, b3));
            i4++;
        }
        uba ubaVar = new uba(context, (s98) null);
        this.p0 = ubaVar;
        this.g0.addView(ubaVar, f2i.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        long j2 = this.c;
        ytc ytcVar = this.M;
        if (((j2 == j && this.J != null) || this.L == null || this.z0) && ytcVar == null) {
            uba ubaVar2 = this.p0;
            int i7 = eve.V6;
            fwe.Z(ubaVar2, context, R.drawable.greydivider_bottom, i7);
            if (this.z0 && this.J != null) {
                fwe.Z(this.r0, context, R.drawable.greydivider_bottom, i7);
            }
        } else {
            if (ytcVar != null) {
                S0(ytcVar.files);
                U0(ytcVar.translation);
            }
            uba ubaVar3 = this.p0;
            int i8 = eve.V6;
            fwe.Z(ubaVar3, context, R.drawable.greydivider, i8);
            tte tteVar3 = new tte(context);
            fwe.X(tteVar3.getTextView(), eve.j7, null);
            km9 L03 = eve.L0(true);
            bwe M5 = fwe.M(eve.X5);
            bwe M6 = fwe.M(eve.c6);
            tteVar3.setBackground(L03);
            fwe.j(tteVar3, L03, M5, M6, null);
            if (this.J == null) {
                tteVar3.b(md6.M0(2131747119, null), false);
            } else {
                tteVar3.b(md6.M0(2131747124, null), false);
            }
            this.g0.addView(tteVar3, f2i.o(-1, -2));
            tteVar3.setOnClickListener(new a38(this, b));
            uba ubaVar4 = new uba(context, (s98) null);
            this.p0 = ubaVar4;
            fwe.Z(ubaVar4, context, R.drawable.greydivider_bottom, i8);
            this.g0.addView(this.p0, f2i.o(-1, -2));
        }
        e2(0);
        e2(4);
    }

    public final void c2() {
        boolean isEmpty = this.H.values.isEmpty();
        LinearLayout linearLayout = this.E0;
        if (isEmpty) {
            linearLayout.setVisibility(0);
            this.p0.setVisibility(8);
            this.n0.setVisibility(8);
            this.B0.setVisibility(8);
            this.C0.setVisibility(8);
            this.D0.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(8);
        this.p0.setVisibility(0);
        this.n0.setVisibility(0);
        this.C0.setVisibility(0);
        this.D0.setVisibility(0);
        if (u1(kuc.s) || u1(kuc.d) || u1(kuc.r) || u1(kuc.h) || u1(kuc.f) || u1(kuc.e) || u1(kuc.c) || u1(kuc.a) || u1(kuc.y) || u1(kuc.n) || u1(kuc.x) || u1(kuc.b) || u1(kuc.w)) {
            this.B0.setVisibility(0);
        } else {
            this.B0.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0a38  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a3a  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        byte b;
        w8d w8dVar;
        ave aveVar;
        kuc kucVar;
        kuc kucVar2;
        ArrayList arrayList;
        vtc vtcVar;
        vtc vtcVar2;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        w8d f;
        f12 f12Var;
        i48 i48Var = this;
        Context context2 = context;
        i48Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        i48Var.actionBar.setAllowOverlayTitle(true);
        i48Var.actionBar.setActionBarMenuOnItemClick(new kn5(i48Var, (byte) 21));
        byte b2 = 5;
        int i2 = i48Var.b;
        if (i2 == 7) {
            je jeVar = new je(i48Var, context2, b2);
            i48Var.f0 = jeVar;
            i48Var.fragmentView = jeVar;
            jeVar.setFillViewport(true);
            pm.z3(i48Var.f0, eve.v0(null, eve.m8, false));
        } else {
            FrameLayout frameLayout = new FrameLayout(context2);
            i48Var.fragmentView = frameLayout;
            fwe.h(eve.U6, null, frameLayout);
            gj3 gj3Var = new gj3(context2, b2);
            i48Var.f0 = gj3Var;
            gj3Var.setFillViewport(true);
            pm.z3(i48Var.f0, eve.v0(null, eve.m8, false));
            frameLayout.addView(i48Var.f0, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i2 == 0 ? 48.0f : 0.0f));
            LinearLayout linearLayout = new LinearLayout(context2);
            i48Var.g0 = linearLayout;
            linearLayout.setOrientation(1);
            i48Var.f0.addView(i48Var.g0, new FrameLayout.LayoutParams(-1, -2));
        }
        if (i2 != 0 && i2 != 8) {
            i48Var.P = i48Var.actionBar.y().g(2, R.drawable.ic_ab_done, pm.M(56.0f), md6.M0(2131751277, null));
            fw2 fw2Var = new fw2(context2, 1);
            i48Var.R = fw2Var;
            fw2Var.setAlpha(0.0f);
            i48Var.R.setScaleX(0.1f);
            i48Var.R.setScaleY(0.1f);
            i48Var.R.setVisibility(4);
            i48Var.P.addView(i48Var.R, f2i.c(-1.0f, -1));
            if ((i2 == 1 || i2 == 2) && (f12Var = i48Var.V0) != null) {
                try {
                    if (f12Var.isShowing()) {
                        i48Var.V0.dismiss();
                    }
                } catch (Exception unused) {
                }
                i48Var.V0.C0();
                i48Var.V0 = null;
            }
        }
        if (i2 == 5) {
            if (i48Var.H != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= i48Var.H.users.size()) {
                        f = null;
                        break;
                    }
                    w8d w8dVar2 = i48Var.H.users.get(i3);
                    if (w8dVar2.id == i48Var.c) {
                        f = w8dVar2;
                        break;
                    }
                    i3++;
                }
            } else {
                f = yhf.h(i48Var.currentAccount).f();
            }
            FrameLayout frameLayout2 = (FrameLayout) i48Var.fragmentView;
            i48Var.actionBar.setTitle(md6.M0(2131743588, null));
            q24 q24Var = new q24(context2, null);
            i48Var.J0 = q24Var;
            q24Var.b();
            frameLayout2.addView(i48Var.J0, f2i.c(-1.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context2);
            i48Var.P0 = frameLayout3;
            i48Var.g0.addView(frameLayout3, f2i.o(-1, 100));
            vf0 vf0Var = new vf0(context2);
            vf0Var.setRoundRadius(pm.M(32.0f));
            i48Var.P0.addView(vf0Var, f2i.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
            vf0Var.h(f, new md0(0, f));
            mse mseVar = new mse(context2);
            i48Var.K0 = mseVar;
            mseVar.getTextView().setGravity(1);
            long j = i48Var.c;
            mse mseVar2 = i48Var.K0;
            if (j == 0) {
                mseVar2.setText(md6.M0(2131746996, null));
            } else {
                mseVar2.setText(pm.X2(md6.a0("PassportRequest", null, 2131747010, hif.k(f, true))));
            }
            ((FrameLayout.LayoutParams) i48Var.K0.getTextView().getLayoutParams()).gravity = 1;
            i48Var.g0.addView(i48Var.K0, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
            ImageView imageView = new ImageView(context2);
            i48Var.M0 = imageView;
            imageView.setImageResource(R.drawable.no_password);
            fwe.s(i48Var.M0, eve.Ie, null, PorterDuff.Mode.MULTIPLY);
            i48Var.g0.addView(i48Var.M0, f2i.t(-2, -2, 49, 0, 13, 0, 0));
            TextView textView = new TextView(context2);
            i48Var.N0 = textView;
            textView.setTextSize(1, 14.0f);
            i48Var.N0.setGravity(1);
            i48Var.N0.setPadding(pm.M(21.0f), pm.M(10.0f), pm.M(21.0f), pm.M(17.0f));
            fwe.X(i48Var.N0, eve.v6, null);
            i48Var.N0.setText(md6.M0(2131743586, null));
            i48Var.g0.addView(i48Var.N0, f2i.d(-2, -2.0f, (md6.a0 ? 5 : 3) | 48, 21.0f, 10.0f, 21.0f, 0.0f));
            TextView textView2 = new TextView(context2);
            i48Var.O0 = textView2;
            fwe.X(textView2, eve.l6, null);
            i48Var.O0.setGravity(17);
            i48Var.O0.setTextSize(1, 16.0f);
            i48Var.O0.setTypeface(pm.o());
            i48Var.O0.setText(md6.M0(2131743587, null));
            i48Var.g0.addView(i48Var.O0, f2i.d(-1, 24.0f, (md6.a0 ? 5 : 3) | 48, 21.0f, 9.0f, 21.0f, 0.0f));
            i48Var.O0.setOnClickListener(new a38(i48Var, (byte) 11));
            i48Var.c0 = new EditTextBoldCursor[1];
            i48Var.d0 = new ViewGroup[]{new FrameLayout(context2)};
            i48Var.g0.addView(i48Var.d0[0], f2i.o(-1, 50));
            fwe.h(eve.X5, null, i48Var.d0[0]);
            i48Var.c0[0] = new EditTextBoldCursor(context2);
            i48Var.c0[0].setTag(0);
            i48Var.c0[0].setTextSize(1, 16.0f);
            fwe.D(i48Var.c0[0], eve.B6, null);
            EditTextBoldCursor editTextBoldCursor = i48Var.c0[0];
            int i4 = eve.A6;
            fwe.X(editTextBoldCursor, i4, null);
            i48Var.c0[0].setBackgroundDrawable(null);
            fwe.v(i48Var.c0[0], i4, null);
            i48Var.c0[0].setCursorSize(pm.M(20.0f));
            i48Var.c0[0].setCursorWidth(1.5f);
            i48Var.c0[0].setInputType(jq7.M1);
            i48Var.c0[0].setMaxLines(1);
            i48Var.c0[0].setLines(1);
            i48Var.c0[0].setSingleLine(true);
            i48Var.c0[0].setTransformationMethod(PasswordTransformationMethod.getInstance());
            i48Var.c0[0].setTypeface(Typeface.DEFAULT);
            i48Var.c0[0].setImeOptions(268435462);
            i48Var.c0[0].setPadding(0, 0, 0, pm.M(6.0f));
            i48Var.c0[0].setGravity(md6.a0 ? 5 : 3);
            i48Var.d0[0].addView(i48Var.c0[0], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            i48Var.c0[0].setOnEditorActionListener(new d38(i48Var, (byte) 4));
            i48Var.c0[0].setCustomSelectionActionModeCallback(new c28((byte) 2));
            mse mseVar3 = new mse(context2);
            i48Var.L0 = mseVar3;
            fwe.Z(mseVar3, context2, R.drawable.greydivider_bottom, eve.V6);
            i48Var.L0.setText(md6.a0("PassportRequestPasswordInfo", null, 2131747009, new Object[0]));
            i48Var.g0.addView(i48Var.L0, f2i.o(-1, -2));
            TextView textView3 = new TextView(context2);
            i48Var.Q0 = textView3;
            fwe.X(textView3, eve.k6, null);
            i48Var.Q0.setTextSize(1, 14.0f);
            i48Var.Q0.setText(md6.M0(2131750509, null));
            i48Var.Q0.setPadding(0, 0, 0, 0);
            i48Var.g0.addView(i48Var.Q0, f2i.t(-2, 30, (md6.a0 ? 5 : 3) | 48, 21, 0, 21, 0));
            i48Var.Q0.setOnClickListener(new a38(i48Var, (byte) 12));
            i48Var.d2();
        } else if (i2 == 0) {
            if (i48Var.H != null) {
                for (int i5 = 0; i5 < i48Var.H.users.size(); i5++) {
                    w8d w8dVar3 = i48Var.H.users.get(i5);
                    if (w8dVar3.id == i48Var.c) {
                        w8dVar = w8dVar3;
                        break;
                    }
                }
            }
            w8dVar = null;
            FrameLayout frameLayout4 = (FrameLayout) i48Var.fragmentView;
            i48Var.actionBar.setTitle(md6.M0(2131743588, null));
            i48Var.actionBar.y().a(1, R.drawable.msg_info);
            if (w8dVar != null) {
                FrameLayout frameLayout5 = new FrameLayout(context2);
                i48Var.g0.addView(frameLayout5, f2i.o(-1, 100));
                vf0 vf0Var2 = new vf0(context2);
                vf0Var2.setRoundRadius(pm.M(32.0f));
                frameLayout5.addView(vf0Var2, f2i.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
                vf0Var2.h(w8dVar, new md0(0, w8dVar));
                mse mseVar4 = new mse(context2);
                i48Var.r0 = mseVar4;
                fwe.Z(mseVar4, context2, R.drawable.greydivider_top, eve.V6);
                i48Var.r0.setText(pm.X2(md6.a0("PassportRequest", null, 2131747010, hif.k(w8dVar, true))));
                i48Var.r0.getTextView().setGravity(1);
                ((FrameLayout.LayoutParams) i48Var.r0.getTextView().getLayoutParams()).gravity = 1;
                i48Var.g0.addView(i48Var.r0, f2i.o(-1, -2));
            }
            bh5 bh5Var = new bh5(context2);
            i48Var.n0 = bh5Var;
            bh5Var.setText(md6.M0(2131747008, null));
            fwe.h(eve.X5, null, i48Var.n0);
            i48Var.g0.addView(i48Var.n0, f2i.o(-1, -2));
            wdd wddVar = i48Var.H;
            if (wddVar != null) {
                int size = wddVar.required_types.size();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int i6 = 0;
                boolean z2 = false;
                int i7 = 0;
                boolean z3 = false;
                int i8 = 0;
                while (true) {
                    kucVar = kuc.a;
                    kucVar2 = kuc.r;
                    if (i6 >= size) {
                        break;
                    }
                    utc utcVar = i48Var.H.required_types.get(i6);
                    if (utcVar instanceof vtc) {
                        vtc vtcVar3 = (vtc) utcVar;
                        if (w1(vtcVar3.type)) {
                            arrayList4.add(vtcVar3);
                            i7++;
                        } else if (v1(vtcVar3.type)) {
                            arrayList5.add(vtcVar3);
                            i8++;
                        } else {
                            kuc kucVar3 = vtcVar3.type;
                            if (kucVar3 == kucVar2) {
                                z2 = true;
                            } else if (kucVar3 == kucVar) {
                                z3 = true;
                            }
                        }
                    } else if (utcVar instanceof wtc) {
                        wtc wtcVar = (wtc) utcVar;
                        if (!wtcVar.types.isEmpty()) {
                            utc utcVar2 = wtcVar.types.get(0);
                            if (utcVar2 instanceof vtc) {
                                vtc vtcVar4 = (vtc) utcVar2;
                                if (w1(vtcVar4.type)) {
                                    int size2 = wtcVar.types.size();
                                    for (int i9 = 0; i9 < size2; i9++) {
                                        utc utcVar3 = wtcVar.types.get(i9);
                                        if (utcVar3 instanceof vtc) {
                                            arrayList4.add((vtc) utcVar3);
                                        }
                                    }
                                    i7++;
                                } else if (v1(vtcVar4.type)) {
                                    int size3 = wtcVar.types.size();
                                    for (int i10 = 0; i10 < size3; i10++) {
                                        utc utcVar4 = wtcVar.types.get(i10);
                                        if (utcVar4 instanceof vtc) {
                                            arrayList5.add((vtc) utcVar4);
                                        }
                                    }
                                    i8++;
                                }
                            }
                        }
                    }
                    i6++;
                }
                boolean z4 = !z2 || i7 > 1;
                boolean z5 = !z3 || i8 > 1;
                int i11 = 0;
                while (i11 < size) {
                    utc utcVar5 = i48Var.H.required_types.get(i11);
                    if (utcVar5 instanceof vtc) {
                        vtc vtcVar5 = (vtc) utcVar5;
                        kuc kucVar4 = vtcVar5.type;
                        if (kucVar4 == kuc.s || kucVar4 == kuc.d) {
                            vtcVar2 = vtcVar5;
                            arrayList = null;
                            z = false;
                        } else if (kucVar4 == kucVar2) {
                            if (!z4) {
                                arrayList3 = arrayList4;
                                arrayList = arrayList3;
                                z = false;
                                vtcVar2 = vtcVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            vtcVar2 = vtcVar5;
                        } else if (kucVar4 == kucVar) {
                            if (!z5) {
                                arrayList3 = arrayList5;
                                arrayList = arrayList3;
                                z = false;
                                vtcVar2 = vtcVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            vtcVar2 = vtcVar5;
                        } else {
                            if (z4 && w1(kucVar4)) {
                                arrayList2 = new ArrayList();
                                arrayList2.add(vtcVar5);
                                vtcVar5 = new vtc();
                                vtcVar5.type = kucVar2;
                            } else {
                                if (z5 && v1(vtcVar5.type)) {
                                    arrayList2 = new ArrayList();
                                    arrayList2.add(vtcVar5);
                                    vtcVar5 = new vtc();
                                    vtcVar5.type = kucVar;
                                }
                                i11++;
                            }
                            arrayList = arrayList2;
                            z = true;
                            vtcVar2 = vtcVar5;
                        }
                        i48Var = this;
                        i48Var.T0(context, vtcVar2, arrayList, z, i11 != size + (-1));
                        i11++;
                    } else {
                        if (utcVar5 instanceof wtc) {
                            wtc wtcVar2 = (wtc) utcVar5;
                            if (!wtcVar2.types.isEmpty()) {
                                utc utcVar6 = wtcVar2.types.get(0);
                                if (utcVar6 instanceof vtc) {
                                    vtc vtcVar6 = (vtc) utcVar6;
                                    if ((z4 && w1(vtcVar6.type)) || (z5 && v1(vtcVar6.type))) {
                                        arrayList = new ArrayList();
                                        int size4 = wtcVar2.types.size();
                                        int i12 = 0;
                                        while (i12 < size4) {
                                            utc utcVar7 = wtcVar2.types.get(i12);
                                            wtc wtcVar3 = wtcVar2;
                                            if (utcVar7 instanceof vtc) {
                                                arrayList.add((vtc) utcVar7);
                                            }
                                            i12++;
                                            wtcVar2 = wtcVar3;
                                        }
                                        if (w1(vtcVar6.type)) {
                                            vtcVar = new vtc();
                                            vtcVar.type = kucVar2;
                                        } else {
                                            vtcVar = new vtc();
                                            vtcVar.type = kucVar;
                                        }
                                        vtcVar2 = vtcVar;
                                        z = true;
                                        i48Var = this;
                                        i48Var.T0(context, vtcVar2, arrayList, z, i11 != size + (-1));
                                    }
                                }
                            }
                        }
                        i11++;
                    }
                }
                context2 = context;
            }
            if (w8dVar != null) {
                mse mseVar5 = new mse(context2);
                i48Var.r0 = mseVar5;
                fwe.Z(mseVar5, context2, R.drawable.greydivider_bottom, eve.V6);
                mse mseVar6 = i48Var.r0;
                int i13 = eve.v6;
                mseVar6.setLinkTextColorKey(i13);
                if (TextUtils.isEmpty(i48Var.H.privacy_policy_url)) {
                    aveVar = null;
                    i48Var.r0.setText(pm.X2(md6.a0("PassportNoPolicy", null, 2131747025, hif.k(w8dVar, true), w8dVar.username)));
                } else {
                    String a0 = md6.a0("PassportPolicy", null, 2131747013, hif.k(w8dVar, true), w8dVar.username);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    int indexOf = a0.indexOf(42);
                    int lastIndexOf = a0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        i48Var.r0.getTextView().setMovementMethod(new lm((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new a41(i48Var, (byte) 10), indexOf, lastIndexOf - 1, 33);
                    }
                    i48Var.r0.setText(spannableStringBuilder);
                    aveVar = null;
                }
                fwe.C(i48Var.r0.getTextView(), i13, aveVar);
                i48Var.r0.getTextView().setGravity(1);
                i48Var.g0.addView(i48Var.r0, f2i.o(-1, -2));
            }
            FrameLayout frameLayout6 = new FrameLayout(context2);
            i48Var.U = frameLayout6;
            int i14 = eve.ai;
            int v0 = eve.v0(null, i14, false);
            int i15 = eve.bi;
            km9 e0 = eve.e0(v0, eve.v0(null, i15, false));
            bwe M = fwe.M(i14);
            bwe M2 = fwe.M(i15);
            frameLayout6.setBackground(e0);
            fwe.j(frameLayout6, e0, M, M2, null);
            frameLayout4.addView(i48Var.U, f2i.e(-1, 48, 80));
            i48Var.U.setOnClickListener(new a38(i48Var, (byte) 15));
            TextView textView4 = new TextView(context2);
            i48Var.S = textView4;
            textView4.setCompoundDrawablePadding(pm.M(8.0f));
            i48Var.S.setCompoundDrawablesWithIntrinsicBounds(R.drawable.authorize, 0, 0, 0);
            fwe.X(i48Var.S, eve.ci, null);
            i48Var.S.setText(md6.M0(2131747130, null));
            i48Var.S.setTextSize(1, 14.0f);
            i48Var.S.setGravity(17);
            i48Var.S.setTypeface(pm.o());
            i48Var.U.addView(i48Var.S, f2i.e(-2, -1, 17));
            fw2 fw2Var2 = new fw2(context2, 0);
            i48Var.T = fw2Var2;
            fw2Var2.setVisibility(4);
            i48Var.U.addView(i48Var.T, f2i.c(-1.0f, -1));
            View view = new View(context2);
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            frameLayout4.addView(view, f2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        } else if (i2 == 1) {
            f1(context);
            if (i48Var.a == null) {
                i48Var.a = i48Var.n1();
            }
        } else if (i2 == 2) {
            c1(context);
            if (i48Var.a == null) {
                i48Var.a = i48Var.n1();
            }
        } else if (i2 == 3) {
            h1(context);
        } else if (i2 == 4) {
            i48Var.actionBar.setTitle(md6.M0(2131747107, null));
            if (TextUtils.isEmpty(i48Var.h1)) {
                i = -1;
            } else {
                tte tteVar = new tte(context2);
                fwe.X(tteVar.getTextView(), eve.k6, null);
                km9 L0 = eve.L0(true);
                bwe M3 = fwe.M(eve.X5);
                bwe M4 = fwe.M(eve.c6);
                tteVar.setBackground(L0);
                fwe.j(tteVar, L0, M3, M4, null);
                tteVar.b(md6.a0("PassportPhoneUseSame", null, 2131747016, i48Var.h1), false);
                i48Var.g0.addView(tteVar, f2i.o(-1, -2));
                tteVar.setOnClickListener(new a38(i48Var, (byte) 0));
                mse mseVar7 = new mse(context2);
                i48Var.r0 = mseVar7;
                fwe.Z(mseVar7, context2, R.drawable.greydivider_bottom, eve.V6);
                i48Var.r0.setText(md6.M0(2131747015, null));
                i = -1;
                i48Var.g0.addView(i48Var.r0, f2i.o(-1, -2));
            }
            i48Var.c0 = new EditTextBoldCursor[1];
            FrameLayout frameLayout7 = new FrameLayout(context2);
            i48Var.g0.addView(frameLayout7, f2i.o(i, 50));
            fwe.h(eve.X5, null, frameLayout7);
            i48Var.c0[0] = new EditTextBoldCursor(context2);
            i48Var.c0[0].setTag(0);
            i48Var.c0[0].setTextSize(1, 16.0f);
            fwe.D(i48Var.c0[0], eve.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = i48Var.c0[0];
            int i16 = eve.A6;
            fwe.X(editTextBoldCursor2, i16, null);
            i48Var.c0[0].setBackgroundDrawable(null);
            fwe.v(i48Var.c0[0], i16, null);
            i48Var.c0[0].setCursorSize(pm.M(20.0f));
            i48Var.c0[0].setCursorWidth(1.5f);
            i48Var.c0[0].setInputType(33);
            i48Var.c0[0].setImeOptions(268435462);
            i48Var.c0[0].setHint(md6.M0(2131746908, null));
            ytc ytcVar = i48Var.L;
            if (ytcVar != null) {
                rtc rtcVar = ytcVar.plain_data;
                if (rtcVar instanceof stc) {
                    stc stcVar = (stc) rtcVar;
                    if (!TextUtils.isEmpty(stcVar.email)) {
                        b = 0;
                        i48Var.c0[0].setText(stcVar.email);
                        EditTextBoldCursor editTextBoldCursor3 = i48Var.c0[b];
                        editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                        i48Var.c0[b].setPadding(b, b, b, pm.M(6.0f));
                        i48Var.c0[b].setGravity(!md6.a0 ? 5 : 3);
                        frameLayout7.addView(i48Var.c0[b], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        i48Var.c0[b].setOnEditorActionListener(new d38(i48Var, b));
                        mse mseVar8 = new mse(context2);
                        i48Var.r0 = mseVar8;
                        fwe.Z(mseVar8, context2, R.drawable.greydivider_bottom, eve.V6);
                        i48Var.r0.setText(md6.M0(2131747104, null));
                        i48Var.g0.addView(i48Var.r0, f2i.o(-1, -2));
                    }
                }
            }
            b = 0;
            EditTextBoldCursor editTextBoldCursor32 = i48Var.c0[b];
            editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
            i48Var.c0[b].setPadding(b, b, b, pm.M(6.0f));
            i48Var.c0[b].setGravity(!md6.a0 ? 5 : 3);
            frameLayout7.addView(i48Var.c0[b], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            i48Var.c0[b].setOnEditorActionListener(new d38(i48Var, b));
            mse mseVar82 = new mse(context2);
            i48Var.r0 = mseVar82;
            fwe.Z(mseVar82, context2, R.drawable.greydivider_bottom, eve.V6);
            i48Var.r0.setText(md6.M0(2131747104, null));
            i48Var.g0.addView(i48Var.r0, f2i.o(-1, -2));
        } else {
            HashMap hashMap = i48Var.w1;
            if (i2 == 6) {
                i48Var.actionBar.setTitle(md6.M0(2131747107, null));
                i48Var.c0 = new EditTextBoldCursor[1];
                FrameLayout frameLayout8 = new FrameLayout(context2);
                i48Var.g0.addView(frameLayout8, f2i.o(-1, 50));
                fwe.h(eve.X5, null, frameLayout8);
                byte b3 = 0;
                i48Var.c0[0] = new EditTextBoldCursor(context2);
                i48Var.c0[0].setTag(0);
                i48Var.c0[0].setTextSize(1, 16.0f);
                fwe.D(i48Var.c0[0], eve.B6, null);
                EditTextBoldCursor editTextBoldCursor4 = i48Var.c0[0];
                int i17 = eve.A6;
                fwe.X(editTextBoldCursor4, i17, null);
                i48Var.c0[0].setBackgroundDrawable(null);
                fwe.v(i48Var.c0[0], i17, null);
                i48Var.c0[0].setCursorSize(pm.M(20.0f));
                i48Var.c0[0].setCursorWidth(1.5f);
                i48Var.c0[0].setInputType(3);
                i48Var.c0[0].setImeOptions(268435462);
                i48Var.c0[0].setHint(md6.M0(2131747106, null));
                EditTextBoldCursor editTextBoldCursor5 = i48Var.c0[0];
                editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                i48Var.c0[0].setPadding(0, 0, 0, pm.M(6.0f));
                i48Var.c0[0].setGravity(md6.a0 ? 5 : 3);
                frameLayout8.addView(i48Var.c0[0], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                i48Var.c0[0].setOnEditorActionListener(new d38(i48Var, (byte) 5));
                i48Var.c0[0].addTextChangedListener(new v38(i48Var, b3));
                mse mseVar9 = new mse(context2);
                i48Var.r0 = mseVar9;
                fwe.Z(mseVar9, context2, R.drawable.greydivider_bottom, eve.V6);
                i48Var.r0.setText(md6.a0("PassportEmailVerifyInfo", null, 2131747103, hashMap.get("email")));
                i48Var.g0.addView(i48Var.r0, f2i.o(-1, -2));
            } else if (i2 == 7) {
                i48Var.actionBar.setTitle(md6.M0(2131747020, null));
                FrameLayout frameLayout9 = new FrameLayout(context2);
                i48Var.f0.addView(frameLayout9, f2i.x(-1, -2, 51));
                for (int i18 = 0; i18 < 3; i18++) {
                    e48 e48Var = new e48(i48Var, context2, i18 + 2);
                    mla[] mlaVarArr = i48Var.N1;
                    mlaVarArr[i18] = e48Var;
                    e48Var.setVisibility(8);
                    frameLayout9.addView(mlaVarArr[i18], f2i.d(-1, -1.0f, 51, pm.S1() ? 26.0f : 18.0f, 30.0f, pm.S1() ? 26.0f : 18.0f, 0.0f));
                }
                Bundle bundle = new Bundle();
                bundle.putString("phone", (String) hashMap.get("phone"));
                i48Var.m1(bundle, i48Var.O, false);
            } else if (i2 == 8) {
                g1(context);
            }
        }
        return i48Var.fragmentView;
    }

    public final void d1() {
        if (getParentActivity() == null || this.V0 != null) {
            return;
        }
        f12 f12Var = new f12(getParentActivity(), this, false, false);
        this.V0 = f12Var;
        f12Var.g3 = new vm7(this, (byte) 2);
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            oed oedVar = this.N;
            if (oedVar == null || this.R0 != 0) {
                imageView.setVisibility(8);
                this.N0.setVisibility(8);
                this.O0.setVisibility(8);
                this.P0.setVisibility(8);
                this.d0[0].setVisibility(8);
                this.P.setVisibility(8);
                this.Q0.setVisibility(8);
                this.L0.setVisibility(8);
                this.K0.setVisibility(8);
                this.J0.setVisibility(0);
                return;
            }
            boolean z = oedVar.has_password;
            mse mseVar = this.K0;
            if (!z) {
                mseVar.setVisibility(0);
                this.M0.setVisibility(0);
                this.N0.setVisibility(0);
                this.O0.setVisibility(0);
                this.P0.setVisibility(8);
                this.d0[0].setVisibility(8);
                this.P.setVisibility(8);
                this.Q0.setVisibility(8);
                this.L0.setVisibility(8);
                this.K0.setLayoutParams(f2i.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                this.J0.setVisibility(8);
                return;
            }
            mseVar.setVisibility(0);
            this.M0.setVisibility(8);
            this.N0.setVisibility(8);
            this.O0.setVisibility(8);
            this.J0.setVisibility(8);
            this.P0.setVisibility(0);
            this.d0[0].setVisibility(0);
            this.P.setVisibility(0);
            this.Q0.setVisibility(0);
            this.L0.setVisibility(0);
            this.K0.setLayoutParams(f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            if (this.c0 != null) {
                oed oedVar2 = this.N;
                if (oedVar2 == null || TextUtils.isEmpty(oedVar2.hint)) {
                    this.c0[0].setHint(md6.M0(2131748332, null));
                } else {
                    this.c0[0].setHint(this.N.hint);
                }
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        g48 g48Var;
        t7 t7Var;
        if (i != jq7.W1) {
            if (i == jq7.X1 || i != jq7.r0) {
                return;
            }
            if (objArr == null || objArr.length <= 0) {
                this.N = null;
                H1();
            } else {
                Object obj = objArr[7];
                if (obj != null && (editTextBoldCursor = this.c0[0]) != null) {
                    editTextBoldCursor.setText((String) obj);
                }
                if (objArr[6] == null) {
                    red redVar = new red();
                    this.N = redVar;
                    redVar.current_algo = (rlc) objArr[1];
                    redVar.new_secure_algo = (ntc) objArr[2];
                    redVar.secure_random = (byte[]) objArr[3];
                    redVar.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    oed oedVar = this.N;
                    oedVar.hint = (String) objArr[5];
                    oedVar.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    oedVar.srp_B = bArr;
                    Utilities.b.nextBytes(bArr);
                    EditTextBoldCursor editTextBoldCursor2 = this.c0[0];
                    if (editTextBoldCursor2 != null && editTextBoldCursor2.length() > 0) {
                        this.R0 = (byte) 2;
                    }
                }
            }
            d2();
            return;
        }
        String str = (String) objArr[0];
        HashMap hashMap = this.s1;
        cy9 cy9Var = (cy9) hashMap.get(str);
        if (cy9Var != null) {
            cy9Var.d = (zzb) objArr[1];
            hashMap.remove(str);
            if (hashMap.isEmpty() && (t7Var = this.P) != null) {
                t7Var.setEnabled(true);
                this.P.setAlpha(1.0f);
            }
            HashMap hashMap2 = this.r1;
            if (hashMap2 != null && (g48Var = (g48) hashMap2.get(cy9Var)) != null) {
                g48Var.a(true);
            }
            HashMap hashMap3 = this.C1;
            if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                hashMap3.remove("error_document_all");
                b1(false);
            }
            byte b = cy9Var.i;
            if (b == 0) {
                if (this.r0 != null && !TextUtils.isEmpty(this.D1)) {
                    this.r0.setText(this.D1);
                }
                hashMap3.remove("files_all");
                return;
            }
            if (b == 4) {
                if (this.s0 != null && !TextUtils.isEmpty(this.E1)) {
                    this.s0.setText(this.E1);
                }
                hashMap3.remove("translation_all");
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        f12 f12Var = this.V0;
        if (f12Var == null || this.visibleDialog != f12Var) {
            super.dismissCurrentDialog();
            return;
        }
        f12Var.s1.r0(false);
        this.V0.d();
        this.V0.s1.A0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.V0 && super.dismissDialogOnPause(dialog);
    }

    public final void e1() {
        boolean[] zArr = {true};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(md6.M0(2131747363, null), new fi6(this, zArr, (byte) 17));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        String M0 = md6.M0(R.string.AppName, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        boolean z = this.z0;
        kuc kucVar = kuc.r;
        kuc kucVar2 = kuc.a;
        vtc vtcVar = this.I;
        if (z && this.J == null && vtcVar.type == kucVar2) {
            bfVar.X = md6.M0(2131747125, null);
        } else if (z && this.J == null && vtcVar.type == kucVar) {
            bfVar.X = md6.M0(2131747118, null);
        } else {
            bfVar.X = md6.M0(2131747122, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            gg2 gg2Var = new gg2(getParentActivity(), 1);
            km9 L0 = eve.L0(false);
            bwe M = fwe.M(eve.c6);
            gg2Var.setBackground(L0);
            fwe.j(gg2Var, L0, null, M, null);
            kuc kucVar3 = vtcVar.type;
            if (kucVar3 == kucVar2) {
                gg2Var.e(md6.M0(2131747123, null), "", true, false, false);
            } else if (kucVar3 == kucVar) {
                gg2Var.e(md6.M0(2131747121, null), "", true, false, false);
            }
            gg2Var.setPadding(md6.a0 ? pm.M(16.0f) : pm.M(8.0f), 0, md6.a0 ? pm.M(8.0f) : pm.M(16.0f), 0);
            frameLayout.addView(gg2Var, f2i.e(-1, 48, 51));
            gg2Var.setOnClickListener(new kf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(bfVar);
    }

    public final void e2(int i) {
        kuc kucVar;
        boolean z = true;
        if (i == 0) {
            if (this.V != null) {
                int size = this.m1.size();
                tte tteVar = this.V;
                if (size >= 1) {
                    tteVar.b(md6.M0(2131746985, null), false);
                    return;
                } else {
                    tteVar.b(md6.M0(2131746984, null), false);
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            hse hseVar = this.a0;
            if (hseVar != null) {
                hseVar.setVisibility(this.n1 != null ? 8 : 0);
                return;
            }
            return;
        }
        if (i == 4) {
            if (this.b0 != null) {
                int size2 = this.o1.size();
                tte tteVar2 = this.b0;
                if (size2 >= 1) {
                    tteVar2.b(md6.M0(2131746985, null), false);
                    return;
                } else {
                    tteVar2.b(md6.M0(2131746984, null), false);
                    return;
                }
            }
            return;
        }
        kuc kucVar2 = kuc.c;
        kuc kucVar3 = kuc.e;
        if (i != 2) {
            if (i != 3 || this.Z == null) {
                return;
            }
            kuc kucVar4 = this.J.type;
            if (kucVar4 == kucVar3 || kucVar4 == kucVar2) {
                this.j0.setVisibility(0);
                this.Z.setVisibility(this.q1 != null ? 8 : 0);
                return;
            } else {
                this.j0.setVisibility(8);
                this.Z.setVisibility(8);
                return;
            }
        }
        hse hseVar2 = this.Y;
        if (hseVar2 != null) {
            vtc vtcVar = this.J;
            if (vtcVar == null || (!vtcVar.selfie_required && (kucVar = vtcVar.type) != kucVar3 && kucVar != kucVar2)) {
                z = false;
            }
            kuc kucVar5 = vtcVar.type;
            if (kucVar5 == kuc.h || kucVar5 == kuc.f) {
                hseVar2.a(md6.M0(2131747042, null), md6.M0(2131747041, null), z);
            } else {
                hseVar2.a(md6.M0(2131747100, null), md6.M0(2131747099, null), z);
            }
            this.Y.setVisibility(this.p1 != null ? 8 : 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x05a7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x05d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f1(Context context) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        this.c1 = new HashMap();
        byte b = 1;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        mse mseVar = new mse(context);
        this.t0 = mseVar;
        int i2 = eve.V6;
        fwe.Z(mseVar, context, R.drawable.greydivider_top, i2);
        this.t0.setPadding(0, pm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, f2i.o(-1, -2));
        b1(true);
        vtc vtcVar = this.J;
        byte b2 = 4;
        vtc vtcVar2 = this.I;
        byte b3 = 3;
        ave aveVar = null;
        if (vtcVar != null) {
            bh5 bh5Var = new bh5(context);
            this.n0 = bh5Var;
            if (this.z0) {
                bh5Var.setText(md6.M0(2131747108, null));
            } else {
                bh5Var.setText(md6.M0(2131747007, null));
            }
            bh5 bh5Var2 = this.n0;
            i = eve.X5;
            fwe.h(i, null, bh5Var2);
            this.g0.addView(this.n0, f2i.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, f2i.o(-1, -2));
            hse hseVar = new hse(context);
            this.Y = hseVar;
            km9 L0 = eve.L0(true);
            bwe M = fwe.M(i);
            int i3 = eve.c6;
            bwe M2 = fwe.M(i3);
            hseVar.setBackground(L0);
            fwe.j(hseVar, L0, M, M2, null);
            this.g0.addView(this.Y, f2i.o(-1, -2));
            this.Y.setOnClickListener(new a38(this, b));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, f2i.o(-1, -2));
            boolean z = this.J.selfie_required;
            hse hseVar2 = new hse(context);
            this.Z = hseVar2;
            km9 L02 = eve.L0(true);
            bwe M3 = fwe.M(i);
            bwe M4 = fwe.M(i3);
            hseVar2.setBackground(L02);
            fwe.j(hseVar2, L02, M3, M4, null);
            this.Z.a(md6.M0(2131747004, null), md6.M0(2131747003, null), z);
            this.g0.addView(this.Z, f2i.o(-1, -2));
            this.Z.setOnClickListener(new a38(this, b3));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, f2i.o(-1, -2));
                hse hseVar3 = new hse(context);
                this.a0 = hseVar3;
                km9 L03 = eve.L0(true);
                bwe M5 = fwe.M(i);
                bwe M6 = fwe.M(i3);
                hseVar3.setBackground(L03);
                fwe.j(hseVar3, L03, M5, M6, null);
                this.a0.a(md6.M0(2131746995, null), md6.M0(2131746994, null), vtcVar2.translation_required);
                this.g0.addView(this.a0, f2i.o(-1, -2));
                this.a0.setOnClickListener(new a38(this, b2));
            }
            mse mseVar2 = new mse(context);
            this.r0 = mseVar2;
            fwe.Z(mseVar2, context, R.drawable.greydivider, i2);
            this.r0.setText(md6.M0(2131747021, null));
            this.g0.addView(this.r0, f2i.o(-1, -2));
            if (this.J.translation_required) {
                bh5 bh5Var3 = new bh5(context);
                this.n0 = bh5Var3;
                bh5Var3.setText(md6.M0(2131746987, null));
                fwe.h(i, null, this.n0);
                this.g0.addView(this.n0, f2i.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, f2i.o(-1, -2));
                tte tteVar = new tte(context);
                this.b0 = tteVar;
                km9 L04 = eve.L0(true);
                bwe M7 = fwe.M(i);
                bwe M8 = fwe.M(i3);
                tteVar.setBackground(L04);
                fwe.j(tteVar, L04, M7, M8, null);
                this.g0.addView(this.b0, f2i.o(-1, -2));
                this.b0.setOnClickListener(new a38(this, (byte) 5));
                mse mseVar3 = new mse(context);
                this.s0 = mseVar3;
                fwe.Z(mseVar3, context, R.drawable.greydivider, i2);
                if (this.c != 0) {
                    String M0 = md6.M0(2131747135, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    kuc kucVar = this.J.type;
                    if (kucVar == kuc.h) {
                        String M02 = md6.M0(2131747145, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (kucVar == kuc.f) {
                        String M03 = md6.M0(2131747148, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (kucVar == kuc.e) {
                        String M04 = md6.M0(2131747150, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (kucVar == kuc.c) {
                        String M05 = md6.M0(2131747151, null);
                        this.E1 = M05;
                        str4 = M05;
                    } else {
                        this.E1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap = this.B1;
                String str5 = str4;
                if (hashMap != null) {
                    String str6 = (String) hashMap.get("translation_all");
                    str5 = str4;
                    if (str6 != null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) this.E1);
                        spannableStringBuilder.setSpan(new to4(eve.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, f2i.o(-1, -2));
            }
        } else {
            tte tteVar2 = new tte(context);
            this.v0 = tteVar2;
            km9 L05 = eve.L0(true);
            int i4 = eve.X5;
            bwe M9 = fwe.M(i4);
            bwe M10 = fwe.M(eve.c6);
            tteVar2.setBackground(L05);
            fwe.j(tteVar2, L05, M9, M10, null);
            this.v0.b(md6.M0(2131747002, null), false);
            this.g0.addView(this.v0, f2i.o(-1, -2));
            this.v0.setOnClickListener(new a38(this, (byte) 6));
            mse mseVar4 = new mse(context);
            this.r0 = mseVar4;
            fwe.Z(mseVar4, context, R.drawable.greydivider, i2);
            this.r0.setText(md6.M0(2131747001, null));
            this.g0.addView(this.r0, f2i.o(-1, -2));
            i = i4;
        }
        bh5 bh5Var4 = new bh5(context);
        this.n0 = bh5Var4;
        if (this.z0) {
            bh5Var4.setText(md6.M0(2131747110, null));
        } else {
            bh5Var4.setText(md6.M0(2131747024, null));
        }
        fwe.h(i, null, this.n0);
        this.g0.addView(this.n0, f2i.o(-1, -2));
        int i5 = 7;
        int i6 = this.J != null ? 9 : 7;
        this.c0 = new EditTextBoldCursor[i6];
        int i7 = 0;
        while (true) {
            HashMap hashMap2 = this.w1;
            if (i7 >= i6) {
                uba ubaVar = new uba(context, (s98) null);
                this.q0 = ubaVar;
                this.g0.addView(ubaVar, f2i.o(-1, -2));
                bh5 bh5Var5 = new bh5(context);
                this.n0 = bh5Var5;
                fwe.h(eve.X5, null, bh5Var5);
                this.g0.addView(this.n0, f2i.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i8 = 0;
                for (int i9 = 3; i8 < i9; i9 = 3) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.e0[i8] = editTextBoldCursor;
                    k38 k38Var = new k38(context, editTextBoldCursor, (byte) 2);
                    k38Var.setWillNotDraw(false);
                    this.g0.addView(k38Var, f2i.o(-1, 64));
                    int i10 = eve.X5;
                    fwe.h(i10, null, k38Var);
                    if (i8 == 2) {
                        View view = new View(context);
                        this.X = view;
                        fwe.h(i10, null, view);
                        this.g0.addView(this.X, f2i.o(-1, 6));
                    }
                    this.e0[i8].setTag(Integer.valueOf(i8));
                    this.e0[i8].setSupportRtlHint(true);
                    this.e0[i8].setTextSize(1, 16.0f);
                    fwe.A(this.e0[i8], eve.B6, null);
                    EditTextBoldCursor editTextBoldCursor2 = this.e0[i8];
                    int i11 = eve.A6;
                    fwe.X(editTextBoldCursor2, i11, null);
                    fwe.z(this.e0[i8], eve.F6, null);
                    this.e0[i8].setTransformHintToHeader(true);
                    this.e0[i8].setBackgroundDrawable(null);
                    fwe.v(this.e0[i8], i11, null);
                    this.e0[i8].setCursorSize(pm.M(20.0f));
                    this.e0[i8].setCursorWidth(1.5f);
                    fwe.F(this.e0[i8], eve.e6, eve.f6, eve.j7, null);
                    this.e0[i8].setInputType(16385);
                    this.e0[i8].setImeOptions(268435461);
                    if (i8 == 0) {
                        str = "first_name_native";
                    } else if (i8 == 1) {
                        str = "middle_name_native";
                    } else if (i8 == 2) {
                        str = "last_name_native";
                    } else {
                        i8++;
                    }
                    U1(hashMap2, this.e0[i8], str);
                    EditTextBoldCursor editTextBoldCursor3 = this.e0[i8];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    byte b4 = 2;
                    if (i8 == 0 || i8 == 2 || i8 == 1) {
                        this.e0[i8].addTextChangedListener(new m38(this, editTextBoldCursor, str, b4));
                    }
                    this.e0[i8].setPadding(0, 0, 0, 0);
                    this.e0[i8].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var.addView(this.e0[i8], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i8].setOnEditorActionListener(new d38(this, (byte) 2));
                    i8++;
                }
                mse mseVar5 = new mse(context);
                this.u0 = mseVar5;
                this.g0.addView(mseVar5, f2i.o(-1, -2));
                long j = this.c;
                ytc ytcVar = this.M;
                if (((j == 0 && this.J != null) || this.L == null || this.z0) && ytcVar == null) {
                    fwe.Z(this.u0, context, R.drawable.greydivider_bottom, eve.V6);
                } else {
                    if (ytcVar != null) {
                        S0(ytcVar.files);
                        jtc jtcVar = ytcVar.front_side;
                        if (jtcVar instanceof ktc) {
                            R0((ktc) jtcVar, 2);
                        }
                        jtc jtcVar2 = ytcVar.reverse_side;
                        if (jtcVar2 instanceof ktc) {
                            R0((ktc) jtcVar2, 3);
                        }
                        jtc jtcVar3 = ytcVar.selfie;
                        if (jtcVar3 instanceof ktc) {
                            R0((ktc) jtcVar3, 1);
                        }
                        U0(ytcVar.translation);
                    }
                    tte tteVar3 = new tte(context);
                    fwe.X(tteVar3.getTextView(), eve.j7, null);
                    km9 L06 = eve.L0(true);
                    bwe M11 = fwe.M(eve.X5);
                    bwe M12 = fwe.M(eve.c6);
                    tteVar3.setBackground(L06);
                    fwe.j(tteVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        tteVar3.b(md6.M0(2131747119, null), false);
                    } else {
                        tteVar3.b(md6.M0(2131747124, null), false);
                    }
                    this.g0.addView(tteVar3, f2i.o(-1, -2));
                    tteVar3.setOnClickListener(new a38(this, (byte) 2));
                    mse mseVar6 = this.u0;
                    int i12 = eve.V6;
                    fwe.Z(mseVar6, context, R.drawable.greydivider, i12);
                    uba ubaVar2 = new uba(context, (s98) null);
                    this.p0 = ubaVar2;
                    fwe.Z(ubaVar2, context, R.drawable.greydivider_bottom, i12);
                    this.g0.addView(this.p0, f2i.o(-1, -2));
                }
                b2();
                Z0(false);
                return;
            }
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            this.c0[i7] = editTextBoldCursor4;
            k38 k38Var2 = new k38(context, editTextBoldCursor4, b);
            k38Var2.setWillNotDraw(false);
            this.g0.addView(k38Var2, f2i.o(-1, 64));
            int i13 = eve.X5;
            fwe.h(i13, aveVar, k38Var2);
            if (i7 == i6 - 1) {
                View view2 = new View(context);
                this.W = view2;
                fwe.h(i13, aveVar, view2);
                this.g0.addView(this.W, f2i.o(-1, 6));
            }
            if (this.z0 && this.J != null && i7 < i5) {
                k38Var2.setVisibility(8);
                View view3 = this.W;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            this.c0[i7].setTag(Integer.valueOf(i7));
            this.c0[i7].setSupportRtlHint(true);
            this.c0[i7].setTextSize(1, 16.0f);
            fwe.A(this.c0[i7], eve.B6, null);
            EditTextBoldCursor editTextBoldCursor5 = this.c0[i7];
            int i14 = eve.A6;
            fwe.X(editTextBoldCursor5, i14, null);
            fwe.z(this.c0[i7], eve.F6, null);
            this.c0[i7].setTransformHintToHeader(true);
            this.c0[i7].setBackgroundDrawable(null);
            fwe.v(this.c0[i7], i14, null);
            this.c0[i7].setCursorSize(pm.M(20.0f));
            this.c0[i7].setCursorWidth(1.5f);
            fwe.F(this.c0[i7], eve.e6, eve.f6, eve.j7, null);
            if (i7 == 5 || i7 == 6) {
                this.c0[i7].setOnTouchListener(new c38(this, (byte) 0));
                this.c0[i7].setInputType(0);
            } else if (i7 == 3 || i7 == 8) {
                this.c0[i7].setOnTouchListener(new h8(this, context, (byte) 6));
                this.c0[i7].setInputType(0);
                this.c0[i7].setFocusable(false);
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i7 == 4) {
                    editTextBoldCursorArr[i7].setOnTouchListener(new c38(this, b));
                    this.c0[i7].setInputType(0);
                    this.c0[i7].setFocusable(false);
                } else {
                    editTextBoldCursorArr[i7].setInputType(16385);
                    this.c0[i7].setImeOptions(268435461);
                }
            }
            HashMap hashMap3 = this.x1;
            switch (i7) {
                case 0:
                    boolean z2 = vtcVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                    if (z2) {
                        editTextBoldCursorArr2[i7].setHintText(md6.M0(2131747033, null));
                    } else {
                        editTextBoldCursorArr2[i7].setHintText(md6.M0(2131747036, null));
                    }
                    str2 = "first_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6 = this.c0[i7];
                    editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
                    if (i7 != 0 || i7 == 2 || i7 == 1) {
                        this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    } else {
                        this.c0[i7].addTextChangedListener(new n38(this, editTextBoldCursor4, str2, hashMap2));
                    }
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
                case 1:
                    boolean z3 = vtcVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                    if (z3) {
                        editTextBoldCursorArr3[i7].setHintText(md6.M0(2131747037, null));
                    } else {
                        editTextBoldCursorArr3[i7].setHintText(md6.M0(2131747039, null));
                    }
                    str2 = "middle_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62 = this.c0[i7];
                    editTextBoldCursor62.setSelection(editTextBoldCursor62.length());
                    if (i7 != 0) {
                        break;
                    }
                    this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
                case 2:
                    boolean z4 = vtcVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                    if (z4) {
                        editTextBoldCursorArr4[i7].setHintText(md6.M0(2131746988, null));
                    } else {
                        editTextBoldCursorArr4[i7].setHintText(md6.M0(2131746990, null));
                    }
                    str2 = "last_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622 = this.c0[i7];
                    editTextBoldCursor622.setSelection(editTextBoldCursor622.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
                case 3:
                    this.c0[i7].setHintText(md6.M0(2131747129, null));
                    str2 = "birth_date";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222 = this.c0[i7];
                    editTextBoldCursor6222.setSelection(editTextBoldCursor6222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
                case 4:
                    this.c0[i7].setHintText(md6.M0(2131747098, null));
                    str2 = "gender";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222 = this.c0[i7];
                    editTextBoldCursor62222.setSelection(editTextBoldCursor62222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
                case 5:
                    this.c0[i7].setHintText(md6.M0(2131747128, null));
                    str2 = "country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222 = this.c0[i7];
                    editTextBoldCursor622222.setSelection(editTextBoldCursor622222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
                case 6:
                    this.c0[i7].setHintText(md6.M0(2131747006, null));
                    str2 = "residence_country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222222 = this.c0[i7];
                    editTextBoldCursor6222222.setSelection(editTextBoldCursor6222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
                case 7:
                    this.c0[i7].setHintText(md6.M0(2131747109, null));
                    str3 = "document_no";
                    String str7 = str3;
                    hashMap2 = hashMap3;
                    str2 = str7;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222222 = this.c0[i7];
                    editTextBoldCursor62222222.setSelection(editTextBoldCursor62222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
                case 8:
                    this.c0[i7].setHintText(md6.M0(2131747102, null));
                    str3 = "expiry_date";
                    String str72 = str3;
                    hashMap2 = hashMap3;
                    str2 = str72;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222222 = this.c0[i7];
                    editTextBoldCursor622222222.setSelection(editTextBoldCursor622222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new m38(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((md6.a0 ? 5 : 3) | 16);
                    k38Var2.addView(this.c0[i7], f2i.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new d38(this, b));
                    break;
            }
            i7++;
            i5 = 7;
            aveVar = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(Context context) {
        vtc vtcVar;
        ArrayList arrayList;
        boolean z;
        i48 i48Var = this;
        Context context2 = context;
        i48Var.actionBar.setTitle(md6.M0(2131743588, null));
        i48Var.actionBar.y().a(1, R.drawable.msg_info);
        bh5 bh5Var = new bh5(context2);
        i48Var.n0 = bh5Var;
        bh5Var.setText(md6.M0(2131747011, null));
        bh5 bh5Var2 = i48Var.n0;
        int i = eve.X5;
        fwe.h(i, null, bh5Var2);
        i48Var.g0.addView(i48Var.n0, f2i.o(-1, -2));
        uba ubaVar = new uba(context2, (s98) null);
        i48Var.p0 = ubaVar;
        int i2 = eve.V6;
        fwe.Z(ubaVar, context2, R.drawable.greydivider, i2);
        i48Var.g0.addView(i48Var.p0, f2i.o(-1, -2));
        tte tteVar = new tte(context2);
        i48Var.B0 = tteVar;
        km9 L0 = eve.L0(true);
        bwe M = fwe.M(i);
        int i3 = eve.c6;
        bwe M2 = fwe.M(i3);
        tteVar.setBackground(L0);
        fwe.j(tteVar, L0, M, M2, null);
        i48Var.B0.b(md6.M0(2131747028, null), true);
        i48Var.g0.addView(i48Var.B0, f2i.o(-1, -2));
        i48Var.B0.setOnClickListener(new a38(i48Var, (byte) 9));
        tte tteVar2 = new tte(context2);
        i48Var.C0 = tteVar2;
        fwe.X(tteVar2.getTextView(), eve.j7, null);
        fwe.R(i48Var.C0, eve.L0(true), fwe.M(i), fwe.M(i3), null);
        i48Var.C0.b(md6.M0(2131743585, null), false);
        i48Var.g0.addView(i48Var.C0, f2i.o(-1, -2));
        i48Var.C0.setOnClickListener(new a38(i48Var, (byte) 13));
        uba ubaVar2 = new uba(context2, (s98) null);
        i48Var.D0 = ubaVar2;
        fwe.Z(ubaVar2, context2, R.drawable.greydivider_bottom, i2);
        i48Var.g0.addView(i48Var.D0, f2i.o(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context2);
        i48Var.E0 = linearLayout;
        linearLayout.setOrientation(1);
        i48Var.E0.setGravity(17);
        fwe.Z(i48Var.E0, context2, R.drawable.greydivider_bottom, i2);
        boolean S1 = pm.S1();
        LinearLayout linearLayout2 = i48Var.g0;
        LinearLayout linearLayout3 = i48Var.E0;
        if (S1) {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, pm.M(528.0f) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        } else {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, pm.q.y - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        }
        ImageView imageView = new ImageView(context2);
        i48Var.F0 = imageView;
        imageView.setImageResource(R.drawable.no_passport);
        fwe.s(i48Var.F0, eve.lj, null, PorterDuff.Mode.MULTIPLY);
        i48Var.E0.addView(i48Var.F0, f2i.o(-2, -2));
        TextView textView = new TextView(context2);
        i48Var.G0 = textView;
        int i4 = eve.t6;
        fwe.X(textView, i4, null);
        i48Var.G0.setGravity(17);
        i48Var.G0.setTextSize(1, 15.0f);
        i48Var.G0.setTypeface(pm.o());
        i48Var.G0.setText(md6.M0(2131747029, null));
        TextView i5 = dja.i(i48Var.E0, i48Var.G0, f2i.t(-2, -2, 17, 0, 16, 0, 0), context2);
        i48Var.H0 = i5;
        fwe.X(i5, i4, null);
        i48Var.H0.setGravity(17);
        i48Var.H0.setTextSize(1, 14.0f);
        i48Var.H0.setPadding(pm.M(20.0f), 0, pm.M(20.0f), 0);
        i48Var.H0.setText(md6.M0(2131747027, null));
        TextView i6 = dja.i(i48Var.E0, i48Var.H0, f2i.t(-2, -2, 17, 0, 14, 0, 0), context2);
        i48Var.I0 = i6;
        int i7 = eve.k6;
        fwe.X(i6, i7, null);
        i48Var.I0.setPadding(pm.M(12.0f), pm.M(4.0f), pm.M(12.0f), pm.M(4.0f));
        fwe.R(i48Var.I0, eve.d0(im2.p(eve.v0(null, i7, false), 32), 7, -1), null, fwe.g(i7, 32), null);
        i48Var.I0.setGravity(17);
        i48Var.I0.setTextSize(1, 15.0f);
        i48Var.I0.setTypeface(pm.o());
        i48Var.I0.setGravity(17);
        i48Var.I0.setText(md6.M0(2131747028, null).toUpperCase());
        i48Var.E0.addView(i48Var.I0, f2i.t(-2, 30, 17, 0, 12, 0, 0));
        i48Var.I0.setOnClickListener(new a38(i48Var, (byte) 14));
        int size = i48Var.H.values.size();
        int i8 = 0;
        while (i8 < size) {
            ytc ytcVar = i48Var.H.values.get(i8);
            if (w1(ytcVar.type)) {
                arrayList = new ArrayList();
                vtc vtcVar2 = new vtc();
                vtcVar2.type = ytcVar.type;
                vtcVar2.selfie_required = true;
                vtcVar2.translation_required = true;
                arrayList.add(vtcVar2);
                vtcVar = new vtc();
                vtcVar.type = kuc.r;
            } else if (v1(ytcVar.type)) {
                arrayList = new ArrayList();
                vtc vtcVar3 = new vtc();
                vtcVar3.type = ytcVar.type;
                vtcVar3.translation_required = true;
                arrayList.add(vtcVar3);
                vtcVar = new vtc();
                vtcVar.type = kuc.a;
            } else {
                vtc vtcVar4 = new vtc();
                vtcVar4.type = ytcVar.type;
                vtcVar = vtcVar4;
                arrayList = null;
                z = false;
                i48Var.T0(context2, vtcVar, arrayList, z, i8 != size + (-1));
                i8++;
                i48Var = this;
                context2 = context;
            }
            z = true;
            i48Var.T0(context2, vtcVar, arrayList, z, i8 != size + (-1));
            i8++;
            i48Var = this;
            context2 = context;
        }
        c2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m8));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.w8));
        arrayList.add(new hwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new hwe((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X6));
            i2++;
        }
        Iterator it = this.r1.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new hwe((g48) ((Map.Entry) it.next()).getValue(), TLObject.FLAG_28, new Class[]{g48.class}, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
        }
        int i3 = eve.X5;
        arrayList.add(new hwe(this.g0, TLObject.FLAG_28, new Class[]{hse.class}, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.g0, TLObject.FLAG_28, new Class[]{tte.class}, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        arrayList.add(new hwe(this.g0, TLObject.FLAG_28, new Class[]{h48.class}, (Paint) null, (Drawable[]) null, (gwe) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new hwe((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
                arrayList.add(new hwe(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.F6));
                arrayList.add(new hwe(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e6));
                arrayList.add(new hwe(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f6));
                arrayList.add(new hwe(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.j7));
                i4++;
            }
        } else {
            arrayList.add(new hwe((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
            arrayList.add(new hwe((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.B6));
            arrayList.add(new hwe((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.F6));
            arrayList.add(new hwe((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e6));
            arrayList.add(new hwe((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f6));
            arrayList.add(new hwe((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new hwe((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
                arrayList.add(new hwe(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.F6));
                arrayList.add(new hwe(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.e6));
                arrayList.add(new hwe(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.f6));
                arrayList.add(new hwe(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.j7));
                i++;
            }
        }
        arrayList.add(new hwe(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.b6));
        arrayList.add(new hwe(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.ai));
        arrayList.add(new hwe(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(md6.M0(2131747020, null));
        this.c1 = new HashMap();
        byte b = 3;
        byte b2 = 1;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.Y0.add(0, split[2]);
                this.Z0.put(split[2], split[0]);
                this.a1.put(split[0], split[2]);
                if (split.length > 3) {
                    this.b1.put(split[0], split[3]);
                }
                this.c1.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        Collections.sort(this.Y0, new wa((byte) 9));
        String str3 = yhf.h(this.currentAccount).f().phone;
        tte tteVar = new tte(context);
        fwe.X(tteVar.getTextView(), eve.k6, null);
        km9 L0 = eve.L0(true);
        int i = eve.X5;
        bwe M = fwe.M(i);
        bwe M2 = fwe.M(eve.c6);
        tteVar.setBackground(L0);
        fwe.j(tteVar, L0, M, M2, null);
        tteVar.b(md6.a0("PassportPhoneUseSame", null, 2131747016, x98.g().f("+" + str3)), false);
        this.g0.addView(tteVar, f2i.o(-1, -2));
        tteVar.setOnClickListener(new a38(this, (byte) 16));
        mse mseVar = new mse(context);
        this.r0 = mseVar;
        fwe.Z(mseVar, context, R.drawable.greydivider_bottom, eve.V6);
        this.r0.setText(md6.M0(2131747014, null));
        this.g0.addView(this.r0, f2i.o(-1, -2));
        bh5 bh5Var = new bh5(context);
        this.n0 = bh5Var;
        bh5Var.setText(md6.M0(2131747017, null));
        fwe.h(i, null, this.n0);
        this.g0.addView(this.n0, f2i.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new th5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = s98.j(context, 0);
                this.g0.addView(frameLayout, f2i.o(-1, 50));
                fwe.h(eve.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, f2i.o(-1, 50));
                fwe.h(eve.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            fwe.D(this.c0[i2], eve.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = eve.A6;
            fwe.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            fwe.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(pm.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new c38(this, b));
                this.c0[i2].setText(md6.M0(2131752057, null));
                this.c0[i2].setInputType(0);
                this.c0[i2].setFocusable(false);
            } else {
                editTextBoldCursorArr2[i2].setInputType(3);
                EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr3[i2].setImeOptions(268435462);
                } else {
                    editTextBoldCursorArr3[i2].setImeOptions(268435461);
                }
            }
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i2];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            if (i2 == 1) {
                TextView textView = new TextView(context);
                this.A0 = textView;
                textView.setText("+");
                fwe.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, f2i.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(pm.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], f2i.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new v38(this, b2));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(md6.M0(2131746904, null));
                    frameLayout.addView(this.c0[i2], f2i.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new lj2(this, b));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, pm.M(6.0f));
                    this.c0[i2].setGravity(md6.a0 ? 5 : 3);
                    frameLayout.addView(this.c0[i2], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new d38(this, (byte) 6));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new z6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                fwe.h(eve.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            mse mseVar2 = new mse(context);
            this.r0 = mseVar2;
            fwe.Z(mseVar2, context, R.drawable.greydivider_bottom, eve.V6);
            this.r0.setText(md6.M0(2131747018, null));
            this.g0.addView(this.r0, f2i.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        mse mseVar22 = new mse(context);
        this.r0 = mseVar22;
        fwe.Z(mseVar22, context, R.drawable.greydivider_bottom, eve.V6);
        this.r0.setText(md6.M0(2131747018, null));
        this.g0.addView(this.r0, f2i.o(-1, -2));
    }

    public final byte[] j1(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32 || bArr2 == null || bArr2.length != 32) {
            return null;
        }
        byte[] bArr3 = new byte[32];
        System.arraycopy(this.i1, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(this.i1, 32, bArr4, 0, 16);
        byte[] bArr5 = new byte[32];
        System.arraycopy(this.g1, 0, bArr5, 0, 32);
        Utilities.b(bArr5, bArr3, bArr4, 0, 32, 0, 0);
        if (!a1(bArr5, null)) {
            return null;
        }
        byte[] s = Utilities.s(bArr5, bArr2);
        byte[] bArr6 = new byte[32];
        System.arraycopy(s, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(s, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(bArr, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        return bArr8;
    }

    public final void k1(final vtc vtcVar, final vtc vtcVar2, final ArrayList arrayList, final boolean z, final b38 b38Var, final e38 e38Var, final boolean z2) {
        if (vtcVar == null) {
            return;
        }
        iwd iwdVar = new iwd();
        if (!z2 || vtcVar2 == null) {
            if (z) {
                iwdVar.types.add(vtcVar.type);
            }
            if (vtcVar2 != null) {
                iwdVar.types.add(vtcVar2.type);
            }
        } else {
            iwdVar.types.add(vtcVar2.type);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(iwdVar, new RequestDelegate() { // from class: j38
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, bvb bvbVar) {
                pm.h3(new p97(i48.this, bvbVar, e38Var, z2, vtcVar2, vtcVar, z, arrayList, b38Var));
            }
        });
    }

    public final ll2 l1(byte[] bArr) {
        byte[] r1 = r1();
        int nextInt = Utilities.b.nextInt(jq7.l3) + 32;
        while ((bArr.length + nextInt) % 16 != 0) {
            nextInt++;
        }
        byte[] bArr2 = new byte[nextInt];
        Utilities.b.nextBytes(bArr2);
        bArr2[0] = (byte) nextInt;
        int length = nextInt + bArr.length;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr2, 0, bArr3, 0, nextInt);
        System.arraycopy(bArr, 0, bArr3, nextInt, bArr.length);
        byte[] o = Utilities.o(length, bArr3, 0);
        byte[] s = Utilities.s(r1, o);
        byte[] bArr4 = new byte[32];
        System.arraycopy(s, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(s, 32, bArr5, 0, 16);
        Utilities.b(bArr3, bArr4, bArr5, 0, length, 0, 1);
        byte[] bArr6 = new byte[32];
        System.arraycopy(this.i1, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(this.i1, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(this.g1, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        byte[] s2 = Utilities.s(bArr8, o);
        byte[] bArr9 = new byte[32];
        System.arraycopy(s2, 0, bArr9, 0, 32);
        byte[] bArr10 = new byte[16];
        System.arraycopy(s2, 32, bArr10, 0, 16);
        byte[] bArr11 = new byte[32];
        System.arraycopy(r1, 0, bArr11, 0, 32);
        Utilities.b(bArr11, bArr9, bArr10, 0, 32, 0, 1);
        ll2 ll2Var = new ll2((byte) 12, false);
        ll2Var.d = bArr3;
        ll2Var.b = bArr11;
        ll2Var.e = o;
        ll2Var.c = r1;
        ll2Var.f = new dy9(bArr4, bArr5);
        return ll2Var;
    }

    public final void m1(Bundle bundle, dhd dhdVar, boolean z) {
        bundle.putString("phoneHash", dhdVar.phone_code_hash);
        lgd lgdVar = dhdVar.next_type;
        if (lgdVar == lgd.a) {
            bundle.putInt("nextType", 4);
        } else if (lgdVar == lgd.b) {
            bundle.putInt("nextType", 3);
        } else if (lgdVar == lgd.e) {
            bundle.putInt("nextType", 2);
        }
        int i = dhdVar.timeout;
        if (i == 0) {
            i = 60;
            dhdVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        rgd rgdVar = dhdVar.type;
        if (rgdVar instanceof tgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", dhdVar.type.length);
            V1(bundle, 2, z);
        } else if (rgdVar instanceof wgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", ((wgd) dhdVar.type).pattern);
            V1(bundle, 1, z);
        } else if (rgdVar instanceof ahd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", dhdVar.type.length);
            V1(bundle, 0, z);
        }
    }

    public final String n1() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i >= editTextBoldCursorArr.length) {
                break;
            }
            sb.append((CharSequence) editTextBoldCursorArr[i].getText());
            sb.append(",");
            i++;
        }
        if (this.e0 != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i2 >= editTextBoldCursorArr2.length) {
                    break;
                }
                sb.append((CharSequence) editTextBoldCursorArr2[i2].getText());
                sb.append(",");
                i2++;
            }
        }
        ArrayList arrayList = this.m1;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append(((cy9) arrayList.get(i3)).b.id);
        }
        cy9 cy9Var = this.p1;
        if (cy9Var != null) {
            sb.append(cy9Var.b.id);
        }
        cy9 cy9Var2 = this.q1;
        if (cy9Var2 != null) {
            sb.append(cy9Var2.b.id);
        }
        cy9 cy9Var3 = this.n1;
        if (cy9Var3 != null) {
            sb.append(cy9Var3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((cy9) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                d1();
                f12 f12Var = this.V0;
                if (f12Var != null) {
                    f12Var.s1.F0(i, intent, this.U0);
                }
                this.U0 = null;
                return;
            }
            if (i == 1) {
                if (intent == null || intent.getData() == null) {
                    if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), md6.M0(2131743184, null), 0).show();
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    t6a t6aVar = new t6a();
                    t6aVar.a = intent.getData();
                    arrayList.add(t6aVar);
                    R1(arrayList);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        int i = this.b;
        if (i == 7) {
            if (z) {
                byte b = this.M1;
                mla[] mlaVarArr = this.N1;
                mlaVarArr[b].c(true);
                for (mla mlaVar : mlaVarArr) {
                    if (mlaVar != null) {
                        mlaVar.e();
                    }
                }
            }
        } else if (i == 0 || i == 5) {
            if (z) {
                V0(false);
            }
        } else if (i == 1 || i == 2) {
            return !W0(z);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        if (this.b == 3 && dialog == this.P1) {
            ArrayList arrayList = this.Q1;
            if (arrayList.isEmpty()) {
                return;
            }
            getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        jq7.f(this.currentAccount).b(this, jq7.W1);
        jq7.f(this.currentAccount).b(this, jq7.X1);
        jq7.f(this.currentAccount).b(this, jq7.r0);
        jq7.f(this.currentAccount).b(this, jq7.t0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jq7.f(this.currentAccount).n(this, jq7.W1);
        jq7.f(this.currentAccount).n(this, jq7.X1);
        jq7.f(this.currentAccount).n(this, jq7.r0);
        jq7.f(this.currentAccount).n(this, jq7.t0);
        int i = 0;
        V0(false);
        f12 f12Var = this.V0;
        if (f12Var != null) {
            f12Var.d();
            this.V0.C0();
        }
        if (this.b == 7) {
            while (true) {
                mla[] mlaVarArr = this.N1;
                if (i >= mlaVarArr.length) {
                    break;
                }
                mla mlaVar = mlaVarArr[i];
                if (mlaVar != null) {
                    mlaVar.e();
                }
                i++;
            }
            bf bfVar = this.O1;
            if (bfVar != null) {
                try {
                    bfVar.dismiss();
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        f12 f12Var = this.V0;
        if (f12Var != null) {
            f12Var.F0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        f12 f12Var;
        tte tteVar;
        int i2 = this.b;
        if ((i2 != 1 && i2 != 2) || (f12Var = this.V0) == null) {
            if (i2 == 3 && i == 6) {
                Z1(false, this.I1, this.J1, this.K1, this.L1);
                return;
            }
            return;
        }
        byte b = 0;
        if (i == 17) {
            f12Var.s1.l0(false);
            return;
        }
        if (i == 21) {
            if (getParentActivity() == null || iArr == null || iArr.length == 0 || iArr[0] == 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = md6.M0(R.string.AppName, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131746844, null);
            alertDialog$Builder.g(md6.M0(2131746832, null), new e38(this, b));
            alertDialog$Builder.j(md6.M0(2131747363, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Q1(0);
            return;
        }
        if (i != 22 || iArr == null || iArr.length <= 0 || iArr[0] != 0 || (tteVar = this.v0) == null) {
            return;
        }
        tteVar.callOnClick();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        super.onResume();
        f12 f12Var = this.V0;
        if (f12Var != null) {
            f12Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null) {
            byte b = 0;
            ViewGroup viewGroup = viewGroupArr[0];
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                this.c0[0].requestFocus();
                pm.J3(this.c0[0]);
                pm.i3(new b38(this, b), 200L);
            }
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.f0;
            boolean z = false;
            if (scrollView != null) {
                pm.z3(scrollView, eve.v0(null, eve.m8, false));
            }
            int i = this.b;
            boolean z2 = i == 2 || i == 1;
            int v0 = eve.v0(null, eve.e6, false);
            int v02 = eve.v0(null, eve.f6, false);
            int v03 = eve.v0(null, eve.j7, false);
            if (z2 && (v0 != this.R1 || v02 != this.S1 || v03 != this.T1)) {
                z = true;
            }
            a2(this.c0, z2, z);
            a2(this.e0, z2, z);
            if (z) {
                this.R1 = v0;
                this.S1 = v02;
                this.T1 = v03;
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            pm.h3(new b38(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.d0[0].getVisibility() == 0) {
                    this.c0[0].requestFocus();
                    pm.J3(this.c0[0]);
                }
                if (this.R0 == 2) {
                    M1(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 7) {
            if (z) {
                this.N1[this.M1].j();
                return;
            }
            return;
        }
        if (i == 4) {
            if (z) {
                this.c0[0].requestFocus();
                pm.J3(this.c0[0]);
                return;
            }
            return;
        }
        if (i == 6) {
            if (z) {
                this.c0[0].requestFocus();
                pm.J3(this.c0[0]);
                return;
            }
            return;
        }
        if (i == 2 || i == 1) {
            d1();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        this.U0 = bundle.getString("path");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.U0;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final ytc t1(vtc vtcVar, boolean z) {
        String[] strArr;
        if (vtcVar == null) {
            return null;
        }
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            ytc ytcVar = this.H.values.get(i);
            if (vtcVar.type == ytcVar.type) {
                if (z) {
                    if (vtcVar.selfie_required && !(ytcVar.selfie instanceof ktc)) {
                        return null;
                    }
                    if (vtcVar.translation_required && ytcVar.translation.isEmpty()) {
                        return null;
                    }
                    if (v1(vtcVar.type) && ytcVar.files.isEmpty()) {
                        return null;
                    }
                    if (w1(vtcVar.type) && !(ytcVar.front_side instanceof ktc)) {
                        return null;
                    }
                    kuc kucVar = vtcVar.type;
                    if ((kucVar == kuc.c || kucVar == kuc.e) && !(ytcVar.reverse_side instanceof ktc)) {
                        return null;
                    }
                    if (kucVar == kuc.r) {
                        strArr = vtcVar.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                    } else if (kucVar == kuc.a) {
                        strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                    }
                    try {
                        itc itcVar = ytcVar.data;
                        JSONObject jSONObject = new JSONObject(i1(itcVar.data, j1(itcVar.secret, itcVar.data_hash), ytcVar.data.data_hash));
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            if (!jSONObject.has(strArr[i2]) || TextUtils.isEmpty(jSONObject.getString(strArr[i2]))) {
                                return null;
                            }
                        }
                    } catch (Throwable unused) {
                        return null;
                    }
                }
                return ytcVar;
            }
        }
        return null;
    }

    public final boolean u1(kuc kucVar) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type == kucVar) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ void x1(cy9 cy9Var, int i, g48 g48Var, String str) {
        String str2 = cy9Var.c;
        this.r1.remove(cy9Var);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(g48Var);
        } else if (i == 4) {
            this.o1.remove(cy9Var);
            this.l0.removeView(g48Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(g48Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(g48Var);
        } else {
            this.m1.remove(cy9Var);
            this.h0.removeView(g48Var);
        }
        HashMap hashMap = this.B1;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.C1;
        if (hashMap2 != null) {
            hashMap2.remove(str);
        }
        e2(i);
        if (str2 != null) {
            HashMap hashMap3 = this.s1;
            if (hashMap3.remove(str2) != null) {
                if (hashMap3.isEmpty()) {
                    this.P.setEnabled(true);
                    this.P.setAlpha(1.0f);
                }
                sc4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final /* synthetic */ void y1() {
        iwd iwdVar = new iwd();
        for (int i = 0; i < this.H.values.size(); i++) {
            iwdVar.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(iwdVar, new f38(this, (byte) 2));
    }

    public final /* synthetic */ void z1() {
        i4h.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(yhf.h(this.currentAccount).d()));
    }

    public i48(int i, wdd wddVar, oed oedVar, vtc vtcVar, ytc ytcVar, vtc vtcVar2, ytc ytcVar2, HashMap hashMap, HashMap hashMap2) {
        super(null);
        this.s = "";
        this.w = "";
        this.y = new int[3];
        this.o0 = new ArrayList();
        this.x0 = new boolean[3];
        this.y0 = true;
        this.Y0 = new ArrayList();
        this.Z0 = new HashMap();
        this.a1 = new HashMap();
        this.b1 = new HashMap();
        this.m1 = new ArrayList();
        this.o1 = new ArrayList();
        this.r1 = new HashMap();
        this.s1 = new HashMap();
        this.t1 = new HashMap();
        this.u1 = new HashMap();
        this.v1 = new HashMap();
        this.y1 = new HashMap();
        this.z1 = new HashMap();
        this.C1 = new HashMap();
        this.H1 = new o38(this);
        this.b = i;
        this.H = wddVar;
        this.I = vtcVar;
        if (vtcVar != null) {
            this.y0 = vtcVar.native_names;
        }
        this.L = ytcVar;
        this.J = vtcVar2;
        this.M = ytcVar2;
        this.N = oedVar;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new mla[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        byte b = 5;
        if (i == 5) {
            if (yhf.h(this.currentAccount).n0 != null && yhf.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = yhf.h(this.currentAccount).n0;
                this.T0 = yhf.h(this.currentAccount).o0;
            }
            oed oedVar2 = this.N;
            if (oedVar2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.l0(oedVar2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (yda.e0 == null) {
                a7e a7eVar = new a7e();
                a7eVar.hash = yda.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(a7eVar, new gf1(b));
            }
        }
    }
}
