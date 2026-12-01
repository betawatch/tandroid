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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class j58 extends e implements jr7 {
    public oha A0;
    public String A1;
    public LinearLayout B0;
    public String B1;
    public ImageView C0;
    public r48 C1;
    public TextView D0;
    public boolean D1;
    public TL_account.authorizationForm E;
    public TextView E0;
    public final n48 E1;
    public final TLRPC.TL_secureRequiredType F;
    public TextView F0;
    public String F1;
    public TLRPC.TL_secureRequiredType G;
    public k44 G0;
    public gg7 G1;
    public ArrayList H;
    public lqb H0;
    public ap4 H1;
    public final TLRPC.TL_secureValue I;
    public lqb I0;
    public r48 I1;
    public final TLRPC.TL_secureValue J;
    public ImageView J0;
    public byte J1;
    public TL_account.Password K;
    public TextView K0;
    public final bsa[] K1;
    public TLRPC.TL_auth_sentCode L;
    public TextView L0;
    public hd L1;
    public r7 M;
    public FrameLayout M0;
    public Dialog M1;
    public AnimatorSet N;
    public TextView N0;
    public final ArrayList N1;
    public ay2 O;
    public byte O0;
    public int O1;
    public TextView P;
    public final byte[] P0;
    public int P1;
    public ay2 Q;
    public final byte[] Q0;
    public int Q1;
    public FrameLayout R;
    public String R0;
    public trb S;
    public j22 S0;
    public View T;
    public byte T0;
    public View U;
    public int U0;
    public gqb V;
    public final ArrayList V0;
    public gqb W;
    public final HashMap W0;
    public gqb X;
    public final HashMap X0;
    public trb Y;
    public final HashMap Y0;
    public EditTextBoldCursor[] Z;
    public HashMap Z0;
    public String a;
    public ViewGroup[] a0;
    public boolean a1;
    public final int b;
    public EditTextBoldCursor[] b0;
    public boolean b1;
    public long c;
    public ScrollView c0;
    public long c1;
    public final String d;
    public LinearLayout d0;
    public byte[] d1;
    public final String e;
    public LinearLayout e0;
    public String e1;
    public boolean f;
    public LinearLayout f0;
    public byte[] f1;
    public LinearLayout g0;
    public boolean g1;
    public final String h;
    public LinearLayout h0;
    public boolean h1;
    public LinearLayout i0;
    public j58 i1;
    public LinearLayout j0;
    public final ArrayList j1;
    public mi5 k0;
    public i3a k1;
    public final ArrayList l0;
    public final ArrayList l1;
    public oha m0;
    public i3a m1;
    public final String n;
    public oha n0;
    public i3a n1;
    public lqb o0;
    public final HashMap o1;
    public lqb p0;
    public final HashMap p1;
    public lqb q0;
    public final HashMap q1;
    public final String r;
    public lqb r0;
    public final HashMap r1;
    public String s;
    public trb s0;
    public final HashMap s1;
    public int t0;
    public final HashMap t1;
    public final boolean[] u0;
    public final HashMap u1;
    public boolean v0;
    public final HashMap v1;
    public String w;
    public boolean w0;
    public final HashMap w1;
    public String x;
    public TextView x0;
    public HashMap x1;
    public final int[] y;
    public trb y0;
    public HashMap y1;
    public trb z0;
    public final HashMap z1;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public j58(int i, long j, String str, String str2, String str3, String str4, String str5, TL_account.authorizationForm authorizationform, TL_account.Password password) {
        this(i, authorizationform, password, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, (HashMap) null, (HashMap) null);
        int i2;
        String h1;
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
            Collections.sort(authorizationform.errors, new t48());
            int size = authorizationform.errors.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.SecureValueError secureValueError = authorizationform.errors.get(i3);
                byte[] bArr = null;
                if (secureValueError instanceof TLRPC.TL_secureValueErrorFrontSide) {
                    TLRPC.TL_secureValueErrorFrontSide tL_secureValueErrorFrontSide = (TLRPC.TL_secureValueErrorFrontSide) secureValueError;
                    h1 = h1(tL_secureValueErrorFrontSide.type);
                    str6 = tL_secureValueErrorFrontSide.text;
                    bArr = tL_secureValueErrorFrontSide.file_hash;
                    str7 = null;
                    str8 = "front";
                } else if (secureValueError instanceof TLRPC.TL_secureValueErrorReverseSide) {
                    TLRPC.TL_secureValueErrorReverseSide tL_secureValueErrorReverseSide = (TLRPC.TL_secureValueErrorReverseSide) secureValueError;
                    h1 = h1(tL_secureValueErrorReverseSide.type);
                    str6 = tL_secureValueErrorReverseSide.text;
                    bArr = tL_secureValueErrorReverseSide.file_hash;
                    str7 = null;
                    str8 = "reverse";
                } else if (secureValueError instanceof TLRPC.TL_secureValueErrorSelfie) {
                    TLRPC.TL_secureValueErrorSelfie tL_secureValueErrorSelfie = (TLRPC.TL_secureValueErrorSelfie) secureValueError;
                    h1 = h1(tL_secureValueErrorSelfie.type);
                    str6 = tL_secureValueErrorSelfie.text;
                    bArr = tL_secureValueErrorSelfie.file_hash;
                    str7 = null;
                    str8 = "selfie";
                } else {
                    if (secureValueError instanceof TLRPC.TL_secureValueErrorTranslationFile) {
                        TLRPC.TL_secureValueErrorTranslationFile tL_secureValueErrorTranslationFile = (TLRPC.TL_secureValueErrorTranslationFile) secureValueError;
                        h1 = h1(tL_secureValueErrorTranslationFile.type);
                        str6 = tL_secureValueErrorTranslationFile.text;
                        bArr = tL_secureValueErrorTranslationFile.file_hash;
                        str7 = null;
                    } else if (secureValueError instanceof TLRPC.TL_secureValueErrorTranslationFiles) {
                        TLRPC.TL_secureValueErrorTranslationFiles tL_secureValueErrorTranslationFiles = (TLRPC.TL_secureValueErrorTranslationFiles) secureValueError;
                        h1 = h1(tL_secureValueErrorTranslationFiles.type);
                        str6 = tL_secureValueErrorTranslationFiles.text;
                        str7 = null;
                    } else {
                        if (secureValueError instanceof TLRPC.TL_secureValueErrorFile) {
                            TLRPC.TL_secureValueErrorFile tL_secureValueErrorFile = (TLRPC.TL_secureValueErrorFile) secureValueError;
                            h1 = h1(tL_secureValueErrorFile.type);
                            str6 = tL_secureValueErrorFile.text;
                            bArr = tL_secureValueErrorFile.file_hash;
                            str7 = null;
                        } else if (secureValueError instanceof TLRPC.TL_secureValueErrorFiles) {
                            TLRPC.TL_secureValueErrorFiles tL_secureValueErrorFiles = (TLRPC.TL_secureValueErrorFiles) secureValueError;
                            h1 = h1(tL_secureValueErrorFiles.type);
                            str6 = tL_secureValueErrorFiles.text;
                            str7 = null;
                        } else if (secureValueError instanceof TLRPC.TL_secureValueError) {
                            TLRPC.TL_secureValueError tL_secureValueError = (TLRPC.TL_secureValueError) secureValueError;
                            h1 = h1(tL_secureValueError.type);
                            str6 = tL_secureValueError.text;
                            bArr = tL_secureValueError.hash;
                            str7 = null;
                            str8 = "error_all";
                        } else {
                            if (secureValueError instanceof TLRPC.TL_secureValueErrorData) {
                                TLRPC.TL_secureValueErrorData tL_secureValueErrorData = (TLRPC.TL_secureValueErrorData) secureValueError;
                                int i4 = 0;
                                while (i4 < authorizationform.values.size()) {
                                    TLRPC.TL_secureData tL_secureData = authorizationform.values.get(i4).data;
                                    if (tL_secureData == null || !Arrays.equals(tL_secureData.data_hash, tL_secureValueErrorData.data_hash)) {
                                        i4++;
                                        size = size;
                                    } else {
                                        h1 = h1(tL_secureValueErrorData.type);
                                        str6 = tL_secureValueErrorData.text;
                                        String str9 = tL_secureValueErrorData.field;
                                        bArr = tL_secureValueErrorData.data_hash;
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
                HashMap hashMap = (HashMap) this.v1.get(h1);
                if (hashMap == null) {
                    hashMap = new HashMap();
                    i2 = size;
                    this.v1.put(h1, hashMap);
                    this.w1.put(h1, str6);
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

    public static boolean R0(byte[] bArr, Long l) {
        if (bArr != null && bArr.length == 32) {
            int i = 0;
            for (byte b : bArr) {
                i += b & 255;
            }
            if (i % nr7.d4 == 239 && (l == null || Utilities.g(Utilities.o(bArr.length, bArr)) == l.longValue())) {
                return true;
            }
        }
        return false;
    }

    public static void R1(EditTextBoldCursor[] editTextBoldCursorArr, boolean z, boolean z2) {
        if (editTextBoldCursorArr != null) {
            for (EditTextBoldCursor editTextBoldCursor : editTextBoldCursorArr) {
                if (editTextBoldCursor != null) {
                    aub.l(editTextBoldCursor, 30, ctb.G6, null);
                    if (z) {
                        aub.l(editTextBoldCursor, 34, ctb.H6, null);
                        aub.l(editTextBoldCursor, 35, ctb.L6, null);
                        if (z2) {
                            int paddingLeft = editTextBoldCursor.getPaddingLeft();
                            int paddingTop = editTextBoldCursor.getPaddingTop();
                            int paddingRight = editTextBoldCursor.getPaddingRight();
                            int paddingBottom = editTextBoldCursor.getPaddingBottom();
                            aub.F(editTextBoldCursor, ctb.k6, ctb.l6, ctb.p7, null);
                            if (editTextBoldCursor.getPaddingLeft() != paddingLeft || editTextBoldCursor.getPaddingTop() != paddingTop || editTextBoldCursor.getPaddingRight() != paddingRight || editTextBoldCursor.getPaddingBottom() != paddingBottom) {
                                editTextBoldCursor.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
                            }
                        }
                    }
                }
            }
        }
    }

    public static String Z0(byte[] bArr, byte[] bArr2, byte[] bArr3) {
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

    public static String f1(i3a i3aVar) {
        byte[] bArr;
        if (i3aVar == null) {
            return "";
        }
        TLRPC.TL_secureFile tL_secureFile = i3aVar.b;
        if (tL_secureFile != null && (bArr = tL_secureFile.file_hash) != null) {
            return Base64.encodeToString(bArr, 2);
        }
        byte[] bArr2 = i3aVar.f;
        return bArr2 != null ? Base64.encodeToString(bArr2, 2) : "";
    }

    public static int g1(String str) {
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

    public static String h1(TLRPC.SecureValueType secureValueType) {
        return secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails ? "personal_details" : secureValueType instanceof TLRPC.TL_secureValueTypePassport ? "passport" : secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport ? "internal_passport" : secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense ? "driver_license" : secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard ? "identity_card" : secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill ? "utility_bill" : secureValueType instanceof TLRPC.TL_secureValueTypeAddress ? "address" : secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement ? "bank_statement" : secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement ? "rental_agreement" : secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration ? "temporary_registration" : secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration ? "passport_registration" : secureValueType instanceof TLRPC.TL_secureValueTypeEmail ? "email" : secureValueType instanceof TLRPC.TL_secureValueTypePhone ? "phone" : "";
    }

    public static byte[] i1() {
        byte[] bArr = new byte[32];
        Utilities.b.nextBytes(bArr);
        int i = 0;
        for (int i2 = 0; i2 < 32; i2++) {
            i += bArr[i2] & 255;
        }
        int i3 = i % nr7.d4;
        if (i3 != 239) {
            int i4 = nr7.N3 - i3;
            int nextInt = Utilities.b.nextInt(32);
            int i5 = (bArr[nextInt] & 255) + i4;
            if (i5 < 255) {
                i5 += nr7.d4;
            }
            bArr[nextInt] = (byte) (i5 % nr7.d4);
        }
        return bArr;
    }

    public static String j1(TLRPC.SecureValueType secureValueType) {
        return secureValueType instanceof TLRPC.TL_secureValueTypePassport ? ve6.M0(2131754671, null) : secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense ? ve6.M0(2131754676, null) : secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard ? ve6.M0(2131754673, null) : secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill ? ve6.M0(2131754666, null) : secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement ? ve6.M0(2131754677, null) : secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement ? ve6.M0(2131754668, null) : secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport ? ve6.M0(2131754672, null) : secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration ? ve6.M0(2131754670, null) : secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration ? ve6.M0(2131754667, null) : secureValueType instanceof TLRPC.TL_secureValueTypePhone ? ve6.M0(2131754669, null) : secureValueType instanceof TLRPC.TL_secureValueTypeEmail ? ve6.M0(2131754675, null) : "";
    }

    public static boolean m1(TLRPC.SecureValueType secureValueType) {
        return (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) || (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) || (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) || (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) || (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement);
    }

    public static boolean n1(TLRPC.SecureValueType secureValueType) {
        return (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) || (secureValueType instanceof TLRPC.TL_secureValueTypePassport) || (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) || (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard);
    }

    public final void A1() {
        if (getParentActivity() == null || getParentActivity().isFinishing() || this.L1 != null) {
            return;
        }
        hd hdVar = new hd(3, null, getParentActivity());
        this.L1 = hdVar;
        hdVar.j0 = false;
        hdVar.show();
    }

    public final void B1(View view) {
        if (view == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        gl.A3(view);
        K1(view);
    }

    public final void C1(boolean z) {
        if (getParentActivity() == null) {
            return;
        }
        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
        if (vibrator != null) {
            vibrator.vibrate(200L);
        }
        if (z) {
            this.Z[0].setText("");
        }
        gl.A3(this.Z[0]);
    }

    public final void D1(boolean z) {
        String obj;
        if (z) {
            obj = null;
        } else {
            obj = this.Z[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                C1(false);
                return;
            }
            P1(true, true);
        }
        Utilities.e.c(new zu6((Object) this, z, (Object) obj, (byte) 8));
    }

    public final void E1() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (l1(TLRPC.TL_secureValueTypePhone.class)) {
            arrayList.add(ve6.M0(2131754669, null));
            arrayList2.add(TLRPC.TL_secureValueTypePhone.class);
        }
        if (l1(TLRPC.TL_secureValueTypeEmail.class)) {
            arrayList.add(ve6.M0(2131754675, null));
            arrayList2.add(TLRPC.TL_secureValueTypeEmail.class);
        }
        if (l1(TLRPC.TL_secureValueTypePersonalDetails.class)) {
            arrayList.add(ve6.M0(2131754674, null));
            arrayList2.add(TLRPC.TL_secureValueTypePersonalDetails.class);
        }
        if (l1(TLRPC.TL_secureValueTypePassport.class)) {
            arrayList.add(ve6.M0(2131754671, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassport.class);
        }
        if (l1(TLRPC.TL_secureValueTypeInternalPassport.class)) {
            arrayList.add(ve6.M0(2131754672, null));
            arrayList2.add(TLRPC.TL_secureValueTypeInternalPassport.class);
        }
        if (l1(TLRPC.TL_secureValueTypePassportRegistration.class)) {
            arrayList.add(ve6.M0(2131754670, null));
            arrayList2.add(TLRPC.TL_secureValueTypePassportRegistration.class);
        }
        if (l1(TLRPC.TL_secureValueTypeTemporaryRegistration.class)) {
            arrayList.add(ve6.M0(2131754667, null));
            arrayList2.add(TLRPC.TL_secureValueTypeTemporaryRegistration.class);
        }
        if (l1(TLRPC.TL_secureValueTypeIdentityCard.class)) {
            arrayList.add(ve6.M0(2131754673, null));
            arrayList2.add(TLRPC.TL_secureValueTypeIdentityCard.class);
        }
        if (l1(TLRPC.TL_secureValueTypeDriverLicense.class)) {
            arrayList.add(ve6.M0(2131754676, null));
            arrayList2.add(TLRPC.TL_secureValueTypeDriverLicense.class);
        }
        if (l1(TLRPC.TL_secureValueTypeAddress.class)) {
            arrayList.add(ve6.M0(2131754678, null));
            arrayList2.add(TLRPC.TL_secureValueTypeAddress.class);
        }
        if (l1(TLRPC.TL_secureValueTypeUtilityBill.class)) {
            arrayList.add(ve6.M0(2131754666, null));
            arrayList2.add(TLRPC.TL_secureValueTypeUtilityBill.class);
        }
        if (l1(TLRPC.TL_secureValueTypeBankStatement.class)) {
            arrayList.add(ve6.M0(2131754677, null));
            arrayList2.add(TLRPC.TL_secureValueTypeBankStatement.class);
        }
        if (l1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            arrayList.add(ve6.M0(2131754668, null));
            arrayList2.add(TLRPC.TL_secureValueTypeRentalAgreement.class);
        }
        if (getParentActivity() == null || arrayList.isEmpty()) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ve6.M0(2131747215, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        alertDialog$Builder.e((CharSequence[]) arrayList.toArray(new CharSequence[0]), new nh((Object) this, arrayList2, (byte) 7));
        showDialog(hdVar);
    }

    public final void F1() {
        int size;
        if (getParentActivity() == null) {
            return;
        }
        byte b = this.T0;
        ArrayList arrayList = this.j1;
        int i = 1;
        if (b == 0 && arrayList.size() >= 20) {
            O1(ve6.M0(R.string.AppName, null), ve6.a0("PassportUploadMaxReached", null, 2131747170, ve6.G(20, "Files", new Object[0])));
            return;
        }
        U0();
        j22 j22Var = this.S0;
        byte b2 = this.T0;
        j22Var.Y2 = b2 == 1;
        if (b2 != 0) {
            if (b2 == 4) {
                size = this.l1.size();
            }
            j22Var.X0(i, false);
            this.S0.p1.getClass();
            ChatAttachAlertPhotoLayout.x0();
            this.S0.v0();
            showDialog(this.S0);
        }
        size = arrayList.size();
        i = 20 - size;
        j22Var.X0(i, false);
        this.S0.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        this.S0.v0();
        showDialog(this.S0);
    }

    public final void G1(TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureRequiredType tL_secureRequiredType2, ArrayList arrayList, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        int size = arrayList != null ? arrayList.size() : 0;
        TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
        TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2 != null ? tL_secureRequiredType2.type : null;
        int i = secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails ? 1 : secureValueType instanceof TLRPC.TL_secureValueTypeAddress ? 2 : secureValueType instanceof TLRPC.TL_secureValueTypePhone ? 3 : secureValueType instanceof TLRPC.TL_secureValueTypeEmail ? 4 : -1;
        if (i != -1) {
            HashMap hashMap3 = this.v1;
            HashMap hashMap4 = !z ? (HashMap) hashMap3.get(h1(secureValueType)) : null;
            HashMap hashMap5 = (HashMap) hashMap3.get(h1(secureValueType2));
            TLRPC.TL_secureValue k1 = k1(tL_secureRequiredType, false);
            TLRPC.TL_secureValue k12 = k1(tL_secureRequiredType2, false);
            HashMap hashMap6 = hashMap4;
            TL_account.authorizationForm authorizationform = this.E;
            int i2 = i;
            TL_account.Password password = this.K;
            HashMap hashMap7 = this.q1;
            HashMap hashMap8 = (HashMap) hashMap7.get(tL_secureRequiredType);
            if (tL_secureRequiredType2 != null) {
                hashMap = hashMap5;
                hashMap2 = (HashMap) hashMap7.get(tL_secureRequiredType2);
            } else {
                hashMap = hashMap5;
                hashMap2 = null;
            }
            j58 j58Var = new j58(i2, authorizationform, password, tL_secureRequiredType, k1, tL_secureRequiredType2, k12, hashMap8, hashMap2);
            j58Var.C1 = new r48(this, secureValueType, z, size);
            j58Var.currentAccount = this.currentAccount;
            j58Var.f1 = this.f1;
            j58Var.d1 = this.d1;
            j58Var.c = this.c;
            j58Var.x1 = hashMap6;
            j58Var.w0 = z;
            j58Var.y1 = hashMap;
            j58Var.H = arrayList;
            if (i2 == 4) {
                j58Var.e1 = this.e1;
            }
            presentFragment(j58Var);
        }
    }

    public final void H0(final i3a i3aVar, final int i) {
        String M0;
        String str;
        String v;
        byte b = 4;
        if (i == 1) {
            this.k1 = i3aVar;
            if (this.h0 == null) {
                return;
            }
        } else if (i == 4) {
            this.l1.add(i3aVar);
            if (this.i0 == null) {
                return;
            }
        } else if (i == 2) {
            this.m1 = i3aVar;
            if (this.f0 == null) {
                return;
            }
        } else if (i == 3) {
            this.n1 = i3aVar;
            if (this.g0 == null) {
                return;
            }
        } else {
            this.j1.add(i3aVar);
            if (this.e0 == null) {
                return;
            }
        }
        if (getParentActivity() == null) {
            return;
        }
        final h58 h58Var = new h58(this, getParentActivity());
        h58Var.setTag(i3aVar);
        rf0 L0 = ctb.L0(true);
        wtb M = aub.M(ctb.d6);
        wtb M2 = aub.M(ctb.i6);
        h58Var.setBackground(L0);
        aub.j(h58Var, L0, M, M2, null);
        this.o1.put(i3aVar, h58Var);
        String f1 = f1(i3aVar);
        if (i == 1) {
            M0 = ve6.M0(2131747182, null);
            this.h0.addView(h58Var, uxe.o(-1, -2));
            str = "selfie" + f1;
        } else if (i == 4) {
            M0 = ve6.M0(2131753933, null);
            this.i0.addView(h58Var, uxe.o(-1, -2));
            str = "translation" + f1;
        } else if (i == 2) {
            TLRPC.SecureValueType secureValueType = this.G.type;
            M0 = ((secureValueType instanceof TLRPC.TL_secureValueTypePassport) || (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport)) ? ve6.M0(2131747229, null) : ve6.M0(2131747287, null);
            this.f0.addView(h58Var, uxe.o(-1, -2));
            str = "front" + f1;
        } else if (i == 3) {
            M0 = ve6.M0(2131747191, null);
            this.g0.addView(h58Var, uxe.o(-1, -2));
            str = "reverse" + f1;
        } else {
            M0 = ve6.M0(2131753933, null);
            this.e0.addView(h58Var, uxe.o(-1, -2));
            str = "files" + f1;
        }
        HashMap hashMap = this.y1;
        TextView textView = h58Var.b;
        if (hashMap == null || (v = (String) hashMap.get(str)) == null) {
            v = ve6.v(i3aVar.b.date);
        } else {
            aub.X(textView, ctb.p7, null);
            this.z1.put(str, "");
        }
        h58Var.a.setText(M0);
        textView.setText(v);
        ne0 ne0Var = h58Var.c;
        ne0Var.getClass();
        jq5 jq5Var = new jq5();
        jq5Var.h = i3aVar;
        ne0Var.m(jq5Var, "48_48", null, null, null, null, 0, null);
        h58Var.f = i3aVar;
        h58Var.a(false);
        h58Var.setOnClickListener(new hb(this, i, b));
        final String str2 = str;
        h58Var.setOnLongClickListener(new View.OnLongClickListener() { // from class: f48
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                final j58 j58Var = this;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(j58Var.getParentActivity());
                final byte b2 = i;
                hd hdVar = alertDialog$Builder.a;
                if (b2 == 1) {
                    hdVar.U = ve6.M0(2131747301, null);
                } else {
                    hdVar.U = ve6.M0(2131747303, null);
                }
                alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                hdVar.S = ve6.M0(R.string.AppName, null);
                String M02 = ve6.M0(2131747550, null);
                final h58 h58Var2 = h58Var;
                final i3a i3aVar2 = i3aVar;
                final String str3 = str2;
                alertDialog$Builder.j(M02, new ed() { // from class: g48
                    @Override // ed
                    public final void r(hd hdVar2, int i2) {
                        j58Var.o1(i3aVar2, b2, h58Var2, str3);
                    }
                });
                j58Var.showDialog(hdVar);
                return true;
            }
        });
    }

    public final void H1(int i) {
        if (i == 0) {
            if (getParentActivity().checkSelfPermission("android.permission.CAMERA") != 0) {
                getParentActivity().requestPermissions(new String[]{"android.permission.CAMERA"}, 19);
                return;
            }
            try {
                Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                File r0 = gl.r0(null, false);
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
                    this.R0 = r0.getAbsolutePath();
                }
                startActivityForResult(intent, 0);
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    public final void I0(TLRPC.TL_secureFile tL_secureFile, int i) {
        byte[] bArr = tL_secureFile.secret;
        byte[] bArr2 = tL_secureFile.file_hash;
        byte[] r = Utilities.r(a1(bArr, bArr2), bArr2);
        byte[] bArr3 = new byte[32];
        System.arraycopy(r, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(r, 32, bArr4, 0, 16);
        H0(new i3a(new j3a(bArr3, bArr4), tL_secureFile, null, null, null), i);
    }

    public final void I1(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        byte b = this.T0;
        boolean z = true;
        boolean z2 = false;
        if (b != 1 && b != 4 && (this.F.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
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
        Utilities.e.c(new gv6(this, arrayList, this.T0, z2));
    }

    public final void J0(ArrayList arrayList) {
        this.j1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.SecureFile secureFile = (TLRPC.SecureFile) arrayList.get(i);
            if (secureFile instanceof TLRPC.TL_secureFile) {
                I0((TLRPC.TL_secureFile) secureFile, 0);
            }
        }
    }

    public final void J1(TLRPC.TL_secureRequiredType tL_secureRequiredType) {
        if (tL_secureRequiredType != null) {
            int size = this.E.values.size();
            for (int i = 0; i < size; i++) {
                if (tL_secureRequiredType.type.getClass() == this.E.values.get(i).type.getClass()) {
                    this.E.values.remove(i);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final i58 K0(Context context, TLRPC.TL_secureRequiredType tL_secureRequiredType, ArrayList arrayList, boolean z, boolean z2) {
        String M0;
        String str;
        String str2;
        String str3;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        String str4;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3;
        String str5;
        TLRPC.TL_secureValue k1;
        String M02;
        int size = arrayList != null ? arrayList.size() : 0;
        i58 i58Var = new i58(context);
        int i = this.b;
        int i2 = i == 8 ? 21 : 51;
        TextView textView = new TextView(context);
        i58Var.a = textView;
        TLRPC.TL_secureRequiredType tL_secureRequiredType4 = null;
        aub.X(textView, ctb.G6, null);
        yo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity((ve6.a0 ? 5 : 3) | 16);
        boolean z3 = ve6.a0;
        i58Var.addView(textView, uxe.d(-2, -2.0f, (z3 ? 5 : 3) | 48, z3 ? i2 : 21, 10.0f, z3 ? 21 : i2, 0.0f));
        TextView textView2 = new TextView(context);
        i58Var.b = textView2;
        aub.X(textView2, ctb.z6, null);
        textView2.setTextSize(1, 13.0f);
        textView2.setGravity(ve6.a0 ? 5 : 3);
        textView2.setLines(1);
        textView2.setMaxLines(1);
        textView2.setSingleLine(true);
        textView2.setEllipsize(truncateAt);
        textView2.setPadding(0, 0, 0, 0);
        boolean z4 = ve6.a0;
        i58Var.addView(textView2, uxe.d(-2, -2.0f, (z4 ? 5 : 3) | 48, z4 ? i2 : 21, 35.0f, z4 ? 21 : i2, 0.0f));
        ImageView imageView = new ImageView(context);
        i58Var.c = imageView;
        aub.s(imageView, ctb.Di, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageResource(R.drawable.sticker_added);
        i58Var.addView(imageView, uxe.d(-2, -2.0f, (ve6.a0 ? 3 : 5) | 48, 21.0f, 25.0f, 21.0f, 0.0f));
        rf0 L0 = ctb.L0(true);
        wtb M = aub.M(ctb.d6);
        wtb M2 = aub.M(ctb.i6);
        i58Var.setBackground(L0);
        aub.j(i58Var, L0, M, M2, null);
        TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
        if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
            if (arrayList == null || arrayList.isEmpty()) {
                M02 = ve6.M0(2131747210, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M02 = j1(((TLRPC.TL_secureRequiredType) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M02 = ve6.a0("PassportTwoDocuments", null, 2131747173, j1(((TLRPC.TL_secureRequiredType) arrayList.get(0)).type), j1(((TLRPC.TL_secureRequiredType) arrayList.get(1)).type));
                    }
                }
                M02 = ve6.M0(2131747284, null);
            }
            i58Var.a(M02, !z2);
        } else if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
            if (arrayList == null || arrayList.isEmpty()) {
                M0 = ve6.M0(2131747321, null);
            } else {
                if (z) {
                    if (arrayList.size() == 1) {
                        M0 = j1(((TLRPC.TL_secureRequiredType) arrayList.get(0)).type);
                    } else if (arrayList.size() == 2) {
                        M0 = ve6.a0("PassportTwoDocuments", null, 2131747173, j1(((TLRPC.TL_secureRequiredType) arrayList.get(0)).type), j1(((TLRPC.TL_secureRequiredType) arrayList.get(1)).type));
                    }
                }
                M0 = ve6.M0(2131747192, null);
            }
            i58Var.a(M0, !z2);
        } else if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
            i58Var.a(ve6.M0(2131747207, null), !z2);
        } else if (secureValueType instanceof TLRPC.TL_secureValueTypeEmail) {
            i58Var.a(ve6.M0(2131747294, null), !z2);
        }
        LinearLayout linearLayout = this.d0;
        if (i == 8) {
            linearLayout.addView(i58Var, linearLayout.getChildCount() - 5, uxe.o(-1, -2));
        } else {
            linearLayout.addView(i58Var, uxe.o(-1, -2));
        }
        i58Var.setOnClickListener(new k83(this, arrayList, tL_secureRequiredType, z));
        this.r1.put(tL_secureRequiredType, i58Var);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.q1;
        hashMap2.put(tL_secureRequiredType, hashMap);
        TLRPC.TL_secureValue k12 = k1(tL_secureRequiredType, false);
        if (k12 != null) {
            TLRPC.SecurePlainData securePlainData = k12.plain_data;
            if (securePlainData instanceof TLRPC.TL_securePlainEmail) {
                str = ((TLRPC.TL_securePlainEmail) securePlainData).email;
            } else if (securePlainData instanceof TLRPC.TL_securePlainPhone) {
                str = ((TLRPC.TL_securePlainPhone) securePlainData).phone;
            } else {
                TLRPC.TL_secureData tL_secureData = k12.data;
                if (tL_secureData != null) {
                    str2 = Z0(tL_secureData.data, a1(tL_secureData.secret, tL_secureData.data_hash), k12.data.data_hash);
                    str = null;
                    if (arrayList != null || arrayList.isEmpty()) {
                        str3 = str;
                        tL_secureRequiredType2 = tL_secureRequiredType;
                        str4 = str2;
                        tL_secureRequiredType3 = null;
                        str5 = null;
                    } else {
                        int size2 = arrayList.size();
                        int i3 = 0;
                        boolean z5 = false;
                        String str6 = null;
                        while (i3 < size2) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType5 = (TLRPC.TL_secureRequiredType) arrayList.get(i3);
                            hashMap2.put(tL_secureRequiredType5, new HashMap());
                            this.s1.put(tL_secureRequiredType5, tL_secureRequiredType);
                            String str7 = str;
                            if (!z5 && (k1 = k1(tL_secureRequiredType5, false)) != null) {
                                TLRPC.TL_secureData tL_secureData2 = k1.data;
                                if (tL_secureData2 != null) {
                                    str6 = Z0(tL_secureData2.data, a1(tL_secureData2.secret, tL_secureData2.data_hash), k1.data.data_hash);
                                }
                                tL_secureRequiredType4 = tL_secureRequiredType5;
                                z5 = true;
                            }
                            i3++;
                            str = str7;
                        }
                        str3 = str;
                        if (tL_secureRequiredType4 == null) {
                            tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) arrayList.get(0);
                        }
                        tL_secureRequiredType2 = tL_secureRequiredType;
                        str4 = str2;
                        str5 = str6;
                        tL_secureRequiredType3 = tL_secureRequiredType4;
                    }
                    N1(tL_secureRequiredType2, str3, str4, tL_secureRequiredType3, str5, z, size);
                    return i58Var;
                }
            }
            str2 = null;
            if (arrayList != null) {
            }
            str3 = str;
            tL_secureRequiredType2 = tL_secureRequiredType;
            str4 = str2;
            tL_secureRequiredType3 = null;
            str5 = null;
            N1(tL_secureRequiredType2, str3, str4, tL_secureRequiredType3, str5, z, size);
            return i58Var;
        }
        str = null;
        str2 = null;
        if (arrayList != null) {
        }
        str3 = str;
        tL_secureRequiredType2 = tL_secureRequiredType;
        str4 = str2;
        tL_secureRequiredType3 = null;
        str5 = null;
        N1(tL_secureRequiredType2, str3, str4, tL_secureRequiredType3, str5, z, size);
        return i58Var;
    }

    public final void K1(View view) {
        while (view != null) {
            if (this.d0.indexOfChild(view) >= 0) {
                this.c0.smoothScrollTo(0, view.getTop() - ((this.c0.getMeasuredHeight() - view.getMeasuredHeight()) / 2));
                return;
            }
            view = (View) view.getParent();
        }
    }

    public final void L0(ArrayList arrayList) {
        this.l1.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            TLRPC.SecureFile secureFile = (TLRPC.SecureFile) arrayList.get(i);
            if (secureFile instanceof TLRPC.TL_secureFile) {
                I0((TLRPC.TL_secureFile) secureFile, 4);
            }
        }
    }

    public final void L1(HashMap hashMap, EditTextBoldCursor editTextBoldCursor, String str) {
        CharSequence charSequence;
        CharSequence charSequence2;
        String str2 = (String) hashMap.get(str);
        if (str2 != null) {
            switch (str) {
                case "residence_country_code":
                    this.w = str2;
                    CharSequence charSequence3 = (String) this.Z0.get(str2);
                    if (charSequence3 != null) {
                        editTextBoldCursor.setText(charSequence3);
                        break;
                    }
                    break;
                case "gender":
                    if (!"male".equals(str2)) {
                        if ("female".equals(str2)) {
                            this.x = str2;
                            editTextBoldCursor.setText(ve6.M0(2131747288, null));
                            break;
                        }
                    } else {
                        this.x = str2;
                        editTextBoldCursor.setText(ve6.M0(2131747227, null));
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
                    editTextBoldCursor.setText(ve6.M0(2131747213, null));
                    break;
                case "country_code":
                    this.s = str2;
                    CharSequence charSequence4 = (String) this.Z0.get(str2);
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
        HashMap hashMap2 = this.x1;
        HashMap hashMap3 = this.z1;
        if (hashMap2 != null && (charSequence2 = (String) hashMap2.get(str)) != null) {
            editTextBoldCursor.setErrorText(charSequence2);
            hashMap3.put(str, editTextBoldCursor.getText().toString());
            return;
        }
        HashMap hashMap4 = this.y1;
        if (hashMap4 == null || (charSequence = (String) hashMap4.get(str)) == null) {
            return;
        }
        editTextBoldCursor.setErrorText(charSequence);
        hashMap3.put(str, editTextBoldCursor.getText().toString());
    }

    public final void M0(boolean z) {
        if (this.h1) {
            return;
        }
        String str = this.n;
        boolean isEmpty = TextUtils.isEmpty(str);
        int i = this.b;
        if (isEmpty) {
            if (this.D1) {
                if (z || (!this.g1 && (i == 5 || i == 0))) {
                    getParentActivity().setResult(z ? -1 : 0);
                }
                this.h1 = true;
                return;
            }
            return;
        }
        if (z) {
            y01.r(getParentActivity(), Uri.parse(str + "&tg_passport=success"), true, true);
        } else if (!this.g1 && (i == 5 || i == 0)) {
            y01.r(getParentActivity(), Uri.parse(str + "&tg_passport=cancel"), true, true);
        }
        this.h1 = true;
    }

    public final void M1(Bundle bundle, int i, boolean z) {
        if (i == 3) {
            this.M.setVisibility(8);
        }
        byte b = this.J1;
        bsa[] bsaVarArr = this.K1;
        bsa bsaVar = bsaVarArr[b];
        bsa bsaVar2 = bsaVarArr[i];
        this.J1 = i;
        boolean z2 = false;
        bsaVar2.m(bundle, false);
        bsaVar2.j();
        if (!z) {
            bsaVar2.setTranslationX(0.0f);
            bsaVar2.setVisibility(0);
            if (bsaVar != bsaVar2) {
                bsaVar.setVisibility(8);
                return;
            }
            return;
        }
        Point point = gl.q;
        bsaVar2.setTranslationX(point.x);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.playTogether(ObjectAnimator.ofFloat(bsaVar, "translationX", -point.x), ObjectAnimator.ofFloat(bsaVar2, "translationX", 0.0f));
        animatorSet.addListener(new v5(bsaVar2, bsaVar, z2, (byte) 28));
        animatorSet.start();
    }

    public final boolean N0(boolean z) {
        String str = this.a;
        if (str == null || str.equals(e1())) {
            return false;
        }
        byte b = 1;
        if (z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            alertDialog$Builder.j(ve6.M0(2131747299, null), new d48(this, b));
            alertDialog$Builder.g(ve6.M0(2131752562, null), null);
            String M0 = ve6.M0(2131751362, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131747298, null);
            showDialog(hdVar);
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
    public final void N1(TLRPC.TL_secureRequiredType tL_secureRequiredType, String str, String str2, TLRPC.TL_secureRequiredType tL_secureRequiredType2, String str3, boolean z, int i) {
        int i2;
        StringBuilder sb;
        boolean z2;
        TLRPC.TL_secureValue tL_secureValue;
        i58 i58Var;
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
        TLRPC.TL_secureRequiredType tL_secureRequiredType3;
        HashMap hashMap5;
        TLRPC.TL_secureRequiredType tL_secureRequiredType4;
        HashMap hashMap6;
        TLRPC.SecureValueType secureValueType;
        boolean z3;
        boolean z4;
        i58 i58Var2;
        String str4 = str2;
        i58 i58Var3 = (i58) this.r1.get(tL_secureRequiredType);
        if (i58Var3 == null) {
            if (this.b != 8) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (tL_secureRequiredType2 != null) {
                arrayList.add(tL_secureRequiredType2);
            }
            LinearLayout linearLayout = this.d0;
            View childAt = linearLayout.getChildAt(linearLayout.getChildCount() - 6);
            if (childAt instanceof i58) {
                ((i58) childAt).setNeedDivider(true);
            }
            i58Var3 = K0(getParentActivity(), tL_secureRequiredType, arrayList, true, true);
            T1();
        }
        i58 i58Var4 = i58Var3;
        HashMap hashMap7 = (HashMap) this.q1.get(tL_secureRequiredType);
        HashMap hashMap8 = tL_secureRequiredType2 != null ? (HashMap) this.q1.get(tL_secureRequiredType2) : null;
        TLRPC.TL_secureValue k1 = k1(tL_secureRequiredType, true);
        TLRPC.TL_secureValue k12 = k1(tL_secureRequiredType2, true);
        if (str4 == null || this.Z0 != null) {
            i2 = 2;
            this.Z0 = null;
        } else {
            this.Z0 = new HashMap();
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
                        this.Z0.put(split[1], split[2]);
                    }
                    bufferedReader.close();
                } catch (Exception e) {
                    e = e;
                    ae4.g(e, true);
                    if (str == null) {
                    }
                    if (z) {
                    }
                    if (tL_secureRequiredType2 == null) {
                    }
                    if (hashMap5 != null) {
                    }
                    secureValueType = tL_secureRequiredType3.type;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                    }
                    i58Var2.setValue(sb3);
                    aub.X(i58Var2.b, !z4 ? ctb.p7 : ctb.z6, null);
                    i58Var2.setChecked((!z4 || this.b == 8 || (!z ? tL_secureValue != null : tL_secureRequiredType4 != null) || (tL_secureRequiredType4 != null && k12 == null)) ? z2 : z3);
                }
            } catch (Exception e2) {
                e = e2;
                i2 = 2;
            }
        }
        if (str == null) {
            TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType.type;
            if (secureValueType2 instanceof TLRPC.TL_secureValueTypePhone) {
                sb3 = ob8.f().e("+".concat(str));
                i58Var = i58Var4;
            } else {
                i58Var = i58Var4;
                if (secureValueType2 instanceof TLRPC.TL_secureValueTypeEmail) {
                    sb3 = str;
                } else {
                    tL_secureValue = k1;
                    z2 = false;
                    sb3 = null;
                }
            }
            tL_secureValue = k1;
            z2 = false;
        } else {
            if (this.b == 8 || tL_secureRequiredType2 == null || (TextUtils.isEmpty(str3) && k12 == null)) {
                sb = null;
            } else {
                sb = new StringBuilder();
                if (i > 1) {
                    sb.append(j1(tL_secureRequiredType2.type));
                } else if (TextUtils.isEmpty(str3)) {
                    sb.append(ve6.M0(2131747295, null));
                }
            }
            if (str4 == null && str3 == null) {
                i58Var = i58Var4;
                tL_secureValue = k1;
                z2 = false;
            } else {
                if (hashMap7 == null) {
                    return;
                }
                hashMap7.clear();
                TLRPC.SecureValueType secureValueType3 = tL_secureRequiredType.type;
                z2 = false;
                boolean z5 = true;
                tL_secureValue = k1;
                i58Var = i58Var4;
                if (secureValueType3 instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                    int i7 = this.b;
                    if (i7 != 0 || z) {
                        int i8 = i7 == 8 ? tL_secureRequiredType2 != null ? 8 : 8 : 8;
                        strArr2 = null;
                        if (i7 != 0 || (i7 == i8 && tL_secureRequiredType2 != null)) {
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
                                                        ae4.g(th, z5);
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
                                                                                    String str6 = (String) this.Z0.get(string);
                                                                                    if (str6 != null) {
                                                                                        sb.append(str6);
                                                                                    }
                                                                                }
                                                                            } else if (str5.equals("gender")) {
                                                                                if ("male".equals(string)) {
                                                                                    sb.append(ve6.M0(2131747227, null));
                                                                                } else if ("female".equals(string)) {
                                                                                    sb.append(ve6.M0(2131747288, null));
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
                } else if (!(secureValueType3 instanceof TLRPC.TL_secureValueTypeAddress) || (((i3 = this.b) != 0 || z) && !(i3 == 8 && tL_secureRequiredType2 == null))) {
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
            tL_secureRequiredType3 = tL_secureRequiredType;
            hashMap5 = (HashMap) this.v1.get(h1(tL_secureRequiredType3.type));
        } else {
            tL_secureRequiredType3 = tL_secureRequiredType;
            hashMap5 = null;
        }
        if (tL_secureRequiredType2 == null) {
            tL_secureRequiredType4 = tL_secureRequiredType2;
            hashMap6 = (HashMap) this.v1.get(h1(tL_secureRequiredType4.type));
        } else {
            tL_secureRequiredType4 = tL_secureRequiredType2;
            hashMap6 = null;
        }
        if ((hashMap5 != null || hashMap5.size() <= 0) && (hashMap6 == null || hashMap6.size() <= 0)) {
            secureValueType = tL_secureRequiredType3.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                    if (TextUtils.isEmpty(sb3)) {
                        if (tL_secureRequiredType4 == null) {
                            sb3 = ve6.M0(2131747318, null);
                        } else if (this.b == 8) {
                            sb3 = ve6.M0(2131747295, null);
                        } else {
                            z3 = true;
                            if (i == 1) {
                                TLRPC.SecureValueType secureValueType4 = tL_secureRequiredType4.type;
                                if (secureValueType4 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                                    sb3 = ve6.M0(2131747344, null);
                                } else if (secureValueType4 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                                    sb3 = ve6.M0(2131747340, null);
                                } else if (secureValueType4 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                                    sb3 = ve6.M0(2131747330, null);
                                } else if (secureValueType4 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                                    sb3 = ve6.M0(2131747328, null);
                                } else if (secureValueType4 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                                    sb3 = ve6.M0(2131747342, null);
                                }
                            } else {
                                sb3 = ve6.M0(2131747319, null);
                            }
                        }
                        z4 = z2;
                        i58Var2 = i58Var;
                        z3 = true;
                    }
                    z3 = true;
                } else {
                    z3 = true;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePhone) {
                        if (TextUtils.isEmpty(sb3)) {
                            sb3 = ve6.M0(2131747206, null);
                        }
                    } else if ((secureValueType instanceof TLRPC.TL_secureValueTypeEmail) && TextUtils.isEmpty(sb3)) {
                        sb3 = ve6.M0(2131747292, null);
                    }
                }
                z4 = z2;
                i58Var2 = i58Var;
            } else {
                if (TextUtils.isEmpty(sb3)) {
                    if (tL_secureRequiredType4 == null) {
                        sb3 = ve6.M0(2131747209, null);
                    } else if (this.b == 8) {
                        sb3 = ve6.M0(2131747295, null);
                    } else if (i == 1) {
                        TLRPC.SecureValueType secureValueType5 = tL_secureRequiredType4.type;
                        if (secureValueType5 instanceof TLRPC.TL_secureValueTypePassport) {
                            sb3 = ve6.M0(2131747279, null);
                        } else if (secureValueType5 instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                            sb3 = ve6.M0(2131747280, null);
                        } else if (secureValueType5 instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                            sb3 = ve6.M0(2131747282, null);
                        } else if (secureValueType5 instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                            sb3 = ve6.M0(2131747281, null);
                        }
                    } else {
                        sb3 = ve6.M0(2131747283, null);
                    }
                    z4 = z2;
                    i58Var2 = i58Var;
                    z3 = true;
                }
                z3 = true;
                z4 = z2;
                i58Var2 = i58Var;
            }
        } else {
            sb3 = !z ? (String) this.w1.get(h1(tL_secureRequiredType3.type)) : null;
            if (sb3 == null) {
                sb3 = (String) this.w1.get(h1(tL_secureRequiredType4.type));
            }
            i58Var2 = i58Var;
            z3 = true;
            z4 = true;
        }
        i58Var2.setValue(sb3);
        aub.X(i58Var2.b, !z4 ? ctb.p7 : ctb.z6, null);
        i58Var2.setChecked((!z4 || this.b == 8 || (!z ? tL_secureValue != null : tL_secureRequiredType4 != null) || (tL_secureRequiredType4 != null && k12 == null)) ? z2 : z3);
    }

    public final void O0(EditTextBoldCursor editTextBoldCursor, String str, Editable editable, boolean z) {
        String str2;
        String str3;
        String str4;
        HashMap hashMap = this.z1;
        if (hashMap == null || (str2 = (String) hashMap.get(str)) == null) {
            editTextBoldCursor.setErrorText(null);
        } else if (TextUtils.equals(str2, editable)) {
            HashMap hashMap2 = this.x1;
            if (hashMap2 == null || (str4 = (String) hashMap2.get(str)) == null) {
                HashMap hashMap3 = this.y1;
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
        S0(false);
    }

    public final void O1(String str, String str2) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = str;
        hdVar.U = str2;
        showDialog(hdVar);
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
    public final boolean P0() {
        EditTextBoldCursor[] editTextBoldCursorArr;
        boolean z;
        View view;
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.G;
        HashMap hashMap = this.z1;
        if (tL_secureRequiredType != null) {
            if (hashMap.containsKey("error_all") || hashMap.containsKey("error_document_all")) {
                B1(this.q0);
                return true;
            }
            trb trbVar = this.S;
            HashMap hashMap2 = this.o1;
            if (trbVar != null) {
                ArrayList arrayList = this.j1;
                if (arrayList.isEmpty()) {
                    B1(this.S);
                    return true;
                }
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    i3a i3aVar = (i3a) arrayList.get(i);
                    if (hashMap.containsKey("files" + f1(i3aVar))) {
                        B1((View) hashMap2.get(i3aVar));
                        return true;
                    }
                }
            }
            if (hashMap.containsKey("files_all") || hashMap.containsKey("translation_all")) {
                B1(this.o0);
                return true;
            }
            View view2 = this.V;
            if (view2 != null) {
                if (this.m1 == null) {
                    B1(view2);
                    return true;
                }
                if (hashMap.containsKey("front" + f1(this.m1))) {
                    B1((View) hashMap2.get(this.m1));
                    return true;
                }
            }
            TLRPC.SecureValueType secureValueType = this.G.type;
            if (((secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) || (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense)) && (view = this.W) != null) {
                if (this.n1 == null) {
                    B1(view);
                    return true;
                }
                if (hashMap.containsKey("reverse" + f1(this.n1))) {
                    B1((View) hashMap2.get(this.n1));
                    return true;
                }
            }
            View view3 = this.X;
            if (view3 != null && this.c != 0) {
                if (this.k1 == null) {
                    B1(view3);
                    return true;
                }
                if (hashMap.containsKey("selfie" + f1(this.k1))) {
                    B1((View) hashMap2.get(this.k1));
                    return true;
                }
            }
            if (this.Y != null && this.c != 0) {
                ArrayList arrayList2 = this.l1;
                if (arrayList2.isEmpty()) {
                    B1(this.Y);
                    return true;
                }
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    i3a i3aVar2 = (i3a) arrayList2.get(i2);
                    if (hashMap.containsKey("translation" + f1(i3aVar2))) {
                        B1((View) hashMap2.get(i3aVar2));
                        return true;
                    }
                }
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            if (i3 == 0) {
                editTextBoldCursorArr = this.Z;
            } else {
                lqb lqbVar = this.r0;
                editTextBoldCursorArr = (lqbVar == null || lqbVar.getVisibility() != 0) ? null : this.b0;
            }
            if (editTextBoldCursorArr != null) {
                int i4 = 0;
                while (i4 < editTextBoldCursorArr.length) {
                    boolean z2 = !TextUtils.isEmpty(editTextBoldCursorArr[i4].x0);
                    if (!hashMap.isEmpty()) {
                        TLRPC.SecureValueType secureValueType2 = this.F.type;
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
                    if (!this.w0 || this.G == null || i4 >= 7) {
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
                            B1(editTextBoldCursorArr[i4]);
                            return true;
                        }
                    }
                    i4++;
                }
            }
        }
        return false;
    }

    public final void P1(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.N;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        byte b = 1;
        byte b2 = 0;
        if (z && this.M != null) {
            this.N = new AnimatorSet();
            if (z2) {
                this.O.setVisibility(0);
                this.M.setEnabled(false);
                AnimatorSet animatorSet2 = this.N;
                View contentView = this.M.getContentView();
                Property property = View.SCALE_X;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(contentView, (Property<View, Float>) property, 0.1f);
                View contentView2 = this.M.getContentView();
                Property property2 = View.SCALE_Y;
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(contentView2, (Property<View, Float>) property2, 0.1f);
                View contentView3 = this.M.getContentView();
                Property property3 = View.ALPHA;
                animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.O, (Property<ay2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.O, (Property<ay2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.O, (Property<ay2, Float>) property3, 1.0f));
            } else {
                this.M.getContentView().setVisibility(0);
                this.M.setEnabled(true);
                AnimatorSet animatorSet3 = this.N;
                ay2 ay2Var = this.O;
                Property property4 = View.SCALE_X;
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ay2Var, (Property<ay2, Float>) property4, 0.1f);
                ay2 ay2Var2 = this.O;
                Property property5 = View.SCALE_Y;
                ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ay2Var2, (Property<ay2, Float>) property5, 0.1f);
                ay2 ay2Var3 = this.O;
                Property property6 = View.ALPHA;
                animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ay2Var3, (Property<ay2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.M.getContentView(), (Property<View, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.M.getContentView(), (Property<View, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.M.getContentView(), (Property<View, Float>) property6, 1.0f));
            }
            this.N.addListener(new s48(this, z2, b2));
            this.N.setDuration(150L);
            this.N.start();
            return;
        }
        if (this.P != null) {
            this.N = new AnimatorSet();
            if (z2) {
                this.Q.setVisibility(0);
                this.R.setEnabled(false);
                AnimatorSet animatorSet4 = this.N;
                TextView textView = this.P;
                Property property7 = View.SCALE_X;
                ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property7, 0.1f);
                TextView textView2 = this.P;
                Property property8 = View.SCALE_Y;
                ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property8, 0.1f);
                TextView textView3 = this.P;
                Property property9 = View.ALPHA;
                animatorSet4.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.Q, (Property<ay2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.Q, (Property<ay2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.Q, (Property<ay2, Float>) property9, 1.0f));
            } else {
                this.P.setVisibility(0);
                this.R.setEnabled(true);
                AnimatorSet animatorSet5 = this.N;
                ay2 ay2Var4 = this.Q;
                Property property10 = View.SCALE_X;
                ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ay2Var4, (Property<ay2, Float>) property10, 0.1f);
                ay2 ay2Var5 = this.Q;
                Property property11 = View.SCALE_Y;
                ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ay2Var5, (Property<ay2, Float>) property11, 0.1f);
                ay2 ay2Var6 = this.Q;
                Property property12 = View.ALPHA;
                animatorSet5.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ay2Var6, (Property<ay2, Float>) property12, 0.0f), ObjectAnimator.ofFloat(this.P, (Property<TextView, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.P, (Property<TextView, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.P, (Property<TextView, Float>) property12, 1.0f));
            }
            this.N.addListener(new s48(this, z2, b));
            this.N.setDuration(150L);
            this.N.start();
        }
    }

    public final void Q0(boolean z) {
        EditTextBoldCursor[] editTextBoldCursorArr;
        if (this.b0 != null) {
            String str = (String) this.Z0.get(this.w);
            String str2 = (String) vja.n().get(this.w);
            int i = 0;
            if (!this.F.native_names || TextUtils.isEmpty(this.w) || "EN".equals(str2)) {
                if (this.r0.getVisibility() != 8) {
                    this.r0.setVisibility(8);
                    this.k0.setVisibility(8);
                    this.U.setVisibility(8);
                    while (true) {
                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.b0;
                        if (i >= editTextBoldCursorArr2.length) {
                            break;
                        }
                        ((View) editTextBoldCursorArr2[i].getParent()).setVisibility(8);
                        i++;
                    }
                    if (((this.c == 0 && this.G != null) || this.I == null || this.w0) && this.J == null) {
                        aub.Z(this.n0, getParentActivity(), R.drawable.greydivider_bottom, ctb.b7);
                        return;
                    } else {
                        aub.Z(this.n0, getParentActivity(), R.drawable.greydivider, ctb.b7);
                        return;
                    }
                }
                return;
            }
            byte b = 2;
            if (this.r0.getVisibility() != 0) {
                this.r0.setVisibility(0);
                this.k0.setVisibility(0);
                this.U.setVisibility(0);
                int i2 = 0;
                while (true) {
                    editTextBoldCursorArr = this.b0;
                    if (i2 >= editTextBoldCursorArr.length) {
                        break;
                    }
                    ((View) editTextBoldCursorArr[i2].getParent()).setVisibility(0);
                    i2++;
                }
                if (editTextBoldCursorArr[0].length() == 0 && this.b0[1].length() == 0 && this.b0[2].length() == 0) {
                    int i3 = 0;
                    while (true) {
                        boolean[] zArr = this.u0;
                        if (i3 >= zArr.length) {
                            break;
                        }
                        if (zArr[i3]) {
                            this.b0[0].setText(this.Z[0].getText());
                            this.b0[1].setText(this.Z[1].getText());
                            this.b0[2].setText(this.Z[2].getText());
                            break;
                        }
                        i3++;
                    }
                }
                aub.Z(this.n0, getParentActivity(), R.drawable.greydivider, ctb.b7);
            }
            this.r0.setText(ve6.a0("PassportNativeInfo", null, 2131747217, str));
            String K0 = str2 != null ? ve6.K0("PassportLanguage_".concat(str2)) : null;
            mi5 mi5Var = this.k0;
            if (K0 != null) {
                mi5Var.setText(ve6.a0("PassportNativeHeaderLang", null, 2131747218, K0));
            } else {
                mi5Var.setText(ve6.M0(2131747219, null));
            }
            for (int i4 = 0; i4 < 3; i4++) {
                if (i4 == 0) {
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.b0;
                    if (K0 != null) {
                        editTextBoldCursorArr3[i4].setHintText(ve6.M0(2131747223, null));
                    } else {
                        editTextBoldCursorArr3[i4].setHintText(ve6.a0("PassportNameCountry", null, 2131747221, str));
                    }
                } else if (i4 == 1) {
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.b0;
                    if (K0 != null) {
                        editTextBoldCursorArr4[i4].setHintText(ve6.M0(2131747226, null));
                    } else {
                        editTextBoldCursorArr4[i4].setHintText(ve6.a0("PassportMidnameCountry", null, 2131747225, str));
                    }
                } else if (i4 == 2) {
                    EditTextBoldCursor[] editTextBoldCursorArr5 = this.b0;
                    if (K0 != null) {
                        editTextBoldCursorArr5[i4].setHintText(ve6.M0(2131747177, null));
                    } else {
                        editTextBoldCursorArr5[i4].setHintText(ve6.a0("PassportSurnameCountry", null, 2131747176, str));
                    }
                }
            }
            if (z) {
                gl.d3(new a48(this, b));
            }
        }
    }

    public final void Q1(boolean z, String str, gg7 gg7Var, ap4 ap4Var, r48 r48Var) {
        boolean z2;
        TelephonyManager telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        boolean z3 = (telephonyManager.getSimState() == 1 || telephonyManager.getPhoneType() == 0) ? false : true;
        if (getParentActivity() == null || !z3) {
            z2 = true;
        } else {
            z2 = getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            if (z) {
                this.N1.clear();
                if (!z2) {
                    this.N1.add("android.permission.READ_PHONE_STATE");
                }
                if (!this.N1.isEmpty()) {
                    if (getParentActivity().shouldShowRequestPermissionRationale("android.permission.READ_PHONE_STATE")) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                        alertDialog$Builder.a.S = ve6.M0(R.string.AppName, null);
                        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
                        String M0 = ve6.M0(2131754260, null);
                        hd hdVar = alertDialog$Builder.a;
                        hdVar.U = M0;
                        this.M1 = showDialog(hdVar);
                    } else {
                        getParentActivity().requestPermissions((String[]) this.N1.toArray(new String[0]), 6);
                    }
                    this.F1 = str;
                    this.H1 = ap4Var;
                    this.G1 = gg7Var;
                    this.I1 = r48Var;
                    return;
                }
            }
        }
        TL_account.sendVerifyPhoneCode sendverifyphonecode = new TL_account.sendVerifyPhoneCode();
        sendverifyphonecode.phone_number = str;
        TLRPC.TL_codeSettings tL_codeSettings = new TLRPC.TL_codeSettings();
        sendverifyphonecode.settings = tL_codeSettings;
        tL_codeSettings.allow_flashcall = z3 && z2;
        tL_codeSettings.allow_app_hash = b.b.hasServices();
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
        if (sendverifyphonecode.settings.allow_app_hash) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            boolean z4 = r11.a;
            a.t();
            edit.putString("sms_hash", "O2P2z+/jBpJ").commit();
        } else {
            sharedPreferences.edit().remove("sms_hash").commit();
        }
        if (sendverifyphonecode.settings.allow_flashcall) {
            try {
                String line1Number = telephonyManager.getLine1Number();
                boolean isEmpty = TextUtils.isEmpty(line1Number);
                TLRPC.TL_codeSettings tL_codeSettings2 = sendverifyphonecode.settings;
                if (isEmpty) {
                    tL_codeSettings2.unknown_number = true;
                    tL_codeSettings2.current_number = false;
                } else {
                    tL_codeSettings2.current_number = PhoneNumberUtils.compare(str, line1Number);
                    TLRPC.TL_codeSettings tL_codeSettings3 = sendverifyphonecode.settings;
                    if (!tL_codeSettings3.current_number) {
                        tL_codeSettings3.allow_flashcall = false;
                    }
                }
            } catch (Exception e) {
                sendverifyphonecode.settings.allow_flashcall = false;
                ae4.g(e, true);
            }
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(sendverifyphonecode, new mu0((Object) this, str, (Object) r48Var, (Object) sendverifyphonecode, (byte) 12), 2);
    }

    public final void S0(boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        String str;
        String str2;
        if (this.q0 != null) {
            HashMap hashMap = this.x1;
            HashMap hashMap2 = this.z1;
            if (hashMap == null || (!(z || hashMap2.containsKey("error_all")) || (str2 = (String) this.x1.get("error_all")) == null)) {
                spannableStringBuilder = null;
            } else {
                spannableStringBuilder = new SpannableStringBuilder(str2);
                if (z) {
                    hashMap2.put("error_all", "");
                }
            }
            if (this.y1 != null && ((z || hashMap2.containsKey("error_document_all")) && (str = (String) this.y1.get("error_all")) != null)) {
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
                spannableStringBuilder.setSpan(new hq4(ctb.p7, null), 0, spannableStringBuilder.length(), 33);
                this.q0.setText(spannableStringBuilder);
                this.q0.setVisibility(0);
            } else if (this.q0.getVisibility() != 8) {
                this.q0.setVisibility(8);
            }
        }
    }

    public final void S1() {
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.G;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (tL_secureRequiredType != null) {
            aVar.setTitle(j1(tL_secureRequiredType.type));
        } else {
            aVar.setTitle(ve6.M0(2131747211, null));
        }
        V1(2);
        V1(3);
        V1(1);
        V1(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T0(Context context) {
        long j;
        String str;
        String str2;
        String str3;
        this.Z0 = new HashMap();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.Z0.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        lqb lqbVar = new lqb(context);
        this.q0 = lqbVar;
        int i = ctb.b7;
        aub.Z(lqbVar, context, R.drawable.greydivider_top, i);
        byte b = 0;
        this.q0.setPadding(0, gl.M(7.0f), 0, 0);
        this.d0.addView(this.q0, uxe.o(-1, -2));
        S0(true);
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.G;
        if (tL_secureRequiredType != null) {
            TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                this.actionBar.setTitle(ve6.M0(2131754668, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeBankStatement) {
                this.actionBar.setTitle(ve6.M0(2131754677, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                this.actionBar.setTitle(ve6.M0(2131754666, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                this.actionBar.setTitle(ve6.M0(2131754670, null));
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                this.actionBar.setTitle(ve6.M0(2131754667, null));
            }
            mi5 mi5Var = new mi5(context);
            this.k0 = mi5Var;
            mi5Var.setText(ve6.M0(2131747295, null));
            mi5 mi5Var2 = this.k0;
            int i2 = ctb.d6;
            aub.h(i2, null, mi5Var2);
            j = 0;
            this.d0.addView(this.k0, uxe.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.e0 = linearLayout;
            linearLayout.setOrientation(1);
            this.d0.addView(this.e0, uxe.o(-1, -2));
            trb trbVar = new trb(context);
            this.S = trbVar;
            rf0 L0 = ctb.L0(true);
            wtb M = aub.M(i2);
            int i3 = ctb.i6;
            wtb M2 = aub.M(i3);
            trbVar.setBackground(L0);
            aub.j(trbVar, L0, M, M2, null);
            this.d0.addView(this.S, uxe.o(-1, -2));
            this.S.setOnClickListener(new b48(this, (byte) 7));
            lqb lqbVar2 = new lqb(context);
            this.o0 = lqbVar2;
            aub.Z(lqbVar2, context, R.drawable.greydivider, i);
            if (this.c != 0) {
                String M0 = ve6.M0(2131747346, null);
                this.A1 = M0;
                str2 = M0;
            } else {
                TLRPC.SecureValueType secureValueType2 = this.G.type;
                if (secureValueType2 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                    String M02 = ve6.M0(2131747344, null);
                    this.A1 = M02;
                    str2 = M02;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                    String M03 = ve6.M0(2131747340, null);
                    this.A1 = M03;
                    str2 = M03;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                    String M04 = ve6.M0(2131747330, null);
                    this.A1 = M04;
                    str2 = M04;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                    String M05 = ve6.M0(2131747328, null);
                    this.A1 = M05;
                    str2 = M05;
                } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                    String M06 = ve6.M0(2131747342, null);
                    this.A1 = M06;
                    str2 = M06;
                } else {
                    this.A1 = "";
                    str2 = "";
                }
            }
            HashMap hashMap = this.y1;
            HashMap hashMap2 = this.z1;
            String str4 = str2;
            if (hashMap != null) {
                String str5 = (String) hashMap.get("files_all");
                str4 = str2;
                if (str5 != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str5);
                    spannableStringBuilder.append((CharSequence) "\n\n");
                    spannableStringBuilder.append((CharSequence) this.A1);
                    spannableStringBuilder.setSpan(new hq4(ctb.p7, null), 0, str5.length(), 33);
                    hashMap2.put("files_all", "");
                    str4 = spannableStringBuilder;
                }
            }
            this.o0.setText(str4);
            this.d0.addView(this.o0, uxe.o(-1, -2));
            if (this.G.translation_required) {
                mi5 mi5Var3 = new mi5(context);
                this.k0 = mi5Var3;
                mi5Var3.setText(ve6.M0(2131747174, null));
                aub.h(i2, null, this.k0);
                this.d0.addView(this.k0, uxe.o(-1, -2));
                LinearLayout linearLayout2 = new LinearLayout(context);
                this.i0 = linearLayout2;
                linearLayout2.setOrientation(1);
                this.d0.addView(this.i0, uxe.o(-1, -2));
                trb trbVar2 = new trb(context);
                this.Y = trbVar2;
                rf0 L02 = ctb.L0(true);
                wtb M3 = aub.M(i2);
                wtb M4 = aub.M(i3);
                trbVar2.setBackground(L02);
                aub.j(trbVar2, L02, M3, M4, null);
                this.d0.addView(this.Y, uxe.o(-1, -2));
                this.Y.setOnClickListener(new b48(this, (byte) 8));
                lqb lqbVar3 = new lqb(context);
                this.p0 = lqbVar3;
                aub.Z(lqbVar3, context, R.drawable.greydivider, i);
                if (this.c != 0) {
                    String M07 = ve6.M0(2131747322, null);
                    this.B1 = M07;
                    str3 = M07;
                } else {
                    TLRPC.SecureValueType secureValueType3 = this.G.type;
                    if (secureValueType3 instanceof TLRPC.TL_secureValueTypeRentalAgreement) {
                        String M08 = ve6.M0(2131747327, null);
                        this.B1 = M08;
                        str3 = M08;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeUtilityBill) {
                        String M09 = ve6.M0(2131747325, null);
                        this.B1 = M09;
                        str3 = M09;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypePassportRegistration) {
                        String M010 = ve6.M0(2131747324, null);
                        this.B1 = M010;
                        str3 = M010;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeTemporaryRegistration) {
                        String M011 = ve6.M0(2131747323, null);
                        this.B1 = M011;
                        str3 = M011;
                    } else if (secureValueType3 instanceof TLRPC.TL_secureValueTypeBankStatement) {
                        String M012 = ve6.M0(2131747326, null);
                        this.B1 = M012;
                        str3 = M012;
                    } else {
                        this.B1 = "";
                        str3 = "";
                    }
                }
                HashMap hashMap3 = this.y1;
                String str6 = str3;
                if (hashMap3 != null) {
                    String str7 = (String) hashMap3.get("translation_all");
                    str6 = str3;
                    if (str7 != null) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str7);
                        spannableStringBuilder2.append((CharSequence) "\n\n");
                        spannableStringBuilder2.append((CharSequence) this.B1);
                        spannableStringBuilder2.setSpan(new hq4(ctb.p7, null), 0, str7.length(), 33);
                        hashMap2.put("translation_all", "");
                        str6 = spannableStringBuilder2;
                    }
                }
                this.p0.setText(str6);
                this.d0.addView(this.p0, uxe.o(-1, -2));
            }
        } else {
            j = 0;
            this.actionBar.setTitle(ve6.M0(2131747321, null));
        }
        mi5 mi5Var4 = new mi5(context);
        this.k0 = mi5Var4;
        mi5Var4.setText(ve6.M0(2131747320, null));
        aub.h(ctb.d6, null, this.k0);
        this.d0.addView(this.k0, uxe.o(-1, -2));
        this.Z = new EditTextBoldCursor[6];
        int i4 = 0;
        while (true) {
            byte b2 = 4;
            if (i4 >= 6) {
                break;
            }
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            this.Z[i4] = editTextBoldCursor;
            j48 j48Var = new j48(context, editTextBoldCursor, b);
            j48Var.setWillNotDraw(false);
            this.d0.addView(j48Var, uxe.o(-1, -2));
            int i5 = ctb.d6;
            aub.h(i5, null, j48Var);
            if (i4 == 5) {
                View view = new View(context);
                this.T = view;
                aub.h(i5, null, view);
                this.d0.addView(this.T, uxe.o(-1, 6));
            }
            if (this.w0 && this.G != null) {
                j48Var.setVisibility(8);
                View view2 = this.T;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
            }
            this.Z[i4].setTag(Integer.valueOf(i4));
            this.Z[i4].setSupportRtlHint(true);
            this.Z[i4].setTextSize(1, 16.0f);
            aub.A(this.Z[i4], ctb.H6, null);
            aub.z(this.Z[i4], ctb.L6, null);
            this.Z[i4].setTransformHintToHeader(true);
            EditTextBoldCursor editTextBoldCursor2 = this.Z[i4];
            int i6 = ctb.G6;
            aub.X(editTextBoldCursor2, i6, null);
            this.Z[i4].setBackgroundDrawable(null);
            aub.v(this.Z[i4], i6, null);
            this.Z[i4].setCursorSize(gl.M(20.0f));
            this.Z[i4].setCursorWidth(1.5f);
            aub.F(this.Z[i4], ctb.k6, ctb.l6, ctb.p7, null);
            EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
            if (i4 == 5) {
                editTextBoldCursorArr[i4].setOnTouchListener(new c48(this, (byte) 2));
                this.Z[i4].setInputType(0);
                this.Z[i4].setFocusable(false);
            } else {
                editTextBoldCursorArr[i4].setInputType(16385);
                this.Z[i4].setImeOptions(268435461);
            }
            if (i4 == 0) {
                this.Z[i4].setHintText(ve6.M0(2131747179, null));
                str = "street_line1";
            } else if (i4 == 1) {
                this.Z[i4].setHintText(ve6.M0(2131747178, null));
                str = "street_line2";
            } else if (i4 == 2) {
                this.Z[i4].setHintText(ve6.M0(2131747199, null));
                str = "post_code";
            } else if (i4 == 3) {
                this.Z[i4].setHintText(ve6.M0(2131747314, null));
                str = "city";
            } else if (i4 == 4) {
                this.Z[i4].setHintText(ve6.M0(2131747180, null));
                str = "state";
            } else if (i4 == 5) {
                this.Z[i4].setHintText(ve6.M0(2131747313, null));
                str = "country_code";
            } else {
                i4++;
            }
            L1(this.t1, this.Z[i4], str);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.Z;
            if (i4 == 2) {
                editTextBoldCursorArr2[i4].addTextChangedListener(new k48(this, editTextBoldCursor, str));
                this.Z[i4].setFilters(new InputFilter[]{new InputFilter.LengthFilter(10)});
            } else {
                editTextBoldCursorArr2[i4].addTextChangedListener(new l48(this, editTextBoldCursor, str, b));
            }
            EditTextBoldCursor editTextBoldCursor3 = this.Z[i4];
            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
            this.Z[i4].setPadding(0, 0, 0, 0);
            this.Z[i4].setGravity((ve6.a0 ? 5 : 3) | 16);
            j48Var.addView(this.Z[i4], uxe.d(-1, 64.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
            this.Z[i4].setOnEditorActionListener(new z38(this, b2));
            i4++;
        }
        oha ohaVar = new oha(context, (mm9) null);
        this.m0 = ohaVar;
        this.d0.addView(ohaVar, uxe.o(-1, -2));
        if (this.w0 && this.G != null) {
            this.k0.setVisibility(8);
            this.m0.setVisibility(8);
        }
        long j2 = this.c;
        TLRPC.TL_secureValue tL_secureValue = this.J;
        if (((j2 == j && this.G != null) || this.I == null || this.w0) && tL_secureValue == null) {
            oha ohaVar2 = this.m0;
            int i7 = ctb.b7;
            aub.Z(ohaVar2, context, R.drawable.greydivider_bottom, i7);
            if (this.w0 && this.G != null) {
                aub.Z(this.o0, context, R.drawable.greydivider_bottom, i7);
            }
        } else {
            if (tL_secureValue != null) {
                J0(tL_secureValue.files);
                L0(tL_secureValue.translation);
            }
            oha ohaVar3 = this.m0;
            int i8 = ctb.b7;
            aub.Z(ohaVar3, context, R.drawable.greydivider, i8);
            trb trbVar3 = new trb(context);
            aub.X(trbVar3.getTextView(), ctb.p7, null);
            rf0 L03 = ctb.L0(true);
            wtb M5 = aub.M(ctb.d6);
            wtb M6 = aub.M(ctb.i6);
            trbVar3.setBackground(L03);
            aub.j(trbVar3, L03, M5, M6, null);
            if (this.G == null) {
                trbVar3.b(ve6.M0(2131747306, null), false);
            } else {
                trbVar3.b(ve6.M0(2131747311, null), false);
            }
            this.d0.addView(trbVar3, uxe.o(-1, -2));
            trbVar3.setOnClickListener(new b48(this, (byte) 9));
            oha ohaVar4 = new oha(context, (mm9) null);
            this.m0 = ohaVar4;
            aub.Z(ohaVar4, context, R.drawable.greydivider_bottom, i8);
            this.d0.addView(this.m0, uxe.o(-1, -2));
        }
        V1(0);
        V1(4);
    }

    public final void T1() {
        boolean isEmpty = this.E.values.isEmpty();
        LinearLayout linearLayout = this.B0;
        if (isEmpty) {
            linearLayout.setVisibility(0);
            this.m0.setVisibility(8);
            this.k0.setVisibility(8);
            this.y0.setVisibility(8);
            this.z0.setVisibility(8);
            this.A0.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(8);
        this.m0.setVisibility(0);
        this.k0.setVisibility(0);
        this.z0.setVisibility(0);
        this.A0.setVisibility(0);
        if (l1(TLRPC.TL_secureValueTypePhone.class) || l1(TLRPC.TL_secureValueTypeEmail.class) || l1(TLRPC.TL_secureValueTypePersonalDetails.class) || l1(TLRPC.TL_secureValueTypePassport.class) || l1(TLRPC.TL_secureValueTypeInternalPassport.class) || l1(TLRPC.TL_secureValueTypeIdentityCard.class) || l1(TLRPC.TL_secureValueTypeDriverLicense.class) || l1(TLRPC.TL_secureValueTypeAddress.class) || l1(TLRPC.TL_secureValueTypeUtilityBill.class) || l1(TLRPC.TL_secureValueTypePassportRegistration.class) || l1(TLRPC.TL_secureValueTypeTemporaryRegistration.class) || l1(TLRPC.TL_secureValueTypeBankStatement.class) || l1(TLRPC.TL_secureValueTypeRentalAgreement.class)) {
            this.y0.setVisibility(0);
        } else {
            this.y0.setVisibility(8);
        }
    }

    public final void U0() {
        if (getParentActivity() == null || this.S0 != null) {
            return;
        }
        j22 j22Var = new j22(getParentActivity(), this, false, false);
        this.S0 = j22Var;
        j22Var.d3 = new mi4((Object) this, (byte) 22);
    }

    public final void U1() {
        ImageView imageView = this.J0;
        if (imageView != null) {
            TL_account.Password password = this.K;
            if (password == null || this.O0 != 0) {
                imageView.setVisibility(8);
                this.K0.setVisibility(8);
                this.L0.setVisibility(8);
                this.M0.setVisibility(8);
                this.a0[0].setVisibility(8);
                this.M.setVisibility(8);
                this.N0.setVisibility(8);
                this.I0.setVisibility(8);
                this.H0.setVisibility(8);
                this.G0.setVisibility(0);
                return;
            }
            boolean z = password.has_password;
            lqb lqbVar = this.H0;
            if (!z) {
                lqbVar.setVisibility(0);
                this.J0.setVisibility(0);
                this.K0.setVisibility(0);
                this.L0.setVisibility(0);
                this.M0.setVisibility(8);
                this.a0[0].setVisibility(8);
                this.M.setVisibility(8);
                this.N0.setVisibility(8);
                this.I0.setVisibility(8);
                this.H0.setLayoutParams(uxe.k(0.0f, 25.0f, 0.0f, 0.0f, -1, -2));
                this.G0.setVisibility(8);
                return;
            }
            lqbVar.setVisibility(0);
            this.J0.setVisibility(8);
            this.K0.setVisibility(8);
            this.L0.setVisibility(8);
            this.G0.setVisibility(8);
            this.M0.setVisibility(0);
            this.a0[0].setVisibility(0);
            this.M.setVisibility(0);
            this.N0.setVisibility(0);
            this.I0.setVisibility(0);
            this.H0.setLayoutParams(uxe.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
            if (this.Z != null) {
                TL_account.Password password2 = this.K;
                if (password2 == null || TextUtils.isEmpty(password2.hint)) {
                    this.Z[0].setHint(ve6.M0(2131748472, null));
                } else {
                    this.Z[0].setHint(this.K.hint);
                }
            }
        }
    }

    public final void V0() {
        boolean[] zArr = {true};
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ve6.M0(2131747550, null), new xp6(this, zArr, (byte) 12));
        alertDialog$Builder.g(ve6.M0(2131752562, null), null);
        String M0 = ve6.M0(R.string.AppName, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        boolean z = this.w0;
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.F;
        if (z && this.G == null && (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypeAddress)) {
            hdVar.U = ve6.M0(2131747312, null);
        } else if (z && this.G == null && (tL_secureRequiredType.type instanceof TLRPC.TL_secureValueTypePersonalDetails)) {
            hdVar.U = ve6.M0(2131747305, null);
        } else {
            hdVar.U = ve6.M0(2131747309, null);
        }
        if (!this.w0 && this.G != null) {
            FrameLayout frameLayout = new FrameLayout(getParentActivity());
            vh2 vh2Var = new vh2(getParentActivity(), 1);
            rf0 L0 = ctb.L0(false);
            wtb M = aub.M(ctb.i6);
            vh2Var.setBackground(L0);
            aub.j(vh2Var, L0, null, M, null);
            TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                vh2Var.e(ve6.M0(2131747310, null), "", true, false, false);
            } else if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                vh2Var.e(ve6.M0(2131747308, null), "", true, false, false);
            }
            vh2Var.setPadding(ve6.a0 ? gl.M(16.0f) : gl.M(8.0f), 0, ve6.a0 ? gl.M(8.0f) : gl.M(16.0f), 0);
            frameLayout.addView(vh2Var, uxe.e(-1, 48, 51));
            vh2Var.setOnClickListener(new ce(zArr, (byte) 11));
            alertDialog$Builder.n(frameLayout);
        }
        showDialog(hdVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0072, code lost:
    
        if ((r1 instanceof org.telegram.tgnet.TLRPC.TL_secureValueTypeDriverLicense) == false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V1(int i) {
        TLRPC.SecureValueType secureValueType;
        boolean z = true;
        if (i == 0) {
            if (this.S != null) {
                int size = this.j1.size();
                trb trbVar = this.S;
                if (size >= 1) {
                    trbVar.b(ve6.M0(2131747172, null), false);
                    return;
                } else {
                    trbVar.b(ve6.M0(2131747171, null), false);
                    return;
                }
            }
            return;
        }
        if (i == 1) {
            gqb gqbVar = this.X;
            if (gqbVar != null) {
                gqbVar.setVisibility(this.k1 != null ? 8 : 0);
                return;
            }
            return;
        }
        if (i == 4) {
            if (this.Y != null) {
                int size2 = this.l1.size();
                trb trbVar2 = this.Y;
                if (size2 >= 1) {
                    trbVar2.b(ve6.M0(2131747172, null), false);
                    return;
                } else {
                    trbVar2.b(ve6.M0(2131747171, null), false);
                    return;
                }
            }
            return;
        }
        if (i != 2) {
            if (i != 3 || this.W == null) {
                return;
            }
            TLRPC.SecureValueType secureValueType2 = this.G.type;
            if ((secureValueType2 instanceof TLRPC.TL_secureValueTypeIdentityCard) || (secureValueType2 instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                this.g0.setVisibility(0);
                this.W.setVisibility(this.n1 != null ? 8 : 0);
                return;
            } else {
                this.g0.setVisibility(8);
                this.W.setVisibility(8);
                return;
            }
        }
        gqb gqbVar2 = this.V;
        if (gqbVar2 != null) {
            TLRPC.TL_secureRequiredType tL_secureRequiredType = this.G;
            if (tL_secureRequiredType != null) {
                if (!tL_secureRequiredType.selfie_required) {
                    TLRPC.SecureValueType secureValueType3 = tL_secureRequiredType.type;
                    if (!(secureValueType3 instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                    }
                }
                secureValueType = tL_secureRequiredType.type;
                if (!(secureValueType instanceof TLRPC.TL_secureValueTypePassport) || (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                    gqbVar2.a(ve6.M0(2131747229, null), ve6.M0(2131747228, null), z);
                } else {
                    gqbVar2.a(ve6.M0(2131747287, null), ve6.M0(2131747286, null), z);
                }
                this.V.setVisibility(this.m1 != null ? 8 : 0);
            }
            z = false;
            secureValueType = tL_secureRequiredType.type;
            if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
            }
            gqbVar2.a(ve6.M0(2131747229, null), ve6.M0(2131747228, null), z);
            this.V.setVisibility(this.m1 != null ? 8 : 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x05a3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x05d1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x05d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W0(Context context) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        this.Z0 = new HashMap();
        byte b = 2;
        byte b2 = 1;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.Z0.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        lqb lqbVar = new lqb(context);
        this.q0 = lqbVar;
        int i2 = ctb.b7;
        aub.Z(lqbVar, context, R.drawable.greydivider_top, i2);
        byte b3 = 0;
        this.q0.setPadding(0, gl.M(7.0f), 0, 0);
        int i3 = -1;
        this.d0.addView(this.q0, uxe.o(-1, -2));
        S0(true);
        TLRPC.TL_secureRequiredType tL_secureRequiredType = this.G;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2 = this.F;
        byte b4 = 3;
        ysb ysbVar = null;
        if (tL_secureRequiredType != null) {
            mi5 mi5Var = new mi5(context);
            this.k0 = mi5Var;
            if (this.w0) {
                mi5Var.setText(ve6.M0(2131747295, null));
            } else {
                mi5Var.setText(ve6.M0(2131747194, null));
            }
            mi5 mi5Var2 = this.k0;
            i = ctb.d6;
            aub.h(i, null, mi5Var2);
            this.d0.addView(this.k0, uxe.o(-1, -2));
            LinearLayout linearLayout = new LinearLayout(context);
            this.f0 = linearLayout;
            linearLayout.setOrientation(1);
            this.d0.addView(this.f0, uxe.o(-1, -2));
            gqb gqbVar = new gqb(context);
            this.V = gqbVar;
            rf0 L0 = ctb.L0(true);
            wtb M = aub.M(i);
            int i4 = ctb.i6;
            wtb M2 = aub.M(i4);
            gqbVar.setBackground(L0);
            aub.j(gqbVar, L0, M, M2, null);
            this.d0.addView(this.V, uxe.o(-1, -2));
            this.V.setOnClickListener(new b48(this, b3));
            LinearLayout linearLayout2 = new LinearLayout(context);
            this.g0 = linearLayout2;
            linearLayout2.setOrientation(1);
            this.d0.addView(this.g0, uxe.o(-1, -2));
            boolean z = this.G.selfie_required;
            gqb gqbVar2 = new gqb(context);
            this.W = gqbVar2;
            rf0 L02 = ctb.L0(true);
            wtb M3 = aub.M(i);
            wtb M4 = aub.M(i4);
            gqbVar2.setBackground(L02);
            aub.j(gqbVar2, L02, M3, M4, null);
            this.W.a(ve6.M0(2131747191, null), ve6.M0(2131747190, null), z);
            this.d0.addView(this.W, uxe.o(-1, -2));
            this.W.setOnClickListener(new b48(this, b));
            if (this.G.selfie_required) {
                LinearLayout linearLayout3 = new LinearLayout(context);
                this.h0 = linearLayout3;
                linearLayout3.setOrientation(1);
                this.d0.addView(this.h0, uxe.o(-1, -2));
                gqb gqbVar3 = new gqb(context);
                this.X = gqbVar3;
                rf0 L03 = ctb.L0(true);
                wtb M5 = aub.M(i);
                wtb M6 = aub.M(i4);
                gqbVar3.setBackground(L03);
                aub.j(gqbVar3, L03, M5, M6, null);
                this.X.a(ve6.M0(2131747182, null), ve6.M0(2131747181, null), tL_secureRequiredType2.translation_required);
                this.d0.addView(this.X, uxe.o(-1, -2));
                this.X.setOnClickListener(new b48(this, b4));
            }
            lqb lqbVar2 = new lqb(context);
            this.o0 = lqbVar2;
            aub.Z(lqbVar2, context, R.drawable.greydivider, i2);
            this.o0.setText(ve6.M0(2131747208, null));
            this.d0.addView(this.o0, uxe.o(-1, -2));
            if (this.G.translation_required) {
                mi5 mi5Var3 = new mi5(context);
                this.k0 = mi5Var3;
                mi5Var3.setText(ve6.M0(2131747174, null));
                aub.h(i, null, this.k0);
                this.d0.addView(this.k0, uxe.o(-1, -2));
                LinearLayout linearLayout4 = new LinearLayout(context);
                this.i0 = linearLayout4;
                linearLayout4.setOrientation(1);
                this.d0.addView(this.i0, uxe.o(-1, -2));
                trb trbVar = new trb(context);
                this.Y = trbVar;
                rf0 L04 = ctb.L0(true);
                wtb M7 = aub.M(i);
                wtb M8 = aub.M(i4);
                trbVar.setBackground(L04);
                aub.j(trbVar, L04, M7, M8, null);
                this.d0.addView(this.Y, uxe.o(-1, -2));
                this.Y.setOnClickListener(new b48(this, (byte) 4));
                lqb lqbVar3 = new lqb(context);
                this.p0 = lqbVar3;
                aub.Z(lqbVar3, context, R.drawable.greydivider, i2);
                if (this.c != 0) {
                    String M0 = ve6.M0(2131747322, null);
                    this.B1 = M0;
                    str4 = M0;
                } else {
                    TLRPC.SecureValueType secureValueType = this.G.type;
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePassport) {
                        String M02 = ve6.M0(2131747332, null);
                        this.B1 = M02;
                        str4 = M02;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                        String M03 = ve6.M0(2131747335, null);
                        this.B1 = M03;
                        str4 = M03;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                        String M04 = ve6.M0(2131747337, null);
                        this.B1 = M04;
                        str4 = M04;
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                        String M05 = ve6.M0(2131747338, null);
                        this.B1 = M05;
                        str4 = M05;
                    } else {
                        this.B1 = "";
                        str4 = "";
                    }
                }
                HashMap hashMap = this.y1;
                String str5 = str4;
                if (hashMap != null) {
                    String str6 = (String) hashMap.get("translation_all");
                    str5 = str4;
                    if (str6 != null) {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str6);
                        spannableStringBuilder.append((CharSequence) "\n\n");
                        spannableStringBuilder.append((CharSequence) this.B1);
                        spannableStringBuilder.setSpan(new hq4(ctb.p7, null), 0, str6.length(), 33);
                        this.z1.put("translation_all", "");
                        str5 = spannableStringBuilder;
                    }
                }
                this.p0.setText(str5);
                this.d0.addView(this.p0, uxe.o(-1, -2));
            }
        } else {
            trb trbVar2 = new trb(context);
            this.s0 = trbVar2;
            rf0 L05 = ctb.L0(true);
            i = ctb.d6;
            wtb M9 = aub.M(i);
            wtb M10 = aub.M(ctb.i6);
            trbVar2.setBackground(L05);
            aub.j(trbVar2, L05, M9, M10, null);
            this.s0.b(ve6.M0(2131747189, null), false);
            this.d0.addView(this.s0, uxe.o(-1, -2));
            this.s0.setOnClickListener(new b48(this, (byte) 5));
            lqb lqbVar4 = new lqb(context);
            this.o0 = lqbVar4;
            aub.Z(lqbVar4, context, R.drawable.greydivider, i2);
            this.o0.setText(ve6.M0(2131747188, null));
            this.d0.addView(this.o0, uxe.o(-1, -2));
        }
        mi5 mi5Var4 = new mi5(context);
        this.k0 = mi5Var4;
        if (this.w0) {
            mi5Var4.setText(ve6.M0(2131747297, null));
        } else {
            mi5Var4.setText(ve6.M0(2131747211, null));
        }
        aub.h(i, null, this.k0);
        this.d0.addView(this.k0, uxe.o(-1, -2));
        int i5 = 7;
        int i6 = this.G != null ? 9 : 7;
        this.Z = new EditTextBoldCursor[i6];
        int i7 = 0;
        while (true) {
            byte b5 = 6;
            HashMap hashMap2 = this.t1;
            if (i7 >= i6) {
                oha ohaVar = new oha(context, (mm9) null);
                this.n0 = ohaVar;
                this.d0.addView(ohaVar, uxe.o(-1, -2));
                mi5 mi5Var5 = new mi5(context);
                this.k0 = mi5Var5;
                aub.h(ctb.d6, null, mi5Var5);
                this.d0.addView(this.k0, uxe.o(-1, -2));
                this.b0 = new EditTextBoldCursor[3];
                int i8 = 0;
                for (int i9 = 3; i8 < i9; i9 = 3) {
                    EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
                    this.b0[i8] = editTextBoldCursor;
                    j48 j48Var = new j48(context, editTextBoldCursor, (byte) 2);
                    j48Var.setWillNotDraw(false);
                    this.d0.addView(j48Var, uxe.o(-1, 64));
                    int i10 = ctb.d6;
                    aub.h(i10, null, j48Var);
                    if (i8 == 2) {
                        View view = new View(context);
                        this.U = view;
                        aub.h(i10, null, view);
                        this.d0.addView(this.U, uxe.o(-1, 6));
                    }
                    this.b0[i8].setTag(Integer.valueOf(i8));
                    this.b0[i8].setSupportRtlHint(true);
                    this.b0[i8].setTextSize(1, 16.0f);
                    aub.A(this.b0[i8], ctb.H6, null);
                    EditTextBoldCursor editTextBoldCursor2 = this.b0[i8];
                    int i11 = ctb.G6;
                    aub.X(editTextBoldCursor2, i11, null);
                    aub.z(this.b0[i8], ctb.L6, null);
                    this.b0[i8].setTransformHintToHeader(true);
                    this.b0[i8].setBackgroundDrawable(null);
                    aub.v(this.b0[i8], i11, null);
                    this.b0[i8].setCursorSize(gl.M(20.0f));
                    this.b0[i8].setCursorWidth(1.5f);
                    aub.F(this.b0[i8], ctb.k6, ctb.l6, ctb.p7, null);
                    this.b0[i8].setInputType(16385);
                    this.b0[i8].setImeOptions(268435461);
                    if (i8 == 0) {
                        str = "first_name_native";
                    } else if (i8 == 1) {
                        str = "middle_name_native";
                    } else if (i8 == 2) {
                        str = "last_name_native";
                    } else {
                        i8++;
                    }
                    L1(hashMap2, this.b0[i8], str);
                    EditTextBoldCursor editTextBoldCursor3 = this.b0[i8];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    byte b6 = 2;
                    if (i8 == 0 || i8 == 2 || i8 == 1) {
                        this.b0[i8].addTextChangedListener(new l48(this, editTextBoldCursor, str, b6));
                    }
                    this.b0[i8].setPadding(0, 0, 0, 0);
                    this.b0[i8].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var.addView(this.b0[i8], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.b0[i8].setOnEditorActionListener(new z38(this, (byte) 2));
                    i8++;
                }
                lqb lqbVar5 = new lqb(context);
                this.r0 = lqbVar5;
                this.d0.addView(lqbVar5, uxe.o(-1, -2));
                long j = this.c;
                TLRPC.TL_secureValue tL_secureValue = this.J;
                if (((j == 0 && this.G != null) || this.I == null || this.w0) && tL_secureValue == null) {
                    aub.Z(this.r0, context, R.drawable.greydivider_bottom, ctb.b7);
                } else {
                    if (tL_secureValue != null) {
                        J0(tL_secureValue.files);
                        TLRPC.SecureFile secureFile = tL_secureValue.front_side;
                        if (secureFile instanceof TLRPC.TL_secureFile) {
                            I0((TLRPC.TL_secureFile) secureFile, 2);
                        }
                        TLRPC.SecureFile secureFile2 = tL_secureValue.reverse_side;
                        if (secureFile2 instanceof TLRPC.TL_secureFile) {
                            I0((TLRPC.TL_secureFile) secureFile2, 3);
                        }
                        TLRPC.SecureFile secureFile3 = tL_secureValue.selfie;
                        if (secureFile3 instanceof TLRPC.TL_secureFile) {
                            I0((TLRPC.TL_secureFile) secureFile3, 1);
                        }
                        L0(tL_secureValue.translation);
                    }
                    trb trbVar3 = new trb(context);
                    aub.X(trbVar3.getTextView(), ctb.p7, null);
                    rf0 L06 = ctb.L0(true);
                    wtb M11 = aub.M(ctb.d6);
                    wtb M12 = aub.M(ctb.i6);
                    trbVar3.setBackground(L06);
                    aub.j(trbVar3, L06, M11, M12, null);
                    if (this.G == null) {
                        trbVar3.b(ve6.M0(2131747306, null), false);
                    } else {
                        trbVar3.b(ve6.M0(2131747311, null), false);
                    }
                    this.d0.addView(trbVar3, uxe.o(-1, -2));
                    trbVar3.setOnClickListener(new b48(this, b2));
                    lqb lqbVar6 = this.r0;
                    int i12 = ctb.b7;
                    aub.Z(lqbVar6, context, R.drawable.greydivider, i12);
                    oha ohaVar2 = new oha(context, (mm9) null);
                    this.m0 = ohaVar2;
                    aub.Z(ohaVar2, context, R.drawable.greydivider_bottom, i12);
                    this.d0.addView(this.m0, uxe.o(-1, -2));
                }
                S1();
                Q0(false);
                return;
            }
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            this.Z[i7] = editTextBoldCursor4;
            j48 j48Var2 = new j48(context, editTextBoldCursor4, b2);
            j48Var2.setWillNotDraw(false);
            this.d0.addView(j48Var2, uxe.o(i3, 64));
            int i13 = ctb.d6;
            aub.h(i13, ysbVar, j48Var2);
            if (i7 == i6 - 1) {
                View view2 = new View(context);
                this.T = view2;
                aub.h(i13, ysbVar, view2);
                this.d0.addView(this.T, uxe.o(i3, 6));
            }
            if (this.w0 && this.G != null && i7 < i5) {
                j48Var2.setVisibility(8);
                View view3 = this.T;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
            }
            this.Z[i7].setTag(Integer.valueOf(i7));
            this.Z[i7].setSupportRtlHint(true);
            this.Z[i7].setTextSize(1, 16.0f);
            aub.A(this.Z[i7], ctb.H6, null);
            EditTextBoldCursor editTextBoldCursor5 = this.Z[i7];
            int i14 = ctb.G6;
            aub.X(editTextBoldCursor5, i14, null);
            aub.z(this.Z[i7], ctb.L6, null);
            this.Z[i7].setTransformHintToHeader(true);
            this.Z[i7].setBackgroundDrawable(null);
            aub.v(this.Z[i7], i14, null);
            this.Z[i7].setCursorSize(gl.M(20.0f));
            this.Z[i7].setCursorWidth(1.5f);
            aub.F(this.Z[i7], ctb.k6, ctb.l6, ctb.p7, null);
            if (i7 == 5 || i7 == 6) {
                this.Z[i7].setOnTouchListener(new c48(this, (byte) 0));
                this.Z[i7].setInputType(0);
            } else if (i7 == 3 || i7 == 8) {
                this.Z[i7].setOnTouchListener(new f8(this, context, b5));
                this.Z[i7].setInputType(0);
                this.Z[i7].setFocusable(false);
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
                if (i7 == 4) {
                    editTextBoldCursorArr[i7].setOnTouchListener(new c48(this, b2));
                    this.Z[i7].setInputType(0);
                    this.Z[i7].setFocusable(false);
                } else {
                    editTextBoldCursorArr[i7].setInputType(16385);
                    this.Z[i7].setImeOptions(268435461);
                }
            }
            HashMap hashMap3 = this.u1;
            switch (i7) {
                case 0:
                    boolean z2 = tL_secureRequiredType2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr2 = this.Z;
                    if (z2) {
                        editTextBoldCursorArr2[i7].setHintText(ve6.M0(2131747220, null));
                    } else {
                        editTextBoldCursorArr2[i7].setHintText(ve6.M0(2131747223, null));
                    }
                    str2 = "first_name";
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6 = this.Z[i7];
                    editTextBoldCursor6.setSelection(editTextBoldCursor6.length());
                    if (i7 != 0 || i7 == 2 || i7 == 1) {
                        this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    } else {
                        this.Z[i7].addTextChangedListener(new m48(this, editTextBoldCursor4, str2, hashMap2));
                    }
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
                case 1:
                    boolean z3 = tL_secureRequiredType2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr3 = this.Z;
                    if (z3) {
                        editTextBoldCursorArr3[i7].setHintText(ve6.M0(2131747224, null));
                    } else {
                        editTextBoldCursorArr3[i7].setHintText(ve6.M0(2131747226, null));
                    }
                    str2 = "middle_name";
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62 = this.Z[i7];
                    editTextBoldCursor62.setSelection(editTextBoldCursor62.length());
                    if (i7 != 0) {
                        break;
                    }
                    this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
                case 2:
                    boolean z4 = tL_secureRequiredType2.native_names;
                    EditTextBoldCursor[] editTextBoldCursorArr4 = this.Z;
                    if (z4) {
                        editTextBoldCursorArr4[i7].setHintText(ve6.M0(2131747175, null));
                    } else {
                        editTextBoldCursorArr4[i7].setHintText(ve6.M0(2131747177, null));
                    }
                    str2 = "last_name";
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622 = this.Z[i7];
                    editTextBoldCursor622.setSelection(editTextBoldCursor622.length());
                    if (i7 != 0) {
                    }
                    this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
                case 3:
                    this.Z[i7].setHintText(ve6.M0(2131747316, null));
                    str2 = "birth_date";
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222 = this.Z[i7];
                    editTextBoldCursor6222.setSelection(editTextBoldCursor6222.length());
                    if (i7 != 0) {
                    }
                    this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
                case 4:
                    this.Z[i7].setHintText(ve6.M0(2131747285, null));
                    str2 = "gender";
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222 = this.Z[i7];
                    editTextBoldCursor62222.setSelection(editTextBoldCursor62222.length());
                    if (i7 != 0) {
                    }
                    this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
                case 5:
                    this.Z[i7].setHintText(ve6.M0(2131747315, null));
                    str2 = "country_code";
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222 = this.Z[i7];
                    editTextBoldCursor622222.setSelection(editTextBoldCursor622222.length());
                    if (i7 != 0) {
                    }
                    this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
                case 6:
                    this.Z[i7].setHintText(ve6.M0(2131747193, null));
                    str2 = "residence_country_code";
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor6222222 = this.Z[i7];
                    editTextBoldCursor6222222.setSelection(editTextBoldCursor6222222.length());
                    if (i7 != 0) {
                    }
                    this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
                case 7:
                    this.Z[i7].setHintText(ve6.M0(2131747296, null));
                    str3 = "document_no";
                    str2 = str3;
                    hashMap2 = hashMap3;
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor62222222 = this.Z[i7];
                    editTextBoldCursor62222222.setSelection(editTextBoldCursor62222222.length());
                    if (i7 != 0) {
                    }
                    this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
                case 8:
                    this.Z[i7].setHintText(ve6.M0(2131747289, null));
                    str3 = "expiry_date";
                    str2 = str3;
                    hashMap2 = hashMap3;
                    L1(hashMap2, this.Z[i7], str2);
                    EditTextBoldCursor editTextBoldCursor622222222 = this.Z[i7];
                    editTextBoldCursor622222222.setSelection(editTextBoldCursor622222222.length());
                    if (i7 != 0) {
                    }
                    this.Z[i7].addTextChangedListener(new l48(this, editTextBoldCursor4, str2, b2));
                    this.Z[i7].setPadding(0, 0, 0, 0);
                    this.Z[i7].setGravity((ve6.a0 ? 5 : 3) | 16);
                    j48Var2.addView(this.Z[i7], uxe.d(-1, -1.0f, 51, 21.0f, 0.0f, 21.0f, 0.0f));
                    this.Z[i7].setOnEditorActionListener(new z38(this, b2));
                    break;
            }
            i7++;
            i5 = 7;
            i3 = -1;
            ysbVar = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(Context context) {
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        ArrayList arrayList;
        boolean z;
        j58 j58Var = this;
        Context context2 = context;
        j58Var.actionBar.setTitle(ve6.M0(2131743882, null));
        j58Var.actionBar.x().a(1, R.drawable.msg_info);
        mi5 mi5Var = new mi5(context2);
        j58Var.k0 = mi5Var;
        mi5Var.setText(ve6.M0(2131747198, null));
        mi5 mi5Var2 = j58Var.k0;
        int i = ctb.d6;
        aub.h(i, null, mi5Var2);
        j58Var.d0.addView(j58Var.k0, uxe.o(-1, -2));
        oha ohaVar = new oha(context2, (mm9) null);
        j58Var.m0 = ohaVar;
        int i2 = ctb.b7;
        aub.Z(ohaVar, context2, R.drawable.greydivider, i2);
        j58Var.d0.addView(j58Var.m0, uxe.o(-1, -2));
        trb trbVar = new trb(context2);
        j58Var.y0 = trbVar;
        rf0 L0 = ctb.L0(true);
        wtb M = aub.M(i);
        int i3 = ctb.i6;
        wtb M2 = aub.M(i3);
        trbVar.setBackground(L0);
        aub.j(trbVar, L0, M, M2, null);
        j58Var.y0.b(ve6.M0(2131747215, null), true);
        j58Var.d0.addView(j58Var.y0, uxe.o(-1, -2));
        j58Var.y0.setOnClickListener(new b48(j58Var, (byte) 12));
        trb trbVar2 = new trb(context2);
        j58Var.z0 = trbVar2;
        aub.X(trbVar2.getTextView(), ctb.p7, null);
        aub.R(j58Var.z0, ctb.L0(true), aub.M(i), aub.M(i3), null);
        j58Var.z0.b(ve6.M0(2131743879, null), false);
        j58Var.d0.addView(j58Var.z0, uxe.o(-1, -2));
        j58Var.z0.setOnClickListener(new b48(j58Var, (byte) 13));
        oha ohaVar2 = new oha(context2, (mm9) null);
        j58Var.A0 = ohaVar2;
        aub.Z(ohaVar2, context2, R.drawable.greydivider_bottom, i2);
        j58Var.d0.addView(j58Var.A0, uxe.o(-1, -2));
        LinearLayout linearLayout = new LinearLayout(context2);
        j58Var.B0 = linearLayout;
        linearLayout.setOrientation(1);
        j58Var.B0.setGravity(17);
        aub.Z(j58Var.B0, context2, R.drawable.greydivider_bottom, i2);
        boolean P1 = gl.P1();
        LinearLayout linearLayout2 = j58Var.d0;
        LinearLayout linearLayout3 = j58Var.B0;
        if (P1) {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, gl.M(528.0f) - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        } else {
            linearLayout2.addView(linearLayout3, new LinearLayout.LayoutParams(-1, gl.q.y - org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()));
        }
        ImageView imageView = new ImageView(context2);
        j58Var.C0 = imageView;
        imageView.setImageResource(R.drawable.no_passport);
        aub.s(j58Var.C0, ctb.tj, null, PorterDuff.Mode.MULTIPLY);
        j58Var.B0.addView(j58Var.C0, uxe.o(-2, -2));
        TextView textView = new TextView(context2);
        j58Var.D0 = textView;
        int i4 = ctb.z6;
        aub.X(textView, i4, null);
        j58Var.D0.setGravity(17);
        j58Var.D0.setTextSize(1, 15.0f);
        j58Var.D0.setTypeface(gl.o());
        j58Var.D0.setText(ve6.M0(2131747216, null));
        TextView m = yo8.m(j58Var.B0, j58Var.D0, uxe.t(-2, -2, 17, 0, 16, 0, 0), context2);
        j58Var.E0 = m;
        aub.X(m, i4, null);
        j58Var.E0.setGravity(17);
        j58Var.E0.setTextSize(1, 14.0f);
        j58Var.E0.setPadding(gl.M(20.0f), 0, gl.M(20.0f), 0);
        j58Var.E0.setText(ve6.M0(2131747214, null));
        TextView m2 = yo8.m(j58Var.B0, j58Var.E0, uxe.t(-2, -2, 17, 0, 14, 0, 0), context2);
        j58Var.F0 = m2;
        int i5 = ctb.q6;
        aub.X(m2, i5, null);
        j58Var.F0.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(4.0f));
        aub.R(j58Var.F0, ctb.f0(yn2.o(ctb.w0(null, i5, false), 32), 7, -1), null, aub.g(i5, 32), null);
        j58Var.F0.setGravity(17);
        j58Var.F0.setTextSize(1, 15.0f);
        j58Var.F0.setTypeface(gl.o());
        j58Var.F0.setGravity(17);
        j58Var.F0.setText(ve6.M0(2131747215, null).toUpperCase());
        j58Var.B0.addView(j58Var.F0, uxe.t(-2, 30, 17, 0, 12, 0, 0));
        j58Var.F0.setOnClickListener(new b48(j58Var, (byte) 14));
        int size = j58Var.E.values.size();
        int i6 = 0;
        while (i6 < size) {
            TLRPC.TL_secureValue tL_secureValue = j58Var.E.values.get(i6);
            if (n1(tL_secureValue.type)) {
                arrayList = new ArrayList();
                TLRPC.TL_secureRequiredType tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType2.type = tL_secureValue.type;
                tL_secureRequiredType2.selfie_required = true;
                tL_secureRequiredType2.translation_required = true;
                arrayList.add(tL_secureRequiredType2);
                tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType.type = new TLRPC.TL_secureValueTypePersonalDetails();
            } else if (m1(tL_secureValue.type)) {
                arrayList = new ArrayList();
                TLRPC.TL_secureRequiredType tL_secureRequiredType3 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType3.type = tL_secureValue.type;
                tL_secureRequiredType3.translation_required = true;
                arrayList.add(tL_secureRequiredType3);
                tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType.type = new TLRPC.TL_secureValueTypeAddress();
            } else {
                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = new TLRPC.TL_secureRequiredType();
                tL_secureRequiredType4.type = tL_secureValue.type;
                tL_secureRequiredType = tL_secureRequiredType4;
                arrayList = null;
                z = false;
                j58Var.K0(context2, tL_secureRequiredType, arrayList, z, i6 != size + (-1));
                i6++;
                j58Var = this;
                context2 = context;
            }
            z = true;
            j58Var.K0(context2, tL_secureRequiredType, arrayList, z, i6 != size + (-1));
            i6++;
            j58Var = this;
            context2 = context;
        }
        T1();
    }

    public final void Y0(Context context) {
        String str;
        String str2;
        TelephonyManager telephonyManager;
        ViewGroup frameLayout;
        this.actionBar.setTitle(ve6.M0(2131747207, null));
        this.Z0 = new HashMap();
        byte b = 3;
        byte b2 = 1;
        byte b3 = 0;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(";");
                this.V0.add(0, split[2]);
                this.W0.put(split[2], split[0]);
                this.X0.put(split[0], split[2]);
                if (split.length > 3) {
                    this.Y0.put(split[0], split[3]);
                }
                this.Z0.put(split[1], split[2]);
            }
            bufferedReader.close();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        Collections.sort(this.V0, new sa((byte) 9));
        String str3 = bgc.h(this.currentAccount).f().phone;
        trb trbVar = new trb(context);
        aub.X(trbVar.getTextView(), ctb.q6, null);
        rf0 L0 = ctb.L0(true);
        int i = ctb.d6;
        wtb M = aub.M(i);
        wtb M2 = aub.M(ctb.i6);
        trbVar.setBackground(L0);
        aub.j(trbVar, L0, M, M2, null);
        trbVar.b(ve6.a0("PassportPhoneUseSame", null, 2131747203, ob8.f().e("+" + str3)), false);
        this.d0.addView(trbVar, uxe.o(-1, -2));
        trbVar.setOnClickListener(new b48(this, (byte) 16));
        lqb lqbVar = new lqb(context);
        this.o0 = lqbVar;
        aub.Z(lqbVar, context, R.drawable.greydivider_bottom, ctb.b7);
        this.o0.setText(ve6.M0(2131747201, null));
        this.d0.addView(this.o0, uxe.o(-1, -2));
        mi5 mi5Var = new mi5(context);
        this.k0 = mi5Var;
        mi5Var.setText(ve6.M0(2131747204, null));
        aub.h(i, null, this.k0);
        this.d0.addView(this.k0, uxe.o(-1, -2));
        this.Z = new EditTextBoldCursor[3];
        for (int i2 = 0; i2 < 3; i2++) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
            if (i2 == 2) {
                editTextBoldCursorArr[i2] = new gj5(context);
            } else {
                editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
            }
            if (i2 == 1) {
                frameLayout = mm9.i(context, 0);
                this.d0.addView(frameLayout, uxe.o(-1, 50));
                aub.h(ctb.d6, null, frameLayout);
            } else if (i2 == 2) {
                frameLayout = (ViewGroup) this.Z[1].getParent();
            } else {
                frameLayout = new FrameLayout(context);
                this.d0.addView(frameLayout, uxe.o(-1, 50));
                aub.h(ctb.d6, null, frameLayout);
            }
            this.Z[i2].setTag(Integer.valueOf(i2));
            this.Z[i2].setTextSize(1, 16.0f);
            aub.D(this.Z[i2], ctb.H6, null);
            EditTextBoldCursor editTextBoldCursor = this.Z[i2];
            int i3 = ctb.G6;
            aub.X(editTextBoldCursor, i3, null);
            this.Z[i2].setBackgroundDrawable(null);
            aub.v(this.Z[i2], i3, null);
            this.Z[i2].setCursorSize(gl.M(20.0f));
            this.Z[i2].setCursorWidth(1.5f);
            EditTextBoldCursor[] editTextBoldCursorArr2 = this.Z;
            if (i2 == 0) {
                editTextBoldCursorArr2[i2].setOnTouchListener(new c48(this, b));
                this.Z[i2].setText(ve6.M0(2131752091, null));
                this.Z[i2].setInputType(0);
                this.Z[i2].setFocusable(false);
            } else {
                editTextBoldCursorArr2[i2].setInputType(3);
                EditTextBoldCursor[] editTextBoldCursorArr3 = this.Z;
                if (i2 == 2) {
                    editTextBoldCursorArr3[i2].setImeOptions(268435462);
                } else {
                    editTextBoldCursorArr3[i2].setImeOptions(268435461);
                }
            }
            EditTextBoldCursor editTextBoldCursor2 = this.Z[i2];
            editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
            if (i2 == 1) {
                TextView textView = new TextView(context);
                this.x0 = textView;
                textView.setText("+");
                aub.X(this.x0, i3, null);
                this.x0.setTextSize(1, 16.0f);
                frameLayout.addView(this.x0, uxe.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                this.Z[i2].setPadding(gl.M(10.0f), 0, 0, 0);
                this.Z[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                this.Z[i2].setGravity(19);
                frameLayout.addView(this.Z[i2], uxe.k(0.0f, 12.0f, 16.0f, 6.0f, 55, -2));
                this.Z[i2].addTextChangedListener(new v48(this, b2));
            } else {
                EditTextBoldCursor[] editTextBoldCursorArr4 = this.Z;
                if (i2 == 2) {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, 0);
                    this.Z[i2].setGravity(19);
                    this.Z[i2].setHintText(null);
                    this.Z[i2].setHint(ve6.M0(2131747091, null));
                    frameLayout.addView(this.Z[i2], uxe.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                    this.Z[i2].addTextChangedListener(new cl2(this, b));
                } else {
                    editTextBoldCursorArr4[i2].setPadding(0, 0, 0, gl.M(6.0f));
                    this.Z[i2].setGravity(ve6.a0 ? 5 : 3);
                    frameLayout.addView(this.Z[i2], uxe.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                }
            }
            this.Z[i2].setOnEditorActionListener(new z38(this, b3));
            if (i2 == 2) {
                this.Z[i2].setOnKeyListener(new w6(this, (byte) 4));
            }
            if (i2 == 0) {
                View view = new View(context);
                this.l0.add(view);
                aub.h(ctb.d7, null, view);
                frameLayout.addView(view, new FrameLayout.LayoutParams(-1, 1, 83));
            }
        }
        try {
            telephonyManager = (TelephonyManager) a.b.getSystemService("phone");
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
        if (telephonyManager != null) {
            str = telephonyManager.getSimCountryIso().toUpperCase();
            if (str != null && (str2 = (String) this.Z0.get(str)) != null && this.V0.indexOf(str2) != -1) {
                this.Z[1].setText((CharSequence) this.W0.get(str2));
            }
            lqb lqbVar2 = new lqb(context);
            this.o0 = lqbVar2;
            aub.Z(lqbVar2, context, R.drawable.greydivider_bottom, ctb.b7);
            this.o0.setText(ve6.M0(2131747205, null));
            this.d0.addView(this.o0, uxe.o(-1, -2));
        }
        str = null;
        if (str != null) {
            this.Z[1].setText((CharSequence) this.W0.get(str2));
        }
        lqb lqbVar22 = new lqb(context);
        this.o0 = lqbVar22;
        aub.Z(lqbVar22, context, R.drawable.greydivider_bottom, ctb.b7);
        this.o0.setText(ve6.M0(2131747205, null));
        this.d0.addView(this.o0, uxe.o(-1, -2));
    }

    public final byte[] a1(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 32 || bArr2 == null || bArr2.length != 32) {
            return null;
        }
        byte[] bArr3 = new byte[32];
        System.arraycopy(this.f1, 0, bArr3, 0, 32);
        byte[] bArr4 = new byte[16];
        System.arraycopy(this.f1, 32, bArr4, 0, 16);
        byte[] bArr5 = new byte[32];
        System.arraycopy(this.d1, 0, bArr5, 0, 32);
        Utilities.b(bArr5, bArr3, bArr4, 0, 32, 0, 0);
        if (!R0(bArr5, null)) {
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

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.E7));
        hashSet.add(Integer.valueOf(ctb.D7));
        hashSet.add(Integer.valueOf(ctb.Di));
        hashSet.add(Integer.valueOf(ctb.I6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    public final void b1(final TLRPC.TL_secureRequiredType tL_secureRequiredType, final TLRPC.TL_secureRequiredType tL_secureRequiredType2, final ArrayList arrayList, final boolean z, final a48 a48Var, final d48 d48Var, final boolean z2) {
        if (tL_secureRequiredType == null) {
            return;
        }
        TL_account.deleteSecureValue deletesecurevalue = new TL_account.deleteSecureValue();
        if (!z2 || tL_secureRequiredType2 == null) {
            if (z) {
                deletesecurevalue.types.add(tL_secureRequiredType.type);
            }
            if (tL_secureRequiredType2 != null) {
                deletesecurevalue.types.add(tL_secureRequiredType2.type);
            }
        } else {
            deletesecurevalue.types.add(tL_secureRequiredType2.type);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deletesecurevalue, new RequestDelegate() { // from class: i48
            @Override // org.telegram.tgnet.RequestDelegate
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                gl.d3(new lc7(j58.this, tL_error, d48Var, z2, tL_secureRequiredType2, tL_secureRequiredType, z, arrayList, a48Var));
            }
        });
    }

    public final dn2 c1(byte[] bArr) {
        byte[] i1 = i1();
        int nextInt = Utilities.b.nextInt(nr7.l3) + 32;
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
        byte[] r = Utilities.r(i1, o);
        byte[] bArr4 = new byte[32];
        System.arraycopy(r, 0, bArr4, 0, 32);
        byte[] bArr5 = new byte[16];
        System.arraycopy(r, 32, bArr5, 0, 16);
        Utilities.b(bArr3, bArr4, bArr5, 0, length, 0, 1);
        byte[] bArr6 = new byte[32];
        System.arraycopy(this.f1, 0, bArr6, 0, 32);
        byte[] bArr7 = new byte[16];
        System.arraycopy(this.f1, 32, bArr7, 0, 16);
        byte[] bArr8 = new byte[32];
        System.arraycopy(this.d1, 0, bArr8, 0, 32);
        Utilities.b(bArr8, bArr6, bArr7, 0, 32, 0, 0);
        byte[] r2 = Utilities.r(bArr8, o);
        byte[] bArr9 = new byte[32];
        System.arraycopy(r2, 0, bArr9, 0, 32);
        byte[] bArr10 = new byte[16];
        System.arraycopy(r2, 32, bArr10, 0, 16);
        byte[] bArr11 = new byte[32];
        System.arraycopy(i1, 0, bArr11, 0, 32);
        Utilities.b(bArr11, bArr9, bArr10, 0, 32, 0, 1);
        dn2 dn2Var = new dn2((byte) 8, false);
        dn2Var.d = bArr3;
        dn2Var.b = bArr11;
        dn2Var.e = o;
        dn2Var.c = i1;
        dn2Var.f = new j3a(bArr4, bArr5);
        return dn2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0a49  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        int i2;
        String str;
        TLRPC.User user;
        ysb ysbVar;
        ArrayList arrayList;
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        ArrayList arrayList2;
        boolean z;
        ArrayList arrayList3;
        ArrayList arrayList4;
        TLRPC.User f;
        j22 j22Var;
        j58 j58Var = this;
        j58Var.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z2 = true;
        j58Var.actionBar.setAllowOverlayTitle(true);
        j58Var.actionBar.setActionBarMenuOnItemClick(new u48(j58Var));
        byte b = 4;
        int i3 = j58Var.b;
        if (i3 == 7) {
            xc xcVar = new xc(j58Var, context, r4);
            j58Var.c0 = xcVar;
            j58Var.fragmentView = xcVar;
            xcVar.setFillViewport(true);
            gl.v3(j58Var.c0, ctb.w0(null, ctb.s8, false));
        } else {
            FrameLayout frameLayout = new FrameLayout(context);
            j58Var.fragmentView = frameLayout;
            aub.h(ctb.a7, null, frameLayout);
            yj3 yj3Var = new yj3(context, b);
            j58Var.c0 = yj3Var;
            yj3Var.setFillViewport(true);
            gl.v3(j58Var.c0, ctb.w0(null, ctb.s8, false));
            frameLayout.addView(j58Var.c0, uxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, i3 == 0 ? 48.0f : 0.0f));
            LinearLayout linearLayout = new LinearLayout(context);
            j58Var.d0 = linearLayout;
            linearLayout.setOrientation(1);
            j58Var.c0.addView(j58Var.d0, new FrameLayout.LayoutParams(-1, -2));
        }
        if (i3 != 0 && i3 != 8) {
            j58Var.M = j58Var.actionBar.x().h(2, R.drawable.ic_ab_done, gl.M(56.0f), ve6.M0(2131751311, null));
            ay2 ay2Var = new ay2(context, 1);
            j58Var.O = ay2Var;
            ay2Var.setAlpha(0.0f);
            j58Var.O.setScaleX(0.1f);
            j58Var.O.setScaleY(0.1f);
            j58Var.O.setVisibility(4);
            j58Var.M.addView(j58Var.O, uxe.c(-1.0f, -1));
            if ((i3 == 1 || i3 == 2) && (j22Var = j58Var.S0) != null) {
                try {
                    if (j22Var.isShowing()) {
                        j58Var.S0.dismiss();
                    }
                } catch (Exception unused) {
                }
                j58Var.S0.C0();
                j58Var.S0 = null;
            }
        }
        String str2 = "PassportRequest";
        if (i3 == 5) {
            if (j58Var.E != null) {
                int i4 = 0;
                while (true) {
                    if (i4 >= j58Var.E.users.size()) {
                        f = null;
                        break;
                    }
                    f = j58Var.E.users.get(i4);
                    int i5 = i4;
                    if (f.id == j58Var.c) {
                        break;
                    }
                    i4 = i5 + 1;
                }
            } else {
                f = bgc.h(j58Var.currentAccount).f();
            }
            FrameLayout frameLayout2 = (FrameLayout) j58Var.fragmentView;
            j58Var.actionBar.setTitle(ve6.M0(2131743882, null));
            k44 k44Var = new k44(context, null);
            j58Var.G0 = k44Var;
            k44Var.b();
            frameLayout2.addView(j58Var.G0, uxe.c(-1.0f, -1));
            FrameLayout frameLayout3 = new FrameLayout(context);
            j58Var.M0 = frameLayout3;
            j58Var.d0.addView(frameLayout3, uxe.o(-1, 100));
            ne0 ne0Var = new ne0(context);
            ne0Var.setRoundRadius(gl.M(32.0f));
            j58Var.M0.addView(ne0Var, uxe.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
            ne0Var.g(f, new bc0(0, f));
            lqb lqbVar = new lqb(context);
            j58Var.H0 = lqbVar;
            lqbVar.getTextView().setGravity(1);
            long j = j58Var.c;
            lqb lqbVar2 = j58Var.H0;
            if (j == 0) {
                lqbVar2.setText(ve6.M0(2131747183, null));
            } else {
                lqbVar2.setText(gl.T2(ve6.a0("PassportRequest", null, 2131747197, ogc.k(f, true))));
            }
            ((FrameLayout.LayoutParams) j58Var.H0.getTextView().getLayoutParams()).gravity = 1;
            j58Var.d0.addView(j58Var.H0, uxe.d(-2, -2.0f, (ve6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
            ImageView imageView = new ImageView(context);
            j58Var.J0 = imageView;
            imageView.setImageResource(R.drawable.no_password);
            aub.s(j58Var.J0, ctb.Oe, null, PorterDuff.Mode.MULTIPLY);
            j58Var.d0.addView(j58Var.J0, uxe.t(-2, -2, 49, 0, 13, 0, 0));
            TextView textView = new TextView(context);
            j58Var.K0 = textView;
            textView.setTextSize(1, 14.0f);
            j58Var.K0.setGravity(1);
            j58Var.K0.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), gl.M(17.0f));
            aub.X(j58Var.K0, ctb.B6, null);
            j58Var.K0.setText(ve6.M0(2131743880, null));
            j58Var.d0.addView(j58Var.K0, uxe.d(-2, -2.0f, (ve6.a0 ? 5 : 3) | 48, 21.0f, 10.0f, 21.0f, 0.0f));
            TextView textView2 = new TextView(context);
            j58Var.L0 = textView2;
            aub.X(textView2, ctb.r6, null);
            j58Var.L0.setGravity(17);
            j58Var.L0.setTextSize(1, 16.0f);
            j58Var.L0.setTypeface(gl.o());
            j58Var.L0.setText(ve6.M0(2131743881, null));
            j58Var.d0.addView(j58Var.L0, uxe.d(-1, 24.0f, (ve6.a0 ? 5 : 3) | 48, 21.0f, 9.0f, 21.0f, 0.0f));
            j58Var.L0.setOnClickListener(new b48(j58Var, (byte) 10));
            j58Var.Z = new EditTextBoldCursor[1];
            j58Var.a0 = new ViewGroup[]{new FrameLayout(context)};
            j58Var.d0.addView(j58Var.a0[0], uxe.o(-1, 50));
            aub.h(ctb.d6, null, j58Var.a0[0]);
            j58Var.Z[0] = new EditTextBoldCursor(context);
            j58Var.Z[0].setTag(0);
            j58Var.Z[0].setTextSize(1, 16.0f);
            aub.D(j58Var.Z[0], ctb.H6, null);
            EditTextBoldCursor editTextBoldCursor = j58Var.Z[0];
            int i6 = ctb.G6;
            aub.X(editTextBoldCursor, i6, null);
            j58Var.Z[0].setBackgroundDrawable(null);
            aub.v(j58Var.Z[0], i6, null);
            j58Var.Z[0].setCursorSize(gl.M(20.0f));
            j58Var.Z[0].setCursorWidth(1.5f);
            j58Var.Z[0].setInputType(nr7.M1);
            j58Var.Z[0].setMaxLines(1);
            j58Var.Z[0].setLines(1);
            j58Var.Z[0].setSingleLine(true);
            j58Var.Z[0].setTransformationMethod(PasswordTransformationMethod.getInstance());
            j58Var.Z[0].setTypeface(Typeface.DEFAULT);
            j58Var.Z[0].setImeOptions(268435462);
            j58Var.Z[0].setPadding(0, 0, 0, gl.M(6.0f));
            j58Var.Z[0].setGravity(ve6.a0 ? 5 : 3);
            j58Var.a0[0].addView(j58Var.Z[0], uxe.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
            j58Var.Z[0].setOnEditorActionListener(new z38(j58Var, (byte) 5));
            j58Var.Z[0].setCustomSelectionActionModeCallback(new z28((byte) 2));
            lqb lqbVar3 = new lqb(context);
            j58Var.I0 = lqbVar3;
            aub.Z(lqbVar3, context, R.drawable.greydivider_bottom, ctb.b7);
            j58Var.I0.setText(ve6.a0("PassportRequestPasswordInfo", null, 2131747196, new Object[0]));
            j58Var.d0.addView(j58Var.I0, uxe.o(-1, -2));
            TextView textView3 = new TextView(context);
            j58Var.N0 = textView3;
            aub.X(textView3, ctb.q6, null);
            j58Var.N0.setTextSize(1, 14.0f);
            j58Var.N0.setText(ve6.M0(2131750543, null));
            j58Var.N0.setPadding(0, 0, 0, 0);
            j58Var.d0.addView(j58Var.N0, uxe.t(-2, 30, (ve6.a0 ? (byte) 5 : (byte) 3) | 48, 21, 0, 21, 0));
            j58Var.N0.setOnClickListener(new b48(j58Var, (byte) 11));
            j58Var.U1();
        } else if (i3 == 0) {
            if (j58Var.E != null) {
                int i7 = 0;
                while (i7 < j58Var.E.users.size()) {
                    TLRPC.User user2 = j58Var.E.users.get(i7);
                    str = str2;
                    if (user2.id == j58Var.c) {
                        user = user2;
                        break;
                    }
                    i7++;
                    str2 = str;
                }
            }
            str = str2;
            user = null;
            FrameLayout frameLayout4 = (FrameLayout) j58Var.fragmentView;
            j58Var.actionBar.setTitle(ve6.M0(2131743882, null));
            j58Var.actionBar.x().a(1, R.drawable.msg_info);
            if (user != null) {
                FrameLayout frameLayout5 = new FrameLayout(context);
                j58Var.d0.addView(frameLayout5, uxe.o(-1, 100));
                ne0 ne0Var2 = new ne0(context);
                ne0Var2.setRoundRadius(gl.M(32.0f));
                frameLayout5.addView(ne0Var2, uxe.d(64, 64.0f, 17, 0.0f, 8.0f, 0.0f, 0.0f));
                ne0Var2.g(user, new bc0(0, user));
                lqb lqbVar4 = new lqb(context);
                j58Var.o0 = lqbVar4;
                aub.Z(lqbVar4, context, R.drawable.greydivider_top, ctb.b7);
                j58Var.o0.setText(gl.T2(ve6.a0(str, null, 2131747197, ogc.k(user, true))));
                j58Var.o0.getTextView().setGravity(1);
                ((FrameLayout.LayoutParams) j58Var.o0.getTextView().getLayoutParams()).gravity = 1;
                j58Var.d0.addView(j58Var.o0, uxe.o(-1, -2));
            }
            mi5 mi5Var = new mi5(context);
            j58Var.k0 = mi5Var;
            mi5Var.setText(ve6.M0(2131747195, null));
            aub.h(ctb.d6, null, j58Var.k0);
            j58Var.d0.addView(j58Var.k0, uxe.o(-1, -2));
            TL_account.authorizationForm authorizationform = j58Var.E;
            if (authorizationform != null) {
                int size = authorizationform.required_types.size();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                int i8 = 0;
                boolean z3 = false;
                int i9 = 0;
                int i10 = 0;
                boolean z4 = false;
                while (i8 < size) {
                    TLRPC.SecureRequiredType secureRequiredType = j58Var.E.required_types.get(i8);
                    if (secureRequiredType instanceof TLRPC.TL_secureRequiredType) {
                        TLRPC.TL_secureRequiredType tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) secureRequiredType;
                        if (n1(tL_secureRequiredType3.type)) {
                            arrayList5.add(tL_secureRequiredType3);
                            i9++;
                        } else if (m1(tL_secureRequiredType3.type)) {
                            arrayList6.add(tL_secureRequiredType3);
                            i10++;
                        } else {
                            TLRPC.SecureValueType secureValueType = tL_secureRequiredType3.type;
                            if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                                z3 = z2;
                            } else if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                                z4 = z2;
                            }
                        }
                    } else if (secureRequiredType instanceof TLRPC.TL_secureRequiredTypeOneOf) {
                        TLRPC.TL_secureRequiredTypeOneOf tL_secureRequiredTypeOneOf = (TLRPC.TL_secureRequiredTypeOneOf) secureRequiredType;
                        if (!tL_secureRequiredTypeOneOf.types.isEmpty()) {
                            TLRPC.SecureRequiredType secureRequiredType2 = tL_secureRequiredTypeOneOf.types.get(0);
                            if (secureRequiredType2 instanceof TLRPC.TL_secureRequiredType) {
                                TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) secureRequiredType2;
                                if (n1(tL_secureRequiredType4.type)) {
                                    int size2 = tL_secureRequiredTypeOneOf.types.size();
                                    for (int i11 = 0; i11 < size2; i11++) {
                                        TLRPC.SecureRequiredType secureRequiredType3 = tL_secureRequiredTypeOneOf.types.get(i11);
                                        if (secureRequiredType3 instanceof TLRPC.TL_secureRequiredType) {
                                            arrayList5.add((TLRPC.TL_secureRequiredType) secureRequiredType3);
                                        }
                                    }
                                    i9++;
                                } else if (m1(tL_secureRequiredType4.type)) {
                                    int size3 = tL_secureRequiredTypeOneOf.types.size();
                                    for (int i12 = 0; i12 < size3; i12++) {
                                        TLRPC.SecureRequiredType secureRequiredType4 = tL_secureRequiredTypeOneOf.types.get(i12);
                                        if (secureRequiredType4 instanceof TLRPC.TL_secureRequiredType) {
                                            arrayList6.add((TLRPC.TL_secureRequiredType) secureRequiredType4);
                                        }
                                    }
                                    i10++;
                                }
                            }
                        }
                    }
                    i8++;
                    z2 = true;
                }
                boolean z5 = !z3 || i9 > 1;
                boolean z6 = !z4 || i10 > 1;
                int i13 = 0;
                while (i13 < size) {
                    TLRPC.SecureRequiredType secureRequiredType5 = j58Var.E.required_types.get(i13);
                    if (secureRequiredType5 instanceof TLRPC.TL_secureRequiredType) {
                        tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) secureRequiredType5;
                        TLRPC.SecureValueType secureValueType2 = tL_secureRequiredType2.type;
                        if ((secureValueType2 instanceof TLRPC.TL_secureValueTypePhone) || (secureValueType2 instanceof TLRPC.TL_secureValueTypeEmail)) {
                            z = false;
                            arrayList = null;
                        } else {
                            if (secureValueType2 instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                                if (!z5) {
                                    arrayList4 = arrayList5;
                                    arrayList = arrayList4;
                                    z = false;
                                }
                                arrayList4 = null;
                                arrayList = arrayList4;
                                z = false;
                            } else if (secureValueType2 instanceof TLRPC.TL_secureValueTypeAddress) {
                                if (!z6) {
                                    arrayList4 = arrayList6;
                                    arrayList = arrayList4;
                                    z = false;
                                }
                                arrayList4 = null;
                                arrayList = arrayList4;
                                z = false;
                            } else {
                                if (z5 && n1(secureValueType2)) {
                                    arrayList3 = new ArrayList();
                                    arrayList3.add(tL_secureRequiredType2);
                                    tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                                    tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypePersonalDetails();
                                } else {
                                    if (z6 && m1(tL_secureRequiredType2.type)) {
                                        arrayList3 = new ArrayList();
                                        arrayList3.add(tL_secureRequiredType2);
                                        tL_secureRequiredType2 = new TLRPC.TL_secureRequiredType();
                                        tL_secureRequiredType2.type = new TLRPC.TL_secureValueTypeAddress();
                                    }
                                    arrayList2 = arrayList6;
                                }
                                arrayList = arrayList3;
                                z = true;
                            }
                            i13++;
                            arrayList6 = arrayList2;
                        }
                        arrayList2 = arrayList6;
                        j58Var = this;
                        j58Var.K0(context, tL_secureRequiredType2, arrayList, z, i13 != size + (-1));
                        i13++;
                        arrayList6 = arrayList2;
                    } else {
                        if (secureRequiredType5 instanceof TLRPC.TL_secureRequiredTypeOneOf) {
                            TLRPC.TL_secureRequiredTypeOneOf tL_secureRequiredTypeOneOf2 = (TLRPC.TL_secureRequiredTypeOneOf) secureRequiredType5;
                            if (!tL_secureRequiredTypeOneOf2.types.isEmpty()) {
                                TLRPC.SecureRequiredType secureRequiredType6 = tL_secureRequiredTypeOneOf2.types.get(0);
                                if (secureRequiredType6 instanceof TLRPC.TL_secureRequiredType) {
                                    TLRPC.TL_secureRequiredType tL_secureRequiredType5 = (TLRPC.TL_secureRequiredType) secureRequiredType6;
                                    if ((z5 && n1(tL_secureRequiredType5.type)) || (z6 && m1(tL_secureRequiredType5.type))) {
                                        arrayList = new ArrayList();
                                        int size4 = tL_secureRequiredTypeOneOf2.types.size();
                                        for (int i14 = 0; i14 < size4; i14++) {
                                            TLRPC.SecureRequiredType secureRequiredType7 = tL_secureRequiredTypeOneOf2.types.get(i14);
                                            if (secureRequiredType7 instanceof TLRPC.TL_secureRequiredType) {
                                                arrayList.add((TLRPC.TL_secureRequiredType) secureRequiredType7);
                                            }
                                        }
                                        if (n1(tL_secureRequiredType5.type)) {
                                            tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                                            tL_secureRequiredType.type = new TLRPC.TL_secureValueTypePersonalDetails();
                                        } else {
                                            tL_secureRequiredType = new TLRPC.TL_secureRequiredType();
                                            tL_secureRequiredType.type = new TLRPC.TL_secureValueTypeAddress();
                                        }
                                        tL_secureRequiredType2 = tL_secureRequiredType;
                                        z = true;
                                        arrayList2 = arrayList6;
                                        j58Var = this;
                                        j58Var.K0(context, tL_secureRequiredType2, arrayList, z, i13 != size + (-1));
                                        i13++;
                                        arrayList6 = arrayList2;
                                    }
                                }
                            }
                        }
                        arrayList2 = arrayList6;
                        i13++;
                        arrayList6 = arrayList2;
                    }
                }
            }
            if (user != null) {
                lqb lqbVar5 = new lqb(context);
                j58Var.o0 = lqbVar5;
                aub.Z(lqbVar5, context, R.drawable.greydivider_bottom, ctb.b7);
                lqb lqbVar6 = j58Var.o0;
                int i15 = ctb.B6;
                lqbVar6.setLinkTextColorKey(i15);
                if (TextUtils.isEmpty(j58Var.E.privacy_policy_url)) {
                    ysbVar = null;
                    j58Var.o0.setText(gl.T2(ve6.a0("PassportNoPolicy", null, 2131747212, ogc.k(user, true), user.username)));
                } else {
                    String a0 = ve6.a0("PassportPolicy", null, 2131747200, ogc.k(user, true), user.username);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                    int indexOf = a0.indexOf(42);
                    int lastIndexOf = a0.lastIndexOf(42);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        j58Var.o0.getTextView().setMovementMethod(new cl((byte) 0));
                        spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 1, (CharSequence) "");
                        spannableStringBuilder.replace(indexOf, indexOf + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new a58(j58Var), indexOf, lastIndexOf - 1, 33);
                    }
                    j58Var.o0.setText(spannableStringBuilder);
                    ysbVar = null;
                }
                aub.C(j58Var.o0.getTextView(), i15, ysbVar);
                j58Var.o0.getTextView().setGravity(1);
                j58Var.d0.addView(j58Var.o0, uxe.o(-1, -2));
            }
            FrameLayout frameLayout6 = new FrameLayout(context);
            j58Var.R = frameLayout6;
            int i16 = ctb.ii;
            int w0 = ctb.w0(null, i16, false);
            int i17 = ctb.ji;
            rf0 g0 = ctb.g0(w0, ctb.w0(null, i17, false));
            wtb M = aub.M(i16);
            wtb M2 = aub.M(i17);
            frameLayout6.setBackground(g0);
            aub.j(frameLayout6, g0, M, M2, null);
            frameLayout4.addView(j58Var.R, uxe.e(-1, 48, 80));
            j58Var.R.setOnClickListener(new b48(j58Var, (byte) 15));
            TextView textView4 = new TextView(context);
            j58Var.P = textView4;
            textView4.setCompoundDrawablePadding(gl.M(8.0f));
            j58Var.P.setCompoundDrawablesWithIntrinsicBounds(R.drawable.authorize, 0, 0, 0);
            aub.X(j58Var.P, ctb.ki, null);
            j58Var.P.setText(ve6.M0(2131747317, null));
            j58Var.P.setTextSize(1, 14.0f);
            j58Var.P.setGravity(17);
            j58Var.P.setTypeface(gl.o());
            j58Var.R.addView(j58Var.P, uxe.e(-2, -1, 17));
            ay2 ay2Var2 = new ay2(context, 0);
            j58Var.Q = ay2Var2;
            ay2Var2.setVisibility(4);
            j58Var.R.addView(j58Var.Q, uxe.c(-1.0f, -1));
            View view = new View(context);
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            frameLayout4.addView(view, uxe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        } else if (i3 == 1) {
            W0(context);
            if (j58Var.a == null) {
                j58Var.a = j58Var.e1();
            }
        } else if (i3 == 2) {
            T0(context);
            if (j58Var.a == null) {
                j58Var.a = j58Var.e1();
            }
        } else if (i3 == 3) {
            Y0(context);
        } else {
            byte b2 = 6;
            if (i3 == 4) {
                j58Var.actionBar.setTitle(ve6.M0(2131747294, null));
                if (TextUtils.isEmpty(j58Var.e1)) {
                    i = -1;
                } else {
                    trb trbVar = new trb(context);
                    aub.X(trbVar.getTextView(), ctb.q6, null);
                    rf0 L0 = ctb.L0(true);
                    wtb M3 = aub.M(ctb.d6);
                    wtb M4 = aub.M(ctb.i6);
                    trbVar.setBackground(L0);
                    aub.j(trbVar, L0, M3, M4, null);
                    trbVar.b(ve6.a0("PassportPhoneUseSame", null, 2131747203, j58Var.e1), false);
                    j58Var.d0.addView(trbVar, uxe.o(-1, -2));
                    trbVar.setOnClickListener(new b48(j58Var, b2));
                    lqb lqbVar7 = new lqb(context);
                    j58Var.o0 = lqbVar7;
                    aub.Z(lqbVar7, context, R.drawable.greydivider_bottom, ctb.b7);
                    j58Var.o0.setText(ve6.M0(2131747202, null));
                    i = -1;
                    j58Var.d0.addView(j58Var.o0, uxe.o(-1, -2));
                }
                j58Var.Z = new EditTextBoldCursor[1];
                FrameLayout frameLayout7 = new FrameLayout(context);
                j58Var.d0.addView(frameLayout7, uxe.o(i, 50));
                aub.h(ctb.d6, null, frameLayout7);
                j58Var.Z[0] = new EditTextBoldCursor(context);
                j58Var.Z[0].setTag(0);
                j58Var.Z[0].setTextSize(1, 16.0f);
                aub.D(j58Var.Z[0], ctb.H6, null);
                EditTextBoldCursor editTextBoldCursor2 = j58Var.Z[0];
                int i18 = ctb.G6;
                aub.X(editTextBoldCursor2, i18, null);
                j58Var.Z[0].setBackgroundDrawable(null);
                aub.v(j58Var.Z[0], i18, null);
                j58Var.Z[0].setCursorSize(gl.M(20.0f));
                j58Var.Z[0].setCursorWidth(1.5f);
                j58Var.Z[0].setInputType(33);
                j58Var.Z[0].setImeOptions(268435462);
                j58Var.Z[0].setHint(ve6.M0(2131747095, null));
                TLRPC.TL_secureValue tL_secureValue = j58Var.I;
                if (tL_secureValue != null) {
                    TLRPC.SecurePlainData securePlainData = tL_secureValue.plain_data;
                    if (securePlainData instanceof TLRPC.TL_securePlainEmail) {
                        TLRPC.TL_securePlainEmail tL_securePlainEmail = (TLRPC.TL_securePlainEmail) securePlainData;
                        if (!TextUtils.isEmpty(tL_securePlainEmail.email)) {
                            i2 = 0;
                            j58Var.Z[0].setText(tL_securePlainEmail.email);
                            EditTextBoldCursor editTextBoldCursor3 = j58Var.Z[i2];
                            editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                            j58Var.Z[i2].setPadding(i2, i2, i2, gl.M(6.0f));
                            j58Var.Z[i2].setGravity(ve6.a0 ? (byte) 5 : (byte) 3);
                            frameLayout7.addView(j58Var.Z[i2], uxe.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                            j58Var.Z[i2].setOnEditorActionListener(new z38(j58Var, (byte) 3));
                            lqb lqbVar8 = new lqb(context);
                            j58Var.o0 = lqbVar8;
                            aub.Z(lqbVar8, context, R.drawable.greydivider_bottom, ctb.b7);
                            j58Var.o0.setText(ve6.M0(2131747291, null));
                            j58Var.d0.addView(j58Var.o0, uxe.o(-1, -2));
                        }
                    }
                }
                i2 = 0;
                EditTextBoldCursor editTextBoldCursor32 = j58Var.Z[i2];
                editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
                j58Var.Z[i2].setPadding(i2, i2, i2, gl.M(6.0f));
                j58Var.Z[i2].setGravity(ve6.a0 ? (byte) 5 : (byte) 3);
                frameLayout7.addView(j58Var.Z[i2], uxe.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                j58Var.Z[i2].setOnEditorActionListener(new z38(j58Var, (byte) 3));
                lqb lqbVar82 = new lqb(context);
                j58Var.o0 = lqbVar82;
                aub.Z(lqbVar82, context, R.drawable.greydivider_bottom, ctb.b7);
                j58Var.o0.setText(ve6.M0(2131747291, null));
                j58Var.d0.addView(j58Var.o0, uxe.o(-1, -2));
            } else {
                HashMap hashMap = j58Var.t1;
                if (i3 == 6) {
                    j58Var.actionBar.setTitle(ve6.M0(2131747294, null));
                    j58Var.Z = new EditTextBoldCursor[1];
                    FrameLayout frameLayout8 = new FrameLayout(context);
                    j58Var.d0.addView(frameLayout8, uxe.o(-1, 50));
                    aub.h(ctb.d6, null, frameLayout8);
                    byte b3 = 0;
                    j58Var.Z[0] = new EditTextBoldCursor(context);
                    j58Var.Z[0].setTag(0);
                    j58Var.Z[0].setTextSize(1, 16.0f);
                    aub.D(j58Var.Z[0], ctb.H6, null);
                    EditTextBoldCursor editTextBoldCursor4 = j58Var.Z[0];
                    int i19 = ctb.G6;
                    aub.X(editTextBoldCursor4, i19, null);
                    j58Var.Z[0].setBackgroundDrawable(null);
                    aub.v(j58Var.Z[0], i19, null);
                    j58Var.Z[0].setCursorSize(gl.M(20.0f));
                    j58Var.Z[0].setCursorWidth(1.5f);
                    j58Var.Z[0].setInputType(3);
                    j58Var.Z[0].setImeOptions(268435462);
                    j58Var.Z[0].setHint(ve6.M0(2131747293, null));
                    EditTextBoldCursor editTextBoldCursor5 = j58Var.Z[0];
                    editTextBoldCursor5.setSelection(editTextBoldCursor5.length());
                    j58Var.Z[0].setPadding(0, 0, 0, gl.M(6.0f));
                    j58Var.Z[0].setGravity(ve6.a0 ? (byte) 5 : (byte) 3);
                    frameLayout8.addView(j58Var.Z[0], uxe.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    j58Var.Z[0].setOnEditorActionListener(new z38(j58Var, b2));
                    j58Var.Z[0].addTextChangedListener(new v48(j58Var, b3));
                    lqb lqbVar9 = new lqb(context);
                    j58Var.o0 = lqbVar9;
                    aub.Z(lqbVar9, context, R.drawable.greydivider_bottom, ctb.b7);
                    j58Var.o0.setText(ve6.a0("PassportEmailVerifyInfo", null, 2131747290, hashMap.get("email")));
                    j58Var.d0.addView(j58Var.o0, uxe.o(-1, -2));
                } else if (i3 == 7) {
                    j58Var.actionBar.setTitle(ve6.M0(2131747207, null));
                    FrameLayout frameLayout9 = new FrameLayout(context);
                    j58Var.c0.addView(frameLayout9, uxe.x(-1, -2, 51));
                    for (int i20 = 0; i20 < 3; i20++) {
                        f58 f58Var = new f58(j58Var, context, i20 + 2);
                        bsa[] bsaVarArr = j58Var.K1;
                        bsaVarArr[i20] = f58Var;
                        f58Var.setVisibility(8);
                        frameLayout9.addView(bsaVarArr[i20], uxe.d(-1, -1.0f, 51, gl.P1() ? 26.0f : 18.0f, 30.0f, gl.P1() ? 26.0f : 18.0f, 0.0f));
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("phone", (String) hashMap.get("phone"));
                    j58Var.d1(bundle, j58Var.L, false);
                } else if (i3 == 8) {
                    X0(context);
                }
            }
        }
        return j58Var.fragmentView;
    }

    public final void d1(Bundle bundle, TLRPC.TL_auth_sentCode tL_auth_sentCode, boolean z) {
        bundle.putString("phoneHash", tL_auth_sentCode.phone_code_hash);
        TLRPC.auth_CodeType auth_codetype = tL_auth_sentCode.next_type;
        if (auth_codetype instanceof TLRPC.TL_auth_codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeSms) {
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
            M1(bundle, 2, z);
        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", tL_auth_sentCode.type.pattern);
            M1(bundle, 1, z);
        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSms) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", tL_auth_sentCode.type.length);
            M1(bundle, 0, z);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        EditTextBoldCursor editTextBoldCursor;
        h58 h58Var;
        r7 r7Var;
        if (i != nr7.U1) {
            if (i == nr7.V1 || i != nr7.p0) {
                return;
            }
            if (objArr == null || objArr.length <= 0) {
                this.K = null;
                y1();
            } else {
                Object obj = objArr[7];
                if (obj != null && (editTextBoldCursor = this.Z[0]) != null) {
                    editTextBoldCursor.setText((String) obj);
                }
                if (objArr[6] == null) {
                    TL_account.TL_password tL_password = new TL_account.TL_password();
                    this.K = tL_password;
                    tL_password.current_algo = (TLRPC.PasswordKdfAlgo) objArr[1];
                    tL_password.new_secure_algo = (TLRPC.SecurePasswordKdfAlgo) objArr[2];
                    tL_password.secure_random = (byte[]) objArr[3];
                    tL_password.has_recovery = !TextUtils.isEmpty((String) objArr[4]);
                    TL_account.Password password = this.K;
                    password.hint = (String) objArr[5];
                    password.srp_id = -1L;
                    byte[] bArr = new byte[256];
                    password.srp_B = bArr;
                    Utilities.b.nextBytes(bArr);
                    EditTextBoldCursor editTextBoldCursor2 = this.Z[0];
                    if (editTextBoldCursor2 != null && editTextBoldCursor2.length() > 0) {
                        this.O0 = (byte) 2;
                    }
                }
            }
            U1();
            return;
        }
        String str = (String) objArr[0];
        HashMap hashMap = this.p1;
        i3a i3aVar = (i3a) hashMap.get(str);
        if (i3aVar != null) {
            i3aVar.d = (TLRPC.TL_inputFile) objArr[1];
            hashMap.remove(str);
            if (hashMap.isEmpty() && (r7Var = this.M) != null) {
                r7Var.setEnabled(true);
                this.M.setAlpha(1.0f);
            }
            HashMap hashMap2 = this.o1;
            if (hashMap2 != null && (h58Var = (h58) hashMap2.get(i3aVar)) != null) {
                h58Var.a(true);
            }
            HashMap hashMap3 = this.z1;
            if (hashMap3 != null && hashMap3.containsKey("error_document_all")) {
                hashMap3.remove("error_document_all");
                S0(false);
            }
            byte b = i3aVar.i;
            if (b == 0) {
                if (this.o0 != null && !TextUtils.isEmpty(this.A1)) {
                    this.o0.setText(this.A1);
                }
                hashMap3.remove("files_all");
                return;
            }
            if (b == 4) {
                if (this.p0 != null && !TextUtils.isEmpty(this.B1)) {
                    this.p0.setText(this.B1);
                }
                hashMap3.remove("translation_all");
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void dismissCurrentDialog() {
        j22 j22Var = this.S0;
        if (j22Var == null || this.visibleDialog != j22Var) {
            super.dismissCurrentDialog();
            return;
        }
        j22Var.p1.p0(false);
        this.S0.d();
        this.S0.p1.v0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean dismissDialogOnPause(Dialog dialog) {
        return dialog != this.S0 && super.dismissDialogOnPause(dialog);
    }

    public final String e1() {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (true) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
            if (i >= editTextBoldCursorArr.length) {
                break;
            }
            sb.append((CharSequence) editTextBoldCursorArr[i].getText());
            sb.append(",");
            i++;
        }
        if (this.b0 != null) {
            int i2 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.b0;
                if (i2 >= editTextBoldCursorArr2.length) {
                    break;
                }
                sb.append((CharSequence) editTextBoldCursorArr2[i2].getText());
                sb.append(",");
                i2++;
            }
        }
        ArrayList arrayList = this.j1;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append(((i3a) arrayList.get(i3)).b.id);
        }
        i3a i3aVar = this.m1;
        if (i3aVar != null) {
            sb.append(i3aVar.b.id);
        }
        i3a i3aVar2 = this.n1;
        if (i3aVar2 != null) {
            sb.append(i3aVar2.b.id);
        }
        i3a i3aVar3 = this.k1;
        if (i3aVar3 != null) {
            sb.append(i3aVar3.b.id);
        }
        ArrayList arrayList2 = this.l1;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sb.append(((i3a) arrayList2.get(i4)).b.id);
        }
        return sb.toString();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cub(this.c0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.s8));
        arrayList.add(new cub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.C8));
        arrayList.add(new cub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.D8));
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.l0;
            if (i2 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new cub((View) arrayList2.get(i2), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d7));
            i2++;
        }
        Iterator it = this.o1.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(new cub((h58) ((Map.Entry) it.next()).getValue(), TLObject.FLAG_28, new Class[]{h58.class}, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
        }
        int i3 = ctb.d6;
        arrayList.add(new cub(this.d0, TLObject.FLAG_28, new Class[]{gqb.class}, (Paint) null, (Drawable[]) null, (bub) null, i3));
        arrayList.add(new cub(this.d0, TLObject.FLAG_28, new Class[]{trb.class}, (Paint) null, (Drawable[]) null, (bub) null, i3));
        arrayList.add(new cub(this.d0, TLObject.FLAG_28, new Class[]{i58.class}, (Paint) null, (Drawable[]) null, (bub) null, i3));
        if (this.Z != null) {
            int i4 = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.Z;
                if (i4 >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new cub((View) editTextBoldCursorArr[i4].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
                arrayList.add(new cub(this.Z[i4], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.L6));
                arrayList.add(new cub(this.Z[i4], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
                arrayList.add(new cub(this.Z[i4], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
                arrayList.add(new cub(this.Z[i4], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.p7));
                i4++;
            }
        } else {
            arrayList.add(new cub((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.G6));
            arrayList.add(new cub((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.H6));
            arrayList.add(new cub((View) null, 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.L6));
            arrayList.add(new cub((View) null, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
            arrayList.add(new cub((View) null, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
            arrayList.add(new cub((View) null, 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.p7));
        }
        if (this.b0 != null) {
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr2 = this.b0;
                if (i >= editTextBoldCursorArr2.length) {
                    break;
                }
                arrayList.add(new cub((View) editTextBoldCursorArr2[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.d6));
                arrayList.add(new cub(this.b0[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.L6));
                arrayList.add(new cub(this.b0[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.k6));
                arrayList.add(new cub(this.b0[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.l6));
                arrayList.add(new cub(this.b0[i], 2080, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.p7));
                i++;
            }
        }
        arrayList.add(new cub(this.G0, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.h6));
        arrayList.add(new cub(this.R, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.ii));
        arrayList.add(new cub(this.R, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.ji));
        return arrayList;
    }

    public final TLRPC.TL_secureValue k1(TLRPC.TL_secureRequiredType tL_secureRequiredType, boolean z) {
        String[] strArr;
        if (tL_secureRequiredType == null) {
            return null;
        }
        int size = this.E.values.size();
        for (int i = 0; i < size; i++) {
            TLRPC.TL_secureValue tL_secureValue = this.E.values.get(i);
            if (tL_secureRequiredType.type.getClass() == tL_secureValue.type.getClass()) {
                if (z) {
                    if (tL_secureRequiredType.selfie_required && !(tL_secureValue.selfie instanceof TLRPC.TL_secureFile)) {
                        return null;
                    }
                    if (tL_secureRequiredType.translation_required && tL_secureValue.translation.isEmpty()) {
                        return null;
                    }
                    if (m1(tL_secureRequiredType.type) && tL_secureValue.files.isEmpty()) {
                        return null;
                    }
                    if (n1(tL_secureRequiredType.type) && !(tL_secureValue.front_side instanceof TLRPC.TL_secureFile)) {
                        return null;
                    }
                    TLRPC.SecureValueType secureValueType = tL_secureRequiredType.type;
                    if (((secureValueType instanceof TLRPC.TL_secureValueTypeDriverLicense) || (secureValueType instanceof TLRPC.TL_secureValueTypeIdentityCard)) && !(tL_secureValue.reverse_side instanceof TLRPC.TL_secureFile)) {
                        return null;
                    }
                    if (secureValueType instanceof TLRPC.TL_secureValueTypePersonalDetails) {
                        strArr = tL_secureRequiredType.native_names ? new String[]{"first_name_native", "last_name_native", "birth_date", "gender", "country_code", "residence_country_code"} : new String[]{"first_name", "last_name", "birth_date", "gender", "country_code", "residence_country_code"};
                    } else if (secureValueType instanceof TLRPC.TL_secureValueTypeAddress) {
                        strArr = new String[]{"street_line1", "street_line2", "post_code", "city", "state", "country_code"};
                    }
                    try {
                        TLRPC.TL_secureData tL_secureData = tL_secureValue.data;
                        JSONObject jSONObject = new JSONObject(Z0(tL_secureData.data, a1(tL_secureData.secret, tL_secureData.data_hash), tL_secureValue.data.data_hash));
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

    public final boolean l1(Class cls) {
        int size = this.E.values.size();
        for (int i = 0; i < size; i++) {
            if (this.E.values.get(i).type.getClass() == cls) {
                return false;
            }
        }
        return true;
    }

    public final /* synthetic */ void o1(i3a i3aVar, int i, h58 h58Var, String str) {
        String str2 = i3aVar.c;
        this.o1.remove(i3aVar);
        if (i == 1) {
            this.k1 = null;
            this.h0.removeView(h58Var);
        } else if (i == 4) {
            this.l1.remove(i3aVar);
            this.i0.removeView(h58Var);
        } else if (i == 2) {
            this.m1 = null;
            this.f0.removeView(h58Var);
        } else if (i == 3) {
            this.n1 = null;
            this.g0.removeView(h58Var);
        } else {
            this.j1.remove(i3aVar);
            this.e0.removeView(h58Var);
        }
        HashMap hashMap = this.y1;
        if (hashMap != null) {
            hashMap.remove(str);
        }
        HashMap hashMap2 = this.z1;
        if (hashMap2 != null) {
            hashMap2.remove(str);
        }
        V1(i);
        if (str2 != null) {
            HashMap hashMap3 = this.p1;
            if (hashMap3.remove(str2) != null) {
                if (hashMap3.isEmpty()) {
                    this.M.setEnabled(true);
                    this.M.setAlpha(1.0f);
                }
                vd4.H(this.currentAccount).b(str2, false);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 0 || i == 2) {
                U0();
                j22 j22Var = this.S0;
                if (j22Var != null) {
                    j22Var.p1.z0(i, intent, this.R0);
                }
                this.R0 = null;
                return;
            }
            if (i == 1) {
                if (intent == null || intent.getData() == null) {
                    if (getParentActivity() != null) {
                        Toast.makeText(getParentActivity(), ve6.M0(2131743480, null), 0).show();
                    }
                } else {
                    ArrayList arrayList = new ArrayList();
                    mca mcaVar = new mca();
                    mcaVar.a = intent.getData();
                    arrayList.add(mcaVar);
                    I1(arrayList);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        int i = this.b;
        if (i == 7) {
            if (z) {
                byte b = this.J1;
                bsa[] bsaVarArr = this.K1;
                bsaVarArr[b].c(true);
                for (bsa bsaVar : bsaVarArr) {
                    if (bsaVar != null) {
                        bsaVar.f();
                    }
                }
            }
        } else if (i == 0 || i == 5) {
            if (z) {
                M0(false);
            }
        } else if (i == 1 || i == 2) {
            return !N0(z);
        }
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        if (this.b == 3 && dialog == this.M1) {
            ArrayList arrayList = this.N1;
            if (arrayList.isEmpty()) {
                return;
            }
            getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.U1);
        nr7.f(this.currentAccount).b(this, nr7.V1);
        nr7.f(this.currentAccount).b(this, nr7.p0);
        nr7.f(this.currentAccount).b(this, nr7.r0);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nr7.f(this.currentAccount).n(this, nr7.U1);
        nr7.f(this.currentAccount).n(this, nr7.V1);
        nr7.f(this.currentAccount).n(this, nr7.p0);
        nr7.f(this.currentAccount).n(this, nr7.r0);
        int i = 0;
        M0(false);
        j22 j22Var = this.S0;
        if (j22Var != null) {
            j22Var.d();
            this.S0.C0();
        }
        if (this.b == 7) {
            while (true) {
                bsa[] bsaVarArr = this.K1;
                if (i >= bsaVarArr.length) {
                    break;
                }
                bsa bsaVar = bsaVarArr[i];
                if (bsaVar != null) {
                    bsaVar.f();
                }
                i++;
            }
            hd hdVar = this.L1;
            if (hdVar != null) {
                try {
                    hdVar.dismiss();
                } catch (Exception e) {
                    ae4.g(e, true);
                }
                this.L1 = null;
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        j22 j22Var = this.S0;
        if (j22Var != null) {
            j22Var.F0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        j22 j22Var;
        trb trbVar;
        int i2 = this.b;
        if ((i2 != 1 && i2 != 2) || (j22Var = this.S0) == null) {
            if (i2 == 3 && i == 6) {
                Q1(false, this.F1, this.G1, this.H1, this.I1);
                return;
            }
            return;
        }
        byte b = 0;
        if (i == 17) {
            j22Var.p1.j0(false);
            return;
        }
        if (i == 21) {
            if (getParentActivity() == null || iArr == null || iArr.length == 0 || iArr[0] == 0) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ve6.M0(R.string.AppName, null);
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = ve6.M0(2131747031, null);
            alertDialog$Builder.g(ve6.M0(2131747019, null), new d48(this, b));
            alertDialog$Builder.j(ve6.M0(2131747550, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (i == 19 && iArr != null && iArr.length > 0 && iArr[0] == 0) {
            H1(0);
            return;
        }
        if (i != 22 || iArr == null || iArr.length <= 0 || iArr[0] != 0 || (trbVar = this.s0) == null) {
            return;
        }
        trbVar.callOnClick();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        ViewGroup[] viewGroupArr;
        super.onResume();
        j22 j22Var = this.S0;
        if (j22Var != null) {
            j22Var.G0();
        }
        if (this.b == 5 && (viewGroupArr = this.a0) != null) {
            byte b = 0;
            ViewGroup viewGroup = viewGroupArr[0];
            if (viewGroup != null && viewGroup.getVisibility() == 0) {
                this.Z[0].requestFocus();
                gl.F3(this.Z[0]);
                gl.e3(new a48(this, b), 200L);
            }
        }
        gl.W2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.c0;
            boolean z = false;
            if (scrollView != null) {
                gl.v3(scrollView, ctb.w0(null, ctb.s8, false));
            }
            int i = this.b;
            boolean z2 = i == 2 || i == 1;
            int w0 = ctb.w0(null, ctb.k6, false);
            int w02 = ctb.w0(null, ctb.l6, false);
            int w03 = ctb.w0(null, ctb.p7, false);
            if (z2 && (w0 != this.O1 || w02 != this.P1 || w03 != this.Q1)) {
                z = true;
            }
            R1(this.Z, z2, z);
            R1(this.b0, z2, z);
            if (z) {
                this.O1 = w0;
                this.P1 = w02;
                this.Q1 = w03;
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (this.i1 != null) {
            gl.d3(new a48(this, (byte) 1));
        }
        int i = this.b;
        if (i == 5) {
            if (z) {
                if (this.a0[0].getVisibility() == 0) {
                    this.Z[0].requestFocus();
                    gl.F3(this.Z[0]);
                }
                if (this.O0 == 2) {
                    D1(false);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 7) {
            if (z) {
                this.K1[this.J1].j();
                return;
            }
            return;
        }
        if (i == 4) {
            if (z) {
                this.Z[0].requestFocus();
                gl.F3(this.Z[0]);
                return;
            }
            return;
        }
        if (i == 6) {
            if (z) {
                this.Z[0].requestFocus();
                gl.F3(this.Z[0]);
                return;
            }
            return;
        }
        if (i == 2 || i == 1) {
            U0();
        }
    }

    public final /* synthetic */ void p1() {
        TL_account.deleteSecureValue deletesecurevalue = new TL_account.deleteSecureValue();
        for (int i = 0; i < this.E.values.size(); i++) {
            deletesecurevalue.types.add(this.E.values.get(i).type);
        }
        A1();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deletesecurevalue, new e48(this, (byte) 2));
    }

    public final /* synthetic */ void q1() {
        y01.u(getParentActivity(), "https://telegram.org/deactivate?phone=".concat(bgc.h(this.currentAccount).d()));
    }

    public final void r1() {
        if (this.K.has_recovery) {
            A1();
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new e48(this, (byte) 0), 10), this.classGuid);
            return;
        }
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ve6.M0(2131747550, null), null);
        alertDialog$Builder.g(ve6.M0(2131745789, null), new d48(this, (byte) 4));
        String M0 = ve6.M0(2131745790, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ve6.M0(2131745792, null);
        showDialog(hdVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        this.R0 = bundle.getString("path");
    }

    public final void s1() {
        scc sccVar = new scc(this.currentAccount, 0, this.K);
        sccVar.Z = true;
        presentFragment(sccVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str = this.R0;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    public final /* synthetic */ void t1(TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery) {
        TL_account.Password password = this.K;
        password.email_unconfirmed_pattern = tL_auth_passwordRecovery.email_pattern;
        presentFragment(new scc(this.currentAccount, 4, password));
    }

    public final void u1() {
        byte b;
        ArrayList arrayList;
        int i;
        int i2;
        TLRPC.TL_secureRequiredType tL_secureRequiredType;
        TLRPC.TL_secureRequiredType tL_secureRequiredType2;
        TLRPC.TL_secureRequiredType tL_secureRequiredType3;
        ArrayList arrayList2 = new ArrayList();
        int size = this.E.required_types.size();
        for (int i3 = 0; i3 < size; i3++) {
            TLRPC.SecureRequiredType secureRequiredType = this.E.required_types.get(i3);
            if (secureRequiredType instanceof TLRPC.TL_secureRequiredType) {
                tL_secureRequiredType = (TLRPC.TL_secureRequiredType) secureRequiredType;
            } else {
                if (secureRequiredType instanceof TLRPC.TL_secureRequiredTypeOneOf) {
                    TLRPC.TL_secureRequiredTypeOneOf tL_secureRequiredTypeOneOf = (TLRPC.TL_secureRequiredTypeOneOf) secureRequiredType;
                    if (tL_secureRequiredTypeOneOf.types.isEmpty()) {
                        continue;
                    } else {
                        TLRPC.SecureRequiredType secureRequiredType2 = tL_secureRequiredTypeOneOf.types.get(0);
                        if (secureRequiredType2 instanceof TLRPC.TL_secureRequiredType) {
                            TLRPC.TL_secureRequiredType tL_secureRequiredType4 = (TLRPC.TL_secureRequiredType) secureRequiredType2;
                            int size2 = tL_secureRequiredTypeOneOf.types.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size2) {
                                    tL_secureRequiredType = tL_secureRequiredType4;
                                    break;
                                }
                                TLRPC.SecureRequiredType secureRequiredType3 = tL_secureRequiredTypeOneOf.types.get(i4);
                                if (secureRequiredType3 instanceof TLRPC.TL_secureRequiredType) {
                                    TLRPC.TL_secureRequiredType tL_secureRequiredType5 = (TLRPC.TL_secureRequiredType) secureRequiredType3;
                                    if (k1(tL_secureRequiredType5, true) != null) {
                                        tL_secureRequiredType = tL_secureRequiredType5;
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
            TLRPC.TL_secureValue k1 = k1(tL_secureRequiredType, true);
            HashMap hashMap = this.s1;
            HashMap hashMap2 = this.r1;
            if (k1 == null) {
                Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                i58 i58Var = (i58) hashMap2.get(tL_secureRequiredType);
                if (i58Var == null && (tL_secureRequiredType2 = (TLRPC.TL_secureRequiredType) hashMap.get(tL_secureRequiredType)) != null) {
                    i58Var = (i58) hashMap2.get(tL_secureRequiredType2);
                }
                gl.A3(i58Var);
                return;
            }
            HashMap hashMap3 = (HashMap) this.v1.get(h1(tL_secureRequiredType.type));
            if (hashMap3 != null && !hashMap3.isEmpty()) {
                Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                if (vibrator2 != null) {
                    vibrator2.vibrate(200L);
                }
                i58 i58Var2 = (i58) hashMap2.get(tL_secureRequiredType);
                if (i58Var2 == null && (tL_secureRequiredType3 = (TLRPC.TL_secureRequiredType) hashMap.get(tL_secureRequiredType)) != null) {
                    i58Var2 = (i58) hashMap2.get(tL_secureRequiredType3);
                }
                gl.A3(i58Var2);
                return;
            }
            boolean z = tL_secureRequiredType.selfie_required;
            boolean z2 = tL_secureRequiredType.translation_required;
            o48 o48Var = new o48();
            o48Var.a = k1;
            o48Var.b = z;
            o48Var.c = z2;
            arrayList2.add(o48Var);
        }
        P1(false, true);
        TL_account.acceptAuthorization acceptauthorization = new TL_account.acceptAuthorization();
        acceptauthorization.bot_id = this.c;
        acceptauthorization.scope = this.h;
        String str = this.r;
        acceptauthorization.public_key = str;
        JSONObject jSONObject = new JSONObject();
        int size3 = arrayList2.size();
        int i5 = 0;
        while (i5 < size3) {
            o48 o48Var2 = (o48) arrayList2.get(i5);
            TLRPC.TL_secureValue tL_secureValue = o48Var2.a;
            JSONObject jSONObject2 = new JSONObject();
            TLRPC.SecurePlainData securePlainData = tL_secureValue.plain_data;
            if (securePlainData == null) {
                try {
                    JSONObject jSONObject3 = new JSONObject();
                    TLRPC.TL_secureData tL_secureData = tL_secureValue.data;
                    if (tL_secureData != null) {
                        byte[] a1 = a1(tL_secureData.secret, tL_secureData.data_hash);
                        arrayList = arrayList2;
                        try {
                            jSONObject2.put("data_hash", Base64.encodeToString(tL_secureValue.data.data_hash, 2));
                            jSONObject2.put("secret", Base64.encodeToString(a1, 2));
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
                                byte[] a12 = a1(tL_secureFile.secret, tL_secureFile.file_hash);
                                JSONObject jSONObject4 = new JSONObject();
                                i2 = i5;
                                try {
                                    jSONObject4.put("file_hash", Base64.encodeToString(tL_secureFile.file_hash, 2));
                                    jSONObject4.put("secret", Base64.encodeToString(a12, 2));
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
                        byte[] a13 = a1(tL_secureFile2.secret, tL_secureFile2.file_hash);
                        JSONObject jSONObject5 = new JSONObject();
                        jSONObject5.put("file_hash", Base64.encodeToString(tL_secureFile2.file_hash, 2));
                        jSONObject5.put("secret", Base64.encodeToString(a13, 2));
                        jSONObject3.put("front_side", jSONObject5);
                    }
                    TLRPC.SecureFile secureFile2 = tL_secureValue.reverse_side;
                    if (secureFile2 instanceof TLRPC.TL_secureFile) {
                        TLRPC.TL_secureFile tL_secureFile3 = (TLRPC.TL_secureFile) secureFile2;
                        byte[] a14 = a1(tL_secureFile3.secret, tL_secureFile3.file_hash);
                        JSONObject jSONObject6 = new JSONObject();
                        jSONObject6.put("file_hash", Base64.encodeToString(tL_secureFile3.file_hash, 2));
                        jSONObject6.put("secret", Base64.encodeToString(a14, 2));
                        jSONObject3.put("reverse_side", jSONObject6);
                    }
                    if (o48Var2.b) {
                        TLRPC.SecureFile secureFile3 = tL_secureValue.selfie;
                        if (secureFile3 instanceof TLRPC.TL_secureFile) {
                            TLRPC.TL_secureFile tL_secureFile4 = (TLRPC.TL_secureFile) secureFile3;
                            byte[] a15 = a1(tL_secureFile4.secret, tL_secureFile4.file_hash);
                            JSONObject jSONObject7 = new JSONObject();
                            jSONObject7.put("file_hash", Base64.encodeToString(tL_secureFile4.file_hash, 2));
                            jSONObject7.put("secret", Base64.encodeToString(a15, 2));
                            jSONObject3.put("selfie", jSONObject7);
                        }
                    }
                    if (o48Var2.c && !tL_secureValue.translation.isEmpty()) {
                        JSONArray jSONArray2 = new JSONArray();
                        int size5 = tL_secureValue.translation.size();
                        for (int i8 = 0; i8 < size5; i8++) {
                            TLRPC.TL_secureFile tL_secureFile5 = (TLRPC.TL_secureFile) tL_secureValue.translation.get(i8);
                            byte[] a16 = a1(tL_secureFile5.secret, tL_secureFile5.file_hash);
                            JSONObject jSONObject8 = new JSONObject();
                            jSONObject8.put("file_hash", Base64.encodeToString(tL_secureFile5.file_hash, 2));
                            jSONObject8.put("secret", Base64.encodeToString(a16, 2));
                            jSONArray2.put(jSONObject8);
                        }
                        jSONObject3.put("translation", jSONArray2);
                    }
                    jSONObject.put(h1(tL_secureValue.type), jSONObject3);
                } catch (Exception unused4) {
                }
                TLRPC.TL_secureValueHash tL_secureValueHash = new TLRPC.TL_secureValueHash();
                tL_secureValueHash.type = tL_secureValue.type;
                tL_secureValueHash.hash = tL_secureValue.hash;
                acceptauthorization.value_hashes.add(tL_secureValueHash);
                i5 = i2 + 1;
                arrayList2 = arrayList;
                size3 = i;
            } else if (securePlainData instanceof TLRPC.TL_securePlainEmail) {
            } else if (securePlainData instanceof TLRPC.TL_securePlainPhone) {
            }
            arrayList = arrayList2;
            i = size3;
            i2 = i5;
            TLRPC.TL_secureValueHash tL_secureValueHash2 = new TLRPC.TL_secureValueHash();
            tL_secureValueHash2.type = tL_secureValue.type;
            tL_secureValueHash2.hash = tL_secureValue.hash;
            acceptauthorization.value_hashes.add(tL_secureValueHash2);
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
        dn2 c1 = c1(gl.h1(jSONObject9.toString()));
        TLRPC.TL_secureCredentialsEncrypted tL_secureCredentialsEncrypted = new TLRPC.TL_secureCredentialsEncrypted();
        acceptauthorization.credentials = tL_secureCredentialsEncrypted;
        tL_secureCredentialsEncrypted.hash = (byte[]) c1.e;
        tL_secureCredentialsEncrypted.data = (byte[]) c1.d;
        try {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str.replaceAll("\\n", "").replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", ""), 0)));
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, rSAPublicKey);
            acceptauthorization.credentials.secret = cipher.doFinal((byte[]) c1.c);
            b = 1;
        } catch (Exception e) {
            b = 1;
            ae4.g(e, true);
        }
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(acceptauthorization, new e48(this, b)), this.classGuid);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void v1(String str, boolean z) {
        byte[] bArr;
        byte[] c;
        TLRPC.PasswordKdfAlgo passwordKdfAlgo;
        TL_account.getPasswordSettings getpasswordsettings = new TL_account.getPasswordSettings();
        if (z) {
            c = this.P0;
        } else {
            if (!(this.K.current_algo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
                bArr = null;
                z48 z48Var = new z48(this, z, bArr, getpasswordsettings, str);
                TL_account.Password password = this.K;
                passwordKdfAlgo = password.current_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    TLRPC.TL_error tL_error = new TLRPC.TL_error();
                    tL_error.text = "PASSWORD_HASH_INVALID";
                    z48Var.run(null, tL_error);
                    return;
                }
                TLRPC.TL_inputCheckPasswordSRP d = xw9.d(bArr, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                getpasswordsettings.password = d;
                if (d != null) {
                    ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpasswordsettings, z48Var, 10), this.classGuid);
                    return;
                } else {
                    TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                    tL_error2.text = "ALGO_INVALID";
                    z48Var.run(null, tL_error2);
                    return;
                }
            }
            c = xw9.c(gl.h1(str), (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) this.K.current_algo);
        }
        bArr = c;
        z48 z48Var2 = new z48(this, z, bArr, getpasswordsettings, str);
        TL_account.Password password2 = this.K;
        passwordKdfAlgo = password2.current_algo;
        if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
        }
    }

    public final /* synthetic */ void w1(i3a i3aVar, int i) {
        String str = i3aVar.c;
        byte b = this.T0;
        HashMap hashMap = this.o1;
        if (b == 1) {
            i3a i3aVar2 = this.k1;
            if (i3aVar2 != null) {
                h58 h58Var = (h58) hashMap.remove(i3aVar2);
                if (h58Var != null) {
                    this.h0.removeView(h58Var);
                }
                this.k1 = null;
            }
        } else if (b == 4) {
            if (this.l1.size() >= 20) {
                return;
            }
        } else if (b == 2) {
            i3a i3aVar3 = this.m1;
            if (i3aVar3 != null) {
                h58 h58Var2 = (h58) hashMap.remove(i3aVar3);
                if (h58Var2 != null) {
                    this.f0.removeView(h58Var2);
                }
                this.m1 = null;
            }
        } else if (b == 3) {
            i3a i3aVar4 = this.n1;
            if (i3aVar4 != null) {
                h58 h58Var3 = (h58) hashMap.remove(i3aVar4);
                if (h58Var3 != null) {
                    this.g0.removeView(h58Var3);
                }
                this.n1 = null;
            }
        } else if (b == 0 && this.j1.size() >= 20) {
            return;
        }
        this.p1.put(str, i3aVar);
        this.M.setEnabled(false);
        this.M.setAlpha(0.5f);
        vd4.H(this.currentAccount).j0(false, 16777216, str, true);
        H0(i3aVar, i);
        V1(i);
    }

    public final /* synthetic */ void x1(TLRPC.TL_error tL_error, String str, r48 r48Var, TLObject tLObject, TL_account.sendVerifyPhoneCode sendverifyphonecode) {
        if (tL_error != null) {
            ij.c0(this.currentAccount, tL_error, this, sendverifyphonecode, str);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("phone", str);
        j58 j58Var = new j58(7, this.E, this.K, this.F, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
        j58Var.currentAccount = this.currentAccount;
        j58Var.f1 = this.f1;
        j58Var.d1 = this.d1;
        j58Var.C1 = r48Var;
        j58Var.L = (TLRPC.TL_auth_sentCode) tLObject;
        presentFragment(j58Var, true);
    }

    public final void y1() {
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new e48(this, (byte) 3)), this.classGuid);
    }

    public final void z1() {
        hd hdVar = this.L1;
        if (hdVar == null) {
            return;
        }
        try {
            hdVar.dismiss();
        } catch (Exception e) {
            ae4.g(e, true);
        }
        this.L1 = null;
    }

    public j58(int i, TL_account.authorizationForm authorizationform, TL_account.Password password, TLRPC.TL_secureRequiredType tL_secureRequiredType, TLRPC.TL_secureValue tL_secureValue, TLRPC.TL_secureRequiredType tL_secureRequiredType2, TLRPC.TL_secureValue tL_secureValue2, HashMap hashMap, HashMap hashMap2) {
        super(null);
        this.s = "";
        this.w = "";
        byte b = 3;
        this.y = new int[3];
        this.l0 = new ArrayList();
        this.u0 = new boolean[3];
        this.v0 = true;
        this.V0 = new ArrayList();
        this.W0 = new HashMap();
        this.X0 = new HashMap();
        this.Y0 = new HashMap();
        this.j1 = new ArrayList();
        this.l1 = new ArrayList();
        this.o1 = new HashMap();
        this.p1 = new HashMap();
        this.q1 = new HashMap();
        this.r1 = new HashMap();
        this.s1 = new HashMap();
        this.v1 = new HashMap();
        this.w1 = new HashMap();
        this.z1 = new HashMap();
        this.E1 = new n48(this);
        this.b = i;
        this.E = authorizationform;
        this.F = tL_secureRequiredType;
        if (tL_secureRequiredType != null) {
            this.v0 = tL_secureRequiredType.native_names;
        }
        this.I = tL_secureValue;
        this.G = tL_secureRequiredType2;
        this.J = tL_secureValue2;
        this.K = password;
        this.t1 = hashMap;
        this.u1 = hashMap2;
        if (i == 3) {
            this.N1 = new ArrayList();
        } else if (i == 7) {
            this.K1 = new bsa[3];
        }
        if (hashMap == null) {
            this.t1 = new HashMap();
        }
        if (hashMap2 == null) {
            this.u1 = new HashMap();
        }
        if (i == 5) {
            if (bgc.h(this.currentAccount).k0 != null && bgc.h(this.currentAccount).l0 != null) {
                this.O0 = (byte) 1;
                this.P0 = bgc.h(this.currentAccount).k0;
                this.Q0 = bgc.h(this.currentAccount).l0;
            }
            TL_account.Password password2 = this.K;
            if (password2 == null) {
                y1();
            } else {
                TwoStepVerificationActivity.e0(password2);
                if (this.O0 == 1) {
                    D1(true);
                }
            }
            if (vja.g0 == null) {
                TLRPC.TL_help_getPassportConfig tL_help_getPassportConfig = new TLRPC.TL_help_getPassportConfig();
                tL_help_getPassportConfig.hash = vja.h0;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_help_getPassportConfig, new ag2(b));
            }
        }
    }
}
