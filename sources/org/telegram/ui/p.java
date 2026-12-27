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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p extends org.telegram.ui.ActionBar.e implements m28 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public k5c C0;
    public boolean D0;
    public v23 E0;
    public String F0;
    public TLRPC.PaymentForm G0;
    public boolean H;
    public final vmc H0;
    public ScrollView I;
    public TLRPC.TL_payments_validatedRequestedInfo I0;
    public boolean J;
    public j5c J0;
    public boolean K;
    public m7c K0;
    public TextView L;
    public Long L0;
    public final mr5[] M;
    public zdd M0;
    public final ArrayList N;
    public TLRPC.TL_inputPaymentCredentialsGooglePay N0;
    public final iua[] O;
    public String O0;
    public cnd P;
    public String P0;
    public final ond[] Q;
    public JSONObject Q0;
    public final wod[] R;
    public hh7 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public aod V;
    public String[] V0;
    public c14 W;
    public boolean W0;
    public pi8 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public om9 Z;
    public boolean Z0;
    public final ArrayList a;
    public ni8 a0;
    public boolean a1;
    public final HashMap b;
    public ri8 b0;
    public boolean b1;
    public final HashMap c;
    public final jnd[] c0;
    public bqd c1;
    public final HashMap d;
    public float d0;
    public qi8 d1;
    public zi4 e;
    public TL_account.Password e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public TLRPC.InputInvoice f1;
    public int g0;
    public ege g1;
    public xi9[] h;
    public oh8 h0;
    public ege h1;
    public boolean i0;
    public u42 i1;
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
    public l13 r;
    public boolean r0;
    public l13 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public wh8 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public p(vmc vmcVar) {
        super(null);
        zdd zddVar;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new mr5[3];
        this.N = new ArrayList();
        this.O = new iua[3];
        this.Q = new ond[3];
        this.R = new wod[2];
        this.c0 = new jnd[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        TLRPC.PaymentForm paymentForm = new TLRPC.PaymentForm();
        this.G0 = paymentForm;
        this.H0 = vmcVar;
        paymentForm.bot_id = vmcVar.bot_id;
        paymentForm.invoice = vmcVar.invoice;
        paymentForm.provider_id = vmcVar.provider_id;
        paymentForm.users = vmcVar.users;
        this.K0 = vmcVar.shipping;
        long j = vmcVar.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(vmcVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = vmcVar.title;
        if (vmcVar.info != null) {
            this.M0 = new zdd();
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().n1(vmcVar.bot_id);
                zddVar = this.M0;
                zddVar.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                zddVar = this.M0;
                zddVar.invoice = tL_inputInvoiceSlug;
            }
            zddVar.info = vmcVar.info;
        }
        this.B0 = vmcVar.credentials_title;
    }

    public static JSONObject l0() {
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
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof xmc) {
            xhb.v1(getParentActivity(), this.currentAccount, (xmc) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof vmc) || (R = LaunchActivity.R()) == null) {
            return;
        }
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        p pVar = new p((vmc) tLObject);
        pVar.g1 = this.g1;
        pVar.h1 = this.h1;
        R.showAsSheet(pVar, ti0Var);
    }

    public final void B0(p51 p51Var, boolean z, TLRPC.Message message) {
        p51Var.b();
        if (!z) {
            jcd jcdVar = new jcd();
            jcdVar.msg_id = message.id;
            jcdVar.peer = wp7.w1(this.currentAccount).q1(message.peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(jcdVar, new nh8(this, (byte) 3), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(qx1.qa(message.id, hh7.E0(message)));
        }
    }

    public final /* synthetic */ void C0(TLRPC.TL_error tL_error, odd oddVar) {
        dl.c0(this.currentAccount, tL_error, this, oddVar, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        qi8 qi8Var = this.d1;
        if (qi8Var != null) {
            qi8Var.c(4);
        }
    }

    public final void D0(TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo) {
        this.I0 = tL_payments_validatedRequestedInfo;
        byte b = 0;
        if (this.G0.saved_info != null && !this.X0) {
            pbd pbdVar = new pbd();
            pbdVar.info = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(pbdVar, new bj2(b), this.a1 ? 8 : 0);
        }
        q0();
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
                    dl.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    break;
            }
        }
    }

    public final void F0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new ob1((byte) 8, this, z), 8);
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
            q0();
            return;
        }
        if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                T0(oo6.M0(R.string.AppName, null), oo6.M0(2131747010, null));
                return;
            } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                T0(oo6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                T0(oo6.M0(R.string.AppName, null), oo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? oo6.G(intValue, "Seconds", new Object[0]) : oo6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        this.g0 = Utilities.z(tL_error.text).intValue();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(oo6.M0(2131747396, null), new rt6(this, str, (byte) 21));
        String M0 = oo6.M0(2131742167, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = oo6.M0(2131742168, null);
        Dialog showDialog = showDialog(dfVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    public final /* synthetic */ void G0(boolean z, String str, String str2, vtc vtcVar) {
        vl1 vl1Var = new vl1((Object) this, z, (Object) str, (byte) 13);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(vtcVar, vl1Var, 10);
            return;
        }
        byte[] k12 = an.k1(str2);
        f5c f5cVar = this.e0.new_algo;
        if (!(f5cVar instanceof g5c)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            vl1Var.run(null, tL_error);
            return;
        }
        vtcVar.new_settings.new_password_hash = o4h.b(k12, (g5c) f5cVar);
        if (vtcVar.new_settings.new_password_hash == null) {
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "ALGO_INVALID";
            vl1Var.run(null, tL_error2);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(vtcVar, vl1Var, 10);
    }

    public final /* synthetic */ void H0(TLRPC.TL_error tL_error, TLMethod tLMethod) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            dl.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new hrc(), new nh8(this, (byte) 1), 10);
    }

    public final boolean J0(ww5 ww5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (ww5Var != null) {
                ArrayList arrayList = new ArrayList(ww5Var.getFragmentStack());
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
        if (((str != null && str.equalsIgnoreCase(getMessagesController().r4.U0.f) && this.S0 == null) || (this.S0 != null && getMessagesController().r4.W0.f != null && Objects.equals(this.S0, getMessagesController().r4.W0.f))) && ww5Var != null) {
            ArrayList arrayList2 = new ArrayList(ww5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof qx1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) ww5Var).T(premiumPreviewFragment, !isFinishing());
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
        an.x1(this.fragmentView);
        if (eVar instanceof p) {
            p pVar = (p) eVar;
            pVar.d1 = this.d1;
            pVar.c1 = this.c1;
            pVar.b1 = this.b1;
            pVar.C0 = this.C0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0232, code lost:
    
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
        xf1 xf1Var = new xf1(this.f[0].getText().toString(), num, num2, this.f[3].getText().toString(), this.f[2].getText().toString(), null, null, null, null, this.f[5].getText().toString(), this.f[4].getText().toString(), null, null, null, null, null, null);
        this.B0 = xf1Var.c() + " *" + xf1Var.d();
        boolean z4 = num != null && num2 != null && aee.h(this.currentAccount).d().startsWith("7") && "smartglocal".equals(this.G0.native_provider) && (num2.intValue() > 22 || (num2.intValue() == 22 && num.intValue() > 1));
        String str = (String) xf1Var.a;
        if (!a6h.d(str)) {
            String replaceAll = str.trim().replaceAll("\\s+|-", "");
            if (!a6h.d(replaceAll) && replaceAll != null) {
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
                                String c = xf1Var.c();
                                byte b = 16;
                                byte b2 = 15;
                                if (!"American Express".equals(c) ? !(!"Diners Club".equals(c) ? replaceAll.length() != 16 : replaceAll.length() != 14) : replaceAll.length() == 15) {
                                    if (!z4) {
                                        Object obj = xf1Var.m;
                                        Integer num4 = (Integer) obj;
                                        if (num4 != null && num4.intValue() >= 1 && num4.intValue() <= 12) {
                                            Object obj2 = xf1Var.n;
                                            Integer num5 = (Integer) obj2;
                                            if (num5 != null) {
                                                int a = jog.a(num5.intValue());
                                                if (gph.I == null) {
                                                    gph.I = new gph(b2);
                                                }
                                                if (a >= Calendar.getInstance().get(1)) {
                                                    Integer num6 = (Integer) obj;
                                                    if (num6 != null && num6.intValue() >= 1 && num6.intValue() <= 12 && (num3 = (Integer) obj2) != null) {
                                                        int a2 = jog.a(num3.intValue());
                                                        if (gph.I == null) {
                                                            gph.I = new gph(b2);
                                                        }
                                                        if (a2 >= Calendar.getInstance().get(1)) {
                                                            int intValue = ((Integer) obj2).intValue();
                                                            int intValue2 = ((Integer) obj).intValue();
                                                            int a3 = jog.a(intValue);
                                                            if (gph.I == null) {
                                                                gph.I = new gph(b2);
                                                            }
                                                            if (a3 >= Calendar.getInstance().get(1)) {
                                                                if (gph.I == null) {
                                                                    gph.I = new gph(b2);
                                                                }
                                                                Calendar calendar = Calendar.getInstance();
                                                                if (jog.a(intValue) != calendar.get(1) || intValue2 >= calendar.get(2) + 1) {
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
                                    String str2 = (String) xf1Var.b;
                                    if (!a6h.d(str2)) {
                                        String trim = str2.trim();
                                        String c2 = xf1Var.c();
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
                                                            d79 d79Var = new d79(new tfh((byte) 27), (byte) 20);
                                                            tfh.S3(str3);
                                                            jc5 jc5Var = new jc5(this, b);
                                                            try {
                                                                tfh.S3(str3);
                                                                new hwb(d79Var, str3, xf1Var, jc5Var).execute(new Void[0]);
                                                            } catch (o70 e) {
                                                                jc5Var.a1(e);
                                                            }
                                                        } else if ("smartglocal".equals(this.G0.native_provider)) {
                                                            new ii8(this, xf1Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                                        }
                                                        return;
                                                    } catch (Exception e2) {
                                                        lk4.g(e2, true);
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
        odd oddVar = new odd();
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            oddVar.invoice = inputInvoice;
        } else if (this.R0 != null) {
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = getMessagesController().q1(this.R0.k.peer_id);
            tL_inputInvoiceMessage.msg_id = this.R0.i1();
            oddVar.invoice = tL_inputInvoiceMessage;
        } else {
            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
            tL_inputInvoiceSlug.slug = this.S0;
            oddVar.invoice = tL_inputInvoiceSlug;
        }
        oddVar.form_id = this.G0.form_id;
        if (aee.h(this.currentAccount).y == null || this.C0 == null) {
            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = this.N0;
            if (tL_inputPaymentCredentialsGooglePay != null) {
                oddVar.credentials = tL_inputPaymentCredentialsGooglePay;
            } else {
                TLRPC.TL_inputPaymentCredentials tL_inputPaymentCredentials = new TLRPC.TL_inputPaymentCredentials();
                oddVar.credentials = tL_inputPaymentCredentials;
                tL_inputPaymentCredentials.save = this.Y0;
                tL_inputPaymentCredentials.data = new e1c();
                oddVar.credentials.data.data = this.A0;
            }
        } else {
            TLRPC.TL_inputPaymentCredentialsSaved tL_inputPaymentCredentialsSaved = new TLRPC.TL_inputPaymentCredentialsSaved();
            oddVar.credentials = tL_inputPaymentCredentialsSaved;
            tL_inputPaymentCredentialsSaved.id = this.C0.id;
            tL_inputPaymentCredentialsSaved.tmp_password = aee.h(this.currentAccount).y.tmp_password;
        }
        TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = this.I0;
        if (tL_payments_validatedRequestedInfo != null && (str = tL_payments_validatedRequestedInfo.id) != null) {
            oddVar.requested_info_id = str;
            oddVar.flags |= 1;
        }
        m7c m7cVar = this.K0;
        if (m7cVar != null) {
            oddVar.shipping_option_id = m7cVar.id;
            oddVar.flags |= 2;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            oddVar.tip_amount = l != null ? l.longValue() : 0L;
            oddVar.flags |= 4;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(oddVar, new tn7(this, oddVar, (byte) 7), (this.a1 ? 8 : 0) | 2);
    }

    public final void N0() {
        zdd zddVar;
        if (this.U0) {
            return;
        }
        V0(true, true);
        zdd zddVar2 = new zdd();
        this.M0 = zddVar2;
        TLRPC.InputInvoice inputInvoice = this.f1;
        if (inputInvoice != null) {
            zddVar2.invoice = inputInvoice;
        } else {
            if (this.R0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().q1(this.R0.k.peer_id);
                tL_inputInvoiceMessage.msg_id = this.R0.i1();
                zddVar = this.M0;
                zddVar.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.S0;
                zddVar = this.M0;
                zddVar.invoice = tL_inputInvoiceSlug;
            }
            zddVar2 = zddVar;
        }
        zddVar2.save = this.X0;
        zddVar2.info = new TLRPC.TL_paymentRequestedInfo();
        byte b = 6;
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
        if (this.G0.invoice.shipping_address_requested) {
            this.M0.info.shipping_address = new r5c();
            this.M0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.M0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.M0.info.shipping_address.city = this.f[2].getText().toString();
            this.M0.info.shipping_address.state = this.f[3].getText().toString();
            r5c r5cVar = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            r5cVar.country_iso2 = str;
            r5cVar.post_code = this.f[5].getText().toString();
            this.M0.info.flags |= 8;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(this.M0, new tn7(this, this.M0, b), (this.a1 ? 8 : 0) | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        byte b = 2;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                c14 c14Var = this.W;
                try {
                    c14Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                an.F3(2.5f, c14Var, null);
                return;
            } else {
                V0(true, true);
                eqc eqcVar = new eqc();
                eqcVar.code = text;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(eqcVar, new nh8(this, b), 10);
                return;
            }
        }
        vtc vtcVar = new vtc();
        if (z) {
            this.n.setVisibility(0);
            TL_account.passwordInputSettings passwordinputsettings = new TL_account.passwordInputSettings();
            vtcVar.new_settings = passwordinputsettings;
            passwordinputsettings.flags = 2;
            passwordinputsettings.email = "";
            vtcVar.password = new v2c();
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
                    Toast.makeText(getParentActivity(), oo6.M0(2131747011, null), 0).show();
                } catch (Exception e) {
                    lk4.g(e, true);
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
            vtcVar.password = new v2c();
            TL_account.passwordInputSettings passwordinputsettings2 = new TL_account.passwordInputSettings();
            vtcVar.new_settings = passwordinputsettings2;
            int i = passwordinputsettings2.flags;
            passwordinputsettings2.flags = i | 1;
            passwordinputsettings2.hint = "";
            passwordinputsettings2.new_algo = this.e0.new_algo;
            passwordinputsettings2.flags = i | 3;
            passwordinputsettings2.email = obj2.trim();
            str = obj2;
        }
        V0(true, true);
        Utilities.e.b(new un7((Object) this, z, (Object) str, (Object) obj, (Object) vtcVar, (byte) 15));
    }

    public final void P0(TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo) {
        r5c r5cVar = tL_paymentRequestedInfo.shipping_address;
        jnd[] jndVarArr = this.c0;
        if (r5cVar != null) {
            String str = r5cVar.street_line1;
            String str2 = r5cVar.street_line2;
            String str3 = r5cVar.city;
            String str4 = r5cVar.state;
            String str5 = r5cVar.country_iso2;
            String str6 = r5cVar.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            cz6.w(sb, ", ", str4, ", ", str5);
            jndVarArr[2].b(R.drawable.msg_payment_address, w50.k(sb, ", ", str6), oo6.M0(2131746946, null), true);
        }
        jndVarArr[2].setVisibility(tL_paymentRequestedInfo.shipping_address != null ? 0 : 8);
        String str7 = tL_paymentRequestedInfo.name;
        if (str7 != null) {
            jndVarArr[3].b(R.drawable.msg_contacts, str7, oo6.M0(2131746977, null), true);
        }
        jndVarArr[3].setVisibility(tL_paymentRequestedInfo.name != null ? 0 : 8);
        if (tL_paymentRequestedInfo.phone != null) {
            jndVarArr[4].b(R.drawable.msg_calls, wm8.g().f(tL_paymentRequestedInfo.phone), oo6.M0(2131746975, null), (tL_paymentRequestedInfo.email == null && this.K0 == null) ? false : true);
        }
        jndVarArr[4].setVisibility(tL_paymentRequestedInfo.phone != null ? 0 : 8);
        String str8 = tL_paymentRequestedInfo.email;
        if (str8 != null) {
            jndVarArr[5].b(R.drawable.msg_mention, str8, oo6.M0(2131746980, null), this.K0 != null);
        }
        jndVarArr[5].setVisibility(tL_paymentRequestedInfo.email != null ? 0 : 8);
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
            q0();
        }
    }

    public final void R0(boolean z) {
        this.T0 = z;
        this.K = !z;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getBackButton() != null) {
            this.actionBar.getBackButton().setEnabled(!this.T0);
        }
        jnd jndVar = this.c0[0];
        if (jndVar != null) {
            jndVar.setEnabled(!this.T0);
        }
    }

    public final void S0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        an.F3(2.5f, editTextBoldCursor, null);
    }

    public final void T0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = str;
        dfVar.X = str2;
        showDialog(dfVar);
    }

    public final void U0(Runnable runnable) {
        Integer valueOf = Integer.valueOf(R.drawable.msg_payment_card);
        d01 j = g09.j(getParentActivity(), false, 1, null);
        j.R = oo6.M0(2131746979, null);
        j.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        k5c k5cVar = this.C0;
        if (k5cVar != null) {
            arrayList.add(k5cVar.title);
            arrayList2.add(valueOf);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(valueOf);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<k5c> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            k5c k5cVar2 = arrayList4.get(i);
            i++;
            k5c k5cVar3 = k5cVar2;
            k5c k5cVar4 = this.C0;
            if (k5cVar4 == null || !Objects.equals(k5cVar3.id, k5cVar4.id)) {
                arrayList.add(k5cVar3.title);
                arrayList2.add(valueOf);
                arrayList3.add(k5cVar3);
            }
        }
        ArrayList<j5c> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            j5c j5cVar = arrayList5.get(i2);
            i2++;
            arrayList.add(j5cVar.title);
            arrayList2.add(Integer.valueOf(R.drawable.msg_payment_provider));
        }
        arrayList.add(oo6.M0(2131746978, null));
        arrayList2.add(Integer.valueOf(R.drawable.msg_addbot));
        int[] iArr = new int[arrayList2.size()];
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        ii iiVar = new ii(this, runnable, arrayList3, arrayList, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = iiVar;
        showDialog(j);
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
                    animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<l13, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<l13, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<l13, Float>) property3, 1.0f));
                } else {
                    this.Y.setVisibility(0);
                    this.a0.setEnabled(true);
                    AnimatorSet animatorSet3 = this.w;
                    l13 l13Var = this.s;
                    Property property4 = View.SCALE_X;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(l13Var, (Property<l13, Float>) property4, 0.1f);
                    l13 l13Var2 = this.s;
                    Property property5 = View.SCALE_Y;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(l13Var2, (Property<l13, Float>) property5, 0.1f);
                    l13 l13Var3 = this.s;
                    Property property6 = View.ALPHA;
                    animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(l13Var3, (Property<l13, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property6, 1.0f));
                }
                this.w.addListener(new ji8(this, z2, b));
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
            animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<l13, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<l13, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<l13, Float>) property9, 1.0f));
        } else if (this.x != null) {
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.r, (Property<l13, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<l13, Float>) View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<l13, Float>) View.ALPHA, 0.0f));
        } else {
            this.n.getContentView().setVisibility(0);
            this.n.setEnabled(true);
            AnimatorSet animatorSet6 = this.w;
            l13 l13Var4 = this.r;
            Property property10 = View.SCALE_X;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(l13Var4, (Property<l13, Float>) property10, 0.1f);
            l13 l13Var5 = this.r;
            Property property11 = View.SCALE_Y;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(l13Var5, (Property<l13, Float>) property11, 0.1f);
            l13 l13Var6 = this.r;
            Property property12 = View.ALPHA;
            animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(l13Var6, (Property<l13, Float>) property12, 0.0f));
            if (!isFinishing()) {
                this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property12, 1.0f));
            }
        }
        this.w.addListener(new ji8(this, z2, b2));
        this.w.setDuration(150L);
        this.w.start();
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131746919, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = an.X2(oo6.a0("PaymentTransactionMessage2", null, 2131746920, str, this.t0, this.u0));
        alertDialog$Builder.j(oo6.M0(2131751694, null), new sh8(this, (byte) 5));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        showDialog(dfVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            ond[] ondVarArr = this.Q;
            if (ondVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                TL_account.Password password = this.e0;
                ArrayList arrayList = this.N;
                mr5[] mr5VarArr = this.M;
                wod[] wodVarArr = this.R;
                if (password == null) {
                    V0(true, true);
                    ondVarArr[2].setVisibility(8);
                    wodVarArr[0].setVisibility(8);
                    wodVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    mr5VarArr[0].setVisibility(8);
                    mr5VarArr[1].setVisibility(8);
                    ondVarArr[0].setVisibility(8);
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
                    ondVarArr[2].setVisibility(8);
                    wodVarArr[0].setVisibility(8);
                    wodVarArr[1].setVisibility(8);
                    ondVarArr[1].setText(oo6.M0(2131746956, null));
                    this.W.setVisibility(8);
                    mr5VarArr[0].setVisibility(0);
                    mr5VarArr[1].setVisibility(0);
                    ondVarArr[0].setVisibility(0);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(0);
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((View) arrayList.get(i4)).setVisibility(0);
                    }
                    return;
                }
                ond ondVar = ondVarArr[2];
                String str = this.e0.email_unconfirmed_pattern;
                if (str == null) {
                    str = "";
                }
                ondVar.setText(oo6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                ondVarArr[2].setVisibility(0);
                wodVarArr[0].setVisibility(0);
                wodVarArr[1].setVisibility(0);
                this.W.setVisibility(0);
                ondVarArr[1].setText("");
                mr5VarArr[0].setVisibility(8);
                mr5VarArr[1].setVisibility(8);
                ondVarArr[0].setVisibility(8);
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
        ond[] ondVarArr = this.Q;
        if (ondVarArr[0] != null) {
            iua[] iuaVarArr = this.O;
            if (iuaVarArr[2] != null) {
                TLRPC.PaymentForm paymentForm = this.G0;
                if ((!paymentForm.password_missing && !paymentForm.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    ondVarArr[0].setVisibility(8);
                    iua iuaVar = iuaVarArr[2];
                    hrd.Z(iuaVar, iuaVar.getContext(), R.drawable.greydivider_bottom, fqd.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oo6.M0(2131746986, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = oo6.M0(2131746985, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        ondVarArr[0].getTextView().setMovementMethod(new wm((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new oi8(this), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                ondVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                ondVarArr[0].setVisibility(0);
                iua iuaVar2 = iuaVarArr[2];
                hrd.Z(iuaVar2, iuaVar2.getContext(), R.drawable.greydivider, fqd.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = p0(this.x0);
        this.V.a(oo6.M0(2131746918, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(oo6.a0("PaymentCheckoutPay", null, 2131746976, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(fqd.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    fqd.B1(themedColor, textView2.getBackground());
                    hrd.X(textView2, fqd.Oi, this.c1);
                } else {
                    fqd.B1(536870911 & themedColor, textView2.getBackground());
                    hrd.X(textView2, fqd.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.D6));
        hashSet.add(Integer.valueOf(fqd.v6));
        hashSet.add(Integer.valueOf(fqd.F6));
        hashSet.add(Integer.valueOf(fqd.b7));
        hashSet.add(Integer.valueOf(fqd.a7));
        hashSet.add(Integer.valueOf(fqd.y7));
        hashSet.add(Integer.valueOf(fqd.x7));
        hashSet.add(Integer.valueOf(fqd.X6));
        hashSet.add(Integer.valueOf(fqd.n8));
        hashSet.add(Integer.valueOf(fqd.u8));
        hashSet.add(Integer.valueOf(fqd.p8));
        hashSet.add(Integer.valueOf(fqd.m8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0307, code lost:
    
        if (r15.email_requested == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0fe1, code lost:
    
        if (r11.email_requested == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x1a54, code lost:
    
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
    /* JADX WARN: Removed duplicated region for block: B:681:0x1c02  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0493  */
    /* JADX WARN: Type inference failed for: r12v223, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v224, types: [android.view.ViewGroup, android.widget.LinearLayout] */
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
        iua iuaVar;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo3;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo4;
        String str2;
        FrameLayout frameLayout;
        int i5;
        byte b5;
        String str3;
        byte b6;
        byte b7;
        r5c r5cVar;
        r5c r5cVar2;
        r5c r5cVar3;
        r5c r5cVar4;
        r5c r5cVar5;
        r5c r5cVar6;
        String str4;
        String str5;
        BufferedReader bufferedReader;
        switch (this.y0) {
            case 0:
                this.actionBar.setTitle(oo6.L0(2131746940));
                break;
            case 1:
                this.actionBar.setTitle(oo6.L0(2131746939));
                break;
            case 2:
            case 3:
                j5c j5cVar = this.J0;
                if (j5cVar != null && !TextUtils.isEmpty(j5cVar.title)) {
                    this.actionBar.setTitle(this.J0.title);
                    break;
                } else {
                    this.actionBar.setTitle(oo6.L0(2131746990));
                    break;
                }
                break;
            case 4:
                boolean z2 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z2) {
                    aVar.setTitle("Test ".concat(oo6.L0(2131746983)));
                    break;
                } else {
                    aVar.setTitle(oo6.L0(2131746983));
                    break;
                }
            case 5:
                boolean z3 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z3) {
                    aVar2.setTitle("Test ".concat(oo6.L0(2131746947)));
                    break;
                } else {
                    aVar2.setTitle(oo6.L0(2131746947));
                    break;
                }
            case 6:
                this.actionBar.setTitle(oo6.L0(2131746958));
                break;
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ei8(this));
        s6 y = this.actionBar.y();
        byte b8 = this.y0;
        int i6 = 6;
        final byte b9 = 3;
        if (b8 == 0 || b8 == 1 || b8 == 2 || b8 == 3 || b8 == 4 || b8 == 6) {
            this.n = y.g(1, R.drawable.ic_ab_done, an.M(56.0f), oo6.L0(2131751277));
            l13 l13Var = new l13(context, 1);
            this.r = l13Var;
            l13Var.setAlpha(0.0f);
            this.r.setScaleX(0.1f);
            this.r.setScaleY(0.1f);
            this.r.setVisibility(4);
            this.n.addView(this.r, hyg.c(-1.0f, -1));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.fragmentView = frameLayout2;
        hrd.h(fqd.U6, getResourceProvider(), frameLayout2);
        ScrollView scrollView = new ScrollView(context);
        this.I = scrollView;
        scrollView.setFillViewport(true);
        an.z3(this.I, getThemedColor(fqd.m8));
        frameLayout2.addView(this.I, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, this.y0 == 4 ? 48.0f : 0.0f));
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
                            this.M[i2] = new mr5(context, this.c1);
                            hrd.h(fqd.X5, getResourceProvider(), this.M[i2]);
                            this.M[i2].setText(oo6.L0(2131746946));
                            this.U.addView(this.M[i2], hyg.o(-1, -2));
                        } else if (i3 == i6) {
                            this.O[i2] = new iua(context, (Object) null);
                            this.U.addView(this.O[i2], hyg.o(-1, -2));
                            this.M[i9] = new mr5(context, this.c1);
                            hrd.h(fqd.X5, getResourceProvider(), this.M[i9]);
                            this.M[i9].setText(oo6.L0(2131746936));
                            this.U.addView(this.M[i9], hyg.o(-1, -2));
                        }
                        if (i3 == 8) {
                            ?? linearLayout2 = new LinearLayout(context);
                            ?? r12 = i2;
                            linearLayout2.setClipChildren(r12);
                            linearLayout2.setOrientation(r12 == true ? 1 : 0);
                            this.U.addView(linearLayout2, hyg.o(-1, 50));
                            hrd.h(fqd.X5, getResourceProvider(), linearLayout2);
                            frameLayout = linearLayout2;
                        } else if (i3 == b11) {
                            frameLayout = (ViewGroup) this.f[8].getParent();
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            this.U.addView(frameLayout, hyg.o(-1, 50));
                            int i10 = fqd.X5;
                            hrd.h(i10, getResourceProvider(), frameLayout);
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
                                        fa2 fa2Var = new fa2(context, (byte) 16);
                                        hrd.h(i10, getResourceProvider(), fa2Var);
                                        this.N.add(fa2Var);
                                        frameLayout.addView(fa2Var, new FrameLayout.LayoutParams(-1, i9, 83));
                                    }
                                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                                    if (i3 != b11) {
                                        editTextBoldCursorArr[i3] = new gs5(context);
                                    } else {
                                        editTextBoldCursorArr[i3] = new EditTextBoldCursor(context);
                                    }
                                    this.f[i3].setTag(Integer.valueOf(i3));
                                    this.f[i3].setTextSize(1, 16.0f);
                                    hrd.D(this.f[i3], fqd.B6, getResourceProvider());
                                    EditTextBoldCursor editTextBoldCursor = this.f[i3];
                                    int i12 = fqd.A6;
                                    hrd.X(editTextBoldCursor, i12, getResourceProvider());
                                    this.f[i3].setBackgroundDrawable(null);
                                    hrd.v(this.f[i3], i12, getResourceProvider());
                                    this.f[i3].setCursorSize(an.M(20.0f));
                                    this.f[i3].setCursorWidth(1.5f);
                                    if (i3 == 4) {
                                        final byte b12 = 0;
                                        this.f[i3].setOnTouchListener(new View.OnTouchListener(this) { // from class: rh8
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
                                                                z23 z23Var = new z23(null, false);
                                                                z23Var.n = true;
                                                                z23Var.r = new sh8(pVar, (byte) 4);
                                                                pVar.presentFragment(z23Var);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (pVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                z23 z23Var2 = new z23(null, false);
                                                                z23Var2.n = true;
                                                                z23Var2.r = new sh8(pVar, (byte) 2);
                                                                pVar.presentFragment(z23Var2);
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
                                            this.f[i3].setHint(oo6.L0(2131746945));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo5 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo5 != null && (r5cVar = tL_paymentRequestedInfo5.shipping_address) != null) {
                                                this.f[i3].setText(r5cVar.street_line1);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            this.f[i3].setHint(oo6.L0(2131746944));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo6 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo6 != null && (r5cVar2 = tL_paymentRequestedInfo6.shipping_address) != null) {
                                                this.f[i3].setText(r5cVar2.street_line2);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            this.f[i3].setHint(oo6.L0(2131746943));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo7 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo7 != null && (r5cVar3 = tL_paymentRequestedInfo7.shipping_address) != null) {
                                                this.f[i3].setText(r5cVar3.city);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            this.f[i3].setHint(oo6.L0(2131746933));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo8 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo8 != null && (r5cVar4 = tL_paymentRequestedInfo8.shipping_address) != null) {
                                                this.f[i3].setText(r5cVar4.state);
                                                break;
                                            }
                                            break;
                                        case 4:
                                            this.f[i3].setHint(oo6.L0(2131746942));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo9 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo9 != null && (r5cVar5 = tL_paymentRequestedInfo9.shipping_address) != null) {
                                                String str8 = (String) hashMap2.get(r5cVar5.country_iso2);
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
                                            this.f[i3].setHint(oo6.L0(2131746932));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo10 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo10 != null && (r5cVar6 = tL_paymentRequestedInfo10.shipping_address) != null) {
                                                this.f[i3].setText(r5cVar6.post_code);
                                                break;
                                            }
                                            break;
                                        case 6:
                                            this.f[i3].setHint(oo6.L0(2131746938));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo11 = this.G0.saved_info;
                                            if (tL_paymentRequestedInfo11 != null && (str4 = tL_paymentRequestedInfo11.name) != null) {
                                                this.f[i3].setText(str4);
                                                break;
                                            }
                                            break;
                                        case 7:
                                            this.f[i3].setHint(oo6.L0(2131746941));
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
                                        hrd.X(this.L, i12, getResourceProvider());
                                        this.L.setTextSize(1, 16.0f);
                                        frameLayout.addView(this.L, hyg.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                                        this.f[i3].setPadding(an.M(10.0f), 0, 0, 0);
                                        this.f[i3].setGravity(19);
                                        this.f[i3].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                                        frameLayout.addView(this.f[i3], hyg.k(0.0f, 12.0f, 21.0f, 6.0f, 55, -2));
                                        this.f[i3].addTextChangedListener(new fi8(this, (byte) 1));
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.f;
                                        if (i3 == b11) {
                                            editTextBoldCursorArr3[i3].setPadding(0, 0, 0, 0);
                                            this.f[i3].setGravity(19);
                                            frameLayout.addView(this.f[i3], hyg.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                                            this.f[i3].addTextChangedListener(new ho2(this, (byte) 4));
                                        } else {
                                            editTextBoldCursorArr3[i3].setPadding(0, 0, 0, an.M(6.0f));
                                            this.f[i3].setGravity(oo6.a0 ? (byte) 5 : b9);
                                            frameLayout.addView(this.f[i3], hyg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                                        }
                                    }
                                    this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ph8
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
                                            String n = user != null ? a03.n(user.first_name, user.last_name) : str3;
                                            this.Q[1] = new ond(context, this.c1);
                                            hrd.Z(this.Q[1], context, R.drawable.greydivider_bottom, fqd.V6);
                                            this.U.addView(this.Q[1], hyg.o(-1, -2));
                                            TLRPC.TL_invoice tL_invoice4 = this.G0.invoice;
                                            boolean z4 = tL_invoice4.email_to_provider;
                                            if (z4 && tL_invoice4.phone_to_provider) {
                                                this.Q[1].setText(oo6.Y(2131746950, "PaymentPhoneEmailToProvider", n));
                                            } else {
                                                ond[] ondVarArr = this.Q;
                                                if (z4) {
                                                    ondVarArr[1].setText(oo6.Y(2131746968, "PaymentEmailToProvider", n));
                                                } else {
                                                    ondVarArr[1].setText(oo6.Y(2131746949, "PaymentPhoneToProvider", n));
                                                }
                                            }
                                        } else {
                                            this.O[1] = new iua(context, (Object) null);
                                            this.U.addView(this.O[1], hyg.o(-1, -2));
                                            b5 = b11;
                                            str3 = str6;
                                            b6 = b9;
                                        }
                                        cnd cndVar = new cnd(context, this.c1);
                                        this.P = cndVar;
                                        hrd.Q(cndVar, fqd.L0(true), hrd.M(fqd.X5), hrd.M(fqd.c6));
                                        this.P.f(oo6.L0(2131746935), this.X0, false);
                                        this.U.addView(this.P, hyg.o(-1, -2));
                                        b7 = 10;
                                        this.P.setOnClickListener(new qh8(this, b7));
                                        this.Q[0] = new ond(context, this.c1);
                                        hrd.Z(this.Q[0], context, R.drawable.greydivider_bottom, fqd.V6);
                                        this.Q[0].setText(oo6.L0(2131746934));
                                        this.U.addView(this.Q[0], hyg.o(-1, -2));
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
                                hrd.D(this.f[i3], fqd.B6, getResourceProvider());
                                EditTextBoldCursor editTextBoldCursor4 = this.f[i3];
                                int i122 = fqd.A6;
                                hrd.X(editTextBoldCursor4, i122, getResourceProvider());
                                this.f[i3].setBackgroundDrawable(null);
                                hrd.v(this.f[i3], i122, getResourceProvider());
                                this.f[i3].setCursorSize(an.M(20.0f));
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
                                this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ph8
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
                            hrd.D(this.f[i3], fqd.B6, getResourceProvider());
                            EditTextBoldCursor editTextBoldCursor42 = this.f[i3];
                            int i1222 = fqd.A6;
                            hrd.X(editTextBoldCursor42, i1222, getResourceProvider());
                            this.f[i3].setBackgroundDrawable(null);
                            hrd.v(this.f[i3], i1222, getResourceProvider());
                            this.f[i3].setCursorSize(an.M(20.0f));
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
                            this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ph8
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
                        hrd.D(this.f[i3], fqd.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor422 = this.f[i3];
                        int i12222 = fqd.A6;
                        hrd.X(editTextBoldCursor422, i12222, getResourceProvider());
                        this.f[i3].setBackgroundDrawable(null);
                        hrd.v(this.f[i3], i12222, getResourceProvider());
                        this.f[i3].setCursorSize(an.M(20.0f));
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
                        this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ph8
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
                    iuaVar = this.O[1];
                    if (iuaVar == null) {
                        TLRPC.TL_invoice tL_invoice5 = this.G0.invoice;
                        iuaVar.setVisibility((tL_invoice5.name_requested || tL_invoice5.phone_requested || tL_invoice5.email_requested) ? 0 : 8);
                    } else {
                        ond ondVar = this.Q[1];
                        if (ondVar != null) {
                            TLRPC.TL_invoice tL_invoice6 = this.G0.invoice;
                            ondVar.setVisibility((tL_invoice6.name_requested || tL_invoice6.phone_requested || tL_invoice6.email_requested) ? 0 : 8);
                        }
                    }
                    mr5 mr5Var = this.M[1];
                    TLRPC.TL_invoice tL_invoice7 = this.G0.invoice;
                    mr5Var.setVisibility((!tL_invoice7.name_requested || tL_invoice7.phone_requested || tL_invoice7.email_requested) ? 0 : 8);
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
                        k0(null);
                    } else {
                        k0(this.G0.saved_info.phone);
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
                                lk4.f(e3);
                            }
                            if (str7 != null && (str2 = (String) hashMap.get(str7)) != null && this.a.indexOf(str2) != -1) {
                                this.f[8].setText((CharSequence) this.b.get(str2));
                            }
                        }
                    }
                }
                e = e2;
                lk4.f(e);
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
                iuaVar = this.O[1];
                if (iuaVar == null) {
                }
                mr5 mr5Var2 = this.M[1];
                TLRPC.TL_invoice tL_invoice72 = this.G0.invoice;
                mr5Var2.setVisibility((!tL_invoice72.name_requested || tL_invoice72.phone_requested || tL_invoice72.email_requested) ? 0 : 8);
                if (!this.G0.invoice.shipping_address_requested) {
                }
                tL_paymentRequestedInfo3 = this.G0.saved_info;
                if (tL_paymentRequestedInfo3 != null) {
                }
                k0(null);
                if (this.f[8].length() == 0) {
                }
            }
        } else {
            int i15 = 3;
            byte b17 = 12;
            byte b18 = 17;
            int i16 = 2131746984;
            if (b10 == 2) {
                e1c e1cVar = this.G0.native_params;
                if (e1cVar != null) {
                    try {
                        JSONObject c2 = p4h.c(e1cVar.data);
                        String optString = c2.optString("google_pay_public_key");
                        if (!TextUtils.isEmpty(optString)) {
                            this.O0 = optString;
                        }
                        this.P0 = c2.optString("acquirer_bank_country");
                        this.Q0 = c2.optJSONObject("gpay_parameters");
                    } catch (Exception e4) {
                        lk4.f(e4);
                    }
                }
                if (this.W0 || this.J0 != null) {
                    if (this.O0 != null || this.Q0 != null) {
                        s0(context);
                    }
                    j0(context);
                    this.U.addView(this.S, hyg.o(-1, 50));
                    this.D0 = true;
                    V0(true, true);
                    this.r.setVisibility(0);
                    this.n.setEnabled(false);
                    this.n.getContentView().setVisibility(4);
                    an.u(context, true);
                    ki8 ki8Var = new ki8(this, context);
                    this.x = ki8Var;
                    ki8Var.getSettings().setJavaScriptEnabled(true);
                    this.x.getSettings().setDomStorageEnabled(true);
                    this.x.getSettings().setSupportZoom(true);
                    this.x.getSettings().setBuiltInZoomControls(true);
                    this.x.getSettings().setDisplayZoomControls(false);
                    this.x.getSettings().setUseWideViewPort(true);
                    this.x.getSettings().setMixedContentMode(0);
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                    this.x.addJavascriptInterface(new PaymentFormActivity$TelegramWebviewProxy(this), "TelegramWebviewProxy");
                    this.x.setWebViewClient(new di8(this, context, (byte) 1));
                    this.U.addView(this.x, hyg.c(-2.0f, -1));
                    this.O[2] = new iua(context, (Object) null);
                    this.U.addView(this.O[2], hyg.o(-1, -2));
                    cnd cndVar2 = new cnd(context, this.c1);
                    this.P = cndVar2;
                    hrd.Q(cndVar2, fqd.L0(true), hrd.M(fqd.X5), hrd.M(fqd.c6));
                    this.P.f(oo6.L0(2131746987), this.Y0, false);
                    this.U.addView(this.P, hyg.o(-1, -2));
                    this.P.setOnClickListener(new qh8(this, (byte) 11));
                    this.Q[0] = new ond(context, this.c1);
                    hrd.Z(this.Q[0], context, R.drawable.greydivider_bottom, fqd.V6);
                    Y0();
                    this.U.addView(this.Q[0], hyg.o(-1, -2));
                } else {
                    e1c e1cVar2 = this.G0.native_params;
                    if (e1cVar2 != null) {
                        try {
                            JSONObject c3 = p4h.c(e1cVar2.data);
                            try {
                                this.k0 = c3.getBoolean("need_country");
                            } catch (Exception unused) {
                                this.k0 = false;
                            }
                            try {
                                this.l0 = c3.getBoolean("need_zip");
                            } catch (Exception unused2) {
                                this.l0 = false;
                            }
                            try {
                                this.m0 = c3.getBoolean("need_cardholder_name");
                            } catch (Exception unused3) {
                                this.m0 = false;
                            }
                            if (c3.has("public_token")) {
                                this.n0 = c3.getString("public_token");
                            } else {
                                try {
                                    this.n0 = c3.getString("publishable_key");
                                } catch (Exception unused4) {
                                    this.n0 = "";
                                }
                            }
                            this.o0 = !c3.optBoolean("google_pay_hidden", false);
                        } catch (Exception e5) {
                            lk4.f(e5);
                        }
                    }
                    if (this.o0 && ((!TextUtils.isEmpty(this.n0) && "stripe".equals(this.G0.native_provider)) || this.Q0 != null)) {
                        s0(context);
                    }
                    int i17 = 6;
                    this.f = new EditTextBoldCursor[6];
                    int i18 = 0;
                    while (i18 < i17) {
                        if (i18 == 0) {
                            this.M[0] = new mr5(context, this.c1);
                            hrd.h(fqd.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(oo6.L0(i16));
                            this.U.addView(this.M[0], hyg.o(-1, -2));
                        } else if (i18 == 4) {
                            this.M[1] = new mr5(context, this.c1);
                            hrd.h(fqd.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(oo6.L0(2131746993));
                            this.U.addView(this.M[1], hyg.o(-1, -2));
                        }
                        boolean z6 = (i18 == i15 || i18 == 5 || (i18 == 4 && !this.l0)) ? false : true;
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setClipChildren(false);
                        int i19 = fqd.X5;
                        hrd.h(i19, getResourceProvider(), frameLayout3);
                        this.U.addView(frameLayout3, hyg.o(-1, 50));
                        this.f[i18] = new EditTextBoldCursor(context);
                        this.f[i18].setTag(Integer.valueOf(i18));
                        this.f[i18].setTextSize(1, 16.0f);
                        hrd.D(this.f[i18], fqd.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor5 = this.f[i18];
                        int i20 = fqd.A6;
                        hrd.X(editTextBoldCursor5, i20, getResourceProvider());
                        this.f[i18].setBackgroundDrawable(null);
                        hrd.v(this.f[i18], i20, getResourceProvider());
                        this.f[i18].setCursorSize(an.M(20.0f));
                        this.f[i18].setCursorWidth(1.5f);
                        if (i18 == 3) {
                            this.f[i18].setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
                            this.f[i18].setInputType(q28.N1);
                            this.f[i18].setTypeface(Typeface.DEFAULT);
                            this.f[i18].setTransformationMethod(PasswordTransformationMethod.getInstance());
                        } else if (i18 == 0) {
                            this.f[i18].setInputType(3);
                        } else if (i18 == 4) {
                            final byte b19 = 1;
                            this.f[i18].setOnTouchListener(new View.OnTouchListener(this) { // from class: rh8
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
                                                    z23 z23Var = new z23(null, false);
                                                    z23Var.n = true;
                                                    z23Var.r = new sh8(pVar, (byte) 4);
                                                    pVar.presentFragment(z23Var);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                        default:
                                            if (pVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    z23 z23Var2 = new z23(null, false);
                                                    z23Var2.n = true;
                                                    z23Var2.r = new sh8(pVar, (byte) 2);
                                                    pVar.presentFragment(z23Var2);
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
                            this.f[i18].setHint(oo6.L0(2131746988));
                        } else if (i18 == 1) {
                            this.f[i18].setHint(oo6.L0(2131746991));
                        } else if (i18 == 2) {
                            this.f[i18].setHint(oo6.L0(2131746989));
                        } else if (i18 == 3) {
                            this.f[i18].setHint(oo6.L0(2131746992));
                        } else if (i18 == 4) {
                            this.f[i18].setHint(oo6.L0(2131746942));
                        } else if (i18 == 5) {
                            this.f[i18].setHint(oo6.L0(2131746932));
                        }
                        if (i18 == 0) {
                            this.f[i18].addTextChangedListener(new li8(this));
                        } else if (i18 == 1) {
                            this.f[i18].addTextChangedListener(new mi8(this));
                        }
                        int i21 = i16;
                        this.f[i18].setPadding(0, 0, 0, an.M(6.0f));
                        this.f[i18].setGravity(oo6.a0 ? 5 : 3);
                        frameLayout3.addView(this.f[i18], hyg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b20 = 4;
                        this.f[i18].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ph8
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
                            this.O[0] = new iua(context, (Object) null);
                            this.U.addView(this.O[0], hyg.o(-1, -2));
                        } else if (i18 == 5) {
                            this.O[2] = new iua(context, (Object) null);
                            this.U.addView(this.O[2], hyg.o(-1, -2));
                            cnd cndVar3 = new cnd(context, this.c1);
                            this.P = cndVar3;
                            hrd.Q(cndVar3, fqd.L0(true), hrd.M(i19), hrd.M(fqd.c6));
                            this.P.f(oo6.L0(2131746987), this.Y0, false);
                            this.U.addView(this.P, hyg.o(-1, -2));
                            this.P.setOnClickListener(new qh8(this, b17));
                            this.Q[0] = new ond(context, this.c1);
                            hrd.Z(this.Q[0], context, R.drawable.greydivider_bottom, fqd.V6);
                            Y0();
                            this.U.addView(this.Q[0], hyg.o(-1, -2));
                        } else if (i18 == 0) {
                            j0(context);
                            frameLayout3.addView(this.S, hyg.d(-2, -2.0f, (oo6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 4.0f, 0.0f));
                        }
                        if (z6) {
                            fa2 fa2Var2 = new fa2(context, b18);
                            hrd.h(i19, getResourceProvider(), fa2Var2);
                            this.N.add(fa2Var2);
                            frameLayout3.addView(fa2Var2, new FrameLayout.LayoutParams(-1, 1, 83));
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
                ArrayList<m7c> arrayList = this.I0.shipping_options;
                int size = arrayList == null ? 0 : arrayList.size();
                this.h = new xi9[size];
                int i22 = 0;
                while (i22 < size) {
                    m7c m7cVar = this.I0.shipping_options.get(i22);
                    this.h[i22] = new xi9(context);
                    this.h[i22].setTag(Integer.valueOf(i22));
                    hrd.Q(this.h[i22], fqd.L0(true), hrd.M(fqd.X5), hrd.M(fqd.c6));
                    this.h[i22].c(cz6.n(p0(m7cVar.prices), " - ", m7cVar.title), i22 == 0, i22 != size + (-1));
                    this.h[i22].setOnClickListener(new qh8(this, (byte) 13));
                    this.U.addView(this.h[i22]);
                    i22++;
                }
                this.Q[0] = new ond(context, this.c1);
                hrd.Z(this.Q[0], context, R.drawable.greydivider_bottom, fqd.V6);
                this.U.addView(this.Q[0], hyg.o(-1, -2));
            } else if (b10 == 3) {
                this.f = new EditTextBoldCursor[2];
                int i23 = 0;
                for (int i24 = 2; i23 < i24; i24 = 2) {
                    if (i23 == 0) {
                        z = false;
                        this.M[0] = new mr5(context, this.c1);
                        hrd.h(fqd.X5, getResourceProvider(), this.M[0]);
                        this.M[0].setText(oo6.L0(2131746984));
                        this.U.addView(this.M[0], hyg.o(-1, -2));
                    } else {
                        z = false;
                    }
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    frameLayout4.setClipChildren(z);
                    this.U.addView(frameLayout4, hyg.o(-1, 50));
                    int i25 = fqd.X5;
                    hrd.h(i25, getResourceProvider(), frameLayout4);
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
                        fa2 fa2Var3 = new fa2(context, (byte) 14);
                        hrd.h(i25, getResourceProvider(), fa2Var3);
                        this.N.add(fa2Var3);
                        frameLayout4.addView(fa2Var3, new FrameLayout.LayoutParams(-1, 1, 83));
                    }
                    this.f[i23] = new EditTextBoldCursor(context);
                    this.f[i23].setTag(Integer.valueOf(i23));
                    this.f[i23].setTextSize(1, 16.0f);
                    hrd.D(this.f[i23], fqd.B6, getResourceProvider());
                    EditTextBoldCursor editTextBoldCursor6 = this.f[i23];
                    int i26 = fqd.A6;
                    hrd.X(editTextBoldCursor6, i26, getResourceProvider());
                    this.f[i23].setBackgroundDrawable(null);
                    hrd.v(this.f[i23], i26, getResourceProvider());
                    this.f[i23].setCursorSize(an.M(20.0f));
                    this.f[i23].setCursorWidth(1.5f);
                    EditTextBoldCursor[] editTextBoldCursorArr8 = this.f;
                    if (i23 == 0) {
                        editTextBoldCursorArr8[i23].setOnTouchListener(new p72((byte) 12));
                        this.f[i23].setInputType(0);
                    } else {
                        editTextBoldCursorArr8[i23].setInputType(q28.M1);
                        this.f[i23].setTypeface(Typeface.DEFAULT);
                    }
                    this.f[i23].setImeOptions(268435462);
                    if (i23 == 0) {
                        EditTextBoldCursor editTextBoldCursor7 = this.f[i23];
                        k5c k5cVar = this.C0;
                        editTextBoldCursor7.setText(k5cVar == null ? "" : k5cVar.title);
                    } else if (i23 == 1) {
                        this.f[i23].setHint(oo6.L0(2131748365));
                        this.f[i23].requestFocus();
                    }
                    this.f[i23].setPadding(0, 0, 0, an.M(6.0f));
                    this.f[i23].setGravity(oo6.a0 ? 5 : 3);
                    frameLayout4.addView(this.f[i23], hyg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    final byte b21 = 0;
                    this.f[i23].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ph8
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
                        this.Q[0] = new ond(context, this.c1);
                        ond ondVar2 = this.Q[0];
                        k5c k5cVar2 = this.C0;
                        ondVar2.setText(oo6.Y(2131746971, "PaymentConfirmationMessage", k5cVar2 == null ? "" : k5cVar2.title));
                        ond ondVar3 = this.Q[0];
                        int i27 = fqd.V6;
                        hrd.Z(ondVar3, context, R.drawable.greydivider, i27);
                        this.U.addView(this.Q[0], hyg.o(-1, -2));
                        this.R[0] = new wod(context, this.c1);
                        hrd.Q(this.R[0], fqd.L0(true), hrd.M(i25), hrd.M(fqd.c6));
                        this.R[0].b(oo6.L0(2131746970), false);
                        this.U.addView(this.R[0], hyg.o(-1, -2));
                        this.R[0].setOnClickListener(new qh8(this, b21));
                        this.Q[1] = new ond(context, this.c1);
                        hrd.Z(this.Q[1], context, R.drawable.greydivider_bottom, i27);
                        this.U.addView(this.Q[1], hyg.o(-1, -2));
                    }
                    i23++;
                }
            } else if (b10 == 4 || b10 == 5) {
                ri8 ri8Var = new ri8(context);
                this.b0 = ri8Var;
                hrd.h(fqd.X5, getResourceProvider(), ri8Var);
                hh7 hh7Var = this.R0;
                if (hh7Var != null) {
                    this.b0.b((TLRPC.TL_messageMediaInvoice) hh7Var.k.media, this.t0);
                } else {
                    vmc vmcVar = this.H0;
                    if (vmcVar != null) {
                        this.b0.c(vmcVar, this.t0);
                    } else if (this.S0 != null || this.f1 != null) {
                        ri8 ri8Var2 = this.b0;
                        TLRPC.PaymentForm paymentForm3 = this.G0;
                        ri8Var2.a(paymentForm3.title, paymentForm3.description, paymentForm3.photo, this.t0, paymentForm3);
                    }
                }
                this.U.addView(this.b0, hyg.o(-1, -2));
                this.O[0] = new iua(context, (Object) null);
                this.U.addView(this.O[0], hyg.o(-1, -2));
                ArrayList arrayList2 = new ArrayList(this.G0.invoice.prices);
                this.x0 = arrayList2;
                m7c m7cVar2 = this.K0;
                if (m7cVar2 != null) {
                    arrayList2.addAll(m7cVar2.prices);
                }
                this.V0 = new String[1];
                for (int i28 = 0; i28 < this.x0.size(); i28++) {
                    n4c n4cVar = (n4c) this.x0.get(i28);
                    aod aodVar = new aod(context);
                    hrd.h(fqd.X5, getResourceProvider(), aodVar);
                    aodVar.a(n4cVar.label, oo6.D0().p(n4cVar.amount, this.G0.invoice.currency), false);
                    this.U.addView(aodVar);
                }
                if (this.y0 == 5 && this.L0 != null) {
                    aod aodVar2 = new aod(context);
                    hrd.h(fqd.X5, getResourceProvider(), aodVar2);
                    aodVar2.a(oo6.L0(2131746922), oo6.D0().p(this.L0.longValue(), this.G0.invoice.currency), false);
                    this.U.addView(aodVar2);
                }
                aod aodVar3 = new aod(context);
                this.V = aodVar3;
                int i29 = fqd.X5;
                hrd.h(i29, getResourceProvider(), aodVar3);
                this.V0[0] = p0(this.x0);
                this.V.a(oo6.L0(2131746918), this.V0[0], true);
                float f = 14.0f;
                if (this.y0 == 4 && (this.G0.invoice.flags & 256) != 0) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.setClipChildren(false);
                    hrd.h(i29, getResourceProvider(), frameLayout5);
                    this.U.addView(frameLayout5, hyg.o(-1, this.G0.invoice.suggested_tip_amounts.isEmpty() ? 40 : 78));
                    frameLayout5.setOnClickListener(new qh8(this, (byte) 1));
                    aod aodVar4 = new aod(context);
                    hrd.h(i29, getResourceProvider(), aodVar4);
                    aodVar4.a(oo6.L0(2131746921), "", false);
                    frameLayout5.addView(aodVar4);
                    this.f = new EditTextBoldCursor[]{new EditTextBoldCursor(context)};
                    this.f[0].setTag(0);
                    this.f[0].setTextSize(1, 16.0f);
                    EditTextBoldCursor editTextBoldCursor8 = this.f[0];
                    int i30 = fqd.t6;
                    hrd.D(editTextBoldCursor8, i30, getResourceProvider());
                    hrd.X(this.f[0], i30, getResourceProvider());
                    this.f[0].setBackgroundDrawable(null);
                    hrd.v(this.f[0], fqd.A6, getResourceProvider());
                    this.f[0].setCursorSize(an.M(20.0f));
                    this.f[0].setCursorWidth(1.5f);
                    this.f[0].setInputType(3);
                    this.f[0].setImeOptions(268435462);
                    this.f[0].setHint(oo6.D0().p(0L, this.G0.invoice.currency));
                    this.f[0].setPadding(0, 0, 0, an.M(6.0f));
                    this.f[0].setGravity(oo6.a0 ? 3 : 5);
                    frameLayout5.addView(this.f[0], hyg.d(-1, -2.0f, 51, 21.0f, 9.0f, 21.0f, 1.0f));
                    this.f[0].addTextChangedListener(new vh8(this));
                    this.f[0].setOnEditorActionListener(new gj((byte) 4));
                    this.f[0].requestFocus();
                    if (!this.G0.invoice.suggested_tip_amounts.isEmpty()) {
                        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                        horizontalScrollView.setHorizontalScrollBarEnabled(false);
                        horizontalScrollView.setVerticalScrollBarEnabled(false);
                        horizontalScrollView.setClipToPadding(false);
                        horizontalScrollView.setPadding(an.M(21.0f), 0, an.M(21.0f), 0);
                        horizontalScrollView.setFillViewport(true);
                        frameLayout5.addView(horizontalScrollView, hyg.d(-1, 30.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[1];
                        int size2 = this.G0.invoice.suggested_tip_amounts.size();
                        wh8 wh8Var = new wh8(context, size2, iArr, iArr2);
                        this.w0 = wh8Var;
                        wh8Var.setOrientation(0);
                        horizontalScrollView.addView(this.w0, hyg.x(-1, 30, 51));
                        int themedColor = getThemedColor(fqd.Ni);
                        int i31 = 0;
                        while (i31 < size2) {
                            boolean z9 = oo6.a0;
                            TLRPC.PaymentForm paymentForm4 = this.G0;
                            long longValue = z9 ? paymentForm4.invoice.suggested_tip_amounts.get((size2 - i31) - 1).longValue() : paymentForm4.invoice.suggested_tip_amounts.get(i31).longValue();
                            String p = oo6.D0().p(longValue, this.G0.invoice.currency);
                            TextView k = dd9.k(context, 1, f);
                            k.setTypeface(an.o());
                            k.setLines(1);
                            k.setTag(Long.valueOf(longValue));
                            k.setMaxLines(1);
                            k.setText(p);
                            k.setPadding(an.M(15.0f), 0, an.M(15.0f), 0);
                            hrd.X(k, fqd.T8, getResourceProvider());
                            k.setBackground(fqd.Z(an.M(15.0f), themedColor & 536870911));
                            k.setSingleLine(true);
                            k.setGravity(17);
                            this.w0.addView(k, hyg.t(-2, -1, 19, 0, 0, i31 != size2 + (-1) ? 9 : 0, 0));
                            k.setOnClickListener(new xh(this, k, longValue, (byte) 5));
                            int M = an.M(30.0f) + ((int) Math.ceil(k.getPaint().measureText(p)));
                            k.setTag(R.id.width_tag, Integer.valueOf(M));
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
                this.O[2] = new iua(context, (Object) null);
                hrd.Z(this.O[2], context, R.drawable.greydivider_bottom, fqd.V6);
                this.U.addView(this.O[2], hyg.o(-1, i32));
                this.c0[0] = new xh8(context);
                hrd.Q(this.c0[0], fqd.L0(true), hrd.M(fqd.X5), hrd.M(fqd.c6));
                jnd jndVar = this.c0[0];
                String str11 = this.B0;
                jndVar.b(R.drawable.msg_payment_card, (str11 == null || str11.length() <= 1) ? this.B0 : this.B0.substring(0, 1).toUpperCase() + this.B0.substring(1), oo6.L0(2131746979), true);
                if (this.Z0 || this.a1) {
                    String str12 = this.B0;
                    i = (str12 == null || str12.length() <= 1) ? 8 : 0;
                } else {
                    i = 0;
                }
                this.c0[0].setVisibility(i);
                this.U.addView(this.c0[0]);
                if (this.y0 == 4) {
                    this.c0[0].setOnClickListener(new qh8(this, (byte) 2));
                }
                TLRPC.User user3 = null;
                for (int i33 = 0; i33 < this.G0.users.size(); i33++) {
                    TLRPC.User user4 = this.G0.users.get(i33);
                    if (user4.id == this.G0.provider_id) {
                        user3 = user4;
                    }
                }
                char c4 = 1;
                this.c0[1] = new jnd(context);
                jnd jndVar2 = this.c0[1];
                f3a L0 = fqd.L0(true);
                int i34 = fqd.X5;
                drd M2 = hrd.M(i34);
                int i35 = fqd.c6;
                hrd.Q(jndVar2, L0, M2, hrd.M(i35));
                if (user3 != null) {
                    jnd jndVar3 = this.c0[1];
                    str = a03.n(user3.first_name, user3.last_name);
                    String L02 = oo6.L0(2131746974);
                    zdd zddVar = this.M0;
                    jndVar3.b(R.drawable.msg_payment_provider, str, L02, ((zddVar == null || (zddVar.info.shipping_address == null && this.K0 == null)) && ((tL_paymentRequestedInfo2 = this.G0.saved_info) == null || tL_paymentRequestedInfo2.shipping_address == null)) ? false : true);
                    c4 = 1;
                    this.U.addView(this.c0[1]);
                } else {
                    str = "";
                }
                this.c0[c4].setVisibility(user3 != null ? i : 8);
                zdd zddVar2 = this.M0;
                if (zddVar2 == null) {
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
                        this.a0 = new ni8(this, context);
                        View view = new View(context);
                        hrd.R(view, fqd.d0(getThemedColor(i35), 2, -1), null, hrd.M(i35), this.c1);
                        this.a0.addView(view, hyg.c(-1.0f, -1));
                        frameLayout2.addView(this.a0, hyg.e(-1, 48, 80));
                        this.a0.setOnClickListener(new h46(this, str, (byte) 19));
                        TextView textView2 = new TextView(context);
                        this.Y = textView2;
                        int i36 = fqd.Oi;
                        hrd.X(textView2, i36, getResourceProvider());
                        this.Y.setText(oo6.Z(2131746976, this.V0[0]));
                        this.Y.setTextSize(1, 14.0f);
                        this.Y.setGravity(17);
                        this.Y.setTypeface(an.o());
                        this.a0.addView(this.Y, hyg.c(-1.0f, -1));
                        l13 l13Var2 = new l13(context, 0);
                        this.s = l13Var2;
                        l13Var2.setVisibility(4);
                        int themedColor2 = getThemedColor(i36);
                        this.s.a(805306367 & themedColor2, themedColor2);
                        this.a0.addView(this.s, hyg.c(-1.0f, -1));
                        this.a0.a(this.J, false);
                        this.Y.setAlpha(!this.J ? 0.8f : 1.0f);
                        this.n.setEnabled(false);
                        this.n.getContentView().setVisibility(4);
                        an.u(context, true);
                        try {
                            ci8 ci8Var = new ci8(context);
                            this.x = ci8Var;
                            ci8Var.setBackgroundColor(-1);
                            this.x.getSettings().setJavaScriptEnabled(true);
                            this.x.getSettings().setDomStorageEnabled(true);
                            this.x.getSettings().setSupportZoom(true);
                            this.x.getSettings().setBuiltInZoomControls(true);
                            this.x.getSettings().setDisplayZoomControls(false);
                            this.x.getSettings().setUseWideViewPort(true);
                            this.x.getSettings().setMixedContentMode(0);
                            CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                            this.x.setWebViewClient(new di8(this, context, (byte) 0));
                        } catch (Exception e6) {
                            lk4.f(e6);
                        }
                        this.Z = null;
                        if (this.G0.invoice.terms_url != null) {
                            om9 om9Var = new om9(context, getResourceProvider());
                            this.Z = om9Var;
                            om9Var.setChecked(this.J);
                            if (TextUtils.isEmpty(this.t0)) {
                                String L03 = oo6.L0(2131746981);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L03);
                                int indexOf = L03.indexOf(42);
                                int lastIndexOf = L03.lastIndexOf(42);
                                spannableStringBuilder = spannableStringBuilder2;
                                spannableStringBuilder = spannableStringBuilder2;
                                if (indexOf != -1 && lastIndexOf != -1) {
                                    SpannableString spannableString = new SpannableString(L03.substring(indexOf + 1, lastIndexOf));
                                    spannableString.setSpan(new dbe(this.G0.invoice.terms_url), 0, spannableString.length(), 33);
                                    int i37 = lastIndexOf + 1;
                                    spannableStringBuilder2.replace(indexOf, i37, (CharSequence) spannableString);
                                    L03.substring(0, indexOf);
                                    spannableString.toString();
                                    L03.substring(i37);
                                    spannableStringBuilder = spannableStringBuilder2;
                                }
                            } else {
                                String L04 = oo6.L0(2131746982);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L04);
                                int indexOf2 = L04.indexOf(42);
                                int lastIndexOf2 = L04.lastIndexOf(42);
                                if (indexOf2 != -1 && lastIndexOf2 != -1) {
                                    SpannableString spannableString2 = new SpannableString(L04.substring(indexOf2 + 1, lastIndexOf2));
                                    spannableString2.setSpan(new dbe(this.G0.invoice.terms_url), 0, spannableString2.length(), 33);
                                    int i38 = lastIndexOf2 + 1;
                                    spannableStringBuilder3.replace(indexOf2, i38, (CharSequence) spannableString2);
                                    L04 = L04.substring(0, indexOf2) + ((Object) spannableString2) + L04.substring(i38);
                                }
                                int indexOf3 = L04.indexOf("%1$s");
                                spannableStringBuilder = spannableStringBuilder3;
                                if (indexOf3 != -1) {
                                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 4, (CharSequence) this.t0);
                                    spannableStringBuilder3.setSpan(new wae(an.o()), indexOf3, this.t0.length() + indexOf3, 33);
                                    spannableStringBuilder = spannableStringBuilder3;
                                }
                            }
                            this.Z.setText(spannableStringBuilder);
                            om9 om9Var2 = this.Z;
                            int i39 = fqd.X5;
                            int themedColor3 = getThemedColor(i39);
                            int i40 = fqd.c6;
                            hrd.R(om9Var2, fqd.e0(themedColor3, getThemedColor(i40)), hrd.M(i39), hrd.M(i40), getResourceProvider());
                            this.Z.setOnClickListener(new qh8(this, (byte) 7));
                            frameLayout2.addView(this.Z, hyg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 48.0f));
                        }
                        WebView webView = this.x;
                        if (webView != null) {
                            frameLayout2.addView(webView, hyg.c(-1.0f, -1));
                            this.x.setVisibility(8);
                        }
                    }
                    this.O[1] = new iua(context, (Object) null);
                    hrd.Z(this.O[1], context, R.drawable.greydivider_bottom, fqd.V6);
                    if (i == 0 && this.y0 == 4 && this.M0 == null && ((paymentForm = this.G0) == null || paymentForm.saved_info == null)) {
                        c = 1;
                        this.O[1].setVisibility(i);
                    } else {
                        c = 1;
                    }
                    this.U.addView(this.O[c], hyg.o(-1, i32));
                } else {
                    tL_paymentRequestedInfo = zddVar2.info;
                }
                this.c0[2] = new jnd(context);
                this.c0[2].setVisibility(8);
                this.U.addView(this.c0[2]);
                if (tL_paymentRequestedInfo.shipping_address != null) {
                    this.c0[2].setVisibility(0);
                    byte b22 = this.y0;
                    jnd[] jndVarArr = this.c0;
                    if (b22 == 4) {
                        hrd.Q(jndVarArr[2], fqd.L0(true), hrd.M(i34), hrd.M(i35));
                        b = 3;
                        this.c0[2].setOnClickListener(new qh8(this, b));
                    } else {
                        b = 3;
                        hrd.h(i34, getResourceProvider(), jndVarArr[2]);
                    }
                } else {
                    b = 3;
                }
                this.c0[b] = new jnd(context);
                this.c0[b].setVisibility(8);
                this.U.addView(this.c0[b]);
                if (tL_paymentRequestedInfo.name != null) {
                    this.c0[b].setVisibility(0);
                    byte b23 = this.y0;
                    jnd[] jndVarArr2 = this.c0;
                    b2 = 4;
                    if (b23 == 4) {
                        hrd.Q(jndVarArr2[b], fqd.L0(true), hrd.M(i34), hrd.M(i35));
                        this.c0[b].setOnClickListener(new qh8(this, b2));
                    } else {
                        hrd.h(i34, getResourceProvider(), jndVarArr2[b]);
                    }
                } else {
                    b2 = 4;
                }
                this.c0[b2] = new jnd(context);
                this.c0[b2].setVisibility(8);
                this.U.addView(this.c0[b2]);
                if (tL_paymentRequestedInfo.phone != null) {
                    this.c0[b2].setVisibility(0);
                    byte b24 = this.y0;
                    jnd[] jndVarArr3 = this.c0;
                    if (b24 == b2) {
                        hrd.Q(jndVarArr3[b2], fqd.L0(true), hrd.M(i34), hrd.M(i35));
                        b3 = 5;
                        this.c0[b2].setOnClickListener(new qh8(this, b3));
                    } else {
                        b3 = 5;
                        hrd.h(i34, getResourceProvider(), jndVarArr3[b2]);
                    }
                } else {
                    b3 = 5;
                }
                this.c0[b3] = new jnd(context);
                this.c0[b3].setVisibility(8);
                this.U.addView(this.c0[b3]);
                if (tL_paymentRequestedInfo.email != null) {
                    this.c0[b3].setVisibility(0);
                    byte b25 = this.y0;
                    jnd[] jndVarArr4 = this.c0;
                    if (b25 == 4) {
                        hrd.Q(jndVarArr4[b3], fqd.L0(true), hrd.M(i34), hrd.M(i35));
                        this.c0[b3].setOnClickListener(new qh8(this, (byte) 6));
                    } else {
                        hrd.h(i34, getResourceProvider(), jndVarArr4[b3]);
                    }
                }
                if (this.K0 != null) {
                    this.c0[6] = new jnd(context);
                    hrd.h(i34, getResourceProvider(), this.c0[6]);
                    this.c0[6].b(R.drawable.msg_payment_delivery, this.K0.title, oo6.L0(2131746973), false);
                    this.U.addView(this.c0[6]);
                }
                P0(tL_paymentRequestedInfo);
                if (this.y0 == 4) {
                }
                this.O[1] = new iua(context, (Object) null);
                hrd.Z(this.O[1], context, R.drawable.greydivider_bottom, fqd.V6);
                if (i == 0) {
                }
                c = 1;
                this.U.addView(this.O[c], hyg.o(-1, i32));
            } else if (b10 == 6) {
                c14 c14Var = new c14(context);
                this.W = c14Var;
                c14Var.a(oo6.L0(2131747012));
                c14 c14Var2 = this.W;
                int i41 = fqd.X5;
                hrd.h(i41, getResourceProvider(), c14Var2);
                EditTextBoldCursor textView3 = this.W.getTextView();
                textView3.setInputType(3);
                textView3.setImeOptions(6);
                final byte b26 = 1;
                textView3.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ph8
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
                textView3.addTextChangedListener(new fi8(this, (byte) 0));
                this.U.addView(this.W, hyg.o(-1, -2));
                this.Q[2] = new ond(context, this.c1);
                hrd.Z(this.Q[2], context, R.drawable.greydivider, fqd.V6);
                this.U.addView(this.Q[2], hyg.o(-1, -2));
                this.R[1] = new wod(context, this.c1);
                wod wodVar = this.R[1];
                f3a L05 = fqd.L0(true);
                drd M3 = hrd.M(i41);
                int i42 = fqd.c6;
                hrd.Q(wodVar, L05, M3, hrd.M(i42));
                wod wodVar2 = this.R[1];
                int i43 = fqd.A6;
                wodVar2.setTag(Integer.valueOf(i43));
                hrd.X(this.R[1].getTextView(), i43, getResourceProvider());
                this.R[1].b(oo6.L0(2131745682), true);
                this.U.addView(this.R[1], hyg.o(-1, -2));
                this.R[1].setOnClickListener(new qh8(this, (byte) 8));
                this.R[0] = new wod(context, this.c1);
                hrd.Q(this.R[0], fqd.L0(true), hrd.M(i41), hrd.M(i42));
                wod wodVar3 = this.R[0];
                int i44 = fqd.j7;
                wodVar3.setTag(Integer.valueOf(i44));
                hrd.X(this.R[0].getTextView(), i44, getResourceProvider());
                this.R[0].b(oo6.L0(2131754944), false);
                this.U.addView(this.R[0], hyg.o(-1, -2));
                this.R[0].setOnClickListener(new qh8(this, b11));
                this.f = new EditTextBoldCursor[3];
                int i45 = 0;
                for (int i46 = 3; i45 < i46; i46 = 3) {
                    if (i45 == 0) {
                        this.M[0] = new mr5(context, this.c1);
                        hrd.h(fqd.X5, getResourceProvider(), this.M[0]);
                        this.M[0].setText(oo6.L0(2131746951));
                        this.U.addView(this.M[0], hyg.o(-1, -2));
                    } else if (i45 == 2) {
                        this.M[1] = new mr5(context, this.c1);
                        hrd.h(fqd.X5, getResourceProvider(), this.M[1]);
                        this.M[1].setText(oo6.L0(2131746955));
                        this.U.addView(this.M[1], hyg.o(-1, -2));
                    }
                    FrameLayout frameLayout6 = new FrameLayout(context);
                    frameLayout6.setClipChildren(false);
                    this.U.addView(frameLayout6, hyg.o(-1, 50));
                    int i47 = fqd.X5;
                    hrd.h(i47, getResourceProvider(), frameLayout6);
                    if (i45 == 0) {
                        fa2 fa2Var4 = new fa2(context, (byte) 15);
                        hrd.h(i47, getResourceProvider(), fa2Var4);
                        this.N.add(fa2Var4);
                        frameLayout6.addView(fa2Var4, new FrameLayout.LayoutParams(-1, 1, 83));
                    }
                    this.f[i45] = new EditTextBoldCursor(context);
                    this.f[i45].setTag(Integer.valueOf(i45));
                    this.f[i45].setTextSize(1, 16.0f);
                    hrd.D(this.f[i45], fqd.B6, getResourceProvider());
                    EditTextBoldCursor editTextBoldCursor9 = this.f[i45];
                    int i48 = fqd.A6;
                    hrd.X(editTextBoldCursor9, i48, getResourceProvider());
                    this.f[i45].setBackgroundDrawable(null);
                    hrd.v(this.f[i45], i48, getResourceProvider());
                    this.f[i45].setCursorSize(an.M(20.0f));
                    this.f[i45].setCursorWidth(1.5f);
                    if (i45 == 0 || i45 == 1) {
                        this.f[i45].setInputType(q28.M1);
                        this.f[i45].setTypeface(Typeface.DEFAULT);
                        this.f[i45].setImeOptions(268435461);
                    } else {
                        this.f[i45].setInputType(33);
                        this.f[i45].setImeOptions(268435462);
                    }
                    if (i45 == 0) {
                        this.f[i45].setHint(oo6.L0(2131746954));
                        this.f[i45].requestFocus();
                    } else if (i45 == 1) {
                        this.f[i45].setHint(oo6.L0(2131746952));
                    } else if (i45 == 2) {
                        this.f[i45].setHint(oo6.L0(2131746957));
                    }
                    this.f[i45].setPadding(0, 0, 0, an.M(6.0f));
                    this.f[i45].setGravity(oo6.a0 ? 5 : 3);
                    frameLayout6.addView(this.f[i45], hyg.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    final byte b27 = 2;
                    this.f[i45].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ph8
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
                        this.Q[0] = new ond(context, this.c1);
                        this.Q[0].setText(oo6.L0(2131746953));
                        hrd.Z(this.Q[0], context, R.drawable.greydivider, fqd.V6);
                        this.U.addView(this.Q[0], hyg.o(-1, -2));
                    } else if (i45 == 2) {
                        this.Q[1] = new ond(context, this.c1);
                        this.Q[1].setText(oo6.L0(2131746956));
                        hrd.Z(this.Q[1], context, R.drawable.greydivider_bottom, fqd.V6);
                        this.U.addView(this.Q[1], hyg.o(-1, -2));
                    }
                    i45++;
                }
                X0();
            }
        }
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.r0) {
            TLRPC.PaymentForm paymentForm = this.G0;
            paymentForm.password_missing = false;
            paymentForm.can_save_credentials = true;
            Y0();
            return;
        }
        if (i == q28.t0) {
            TLRPC.PaymentForm paymentForm2 = this.G0;
            paymentForm2.password_missing = true;
            paymentForm2.can_save_credentials = false;
            Y0();
            return;
        }
        if (i == q28.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final bqd getResourceProvider() {
        return this.c1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.m8));
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.w8));
        arrayList.add(new jrd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new jrd((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
                i++;
            }
        } else {
            arrayList.add(new jrd((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.A6));
            arrayList.add(new jrd((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            mr5[] mr5VarArr = this.M;
            if (i3 >= mr5VarArr.length) {
                break;
            }
            arrayList.add(new jrd(mr5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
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
            arrayList.add(new jrd((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new jrd(this.P, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.G6));
        arrayList.add(new jrd(this.P, 0, new Class[]{cnd.class}, new String[]{"checkBox"}, (Drawable[]) null, (ird) null, fqd.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new jrd(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.m6));
        while (true) {
            jnd[] jndVarArr = this.c0;
            if (i7 >= jndVarArr.length) {
                arrayList.add(new jrd(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
                arrayList.add(new jrd(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.c6));
                return arrayList;
            }
            arrayList.add(new jrd(jndVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, fqd.X5));
            i7++;
        }
    }

    public final void i0() {
        if (aee.h(this.currentAccount).y != null && aee.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            aee.h(this.currentAccount).y = null;
            aee.h(this.currentAccount).u(false);
        }
        if (aee.h(this.currentAccount).y != null) {
            M0();
            return;
        }
        if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            an.F3(2.5f, this.f[1], null);
            return;
        }
        String obj = this.f[1].getText().toString();
        V0(true, true);
        R0(true);
        hrc hrcVar = new hrc();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(hrcVar, new oi5(this, obj, hrcVar, (byte) 27), (this.a1 ? 8 : 0) | 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.K;
    }

    public final void j0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        f3a L0 = fqd.L0(true);
        drd M = hrd.M(fqd.X5);
        drd M2 = hrd.M(fqd.c6);
        frameLayout.setBackground(L0);
        hrd.j(frameLayout, L0, M, M2, null);
        this.S.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.setClickable(true);
        this.T.setFocusable(true);
        this.T.setBackgroundResource(R.drawable.googlepay_button_no_shadow_background);
        String str = this.O0;
        FrameLayout frameLayout3 = this.T;
        if (str == null) {
            frameLayout3.setPadding(an.M(10.0f), an.M(2.0f), an.M(10.0f), an.M(2.0f));
        } else {
            frameLayout3.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        }
        this.S.addView(this.T, hyg.c(48.0f, -1));
        this.T.setOnClickListener(new qh8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, hyg.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(R.drawable.buy_with_googlepay_button_content);
        linearLayout.addView(imageView, hyg.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(R.drawable.googlepay_button_overlay);
        this.T.addView(imageView2, hyg.c(-1.0f, -1));
    }

    public final void k0(String str) {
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
                    str = wm8.i(telephonyManager.getLine1Number(), false);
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
            lk4.g(e, true);
        }
    }

    public final long m0() {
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

    public final long n0() {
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
        return cm3.m(inputPeer);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String o0(ArrayList arrayList) {
        String str;
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((n4c) arrayList.get(i)).amount;
        }
        oo6.D0();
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

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            an.h3(new nf5((Object) this, i2, (Object) intent, (byte) 25));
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
        q28.f(this.currentAccount).b(this, q28.r0);
        q28.f(this.currentAccount).b(this, q28.t0);
        if (this.y0 != 4 || this.Z0) {
            q28.f(this.currentAccount).a(this, q28.c1);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        pi8 pi8Var = this.X;
        if (pi8Var != null) {
            pi8Var.b();
        }
        int i = 0;
        an.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                ww5 ww5Var = this.parentLayout;
                if (ww5Var != null && ww5Var.getFragmentStack() != null) {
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
        q28.f(this.currentAccount).n(this, q28.r0);
        q28.f(this.currentAccount).n(this, q28.t0);
        if (this.y0 != 4 || this.Z0) {
            q28.f(this.currentAccount).n(this, q28.c1);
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
                lk4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (pwa.q.length() == 0 || pwa.y)) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                an.j2();
            }
        } catch (Throwable th) {
            lk4.g(th, true);
        }
        super.onFragmentDestroy();
        this.U0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        an.a3(getParentActivity(), this.classGuid);
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && !this.G0.invoice.test) {
                getParentActivity().getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                an.j2();
            } else if (pwa.q.length() == 0 || pwa.y) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                an.j2();
            }
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                an.z3(scrollView, getThemedColor(fqd.m8));
            }
            if (this.f == null) {
                return;
            }
            getThemedColor(fqd.A6);
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    hrd.l(editTextBoldCursor, 30, fqd.A6, this.c1);
                }
                i++;
            }
        } catch (Exception e) {
            lk4.g(e, true);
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
                j5c j5cVar = this.J0;
                if (j5cVar != null) {
                    String str = j5cVar.url;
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
            an.i3(new oh8(this, b2), 100L);
            return;
        }
        if (b == 3) {
            this.f[1].requestFocus();
            an.J3(this.f[1]);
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
        an.J3(this.f[0]);
    }

    public final String p0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((n4c) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return oo6.D0().p(j, this.G0.invoice.currency);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar) {
        K0(eVar);
        return super.presentFragment(eVar);
    }

    public final void q0() {
        int i;
        int i2;
        boolean z;
        byte b = this.y0;
        byte b2 = 3;
        byte b3 = 2;
        if (b == 0) {
            pi8 pi8Var = this.X;
            if (pi8Var != null) {
                pi8Var.c(this.M0);
                finishFragment();
                return;
            }
            if (this.G0.invoice.flexible) {
                i = 1;
            } else if (this.C0 == null && this.A0 == null) {
                i = 2;
            } else {
                if (aee.h(this.currentAccount).y != null && aee.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                    aee.h(this.currentAccount).y = null;
                    aee.h(this.currentAccount).u(false);
                }
                i = aee.h(this.currentAccount).y != null ? 4 : 3;
            }
            if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                U0(new oh8(this, b3));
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
                    if (aee.h(this.currentAccount).y != null && aee.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        aee.h(this.currentAccount).y = null;
                        aee.h(this.currentAccount).u(false);
                    }
                    if (aee.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new oh8(this, b3));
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
                pVar4.X = new hi8(this);
                presentFragment(pVar4, this.W0);
                return;
            }
            pi8 pi8Var2 = this.X;
            if (pi8Var2 != null) {
                pi8Var2.d(this.A0, this.B0, this.Y0, this.N0, null);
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
                if (this.X.d(this.A0, this.B0, this.Y0, this.N0, this.C0)) {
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
        int i3 = q28.c1;
        if (z2) {
            q28.f(this.currentAccount).n(this, i3);
        }
        q28.f(this.currentAccount).k(i3, new Object[0]);
        if (getMessagesController().h4 != null) {
            an.i3(new oh8(this, b2), 500L);
        } else {
            if (J0(getParentLayout(), getParentActivity()) || isFinishing()) {
                return;
            }
            finishFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, hh7 hh7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, m7c m7cVar, Long l, String str2, String str3, zdd zddVar, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = tL_inputPaymentCredentialsGooglePay;
        this.I0 = tL_payments_validatedRequestedInfo;
        this.G0 = paymentForm;
        this.K0 = m7cVar;
        this.L0 = l;
        this.R0 = hh7Var;
        this.S0 = str;
        this.f1 = inputInvoice;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(paymentForm.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(paymentForm.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = paymentForm.title;
        this.M0 = zddVar;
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
            k5c k5cVar = this.G0.saved_credentials.get(0);
            this.C0 = k5cVar;
            this.B0 = k5cVar.title;
        }
    }

    public final void s0(Context context) {
        Optional empty;
        if (getParentActivity() != null) {
            o20 o20Var = new o20();
            byte b = 1;
            byte b2 = this.G0.invoice.test ? (byte) 3 : (byte) 1;
            if (b2 != 2 && b2 != 1 && b2 != 3) {
                Locale locale = Locale.US;
                no6.j(uwb.i(b2, "Invalid environment value "));
                return;
            }
            o20Var.a = b2;
            this.e = new zi4(context, yte.a, new xte(o20Var), tb5.c);
            byte b3 = 0;
            try {
                JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                put.put("allowedPaymentMethods", new JSONArray().put(l0()));
                empty = Optional.of(put);
            } catch (JSONException unused) {
                empty = Optional.empty();
            }
            if (empty.isPresent()) {
                String jSONObject = ((JSONObject) empty.get()).toString();
                e66 e66Var = new e66();
                t2h.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
                e66Var.f = jSONObject;
                zi4 zi4Var = this.e;
                zi4Var.getClass();
                bmd b4 = cmd.b();
                b4.d = (char) 23705;
                b4.a = new cef(e66Var, b);
                zi4Var.e(0, b4.a()).addOnCompleteListener(getParentActivity(), new sh8(this, b3));
            }
        }
    }

    public final void t0(TLObject tLObject, TLRPC.TL_error tL_error, rrc rrcVar) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            aee.h(this.currentAccount).y = (ogc) tLObject;
            aee.h(this.currentAccount).u(false);
            q0();
            return;
        }
        if (!tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            dl.c0(this.currentAccount, tL_error, this, rrcVar, new Object[0]);
            return;
        }
        try {
            this.f[1].performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        an.F3(3.25f, this.f[1], null);
        this.f[1].setText("");
    }

    public final void u0(TL_account.Password password, byte[] bArr) {
        f5c f5cVar = password.current_algo;
        byte[] c = f5cVar instanceof g5c ? o4h.c(bArr, (g5c) f5cVar) : null;
        rrc rrcVar = new rrc();
        rrcVar.period = 1800;
        tn7 tn7Var = new tn7(this, rrcVar, (byte) 8);
        f5c f5cVar2 = password.current_algo;
        if (!(f5cVar2 instanceof g5c)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            tn7Var.run(null, tL_error);
            return;
        }
        w2c d = o4h.d(c, password.srp_id, password.srp_B, (g5c) f5cVar2);
        rrcVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(rrcVar, tn7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        tn7Var.run(null, tL_error2);
    }

    public final void v0(TLRPC.TL_error tL_error, TLObject tLObject, String str, hrc hrcVar) {
        if (tL_error != null) {
            dl.c0(this.currentAccount, tL_error, this, hrcVar, new Object[0]);
            V0(true, false);
            R0(false);
            return;
        }
        TL_account.Password password = (TL_account.Password) tLObject;
        if (!TwoStepVerificationActivity.j0(password, false)) {
            dl.u0(getParentActivity(), oo6.M0(2131743269, null), true);
        } else if (password.has_password) {
            Utilities.e.b(new h98((Object) this, (Object) password, (Object) an.k1(str), (byte) 8));
        } else {
            this.z0 = false;
            q0();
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
    public final void w0(View view, String str) {
        int i;
        zdd zddVar;
        om9 om9Var = this.Z;
        if (om9Var != null && !this.J) {
            this.d0 = -this.d0;
            an.F3(this.d0, om9Var.getTextView(), null);
            an.F3(this.d0, this.Z.getCheckBox(), null);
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
            n18 n18Var = new n18(this, view, (byte) 24);
            if (this.U0) {
                return;
            }
            V0(true, true);
            zdd zddVar2 = new zdd();
            this.M0 = zddVar2;
            TLRPC.InputInvoice inputInvoice = this.f1;
            if (inputInvoice != null) {
                zddVar2.invoice = inputInvoice;
            } else {
                if (this.R0 != null) {
                    TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                    tL_inputInvoiceMessage.peer = getMessagesController().q1(this.R0.k.peer_id);
                    tL_inputInvoiceMessage.msg_id = this.R0.i1();
                    zddVar = this.M0;
                    zddVar.invoice = tL_inputInvoiceMessage;
                } else {
                    TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                    tL_inputInvoiceSlug.slug = this.S0;
                    zddVar = this.M0;
                    zddVar.invoice = tL_inputInvoiceSlug;
                }
                zddVar2 = zddVar;
            }
            zddVar2.save = true;
            zddVar2.info = this.G0.saved_info;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(zddVar2, new oi5(this, n18Var, zddVar2, (byte) 26), (this.a1 ? 8 : 0) | 2);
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
                            U0(new he(view, (byte) 4));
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
            if (aee.h(this.currentAccount).y != null && aee.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                aee.h(this.currentAccount).y = null;
                aee.h(this.currentAccount).u(false);
            }
            if (aee.h(this.currentAccount).y == null) {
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
                q28.f(this.currentAccount).n(this, q28.c1);
            }
        }
        TLRPC.User user = this.p0;
        if (user == null || user.verified) {
            W0(this.V0[0]);
            return;
        }
        String str2 = "payment_warning_" + this.p0.id;
        SharedPreferences sharedPreferences = wp7.w1(this.currentAccount).c4;
        if (sharedPreferences.getBoolean(str2, false)) {
            W0(this.V0[0]);
            return;
        }
        sharedPreferences.edit().putBoolean(str2, true).commit();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131746917, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.a0("PaymentWarningText", null, 2131746916, this.t0, str);
        alertDialog$Builder.j(oo6.M0(2131751694, null), new sh8(this, b));
        showDialog(dfVar);
    }

    public final void x0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new gsc(), new bj2((byte) 0), this.a1 ? (byte) 8 : (byte) 0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = oo6.M0(2131745681, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.X = M0;
        dfVar.V = oo6.M0(R.string.AppName, null);
        alertDialog$Builder.j(oo6.M0(2131747396, null), null);
        showDialog(dfVar);
    }

    public final void y0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof xmc) {
            xhb.v1(getParentActivity(), this.currentAccount, (xmc) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof vmc) || (R = LaunchActivity.R()) == null) {
            return;
        }
        ti0 ti0Var = new ti0();
        ti0Var.a = true;
        p pVar = new p((vmc) tLObject);
        pVar.g1 = this.g1;
        pVar.h1 = this.h1;
        R.showAsSheet(pVar, ti0Var);
    }

    public final void z0(p51 p51Var, boolean z, TLRPC.Message[] messageArr) {
        p51Var.b();
        byte b = 0;
        if (!z) {
            jcd jcdVar = new jcd();
            jcdVar.msg_id = messageArr[0].id;
            jcdVar.peer = wp7.w1(this.currentAccount).q1(messageArr[0].peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(jcdVar, new nh8(this, b), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(qx1.qa(messageArr[0].id, hh7.E0(messageArr[0])));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public p(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, hh7 hh7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, m7c m7cVar, Long l, String str2, String str3, zdd zddVar, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new mr5[3];
        this.N = new ArrayList();
        this.O = new iua[3];
        this.Q = new ond[3];
        this.R = new wod[2];
        this.c0 = new jnd[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        r0(inputInvoice, paymentForm, hh7Var, str, i, tL_payments_validatedRequestedInfo, m7cVar, l, str2, str3, zddVar, z, tL_inputPaymentCredentialsGooglePay, eVar, z2);
    }

    public p(TLRPC.PaymentForm paymentForm, hh7 hh7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new mr5[3];
        this.N = new ArrayList();
        this.O = new iua[3];
        this.Q = new ond[3];
        this.R = new wod[2];
        this.c0 = new jnd[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        r0(null, paymentForm, hh7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public p(TLRPC.PaymentForm paymentForm, TLRPC.InputInvoice inputInvoice, org.telegram.ui.ActionBar.e eVar) {
        this(inputInvoice, paymentForm, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
