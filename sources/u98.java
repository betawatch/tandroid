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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u98 extends e implements uv7 {
    public TextView A0;
    public HashMap A1;
    public rhe B0;
    public HashMap B1;
    public rhe C0;
    public final HashMap C1;
    public yka D0;
    public String D1;
    public LinearLayout E0;
    public String E1;
    public ImageView F0;
    public l01 F1;
    public TextView G0;
    public boolean G1;
    public x2d H;
    public TextView H0;
    public final z88 H1;
    public final cnc I;
    public TextView I0;
    public String I1;
    public cnc J;
    public g64 J0;
    public su7 J1;
    public ArrayList K;
    public jge K0;
    public jf4 K1;
    public final fnc L;
    public jge L0;
    public l01 L1;
    public final fnc M;
    public ImageView M0;
    public byte M1;
    public p3d N;
    public TextView N0;
    public final fva[] N1;
    public e6d O;
    public TextView O0;
    public ze O1;
    public r7 P;
    public FrameLayout P0;
    public Dialog P1;
    public AnimatorSet Q;
    public TextView Q0;
    public final ArrayList Q1;
    public ry2 R;
    public byte R0;
    public int R1;
    public TextView S;
    public final byte[] S0;
    public int S1;
    public ry2 T;
    public final byte[] T0;
    public int T1;
    public FrameLayout U;
    public String U0;
    public rhe V;
    public v22 V0;
    public View W;
    public byte W0;
    public View X;
    public int X0;
    public ege Y;
    public final ArrayList Y0;
    public ege Z;
    public final HashMap Z0;
    public String a;
    public ege a0;
    public final HashMap a1;
    public final int b;
    public rhe b0;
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
    public u98 l1;
    public LinearLayout m0;
    public final ArrayList m1;
    public final String n;
    public zl5 n0;
    public r6a n1;
    public final ArrayList o0;
    public final ArrayList o1;
    public yka p0;
    public r6a p1;
    public yka q0;
    public r6a q1;
    public final String r;
    public jge r0;
    public final HashMap r1;
    public String s;
    public jge s0;
    public final HashMap s1;
    public jge t0;
    public final HashMap t1;
    public jge u0;
    public final HashMap u1;
    public rhe v0;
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
    public u98(int i, long j, String str, String str2, String str3, String str4, String str5, x2d x2dVar, p3d p3dVar) {
        this(i, x2dVar, p3dVar, (cnc) null, (fnc) null, (cnc) null, (fnc) null, (HashMap) null, (HashMap) null);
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
        if (i != 0 || x2dVar.errors.isEmpty()) {
            return;
        }
        try {
            Collections.sort(x2dVar.errors, new u07(this));
            int size = x2dVar.errors.size();
            int i3 = 0;
            while (i3 < size) {
                gnc gncVar = x2dVar.errors.get(i3);
                byte[] bArr = null;
                if (gncVar instanceof lnc) {
                    lnc lncVar = (lnc) gncVar;
                    q1 = q1(lncVar.type);
                    str6 = lncVar.text;
                    bArr = lncVar.file_hash;
                    str7 = null;
                    str8 = "front";
                } else if (gncVar instanceof mnc) {
                    mnc mncVar = (mnc) gncVar;
                    q1 = q1(mncVar.type);
                    str6 = mncVar.text;
                    bArr = mncVar.file_hash;
                    str7 = null;
                    str8 = "reverse";
                } else if (gncVar instanceof nnc) {
                    nnc nncVar = (nnc) gncVar;
                    q1 = q1(nncVar.type);
                    str6 = nncVar.text;
                    bArr = nncVar.file_hash;
                    str7 = null;
                    str8 = "selfie";
                } else {
                    if (gncVar instanceof onc) {
                        onc oncVar = (onc) gncVar;
                        q1 = q1(oncVar.type);
                        str6 = oncVar.text;
                        bArr = oncVar.file_hash;
                        str7 = null;
                    } else if (gncVar instanceof pnc) {
                        pnc pncVar = (pnc) gncVar;
                        q1 = q1(pncVar.type);
                        str6 = pncVar.text;
                        str7 = null;
                    } else {
                        if (gncVar instanceof jnc) {
                            jnc jncVar = (jnc) gncVar;
                            q1 = q1(jncVar.type);
                            str6 = jncVar.text;
                            bArr = jncVar.file_hash;
                            str7 = null;
                        } else if (gncVar instanceof knc) {
                            knc kncVar = (knc) gncVar;
                            q1 = q1(kncVar.type);
                            str6 = kncVar.text;
                            str7 = null;
                        } else if (gncVar instanceof hnc) {
                            hnc hncVar = (hnc) gncVar;
                            q1 = q1(hncVar.type);
                            str6 = hncVar.text;
                            bArr = hncVar.hash;
                            str7 = null;
                            str8 = "error_all";
                        } else {
                            if (gncVar instanceof inc) {
                                inc incVar = (inc) gncVar;
                                int i4 = 0;
                                while (i4 < x2dVar.values.size()) {
                                    pmc pmcVar = x2dVar.values.get(i4).data;
                                    if (pmcVar == null || !Arrays.equals(pmcVar.data_hash, incVar.data_hash)) {
                                        i4++;
                                        size = size;
                                    } else {
                                        q1 = q1(incVar.type);
                                        str6 = incVar.text;
                                        String str9 = incVar.field;
                                        bArr = incVar.data_hash;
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
        if (i % yv7.d4 != 239) {
            return false;
        }
        return l == null || Utilities.g(Utilities.o((long) bArr.length, bArr, 0)) == l.longValue();
    }

    public static void a2(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    cke.l(editTextBoldCursor, 30, aje.A6, null);
                    if (z) {
                        cke.l(editTextBoldCursor, 34, aje.B6, null);
                        cke.l(editTextBoldCursor, 35, aje.F6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            cke.F(editTextBoldCursor, aje.e6, aje.f6, aje.j7, null);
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

    public static String o1(r6a r6aVar) {
        byte[] bArr;
        if (r6aVar == null) {
            return "";
        }
        rmc rmcVar = r6aVar.b;
        if (rmcVar != null && (bArr = rmcVar.file_hash) != null) {
            return Base64.encodeToString(bArr, 2);
        }
        byte[] bArr2 = r6aVar.f;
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

    public static String q1(rnc rncVar) {
        return rncVar == rnc.r ? "personal_details" : rncVar == rnc.h ? "passport" : rncVar == rnc.f ? "internal_passport" : rncVar == rnc.c ? "driver_license" : rncVar == rnc.e ? "identity_card" : rncVar == rnc.y ? "utility_bill" : rncVar == rnc.a ? "address" : rncVar == rnc.b ? "bank_statement" : rncVar == rnc.w ? "rental_agreement" : rncVar == rnc.x ? "temporary_registration" : rncVar == rnc.n ? "passport_registration" : rncVar == rnc.d ? "email" : rncVar == rnc.s ? "phone" : "";
    }

    public static byte[] r1() {
        byte[] bArr = new byte[32];
        Utilities.b.nextBytes(bArr);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            i += bArr[i2] & 255;
        }
        int i3 = i % yv7.d4;
        if (i3 != 239) {
            int nextInt = Utilities.b.nextInt(32);
            int i4 = (bArr[nextInt] & 255) + (239 - i3);
            if (i4 < 255) {
                i4 += yv7.d4;
            }
            bArr[nextInt] = (byte) (i4 % yv7.d4);
        }
        return bArr;
    }

    public static String s1(rnc rncVar) {
        return rncVar == rnc.h ? ki6.M0(2131754671, null) : rncVar == rnc.c ? ki6.M0(2131754676, null) : rncVar == rnc.e ? ki6.M0(2131754673, null) : rncVar == rnc.y ? ki6.M0(2131754666, null) : rncVar == rnc.b ? ki6.M0(2131754677, null) : rncVar == rnc.w ? ki6.M0(2131754668, null) : rncVar == rnc.f ? ki6.M0(2131754672, null) : rncVar == rnc.n ? ki6.M0(2131754670, null) : rncVar == rnc.x ? ki6.M0(2131754667, null) : rncVar == rnc.s ? ki6.M0(2131754669, null) : rncVar == rnc.d ? ki6.M0(2131754675, null) : "";
    }

    public static boolean v1(rnc rncVar) {
        return rncVar == rnc.y || rncVar == rnc.b || rncVar == rnc.n || rncVar == rnc.x || rncVar == rnc.w;
    }

    public static boolean w1(rnc rncVar) {
        return rncVar == rnc.c || rncVar == rnc.h || rncVar == rnc.f || rncVar == rnc.e;
    }

    public final void A1() {
        if (this.N.has_recovery) {
            J1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hkd((byte) 17), new q88(this, (byte) 0), 10), this.classGuid);
            return;
        }
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        alertDialog$Builder.g(ki6.M0(2131745631, null), new p88(this, (byte) 4));
        String M0 = ki6.M0(2131745632, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.M0(2131745634, null);
        showDialog(zeVar);
    }

    public final void B1() {
        q2f q2fVar = new q2f(this.currentAccount, 0, this.N);
        q2fVar.b0 = true;
        presentFragment(q2fVar);
    }

    public final /* synthetic */ void C1(q5d q5dVar) {
        p3d p3dVar = this.N;
        p3dVar.email_unconfirmed_pattern = q5dVar.email_pattern;
        presentFragment(new q2f(this.currentAccount, 4, p3dVar));
    }

    public final void D1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        cnc cncVar;
        cnc cncVar2;
        cnc cncVar3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.H.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            bnc bncVar = this.H.required_types.get(i3);
            if (bncVar instanceof cnc) {
                cncVar = (cnc) bncVar;
            } else {
                if (bncVar instanceof dnc) {
                    dnc dncVar = (dnc) bncVar;
                    if (dncVar.types.isEmpty()) {
                        continue;
                    } else {
                        bnc bncVar2 = dncVar.types.get(0);
                        if (bncVar2 instanceof cnc) {
                            cnc cncVar4 = (cnc) bncVar2;
                            int size2 = dncVar.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    cncVar = cncVar4;
                                    break;
                                }
                                bnc bncVar3 = dncVar.types.get(i4);
                                if (bncVar3 instanceof cnc) {
                                    cnc cncVar5 = (cnc) bncVar3;
                                    if (t1(cncVar5, true) != null) {
                                        cncVar = cncVar5;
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
            fnc t1 = t1(cncVar, true);
            HashMap hashMap = this.v1;
            HashMap hashMap2 = this.u1;
            if (t1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                t98 t98Var = (t98) hashMap2.get(cncVar);
                if (t98Var == null && (cncVar2 = (cnc) hashMap.get(cncVar)) != null) {
                    t98Var = (t98) hashMap2.get(cncVar2);
                }
                nm.E3(t98Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.y1.get(q1(cncVar.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                t98 t98Var2 = (t98) hashMap2.get(cncVar);
                if (t98Var2 == null && (cncVar3 = (cnc) hashMap.get(cncVar)) != null) {
                    t98Var2 = (t98) hashMap2.get(cncVar3);
                }
                nm.E3(t98Var2);
                return;
            }
            boolean z = cncVar.selfie_required;
            boolean z2 = cncVar.translation_required;
            a98 a98Var = new a98();
            a98Var.a = t1;
            a98Var.b = z;
            a98Var.c = z2;
            arrayList2.add(a98Var);
        }
        Y1(false, true);
        pjd pjdVar = new pjd();
        pjdVar.value_hashes = new ArrayList<>();
        pjdVar.bot_id = this.c;
        pjdVar.scope = this.h;
        String str = this.r;
        pjdVar.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            a98 a98Var2 = (a98) arrayList2.get(i5);
            fnc fncVar = a98Var2.a;
            JSONObject jSONObject2 = new JSONObject();
            ymc ymcVar = fncVar.plain_data;
            if (ymcVar == null) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    pmc pmcVar = fncVar.data;
                    if (pmcVar != null) {
                        byte[] j1 = j1(pmcVar.secret, pmcVar.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(fncVar.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(j1, 2));
                            jSONObject3.put("data", jSONObject2);
                        } catch (Exception unused) {
                        }
                    } else {
                        arrayList = arrayList2;
                    }
                    if (fncVar.files.isEmpty()) {
                        i = size3;
                        i2 = i5;
                    } else {
                        JSONArray jSONArray = new JSONArray();
                        int size4 = fncVar.files.size();
                        int i6 = 0;
                        while (i6 < size4) {
                            rmc rmcVar = (rmc) fncVar.files.get(i6);
                            int i7 = size4;
                            i = size3;
                            try {
                                byte[] j12 = j1(rmcVar.secret, rmcVar.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(rmcVar.file_hash, 2));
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
                    qmc qmcVar = fncVar.front_side;
                    if (qmcVar instanceof rmc) {
                        rmc rmcVar2 = (rmc) qmcVar;
                        byte[] j13 = j1(rmcVar2.secret, rmcVar2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(rmcVar2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(j13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    qmc qmcVar2 = fncVar.reverse_side;
                    if (qmcVar2 instanceof rmc) {
                        rmc rmcVar3 = (rmc) qmcVar2;
                        byte[] j14 = j1(rmcVar3.secret, rmcVar3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(rmcVar3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(j14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (a98Var2.b) {
                        qmc qmcVar3 = fncVar.selfie;
                        if (qmcVar3 instanceof rmc) {
                            rmc rmcVar4 = (rmc) qmcVar3;
                            byte[] j15 = j1(rmcVar4.secret, rmcVar4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(rmcVar4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(j15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (a98Var2.c && !fncVar.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = fncVar.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            rmc rmcVar5 = (rmc) fncVar.translation.get(i8);
                            byte[] j16 = j1(rmcVar5.secret, rmcVar5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(rmcVar5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(j16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(q1(fncVar.type), jSONObject3);
                } catch (Exception unused4) {
                }
                qnc qncVar = new qnc();
                qncVar.type = fncVar.type;
                qncVar.hash = fncVar.hash;
                pjdVar.value_hashes.add(qncVar);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            } else if (ymcVar instanceof zmc) {
            } else if (ymcVar instanceof anc) {
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            qnc qncVar2 = new qnc();
            qncVar2.type = fncVar.type;
            qncVar2.hash = fncVar.hash;
            pjdVar.value_hashes.add(qncVar2);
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
        un2 l1 = l1(nm.k1(jSONObject9.toString()));
        omc omcVar = new omc();
        pjdVar.credentials = omcVar;
        omcVar.hash = (byte[]) l1.e;
        omcVar.data = (byte[]) l1.d;
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", ""), 0)));
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, rSAPublicKey);
            pjdVar.credentials.secret = cipher.doFinal((byte[]) l1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            tg4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(pjdVar, new q88(this, b)), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E1(String str, boolean z) {
        byte[] bArr;
        byte[] c;
        vhc vhcVar;
        xkd xkdVar = new xkd();
        if (z) {
            c = this.S0;
        } else {
            if (!(this.N.current_algo instanceof whc)) {
                bArr = null;
                l98 l98Var = new l98(this, z, bArr, xkdVar, str);
                p3d p3dVar = this.N;
                vhcVar = p3dVar.current_algo;
                if (vhcVar instanceof whc) {
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    tL_error.text = "PASSWORD_HASH_INVALID";
                    l98Var.run(null, tL_error);
                    return;
                }
                y2c d = qwh.d(bArr, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar);
                xkdVar.password = d;
                if (d != null) {
                    ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(xkdVar, l98Var, 10), this.classGuid);
                    return;
                } else {
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "ALGO_INVALID";
                    l98Var.run(null, tL_error2);
                    return;
                }
            }
            c = qwh.c(nm.k1(str), (whc) this.N.current_algo);
        }
        bArr = c;
        l98 l98Var2 = new l98(this, z, bArr, xkdVar, str);
        p3d p3dVar2 = this.N;
        vhcVar = p3dVar2.current_algo;
        if (vhcVar instanceof whc) {
        }
    }

    public final /* synthetic */ void F1(r6a r6aVar, int i) {
        String str = r6aVar.c;
        byte b = this.W0;
        HashMap hashMap = this.r1;
        if (b == 1) {
            r6a r6aVar2 = this.n1;
            if (r6aVar2 != null) {
                s98 s98Var = (s98) hashMap.remove(r6aVar2);
                if (s98Var != null) {
                    this.k0.removeView(s98Var);
                }
                this.n1 = null;
            }
        } else if (b == 4) {
            if (this.o1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            r6a r6aVar3 = this.p1;
            if (r6aVar3 != null) {
                s98 s98Var2 = (s98) hashMap.remove(r6aVar3);
                if (s98Var2 != null) {
                    this.i0.removeView(s98Var2);
                }
                this.p1 = null;
            }
        } else if (b == 3) {
            r6a r6aVar4 = this.q1;
            if (r6aVar4 != null) {
                s98 s98Var3 = (s98) hashMap.remove(r6aVar4);
                if (s98Var3 != null) {
                    this.j0.removeView(s98Var3);
                }
                this.q1 = null;
            }
        } else if (b == 0 && this.m1.size() >= 20) {
            return;
        }
        this.s1.put(str, r6aVar);
        this.P.setEnabled(false);
        this.P.setAlpha(0.5f);
        og4.I(this.currentAccount).k0(false, 16777216, str, true);
        Q0(r6aVar, i);
        e2(i);
    }

    public final /* synthetic */ void G1(TLRPC.TL_error tL_error, String str, l01 l01Var, TLObject tLObject, jmd jmdVar) {
        if (tL_error != null) {
            qk.c0(this.currentAccount, tL_error, this, jmdVar, str);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str);
        u98 u98Var = new u98(7, this.H, this.N, this.I, (fnc) null, (cnc) null, (fnc) null, hashMap, (HashMap) null);
        u98Var.currentAccount = this.currentAccount;
        u98Var.i1 = this.i1;
        u98Var.g1 = this.g1;
        u98Var.F1 = l01Var;
        u98Var.O = (e6d) tLObject;
        presentFragment(u98Var, true);
    }

    public final void H1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new q88(this, (byte) 3)), this.classGuid);
    }

    public final void I1() {
        ze zeVar = this.O1;
        if (zeVar == null) {
            return;
        }
        try {
            zeVar.dismiss();
        } catch (Exception e) {
            tg4.g(e, true);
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
        Utilities.e.b(new dy6((Object) this, z, (Object) obj, (byte) 9));
    }

    public final void N1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        rnc rncVar = rnc.s;
        if (u1(rncVar)) {
            arrayList.add(ki6.M0(2131754669, null));
            arrayList2.add(rncVar);
        }
        rnc rncVar2 = rnc.d;
        if (u1(rncVar2)) {
            arrayList.add(ki6.M0(2131754675, null));
            arrayList2.add(rncVar2);
        }
        rnc rncVar3 = rnc.r;
        if (u1(rncVar3)) {
            arrayList.add(ki6.M0(2131754674, null));
            arrayList2.add(rncVar3);
        }
        rnc rncVar4 = rnc.h;
        if (u1(rncVar4)) {
            arrayList.add(ki6.M0(2131754671, null));
            arrayList2.add(rncVar4);
        }
        rnc rncVar5 = rnc.f;
        if (u1(rncVar5)) {
            arrayList.add(ki6.M0(2131754672, null));
            arrayList2.add(rncVar5);
        }
        rnc rncVar6 = rnc.n;
        if (u1(rncVar6)) {
            arrayList.add(ki6.M0(2131754670, null));
            arrayList2.add(rncVar6);
        }
        rnc rncVar7 = rnc.x;
        if (u1(rncVar7)) {
            arrayList.add(ki6.M0(2131754667, null));
            arrayList2.add(rncVar7);
        }
        rnc rncVar8 = rnc.e;
        if (u1(rncVar8)) {
            arrayList.add(ki6.M0(2131754673, null));
            arrayList2.add(rncVar8);
        }
        rnc rncVar9 = rnc.c;
        if (u1(rncVar9)) {
            arrayList.add(ki6.M0(2131754676, null));
            arrayList2.add(rncVar9);
        }
        rnc rncVar10 = rnc.a;
        if (u1(rncVar10)) {
            arrayList.add(ki6.M0(2131754678, null));
            arrayList2.add(rncVar10);
        }
        rnc rncVar11 = rnc.y;
        if (u1(rncVar11)) {
            arrayList.add(ki6.M0(2131754666, null));
            arrayList2.add(rncVar11);
        }
        rnc rncVar12 = rnc.b;
        if (u1(rncVar12)) {
            arrayList.add(ki6.M0(2131754677, null));
            arrayList2.add(rncVar12);
        }
        rnc rncVar13 = rnc.w;
        if (u1(rncVar13)) {
            arrayList.add(ki6.M0(2131754668, null));
            arrayList2.add(rncVar13);
        }
        if (getParentActivity() == null || arrayList.isEmpty()) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131747061, null);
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
            X1(ki6.M0(R.string.AppName, null), ki6.a0("PassportUploadMaxReached", null, 2131747016, ki6.G(20, "Files", new Object[0])));
            return;
        }
        d1();
        v22 v22Var = this.V0;
        byte b2 = this.W0;
        v22Var.b3 = b2 == 1;
        if (b2 != 0) {
            if (b2 == 4) {
                size = this.o1.size();
            }
            v22Var.X0(i, false);
            this.V0.s1.getClass();
            ChatAttachAlertPhotoLayout.D0();
            this.V0.v0();
            showDialog(this.V0);
        }
        size = arrayList.size();
        i = 20 - size;
        v22Var.X0(i, false);
        this.V0.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        this.V0.v0();
        showDialog(this.V0);
    }

    public final void P1(cnc cncVar, cnc cncVar2, ArrayList arrayList, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        int size = arrayList != null ? arrayList.size() : 0;
        rnc rncVar = cncVar.type;
        rnc rncVar2 = cncVar2 != null ? cncVar2.type : null;
        int i = rncVar == rnc.r ? 1 : rncVar == rnc.a ? 2 : rncVar == rnc.s ? 3 : rncVar == rnc.d ? 4 : -1;
        if (i != -1) {
            HashMap hashMap3 = this.y1;
            HashMap hashMap4 = !z ? (HashMap) hashMap3.get(q1(rncVar)) : null;
            HashMap hashMap5 = (HashMap) hashMap3.get(q1(rncVar2));
            fnc t1 = t1(cncVar, false);
            fnc t12 = t1(cncVar2, false);
            HashMap hashMap6 = hashMap4;
            x2d x2dVar = this.H;
            int i2 = i;
            p3d p3dVar = this.N;
            HashMap hashMap7 = this.t1;
            HashMap hashMap8 = (HashMap) hashMap7.get(cncVar);
            if (cncVar2 != null) {
                hashMap = hashMap5;
                hashMap2 = (HashMap) hashMap7.get(cncVar2);
            } else {
                hashMap = hashMap5;
                hashMap2 = null;
            }
            u98 u98Var = new u98(i2, x2dVar, p3dVar, cncVar, t1, cncVar2, t12, hashMap8, hashMap2);
            u98Var.F1 = new l01(this, rncVar, z, size);
            u98Var.currentAccount = this.currentAccount;
            u98Var.i1 = this.i1;
            u98Var.g1 = this.g1;
            u98Var.c = this.c;
            u98Var.A1 = hashMap6;
            u98Var.z0 = z;
            u98Var.B1 = hashMap;
            u98Var.K = arrayList;
            if (i2 == 4) {
                u98Var.h1 = this.h1;
            }
            presentFragment(u98Var);
        }
    }

    public final void Q0(final r6a r6aVar, final int i) {
        String M0;
        String str;
        String v;
        byte b = 4;
        if (i == 1) {
            this.n1 = r6aVar;
            if (this.k0 == null) {
                return;
            }
        } else if (i == 4) {
            this.o1.add(r6aVar);
            if (this.l0 == null) {
                return;
            }
        } else if (i == 2) {
            this.p1 = r6aVar;
            if (this.i0 == null) {
                return;
            }
        } else if (i == 3) {
            this.q1 = r6aVar;
            if (this.j0 == null) {
                return;
            }
        } else {
            this.m1.add(r6aVar);
            if (this.h0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final s98 s98Var = new s98(this, getParentActivity());
        s98Var.setTag(r6aVar);
        wu9 L0 = aje.L0(true);
        yje M = cke.M(aje.X5);
        yje M2 = cke.M(aje.c6);
        s98Var.setBackground(L0);
        cke.j(s98Var, L0, M, M2, null);
        this.r1.put(r6aVar, s98Var);
        String o1 = o1(r6aVar);
        if (i == 1) {
            M0 = ki6.M0(2131747028, null);
            this.k0.addView(s98Var, nqh.o(-1, -2));
            str = "selfie" + o1;
        } else if (i == 4) {
            M0 = ki6.M0(2131753901, null);
            this.l0.addView(s98Var, nqh.o(-1, -2));
            str = "translation" + o1;
        } else if (i == 2) {
            rnc rncVar = this.J.type;
            M0 = (rncVar == rnc.h || rncVar == rnc.f) ? ki6.M0(2131747075, null) : ki6.M0(2131747133, null);
            this.i0.addView(s98Var, nqh.o(-1, -2));
            str = "front" + o1;
        } else if (i == 3) {
            M0 = ki6.M0(2131747037, null);
            this.j0.addView(s98Var, nqh.o(-1, -2));
            str = "reverse" + o1;
        } else {
            M0 = ki6.M0(2131753901, null);
            this.h0.addView(s98Var, nqh.o(-1, -2));
            str = "files" + o1;
        }
        HashMap hashMap = this.B1;
        TextView textView = s98Var.b;
        if (hashMap == null || (v = (String) hashMap.get(str)) == null) {
            v = ki6.v(r6aVar.b.date);
        } else {
            cke.X(textView, aje.j7, null);
            this.C1.put(str, "");
        }
        s98Var.a.setText(M0);
        textView.setText(v);
        cg0 cg0Var = s98Var.c;
        cg0Var.getClass();
        yt5 yt5Var = new yt5();
        yt5Var.h = r6aVar;
        cg0Var.l(yt5Var, "48_48", null, null, null, null, 0, null);
        s98Var.f = r6aVar;
        s98Var.a(false);
        s98Var.setOnClickListener(new jb(this, i, b));
        final String str2 = str;
        s98Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: r88
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                final u98 u98Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(u98Var.getParentActivity());
                final byte b2 = i;
                ze zeVar = alertDialog$Builder.a;
                if (b2 == 1) {
                    zeVar.X = ki6.M0(2131747147, null);
                } else {
                    zeVar.X = ki6.M0(2131747149, null);
                }
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                zeVar.V = ki6.M0(R.string.AppName, null);
                String M02 = ki6.M0(2131747396, null);
                final s98 s98Var2 = s98Var;
                final r6a r6aVar2 = r6aVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new re() { // from class: t88
                    @Override // re
                    public final void u(ze zeVar2, int i2) {
                        u98Var.x1(r6aVar2, b2, s98Var2, str3);
                    }
                });
                u98Var.showDialog(zeVar);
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
                tg4.g(e, true);
            }
        }
    }

    public final void R0(rmc rmcVar, int i) {
        byte[] bArr = rmcVar.secret;
        byte[] bArr2 = rmcVar.file_hash;
        byte[] s = Utilities.s(j1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(s, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(s, 32, bArr4, 0, 16);
        Q0(new r6a(new s6a(bArr3, bArr4), rmcVar, null, null, null), i);
    }

    public final void R1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.W0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && this.I.type == rnc.r) {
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
        Utilities.e.b(new iy6(this, arrayList, this.W0, z2));
    }

    public final void S0(ArrayList arrayList) {
        this.m1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qmc qmcVar = (qmc) arrayList.get(i);
            if (qmcVar instanceof rmc) {
                R0((rmc) qmcVar, 0);
            }
        }
    }

    public final void S1(cnc cncVar) {
        if (cncVar != null) {
            int size = this.H.values.size();
            for (int i = 0; i < size; i++) {
                if (cncVar.type == this.H.values.get(i).type) {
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
    public final t98 T0(Context context, cnc cncVar, ArrayList arrayList, boolean z, boolean z2) {
        String M0;
        String str;
        String str2;
        String str3;
        cnc cncVar2;
        String str4;
        cnc cncVar3;
        String str5;
        fnc t1;
        String M02;
        int size = arrayList != null ? arrayList.size() : 0;
        t98 t98Var = new t98(context);
        int i = this.b;
        int i2 = i == 8 ? 21 : 51;
        TextView textView = new TextView(context);
        t98Var.a = textView;
        cnc cncVar4 = null;
        cke.X(textView, aje.A6, null);
        vs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        boolean z3 = ki6.a0;
        t98Var.addView(textView, nqh.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? i2 : 21, 10.0f, z3 ? 21 : i2, 0.0f));
        TextView textView2 = new TextView(context);
        t98Var.b = textView2;
        cke.X(textView2, aje.t6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z4 = ki6.a0;
        t98Var.addView(textView2, nqh.d(-2, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i2 : 21, 35.0f, z4 ? 21 : i2, 0.0f));
        ImageView imageView = new ImageView(context);
        t98Var.c = imageView;
        cke.s(imageView, aje.vi, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageResource(R.drawable.sticker_added);
        t98Var.addView(imageView, nqh.d(-2, -2.0f, (ki6.a0 ? 3 : 5) | 48, 21.0f, 25.0f, 21.0f, 0.0f));
        wu9 L0 = aje.L0(true);
        yje M = cke.M(aje.X5);
        yje M2 = cke.M(aje.c6);
        t98Var.setBackground(L0);
        cke.j(t98Var, L0, M, M2, null);
        rnc rncVar = cncVar.type;
        if (rncVar == rnc.r) {
            if (arrayList == null || arrayList.isEmpty()) {
                M02 = ki6.M0(2131747056, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M02 = s1(((cnc) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M02 = ki6.a0("PassportTwoDocuments", null, 2131747019, s1(((cnc) arrayList.get(0)).type), s1(((cnc) arrayList.get(1)).type));
                    }
                }
                M02 = ki6.M0(2131747130, null);
            }
            t98Var.a(M02, !z2);
        } else if (rncVar == rnc.a) {
            if (arrayList == null || arrayList.isEmpty()) {
                M0 = ki6.M0(2131747167, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M0 = s1(((cnc) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M0 = ki6.a0("PassportTwoDocuments", null, 2131747019, s1(((cnc) arrayList.get(0)).type), s1(((cnc) arrayList.get(1)).type));
                    }
                }
                M0 = ki6.M0(2131747038, null);
            }
            t98Var.a(M0, !z2);
        } else if (rncVar == rnc.s) {
            t98Var.a(ki6.M0(2131747053, null), !z2);
        } else if (rncVar == rnc.d) {
            t98Var.a(ki6.M0(2131747140, null), !z2);
        }
        LinearLayout linearLayout = this.g0;
        if (i == 8) {
            linearLayout.addView(t98Var, linearLayout.getChildCount() - 5, nqh.o(-1, -2));
        } else {
            linearLayout.addView(t98Var, nqh.o(-1, -2));
        }
        t98Var.setOnClickListener(new e93(this, cncVar, arrayList, z));
        this.u1.put(cncVar, t98Var);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.t1;
        hashMap2.put(cncVar, hashMap);
        fnc t12 = t1(cncVar, false);
        if (t12 != null) {
            ymc ymcVar = t12.plain_data;
            if (ymcVar instanceof zmc) {
                str = ((zmc) ymcVar).email;
            } else if (ymcVar instanceof anc) {
                str = ((anc) ymcVar).phone;
            } else {
                pmc pmcVar = t12.data;
                if (pmcVar != null) {
                    str2 = i1(pmcVar.data, j1(pmcVar.secret, pmcVar.data_hash), t12.data.data_hash);
                    str = null;
                    if (arrayList != null || arrayList.isEmpty()) {
                        str3 = str;
                        cncVar2 = cncVar;
                        str4 = str2;
                        cncVar3 = null;
                        str5 = null;
                    } else {
                        int size2 = arrayList.size();
                        int i3 = 0;
                        boolean z5 = false;
                        String str6 = null;
                        while (i3 < size2) {
                            cnc cncVar5 = (cnc) arrayList.get(i3);
                            hashMap2.put(cncVar5, new HashMap());
                            this.v1.put(cncVar5, cncVar);
                            String str7 = str;
                            if (!z5 && (t1 = t1(cncVar5, false)) != null) {
                                pmc pmcVar2 = t1.data;
                                if (pmcVar2 != null) {
                                    str6 = i1(pmcVar2.data, j1(pmcVar2.secret, pmcVar2.data_hash), t1.data.data_hash);
                                }
                                cncVar4 = cncVar5;
                                z5 = true;
                            }
                            i3++;
                            str = str7;
                        }
                        str3 = str;
                        if (cncVar4 == null) {
                            cncVar4 = (cnc) arrayList.get(0);
                        }
                        cncVar2 = cncVar;
                        str4 = str2;
                        str5 = str6;
                        cncVar3 = cncVar4;
                    }
                    W1(cncVar2, str3, str4, cncVar3, str5, z, size);
                    return t98Var;
                }
            }
            str2 = null;
            if (arrayList != null) {
            }
            str3 = str;
            cncVar2 = cncVar;
            str4 = str2;
            cncVar3 = null;
            str5 = null;
            W1(cncVar2, str3, str4, cncVar3, str5, z, size);
            return t98Var;
        }
        str = null;
        str2 = null;
        if (arrayList != null) {
        }
        str3 = str;
        cncVar2 = cncVar;
        str4 = str2;
        cncVar3 = null;
        str5 = null;
        W1(cncVar2, str3, str4, cncVar3, str5, z, size);
        return t98Var;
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
            qmc qmcVar = (qmc) arrayList.get(i);
            if (qmcVar instanceof rmc) {
                R0((rmc) qmcVar, 4);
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
                            editTextBoldCursor.setText(ki6.M0(2131747134, null));
                            break;
                        }
                    } else {
                        this.x = str2;
                        editTextBoldCursor.setText(ki6.M0(2131747073, null));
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
                    editTextBoldCursor.setText(ki6.M0(2131747059, null));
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
            e21.r(getParentActivity(), Uri.parse(str + "&tg_passport=success"), true, true);
        } else if (!this.j1 && (i == 5 || i == 0)) {
            e21.r(getParentActivity(), Uri.parse(str + "&tg_passport=cancel"), true, true);
        }
        this.k1 = true;
    }

    public final void V1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.P.setVisibility(8);
        }
        byte b = this.M1;
        fva[] fvaVarArr = this.N1;
        fva fvaVar = fvaVarArr[b];
        fva fvaVar2 = fvaVarArr[i];
        this.M1 = i;
        byte b2 = 0;
        fvaVar2.m(bundle, false);
        fvaVar2.j();
        if (!z) {
            fvaVar2.setTranslationX(0.0f);
            fvaVar2.setVisibility(0);
            if (fvaVar != fvaVar2) {
                fvaVar.setVisibility(8);
                return;
            }
            return;
        }
        Point point = nm.q;
        fvaVar2.setTranslationX(point.x);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(fvaVar, "translationX", -point.x), ObjectAnimator.ofFloat(fvaVar2, "translationX", 0.0f));
        animatorSet.addListener(new e98((Object) fvaVar2, (View) fvaVar, b2));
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
            alertDialog$Builder.j(ki6.M0(2131747145, null), new p88(this, b));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            String M0 = ki6.M0(2131751328, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131747144, null);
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
    public final void W1(cnc cncVar, String str, String str2, cnc cncVar2, String str3, boolean z, int i) {
        boolean z2;
        t98 t98Var;
        int i2;
        boolean z3;
        StringBuilder sb;
        rnc rncVar;
        rnc rncVar2;
        rnc rncVar3;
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
        cnc cncVar3;
        HashMap hashMap3;
        cnc cncVar4;
        HashMap hashMap4;
        rnc rncVar4;
        boolean z4;
        boolean z5;
        t98 t98Var2;
        String str6 = str2;
        rnc rncVar5 = rnc.a;
        rnc rncVar6 = rnc.r;
        rnc rncVar7 = rnc.d;
        rnc rncVar8 = rnc.s;
        t98 t98Var3 = (t98) this.u1.get(cncVar);
        if (t98Var3 != null) {
            z2 = true;
        } else {
            if (this.b != 8) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (cncVar2 != null) {
                arrayList.add(cncVar2);
            }
            View childAt = this.g0.getChildAt(r0.getChildCount() - 6);
            if (childAt instanceof t98) {
                ((t98) childAt).setNeedDivider(true);
            }
            z2 = true;
            t98Var3 = T0(getParentActivity(), cncVar, arrayList, true, true);
            c2();
        }
        t98 t98Var4 = t98Var3;
        HashMap hashMap5 = (HashMap) this.t1.get(cncVar);
        HashMap hashMap6 = cncVar2 != null ? (HashMap) this.t1.get(cncVar2) : null;
        fnc t1 = t1(cncVar, z2);
        fnc t12 = t1(cncVar2, z2);
        if (str6 == null || this.c1 != null) {
            t98Var = t98Var4;
            i2 = 2;
            this.c1 = null;
        } else {
            this.c1 = new HashMap();
            try {
                i2 = 2;
                try {
                    boolean z6 = z2;
                    try {
                        t98Var = t98Var4;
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
                            tg4.g(e, z2);
                            if (str == null) {
                            }
                            if (z) {
                            }
                            if (cncVar2 == null) {
                            }
                            if (hashMap3 != null) {
                            }
                            rncVar4 = cncVar3.type;
                            if (rncVar4 != rncVar3) {
                            }
                            t98Var2.setValue(sb2);
                            cke.X(t98Var2.b, z5 ? aje.j7 : aje.t6, null);
                            t98Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : cncVar4 != null) || (cncVar4 != null && t12 == null)) ? z3 : z4);
                        }
                    } catch (Exception e2) {
                        e = e2;
                        t98Var = t98Var4;
                    }
                } catch (Exception e3) {
                    e = e3;
                    t98Var = t98Var4;
                }
            } catch (Exception e4) {
                e = e4;
                t98Var = t98Var4;
                i2 = 2;
            }
        }
        if (str == null) {
            rnc rncVar9 = cncVar.type;
            if (rncVar9 == rncVar8) {
                sb2 = sf8.g().f("+".concat(str));
            } else if (rncVar9 == rncVar7) {
                sb2 = str;
            } else {
                rncVar3 = rncVar6;
                rncVar = rncVar7;
                rncVar2 = rncVar8;
                z3 = false;
                sb2 = null;
            }
            rncVar3 = rncVar6;
            rncVar = rncVar7;
            rncVar2 = rncVar8;
            z3 = false;
        } else {
            if (this.b == 8 || cncVar2 == null || (TextUtils.isEmpty(str3) && t12 == null)) {
                z3 = false;
                sb = null;
            } else {
                sb = new StringBuilder();
                if (i > 1) {
                    sb.append(s1(cncVar2.type));
                } else if (TextUtils.isEmpty(str3)) {
                    z3 = false;
                    sb.append(ki6.M0(2131747141, null));
                }
                z3 = false;
            }
            if (str6 == null && str3 == null) {
                rncVar3 = rncVar6;
                rncVar = rncVar7;
                rncVar2 = rncVar8;
            } else {
                if (hashMap5 == null) {
                    return;
                }
                hashMap5.clear();
                rnc rncVar10 = cncVar.type;
                rncVar = rncVar7;
                rncVar2 = rncVar8;
                String str7 = "middle_name_native";
                if (rncVar10 == rncVar6) {
                    int i8 = this.b;
                    if (i8 != 0 || z) {
                        rncVar3 = rncVar6;
                        int i9 = i8 == 8 ? cncVar2 != null ? 8 : 8 : 8;
                        strArr2 = null;
                        if (i8 != 0 || (i8 == i9 && cncVar2 != null)) {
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
                                                        tg4.g(th, true);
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
                                                                                    sb4.append(ki6.M0(2131747073, null));
                                                                                } else if ("female".equals(string)) {
                                                                                    sb4.append(ki6.M0(2131747134, null));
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
                        rncVar3 = rncVar6;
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
                    rncVar3 = rncVar6;
                    if (rncVar10 == rncVar5) {
                        int i10 = this.b;
                        if (i10 != 0 || z) {
                            i3 = (i10 == 8 && cncVar2 == null) ? 6 : 6;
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
            cncVar3 = cncVar;
            hashMap3 = (HashMap) this.y1.get(q1(cncVar3.type));
        } else {
            cncVar3 = cncVar;
            hashMap3 = null;
        }
        if (cncVar2 == null) {
            cncVar4 = cncVar2;
            hashMap4 = (HashMap) this.y1.get(q1(cncVar4.type));
        } else {
            cncVar4 = cncVar2;
            hashMap4 = null;
        }
        if ((hashMap3 != null || hashMap3.size() <= 0) && (hashMap4 == null || hashMap4.size() <= 0)) {
            rncVar4 = cncVar3.type;
            if (rncVar4 != rncVar3) {
                if (TextUtils.isEmpty(sb2)) {
                    if (cncVar4 == null) {
                        sb2 = ki6.M0(2131747055, null);
                    } else if (this.b == 8) {
                        sb2 = ki6.M0(2131747141, null);
                    } else if (i == 1) {
                        rnc rncVar11 = cncVar4.type;
                        if (rncVar11 == rnc.h) {
                            sb2 = ki6.M0(2131747125, null);
                        } else if (rncVar11 == rnc.f) {
                            sb2 = ki6.M0(2131747126, null);
                        } else if (rncVar11 == rnc.c) {
                            sb2 = ki6.M0(2131747128, null);
                        } else if (rncVar11 == rnc.e) {
                            sb2 = ki6.M0(2131747127, null);
                        }
                    } else {
                        sb2 = ki6.M0(2131747129, null);
                    }
                    z5 = z3;
                    t98Var2 = t98Var;
                }
                z4 = true;
                z5 = z3;
                t98Var2 = t98Var;
            } else {
                if (rncVar4 == rncVar5) {
                    if (TextUtils.isEmpty(sb2)) {
                        if (cncVar4 == null) {
                            sb2 = ki6.M0(2131747164, null);
                        } else if (this.b == 8) {
                            sb2 = ki6.M0(2131747141, null);
                        } else {
                            z4 = true;
                            if (i == 1) {
                                rnc rncVar12 = cncVar4.type;
                                if (rncVar12 == rnc.w) {
                                    sb2 = ki6.M0(2131747190, null);
                                } else if (rncVar12 == rnc.y) {
                                    sb2 = ki6.M0(2131747186, null);
                                } else if (rncVar12 == rnc.n) {
                                    sb2 = ki6.M0(2131747176, null);
                                } else if (rncVar12 == rnc.x) {
                                    sb2 = ki6.M0(2131747174, null);
                                } else if (rncVar12 == rnc.b) {
                                    sb2 = ki6.M0(2131747188, null);
                                }
                            } else {
                                sb2 = ki6.M0(2131747165, null);
                            }
                        }
                        z5 = z3;
                        t98Var2 = t98Var;
                    }
                    z4 = true;
                } else {
                    z4 = true;
                    if (rncVar4 == rncVar2) {
                        if (TextUtils.isEmpty(sb2)) {
                            sb2 = ki6.M0(2131747052, null);
                        }
                    } else if (rncVar4 == rncVar && TextUtils.isEmpty(sb2)) {
                        sb2 = ki6.M0(2131747138, null);
                    }
                }
                z5 = z3;
                t98Var2 = t98Var;
            }
            t98Var2.setValue(sb2);
            cke.X(t98Var2.b, z5 ? aje.j7 : aje.t6, null);
            t98Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : cncVar4 != null) || (cncVar4 != null && t12 == null)) ? z3 : z4);
        }
        sb2 = !z ? (String) this.z1.get(q1(cncVar3.type)) : null;
        if (sb2 == null) {
            sb2 = (String) this.z1.get(q1(cncVar4.type));
        }
        t98Var2 = t98Var;
        z5 = true;
        z4 = true;
        t98Var2.setValue(sb2);
        cke.X(t98Var2.b, z5 ? aje.j7 : aje.t6, null);
        t98Var2.setChecked((!z5 || this.b == 8 || (!z ? t1 != null : cncVar4 != null) || (cncVar4 != null && t12 == null)) ? z3 : z4);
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
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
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
        cnc cncVar = this.J;
        HashMap hashMap = this.C1;
        if (cncVar != null) {
            if (hashMap.containsKey("error_all") || hashMap.containsKey("error_document_all")) {
                K1(this.t0);
                return true;
            }
            rhe rheVar = this.V;
            HashMap hashMap2 = this.r1;
            if (rheVar != null) {
                ArrayList arrayList = this.m1;
                if (arrayList.isEmpty()) {
                    K1(this.V);
                    return true;
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    r6a r6aVar = (r6a) arrayList.get(i);
                    if (hashMap.containsKey("files" + o1(r6aVar))) {
                        K1((View) hashMap2.get(r6aVar));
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
            rnc rncVar = this.J.type;
            if ((rncVar == rnc.e || rncVar == rnc.c) && (view = this.Z) != null) {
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
                    r6a r6aVar2 = (r6a) arrayList2.get(i2);
                    if (hashMap.containsKey("translation" + o1(r6aVar2))) {
                        K1((View) hashMap2.get(r6aVar2));
                        return true;
                    }
                }
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                editTextBoldCursorArr = this.c0;
            } else {
                jge jgeVar = this.u0;
                editTextBoldCursorArr = (jgeVar == null || jgeVar.getVisibility() != 0) ? null : this.e0;
            }
            if (editTextBoldCursorArr != null) {
                int i4 = 0;
                while (i4 < editTextBoldCursorArr.length) {
                    boolean z2 = !TextUtils.isEmpty(editTextBoldCursorArr[i4].A0);
                    if (!hashMap.isEmpty()) {
                        rnc rncVar2 = this.I.type;
                        String str = "country_code";
                        if (rncVar2 != rnc.r) {
                            if (rncVar2 == rnc.a) {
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
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<ry2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<ry2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.R, (Property<ry2, Float>) property3, 1.0f));
            } else {
                this.P.getContentView().setVisibility(0);
                this.P.setEnabled(true);
                AnimatorSet animatorSet3 = this.Q;
                ry2 ry2Var = this.R;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ry2Var, (Property<ry2, Float>) property4, 0.1f);
                ry2 ry2Var2 = this.R;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ry2Var2, (Property<ry2, Float>) property5, 0.1f);
                ry2 ry2Var3 = this.R;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ry2Var3, (Property<ry2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.P.getContentView(), (Property<View, Float>) property6, 1.0f));
            }
            this.Q.addListener(new d98(this, z2, b2));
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
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.T, (Property<ry2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<ry2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.T, (Property<ry2, Float>) property9, 1.0f));
            } else {
                this.S.setVisibility(0);
                this.U.setEnabled(true);
                AnimatorSet animatorSet5 = this.Q;
                ry2 ry2Var4 = this.T;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ry2Var4, (Property<ry2, Float>) property10, 0.1f);
                ry2 ry2Var5 = this.T;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ry2Var5, (Property<ry2, Float>) property11, 0.1f);
                ry2 ry2Var6 = this.T;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ry2Var6, (Property<ry2, Float>) property12, 0.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.S, (Property<TextView, Float>) property12, 1.0f));
            }
            this.Q.addListener(new d98(this, z2, b));
            this.Q.setDuration(150L);
            this.Q.start();
        }
    }

    public final void Z0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.e0 != null) {
            String str = (String) this.c1.get(this.w);
            String str2 = (String) fna.n().get(this.w);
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
                        cke.Z(this.q0, getParentActivity(), R.drawable.greydivider_bottom, aje.V6);
                        return;
                    } else {
                        cke.Z(this.q0, getParentActivity(), R.drawable.greydivider, aje.V6);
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
                cke.Z(this.q0, getParentActivity(), R.drawable.greydivider, aje.V6);
            }
            this.u0.setText(ki6.a0("PassportNativeInfo", null, 2131747063, str));
            String K0 = str2 != null ? ki6.K0("PassportLanguage_".concat(str2)) : null;
            zl5 zl5Var = this.n0;
            if (K0 != null) {
                zl5Var.setText(ki6.a0("PassportNativeHeaderLang", null, 2131747064, K0));
            } else {
                zl5Var.setText(ki6.M0(2131747065, null));
            }
            for (int i4 = 0; i4 < 3; i4++) {
                if (i4 == 0) {
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr3[i4].setHintText(ki6.M0(2131747069, null));
                    } else {
                        editTextBoldCursorArr3[i4].setHintText(ki6.a0("PassportNameCountry", null, 2131747067, str));
                    }
                } else if (i4 == 1) {
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr4[i4].setHintText(ki6.M0(2131747072, null));
                    } else {
                        editTextBoldCursorArr4[i4].setHintText(ki6.a0("PassportMidnameCountry", null, 2131747071, str));
                    }
                } else if (i4 == 2) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.e0;
                    if (K0 != null) {
                        editTextBoldCursorArr5[i4].setHintText(ki6.M0(2131747023, null));
                    } else {
                        editTextBoldCursorArr5[i4].setHintText(ki6.a0("PassportSurnameCountry", null, 2131747022, str));
                    }
                }
            }
            if (z) {
                nm.h3(new m88(this, b));
            }
        }
    }

    public final void Z1(boolean z, String str, su7 su7Var, jf4 jf4Var, l01 l01Var) {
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
                        alertDialog$Builder.a.V = ki6.M0(R.string.AppName, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        String M0 = ki6.M0(2131754228, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.X = M0;
                        this.P1 = showDialog(zeVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.Q1.toArray(new String[0]), 6);
                    }
                    this.I1 = str;
                    this.K1 = jf4Var;
                    this.J1 = su7Var;
                    this.L1 = l01Var;
                    return;
                }
            }
        }
        jmd jmdVar = new jmd();
        jmdVar.phone_number = str;
        lxb lxbVar = new lxb();
        jmdVar.settings = lxbVar;
        lxbVar.allow_flashcall = z3 && z2;
        lxbVar.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (jmdVar.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z4 = y21.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (jmdVar.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                lxb lxbVar2 = jmdVar.settings;
                if (isEmpty) {
                    lxbVar2.unknown_number = true;
                    lxbVar2.current_number = false;
                } else {
                    lxbVar2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    lxb lxbVar3 = jmdVar.settings;
                    if (!lxbVar3.current_number) {
                        lxbVar3.allow_flashcall = false;
                    }
                }
            } catch (Exception e) {
                jmdVar.settings.allow_flashcall = false;
                tg4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(jmdVar, new rv0((Object) this, str, (Object) l01Var, (Object) jmdVar, (byte) 13), 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.y7));
        hashSet.add(Integer.valueOf(aje.x7));
        hashSet.add(Integer.valueOf(aje.vi));
        hashSet.add(Integer.valueOf(aje.C6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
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
                spannableStringBuilder.setSpan(new at4(aje.j7, null), 0, spannableStringBuilder.length(), 33);
                this.t0.setText(spannableStringBuilder);
                this.t0.setVisibility(0);
            } else if (this.t0.getVisibility() != 8) {
                this.t0.setVisibility(8);
            }
        }
    }

    public final void b2() {
        cnc cncVar = this.J;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (cncVar != null) {
            aVar.setTitle(s1(cncVar.type));
        } else {
            aVar.setTitle(ki6.M0(2131747057, null));
        }
        e2(2);
        e2(3);
        e2(1);
        e2(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String, wie] */
    /* JADX WARN: Type inference failed for: r9v42 */
    public final void c1(Context context) {
        long j;
        ?? r9;
        byte b;
        String str;
        byte b2;
        String str2;
        CharSequence charSequence;
        rnc rncVar;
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
            tg4.g(e, true);
        }
        jge jgeVar = new jge(context);
        this.t0 = jgeVar;
        int i = aje.V6;
        cke.Z(jgeVar, context, R.drawable.greydivider_top, i);
        this.t0.setPadding(0, nm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, nqh.o(-1, -2));
        b1(true);
        cnc cncVar = this.J;
        if (cncVar != null) {
            rnc rncVar2 = cncVar.type;
            rnc rncVar3 = rnc.x;
            rnc rncVar4 = rnc.n;
            j = 0;
            rnc rncVar5 = rnc.y;
            rnc rncVar6 = rnc.b;
            rnc rncVar7 = rnc.w;
            if (rncVar2 == rncVar7) {
                this.actionBar.setTitle(ki6.M0(2131754668, null));
            } else if (rncVar2 == rncVar6) {
                this.actionBar.setTitle(ki6.M0(2131754677, null));
            } else if (rncVar2 == rncVar5) {
                this.actionBar.setTitle(ki6.M0(2131754666, null));
            } else if (rncVar2 == rncVar4) {
                this.actionBar.setTitle(ki6.M0(2131754670, null));
            } else if (rncVar2 == rncVar3) {
                this.actionBar.setTitle(ki6.M0(2131754667, null));
            }
            zl5 zl5Var = new zl5(context);
            this.n0 = zl5Var;
            zl5Var.setText(ki6.M0(2131747141, null));
            zl5 zl5Var2 = this.n0;
            int i2 = aje.X5;
            cke.h(i2, null, zl5Var2);
            this.g0.addView(this.n0, nqh.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.h0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.h0, nqh.o(-1, -2));
            rhe rheVar = new rhe(context);
            this.V = rheVar;
            wu9 L0 = aje.L0(true);
            yje M = cke.M(i2);
            int i3 = aje.c6;
            yje M2 = cke.M(i3);
            rheVar.setBackground(L0);
            cke.j(rheVar, L0, M, M2, null);
            this.g0.addView(this.V, nqh.o(-1, -2));
            this.V.setOnClickListener(new l88(this, (byte) 7));
            jge jgeVar2 = new jge(context);
            this.r0 = jgeVar2;
            cke.Z(jgeVar2, context, R.drawable.greydivider, i);
            if (this.c != 0) {
                String M0 = ki6.M0(2131747192, null);
                this.D1 = M0;
                str2 = M0;
            } else {
                rnc rncVar8 = this.J.type;
                if (rncVar8 == rncVar7) {
                    String M02 = ki6.M0(2131747190, null);
                    this.D1 = M02;
                    str2 = M02;
                } else if (rncVar8 == rncVar5) {
                    String M03 = ki6.M0(2131747186, null);
                    this.D1 = M03;
                    str2 = M03;
                } else if (rncVar8 == rncVar4) {
                    String M04 = ki6.M0(2131747176, null);
                    this.D1 = M04;
                    str2 = M04;
                } else if (rncVar8 == rncVar3) {
                    String M05 = ki6.M0(2131747174, null);
                    this.D1 = M05;
                    str2 = M05;
                } else if (rncVar8 == rncVar6) {
                    String M06 = ki6.M0(2131747188, null);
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
                rncVar = rncVar6;
                str3 = str2;
            } else {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                spannableStringBuilder.append((CharSequence) "\n\n");
                spannableStringBuilder.append((CharSequence) this.D1);
                charSequence = "\n\n";
                rncVar = rncVar6;
                spannableStringBuilder.setSpan(new at4(aje.j7, null), 0, str5.length(), 33);
                hashMap2.put("files_all", "");
                str3 = spannableStringBuilder;
            }
            this.r0.setText(str3);
            this.g0.addView(this.r0, nqh.o(-1, -2));
            if (this.J.translation_required) {
                zl5 zl5Var3 = new zl5(context);
                this.n0 = zl5Var3;
                zl5Var3.setText(ki6.M0(2131747020, null));
                cke.h(i2, null, this.n0);
                this.g0.addView(this.n0, nqh.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.l0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.g0.addView(this.l0, nqh.o(-1, -2));
                rhe rheVar2 = new rhe(context);
                this.b0 = rheVar2;
                wu9 L02 = aje.L0(true);
                yje M3 = cke.M(i2);
                yje M4 = cke.M(i3);
                rheVar2.setBackground(L02);
                cke.j(rheVar2, L02, M3, M4, null);
                this.g0.addView(this.b0, nqh.o(-1, -2));
                this.b0.setOnClickListener(new l88(this, (byte) 8));
                jge jgeVar3 = new jge(context);
                this.s0 = jgeVar3;
                cke.Z(jgeVar3, context, R.drawable.greydivider, i);
                if (this.c != 0) {
                    String M07 = ki6.M0(2131747168, null);
                    this.E1 = M07;
                    str4 = M07;
                } else {
                    rnc rncVar9 = this.J.type;
                    if (rncVar9 == rncVar7) {
                        String M08 = ki6.M0(2131747173, null);
                        this.E1 = M08;
                        str4 = M08;
                    } else if (rncVar9 == rncVar5) {
                        String M09 = ki6.M0(2131747171, null);
                        this.E1 = M09;
                        str4 = M09;
                    } else if (rncVar9 == rncVar4) {
                        String M010 = ki6.M0(2131747170, null);
                        this.E1 = M010;
                        str4 = M010;
                    } else if (rncVar9 == rncVar3) {
                        String M011 = ki6.M0(2131747169, null);
                        this.E1 = M011;
                        str4 = M011;
                    } else if (rncVar9 == rncVar) {
                        String M012 = ki6.M0(2131747172, null);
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
                        spannableStringBuilder2.setSpan(new at4(aje.j7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.s0.setText(str6);
                this.g0.addView(this.s0, nqh.o(-1, -2));
            }
            r9 = 0;
        } else {
            j = 0;
            r9 = 0;
            this.actionBar.setTitle(ki6.M0(2131747167, null));
        }
        zl5 zl5Var4 = new zl5(context);
        this.n0 = zl5Var4;
        zl5Var4.setText(ki6.M0(2131747166, r9));
        cke.h(aje.X5, r9, this.n0);
        this.g0.addView(this.n0, nqh.o(-1, -2));
        this.c0 = new EditTextBoldCursor[6];
        int i4 = 0;
        while (true) {
            b = 10;
            if (i4 >= 6) {
                break;
            }
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.c0[i4] = editTextBoldCursor;
            v88 v88Var = new v88(context, editTextBoldCursor, (byte) 0);
            v88Var.setWillNotDraw(false);
            this.g0.addView(v88Var, nqh.o(-1, -2));
            int i5 = aje.X5;
            cke.h(i5, null, v88Var);
            if (i4 == 5) {
                View view = new View(context);
                this.W = view;
                cke.h(i5, null, view);
                this.g0.addView(this.W, nqh.o(-1, 6));
            }
            if (this.z0 && this.J != null) {
                v88Var.setVisibility(8);
                View view2 = this.W;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.c0[i4].setTag(Integer.valueOf(i4));
            this.c0[i4].setSupportRtlHint(true);
            this.c0[i4].setTextSize(1, 16.0f);
            cke.A(this.c0[i4], aje.B6, null);
            cke.z(this.c0[i4], aje.F6, null);
            this.c0[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.c0[i4];
            int i6 = aje.A6;
            cke.X(editTextBoldCursor2, i6, null);
            this.c0[i4].setBackgroundDrawable(null);
            cke.v(this.c0[i4], i6, null);
            this.c0[i4].setCursorSize(nm.M(20.0f));
            this.c0[i4].setCursorWidth(1.5f);
            cke.F(this.c0[i4], aje.e6, aje.f6, aje.j7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new n88(this, (byte) 2));
                this.c0[i4].setInputType(0);
                this.c0[i4].setFocusable(false);
            } else {
                editTextBoldCursorArr[i4].setInputType(16385);
                this.c0[i4].setImeOptions(268435461);
            }
            byte b3 = 3;
            if (i4 == 0) {
                this.c0[i4].setHintText(ki6.M0(2131747025, null));
                str = "street_line1";
            } else if (i4 == 1) {
                this.c0[i4].setHintText(ki6.M0(2131747024, null));
                str = "street_line2";
            } else if (i4 == 2) {
                this.c0[i4].setHintText(ki6.M0(2131747045, null));
                str = "post_code";
            } else if (i4 == 3) {
                this.c0[i4].setHintText(ki6.M0(2131747160, null));
                str = "city";
            } else if (i4 == 4) {
                this.c0[i4].setHintText(ki6.M0(2131747026, null));
                str = "state";
            } else if (i4 == 5) {
                this.c0[i4].setHintText(ki6.M0(2131747159, null));
                str = "country_code";
            } else {
                i4++;
            }
            U1(this.w1, this.c0[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new w88(this, editTextBoldCursor, str));
                b2 = 0;
                this.c0[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                b2 = 0;
                editTextBoldCursorArr2[i4].addTextChangedListener(new x88(this, editTextBoldCursor, str, b2));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.c0[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.c0[i4].setPadding(b2, b2, b2, b2);
            this.c0[i4].setGravity((ki6.a0 ? 5 : 3) | 16);
            v88Var.addView(this.c0[i4], nqh.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.c0[i4].setOnEditorActionListener(new o88(this, b3));
            i4++;
        }
        yka ykaVar = new yka(context, (g59) null);
        this.p0 = ykaVar;
        this.g0.addView(ykaVar, nqh.o(-1, -2));
        if (this.z0 && this.J != null) {
            this.n0.setVisibility(8);
            this.p0.setVisibility(8);
        }
        long j2 = this.c;
        fnc fncVar = this.M;
        if (((j2 == j && this.J != null) || this.L == null || this.z0) && fncVar == null) {
            yka ykaVar2 = this.p0;
            int i7 = aje.V6;
            cke.Z(ykaVar2, context, R.drawable.greydivider_bottom, i7);
            if (this.z0 && this.J != null) {
                cke.Z(this.r0, context, R.drawable.greydivider_bottom, i7);
            }
        } else {
            if (fncVar != null) {
                S0(fncVar.files);
                U0(fncVar.translation);
            }
            yka ykaVar3 = this.p0;
            int i8 = aje.V6;
            cke.Z(ykaVar3, context, R.drawable.greydivider, i8);
            rhe rheVar3 = new rhe(context);
            cke.X(rheVar3.getTextView(), aje.j7, null);
            wu9 L03 = aje.L0(true);
            yje M5 = cke.M(aje.X5);
            yje M6 = cke.M(aje.c6);
            rheVar3.setBackground(L03);
            cke.j(rheVar3, L03, M5, M6, null);
            if (this.J == null) {
                rheVar3.b(ki6.M0(2131747152, null), false);
            } else {
                rheVar3.b(ki6.M0(2131747157, null), false);
            }
            this.g0.addView(rheVar3, nqh.o(-1, -2));
            rheVar3.setOnClickListener(new l88(this, b));
            yka ykaVar4 = new yka(context, (g59) null);
            this.p0 = ykaVar4;
            cke.Z(ykaVar4, context, R.drawable.greydivider_bottom, i8);
            this.g0.addView(this.p0, nqh.o(-1, -2));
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
        if (u1(rnc.s) || u1(rnc.d) || u1(rnc.r) || u1(rnc.h) || u1(rnc.f) || u1(rnc.e) || u1(rnc.c) || u1(rnc.a) || u1(rnc.y) || u1(rnc.n) || u1(rnc.x) || u1(rnc.b) || u1(rnc.w)) {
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
        qzc qzcVar;
        wie wieVar;
        rnc rncVar;
        rnc rncVar2;
        ArrayList arrayList;
        cnc cncVar;
        cnc cncVar2;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        qzc f;
        v22 v22Var;
        u98 u98Var = this;
        Context context2 = context;
        u98Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        u98Var.actionBar.setAllowOverlayTitle(true);
        u98Var.actionBar.setActionBarMenuOnItemClick(new g98(u98Var));
        byte b2 = 5;
        int i2 = u98Var.b;
        if (i2 == 7) {
            he heVar = new he(u98Var, context2, b2);
            u98Var.f0 = heVar;
            u98Var.fragmentView = heVar;
            heVar.setFillViewport(true);
            nm.z3(u98Var.f0, aje.v0(null, aje.m8, false));
        } else {
            FrameLayout frameLayout = new FrameLayout(context2);
            u98Var.fragmentView = frameLayout;
            cke.h(aje.U6, null, frameLayout);
            bm3 bm3Var = new bm3(context2, b2);
            u98Var.f0 = bm3Var;
            bm3Var.setFillViewport(true);
            nm.z3(u98Var.f0, aje.v0(null, aje.m8, false));
            frameLayout.addView(u98Var.f0, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i2 == 0 ? 48.0f : 0.0f));
            LinearLayout linearLayout = new LinearLayout(context2);
            u98Var.g0 = linearLayout;
            linearLayout.setOrientation(1);
            u98Var.f0.addView(u98Var.g0, new FrameLayout.LayoutParams(-1, -2));
        }
        if (i2 != 0 && i2 != 8) {
            u98Var.P = u98Var.actionBar.y().g(2, R.drawable.ic_ab_done, nm.M(56.0f), ki6.M0(2131751277, null));
            ry2 ry2Var = new ry2(context2, 1);
            u98Var.R = ry2Var;
            ry2Var.setAlpha(0.0f);
            u98Var.R.setScaleX(0.1f);
            u98Var.R.setScaleY(0.1f);
            u98Var.R.setVisibility(4);
            u98Var.P.addView(u98Var.R, nqh.c(-1.0f, -1));
            if ((i2 == 1 || i2 == 2) && (v22Var = u98Var.V0) != null) {
                try {
                    if (v22Var.isShowing()) {
                        u98Var.V0.dismiss();
                    }
                } catch (Exception unused) {
                }
                u98Var.V0.C0();
                u98Var.V0 = null;
            }
        }
        if (i2 == 5) {
            if (u98Var.H != null) {
                int i3 = 0;
                while (true) {
                    if (i3 >= u98Var.H.users.size()) {
                        f = null;
                        break;
                    }
                    qzc qzcVar2 = u98Var.H.users.get(i3);
                    if (qzcVar2.id == u98Var.c) {
                        f = qzcVar2;
                        break;
                    }
                    i3++;
                }
            } else {
                f = b6f.h(u98Var.currentAccount).f();
            }
            FrameLayout frameLayout2 = (FrameLayout) u98Var.fragmentView;
            u98Var.actionBar.setTitle(ki6.M0(2131743686, null));
            g64 g64Var = new g64(context2, null);
            u98Var.J0 = g64Var;
            g64Var.b();
            frameLayout2.addView(u98Var.J0, nqh.c(-1.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context2);
            u98Var.P0 = frameLayout3;
            u98Var.g0.addView(frameLayout3, nqh.o(-1, 100));
            cg0 cg0Var = new cg0(context2);
            cg0Var.setRoundRadius(nm.M(32.0f));
            u98Var.P0.addView(cg0Var, nqh.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
            cg0Var.g(f, new sd0(0, f));
            jge jgeVar = new jge(context2);
            u98Var.K0 = jgeVar;
            jgeVar.getTextView().setGravity(1);
            long j = u98Var.c;
            jge jgeVar2 = u98Var.K0;
            if (j == 0) {
                jgeVar2.setText(ki6.M0(2131747029, null));
            } else {
                jgeVar2.setText(nm.X2(ki6.a0("PassportRequest", null, 2131747043, n6f.k(f, true))));
            }
            ((FrameLayout.LayoutParams) u98Var.K0.getTextView().getLayoutParams()).gravity = 1;
            u98Var.g0.addView(u98Var.K0, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
            ImageView imageView = new ImageView(context2);
            u98Var.M0 = imageView;
            imageView.setImageResource(R.drawable.no_password);
            cke.s(u98Var.M0, aje.Ie, null, PorterDuff.Mode.MULTIPLY);
            u98Var.g0.addView(u98Var.M0, nqh.t(-2, -2, 49, 0, 13, 0, 0));
            TextView textView = new TextView(context2);
            u98Var.N0 = textView;
            textView.setTextSize(1, 14.0f);
            u98Var.N0.setGravity(1);
            u98Var.N0.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), nm.M(17.0f));
            cke.X(u98Var.N0, aje.v6, null);
            u98Var.N0.setText(ki6.M0(2131743684, null));
            u98Var.g0.addView(u98Var.N0, nqh.d(-2, -2.0f, (ki6.a0 ? 5 : 3) | 48, 21.0f, 10.0f, 21.0f, 0.0f));
            TextView textView2 = new TextView(context2);
            u98Var.O0 = textView2;
            cke.X(textView2, aje.l6, null);
            u98Var.O0.setGravity(17);
            u98Var.O0.setTextSize(1, 16.0f);
            u98Var.O0.setTypeface(nm.o());
            u98Var.O0.setText(ki6.M0(2131743685, null));
            u98Var.g0.addView(u98Var.O0, nqh.d(-1, 24.0f, (ki6.a0 ? 5 : 3) | 48, 21.0f, 9.0f, 21.0f, 0.0f));
            u98Var.O0.setOnClickListener(new l88(u98Var, (byte) 11));
            u98Var.c0 = new EditTextBoldCursor[1];
            u98Var.d0 = new ViewGroup[]{new FrameLayout(context2)};
            u98Var.g0.addView(u98Var.d0[0], nqh.o(-1, 50));
            cke.h(aje.X5, null, u98Var.d0[0]);
            u98Var.c0[0] = new EditTextBoldCursor(context2);
            u98Var.c0[0].setTag(0);
            u98Var.c0[0].setTextSize(1, 16.0f);
            cke.D(u98Var.c0[0], aje.B6, null);
            EditTextBoldCursor editTextBoldCursor = u98Var.c0[0];
            int i4 = aje.A6;
            cke.X(editTextBoldCursor, i4, null);
            u98Var.c0[0].setBackgroundDrawable(null);
            cke.v(u98Var.c0[0], i4, null);
            u98Var.c0[0].setCursorSize(nm.M(20.0f));
            u98Var.c0[0].setCursorWidth(1.5f);
            u98Var.c0[0].setInputType(yv7.M1);
            u98Var.c0[0].setMaxLines(1);
            u98Var.c0[0].setLines(1);
            u98Var.c0[0].setSingleLine(true);
            u98Var.c0[0].setTransformationMethod(PasswordTransformationMethod.getInstance());
            u98Var.c0[0].setTypeface(Typeface.DEFAULT);
            u98Var.c0[0].setImeOptions(268435462);
            u98Var.c0[0].setPadding(0, 0, 0, nm.M(6.0f));
            u98Var.c0[0].setGravity(ki6.a0 ? 5 : 3);
            u98Var.d0[0].addView(u98Var.c0[0], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            u98Var.c0[0].setOnEditorActionListener(new o88(u98Var, (byte) 4));
            u98Var.c0[0].setCustomSelectionActionModeCallback(new l78((byte) 2));
            jge jgeVar3 = new jge(context2);
            u98Var.L0 = jgeVar3;
            cke.Z(jgeVar3, context2, R.drawable.greydivider_bottom, aje.V6);
            u98Var.L0.setText(ki6.a0("PassportRequestPasswordInfo", null, 2131747042, new Object[0]));
            u98Var.g0.addView(u98Var.L0, nqh.o(-1, -2));
            TextView textView3 = new TextView(context2);
            u98Var.Q0 = textView3;
            cke.X(textView3, aje.k6, null);
            u98Var.Q0.setTextSize(1, 14.0f);
            u98Var.Q0.setText(ki6.M0(2131750509, null));
            u98Var.Q0.setPadding(0, 0, 0, 0);
            u98Var.g0.addView(u98Var.Q0, nqh.t(-2, 30, (ki6.a0 ? 5 : 3) | 48, 21, 0, 21, 0));
            u98Var.Q0.setOnClickListener(new l88(u98Var, (byte) 12));
            u98Var.d2();
        } else if (i2 == 0) {
            if (u98Var.H != null) {
                for (int i5 = 0; i5 < u98Var.H.users.size(); i5++) {
                    qzc qzcVar3 = u98Var.H.users.get(i5);
                    if (qzcVar3.id == u98Var.c) {
                        qzcVar = qzcVar3;
                        break;
                    }
                }
            }
            qzcVar = null;
            FrameLayout frameLayout4 = (FrameLayout) u98Var.fragmentView;
            u98Var.actionBar.setTitle(ki6.M0(2131743686, null));
            u98Var.actionBar.y().a(1, R.drawable.msg_info);
            if (qzcVar != null) {
                FrameLayout frameLayout5 = new FrameLayout(context2);
                u98Var.g0.addView(frameLayout5, nqh.o(-1, 100));
                cg0 cg0Var2 = new cg0(context2);
                cg0Var2.setRoundRadius(nm.M(32.0f));
                frameLayout5.addView(cg0Var2, nqh.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
                cg0Var2.g(qzcVar, new sd0(0, qzcVar));
                jge jgeVar4 = new jge(context2);
                u98Var.r0 = jgeVar4;
                cke.Z(jgeVar4, context2, R.drawable.greydivider_top, aje.V6);
                u98Var.r0.setText(nm.X2(ki6.a0("PassportRequest", null, 2131747043, n6f.k(qzcVar, true))));
                u98Var.r0.getTextView().setGravity(1);
                ((FrameLayout.LayoutParams) u98Var.r0.getTextView().getLayoutParams()).gravity = 1;
                u98Var.g0.addView(u98Var.r0, nqh.o(-1, -2));
            }
            zl5 zl5Var = new zl5(context2);
            u98Var.n0 = zl5Var;
            zl5Var.setText(ki6.M0(2131747041, null));
            cke.h(aje.X5, null, u98Var.n0);
            u98Var.g0.addView(u98Var.n0, nqh.o(-1, -2));
            x2d x2dVar = u98Var.H;
            if (x2dVar != null) {
                int size = x2dVar.required_types.size();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int i6 = 0;
                boolean z2 = false;
                int i7 = 0;
                boolean z3 = false;
                int i8 = 0;
                while (true) {
                    rncVar = rnc.a;
                    rncVar2 = rnc.r;
                    if (i6 >= size) {
                        break;
                    }
                    bnc bncVar = u98Var.H.required_types.get(i6);
                    if (bncVar instanceof cnc) {
                        cnc cncVar3 = (cnc) bncVar;
                        if (w1(cncVar3.type)) {
                            arrayList4.add(cncVar3);
                            i7++;
                        } else if (v1(cncVar3.type)) {
                            arrayList5.add(cncVar3);
                            i8++;
                        } else {
                            rnc rncVar3 = cncVar3.type;
                            if (rncVar3 == rncVar2) {
                                z2 = true;
                            } else if (rncVar3 == rncVar) {
                                z3 = true;
                            }
                        }
                    } else if (bncVar instanceof dnc) {
                        dnc dncVar = (dnc) bncVar;
                        if (!dncVar.types.isEmpty()) {
                            bnc bncVar2 = dncVar.types.get(0);
                            if (bncVar2 instanceof cnc) {
                                cnc cncVar4 = (cnc) bncVar2;
                                if (w1(cncVar4.type)) {
                                    int size2 = dncVar.types.size();
                                    for (int i9 = 0; i9 < size2; i9++) {
                                        bnc bncVar3 = dncVar.types.get(i9);
                                        if (bncVar3 instanceof cnc) {
                                            arrayList4.add((cnc) bncVar3);
                                        }
                                    }
                                    i7++;
                                } else if (v1(cncVar4.type)) {
                                    int size3 = dncVar.types.size();
                                    for (int i10 = 0; i10 < size3; i10++) {
                                        bnc bncVar4 = dncVar.types.get(i10);
                                        if (bncVar4 instanceof cnc) {
                                            arrayList5.add((cnc) bncVar4);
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
                    bnc bncVar5 = u98Var.H.required_types.get(i11);
                    if (bncVar5 instanceof cnc) {
                        cnc cncVar5 = (cnc) bncVar5;
                        rnc rncVar4 = cncVar5.type;
                        if (rncVar4 == rnc.s || rncVar4 == rnc.d) {
                            cncVar2 = cncVar5;
                            arrayList = null;
                            z = false;
                        } else if (rncVar4 == rncVar2) {
                            if (!z4) {
                                arrayList3 = arrayList4;
                                arrayList = arrayList3;
                                z = false;
                                cncVar2 = cncVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            cncVar2 = cncVar5;
                        } else if (rncVar4 == rncVar) {
                            if (!z5) {
                                arrayList3 = arrayList5;
                                arrayList = arrayList3;
                                z = false;
                                cncVar2 = cncVar5;
                            }
                            arrayList3 = null;
                            arrayList = arrayList3;
                            z = false;
                            cncVar2 = cncVar5;
                        } else {
                            if (z4 && w1(rncVar4)) {
                                arrayList2 = new ArrayList();
                                arrayList2.add(cncVar5);
                                cncVar5 = new cnc();
                                cncVar5.type = rncVar2;
                            } else {
                                if (z5 && v1(cncVar5.type)) {
                                    arrayList2 = new ArrayList();
                                    arrayList2.add(cncVar5);
                                    cncVar5 = new cnc();
                                    cncVar5.type = rncVar;
                                }
                                i11++;
                            }
                            arrayList = arrayList2;
                            z = true;
                            cncVar2 = cncVar5;
                        }
                        u98Var = this;
                        u98Var.T0(context, cncVar2, arrayList, z, i11 != size + (-1));
                        i11++;
                    } else {
                        if (bncVar5 instanceof dnc) {
                            dnc dncVar2 = (dnc) bncVar5;
                            if (!dncVar2.types.isEmpty()) {
                                bnc bncVar6 = dncVar2.types.get(0);
                                if (bncVar6 instanceof cnc) {
                                    cnc cncVar6 = (cnc) bncVar6;
                                    if ((z4 && w1(cncVar6.type)) || (z5 && v1(cncVar6.type))) {
                                        arrayList = new ArrayList();
                                        int size4 = dncVar2.types.size();
                                        int i12 = 0;
                                        while (i12 < size4) {
                                            bnc bncVar7 = dncVar2.types.get(i12);
                                            dnc dncVar3 = dncVar2;
                                            if (bncVar7 instanceof cnc) {
                                                arrayList.add((cnc) bncVar7);
                                            }
                                            i12++;
                                            dncVar2 = dncVar3;
                                        }
                                        if (w1(cncVar6.type)) {
                                            cncVar = new cnc();
                                            cncVar.type = rncVar2;
                                        } else {
                                            cncVar = new cnc();
                                            cncVar.type = rncVar;
                                        }
                                        cncVar2 = cncVar;
                                        z = true;
                                        u98Var = this;
                                        u98Var.T0(context, cncVar2, arrayList, z, i11 != size + (-1));
                                    }
                                }
                            }
                        }
                        i11++;
                    }
                }
                context2 = context;
            }
            if (qzcVar != null) {
                jge jgeVar5 = new jge(context2);
                u98Var.r0 = jgeVar5;
                cke.Z(jgeVar5, context2, R.drawable.greydivider_bottom, aje.V6);
                jge jgeVar6 = u98Var.r0;
                int i13 = aje.v6;
                jgeVar6.setLinkTextColorKey(i13);
                if (TextUtils.isEmpty(u98Var.H.privacy_policy_url)) {
                    wieVar = null;
                    u98Var.r0.setText(nm.X2(ki6.a0("PassportNoPolicy", null, 2131747058, n6f.k(qzcVar, true), qzcVar.username)));
                } else {
                    String a0 = ki6.a0("PassportPolicy", null, 2131747046, n6f.k(qzcVar, true), qzcVar.username);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    int indexOf = a0.indexOf(42);
                    int lastIndexOf = a0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        u98Var.r0.getTextView().setMovementMethod(new jm((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new r41(u98Var, (byte) 10), indexOf, lastIndexOf - 1, 33);
                    }
                    u98Var.r0.setText(spannableStringBuilder);
                    wieVar = null;
                }
                cke.C(u98Var.r0.getTextView(), i13, wieVar);
                u98Var.r0.getTextView().setGravity(1);
                u98Var.g0.addView(u98Var.r0, nqh.o(-1, -2));
            }
            FrameLayout frameLayout6 = new FrameLayout(context2);
            u98Var.U = frameLayout6;
            int i14 = aje.ai;
            int v0 = aje.v0(null, i14, false);
            int i15 = aje.bi;
            wu9 e0 = aje.e0(v0, aje.v0(null, i15, false));
            yje M = cke.M(i14);
            yje M2 = cke.M(i15);
            frameLayout6.setBackground(e0);
            cke.j(frameLayout6, e0, M, M2, null);
            frameLayout4.addView(u98Var.U, nqh.e(-1, 48, 80));
            u98Var.U.setOnClickListener(new l88(u98Var, (byte) 15));
            TextView textView4 = new TextView(context2);
            u98Var.S = textView4;
            textView4.setCompoundDrawablePadding(nm.M(8.0f));
            u98Var.S.setCompoundDrawablesWithIntrinsicBounds(R.drawable.authorize, 0, 0, 0);
            cke.X(u98Var.S, aje.ci, null);
            u98Var.S.setText(ki6.M0(2131747163, null));
            u98Var.S.setTextSize(1, 14.0f);
            u98Var.S.setGravity(17);
            u98Var.S.setTypeface(nm.o());
            u98Var.U.addView(u98Var.S, nqh.e(-2, -1, 17));
            ry2 ry2Var2 = new ry2(context2, 0);
            u98Var.T = ry2Var2;
            ry2Var2.setVisibility(4);
            u98Var.U.addView(u98Var.T, nqh.c(-1.0f, -1));
            View view = new View(context2);
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            frameLayout4.addView(view, nqh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        } else if (i2 == 1) {
            f1(context);
            if (u98Var.a == null) {
                u98Var.a = u98Var.n1();
            }
        } else if (i2 == 2) {
            c1(context);
            if (u98Var.a == null) {
                u98Var.a = u98Var.n1();
            }
        } else if (i2 == 3) {
            h1(context);
        } else if (i2 == 4) {
            u98Var.actionBar.setTitle(ki6.M0(2131747140, null));
            if (TextUtils.isEmpty(u98Var.h1)) {
                i = -1;
            } else {
                rhe rheVar = new rhe(context2);
                cke.X(rheVar.getTextView(), aje.k6, null);
                wu9 L0 = aje.L0(true);
                yje M3 = cke.M(aje.X5);
                yje M4 = cke.M(aje.c6);
                rheVar.setBackground(L0);
                cke.j(rheVar, L0, M3, M4, null);
                rheVar.b(ki6.a0("PassportPhoneUseSame", null, 2131747049, u98Var.h1), false);
                u98Var.g0.addView(rheVar, nqh.o(-1, -2));
                rheVar.setOnClickListener(new l88(u98Var, (byte) 0));
                jge jgeVar7 = new jge(context2);
                u98Var.r0 = jgeVar7;
                cke.Z(jgeVar7, context2, R.drawable.greydivider_bottom, aje.V6);
                u98Var.r0.setText(ki6.M0(2131747048, null));
                i = -1;
                u98Var.g0.addView(u98Var.r0, nqh.o(-1, -2));
            }
            u98Var.c0 = new EditTextBoldCursor[1];
            FrameLayout frameLayout7 = new FrameLayout(context2);
            u98Var.g0.addView(frameLayout7, nqh.o(i, 50));
            cke.h(aje.X5, null, frameLayout7);
            u98Var.c0[0] = new EditTextBoldCursor(context2);
            u98Var.c0[0].setTag(0);
            u98Var.c0[0].setTextSize(1, 16.0f);
            cke.D(u98Var.c0[0], aje.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = u98Var.c0[0];
            int i16 = aje.A6;
            cke.X(editTextBoldCursor2, i16, null);
            u98Var.c0[0].setBackgroundDrawable(null);
            cke.v(u98Var.c0[0], i16, null);
            u98Var.c0[0].setCursorSize(nm.M(20.0f));
            u98Var.c0[0].setCursorWidth(1.5f);
            u98Var.c0[0].setInputType(33);
            u98Var.c0[0].setImeOptions(268435462);
            u98Var.c0[0].setHint(ki6.M0(2131746941, null));
            fnc fncVar = u98Var.L;
            if (fncVar != null) {
                ymc ymcVar = fncVar.plain_data;
                if (ymcVar instanceof zmc) {
                    zmc zmcVar = (zmc) ymcVar;
                    if (!TextUtils.isEmpty(zmcVar.email)) {
                        b = 0;
                        u98Var.c0[0].setText(zmcVar.email);
                        EditTextBoldCursor editTextBoldCursor3 = u98Var.c0[b];
                        editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                        u98Var.c0[b].setPadding(b, b, b, nm.M(6.0f));
                        u98Var.c0[b].setGravity(!ki6.a0 ? 5 : 3);
                        frameLayout7.addView(u98Var.c0[b], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        u98Var.c0[b].setOnEditorActionListener(new o88(u98Var, b));
                        jge jgeVar8 = new jge(context2);
                        u98Var.r0 = jgeVar8;
                        cke.Z(jgeVar8, context2, R.drawable.greydivider_bottom, aje.V6);
                        u98Var.r0.setText(ki6.M0(2131747137, null));
                        u98Var.g0.addView(u98Var.r0, nqh.o(-1, -2));
                    }
                }
            }
            b = 0;
            EditTextBoldCursor editTextBoldCursor32 = u98Var.c0[b];
            editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
            u98Var.c0[b].setPadding(b, b, b, nm.M(6.0f));
            u98Var.c0[b].setGravity(!ki6.a0 ? 5 : 3);
            frameLayout7.addView(u98Var.c0[b], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            u98Var.c0[b].setOnEditorActionListener(new o88(u98Var, b));
            jge jgeVar82 = new jge(context2);
            u98Var.r0 = jgeVar82;
            cke.Z(jgeVar82, context2, R.drawable.greydivider_bottom, aje.V6);
            u98Var.r0.setText(ki6.M0(2131747137, null));
            u98Var.g0.addView(u98Var.r0, nqh.o(-1, -2));
        } else {
            HashMap hashMap = u98Var.w1;
            if (i2 == 6) {
                u98Var.actionBar.setTitle(ki6.M0(2131747140, null));
                u98Var.c0 = new EditTextBoldCursor[1];
                FrameLayout frameLayout8 = new FrameLayout(context2);
                u98Var.g0.addView(frameLayout8, nqh.o(-1, 50));
                cke.h(aje.X5, null, frameLayout8);
                byte b3 = 0;
                u98Var.c0[0] = new EditTextBoldCursor(context2);
                u98Var.c0[0].setTag(0);
                u98Var.c0[0].setTextSize(1, 16.0f);
                cke.D(u98Var.c0[0], aje.B6, null);
                EditTextBoldCursor editTextBoldCursor4 = u98Var.c0[0];
                int i17 = aje.A6;
                cke.X(editTextBoldCursor4, i17, null);
                u98Var.c0[0].setBackgroundDrawable(null);
                cke.v(u98Var.c0[0], i17, null);
                u98Var.c0[0].setCursorSize(nm.M(20.0f));
                u98Var.c0[0].setCursorWidth(1.5f);
                u98Var.c0[0].setInputType(3);
                u98Var.c0[0].setImeOptions(268435462);
                u98Var.c0[0].setHint(ki6.M0(2131747139, null));
                EditTextBoldCursor editTextBoldCursor5 = u98Var.c0[0];
                editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                u98Var.c0[0].setPadding(0, 0, 0, nm.M(6.0f));
                u98Var.c0[0].setGravity(ki6.a0 ? 5 : 3);
                frameLayout8.addView(u98Var.c0[0], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                u98Var.c0[0].setOnEditorActionListener(new o88(u98Var, (byte) 5));
                u98Var.c0[0].addTextChangedListener(new h98(u98Var, b3));
                jge jgeVar9 = new jge(context2);
                u98Var.r0 = jgeVar9;
                cke.Z(jgeVar9, context2, R.drawable.greydivider_bottom, aje.V6);
                u98Var.r0.setText(ki6.a0("PassportEmailVerifyInfo", null, 2131747136, hashMap.get("email")));
                u98Var.g0.addView(u98Var.r0, nqh.o(-1, -2));
            } else if (i2 == 7) {
                u98Var.actionBar.setTitle(ki6.M0(2131747053, null));
                FrameLayout frameLayout9 = new FrameLayout(context2);
                u98Var.f0.addView(frameLayout9, nqh.x(-1, -2, 51));
                for (int i18 = 0; i18 < 3; i18++) {
                    q98 q98Var = new q98(u98Var, context2, i18 + 2);
                    fva[] fvaVarArr = u98Var.N1;
                    fvaVarArr[i18] = q98Var;
                    q98Var.setVisibility(8);
                    frameLayout9.addView(fvaVarArr[i18], nqh.d(-1, -1.0f, 51, nm.S1() ? 26.0f : 18.0f, 30.0f, nm.S1() ? 26.0f : 18.0f, 0.0f));
                }
                Bundle bundle = new Bundle();
                bundle.putString("phone", (String) hashMap.get("phone"));
                u98Var.m1(bundle, u98Var.O, false);
            } else if (i2 == 8) {
                g1(context);
            }
        }
        return u98Var.fragmentView;
    }

    public final void d1() {
        if (getParentActivity() == null || this.V0 != null) {
            return;
        }
        v22 v22Var = new v22(getParentActivity(), this, false, false);
        this.V0 = v22Var;
        v22Var.g3 = new f98((Object) this, (byte) 0);
    }

    public final void d2() {
        ImageView imageView = this.M0;
        if (imageView != null) {
            p3d p3dVar = this.N;
            if (p3dVar == null || this.R0 != 0) {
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
            boolean z = p3dVar.has_password;
            jge jgeVar = this.K0;
            if (!z) {
                jgeVar.setVisibility(0);
                this.M0.setVisibility(0);
                this.N0.setVisibility(0);
                this.O0.setVisibility(0);
                this.P0.setVisibility(8);
                this.d0[0].setVisibility(8);
                this.P.setVisibility(8);
                this.Q0.setVisibility(8);
                this.L0.setVisibility(8);
                this.K0.setLayoutParams(nqh.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                this.J0.setVisibility(8);
                return;
            }
            jgeVar.setVisibility(0);
            this.M0.setVisibility(8);
            this.N0.setVisibility(8);
            this.O0.setVisibility(8);
            this.J0.setVisibility(8);
            this.P0.setVisibility(0);
            this.d0[0].setVisibility(0);
            this.P.setVisibility(0);
            this.Q0.setVisibility(0);
            this.L0.setVisibility(0);
            this.K0.setLayoutParams(nqh.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            if (this.c0 != null) {
                p3d p3dVar2 = this.N;
                if (p3dVar2 == null || TextUtils.isEmpty(p3dVar2.hint)) {
                    this.c0[0].setHint(ki6.M0(2131748365, null));
                } else {
                    this.c0[0].setHint(this.N.hint);
                }
            }
        }
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        s98 s98Var;
        r7 r7Var;
        if (i != yv7.W1) {
            if (i == yv7.X1 || i != yv7.r0) {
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
                    s3d s3dVar = new s3d();
                    this.N = s3dVar;
                    s3dVar.current_algo = (vhc) objArr[1];
                    s3dVar.new_secure_algo = (umc) objArr[2];
                    s3dVar.secure_random = (byte[]) objArr[3];
                    s3dVar.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    p3d p3dVar = this.N;
                    p3dVar.hint = (String) objArr[5];
                    p3dVar.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    p3dVar.srp_B = bArr;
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
        r6a r6aVar = (r6a) hashMap.get(str);
        if (r6aVar != null) {
            r6aVar.d = (y3c) objArr[1];
            hashMap.remove(str);
            if (hashMap.isEmpty() && (r7Var = this.P) != null) {
                r7Var.setEnabled(true);
                this.P.setAlpha(1.0f);
            }
            HashMap hashMap2 = this.r1;
            if (hashMap2 != null && (s98Var = (s98) hashMap2.get(r6aVar)) != null) {
                s98Var.a(true);
            }
            HashMap hashMap3 = this.C1;
            if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                hashMap3.remove("error_document_all");
                b1(false);
            }
            byte b = r6aVar.i;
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
        v22 v22Var = this.V0;
        if (v22Var == null || this.visibleDialog != v22Var) {
            super.dismissCurrentDialog();
            return;
        }
        v22Var.s1.r0(false);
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
        alertDialog$Builder.j(ki6.M0(2131747396, null), new ln6(this, zArr, (byte) 17));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        String M0 = ki6.M0(R.string.AppName, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        boolean z = this.z0;
        rnc rncVar = rnc.r;
        rnc rncVar2 = rnc.a;
        cnc cncVar = this.I;
        if (z && this.J == null && cncVar.type == rncVar2) {
            zeVar.X = ki6.M0(2131747158, null);
        } else if (z && this.J == null && cncVar.type == rncVar) {
            zeVar.X = ki6.M0(2131747151, null);
        } else {
            zeVar.X = ki6.M0(2131747155, null);
        }
        if (!this.z0 && this.J != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            ni2 ni2Var = new ni2(getParentActivity(), 1);
            wu9 L0 = aje.L0(false);
            yje M = cke.M(aje.c6);
            ni2Var.setBackground(L0);
            cke.j(ni2Var, L0, null, M, null);
            rnc rncVar3 = cncVar.type;
            if (rncVar3 == rncVar2) {
                ni2Var.e(ki6.M0(2131747156, null), "", true, false, false);
            } else if (rncVar3 == rncVar) {
                ni2Var.e(ki6.M0(2131747154, null), "", true, false, false);
            }
            ni2Var.setPadding(ki6.a0 ? nm.M(16.0f) : nm.M(8.0f), 0, ki6.a0 ? nm.M(8.0f) : nm.M(16.0f), 0);
            frameLayout.addView(ni2Var, nqh.e(-1, 48, 51));
            ni2Var.setOnClickListener(new kf(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(zeVar);
    }

    public final void e2(int i) {
        rnc rncVar;
        boolean z = true;
        if (i == 0) {
            if (this.V != null) {
                int size = this.m1.size();
                rhe rheVar = this.V;
                if (size >= 1) {
                    rheVar.b(ki6.M0(2131747018, null), false);
                    return;
                } else {
                    rheVar.b(ki6.M0(2131747017, null), false);
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            ege egeVar = this.a0;
            if (egeVar != null) {
                egeVar.setVisibility(this.n1 != null ? 8 : 0);
                return;
            }
            return;
        }
        if (i == 4) {
            if (this.b0 != null) {
                int size2 = this.o1.size();
                rhe rheVar2 = this.b0;
                if (size2 >= 1) {
                    rheVar2.b(ki6.M0(2131747018, null), false);
                    return;
                } else {
                    rheVar2.b(ki6.M0(2131747017, null), false);
                    return;
                }
            }
            return;
        }
        rnc rncVar2 = rnc.c;
        rnc rncVar3 = rnc.e;
        if (i != 2) {
            if (i != 3 || this.Z == null) {
                return;
            }
            rnc rncVar4 = this.J.type;
            if (rncVar4 == rncVar3 || rncVar4 == rncVar2) {
                this.j0.setVisibility(0);
                this.Z.setVisibility(this.q1 != null ? 8 : 0);
                return;
            } else {
                this.j0.setVisibility(8);
                this.Z.setVisibility(8);
                return;
            }
        }
        ege egeVar2 = this.Y;
        if (egeVar2 != null) {
            cnc cncVar = this.J;
            if (cncVar == null || (!cncVar.selfie_required && (rncVar = cncVar.type) != rncVar3 && rncVar != rncVar2)) {
                z = false;
            }
            rnc rncVar5 = cncVar.type;
            if (rncVar5 == rnc.h || rncVar5 == rnc.f) {
                egeVar2.a(ki6.M0(2131747075, null), ki6.M0(2131747074, null), z);
            } else {
                egeVar2.a(ki6.M0(2131747133, null), ki6.M0(2131747132, null), z);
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
            tg4.g(e, true);
        }
        jge jgeVar = new jge(context);
        this.t0 = jgeVar;
        int i2 = aje.V6;
        cke.Z(jgeVar, context, R.drawable.greydivider_top, i2);
        this.t0.setPadding(0, nm.M(7.0f), 0, 0);
        this.g0.addView(this.t0, nqh.o(-1, -2));
        b1(true);
        cnc cncVar = this.J;
        byte b2 = 4;
        cnc cncVar2 = this.I;
        byte b3 = 3;
        wie wieVar = null;
        if (cncVar != null) {
            zl5 zl5Var = new zl5(context);
            this.n0 = zl5Var;
            if (this.z0) {
                zl5Var.setText(ki6.M0(2131747141, null));
            } else {
                zl5Var.setText(ki6.M0(2131747040, null));
            }
            zl5 zl5Var2 = this.n0;
            i = aje.X5;
            cke.h(i, null, zl5Var2);
            this.g0.addView(this.n0, nqh.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.i0 = linearLayout;
            linearLayout.setOrientation(1);
            this.g0.addView(this.i0, nqh.o(-1, -2));
            ege egeVar = new ege(context);
            this.Y = egeVar;
            wu9 L0 = aje.L0(true);
            yje M = cke.M(i);
            int i3 = aje.c6;
            yje M2 = cke.M(i3);
            egeVar.setBackground(L0);
            cke.j(egeVar, L0, M, M2, null);
            this.g0.addView(this.Y, nqh.o(-1, -2));
            this.Y.setOnClickListener(new l88(this, b));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.j0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.g0.addView(this.j0, nqh.o(-1, -2));
            boolean z = this.J.selfie_required;
            ege egeVar2 = new ege(context);
            this.Z = egeVar2;
            wu9 L02 = aje.L0(true);
            yje M3 = cke.M(i);
            yje M4 = cke.M(i3);
            egeVar2.setBackground(L02);
            cke.j(egeVar2, L02, M3, M4, null);
            this.Z.a(ki6.M0(2131747037, null), ki6.M0(2131747036, null), z);
            this.g0.addView(this.Z, nqh.o(-1, -2));
            this.Z.setOnClickListener(new l88(this, b3));
            if (this.J.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.k0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.g0.addView(this.k0, nqh.o(-1, -2));
                ege egeVar3 = new ege(context);
                this.a0 = egeVar3;
                wu9 L03 = aje.L0(true);
                yje M5 = cke.M(i);
                yje M6 = cke.M(i3);
                egeVar3.setBackground(L03);
                cke.j(egeVar3, L03, M5, M6, null);
                this.a0.a(ki6.M0(2131747028, null), ki6.M0(2131747027, null), cncVar2.translation_required);
                this.g0.addView(this.a0, nqh.o(-1, -2));
                this.a0.setOnClickListener(new l88(this, b2));
            }
            jge jgeVar2 = new jge(context);
            this.r0 = jgeVar2;
            cke.Z(jgeVar2, context, R.drawable.greydivider, i2);
            this.r0.setText(ki6.M0(2131747054, null));
            this.g0.addView(this.r0, nqh.o(-1, -2));
            if (this.J.translation_required) {
                zl5 zl5Var3 = new zl5(context);
                this.n0 = zl5Var3;
                zl5Var3.setText(ki6.M0(2131747020, null));
                cke.h(i, null, this.n0);
                this.g0.addView(this.n0, nqh.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.l0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.g0.addView(this.l0, nqh.o(-1, -2));
                rhe rheVar = new rhe(context);
                this.b0 = rheVar;
                wu9 L04 = aje.L0(true);
                yje M7 = cke.M(i);
                yje M8 = cke.M(i3);
                rheVar.setBackground(L04);
                cke.j(rheVar, L04, M7, M8, null);
                this.g0.addView(this.b0, nqh.o(-1, -2));
                this.b0.setOnClickListener(new l88(this, (byte) 5));
                jge jgeVar3 = new jge(context);
                this.s0 = jgeVar3;
                cke.Z(jgeVar3, context, R.drawable.greydivider, i2);
                if (this.c != 0) {
                    String M0 = ki6.M0(2131747168, null);
                    this.E1 = M0;
                    str4 = M0;
                } else {
                    rnc rncVar = this.J.type;
                    if (rncVar == rnc.h) {
                        String M02 = ki6.M0(2131747178, null);
                        this.E1 = M02;
                        str4 = M02;
                    } else if (rncVar == rnc.f) {
                        String M03 = ki6.M0(2131747181, null);
                        this.E1 = M03;
                        str4 = M03;
                    } else if (rncVar == rnc.e) {
                        String M04 = ki6.M0(2131747183, null);
                        this.E1 = M04;
                        str4 = M04;
                    } else if (rncVar == rnc.c) {
                        String M05 = ki6.M0(2131747184, null);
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
                        spannableStringBuilder.setSpan(new at4(aje.j7, null), 0, str6.length(), 33);
                        this.C1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.s0.setText(str5);
                this.g0.addView(this.s0, nqh.o(-1, -2));
            }
        } else {
            rhe rheVar2 = new rhe(context);
            this.v0 = rheVar2;
            wu9 L05 = aje.L0(true);
            int i4 = aje.X5;
            yje M9 = cke.M(i4);
            yje M10 = cke.M(aje.c6);
            rheVar2.setBackground(L05);
            cke.j(rheVar2, L05, M9, M10, null);
            this.v0.b(ki6.M0(2131747035, null), false);
            this.g0.addView(this.v0, nqh.o(-1, -2));
            this.v0.setOnClickListener(new l88(this, (byte) 6));
            jge jgeVar4 = new jge(context);
            this.r0 = jgeVar4;
            cke.Z(jgeVar4, context, R.drawable.greydivider, i2);
            this.r0.setText(ki6.M0(2131747034, null));
            this.g0.addView(this.r0, nqh.o(-1, -2));
            i = i4;
        }
        zl5 zl5Var4 = new zl5(context);
        this.n0 = zl5Var4;
        if (this.z0) {
            zl5Var4.setText(ki6.M0(2131747143, null));
        } else {
            zl5Var4.setText(ki6.M0(2131747057, null));
        }
        cke.h(i, null, this.n0);
        this.g0.addView(this.n0, nqh.o(-1, -2));
        int i5 = 7;
        int i6 = this.J != null ? 9 : 7;
        this.c0 = new EditTextBoldCursor[i6];
        int i7 = 0;
        while (true) {
            HashMap hashMap2 = this.w1;
            if (i7 >= i6) {
                yka ykaVar = new yka(context, (g59) null);
                this.q0 = ykaVar;
                this.g0.addView(ykaVar, nqh.o(-1, -2));
                zl5 zl5Var5 = new zl5(context);
                this.n0 = zl5Var5;
                cke.h(aje.X5, null, zl5Var5);
                this.g0.addView(this.n0, nqh.o(-1, -2));
                this.e0 = new EditTextBoldCursor[3];
                int i8 = 0;
                for (int i9 = 3; i8 < i9; i9 = 3) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.e0[i8] = editTextBoldCursor;
                    v88 v88Var = new v88(context, editTextBoldCursor, (byte) 2);
                    v88Var.setWillNotDraw(false);
                    this.g0.addView(v88Var, nqh.o(-1, 64));
                    int i10 = aje.X5;
                    cke.h(i10, null, v88Var);
                    if (i8 == 2) {
                        View view = new View(context);
                        this.X = view;
                        cke.h(i10, null, view);
                        this.g0.addView(this.X, nqh.o(-1, 6));
                    }
                    this.e0[i8].setTag(Integer.valueOf(i8));
                    this.e0[i8].setSupportRtlHint(true);
                    this.e0[i8].setTextSize(1, 16.0f);
                    cke.A(this.e0[i8], aje.B6, null);
                    EditTextBoldCursor editTextBoldCursor2 = this.e0[i8];
                    int i11 = aje.A6;
                    cke.X(editTextBoldCursor2, i11, null);
                    cke.z(this.e0[i8], aje.F6, null);
                    this.e0[i8].setTransformHintToHeader(true);
                    this.e0[i8].setBackgroundDrawable(null);
                    cke.v(this.e0[i8], i11, null);
                    this.e0[i8].setCursorSize(nm.M(20.0f));
                    this.e0[i8].setCursorWidth(1.5f);
                    cke.F(this.e0[i8], aje.e6, aje.f6, aje.j7, null);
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
                        this.e0[i8].addTextChangedListener(new x88(this, editTextBoldCursor, str, b4));
                    }
                    this.e0[i8].setPadding(0, 0, 0, 0);
                    this.e0[i8].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var.addView(this.e0[i8], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.e0[i8].setOnEditorActionListener(new o88(this, (byte) 2));
                    i8++;
                }
                jge jgeVar5 = new jge(context);
                this.u0 = jgeVar5;
                this.g0.addView(jgeVar5, nqh.o(-1, -2));
                long j = this.c;
                fnc fncVar = this.M;
                if (((j == 0 && this.J != null) || this.L == null || this.z0) && fncVar == null) {
                    cke.Z(this.u0, context, R.drawable.greydivider_bottom, aje.V6);
                } else {
                    if (fncVar != null) {
                        S0(fncVar.files);
                        qmc qmcVar = fncVar.front_side;
                        if (qmcVar instanceof rmc) {
                            R0((rmc) qmcVar, 2);
                        }
                        qmc qmcVar2 = fncVar.reverse_side;
                        if (qmcVar2 instanceof rmc) {
                            R0((rmc) qmcVar2, 3);
                        }
                        qmc qmcVar3 = fncVar.selfie;
                        if (qmcVar3 instanceof rmc) {
                            R0((rmc) qmcVar3, 1);
                        }
                        U0(fncVar.translation);
                    }
                    rhe rheVar3 = new rhe(context);
                    cke.X(rheVar3.getTextView(), aje.j7, null);
                    wu9 L06 = aje.L0(true);
                    yje M11 = cke.M(aje.X5);
                    yje M12 = cke.M(aje.c6);
                    rheVar3.setBackground(L06);
                    cke.j(rheVar3, L06, M11, M12, null);
                    if (this.J == null) {
                        rheVar3.b(ki6.M0(2131747152, null), false);
                    } else {
                        rheVar3.b(ki6.M0(2131747157, null), false);
                    }
                    this.g0.addView(rheVar3, nqh.o(-1, -2));
                    rheVar3.setOnClickListener(new l88(this, (byte) 2));
                    jge jgeVar6 = this.u0;
                    int i12 = aje.V6;
                    cke.Z(jgeVar6, context, R.drawable.greydivider, i12);
                    yka ykaVar2 = new yka(context, (g59) null);
                    this.p0 = ykaVar2;
                    cke.Z(ykaVar2, context, R.drawable.greydivider_bottom, i12);
                    this.g0.addView(this.p0, nqh.o(-1, -2));
                }
                b2();
                Z0(false);
                return;
            }
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            this.c0[i7] = editTextBoldCursor4;
            v88 v88Var2 = new v88(context, editTextBoldCursor4, b);
            v88Var2.setWillNotDraw(false);
            this.g0.addView(v88Var2, nqh.o(-1, 64));
            int i13 = aje.X5;
            cke.h(i13, wieVar, v88Var2);
            if (i7 == i6 - 1) {
                View view2 = new View(context);
                this.W = view2;
                cke.h(i13, wieVar, view2);
                this.g0.addView(this.W, nqh.o(-1, 6));
            }
            if (this.z0 && this.J != null && i7 < i5) {
                v88Var2.setVisibility(8);
                View view3 = this.W;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            this.c0[i7].setTag(Integer.valueOf(i7));
            this.c0[i7].setSupportRtlHint(true);
            this.c0[i7].setTextSize(1, 16.0f);
            cke.A(this.c0[i7], aje.B6, null);
            EditTextBoldCursor editTextBoldCursor5 = this.c0[i7];
            int i14 = aje.A6;
            cke.X(editTextBoldCursor5, i14, null);
            cke.z(this.c0[i7], aje.F6, null);
            this.c0[i7].setTransformHintToHeader(true);
            this.c0[i7].setBackgroundDrawable(null);
            cke.v(this.c0[i7], i14, null);
            this.c0[i7].setCursorSize(nm.M(20.0f));
            this.c0[i7].setCursorWidth(1.5f);
            cke.F(this.c0[i7], aje.e6, aje.f6, aje.j7, null);
            if (i7 == 5 || i7 == 6) {
                this.c0[i7].setOnTouchListener(new n88(this, (byte) 0));
                this.c0[i7].setInputType(0);
            } else if (i7 == 3 || i7 == 8) {
                this.c0[i7].setOnTouchListener(new f8(this, context, (byte) 6));
                this.c0[i7].setInputType(0);
                this.c0[i7].setFocusable(false);
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i7 == 4) {
                    editTextBoldCursorArr[i7].setOnTouchListener(new n88(this, b));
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
                    boolean z2 = cncVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
                    if (z2) {
                        editTextBoldCursorArr2[i7].setHintText(ki6.M0(2131747066, null));
                    } else {
                        editTextBoldCursorArr2[i7].setHintText(ki6.M0(2131747069, null));
                    }
                    str2 = "first_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6 = this.c0[i7];
                    editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
                    if (i7 != 0 || i7 == 2 || i7 == 1) {
                        this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    } else {
                        this.c0[i7].addTextChangedListener(new y88(this, editTextBoldCursor4, str2, hashMap2));
                    }
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
                case 1:
                    boolean z3 = cncVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.c0;
                    if (z3) {
                        editTextBoldCursorArr3[i7].setHintText(ki6.M0(2131747070, null));
                    } else {
                        editTextBoldCursorArr3[i7].setHintText(ki6.M0(2131747072, null));
                    }
                    str2 = "middle_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62 = this.c0[i7];
                    editTextBoldCursor62.setSelection(editTextBoldCursor62.length());
                    if (i7 != 0) {
                        break;
                    }
                    this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
                case 2:
                    boolean z4 = cncVar2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                    if (z4) {
                        editTextBoldCursorArr4[i7].setHintText(ki6.M0(2131747021, null));
                    } else {
                        editTextBoldCursorArr4[i7].setHintText(ki6.M0(2131747023, null));
                    }
                    str2 = "last_name";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622 = this.c0[i7];
                    editTextBoldCursor622.setSelection(editTextBoldCursor622.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
                case 3:
                    this.c0[i7].setHintText(ki6.M0(2131747162, null));
                    str2 = "birth_date";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222 = this.c0[i7];
                    editTextBoldCursor6222.setSelection(editTextBoldCursor6222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
                case 4:
                    this.c0[i7].setHintText(ki6.M0(2131747131, null));
                    str2 = "gender";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222 = this.c0[i7];
                    editTextBoldCursor62222.setSelection(editTextBoldCursor62222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
                case 5:
                    this.c0[i7].setHintText(ki6.M0(2131747161, null));
                    str2 = "country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222 = this.c0[i7];
                    editTextBoldCursor622222.setSelection(editTextBoldCursor622222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
                case 6:
                    this.c0[i7].setHintText(ki6.M0(2131747039, null));
                    str2 = "residence_country_code";
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222222 = this.c0[i7];
                    editTextBoldCursor6222222.setSelection(editTextBoldCursor6222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
                case 7:
                    this.c0[i7].setHintText(ki6.M0(2131747142, null));
                    str3 = "document_no";
                    String str7 = str3;
                    hashMap2 = hashMap3;
                    str2 = str7;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222222 = this.c0[i7];
                    editTextBoldCursor62222222.setSelection(editTextBoldCursor62222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
                case 8:
                    this.c0[i7].setHintText(ki6.M0(2131747135, null));
                    str3 = "expiry_date";
                    String str72 = str3;
                    hashMap2 = hashMap3;
                    str2 = str72;
                    U1(hashMap2, this.c0[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222222 = this.c0[i7];
                    editTextBoldCursor622222222.setSelection(editTextBoldCursor622222222.length());
                    if (i7 != 0) {
                    }
                    this.c0[i7].addTextChangedListener(new x88(this, editTextBoldCursor4, str2, b));
                    this.c0[i7].setPadding(0, 0, 0, 0);
                    this.c0[i7].setGravity((ki6.a0 ? 5 : 3) | 16);
                    v88Var2.addView(this.c0[i7], nqh.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.c0[i7].setOnEditorActionListener(new o88(this, b));
                    break;
            }
            i7++;
            i5 = 7;
            wieVar = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(Context context) {
        cnc cncVar;
        ArrayList arrayList;
        boolean z;
        u98 u98Var = this;
        Context context2 = context;
        u98Var.actionBar.setTitle(ki6.M0(2131743686, null));
        u98Var.actionBar.y().a(1, R.drawable.msg_info);
        zl5 zl5Var = new zl5(context2);
        u98Var.n0 = zl5Var;
        zl5Var.setText(ki6.M0(2131747044, null));
        zl5 zl5Var2 = u98Var.n0;
        int i = aje.X5;
        cke.h(i, null, zl5Var2);
        u98Var.g0.addView(u98Var.n0, nqh.o(-1, -2));
        yka ykaVar = new yka(context2, (g59) null);
        u98Var.p0 = ykaVar;
        int i2 = aje.V6;
        cke.Z(ykaVar, context2, R.drawable.greydivider, i2);
        u98Var.g0.addView(u98Var.p0, nqh.o(-1, -2));
        rhe rheVar = new rhe(context2);
        u98Var.B0 = rheVar;
        wu9 L0 = aje.L0(true);
        yje M = cke.M(i);
        int i3 = aje.c6;
        yje M2 = cke.M(i3);
        rheVar.setBackground(L0);
        cke.j(rheVar, L0, M, M2, null);
        u98Var.B0.b(ki6.M0(2131747061, null), true);
        u98Var.g0.addView(u98Var.B0, nqh.o(-1, -2));
        u98Var.B0.setOnClickListener(new l88(u98Var, (byte) 9));
        rhe rheVar2 = new rhe(context2);
        u98Var.C0 = rheVar2;
        cke.X(rheVar2.getTextView(), aje.j7, null);
        cke.R(u98Var.C0, aje.L0(true), cke.M(i), cke.M(i3), null);
        u98Var.C0.b(ki6.M0(2131743683, null), false);
        u98Var.g0.addView(u98Var.C0, nqh.o(-1, -2));
        u98Var.C0.setOnClickListener(new l88(u98Var, (byte) 13));
        yka ykaVar2 = new yka(context2, (g59) null);
        u98Var.D0 = ykaVar2;
        cke.Z(ykaVar2, context2, R.drawable.greydivider_bottom, i2);
        u98Var.g0.addView(u98Var.D0, nqh.o(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context2);
        u98Var.E0 = linearLayout;
        linearLayout.setOrientation(1);
        u98Var.E0.setGravity(17);
        cke.Z(u98Var.E0, context2, R.drawable.greydivider_bottom, i2);
        boolean S1 = nm.S1();
        LinearLayout linearLayout2 = u98Var.g0;
        LinearLayout linearLayout3 = u98Var.E0;
        if (S1) {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, nm.M(528.0f) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        } else {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, nm.q.y - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        }
        ImageView imageView = new ImageView(context2);
        u98Var.F0 = imageView;
        imageView.setImageResource(R.drawable.no_passport);
        cke.s(u98Var.F0, aje.lj, null, PorterDuff.Mode.MULTIPLY);
        u98Var.E0.addView(u98Var.F0, nqh.o(-2, -2));
        TextView textView = new TextView(context2);
        u98Var.G0 = textView;
        int i4 = aje.t6;
        cke.X(textView, i4, null);
        u98Var.G0.setGravity(17);
        u98Var.G0.setTextSize(1, 15.0f);
        u98Var.G0.setTypeface(nm.o());
        u98Var.G0.setText(ki6.M0(2131747062, null));
        TextView l = g59.l(u98Var.E0, u98Var.G0, nqh.t(-2, -2, 17, 0, 16, 0, 0), context2);
        u98Var.H0 = l;
        cke.X(l, i4, null);
        u98Var.H0.setGravity(17);
        u98Var.H0.setTextSize(1, 14.0f);
        u98Var.H0.setPadding(nm.M(20.0f), 0, nm.M(20.0f), 0);
        u98Var.H0.setText(ki6.M0(2131747060, null));
        TextView l2 = g59.l(u98Var.E0, u98Var.H0, nqh.t(-2, -2, 17, 0, 14, 0, 0), context2);
        u98Var.I0 = l2;
        int i5 = aje.k6;
        cke.X(l2, i5, null);
        u98Var.I0.setPadding(nm.M(12.0f), nm.M(4.0f), nm.M(12.0f), nm.M(4.0f));
        cke.R(u98Var.I0, aje.d0(ro2.p(aje.v0(null, i5, false), 32), 7, -1), null, cke.g(i5, 32), null);
        u98Var.I0.setGravity(17);
        u98Var.I0.setTextSize(1, 15.0f);
        u98Var.I0.setTypeface(nm.o());
        u98Var.I0.setGravity(17);
        u98Var.I0.setText(ki6.M0(2131747061, null).toUpperCase());
        u98Var.E0.addView(u98Var.I0, nqh.t(-2, 30, 17, 0, 12, 0, 0));
        u98Var.I0.setOnClickListener(new l88(u98Var, (byte) 14));
        int size = u98Var.H.values.size();
        int i6 = 0;
        while (i6 < size) {
            fnc fncVar = u98Var.H.values.get(i6);
            if (w1(fncVar.type)) {
                arrayList = new ArrayList();
                cnc cncVar2 = new cnc();
                cncVar2.type = fncVar.type;
                cncVar2.selfie_required = true;
                cncVar2.translation_required = true;
                arrayList.add(cncVar2);
                cncVar = new cnc();
                cncVar.type = rnc.r;
            } else if (v1(fncVar.type)) {
                arrayList = new ArrayList();
                cnc cncVar3 = new cnc();
                cncVar3.type = fncVar.type;
                cncVar3.translation_required = true;
                arrayList.add(cncVar3);
                cncVar = new cnc();
                cncVar.type = rnc.a;
            } else {
                cnc cncVar4 = new cnc();
                cncVar4.type = fncVar.type;
                cncVar = cncVar4;
                arrayList = null;
                z = false;
                u98Var.T0(context2, cncVar, arrayList, z, i6 != size + (-1));
                i6++;
                u98Var = this;
                context2 = context;
            }
            z = true;
            u98Var.T0(context2, cncVar, arrayList, z, i6 != size + (-1));
            i6++;
            u98Var = this;
            context2 = context;
        }
        c2();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.f0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.o0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new eke((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X6));
            i2++;
        }
        Iterator it = this.r1.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new eke((s98) ((Map.Entry) it.next()).getValue(), TLObject.FLAG_28, new Class[]{s98.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
        }
        int i3 = aje.X5;
        arrayList.add(new eke(this.g0, TLObject.FLAG_28, new Class[]{ege.class}, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.g0, TLObject.FLAG_28, new Class[]{rhe.class}, (Paint) null, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.g0, TLObject.FLAG_28, new Class[]{t98.class}, (Paint) null, (Drawable[]) null, (dke) null, i3));
        if (this.c0 != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new eke((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                arrayList.add(new eke(this.c0[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
                arrayList.add(new eke(this.c0[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
                arrayList.add(new eke(this.c0[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
                arrayList.add(new eke(this.c0[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.j7));
                i4++;
            }
        } else {
            arrayList.add(new eke((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
            arrayList.add(new eke((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
            arrayList.add(new eke((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
            arrayList.add(new eke((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
            arrayList.add(new eke((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
            arrayList.add(new eke((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.j7));
        }
        if (this.e0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.e0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new eke((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                arrayList.add(new eke(this.e0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
                arrayList.add(new eke(this.e0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
                arrayList.add(new eke(this.e0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
                arrayList.add(new eke(this.e0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.j7));
                i++;
            }
        }
        arrayList.add(new eke(this.J0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.b6));
        arrayList.add(new eke(this.U, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.ai));
        arrayList.add(new eke(this.U, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.bi));
        return arrayList;
    }

    public final void h1(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(ki6.M0(2131747053, null));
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
            tg4.g(e, true);
        }
        Collections.sort(this.Y0, new ua((byte) 9));
        String str3 = b6f.h(this.currentAccount).f().phone;
        rhe rheVar = new rhe(context);
        cke.X(rheVar.getTextView(), aje.k6, null);
        wu9 L0 = aje.L0(true);
        int i = aje.X5;
        yje M = cke.M(i);
        yje M2 = cke.M(aje.c6);
        rheVar.setBackground(L0);
        cke.j(rheVar, L0, M, M2, null);
        rheVar.b(ki6.a0("PassportPhoneUseSame", null, 2131747049, sf8.g().f("+" + str3)), false);
        this.g0.addView(rheVar, nqh.o(-1, -2));
        rheVar.setOnClickListener(new l88(this, (byte) 16));
        jge jgeVar = new jge(context);
        this.r0 = jgeVar;
        cke.Z(jgeVar, context, R.drawable.greydivider_bottom, aje.V6);
        this.r0.setText(ki6.M0(2131747047, null));
        this.g0.addView(this.r0, nqh.o(-1, -2));
        zl5 zl5Var = new zl5(context);
        this.n0 = zl5Var;
        zl5Var.setText(ki6.M0(2131747050, null));
        cke.h(i, null, this.n0);
        this.g0.addView(this.n0, nqh.o(-1, -2));
        this.c0 = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.c0;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new tm5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = g59.j(context, 0);
                this.g0.addView(frameLayout, nqh.o(-1, 50));
                cke.h(aje.X5, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.c0[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.g0.addView(frameLayout, nqh.o(-1, 50));
                cke.h(aje.X5, null, frameLayout);
            }
            this.c0[i2].setTag(Integer.valueOf(i2));
            this.c0[i2].setTextSize(1, 16.0f);
            cke.D(this.c0[i2], aje.B6, null);
            EditTextBoldCursor editTextBoldCursor = this.c0[i2];
            int i3 = aje.A6;
            cke.X(editTextBoldCursor, i3, null);
            this.c0[i2].setBackgroundDrawable(null);
            cke.v(this.c0[i2], i3, null);
            this.c0[i2].setCursorSize(nm.M(20.0f));
            this.c0[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.c0;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new n88(this, b));
                this.c0[i2].setText(ki6.M0(2131752057, null));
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
                cke.X(this.A0, i3, null);
                this.A0.setTextSize(1, 16.0f);
                frameLayout.addView(this.A0, nqh.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.c0[i2].setPadding(nm.M(10.0f), 0, 0, 0);
                this.c0[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.c0[i2].setGravity(19);
                frameLayout.addView(this.c0[i2], nqh.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.c0[i2].addTextChangedListener(new h98(this, b2));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.c0;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.c0[i2].setGravity(19);
                    this.c0[i2].setHintText(null);
                    this.c0[i2].setHint(ki6.M0(2131746937, null));
                    frameLayout.addView(this.c0[i2], nqh.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.c0[i2].addTextChangedListener(new tl2(this, b));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, nm.M(6.0f));
                    this.c0[i2].setGravity(ki6.a0 ? 5 : 3);
                    frameLayout.addView(this.c0[i2], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.c0[i2].setOnEditorActionListener(new o88(this, (byte) 6));
            if (i2 == 2) {
                this.c0[i2].setOnKeyListener(new x6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.o0.add(view);
                cke.h(aje.X6, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.c1.get(str)) != null && this.Y0.indexOf(str2) != -1) {
                this.c0[1].setText((CharSequence) this.Z0.get(str2));
            }
            jge jgeVar2 = new jge(context);
            this.r0 = jgeVar2;
            cke.Z(jgeVar2, context, R.drawable.greydivider_bottom, aje.V6);
            this.r0.setText(ki6.M0(2131747051, null));
            this.g0.addView(this.r0, nqh.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.c0[1].setText((CharSequence) this.Z0.get(str2));
        }
        jge jgeVar22 = new jge(context);
        this.r0 = jgeVar22;
        cke.Z(jgeVar22, context, R.drawable.greydivider_bottom, aje.V6);
        this.r0.setText(ki6.M0(2131747051, null));
        this.g0.addView(this.r0, nqh.o(-1, -2));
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

    public final void k1(final cnc cncVar, final cnc cncVar2, final ArrayList arrayList, final boolean z, final m88 m88Var, final p88 p88Var, final boolean z2) {
        if (cncVar == null) {
            return;
        }
        gkd gkdVar = new gkd();
        if (!z2 || cncVar2 == null) {
            if (z) {
                gkdVar.types.add(cncVar.type);
            }
            if (cncVar2 != null) {
                gkdVar.types.add(cncVar2.type);
            }
        } else {
            gkdVar.types.add(cncVar2.type);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(gkdVar, new RequestDelegate() { // from class: u88
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                nm.h3(new ve7(u98.this, tL_error, p88Var, z2, cncVar2, cncVar, z, arrayList, m88Var));
            }
        });
    }

    public final un2 l1(byte[] bArr) {
        byte[] r1 = r1();
        int nextInt = Utilities.b.nextInt(yv7.l3) + 32;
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
        un2 un2Var = new un2((byte) 11, false);
        un2Var.d = bArr3;
        un2Var.b = bArr11;
        un2Var.e = o;
        un2Var.c = r1;
        un2Var.f = new s6a(bArr4, bArr5);
        return un2Var;
    }

    public final void m1(Bundle bundle, e6d e6dVar, boolean z) {
        bundle.putString("phoneHash", e6dVar.phone_code_hash);
        m5d m5dVar = e6dVar.next_type;
        if (m5dVar == m5d.a) {
            bundle.putInt("nextType", 4);
        } else if (m5dVar == m5d.b) {
            bundle.putInt("nextType", 3);
        } else if (m5dVar == m5d.e) {
            bundle.putInt("nextType", 2);
        }
        int i = e6dVar.timeout;
        if (i == 0) {
            i = 60;
            e6dVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        s5d s5dVar = e6dVar.type;
        if (s5dVar instanceof u5d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", e6dVar.type.length);
            V1(bundle, 2, z);
        } else if (s5dVar instanceof x5d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", e6dVar.type.pattern);
            V1(bundle, 1, z);
        } else if (s5dVar instanceof b6d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", e6dVar.type.length);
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
            sb.append(((r6a) arrayList.get(i3)).b.id);
        }
        r6a r6aVar = this.p1;
        if (r6aVar != null) {
            sb.append(r6aVar.b.id);
        }
        r6a r6aVar2 = this.q1;
        if (r6aVar2 != null) {
            sb.append(r6aVar2.b.id);
        }
        r6a r6aVar3 = this.n1;
        if (r6aVar3 != null) {
            sb.append(r6aVar3.b.id);
        }
        ArrayList arrayList2 = this.o1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((r6a) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                d1();
                v22 v22Var = this.V0;
                if (v22Var != null) {
                    v22Var.s1.F0(i, intent, this.U0);
                }
                this.U0 = null;
                return;
            }
            if (i == 1) {
                if (intent == null || intent.getData() == null) {
                    if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), ki6.M0(2131743282, null), 0).show();
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    ufa ufaVar = new ufa();
                    ufaVar.a = intent.getData();
                    arrayList.add(ufaVar);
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
                fva[] fvaVarArr = this.N1;
                fvaVarArr[b].c(true);
                for (fva fvaVar : fvaVarArr) {
                    if (fvaVar != null) {
                        fvaVar.f();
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
        yv7.f(this.currentAccount).b(this, yv7.W1);
        yv7.f(this.currentAccount).b(this, yv7.X1);
        yv7.f(this.currentAccount).b(this, yv7.r0);
        yv7.f(this.currentAccount).b(this, yv7.t0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        yv7.f(this.currentAccount).n(this, yv7.W1);
        yv7.f(this.currentAccount).n(this, yv7.X1);
        yv7.f(this.currentAccount).n(this, yv7.r0);
        yv7.f(this.currentAccount).n(this, yv7.t0);
        int i = 0;
        V0(false);
        v22 v22Var = this.V0;
        if (v22Var != null) {
            v22Var.d();
            this.V0.C0();
        }
        if (this.b == 7) {
            while (true) {
                fva[] fvaVarArr = this.N1;
                if (i >= fvaVarArr.length) {
                    break;
                }
                fva fvaVar = fvaVarArr[i];
                if (fvaVar != null) {
                    fvaVar.f();
                }
                i++;
            }
            ze zeVar = this.O1;
            if (zeVar != null) {
                try {
                    zeVar.dismiss();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                this.O1 = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        v22 v22Var = this.V0;
        if (v22Var != null) {
            v22Var.F0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        v22 v22Var;
        rhe rheVar;
        int i2 = this.b;
        if ((i2 != 1 && i2 != 2) || (v22Var = this.V0) == null) {
            if (i2 == 3 && i == 6) {
                Z1(false, this.I1, this.J1, this.K1, this.L1);
                return;
            }
            return;
        }
        byte b = 0;
        if (i == 17) {
            v22Var.s1.l0(false);
            return;
        }
        if (i == 21) {
            if (getParentActivity() == null || iArr == null || iArr.length == 0 || iArr[0] == 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ki6.M0(R.string.AppName, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131746877, null);
            alertDialog$Builder.g(ki6.M0(2131746865, null), new p88(this, b));
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            Q1(0);
            return;
        }
        if (i != 22 || iArr == null || iArr.length <= 0 || iArr[0] != 0 || (rheVar = this.v0) == null) {
            return;
        }
        rheVar.callOnClick();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        super.onResume();
        v22 v22Var = this.V0;
        if (v22Var != null) {
            v22Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.d0) != null) {
            byte b = 0;
            ViewGroup viewGroup = viewGroupArr[0];
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                this.c0[0].requestFocus();
                nm.J3(this.c0[0]);
                nm.i3(new m88(this, b), 200L);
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
                nm.z3(scrollView, aje.v0(null, aje.m8, false));
            }
            int i = this.b;
            boolean z2 = i == 2 || i == 1;
            int v0 = aje.v0(null, aje.e6, false);
            int v02 = aje.v0(null, aje.f6, false);
            int v03 = aje.v0(null, aje.j7, false);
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
            tg4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.l1 != null) {
            nm.h3(new m88(this, (byte) 1));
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

    public final fnc t1(cnc cncVar, boolean z) {
        String[] strArr;
        if (cncVar == null) {
            return null;
        }
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            fnc fncVar = this.H.values.get(i);
            if (cncVar.type == fncVar.type) {
                if (z) {
                    if (cncVar.selfie_required && !(fncVar.selfie instanceof rmc)) {
                        return null;
                    }
                    if (cncVar.translation_required && fncVar.translation.isEmpty()) {
                        return null;
                    }
                    if (v1(cncVar.type) && fncVar.files.isEmpty()) {
                        return null;
                    }
                    if (w1(cncVar.type) && !(fncVar.front_side instanceof rmc)) {
                        return null;
                    }
                    rnc rncVar = cncVar.type;
                    if ((rncVar == rnc.c || rncVar == rnc.e) && !(fncVar.reverse_side instanceof rmc)) {
                        return null;
                    }
                    if (rncVar == rnc.r) {
                        strArr = cncVar.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                    } else if (rncVar == rnc.a) {
                        strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                    }
                    try {
                        pmc pmcVar = fncVar.data;
                        JSONObject jSONObject = new JSONObject(i1(pmcVar.data, j1(pmcVar.secret, pmcVar.data_hash), fncVar.data.data_hash));
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            if (!jSONObject.has(strArr[i2]) || TextUtils.isEmpty(jSONObject.getString(strArr[i2]))) {
                                return null;
                            }
                        }
                    } catch (Throwable unused) {
                        return null;
                    }
                }
                return fncVar;
            }
        }
        return null;
    }

    public final boolean u1(rnc rncVar) {
        int size = this.H.values.size();
        for (int i = 0; i < size; i++) {
            if (this.H.values.get(i).type == rncVar) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ void x1(r6a r6aVar, int i, s98 s98Var, String str) {
        String str2 = r6aVar.c;
        this.r1.remove(r6aVar);
        if (i == 1) {
            this.n1 = null;
            this.k0.removeView(s98Var);
        } else if (i == 4) {
            this.o1.remove(r6aVar);
            this.l0.removeView(s98Var);
        } else if (i == 2) {
            this.p1 = null;
            this.i0.removeView(s98Var);
        } else if (i == 3) {
            this.q1 = null;
            this.j0.removeView(s98Var);
        } else {
            this.m1.remove(r6aVar);
            this.h0.removeView(s98Var);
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
                og4.I(this.currentAccount).b(str2, false);
            }
        }
    }

    public final /* synthetic */ void y1() {
        gkd gkdVar = new gkd();
        for (int i = 0; i < this.H.values.size(); i++) {
            gkdVar.types.add(this.H.values.get(i).type);
        }
        J1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(gkdVar, new q88(this, (byte) 2));
    }

    public final /* synthetic */ void z1() {
        e21.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(b6f.h(this.currentAccount).d()));
    }

    public u98(int i, x2d x2dVar, p3d p3dVar, cnc cncVar, fnc fncVar, cnc cncVar2, fnc fncVar2, HashMap hashMap, HashMap hashMap2) {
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
        this.H1 = new z88(this);
        this.b = i;
        this.H = x2dVar;
        this.I = cncVar;
        if (cncVar != null) {
            this.y0 = cncVar.native_names;
        }
        this.L = fncVar;
        this.J = cncVar2;
        this.M = fncVar2;
        this.N = p3dVar;
        this.w1 = hashMap;
        this.x1 = hashMap2;
        if (i == 3) {
            this.Q1 = new ArrayList();
        } else if (i == 7) {
            this.N1 = new fva[3];
        }
        if (hashMap == null) {
            this.w1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.x1 = new HashMap();
        }
        byte b = 5;
        if (i == 5) {
            if (b6f.h(this.currentAccount).n0 != null && b6f.h(this.currentAccount).o0 != null) {
                this.R0 = (byte) 1;
                this.S0 = b6f.h(this.currentAccount).n0;
                this.T0 = b6f.h(this.currentAccount).o0;
            }
            p3d p3dVar2 = this.N;
            if (p3dVar2 == null) {
                H1();
            } else {
                TwoStepVerificationActivity.n0(p3dVar2);
                if (this.R0 == 1) {
                    M1(true);
                }
            }
            if (fna.e0 == null) {
                yud yudVar = new yud();
                yudVar.hash = fna.f0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(yudVar, new ag1(b));
            }
        }
    }
}
