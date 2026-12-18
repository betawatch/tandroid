package org.telegram.ui;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.telephony.TelephonyManager;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import j$.util.Objects;
import j$.util.Optional;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class p extends org.telegram.ui.ActionBar.e implements r18 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public TLRPC.TL_paymentSavedCredentialsCard C0;
    public boolean D0;
    public c23 E0;
    public String F0;
    public TLRPC.PaymentForm G0;
    public boolean H;
    public final TLRPC.PaymentReceipt H0;
    public ScrollView I;
    public TLRPC.TL_payments_validatedRequestedInfo I0;
    public boolean J;
    public TLRPC.TL_paymentFormMethod J0;
    public boolean K;
    public TLRPC.TL_shippingOption K0;
    public TextView L;
    public Long L0;
    public final qq5[] M;
    public TLRPC.TL_payments_validateRequestedInfo M0;
    public final ArrayList N;
    public TLRPC.TL_inputPaymentCredentialsGooglePay N0;
    public final aua[] O;
    public String O0;
    public f3c P;
    public String P0;
    public final r3c[] Q;
    public JSONObject Q0;
    public final z4c[] R;
    public ug7 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public d4c V;
    public String[] V0;
    public a04 W;
    public boolean W0;
    public ji8 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public zl9 Z;
    public boolean Z0;
    public final ArrayList a;
    public hi8 a0;
    public boolean a1;
    public final HashMap b;
    public li8 b0;
    public boolean b1;
    public final HashMap c;
    public final m3c[] c0;
    public f6c c1;
    public final HashMap d;
    public float d0;
    public ki8 d1;
    public di4 e;
    public TL_account.Password e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public TLRPC.InputInvoice f1;
    public int g0;
    public yvc g1;
    public ii9[] h;
    public hh8 h0;
    public yvc h1;
    public boolean i0;
    public f42 i1;
    public p j0;
    public int j1;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public t7 n;
    public String n0;
    public boolean o0;
    public TLRPC.User p0;
    public boolean q0;
    public s03 r;
    public boolean r0;
    public s03 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public qh8 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public p(TLRPC.PaymentReceipt paymentReceipt) {
        super(null);
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new qq5[3];
        this.N = new ArrayList();
        this.O = new aua[3];
        this.Q = new r3c[3];
        this.R = new z4c[2];
        this.c0 = new m3c[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        TLRPC.PaymentForm paymentForm = new TLRPC.PaymentForm();
        this.G0 = paymentForm;
        this.H0 = paymentReceipt;
        paymentForm.bot_id = paymentReceipt.bot_id;
        paymentForm.invoice = paymentReceipt.invoice;
        paymentForm.provider_id = paymentReceipt.provider_id;
        paymentForm.users = paymentReceipt.users;
        this.K0 = paymentReceipt.shipping;
        long j = paymentReceipt.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(paymentReceipt.bot_id));
        this.p0 = X1;
        if (X1 != null) {
            this.t0 = X1.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = paymentReceipt.title;
        if (paymentReceipt.info != null) {
            this.M0 = new TLRPC.TL_payments_validateRequestedInfo();
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().j1(paymentReceipt.bot_id);
                tL_payments_validateRequestedInfo = this.M0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                tL_payments_validateRequestedInfo = this.M0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
            }
            tL_payments_validateRequestedInfo.info = paymentReceipt.info;
        }
        this.B0 = paymentReceipt.credentials_title;
    }

    public static JSONObject k0() {
        List asList = Arrays.asList("AMEX", "DISCOVER", "JCB", "MASTERCARD", "VISA");
        List asList2 = Arrays.asList("PAN_ONLY", "CRYPTOGRAM_3DS");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(TeXSymbolParser.TYPE_ATTR, "CARD");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("allowedAuthMethods", new JSONArray((Collection) asList2));
        jSONObject2.put("allowedCardNetworks", new JSONArray((Collection) asList));
        jSONObject.put("parameters", jSONObject2);
        return jSONObject;
    }

    public final void A0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e Q;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            fhb.v1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof TLRPC.PaymentReceipt) || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        vh0 vh0Var = new vh0();
        vh0Var.a = true;
        p pVar = new p((TLRPC.PaymentReceipt) tLObject);
        pVar.g1 = this.g1;
        pVar.h1 = this.h1;
        Q.showAsSheet(pVar, vh0Var);
    }

    public final /* synthetic */ void B0(w41 w41Var, boolean z, TLRPC.Message message) {
        w41Var.b();
        if (!z) {
            TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
            tL_payments_getPaymentReceipt.msg_id = message.id;
            tL_payments_getPaymentReceipt.peer = ep7.s1(this.currentAccount).m1(message.peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getPaymentReceipt, new gh8(this, (byte) 3), 2);
            return;
        }
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        if (S != null) {
            S.presentFragment(zw1.ja(message.id, ug7.B0(message)));
        }
    }

    public final /* synthetic */ void C0(TLRPC.TL_error tL_error, TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm) {
        ek.c0(this.currentAccount, tL_error, this, tL_payments_sendPaymentForm, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        ki8 ki8Var = this.d1;
        if (ki8Var != null) {
            ki8Var.c(4);
        }
    }

    public final /* synthetic */ void D0(TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo) {
        this.I0 = tL_payments_validatedRequestedInfo;
        byte b = 0;
        if (this.G0.saved_info != null && !this.X0) {
            TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
            tL_payments_clearSavedInfo.info = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_clearSavedInfo, new hi2(b), this.a1 ? 8 : 0);
        }
        p0();
        R0(false);
        V0(true, false);
    }

    public final /* synthetic */ void E0(TLObject tLObject, TLRPC.TL_error tL_error) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            String str = tL_error.text;
            str.getClass();
            switch (str) {
                case "ADDRESS_CITY_INVALID":
                    S0(2);
                    break;
                case "ADDRESS_STREET_LINE1_INVALID":
                    S0(0);
                    break;
                case "ADDRESS_COUNTRY_INVALID":
                    S0(4);
                    break;
                case "REQ_INFO_NAME_INVALID":
                    S0(6);
                    break;
                case "ADDRESS_POSTCODE_INVALID":
                    S0(5);
                    break;
                case "ADDRESS_STATE_INVALID":
                    S0(3);
                    break;
                case "REQ_INFO_PHONE_INVALID":
                    S0(9);
                    break;
                case "ADDRESS_STREET_LINE2_INVALID":
                    S0(1);
                    break;
                case "REQ_INFO_EMAIL_INVALID":
                    S0(7);
                    break;
                default:
                    ek.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    break;
            }
        }
    }

    public final void F0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new wa1((byte) 8, this, z), 8);
            return;
        }
        V0(true, false);
        if (z) {
            TL_account.Password password = this.e0;
            password.has_password = false;
            password.current_algo = null;
            this.X.a(password);
            finishFragment();
            return;
        }
        if (tL_error == null) {
            if (!(tLObject instanceof TLRPC.TL_boolTrue) || getParentActivity() == null) {
                return;
            }
            p0();
            return;
        }
        if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                T0(on6.M0(R.string.AppName, null), on6.M0(2131747051, null));
                return;
            } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                T0(on6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                T0(on6.M0(R.string.AppName, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        this.g0 = Utilities.z(tL_error.text).intValue();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(on6.M0(2131747437, null), new mt6(this, str, (byte) 19));
        String M0 = on6.M0(2131742240, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = M0;
        eeVar.V = on6.M0(2131742241, null);
        Dialog showDialog = showDialog(eeVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    public final /* synthetic */ void G0(boolean z, String str, String str2, TL_account.updatePasswordSettings updatepasswordsettings) {
        el1 el1Var = new el1((Object) this, z, (Object) str, (byte) 13);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, el1Var, 10);
            return;
        }
        byte[] j1 = cm.j1(str2);
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.e0.new_algo;
        if (!(passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            el1Var.run(null, tL_error);
            return;
        }
        updatepasswordsettings.new_settings.new_password_hash = q8a.b(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        if (updatepasswordsettings.new_settings.new_password_hash == null) {
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "ALGO_INVALID";
            el1Var.run(null, tL_error2);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, el1Var, 10);
    }

    public final /* synthetic */ void H0(TLObject tLObject, TLRPC.TL_error tL_error) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            ek.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new gh8(this, (byte) 1), 10);
    }

    public final boolean J0(aw5 aw5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (aw5Var != null) {
                ArrayList arrayList = new ArrayList(aw5Var.getFragmentStack());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj;
                    if (eVar instanceof p) {
                        eVar.removeSelfFromStack();
                    }
                }
                return true;
            }
            return false;
        }
        String str = this.p0.username;
        if (((str != null && str.equalsIgnoreCase(getMessagesController().q4.O0.f) && this.S0 == null) || (this.S0 != null && getMessagesController().q4.Q0.f != null && Objects.equals(this.S0, getMessagesController().q4.Q0.f))) && aw5Var != null) {
            ArrayList arrayList2 = new ArrayList(aw5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof zw1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) aw5Var).S(premiumPreviewFragment, !isFinishing());
            if (activity instanceof LaunchActivity) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                ((LaunchActivity) activity).z0.c(false);
            }
            return true;
        }
        return false;
    }

    public final void K0(org.telegram.ui.ActionBar.e eVar) {
        cm.w1(this.fragmentView);
        if (eVar instanceof p) {
            p pVar = (p) eVar;
            pVar.d1 = this.d1;
            pVar.c1 = this.c1;
            pVar.b1 = this.b1;
            pVar.C0 = this.C0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0233, code lost:
    
        if (r5 == false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0() {
        Integer num;
        Integer num2;
        int i;
        boolean z;
        Integer num3;
        boolean z2;
        String[] split = this.f[1].getText().toString().split("/");
        if (split.length == 2) {
            Integer z3 = Utilities.z(split[0]);
            num2 = Utilities.z(split[1]);
            num = z3;
        } else {
            num = null;
            num2 = null;
        }
        ef1 ef1Var = new ef1(this.f[0].getText().toString(), num, num2, this.f[3].getText().toString(), this.f[2].getText().toString(), null, null, null, null, this.f[5].getText().toString(), this.f[4].getText().toString(), null, null, null, null, null, null);
        this.B0 = ef1Var.c() + " *" + ef1Var.d();
        byte b = 22;
        boolean z4 = num != null && num2 != null && ztc.h(this.currentAccount).d().startsWith("7") && "smartglocal".equals(this.G0.native_provider) && (num2.intValue() > 22 || (num2.intValue() == 22 && num.intValue() > 1));
        String str = (String) ef1Var.a;
        if (!nlf.d(str)) {
            String replaceAll = str.trim().replaceAll("\\s+|-", "");
            if (!nlf.d(replaceAll) && replaceAll != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= replaceAll.length()) {
                        int length = replaceAll.length() - 1;
                        boolean z5 = true;
                        int i3 = 0;
                        while (true) {
                            if (length >= 0) {
                                char charAt = replaceAll.charAt(length);
                                if (!Character.isDigit(charAt)) {
                                    break;
                                }
                                int parseInt = Integer.parseInt(String.valueOf(charAt));
                                boolean z6 = !z5;
                                if (!z5) {
                                    parseInt <<= 1;
                                }
                                if (parseInt > 9) {
                                    parseInt -= 9;
                                }
                                i3 += parseInt;
                                length--;
                                z5 = z6;
                            } else if (i3 % 10 == 0) {
                                String c = ef1Var.c();
                                byte b2 = 15;
                                if (!"American Express".equals(c) ? !(!"Diners Club".equals(c) ? replaceAll.length() != 16 : replaceAll.length() != 14) : replaceAll.length() == 15) {
                                    if (!z4) {
                                        Object obj = ef1Var.m;
                                        Integer num4 = (Integer) obj;
                                        if (num4 != null && num4.intValue() >= 1 && num4.intValue() <= 12) {
                                            Object obj2 = ef1Var.n;
                                            Integer num5 = (Integer) obj2;
                                            if (num5 != null) {
                                                int a = z3f.a(num5.intValue());
                                                if (c5g.I == null) {
                                                    c5g.I = new c5g(b2);
                                                }
                                                if (a >= Calendar.getInstance().get(1)) {
                                                    Integer num6 = (Integer) obj;
                                                    if (num6 != null && num6.intValue() >= 1 && num6.intValue() <= 12 && (num3 = (Integer) obj2) != null) {
                                                        int a2 = z3f.a(num3.intValue());
                                                        if (c5g.I == null) {
                                                            c5g.I = new c5g(b2);
                                                        }
                                                        if (a2 >= Calendar.getInstance().get(1)) {
                                                            int intValue = ((Integer) obj2).intValue();
                                                            int intValue2 = ((Integer) obj).intValue();
                                                            int a3 = z3f.a(intValue);
                                                            if (c5g.I == null) {
                                                                c5g.I = new c5g(b2);
                                                            }
                                                            if (a3 >= Calendar.getInstance().get(1)) {
                                                                if (c5g.I == null) {
                                                                    c5g.I = new c5g(b2);
                                                                }
                                                                Calendar calendar = Calendar.getInstance();
                                                                if (z3f.a(intValue) != calendar.get(1) || intValue2 >= calendar.get(2) + 1) {
                                                                    z2 = false;
                                                                    z = !z2;
                                                                }
                                                            }
                                                            z2 = true;
                                                            z = !z2;
                                                        }
                                                    }
                                                    z = false;
                                                }
                                            }
                                        }
                                        S0(1);
                                        return;
                                    }
                                    if (this.m0 && this.f[2].length() == 0) {
                                        S0(2);
                                        return;
                                    }
                                    String str2 = (String) ef1Var.b;
                                    if (!nlf.d(str2)) {
                                        String trim = str2.trim();
                                        String c2 = ef1Var.c();
                                        boolean z7 = (c2 == null && trim.length() >= 3 && trim.length() <= 4) || ("American Express".equals(c2) && trim.length() == 4) || trim.length() == 3;
                                        if (trim != null) {
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 < trim.length()) {
                                                    if (!Character.isDigit(trim.charAt(i4))) {
                                                        break;
                                                    } else {
                                                        i4++;
                                                    }
                                                } else if (z7) {
                                                    if (this.k0 && this.f[4].length() == 0) {
                                                        S0(4);
                                                        return;
                                                    }
                                                    if (this.l0 && this.f[5].length() == 0) {
                                                        S0(5);
                                                        return;
                                                    }
                                                    V0(true, true);
                                                    try {
                                                        if ("stripe".equals(this.G0.native_provider)) {
                                                            String str3 = this.n0;
                                                            it8 it8Var = new it8(new pvf((byte) 27), b);
                                                            pvf.X3(str3);
                                                            hn4 hn4Var = new hn4((Object) this, (byte) 24);
                                                            try {
                                                                pvf.X3(str3);
                                                                new lvb(it8Var, str3, ef1Var, hn4Var).execute(new Void[0]);
                                                            } catch (q60 e) {
                                                                hn4Var.Q0(e);
                                                            }
                                                        } else if ("smartglocal".equals(this.G0.native_provider)) {
                                                            new ci8(this, ef1Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                                        }
                                                        return;
                                                    } catch (Exception e2) {
                                                        pj4.g(e2, true);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    S0(3);
                                    return;
                                }
                            }
                        }
                    } else if (!Character.isDigit(replaceAll.charAt(i2))) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
            i = 0;
            S0(i);
        }
        i = 0;
        S0(i);
    }

    public final void M0() {
        String str;
        if (this.U0) {
            return;
        }
        V0(false, true);
        TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = new TLRPC.TL_payments_sendPaymentForm();
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            tL_payments_sendPaymentForm.invoice = inputInvoice;
        } else if (this.R0 != null) {
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = getMessagesController().m1(this.R0.k.peer_id);
            tL_inputInvoiceMessage.msg_id = this.R0.f1();
            tL_payments_sendPaymentForm.invoice = tL_inputInvoiceMessage;
        } else {
            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
            tL_inputInvoiceSlug.slug = this.S0;
            tL_payments_sendPaymentForm.invoice = tL_inputInvoiceSlug;
        }
        tL_payments_sendPaymentForm.form_id = this.G0.form_id;
        if (ztc.h(this.currentAccount).y == null || this.C0 == null) {
            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = this.N0;
            if (tL_inputPaymentCredentialsGooglePay != null) {
                tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentialsGooglePay;
            } else {
                TLRPC.TL_inputPaymentCredentials tL_inputPaymentCredentials = new TLRPC.TL_inputPaymentCredentials();
                tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentials;
                tL_inputPaymentCredentials.save = this.Y0;
                tL_inputPaymentCredentials.data = new TLRPC.TL_dataJSON();
                tL_payments_sendPaymentForm.credentials.data.data = this.A0;
            }
        } else {
            TLRPC.TL_inputPaymentCredentialsSaved tL_inputPaymentCredentialsSaved = new TLRPC.TL_inputPaymentCredentialsSaved();
            tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentialsSaved;
            tL_inputPaymentCredentialsSaved.id = this.C0.id;
            tL_inputPaymentCredentialsSaved.tmp_password = ztc.h(this.currentAccount).y.tmp_password;
        }
        TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = this.I0;
        if (tL_payments_validatedRequestedInfo != null && (str = tL_payments_validatedRequestedInfo.id) != null) {
            tL_payments_sendPaymentForm.requested_info_id = str;
            tL_payments_sendPaymentForm.flags |= 1;
        }
        TLRPC.TL_shippingOption tL_shippingOption = this.K0;
        if (tL_shippingOption != null) {
            tL_payments_sendPaymentForm.shipping_option_id = tL_shippingOption.id;
            tL_payments_sendPaymentForm.flags |= 2;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            tL_payments_sendPaymentForm.tip_amount = l != null ? l.longValue() : 0L;
            tL_payments_sendPaymentForm.flags |= 4;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_sendPaymentForm, new ym7(this, tL_payments_sendPaymentForm, (byte) 6), (this.a1 ? 8 : 0) | 2);
    }

    public final void N0() {
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        if (this.U0) {
            return;
        }
        V0(true, true);
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo2 = new TLRPC.TL_payments_validateRequestedInfo();
        this.M0 = tL_payments_validateRequestedInfo2;
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            tL_payments_validateRequestedInfo2.invoice = inputInvoice;
        } else {
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().m1(this.R0.k.peer_id);
                tL_inputInvoiceMessage.msg_id = this.R0.f1();
                tL_payments_validateRequestedInfo = this.M0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                tL_payments_validateRequestedInfo = this.M0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
            }
            tL_payments_validateRequestedInfo2 = tL_payments_validateRequestedInfo;
        }
        tL_payments_validateRequestedInfo2.save = this.X0;
        tL_payments_validateRequestedInfo2.info = new TLRPC.TL_paymentRequestedInfo();
        if (this.G0.invoice.name_requested) {
            this.M0.info.name = this.f[6].getText().toString();
            this.M0.info.flags |= 1;
        }
        if (this.G0.invoice.phone_requested) {
            this.M0.info.phone = "+" + this.f[8].getText().toString() + this.f[9].getText().toString();
            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo = this.M0.info;
            tL_paymentRequestedInfo.flags = tL_paymentRequestedInfo.flags | 2;
        }
        if (this.G0.invoice.email_requested) {
            this.M0.info.email = this.f[7].getText().toString().trim();
            this.M0.info.flags |= 4;
        }
        byte b = 5;
        if (this.G0.invoice.shipping_address_requested) {
            this.M0.info.shipping_address = new TLRPC.TL_postAddress();
            this.M0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.M0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.M0.info.shipping_address.city = this.f[2].getText().toString();
            this.M0.info.shipping_address.state = this.f[3].getText().toString();
            TLRPC.TL_postAddress tL_postAddress = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            tL_postAddress.country_iso2 = str;
            tL_postAddress.post_code = this.f[5].getText().toString();
            this.M0.info.flags |= 8;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(this.M0, new ym7(this, this.M0, b), (this.a1 ? 8 : 0) | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        byte b = 2;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                a04 a04Var = this.W;
                try {
                    a04Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                cm.D3(2.5f, a04Var, null);
                return;
            } else {
                V0(true, true);
                TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                confirmpasswordemail.code = text;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new gh8(this, b), 10);
                return;
            }
        }
        TL_account.updatePasswordSettings updatepasswordsettings = new TL_account.updatePasswordSettings();
        if (z) {
            this.n.setVisibility(0);
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            updatepasswordsettings.new_settings = passwordinputsettings;
            passwordinputsettings.flags = 2;
            passwordinputsettings.email = "";
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
            str = null;
            obj = null;
        } else {
            obj = this.f[0].getText().toString();
            if (TextUtils.isEmpty(obj)) {
                S0(0);
                return;
            }
            if (!obj.equals(this.f[1].getText().toString())) {
                try {
                    Toast.makeText(getParentActivity(), on6.M0(2131747052, null), 0).show();
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                S0(1);
                return;
            }
            String obj2 = this.f[2].getText().toString();
            if (obj2.length() < 3) {
                S0(2);
                return;
            }
            int lastIndexOf = obj2.lastIndexOf(46);
            int lastIndexOf2 = obj2.lastIndexOf(64);
            if (lastIndexOf2 < 0 || lastIndexOf < lastIndexOf2) {
                S0(2);
                return;
            }
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
            TL_account.passwordInputSettings passwordinputsettings2 = new TL_account.passwordInputSettings();
            updatepasswordsettings.new_settings = passwordinputsettings2;
            int i = passwordinputsettings2.flags;
            passwordinputsettings2.flags = i | 1;
            passwordinputsettings2.hint = "";
            passwordinputsettings2.new_algo = this.e0.new_algo;
            passwordinputsettings2.flags = i | 3;
            passwordinputsettings2.email = obj2.trim();
            str = obj2;
        }
        V0(true, true);
        Utilities.e.b(new bn7((Object) this, z, (Object) str, (Object) obj, (Object) updatepasswordsettings, (byte) 15));
    }

    public final void P0(TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo) {
        TLRPC.TL_postAddress tL_postAddress = tL_paymentRequestedInfo.shipping_address;
        m3c[] m3cVarArr = this.c0;
        if (tL_postAddress != null) {
            String str = tL_postAddress.street_line1;
            String str2 = tL_postAddress.street_line2;
            String str3 = tL_postAddress.city;
            String str4 = tL_postAddress.state;
            String str5 = tL_postAddress.country_iso2;
            String str6 = tL_postAddress.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            ny6.v(sb, ", ", str4, ", ", str5);
            m3cVarArr[2].b(R.drawable.msg_payment_address, y40.k(sb, ", ", str6), on6.M0(2131746987, null), true);
        }
        m3cVarArr[2].setVisibility(tL_paymentRequestedInfo.shipping_address != null ? 0 : 8);
        String str7 = tL_paymentRequestedInfo.name;
        if (str7 != null) {
            m3cVarArr[3].b(R.drawable.msg_contacts, str7, on6.M0(2131747018, null), true);
        }
        m3cVarArr[3].setVisibility(tL_paymentRequestedInfo.name != null ? 0 : 8);
        if (tL_paymentRequestedInfo.phone != null) {
            m3cVarArr[4].b(R.drawable.msg_calls, om8.g().f(tL_paymentRequestedInfo.phone), on6.M0(2131747016, null), (tL_paymentRequestedInfo.email == null && this.K0 == null) ? false : true);
        }
        m3cVarArr[4].setVisibility(tL_paymentRequestedInfo.phone != null ? 0 : 8);
        String str8 = tL_paymentRequestedInfo.email;
        if (str8 != null) {
            m3cVarArr[5].b(R.drawable.msg_mention, str8, on6.M0(2131747021, null), this.K0 != null);
        }
        m3cVarArr[5].setVisibility(tL_paymentRequestedInfo.email != null ? 0 : 8);
    }

    public final void Q0(TL_account.Password password) {
        if (password == null || !password.has_password) {
            this.e0 = password;
            this.f0 = (password == null || TextUtils.isEmpty(password.email_unconfirmed_pattern)) ? false : true;
            X0();
        } else {
            if (getParentActivity() == null) {
                return;
            }
            p0();
        }
    }

    public final void R0(boolean z) {
        this.T0 = z;
        this.K = !z;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getBackButton() != null) {
            this.actionBar.getBackButton().setEnabled(!this.T0);
        }
        m3c m3cVar = this.c0[0];
        if (m3cVar != null) {
            m3cVar.setEnabled(!this.T0);
        }
    }

    public final void S0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        cm.D3(2.5f, editTextBoldCursor, null);
    }

    public final void T0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = str;
        eeVar.X = str2;
        showDialog(eeVar);
    }

    public final void U0(Runnable runnable) {
        Integer valueOf = Integer.valueOf(R.drawable.msg_payment_card);
        jz0 i = wz8.i(getParentActivity(), false, 1, null);
        i.R = on6.M0(2131747020, null);
        i.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.C0;
        if (tL_paymentSavedCredentialsCard != null) {
            arrayList.add(tL_paymentSavedCredentialsCard.title);
            arrayList2.add(valueOf);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(valueOf);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<TLRPC.TL_paymentSavedCredentialsCard> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard2 = arrayList4.get(i2);
            i2++;
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard3 = tL_paymentSavedCredentialsCard2;
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard4 = this.C0;
            if (tL_paymentSavedCredentialsCard4 == null || !Objects.equals(tL_paymentSavedCredentialsCard3.id, tL_paymentSavedCredentialsCard4.id)) {
                arrayList.add(tL_paymentSavedCredentialsCard3.title);
                arrayList2.add(valueOf);
                arrayList3.add(tL_paymentSavedCredentialsCard3);
            }
        }
        ArrayList<TLRPC.TL_paymentFormMethod> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.TL_paymentFormMethod tL_paymentFormMethod = arrayList5.get(i3);
            i3++;
            arrayList.add(tL_paymentFormMethod.title);
            arrayList2.add(Integer.valueOf(R.drawable.msg_payment_provider));
        }
        arrayList.add(on6.M0(2131747019, null));
        arrayList2.add(Integer.valueOf(R.drawable.msg_addbot));
        int[] iArr = new int[arrayList2.size()];
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            iArr[i4] = ((Integer) arrayList2.get(i4)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        jh jhVar = new jh(this, runnable, arrayList3, arrayList, (byte) 1);
        i.O = charSequenceArr;
        i.P = iArr;
        i.N = jhVar;
        showDialog(i);
    }

    public final void V0(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        byte b = 1;
        byte b2 = 0;
        if (!z || this.n == null) {
            if (this.Y != null) {
                this.w = new AnimatorSet();
                if (z2) {
                    this.s.setVisibility(0);
                    this.a0.setEnabled(false);
                    AnimatorSet animatorSet2 = this.w;
                    TextView textView = this.Y;
                    Property property = View.SCALE_X;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.1f);
                    TextView textView2 = this.Y;
                    Property property2 = View.SCALE_Y;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.1f);
                    TextView textView3 = this.Y;
                    Property property3 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<s03, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<s03, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<s03, Float>) property3, 1.0f));
                } else {
                    this.Y.setVisibility(0);
                    this.a0.setEnabled(true);
                    AnimatorSet animatorSet3 = this.w;
                    s03 s03Var = this.s;
                    Property property4 = View.SCALE_X;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(s03Var, (Property<s03, Float>) property4, 0.1f);
                    s03 s03Var2 = this.s;
                    Property property5 = View.SCALE_Y;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(s03Var2, (Property<s03, Float>) property5, 0.1f);
                    s03 s03Var3 = this.s;
                    Property property6 = View.ALPHA;
                    animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(s03Var3, (Property<s03, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property6, 1.0f));
                }
                this.w.addListener(new di8(this, z2, b));
                this.w.setDuration(150L);
                this.w.start();
                return;
            }
            return;
        }
        AnimatorSet animatorSet4 = new AnimatorSet();
        this.w = animatorSet4;
        if (z2) {
            this.r.setVisibility(0);
            this.n.setEnabled(false);
            AnimatorSet animatorSet5 = this.w;
            View contentView = this.n.getContentView();
            Property property7 = View.SCALE_X;
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(contentView, (Property<View, Float>) property7, 0.1f);
            View contentView2 = this.n.getContentView();
            Property property8 = View.SCALE_Y;
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(contentView2, (Property<View, Float>) property8, 0.1f);
            View contentView3 = this.n.getContentView();
            Property property9 = View.ALPHA;
            animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<s03, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<s03, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<s03, Float>) property9, 1.0f));
        } else if (this.x != null) {
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.r, (Property<s03, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<s03, Float>) View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<s03, Float>) View.ALPHA, 0.0f));
        } else {
            this.n.getContentView().setVisibility(0);
            this.n.setEnabled(true);
            AnimatorSet animatorSet6 = this.w;
            s03 s03Var4 = this.r;
            Property property10 = View.SCALE_X;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(s03Var4, (Property<s03, Float>) property10, 0.1f);
            s03 s03Var5 = this.r;
            Property property11 = View.SCALE_Y;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(s03Var5, (Property<s03, Float>) property11, 0.1f);
            s03 s03Var6 = this.r;
            Property property12 = View.ALPHA;
            animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(s03Var6, (Property<s03, Float>) property12, 0.0f));
            if (!isFinishing()) {
                this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property12, 1.0f));
            }
        }
        this.w.addListener(new di8(this, z2, b2));
        this.w.setDuration(150L);
        this.w.start();
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131746960, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = cm.V2(on6.a0("PaymentTransactionMessage2", null, 2131746961, str, this.t0, this.u0));
        alertDialog$Builder.j(on6.M0(2131751730, null), new lh8(this, (byte) 5));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        showDialog(eeVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            r3c[] r3cVarArr = this.Q;
            if (r3cVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                TL_account.Password password = this.e0;
                ArrayList arrayList = this.N;
                qq5[] qq5VarArr = this.M;
                z4c[] z4cVarArr = this.R;
                if (password == null) {
                    V0(true, true);
                    r3cVarArr[2].setVisibility(8);
                    z4cVarArr[0].setVisibility(8);
                    z4cVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    qq5VarArr[0].setVisibility(8);
                    qq5VarArr[1].setVisibility(8);
                    r3cVarArr[0].setVisibility(8);
                    for (int i2 = 0; i2 < 3; i2++) {
                        ((View) this.f[i2].getParent()).setVisibility(8);
                    }
                    while (i < arrayList.size()) {
                        ((View) arrayList.get(i)).setVisibility(8);
                        i++;
                    }
                    return;
                }
                V0(true, false);
                if (!this.f0) {
                    r3cVarArr[2].setVisibility(8);
                    z4cVarArr[0].setVisibility(8);
                    z4cVarArr[1].setVisibility(8);
                    r3cVarArr[1].setText(on6.M0(2131746997, null));
                    this.W.setVisibility(8);
                    qq5VarArr[0].setVisibility(0);
                    qq5VarArr[1].setVisibility(0);
                    r3cVarArr[0].setVisibility(0);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(0);
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((View) arrayList.get(i4)).setVisibility(0);
                    }
                    return;
                }
                r3c r3cVar = r3cVarArr[2];
                String str = this.e0.email_unconfirmed_pattern;
                if (str == null) {
                    str = "";
                }
                r3cVar.setText(on6.a0("EmailPasswordConfirmText2", null, 2131751158, str));
                r3cVarArr[2].setVisibility(0);
                z4cVarArr[0].setVisibility(0);
                z4cVarArr[1].setVisibility(0);
                this.W.setVisibility(0);
                r3cVarArr[1].setText("");
                qq5VarArr[0].setVisibility(8);
                qq5VarArr[1].setVisibility(8);
                r3cVarArr[0].setVisibility(8);
                for (int i5 = 0; i5 < 3; i5++) {
                    ((View) this.f[i5].getParent()).setVisibility(8);
                }
                while (i < arrayList.size()) {
                    ((View) arrayList.get(i)).setVisibility(8);
                    i++;
                }
            }
        }
    }

    public final void Y0() {
        r3c[] r3cVarArr = this.Q;
        if (r3cVarArr[0] != null) {
            aua[] auaVarArr = this.O;
            if (auaVarArr[2] != null) {
                TLRPC.PaymentForm paymentForm = this.G0;
                if ((!paymentForm.password_missing && !paymentForm.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    r3cVarArr[0].setVisibility(8);
                    aua auaVar = auaVarArr[2];
                    m7c.Z(auaVar, auaVar.getContext(), R.drawable.greydivider_bottom, j6c.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131747027, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = on6.M0(2131747026, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        r3cVarArr[0].getTextView().setMovementMethod(new yl((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new ii8(this), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                r3cVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                r3cVarArr[0].setVisibility(0);
                aua auaVar2 = auaVarArr[2];
                m7c.Z(auaVar2, auaVar2.getContext(), R.drawable.greydivider, j6c.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = o0(this.x0);
        this.V.a(on6.M0(2131746959, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(on6.a0("PaymentCheckoutPay", null, 2131747017, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(j6c.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    j6c.A1(themedColor, textView2.getBackground());
                    m7c.X(textView2, j6c.Oi, this.c1);
                } else {
                    j6c.A1(536870911 & themedColor, textView2.getBackground());
                    m7c.X(textView2, j6c.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.D6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.b7));
        hashSet.add(Integer.valueOf(j6c.a7));
        hashSet.add(Integer.valueOf(j6c.y7));
        hashSet.add(Integer.valueOf(j6c.x7));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0307, code lost:
    
        if (r15.email_requested == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0feb, code lost:
    
        if (r11.email_requested == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x1a60, code lost:
    
        if (r0 != null) goto L637;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0778  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0792  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x08de  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x080d  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0788  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x1c0e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0493  */
    /* JADX WARN: Type inference failed for: r12v222, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v223, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r8v147, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v176, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        String str;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo;
        char c;
        TLRPC.PaymentForm paymentForm;
        SpannableStringBuilder spannableStringBuilder;
        byte b;
        byte b2;
        byte b3;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo2;
        boolean z;
        int i2;
        byte b4;
        int i3;
        int i4;
        TLRPC.TL_invoice tL_invoice;
        aua auaVar;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo3;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo4;
        String str2;
        FrameLayout frameLayout;
        int i5;
        byte b5;
        String str3;
        byte b6;
        byte b7;
        TLRPC.TL_postAddress tL_postAddress;
        TLRPC.TL_postAddress tL_postAddress2;
        TLRPC.TL_postAddress tL_postAddress3;
        TLRPC.TL_postAddress tL_postAddress4;
        TLRPC.TL_postAddress tL_postAddress5;
        TLRPC.TL_postAddress tL_postAddress6;
        String str4;
        String str5;
        BufferedReader bufferedReader;
        switch (this.y0) {
            case 0:
                this.actionBar.setTitle(on6.L0(2131746981));
                break;
            case 1:
                this.actionBar.setTitle(on6.L0(2131746980));
                break;
            case 2:
            case 3:
                TLRPC.TL_paymentFormMethod tL_paymentFormMethod = this.J0;
                if (tL_paymentFormMethod != null && !TextUtils.isEmpty(tL_paymentFormMethod.title)) {
                    this.actionBar.setTitle(this.J0.title);
                    break;
                } else {
                    this.actionBar.setTitle(on6.L0(2131747031));
                    break;
                }
                break;
            case 4:
                boolean z2 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z2) {
                    aVar.setTitle("Test ".concat(on6.L0(2131747024)));
                    break;
                } else {
                    aVar.setTitle(on6.L0(2131747024));
                    break;
                }
            case 5:
                boolean z3 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z3) {
                    aVar2.setTitle("Test ".concat(on6.L0(2131746988)));
                    break;
                } else {
                    aVar2.setTitle(on6.L0(2131746988));
                    break;
                }
            case 6:
                this.actionBar.setTitle(on6.L0(2131746999));
                break;
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new yh8(this));
        s6 w = this.actionBar.w();
        byte b8 = this.y0;
        int i6 = 6;
        final byte b9 = 3;
        if (b8 == 0 || b8 == 1 || b8 == 2 || b8 == 3 || b8 == 4 || b8 == 6) {
            this.n = w.g(1, R.drawable.ic_ab_done, cm.M(56.0f), on6.L0(2131751313));
            s03 s03Var = new s03(context, 1);
            this.r = s03Var;
            s03Var.setAlpha(0.0f);
            this.r.setScaleX(0.1f);
            this.r.setScaleY(0.1f);
            this.r.setVisibility(4);
            this.n.addView(this.r, zdf.c(-1.0f, -1));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.fragmentView = frameLayout2;
        m7c.h(j6c.U6, getResourceProvider(), frameLayout2);
        ScrollView scrollView = new ScrollView(context);
        this.I = scrollView;
        scrollView.setFillViewport(true);
        cm.x3(this.I, getThemedColor(j6c.m8));
        frameLayout2.addView(this.I, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, this.y0 == 4 ? 48.0f : 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        int i7 = 0;
        this.U.setClipChildren(false);
        int i8 = -2;
        this.I.addView(this.U, new FrameLayout.LayoutParams(-1, -2));
        byte b10 = this.y0;
        String str6 = "";
        byte b11 = 9;
        int i9 = 1;
        String str7 = null;
        if (b10 == 0) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            } catch (Exception e) {
                e = e;
                i2 = i7;
            }
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    String[] split = readLine.split(";");
                    this.a.add(i7, split[2]);
                    i2 = i7;
                    try {
                        this.b.put(split[2], split[i2]);
                        this.c.put(split[i2], split[2]);
                        hashMap2.put(split[1], split[2]);
                        if (split.length > 3) {
                            this.d.put(split[i2], split[3]);
                        }
                        hashMap.put(split[1], split[2]);
                        i7 = i2;
                    } catch (Exception e2) {
                        e = e2;
                    }
                } else {
                    i2 = i7;
                    bufferedReader.close();
                    Collections.sort(this.a, new wa((byte) 9));
                    b4 = 10;
                    this.f = new EditTextBoldCursor[10];
                    i3 = i2;
                    while (i3 < b4) {
                        if (i3 == 0) {
                            this.M[i2] = new qq5(context, this.c1);
                            m7c.h(j6c.X5, getResourceProvider(), this.M[i2]);
                            this.M[i2].setText(on6.L0(2131746987));
                            this.U.addView(this.M[i2], zdf.o(-1, -2));
                        } else if (i3 == i6) {
                            this.O[i2] = new aua(context, (Object) null);
                            this.U.addView(this.O[i2], zdf.o(-1, -2));
                            this.M[i9] = new qq5(context, this.c1);
                            m7c.h(j6c.X5, getResourceProvider(), this.M[i9]);
                            this.M[i9].setText(on6.L0(2131746977));
                            this.U.addView(this.M[i9], zdf.o(-1, -2));
                        }
                        if (i3 == 8) {
                            ?? linearLayout2 = new LinearLayout(context);
                            ?? r12 = i2;
                            linearLayout2.setClipChildren(r12);
                            linearLayout2.setOrientation(r12 == true ? 1 : 0);
                            this.U.addView(linearLayout2, zdf.o(-1, 50));
                            m7c.h(j6c.X5, getResourceProvider(), linearLayout2);
                            frameLayout = linearLayout2;
                        } else if (i3 == b11) {
                            frameLayout = (ViewGroup) this.f[8].getParent();
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            this.U.addView(frameLayout, zdf.o(-1, 50));
                            int i10 = j6c.X5;
                            m7c.h(i10, getResourceProvider(), frameLayout);
                            int i11 = i3 != 5 ? i9 : 0;
                            if (i11 != 0) {
                                if (i3 == 7 && !this.G0.invoice.phone_requested) {
                                    i5 = i6;
                                } else if (i3 == i6) {
                                    TLRPC.TL_invoice tL_invoice2 = this.G0.invoice;
                                    i5 = i6;
                                    if (!tL_invoice2.phone_requested) {
                                    }
                                    if (i11 != 0) {
                                        q92 q92Var = new q92(context, (byte) 16);
                                        m7c.h(i10, getResourceProvider(), q92Var);
                                        this.N.add(q92Var);
                                        frameLayout.addView(q92Var, new FrameLayout.LayoutParams(-1, i9, 83));
                                    }
                                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                                    if (i3 != b11) {
                                        editTextBoldCursorArr[i3] = new kr5(context);
                                    } else {
                                        editTextBoldCursorArr[i3] = new EditTextBoldCursor(context);
                                    }
                                    this.f[i3].setTag(Integer.valueOf(i3));
                                    this.f[i3].setTextSize(1, 16.0f);
                                    m7c.D(this.f[i3], j6c.B6, getResourceProvider());
                                    EditTextBoldCursor editTextBoldCursor = this.f[i3];
                                    int i12 = j6c.A6;
                                    m7c.X(editTextBoldCursor, i12, getResourceProvider());
                                    this.f[i3].setBackgroundDrawable(null);
                                    m7c.v(this.f[i3], i12, getResourceProvider());
                                    this.f[i3].setCursorSize(cm.M(20.0f));
                                    this.f[i3].setCursorWidth(1.5f);
                                    if (i3 == 4) {
                                        final byte b12 = 0;
                                        this.f[i3].setOnTouchListener(new View.OnTouchListener(this) { // from class: kh8
                                            public final /* synthetic */ p b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // android.view.View.OnTouchListener
                                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                                byte b13 = b12;
                                                p pVar = this.b;
                                                switch (b13) {
                                                    case 0:
                                                        if (pVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                g23 g23Var = new g23(null, false);
                                                                g23Var.n = true;
                                                                g23Var.r = new lh8(pVar, (byte) 4);
                                                                pVar.presentFragment(g23Var);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (pVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                g23 g23Var2 = new g23(null, false);
                                                                g23Var2.n = true;
                                                                g23Var2.r = new lh8(pVar, (byte) 2);
                                                                pVar.presentFragment(g23Var2);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                }
                                                return true;
                                            }
                                        });
                                        this.f[i3].setInputType(0);
                                    }
                                    if (i3 != b11 || i3 == 8) {
                                        this.f[i3].setInputType(b9);
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.f;
                                        if (i3 == 7) {
                                            editTextBoldCursorArr2[i3].setInputType(1);
                                        } else {
                                            editTextBoldCursorArr2[i3].setInputType(16385);
                                        }
                                    }
                                    this.f[i3].setImeOptions(268435461);
                                    switch (i3) {
                                        case 0:
                                            this.f[i3].setHint(on6.L0(2131746986));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo5 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo5 != null && (tL_postAddress = tL_paymentRequestedInfo5.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress.street_line1);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            this.f[i3].setHint(on6.L0(2131746985));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo6 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo6 != null && (tL_postAddress2 = tL_paymentRequestedInfo6.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress2.street_line2);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            this.f[i3].setHint(on6.L0(2131746984));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo7 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo7 != null && (tL_postAddress3 = tL_paymentRequestedInfo7.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress3.city);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            this.f[i3].setHint(on6.L0(2131746974));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo8 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo8 != null && (tL_postAddress4 = tL_paymentRequestedInfo8.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress4.state);
                                                break;
                                            }
                                            break;
                                        case 4:
                                            this.f[i3].setHint(on6.L0(2131746983));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo9 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo9 != null && (tL_postAddress5 = tL_paymentRequestedInfo9.shipping_address) != null) {
                                                String str8 = (String) hashMap2.get(tL_postAddress5.country_iso2);
                                                String str9 = this.G0.saved_info.shipping_address.country_iso2;
                                                this.F0 = str9;
                                                EditTextBoldCursor editTextBoldCursor2 = this.f[i3];
                                                if (str8 == null) {
                                                    str8 = str9;
                                                }
                                                editTextBoldCursor2.setText(str8);
                                                break;
                                            }
                                            break;
                                        case 5:
                                            this.f[i3].setHint(on6.L0(2131746973));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo10 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo10 != null && (tL_postAddress6 = tL_paymentRequestedInfo10.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress6.post_code);
                                                break;
                                            }
                                            break;
                                        case 6:
                                            this.f[i3].setHint(on6.L0(2131746979));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo11 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo11 != null && (str4 = tL_paymentRequestedInfo11.name) != null) {
                                                this.f[i3].setText(str4);
                                                break;
                                            }
                                            break;
                                        case 7:
                                            this.f[i3].setHint(on6.L0(2131746982));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo12 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo12 != null && (str5 = tL_paymentRequestedInfo12.email) != null) {
                                                this.f[i3].setText(str5);
                                                break;
                                            }
                                            break;
                                    }
                                    EditTextBoldCursor editTextBoldCursor3 = this.f[i3];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    if (i3 != 8) {
                                        TextView textView = new TextView(context);
                                        this.L = textView;
                                        textView.setText("+");
                                        m7c.X(this.L, i12, getResourceProvider());
                                        this.L.setTextSize(1, 16.0f);
                                        frameLayout.addView(this.L, zdf.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                                        this.f[i3].setPadding(cm.M(10.0f), 0, 0, 0);
                                        this.f[i3].setGravity(19);
                                        this.f[i3].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                                        frameLayout.addView(this.f[i3], zdf.k(0.0f, 12.0f, 21.0f, 6.0f, 55, -2));
                                        this.f[i3].addTextChangedListener(new zh8(this, (byte) 1));
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.f;
                                        if (i3 == b11) {
                                            editTextBoldCursorArr3[i3].setPadding(0, 0, 0, 0);
                                            this.f[i3].setGravity(19);
                                            frameLayout.addView(this.f[i3], zdf.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                                            this.f[i3].addTextChangedListener(new nn2(this, (byte) 4));
                                        } else {
                                            editTextBoldCursorArr3[i3].setPadding(0, 0, 0, cm.M(6.0f));
                                            this.f[i3].setGravity(on6.a0 ? (byte) 5 : b9);
                                            frameLayout.addView(this.f[i3], zdf.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                                        }
                                    }
                                    this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ih8
                                        public final /* synthetic */ p b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView2, int i13, KeyEvent keyEvent) {
                                            byte b13 = b9;
                                            p pVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    if (i13 == 6) {
                                                        pVar.n.performClick();
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (i13 == 6) {
                                                        pVar.O0(false);
                                                        break;
                                                    }
                                                    break;
                                                case 2:
                                                    if (i13 != 6) {
                                                        if (i13 == 5) {
                                                            int intValue = ((Integer) textView2.getTag()).intValue();
                                                            if (intValue != 0) {
                                                                if (intValue == 1) {
                                                                    pVar.f[2].requestFocus();
                                                                    break;
                                                                }
                                                            } else {
                                                                pVar.f[1].requestFocus();
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        pVar.n.performClick();
                                                        break;
                                                    }
                                                    break;
                                                case 3:
                                                    if (i13 == 5) {
                                                        int intValue2 = ((Integer) textView2.getTag()).intValue();
                                                        while (true) {
                                                            intValue2++;
                                                            EditTextBoldCursor[] editTextBoldCursorArr4 = pVar.f;
                                                            if (intValue2 < editTextBoldCursorArr4.length) {
                                                                if (intValue2 != 4 && ((View) editTextBoldCursorArr4[intValue2].getParent()).getVisibility() == 0) {
                                                                    pVar.f[intValue2].requestFocus();
                                                                }
                                                            }
                                                        }
                                                    } else if (i13 == 6) {
                                                        pVar.n.performClick();
                                                    }
                                                    break;
                                                default:
                                                    if (i13 == 5) {
                                                        int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                        while (true) {
                                                            int i14 = intValue3 + 1;
                                                            EditTextBoldCursor[] editTextBoldCursorArr5 = pVar.f;
                                                            if (i14 < editTextBoldCursorArr5.length) {
                                                                intValue3 = i14 == 4 ? intValue3 + 2 : i14;
                                                                if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                    pVar.f[intValue3].requestFocus();
                                                                }
                                                            }
                                                        }
                                                    } else if (i13 == 6) {
                                                        pVar.n.performClick();
                                                    }
                                                    break;
                                            }
                                            return true;
                                        }
                                    });
                                    if (i3 != b11) {
                                        TLRPC.TL_invoice tL_invoice3 = this.G0.invoice;
                                        if (tL_invoice3.email_to_provider || tL_invoice3.phone_to_provider) {
                                            TLRPC.User user = null;
                                            int i13 = 0;
                                            while (i13 < this.G0.users.size()) {
                                                TLRPC.User user2 = this.G0.users.get(i13);
                                                String str10 = str6;
                                                byte b13 = b11;
                                                byte b14 = b9;
                                                if (user2.id == this.G0.provider_id) {
                                                    user = user2;
                                                }
                                                i13++;
                                                str6 = str10;
                                                b11 = b13;
                                                b9 = b14;
                                            }
                                            b5 = b11;
                                            str3 = str6;
                                            b6 = b9;
                                            String n = user != null ? gz2.n(user.first_name, user.last_name) : str3;
                                            this.Q[1] = new r3c(context, this.c1);
                                            m7c.Z(this.Q[1], context, R.drawable.greydivider_bottom, j6c.V6);
                                            this.U.addView(this.Q[1], zdf.o(-1, -2));
                                            TLRPC.TL_invoice tL_invoice4 = this.G0.invoice;
                                            boolean z4 = tL_invoice4.email_to_provider;
                                            if (z4 && tL_invoice4.phone_to_provider) {
                                                this.Q[1].setText(on6.Y(2131746991, "PaymentPhoneEmailToProvider", n));
                                            } else {
                                                r3c[] r3cVarArr = this.Q;
                                                if (z4) {
                                                    r3cVarArr[1].setText(on6.Y(2131747009, "PaymentEmailToProvider", n));
                                                } else {
                                                    r3cVarArr[1].setText(on6.Y(2131746990, "PaymentPhoneToProvider", n));
                                                }
                                            }
                                        } else {
                                            this.O[1] = new aua(context, (Object) null);
                                            this.U.addView(this.O[1], zdf.o(-1, -2));
                                            b5 = b11;
                                            str3 = str6;
                                            b6 = b9;
                                        }
                                        f3c f3cVar = new f3c(context, this.c1);
                                        this.P = f3cVar;
                                        m7c.Q(f3cVar, j6c.K0(true), m7c.M(j6c.X5), m7c.M(j6c.c6));
                                        this.P.f(on6.L0(2131746976), this.X0, false);
                                        this.U.addView(this.P, zdf.o(-1, -2));
                                        b7 = 10;
                                        this.P.setOnClickListener(new jh8(this, b7));
                                        this.Q[0] = new r3c(context, this.c1);
                                        m7c.Z(this.Q[0], context, R.drawable.greydivider_bottom, j6c.V6);
                                        this.Q[0].setText(on6.L0(2131746975));
                                        this.U.addView(this.Q[0], zdf.o(-1, -2));
                                    } else {
                                        b5 = b11;
                                        str3 = str6;
                                        b6 = b9;
                                        b7 = 10;
                                    }
                                    i3++;
                                    b4 = b7;
                                    str6 = str3;
                                    i6 = i5;
                                    b11 = b5;
                                    b9 = b6;
                                    i9 = 1;
                                    i2 = 0;
                                }
                                i11 = 0;
                                if (i11 != 0) {
                                }
                                EditTextBoldCursor[] editTextBoldCursorArr4 = this.f;
                                if (i3 != b11) {
                                }
                                this.f[i3].setTag(Integer.valueOf(i3));
                                this.f[i3].setTextSize(1, 16.0f);
                                m7c.D(this.f[i3], j6c.B6, getResourceProvider());
                                EditTextBoldCursor editTextBoldCursor4 = this.f[i3];
                                int i122 = j6c.A6;
                                m7c.X(editTextBoldCursor4, i122, getResourceProvider());
                                this.f[i3].setBackgroundDrawable(null);
                                m7c.v(this.f[i3], i122, getResourceProvider());
                                this.f[i3].setCursorSize(cm.M(20.0f));
                                this.f[i3].setCursorWidth(1.5f);
                                if (i3 == 4) {
                                }
                                if (i3 != b11) {
                                }
                                this.f[i3].setInputType(b9);
                                this.f[i3].setImeOptions(268435461);
                                switch (i3) {
                                }
                                EditTextBoldCursor editTextBoldCursor32 = this.f[i3];
                                editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
                                if (i3 != 8) {
                                }
                                this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ih8
                                    public final /* synthetic */ p b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView2, int i132, KeyEvent keyEvent) {
                                        byte b132 = b9;
                                        p pVar = this.b;
                                        switch (b132) {
                                            case 0:
                                                if (i132 == 6) {
                                                    pVar.n.performClick();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (i132 == 6) {
                                                    pVar.O0(false);
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                if (i132 != 6) {
                                                    if (i132 == 5) {
                                                        int intValue = ((Integer) textView2.getTag()).intValue();
                                                        if (intValue != 0) {
                                                            if (intValue == 1) {
                                                                pVar.f[2].requestFocus();
                                                                break;
                                                            }
                                                        } else {
                                                            pVar.f[1].requestFocus();
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    pVar.n.performClick();
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                if (i132 == 5) {
                                                    int intValue2 = ((Integer) textView2.getTag()).intValue();
                                                    while (true) {
                                                        intValue2++;
                                                        EditTextBoldCursor[] editTextBoldCursorArr42 = pVar.f;
                                                        if (intValue2 < editTextBoldCursorArr42.length) {
                                                            if (intValue2 != 4 && ((View) editTextBoldCursorArr42[intValue2].getParent()).getVisibility() == 0) {
                                                                pVar.f[intValue2].requestFocus();
                                                            }
                                                        }
                                                    }
                                                } else if (i132 == 6) {
                                                    pVar.n.performClick();
                                                }
                                                break;
                                            default:
                                                if (i132 == 5) {
                                                    int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                    while (true) {
                                                        int i14 = intValue3 + 1;
                                                        EditTextBoldCursor[] editTextBoldCursorArr5 = pVar.f;
                                                        if (i14 < editTextBoldCursorArr5.length) {
                                                            intValue3 = i14 == 4 ? intValue3 + 2 : i14;
                                                            if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                pVar.f[intValue3].requestFocus();
                                                            }
                                                        }
                                                    }
                                                } else if (i132 == 6) {
                                                    pVar.n.performClick();
                                                }
                                                break;
                                        }
                                        return true;
                                    }
                                });
                                if (i3 != b11) {
                                }
                                i3++;
                                b4 = b7;
                                str6 = str3;
                                i6 = i5;
                                b11 = b5;
                                b9 = b6;
                                i9 = 1;
                                i2 = 0;
                            }
                            i5 = i6;
                            if (i11 != 0) {
                            }
                            EditTextBoldCursor[] editTextBoldCursorArr42 = this.f;
                            if (i3 != b11) {
                            }
                            this.f[i3].setTag(Integer.valueOf(i3));
                            this.f[i3].setTextSize(1, 16.0f);
                            m7c.D(this.f[i3], j6c.B6, getResourceProvider());
                            EditTextBoldCursor editTextBoldCursor42 = this.f[i3];
                            int i1222 = j6c.A6;
                            m7c.X(editTextBoldCursor42, i1222, getResourceProvider());
                            this.f[i3].setBackgroundDrawable(null);
                            m7c.v(this.f[i3], i1222, getResourceProvider());
                            this.f[i3].setCursorSize(cm.M(20.0f));
                            this.f[i3].setCursorWidth(1.5f);
                            if (i3 == 4) {
                            }
                            if (i3 != b11) {
                            }
                            this.f[i3].setInputType(b9);
                            this.f[i3].setImeOptions(268435461);
                            switch (i3) {
                            }
                            EditTextBoldCursor editTextBoldCursor322 = this.f[i3];
                            editTextBoldCursor322.setSelection(editTextBoldCursor322.length());
                            if (i3 != 8) {
                            }
                            this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ih8
                                public final /* synthetic */ p b;

                                {
                                    this.b = this;
                                }

                                @Override // android.widget.TextView.OnEditorActionListener
                                public final boolean onEditorAction(TextView textView2, int i132, KeyEvent keyEvent) {
                                    byte b132 = b9;
                                    p pVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (i132 == 6) {
                                                pVar.n.performClick();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (i132 == 6) {
                                                pVar.O0(false);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (i132 != 6) {
                                                if (i132 == 5) {
                                                    int intValue = ((Integer) textView2.getTag()).intValue();
                                                    if (intValue != 0) {
                                                        if (intValue == 1) {
                                                            pVar.f[2].requestFocus();
                                                            break;
                                                        }
                                                    } else {
                                                        pVar.f[1].requestFocus();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                pVar.n.performClick();
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (i132 == 5) {
                                                int intValue2 = ((Integer) textView2.getTag()).intValue();
                                                while (true) {
                                                    intValue2++;
                                                    EditTextBoldCursor[] editTextBoldCursorArr422 = pVar.f;
                                                    if (intValue2 < editTextBoldCursorArr422.length) {
                                                        if (intValue2 != 4 && ((View) editTextBoldCursorArr422[intValue2].getParent()).getVisibility() == 0) {
                                                            pVar.f[intValue2].requestFocus();
                                                        }
                                                    }
                                                }
                                            } else if (i132 == 6) {
                                                pVar.n.performClick();
                                            }
                                            break;
                                        default:
                                            if (i132 == 5) {
                                                int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                while (true) {
                                                    int i14 = intValue3 + 1;
                                                    EditTextBoldCursor[] editTextBoldCursorArr5 = pVar.f;
                                                    if (i14 < editTextBoldCursorArr5.length) {
                                                        intValue3 = i14 == 4 ? intValue3 + 2 : i14;
                                                        if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                            pVar.f[intValue3].requestFocus();
                                                        }
                                                    }
                                                }
                                            } else if (i132 == 6) {
                                                pVar.n.performClick();
                                            }
                                            break;
                                    }
                                    return true;
                                }
                            });
                            if (i3 != b11) {
                            }
                            i3++;
                            b4 = b7;
                            str6 = str3;
                            i6 = i5;
                            b11 = b5;
                            b9 = b6;
                            i9 = 1;
                            i2 = 0;
                        }
                        i5 = i6;
                        EditTextBoldCursor[] editTextBoldCursorArr422 = this.f;
                        if (i3 != b11) {
                        }
                        this.f[i3].setTag(Integer.valueOf(i3));
                        this.f[i3].setTextSize(1, 16.0f);
                        m7c.D(this.f[i3], j6c.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor422 = this.f[i3];
                        int i12222 = j6c.A6;
                        m7c.X(editTextBoldCursor422, i12222, getResourceProvider());
                        this.f[i3].setBackgroundDrawable(null);
                        m7c.v(this.f[i3], i12222, getResourceProvider());
                        this.f[i3].setCursorSize(cm.M(20.0f));
                        this.f[i3].setCursorWidth(1.5f);
                        if (i3 == 4) {
                        }
                        if (i3 != b11) {
                        }
                        this.f[i3].setInputType(b9);
                        this.f[i3].setImeOptions(268435461);
                        switch (i3) {
                        }
                        EditTextBoldCursor editTextBoldCursor3222 = this.f[i3];
                        editTextBoldCursor3222.setSelection(editTextBoldCursor3222.length());
                        if (i3 != 8) {
                        }
                        this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ih8
                            public final /* synthetic */ p b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i132, KeyEvent keyEvent) {
                                byte b132 = b9;
                                p pVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i132 == 6) {
                                            pVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i132 == 6) {
                                            pVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i132 != 6) {
                                            if (i132 == 5) {
                                                int intValue = ((Integer) textView2.getTag()).intValue();
                                                if (intValue != 0) {
                                                    if (intValue == 1) {
                                                        pVar.f[2].requestFocus();
                                                        break;
                                                    }
                                                } else {
                                                    pVar.f[1].requestFocus();
                                                    break;
                                                }
                                            }
                                        } else {
                                            pVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (i132 == 5) {
                                            int intValue2 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                intValue2++;
                                                EditTextBoldCursor[] editTextBoldCursorArr4222 = pVar.f;
                                                if (intValue2 < editTextBoldCursorArr4222.length) {
                                                    if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                        pVar.f[intValue2].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i132 == 6) {
                                            pVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i132 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i14 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr5 = pVar.f;
                                                if (i14 < editTextBoldCursorArr5.length) {
                                                    intValue3 = i14 == 4 ? intValue3 + 2 : i14;
                                                    if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                        pVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i132 == 6) {
                                            pVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i3 != b11) {
                        }
                        i3++;
                        b4 = b7;
                        str6 = str3;
                        i6 = i5;
                        b11 = b5;
                        b9 = b6;
                        i9 = 1;
                        i2 = 0;
                    }
                    byte b15 = b11;
                    int i14 = i6;
                    byte b16 = b9;
                    if (this.G0.invoice.name_requested) {
                        i4 = 8;
                        ((ViewGroup) this.f[i14].getParent()).setVisibility(8);
                    } else {
                        i4 = 8;
                    }
                    if (!this.G0.invoice.phone_requested) {
                        ((ViewGroup) this.f[i4].getParent()).setVisibility(i4);
                    }
                    if (!this.G0.invoice.email_requested) {
                        ((ViewGroup) this.f[7].getParent()).setVisibility(i4);
                    }
                    tL_invoice = this.G0.invoice;
                    if (!tL_invoice.phone_requested) {
                        this.f[b15].setImeOptions(268435462);
                    } else if (tL_invoice.email_requested) {
                        this.f[7].setImeOptions(268435462);
                    } else {
                        boolean z5 = tL_invoice.name_requested;
                        EditTextBoldCursor[] editTextBoldCursorArr5 = this.f;
                        if (z5) {
                            editTextBoldCursorArr5[i14].setImeOptions(268435462);
                        } else {
                            editTextBoldCursorArr5[5].setImeOptions(268435462);
                        }
                    }
                    auaVar = this.O[1];
                    if (auaVar == null) {
                        TLRPC.TL_invoice tL_invoice5 = this.G0.invoice;
                        auaVar.setVisibility((tL_invoice5.name_requested || tL_invoice5.phone_requested || tL_invoice5.email_requested) ? 0 : 8);
                    } else {
                        r3c r3cVar = this.Q[1];
                        if (r3cVar != null) {
                            TLRPC.TL_invoice tL_invoice6 = this.G0.invoice;
                            r3cVar.setVisibility((tL_invoice6.name_requested || tL_invoice6.phone_requested || tL_invoice6.email_requested) ? 0 : 8);
                        }
                    }
                    qq5 qq5Var = this.M[1];
                    TLRPC.TL_invoice tL_invoice7 = this.G0.invoice;
                    qq5Var.setVisibility((!tL_invoice7.name_requested || tL_invoice7.phone_requested || tL_invoice7.email_requested) ? 0 : 8);
                    if (!this.G0.invoice.shipping_address_requested) {
                        this.M[0].setVisibility(8);
                        this.O[0].setVisibility(8);
                        ((ViewGroup) this.f[0].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[1].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[2].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[b16].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[4].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[5].getParent()).setVisibility(8);
                    }
                    tL_paymentRequestedInfo3 = this.G0.saved_info;
                    if (tL_paymentRequestedInfo3 != null || TextUtils.isEmpty(tL_paymentRequestedInfo3.phone)) {
                        j0(null);
                    } else {
                        j0(this.G0.saved_info.phone);
                    }
                    if (this.f[8].length() == 0) {
                        TLRPC.PaymentForm paymentForm2 = this.G0;
                        if (paymentForm2.invoice.phone_requested && ((tL_paymentRequestedInfo4 = paymentForm2.saved_info) == null || TextUtils.isEmpty(tL_paymentRequestedInfo4.phone))) {
                            try {
                                TelephonyManager telephonyManager = (TelephonyManager) org.telegram.messenger.a.b.getSystemService("phone");
                                if (telephonyManager != null) {
                                    str7 = telephonyManager.getSimCountryIso().toUpperCase();
                                }
                            } catch (Exception e3) {
                                pj4.f(e3);
                            }
                            if (str7 != null && (str2 = (String) hashMap.get(str7)) != null && this.a.indexOf(str2) != -1) {
                                this.f[8].setText((CharSequence) this.b.get(str2));
                            }
                        }
                    }
                }
                e = e2;
                pj4.f(e);
                Collections.sort(this.a, new wa((byte) 9));
                b4 = 10;
                this.f = new EditTextBoldCursor[10];
                i3 = i2;
                while (i3 < b4) {
                }
                byte b152 = b11;
                int i142 = i6;
                byte b162 = b9;
                if (this.G0.invoice.name_requested) {
                }
                if (!this.G0.invoice.phone_requested) {
                }
                if (!this.G0.invoice.email_requested) {
                }
                tL_invoice = this.G0.invoice;
                if (!tL_invoice.phone_requested) {
                }
                auaVar = this.O[1];
                if (auaVar == null) {
                }
                qq5 qq5Var2 = this.M[1];
                TLRPC.TL_invoice tL_invoice72 = this.G0.invoice;
                qq5Var2.setVisibility((!tL_invoice72.name_requested || tL_invoice72.phone_requested || tL_invoice72.email_requested) ? 0 : 8);
                if (!this.G0.invoice.shipping_address_requested) {
                }
                tL_paymentRequestedInfo3 = this.G0.saved_info;
                if (tL_paymentRequestedInfo3 != null) {
                }
                j0(null);
                if (this.f[8].length() == 0) {
                }
            }
        } else {
            int i15 = 3;
            byte b17 = 12;
            byte b18 = 17;
            int i16 = 2131747025;
            if (b10 == 2) {
                if (this.G0.native_params != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.G0.native_params.data);
                        String optString = jSONObject.optString("google_pay_public_key");
                        if (!TextUtils.isEmpty(optString)) {
                            this.O0 = optString;
                        }
                        this.P0 = jSONObject.optString("acquirer_bank_country");
                        this.Q0 = jSONObject.optJSONObject("gpay_parameters");
                    } catch (Exception e4) {
                        pj4.f(e4);
                    }
                }
                if (this.W0 || this.J0 != null) {
                    if (this.O0 != null || this.Q0 != null) {
                        r0(context);
                    }
                    i0(context);
                    this.U.addView(this.S, zdf.o(-1, 50));
                    this.D0 = true;
                    V0(true, true);
                    this.r.setVisibility(0);
                    this.n.setEnabled(false);
                    this.n.getContentView().setVisibility(4);
                    cm.u(context, true);
                    ei8 ei8Var = new ei8(this, context);
                    this.x = ei8Var;
                    ei8Var.getSettings().setJavaScriptEnabled(true);
                    this.x.getSettings().setDomStorageEnabled(true);
                    this.x.getSettings().setSupportZoom(true);
                    this.x.getSettings().setBuiltInZoomControls(true);
                    this.x.getSettings().setDisplayZoomControls(false);
                    this.x.getSettings().setUseWideViewPort(true);
                    this.x.getSettings().setMixedContentMode(0);
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                    this.x.addJavascriptInterface(new PaymentFormActivity$TelegramWebviewProxy(this), "TelegramWebviewProxy");
                    this.x.setWebViewClient(new xh8(this, context, (byte) 1));
                    this.U.addView(this.x, zdf.c(-2.0f, -1));
                    this.O[2] = new aua(context, (Object) null);
                    this.U.addView(this.O[2], zdf.o(-1, -2));
                    f3c f3cVar2 = new f3c(context, this.c1);
                    this.P = f3cVar2;
                    m7c.Q(f3cVar2, j6c.K0(true), m7c.M(j6c.X5), m7c.M(j6c.c6));
                    this.P.f(on6.L0(2131747028), this.Y0, false);
                    this.U.addView(this.P, zdf.o(-1, -2));
                    this.P.setOnClickListener(new jh8(this, (byte) 11));
                    this.Q[0] = new r3c(context, this.c1);
                    m7c.Z(this.Q[0], context, R.drawable.greydivider_bottom, j6c.V6);
                    Y0();
                    this.U.addView(this.Q[0], zdf.o(-1, -2));
                } else {
                    if (this.G0.native_params != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(this.G0.native_params.data);
                            try {
                                this.k0 = jSONObject2.getBoolean("need_country");
                            } catch (Exception unused) {
                                this.k0 = false;
                            }
                            try {
                                this.l0 = jSONObject2.getBoolean("need_zip");
                            } catch (Exception unused2) {
                                this.l0 = false;
                            }
                            try {
                                this.m0 = jSONObject2.getBoolean("need_cardholder_name");
                            } catch (Exception unused3) {
                                this.m0 = false;
                            }
                            if (jSONObject2.has("public_token")) {
                                this.n0 = jSONObject2.getString("public_token");
                            } else {
                                try {
                                    this.n0 = jSONObject2.getString("publishable_key");
                                } catch (Exception unused4) {
                                    this.n0 = "";
                                }
                            }
                            this.o0 = !jSONObject2.optBoolean("google_pay_hidden", false);
                        } catch (Exception e5) {
                            pj4.f(e5);
                        }
                    }
                    if (this.o0 && ((!TextUtils.isEmpty(this.n0) && "stripe".equals(this.G0.native_provider)) || this.Q0 != null)) {
                        r0(context);
                    }
                    int i17 = 6;
                    this.f = new EditTextBoldCursor[6];
                    int i18 = 0;
                    while (i18 < i17) {
                        if (i18 == 0) {
                            this.M[0] = new qq5(context, this.c1);
                            m7c.h(j6c.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(on6.L0(i16));
                            this.U.addView(this.M[0], zdf.o(-1, -2));
                        } else if (i18 == 4) {
                            this.M[1] = new qq5(context, this.c1);
                            m7c.h(j6c.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(on6.L0(2131747034));
                            this.U.addView(this.M[1], zdf.o(-1, -2));
                        }
                        boolean z6 = (i18 == i15 || i18 == 5 || (i18 == 4 && !this.l0)) ? false : true;
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setClipChildren(false);
                        int i19 = j6c.X5;
                        m7c.h(i19, getResourceProvider(), frameLayout3);
                        this.U.addView(frameLayout3, zdf.o(-1, 50));
                        this.f[i18] = new EditTextBoldCursor(context);
                        this.f[i18].setTag(Integer.valueOf(i18));
                        this.f[i18].setTextSize(1, 16.0f);
                        m7c.D(this.f[i18], j6c.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor5 = this.f[i18];
                        int i20 = j6c.A6;
                        m7c.X(editTextBoldCursor5, i20, getResourceProvider());
                        this.f[i18].setBackgroundDrawable(null);
                        m7c.v(this.f[i18], i20, getResourceProvider());
                        this.f[i18].setCursorSize(cm.M(20.0f));
                        this.f[i18].setCursorWidth(1.5f);
                        if (i18 == 3) {
                            this.f[i18].setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
                            this.f[i18].setInputType(v18.N1);
                            this.f[i18].setTypeface(Typeface.DEFAULT);
                            this.f[i18].setTransformationMethod(PasswordTransformationMethod.getInstance());
                        } else if (i18 == 0) {
                            this.f[i18].setInputType(3);
                        } else if (i18 == 4) {
                            final byte b19 = 1;
                            this.f[i18].setOnTouchListener(new View.OnTouchListener(this) { // from class: kh8
                                public final /* synthetic */ p b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view, MotionEvent motionEvent) {
                                    byte b132 = b19;
                                    p pVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (pVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    g23 g23Var = new g23(null, false);
                                                    g23Var.n = true;
                                                    g23Var.r = new lh8(pVar, (byte) 4);
                                                    pVar.presentFragment(g23Var);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                        default:
                                            if (pVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    g23 g23Var2 = new g23(null, false);
                                                    g23Var2.n = true;
                                                    g23Var2.r = new lh8(pVar, (byte) 2);
                                                    pVar.presentFragment(g23Var2);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                    }
                                    return true;
                                }
                            });
                            this.f[i18].setInputType(0);
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr6 = this.f;
                            if (i18 == 1) {
                                editTextBoldCursorArr6[i18].setInputType(16386);
                            } else if (i18 == 2) {
                                editTextBoldCursorArr6[i18].setInputType(4097);
                            } else {
                                editTextBoldCursorArr6[i18].setInputType(16385);
                            }
                        }
                        this.f[i18].setImeOptions(268435461);
                        if (i18 == 0) {
                            this.f[i18].setHint(on6.L0(2131747029));
                        } else if (i18 == 1) {
                            this.f[i18].setHint(on6.L0(2131747032));
                        } else if (i18 == 2) {
                            this.f[i18].setHint(on6.L0(2131747030));
                        } else if (i18 == 3) {
                            this.f[i18].setHint(on6.L0(2131747033));
                        } else if (i18 == 4) {
                            this.f[i18].setHint(on6.L0(2131746983));
                        } else if (i18 == 5) {
                            this.f[i18].setHint(on6.L0(2131746973));
                        }
                        if (i18 == 0) {
                            this.f[i18].addTextChangedListener(new fi8(this));
                        } else if (i18 == 1) {
                            this.f[i18].addTextChangedListener(new gi8(this));
                        }
                        int i21 = i16;
                        this.f[i18].setPadding(0, 0, 0, cm.M(6.0f));
                        this.f[i18].setGravity(on6.a0 ? 5 : 3);
                        frameLayout3.addView(this.f[i18], zdf.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b20 = 4;
                        this.f[i18].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ih8
                            public final /* synthetic */ p b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i132, KeyEvent keyEvent) {
                                byte b132 = b20;
                                p pVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i132 == 6) {
                                            pVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i132 == 6) {
                                            pVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i132 != 6) {
                                            if (i132 == 5) {
                                                int intValue = ((Integer) textView2.getTag()).intValue();
                                                if (intValue != 0) {
                                                    if (intValue == 1) {
                                                        pVar.f[2].requestFocus();
                                                        break;
                                                    }
                                                } else {
                                                    pVar.f[1].requestFocus();
                                                    break;
                                                }
                                            }
                                        } else {
                                            pVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (i132 == 5) {
                                            int intValue2 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                intValue2++;
                                                EditTextBoldCursor[] editTextBoldCursorArr4222 = pVar.f;
                                                if (intValue2 < editTextBoldCursorArr4222.length) {
                                                    if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                        pVar.f[intValue2].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i132 == 6) {
                                            pVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i132 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i143 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = pVar.f;
                                                if (i143 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i143 == 4 ? intValue3 + 2 : i143;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        pVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i132 == 6) {
                                            pVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i18 == 3) {
                            this.O[0] = new aua(context, (Object) null);
                            this.U.addView(this.O[0], zdf.o(-1, -2));
                        } else if (i18 == 5) {
                            this.O[2] = new aua(context, (Object) null);
                            this.U.addView(this.O[2], zdf.o(-1, -2));
                            f3c f3cVar3 = new f3c(context, this.c1);
                            this.P = f3cVar3;
                            m7c.Q(f3cVar3, j6c.K0(true), m7c.M(i19), m7c.M(j6c.c6));
                            this.P.f(on6.L0(2131747028), this.Y0, false);
                            this.U.addView(this.P, zdf.o(-1, -2));
                            this.P.setOnClickListener(new jh8(this, b17));
                            this.Q[0] = new r3c(context, this.c1);
                            m7c.Z(this.Q[0], context, R.drawable.greydivider_bottom, j6c.V6);
                            Y0();
                            this.U.addView(this.Q[0], zdf.o(-1, -2));
                        } else if (i18 == 0) {
                            i0(context);
                            frameLayout3.addView(this.S, zdf.d(-2, -2.0f, (on6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 4.0f, 0.0f));
                        }
                        if (z6) {
                            q92 q92Var2 = new q92(context, b18);
                            m7c.h(i19, getResourceProvider(), q92Var2);
                            this.N.add(q92Var2);
                            frameLayout3.addView(q92Var2, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        if ((i18 == 4 && !this.k0) || ((i18 == 5 && !this.l0) || (i18 == 2 && !this.m0))) {
                            frameLayout3.setVisibility(8);
                        }
                        i18++;
                        i16 = i21;
                        i17 = 6;
                        i15 = 3;
                    }
                    if (!this.k0 && !this.l0) {
                        this.M[1].setVisibility(8);
                        this.O[0].setVisibility(8);
                    }
                    boolean z7 = this.l0;
                    EditTextBoldCursor[] editTextBoldCursorArr7 = this.f;
                    if (z7) {
                        editTextBoldCursorArr7[5].setImeOptions(268435462);
                    } else {
                        editTextBoldCursorArr7[3].setImeOptions(268435462);
                    }
                }
            } else if (b10 == 1) {
                ArrayList<TLRPC.TL_shippingOption> arrayList = this.I0.shipping_options;
                int size = arrayList == null ? 0 : arrayList.size();
                this.h = new ii9[size];
                int i22 = 0;
                while (i22 < size) {
                    TLRPC.TL_shippingOption tL_shippingOption = this.I0.shipping_options.get(i22);
                    this.h[i22] = new ii9(context);
                    this.h[i22].setTag(Integer.valueOf(i22));
                    m7c.Q(this.h[i22], j6c.K0(true), m7c.M(j6c.X5), m7c.M(j6c.c6));
                    this.h[i22].c(ny6.m(o0(tL_shippingOption.prices), " - ", tL_shippingOption.title), i22 == 0, i22 != size + (-1));
                    this.h[i22].setOnClickListener(new jh8(this, (byte) 13));
                    this.U.addView(this.h[i22]);
                    i22++;
                }
                this.Q[0] = new r3c(context, this.c1);
                m7c.Z(this.Q[0], context, R.drawable.greydivider_bottom, j6c.V6);
                this.U.addView(this.Q[0], zdf.o(-1, -2));
            } else if (b10 == 3) {
                this.f = new EditTextBoldCursor[2];
                int i23 = 0;
                for (int i24 = 2; i23 < i24; i24 = 2) {
                    if (i23 == 0) {
                        z = false;
                        this.M[0] = new qq5(context, this.c1);
                        m7c.h(j6c.X5, getResourceProvider(), this.M[0]);
                        this.M[0].setText(on6.L0(2131747025));
                        this.U.addView(this.M[0], zdf.o(-1, -2));
                    } else {
                        z = false;
                    }
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    frameLayout4.setClipChildren(z);
                    this.U.addView(frameLayout4, zdf.o(-1, 50));
                    int i25 = j6c.X5;
                    m7c.h(i25, getResourceProvider(), frameLayout4);
                    boolean z8 = i23 != 1;
                    if (z8) {
                        if (i23 != 7 || this.G0.invoice.phone_requested) {
                            if (i23 == 6) {
                                TLRPC.TL_invoice tL_invoice8 = this.G0.invoice;
                                if (!tL_invoice8.phone_requested) {
                                }
                            }
                        }
                        z8 = false;
                    }
                    if (z8) {
                        q92 q92Var3 = new q92(context, (byte) 14);
                        m7c.h(i25, getResourceProvider(), q92Var3);
                        this.N.add(q92Var3);
                        frameLayout4.addView(q92Var3, new FrameLayout.LayoutParams(-1, 1, 83));
                    }
                    this.f[i23] = new EditTextBoldCursor(context);
                    this.f[i23].setTag(Integer.valueOf(i23));
                    this.f[i23].setTextSize(1, 16.0f);
                    m7c.D(this.f[i23], j6c.B6, getResourceProvider());
                    EditTextBoldCursor editTextBoldCursor6 = this.f[i23];
                    int i26 = j6c.A6;
                    m7c.X(editTextBoldCursor6, i26, getResourceProvider());
                    this.f[i23].setBackgroundDrawable(null);
                    m7c.v(this.f[i23], i26, getResourceProvider());
                    this.f[i23].setCursorSize(cm.M(20.0f));
                    this.f[i23].setCursorWidth(1.5f);
                    EditTextBoldCursor[] editTextBoldCursorArr8 = this.f;
                    if (i23 == 0) {
                        editTextBoldCursorArr8[i23].setOnTouchListener(new a72((byte) 12));
                        this.f[i23].setInputType(0);
                    } else {
                        editTextBoldCursorArr8[i23].setInputType(v18.M1);
                        this.f[i23].setTypeface(Typeface.DEFAULT);
                    }
                    this.f[i23].setImeOptions(268435462);
                    if (i23 == 0) {
                        EditTextBoldCursor editTextBoldCursor7 = this.f[i23];
                        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.C0;
                        editTextBoldCursor7.setText(tL_paymentSavedCredentialsCard == null ? "" : tL_paymentSavedCredentialsCard.title);
                    } else if (i23 == 1) {
                        this.f[i23].setHint(on6.L0(2131748408));
                        this.f[i23].requestFocus();
                    }
                    this.f[i23].setPadding(0, 0, 0, cm.M(6.0f));
                    this.f[i23].setGravity(on6.a0 ? 5 : 3);
                    frameLayout4.addView(this.f[i23], zdf.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    final byte b21 = 0;
                    this.f[i23].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ih8
                        public final /* synthetic */ p b;

                        {
                            this.b = this;
                        }

                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView2, int i132, KeyEvent keyEvent) {
                            byte b132 = b21;
                            p pVar = this.b;
                            switch (b132) {
                                case 0:
                                    if (i132 == 6) {
                                        pVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (i132 == 6) {
                                        pVar.O0(false);
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (i132 != 6) {
                                        if (i132 == 5) {
                                            int intValue = ((Integer) textView2.getTag()).intValue();
                                            if (intValue != 0) {
                                                if (intValue == 1) {
                                                    pVar.f[2].requestFocus();
                                                    break;
                                                }
                                            } else {
                                                pVar.f[1].requestFocus();
                                                break;
                                            }
                                        }
                                    } else {
                                        pVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (i132 == 5) {
                                        int intValue2 = ((Integer) textView2.getTag()).intValue();
                                        while (true) {
                                            intValue2++;
                                            EditTextBoldCursor[] editTextBoldCursorArr4222 = pVar.f;
                                            if (intValue2 < editTextBoldCursorArr4222.length) {
                                                if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                    pVar.f[intValue2].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i132 == 6) {
                                        pVar.n.performClick();
                                    }
                                    break;
                                default:
                                    if (i132 == 5) {
                                        int intValue3 = ((Integer) textView2.getTag()).intValue();
                                        while (true) {
                                            int i143 = intValue3 + 1;
                                            EditTextBoldCursor[] editTextBoldCursorArr52 = pVar.f;
                                            if (i143 < editTextBoldCursorArr52.length) {
                                                intValue3 = i143 == 4 ? intValue3 + 2 : i143;
                                                if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                    pVar.f[intValue3].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i132 == 6) {
                                        pVar.n.performClick();
                                    }
                                    break;
                            }
                            return true;
                        }
                    });
                    if (i23 == 1) {
                        this.Q[0] = new r3c(context, this.c1);
                        r3c r3cVar2 = this.Q[0];
                        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard2 = this.C0;
                        r3cVar2.setText(on6.Y(2131747012, "PaymentConfirmationMessage", tL_paymentSavedCredentialsCard2 == null ? "" : tL_paymentSavedCredentialsCard2.title));
                        r3c r3cVar3 = this.Q[0];
                        int i27 = j6c.V6;
                        m7c.Z(r3cVar3, context, R.drawable.greydivider, i27);
                        this.U.addView(this.Q[0], zdf.o(-1, -2));
                        this.R[0] = new z4c(context, this.c1);
                        m7c.Q(this.R[0], j6c.K0(true), m7c.M(i25), m7c.M(j6c.c6));
                        this.R[0].b(on6.L0(2131747011), false);
                        this.U.addView(this.R[0], zdf.o(-1, -2));
                        this.R[0].setOnClickListener(new jh8(this, b21));
                        this.Q[1] = new r3c(context, this.c1);
                        m7c.Z(this.Q[1], context, R.drawable.greydivider_bottom, i27);
                        this.U.addView(this.Q[1], zdf.o(-1, -2));
                    }
                    i23++;
                }
            } else if (b10 == 4 || b10 == 5) {
                li8 li8Var = new li8(context);
                this.b0 = li8Var;
                m7c.h(j6c.X5, getResourceProvider(), li8Var);
                ug7 ug7Var = this.R0;
                if (ug7Var != null) {
                    this.b0.b((TLRPC.TL_messageMediaInvoice) ug7Var.k.media, this.t0);
                } else {
                    TLRPC.PaymentReceipt paymentReceipt = this.H0;
                    if (paymentReceipt != null) {
                        this.b0.c(paymentReceipt, this.t0);
                    } else if (this.S0 != null || this.f1 != null) {
                        li8 li8Var2 = this.b0;
                        TLRPC.PaymentForm paymentForm3 = this.G0;
                        li8Var2.a(paymentForm3.title, paymentForm3.description, paymentForm3.photo, this.t0, paymentForm3);
                    }
                }
                this.U.addView(this.b0, zdf.o(-1, -2));
                this.O[0] = new aua(context, (Object) null);
                this.U.addView(this.O[0], zdf.o(-1, -2));
                ArrayList arrayList2 = new ArrayList(this.G0.invoice.prices);
                this.x0 = arrayList2;
                TLRPC.TL_shippingOption tL_shippingOption2 = this.K0;
                if (tL_shippingOption2 != null) {
                    arrayList2.addAll(tL_shippingOption2.prices);
                }
                this.V0 = new String[1];
                for (int i28 = 0; i28 < this.x0.size(); i28++) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = (TLRPC.TL_labeledPrice) this.x0.get(i28);
                    d4c d4cVar = new d4c(context);
                    m7c.h(j6c.X5, getResourceProvider(), d4cVar);
                    d4cVar.a(tL_labeledPrice.label, on6.D0().p(tL_labeledPrice.amount, this.G0.invoice.currency), false);
                    this.U.addView(d4cVar);
                }
                if (this.y0 == 5 && this.L0 != null) {
                    d4c d4cVar2 = new d4c(context);
                    m7c.h(j6c.X5, getResourceProvider(), d4cVar2);
                    d4cVar2.a(on6.L0(2131746963), on6.D0().p(this.L0.longValue(), this.G0.invoice.currency), false);
                    this.U.addView(d4cVar2);
                }
                d4c d4cVar3 = new d4c(context);
                this.V = d4cVar3;
                int i29 = j6c.X5;
                m7c.h(i29, getResourceProvider(), d4cVar3);
                this.V0[0] = o0(this.x0);
                this.V.a(on6.L0(2131746959), this.V0[0], true);
                float f = 14.0f;
                if (this.y0 == 4 && (this.G0.invoice.flags & 256) != 0) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.setClipChildren(false);
                    m7c.h(i29, getResourceProvider(), frameLayout5);
                    this.U.addView(frameLayout5, zdf.o(-1, this.G0.invoice.suggested_tip_amounts.isEmpty() ? 40 : 78));
                    frameLayout5.setOnClickListener(new jh8(this, (byte) 1));
                    d4c d4cVar4 = new d4c(context);
                    m7c.h(i29, getResourceProvider(), d4cVar4);
                    d4cVar4.a(on6.L0(2131746962), "", false);
                    frameLayout5.addView(d4cVar4);
                    this.f = new EditTextBoldCursor[]{new EditTextBoldCursor(context)};
                    this.f[0].setTag(0);
                    this.f[0].setTextSize(1, 16.0f);
                    EditTextBoldCursor editTextBoldCursor8 = this.f[0];
                    int i30 = j6c.t6;
                    m7c.D(editTextBoldCursor8, i30, getResourceProvider());
                    m7c.X(this.f[0], i30, getResourceProvider());
                    this.f[0].setBackgroundDrawable(null);
                    m7c.v(this.f[0], j6c.A6, getResourceProvider());
                    this.f[0].setCursorSize(cm.M(20.0f));
                    this.f[0].setCursorWidth(1.5f);
                    this.f[0].setInputType(3);
                    this.f[0].setImeOptions(268435462);
                    this.f[0].setHint(on6.D0().p(0L, this.G0.invoice.currency));
                    this.f[0].setPadding(0, 0, 0, cm.M(6.0f));
                    this.f[0].setGravity(on6.a0 ? 3 : 5);
                    frameLayout5.addView(this.f[0], zdf.d(-1, -2.0f, 51, 21.0f, 9.0f, 21.0f, 1.0f));
                    this.f[0].addTextChangedListener(new ph8(this));
                    this.f[0].setOnEditorActionListener(new hi((byte) 4));
                    this.f[0].requestFocus();
                    if (!this.G0.invoice.suggested_tip_amounts.isEmpty()) {
                        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                        horizontalScrollView.setHorizontalScrollBarEnabled(false);
                        horizontalScrollView.setVerticalScrollBarEnabled(false);
                        horizontalScrollView.setClipToPadding(false);
                        horizontalScrollView.setPadding(cm.M(21.0f), 0, cm.M(21.0f), 0);
                        horizontalScrollView.setFillViewport(true);
                        frameLayout5.addView(horizontalScrollView, zdf.d(-1, 30.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[1];
                        int size2 = this.G0.invoice.suggested_tip_amounts.size();
                        qh8 qh8Var = new qh8(context, size2, iArr, iArr2);
                        this.w0 = qh8Var;
                        qh8Var.setOrientation(0);
                        horizontalScrollView.addView(this.w0, zdf.x(-1, 30, 51));
                        int themedColor = getThemedColor(j6c.Ni);
                        int i31 = 0;
                        while (i31 < size2) {
                            boolean z9 = on6.a0;
                            TLRPC.PaymentForm paymentForm4 = this.G0;
                            long longValue = z9 ? paymentForm4.invoice.suggested_tip_amounts.get((size2 - i31) - 1).longValue() : paymentForm4.invoice.suggested_tip_amounts.get(i31).longValue();
                            String p = on6.D0().p(longValue, this.G0.invoice.currency);
                            TextView textView2 = new TextView(context);
                            textView2.setTextSize(1, f);
                            textView2.setTypeface(cm.o());
                            textView2.setLines(1);
                            textView2.setTag(Long.valueOf(longValue));
                            textView2.setMaxLines(1);
                            textView2.setText(p);
                            textView2.setPadding(cm.M(15.0f), 0, cm.M(15.0f), 0);
                            m7c.X(textView2, j6c.T8, getResourceProvider());
                            textView2.setBackground(j6c.Y(cm.M(15.0f), themedColor & 536870911));
                            textView2.setSingleLine(true);
                            textView2.setGravity(17);
                            this.w0.addView(textView2, zdf.t(-2, -1, 19, 0, 0, i31 != size2 + (-1) ? 9 : 0, 0));
                            textView2.setOnClickListener(new yg(this, textView2, longValue, (byte) 5));
                            int M = cm.M(30.0f) + ((int) Math.ceil(textView2.getPaint().measureText(p)));
                            textView2.setTag(R.id.width_tag, Integer.valueOf(M));
                            iArr[0] = Math.max(iArr[0], M);
                            iArr2[0] = iArr2[0] + M;
                            i31++;
                            i8 = -2;
                            f = 14.0f;
                        }
                    }
                }
                int i32 = i8;
                this.U.addView(this.V);
                this.O[2] = new aua(context, (Object) null);
                m7c.Z(this.O[2], context, R.drawable.greydivider_bottom, j6c.V6);
                this.U.addView(this.O[2], zdf.o(-1, i32));
                this.c0[0] = new rh8(context);
                m7c.Q(this.c0[0], j6c.K0(true), m7c.M(j6c.X5), m7c.M(j6c.c6));
                m3c m3cVar = this.c0[0];
                String str11 = this.B0;
                m3cVar.b(R.drawable.msg_payment_card, (str11 == null || str11.length() <= 1) ? this.B0 : this.B0.substring(0, 1).toUpperCase() + this.B0.substring(1), on6.L0(2131747020), true);
                if (this.Z0 || this.a1) {
                    String str12 = this.B0;
                    i = (str12 == null || str12.length() <= 1) ? 8 : 0;
                } else {
                    i = 0;
                }
                this.c0[0].setVisibility(i);
                this.U.addView(this.c0[0]);
                if (this.y0 == 4) {
                    this.c0[0].setOnClickListener(new jh8(this, (byte) 2));
                }
                TLRPC.User user3 = null;
                for (int i33 = 0; i33 < this.G0.users.size(); i33++) {
                    TLRPC.User user4 = this.G0.users.get(i33);
                    if (user4.id == this.G0.provider_id) {
                        user3 = user4;
                    }
                }
                char c2 = 1;
                this.c0[1] = new m3c(context);
                m3c m3cVar2 = this.c0[1];
                w2a K0 = j6c.K0(true);
                int i34 = j6c.X5;
                i7c M2 = m7c.M(i34);
                int i35 = j6c.c6;
                m7c.Q(m3cVar2, K0, M2, m7c.M(i35));
                if (user3 != null) {
                    m3c m3cVar3 = this.c0[1];
                    str = gz2.n(user3.first_name, user3.last_name);
                    String L0 = on6.L0(2131747015);
                    TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo = this.M0;
                    m3cVar3.b(R.drawable.msg_payment_provider, str, L0, ((tL_payments_validateRequestedInfo == null || (tL_payments_validateRequestedInfo.info.shipping_address == null && this.K0 == null)) && ((tL_paymentRequestedInfo2 = this.G0.saved_info) == null || tL_paymentRequestedInfo2.shipping_address == null)) ? false : true);
                    c2 = 1;
                    this.U.addView(this.c0[1]);
                } else {
                    str = "";
                }
                this.c0[c2].setVisibility(user3 != null ? i : 8);
                TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo2 = this.M0;
                if (tL_payments_validateRequestedInfo2 == null) {
                    if (this.Z0) {
                        TLRPC.PaymentForm paymentForm5 = this.G0;
                        if (paymentForm5 != null) {
                            tL_paymentRequestedInfo = paymentForm5.saved_info;
                        }
                    }
                    if (this.y0 == 4) {
                        this.J = !this.Z0;
                        if (this.f1 instanceof TLRPC.TL_inputInvoiceStars) {
                            this.J = true;
                        }
                        this.a0 = new hi8(this, context);
                        View view = new View(context);
                        m7c.R(view, j6c.c0(getThemedColor(i35), 2, -1), null, m7c.M(i35), this.c1);
                        this.a0.addView(view, zdf.c(-1.0f, -1));
                        frameLayout2.addView(this.a0, zdf.e(-1, 48, 80));
                        this.a0.setOnClickListener(new k36(this, str, (byte) 19));
                        TextView textView3 = new TextView(context);
                        this.Y = textView3;
                        int i36 = j6c.Oi;
                        m7c.X(textView3, i36, getResourceProvider());
                        this.Y.setText(on6.Z(2131747017, this.V0[0]));
                        this.Y.setTextSize(1, 14.0f);
                        this.Y.setGravity(17);
                        this.Y.setTypeface(cm.o());
                        this.a0.addView(this.Y, zdf.c(-1.0f, -1));
                        s03 s03Var2 = new s03(context, 0);
                        this.s = s03Var2;
                        s03Var2.setVisibility(4);
                        int themedColor2 = getThemedColor(i36);
                        this.s.a(805306367 & themedColor2, themedColor2);
                        this.a0.addView(this.s, zdf.c(-1.0f, -1));
                        this.a0.a(this.J, false);
                        this.Y.setAlpha(!this.J ? 0.8f : 1.0f);
                        this.n.setEnabled(false);
                        this.n.getContentView().setVisibility(4);
                        cm.u(context, true);
                        try {
                            wh8 wh8Var = new wh8(context);
                            this.x = wh8Var;
                            wh8Var.setBackgroundColor(-1);
                            this.x.getSettings().setJavaScriptEnabled(true);
                            this.x.getSettings().setDomStorageEnabled(true);
                            this.x.getSettings().setSupportZoom(true);
                            this.x.getSettings().setBuiltInZoomControls(true);
                            this.x.getSettings().setDisplayZoomControls(false);
                            this.x.getSettings().setUseWideViewPort(true);
                            this.x.getSettings().setMixedContentMode(0);
                            CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                            this.x.setWebViewClient(new xh8(this, context, (byte) 0));
                        } catch (Exception e6) {
                            pj4.f(e6);
                        }
                        this.Z = null;
                        if (this.G0.invoice.terms_url != null) {
                            zl9 zl9Var = new zl9(context, getResourceProvider());
                            this.Z = zl9Var;
                            zl9Var.setChecked(this.J);
                            if (TextUtils.isEmpty(this.t0)) {
                                String L02 = on6.L0(2131747022);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L02);
                                int indexOf = L02.indexOf(42);
                                int lastIndexOf = L02.lastIndexOf(42);
                                spannableStringBuilder = spannableStringBuilder2;
                                spannableStringBuilder = spannableStringBuilder2;
                                if (indexOf != -1 && lastIndexOf != -1) {
                                    SpannableString spannableString = new SpannableString(L02.substring(indexOf + 1, lastIndexOf));
                                    spannableString.setSpan(new drc(this.G0.invoice.terms_url), 0, spannableString.length(), 33);
                                    int i37 = lastIndexOf + 1;
                                    spannableStringBuilder2.replace(indexOf, i37, (CharSequence) spannableString);
                                    L02.substring(0, indexOf);
                                    spannableString.toString();
                                    L02.substring(i37);
                                    spannableStringBuilder = spannableStringBuilder2;
                                }
                            } else {
                                String L03 = on6.L0(2131747023);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L03);
                                int indexOf2 = L03.indexOf(42);
                                int lastIndexOf2 = L03.lastIndexOf(42);
                                if (indexOf2 != -1 && lastIndexOf2 != -1) {
                                    SpannableString spannableString2 = new SpannableString(L03.substring(indexOf2 + 1, lastIndexOf2));
                                    spannableString2.setSpan(new drc(this.G0.invoice.terms_url), 0, spannableString2.length(), 33);
                                    int i38 = lastIndexOf2 + 1;
                                    spannableStringBuilder3.replace(indexOf2, i38, (CharSequence) spannableString2);
                                    L03 = L03.substring(0, indexOf2) + ((Object) spannableString2) + L03.substring(i38);
                                }
                                int indexOf3 = L03.indexOf("%1$s");
                                spannableStringBuilder = spannableStringBuilder3;
                                if (indexOf3 != -1) {
                                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 4, (CharSequence) this.t0);
                                    spannableStringBuilder3.setSpan(new wqc(cm.o()), indexOf3, this.t0.length() + indexOf3, 33);
                                    spannableStringBuilder = spannableStringBuilder3;
                                }
                            }
                            this.Z.setText(spannableStringBuilder);
                            zl9 zl9Var2 = this.Z;
                            int i39 = j6c.X5;
                            int themedColor3 = getThemedColor(i39);
                            int i40 = j6c.c6;
                            m7c.R(zl9Var2, j6c.d0(themedColor3, getThemedColor(i40)), m7c.M(i39), m7c.M(i40), getResourceProvider());
                            this.Z.setOnClickListener(new jh8(this, (byte) 7));
                            frameLayout2.addView(this.Z, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 48.0f));
                        }
                        WebView webView = this.x;
                        if (webView != null) {
                            frameLayout2.addView(webView, zdf.c(-1.0f, -1));
                            this.x.setVisibility(8);
                        }
                    }
                    this.O[1] = new aua(context, (Object) null);
                    m7c.Z(this.O[1], context, R.drawable.greydivider_bottom, j6c.V6);
                    if (i == 0 && this.y0 == 4 && this.M0 == null && ((paymentForm = this.G0) == null || paymentForm.saved_info == null)) {
                        c = 1;
                        this.O[1].setVisibility(i);
                    } else {
                        c = 1;
                    }
                    this.U.addView(this.O[c], zdf.o(-1, i32));
                } else {
                    tL_paymentRequestedInfo = tL_payments_validateRequestedInfo2.info;
                }
                this.c0[2] = new m3c(context);
                this.c0[2].setVisibility(8);
                this.U.addView(this.c0[2]);
                if (tL_paymentRequestedInfo.shipping_address != null) {
                    this.c0[2].setVisibility(0);
                    byte b22 = this.y0;
                    m3c[] m3cVarArr = this.c0;
                    if (b22 == 4) {
                        m7c.Q(m3cVarArr[2], j6c.K0(true), m7c.M(i34), m7c.M(i35));
                        b = 3;
                        this.c0[2].setOnClickListener(new jh8(this, b));
                    } else {
                        b = 3;
                        m7c.h(i34, getResourceProvider(), m3cVarArr[2]);
                    }
                } else {
                    b = 3;
                }
                this.c0[b] = new m3c(context);
                this.c0[b].setVisibility(8);
                this.U.addView(this.c0[b]);
                if (tL_paymentRequestedInfo.name != null) {
                    this.c0[b].setVisibility(0);
                    byte b23 = this.y0;
                    m3c[] m3cVarArr2 = this.c0;
                    b2 = 4;
                    if (b23 == 4) {
                        m7c.Q(m3cVarArr2[b], j6c.K0(true), m7c.M(i34), m7c.M(i35));
                        this.c0[b].setOnClickListener(new jh8(this, b2));
                    } else {
                        m7c.h(i34, getResourceProvider(), m3cVarArr2[b]);
                    }
                } else {
                    b2 = 4;
                }
                this.c0[b2] = new m3c(context);
                this.c0[b2].setVisibility(8);
                this.U.addView(this.c0[b2]);
                if (tL_paymentRequestedInfo.phone != null) {
                    this.c0[b2].setVisibility(0);
                    byte b24 = this.y0;
                    m3c[] m3cVarArr3 = this.c0;
                    if (b24 == b2) {
                        m7c.Q(m3cVarArr3[b2], j6c.K0(true), m7c.M(i34), m7c.M(i35));
                        b3 = 5;
                        this.c0[b2].setOnClickListener(new jh8(this, b3));
                    } else {
                        b3 = 5;
                        m7c.h(i34, getResourceProvider(), m3cVarArr3[b2]);
                    }
                } else {
                    b3 = 5;
                }
                this.c0[b3] = new m3c(context);
                this.c0[b3].setVisibility(8);
                this.U.addView(this.c0[b3]);
                if (tL_paymentRequestedInfo.email != null) {
                    this.c0[b3].setVisibility(0);
                    byte b25 = this.y0;
                    m3c[] m3cVarArr4 = this.c0;
                    if (b25 == 4) {
                        m7c.Q(m3cVarArr4[b3], j6c.K0(true), m7c.M(i34), m7c.M(i35));
                        this.c0[b3].setOnClickListener(new jh8(this, (byte) 6));
                    } else {
                        m7c.h(i34, getResourceProvider(), m3cVarArr4[b3]);
                    }
                }
                if (this.K0 != null) {
                    this.c0[6] = new m3c(context);
                    m7c.h(i34, getResourceProvider(), this.c0[6]);
                    this.c0[6].b(R.drawable.msg_payment_delivery, this.K0.title, on6.L0(2131747014), false);
                    this.U.addView(this.c0[6]);
                }
                P0(tL_paymentRequestedInfo);
                if (this.y0 == 4) {
                }
                this.O[1] = new aua(context, (Object) null);
                m7c.Z(this.O[1], context, R.drawable.greydivider_bottom, j6c.V6);
                if (i == 0) {
                }
                c = 1;
                this.U.addView(this.O[c], zdf.o(-1, i32));
            } else if (b10 == 6) {
                a04 a04Var = new a04(context);
                this.W = a04Var;
                a04Var.a(on6.L0(2131747053));
                a04 a04Var2 = this.W;
                int i41 = j6c.X5;
                m7c.h(i41, getResourceProvider(), a04Var2);
                EditTextBoldCursor textView4 = this.W.getTextView();
                textView4.setInputType(3);
                textView4.setImeOptions(6);
                final byte b26 = 1;
                textView4.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ih8
                    public final /* synthetic */ p b;

                    {
                        this.b = this;
                    }

                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView22, int i132, KeyEvent keyEvent) {
                        byte b132 = b26;
                        p pVar = this.b;
                        switch (b132) {
                            case 0:
                                if (i132 == 6) {
                                    pVar.n.performClick();
                                    break;
                                }
                                break;
                            case 1:
                                if (i132 == 6) {
                                    pVar.O0(false);
                                    break;
                                }
                                break;
                            case 2:
                                if (i132 != 6) {
                                    if (i132 == 5) {
                                        int intValue = ((Integer) textView22.getTag()).intValue();
                                        if (intValue != 0) {
                                            if (intValue == 1) {
                                                pVar.f[2].requestFocus();
                                                break;
                                            }
                                        } else {
                                            pVar.f[1].requestFocus();
                                            break;
                                        }
                                    }
                                } else {
                                    pVar.n.performClick();
                                    break;
                                }
                                break;
                            case 3:
                                if (i132 == 5) {
                                    int intValue2 = ((Integer) textView22.getTag()).intValue();
                                    while (true) {
                                        intValue2++;
                                        EditTextBoldCursor[] editTextBoldCursorArr4222 = pVar.f;
                                        if (intValue2 < editTextBoldCursorArr4222.length) {
                                            if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                pVar.f[intValue2].requestFocus();
                                            }
                                        }
                                    }
                                } else if (i132 == 6) {
                                    pVar.n.performClick();
                                }
                                break;
                            default:
                                if (i132 == 5) {
                                    int intValue3 = ((Integer) textView22.getTag()).intValue();
                                    while (true) {
                                        int i143 = intValue3 + 1;
                                        EditTextBoldCursor[] editTextBoldCursorArr52 = pVar.f;
                                        if (i143 < editTextBoldCursorArr52.length) {
                                            intValue3 = i143 == 4 ? intValue3 + 2 : i143;
                                            if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                pVar.f[intValue3].requestFocus();
                                            }
                                        }
                                    }
                                } else if (i132 == 6) {
                                    pVar.n.performClick();
                                }
                                break;
                        }
                        return true;
                    }
                });
                textView4.addTextChangedListener(new zh8(this, (byte) 0));
                this.U.addView(this.W, zdf.o(-1, -2));
                this.Q[2] = new r3c(context, this.c1);
                m7c.Z(this.Q[2], context, R.drawable.greydivider, j6c.V6);
                this.U.addView(this.Q[2], zdf.o(-1, -2));
                this.R[1] = new z4c(context, this.c1);
                z4c z4cVar = this.R[1];
                w2a K02 = j6c.K0(true);
                i7c M3 = m7c.M(i41);
                int i42 = j6c.c6;
                m7c.Q(z4cVar, K02, M3, m7c.M(i42));
                z4c z4cVar2 = this.R[1];
                int i43 = j6c.A6;
                z4cVar2.setTag(Integer.valueOf(i43));
                m7c.X(this.R[1].getTextView(), i43, getResourceProvider());
                this.R[1].b(on6.L0(2131745724), true);
                this.U.addView(this.R[1], zdf.o(-1, -2));
                this.R[1].setOnClickListener(new jh8(this, (byte) 8));
                this.R[0] = new z4c(context, this.c1);
                m7c.Q(this.R[0], j6c.K0(true), m7c.M(i41), m7c.M(i42));
                z4c z4cVar3 = this.R[0];
                int i44 = j6c.j7;
                z4cVar3.setTag(Integer.valueOf(i44));
                m7c.X(this.R[0].getTextView(), i44, getResourceProvider());
                this.R[0].b(on6.L0(2131754944), false);
                this.U.addView(this.R[0], zdf.o(-1, -2));
                this.R[0].setOnClickListener(new jh8(this, b11));
                this.f = new EditTextBoldCursor[3];
                int i45 = 0;
                for (int i46 = 3; i45 < i46; i46 = 3) {
                    if (i45 == 0) {
                        this.M[0] = new qq5(context, this.c1);
                        m7c.h(j6c.X5, getResourceProvider(), this.M[0]);
                        this.M[0].setText(on6.L0(2131746992));
                        this.U.addView(this.M[0], zdf.o(-1, -2));
                    } else if (i45 == 2) {
                        this.M[1] = new qq5(context, this.c1);
                        m7c.h(j6c.X5, getResourceProvider(), this.M[1]);
                        this.M[1].setText(on6.L0(2131746996));
                        this.U.addView(this.M[1], zdf.o(-1, -2));
                    }
                    FrameLayout frameLayout6 = new FrameLayout(context);
                    frameLayout6.setClipChildren(false);
                    this.U.addView(frameLayout6, zdf.o(-1, 50));
                    int i47 = j6c.X5;
                    m7c.h(i47, getResourceProvider(), frameLayout6);
                    if (i45 == 0) {
                        q92 q92Var4 = new q92(context, (byte) 15);
                        m7c.h(i47, getResourceProvider(), q92Var4);
                        this.N.add(q92Var4);
                        frameLayout6.addView(q92Var4, new FrameLayout.LayoutParams(-1, 1, 83));
                    }
                    this.f[i45] = new EditTextBoldCursor(context);
                    this.f[i45].setTag(Integer.valueOf(i45));
                    this.f[i45].setTextSize(1, 16.0f);
                    m7c.D(this.f[i45], j6c.B6, getResourceProvider());
                    EditTextBoldCursor editTextBoldCursor9 = this.f[i45];
                    int i48 = j6c.A6;
                    m7c.X(editTextBoldCursor9, i48, getResourceProvider());
                    this.f[i45].setBackgroundDrawable(null);
                    m7c.v(this.f[i45], i48, getResourceProvider());
                    this.f[i45].setCursorSize(cm.M(20.0f));
                    this.f[i45].setCursorWidth(1.5f);
                    if (i45 == 0 || i45 == 1) {
                        this.f[i45].setInputType(v18.M1);
                        this.f[i45].setTypeface(Typeface.DEFAULT);
                        this.f[i45].setImeOptions(268435461);
                    } else {
                        this.f[i45].setInputType(33);
                        this.f[i45].setImeOptions(268435462);
                    }
                    if (i45 == 0) {
                        this.f[i45].setHint(on6.L0(2131746995));
                        this.f[i45].requestFocus();
                    } else if (i45 == 1) {
                        this.f[i45].setHint(on6.L0(2131746993));
                    } else if (i45 == 2) {
                        this.f[i45].setHint(on6.L0(2131746998));
                    }
                    this.f[i45].setPadding(0, 0, 0, cm.M(6.0f));
                    this.f[i45].setGravity(on6.a0 ? 5 : 3);
                    frameLayout6.addView(this.f[i45], zdf.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    final byte b27 = 2;
                    this.f[i45].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ih8
                        public final /* synthetic */ p b;

                        {
                            this.b = this;
                        }

                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView22, int i132, KeyEvent keyEvent) {
                            byte b132 = b27;
                            p pVar = this.b;
                            switch (b132) {
                                case 0:
                                    if (i132 == 6) {
                                        pVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (i132 == 6) {
                                        pVar.O0(false);
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (i132 != 6) {
                                        if (i132 == 5) {
                                            int intValue = ((Integer) textView22.getTag()).intValue();
                                            if (intValue != 0) {
                                                if (intValue == 1) {
                                                    pVar.f[2].requestFocus();
                                                    break;
                                                }
                                            } else {
                                                pVar.f[1].requestFocus();
                                                break;
                                            }
                                        }
                                    } else {
                                        pVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (i132 == 5) {
                                        int intValue2 = ((Integer) textView22.getTag()).intValue();
                                        while (true) {
                                            intValue2++;
                                            EditTextBoldCursor[] editTextBoldCursorArr4222 = pVar.f;
                                            if (intValue2 < editTextBoldCursorArr4222.length) {
                                                if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                    pVar.f[intValue2].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i132 == 6) {
                                        pVar.n.performClick();
                                    }
                                    break;
                                default:
                                    if (i132 == 5) {
                                        int intValue3 = ((Integer) textView22.getTag()).intValue();
                                        while (true) {
                                            int i143 = intValue3 + 1;
                                            EditTextBoldCursor[] editTextBoldCursorArr52 = pVar.f;
                                            if (i143 < editTextBoldCursorArr52.length) {
                                                intValue3 = i143 == 4 ? intValue3 + 2 : i143;
                                                if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                    pVar.f[intValue3].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i132 == 6) {
                                        pVar.n.performClick();
                                    }
                                    break;
                            }
                            return true;
                        }
                    });
                    if (i45 == 1) {
                        this.Q[0] = new r3c(context, this.c1);
                        this.Q[0].setText(on6.L0(2131746994));
                        m7c.Z(this.Q[0], context, R.drawable.greydivider, j6c.V6);
                        this.U.addView(this.Q[0], zdf.o(-1, -2));
                    } else if (i45 == 2) {
                        this.Q[1] = new r3c(context, this.c1);
                        this.Q[1].setText(on6.L0(2131746997));
                        m7c.Z(this.Q[1], context, R.drawable.greydivider_bottom, j6c.V6);
                        this.U.addView(this.Q[1], zdf.o(-1, -2));
                    }
                    i45++;
                }
                X0();
            }
        }
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.r0) {
            TLRPC.PaymentForm paymentForm = this.G0;
            paymentForm.password_missing = false;
            paymentForm.can_save_credentials = true;
            Y0();
            return;
        }
        if (i == v18.t0) {
            TLRPC.PaymentForm paymentForm2 = this.G0;
            paymentForm2.password_missing = true;
            paymentForm2.can_save_credentials = false;
            Y0();
            return;
        }
        if (i == v18.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final f6c getResourceProvider() {
        return this.c1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m8));
        arrayList.add(new o7c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.w8));
        arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new o7c((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
                i++;
            }
        } else {
            arrayList.add(new o7c((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.A6));
            arrayList.add(new o7c((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            qq5[] qq5VarArr = this.M;
            if (i3 >= qq5VarArr.length) {
                break;
            }
            arrayList.add(new o7c(qq5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
            i3++;
        }
        for (int i4 = 0; i4 < this.O.length; i4++) {
        }
        for (int i5 = 0; i5 < this.Q.length; i5++) {
        }
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = this.N;
            if (i6 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new o7c((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new o7c(this.P, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        arrayList.add(new o7c(this.P, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new o7c(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.m6));
        while (true) {
            m3c[] m3cVarArr = this.c0;
            if (i7 >= m3cVarArr.length) {
                arrayList.add(new o7c(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
                arrayList.add(new o7c(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.c6));
                return arrayList;
            }
            arrayList.add(new o7c(m3cVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.X5));
            i7++;
        }
    }

    public final void h0() {
        if (ztc.h(this.currentAccount).y != null && ztc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            ztc.h(this.currentAccount).y = null;
            ztc.h(this.currentAccount).u(false);
        }
        if (ztc.h(this.currentAccount).y != null) {
            M0();
            return;
        }
        if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            cm.D3(2.5f, this.f[1], null);
            return;
        }
        String obj = this.f[1].getText().toString();
        V0(true, true);
        R0(true);
        TL_account.getPassword getpassword = new TL_account.getPassword();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpassword, new nh8(this, obj, getpassword, r1), (this.a1 ? (byte) 8 : (byte) 0) | 2);
    }

    public final void i0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        w2a K0 = j6c.K0(true);
        i7c M = m7c.M(j6c.X5);
        i7c M2 = m7c.M(j6c.c6);
        frameLayout.setBackground(K0);
        m7c.j(frameLayout, K0, M, M2, null);
        this.S.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.setClickable(true);
        this.T.setFocusable(true);
        this.T.setBackgroundResource(R.drawable.googlepay_button_no_shadow_background);
        String str = this.O0;
        FrameLayout frameLayout3 = this.T;
        if (str == null) {
            frameLayout3.setPadding(cm.M(10.0f), cm.M(2.0f), cm.M(10.0f), cm.M(2.0f));
        } else {
            frameLayout3.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        }
        this.S.addView(this.T, zdf.c(48.0f, -1));
        this.T.setOnClickListener(new jh8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, zdf.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(R.drawable.buy_with_googlepay_button_content);
        linearLayout.addView(imageView, zdf.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(R.drawable.googlepay_button_overlay);
        this.T.addView(imageView2, zdf.c(-1.0f, -1));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.K;
    }

    public final void j0(String str) {
        boolean z;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) org.telegram.messenger.a.b.getSystemService("phone");
            if (str == null && (telephonyManager.getSimState() == 1 || telephonyManager.getPhoneType() == 0)) {
                return;
            }
            boolean z2 = getParentActivity().checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
            if (str == null) {
                if (!z2) {
                    return;
                } else {
                    str = om8.i(telephonyManager.getLine1Number(), false);
                }
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int i = 4;
            String str2 = null;
            if (str.length() > 4) {
                while (true) {
                    if (i < 1) {
                        z = false;
                        break;
                    }
                    String substring = str.substring(0, i);
                    if (((String) this.c.get(substring)) != null) {
                        str2 = str.substring(i);
                        this.f[8].setText(substring);
                        z = true;
                        break;
                    }
                    i--;
                }
                if (!z) {
                    str2 = str.substring(1);
                    this.f[8].setText(str.substring(0, 1));
                }
            }
            if (str2 != null) {
                this.f[9].setText(str2);
                EditTextBoldCursor editTextBoldCursor = this.f[9];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final long l0() {
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (!(inputInvoice instanceof TLRPC.TL_inputInvoiceStars)) {
            return 0L;
        }
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = ((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose;
        if (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) {
            return ((TLRPC.TL_inputStorePaymentStarsGift) inputStorePaymentPurpose).stars;
        }
        if (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) {
            return ((TLRPC.TL_inputStorePaymentStarsTopup) inputStorePaymentPurpose).stars;
        }
        if (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) {
            return ((TLRPC.TL_inputStorePaymentStarsGiveaway) inputStorePaymentPurpose).stars;
        }
        return 0L;
    }

    public final long m0() {
        TLRPC.InputPeer inputPeer;
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (!(inputInvoice instanceof TLRPC.TL_inputInvoiceStars)) {
            return 0L;
        }
        TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose = ((TLRPC.TL_inputInvoiceStars) inputInvoice).purpose;
        if (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) {
            TLRPC.InputUser inputUser = ((TLRPC.TL_inputStorePaymentStarsGift) inputStorePaymentPurpose).user_id;
            if (inputUser != null) {
                return inputUser.user_id;
            }
            return 0L;
        }
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) || (inputPeer = ((TLRPC.TL_inputStorePaymentStarsGiveaway) inputStorePaymentPurpose).boost_peer) == null) {
            return 0L;
        }
        return gl3.m(inputPeer);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String n0(ArrayList arrayList) {
        String str;
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((TLRPC.TL_labeledPrice) arrayList.get(i)).amount;
        }
        on6.D0();
        String upperCase = this.G0.invoice.currency.toUpperCase();
        long abs = Math.abs(j);
        upperCase.getClass();
        char c = 65535;
        switch (upperCase.hashCode()) {
            case 65726:
                if (upperCase.equals("BHD")) {
                    c = 0;
                    break;
                }
                break;
            case 65759:
                if (upperCase.equals("BIF")) {
                    c = 1;
                    break;
                }
                break;
            case 66267:
                if (upperCase.equals("BYR")) {
                    c = 2;
                    break;
                }
                break;
            case 66813:
                if (upperCase.equals("CLF")) {
                    c = 3;
                    break;
                }
                break;
            case 66823:
                if (upperCase.equals("CLP")) {
                    c = 4;
                    break;
                }
                break;
            case 67122:
                if (upperCase.equals("CVE")) {
                    c = 5;
                    break;
                }
                break;
            case 67712:
                if (upperCase.equals("DJF")) {
                    c = 6;
                    break;
                }
                break;
            case 70719:
                if (upperCase.equals("GNF")) {
                    c = 7;
                    break;
                }
                break;
            case 72732:
                if (upperCase.equals("IQD")) {
                    c = '\b';
                    break;
                }
                break;
            case 72777:
                if (upperCase.equals("IRR")) {
                    c = '\t';
                    break;
                }
                break;
            case 72801:
                if (upperCase.equals("ISK")) {
                    c = '\n';
                    break;
                }
                break;
            case 73631:
                if (upperCase.equals("JOD")) {
                    c = 11;
                    break;
                }
                break;
            case 73683:
                if (upperCase.equals("JPY")) {
                    c = '\f';
                    break;
                }
                break;
            case 74532:
                if (upperCase.equals("KMF")) {
                    c = '\r';
                    break;
                }
                break;
            case 74704:
                if (upperCase.equals("KRW")) {
                    c = 14;
                    break;
                }
                break;
            case 74840:
                if (upperCase.equals("KWD")) {
                    c = 15;
                    break;
                }
                break;
            case 75863:
                if (upperCase.equals("LYD")) {
                    c = 16;
                    break;
                }
                break;
            case 76263:
                if (upperCase.equals("MGA")) {
                    c = 17;
                    break;
                }
                break;
            case 76618:
                if (upperCase.equals("MRO")) {
                    c = 18;
                    break;
                }
                break;
            case 78388:
                if (upperCase.equals("OMR")) {
                    c = 19;
                    break;
                }
                break;
            case 79710:
                if (upperCase.equals("PYG")) {
                    c = 20;
                    break;
                }
                break;
            case 81569:
                if (upperCase.equals("RWF")) {
                    c = 21;
                    break;
                }
                break;
            case 83210:
                if (upperCase.equals("TND")) {
                    c = 22;
                    break;
                }
                break;
            case 83974:
                if (upperCase.equals("UGX")) {
                    c = 23;
                    break;
                }
                break;
            case 84517:
                if (upperCase.equals("UYI")) {
                    c = 24;
                    break;
                }
                break;
            case 85132:
                if (upperCase.equals("VND")) {
                    c = 25;
                    break;
                }
                break;
            case 85367:
                if (upperCase.equals("VUV")) {
                    c = 26;
                    break;
                }
                break;
            case 86653:
                if (upperCase.equals("XAF")) {
                    c = 27;
                    break;
                }
                break;
            case 87087:
                if (upperCase.equals("XOF")) {
                    c = 28;
                    break;
                }
                break;
            case 87118:
                if (upperCase.equals("XPF")) {
                    c = 29;
                    break;
                }
                break;
        }
        str = " %.0f";
        switch (c) {
            case 0:
            case '\b':
            case 11:
            case 15:
            case 16:
            case 19:
            case 22:
                d = abs / 1000.0d;
                str = " %.3f";
                break;
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\n':
            case '\f':
            case '\r':
            case 14:
            case 17:
            case 20:
            case 21:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
                d = abs;
                break;
            case 3:
                d = abs / 10000.0d;
                str = " %.4f";
                break;
            case '\t':
                double d2 = abs / 100.0f;
                str = abs % 100 != 0 ? " %.2f" : " %.0f";
                d = d2;
                break;
            case 18:
                d = abs / 10.0d;
                str = " %.1f";
                break;
            default:
                d = abs / 100.0d;
                str = " %.2f";
                break;
        }
        return String.format(Locale.US, str, Double.valueOf(d)).trim();
    }

    public final String o0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((TLRPC.TL_labeledPrice) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return on6.D0().p(j, this.G0.invoice.currency);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            cm.f3(new rh5((Object) this, i2, (Object) intent, (byte) 26));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        WebView webView = this.x;
        if (webView == null || !this.H) {
            return !this.T0;
        }
        if (z) {
            webView.loadUrl(this.y);
            this.H = false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.y0 == 4 && this.b1) {
            this.b1 = false;
            this.a0.callOnClick();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.r0);
        v18.f(this.currentAccount).b(this, v18.t0);
        if (this.y0 != 4 || this.Z0) {
            v18.f(this.currentAccount).a(this, v18.c1);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ji8 ji8Var = this.X;
        if (ji8Var != null) {
            ji8Var.b();
        }
        int i = 0;
        cm.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                aw5 aw5Var = this.parentLayout;
                if (aw5Var != null && aw5Var.getFragmentStack() != null) {
                    int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
                    if (indexOf == -1) {
                        indexOf = this.parentLayout.getFragmentStack().size();
                    }
                    while (true) {
                        if (i >= this.parentLayout.getFragmentStack().size()) {
                            i = indexOf;
                            break;
                        } else if (((org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(i)) instanceof p) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    i -= indexOf;
                }
                if (i == 0) {
                    this.d1.c(this.j1);
                }
            }
        }
        v18.f(this.currentAccount).n(this, v18.r0);
        v18.f(this.currentAccount).n(this, v18.t0);
        if (this.y0 != 4 || this.Z0) {
            v18.f(this.currentAccount).n(this, v18.c1);
        }
        WebView webView = this.x;
        if (webView != null) {
            try {
                ViewParent parent = webView.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeView(this.x);
                }
                this.x.stopLoading();
                this.x.loadUrl("about:blank");
                this.y = null;
                this.x.destroy();
                this.x = null;
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (hwa.r.length() == 0 || hwa.z)) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                cm.i2();
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
        super.onFragmentDestroy();
        this.U0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        cm.Y2(getParentActivity(), this.classGuid);
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && !this.G0.invoice.test) {
                getParentActivity().getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                cm.i2();
            } else if (hwa.r.length() == 0 || hwa.z) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                cm.i2();
            }
        } catch (Throwable th) {
            pj4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                cm.x3(scrollView, getThemedColor(j6c.m8));
            }
            if (this.f == null) {
                return;
            }
            getThemedColor(j6c.A6);
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    m7c.l(editTextBoldCursor, 30, j6c.A6, this.c1);
                }
                i++;
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        WebView webView = this.x;
        byte b = this.y0;
        if (webView != null) {
            if (b != 4) {
                TLRPC.TL_paymentFormMethod tL_paymentFormMethod = this.J0;
                if (tL_paymentFormMethod != null) {
                    String str = tL_paymentFormMethod.url;
                    this.y = str;
                    webView.loadUrl(str);
                    return;
                } else {
                    String str2 = this.G0.url;
                    this.y = str2;
                    webView.loadUrl(str2);
                    return;
                }
            }
            return;
        }
        byte b2 = 0;
        if (b == 2) {
            cm.g3(new hh8(this, b2), 100L);
            return;
        }
        if (b == 3) {
            this.f[1].requestFocus();
            cm.H3(this.f[1]);
            return;
        }
        if (b == 4) {
            EditTextBoldCursor[] editTextBoldCursorArr = this.f;
            if (editTextBoldCursorArr != null) {
                editTextBoldCursorArr[0].requestFocus();
                return;
            }
            return;
        }
        if (b != 6 || this.f0) {
            return;
        }
        this.f[0].requestFocus();
        cm.H3(this.f[0]);
    }

    public final void p0() {
        int i;
        int i2;
        boolean z;
        byte b = this.y0;
        byte b2 = 3;
        byte b3 = 2;
        if (b == 0) {
            ji8 ji8Var = this.X;
            if (ji8Var != null) {
                ji8Var.d(this.M0);
                finishFragment();
                return;
            }
            if (this.G0.invoice.flexible) {
                i = 1;
            } else if (this.C0 == null && this.A0 == null) {
                i = 2;
            } else {
                if (ztc.h(this.currentAccount).y != null && ztc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                    ztc.h(this.currentAccount).y = null;
                    ztc.h(this.currentAccount).u(false);
                }
                i = ztc.h(this.currentAccount).y != null ? 4 : 3;
            }
            if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                U0(new hh8(this, b3));
                return;
            }
            p pVar = new p(this.f1, this.G0, this.R0, this.S0, i, this.I0, null, null, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
            pVar.g1 = this.g1;
            pVar.h1 = this.h1;
            presentFragment(pVar, this.W0);
            return;
        }
        if (b == 1) {
            if (this.A0 == null && this.B0 == null) {
                if (this.C0 != null) {
                    if (ztc.h(this.currentAccount).y != null && ztc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        ztc.h(this.currentAccount).y = null;
                        ztc.h(this.currentAccount).u(false);
                    }
                    if (ztc.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new hh8(this, b3));
                    return;
                }
                p pVar2 = new p(this.f1, this.G0, this.R0, this.S0, i2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                pVar2.g1 = this.g1;
                pVar2.h1 = this.h1;
                presentFragment(pVar2, this.W0);
                return;
            }
            i2 = 4;
            if (i2 != 2) {
            }
            p pVar22 = new p(this.f1, this.G0, this.R0, this.S0, i2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
            pVar22.g1 = this.g1;
            pVar22.h1 = this.h1;
            presentFragment(pVar22, this.W0);
            return;
        }
        if (b == 2) {
            TLRPC.PaymentForm paymentForm = this.G0;
            if (paymentForm.password_missing && (z = this.Y0)) {
                p pVar3 = new p(this.f1, paymentForm, this.R0, this.S0, 6, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, z, this.N0, this.v0, this.a1);
                this.j0 = pVar3;
                pVar3.g1 = this.g1;
                pVar3.h1 = this.h1;
                pVar3.Q0(this.e0);
                p pVar4 = this.j0;
                pVar4.X = new bi8(this);
                presentFragment(pVar4, this.W0);
                return;
            }
            ji8 ji8Var2 = this.X;
            if (ji8Var2 != null) {
                ji8Var2.c(this.A0, this.B0, this.Y0, this.N0, null);
                finishFragment();
                return;
            } else {
                p pVar5 = new p(this.f1, paymentForm, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                pVar5.g1 = this.g1;
                pVar5.h1 = this.h1;
                presentFragment(pVar5, this.W0);
                return;
            }
        }
        if (b == 3) {
            p pVar6 = new p(this.f1, this.G0, this.R0, this.S0, this.z0 ? 4 : 2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
            pVar6.g1 = this.g1;
            pVar6.h1 = this.h1;
            presentFragment(pVar6, true);
            return;
        }
        if (b != 4) {
            if (b == 6) {
                if (this.X.c(this.A0, this.B0, this.Y0, this.N0, this.C0)) {
                    finishFragment();
                    return;
                }
                p pVar7 = new p(this.f1, this.G0, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, false);
                pVar7.g1 = this.g1;
                pVar7.h1 = this.h1;
                presentFragment(pVar7, true);
                return;
            }
            return;
        }
        boolean z2 = this.Z0;
        int i3 = v18.c1;
        if (z2) {
            v18.f(this.currentAccount).n(this, i3);
        }
        v18.f(this.currentAccount).k(i3, new Object[0]);
        if (getMessagesController().h4 != null) {
            cm.g3(new hh8(this, b2), 500L);
        } else {
            if (J0(getParentLayout(), getParentActivity()) || isFinishing()) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar) {
        K0(eVar);
        return super.presentFragment(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q0(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, ug7 ug7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = tL_inputPaymentCredentialsGooglePay;
        this.I0 = tL_payments_validatedRequestedInfo;
        this.G0 = paymentForm;
        this.K0 = tL_shippingOption;
        this.L0 = l;
        this.R0 = ug7Var;
        this.S0 = str;
        this.f1 = inputInvoice;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(paymentForm.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(paymentForm.bot_id));
        this.p0 = X1;
        if (X1 != null) {
            this.t0 = X1.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = paymentForm.title;
        this.M0 = tL_payments_validateRequestedInfo;
        this.X0 = true;
        if (z || this.y0 == 4) {
            this.Y0 = z;
        } else {
            this.Y0 = !this.G0.saved_credentials.isEmpty();
        }
        if (str3 != null) {
            this.B0 = str3;
        } else {
            if (this.G0.saved_credentials.isEmpty()) {
                return;
            }
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.G0.saved_credentials.get(0);
            this.C0 = tL_paymentSavedCredentialsCard;
            this.B0 = tL_paymentSavedCredentialsCard.title;
        }
    }

    public final void r0(Context context) {
        Optional empty;
        if (getParentActivity() != null) {
            q10 q10Var = new q10();
            byte b = this.G0.invoice.test ? (byte) 3 : (byte) 1;
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                nn6.k(le9.l(b, "Invalid environment value "));
                return;
            }
            q10Var.a = b;
            this.e = new di4(context, t9d.a, new s9d(q10Var), sa5.c);
            byte b2 = 0;
            try {
                JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                put.put("allowedPaymentMethods", new JSONArray().put(k0()));
                empty = Optional.of(put);
            } catch (JSONException unused) {
                empty = Optional.empty();
            }
            if (empty.isPresent()) {
                String jSONObject = ((JSONObject) empty.get()).toString();
                g56 g56Var = new g56();
                mif.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
                g56Var.f = jSONObject;
                di4 di4Var = this.e;
                di4Var.getClass();
                e2c b3 = f2c.b();
                b3.d = (char) 23705;
                b3.a = new pf9((Object) g56Var, (byte) 25);
                di4Var.e(0, b3.a()).addOnCompleteListener(getParentActivity(), new lh8(this, b2));
            }
        }
    }

    public final void s0(TLObject tLObject, TLRPC.TL_error tL_error, TL_account.getTmpPassword gettmppassword) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            ztc.h(this.currentAccount).y = (TL_account.tmpPassword) tLObject;
            ztc.h(this.currentAccount).u(false);
            p0();
            return;
        }
        if (!tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            ek.c0(this.currentAccount, tL_error, this, gettmppassword, new Object[0]);
            return;
        }
        try {
            this.f[1].performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        cm.D3(3.25f, this.f[1], null);
        this.f[1].setText("");
    }

    public final /* synthetic */ void t0(TL_account.Password password, byte[] bArr) {
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? q8a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.period = 1800;
        ym7 ym7Var = new ym7(this, gettmppassword, (byte) 7);
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            ym7Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = q8a.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        gettmppassword.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(gettmppassword, ym7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        ym7Var.run(null, tL_error2);
    }

    public final void u0(TLRPC.TL_error tL_error, TLObject tLObject, String str, TL_account.getPassword getpassword) {
        if (tL_error != null) {
            ek.c0(this.currentAccount, tL_error, this, getpassword, new Object[0]);
            V0(true, false);
            R0(false);
            return;
        }
        TL_account.Password password = (TL_account.Password) tLObject;
        if (!TwoStepVerificationActivity.i0(password, false)) {
            ek.u0(getParentActivity(), on6.M0(2131743342, null), true);
            return;
        }
        if (!password.has_password) {
            this.z0 = false;
            p0();
        } else {
            Utilities.e.b(new yf8(this, password, cm.j1(str), false, (byte) 3));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cb, code lost:
    
        if (r8.phone_requested == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d7, code lost:
    
        if (r23.N0 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00e1, code lost:
    
        if (r2.invoice.flexible != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(View view, String str) {
        int i;
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        zl9 zl9Var = this.Z;
        if (zl9Var != null && !this.J) {
            this.d0 = -this.d0;
            cm.D3(this.d0, zl9Var.getTextView(), null);
            cm.D3(this.d0, this.Z.getCheckBox(), null);
            try {
                this.Z.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        boolean z = this.Z0;
        byte b = 1;
        if (z && this.G0.saved_info != null && this.M0 == null) {
            R0(true);
            j18 j18Var = new j18(this, view, (byte) 24);
            if (this.U0) {
                return;
            }
            V0(true, true);
            TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo2 = new TLRPC.TL_payments_validateRequestedInfo();
            this.M0 = tL_payments_validateRequestedInfo2;
            TLRPC.InputInvoice inputInvoice = this.f1;
            if (inputInvoice != null) {
                tL_payments_validateRequestedInfo2.invoice = inputInvoice;
            } else {
                if (this.R0 != null) {
                    TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                    tL_inputInvoiceMessage.peer = getMessagesController().m1(this.R0.k.peer_id);
                    tL_inputInvoiceMessage.msg_id = this.R0.f1();
                    tL_payments_validateRequestedInfo = this.M0;
                    tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
                } else {
                    TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                    tL_inputInvoiceSlug.slug = this.S0;
                    tL_payments_validateRequestedInfo = this.M0;
                    tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
                }
                tL_payments_validateRequestedInfo2 = tL_payments_validateRequestedInfo;
            }
            tL_payments_validateRequestedInfo2.save = true;
            tL_payments_validateRequestedInfo2.info = this.G0.saved_info;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_validateRequestedInfo2, new sh5(this, j18Var, tL_payments_validateRequestedInfo2, (byte) 29), (this.a1 ? 8 : 0) | 2);
            return;
        }
        if (z) {
            TLRPC.PaymentForm paymentForm = this.G0;
            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo = paymentForm.saved_info;
            if (tL_paymentRequestedInfo == null) {
                TLRPC.TL_invoice tL_invoice = paymentForm.invoice;
                if (!tL_invoice.shipping_address_requested) {
                    if (!tL_invoice.email_requested) {
                        if (!tL_invoice.name_requested) {
                        }
                    }
                }
                if (tL_paymentRequestedInfo == null) {
                    TLRPC.TL_invoice tL_invoice2 = paymentForm.invoice;
                    if (tL_invoice2.shipping_address_requested || tL_invoice2.email_requested || tL_invoice2.name_requested || tL_invoice2.phone_requested) {
                        i = 0;
                        if (i != 2 && !paymentForm.additional_methods.isEmpty()) {
                            Objects.requireNonNull(view);
                            U0(new gd(view, (byte) 4));
                            return;
                        } else {
                            p pVar = new p(this.f1, this.G0, this.R0, this.S0, i, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, null, this.v0, this.a1);
                            pVar.g1 = this.g1;
                            pVar.h1 = this.h1;
                            presentFragment(pVar);
                            return;
                        }
                    }
                }
                i = (this.C0 == null && this.A0 == null && this.N0 == null) ? 2 : 1;
                if (i != 2) {
                }
                p pVar2 = new p(this.f1, this.G0, this.R0, this.S0, i, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, null, this.v0, this.a1);
                pVar2.g1 = this.g1;
                pVar2.h1 = this.h1;
                presentFragment(pVar2);
                return;
            }
            if (this.C0 == null) {
                if (this.A0 == null) {
                }
            }
            if (this.K0 == null) {
            }
        }
        if (!this.G0.password_missing && this.C0 != null) {
            if (ztc.h(this.currentAccount).y != null && ztc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                ztc.h(this.currentAccount).y = null;
                ztc.h(this.currentAccount).u(false);
            }
            if (ztc.h(this.currentAccount).y == null) {
                this.b1 = true;
                p pVar3 = new p(this.f1, this.G0, this.R0, this.S0, 3, this.I0, this.K0, this.L0, null, this.B0, this.M0, this.Y0, null, this.v0, this.a1);
                pVar3.g1 = this.g1;
                pVar3.h1 = this.h1;
                presentFragment(pVar3);
                this.b1 = false;
                return;
            }
            if (this.Z0) {
                this.Z0 = false;
                v18.f(this.currentAccount).n(this, v18.c1);
            }
        }
        TLRPC.User user = this.p0;
        if (user == null || user.verified) {
            W0(this.V0[0]);
            return;
        }
        String str2 = "payment_warning_" + this.p0.id;
        SharedPreferences sharedPreferences = ep7.s1(this.currentAccount).c4;
        if (sharedPreferences.getBoolean(str2, false)) {
            W0(this.V0[0]);
            return;
        }
        sharedPreferences.edit().putBoolean(str2, true).commit();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131746958, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.a0("PaymentWarningText", null, 2131746957, this.t0, str);
        alertDialog$Builder.j(on6.M0(2131751730, null), new lh8(this, b));
        showDialog(eeVar);
    }

    public final void w0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new hi2((byte) 0), this.a1 ? (byte) 8 : (byte) 0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131745723, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.X = M0;
        eeVar.V = on6.M0(R.string.AppName, null);
        alertDialog$Builder.j(on6.M0(2131747437, null), null);
        showDialog(eeVar);
    }

    public final void x0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e Q;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            fhb.v1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof TLRPC.PaymentReceipt) || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        vh0 vh0Var = new vh0();
        vh0Var.a = true;
        p pVar = new p((TLRPC.PaymentReceipt) tLObject);
        pVar.g1 = this.g1;
        pVar.h1 = this.h1;
        Q.showAsSheet(pVar, vh0Var);
    }

    public final /* synthetic */ void y0(w41 w41Var, boolean z, TLRPC.Message[] messageArr) {
        w41Var.b();
        byte b = 0;
        if (!z) {
            TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
            tL_payments_getPaymentReceipt.msg_id = messageArr[0].id;
            tL_payments_getPaymentReceipt.peer = ep7.s1(this.currentAccount).m1(messageArr[0].peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getPaymentReceipt, new gh8(this, b), 2);
            return;
        }
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        if (S != null) {
            S.presentFragment(zw1.ja(messageArr[0].id, ug7.B0(messageArr[0])));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public p(TLRPC.PaymentForm paymentForm, ug7 ug7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new qq5[3];
        this.N = new ArrayList();
        this.O = new aua[3];
        this.Q = new r3c[3];
        this.R = new z4c[2];
        this.c0 = new m3c[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        q0(null, paymentForm, ug7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public p(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, ug7 ug7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new qq5[3];
        this.N = new ArrayList();
        this.O = new aua[3];
        this.Q = new r3c[3];
        this.R = new z4c[2];
        this.c0 = new m3c[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        q0(inputInvoice, paymentForm, ug7Var, str, i, tL_payments_validatedRequestedInfo, tL_shippingOption, l, str2, str3, tL_payments_validateRequestedInfo, z, tL_inputPaymentCredentialsGooglePay, eVar, z2);
    }

    public p(TLRPC.PaymentForm paymentForm, TLRPC.InputInvoice inputInvoice, org.telegram.ui.ActionBar.e eVar) {
        this(inputInvoice, paymentForm, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
