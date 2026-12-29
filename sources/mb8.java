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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class mb8 extends e implements ax7 {
    public TextView A0;
    public HashMap A1;
    public nke B0;
    public HashMap B1;
    public nke C0;
    public final HashMap C1;
    public tma D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public l01 F1;
    public TextView G0;
    public boolean G1;
    public r5d H;
    public TextView H0;
    public final ra8 H1;
    public final upc I;
    public TextView I0;
    public String I1;
    public upc J;
    public h64 J0;
    public kv7 J1;
    public ArrayList K;
    public fje K0;
    public kf4 K1;
    public final xpc L;
    public fje L0;
    public l01 L1;
    public final xpc M;
    public ImageView M0;
    public byte M1;
    public j6d N;
    public TextView N0;
    public final axa[] N1;
    public y8d O;
    public TextView O0;
    public ze O1;
    public r7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public ty2 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public ty2 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public nke V;
    public w22 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public aje Y;
    public final ArrayList Y0;
    public aje Z;
    public final HashMap Z0;
    public String a;
    public aje a0;
    public final HashMap a1;
    public final int b;
    public nke b0;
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
    public mb8 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public bm5 n0;
    public n8a n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public tma p0;
    public n8a p1;
    public tma q0;
    public n8a q1;
    public final String r;
    public fje r0;
    public final HashMap r1;
    public String s;
    public fje s0;
    public final HashMap s1;
    public fje t0;
    public final HashMap t1;
    public fje u0;
    public final HashMap u1;
    public nke v0;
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
    public mb8(int i, long j, String str, String str2, String str3, String str4, String str5, r5d r5dVar, j6d j6dVar) {
        this(i, r5dVar, j6dVar, (upc) null, (xpc) null, (upc) null, (xpc) null, (HashMap) null, (HashMap) null);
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
        if (i != 0 || r5dVar.errors.isEmpty()) {
            return;
        }
        try {
            Collections.sort(r5dVar.errors, new b27(this));
            int size = r5dVar.errors.size();
            int i3 = 0;
            while (i3 < size) {
                ypc ypcVar = r5dVar.errors.get(i3);
                byte[] bArr = null;
                if (ypcVar instanceof dqc) {
                    dqc dqcVar = (dqc) ypcVar;
                    q1 = q1(dqcVar.type);
                    str6 = dqcVar.text;
                    bArr = dqcVar.file_hash;
                    str7 = null;
                    str8 = "front";
                } else if (ypcVar instanceof eqc) {
                    eqc eqcVar = (eqc) ypcVar;
                    q1 = q1(eqcVar.type);
                    str6 = eqcVar.text;
                    bArr = eqcVar.file_hash;
                    str7 = null;
                    str8 = "reverse";
                } else if (ypcVar instanceof fqc) {
                    fqc fqcVar = (fqc) ypcVar;
                    q1 = q1(fqcVar.type);
                    str6 = fqcVar.text;
                    bArr = fqcVar.file_hash;
                    str7 = null;
                    str8 = "selfie";
                } else {
                    if (ypcVar instanceof gqc) {
                        gqc gqcVar = (gqc) ypcVar;
                        q1 = q1(gqcVar.type);
                        str6 = gqcVar.text;
                        bArr = gqcVar.file_hash;
                        str7 = null;
                    } else if (ypcVar instanceof hqc) {
                        hqc hqcVar = (hqc) ypcVar;
                        q1 = q1(hqcVar.type);
                        str6 = hqcVar.text;
                        str7 = null;
                    } else {
                        if (ypcVar instanceof bqc) {
                            bqc bqcVar = (bqc) ypcVar;
                            q1 = q1(bqcVar.type);
                            str6 = bqcVar.text;
                            bArr = bqcVar.file_hash;
                            str7 = null;
                        } else if (ypcVar instanceof cqc) {
                            cqc cqcVar = (cqc) ypcVar;
                            q1 = q1(cqcVar.type);
                            str6 = cqcVar.text;
                            str7 = null;
                        } else if (ypcVar instanceof zpc) {
                            zpc zpcVar = (zpc) ypcVar;
                            q1 = q1(zpcVar.type);
                            str6 = zpcVar.text;
                            bArr = zpcVar.hash;
                            str7 = null;
                            str8 = "error_all";
                        } else {
                            if (ypcVar instanceof aqc) {
                                aqc aqcVar = (aqc) ypcVar;
                                int i4 = 0;
                                while (i4 < r5dVar.values.size()) {
                                    hpc hpcVar = r5dVar.values.get(i4).data;
                                    if (hpcVar == null || !Arrays.equals(hpcVar.data_hash, aqcVar.data_hash)) {
                                        i4++;
                                        size = size;
                                    } else {
                                        q1 = q1(aqcVar.type);
                                        str6 = aqcVar.text;
                                        String str9 = aqcVar.field;
                                        bArr = aqcVar.data_hash;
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
        if (i % ex7.d4 != 239) {
            return false;
        }
        return l == null || Utilities.g(Utilities.o((long) bArr.length, bArr, 0)) == l.longValue();
    }

    public static void a2(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    ane.l(editTextBoldCursor, 30, yle.A6, null);
                    if (z) {
                        ane.l(editTextBoldCursor, 34, yle.B6, null);
                        ane.l(editTextBoldCursor, 35, yle.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            ane.F(editTextBoldCursor, yle.e6, yle.f6, yle.j7, null);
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

    public static String o1(n8a n8aVar) {
        byte[] bArr;
        if (n8aVar == null) {
            return "";
        }
        jpc jpcVar = n8aVar.b;
        if (jpcVar != null && (bArr = jpcVar.file_hash) != null) {
            return Base64.encodeToString(bArr, 2);
        }
        byte[] bArr2 = n8aVar.f;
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

    public static String q1(jqc jqcVar) {
        return jqcVar == jqc.r ? "personal_details" : jqcVar == jqc.h ? "passport" : jqcVar == jqc.f ? "internal_passport" : jqcVar == jqc.c ? "driver_license" : jqcVar == jqc.e ? "identity_card" : jqcVar == jqc.y ? "utility_bill" : jqcVar == jqc.a ? "address" : jqcVar == jqc.b ? "bank_statement" : jqcVar == jqc.w ? "rental_agreement" : jqcVar == jqc.x ? "temporary_registration" : jqcVar == jqc.n ? "passport_registration" : jqcVar == jqc.d ? "email" : jqcVar == jqc.s ? "phone" : "";
    }

    public static byte[] r1() {
        byte[] bArr = new byte[32];
        Utilities.b.nextBytes(bArr);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            i += bArr[i2] & 255;
        }
        int i3 = i % ex7.d4;
        if (i3 != 239) {
            int i4 = ex7.O3 - i3;
            int nextInt = Utilities.b.nextInt(32);
            int i5 = (bArr[nextInt] & 255) + i4;
            if (i5 < 255) {
                i5 += ex7.d4;
            }
            bArr[nextInt] = (byte) (i5 % ex7.d4);
        }
        return bArr;
    }

    public static String s1(jqc jqcVar) {
        return jqcVar == jqc.h ? fj6.M0(2131754671, null) : jqcVar == jqc.c ? fj6.M0(2131754676, null) : jqcVar == jqc.e ? fj6.M0(2131754673, null) : jqcVar == jqc.y ? fj6.M0(2131754666, null) : jqcVar == jqc.b ? fj6.M0(2131754677, null) : jqcVar == jqc.w ? fj6.M0(2131754668, null) : jqcVar == jqc.f ? fj6.M0(2131754672, null) : jqcVar == jqc.n ? fj6.M0(2131754670, null) : jqcVar == jqc.x ? fj6.M0(2131754667, null) : jqcVar == jqc.s ? fj6.M0(2131754669, null) : jqcVar == jqc.d ? fj6.M0(2131754675, null) : "";
    }

    public static boolean v1(jqc jqcVar) {
        return jqcVar == jqc.y || jqcVar == jqc.b || jqcVar == jqc.n || jqcVar == jqc.x || jqcVar == jqc.w;
    }

    public static boolean w1(jqc jqcVar) {
        return jqcVar == jqc.c || jqcVar == jqc.h || jqcVar == jqc.f || jqcVar == jqc.e;
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new cnd((byte) 17), new ia8(this, (byte) 0), 10), this.classGuid);
            return;
        }
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        alertDialog$Builder.g(fj6.M0(2131745598, null), new ha8(this, (byte) 4));
        String M0 = fj6.M0(2131745599, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131745601, null);
        showDialog(zeVar);
    }

    public final void B1() {
        i6f i6fVar = new i6f(this.currentAccount, 0, this.N);
        i6fVar.b0 = true;
        presentFragment(i6fVar);
    }

    public final /* synthetic */ void C1(k8d k8dVar) {
        j6d j6dVar = this.N;
        j6dVar.email_unconfirmed_pattern = k8dVar.email_pattern;
        presentFragment(new i6f(this.currentAccount, 4, j6dVar));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        upc upcVar;
        upc upcVar2;
        upc upcVar3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            tpc tpcVar = this.H.required_types.get(i3);
            if (tpcVar instanceof upc) {
                upcVar = (upc) tpcVar;
            } else {
                if (tpcVar instanceof vpc) {
                    vpc vpcVar = (vpc) tpcVar;
                    if (vpcVar.types.isEmpty()) {
                        continue;
                    } else {
                        tpc tpcVar2 = vpcVar.types.get(0);
                        if (tpcVar2 instanceof upc) {
                            upc upcVar4 = (upc) tpcVar2;
                            int size2 = vpcVar.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    upcVar = upcVar4;
                                    break;
                                }
                                tpc tpcVar3 = vpcVar.types.get(i4);
                                if (tpcVar3 instanceof upc) {
                                    upc upcVar5 = (upc) tpcVar3;
                                    if (t1(upcVar5, true) != null) {
                                        upcVar = upcVar5;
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
            xpc t1 = t1(upcVar, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                lb8 lb8Var = (lb8) hashMap2.get(upcVar);
                if (lb8Var == null && (upcVar2 = (upc) hashMap.get(upcVar)) != null) {
                    lb8Var = (lb8) hashMap2.get(upcVar2);
                }
                nm.E3(lb8Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(upcVar.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                lb8 lb8Var2 = (lb8) hashMap2.get(upcVar);
                if (lb8Var2 == null && (upcVar3 = (upc) hashMap.get(upcVar)) != null) {
                    lb8Var2 = (lb8) hashMap2.get(upcVar3);
                }
                nm.E3(lb8Var2);
                return;
            }
            boolean z = upcVar.selfie_required;
            boolean z2 = upcVar.translation_required;
            sa8 sa8Var = new sa8();
            sa8Var.a = t1;
            sa8Var.b = z;
            sa8Var.c = z2;
            arrayList2.add(sa8Var);
        }
        Y1(false, true);
        kmd kmdVar = new kmd();
        kmdVar.value_hashes = new ArrayList<>();
        kmdVar.bot_id = this.c;
        kmdVar.scope = this.h;
        String str = this.r;
        kmdVar.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            sa8 sa8Var2 = (sa8) arrayList2.get(i5);
            xpc xpcVar = sa8Var2.a;
            JSONObject jSONObject2 = new JSONObject();
            qpc qpcVar = xpcVar.plain_data;
            if (qpcVar == null) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    hpc hpcVar = xpcVar.data;
                    if (hpcVar != null) {
                        byte[] j1 = j1(hpcVar.secret, hpcVar.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(xpcVar.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (xpcVar.files.isEmpty()) {
                        i = size3;
                        i2 = i5;
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = xpcVar.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            jpc jpcVar = (jpc) xpcVar.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(jpcVar.secret, jpcVar.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(jpcVar.file_hash, 2));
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
                    ipc ipcVar = xpcVar.front_side;
                    if (ipcVar instanceof jpc) {
                        jpc jpcVar2 = (jpc) ipcVar;
                        byte[] j13 = j1(jpcVar2.secret, jpcVar2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(jpcVar2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    ipc ipcVar2 = xpcVar.reverse_side;
                    if (ipcVar2 instanceof jpc) {
                        jpc jpcVar3 = (jpc) ipcVar2;
                        byte[] j14 = j1(jpcVar3.secret, jpcVar3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(jpcVar3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (sa8Var2.b) {
                        ipc ipcVar3 = xpcVar.selfie;
                        if (ipcVar3 instanceof jpc) {
                            jpc jpcVar4 = (jpc) ipcVar3;
                            byte[] j15 = j1(jpcVar4.secret, jpcVar4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(jpcVar4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (sa8Var2.c && !xpcVar.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = xpcVar.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            jpc jpcVar5 = (jpc) xpcVar.translation.get(i8);
                            byte[] j16 = j1(jpcVar5.secret, jpcVar5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(jpcVar5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(xpcVar.type), jSONObject3);
                } catch (Exception unused4) {
                }
                iqc iqcVar = new iqc();
                iqcVar.type = xpcVar.type;
                iqcVar.hash = xpcVar.hash;
                kmdVar.value_hashes.add(iqcVar);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            } else if (qpcVar instanceof rpc) {
            } else if (qpcVar instanceof spc) {
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            iqc iqcVar2 = new iqc();
            iqcVar2.type = xpcVar.type;
            iqcVar2.hash = xpcVar.hash;
            kmdVar.value_hashes.add(iqcVar2);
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
        vn2 l1 = l1(nm.k1(jSONObject9.toString()));
        gpc gpcVar = new gpc();
        kmdVar.credentials = gpcVar;
        gpcVar.hash = (byte[]) l1.e;
        gpcVar.data = (byte[]) l1.d;
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", ""), 0)));
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, rSAPublicKey);
            kmdVar.credentials.secret = cipher.doFinal((byte[]) l1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            ug4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(kmdVar, new ia8(this, b)), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(String str, boolean z) {
        byte[] bArr;
        byte[] c;
        nkc nkcVar;
        snd sndVar = new snd();
        if (z) {
            c = this.S0;
        } else {
            if (!(this.N.current_algo instanceof okc)) {
                bArr = null;
                db8 db8Var = new db8(this, z, bArr, sndVar, str);
                j6d j6dVar = this.N;
                nkcVar = j6dVar.current_algo;
                if (nkcVar instanceof okc) {
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    tL_error.text = "PASSWORD_HASH_INVALID";
                    db8Var.run(null, tL_error);
                    return;
                }
                p5c d = i0i.d(bArr, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar);
                sndVar.password = d;
                if (d != null) {
                    ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(sndVar, db8Var, 10), this.classGuid);
                    return;
                } else {
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "ALGO_INVALID";
                    db8Var.run(null, tL_error2);
                    return;
                }
            }
            c = i0i.c(nm.k1(str), (okc) this.N.current_algo);
        }
        bArr = c;
        db8 db8Var2 = new db8(this, z, bArr, sndVar, str);
        j6d j6dVar2 = this.N;
        nkcVar = j6dVar2.current_algo;
        if (nkcVar instanceof okc) {
        }
    }

    public final /* synthetic */ void F1(n8a n8aVar, int i) {
        String str = n8aVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            n8a n8aVar2 = this.n1;
            if (n8aVar2 != null) {
                kb8 kb8Var = (kb8) hashMap.remove(n8aVar2);
                if (kb8Var != null) {
                    this.k0.removeView(kb8Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            n8a n8aVar3 = this.p1;
            if (n8aVar3 != null) {
                kb8 kb8Var2 = (kb8) hashMap.remove(n8aVar3);
                if (kb8Var2 != null) {
                    this.i0.removeView(kb8Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            n8a n8aVar4 = this.q1;
            if (n8aVar4 != null) {
                kb8 kb8Var3 = (kb8) hashMap.remove(n8aVar4);
                if (kb8Var3 != null) {
                    this.j0.removeView(kb8Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, n8aVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        pg4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(n8aVar, i);
        e2(i);
    }

    public final /* synthetic */ void G1(TLRPC.TL_error tL_error, String str, l01 l01Var, TLObject tLObject, epd epdVar) {
        if (tL_error != null) {
            qk.c0(this.currentAccount, tL_error, this, epdVar, str);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str);
        mb8 mb8Var = new mb8(7, this.H, this.N, this.I, (xpc) null, (upc) null, (xpc) null, hashMap, (HashMap) null);
        mb8Var.currentAccount = this.currentAccount;
        mb8Var.i1 = this.i1;
        mb8Var.g1 = this.g1;
        mb8Var.F1 = l01Var;
        mb8Var.O = (y8d) tLObject;
        presentFragment(mb8Var, true);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new ia8(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        ze zeVar = this.O1;
        if (zeVar == null) {
            return;
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        this.O1 = null;
    }

    public final void J1() {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.O1 != null) {
            return;
        }
        ze zeVar = new ze(3, null, getParentActivity());
        this.O1 = zeVar;
        zeVar.m0 = false;
        zeVar.show();
    }

    public final void K1(View view) {
        if (view == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        nm.E3(view);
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
        nm.E3(this.c0[0]);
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
        Utilities.e.b(new kz6((Object) this, z, (Object) obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jqc jqcVar = jqc.s;
        if (u1(jqcVar)) {
            arrayList.add(fj6.M0(2131754669, null));
            arrayList2.add(jqcVar);
        }
        jqc jqcVar2 = jqc.d;
        if (u1(jqcVar2)) {
            arrayList.add(fj6.M0(2131754675, null));
            arrayList2.add(jqcVar2);
        }
        jqc jqcVar3 = jqc.r;
        if (u1(jqcVar3)) {
            arrayList.add(fj6.M0(2131754674, null));
            arrayList2.add(jqcVar3);
        }
        jqc jqcVar4 = jqc.h;
        if (u1(jqcVar4)) {
            arrayList.add(fj6.M0(2131754671, null));
            arrayList2.add(jqcVar4);
        }
        jqc jqcVar5 = jqc.f;
        if (u1(jqcVar5)) {
            arrayList.add(fj6.M0(2131754672, null));
            arrayList2.add(jqcVar5);
        }
        jqc jqcVar6 = jqc.n;
        if (u1(jqcVar6)) {
            arrayList.add(fj6.M0(2131754670, null));
            arrayList2.add(jqcVar6);
        }
        jqc jqcVar7 = jqc.x;
        if (u1(jqcVar7)) {
            arrayList.add(fj6.M0(2131754667, null));
            arrayList2.add(jqcVar7);
        }
        jqc jqcVar8 = jqc.e;
        if (u1(jqcVar8)) {
            arrayList.add(fj6.M0(2131754673, null));
            arrayList2.add(jqcVar8);
        }
        jqc jqcVar9 = jqc.c;
        if (u1(jqcVar9)) {
            arrayList.add(fj6.M0(2131754676, null));
            arrayList2.add(jqcVar9);
        }
        jqc jqcVar10 = jqc.a;
        if (u1(jqcVar10)) {
            arrayList.add(fj6.M0(2131754678, null));
            arrayList2.add(jqcVar10);
        }
        jqc jqcVar11 = jqc.y;
        if (u1(jqcVar11)) {
            arrayList.add(fj6.M0(2131754666, null));
            arrayList2.add(jqcVar11);
        }
        jqc jqcVar12 = jqc.b;
        if (u1(jqcVar12)) {
            arrayList.add(fj6.M0(2131754677, null));
            arrayList2.add(jqcVar12);
        }
        jqc jqcVar13 = jqc.w;
        if (u1(jqcVar13)) {
            arrayList.add(fj6.M0(2131754668, null));
            arrayList2.add(jqcVar13);
        }
        if (getParentActivity() == null || arrayList.isEmpty()) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131747028, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new zi((Object) this, arrayList2, (byte) 7));
        showDialog(zeVar);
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
            X1(fj6.M0(R.string.AppName, null), fj6.a0("PassportUploadMaxReached", null, 2131746983, fj6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        w22 w22Var = this.V0;
        byte b2 = this.W0;
        w22Var.b3 = b2 == 1;
        if (b2 != 0) {
            if (b2 == 4) {
                size = this.o1.size();
            }
            w22Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.V0.v0();
            showDialog(this.V0);
        }
        size = arrayList.size();
        i = 20 - size;
        w22Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.V0.v0();
        showDialog(this.V0);
    }

    public final void P1(upc upcVar, upc upcVar2, ArrayList arrayList, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        int size = arrayList != null ? arrayList.size() : 0;
        jqc jqcVar = upcVar.type;
        jqc jqcVar2 = upcVar2 != null ? upcVar2.type : null;
        int i = jqcVar == jqc.r ? 1 : jqcVar == jqc.a ? 2 : jqcVar == jqc.s ? 3 : jqcVar == jqc.d ? 4 : -1;
        if (i != -1) {
            HashMap hashMap3 = this.y1;
            HashMap hashMap4 = !z ? (HashMap) hashMap3.get(q1(jqcVar)) : null;
            HashMap hashMap5 = (HashMap) hashMap3.get(q1(jqcVar2));
            xpc t1 = t1(upcVar, false);
            xpc t12 = t1(upcVar2, false);
            HashMap hashMap6 = hashMap4;
            r5d r5dVar = this.H;
            int i2 = i;
            j6d j6dVar = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(upcVar);
            if (upcVar2 != null) {
                hashMap = hashMap5;
                hashMap2 = (HashMap) hashMap7.get(upcVar2);
            } else {
                hashMap = hashMap5;
                hashMap2 = null;
            }
            mb8 mb8Var = new mb8(i2, r5dVar, j6dVar, upcVar, t1, upcVar2, t12, hashMap8, hashMap2);
            mb8Var.F1 = new l01(this, jqcVar, z, size);
            mb8Var.currentAccount = this.currentAccount;
            mb8Var.i1 = this.i1;
            mb8Var.g1 = this.g1;
            mb8Var.c = this.c;
            mb8Var.A1 = hashMap6;
            mb8Var.z0 = z;
            mb8Var.B1 = hashMap;
            mb8Var.K = arrayList;
            if (i2 == 4) {
                mb8Var.h1 = this.h1;
            }
            presentFragment(mb8Var);
        }
    }

    public final void Q0(final n8a n8aVar, final int i) {
        String M0;
        String str;
        String v;
        byte b = 4;
        if (i == 1) {
            this.n1 = n8aVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(n8aVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = n8aVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = n8aVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(n8aVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final kb8 kb8Var = new kb8(this, getParentActivity());
        kb8Var.setTag(n8aVar);
        qw9 L0 = yle.L0(true);
        wme M = ane.M(yle.X5);
        wme M2 = ane.M(yle.c6);
        kb8Var.setBackground(L0);
        ane.j(kb8Var, L0, M, M2, null);
        this.r1.put(n8aVar, kb8Var);
        String o1 = o1(n8aVar);
        if (i == 1) {
            M0 = fj6.M0(2131746995, null);
            this.k0.addView(kb8Var, euh.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = fj6.M0(2131753901, null);
            this.l0.addView(kb8Var, euh.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            jqc jqcVar = this.J.type;
            M0 = (jqcVar == jqc.h || jqcVar == jqc.f) ? fj6.M0(2131747042, null) : fj6.M0(2131747100, null);
            this.i0.addView(kb8Var, euh.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = fj6.M0(2131747004, null);
            this.j0.addView(kb8Var, euh.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = fj6.M0(2131753901, null);
            this.h0.addView(kb8Var, euh.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = kb8Var.b;
        if (hashMap == null || (v = (String) hashMap.get(str)) == null) {
            v = fj6.v(n8aVar.b.date);
        } else {
            ane.X(textView, yle.j7, null);
            this.C1.put(str, "");
        }
        kb8Var.a.setText(M0);
        textView.setText(v);
        cg0 cg0Var = kb8Var.c;
        cg0Var.getClass();
        au5 au5Var = new au5();
        au5Var.h = n8aVar;
        cg0Var.l(au5Var, "48_48", null, null, null, null, 0, null);
        kb8Var.f = n8aVar;
        kb8Var.a(false);
        kb8Var.setOnClickListener(new jb(this, i, b));
        final String str2 = str;
        kb8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: ja8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                final mb8 mb8Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mb8Var.getParentActivity());
                final byte b2 = i;
                ze zeVar = alertDialog$Builder.a;
                if (b2 == 1) {
                    zeVar.X = fj6.M0(2131747114, null);
                } else {
                    zeVar.X = fj6.M0(2131747116, null);
                }
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                zeVar.V = fj6.M0(R.string.AppName, null);
                String M02 = fj6.M0(2131747363, null);
                final kb8 kb8Var2 = kb8Var;
                final n8a n8aVar2 = n8aVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new re() { // from class: la8
                    @Override // re
                    public final void u(ze zeVar2, int i2) {
                        mb8Var.x1(n8aVar2, b2, kb8Var2, str3);
                    }
                });
                mb8Var.showDialog(zeVar);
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
                File r0 = nm.r0(null, false);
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
                ug4.g(e, true);
            }
        }
    }

    public final void R0(jpc jpcVar, int i) {
        byte[] bArr = jpcVar.secret;
        byte[] bArr2 = jpcVar.file_hash;
        byte[] s = Utilities.s(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(s, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(s, 32, bArr4, 0, 16);
        Q0(new n8a(new o8a(bArr3, bArr4), jpcVar, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && this.I.type == jqc.r) {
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
        Utilities.e.b(new pz6(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ipc ipcVar = (ipc) arrayList.get(i);
            if (ipcVar instanceof jpc) {
                R0((jpc) ipcVar, 0);
            }
        }
    }

    public final void S1(upc upcVar) {
        if (upcVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (upcVar.type == this.H.values.get(i).type) {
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
    public final lb8 T0(Context context, upc upcVar, ArrayList arrayList, boolean z, boolean z2) {
        String M0;
        String str;
        String str2;
        String str3;
        upc upcVar2;
        String str4;
        upc upcVar3;
        String str5;
        xpc t1;
        String M02;
        int size = arrayList != null ? arrayList.size() : 0;
        lb8 lb8Var = new lb8(context);
        int i = this.b;
        int i2 = i == 8 ? 21 : 51;
        TextView textView = new TextView(context);
        lb8Var.a = textView;
        upc upcVar4 = null;
        ane.X(textView, yle.A6, null);
        nu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((fj6.a0 ? 5 : 3) | 16);
        boolean z3 = fj6.a0;
        lb8Var.addView(textView, euh.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? i2 : 21, 10.0f, z3 ? 21 : i2, 0.0f));
        TextView textView2 = new TextView(context);
        lb8Var.b = textView2;
        ane.X(textView2, yle.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(fj6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z4 = fj6.a0;
        lb8Var.addView(textView2, euh.d(-2, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i2 : 21, 35.0f, z4 ? 21 : i2, 0.0f));
        ImageView imageView = new ImageView(context);
        lb8Var.c = imageView;
        ane.s(imageView, yle.vi, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageResource(R.drawable.sticker_added);
        lb8Var.addView(imageView, euh.d(-2, -2.0f, (fj6.a0 ? 3 : 5) | 48, 21.0f, 25.0f, 21.0f, 0.0f));
        qw9 L0 = yle.L0(true);
        wme M = ane.M(yle.X5);
        wme M2 = ane.M(yle.c6);
        lb8Var.setBackground(L0);
        ane.j(lb8Var, L0, M, M2, null);
        jqc jqcVar = upcVar.type;
        if (jqcVar == jqc.r) {
            if (arrayList == null || arrayList.isEmpty()) {
                M02 = fj6.M0(2131747023, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M02 = s1(((upc) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M02 = fj6.a0("PassportTwoDocuments", null, 2131746986, s1(((upc) arrayList.get(0)).type), s1(((upc) arrayList.get(1)).type));
                    }
                }
                M02 = fj6.M0(2131747097, null);
            }
            lb8Var.a(M02, !z2);
        } else if (jqcVar == jqc.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                M0 = fj6.M0(2131747134, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M0 = s1(((upc) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M0 = fj6.a0("PassportTwoDocuments", null, 2131746986, s1(((upc) arrayList.get(0)).type), s1(((upc) arrayList.get(1)).type));
                    }
                }
                M0 = fj6.M0(2131747005, null);
            }
            lb8Var.a(M0, !z2);
        } else if (jqcVar == jqc.s) {
            lb8Var.a(fj6.M0(2131747020, null), !z2);
        } else if (jqcVar == jqc.d) {
            lb8Var.a(fj6.M0(2131747107, null), !z2);
        }
        LinearLayout linearLayout = this.g0;
        if (i == 8) {
            linearLayout.addView(lb8Var, linearLayout.getChildCount() - 5, euh.o(-1, -2));
        } else {
            linearLayout.addView(lb8Var, euh.o(-1, -2));
        }
        lb8Var.setOnClickListener(new f93(this, upcVar, arrayList, z));
        this.u1.put(upcVar, lb8Var);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.t1;
        hashMap2.put(upcVar, hashMap);
        xpc t12 = t1(upcVar, false);
        if (t12 != null) {
            qpc qpcVar = t12.plain_data;
            if (qpcVar instanceof rpc) {
                str = ((rpc) qpcVar).email;
            } else if (qpcVar instanceof spc) {
                str = ((spc) qpcVar).phone;
            } else {
                hpc hpcVar = t12.data;
                if (hpcVar != null) {
                    str2 = i1(hpcVar.data, j1(hpcVar.secret, hpcVar.data_hash), t12.data.data_hash);
                    str = null;
                    if (arrayList != null || arrayList.isEmpty()) {
                        str3 = str;
                        upcVar2 = upcVar;
                        str4 = str2;
                        upcVar3 = null;
                        str5 = null;
                    } else {
                        int size2 = arrayList.size();
                        int i3 = 0;
                        boolean z5 = false;
                        String str6 = null;
                        while (i3 < size2) {
                            upc upcVar5 = (upc) arrayList.get(i3);
                            hashMap2.put(upcVar5, new HashMap());
                            this.v1.put(upcVar5, upcVar);
                            String str7 = str;
                            if (!z5 && (t1 = t1(upcVar5, false)) != null) {
                                hpc hpcVar2 = t1.data;
                                if (hpcVar2 != null) {
                                    str6 = i1(hpcVar2.data, j1(hpcVar2.secret, hpcVar2.data_hash), t1.data.data_hash);
                                }
                                upcVar4 = upcVar5;
                                z5 = true;
                            }
                            i3++;
                            str = str7;
                        }
                        str3 = str;
                        if (upcVar4 == null) {
                            upcVar4 = (upc) arrayList.get(0);
                        }
                        upcVar2 = upcVar;
                        str4 = str2;
                        str5 = str6;
                        upcVar3 = upcVar4;
                    }
                    W1(upcVar2, str3, str4, upcVar3, str5, z, size);
                    return lb8Var;
                }
            }
            str2 = null;
            if (arrayList != null) {
            }
            str3 = str;
            upcVar2 = upcVar;
            str4 = str2;
            upcVar3 = null;
            str5 = null;
            W1(upcVar2, str3, str4, upcVar3, str5, z, size);
            return lb8Var;
        }
        str = null;
        str2 = null;
        if (arrayList != null) {
        }
        str3 = str;
        upcVar2 = upcVar;
        str4 = str2;
        upcVar3 = null;
        str5 = null;
        W1(upcVar2, str3, str4, upcVar3, str5, z, size);
        return lb8Var;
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
            ipc ipcVar = (ipc) arrayList.get(i);
            if (ipcVar instanceof jpc) {
                R0((jpc) ipcVar, 4);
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
                            editTextBoldCursor.setText(fj6.M0(2131747101, null));
                            break;
                        }
                    } else {
                        this.x = str2;
                        editTextBoldCursor.setText(fj6.M0(2131747040, null));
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
                    editTextBoldCursor.setText(fj6.M0(2131747026, null));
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
            f21.r(getParentActivity(), Uri.parse(str + "&tg_passport=success"), true, true);
        } else if (!this.j1 && (i == 5 || i == 0)) {
            f21.r(getParentActivity(), Uri.parse(str + "&tg_passport=cancel"), true, true);
        }
        this.k1 = true;
    }

    public final void V1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.P.setVisibility(8);
        }
        byte b = this.M1;
        axa[] axaVarArr = this.N1;
        axa axaVar = axaVarArr[b];
        axa axaVar2 = axaVarArr[i];
        this.M1 = i;
        byte b2 = 0;
        axaVar2.m(bundle, false);
        axaVar2.j();
        if (!z) {
            axaVar2.setTranslationX(0.0f);
            axaVar2.setVisibility(0);
            if (axaVar != axaVar2) {
                axaVar.setVisibility(8);
                return;
            }
            return;
        }
        Point point = nm.q;
        axaVar2.setTranslationX(point.x);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(axaVar, "translationX", -point.x), ObjectAnimator.ofFloat(axaVar2, "translationX", 0.0f));
        animatorSet.addListener(new wa8((Object) axaVar2, (View) axaVar, b2));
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
            alertDialog$Builder.j(fj6.M0(2131747112, null), new ha8(this, b));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            String M0 = fj6.M0(2131751328, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131747111, null);
            showDialog(zeVar);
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
    public final void W1(upc upcVar, String str, String str2, upc upcVar2, String str3, boolean z, int i) {
        boolean z2;
        lb8 lb8Var;
        int i2;
        boolean z3;
        StringBuilder sb;
        jqc jqcVar;
        jqc jqcVar2;
        jqc jqcVar3;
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
        upc upcVar3;
        HashMap hashMap3;
        upc upcVar4;
        HashMap hashMap4;
        jqc jqcVar4;
        boolean z4;
        boolean z5;
        lb8 lb8Var2;
        String str6 = str2;
        jqc jqcVar5 = jqc.a;
        jqc jqcVar6 = jqc.r;
        jqc jqcVar7 = jqc.d;
        jqc jqcVar8 = jqc.s;
        lb8 lb8Var3 = (lb8) this.u1.get(upcVar);
        if (lb8Var3 != null) {
            z2 = true;
        } else {
            if (this.b != 8) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (upcVar2 != null) {
                arrayList.add(upcVar2);
            }
            View childAt = this.g0.getChildAt(r0.getChildCount() - 6);
            if (childAt instanceof lb8) {
                ((lb8) childAt).setNeedDivider(true);
            }
            z2 = true;
            lb8Var3 = T0(getParentActivity(), upcVar, arrayList, true, true);
            c2();
        }
        lb8 lb8Var4 = lb8Var3;
        HashMap hashMap5 = (HashMap) this.t1.get(upcVar);
        HashMap hashMap6 = upcVar2 != null ? (HashMap) this.t1.get(upcVar2) : null;
        xpc t1 = t1(upcVar, z2);
        xpc t12 = t1(upcVar2, z2);
        if (str6 == null || this.c1 != null) {
            lb8Var = lb8Var4;
            i2 = 2;
            this.c1 = null;
        } else {
            this.c1 = new HashMap();
            try {
                i2 = 2;
                try {
                    boolean z6 = z2;
                    try {
                        lb8Var = lb8Var4;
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
                            ug4.g(e, z2);
                            if (str == null) {
                            }
                            if (z) {
                            }
                            if (upcVar2 == null) {
                            }
                            if (hashMap3 != null) {
                            }
                            jqcVar4 = upcVar3.type;
                            if (jqcVar4 != jqcVar3) {
                            }
                            lb8Var2.setValue(sb2);
                            ane.X(lb8Var2.b, z5 ? yle.j7 : yle.t6, null);
                            lb8Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : upcVar4 != null) || (upcVar4 != null && t12 == null)) ? z3 : z4);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        lb8Var = lb8Var4;
                    }
                } catch (Exception e3) {
                    e = e3;
                    lb8Var = lb8Var4;
                }
            } catch (Exception e4) {
                e = e4;
                lb8Var = lb8Var4;
                i2 = 2;
            }
        }
        if (str == null) {
            jqc jqcVar9 = upcVar.type;
            if (jqcVar9 == jqcVar8) {
                sb2 = kh8.g().f("+".concat(str));
            } else if (jqcVar9 == jqcVar7) {
                sb2 = str;
            } else {
                jqcVar3 = jqcVar6;
                jqcVar = jqcVar7;
                jqcVar2 = jqcVar8;
                z3 = false;
                sb2 = null;
            }
            jqcVar3 = jqcVar6;
            jqcVar = jqcVar7;
            jqcVar2 = jqcVar8;
            z3 = false;
        } else {
            if (this.b == 8 || upcVar2 == null || (TextUtils.isEmpty(str3) && t12 == null)) {
                z3 = false;
                sb = null;
            } else {
                sb = new StringBuilder();
                if (i > 1) {
                    sb.append(s1(upcVar2.type));
                } else if (TextUtils.isEmpty(str3)) {
                    z3 = false;
                    sb.append(fj6.M0(2131747108, null));
                }
                z3 = false;
            }
            if (str6 == null && str3 == null) {
                jqcVar3 = jqcVar6;
                jqcVar = jqcVar7;
                jqcVar2 = jqcVar8;
            } else {
                if (hashMap5 == null) {
                    return;
                }
                hashMap5.clear();
                jqc jqcVar10 = upcVar.type;
                jqcVar = jqcVar7;
                jqcVar2 = jqcVar8;
                String str7 = "middle_name_native";
                if (jqcVar10 == jqcVar6) {
                    int i8 = this.b;
                    if (i8 != 0 || z) {
                        jqcVar3 = jqcVar6;
                        int i9 = i8 == 8 ? upcVar2 != null ? 8 : 8 : 8;
                        strArr2 = null;
                        if (i8 != 0 || (i8 == i9 && upcVar2 != null)) {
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
                                                        ug4.g(th, true);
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
                                                                                    sb4.append(fj6.M0(2131747040, null));
                                                                                } else if ("female".equals(string)) {
                                                                                    sb4.append(fj6.M0(2131747101, null));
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
                        jqcVar3 = jqcVar6;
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
                    jqcVar3 = jqcVar6;
                    if (jqcVar10 == jqcVar5) {
                        int i10 = this.b;
                        if (i10 != 0 || z) {
                            i3 = (i10 == 8 && upcVar2 == null) ? 6 : 6;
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
            upcVar3 = upcVar;
            hashMap3 = (HashMap) this.y1.get(q1(upcVar3.type));
        } else {
            upcVar3 = upcVar;
            hashMap3 = null;
        }
        if (upcVar2 == null) {
            upcVar4 = upcVar2;
            hashMap4 = (HashMap) this.y1.get(q1(upcVar4.type));
        } else {
            upcVar4 = upcVar2;
            hashMap4 = null;
        }
        if ((hashMap3 != null || hashMap3.size() <= 0) && (hashMap4 == null || hashMap4.size() <= 0)) {
            jqcVar4 = upcVar3.type;
            if (jqcVar4 != jqcVar3) {
                if (TextUtils.isEmpty(sb2)) {
                    if (upcVar4 == null) {
                        sb2 = fj6.M0(2131747022, null);
                    } else if (this.b == 8) {
                        sb2 = fj6.M0(2131747108, null);
                    } else if (i == 1) {
                        jqc jqcVar11 = upcVar4.type;
                        if (jqcVar11 == jqc.h) {
                            sb2 = fj6.M0(2131747092, null);
                        } else if (jqcVar11 == jqc.f) {
                            sb2 = fj6.M0(2131747093, null);
                        } else if (jqcVar11 == jqc.c) {
                            sb2 = fj6.M0(2131747095, null);
                        } else if (jqcVar11 == jqc.e) {
                            sb2 = fj6.M0(2131747094, null);
                        }
                    } else {
                        sb2 = fj6.M0(2131747096, null);
                    }
                    z5 = z3;
                    lb8Var2 = lb8Var;
                }
                z4 = true;
                z5 = z3;
                lb8Var2 = lb8Var;
            } else {
                if (jqcVar4 == jqcVar5) {
                    if (TextUtils.isEmpty(sb2)) {
                        if (upcVar4 == null) {
                            sb2 = fj6.M0(2131747131, null);
                        } else if (this.b == 8) {
                            sb2 = fj6.M0(2131747108, null);
                        } else {
                            z4 = true;
                            if (i == 1) {
                                jqc jqcVar12 = upcVar4.type;
                                if (jqcVar12 == jqc.w) {
                                    sb2 = fj6.M0(2131747157, null);
                                } else if (jqcVar12 == jqc.y) {
                                    sb2 = fj6.M0(2131747153, null);
                                } else if (jqcVar12 == jqc.n) {
                                    sb2 = fj6.M0(2131747143, null);
                                } else if (jqcVar12 == jqc.x) {
                                    sb2 = fj6.M0(2131747141, null);
                                } else if (jqcVar12 == jqc.b) {
                                    sb2 = fj6.M0(2131747155, null);
                                }
                            } else {
                                sb2 = fj6.M0(2131747132, null);
                            }
                        }
                        z5 = z3;
                        lb8Var2 = lb8Var;
                    }
                    z4 = true;
                } else {
                    z4 = true;
                    if (jqcVar4 == jqcVar2) {
                        if (TextUtils.isEmpty(sb2)) {
                            sb2 = fj6.M0(2131747019, null);
                        }
                    } else if (jqcVar4 == jqcVar && TextUtils.isEmpty(sb2)) {
                        sb2 = fj6.M0(2131747105, null);
                    }
                }
                z5 = z3;
                lb8Var2 = lb8Var;
            }
            lb8Var2.setValue(sb2);
            ane.X(lb8Var2.b, z5 ? yle.j7 : yle.t6, null);
            lb8Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : upcVar4 != null) || (upcVar4 != null && t12 == null)) ? z3 : z4);
        }
        sb2 = !z ? (String) this.z1.get(q1(upcVar3.type)) : null;
        if (sb2 == null) {
            sb2 = (String) this.z1.get(q1(upcVar4.type));
        }
        lb8Var2 = lb8Var;
        z5 = true;
        z4 = true;
        lb8Var2.setValue(sb2);
        ane.X(lb8Var2.b, z5 ? yle.j7 : yle.t6, null);
        lb8Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : upcVar4 != null) || (upcVar4 != null && t12 == null)) ? z3 : z4);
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
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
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
        upc upcVar = this.J;
        HashMap hashMap = this.C1;
        if (upcVar != null) {
            if (hashMap.containsKey("error_all") || hashMap.containsKey("error_document_all")) {
                K1(this.t0);
                return true;
            }
            nke nkeVar = this.V;
            HashMap hashMap2 = this.r1;
            if (nkeVar != null) {
                ArrayList arrayList = this.m1;
                if (arrayList.isEmpty()) {
                    K1(this.V);
                    return true;
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    n8a n8aVar = (n8a) arrayList.get(i);
                    if (hashMap.containsKey("files" + o1(n8aVar))) {
                        K1((View) hashMap2.get(n8aVar));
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
            jqc jqcVar = this.J.type;
            if ((jqcVar == jqc.e || jqcVar == jqc.c) && (view = this.Z) != null) {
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
                    n8a n8aVar2 = (n8a) arrayList2.get(i2);
                    if (hashMap.containsKey("translation" + o1(n8aVar2))) {
                        K1((View) hashMap2.get(n8aVar2));
                        return true;
                    }
                }
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                editTextBoldCursorArr = this.c0;
            } else {
                fje fjeVar = this.u0;
                editTextBoldCursorArr = (fjeVar == null || fjeVar.getVisibility() != 0) ? null : this.e0;
            }
            if (editTextBoldCursorArr != null) {
                int i4 = 0;
                while (i4 < editTextBoldCursorArr.length) {
                    boolean z2 = !TextUtils.isEmpty(editTextBoldCursorArr[i4].A0);
                    if (!hashMap.isEmpty()) {
                        jqc jqcVar2 = this.I.type;
                        String str = "country_code";
                        if (jqcVar2 != jqc.r) {
                            if (jqcVar2 == jqc.a) {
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
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<ty2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<ty2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<ty2, Float>) property3, 1.0f));
            } else {
                this.P.getContentView().setVisibility(0);
                this.P.setEnabled(true);
                AnimatorSet animatorSet3 = this.Q;
                ty2 ty2Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ty2Var, (Property<ty2, Float>) property4, 0.1f);
                ty2 ty2Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ty2Var2, (Property<ty2, Float>) property5, 0.1f);
                ty2 ty2Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ty2Var3, (Property<ty2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property6, 1.0f));
            }
            this.Q.addListener(new va8(this, z2, b2));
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
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.T, (Property<ty2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<ty2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<ty2, Float>) property9, 1.0f));
            } else {
                this.S.setVisibility(0);
                this.U.setEnabled(true);
                AnimatorSet animatorSet5 = this.Q;
                ty2 ty2Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ty2Var4, (Property<ty2, Float>) property10, 0.1f);
                ty2 ty2Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ty2Var5, (Property<ty2, Float>) property11, 0.1f);
                ty2 ty2Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ty2Var6, (Property<ty2, Float>) property12, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property12, 1.0f));
            }
            this.Q.addListener(new va8(this, z2, b));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str = (String) this.c1.get(this.w);
            String str2 = (String) apa.n().get(this.w);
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
                        ane.Z(this.q0, getParentActivity(), R.drawable.greydivider_bottom, yle.V6);
                        return;
                    } else {
                        ane.Z(this.q0, getParentActivity(), R.drawable.greydivider, yle.V6);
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
                ane.Z(this.q0, getParentActivity(), R.drawable.greydivider, yle.V6);
            }
            this.u0.setText(fj6.a0("PassportNativeInfo", null, 2131747030, str));
            String K0 = str2 != null ? fj6.K0("PassportLanguage_".concat(str2)) : null;
            bm5 bm5Var = this.n0;
            if (K0 != null) {
                bm5Var.setText(fj6.a0("PassportNativeHeaderLang", null, 2131747031, K0));
            } else {
                bm5Var.setText(fj6.M0(2131747032, null));
            }
            for (int i4 = 0; i4 < 3; i4++) {
                if (i4 == 0) {
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr3[i4].setHintText(fj6.M0(2131747036, null));
                    } else {
                        editTextBoldCursorArr3[i4].setHintText(fj6.a0("PassportNameCountry", null, 2131747034, str));
                    }
                } else if (i4 == 1) {
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr4[i4].setHintText(fj6.M0(2131747039, null));
                    } else {
                        editTextBoldCursorArr4[i4].setHintText(fj6.a0("PassportMidnameCountry", null, 2131747038, str));
                    }
                } else if (i4 == 2) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr5[i4].setHintText(fj6.M0(2131746990, null));
                    } else {
                        editTextBoldCursorArr5[i4].setHintText(fj6.a0("PassportSurnameCountry", null, 2131746989, str));
                    }
                }
            }
            if (z) {
                nm.h3(new ea8(this, b));
            }
        }
    }

    public final void Z1(boolean z, String str, kv7 kv7Var, kf4 kf4Var, l01 l01Var) {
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
                        alertDialog$Builder.a.V = fj6.M0(R.string.AppName, null);
                        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                        String M0 = fj6.M0(2131754228, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        this.P1 = showDialog(zeVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = kf4Var;
                    this.J1 = kv7Var;
                    this.L1 = l01Var;
                    return;
                }
            }
        }
        epd epdVar = new epd();
        epdVar.phone_number = str;
        tzb tzbVar = new tzb();
        epdVar.settings = tzbVar;
        tzbVar.allow_flashcall = z3 && z2;
        tzbVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (epdVar.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z4 = z21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (epdVar.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                tzb tzbVar2 = epdVar.settings;
                if (isEmpty) {
                    tzbVar2.unknown_number = true;
                    tzbVar2.current_number = false;
                } else {
                    tzbVar2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    tzb tzbVar3 = epdVar.settings;
                    if (!tzbVar3.current_number) {
                        tzbVar3.allow_flashcall = false;
                    }
                }
            } catch (Exception e) {
                epdVar.settings.allow_flashcall = false;
                ug4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(epdVar, new rv0((Object) this, str, (Object) l01Var, (Object) epdVar, (byte) 13), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.y7));
        hashSet.add(Integer.valueOf(yle.x7));
        hashSet.add(Integer.valueOf(yle.vi));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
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
                spannableStringBuilder.setSpan(new bt4(yle.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        upc upcVar = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (upcVar != null) {
            aVar.setTitle(s1(upcVar.type));
        } else {
            aVar.setTitle(fj6.M0(2131747024, null));
        }
        e2(2);
        e2(3);
        e2(1);
        e2(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String, ule] */
    /* JADX WARN: Type inference failed for: r9v42 */
    public final void c1(Context context) {
        long j;
        ?? r9;
        byte b;
        String str;
        byte b2;
        String str2;
        CharSequence charSequence;
        jqc jqcVar;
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
            ug4.g(e, true);
        }
        fje fjeVar = new fje(context);
        this.t0 = fjeVar;
        int i = yle.V6;
        ane.Z(fjeVar, context, R.drawable.greydivider_top, i);
        this.t0.setPadding(0, nm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, euh.o(-1, -2));
        b1(true);
        upc upcVar = this.J;
        if (upcVar != null) {
            jqc jqcVar2 = upcVar.type;
            jqc jqcVar3 = jqc.x;
            jqc jqcVar4 = jqc.n;
            j = 0;
            jqc jqcVar5 = jqc.y;
            jqc jqcVar6 = jqc.b;
            jqc jqcVar7 = jqc.w;
            if (jqcVar2 == jqcVar7) {
                this.actionBar.setTitle(fj6.M0(2131754668, null));
            } else if (jqcVar2 == jqcVar6) {
                this.actionBar.setTitle(fj6.M0(2131754677, null));
            } else if (jqcVar2 == jqcVar5) {
                this.actionBar.setTitle(fj6.M0(2131754666, null));
            } else if (jqcVar2 == jqcVar4) {
                this.actionBar.setTitle(fj6.M0(2131754670, null));
            } else if (jqcVar2 == jqcVar3) {
                this.actionBar.setTitle(fj6.M0(2131754667, null));
            }
            bm5 bm5Var = new bm5(context);
            this.n0 = bm5Var;
            bm5Var.setText(fj6.M0(2131747108, null));
            bm5 bm5Var2 = this.n0;
            int i2 = yle.X5;
            ane.h(i2, null, bm5Var2);
            this.g0.addView(this.n0, euh.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, euh.o(-1, -2));
            nke nkeVar = new nke(context);
            this.V = nkeVar;
            qw9 L0 = yle.L0(true);
            wme M = ane.M(i2);
            int i3 = yle.c6;
            wme M2 = ane.M(i3);
            nkeVar.setBackground(L0);
            ane.j(nkeVar, L0, M, M2, null);
            this.g0.addView(this.V, euh.o(-1, -2));
            this.V.setOnClickListener(new da8(this, (byte) 7));
            fje fjeVar2 = new fje(context);
            this.r0 = fjeVar2;
            ane.Z(fjeVar2, context, R.drawable.greydivider, i);
            if (this.c != 0) {
                String M0 = fj6.M0(2131747159, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                jqc jqcVar8 = this.J.type;
                if (jqcVar8 == jqcVar7) {
                    String M02 = fj6.M0(2131747157, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (jqcVar8 == jqcVar5) {
                    String M03 = fj6.M0(2131747153, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (jqcVar8 == jqcVar4) {
                    String M04 = fj6.M0(2131747143, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (jqcVar8 == jqcVar3) {
                    String M05 = fj6.M0(2131747141, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (jqcVar8 == jqcVar6) {
                    String M06 = fj6.M0(2131747155, null);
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
                jqcVar = jqcVar6;
                str3 = str2;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) this.D1);
                charSequence = "\n\n";
                jqcVar = jqcVar6;
                spannableStringBuilder.setSpan(new bt4(yle.j7, null), 0, str5.length(), 33);
                hashMap2.put("files_all", "");
                str3 = spannableStringBuilder;
            }
            this.r0.setText(str3);
            this.g0.addView(this.r0, euh.o(-1, -2));
            if (this.J.translation_required) {
                bm5 bm5Var3 = new bm5(context);
                this.n0 = bm5Var3;
                bm5Var3.setText(fj6.M0(2131746987, null));
                ane.h(i2, null, this.n0);
                this.g0.addView(this.n0, euh.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, euh.o(-1, -2));
                nke nkeVar2 = new nke(context);
                this.b0 = nkeVar2;
                qw9 L02 = yle.L0(true);
                wme M3 = ane.M(i2);
                wme M4 = ane.M(i3);
                nkeVar2.setBackground(L02);
                ane.j(nkeVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, euh.o(-1, -2));
                this.b0.setOnClickListener(new da8(this, (byte) 8));
                fje fjeVar3 = new fje(context);
                this.s0 = fjeVar3;
                ane.Z(fjeVar3, context, R.drawable.greydivider, i);
                if (this.c != 0) {
                    String M07 = fj6.M0(2131747135, null);
                    this.E1 = M07;
                    str4 = M07;
                } else {
                    jqc jqcVar9 = this.J.type;
                    if (jqcVar9 == jqcVar7) {
                        String M08 = fj6.M0(2131747140, null);
                        this.E1 = M08;
                        str4 = M08;
                    } else if (jqcVar9 == jqcVar5) {
                        String M09 = fj6.M0(2131747138, null);
                        this.E1 = M09;
                        str4 = M09;
                    } else if (jqcVar9 == jqcVar4) {
                        String M010 = fj6.M0(2131747137, null);
                        this.E1 = M010;
                        str4 = M010;
                    } else if (jqcVar9 == jqcVar3) {
                        String M011 = fj6.M0(2131747136, null);
                        this.E1 = M011;
                        str4 = M011;
                    } else if (jqcVar9 == jqcVar) {
                        String M012 = fj6.M0(2131747139, null);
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
                        spannableStringBuilder2.setSpan(new bt4(yle.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, euh.o(-1, -2));
            }
            r9 = 0;
        } else {
            j = 0;
            r9 = 0;
            this.actionBar.setTitle(fj6.M0(2131747134, null));
        }
        bm5 bm5Var4 = new bm5(context);
        this.n0 = bm5Var4;
        bm5Var4.setText(fj6.M0(2131747133, r9));
        ane.h(yle.X5, r9, this.n0);
        this.g0.addView(this.n0, euh.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        int i4 = 0;
        while (true) {
            b = 10;
            if (i4 >= 6) {
                break;
            }
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i4] = editTextBoldCursor;
            na8 na8Var = new na8(context, editTextBoldCursor, (byte) 0);
            na8Var.setWillNotDraw(false);
            this.g0.addView(na8Var, euh.o(-1, -2));
            int i5 = yle.X5;
            ane.h(i5, null, na8Var);
            if (i4 == 5) {
                View view = new View(context);
                this.W = view;
                ane.h(i5, null, view);
                this.g0.addView(this.W, euh.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                na8Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i4].setTag(Integer.valueOf(i4));
            this.c0[i4].setSupportRtlHint(true);
            this.c0[i4].setTextSize(1, 16.0f);
            ane.A(this.c0[i4], yle.B6, null);
            ane.z(this.c0[i4], yle.F6, null);
            this.c0[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i4];
            int i6 = yle.A6;
            ane.X(editTextBoldCursor2, i6, null);
            this.c0[i4].setBackgroundDrawable(null);
            ane.v(this.c0[i4], i6, null);
            this.c0[i4].setCursorSize(nm.M(20.0f));
            this.c0[i4].setCursorWidth(1.5f);
            ane.F(this.c0[i4], yle.e6, yle.f6, yle.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new fa8(this, (byte) 2));
                this.c0[i4].setInputType(0);
                this.c0[i4].setFocusable(false);
            } else {
                editTextBoldCursorArr[i4].setInputType(16385);
                this.c0[i4].setImeOptions(268435461);
            }
            byte b3 = 3;
            if (i4 == 0) {
                this.c0[i4].setHintText(fj6.M0(2131746992, null));
                str = "street_line1";
            } else if (i4 == 1) {
                this.c0[i4].setHintText(fj6.M0(2131746991, null));
                str = "street_line2";
            } else if (i4 == 2) {
                this.c0[i4].setHintText(fj6.M0(2131747012, null));
                str = "post_code";
            } else if (i4 == 3) {
                this.c0[i4].setHintText(fj6.M0(2131747127, null));
                str = "city";
            } else if (i4 == 4) {
                this.c0[i4].setHintText(fj6.M0(2131746993, null));
                str = "state";
            } else if (i4 == 5) {
                this.c0[i4].setHintText(fj6.M0(2131747126, null));
                str = "country_code";
            } else {
                i4++;
            }
            U1(this.w1, this.c0[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new oa8(this, editTextBoldCursor, str));
                b2 = 0;
                this.c0[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                b2 = 0;
                editTextBoldCursorArr2[i4].addTextChangedListener(new pa8(this, editTextBoldCursor, str, b2));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i4].setPadding(b2, b2, b2, b2);
            this.c0[i4].setGravity((fj6.a0 ? 5 : 3) | 16);
            na8Var.addView(this.c0[i4], euh.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i4].setOnEditorActionListener(new ga8(this, b3));
            i4++;
        }
        tma tmaVar = new tma(context, (y69) null);
        this.p0 = tmaVar;
        this.g0.addView(tmaVar, euh.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        long j2 = this.c;
        xpc xpcVar = this.M;
        if (((j2 == j && this.J != null) || this.L == null || this.z0) && xpcVar == null) {
            tma tmaVar2 = this.p0;
            int i7 = yle.V6;
            ane.Z(tmaVar2, context, R.drawable.greydivider_bottom, i7);
            if (this.z0 && this.J != null) {
                ane.Z(this.r0, context, R.drawable.greydivider_bottom, i7);
            }
        } else {
            if (xpcVar != null) {
                S0(xpcVar.files);
                U0(xpcVar.translation);
            }
            tma tmaVar3 = this.p0;
            int i8 = yle.V6;
            ane.Z(tmaVar3, context, R.drawable.greydivider, i8);
            nke nkeVar3 = new nke(context);
            ane.X(nkeVar3.getTextView(), yle.j7, null);
            qw9 L03 = yle.L0(true);
            wme M5 = ane.M(yle.X5);
            wme M6 = ane.M(yle.c6);
            nkeVar3.setBackground(L03);
            ane.j(nkeVar3, L03, M5, M6, null);
            if (this.J == null) {
                nkeVar3.b(fj6.M0(2131747119, null), false);
            } else {
                nkeVar3.b(fj6.M0(2131747124, null), false);
            }
            this.g0.addView(nkeVar3, euh.o(-1, -2));
            nkeVar3.setOnClickListener(new da8(this, b));
            tma tmaVar4 = new tma(context, (y69) null);
            this.p0 = tmaVar4;
            ane.Z(tmaVar4, context, R.drawable.greydivider_bottom, i8);
            this.g0.addView(this.p0, euh.o(-1, -2));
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
        if (u1(jqc.s) || u1(jqc.d) || u1(jqc.r) || u1(jqc.h) || u1(jqc.f) || u1(jqc.e) || u1(jqc.c) || u1(jqc.a) || u1(jqc.y) || u1(jqc.n) || u1(jqc.x) || u1(jqc.b) || u1(jqc.w)) {
            this.B0.setVisibility(0);
        } else {
            this.B0.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0a36  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0a38  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        byte b;
        k2d k2dVar;
        ule uleVar;
        jqc jqcVar;
        jqc jqcVar2;
        ArrayList arrayList;
        upc upcVar;
        upc upcVar2;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        k2d f;
        w22 w22Var;
        mb8 mb8Var = this;
        Context context2 = context;
        mb8Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        mb8Var.actionBar.setAllowOverlayTitle(true);
        mb8Var.actionBar.setActionBarMenuOnItemClick(new ya8(mb8Var));
        byte b2 = 5;
        int i2 = mb8Var.b;
        if (i2 == 7) {
            he heVar = new he(mb8Var, context2, b2);
            mb8Var.f0 = heVar;
            mb8Var.fragmentView = heVar;
            heVar.setFillViewport(true);
            nm.z3(mb8Var.f0, yle.v0(null, yle.m8, false));
        } else {
            FrameLayout frameLayout = new FrameLayout(context2);
            mb8Var.fragmentView = frameLayout;
            ane.h(yle.U6, null, frameLayout);
            cm3 cm3Var = new cm3(context2, b2);
            mb8Var.f0 = cm3Var;
            cm3Var.setFillViewport(true);
            nm.z3(mb8Var.f0, yle.v0(null, yle.m8, false));
            frameLayout.addView(mb8Var.f0, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i2 == 0 ? 48.0f : 0.0f));
            LinearLayout linearLayout = new LinearLayout(context2);
            mb8Var.g0 = linearLayout;
            linearLayout.setOrientation(1);
            mb8Var.f0.addView(mb8Var.g0, new FrameLayout.LayoutParams(-1, -2));
        }
        if (i2 != 0 && i2 != 8) {
            mb8Var.P = mb8Var.actionBar.y().g(2, R.drawable.ic_ab_done, nm.M(56.0f), fj6.M0(2131751277, null));
            ty2 ty2Var = new ty2(context2, 1);
            mb8Var.R = ty2Var;
            ty2Var.setAlpha(0.0f);
            mb8Var.R.setScaleX(0.1f);
            mb8Var.R.setScaleY(0.1f);
            mb8Var.R.setVisibility(4);
            mb8Var.P.addView(mb8Var.R, euh.c(-1.0f, -1));
            if ((i2 == 1 || i2 == 2) && (w22Var = mb8Var.V0) != null) {
                try {
                    if (w22Var.isShowing()) {
                        mb8Var.V0.dismiss();
                    }
                } catch (Exception unused) {
                }
                mb8Var.V0.C0();
                mb8Var.V0 = null;
            }
        }
        if (i2 == 5) {
            if (mb8Var.H != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= mb8Var.H.users.size()) {
                        f = null;
                        break;
                    }
                    k2d k2dVar2 = mb8Var.H.users.get(i3);
                    if (k2dVar2.id == mb8Var.c) {
                        f = k2dVar2;
                        break;
                    }
                    i3++;
                }
            } else {
                f = t9f.h(mb8Var.currentAccount).f();
            }
            FrameLayout frameLayout2 = (FrameLayout) mb8Var.fragmentView;
            mb8Var.actionBar.setTitle(fj6.M0(2131743652, null));
            h64 h64Var = new h64(context2, null);
            mb8Var.J0 = h64Var;
            h64Var.b();
            frameLayout2.addView(mb8Var.J0, euh.c(-1.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context2);
            mb8Var.P0 = frameLayout3;
            mb8Var.g0.addView(frameLayout3, euh.o(-1, 100));
            cg0 cg0Var = new cg0(context2);
            cg0Var.setRoundRadius(nm.M(32.0f));
            mb8Var.P0.addView(cg0Var, euh.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
            cg0Var.g(f, new sd0(0, f));
            fje fjeVar = new fje(context2);
            mb8Var.K0 = fjeVar;
            fjeVar.getTextView().setGravity(1);
            long j = mb8Var.c;
            fje fjeVar2 = mb8Var.K0;
            if (j == 0) {
                fjeVar2.setText(fj6.M0(2131746996, null));
            } else {
                fjeVar2.setText(nm.X2(fj6.a0("PassportRequest", null, 2131747010, faf.k(f, true))));
            }
            ((FrameLayout.LayoutParams) mb8Var.K0.getTextView().getLayoutParams()).gravity = 1;
            mb8Var.g0.addView(mb8Var.K0, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
            ImageView imageView = new ImageView(context2);
            mb8Var.M0 = imageView;
            imageView.setImageResource(R.drawable.no_password);
            ane.s(mb8Var.M0, yle.Ie, null, PorterDuff.Mode.MULTIPLY);
            mb8Var.g0.addView(mb8Var.M0, euh.t(-2, -2, 49, 0, 13, 0, 0));
            TextView textView = new TextView(context2);
            mb8Var.N0 = textView;
            textView.setTextSize(1, 14.0f);
            mb8Var.N0.setGravity(1);
            mb8Var.N0.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), nm.M(17.0f));
            ane.X(mb8Var.N0, yle.v6, null);
            mb8Var.N0.setText(fj6.M0(2131743650, null));
            mb8Var.g0.addView(mb8Var.N0, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 21.0f, 10.0f, 21.0f, 0.0f));
            TextView textView2 = new TextView(context2);
            mb8Var.O0 = textView2;
            ane.X(textView2, yle.l6, null);
            mb8Var.O0.setGravity(17);
            mb8Var.O0.setTextSize(1, 16.0f);
            mb8Var.O0.setTypeface(nm.o());
            mb8Var.O0.setText(fj6.M0(2131743651, null));
            mb8Var.g0.addView(mb8Var.O0, euh.d(-1, 24.0f, (fj6.a0 ? 5 : 3) | 48, 21.0f, 9.0f, 21.0f, 0.0f));
            mb8Var.O0.setOnClickListener(new da8(mb8Var, (byte) 11));
            mb8Var.c0 = new EditTextBoldCursor[1];
            mb8Var.d0 = new ViewGroup[]{new FrameLayout(context2)};
            mb8Var.g0.addView(mb8Var.d0[0], euh.o(-1, 50));
            ane.h(yle.X5, null, mb8Var.d0[0]);
            mb8Var.c0[0] = new EditTextBoldCursor(context2);
            mb8Var.c0[0].setTag(0);
            mb8Var.c0[0].setTextSize(1, 16.0f);
            ane.D(mb8Var.c0[0], yle.B6, null);
            EditTextBoldCursor editTextBoldCursor = mb8Var.c0[0];
            int i4 = yle.A6;
            ane.X(editTextBoldCursor, i4, null);
            mb8Var.c0[0].setBackgroundDrawable(null);
            ane.v(mb8Var.c0[0], i4, null);
            mb8Var.c0[0].setCursorSize(nm.M(20.0f));
            mb8Var.c0[0].setCursorWidth(1.5f);
            mb8Var.c0[0].setInputType(ex7.M1);
            mb8Var.c0[0].setMaxLines(1);
            mb8Var.c0[0].setLines(1);
            mb8Var.c0[0].setSingleLine(true);
            mb8Var.c0[0].setTransformationMethod(PasswordTransformationMethod.getInstance());
            mb8Var.c0[0].setTypeface(Typeface.DEFAULT);
            mb8Var.c0[0].setImeOptions(268435462);
            mb8Var.c0[0].setPadding(0, 0, 0, nm.M(6.0f));
            mb8Var.c0[0].setGravity(fj6.a0 ? 5 : 3);
            mb8Var.d0[0].addView(mb8Var.c0[0], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            mb8Var.c0[0].setOnEditorActionListener(new ga8(mb8Var, (byte) 4));
            mb8Var.c0[0].setCustomSelectionActionModeCallback(new d98((byte) 2));
            fje fjeVar3 = new fje(context2);
            mb8Var.L0 = fjeVar3;
            ane.Z(fjeVar3, context2, R.drawable.greydivider_bottom, yle.V6);
            mb8Var.L0.setText(fj6.a0("PassportRequestPasswordInfo", null, 2131747009, new Object[0]));
            mb8Var.g0.addView(mb8Var.L0, euh.o(-1, -2));
            TextView textView3 = new TextView(context2);
            mb8Var.Q0 = textView3;
            ane.X(textView3, yle.k6, null);
            mb8Var.Q0.setTextSize(1, 14.0f);
            mb8Var.Q0.setText(fj6.M0(2131750509, null));
            mb8Var.Q0.setPadding(0, 0, 0, 0);
            mb8Var.g0.addView(mb8Var.Q0, euh.t(-2, 30, (fj6.a0 ? 5 : 3) | 48, 21, 0, 21, 0));
            mb8Var.Q0.setOnClickListener(new da8(mb8Var, (byte) 12));
            mb8Var.d2();
        } else if (i2 == 0) {
            if (mb8Var.H != null) {
                for (int i5 = 0; i5 < mb8Var.H.users.size(); i5++) {
                    k2d k2dVar3 = mb8Var.H.users.get(i5);
                    if (k2dVar3.id == mb8Var.c) {
                        k2dVar = k2dVar3;
                        break;
                    }
                }
            }
            k2dVar = null;
            FrameLayout frameLayout4 = (FrameLayout) mb8Var.fragmentView;
            mb8Var.actionBar.setTitle(fj6.M0(2131743652, null));
            mb8Var.actionBar.y().a(1, R.drawable.msg_info);
            if (k2dVar != null) {
                FrameLayout frameLayout5 = new FrameLayout(context2);
                mb8Var.g0.addView(frameLayout5, euh.o(-1, 100));
                cg0 cg0Var2 = new cg0(context2);
                cg0Var2.setRoundRadius(nm.M(32.0f));
                frameLayout5.addView(cg0Var2, euh.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
                cg0Var2.g(k2dVar, new sd0(0, k2dVar));
                fje fjeVar4 = new fje(context2);
                mb8Var.r0 = fjeVar4;
                ane.Z(fjeVar4, context2, R.drawable.greydivider_top, yle.V6);
                mb8Var.r0.setText(nm.X2(fj6.a0("PassportRequest", null, 2131747010, faf.k(k2dVar, true))));
                mb8Var.r0.getTextView().setGravity(1);
                ((FrameLayout.LayoutParams) mb8Var.r0.getTextView().getLayoutParams()).gravity = 1;
                mb8Var.g0.addView(mb8Var.r0, euh.o(-1, -2));
            }
            bm5 bm5Var = new bm5(context2);
            mb8Var.n0 = bm5Var;
            bm5Var.setText(fj6.M0(2131747008, null));
            ane.h(yle.X5, null, mb8Var.n0);
            mb8Var.g0.addView(mb8Var.n0, euh.o(-1, -2));
            r5d r5dVar = mb8Var.H;
            if (r5dVar != null) {
                int size = r5dVar.required_types.size();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int i6 = 0;
                boolean z2 = false;
                int i7 = 0;
                boolean z3 = false;
                int i8 = 0;
                while (true) {
                    jqcVar = jqc.a;
                    jqcVar2 = jqc.r;
                    if (i6 >= size) {
                        break;
                    }
                    tpc tpcVar = mb8Var.H.required_types.get(i6);
                    if (tpcVar instanceof upc) {
                        upc upcVar3 = (upc) tpcVar;
                        if (w1(upcVar3.type)) {
                            arrayList4.add(upcVar3);
                            i7++;
                        } else if (v1(upcVar3.type)) {
                            arrayList5.add(upcVar3);
                            i8++;
                        } else {
                            jqc jqcVar3 = upcVar3.type;
                            if (jqcVar3 == jqcVar2) {
                                z2 = true;
                            } else if (jqcVar3 == jqcVar) {
                                z3 = true;
                            }
                        }
                    } else if (tpcVar instanceof vpc) {
                        vpc vpcVar = (vpc) tpcVar;
                        if (!vpcVar.types.isEmpty()) {
                            tpc tpcVar2 = vpcVar.types.get(0);
                            if (tpcVar2 instanceof upc) {
                                upc upcVar4 = (upc) tpcVar2;
                                if (w1(upcVar4.type)) {
                                    int size2 = vpcVar.types.size();
                                    for (int i9 = 0; i9 < size2; i9++) {
                                        tpc tpcVar3 = vpcVar.types.get(i9);
                                        if (tpcVar3 instanceof upc) {
                                            arrayList4.add((upc) tpcVar3);
                                        }
                                    }
                                    i7++;
                                } else if (v1(upcVar4.type)) {
                                    int size3 = vpcVar.types.size();
                                    for (int i10 = 0; i10 < size3; i10++) {
                                        tpc tpcVar4 = vpcVar.types.get(i10);
                                        if (tpcVar4 instanceof upc) {
                                            arrayList5.add((upc) tpcVar4);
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
                    tpc tpcVar5 = mb8Var.H.required_types.get(i11);
                    if (tpcVar5 instanceof upc) {
                        upc upcVar5 = (upc) tpcVar5;
                        jqc jqcVar4 = upcVar5.type;
                        if (jqcVar4 == jqc.s || jqcVar4 == jqc.d) {
                            upcVar2 = upcVar5;
                            arrayList = null;
                            z = false;
                        } else if (jqcVar4 == jqcVar2) {
                            if (!z4) {
                                arrayList3 = arrayList4;
                                arrayList = arrayList3;
                                z = false;
                                upcVar2 = upcVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            upcVar2 = upcVar5;
                        } else if (jqcVar4 == jqcVar) {
                            if (!z5) {
                                arrayList3 = arrayList5;
                                arrayList = arrayList3;
                                z = false;
                                upcVar2 = upcVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            upcVar2 = upcVar5;
                        } else {
                            if (z4 && w1(jqcVar4)) {
                                arrayList2 = new ArrayList();
                                arrayList2.add(upcVar5);
                                upcVar5 = new upc();
                                upcVar5.type = jqcVar2;
                            } else {
                                if (z5 && v1(upcVar5.type)) {
                                    arrayList2 = new ArrayList();
                                    arrayList2.add(upcVar5);
                                    upcVar5 = new upc();
                                    upcVar5.type = jqcVar;
                                }
                                i11++;
                            }
                            arrayList = arrayList2;
                            z = true;
                            upcVar2 = upcVar5;
                        }
                        mb8Var = this;
                        mb8Var.T0(context, upcVar2, arrayList, z, i11 != size + (-1));
                        i11++;
                    } else {
                        if (tpcVar5 instanceof vpc) {
                            vpc vpcVar2 = (vpc) tpcVar5;
                            if (!vpcVar2.types.isEmpty()) {
                                tpc tpcVar6 = vpcVar2.types.get(0);
                                if (tpcVar6 instanceof upc) {
                                    upc upcVar6 = (upc) tpcVar6;
                                    if ((z4 && w1(upcVar6.type)) || (z5 && v1(upcVar6.type))) {
                                        arrayList = new ArrayList();
                                        int size4 = vpcVar2.types.size();
                                        int i12 = 0;
                                        while (i12 < size4) {
                                            tpc tpcVar7 = vpcVar2.types.get(i12);
                                            vpc vpcVar3 = vpcVar2;
                                            if (tpcVar7 instanceof upc) {
                                                arrayList.add((upc) tpcVar7);
                                            }
                                            i12++;
                                            vpcVar2 = vpcVar3;
                                        }
                                        if (w1(upcVar6.type)) {
                                            upcVar = new upc();
                                            upcVar.type = jqcVar2;
                                        } else {
                                            upcVar = new upc();
                                            upcVar.type = jqcVar;
                                        }
                                        upcVar2 = upcVar;
                                        z = true;
                                        mb8Var = this;
                                        mb8Var.T0(context, upcVar2, arrayList, z, i11 != size + (-1));
                                    }
                                }
                            }
                        }
                        i11++;
                    }
                }
                context2 = context;
            }
            if (k2dVar != null) {
                fje fjeVar5 = new fje(context2);
                mb8Var.r0 = fjeVar5;
                ane.Z(fjeVar5, context2, R.drawable.greydivider_bottom, yle.V6);
                fje fjeVar6 = mb8Var.r0;
                int i13 = yle.v6;
                fjeVar6.setLinkTextColorKey(i13);
                if (TextUtils.isEmpty(mb8Var.H.privacy_policy_url)) {
                    uleVar = null;
                    mb8Var.r0.setText(nm.X2(fj6.a0("PassportNoPolicy", null, 2131747025, faf.k(k2dVar, true), k2dVar.username)));
                } else {
                    String a0 = fj6.a0("PassportPolicy", null, 2131747013, faf.k(k2dVar, true), k2dVar.username);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    int indexOf = a0.indexOf(42);
                    int lastIndexOf = a0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        mb8Var.r0.getTextView().setMovementMethod(new jm((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new s41(mb8Var, (byte) 10), indexOf, lastIndexOf - 1, 33);
                    }
                    mb8Var.r0.setText(spannableStringBuilder);
                    uleVar = null;
                }
                ane.C(mb8Var.r0.getTextView(), i13, uleVar);
                mb8Var.r0.getTextView().setGravity(1);
                mb8Var.g0.addView(mb8Var.r0, euh.o(-1, -2));
            }
            FrameLayout frameLayout6 = new FrameLayout(context2);
            mb8Var.U = frameLayout6;
            int i14 = yle.ai;
            int v0 = yle.v0(null, i14, false);
            int i15 = yle.bi;
            qw9 e0 = yle.e0(v0, yle.v0(null, i15, false));
            wme M = ane.M(i14);
            wme M2 = ane.M(i15);
            frameLayout6.setBackground(e0);
            ane.j(frameLayout6, e0, M, M2, null);
            frameLayout4.addView(mb8Var.U, euh.e(-1, 48, 80));
            mb8Var.U.setOnClickListener(new da8(mb8Var, (byte) 15));
            TextView textView4 = new TextView(context2);
            mb8Var.S = textView4;
            textView4.setCompoundDrawablePadding(nm.M(8.0f));
            mb8Var.S.setCompoundDrawablesWithIntrinsicBounds(R.drawable.authorize, 0, 0, 0);
            ane.X(mb8Var.S, yle.ci, null);
            mb8Var.S.setText(fj6.M0(2131747130, null));
            mb8Var.S.setTextSize(1, 14.0f);
            mb8Var.S.setGravity(17);
            mb8Var.S.setTypeface(nm.o());
            mb8Var.U.addView(mb8Var.S, euh.e(-2, -1, 17));
            ty2 ty2Var2 = new ty2(context2, 0);
            mb8Var.T = ty2Var2;
            ty2Var2.setVisibility(4);
            mb8Var.U.addView(mb8Var.T, euh.c(-1.0f, -1));
            View view = new View(context2);
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            frameLayout4.addView(view, euh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        } else if (i2 == 1) {
            f1(context);
            if (mb8Var.a == null) {
                mb8Var.a = mb8Var.n1();
            }
        } else if (i2 == 2) {
            c1(context);
            if (mb8Var.a == null) {
                mb8Var.a = mb8Var.n1();
            }
        } else if (i2 == 3) {
            h1(context);
        } else if (i2 == 4) {
            mb8Var.actionBar.setTitle(fj6.M0(2131747107, null));
            if (TextUtils.isEmpty(mb8Var.h1)) {
                i = -1;
            } else {
                nke nkeVar = new nke(context2);
                ane.X(nkeVar.getTextView(), yle.k6, null);
                qw9 L0 = yle.L0(true);
                wme M3 = ane.M(yle.X5);
                wme M4 = ane.M(yle.c6);
                nkeVar.setBackground(L0);
                ane.j(nkeVar, L0, M3, M4, null);
                nkeVar.b(fj6.a0("PassportPhoneUseSame", null, 2131747016, mb8Var.h1), false);
                mb8Var.g0.addView(nkeVar, euh.o(-1, -2));
                nkeVar.setOnClickListener(new da8(mb8Var, (byte) 0));
                fje fjeVar7 = new fje(context2);
                mb8Var.r0 = fjeVar7;
                ane.Z(fjeVar7, context2, R.drawable.greydivider_bottom, yle.V6);
                mb8Var.r0.setText(fj6.M0(2131747015, null));
                i = -1;
                mb8Var.g0.addView(mb8Var.r0, euh.o(-1, -2));
            }
            mb8Var.c0 = new EditTextBoldCursor[1];
            FrameLayout frameLayout7 = new FrameLayout(context2);
            mb8Var.g0.addView(frameLayout7, euh.o(i, 50));
            ane.h(yle.X5, null, frameLayout7);
            mb8Var.c0[0] = new EditTextBoldCursor(context2);
            mb8Var.c0[0].setTag(0);
            mb8Var.c0[0].setTextSize(1, 16.0f);
            ane.D(mb8Var.c0[0], yle.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = mb8Var.c0[0];
            int i16 = yle.A6;
            ane.X(editTextBoldCursor2, i16, null);
            mb8Var.c0[0].setBackgroundDrawable(null);
            ane.v(mb8Var.c0[0], i16, null);
            mb8Var.c0[0].setCursorSize(nm.M(20.0f));
            mb8Var.c0[0].setCursorWidth(1.5f);
            mb8Var.c0[0].setInputType(33);
            mb8Var.c0[0].setImeOptions(268435462);
            mb8Var.c0[0].setHint(fj6.M0(2131746908, null));
            xpc xpcVar = mb8Var.L;
            if (xpcVar != null) {
                qpc qpcVar = xpcVar.plain_data;
                if (qpcVar instanceof rpc) {
                    rpc rpcVar = (rpc) qpcVar;
                    if (!TextUtils.isEmpty(rpcVar.email)) {
                        b = 0;
                        mb8Var.c0[0].setText(rpcVar.email);
                        EditTextBoldCursor editTextBoldCursor3 = mb8Var.c0[b];
                        editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                        mb8Var.c0[b].setPadding(b, b, b, nm.M(6.0f));
                        mb8Var.c0[b].setGravity(!fj6.a0 ? 5 : 3);
                        frameLayout7.addView(mb8Var.c0[b], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        mb8Var.c0[b].setOnEditorActionListener(new ga8(mb8Var, b));
                        fje fjeVar8 = new fje(context2);
                        mb8Var.r0 = fjeVar8;
                        ane.Z(fjeVar8, context2, R.drawable.greydivider_bottom, yle.V6);
                        mb8Var.r0.setText(fj6.M0(2131747104, null));
                        mb8Var.g0.addView(mb8Var.r0, euh.o(-1, -2));
                    }
                }
            }
            b = 0;
            EditTextBoldCursor editTextBoldCursor32 = mb8Var.c0[b];
            editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
            mb8Var.c0[b].setPadding(b, b, b, nm.M(6.0f));
            mb8Var.c0[b].setGravity(!fj6.a0 ? 5 : 3);
            frameLayout7.addView(mb8Var.c0[b], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            mb8Var.c0[b].setOnEditorActionListener(new ga8(mb8Var, b));
            fje fjeVar82 = new fje(context2);
            mb8Var.r0 = fjeVar82;
            ane.Z(fjeVar82, context2, R.drawable.greydivider_bottom, yle.V6);
            mb8Var.r0.setText(fj6.M0(2131747104, null));
            mb8Var.g0.addView(mb8Var.r0, euh.o(-1, -2));
        } else {
            HashMap hashMap = mb8Var.w1;
            if (i2 == 6) {
                mb8Var.actionBar.setTitle(fj6.M0(2131747107, null));
                mb8Var.c0 = new EditTextBoldCursor[1];
                FrameLayout frameLayout8 = new FrameLayout(context2);
                mb8Var.g0.addView(frameLayout8, euh.o(-1, 50));
                ane.h(yle.X5, null, frameLayout8);
                byte b3 = 0;
                mb8Var.c0[0] = new EditTextBoldCursor(context2);
                mb8Var.c0[0].setTag(0);
                mb8Var.c0[0].setTextSize(1, 16.0f);
                ane.D(mb8Var.c0[0], yle.B6, null);
                EditTextBoldCursor editTextBoldCursor4 = mb8Var.c0[0];
                int i17 = yle.A6;
                ane.X(editTextBoldCursor4, i17, null);
                mb8Var.c0[0].setBackgroundDrawable(null);
                ane.v(mb8Var.c0[0], i17, null);
                mb8Var.c0[0].setCursorSize(nm.M(20.0f));
                mb8Var.c0[0].setCursorWidth(1.5f);
                mb8Var.c0[0].setInputType(3);
                mb8Var.c0[0].setImeOptions(268435462);
                mb8Var.c0[0].setHint(fj6.M0(2131747106, null));
                EditTextBoldCursor editTextBoldCursor5 = mb8Var.c0[0];
                editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                mb8Var.c0[0].setPadding(0, 0, 0, nm.M(6.0f));
                mb8Var.c0[0].setGravity(fj6.a0 ? 5 : 3);
                frameLayout8.addView(mb8Var.c0[0], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                mb8Var.c0[0].setOnEditorActionListener(new ga8(mb8Var, (byte) 5));
                mb8Var.c0[0].addTextChangedListener(new za8(mb8Var, b3));
                fje fjeVar9 = new fje(context2);
                mb8Var.r0 = fjeVar9;
                ane.Z(fjeVar9, context2, R.drawable.greydivider_bottom, yle.V6);
                mb8Var.r0.setText(fj6.a0("PassportEmailVerifyInfo", null, 2131747103, hashMap.get("email")));
                mb8Var.g0.addView(mb8Var.r0, euh.o(-1, -2));
            } else if (i2 == 7) {
                mb8Var.actionBar.setTitle(fj6.M0(2131747020, null));
                FrameLayout frameLayout9 = new FrameLayout(context2);
                mb8Var.f0.addView(frameLayout9, euh.x(-1, -2, 51));
                for (int i18 = 0; i18 < 3; i18++) {
                    ib8 ib8Var = new ib8(mb8Var, context2, i18 + 2);
                    axa[] axaVarArr = mb8Var.N1;
                    axaVarArr[i18] = ib8Var;
                    ib8Var.setVisibility(8);
                    frameLayout9.addView(axaVarArr[i18], euh.d(-1, -1.0f, 51, nm.S1() ? 26.0f : 18.0f, 30.0f, nm.S1() ? 26.0f : 18.0f, 0.0f));
                }
                Bundle bundle = new Bundle();
                bundle.putString("phone", (String) hashMap.get("phone"));
                mb8Var.m1(bundle, mb8Var.O, false);
            } else if (i2 == 8) {
                g1(context);
            }
        }
        return mb8Var.fragmentView;
    }

    public final void d1() {
        if (getParentActivity() == null || this.V0 != null) {
            return;
        }
        w22 w22Var = new w22(getParentActivity(), this, false, false);
        this.V0 = w22Var;
        w22Var.g3 = new xa8((Object) this, (byte) 0);
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            j6d j6dVar = this.N;
            if (j6dVar == null || this.R0 != 0) {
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
            boolean z = j6dVar.has_password;
            fje fjeVar = this.K0;
            if (!z) {
                fjeVar.setVisibility(0);
                this.M0.setVisibility(0);
                this.N0.setVisibility(0);
                this.O0.setVisibility(0);
                this.P0.setVisibility(8);
                this.d0[0].setVisibility(8);
                this.P.setVisibility(8);
                this.Q0.setVisibility(8);
                this.L0.setVisibility(8);
                this.K0.setLayoutParams(euh.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                this.J0.setVisibility(8);
                return;
            }
            fjeVar.setVisibility(0);
            this.M0.setVisibility(8);
            this.N0.setVisibility(8);
            this.O0.setVisibility(8);
            this.J0.setVisibility(8);
            this.P0.setVisibility(0);
            this.d0[0].setVisibility(0);
            this.P.setVisibility(0);
            this.Q0.setVisibility(0);
            this.L0.setVisibility(0);
            this.K0.setLayoutParams(euh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            if (this.c0 != null) {
                j6d j6dVar2 = this.N;
                if (j6dVar2 == null || TextUtils.isEmpty(j6dVar2.hint)) {
                    this.c0[0].setHint(fj6.M0(2131748332, null));
                } else {
                    this.c0[0].setHint(this.N.hint);
                }
            }
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        kb8 kb8Var;
        r7 r7Var;
        if (i != ex7.W1) {
            if (i == ex7.X1 || i != ex7.r0) {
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
                    m6d m6dVar = new m6d();
                    this.N = m6dVar;
                    m6dVar.current_algo = (nkc) objArr[1];
                    m6dVar.new_secure_algo = (mpc) objArr[2];
                    m6dVar.secure_random = (byte[]) objArr[3];
                    m6dVar.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    j6d j6dVar = this.N;
                    j6dVar.hint = (String) objArr[5];
                    j6dVar.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    j6dVar.srp_B = bArr;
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
        n8a n8aVar = (n8a) hashMap.get(str);
        if (n8aVar != null) {
            n8aVar.d = (p6c) objArr[1];
            hashMap.remove(str);
            if (hashMap.isEmpty() && (r7Var = this.P) != null) {
                r7Var.setEnabled(true);
                this.P.setAlpha(1.0f);
            }
            HashMap hashMap2 = this.r1;
            if (hashMap2 != null && (kb8Var = (kb8) hashMap2.get(n8aVar)) != null) {
                kb8Var.a(true);
            }
            HashMap hashMap3 = this.C1;
            if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                hashMap3.remove("error_document_all");
                b1(false);
            }
            byte b = n8aVar.i;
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
        w22 w22Var = this.V0;
        if (w22Var == null || this.visibleDialog != w22Var) {
            super.dismissCurrentDialog();
            return;
        }
        w22Var.s1.r0(false);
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
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ao6(this, zArr, (byte) 18));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        String M0 = fj6.M0(R.string.AppName, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        boolean z = this.z0;
        jqc jqcVar = jqc.r;
        jqc jqcVar2 = jqc.a;
        upc upcVar = this.I;
        if (z && this.J == null && upcVar.type == jqcVar2) {
            zeVar.X = fj6.M0(2131747125, null);
        } else if (z && this.J == null && upcVar.type == jqcVar) {
            zeVar.X = fj6.M0(2131747118, null);
        } else {
            zeVar.X = fj6.M0(2131747122, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            oi2 oi2Var = new oi2(getParentActivity(), 1);
            qw9 L0 = yle.L0(false);
            wme M = ane.M(yle.c6);
            oi2Var.setBackground(L0);
            ane.j(oi2Var, L0, null, M, null);
            jqc jqcVar3 = upcVar.type;
            if (jqcVar3 == jqcVar2) {
                oi2Var.e(fj6.M0(2131747123, null), "", true, false, false);
            } else if (jqcVar3 == jqcVar) {
                oi2Var.e(fj6.M0(2131747121, null), "", true, false, false);
            }
            oi2Var.setPadding(fj6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, fj6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
            frameLayout.addView(oi2Var, euh.e(-1, 48, 51));
            oi2Var.setOnClickListener(new kf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(zeVar);
    }

    public final void e2(int i) {
        jqc jqcVar;
        boolean z = true;
        if (i == 0) {
            if (this.V != null) {
                int size = this.m1.size();
                nke nkeVar = this.V;
                if (size >= 1) {
                    nkeVar.b(fj6.M0(2131746985, null), false);
                    return;
                } else {
                    nkeVar.b(fj6.M0(2131746984, null), false);
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            aje ajeVar = this.a0;
            if (ajeVar != null) {
                ajeVar.setVisibility(this.n1 != null ? 8 : 0);
                return;
            }
            return;
        }
        if (i == 4) {
            if (this.b0 != null) {
                int size2 = this.o1.size();
                nke nkeVar2 = this.b0;
                if (size2 >= 1) {
                    nkeVar2.b(fj6.M0(2131746985, null), false);
                    return;
                } else {
                    nkeVar2.b(fj6.M0(2131746984, null), false);
                    return;
                }
            }
            return;
        }
        jqc jqcVar2 = jqc.c;
        jqc jqcVar3 = jqc.e;
        if (i != 2) {
            if (i != 3 || this.Z == null) {
                return;
            }
            jqc jqcVar4 = this.J.type;
            if (jqcVar4 == jqcVar3 || jqcVar4 == jqcVar2) {
                this.j0.setVisibility(0);
                this.Z.setVisibility(this.q1 != null ? 8 : 0);
                return;
            } else {
                this.j0.setVisibility(8);
                this.Z.setVisibility(8);
                return;
            }
        }
        aje ajeVar2 = this.Y;
        if (ajeVar2 != null) {
            upc upcVar = this.J;
            if (upcVar == null || (!upcVar.selfie_required && (jqcVar = upcVar.type) != jqcVar3 && jqcVar != jqcVar2)) {
                z = false;
            }
            jqc jqcVar5 = upcVar.type;
            if (jqcVar5 == jqc.h || jqcVar5 == jqc.f) {
                ajeVar2.a(fj6.M0(2131747042, null), fj6.M0(2131747041, null), z);
            } else {
                ajeVar2.a(fj6.M0(2131747100, null), fj6.M0(2131747099, null), z);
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
            ug4.g(e, true);
        }
        fje fjeVar = new fje(context);
        this.t0 = fjeVar;
        int i2 = yle.V6;
        ane.Z(fjeVar, context, R.drawable.greydivider_top, i2);
        this.t0.setPadding(0, nm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, euh.o(-1, -2));
        b1(true);
        upc upcVar = this.J;
        byte b2 = 4;
        upc upcVar2 = this.I;
        byte b3 = 3;
        ule uleVar = null;
        if (upcVar != null) {
            bm5 bm5Var = new bm5(context);
            this.n0 = bm5Var;
            if (this.z0) {
                bm5Var.setText(fj6.M0(2131747108, null));
            } else {
                bm5Var.setText(fj6.M0(2131747007, null));
            }
            bm5 bm5Var2 = this.n0;
            i = yle.X5;
            ane.h(i, null, bm5Var2);
            this.g0.addView(this.n0, euh.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, euh.o(-1, -2));
            aje ajeVar = new aje(context);
            this.Y = ajeVar;
            qw9 L0 = yle.L0(true);
            wme M = ane.M(i);
            int i3 = yle.c6;
            wme M2 = ane.M(i3);
            ajeVar.setBackground(L0);
            ane.j(ajeVar, L0, M, M2, null);
            this.g0.addView(this.Y, euh.o(-1, -2));
            this.Y.setOnClickListener(new da8(this, b));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, euh.o(-1, -2));
            boolean z = this.J.selfie_required;
            aje ajeVar2 = new aje(context);
            this.Z = ajeVar2;
            qw9 L02 = yle.L0(true);
            wme M3 = ane.M(i);
            wme M4 = ane.M(i3);
            ajeVar2.setBackground(L02);
            ane.j(ajeVar2, L02, M3, M4, null);
            this.Z.a(fj6.M0(2131747004, null), fj6.M0(2131747003, null), z);
            this.g0.addView(this.Z, euh.o(-1, -2));
            this.Z.setOnClickListener(new da8(this, b3));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, euh.o(-1, -2));
                aje ajeVar3 = new aje(context);
                this.a0 = ajeVar3;
                qw9 L03 = yle.L0(true);
                wme M5 = ane.M(i);
                wme M6 = ane.M(i3);
                ajeVar3.setBackground(L03);
                ane.j(ajeVar3, L03, M5, M6, null);
                this.a0.a(fj6.M0(2131746995, null), fj6.M0(2131746994, null), upcVar2.translation_required);
                this.g0.addView(this.a0, euh.o(-1, -2));
                this.a0.setOnClickListener(new da8(this, b2));
            }
            fje fjeVar2 = new fje(context);
            this.r0 = fjeVar2;
            ane.Z(fjeVar2, context, R.drawable.greydivider, i2);
            this.r0.setText(fj6.M0(2131747021, null));
            this.g0.addView(this.r0, euh.o(-1, -2));
            if (this.J.translation_required) {
                bm5 bm5Var3 = new bm5(context);
                this.n0 = bm5Var3;
                bm5Var3.setText(fj6.M0(2131746987, null));
                ane.h(i, null, this.n0);
                this.g0.addView(this.n0, euh.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, euh.o(-1, -2));
                nke nkeVar = new nke(context);
                this.b0 = nkeVar;
                qw9 L04 = yle.L0(true);
                wme M7 = ane.M(i);
                wme M8 = ane.M(i3);
                nkeVar.setBackground(L04);
                ane.j(nkeVar, L04, M7, M8, null);
                this.g0.addView(this.b0, euh.o(-1, -2));
                this.b0.setOnClickListener(new da8(this, (byte) 5));
                fje fjeVar3 = new fje(context);
                this.s0 = fjeVar3;
                ane.Z(fjeVar3, context, R.drawable.greydivider, i2);
                if (this.c != 0) {
                    String M0 = fj6.M0(2131747135, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    jqc jqcVar = this.J.type;
                    if (jqcVar == jqc.h) {
                        String M02 = fj6.M0(2131747145, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (jqcVar == jqc.f) {
                        String M03 = fj6.M0(2131747148, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (jqcVar == jqc.e) {
                        String M04 = fj6.M0(2131747150, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (jqcVar == jqc.c) {
                        String M05 = fj6.M0(2131747151, null);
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
                        spannableStringBuilder.setSpan(new bt4(yle.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, euh.o(-1, -2));
            }
        } else {
            nke nkeVar2 = new nke(context);
            this.v0 = nkeVar2;
            qw9 L05 = yle.L0(true);
            int i4 = yle.X5;
            wme M9 = ane.M(i4);
            wme M10 = ane.M(yle.c6);
            nkeVar2.setBackground(L05);
            ane.j(nkeVar2, L05, M9, M10, null);
            this.v0.b(fj6.M0(2131747002, null), false);
            this.g0.addView(this.v0, euh.o(-1, -2));
            this.v0.setOnClickListener(new da8(this, (byte) 6));
            fje fjeVar4 = new fje(context);
            this.r0 = fjeVar4;
            ane.Z(fjeVar4, context, R.drawable.greydivider, i2);
            this.r0.setText(fj6.M0(2131747001, null));
            this.g0.addView(this.r0, euh.o(-1, -2));
            i = i4;
        }
        bm5 bm5Var4 = new bm5(context);
        this.n0 = bm5Var4;
        if (this.z0) {
            bm5Var4.setText(fj6.M0(2131747110, null));
        } else {
            bm5Var4.setText(fj6.M0(2131747024, null));
        }
        ane.h(i, null, this.n0);
        this.g0.addView(this.n0, euh.o(-1, -2));
        int i5 = 7;
        int i6 = this.J != null ? 9 : 7;
        this.c0 = new EditTextBoldCursor[i6];
        int i7 = 0;
        while (true) {
            HashMap hashMap2 = this.w1;
            if (i7 >= i6) {
                tma tmaVar = new tma(context, (y69) null);
                this.q0 = tmaVar;
                this.g0.addView(tmaVar, euh.o(-1, -2));
                bm5 bm5Var5 = new bm5(context);
                this.n0 = bm5Var5;
                ane.h(yle.X5, null, bm5Var5);
                this.g0.addView(this.n0, euh.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i8 = 0;
                for (int i9 = 3; i8 < i9; i9 = 3) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.e0[i8] = editTextBoldCursor;
                    na8 na8Var = new na8(context, editTextBoldCursor, (byte) 2);
                    na8Var.setWillNotDraw(false);
                    this.g0.addView(na8Var, euh.o(-1, 64));
                    int i10 = yle.X5;
                    ane.h(i10, null, na8Var);
                    if (i8 == 2) {
                        View view = new View(context);
                        this.X = view;
                        ane.h(i10, null, view);
                        this.g0.addView(this.X, euh.o(-1, 6));
                    }
                    this.e0[i8].setTag(Integer.valueOf(i8));
                    this.e0[i8].setSupportRtlHint(true);
                    this.e0[i8].setTextSize(1, 16.0f);
                    ane.A(this.e0[i8], yle.B6, null);
                    EditTextBoldCursor editTextBoldCursor2 = this.e0[i8];
                    int i11 = yle.A6;
                    ane.X(editTextBoldCursor2, i11, null);
                    ane.z(this.e0[i8], yle.F6, null);
                    this.e0[i8].setTransformHintToHeader(true);
                    this.e0[i8].setBackgroundDrawable(null);
                    ane.v(this.e0[i8], i11, null);
                    this.e0[i8].setCursorSize(nm.M(20.0f));
                    this.e0[i8].setCursorWidth(1.5f);
                    ane.F(this.e0[i8], yle.e6, yle.f6, yle.j7, null);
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
                        this.e0[i8].addTextChangedListener(new pa8(this, editTextBoldCursor, str, b4));
                    }
                    this.e0[i8].setPadding(0, 0, 0, 0);
                    this.e0[i8].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var.addView(this.e0[i8], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i8].setOnEditorActionListener(new ga8(this, (byte) 2));
                    i8++;
                }
                fje fjeVar5 = new fje(context);
                this.u0 = fjeVar5;
                this.g0.addView(fjeVar5, euh.o(-1, -2));
                long j = this.c;
                xpc xpcVar = this.M;
                if (((j == 0 && this.J != null) || this.L == null || this.z0) && xpcVar == null) {
                    ane.Z(this.u0, context, R.drawable.greydivider_bottom, yle.V6);
                } else {
                    if (xpcVar != null) {
                        S0(xpcVar.files);
                        ipc ipcVar = xpcVar.front_side;
                        if (ipcVar instanceof jpc) {
                            R0((jpc) ipcVar, 2);
                        }
                        ipc ipcVar2 = xpcVar.reverse_side;
                        if (ipcVar2 instanceof jpc) {
                            R0((jpc) ipcVar2, 3);
                        }
                        ipc ipcVar3 = xpcVar.selfie;
                        if (ipcVar3 instanceof jpc) {
                            R0((jpc) ipcVar3, 1);
                        }
                        U0(xpcVar.translation);
                    }
                    nke nkeVar3 = new nke(context);
                    ane.X(nkeVar3.getTextView(), yle.j7, null);
                    qw9 L06 = yle.L0(true);
                    wme M11 = ane.M(yle.X5);
                    wme M12 = ane.M(yle.c6);
                    nkeVar3.setBackground(L06);
                    ane.j(nkeVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        nkeVar3.b(fj6.M0(2131747119, null), false);
                    } else {
                        nkeVar3.b(fj6.M0(2131747124, null), false);
                    }
                    this.g0.addView(nkeVar3, euh.o(-1, -2));
                    nkeVar3.setOnClickListener(new da8(this, (byte) 2));
                    fje fjeVar6 = this.u0;
                    int i12 = yle.V6;
                    ane.Z(fjeVar6, context, R.drawable.greydivider, i12);
                    tma tmaVar2 = new tma(context, (y69) null);
                    this.p0 = tmaVar2;
                    ane.Z(tmaVar2, context, R.drawable.greydivider_bottom, i12);
                    this.g0.addView(this.p0, euh.o(-1, -2));
                }
                b2();
                Z0(false);
                return;
            }
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            this.c0[i7] = editTextBoldCursor4;
            na8 na8Var2 = new na8(context, editTextBoldCursor4, b);
            na8Var2.setWillNotDraw(false);
            this.g0.addView(na8Var2, euh.o(-1, 64));
            int i13 = yle.X5;
            ane.h(i13, uleVar, na8Var2);
            if (i7 == i6 - 1) {
                View view2 = new View(context);
                this.W = view2;
                ane.h(i13, uleVar, view2);
                this.g0.addView(this.W, euh.o(-1, 6));
            }
            if (this.z0 && this.J != null && i7 < i5) {
                na8Var2.setVisibility(8);
                View view3 = this.W;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            this.c0[i7].setTag(Integer.valueOf(i7));
            this.c0[i7].setSupportRtlHint(true);
            this.c0[i7].setTextSize(1, 16.0f);
            ane.A(this.c0[i7], yle.B6, null);
            EditTextBoldCursor editTextBoldCursor5 = this.c0[i7];
            int i14 = yle.A6;
            ane.X(editTextBoldCursor5, i14, null);
            ane.z(this.c0[i7], yle.F6, null);
            this.c0[i7].setTransformHintToHeader(true);
            this.c0[i7].setBackgroundDrawable(null);
            ane.v(this.c0[i7], i14, null);
            this.c0[i7].setCursorSize(nm.M(20.0f));
            this.c0[i7].setCursorWidth(1.5f);
            ane.F(this.c0[i7], yle.e6, yle.f6, yle.j7, null);
            if (i7 == 5 || i7 == 6) {
                this.c0[i7].setOnTouchListener(new fa8(this, (byte) 0));
                this.c0[i7].setInputType(0);
            } else if (i7 == 3 || i7 == 8) {
                this.c0[i7].setOnTouchListener(new f8(this, context, (byte) 6));
                this.c0[i7].setInputType(0);
                this.c0[i7].setFocusable(false);
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i7 == 4) {
                    editTextBoldCursorArr[i7].setOnTouchListener(new fa8(this, b));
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
                    boolean z2 = upcVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                    if (z2) {
                        editTextBoldCursorArr2[i7].setHintText(fj6.M0(2131747033, null));
                    } else {
                        editTextBoldCursorArr2[i7].setHintText(fj6.M0(2131747036, null));
                    }
                    str2 = "first_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6 = this.c0[i7];
                    editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
                    if (i7 != 0 || i7 == 2 || i7 == 1) {
                        this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    } else {
                        this.c0[i7].addTextChangedListener(new qa8(this, editTextBoldCursor4, str2, hashMap2));
                    }
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
                case 1:
                    boolean z3 = upcVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                    if (z3) {
                        editTextBoldCursorArr3[i7].setHintText(fj6.M0(2131747037, null));
                    } else {
                        editTextBoldCursorArr3[i7].setHintText(fj6.M0(2131747039, null));
                    }
                    str2 = "middle_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62 = this.c0[i7];
                    editTextBoldCursor62.setSelection(editTextBoldCursor62.length());
                    if (i7 != 0) {
                        break;
                    }
                    this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
                case 2:
                    boolean z4 = upcVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                    if (z4) {
                        editTextBoldCursorArr4[i7].setHintText(fj6.M0(2131746988, null));
                    } else {
                        editTextBoldCursorArr4[i7].setHintText(fj6.M0(2131746990, null));
                    }
                    str2 = "last_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622 = this.c0[i7];
                    editTextBoldCursor622.setSelection(editTextBoldCursor622.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
                case 3:
                    this.c0[i7].setHintText(fj6.M0(2131747129, null));
                    str2 = "birth_date";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222 = this.c0[i7];
                    editTextBoldCursor6222.setSelection(editTextBoldCursor6222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
                case 4:
                    this.c0[i7].setHintText(fj6.M0(2131747098, null));
                    str2 = "gender";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222 = this.c0[i7];
                    editTextBoldCursor62222.setSelection(editTextBoldCursor62222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
                case 5:
                    this.c0[i7].setHintText(fj6.M0(2131747128, null));
                    str2 = "country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222 = this.c0[i7];
                    editTextBoldCursor622222.setSelection(editTextBoldCursor622222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
                case 6:
                    this.c0[i7].setHintText(fj6.M0(2131747006, null));
                    str2 = "residence_country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222222 = this.c0[i7];
                    editTextBoldCursor6222222.setSelection(editTextBoldCursor6222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
                case 7:
                    this.c0[i7].setHintText(fj6.M0(2131747109, null));
                    str3 = "document_no";
                    String str7 = str3;
                    hashMap2 = hashMap3;
                    str2 = str7;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222222 = this.c0[i7];
                    editTextBoldCursor62222222.setSelection(editTextBoldCursor62222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
                case 8:
                    this.c0[i7].setHintText(fj6.M0(2131747102, null));
                    str3 = "expiry_date";
                    String str72 = str3;
                    hashMap2 = hashMap3;
                    str2 = str72;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222222 = this.c0[i7];
                    editTextBoldCursor622222222.setSelection(editTextBoldCursor622222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new pa8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((fj6.a0 ? 5 : 3) | 16);
                    na8Var2.addView(this.c0[i7], euh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new ga8(this, b));
                    break;
            }
            i7++;
            i5 = 7;
            uleVar = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(Context context) {
        upc upcVar;
        ArrayList arrayList;
        boolean z;
        mb8 mb8Var = this;
        Context context2 = context;
        mb8Var.actionBar.setTitle(fj6.M0(2131743652, null));
        mb8Var.actionBar.y().a(1, R.drawable.msg_info);
        bm5 bm5Var = new bm5(context2);
        mb8Var.n0 = bm5Var;
        bm5Var.setText(fj6.M0(2131747011, null));
        bm5 bm5Var2 = mb8Var.n0;
        int i = yle.X5;
        ane.h(i, null, bm5Var2);
        mb8Var.g0.addView(mb8Var.n0, euh.o(-1, -2));
        tma tmaVar = new tma(context2, (y69) null);
        mb8Var.p0 = tmaVar;
        int i2 = yle.V6;
        ane.Z(tmaVar, context2, R.drawable.greydivider, i2);
        mb8Var.g0.addView(mb8Var.p0, euh.o(-1, -2));
        nke nkeVar = new nke(context2);
        mb8Var.B0 = nkeVar;
        qw9 L0 = yle.L0(true);
        wme M = ane.M(i);
        int i3 = yle.c6;
        wme M2 = ane.M(i3);
        nkeVar.setBackground(L0);
        ane.j(nkeVar, L0, M, M2, null);
        mb8Var.B0.b(fj6.M0(2131747028, null), true);
        mb8Var.g0.addView(mb8Var.B0, euh.o(-1, -2));
        mb8Var.B0.setOnClickListener(new da8(mb8Var, (byte) 9));
        nke nkeVar2 = new nke(context2);
        mb8Var.C0 = nkeVar2;
        ane.X(nkeVar2.getTextView(), yle.j7, null);
        ane.R(mb8Var.C0, yle.L0(true), ane.M(i), ane.M(i3), null);
        mb8Var.C0.b(fj6.M0(2131743649, null), false);
        mb8Var.g0.addView(mb8Var.C0, euh.o(-1, -2));
        mb8Var.C0.setOnClickListener(new da8(mb8Var, (byte) 13));
        tma tmaVar2 = new tma(context2, (y69) null);
        mb8Var.D0 = tmaVar2;
        ane.Z(tmaVar2, context2, R.drawable.greydivider_bottom, i2);
        mb8Var.g0.addView(mb8Var.D0, euh.o(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context2);
        mb8Var.E0 = linearLayout;
        linearLayout.setOrientation(1);
        mb8Var.E0.setGravity(17);
        ane.Z(mb8Var.E0, context2, R.drawable.greydivider_bottom, i2);
        boolean S1 = nm.S1();
        LinearLayout linearLayout2 = mb8Var.g0;
        LinearLayout linearLayout3 = mb8Var.E0;
        if (S1) {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, nm.M(528.0f) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        } else {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, nm.q.y - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        }
        ImageView imageView = new ImageView(context2);
        mb8Var.F0 = imageView;
        imageView.setImageResource(R.drawable.no_passport);
        ane.s(mb8Var.F0, yle.lj, null, PorterDuff.Mode.MULTIPLY);
        mb8Var.E0.addView(mb8Var.F0, euh.o(-2, -2));
        TextView textView = new TextView(context2);
        mb8Var.G0 = textView;
        int i4 = yle.t6;
        ane.X(textView, i4, null);
        mb8Var.G0.setGravity(17);
        mb8Var.G0.setTextSize(1, 15.0f);
        mb8Var.G0.setTypeface(nm.o());
        mb8Var.G0.setText(fj6.M0(2131747029, null));
        TextView l = y69.l(mb8Var.E0, mb8Var.G0, euh.t(-2, -2, 17, 0, 16, 0, 0), context2);
        mb8Var.H0 = l;
        ane.X(l, i4, null);
        mb8Var.H0.setGravity(17);
        mb8Var.H0.setTextSize(1, 14.0f);
        mb8Var.H0.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        mb8Var.H0.setText(fj6.M0(2131747027, null));
        TextView l2 = y69.l(mb8Var.E0, mb8Var.H0, euh.t(-2, -2, 17, 0, 14, 0, 0), context2);
        mb8Var.I0 = l2;
        int i5 = yle.k6;
        ane.X(l2, i5, null);
        mb8Var.I0.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        ane.R(mb8Var.I0, yle.d0(so2.p(yle.v0(null, i5, false), 32), 7, -1), null, ane.g(i5, 32), null);
        mb8Var.I0.setGravity(17);
        mb8Var.I0.setTextSize(1, 15.0f);
        mb8Var.I0.setTypeface(nm.o());
        mb8Var.I0.setGravity(17);
        mb8Var.I0.setText(fj6.M0(2131747028, null).toUpperCase());
        mb8Var.E0.addView(mb8Var.I0, euh.t(-2, 30, 17, 0, 12, 0, 0));
        mb8Var.I0.setOnClickListener(new da8(mb8Var, (byte) 14));
        int size = mb8Var.H.values.size();
        int i6 = 0;
        while (i6 < size) {
            xpc xpcVar = mb8Var.H.values.get(i6);
            if (w1(xpcVar.type)) {
                arrayList = new ArrayList();
                upc upcVar2 = new upc();
                upcVar2.type = xpcVar.type;
                upcVar2.selfie_required = true;
                upcVar2.translation_required = true;
                arrayList.add(upcVar2);
                upcVar = new upc();
                upcVar.type = jqc.r;
            } else if (v1(xpcVar.type)) {
                arrayList = new ArrayList();
                upc upcVar3 = new upc();
                upcVar3.type = xpcVar.type;
                upcVar3.translation_required = true;
                arrayList.add(upcVar3);
                upcVar = new upc();
                upcVar.type = jqc.a;
            } else {
                upc upcVar4 = new upc();
                upcVar4.type = xpcVar.type;
                upcVar = upcVar4;
                arrayList = null;
                z = false;
                mb8Var.T0(context2, upcVar, arrayList, z, i6 != size + (-1));
                i6++;
                mb8Var = this;
                context2 = context;
            }
            z = true;
            mb8Var.T0(context2, upcVar, arrayList, z, i6 != size + (-1));
            i6++;
            mb8Var = this;
            context2 = context;
        }
        c2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w8));
        arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new cne((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X6));
            i2++;
        }
        Iterator it = this.r1.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new cne((kb8) ((Map.Entry) it.next()).getValue(), TLObject.FLAG_28, new Class[]{kb8.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        }
        int i3 = yle.X5;
        arrayList.add(new cne(this.g0, TLObject.FLAG_28, new Class[]{aje.class}, (Paint) null, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.g0, TLObject.FLAG_28, new Class[]{nke.class}, (Paint) null, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.g0, TLObject.FLAG_28, new Class[]{lb8.class}, (Paint) null, (Drawable[]) null, (bne) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new cne((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
                arrayList.add(new cne(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
                arrayList.add(new cne(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
                arrayList.add(new cne(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
                arrayList.add(new cne(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.j7));
                i4++;
            }
        } else {
            arrayList.add(new cne((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
            arrayList.add(new cne((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B6));
            arrayList.add(new cne((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
            arrayList.add(new cne((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
            arrayList.add(new cne((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
            arrayList.add(new cne((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new cne((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
                arrayList.add(new cne(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
                arrayList.add(new cne(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
                arrayList.add(new cne(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
                arrayList.add(new cne(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.j7));
                i++;
            }
        }
        arrayList.add(new cne(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.b6));
        arrayList.add(new cne(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.ai));
        arrayList.add(new cne(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(fj6.M0(2131747020, null));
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
            ug4.g(e, true);
        }
        Collections.sort(this.Y0, new ua((byte) 9));
        String str3 = t9f.h(this.currentAccount).f().phone;
        nke nkeVar = new nke(context);
        ane.X(nkeVar.getTextView(), yle.k6, null);
        qw9 L0 = yle.L0(true);
        int i = yle.X5;
        wme M = ane.M(i);
        wme M2 = ane.M(yle.c6);
        nkeVar.setBackground(L0);
        ane.j(nkeVar, L0, M, M2, null);
        nkeVar.b(fj6.a0("PassportPhoneUseSame", null, 2131747016, kh8.g().f("+" + str3)), false);
        this.g0.addView(nkeVar, euh.o(-1, -2));
        nkeVar.setOnClickListener(new da8(this, (byte) 16));
        fje fjeVar = new fje(context);
        this.r0 = fjeVar;
        ane.Z(fjeVar, context, R.drawable.greydivider_bottom, yle.V6);
        this.r0.setText(fj6.M0(2131747014, null));
        this.g0.addView(this.r0, euh.o(-1, -2));
        bm5 bm5Var = new bm5(context);
        this.n0 = bm5Var;
        bm5Var.setText(fj6.M0(2131747017, null));
        ane.h(i, null, this.n0);
        this.g0.addView(this.n0, euh.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new vm5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = y69.j(context, 0);
                this.g0.addView(frameLayout, euh.o(-1, 50));
                ane.h(yle.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, euh.o(-1, 50));
                ane.h(yle.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            ane.D(this.c0[i2], yle.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = yle.A6;
            ane.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            ane.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(nm.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new fa8(this, b));
                this.c0[i2].setText(fj6.M0(2131752057, null));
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
                ane.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, euh.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(nm.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], euh.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new za8(this, b2));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(fj6.M0(2131746904, null));
                    frameLayout.addView(this.c0[i2], euh.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new ul2(this, b));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, nm.M(6.0f));
                    this.c0[i2].setGravity(fj6.a0 ? 5 : 3);
                    frameLayout.addView(this.c0[i2], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new ga8(this, (byte) 6));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new x6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                ane.h(yle.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            fje fjeVar2 = new fje(context);
            this.r0 = fjeVar2;
            ane.Z(fjeVar2, context, R.drawable.greydivider_bottom, yle.V6);
            this.r0.setText(fj6.M0(2131747018, null));
            this.g0.addView(this.r0, euh.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        fje fjeVar22 = new fje(context);
        this.r0 = fjeVar22;
        ane.Z(fjeVar22, context, R.drawable.greydivider_bottom, yle.V6);
        this.r0.setText(fj6.M0(2131747018, null));
        this.g0.addView(this.r0, euh.o(-1, -2));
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

    public final void k1(final upc upcVar, final upc upcVar2, final ArrayList arrayList, final boolean z, final ea8 ea8Var, final ha8 ha8Var, final boolean z2) {
        if (upcVar == null) {
            return;
        }
        bnd bndVar = new bnd();
        if (!z2 || upcVar2 == null) {
            if (z) {
                bndVar.types.add(upcVar.type);
            }
            if (upcVar2 != null) {
                bndVar.types.add(upcVar2.type);
            }
        } else {
            bndVar.types.add(upcVar2.type);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(bndVar, new RequestDelegate() { // from class: ma8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new cg7(mb8.this, tL_error, ha8Var, z2, upcVar2, upcVar, z, arrayList, ea8Var));
            }
        });
    }

    public final vn2 l1(byte[] bArr) {
        byte[] r1 = r1();
        int nextInt = Utilities.b.nextInt(ex7.l3) + 32;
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
        vn2 vn2Var = new vn2((byte) 11, false);
        vn2Var.d = bArr3;
        vn2Var.b = bArr11;
        vn2Var.e = o;
        vn2Var.c = r1;
        vn2Var.f = new o8a(bArr4, bArr5);
        return vn2Var;
    }

    public final void m1(Bundle bundle, y8d y8dVar, boolean z) {
        bundle.putString("phoneHash", y8dVar.phone_code_hash);
        g8d g8dVar = y8dVar.next_type;
        if (g8dVar == g8d.a) {
            bundle.putInt("nextType", 4);
        } else if (g8dVar == g8d.b) {
            bundle.putInt("nextType", 3);
        } else if (g8dVar == g8d.e) {
            bundle.putInt("nextType", 2);
        }
        int i = y8dVar.timeout;
        if (i == 0) {
            i = 60;
            y8dVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        m8d m8dVar = y8dVar.type;
        if (m8dVar instanceof o8d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", y8dVar.type.length);
            V1(bundle, 2, z);
        } else if (m8dVar instanceof r8d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", y8dVar.type.pattern);
            V1(bundle, 1, z);
        } else if (m8dVar instanceof v8d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", y8dVar.type.length);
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
            sb.append(((n8a) arrayList.get(i3)).b.id);
        }
        n8a n8aVar = this.p1;
        if (n8aVar != null) {
            sb.append(n8aVar.b.id);
        }
        n8a n8aVar2 = this.q1;
        if (n8aVar2 != null) {
            sb.append(n8aVar2.b.id);
        }
        n8a n8aVar3 = this.n1;
        if (n8aVar3 != null) {
            sb.append(n8aVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((n8a) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                d1();
                w22 w22Var = this.V0;
                if (w22Var != null) {
                    w22Var.s1.F0(i, intent, this.U0);
                }
                this.U0 = null;
                return;
            }
            if (i == 1) {
                if (intent == null || intent.getData() == null) {
                    if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), fj6.M0(2131743248, null), 0).show();
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    nha nhaVar = new nha();
                    nhaVar.a = intent.getData();
                    arrayList.add(nhaVar);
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
                axa[] axaVarArr = this.N1;
                axaVarArr[b].c(true);
                for (axa axaVar : axaVarArr) {
                    if (axaVar != null) {
                        axaVar.f();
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
        ex7.f(this.currentAccount).b(this, ex7.W1);
        ex7.f(this.currentAccount).b(this, ex7.X1);
        ex7.f(this.currentAccount).b(this, ex7.r0);
        ex7.f(this.currentAccount).b(this, ex7.t0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.W1);
        ex7.f(this.currentAccount).n(this, ex7.X1);
        ex7.f(this.currentAccount).n(this, ex7.r0);
        ex7.f(this.currentAccount).n(this, ex7.t0);
        int i = 0;
        V0(false);
        w22 w22Var = this.V0;
        if (w22Var != null) {
            w22Var.d();
            this.V0.C0();
        }
        if (this.b == 7) {
            while (true) {
                axa[] axaVarArr = this.N1;
                if (i >= axaVarArr.length) {
                    break;
                }
                axa axaVar = axaVarArr[i];
                if (axaVar != null) {
                    axaVar.f();
                }
                i++;
            }
            ze zeVar = this.O1;
            if (zeVar != null) {
                try {
                    zeVar.dismiss();
                } catch (Exception e) {
                    ug4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        w22 w22Var = this.V0;
        if (w22Var != null) {
            w22Var.F0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        w22 w22Var;
        nke nkeVar;
        int i2 = this.b;
        if ((i2 != 1 && i2 != 2) || (w22Var = this.V0) == null) {
            if (i2 == 3 && i == 6) {
                Z1(false, this.I1, this.J1, this.K1, this.L1);
                return;
            }
            return;
        }
        byte b = 0;
        if (i == 17) {
            w22Var.s1.l0(false);
            return;
        }
        if (i == 21) {
            if (getParentActivity() == null || iArr == null || iArr.length == 0 || iArr[0] == 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = fj6.M0(R.string.AppName, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131746844, null);
            alertDialog$Builder.g(fj6.M0(2131746832, null), new ha8(this, b));
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Q1(0);
            return;
        }
        if (i != 22 || iArr == null || iArr.length <= 0 || iArr[0] != 0 || (nkeVar = this.v0) == null) {
            return;
        }
        nkeVar.callOnClick();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        super.onResume();
        w22 w22Var = this.V0;
        if (w22Var != null) {
            w22Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null) {
            byte b = 0;
            ViewGroup viewGroup = viewGroupArr[0];
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                this.c0[0].requestFocus();
                nm.J3(this.c0[0]);
                nm.i3(new ea8(this, b), 200L);
            }
        }
        nm.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.f0;
            boolean z = false;
            if (scrollView != null) {
                nm.z3(scrollView, yle.v0(null, yle.m8, false));
            }
            int i = this.b;
            boolean z2 = i == 2 || i == 1;
            int v0 = yle.v0(null, yle.e6, false);
            int v02 = yle.v0(null, yle.f6, false);
            int v03 = yle.v0(null, yle.j7, false);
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
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            nm.h3(new ea8(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.d0[0].getVisibility() == 0) {
                    this.c0[0].requestFocus();
                    nm.J3(this.c0[0]);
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
                nm.J3(this.c0[0]);
                return;
            }
            return;
        }
        if (i == 6) {
            if (z) {
                this.c0[0].requestFocus();
                nm.J3(this.c0[0]);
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

    public final xpc t1(upc upcVar, boolean z) {
        String[] strArr;
        if (upcVar == null) {
            return null;
        }
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            xpc xpcVar = this.H.values.get(i);
            if (upcVar.type == xpcVar.type) {
                if (z) {
                    if (upcVar.selfie_required && !(xpcVar.selfie instanceof jpc)) {
                        return null;
                    }
                    if (upcVar.translation_required && xpcVar.translation.isEmpty()) {
                        return null;
                    }
                    if (v1(upcVar.type) && xpcVar.files.isEmpty()) {
                        return null;
                    }
                    if (w1(upcVar.type) && !(xpcVar.front_side instanceof jpc)) {
                        return null;
                    }
                    jqc jqcVar = upcVar.type;
                    if ((jqcVar == jqc.c || jqcVar == jqc.e) && !(xpcVar.reverse_side instanceof jpc)) {
                        return null;
                    }
                    if (jqcVar == jqc.r) {
                        strArr = upcVar.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                    } else if (jqcVar == jqc.a) {
                        strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                    }
                    try {
                        hpc hpcVar = xpcVar.data;
                        JSONObject jSONObject = new JSONObject(i1(hpcVar.data, j1(hpcVar.secret, hpcVar.data_hash), xpcVar.data.data_hash));
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            if (!jSONObject.has(strArr[i2]) || TextUtils.isEmpty(jSONObject.getString(strArr[i2]))) {
                                return null;
                            }
                        }
                    } catch (Throwable unused) {
                        return null;
                    }
                }
                return xpcVar;
            }
        }
        return null;
    }

    public final boolean u1(jqc jqcVar) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type == jqcVar) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ void x1(n8a n8aVar, int i, kb8 kb8Var, String str) {
        String str2 = n8aVar.c;
        this.r1.remove(n8aVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(kb8Var);
        } else if (i == 4) {
            this.o1.remove(n8aVar);
            this.l0.removeView(kb8Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(kb8Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(kb8Var);
        } else {
            this.m1.remove(n8aVar);
            this.h0.removeView(kb8Var);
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
                pg4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final /* synthetic */ void y1() {
        bnd bndVar = new bnd();
        for (int i = 0; i < this.H.values.size(); i++) {
            bndVar.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(bndVar, new ia8(this, (byte) 2));
    }

    public final /* synthetic */ void z1() {
        f21.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(t9f.h(this.currentAccount).d()));
    }

    public mb8(int i, r5d r5dVar, j6d j6dVar, upc upcVar, xpc xpcVar, upc upcVar2, xpc xpcVar2, HashMap hashMap, HashMap hashMap2) {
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
        this.H1 = new ra8(this);
        this.b = i;
        this.H = r5dVar;
        this.I = upcVar;
        if (upcVar != null) {
            this.y0 = upcVar.native_names;
        }
        this.L = xpcVar;
        this.J = upcVar2;
        this.M = xpcVar2;
        this.N = j6dVar;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new axa[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        byte b = 5;
        if (i == 5) {
            if (t9f.h(this.currentAccount).n0 != null && t9f.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = t9f.h(this.currentAccount).n0;
                this.T0 = t9f.h(this.currentAccount).o0;
            }
            j6d j6dVar2 = this.N;
            if (j6dVar2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.n0(j6dVar2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (apa.e0 == null) {
                txd txdVar = new txd();
                txdVar.hash = apa.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(txdVar, new bg1(b));
            }
        }
    }
}
