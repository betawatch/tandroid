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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rh8 extends e implements a38 {
    public TextView A0;
    public HashMap A1;
    public fqd B0;
    public HashMap B1;
    public fqd C0;
    public final HashMap C1;
    public iva D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public yg8 F1;
    public TextView G0;
    public boolean G1;
    public TL_account.authorizationForm H;
    public TextView H0;
    public final ug8 H1;
    public final e8c I;
    public TextView I0;
    public String I1;
    public e8c J;
    public w94 J0;
    public s28 J1;
    public ArrayList K;
    public xod K0;
    public us4 K1;
    public final TLRPC.TL_secureValue L;
    public xod L0;
    public yg8 L1;
    public final TLRPC.TL_secureValue M;
    public ImageView M0;
    public byte M1;
    public TL_account.Password N;
    public TextView N0;
    public final h6b[] N1;
    public TLRPC.TL_auth_sentCode O;
    public TextView O0;
    public df O1;
    public t7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public m13 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public m13 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public fqd V;
    public t42 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public sod Y;
    public final ArrayList Y0;
    public sod Z;
    public final HashMap Z0;
    public String a;
    public sod a0;
    public final HashMap a1;
    public final int b;
    public fqd b0;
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
    public rh8 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public or5 n0;
    public mga n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public iva p0;
    public mga p1;
    public iva q0;
    public mga q1;
    public final String r;
    public xod r0;
    public final HashMap r1;
    public String s;
    public xod s0;
    public final HashMap s1;
    public xod t0;
    public final HashMap t1;
    public xod u0;
    public final HashMap u1;
    public fqd v0;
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
    public rh8(int i, long j, String str, String str2, String str3, String str4, String str5, TL_account.authorizationForm authorizationform, TL_account.Password password) {
        this(i, authorizationform, password, (e8c) null, (TLRPC.TL_secureValue) null, (e8c) null, (TLRPC.TL_secureValue) null, (HashMap) null, (HashMap) null);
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
        if (i != 0 || authorizationform.errors.isEmpty()) {
            return;
        }
        try {
            Collections.sort(authorizationform.errors, new bh8());
            int size = authorizationform.errors.size();
            int i3 = 0;
            while (i3 < size) {
                h8c h8cVar = authorizationform.errors.get(i3);
                byte[] bArr = null;
                if (h8cVar instanceof m8c) {
                    m8c m8cVar = (m8c) h8cVar;
                    q1 = q1(m8cVar.type);
                    str6 = m8cVar.text;
                    bArr = m8cVar.file_hash;
                    str7 = null;
                    str8 = "front";
                } else if (h8cVar instanceof n8c) {
                    n8c n8cVar = (n8c) h8cVar;
                    q1 = q1(n8cVar.type);
                    str6 = n8cVar.text;
                    bArr = n8cVar.file_hash;
                    str7 = null;
                    str8 = "reverse";
                } else if (h8cVar instanceof o8c) {
                    o8c o8cVar = (o8c) h8cVar;
                    q1 = q1(o8cVar.type);
                    str6 = o8cVar.text;
                    bArr = o8cVar.file_hash;
                    str7 = null;
                    str8 = "selfie";
                } else {
                    if (h8cVar instanceof p8c) {
                        p8c p8cVar = (p8c) h8cVar;
                        q1 = q1(p8cVar.type);
                        str6 = p8cVar.text;
                        bArr = p8cVar.file_hash;
                        str7 = null;
                    } else if (h8cVar instanceof q8c) {
                        q8c q8cVar = (q8c) h8cVar;
                        q1 = q1(q8cVar.type);
                        str6 = q8cVar.text;
                        str7 = null;
                    } else {
                        if (h8cVar instanceof k8c) {
                            k8c k8cVar = (k8c) h8cVar;
                            q1 = q1(k8cVar.type);
                            str6 = k8cVar.text;
                            bArr = k8cVar.file_hash;
                            str7 = null;
                        } else if (h8cVar instanceof l8c) {
                            l8c l8cVar = (l8c) h8cVar;
                            q1 = q1(l8cVar.type);
                            str6 = l8cVar.text;
                            str7 = null;
                        } else if (h8cVar instanceof i8c) {
                            i8c i8cVar = (i8c) h8cVar;
                            q1 = q1(i8cVar.type);
                            str6 = i8cVar.text;
                            bArr = i8cVar.hash;
                            str7 = null;
                            str8 = "error_all";
                        } else {
                            if (h8cVar instanceof j8c) {
                                j8c j8cVar = (j8c) h8cVar;
                                int i4 = 0;
                                while (i4 < authorizationform.values.size()) {
                                    v7c v7cVar = authorizationform.values.get(i4).data;
                                    if (v7cVar == null || !Arrays.equals(v7cVar.data_hash, j8cVar.data_hash)) {
                                        i4++;
                                        size = size;
                                    } else {
                                        q1 = q1(j8cVar.type);
                                        str6 = j8cVar.text;
                                        String str9 = j8cVar.field;
                                        bArr = j8cVar.data_hash;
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
        if (bArr != null && bArr.length == 32) {
            int i = 0;
            for (byte b : bArr) {
                i += b & 255;
            }
            if (i % e38.d4 == 239 && (l == null || Utilities.g(Utilities.o(bArr.length, bArr)) == l.longValue())) {
                return true;
            }
        }
        return false;
    }

    public static void a2(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    qsd.l(editTextBoldCursor, 30, ord.A6, null);
                    if (z) {
                        qsd.l(editTextBoldCursor, 34, ord.B6, null);
                        qsd.l(editTextBoldCursor, 35, ord.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            qsd.F(editTextBoldCursor, ord.e6, ord.f6, ord.j7, null);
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
        byte[] r = Utilities.r(bArr2, bArr3);
        byte[] bArr4 = new byte[32];
        System.arraycopy(r, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(r, 32, bArr5, 0, 16);
        int length = bArr.length;
        byte[] bArr6 = new byte[length];
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        Utilities.b(bArr6, bArr4, bArr5, 0, length, 0, 0);
        if (!Arrays.equals(Utilities.o(length, bArr6), bArr3)) {
            return null;
        }
        int i = bArr6[0] & 255;
        return new String(bArr6, i, length - i);
    }

    public static String o1(mga mgaVar) {
        byte[] bArr;
        if (mgaVar == null) {
            return "";
        }
        TLRPC.TL_secureFile tL_secureFile = mgaVar.b;
        if (tL_secureFile != null && (bArr = tL_secureFile.file_hash) != null) {
            return Base64.encodeToString(bArr, 2);
        }
        byte[] bArr2 = mgaVar.f;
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

    public static String q1(TLRPC.SecureValueType secureValueType) {
        return secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails ? "personal_details" : secureValueType instanceof TLRPC.TL_secureValueTypePassport ? "passport" : secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport ? "internal_passport" : secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense ? "driver_license" : secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard ? "identity_card" : secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill ? "utility_bill" : secureValueType instanceof TLRPC.TL_secureValueTypeAddress ? "address" : secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement ? "bank_statement" : secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement ? "rental_agreement" : secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration ? "temporary_registration" : secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration ? "passport_registration" : secureValueType instanceof TLRPC.TL_secureValueTypeEmail ? "email" : secureValueType instanceof TLRPC.TL_secureValueTypePhone ? "phone" : "";
    }

    public static byte[] r1() {
        byte[] bArr = new byte[32];
        Utilities.b.nextBytes(bArr);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            i += bArr[i2] & 255;
        }
        int i3 = i % e38.d4;
        if (i3 != 239) {
            int i4 = e38.O3 - i3;
            int nextInt = Utilities.b.nextInt(32);
            int i5 = (bArr[nextInt] & 255) + i4;
            if (i5 < 255) {
                i5 += e38.d4;
            }
            bArr[nextInt] = (byte) (i5 % e38.d4);
        }
        return bArr;
    }

    public static String s1(TLRPC.SecureValueType secureValueType) {
        return secureValueType instanceof TLRPC.TL_secureValueTypePassport ? qo6.M0(2131754671, null) : secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense ? qo6.M0(2131754676, null) : secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard ? qo6.M0(2131754673, null) : secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill ? qo6.M0(2131754666, null) : secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement ? qo6.M0(2131754677, null) : secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement ? qo6.M0(2131754668, null) : secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport ? qo6.M0(2131754672, null) : secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration ? qo6.M0(2131754670, null) : secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration ? qo6.M0(2131754667, null) : secureValueType instanceof TLRPC.TL_secureValueTypePhone ? qo6.M0(2131754669, null) : secureValueType instanceof TLRPC.TL_secureValueTypeEmail ? qo6.M0(2131754675, null) : "";
    }

    public static boolean v1(TLRPC.SecureValueType secureValueType) {
        return (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) || (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) || (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) || (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) || (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement);
    }

    public static boolean w1(TLRPC.SecureValueType secureValueType) {
        return (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) || (secureValueType instanceof TLRPC.TL_secureValueTypePassport) || (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) || (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard);
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new asc((byte) 10), new lg8(this, (byte) 0), 10), this.classGuid);
            return;
        }
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        alertDialog$Builder.g(qo6.M0(2131745631, null), new kg8(this, (byte) 4));
        String M0 = qo6.M0(2131745632, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131745634, null);
        showDialog(dfVar);
    }

    public final void B1() {
        ybe ybeVar = new ybe(this.currentAccount, 0, this.N);
        ybeVar.b0 = true;
        presentFragment(ybeVar);
    }

    public final /* synthetic */ void C1(kic kicVar) {
        TL_account.Password password = this.N;
        password.email_unconfirmed_pattern = kicVar.email_pattern;
        presentFragment(new ybe(this.currentAccount, 4, password));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        e8c e8cVar;
        e8c e8cVar2;
        e8c e8cVar3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            d8c d8cVar = this.H.required_types.get(i3);
            if (d8cVar instanceof e8c) {
                e8cVar = (e8c) d8cVar;
            } else {
                if (d8cVar instanceof f8c) {
                    f8c f8cVar = (f8c) d8cVar;
                    if (f8cVar.types.isEmpty()) {
                        continue;
                    } else {
                        d8c d8cVar2 = f8cVar.types.get(0);
                        if (d8cVar2 instanceof e8c) {
                            e8c e8cVar4 = (e8c) d8cVar2;
                            int size2 = f8cVar.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    e8cVar = e8cVar4;
                                    break;
                                }
                                d8c d8cVar3 = f8cVar.types.get(i4);
                                if (d8cVar3 instanceof e8c) {
                                    e8c e8cVar5 = (e8c) d8cVar3;
                                    if (t1(e8cVar5, true) != null) {
                                        e8cVar = e8cVar5;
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
            TLRPC.TL_secureValue t1 = t1(e8cVar, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                qh8 qh8Var = (qh8) hashMap2.get(e8cVar);
                if (qh8Var == null && (e8cVar2 = (e8c) hashMap.get(e8cVar)) != null) {
                    qh8Var = (qh8) hashMap2.get(e8cVar2);
                }
                an.E3(qh8Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(e8cVar.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                qh8 qh8Var2 = (qh8) hashMap2.get(e8cVar);
                if (qh8Var2 == null && (e8cVar3 = (e8c) hashMap.get(e8cVar)) != null) {
                    qh8Var2 = (qh8) hashMap2.get(e8cVar3);
                }
                an.E3(qh8Var2);
                return;
            }
            boolean z = e8cVar.selfie_required;
            boolean z2 = e8cVar.translation_required;
            vg8 vg8Var = new vg8();
            vg8Var.a = t1;
            vg8Var.b = z;
            vg8Var.c = z2;
            arrayList2.add(vg8Var);
        }
        Y1(false, true);
        frc frcVar = new frc();
        frcVar.value_hashes = new ArrayList<>();
        frcVar.bot_id = this.c;
        frcVar.scope = this.h;
        String str = this.r;
        frcVar.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            vg8 vg8Var2 = (vg8) arrayList2.get(i5);
            TLRPC.TL_secureValue tL_secureValue = vg8Var2.a;
            JSONObject jSONObject2 = new JSONObject();
            a8c a8cVar = tL_secureValue.plain_data;
            if (a8cVar == null) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    v7c v7cVar = tL_secureValue.data;
                    if (v7cVar != null) {
                        byte[] j1 = j1(v7cVar.secret, v7cVar.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(tL_secureValue.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (tL_secureValue.files.isEmpty()) {
                        i = size3;
                        i2 = i5;
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = tL_secureValue.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            TLRPC.TL_secureFile tL_secureFile = (TLRPC.TL_secureFile) tL_secureValue.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(tL_secureFile.secret, tL_secureFile.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(tL_secureFile.file_hash, 2));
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
                    TLRPC.SecureFile secureFile = tL_secureValue.front_side;
                    if (secureFile instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) secureFile;
                        byte[] j13 = j1(tL_secureFile2.secret, tL_secureFile2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(tL_secureFile2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    TLRPC.SecureFile secureFile2 = tL_secureValue.reverse_side;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile2;
                        byte[] j14 = j1(tL_secureFile3.secret, tL_secureFile3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(tL_secureFile3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (vg8Var2.b) {
                        TLRPC.SecureFile secureFile3 = tL_secureValue.selfie;
                        if (secureFile3 instanceof TLRPC.TL_secureFile) {
                            TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile3;
                            byte[] j15 = j1(tL_secureFile4.secret, tL_secureFile4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(tL_secureFile4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (vg8Var2.c && !tL_secureValue.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = tL_secureValue.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) tL_secureValue.translation.get(i8);
                            byte[] j16 = j1(tL_secureFile5.secret, tL_secureFile5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(tL_secureFile5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(tL_secureValue.type), jSONObject3);
                } catch (Exception unused4) {
                }
                r8c r8cVar = new r8c();
                r8cVar.type = tL_secureValue.type;
                r8cVar.hash = tL_secureValue.hash;
                frcVar.value_hashes.add(r8cVar);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            } else if (a8cVar instanceof b8c) {
            } else if (a8cVar instanceof c8c) {
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            r8c r8cVar2 = new r8c();
            r8cVar2.type = tL_secureValue.type;
            r8cVar2.hash = tL_secureValue.hash;
            frcVar.value_hashes.add(r8cVar2);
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
        jq2 l1 = l1(an.k1(jSONObject9.toString()));
        u7c u7cVar = new u7c();
        frcVar.credentials = u7cVar;
        u7cVar.hash = (byte[]) l1.e;
        u7cVar.data = (byte[]) l1.d;
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", ""), 0)));
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, rSAPublicKey);
            frcVar.credentials.secret = cipher.doFinal((byte[]) l1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            mk4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(frcVar, new lg8(this, b)), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(String str, boolean z) {
        byte[] bArr;
        byte[] c;
        n6c n6cVar;
        qsc qscVar = new qsc();
        if (z) {
            c = this.S0;
        } else {
            if (!(this.N.current_algo instanceof o6c)) {
                bArr = null;
                hh8 hh8Var = new hh8(this, z, bArr, qscVar, str);
                TL_account.Password password = this.N;
                n6cVar = password.current_algo;
                if (n6cVar instanceof o6c) {
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    tL_error.text = "PASSWORD_HASH_INVALID";
                    hh8Var.run(null, tL_error);
                    return;
                }
                d4c d = c6h.d(bArr, password.srp_id, password.srp_B, (o6c) n6cVar);
                qscVar.password = d;
                if (d != null) {
                    ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(qscVar, hh8Var, 10), this.classGuid);
                    return;
                } else {
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "ALGO_INVALID";
                    hh8Var.run(null, tL_error2);
                    return;
                }
            }
            c = c6h.c(an.k1(str), (o6c) this.N.current_algo);
        }
        bArr = c;
        hh8 hh8Var2 = new hh8(this, z, bArr, qscVar, str);
        TL_account.Password password2 = this.N;
        n6cVar = password2.current_algo;
        if (n6cVar instanceof o6c) {
        }
    }

    public final /* synthetic */ void F1(mga mgaVar, int i) {
        String str = mgaVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            mga mgaVar2 = this.n1;
            if (mgaVar2 != null) {
                ph8 ph8Var = (ph8) hashMap.remove(mgaVar2);
                if (ph8Var != null) {
                    this.k0.removeView(ph8Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            mga mgaVar3 = this.p1;
            if (mgaVar3 != null) {
                ph8 ph8Var2 = (ph8) hashMap.remove(mgaVar3);
                if (ph8Var2 != null) {
                    this.i0.removeView(ph8Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            mga mgaVar4 = this.q1;
            if (mgaVar4 != null) {
                ph8 ph8Var3 = (ph8) hashMap.remove(mgaVar4);
                if (ph8Var3 != null) {
                    this.j0.removeView(ph8Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, mgaVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        hk4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(mgaVar, i);
        e2(i);
    }

    public final /* synthetic */ void G1(TLRPC.TL_error tL_error, String str, yg8 yg8Var, TLObject tLObject, euc eucVar) {
        if (tL_error != null) {
            dl.c0(this.currentAccount, tL_error, this, eucVar, str);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str);
        rh8 rh8Var = new rh8(7, this.H, this.N, this.I, (TLRPC.TL_secureValue) null, (e8c) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
        rh8Var.currentAccount = this.currentAccount;
        rh8Var.i1 = this.i1;
        rh8Var.g1 = this.g1;
        rh8Var.F1 = yg8Var;
        rh8Var.O = (TLRPC.TL_auth_sentCode) tLObject;
        presentFragment(rh8Var, true);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new psc(), new lg8(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        df dfVar = this.O1;
        if (dfVar == null) {
            return;
        }
        try {
            dfVar.dismiss();
        } catch (Exception e) {
            mk4.g(e, true);
        }
        this.O1 = null;
    }

    public final void J1() {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.O1 != null) {
            return;
        }
        df dfVar = new df(3, null, getParentActivity());
        this.O1 = dfVar;
        dfVar.m0 = false;
        dfVar.show();
    }

    public final void K1(View view) {
        if (view == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        an.E3(view);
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
        an.E3(this.c0[0]);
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
        Utilities.e.b(new y47((Object) this, z, (Object) obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (u1(TLRPC.TL_secureValueTypePhone.class)) {
            arrayList.add(qo6.M0(2131754669, null));
            arrayList2.add(TLRPC.TL_secureValueTypePhone.class);
        }
        if (u1(TLRPC.TL_secureValueTypeEmail.class)) {
            arrayList.add(qo6.M0(2131754675, null));
            arrayList2.add(TLRPC.TL_secureValueTypeEmail.class);
        }
        if (u1(TLRPC.TL_secureValueTypePersonalDetails.class)) {
            arrayList.add(qo6.M0(2131754674, null));
            arrayList2.add(TLRPC.TL_secureValueTypePersonalDetails.class);
        }
        if (u1(TLRPC.TL_secureValueTypePassport.class)) {
            arrayList.add(qo6.M0(2131754671, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassport.class);
        }
        if (u1(TLRPC.TL_secureValueTypeInternalPassport.class)) {
            arrayList.add(qo6.M0(2131754672, null));
            arrayList2.add(TLRPC.TL_secureValueTypeInternalPassport.class);
        }
        if (u1(TLRPC.TL_secureValueTypePassportRegistration.class)) {
            arrayList.add(qo6.M0(2131754670, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassportRegistration.class);
        }
        if (u1(TLRPC.TL_secureValueTypeTemporaryRegistration.class)) {
            arrayList.add(qo6.M0(2131754667, null));
            arrayList2.add(TLRPC.TL_secureValueTypeTemporaryRegistration.class);
        }
        if (u1(TLRPC.TL_secureValueTypeIdentityCard.class)) {
            arrayList.add(qo6.M0(2131754673, null));
            arrayList2.add(TLRPC.TL_secureValueTypeIdentityCard.class);
        }
        if (u1(TLRPC.TL_secureValueTypeDriverLicense.class)) {
            arrayList.add(qo6.M0(2131754676, null));
            arrayList2.add(TLRPC.TL_secureValueTypeDriverLicense.class);
        }
        if (u1(TLRPC.TL_secureValueTypeAddress.class)) {
            arrayList.add(qo6.M0(2131754678, null));
            arrayList2.add(TLRPC.TL_secureValueTypeAddress.class);
        }
        if (u1(TLRPC.TL_secureValueTypeUtilityBill.class)) {
            arrayList.add(qo6.M0(2131754666, null));
            arrayList2.add(TLRPC.TL_secureValueTypeUtilityBill.class);
        }
        if (u1(TLRPC.TL_secureValueTypeBankStatement.class)) {
            arrayList.add(qo6.M0(2131754677, null));
            arrayList2.add(TLRPC.TL_secureValueTypeBankStatement.class);
        }
        if (u1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            arrayList.add(qo6.M0(2131754668, null));
            arrayList2.add(TLRPC.TL_secureValueTypeRentalAgreement.class);
        }
        if (getParentActivity() == null || arrayList.isEmpty()) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = qo6.M0(2131747061, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new ij((Object) this, arrayList2, (byte) 7));
        showDialog(dfVar);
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
            X1(qo6.M0(R.string.AppName, null), qo6.a0("PassportUploadMaxReached", null, 2131747016, qo6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        t42 t42Var = this.V0;
        byte b2 = this.W0;
        t42Var.b3 = b2 == 1;
        if (b2 != 0) {
            if (b2 == 4) {
                size = this.o1.size();
            }
            t42Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.V0.v0();
            showDialog(this.V0);
        }
        size = arrayList.size();
        i = 20 - size;
        t42Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.V0.v0();
        showDialog(this.V0);
    }

    public final void P1(e8c e8cVar, e8c e8cVar2, ArrayList arrayList, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        int size = arrayList != null ? arrayList.size() : 0;
        TLRPC.SecureValueType secureValueType = e8cVar.type;
        TLRPC.SecureValueType secureValueType2 = e8cVar2 != null ? e8cVar2.type : null;
        int i = secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails ? 1 : secureValueType instanceof TLRPC.TL_secureValueTypeAddress ? 2 : secureValueType instanceof TLRPC.TL_secureValueTypePhone ? 3 : secureValueType instanceof TLRPC.TL_secureValueTypeEmail ? 4 : -1;
        if (i != -1) {
            HashMap hashMap3 = this.y1;
            HashMap hashMap4 = !z ? (HashMap) hashMap3.get(q1(secureValueType)) : null;
            HashMap hashMap5 = (HashMap) hashMap3.get(q1(secureValueType2));
            TLRPC.TL_secureValue t1 = t1(e8cVar, false);
            TLRPC.TL_secureValue t12 = t1(e8cVar2, false);
            HashMap hashMap6 = hashMap4;
            TL_account.authorizationForm authorizationform = this.H;
            int i2 = i;
            TL_account.Password password = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(e8cVar);
            if (e8cVar2 != null) {
                hashMap = hashMap5;
                hashMap2 = (HashMap) hashMap7.get(e8cVar2);
            } else {
                hashMap = hashMap5;
                hashMap2 = null;
            }
            rh8 rh8Var = new rh8(i2, authorizationform, password, e8cVar, t1, e8cVar2, t12, hashMap8, hashMap2);
            rh8Var.F1 = new yg8(this, secureValueType, z, size);
            rh8Var.currentAccount = this.currentAccount;
            rh8Var.i1 = this.i1;
            rh8Var.g1 = this.g1;
            rh8Var.c = this.c;
            rh8Var.A1 = hashMap6;
            rh8Var.z0 = z;
            rh8Var.B1 = hashMap;
            rh8Var.K = arrayList;
            if (i2 == 4) {
                rh8Var.h1 = this.h1;
            }
            presentFragment(rh8Var);
        }
    }

    public final void Q0(final mga mgaVar, final int i) {
        String M0;
        String str;
        String v;
        byte b = 4;
        if (i == 1) {
            this.n1 = mgaVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(mgaVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = mgaVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = mgaVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(mgaVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final ph8 ph8Var = new ph8(this, getParentActivity());
        ph8Var.setTag(mgaVar);
        e4a L0 = ord.L0(true);
        msd M = qsd.M(ord.X5);
        msd M2 = qsd.M(ord.c6);
        ph8Var.setBackground(L0);
        qsd.j(ph8Var, L0, M, M2, null);
        this.r1.put(mgaVar, ph8Var);
        String o1 = o1(mgaVar);
        if (i == 1) {
            M0 = qo6.M0(2131747028, null);
            this.k0.addView(ph8Var, tzg.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = qo6.M0(2131753901, null);
            this.l0.addView(ph8Var, tzg.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            TLRPC.SecureValueType secureValueType = this.J.type;
            M0 = ((secureValueType instanceof TLRPC.TL_secureValueTypePassport) || (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport)) ? qo6.M0(2131747075, null) : qo6.M0(2131747133, null);
            this.i0.addView(ph8Var, tzg.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = qo6.M0(2131747037, null);
            this.j0.addView(ph8Var, tzg.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = qo6.M0(2131753901, null);
            this.h0.addView(ph8Var, tzg.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = ph8Var.b;
        if (hashMap == null || (v = (String) hashMap.get(str)) == null) {
            v = qo6.v(mgaVar.b.date);
        } else {
            qsd.X(textView, ord.j7, null);
            this.C1.put(str, "");
        }
        ph8Var.a.setText(M0);
        textView.setText(v);
        vg0 vg0Var = ph8Var.c;
        vg0Var.getClass();
        oz5 oz5Var = new oz5();
        oz5Var.h = mgaVar;
        vg0Var.l(oz5Var, "48_48", null, null, null, null, 0, null);
        ph8Var.f = mgaVar;
        ph8Var.a(false);
        ph8Var.setOnClickListener(new lb(this, i, b));
        final String str2 = str;
        ph8Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: mg8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                final rh8 rh8Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rh8Var.getParentActivity());
                final byte b2 = i;
                df dfVar = alertDialog$Builder.a;
                if (b2 == 1) {
                    dfVar.X = qo6.M0(2131747147, null);
                } else {
                    dfVar.X = qo6.M0(2131747149, null);
                }
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                dfVar.V = qo6.M0(R.string.AppName, null);
                String M02 = qo6.M0(2131747396, null);
                final ph8 ph8Var2 = ph8Var;
                final mga mgaVar2 = mgaVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new ve() { // from class: og8
                    @Override // ve
                    public final void o(df dfVar2, int i2) {
                        rh8Var.x1(mgaVar2, b2, ph8Var2, str3);
                    }
                });
                rh8Var.showDialog(dfVar);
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
                File r0 = an.r0(null, false);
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
                mk4.g(e, true);
            }
        }
    }

    public final void R0(TLRPC.TL_secureFile tL_secureFile, int i) {
        byte[] bArr = tL_secureFile.secret;
        byte[] bArr2 = tL_secureFile.file_hash;
        byte[] r = Utilities.r(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(r, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(r, 32, bArr4, 0, 16);
        Q0(new mga(new nga(bArr3, bArr4), tL_secureFile, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && (this.I.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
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
        Utilities.e.b(new g57(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.SecureFile secureFile = (TLRPC.SecureFile) arrayList.get(i);
            if (secureFile instanceof TLRPC.TL_secureFile) {
                R0((TLRPC.TL_secureFile) secureFile, 0);
            }
        }
    }

    public final void S1(e8c e8cVar) {
        if (e8cVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (e8cVar.type.getClass() == this.H.values.get(i).type.getClass()) {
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
    public final qh8 T0(Context context, e8c e8cVar, ArrayList arrayList, boolean z, boolean z2) {
        String M0;
        String str;
        String str2;
        String str3;
        e8c e8cVar2;
        String str4;
        e8c e8cVar3;
        String str5;
        TLRPC.TL_secureValue t1;
        String M02;
        int size = arrayList != null ? arrayList.size() : 0;
        qh8 qh8Var = new qh8(context);
        int i = this.b;
        int i2 = i == 8 ? 21 : 51;
        TextView textView = new TextView(context);
        qh8Var.a = textView;
        e8c e8cVar4 = null;
        qsd.X(textView, ord.A6, null);
        g19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((qo6.a0 ? 5 : 3) | 16);
        boolean z3 = qo6.a0;
        qh8Var.addView(textView, tzg.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? i2 : 21, 10.0f, z3 ? 21 : i2, 0.0f));
        TextView textView2 = new TextView(context);
        qh8Var.b = textView2;
        qsd.X(textView2, ord.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(qo6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z4 = qo6.a0;
        qh8Var.addView(textView2, tzg.d(-2, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i2 : 21, 35.0f, z4 ? 21 : i2, 0.0f));
        ImageView imageView = new ImageView(context);
        qh8Var.c = imageView;
        qsd.s(imageView, ord.vi, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageResource(R.drawable.sticker_added);
        qh8Var.addView(imageView, tzg.d(-2, -2.0f, (qo6.a0 ? 3 : 5) | 48, 21.0f, 25.0f, 21.0f, 0.0f));
        e4a L0 = ord.L0(true);
        msd M = qsd.M(ord.X5);
        msd M2 = qsd.M(ord.c6);
        qh8Var.setBackground(L0);
        qsd.j(qh8Var, L0, M, M2, null);
        TLRPC.SecureValueType secureValueType = e8cVar.type;
        if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
            if (arrayList == null || arrayList.isEmpty()) {
                M02 = qo6.M0(2131747056, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M02 = s1(((e8c) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M02 = qo6.a0("PassportTwoDocuments", null, 2131747019, s1(((e8c) arrayList.get(0)).type), s1(((e8c) arrayList.get(1)).type));
                    }
                }
                M02 = qo6.M0(2131747130, null);
            }
            qh8Var.a(M02, !z2);
        } else if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
            if (arrayList == null || arrayList.isEmpty()) {
                M0 = qo6.M0(2131747167, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M0 = s1(((e8c) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M0 = qo6.a0("PassportTwoDocuments", null, 2131747019, s1(((e8c) arrayList.get(0)).type), s1(((e8c) arrayList.get(1)).type));
                    }
                }
                M0 = qo6.M0(2131747038, null);
            }
            qh8Var.a(M0, !z2);
        } else if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
            qh8Var.a(qo6.M0(2131747053, null), !z2);
        } else if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
            qh8Var.a(qo6.M0(2131747140, null), !z2);
        }
        LinearLayout linearLayout = this.g0;
        if (i == 8) {
            linearLayout.addView(qh8Var, linearLayout.getChildCount() - 5, tzg.o(-1, -2));
        } else {
            linearLayout.addView(qh8Var, tzg.o(-1, -2));
        }
        qh8Var.setOnClickListener(new bc3(this, e8cVar, arrayList, z));
        this.u1.put(e8cVar, qh8Var);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.t1;
        hashMap2.put(e8cVar, hashMap);
        TLRPC.TL_secureValue t12 = t1(e8cVar, false);
        if (t12 != null) {
            a8c a8cVar = t12.plain_data;
            if (a8cVar instanceof b8c) {
                str = ((b8c) a8cVar).email;
            } else if (a8cVar instanceof c8c) {
                str = ((c8c) a8cVar).phone;
            } else {
                v7c v7cVar = t12.data;
                if (v7cVar != null) {
                    str2 = i1(v7cVar.data, j1(v7cVar.secret, v7cVar.data_hash), t12.data.data_hash);
                    str = null;
                    if (arrayList != null || arrayList.isEmpty()) {
                        str3 = str;
                        e8cVar2 = e8cVar;
                        str4 = str2;
                        e8cVar3 = null;
                        str5 = null;
                    } else {
                        int size2 = arrayList.size();
                        int i3 = 0;
                        boolean z5 = false;
                        String str6 = null;
                        while (i3 < size2) {
                            e8c e8cVar5 = (e8c) arrayList.get(i3);
                            hashMap2.put(e8cVar5, new HashMap());
                            this.v1.put(e8cVar5, e8cVar);
                            String str7 = str;
                            if (!z5 && (t1 = t1(e8cVar5, false)) != null) {
                                v7c v7cVar2 = t1.data;
                                if (v7cVar2 != null) {
                                    str6 = i1(v7cVar2.data, j1(v7cVar2.secret, v7cVar2.data_hash), t1.data.data_hash);
                                }
                                e8cVar4 = e8cVar5;
                                z5 = true;
                            }
                            i3++;
                            str = str7;
                        }
                        str3 = str;
                        if (e8cVar4 == null) {
                            e8cVar4 = (e8c) arrayList.get(0);
                        }
                        e8cVar2 = e8cVar;
                        str4 = str2;
                        str5 = str6;
                        e8cVar3 = e8cVar4;
                    }
                    W1(e8cVar2, str3, str4, e8cVar3, str5, z, size);
                    return qh8Var;
                }
            }
            str2 = null;
            if (arrayList != null) {
            }
            str3 = str;
            e8cVar2 = e8cVar;
            str4 = str2;
            e8cVar3 = null;
            str5 = null;
            W1(e8cVar2, str3, str4, e8cVar3, str5, z, size);
            return qh8Var;
        }
        str = null;
        str2 = null;
        if (arrayList != null) {
        }
        str3 = str;
        e8cVar2 = e8cVar;
        str4 = str2;
        e8cVar3 = null;
        str5 = null;
        W1(e8cVar2, str3, str4, e8cVar3, str5, z, size);
        return qh8Var;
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
            TLRPC.SecureFile secureFile = (TLRPC.SecureFile) arrayList.get(i);
            if (secureFile instanceof TLRPC.TL_secureFile) {
                R0((TLRPC.TL_secureFile) secureFile, 4);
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
                            editTextBoldCursor.setText(qo6.M0(2131747134, null));
                            break;
                        }
                    } else {
                        this.x = str2;
                        editTextBoldCursor.setText(qo6.M0(2131747073, null));
                        break;
                    }
                    break;
                case "expiry_date":
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    int[] iArr = this.y;
                    if (!isEmpty) {
                        String[] split = str2.split("\\.");
                        if (split.length == 3) {
                            iArr[0] = Utilities.z(split[2]).intValue();
                            iArr[1] = Utilities.z(split[1]).intValue();
                            iArr[2] = Utilities.z(split[0]).intValue();
                            editTextBoldCursor.setText(str2);
                            break;
                        }
                    }
                    iArr[2] = 0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    editTextBoldCursor.setText(qo6.M0(2131747059, null));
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
            g31.r(getParentActivity(), Uri.parse(str + "&tg_passport=success"), true, true);
        } else if (!this.j1 && (i == 5 || i == 0)) {
            g31.r(getParentActivity(), Uri.parse(str + "&tg_passport=cancel"), true, true);
        }
        this.k1 = true;
    }

    public final void V1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.P.setVisibility(8);
        }
        byte b = this.M1;
        h6b[] h6bVarArr = this.N1;
        h6b h6bVar = h6bVarArr[b];
        h6b h6bVar2 = h6bVarArr[i];
        this.M1 = i;
        byte b2 = 0;
        h6bVar2.m(bundle, false);
        h6bVar2.j();
        if (!z) {
            h6bVar2.setTranslationX(0.0f);
            h6bVar2.setVisibility(0);
            if (h6bVar != h6bVar2) {
                h6bVar.setVisibility(8);
                return;
            }
            return;
        }
        Point point = an.q;
        h6bVar2.setTranslationX(point.x);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(h6bVar, "translationX", -point.x), ObjectAnimator.ofFloat(h6bVar2, "translationX", 0.0f));
        animatorSet.addListener(new ah8((Object) h6bVar2, (View) h6bVar, b2));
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
            alertDialog$Builder.j(qo6.M0(2131747145, null), new kg8(this, b));
            alertDialog$Builder.g(qo6.M0(2131752532, null), null);
            String M0 = qo6.M0(2131751328, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131747144, null);
            showDialog(dfVar);
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:250:0x030a, code lost:
    
        if (r4.equals("residence_country_code") != false) goto L167;
     */
    /* JADX WARN: Removed duplicated region for block: B:136:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0215 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0221 A[Catch: all -> 0x023f, TryCatch #3 {all -> 0x023f, blocks: (B:179:0x0217, B:180:0x021b, B:182:0x0221, B:184:0x022d, B:187:0x0235), top: B:178:0x0217, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x024a A[Catch: Exception -> 0x035a, TryCatch #2 {Exception -> 0x035a, blocks: (B:270:0x01e5, B:191:0x0247, B:193:0x024a, B:196:0x0254, B:263:0x0242, B:276:0x0202, B:179:0x0217, B:180:0x021b, B:182:0x0221, B:184:0x022d, B:187:0x0235), top: B:269:0x01e5, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0434  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W1(e8c e8cVar, String str, String str2, e8c e8cVar2, String str3, boolean z, int i) {
        int i2;
        StringBuilder sb;
        boolean z2;
        TLRPC.TL_secureValue tL_secureValue;
        qh8 qh8Var;
        String[] strArr;
        String[] strArr2;
        int i3;
        int i4;
        JSONObject jSONObject;
        int i5;
        String[] strArr3;
        JSONObject jSONObject2;
        HashMap hashMap;
        HashMap hashMap2;
        String[] strArr4;
        StringBuilder sb2;
        int i6;
        String[] strArr5;
        HashMap hashMap3;
        HashMap hashMap4;
        JSONObject jSONObject3;
        Iterator<String> keys;
        String sb3;
        e8c e8cVar3;
        HashMap hashMap5;
        e8c e8cVar4;
        HashMap hashMap6;
        TLRPC.SecureValueType secureValueType;
        boolean z3;
        boolean z4;
        qh8 qh8Var2;
        String str4 = str2;
        qh8 qh8Var3 = (qh8) this.u1.get(e8cVar);
        if (qh8Var3 == null) {
            if (this.b != 8) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (e8cVar2 != null) {
                arrayList.add(e8cVar2);
            }
            LinearLayout linearLayout = this.g0;
            View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 6);
            if (childAt instanceof qh8) {
                ((qh8) childAt).setNeedDivider(true);
            }
            qh8Var3 = T0(getParentActivity(), e8cVar, arrayList, true, true);
            c2();
        }
        qh8 qh8Var4 = qh8Var3;
        HashMap hashMap7 = (HashMap) this.t1.get(e8cVar);
        HashMap hashMap8 = e8cVar2 != null ? (HashMap) this.t1.get(e8cVar2) : null;
        TLRPC.TL_secureValue t1 = t1(e8cVar, true);
        TLRPC.TL_secureValue t12 = t1(e8cVar2, true);
        if (str4 == null || this.c1 != null) {
            i2 = 2;
            this.c1 = null;
        } else {
            this.c1 = new HashMap();
            try {
                i2 = 2;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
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
                    e = e;
                    mk4.g(e, true);
                    if (str == null) {
                    }
                    if (z) {
                    }
                    if (e8cVar2 == null) {
                    }
                    if (hashMap5 != null) {
                    }
                    secureValueType = e8cVar3.type;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                    }
                    qh8Var2.setValue(sb3);
                    qsd.X(qh8Var2.b, !z4 ? ord.j7 : ord.t6, null);
                    qh8Var2.setChecked((!z4 || this.b == 8 || (!z ? tL_secureValue != null : e8cVar4 != null) || (e8cVar4 != null && t12 == null)) ? z2 : z3);
                }
            } catch (Exception e2) {
                e = e2;
                i2 = 2;
            }
        }
        if (str == null) {
            TLRPC.SecureValueType secureValueType2 = e8cVar.type;
            if (secureValueType2 instanceof TLRPC.TL_secureValueTypePhone) {
                sb3 = wn8.g().f("+".concat(str));
                qh8Var = qh8Var4;
            } else {
                qh8Var = qh8Var4;
                if (secureValueType2 instanceof TLRPC.TL_secureValueTypeEmail) {
                    sb3 = str;
                } else {
                    tL_secureValue = t1;
                    z2 = false;
                    sb3 = null;
                }
            }
            tL_secureValue = t1;
            z2 = false;
        } else {
            if (this.b == 8 || e8cVar2 == null || (TextUtils.isEmpty(str3) && t12 == null)) {
                sb = null;
            } else {
                sb = new StringBuilder();
                if (i > 1) {
                    sb.append(s1(e8cVar2.type));
                } else if (TextUtils.isEmpty(str3)) {
                    sb.append(qo6.M0(2131747141, null));
                }
            }
            if (str4 == null && str3 == null) {
                qh8Var = qh8Var4;
                tL_secureValue = t1;
                z2 = false;
            } else {
                if (hashMap7 == null) {
                    return;
                }
                hashMap7.clear();
                TLRPC.SecureValueType secureValueType3 = e8cVar.type;
                z2 = false;
                boolean z5 = true;
                tL_secureValue = t1;
                qh8Var = qh8Var4;
                if (secureValueType3 instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                    int i7 = this.b;
                    if (i7 != 0 || z) {
                        int i8 = i7 == 8 ? e8cVar2 != null ? 8 : 8 : 8;
                        strArr2 = null;
                        if (i7 != 0 || (i7 == i8 && e8cVar2 != null)) {
                            strArr = new String[i2];
                            strArr[0] = "document_no";
                            strArr[1] = "expiry_date";
                            if (strArr2 == null || strArr != null) {
                                StringBuilder sb4 = sb;
                                String[] strArr6 = strArr;
                                i4 = 0;
                                JSONObject jSONObject4 = null;
                                String[] strArr7 = null;
                                while (i4 < 2) {
                                    if (i4 == 0) {
                                        if (str4 != null) {
                                            try {
                                                jSONObject = new JSONObject(str4);
                                                i5 = i4;
                                                strArr3 = strArr2;
                                                if (strArr3 != null && jSONObject != null) {
                                                    try {
                                                        keys = jSONObject.keys();
                                                        while (keys.hasNext()) {
                                                            Iterator<String> it = keys;
                                                            String next = keys.next();
                                                            if (i5 == 0) {
                                                                hashMap7.put(next, jSONObject.getString(next));
                                                            } else {
                                                                hashMap8.put(next, jSONObject.getString(next));
                                                            }
                                                            keys = it;
                                                        }
                                                    } catch (Throwable th) {
                                                        mk4.g(th, z5);
                                                    }
                                                    i6 = 0;
                                                    while (i6 < strArr3.length) {
                                                        if (jSONObject.has(strArr3[i6])) {
                                                            sb = sb4 == null ? new StringBuilder() : sb4;
                                                            strArr5 = strArr3;
                                                            try {
                                                                String string = jSONObject.getString(strArr5[i6]);
                                                                if (string == null || TextUtils.isEmpty(string)) {
                                                                    hashMap3 = hashMap7;
                                                                } else {
                                                                    hashMap3 = hashMap7;
                                                                    if (!"first_name_native".equals(strArr5[i6]) && !"middle_name_native".equals(strArr5[i6]) && !"last_name_native".equals(strArr5[i6])) {
                                                                        if (sb.length() > 0) {
                                                                            if ("last_name".equals(strArr5[i6]) || "last_name_native".equals(strArr5[i6]) || "middle_name".equals(strArr5[i6]) || "middle_name_native".equals(strArr5[i6])) {
                                                                                sb.append(" ");
                                                                            } else {
                                                                                sb.append(", ");
                                                                            }
                                                                        }
                                                                        String str5 = strArr5[i6];
                                                                        hashMap4 = hashMap8;
                                                                        int hashCode = str5.hashCode();
                                                                        jSONObject3 = jSONObject;
                                                                        if (hashCode != -2006252145) {
                                                                            if (hashCode != -1249512767) {
                                                                                if (hashCode == 1481071862 && str5.equals("country_code")) {
                                                                                    String str6 = (String) this.c1.get(string);
                                                                                    if (str6 != null) {
                                                                                        sb.append(str6);
                                                                                    }
                                                                                }
                                                                            } else if (str5.equals("gender")) {
                                                                                if ("male".equals(string)) {
                                                                                    sb.append(qo6.M0(2131747073, null));
                                                                                } else if ("female".equals(string)) {
                                                                                    sb.append(qo6.M0(2131747134, null));
                                                                                }
                                                                            }
                                                                            sb.append(string);
                                                                        }
                                                                    }
                                                                }
                                                                hashMap4 = hashMap8;
                                                                jSONObject3 = jSONObject;
                                                            } catch (Exception unused) {
                                                            }
                                                        } else {
                                                            strArr5 = strArr3;
                                                            hashMap3 = hashMap7;
                                                            hashMap4 = hashMap8;
                                                            jSONObject3 = jSONObject;
                                                            sb = sb4;
                                                        }
                                                        i6++;
                                                        sb4 = sb;
                                                        strArr3 = strArr5;
                                                        hashMap7 = hashMap3;
                                                        hashMap8 = hashMap4;
                                                        jSONObject = jSONObject3;
                                                    }
                                                }
                                                strArr4 = strArr3;
                                                hashMap = hashMap7;
                                                hashMap2 = hashMap8;
                                                jSONObject2 = jSONObject;
                                                sb2 = sb4;
                                                i4 = i5 + 1;
                                                str4 = str2;
                                                sb4 = sb2;
                                                strArr7 = strArr4;
                                                hashMap7 = hashMap;
                                                hashMap8 = hashMap2;
                                                jSONObject4 = jSONObject2;
                                                z5 = true;
                                            } catch (Exception unused2) {
                                            }
                                        }
                                        String[] strArr8 = strArr7;
                                        i5 = i4;
                                        strArr3 = strArr8;
                                        jSONObject = jSONObject4;
                                        if (strArr3 != null) {
                                            keys = jSONObject.keys();
                                            while (keys.hasNext()) {
                                            }
                                            i6 = 0;
                                            while (i6 < strArr3.length) {
                                            }
                                        }
                                        strArr4 = strArr3;
                                        hashMap = hashMap7;
                                        hashMap2 = hashMap8;
                                        jSONObject2 = jSONObject;
                                        sb2 = sb4;
                                        i4 = i5 + 1;
                                        str4 = str2;
                                        sb4 = sb2;
                                        strArr7 = strArr4;
                                        hashMap7 = hashMap;
                                        hashMap8 = hashMap2;
                                        jSONObject4 = jSONObject2;
                                        z5 = true;
                                    } else if (hashMap8 == null) {
                                        jSONObject2 = jSONObject4;
                                        hashMap = hashMap7;
                                        hashMap2 = hashMap8;
                                        strArr4 = strArr7;
                                        sb2 = sb4;
                                        i5 = i4;
                                        i4 = i5 + 1;
                                        str4 = str2;
                                        sb4 = sb2;
                                        strArr7 = strArr4;
                                        hashMap7 = hashMap;
                                        hashMap8 = hashMap2;
                                        jSONObject4 = jSONObject2;
                                        z5 = true;
                                    } else {
                                        if (str3 != null) {
                                            jSONObject = new JSONObject(str3);
                                            i5 = i4;
                                            strArr3 = strArr6;
                                            if (strArr3 != null) {
                                            }
                                            strArr4 = strArr3;
                                            hashMap = hashMap7;
                                            hashMap2 = hashMap8;
                                            jSONObject2 = jSONObject;
                                            sb2 = sb4;
                                            i4 = i5 + 1;
                                            str4 = str2;
                                            sb4 = sb2;
                                            strArr7 = strArr4;
                                            hashMap7 = hashMap;
                                            hashMap8 = hashMap2;
                                            jSONObject4 = jSONObject2;
                                            z5 = true;
                                        }
                                        String[] strArr82 = strArr7;
                                        i5 = i4;
                                        strArr3 = strArr82;
                                        jSONObject = jSONObject4;
                                        if (strArr3 != null) {
                                        }
                                        strArr4 = strArr3;
                                        hashMap = hashMap7;
                                        hashMap2 = hashMap8;
                                        jSONObject2 = jSONObject;
                                        sb2 = sb4;
                                        i4 = i5 + 1;
                                        str4 = str2;
                                        sb4 = sb2;
                                        strArr7 = strArr4;
                                        hashMap7 = hashMap;
                                        hashMap8 = hashMap2;
                                        jSONObject4 = jSONObject2;
                                        z5 = true;
                                    }
                                }
                                sb = sb4;
                            }
                        }
                        strArr = null;
                        if (strArr2 == null) {
                        }
                        StringBuilder sb42 = sb;
                        String[] strArr62 = strArr;
                        i4 = 0;
                        JSONObject jSONObject42 = null;
                        String[] strArr72 = null;
                        while (i4 < 2) {
                        }
                        sb = sb42;
                    }
                    String[] strArr9 = new String[10];
                    strArr9[0] = "first_name";
                    strArr9[1] = "middle_name";
                    strArr9[i2] = "last_name";
                    strArr9[3] = "first_name_native";
                    strArr9[4] = "middle_name_native";
                    strArr9[5] = "last_name_native";
                    strArr9[6] = "birth_date";
                    strArr9[7] = "gender";
                    strArr2 = strArr9;
                    strArr2[8] = "country_code";
                    strArr2[9] = "residence_country_code";
                    if (i7 != 0) {
                    }
                    strArr = new String[i2];
                    strArr[0] = "document_no";
                    strArr[1] = "expiry_date";
                    if (strArr2 == null) {
                    }
                    StringBuilder sb422 = sb;
                    String[] strArr622 = strArr;
                    i4 = 0;
                    JSONObject jSONObject422 = null;
                    String[] strArr722 = null;
                    while (i4 < 2) {
                    }
                    sb = sb422;
                } else if (!(secureValueType3 instanceof TLRPC.TL_secureValueTypeAddress) || (((i3 = this.b) != 0 || z) && !(i3 == 8 && e8cVar2 == null))) {
                    strArr = null;
                    strArr2 = null;
                    if (strArr2 == null) {
                    }
                    StringBuilder sb4222 = sb;
                    String[] strArr6222 = strArr;
                    i4 = 0;
                    JSONObject jSONObject4222 = null;
                    String[] strArr7222 = null;
                    while (i4 < 2) {
                    }
                    sb = sb4222;
                } else {
                    strArr2 = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                    strArr = null;
                    if (strArr2 == null) {
                    }
                    StringBuilder sb42222 = sb;
                    String[] strArr62222 = strArr;
                    i4 = 0;
                    JSONObject jSONObject42222 = null;
                    String[] strArr72222 = null;
                    while (i4 < 2) {
                    }
                    sb = sb42222;
                }
            }
            if (sb != null) {
                sb3 = sb.toString();
            }
            sb3 = null;
        }
        if (z) {
            e8cVar3 = e8cVar;
            hashMap5 = (HashMap) this.y1.get(q1(e8cVar3.type));
        } else {
            e8cVar3 = e8cVar;
            hashMap5 = null;
        }
        if (e8cVar2 == null) {
            e8cVar4 = e8cVar2;
            hashMap6 = (HashMap) this.y1.get(q1(e8cVar4.type));
        } else {
            e8cVar4 = e8cVar2;
            hashMap6 = null;
        }
        if ((hashMap5 != null || hashMap5.size() <= 0) && (hashMap6 == null || hashMap6.size() <= 0)) {
            secureValueType = e8cVar3.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                    if (TextUtils.isEmpty(sb3)) {
                        if (e8cVar4 == null) {
                            sb3 = qo6.M0(2131747164, null);
                        } else if (this.b == 8) {
                            sb3 = qo6.M0(2131747141, null);
                        } else {
                            z3 = true;
                            if (i == 1) {
                                TLRPC.SecureValueType secureValueType4 = e8cVar4.type;
                                if (secureValueType4 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                    sb3 = qo6.M0(2131747190, null);
                                } else if (secureValueType4 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                    sb3 = qo6.M0(2131747186, null);
                                } else if (secureValueType4 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                    sb3 = qo6.M0(2131747176, null);
                                } else if (secureValueType4 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                    sb3 = qo6.M0(2131747174, null);
                                } else if (secureValueType4 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                    sb3 = qo6.M0(2131747188, null);
                                }
                            } else {
                                sb3 = qo6.M0(2131747165, null);
                            }
                        }
                        z4 = z2;
                        qh8Var2 = qh8Var;
                        z3 = true;
                    }
                    z3 = true;
                } else {
                    z3 = true;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
                        if (TextUtils.isEmpty(sb3)) {
                            sb3 = qo6.M0(2131747052, null);
                        }
                    } else if ((secureValueType instanceof TLRPC.TL_secureValueTypeEmail) && TextUtils.isEmpty(sb3)) {
                        sb3 = qo6.M0(2131747138, null);
                    }
                }
                z4 = z2;
                qh8Var2 = qh8Var;
            } else {
                if (TextUtils.isEmpty(sb3)) {
                    if (e8cVar4 == null) {
                        sb3 = qo6.M0(2131747055, null);
                    } else if (this.b == 8) {
                        sb3 = qo6.M0(2131747141, null);
                    } else if (i == 1) {
                        TLRPC.SecureValueType secureValueType5 = e8cVar4.type;
                        if (secureValueType5 instanceof TLRPC.TL_secureValueTypePassport) {
                            sb3 = qo6.M0(2131747125, null);
                        } else if (secureValueType5 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                            sb3 = qo6.M0(2131747126, null);
                        } else if (secureValueType5 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                            sb3 = qo6.M0(2131747128, null);
                        } else if (secureValueType5 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                            sb3 = qo6.M0(2131747127, null);
                        }
                    } else {
                        sb3 = qo6.M0(2131747129, null);
                    }
                    z4 = z2;
                    qh8Var2 = qh8Var;
                    z3 = true;
                }
                z3 = true;
                z4 = z2;
                qh8Var2 = qh8Var;
            }
        } else {
            sb3 = !z ? (String) this.z1.get(q1(e8cVar3.type)) : null;
            if (sb3 == null) {
                sb3 = (String) this.z1.get(q1(e8cVar4.type));
            }
            qh8Var2 = qh8Var;
            z3 = true;
            z4 = true;
        }
        qh8Var2.setValue(sb3);
        qsd.X(qh8Var2.b, !z4 ? ord.j7 : ord.t6, null);
        qh8Var2.setChecked((!z4 || this.b == 8 || (!z ? tL_secureValue != null : e8cVar4 != null) || (e8cVar4 != null && t12 == null)) ? z2 : z3);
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
        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        showDialog(dfVar);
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
        e8c e8cVar = this.J;
        HashMap hashMap = this.C1;
        if (e8cVar != null) {
            if (hashMap.containsKey("error_all") || hashMap.containsKey("error_document_all")) {
                K1(this.t0);
                return true;
            }
            fqd fqdVar = this.V;
            HashMap hashMap2 = this.r1;
            if (fqdVar != null) {
                ArrayList arrayList = this.m1;
                if (arrayList.isEmpty()) {
                    K1(this.V);
                    return true;
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    mga mgaVar = (mga) arrayList.get(i);
                    if (hashMap.containsKey("files" + o1(mgaVar))) {
                        K1((View) hashMap2.get(mgaVar));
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
            TLRPC.SecureValueType secureValueType = this.J.type;
            if (((secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) || (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense)) && (view = this.Z) != null) {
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
                    mga mgaVar2 = (mga) arrayList2.get(i2);
                    if (hashMap.containsKey("translation" + o1(mgaVar2))) {
                        K1((View) hashMap2.get(mgaVar2));
                        return true;
                    }
                }
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                editTextBoldCursorArr = this.c0;
            } else {
                xod xodVar = this.u0;
                editTextBoldCursorArr = (xodVar == null || xodVar.getVisibility() != 0) ? null : this.e0;
            }
            if (editTextBoldCursorArr != null) {
                int i4 = 0;
                while (i4 < editTextBoldCursorArr.length) {
                    boolean z2 = !TextUtils.isEmpty(editTextBoldCursorArr[i4].A0);
                    if (!hashMap.isEmpty()) {
                        TLRPC.SecureValueType secureValueType2 = this.I.type;
                        String str = "country_code";
                        if (!(secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
                            if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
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
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<m13, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<m13, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<m13, Float>) property3, 1.0f));
            } else {
                this.P.getContentView().setVisibility(0);
                this.P.setEnabled(true);
                AnimatorSet animatorSet3 = this.Q;
                m13 m13Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(m13Var, (Property<m13, Float>) property4, 0.1f);
                m13 m13Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(m13Var2, (Property<m13, Float>) property5, 0.1f);
                m13 m13Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(m13Var3, (Property<m13, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property6, 1.0f));
            }
            this.Q.addListener(new zg8(this, z2, b2));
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
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.T, (Property<m13, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<m13, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<m13, Float>) property9, 1.0f));
            } else {
                this.S.setVisibility(0);
                this.U.setEnabled(true);
                AnimatorSet animatorSet5 = this.Q;
                m13 m13Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(m13Var4, (Property<m13, Float>) property10, 0.1f);
                m13 m13Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(m13Var5, (Property<m13, Float>) property11, 0.1f);
                m13 m13Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(m13Var6, (Property<m13, Float>) property12, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property12, 1.0f));
            }
            this.Q.addListener(new zg8(this, z2, b));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str = (String) this.c1.get(this.w);
            String str2 = (String) pxa.n().get(this.w);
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
                        qsd.Z(this.q0, getParentActivity(), R.drawable.greydivider_bottom, ord.V6);
                        return;
                    } else {
                        qsd.Z(this.q0, getParentActivity(), R.drawable.greydivider, ord.V6);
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
                qsd.Z(this.q0, getParentActivity(), R.drawable.greydivider, ord.V6);
            }
            this.u0.setText(qo6.a0("PassportNativeInfo", null, 2131747063, str));
            String K0 = str2 != null ? qo6.K0("PassportLanguage_".concat(str2)) : null;
            or5 or5Var = this.n0;
            if (K0 != null) {
                or5Var.setText(qo6.a0("PassportNativeHeaderLang", null, 2131747064, K0));
            } else {
                or5Var.setText(qo6.M0(2131747065, null));
            }
            for (int i4 = 0; i4 < 3; i4++) {
                if (i4 == 0) {
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr3[i4].setHintText(qo6.M0(2131747069, null));
                    } else {
                        editTextBoldCursorArr3[i4].setHintText(qo6.a0("PassportNameCountry", null, 2131747067, str));
                    }
                } else if (i4 == 1) {
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr4[i4].setHintText(qo6.M0(2131747072, null));
                    } else {
                        editTextBoldCursorArr4[i4].setHintText(qo6.a0("PassportMidnameCountry", null, 2131747071, str));
                    }
                } else if (i4 == 2) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr5[i4].setHintText(qo6.M0(2131747023, null));
                    } else {
                        editTextBoldCursorArr5[i4].setHintText(qo6.a0("PassportSurnameCountry", null, 2131747022, str));
                    }
                }
            }
            if (z) {
                an.h3(new hg8(this, b));
            }
        }
    }

    public final void Z1(boolean z, String str, s28 s28Var, us4 us4Var, yg8 yg8Var) {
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
                        alertDialog$Builder.a.V = qo6.M0(R.string.AppName, null);
                        alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                        String M0 = qo6.M0(2131754228, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.X = M0;
                        this.P1 = showDialog(dfVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = us4Var;
                    this.J1 = s28Var;
                    this.L1 = yg8Var;
                    return;
                }
            }
        }
        euc eucVar = new euc();
        eucVar.phone_number = str;
        TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
        eucVar.settings = tL_codeSettings;
        tL_codeSettings.allow_flashcall = z3 && z2;
        tL_codeSettings.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (eucVar.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z4 = a41.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (eucVar.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                TLRPC.TL_codeSettings tL_codeSettings2 = eucVar.settings;
                if (isEmpty) {
                    tL_codeSettings2.unknown_number = true;
                    tL_codeSettings2.current_number = false;
                } else {
                    tL_codeSettings2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    TLRPC.TL_codeSettings tL_codeSettings3 = eucVar.settings;
                    if (!tL_codeSettings3.current_number) {
                        tL_codeSettings3.allow_flashcall = false;
                    }
                }
            } catch (Exception e) {
                eucVar.settings.allow_flashcall = false;
                mk4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(eucVar, new rw0((Object) this, str, (Object) yg8Var, (Object) eucVar, (byte) 13), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.y7));
        hashSet.add(Integer.valueOf(ord.x7));
        hashSet.add(Integer.valueOf(ord.vi));
        hashSet.add(Integer.valueOf(ord.C6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.m8));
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
                spannableStringBuilder.setSpan(new zw4(ord.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        e8c e8cVar = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (e8cVar != null) {
            aVar.setTitle(s1(e8cVar.type));
        } else {
            aVar.setTitle(qo6.M0(2131747057, null));
        }
        e2(2);
        e2(3);
        e2(1);
        e2(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1(Context context) {
        long j;
        byte b;
        String str;
        String str2;
        String str3;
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
            mk4.g(e, true);
        }
        xod xodVar = new xod(context);
        this.t0 = xodVar;
        int i = ord.V6;
        qsd.Z(xodVar, context, R.drawable.greydivider_top, i);
        byte b2 = 0;
        this.t0.setPadding(0, an.M(7.0f), 0, 0);
        this.g0.addView(this.t0, tzg.o(-1, -2));
        b1(true);
        e8c e8cVar = this.J;
        if (e8cVar != null) {
            TLRPC.SecureValueType secureValueType = e8cVar.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                this.actionBar.setTitle(qo6.M0(2131754668, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
                this.actionBar.setTitle(qo6.M0(2131754677, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                this.actionBar.setTitle(qo6.M0(2131754666, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                this.actionBar.setTitle(qo6.M0(2131754670, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                this.actionBar.setTitle(qo6.M0(2131754667, null));
            }
            or5 or5Var = new or5(context);
            this.n0 = or5Var;
            or5Var.setText(qo6.M0(2131747141, null));
            or5 or5Var2 = this.n0;
            int i2 = ord.X5;
            qsd.h(i2, null, or5Var2);
            j = 0;
            this.g0.addView(this.n0, tzg.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, tzg.o(-1, -2));
            fqd fqdVar = new fqd(context);
            this.V = fqdVar;
            e4a L0 = ord.L0(true);
            msd M = qsd.M(i2);
            int i3 = ord.c6;
            msd M2 = qsd.M(i3);
            fqdVar.setBackground(L0);
            qsd.j(fqdVar, L0, M, M2, null);
            this.g0.addView(this.V, tzg.o(-1, -2));
            this.V.setOnClickListener(new gg8(this, (byte) 7));
            xod xodVar2 = new xod(context);
            this.r0 = xodVar2;
            qsd.Z(xodVar2, context, R.drawable.greydivider, i);
            if (this.c != 0) {
                String M0 = qo6.M0(2131747192, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                TLRPC.SecureValueType secureValueType2 = this.J.type;
                if (secureValueType2 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                    String M02 = qo6.M0(2131747190, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                    String M03 = qo6.M0(2131747186, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                    String M04 = qo6.M0(2131747176, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                    String M05 = qo6.M0(2131747174, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                    String M06 = qo6.M0(2131747188, null);
                    this.D1 = M06;
                    str2 = M06;
                } else {
                    this.D1 = "";
                    str2 = "";
                }
            }
            HashMap hashMap = this.B1;
            HashMap hashMap2 = this.C1;
            String str4 = str2;
            if (hashMap != null) {
                String str5 = (String) hashMap.get("files_all");
                str4 = str2;
                if (str5 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                    spannableStringBuilder.append((CharSequence) "\n\n");
                    spannableStringBuilder.append((CharSequence) this.D1);
                    spannableStringBuilder.setSpan(new zw4(ord.j7, null), 0, str5.length(), 33);
                    hashMap2.put("files_all", "");
                    str4 = spannableStringBuilder;
                }
            }
            this.r0.setText(str4);
            this.g0.addView(this.r0, tzg.o(-1, -2));
            if (this.J.translation_required) {
                or5 or5Var3 = new or5(context);
                this.n0 = or5Var3;
                or5Var3.setText(qo6.M0(2131747020, null));
                qsd.h(i2, null, this.n0);
                this.g0.addView(this.n0, tzg.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, tzg.o(-1, -2));
                fqd fqdVar2 = new fqd(context);
                this.b0 = fqdVar2;
                e4a L02 = ord.L0(true);
                msd M3 = qsd.M(i2);
                msd M4 = qsd.M(i3);
                fqdVar2.setBackground(L02);
                qsd.j(fqdVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, tzg.o(-1, -2));
                this.b0.setOnClickListener(new gg8(this, (byte) 8));
                xod xodVar3 = new xod(context);
                this.s0 = xodVar3;
                qsd.Z(xodVar3, context, R.drawable.greydivider, i);
                if (this.c != 0) {
                    String M07 = qo6.M0(2131747168, null);
                    this.E1 = M07;
                    str3 = M07;
                } else {
                    TLRPC.SecureValueType secureValueType3 = this.J.type;
                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                        String M08 = qo6.M0(2131747173, null);
                        this.E1 = M08;
                        str3 = M08;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                        String M09 = qo6.M0(2131747171, null);
                        this.E1 = M09;
                        str3 = M09;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                        String M010 = qo6.M0(2131747170, null);
                        this.E1 = M010;
                        str3 = M010;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                        String M011 = qo6.M0(2131747169, null);
                        this.E1 = M011;
                        str3 = M011;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                        String M012 = qo6.M0(2131747172, null);
                        this.E1 = M012;
                        str3 = M012;
                    } else {
                        this.E1 = "";
                        str3 = "";
                    }
                }
                HashMap hashMap3 = this.B1;
                String str6 = str3;
                if (hashMap3 != null) {
                    String str7 = (String) hashMap3.get("translation_all");
                    str6 = str3;
                    if (str7 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                        spannableStringBuilder2.append((CharSequence) "\n\n");
                        spannableStringBuilder2.append((CharSequence) this.E1);
                        spannableStringBuilder2.setSpan(new zw4(ord.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, tzg.o(-1, -2));
            }
        } else {
            j = 0;
            this.actionBar.setTitle(qo6.M0(2131747167, null));
        }
        or5 or5Var4 = new or5(context);
        this.n0 = or5Var4;
        or5Var4.setText(qo6.M0(2131747166, null));
        qsd.h(ord.X5, null, this.n0);
        this.g0.addView(this.n0, tzg.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        int i4 = 0;
        while (true) {
            b = 10;
            if (i4 >= 6) {
                break;
            }
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i4] = editTextBoldCursor;
            qg8 qg8Var = new qg8(context, editTextBoldCursor, b2);
            qg8Var.setWillNotDraw(false);
            this.g0.addView(qg8Var, tzg.o(-1, -2));
            int i5 = ord.X5;
            qsd.h(i5, null, qg8Var);
            if (i4 == 5) {
                View view = new View(context);
                this.W = view;
                qsd.h(i5, null, view);
                this.g0.addView(this.W, tzg.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                qg8Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i4].setTag(Integer.valueOf(i4));
            this.c0[i4].setSupportRtlHint(true);
            this.c0[i4].setTextSize(1, 16.0f);
            qsd.A(this.c0[i4], ord.B6, null);
            qsd.z(this.c0[i4], ord.F6, null);
            this.c0[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i4];
            int i6 = ord.A6;
            qsd.X(editTextBoldCursor2, i6, null);
            this.c0[i4].setBackgroundDrawable(null);
            qsd.v(this.c0[i4], i6, null);
            this.c0[i4].setCursorSize(an.M(20.0f));
            this.c0[i4].setCursorWidth(1.5f);
            qsd.F(this.c0[i4], ord.e6, ord.f6, ord.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new ig8(this, (byte) 2));
                this.c0[i4].setInputType(0);
                this.c0[i4].setFocusable(false);
            } else {
                editTextBoldCursorArr[i4].setInputType(16385);
                this.c0[i4].setImeOptions(268435461);
            }
            byte b3 = 3;
            if (i4 == 0) {
                this.c0[i4].setHintText(qo6.M0(2131747025, null));
                str = "street_line1";
            } else if (i4 == 1) {
                this.c0[i4].setHintText(qo6.M0(2131747024, null));
                str = "street_line2";
            } else if (i4 == 2) {
                this.c0[i4].setHintText(qo6.M0(2131747045, null));
                str = "post_code";
            } else if (i4 == 3) {
                this.c0[i4].setHintText(qo6.M0(2131747160, null));
                str = "city";
            } else if (i4 == 4) {
                this.c0[i4].setHintText(qo6.M0(2131747026, null));
                str = "state";
            } else if (i4 == 5) {
                this.c0[i4].setHintText(qo6.M0(2131747159, null));
                str = "country_code";
            } else {
                i4++;
            }
            U1(this.w1, this.c0[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new rg8(this, editTextBoldCursor, str));
                this.c0[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                editTextBoldCursorArr2[i4].addTextChangedListener(new sg8(this, editTextBoldCursor, str, b2));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i4].setPadding(0, 0, 0, 0);
            this.c0[i4].setGravity((qo6.a0 ? 5 : 3) | 16);
            qg8Var.addView(this.c0[i4], tzg.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i4].setOnEditorActionListener(new jg8(this, b3));
            i4++;
        }
        iva ivaVar = new iva(context, (de9) null);
        this.p0 = ivaVar;
        this.g0.addView(ivaVar, tzg.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        long j2 = this.c;
        TLRPC.TL_secureValue tL_secureValue = this.M;
        if (((j2 == j && this.J != null) || this.L == null || this.z0) && tL_secureValue == null) {
            iva ivaVar2 = this.p0;
            int i7 = ord.V6;
            qsd.Z(ivaVar2, context, R.drawable.greydivider_bottom, i7);
            if (this.z0 && this.J != null) {
                qsd.Z(this.r0, context, R.drawable.greydivider_bottom, i7);
            }
        } else {
            if (tL_secureValue != null) {
                S0(tL_secureValue.files);
                U0(tL_secureValue.translation);
            }
            iva ivaVar3 = this.p0;
            int i8 = ord.V6;
            qsd.Z(ivaVar3, context, R.drawable.greydivider, i8);
            fqd fqdVar3 = new fqd(context);
            qsd.X(fqdVar3.getTextView(), ord.j7, null);
            e4a L03 = ord.L0(true);
            msd M5 = qsd.M(ord.X5);
            msd M6 = qsd.M(ord.c6);
            fqdVar3.setBackground(L03);
            qsd.j(fqdVar3, L03, M5, M6, null);
            if (this.J == null) {
                fqdVar3.b(qo6.M0(2131747152, null), false);
            } else {
                fqdVar3.b(qo6.M0(2131747157, null), false);
            }
            this.g0.addView(fqdVar3, tzg.o(-1, -2));
            fqdVar3.setOnClickListener(new gg8(this, b));
            iva ivaVar4 = new iva(context, (de9) null);
            this.p0 = ivaVar4;
            qsd.Z(ivaVar4, context, R.drawable.greydivider_bottom, i8);
            this.g0.addView(this.p0, tzg.o(-1, -2));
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
        if (u1(TLRPC.TL_secureValueTypePhone.class) || u1(TLRPC.TL_secureValueTypeEmail.class) || u1(TLRPC.TL_secureValueTypePersonalDetails.class) || u1(TLRPC.TL_secureValueTypePassport.class) || u1(TLRPC.TL_secureValueTypeInternalPassport.class) || u1(TLRPC.TL_secureValueTypeIdentityCard.class) || u1(TLRPC.TL_secureValueTypeDriverLicense.class) || u1(TLRPC.TL_secureValueTypeAddress.class) || u1(TLRPC.TL_secureValueTypeUtilityBill.class) || u1(TLRPC.TL_secureValueTypePassportRegistration.class) || u1(TLRPC.TL_secureValueTypeTemporaryRegistration.class) || u1(TLRPC.TL_secureValueTypeBankStatement.class) || u1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            this.B0.setVisibility(0);
        } else {
            this.B0.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x0724  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0a46  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        byte b;
        TLRPC.User user;
        krd krdVar;
        ArrayList arrayList;
        e8c e8cVar;
        e8c e8cVar2;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        TLRPC.User f;
        t42 t42Var;
        Context context2 = context;
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ch8(this));
        byte b2 = 5;
        int i2 = this.b;
        if (i2 == 7) {
            le leVar = new le(this, context2, b2);
            this.f0 = leVar;
            this.fragmentView = leVar;
            leVar.setFillViewport(true);
            an.z3(this.f0, ord.v0(null, ord.m8, false));
        } else {
            FrameLayout frameLayout = new FrameLayout(context2);
            this.fragmentView = frameLayout;
            qsd.h(ord.U6, null, frameLayout);
            zo3 zo3Var = new zo3(context2, b2);
            this.f0 = zo3Var;
            zo3Var.setFillViewport(true);
            an.z3(this.f0, ord.v0(null, ord.m8, false));
            frameLayout.addView(this.f0, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i2 == 0 ? 48.0f : 0.0f));
            LinearLayout linearLayout = new LinearLayout(context2);
            this.g0 = linearLayout;
            linearLayout.setOrientation(1);
            this.f0.addView(this.g0, new FrameLayout.LayoutParams(-1, -2));
        }
        if (i2 != 0 && i2 != 8) {
            this.P = this.actionBar.y().g(2, R.drawable.ic_ab_done, an.M(56.0f), qo6.M0(2131751277, null));
            m13 m13Var = new m13(context2, 1);
            this.R = m13Var;
            m13Var.setAlpha(0.0f);
            this.R.setScaleX(0.1f);
            this.R.setScaleY(0.1f);
            this.R.setVisibility(4);
            this.P.addView(this.R, tzg.c(-1.0f, -1));
            if ((i2 == 1 || i2 == 2) && (t42Var = this.V0) != null) {
                try {
                    if (t42Var.isShowing()) {
                        this.V0.dismiss();
                    }
                } catch (Exception unused) {
                }
                this.V0.C0();
                this.V0 = null;
            }
        }
        if (i2 == 5) {
            if (this.H != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= this.H.users.size()) {
                        f = null;
                        break;
                    }
                    TLRPC.User user2 = this.H.users.get(i3);
                    if (user2.id == this.c) {
                        f = user2;
                        break;
                    }
                    i3++;
                }
            } else {
                f = mfe.h(this.currentAccount).f();
            }
            FrameLayout frameLayout2 = (FrameLayout) this.fragmentView;
            this.actionBar.setTitle(qo6.M0(2131743686, null));
            w94 w94Var = new w94(context2, null);
            this.J0 = w94Var;
            w94Var.b();
            frameLayout2.addView(this.J0, tzg.c(-1.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context2);
            this.P0 = frameLayout3;
            this.g0.addView(frameLayout3, tzg.o(-1, 100));
            vg0 vg0Var = new vg0(context2);
            vg0Var.setRoundRadius(an.M(32.0f));
            this.P0.addView(vg0Var, tzg.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
            vg0Var.g(f, new je0(0, f));
            xod xodVar = new xod(context2);
            this.K0 = xodVar;
            xodVar.getTextView().setGravity(1);
            long j = this.c;
            xod xodVar2 = this.K0;
            if (j == 0) {
                xodVar2.setText(qo6.M0(2131747029, null));
            } else {
                xodVar2.setText(an.X2(qo6.a0("PassportRequest", null, 2131747043, zfe.k(f, true))));
            }
            ((FrameLayout.LayoutParams) this.K0.getTextView().getLayoutParams()).gravity = 1;
            this.g0.addView(this.K0, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
            ImageView imageView = new ImageView(context2);
            this.M0 = imageView;
            imageView.setImageResource(R.drawable.no_password);
            qsd.s(this.M0, ord.Ie, null, PorterDuff.Mode.MULTIPLY);
            this.g0.addView(this.M0, tzg.t(-2, -2, 49, 0, 13, 0, 0));
            TextView textView = new TextView(context2);
            this.N0 = textView;
            textView.setTextSize(1, 14.0f);
            this.N0.setGravity(1);
            this.N0.setPadding(an.M(21.0f), an.M(10.0f), an.M(21.0f), an.M(17.0f));
            qsd.X(this.N0, ord.v6, null);
            this.N0.setText(qo6.M0(2131743684, null));
            this.g0.addView(this.N0, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 21.0f, 10.0f, 21.0f, 0.0f));
            TextView textView2 = new TextView(context2);
            this.O0 = textView2;
            qsd.X(textView2, ord.l6, null);
            this.O0.setGravity(17);
            this.O0.setTextSize(1, 16.0f);
            this.O0.setTypeface(an.o());
            this.O0.setText(qo6.M0(2131743685, null));
            this.g0.addView(this.O0, tzg.d(-1, 24.0f, (qo6.a0 ? 5 : 3) | 48, 21.0f, 9.0f, 21.0f, 0.0f));
            this.O0.setOnClickListener(new gg8(this, (byte) 11));
            this.c0 = new EditTextBoldCursor[1];
            this.d0 = new ViewGroup[]{new FrameLayout(context2)};
            this.g0.addView(this.d0[0], tzg.o(-1, 50));
            qsd.h(ord.X5, null, this.d0[0]);
            this.c0[0] = new EditTextBoldCursor(context2);
            this.c0[0].setTag(0);
            this.c0[0].setTextSize(1, 16.0f);
            qsd.D(this.c0[0], ord.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[0];
            int i4 = ord.A6;
            qsd.X(editTextBoldCursor, i4, null);
            this.c0[0].setBackgroundDrawable(null);
            qsd.v(this.c0[0], i4, null);
            this.c0[0].setCursorSize(an.M(20.0f));
            this.c0[0].setCursorWidth(1.5f);
            this.c0[0].setInputType(e38.M1);
            this.c0[0].setMaxLines(1);
            this.c0[0].setLines(1);
            this.c0[0].setSingleLine(true);
            this.c0[0].setTransformationMethod(PasswordTransformationMethod.getInstance());
            this.c0[0].setTypeface(Typeface.DEFAULT);
            this.c0[0].setImeOptions(268435462);
            this.c0[0].setPadding(0, 0, 0, an.M(6.0f));
            this.c0[0].setGravity(qo6.a0 ? 5 : 3);
            this.d0[0].addView(this.c0[0], tzg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            this.c0[0].setOnEditorActionListener(new jg8(this, (byte) 4));
            this.c0[0].setCustomSelectionActionModeCallback(new gf8((byte) 2));
            xod xodVar3 = new xod(context2);
            this.L0 = xodVar3;
            qsd.Z(xodVar3, context2, R.drawable.greydivider_bottom, ord.V6);
            this.L0.setText(qo6.a0("PassportRequestPasswordInfo", null, 2131747042, new Object[0]));
            this.g0.addView(this.L0, tzg.o(-1, -2));
            TextView textView3 = new TextView(context2);
            this.Q0 = textView3;
            qsd.X(textView3, ord.k6, null);
            this.Q0.setTextSize(1, 14.0f);
            this.Q0.setText(qo6.M0(2131750509, null));
            this.Q0.setPadding(0, 0, 0, 0);
            this.g0.addView(this.Q0, tzg.t(-2, 30, (qo6.a0 ? 5 : 3) | 48, 21, 0, 21, 0));
            this.Q0.setOnClickListener(new gg8(this, (byte) 12));
            d2();
        } else if (i2 == 0) {
            if (this.H != null) {
                for (int i5 = 0; i5 < this.H.users.size(); i5++) {
                    TLRPC.User user3 = this.H.users.get(i5);
                    if (user3.id == this.c) {
                        user = user3;
                        break;
                    }
                }
            }
            user = null;
            FrameLayout frameLayout4 = (FrameLayout) this.fragmentView;
            this.actionBar.setTitle(qo6.M0(2131743686, null));
            this.actionBar.y().a(1, R.drawable.msg_info);
            if (user != null) {
                FrameLayout frameLayout5 = new FrameLayout(context2);
                this.g0.addView(frameLayout5, tzg.o(-1, 100));
                vg0 vg0Var2 = new vg0(context2);
                vg0Var2.setRoundRadius(an.M(32.0f));
                frameLayout5.addView(vg0Var2, tzg.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
                vg0Var2.g(user, new je0(0, user));
                xod xodVar4 = new xod(context2);
                this.r0 = xodVar4;
                qsd.Z(xodVar4, context2, R.drawable.greydivider_top, ord.V6);
                this.r0.setText(an.X2(qo6.a0("PassportRequest", null, 2131747043, zfe.k(user, true))));
                this.r0.getTextView().setGravity(1);
                ((FrameLayout.LayoutParams) this.r0.getTextView().getLayoutParams()).gravity = 1;
                this.g0.addView(this.r0, tzg.o(-1, -2));
            }
            or5 or5Var = new or5(context2);
            this.n0 = or5Var;
            or5Var.setText(qo6.M0(2131747041, null));
            qsd.h(ord.X5, null, this.n0);
            this.g0.addView(this.n0, tzg.o(-1, -2));
            TL_account.authorizationForm authorizationform = this.H;
            if (authorizationform != null) {
                int size = authorizationform.required_types.size();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                boolean z2 = false;
                int i6 = 0;
                boolean z3 = false;
                int i7 = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    d8c d8cVar = this.H.required_types.get(i8);
                    if (d8cVar instanceof e8c) {
                        e8c e8cVar3 = (e8c) d8cVar;
                        if (w1(e8cVar3.type)) {
                            arrayList4.add(e8cVar3);
                            i6++;
                        } else if (v1(e8cVar3.type)) {
                            arrayList5.add(e8cVar3);
                            i7++;
                        } else {
                            TLRPC.SecureValueType secureValueType = e8cVar3.type;
                            if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                                z2 = true;
                            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                                z3 = true;
                            }
                        }
                    } else if (d8cVar instanceof f8c) {
                        f8c f8cVar = (f8c) d8cVar;
                        if (!f8cVar.types.isEmpty()) {
                            d8c d8cVar2 = f8cVar.types.get(0);
                            if (d8cVar2 instanceof e8c) {
                                e8c e8cVar4 = (e8c) d8cVar2;
                                if (w1(e8cVar4.type)) {
                                    int size2 = f8cVar.types.size();
                                    for (int i9 = 0; i9 < size2; i9++) {
                                        d8c d8cVar3 = f8cVar.types.get(i9);
                                        if (d8cVar3 instanceof e8c) {
                                            arrayList4.add((e8c) d8cVar3);
                                        }
                                    }
                                    i6++;
                                } else if (v1(e8cVar4.type)) {
                                    int size3 = f8cVar.types.size();
                                    for (int i10 = 0; i10 < size3; i10++) {
                                        d8c d8cVar4 = f8cVar.types.get(i10);
                                        if (d8cVar4 instanceof e8c) {
                                            arrayList5.add((e8c) d8cVar4);
                                        }
                                    }
                                    i7++;
                                }
                            }
                        }
                    }
                }
                boolean z4 = !z2 || i6 > 1;
                boolean z5 = !z3 || i7 > 1;
                int i11 = 0;
                while (i11 < size) {
                    d8c d8cVar5 = this.H.required_types.get(i11);
                    if (d8cVar5 instanceof e8c) {
                        e8c e8cVar5 = (e8c) d8cVar5;
                        TLRPC.SecureValueType secureValueType2 = e8cVar5.type;
                        if ((secureValueType2 instanceof TLRPC.TL_secureValueTypePhone) || (secureValueType2 instanceof TLRPC.TL_secureValueTypeEmail)) {
                            e8cVar2 = e8cVar5;
                            arrayList = null;
                            z = false;
                        } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                            if (!z4) {
                                arrayList3 = arrayList4;
                                arrayList = arrayList3;
                                z = false;
                                e8cVar2 = e8cVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            e8cVar2 = e8cVar5;
                        } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                            if (!z5) {
                                arrayList3 = arrayList5;
                                arrayList = arrayList3;
                                z = false;
                                e8cVar2 = e8cVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            e8cVar2 = e8cVar5;
                        } else {
                            if (z4 && w1(secureValueType2)) {
                                arrayList2 = new ArrayList();
                                arrayList2.add(e8cVar5);
                                e8cVar5 = new e8c();
                                e8cVar5.type = new TLRPC.TL_secureValueTypePersonalDetails();
                            } else {
                                if (z5 && v1(e8cVar5.type)) {
                                    arrayList2 = new ArrayList();
                                    arrayList2.add(e8cVar5);
                                    e8cVar5 = new e8c();
                                    e8cVar5.type = new TLRPC.TL_secureValueTypeAddress();
                                }
                                i11++;
                            }
                            arrayList = arrayList2;
                            z = true;
                            e8cVar2 = e8cVar5;
                        }
                        T0(context, e8cVar2, arrayList, z, i11 != size + (-1));
                        i11++;
                    } else {
                        if (d8cVar5 instanceof f8c) {
                            f8c f8cVar2 = (f8c) d8cVar5;
                            if (!f8cVar2.types.isEmpty()) {
                                d8c d8cVar6 = f8cVar2.types.get(0);
                                if (d8cVar6 instanceof e8c) {
                                    e8c e8cVar6 = (e8c) d8cVar6;
                                    if ((z4 && w1(e8cVar6.type)) || (z5 && v1(e8cVar6.type))) {
                                        arrayList = new ArrayList();
                                        int size4 = f8cVar2.types.size();
                                        for (int i12 = 0; i12 < size4; i12++) {
                                            d8c d8cVar7 = f8cVar2.types.get(i12);
                                            if (d8cVar7 instanceof e8c) {
                                                arrayList.add((e8c) d8cVar7);
                                            }
                                        }
                                        if (w1(e8cVar6.type)) {
                                            e8cVar = new e8c();
                                            e8cVar.type = new TLRPC.TL_secureValueTypePersonalDetails();
                                        } else {
                                            e8cVar = new e8c();
                                            e8cVar.type = new TLRPC.TL_secureValueTypeAddress();
                                        }
                                        e8cVar2 = e8cVar;
                                        z = true;
                                        T0(context, e8cVar2, arrayList, z, i11 != size + (-1));
                                    }
                                }
                            }
                        }
                        i11++;
                    }
                }
                context2 = context;
            }
            if (user != null) {
                xod xodVar5 = new xod(context2);
                this.r0 = xodVar5;
                qsd.Z(xodVar5, context2, R.drawable.greydivider_bottom, ord.V6);
                xod xodVar6 = this.r0;
                int i13 = ord.v6;
                xodVar6.setLinkTextColorKey(i13);
                if (TextUtils.isEmpty(this.H.privacy_policy_url)) {
                    krdVar = null;
                    this.r0.setText(an.X2(qo6.a0("PassportNoPolicy", null, 2131747058, zfe.k(user, true), user.username)));
                } else {
                    String a0 = qo6.a0("PassportPolicy", null, 2131747046, zfe.k(user, true), user.username);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    int indexOf = a0.indexOf(42);
                    int lastIndexOf = a0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        this.r0.getTextView().setMovementMethod(new wm((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new ih8(this), indexOf, lastIndexOf - 1, 33);
                    }
                    this.r0.setText(spannableStringBuilder);
                    krdVar = null;
                }
                qsd.C(this.r0.getTextView(), i13, krdVar);
                this.r0.getTextView().setGravity(1);
                this.g0.addView(this.r0, tzg.o(-1, -2));
            }
            FrameLayout frameLayout6 = new FrameLayout(context2);
            this.U = frameLayout6;
            int i14 = ord.ai;
            int v0 = ord.v0(null, i14, false);
            int i15 = ord.bi;
            e4a e0 = ord.e0(v0, ord.v0(null, i15, false));
            msd M = qsd.M(i14);
            msd M2 = qsd.M(i15);
            frameLayout6.setBackground(e0);
            qsd.j(frameLayout6, e0, M, M2, null);
            frameLayout4.addView(this.U, tzg.e(-1, 48, 80));
            this.U.setOnClickListener(new gg8(this, (byte) 15));
            TextView textView4 = new TextView(context2);
            this.S = textView4;
            textView4.setCompoundDrawablePadding(an.M(8.0f));
            this.S.setCompoundDrawablesWithIntrinsicBounds(R.drawable.authorize, 0, 0, 0);
            qsd.X(this.S, ord.ci, null);
            this.S.setText(qo6.M0(2131747163, null));
            this.S.setTextSize(1, 14.0f);
            this.S.setGravity(17);
            this.S.setTypeface(an.o());
            this.U.addView(this.S, tzg.e(-2, -1, 17));
            m13 m13Var2 = new m13(context2, 0);
            this.T = m13Var2;
            m13Var2.setVisibility(4);
            this.U.addView(this.T, tzg.c(-1.0f, -1));
            View view = new View(context2);
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            frameLayout4.addView(view, tzg.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        } else if (i2 == 1) {
            f1(context);
            if (this.a == null) {
                this.a = n1();
            }
        } else if (i2 == 2) {
            c1(context);
            if (this.a == null) {
                this.a = n1();
            }
        } else if (i2 == 3) {
            h1(context);
        } else if (i2 == 4) {
            this.actionBar.setTitle(qo6.M0(2131747140, null));
            if (TextUtils.isEmpty(this.h1)) {
                i = -1;
            } else {
                fqd fqdVar = new fqd(context2);
                qsd.X(fqdVar.getTextView(), ord.k6, null);
                e4a L0 = ord.L0(true);
                msd M3 = qsd.M(ord.X5);
                msd M4 = qsd.M(ord.c6);
                fqdVar.setBackground(L0);
                qsd.j(fqdVar, L0, M3, M4, null);
                fqdVar.b(qo6.a0("PassportPhoneUseSame", null, 2131747049, this.h1), false);
                this.g0.addView(fqdVar, tzg.o(-1, -2));
                fqdVar.setOnClickListener(new gg8(this, (byte) 0));
                xod xodVar7 = new xod(context2);
                this.r0 = xodVar7;
                qsd.Z(xodVar7, context2, R.drawable.greydivider_bottom, ord.V6);
                this.r0.setText(qo6.M0(2131747048, null));
                i = -1;
                this.g0.addView(this.r0, tzg.o(-1, -2));
            }
            this.c0 = new EditTextBoldCursor[1];
            FrameLayout frameLayout7 = new FrameLayout(context2);
            this.g0.addView(frameLayout7, tzg.o(i, 50));
            qsd.h(ord.X5, null, frameLayout7);
            this.c0[0] = new EditTextBoldCursor(context2);
            this.c0[0].setTag(0);
            this.c0[0].setTextSize(1, 16.0f);
            qsd.D(this.c0[0], ord.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[0];
            int i16 = ord.A6;
            qsd.X(editTextBoldCursor2, i16, null);
            this.c0[0].setBackgroundDrawable(null);
            qsd.v(this.c0[0], i16, null);
            this.c0[0].setCursorSize(an.M(20.0f));
            this.c0[0].setCursorWidth(1.5f);
            this.c0[0].setInputType(33);
            this.c0[0].setImeOptions(268435462);
            this.c0[0].setHint(qo6.M0(2131746941, null));
            TLRPC.TL_secureValue tL_secureValue = this.L;
            if (tL_secureValue != null) {
                a8c a8cVar = tL_secureValue.plain_data;
                if (a8cVar instanceof b8c) {
                    b8c b8cVar = (b8c) a8cVar;
                    if (!TextUtils.isEmpty(b8cVar.email)) {
                        b = 0;
                        this.c0[0].setText(b8cVar.email);
                        EditTextBoldCursor editTextBoldCursor3 = this.c0[b];
                        editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                        this.c0[b].setPadding(b, b, b, an.M(6.0f));
                        this.c0[b].setGravity(!qo6.a0 ? 5 : 3);
                        frameLayout7.addView(this.c0[b], tzg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        this.c0[b].setOnEditorActionListener(new jg8(this, b));
                        xod xodVar8 = new xod(context2);
                        this.r0 = xodVar8;
                        qsd.Z(xodVar8, context2, R.drawable.greydivider_bottom, ord.V6);
                        this.r0.setText(qo6.M0(2131747137, null));
                        this.g0.addView(this.r0, tzg.o(-1, -2));
                    }
                }
            }
            b = 0;
            EditTextBoldCursor editTextBoldCursor32 = this.c0[b];
            editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
            this.c0[b].setPadding(b, b, b, an.M(6.0f));
            this.c0[b].setGravity(!qo6.a0 ? 5 : 3);
            frameLayout7.addView(this.c0[b], tzg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            this.c0[b].setOnEditorActionListener(new jg8(this, b));
            xod xodVar82 = new xod(context2);
            this.r0 = xodVar82;
            qsd.Z(xodVar82, context2, R.drawable.greydivider_bottom, ord.V6);
            this.r0.setText(qo6.M0(2131747137, null));
            this.g0.addView(this.r0, tzg.o(-1, -2));
        } else {
            HashMap hashMap = this.w1;
            if (i2 == 6) {
                this.actionBar.setTitle(qo6.M0(2131747140, null));
                this.c0 = new EditTextBoldCursor[1];
                FrameLayout frameLayout8 = new FrameLayout(context2);
                this.g0.addView(frameLayout8, tzg.o(-1, 50));
                qsd.h(ord.X5, null, frameLayout8);
                byte b3 = 0;
                this.c0[0] = new EditTextBoldCursor(context2);
                this.c0[0].setTag(0);
                this.c0[0].setTextSize(1, 16.0f);
                qsd.D(this.c0[0], ord.B6, null);
                EditTextBoldCursor editTextBoldCursor4 = this.c0[0];
                int i17 = ord.A6;
                qsd.X(editTextBoldCursor4, i17, null);
                this.c0[0].setBackgroundDrawable(null);
                qsd.v(this.c0[0], i17, null);
                this.c0[0].setCursorSize(an.M(20.0f));
                this.c0[0].setCursorWidth(1.5f);
                this.c0[0].setInputType(3);
                this.c0[0].setImeOptions(268435462);
                this.c0[0].setHint(qo6.M0(2131747139, null));
                EditTextBoldCursor editTextBoldCursor5 = this.c0[0];
                editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                this.c0[0].setPadding(0, 0, 0, an.M(6.0f));
                this.c0[0].setGravity(qo6.a0 ? 5 : 3);
                frameLayout8.addView(this.c0[0], tzg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                this.c0[0].setOnEditorActionListener(new jg8(this, (byte) 5));
                this.c0[0].addTextChangedListener(new dh8(this, b3));
                xod xodVar9 = new xod(context2);
                this.r0 = xodVar9;
                qsd.Z(xodVar9, context2, R.drawable.greydivider_bottom, ord.V6);
                this.r0.setText(qo6.a0("PassportEmailVerifyInfo", null, 2131747136, hashMap.get("email")));
                this.g0.addView(this.r0, tzg.o(-1, -2));
            } else if (i2 == 7) {
                this.actionBar.setTitle(qo6.M0(2131747053, null));
                FrameLayout frameLayout9 = new FrameLayout(context2);
                this.f0.addView(frameLayout9, tzg.x(-1, -2, 51));
                for (int i18 = 0; i18 < 3; i18++) {
                    nh8 nh8Var = new nh8(this, context2, i18 + 2);
                    h6b[] h6bVarArr = this.N1;
                    h6bVarArr[i18] = nh8Var;
                    nh8Var.setVisibility(8);
                    frameLayout9.addView(h6bVarArr[i18], tzg.d(-1, -1.0f, 51, an.S1() ? 26.0f : 18.0f, 30.0f, an.S1() ? 26.0f : 18.0f, 0.0f));
                }
                Bundle bundle = new Bundle();
                bundle.putString("phone", (String) hashMap.get("phone"));
                m1(bundle, this.O, false);
            } else if (i2 == 8) {
                g1(context);
            }
        }
        return this.fragmentView;
    }

    public final void d1() {
        if (getParentActivity() == null || this.V0 != null) {
            return;
        }
        t42 t42Var = new t42(getParentActivity(), this, false, false);
        this.V0 = t42Var;
        t42Var.g3 = new zo4((Object) this, (byte) 25);
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            TL_account.Password password = this.N;
            if (password == null || this.R0 != 0) {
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
            boolean z = password.has_password;
            xod xodVar = this.K0;
            if (!z) {
                xodVar.setVisibility(0);
                this.M0.setVisibility(0);
                this.N0.setVisibility(0);
                this.O0.setVisibility(0);
                this.P0.setVisibility(8);
                this.d0[0].setVisibility(8);
                this.P.setVisibility(8);
                this.Q0.setVisibility(8);
                this.L0.setVisibility(8);
                this.K0.setLayoutParams(tzg.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                this.J0.setVisibility(8);
                return;
            }
            xodVar.setVisibility(0);
            this.M0.setVisibility(8);
            this.N0.setVisibility(8);
            this.O0.setVisibility(8);
            this.J0.setVisibility(8);
            this.P0.setVisibility(0);
            this.d0[0].setVisibility(0);
            this.P.setVisibility(0);
            this.Q0.setVisibility(0);
            this.L0.setVisibility(0);
            this.K0.setLayoutParams(tzg.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            if (this.c0 != null) {
                TL_account.Password password2 = this.N;
                if (password2 == null || TextUtils.isEmpty(password2.hint)) {
                    this.c0[0].setHint(qo6.M0(2131748365, null));
                } else {
                    this.c0[0].setHint(this.N.hint);
                }
            }
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        ph8 ph8Var;
        t7 t7Var;
        if (i != e38.W1) {
            if (i == e38.X1 || i != e38.r0) {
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
                    TL_account.TL_password tL_password = new TL_account.TL_password();
                    this.N = tL_password;
                    tL_password.current_algo = (n6c) objArr[1];
                    tL_password.new_secure_algo = (w7c) objArr[2];
                    tL_password.secure_random = (byte[]) objArr[3];
                    tL_password.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    TL_account.Password password = this.N;
                    password.hint = (String) objArr[5];
                    password.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    password.srp_B = bArr;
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
        mga mgaVar = (mga) hashMap.get(str);
        if (mgaVar != null) {
            mgaVar.d = (TLRPC.TL_inputFile) objArr[1];
            hashMap.remove(str);
            if (hashMap.isEmpty() && (t7Var = this.P) != null) {
                t7Var.setEnabled(true);
                this.P.setAlpha(1.0f);
            }
            HashMap hashMap2 = this.r1;
            if (hashMap2 != null && (ph8Var = (ph8) hashMap2.get(mgaVar)) != null) {
                ph8Var.a(true);
            }
            HashMap hashMap3 = this.C1;
            if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                hashMap3.remove("error_document_all");
                b1(false);
            }
            byte b = mgaVar.i;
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
        t42 t42Var = this.V0;
        if (t42Var == null || this.visibleDialog != t42Var) {
            super.dismissCurrentDialog();
            return;
        }
        t42Var.s1.r0(false);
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
        alertDialog$Builder.j(qo6.M0(2131747396, null), new tt6(this, zArr, (byte) 17));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        String M0 = qo6.M0(R.string.AppName, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        boolean z = this.z0;
        e8c e8cVar = this.I;
        if (z && this.J == null && (e8cVar.type instanceof TLRPC.TL_secureValueTypeAddress)) {
            dfVar.X = qo6.M0(2131747158, null);
        } else if (z && this.J == null && (e8cVar.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
            dfVar.X = qo6.M0(2131747151, null);
        } else {
            dfVar.X = qo6.M0(2131747155, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            al2 al2Var = new al2(getParentActivity(), 1);
            e4a L0 = ord.L0(false);
            msd M = qsd.M(ord.c6);
            al2Var.setBackground(L0);
            qsd.j(al2Var, L0, null, M, null);
            TLRPC.SecureValueType secureValueType = e8cVar.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                al2Var.e(qo6.M0(2131747156, null), "", true, false, false);
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                al2Var.e(qo6.M0(2131747154, null), "", true, false, false);
            }
            al2Var.setPadding(qo6.a0 ? an.M(16.0f) : an.M(8.0f), 0, qo6.a0 ? an.M(8.0f) : an.M(16.0f), 0);
            frameLayout.addView(al2Var, tzg.e(-1, 48, 51));
            al2Var.setOnClickListener(new yf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(dfVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0072, code lost:
    
        if ((r1 instanceof org.telegram.tgnet.TLRPC.TL_secureValueTypeDriverLicense) == false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e2(int i) {
        TLRPC.SecureValueType secureValueType;
        boolean z = true;
        if (i == 0) {
            if (this.V != null) {
                int size = this.m1.size();
                fqd fqdVar = this.V;
                if (size >= 1) {
                    fqdVar.b(qo6.M0(2131747018, null), false);
                    return;
                } else {
                    fqdVar.b(qo6.M0(2131747017, null), false);
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            sod sodVar = this.a0;
            if (sodVar != null) {
                sodVar.setVisibility(this.n1 != null ? 8 : 0);
                return;
            }
            return;
        }
        if (i == 4) {
            if (this.b0 != null) {
                int size2 = this.o1.size();
                fqd fqdVar2 = this.b0;
                if (size2 >= 1) {
                    fqdVar2.b(qo6.M0(2131747018, null), false);
                    return;
                } else {
                    fqdVar2.b(qo6.M0(2131747017, null), false);
                    return;
                }
            }
            return;
        }
        if (i != 2) {
            if (i != 3 || this.Z == null) {
                return;
            }
            TLRPC.SecureValueType secureValueType2 = this.J.type;
            if ((secureValueType2 instanceof TLRPC.TL_secureValueTypeIdentityCard) || (secureValueType2 instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                this.j0.setVisibility(0);
                this.Z.setVisibility(this.q1 != null ? 8 : 0);
                return;
            } else {
                this.j0.setVisibility(8);
                this.Z.setVisibility(8);
                return;
            }
        }
        sod sodVar2 = this.Y;
        if (sodVar2 != null) {
            e8c e8cVar = this.J;
            if (e8cVar != null) {
                if (!e8cVar.selfie_required) {
                    TLRPC.SecureValueType secureValueType3 = e8cVar.type;
                    if (!(secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                    }
                }
                secureValueType = e8cVar.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePassport) || (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                    sodVar2.a(qo6.M0(2131747075, null), qo6.M0(2131747074, null), z);
                } else {
                    sodVar2.a(qo6.M0(2131747133, null), qo6.M0(2131747132, null), z);
                }
                this.Y.setVisibility(this.p1 != null ? 8 : 0);
            }
            z = false;
            secureValueType = e8cVar.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
            }
            sodVar2.a(qo6.M0(2131747075, null), qo6.M0(2131747074, null), z);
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
            mk4.g(e, true);
        }
        xod xodVar = new xod(context);
        this.t0 = xodVar;
        int i2 = ord.V6;
        qsd.Z(xodVar, context, R.drawable.greydivider_top, i2);
        this.t0.setPadding(0, an.M(7.0f), 0, 0);
        this.g0.addView(this.t0, tzg.o(-1, -2));
        b1(true);
        e8c e8cVar = this.J;
        byte b2 = 4;
        e8c e8cVar2 = this.I;
        byte b3 = 3;
        krd krdVar = null;
        if (e8cVar != null) {
            or5 or5Var = new or5(context);
            this.n0 = or5Var;
            if (this.z0) {
                or5Var.setText(qo6.M0(2131747141, null));
            } else {
                or5Var.setText(qo6.M0(2131747040, null));
            }
            or5 or5Var2 = this.n0;
            i = ord.X5;
            qsd.h(i, null, or5Var2);
            this.g0.addView(this.n0, tzg.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, tzg.o(-1, -2));
            sod sodVar = new sod(context);
            this.Y = sodVar;
            e4a L0 = ord.L0(true);
            msd M = qsd.M(i);
            int i3 = ord.c6;
            msd M2 = qsd.M(i3);
            sodVar.setBackground(L0);
            qsd.j(sodVar, L0, M, M2, null);
            this.g0.addView(this.Y, tzg.o(-1, -2));
            this.Y.setOnClickListener(new gg8(this, b));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, tzg.o(-1, -2));
            boolean z = this.J.selfie_required;
            sod sodVar2 = new sod(context);
            this.Z = sodVar2;
            e4a L02 = ord.L0(true);
            msd M3 = qsd.M(i);
            msd M4 = qsd.M(i3);
            sodVar2.setBackground(L02);
            qsd.j(sodVar2, L02, M3, M4, null);
            this.Z.a(qo6.M0(2131747037, null), qo6.M0(2131747036, null), z);
            this.g0.addView(this.Z, tzg.o(-1, -2));
            this.Z.setOnClickListener(new gg8(this, b3));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, tzg.o(-1, -2));
                sod sodVar3 = new sod(context);
                this.a0 = sodVar3;
                e4a L03 = ord.L0(true);
                msd M5 = qsd.M(i);
                msd M6 = qsd.M(i3);
                sodVar3.setBackground(L03);
                qsd.j(sodVar3, L03, M5, M6, null);
                this.a0.a(qo6.M0(2131747028, null), qo6.M0(2131747027, null), e8cVar2.translation_required);
                this.g0.addView(this.a0, tzg.o(-1, -2));
                this.a0.setOnClickListener(new gg8(this, b2));
            }
            xod xodVar2 = new xod(context);
            this.r0 = xodVar2;
            qsd.Z(xodVar2, context, R.drawable.greydivider, i2);
            this.r0.setText(qo6.M0(2131747054, null));
            this.g0.addView(this.r0, tzg.o(-1, -2));
            if (this.J.translation_required) {
                or5 or5Var3 = new or5(context);
                this.n0 = or5Var3;
                or5Var3.setText(qo6.M0(2131747020, null));
                qsd.h(i, null, this.n0);
                this.g0.addView(this.n0, tzg.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, tzg.o(-1, -2));
                fqd fqdVar = new fqd(context);
                this.b0 = fqdVar;
                e4a L04 = ord.L0(true);
                msd M7 = qsd.M(i);
                msd M8 = qsd.M(i3);
                fqdVar.setBackground(L04);
                qsd.j(fqdVar, L04, M7, M8, null);
                this.g0.addView(this.b0, tzg.o(-1, -2));
                this.b0.setOnClickListener(new gg8(this, (byte) 5));
                xod xodVar3 = new xod(context);
                this.s0 = xodVar3;
                qsd.Z(xodVar3, context, R.drawable.greydivider, i2);
                if (this.c != 0) {
                    String M0 = qo6.M0(2131747168, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    TLRPC.SecureValueType secureValueType = this.J.type;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
                        String M02 = qo6.M0(2131747178, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                        String M03 = qo6.M0(2131747181, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                        String M04 = qo6.M0(2131747183, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                        String M05 = qo6.M0(2131747184, null);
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
                        spannableStringBuilder.setSpan(new zw4(ord.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, tzg.o(-1, -2));
            }
        } else {
            fqd fqdVar2 = new fqd(context);
            this.v0 = fqdVar2;
            e4a L05 = ord.L0(true);
            int i4 = ord.X5;
            msd M9 = qsd.M(i4);
            msd M10 = qsd.M(ord.c6);
            fqdVar2.setBackground(L05);
            qsd.j(fqdVar2, L05, M9, M10, null);
            this.v0.b(qo6.M0(2131747035, null), false);
            this.g0.addView(this.v0, tzg.o(-1, -2));
            this.v0.setOnClickListener(new gg8(this, (byte) 6));
            xod xodVar4 = new xod(context);
            this.r0 = xodVar4;
            qsd.Z(xodVar4, context, R.drawable.greydivider, i2);
            this.r0.setText(qo6.M0(2131747034, null));
            this.g0.addView(this.r0, tzg.o(-1, -2));
            i = i4;
        }
        or5 or5Var4 = new or5(context);
        this.n0 = or5Var4;
        if (this.z0) {
            or5Var4.setText(qo6.M0(2131747143, null));
        } else {
            or5Var4.setText(qo6.M0(2131747057, null));
        }
        qsd.h(i, null, this.n0);
        this.g0.addView(this.n0, tzg.o(-1, -2));
        int i5 = 7;
        int i6 = this.J != null ? 9 : 7;
        this.c0 = new EditTextBoldCursor[i6];
        int i7 = 0;
        while (true) {
            HashMap hashMap2 = this.w1;
            if (i7 >= i6) {
                iva ivaVar = new iva(context, (de9) null);
                this.q0 = ivaVar;
                this.g0.addView(ivaVar, tzg.o(-1, -2));
                or5 or5Var5 = new or5(context);
                this.n0 = or5Var5;
                qsd.h(ord.X5, null, or5Var5);
                this.g0.addView(this.n0, tzg.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i8 = 0;
                for (int i9 = 3; i8 < i9; i9 = 3) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.e0[i8] = editTextBoldCursor;
                    qg8 qg8Var = new qg8(context, editTextBoldCursor, (byte) 2);
                    qg8Var.setWillNotDraw(false);
                    this.g0.addView(qg8Var, tzg.o(-1, 64));
                    int i10 = ord.X5;
                    qsd.h(i10, null, qg8Var);
                    if (i8 == 2) {
                        View view = new View(context);
                        this.X = view;
                        qsd.h(i10, null, view);
                        this.g0.addView(this.X, tzg.o(-1, 6));
                    }
                    this.e0[i8].setTag(Integer.valueOf(i8));
                    this.e0[i8].setSupportRtlHint(true);
                    this.e0[i8].setTextSize(1, 16.0f);
                    qsd.A(this.e0[i8], ord.B6, null);
                    EditTextBoldCursor editTextBoldCursor2 = this.e0[i8];
                    int i11 = ord.A6;
                    qsd.X(editTextBoldCursor2, i11, null);
                    qsd.z(this.e0[i8], ord.F6, null);
                    this.e0[i8].setTransformHintToHeader(true);
                    this.e0[i8].setBackgroundDrawable(null);
                    qsd.v(this.e0[i8], i11, null);
                    this.e0[i8].setCursorSize(an.M(20.0f));
                    this.e0[i8].setCursorWidth(1.5f);
                    qsd.F(this.e0[i8], ord.e6, ord.f6, ord.j7, null);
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
                        this.e0[i8].addTextChangedListener(new sg8(this, editTextBoldCursor, str, b4));
                    }
                    this.e0[i8].setPadding(0, 0, 0, 0);
                    this.e0[i8].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var.addView(this.e0[i8], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i8].setOnEditorActionListener(new jg8(this, (byte) 2));
                    i8++;
                }
                xod xodVar5 = new xod(context);
                this.u0 = xodVar5;
                this.g0.addView(xodVar5, tzg.o(-1, -2));
                long j = this.c;
                TLRPC.TL_secureValue tL_secureValue = this.M;
                if (((j == 0 && this.J != null) || this.L == null || this.z0) && tL_secureValue == null) {
                    qsd.Z(this.u0, context, R.drawable.greydivider_bottom, ord.V6);
                } else {
                    if (tL_secureValue != null) {
                        S0(tL_secureValue.files);
                        TLRPC.SecureFile secureFile = tL_secureValue.front_side;
                        if (secureFile instanceof TLRPC.TL_secureFile) {
                            R0((TLRPC.TL_secureFile) secureFile, 2);
                        }
                        TLRPC.SecureFile secureFile2 = tL_secureValue.reverse_side;
                        if (secureFile2 instanceof TLRPC.TL_secureFile) {
                            R0((TLRPC.TL_secureFile) secureFile2, 3);
                        }
                        TLRPC.SecureFile secureFile3 = tL_secureValue.selfie;
                        if (secureFile3 instanceof TLRPC.TL_secureFile) {
                            R0((TLRPC.TL_secureFile) secureFile3, 1);
                        }
                        U0(tL_secureValue.translation);
                    }
                    fqd fqdVar3 = new fqd(context);
                    qsd.X(fqdVar3.getTextView(), ord.j7, null);
                    e4a L06 = ord.L0(true);
                    msd M11 = qsd.M(ord.X5);
                    msd M12 = qsd.M(ord.c6);
                    fqdVar3.setBackground(L06);
                    qsd.j(fqdVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        fqdVar3.b(qo6.M0(2131747152, null), false);
                    } else {
                        fqdVar3.b(qo6.M0(2131747157, null), false);
                    }
                    this.g0.addView(fqdVar3, tzg.o(-1, -2));
                    fqdVar3.setOnClickListener(new gg8(this, (byte) 2));
                    xod xodVar6 = this.u0;
                    int i12 = ord.V6;
                    qsd.Z(xodVar6, context, R.drawable.greydivider, i12);
                    iva ivaVar2 = new iva(context, (de9) null);
                    this.p0 = ivaVar2;
                    qsd.Z(ivaVar2, context, R.drawable.greydivider_bottom, i12);
                    this.g0.addView(this.p0, tzg.o(-1, -2));
                }
                b2();
                Z0(false);
                return;
            }
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            this.c0[i7] = editTextBoldCursor4;
            qg8 qg8Var2 = new qg8(context, editTextBoldCursor4, b);
            qg8Var2.setWillNotDraw(false);
            this.g0.addView(qg8Var2, tzg.o(-1, 64));
            int i13 = ord.X5;
            qsd.h(i13, krdVar, qg8Var2);
            if (i7 == i6 - 1) {
                View view2 = new View(context);
                this.W = view2;
                qsd.h(i13, krdVar, view2);
                this.g0.addView(this.W, tzg.o(-1, 6));
            }
            if (this.z0 && this.J != null && i7 < i5) {
                qg8Var2.setVisibility(8);
                View view3 = this.W;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            this.c0[i7].setTag(Integer.valueOf(i7));
            this.c0[i7].setSupportRtlHint(true);
            this.c0[i7].setTextSize(1, 16.0f);
            qsd.A(this.c0[i7], ord.B6, null);
            EditTextBoldCursor editTextBoldCursor5 = this.c0[i7];
            int i14 = ord.A6;
            qsd.X(editTextBoldCursor5, i14, null);
            qsd.z(this.c0[i7], ord.F6, null);
            this.c0[i7].setTransformHintToHeader(true);
            this.c0[i7].setBackgroundDrawable(null);
            qsd.v(this.c0[i7], i14, null);
            this.c0[i7].setCursorSize(an.M(20.0f));
            this.c0[i7].setCursorWidth(1.5f);
            qsd.F(this.c0[i7], ord.e6, ord.f6, ord.j7, null);
            if (i7 == 5 || i7 == 6) {
                this.c0[i7].setOnTouchListener(new ig8(this, (byte) 0));
                this.c0[i7].setInputType(0);
            } else if (i7 == 3 || i7 == 8) {
                this.c0[i7].setOnTouchListener(new h8(this, context, (byte) 6));
                this.c0[i7].setInputType(0);
                this.c0[i7].setFocusable(false);
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i7 == 4) {
                    editTextBoldCursorArr[i7].setOnTouchListener(new ig8(this, b));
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
                    boolean z2 = e8cVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                    if (z2) {
                        editTextBoldCursorArr2[i7].setHintText(qo6.M0(2131747066, null));
                    } else {
                        editTextBoldCursorArr2[i7].setHintText(qo6.M0(2131747069, null));
                    }
                    str2 = "first_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6 = this.c0[i7];
                    editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
                    if (i7 != 0 || i7 == 2 || i7 == 1) {
                        this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    } else {
                        this.c0[i7].addTextChangedListener(new tg8(this, editTextBoldCursor4, str2, hashMap2));
                    }
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
                case 1:
                    boolean z3 = e8cVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                    if (z3) {
                        editTextBoldCursorArr3[i7].setHintText(qo6.M0(2131747070, null));
                    } else {
                        editTextBoldCursorArr3[i7].setHintText(qo6.M0(2131747072, null));
                    }
                    str2 = "middle_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62 = this.c0[i7];
                    editTextBoldCursor62.setSelection(editTextBoldCursor62.length());
                    if (i7 != 0) {
                        break;
                    }
                    this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
                case 2:
                    boolean z4 = e8cVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                    if (z4) {
                        editTextBoldCursorArr4[i7].setHintText(qo6.M0(2131747021, null));
                    } else {
                        editTextBoldCursorArr4[i7].setHintText(qo6.M0(2131747023, null));
                    }
                    str2 = "last_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622 = this.c0[i7];
                    editTextBoldCursor622.setSelection(editTextBoldCursor622.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
                case 3:
                    this.c0[i7].setHintText(qo6.M0(2131747162, null));
                    str2 = "birth_date";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222 = this.c0[i7];
                    editTextBoldCursor6222.setSelection(editTextBoldCursor6222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
                case 4:
                    this.c0[i7].setHintText(qo6.M0(2131747131, null));
                    str2 = "gender";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222 = this.c0[i7];
                    editTextBoldCursor62222.setSelection(editTextBoldCursor62222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
                case 5:
                    this.c0[i7].setHintText(qo6.M0(2131747161, null));
                    str2 = "country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222 = this.c0[i7];
                    editTextBoldCursor622222.setSelection(editTextBoldCursor622222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
                case 6:
                    this.c0[i7].setHintText(qo6.M0(2131747039, null));
                    str2 = "residence_country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222222 = this.c0[i7];
                    editTextBoldCursor6222222.setSelection(editTextBoldCursor6222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
                case 7:
                    this.c0[i7].setHintText(qo6.M0(2131747142, null));
                    str3 = "document_no";
                    String str7 = str3;
                    hashMap2 = hashMap3;
                    str2 = str7;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222222 = this.c0[i7];
                    editTextBoldCursor62222222.setSelection(editTextBoldCursor62222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
                case 8:
                    this.c0[i7].setHintText(qo6.M0(2131747135, null));
                    str3 = "expiry_date";
                    String str72 = str3;
                    hashMap2 = hashMap3;
                    str2 = str72;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222222 = this.c0[i7];
                    editTextBoldCursor622222222.setSelection(editTextBoldCursor622222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new sg8(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((qo6.a0 ? 5 : 3) | 16);
                    qg8Var2.addView(this.c0[i7], tzg.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new jg8(this, b));
                    break;
            }
            i7++;
            i5 = 7;
            krdVar = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(Context context) {
        e8c e8cVar;
        ArrayList arrayList;
        boolean z;
        rh8 rh8Var = this;
        Context context2 = context;
        rh8Var.actionBar.setTitle(qo6.M0(2131743686, null));
        rh8Var.actionBar.y().a(1, R.drawable.msg_info);
        or5 or5Var = new or5(context2);
        rh8Var.n0 = or5Var;
        or5Var.setText(qo6.M0(2131747044, null));
        or5 or5Var2 = rh8Var.n0;
        int i = ord.X5;
        qsd.h(i, null, or5Var2);
        rh8Var.g0.addView(rh8Var.n0, tzg.o(-1, -2));
        iva ivaVar = new iva(context2, (de9) null);
        rh8Var.p0 = ivaVar;
        int i2 = ord.V6;
        qsd.Z(ivaVar, context2, R.drawable.greydivider, i2);
        rh8Var.g0.addView(rh8Var.p0, tzg.o(-1, -2));
        fqd fqdVar = new fqd(context2);
        rh8Var.B0 = fqdVar;
        e4a L0 = ord.L0(true);
        msd M = qsd.M(i);
        int i3 = ord.c6;
        msd M2 = qsd.M(i3);
        fqdVar.setBackground(L0);
        qsd.j(fqdVar, L0, M, M2, null);
        rh8Var.B0.b(qo6.M0(2131747061, null), true);
        rh8Var.g0.addView(rh8Var.B0, tzg.o(-1, -2));
        rh8Var.B0.setOnClickListener(new gg8(rh8Var, (byte) 9));
        fqd fqdVar2 = new fqd(context2);
        rh8Var.C0 = fqdVar2;
        qsd.X(fqdVar2.getTextView(), ord.j7, null);
        qsd.R(rh8Var.C0, ord.L0(true), qsd.M(i), qsd.M(i3), null);
        rh8Var.C0.b(qo6.M0(2131743683, null), false);
        rh8Var.g0.addView(rh8Var.C0, tzg.o(-1, -2));
        rh8Var.C0.setOnClickListener(new gg8(rh8Var, (byte) 13));
        iva ivaVar2 = new iva(context2, (de9) null);
        rh8Var.D0 = ivaVar2;
        qsd.Z(ivaVar2, context2, R.drawable.greydivider_bottom, i2);
        rh8Var.g0.addView(rh8Var.D0, tzg.o(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context2);
        rh8Var.E0 = linearLayout;
        linearLayout.setOrientation(1);
        rh8Var.E0.setGravity(17);
        qsd.Z(rh8Var.E0, context2, R.drawable.greydivider_bottom, i2);
        boolean S1 = an.S1();
        LinearLayout linearLayout2 = rh8Var.g0;
        LinearLayout linearLayout3 = rh8Var.E0;
        if (S1) {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, an.M(528.0f) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        } else {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, an.q.y - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        }
        ImageView imageView = new ImageView(context2);
        rh8Var.F0 = imageView;
        imageView.setImageResource(R.drawable.no_passport);
        qsd.s(rh8Var.F0, ord.lj, null, PorterDuff.Mode.MULTIPLY);
        rh8Var.E0.addView(rh8Var.F0, tzg.o(-2, -2));
        TextView textView = new TextView(context2);
        rh8Var.G0 = textView;
        int i4 = ord.t6;
        qsd.X(textView, i4, null);
        rh8Var.G0.setGravity(17);
        rh8Var.G0.setTextSize(1, 15.0f);
        rh8Var.G0.setTypeface(an.o());
        rh8Var.G0.setText(qo6.M0(2131747062, null));
        TextView l = de9.l(rh8Var.E0, rh8Var.G0, tzg.t(-2, -2, 17, 0, 16, 0, 0), context2);
        rh8Var.H0 = l;
        qsd.X(l, i4, null);
        rh8Var.H0.setGravity(17);
        rh8Var.H0.setTextSize(1, 14.0f);
        rh8Var.H0.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
        rh8Var.H0.setText(qo6.M0(2131747060, null));
        TextView l2 = de9.l(rh8Var.E0, rh8Var.H0, tzg.t(-2, -2, 17, 0, 14, 0, 0), context2);
        rh8Var.I0 = l2;
        int i5 = ord.k6;
        qsd.X(l2, i5, null);
        rh8Var.I0.setPadding(an.M(12.0f), an.M(4.0f), an.M(12.0f), an.M(4.0f));
        qsd.R(rh8Var.I0, ord.d0(gr2.p(ord.v0(null, i5, false), 32), 7, -1), null, qsd.g(i5, 32), null);
        rh8Var.I0.setGravity(17);
        rh8Var.I0.setTextSize(1, 15.0f);
        rh8Var.I0.setTypeface(an.o());
        rh8Var.I0.setGravity(17);
        rh8Var.I0.setText(qo6.M0(2131747061, null).toUpperCase());
        rh8Var.E0.addView(rh8Var.I0, tzg.t(-2, 30, 17, 0, 12, 0, 0));
        rh8Var.I0.setOnClickListener(new gg8(rh8Var, (byte) 14));
        int size = rh8Var.H.values.size();
        int i6 = 0;
        while (i6 < size) {
            TLRPC.TL_secureValue tL_secureValue = rh8Var.H.values.get(i6);
            if (w1(tL_secureValue.type)) {
                arrayList = new ArrayList();
                e8c e8cVar2 = new e8c();
                e8cVar2.type = tL_secureValue.type;
                e8cVar2.selfie_required = true;
                e8cVar2.translation_required = true;
                arrayList.add(e8cVar2);
                e8cVar = new e8c();
                e8cVar.type = new TLRPC.TL_secureValueTypePersonalDetails();
            } else if (v1(tL_secureValue.type)) {
                arrayList = new ArrayList();
                e8c e8cVar3 = new e8c();
                e8cVar3.type = tL_secureValue.type;
                e8cVar3.translation_required = true;
                arrayList.add(e8cVar3);
                e8cVar = new e8c();
                e8cVar.type = new TLRPC.TL_secureValueTypeAddress();
            } else {
                e8c e8cVar4 = new e8c();
                e8cVar4.type = tL_secureValue.type;
                e8cVar = e8cVar4;
                arrayList = null;
                z = false;
                rh8Var.T0(context2, e8cVar, arrayList, z, i6 != size + (-1));
                i6++;
                rh8Var = this;
                context2 = context;
            }
            z = true;
            rh8Var.T0(context2, e8cVar, arrayList, z, i6 != size + (-1));
            i6++;
            rh8Var = this;
            context2 = context;
        }
        c2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        arrayList.add(new ssd(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.w8));
        arrayList.add(new ssd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new ssd((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X6));
            i2++;
        }
        Iterator it = this.r1.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new ssd((ph8) ((Map.Entry) it.next()).getValue(), TLObject.FLAG_28, new Class[]{ph8.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
        }
        int i3 = ord.X5;
        arrayList.add(new ssd(this.g0, TLObject.FLAG_28, new Class[]{sod.class}, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.g0, TLObject.FLAG_28, new Class[]{fqd.class}, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.g0, TLObject.FLAG_28, new Class[]{qh8.class}, (Paint) null, (Drawable[]) null, (rsd) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new ssd((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
                arrayList.add(new ssd(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.F6));
                arrayList.add(new ssd(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
                arrayList.add(new ssd(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
                arrayList.add(new ssd(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.j7));
                i4++;
            }
        } else {
            arrayList.add(new ssd((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.A6));
            arrayList.add(new ssd((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.B6));
            arrayList.add(new ssd((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.F6));
            arrayList.add(new ssd((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
            arrayList.add(new ssd((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
            arrayList.add(new ssd((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new ssd((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.X5));
                arrayList.add(new ssd(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.F6));
                arrayList.add(new ssd(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
                arrayList.add(new ssd(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
                arrayList.add(new ssd(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.j7));
                i++;
            }
        }
        arrayList.add(new ssd(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.b6));
        arrayList.add(new ssd(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.ai));
        arrayList.add(new ssd(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(qo6.M0(2131747053, null));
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
            mk4.g(e, true);
        }
        Collections.sort(this.Y0, new wa((byte) 9));
        String str3 = mfe.h(this.currentAccount).f().phone;
        fqd fqdVar = new fqd(context);
        qsd.X(fqdVar.getTextView(), ord.k6, null);
        e4a L0 = ord.L0(true);
        int i = ord.X5;
        msd M = qsd.M(i);
        msd M2 = qsd.M(ord.c6);
        fqdVar.setBackground(L0);
        qsd.j(fqdVar, L0, M, M2, null);
        fqdVar.b(qo6.a0("PassportPhoneUseSame", null, 2131747049, wn8.g().f("+" + str3)), false);
        this.g0.addView(fqdVar, tzg.o(-1, -2));
        fqdVar.setOnClickListener(new gg8(this, (byte) 16));
        xod xodVar = new xod(context);
        this.r0 = xodVar;
        qsd.Z(xodVar, context, R.drawable.greydivider_bottom, ord.V6);
        this.r0.setText(qo6.M0(2131747047, null));
        this.g0.addView(this.r0, tzg.o(-1, -2));
        or5 or5Var = new or5(context);
        this.n0 = or5Var;
        or5Var.setText(qo6.M0(2131747050, null));
        qsd.h(i, null, this.n0);
        this.g0.addView(this.n0, tzg.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new is5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = de9.j(context, 0);
                this.g0.addView(frameLayout, tzg.o(-1, 50));
                qsd.h(ord.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, tzg.o(-1, 50));
                qsd.h(ord.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            qsd.D(this.c0[i2], ord.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = ord.A6;
            qsd.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            qsd.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(an.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new ig8(this, b));
                this.c0[i2].setText(qo6.M0(2131752057, null));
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
                qsd.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, tzg.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(an.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], tzg.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new dh8(this, b2));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(qo6.M0(2131746937, null));
                    frameLayout.addView(this.c0[i2], tzg.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new io2(this, b));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, an.M(6.0f));
                    this.c0[i2].setGravity(qo6.a0 ? 5 : 3);
                    frameLayout.addView(this.c0[i2], tzg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new jg8(this, (byte) 6));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new y6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                qsd.h(ord.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            xod xodVar2 = new xod(context);
            this.r0 = xodVar2;
            qsd.Z(xodVar2, context, R.drawable.greydivider_bottom, ord.V6);
            this.r0.setText(qo6.M0(2131747051, null));
            this.g0.addView(this.r0, tzg.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        xod xodVar22 = new xod(context);
        this.r0 = xodVar22;
        qsd.Z(xodVar22, context, R.drawable.greydivider_bottom, ord.V6);
        this.r0.setText(qo6.M0(2131747051, null));
        this.g0.addView(this.r0, tzg.o(-1, -2));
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
        byte[] r = Utilities.r(bArr5, bArr2);
        byte[] bArr6 = new byte[32];
        System.arraycopy(r, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(r, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(bArr, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        return bArr8;
    }

    public final void k1(final e8c e8cVar, final e8c e8cVar2, final ArrayList arrayList, final boolean z, final hg8 hg8Var, final kg8 kg8Var, final boolean z2) {
        if (e8cVar == null) {
            return;
        }
        wrc wrcVar = new wrc();
        if (!z2 || e8cVar2 == null) {
            if (z) {
                wrcVar.types.add(e8cVar.type);
            }
            if (e8cVar2 != null) {
                wrcVar.types.add(e8cVar2.type);
            }
        } else {
            wrcVar.types.add(e8cVar2.type);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wrcVar, new RequestDelegate() { // from class: pg8
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new lm7(rh8.this, tL_error, kg8Var, z2, e8cVar2, e8cVar, z, arrayList, hg8Var));
            }
        });
    }

    public final jq2 l1(byte[] bArr) {
        byte[] r1 = r1();
        int nextInt = Utilities.b.nextInt(e38.l3) + 32;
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
        byte[] o = Utilities.o(length, bArr3);
        byte[] r = Utilities.r(r1, o);
        byte[] bArr4 = new byte[32];
        System.arraycopy(r, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(r, 32, bArr5, 0, 16);
        Utilities.b(bArr3, bArr4, bArr5, 0, length, 0, 1);
        byte[] bArr6 = new byte[32];
        System.arraycopy(this.i1, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(this.i1, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(this.g1, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        byte[] r2 = Utilities.r(bArr8, o);
        byte[] bArr9 = new byte[32];
        System.arraycopy(r2, 0, bArr9, 0, 32);
        byte[] bArr10 = new byte[16];
        System.arraycopy(r2, 32, bArr10, 0, 16);
        byte[] bArr11 = new byte[32];
        System.arraycopy(r1, 0, bArr11, 0, 32);
        Utilities.b(bArr11, bArr9, bArr10, 0, 32, 0, 1);
        jq2 jq2Var = new jq2((byte) 10, false);
        jq2Var.d = bArr3;
        jq2Var.b = bArr11;
        jq2Var.e = o;
        jq2Var.c = r1;
        jq2Var.f = new nga(bArr4, bArr5);
        return jq2Var;
    }

    public final void m1(Bundle bundle, TLRPC.TL_auth_sentCode tL_auth_sentCode, boolean z) {
        bundle.putString("phoneHash", tL_auth_sentCode.phone_code_hash);
        hic hicVar = tL_auth_sentCode.next_type;
        if (hicVar == hic.a) {
            bundle.putInt("nextType", 4);
        } else if (hicVar == hic.b) {
            bundle.putInt("nextType", 3);
        } else if (hicVar == hic.e) {
            bundle.putInt("nextType", 2);
        }
        int i = tL_auth_sentCode.timeout;
        if (i == 0) {
            i = 60;
            tL_auth_sentCode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", tL_auth_sentCode.type.length);
            V1(bundle, 2, z);
        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", tL_auth_sentCode.type.pattern);
            V1(bundle, 1, z);
        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSms) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", tL_auth_sentCode.type.length);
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
            sb.append(((mga) arrayList.get(i3)).b.id);
        }
        mga mgaVar = this.p1;
        if (mgaVar != null) {
            sb.append(mgaVar.b.id);
        }
        mga mgaVar2 = this.q1;
        if (mgaVar2 != null) {
            sb.append(mgaVar2.b.id);
        }
        mga mgaVar3 = this.n1;
        if (mgaVar3 != null) {
            sb.append(mgaVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((mga) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                d1();
                t42 t42Var = this.V0;
                if (t42Var != null) {
                    t42Var.s1.F0(i, intent, this.U0);
                }
                this.U0 = null;
                return;
            }
            if (i == 1) {
                if (intent == null || intent.getData() == null) {
                    if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), qo6.M0(2131743282, null), 0).show();
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    vpa vpaVar = new vpa();
                    vpaVar.a = intent.getData();
                    arrayList.add(vpaVar);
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
                h6b[] h6bVarArr = this.N1;
                h6bVarArr[b].c(true);
                for (h6b h6bVar : h6bVarArr) {
                    if (h6bVar != null) {
                        h6bVar.e();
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
        e38.f(this.currentAccount).b(this, e38.W1);
        e38.f(this.currentAccount).b(this, e38.X1);
        e38.f(this.currentAccount).b(this, e38.r0);
        e38.f(this.currentAccount).b(this, e38.t0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        e38.f(this.currentAccount).n(this, e38.W1);
        e38.f(this.currentAccount).n(this, e38.X1);
        e38.f(this.currentAccount).n(this, e38.r0);
        e38.f(this.currentAccount).n(this, e38.t0);
        int i = 0;
        V0(false);
        t42 t42Var = this.V0;
        if (t42Var != null) {
            t42Var.d();
            this.V0.C0();
        }
        if (this.b == 7) {
            while (true) {
                h6b[] h6bVarArr = this.N1;
                if (i >= h6bVarArr.length) {
                    break;
                }
                h6b h6bVar = h6bVarArr[i];
                if (h6bVar != null) {
                    h6bVar.e();
                }
                i++;
            }
            df dfVar = this.O1;
            if (dfVar != null) {
                try {
                    dfVar.dismiss();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        t42 t42Var = this.V0;
        if (t42Var != null) {
            t42Var.F0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        t42 t42Var;
        fqd fqdVar;
        int i2 = this.b;
        if ((i2 != 1 && i2 != 2) || (t42Var = this.V0) == null) {
            if (i2 == 3 && i == 6) {
                Z1(false, this.I1, this.J1, this.K1, this.L1);
                return;
            }
            return;
        }
        byte b = 0;
        if (i == 17) {
            t42Var.s1.l0(false);
            return;
        }
        if (i == 21) {
            if (getParentActivity() == null || iArr == null || iArr.length == 0 || iArr[0] == 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = qo6.M0(R.string.AppName, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            dfVar.X = qo6.M0(2131746877, null);
            alertDialog$Builder.g(qo6.M0(2131746865, null), new kg8(this, b));
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Q1(0);
            return;
        }
        if (i != 22 || iArr == null || iArr.length <= 0 || iArr[0] != 0 || (fqdVar = this.v0) == null) {
            return;
        }
        fqdVar.callOnClick();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        super.onResume();
        t42 t42Var = this.V0;
        if (t42Var != null) {
            t42Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null) {
            byte b = 0;
            ViewGroup viewGroup = viewGroupArr[0];
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                this.c0[0].requestFocus();
                an.J3(this.c0[0]);
                an.i3(new hg8(this, b), 200L);
            }
        }
        an.a3(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.f0;
            boolean z = false;
            if (scrollView != null) {
                an.z3(scrollView, ord.v0(null, ord.m8, false));
            }
            int i = this.b;
            boolean z2 = i == 2 || i == 1;
            int v0 = ord.v0(null, ord.e6, false);
            int v02 = ord.v0(null, ord.f6, false);
            int v03 = ord.v0(null, ord.j7, false);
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
            mk4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            an.h3(new hg8(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.d0[0].getVisibility() == 0) {
                    this.c0[0].requestFocus();
                    an.J3(this.c0[0]);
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
                an.J3(this.c0[0]);
                return;
            }
            return;
        }
        if (i == 6) {
            if (z) {
                this.c0[0].requestFocus();
                an.J3(this.c0[0]);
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

    public final TLRPC.TL_secureValue t1(e8c e8cVar, boolean z) {
        String[] strArr;
        if (e8cVar == null) {
            return null;
        }
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_secureValue tL_secureValue = this.H.values.get(i);
            if (e8cVar.type.getClass() == tL_secureValue.type.getClass()) {
                if (z) {
                    if (e8cVar.selfie_required && !(tL_secureValue.selfie instanceof TLRPC.TL_secureFile)) {
                        return null;
                    }
                    if (e8cVar.translation_required && tL_secureValue.translation.isEmpty()) {
                        return null;
                    }
                    if (v1(e8cVar.type) && tL_secureValue.files.isEmpty()) {
                        return null;
                    }
                    if (w1(e8cVar.type) && !(tL_secureValue.front_side instanceof TLRPC.TL_secureFile)) {
                        return null;
                    }
                    TLRPC.SecureValueType secureValueType = e8cVar.type;
                    if (((secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) || (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard)) && !(tL_secureValue.reverse_side instanceof TLRPC.TL_secureFile)) {
                        return null;
                    }
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                        strArr = e8cVar.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                        strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                    }
                    try {
                        v7c v7cVar = tL_secureValue.data;
                        JSONObject jSONObject = new JSONObject(i1(v7cVar.data, j1(v7cVar.secret, v7cVar.data_hash), tL_secureValue.data.data_hash));
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            if (!jSONObject.has(strArr[i2]) || TextUtils.isEmpty(jSONObject.getString(strArr[i2]))) {
                                return null;
                            }
                        }
                    } catch (Throwable unused) {
                        return null;
                    }
                }
                return tL_secureValue;
            }
        }
        return null;
    }

    public final boolean u1(Class cls) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type.getClass() == cls) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ void x1(mga mgaVar, int i, ph8 ph8Var, String str) {
        String str2 = mgaVar.c;
        this.r1.remove(mgaVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(ph8Var);
        } else if (i == 4) {
            this.o1.remove(mgaVar);
            this.l0.removeView(ph8Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(ph8Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(ph8Var);
        } else {
            this.m1.remove(mgaVar);
            this.h0.removeView(ph8Var);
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
                hk4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final /* synthetic */ void y1() {
        wrc wrcVar = new wrc();
        for (int i = 0; i < this.H.values.size(); i++) {
            wrcVar.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wrcVar, new lg8(this, (byte) 2));
    }

    public final /* synthetic */ void z1() {
        g31.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(mfe.h(this.currentAccount).d()));
    }

    public rh8(int i, TL_account.authorizationForm authorizationform, TL_account.Password password, e8c e8cVar, TLRPC.TL_secureValue tL_secureValue, e8c e8cVar2, TLRPC.TL_secureValue tL_secureValue2, HashMap hashMap, HashMap hashMap2) {
        super(null);
        this.s = "";
        this.w = "";
        byte b = 3;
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
        this.H1 = new ug8(this);
        this.b = i;
        this.H = authorizationform;
        this.I = e8cVar;
        if (e8cVar != null) {
            this.y0 = e8cVar.native_names;
        }
        this.L = tL_secureValue;
        this.J = e8cVar2;
        this.M = tL_secureValue2;
        this.N = password;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new h6b[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        if (i == 5) {
            if (mfe.h(this.currentAccount).n0 != null && mfe.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = mfe.h(this.currentAccount).n0;
                this.T0 = mfe.h(this.currentAccount).o0;
            }
            TL_account.Password password2 = this.N;
            if (password2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.n0(password2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (pxa.e0 == null) {
                v2d v2dVar = new v2d();
                v2dVar.hash = pxa.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(v2dVar, new cj2(b));
            }
        }
    }
}
