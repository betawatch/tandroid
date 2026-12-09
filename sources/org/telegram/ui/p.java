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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class p extends org.telegram.ui.ActionBar.e implements zu7 {
    public static final List h1 = Arrays.asList("http", "https");
    public static final List i1 = Collections.singletonList("tg");
    public boolean A0;
    public n03 B0;
    public String C0;
    public TLRPC.PaymentForm D0;
    public boolean E;
    public final TLRPC.PaymentReceipt E0;
    public ScrollView F;
    public TLRPC.TL_payments_validatedRequestedInfo F0;
    public boolean G;
    public TLRPC.TL_paymentFormMethod G0;
    public boolean H;
    public TLRPC.TL_shippingOption H0;
    public TextView I;
    public Long I0;
    public final zk5[] J;
    public TLRPC.TL_payments_validateRequestedInfo J0;
    public final ArrayList K;
    public TLRPC.TL_inputPaymentCredentialsGooglePay K0;
    public final ska[] L;
    public String L0;
    public ktb M;
    public String M0;
    public final wtb[] N;
    public JSONObject N0;
    public final evb[] O;
    public pa7 O0;
    public FrameLayout P;
    public String P0;
    public FrameLayout Q;
    public boolean Q0;
    public LinearLayout R;
    public boolean R0;
    public iub S;
    public String[] S0;
    public zw3 T;
    public boolean T0;
    public ta8 U;
    public boolean U0;
    public TextView V;
    public boolean V0;
    public fe9 W;
    public boolean W0;
    public ra8 X;
    public boolean X0;
    public va8 Y;
    public boolean Y0;
    public final rtb[] Z;
    public iwb Z0;
    public final ArrayList a;
    public float a0;
    public ua8 a1;
    public final HashMap b;
    public TL_account.Password b0;
    public boolean b1;
    public final HashMap c;
    public boolean c0;
    public TLRPC.InputInvoice c1;
    public final HashMap d;
    public int d0;
    public glc d1;
    public ae4 e;
    public s98 e0;
    public glc e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public h32 f1;
    public p g0;
    public int g1;
    public pa9[] h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public String k0;
    public boolean l0;
    public TLRPC.User m0;
    public t7 n;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public String q0;
    public dz2 r;
    public String r0;
    public dz2 s;
    public org.telegram.ui.ActionBar.e s0;
    public aa8 t0;
    public ArrayList u0;
    public byte v0;
    public AnimatorSet w;
    public boolean w0;
    public WebView x;
    public String x0;
    public String y;
    public String y0;
    public TLRPC.TL_paymentSavedCredentialsCard z0;

    public p(TLRPC.PaymentReceipt paymentReceipt) {
        super(null);
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.H = true;
        this.J = new zk5[3];
        this.K = new ArrayList();
        this.L = new ska[3];
        this.N = new wtb[3];
        this.O = new evb[2];
        this.Z = new rtb[7];
        this.a0 = -4.5f;
        this.d0 = 6;
        this.v0 = (byte) 5;
        TLRPC.PaymentForm paymentForm = new TLRPC.PaymentForm();
        this.D0 = paymentForm;
        this.E0 = paymentReceipt;
        paymentForm.bot_id = paymentReceipt.bot_id;
        paymentForm.invoice = paymentReceipt.invoice;
        paymentForm.provider_id = paymentReceipt.provider_id;
        paymentForm.users = paymentReceipt.users;
        this.H0 = paymentReceipt.shipping;
        long j = paymentReceipt.tip_amount;
        if (j != 0) {
            this.I0 = Long.valueOf(j);
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(paymentReceipt.bot_id));
        this.m0 = X1;
        if (X1 != null) {
            this.q0 = X1.first_name;
        } else {
            this.q0 = "";
        }
        this.r0 = paymentReceipt.title;
        if (paymentReceipt.info != null) {
            this.J0 = new TLRPC.TL_payments_validateRequestedInfo();
            if (this.O0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().j1(paymentReceipt.bot_id);
                tL_payments_validateRequestedInfo = this.J0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.P0;
                tL_payments_validateRequestedInfo = this.J0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
            }
            tL_payments_validateRequestedInfo.info = paymentReceipt.info;
        }
        this.y0 = paymentReceipt.credentials_title;
    }

    public static JSONObject d0() {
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

    public final void A0() {
        if (this.f0) {
            return;
        }
        this.f0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new r98(this, (byte) 1), 10);
    }

    public final boolean B0(jq5 jq5Var, Activity activity) {
        int i = 0;
        if (this.c1 != null) {
            if (jq5Var != null) {
                ArrayList arrayList = new ArrayList(jq5Var.getFragmentStack());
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
        String str = this.m0.username;
        if (((str != null && str.equalsIgnoreCase(getMessagesController().n4.P0.f) && this.P0 == null) || (this.P0 != null && getMessagesController().n4.R0.f != null && Objects.equals(this.P0, getMessagesController().n4.R0.f))) && jq5Var != null) {
            ArrayList arrayList2 = new ArrayList(jq5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof kw1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.q0 = true;
            ((ActionBarLayout) jq5Var).T(premiumPreviewFragment, !isFinishing());
            if (activity instanceof LaunchActivity) {
                try {
                    this.fragmentView.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                ((LaunchActivity) activity).w0.c(false);
            }
            return true;
        }
        return false;
    }

    public final void C0(org.telegram.ui.ActionBar.e eVar) {
        bm.w1(this.fragmentView);
        if (eVar instanceof p) {
            p pVar = (p) eVar;
            pVar.a1 = this.a1;
            pVar.Z0 = this.Z0;
            pVar.Y0 = this.Y0;
            pVar.z0 = this.z0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0232, code lost:
    
        if (r9 == false) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D0() {
        Integer num;
        Integer num2;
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
        ke1 ke1Var = new ke1(this.f[0].getText().toString(), num, num2, this.f[3].getText().toString(), this.f[2].getText().toString(), null, null, null, null, this.f[5].getText().toString(), this.f[4].getText().toString(), null, null, null, null, null, null);
        this.y0 = ke1Var.c() + " *" + ke1Var.d();
        boolean z4 = num != null && num2 != null && njc.h(this.currentAccount).d().startsWith("7") && "smartglocal".equals(this.D0.native_provider) && (num2.intValue() > 22 || (num2.intValue() == 22 && num.intValue() > 1));
        String str = (String) ke1Var.a;
        if (!y8f.d(str)) {
            String replaceAll = str.trim().replaceAll("\\s+|-", "");
            if (!y8f.d(replaceAll) && replaceAll != null) {
                int i = 0;
                while (true) {
                    if (i >= replaceAll.length()) {
                        int length = replaceAll.length() - 1;
                        boolean z5 = true;
                        int i2 = 0;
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
                                i2 += parseInt;
                                length--;
                                z5 = z6;
                            } else if (i2 % 10 == 0) {
                                String c = ke1Var.c();
                                byte b = 15;
                                if (!"American Express".equals(c) ? !(!"Diners Club".equals(c) ? replaceAll.length() != 16 : replaceAll.length() != 14) : replaceAll.length() == 15) {
                                    byte b2 = 12;
                                    if (!z4) {
                                        Object obj = ke1Var.m;
                                        Integer num4 = (Integer) obj;
                                        if (num4 != null && num4.intValue() >= 1 && num4.intValue() <= 12) {
                                            Object obj2 = ke1Var.n;
                                            Integer num5 = (Integer) obj2;
                                            if (num5 != null) {
                                                int a = ere.a(num5.intValue());
                                                if (edf.G == null) {
                                                    edf.G = new edf(b);
                                                }
                                                if (a >= Calendar.getInstance().get(1)) {
                                                    Integer num6 = (Integer) obj;
                                                    if (num6 != null && num6.intValue() >= 1 && num6.intValue() <= 12 && (num3 = (Integer) obj2) != null) {
                                                        int a2 = ere.a(num3.intValue());
                                                        if (edf.G == null) {
                                                            edf.G = new edf(b);
                                                        }
                                                        if (a2 >= Calendar.getInstance().get(1)) {
                                                            int intValue = ((Integer) obj2).intValue();
                                                            int intValue2 = ((Integer) obj).intValue();
                                                            int a3 = ere.a(intValue);
                                                            if (edf.G == null) {
                                                                edf.G = new edf(b);
                                                            }
                                                            if (a3 >= Calendar.getInstance().get(1)) {
                                                                if (edf.G == null) {
                                                                    edf.G = new edf(b);
                                                                }
                                                                Calendar calendar = Calendar.getInstance();
                                                                if (ere.a(intValue) != calendar.get(1) || intValue2 >= calendar.get(2) + 1) {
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
                                        K0(1);
                                        return;
                                    }
                                    if (this.j0 && this.f[2].length() == 0) {
                                        K0(2);
                                        return;
                                    }
                                    String str2 = (String) ke1Var.b;
                                    if (!y8f.d(str2)) {
                                        String trim = str2.trim();
                                        String c2 = ke1Var.c();
                                        boolean z7 = (c2 == null && trim.length() >= 3 && trim.length() <= 4) || ("American Express".equals(c2) && trim.length() == 4) || trim.length() == 3;
                                        if (trim != null) {
                                            int i3 = 0;
                                            while (true) {
                                                if (i3 < trim.length()) {
                                                    if (!Character.isDigit(trim.charAt(i3))) {
                                                        break;
                                                    } else {
                                                        i3++;
                                                    }
                                                } else if (z7) {
                                                    if (this.h0 && this.f[4].length() == 0) {
                                                        K0(4);
                                                        return;
                                                    }
                                                    if (this.i0 && this.f[5].length() == 0) {
                                                        K0(5);
                                                        return;
                                                    }
                                                    N0(true, true);
                                                    try {
                                                        if ("stripe".equals(this.D0.native_provider)) {
                                                            String str3 = this.k0;
                                                            dk9 dk9Var = new dk9(new zrf((byte) 26), b2);
                                                            zrf.T3(str3);
                                                            tm4 tm4Var = new tm4((Object) this, (byte) 20);
                                                            try {
                                                                zrf.T3(str3);
                                                                new amb(dk9Var, str3, ke1Var, tm4Var).execute(new Void[0]);
                                                            } catch (e60 e) {
                                                                tm4Var.Z(e);
                                                            }
                                                        } else if ("smartglocal".equals(this.D0.native_provider)) {
                                                            new ma8(this, ke1Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                                        }
                                                        return;
                                                    } catch (Exception e2) {
                                                        mf4.g(e2, true);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    K0(3);
                                    return;
                                }
                            }
                        }
                    } else if (!Character.isDigit(replaceAll.charAt(i))) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        K0(0);
    }

    public final void E0() {
        String str;
        if (this.R0) {
            return;
        }
        N0(false, true);
        TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm = new TLRPC.TL_payments_sendPaymentForm();
        TLRPC.InputInvoice inputInvoice = this.c1;
        if (inputInvoice != null) {
            tL_payments_sendPaymentForm.invoice = inputInvoice;
        } else if (this.O0 != null) {
            TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
            tL_inputInvoiceMessage.peer = getMessagesController().m1(this.O0.k.peer_id);
            tL_inputInvoiceMessage.msg_id = this.O0.f1();
            tL_payments_sendPaymentForm.invoice = tL_inputInvoiceMessage;
        } else {
            TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
            tL_inputInvoiceSlug.slug = this.P0;
            tL_payments_sendPaymentForm.invoice = tL_inputInvoiceSlug;
        }
        tL_payments_sendPaymentForm.form_id = this.D0.form_id;
        if (njc.h(this.currentAccount).y == null || this.z0 == null) {
            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = this.K0;
            if (tL_inputPaymentCredentialsGooglePay != null) {
                tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentialsGooglePay;
            } else {
                TLRPC.TL_inputPaymentCredentials tL_inputPaymentCredentials = new TLRPC.TL_inputPaymentCredentials();
                tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentials;
                tL_inputPaymentCredentials.save = this.V0;
                tL_inputPaymentCredentials.data = new TLRPC.TL_dataJSON();
                tL_payments_sendPaymentForm.credentials.data.data = this.x0;
            }
        } else {
            TLRPC.TL_inputPaymentCredentialsSaved tL_inputPaymentCredentialsSaved = new TLRPC.TL_inputPaymentCredentialsSaved();
            tL_payments_sendPaymentForm.credentials = tL_inputPaymentCredentialsSaved;
            tL_inputPaymentCredentialsSaved.id = this.z0.id;
            tL_inputPaymentCredentialsSaved.tmp_password = njc.h(this.currentAccount).y.tmp_password;
        }
        TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo = this.F0;
        if (tL_payments_validatedRequestedInfo != null && (str = tL_payments_validatedRequestedInfo.id) != null) {
            tL_payments_sendPaymentForm.requested_info_id = str;
            tL_payments_sendPaymentForm.flags |= 1;
        }
        TLRPC.TL_shippingOption tL_shippingOption = this.H0;
        if (tL_shippingOption != null) {
            tL_payments_sendPaymentForm.shipping_option_id = tL_shippingOption.id;
            tL_payments_sendPaymentForm.flags |= 2;
        }
        if ((this.D0.invoice.flags & 256) != 0) {
            Long l = this.I0;
            tL_payments_sendPaymentForm.tip_amount = l != null ? l.longValue() : 0L;
            tL_payments_sendPaymentForm.flags |= 4;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_sendPaymentForm, new qr7(this, tL_payments_sendPaymentForm, (byte) 5), (this.X0 ? 8 : 0) | 2);
    }

    public final void F0() {
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        if (this.R0) {
            return;
        }
        N0(true, true);
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo2 = new TLRPC.TL_payments_validateRequestedInfo();
        this.J0 = tL_payments_validateRequestedInfo2;
        TLRPC.InputInvoice inputInvoice = this.c1;
        if (inputInvoice != null) {
            tL_payments_validateRequestedInfo2.invoice = inputInvoice;
        } else {
            if (this.O0 != null) {
                TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                tL_inputInvoiceMessage.peer = getMessagesController().m1(this.O0.k.peer_id);
                tL_inputInvoiceMessage.msg_id = this.O0.f1();
                tL_payments_validateRequestedInfo = this.J0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
            } else {
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                tL_inputInvoiceSlug.slug = this.P0;
                tL_payments_validateRequestedInfo = this.J0;
                tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
            }
            tL_payments_validateRequestedInfo2 = tL_payments_validateRequestedInfo;
        }
        tL_payments_validateRequestedInfo2.save = this.U0;
        tL_payments_validateRequestedInfo2.info = new TLRPC.TL_paymentRequestedInfo();
        if (this.D0.invoice.name_requested) {
            this.J0.info.name = this.f[6].getText().toString();
            this.J0.info.flags |= 1;
        }
        if (this.D0.invoice.phone_requested) {
            this.J0.info.phone = "+" + this.f[8].getText().toString() + this.f[9].getText().toString();
            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo = this.J0.info;
            tL_paymentRequestedInfo.flags = tL_paymentRequestedInfo.flags | 2;
        }
        byte b = 4;
        if (this.D0.invoice.email_requested) {
            this.J0.info.email = this.f[7].getText().toString().trim();
            this.J0.info.flags |= 4;
        }
        if (this.D0.invoice.shipping_address_requested) {
            this.J0.info.shipping_address = new TLRPC.TL_postAddress();
            this.J0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.J0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.J0.info.shipping_address.city = this.f[2].getText().toString();
            this.J0.info.shipping_address.state = this.f[3].getText().toString();
            TLRPC.TL_postAddress tL_postAddress = this.J0.info.shipping_address;
            String str = this.C0;
            if (str == null) {
                str = "";
            }
            tL_postAddress.country_iso2 = str;
            tL_postAddress.post_code = this.f[5].getText().toString();
            this.J0.info.flags |= 8;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(this.J0, new qr7(this, this.J0, b), (this.X0 ? 8 : 0) | 2);
    }

    public final void G0(boolean z) {
        String obj;
        String str;
        byte b = 2;
        if (!z && this.T.getVisibility() == 0) {
            String text = this.T.getText();
            if (text.length() == 0) {
                zw3 zw3Var = this.T;
                try {
                    zw3Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                bm.D3(2.5f, zw3Var, null);
                return;
            } else {
                N0(true, true);
                TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                confirmpasswordemail.code = text;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new r98(this, b), 10);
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
                K0(0);
                return;
            }
            if (!obj.equals(this.f[1].getText().toString())) {
                try {
                    Toast.makeText(getParentActivity(), kh6.M0(2131747112, null), 0).show();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                K0(1);
                return;
            }
            String obj2 = this.f[2].getText().toString();
            if (obj2.length() < 3) {
                K0(2);
                return;
            }
            int lastIndexOf = obj2.lastIndexOf(46);
            int lastIndexOf2 = obj2.lastIndexOf(64);
            if (lastIndexOf2 < 0 || lastIndexOf < lastIndexOf2) {
                K0(2);
                return;
            }
            updatepasswordsettings.password = new TLRPC.TL_inputCheckPasswordEmpty();
            TL_account.passwordInputSettings passwordinputsettings2 = new TL_account.passwordInputSettings();
            updatepasswordsettings.new_settings = passwordinputsettings2;
            int i = passwordinputsettings2.flags;
            passwordinputsettings2.flags = i | 1;
            passwordinputsettings2.hint = "";
            passwordinputsettings2.new_algo = this.b0.new_algo;
            passwordinputsettings2.flags = i | 3;
            passwordinputsettings2.email = obj2.trim();
            str = obj2;
        }
        N0(true, true);
        Utilities.e.b(new vg7((Object) this, z, (Object) str, (Object) obj, (Object) updatepasswordsettings, (byte) 15));
    }

    public final void H0(TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo) {
        TLRPC.TL_postAddress tL_postAddress = tL_paymentRequestedInfo.shipping_address;
        rtb[] rtbVarArr = this.Z;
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
            j07.u(sb, ", ", str4, ", ", str5);
            rtbVarArr[2].b(R.drawable.msg_payment_address, k10.k(sb, ", ", str6), kh6.M0(2131747047, null), true);
        }
        rtbVarArr[2].setVisibility(tL_paymentRequestedInfo.shipping_address != null ? 0 : 8);
        String str7 = tL_paymentRequestedInfo.name;
        if (str7 != null) {
            rtbVarArr[3].b(R.drawable.msg_contacts, str7, kh6.M0(2131747078, null), true);
        }
        rtbVarArr[3].setVisibility(tL_paymentRequestedInfo.name != null ? 0 : 8);
        if (tL_paymentRequestedInfo.phone != null) {
            rtbVarArr[4].b(R.drawable.msg_calls, ze8.g().f(tL_paymentRequestedInfo.phone), kh6.M0(2131747076, null), (tL_paymentRequestedInfo.email == null && this.H0 == null) ? false : true);
        }
        rtbVarArr[4].setVisibility(tL_paymentRequestedInfo.phone != null ? 0 : 8);
        String str8 = tL_paymentRequestedInfo.email;
        if (str8 != null) {
            rtbVarArr[5].b(R.drawable.msg_mention, str8, kh6.M0(2131747081, null), this.H0 != null);
        }
        rtbVarArr[5].setVisibility(tL_paymentRequestedInfo.email != null ? 0 : 8);
    }

    public final void I0(TL_account.Password password) {
        if (password == null || !password.has_password) {
            this.b0 = password;
            this.c0 = (password == null || TextUtils.isEmpty(password.email_unconfirmed_pattern)) ? false : true;
            P0();
        } else {
            if (getParentActivity() == null) {
                return;
            }
            i0();
        }
    }

    public final void J0(boolean z) {
        this.Q0 = z;
        this.H = !z;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getBackButton() != null) {
            this.actionBar.getBackButton().setEnabled(!this.Q0);
        }
        rtb rtbVar = this.Z[0];
        if (rtbVar != null) {
            rtbVar.setEnabled(!this.Q0);
        }
    }

    public final void K0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bm.D3(2.5f, editTextBoldCursor, null);
    }

    public final void L0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
    }

    public final void M0(Runnable runnable) {
        Integer valueOf = Integer.valueOf(R.drawable.msg_payment_card);
        vy0 i = js8.i(getParentActivity(), false, 1, null);
        i.O = kh6.M0(2131747080, null);
        i.P = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.z0;
        if (tL_paymentSavedCredentialsCard != null) {
            arrayList.add(tL_paymentSavedCredentialsCard.title);
            arrayList2.add(valueOf);
        } else {
            String str = this.y0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(valueOf);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<TLRPC.TL_paymentSavedCredentialsCard> arrayList4 = this.D0.saved_credentials;
        int size = arrayList4.size();
        int i2 = 0;
        while (i2 < size) {
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard2 = arrayList4.get(i2);
            i2++;
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard3 = tL_paymentSavedCredentialsCard2;
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard4 = this.z0;
            if (tL_paymentSavedCredentialsCard4 == null || !Objects.equals(tL_paymentSavedCredentialsCard3.id, tL_paymentSavedCredentialsCard4.id)) {
                arrayList.add(tL_paymentSavedCredentialsCard3.title);
                arrayList2.add(valueOf);
                arrayList3.add(tL_paymentSavedCredentialsCard3);
            }
        }
        ArrayList<TLRPC.TL_paymentFormMethod> arrayList5 = this.D0.additional_methods;
        int size2 = arrayList5.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.TL_paymentFormMethod tL_paymentFormMethod = arrayList5.get(i3);
            i3++;
            arrayList.add(tL_paymentFormMethod.title);
            arrayList2.add(Integer.valueOf(R.drawable.msg_payment_provider));
        }
        arrayList.add(kh6.M0(2131747079, null));
        arrayList2.add(Integer.valueOf(R.drawable.msg_addbot));
        int[] iArr = new int[arrayList2.size()];
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            iArr[i4] = ((Integer) arrayList2.get(i4)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        ih ihVar = new ih(this, runnable, arrayList3, arrayList, (byte) 1);
        i.L = charSequenceArr;
        i.M = iArr;
        i.K = ihVar;
        showDialog(i);
    }

    public final void N0(boolean z, boolean z2) {
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        byte b = 1;
        byte b2 = 0;
        if (!z || this.n == null) {
            if (this.V != null) {
                this.w = new AnimatorSet();
                if (z2) {
                    this.s.setVisibility(0);
                    this.X.setEnabled(false);
                    AnimatorSet animatorSet2 = this.w;
                    TextView textView = this.V;
                    Property property = View.SCALE_X;
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 0.1f);
                    TextView textView2 = this.V;
                    Property property2 = View.SCALE_Y;
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView2, (Property<TextView, Float>) property2, 0.1f);
                    TextView textView3 = this.V;
                    Property property3 = View.ALPHA;
                    animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<dz2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<dz2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<dz2, Float>) property3, 1.0f));
                } else {
                    this.V.setVisibility(0);
                    this.X.setEnabled(true);
                    AnimatorSet animatorSet3 = this.w;
                    dz2 dz2Var = this.s;
                    Property property4 = View.SCALE_X;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(dz2Var, (Property<dz2, Float>) property4, 0.1f);
                    dz2 dz2Var2 = this.s;
                    Property property5 = View.SCALE_Y;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(dz2Var2, (Property<dz2, Float>) property5, 0.1f);
                    dz2 dz2Var3 = this.s;
                    Property property6 = View.ALPHA;
                    animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(dz2Var3, (Property<dz2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<TextView, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<TextView, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<TextView, Float>) property6, 1.0f));
                }
                this.w.addListener(new na8(this, z2, b));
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
            animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<dz2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<dz2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<dz2, Float>) property9, 1.0f));
        } else if (this.x != null) {
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.r, (Property<dz2, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<dz2, Float>) View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<dz2, Float>) View.ALPHA, 0.0f));
        } else {
            this.n.getContentView().setVisibility(0);
            this.n.setEnabled(true);
            AnimatorSet animatorSet6 = this.w;
            dz2 dz2Var4 = this.r;
            Property property10 = View.SCALE_X;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(dz2Var4, (Property<dz2, Float>) property10, 0.1f);
            dz2 dz2Var5 = this.r;
            Property property11 = View.SCALE_Y;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(dz2Var5, (Property<dz2, Float>) property11, 0.1f);
            dz2 dz2Var6 = this.r;
            Property property12 = View.ALPHA;
            animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(dz2Var6, (Property<dz2, Float>) property12, 0.0f));
            if (!isFinishing()) {
                this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property12, 1.0f));
            }
        }
        this.w.addListener(new na8(this, z2, b2));
        this.w.setDuration(150L);
        this.w.start();
    }

    public final void O0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131747020, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(kh6.a0("PaymentTransactionMessage2", null, 2131747021, str, this.q0, this.r0));
        alertDialog$Builder.j(kh6.M0(2131751729, null), new w98(this, (byte) 5));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        showDialog(deVar);
    }

    public final void P0() {
        if (this.v0 == 6) {
            wtb[] wtbVarArr = this.N;
            if (wtbVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                TL_account.Password password = this.b0;
                ArrayList arrayList = this.K;
                zk5[] zk5VarArr = this.J;
                evb[] evbVarArr = this.O;
                if (password == null) {
                    N0(true, true);
                    wtbVarArr[2].setVisibility(8);
                    evbVarArr[0].setVisibility(8);
                    evbVarArr[1].setVisibility(8);
                    this.T.setVisibility(8);
                    zk5VarArr[0].setVisibility(8);
                    zk5VarArr[1].setVisibility(8);
                    wtbVarArr[0].setVisibility(8);
                    for (int i2 = 0; i2 < 3; i2++) {
                        ((View) this.f[i2].getParent()).setVisibility(8);
                    }
                    while (i < arrayList.size()) {
                        ((View) arrayList.get(i)).setVisibility(8);
                        i++;
                    }
                    return;
                }
                N0(true, false);
                if (!this.c0) {
                    wtbVarArr[2].setVisibility(8);
                    evbVarArr[0].setVisibility(8);
                    evbVarArr[1].setVisibility(8);
                    wtbVarArr[1].setText(kh6.M0(2131747057, null));
                    this.T.setVisibility(8);
                    zk5VarArr[0].setVisibility(0);
                    zk5VarArr[1].setVisibility(0);
                    wtbVarArr[0].setVisibility(0);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(0);
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((View) arrayList.get(i4)).setVisibility(0);
                    }
                    return;
                }
                wtb wtbVar = wtbVarArr[2];
                String str = this.b0.email_unconfirmed_pattern;
                if (str == null) {
                    str = "";
                }
                wtbVar.setText(kh6.a0("EmailPasswordConfirmText2", null, 2131751157, str));
                wtbVarArr[2].setVisibility(0);
                evbVarArr[0].setVisibility(0);
                evbVarArr[1].setVisibility(0);
                this.T.setVisibility(0);
                wtbVarArr[1].setText("");
                zk5VarArr[0].setVisibility(8);
                zk5VarArr[1].setVisibility(8);
                wtbVarArr[0].setVisibility(8);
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

    public final void Q0() {
        wtb[] wtbVarArr = this.N;
        if (wtbVarArr[0] != null) {
            ska[] skaVarArr = this.L;
            if (skaVarArr[2] != null) {
                TLRPC.PaymentForm paymentForm = this.D0;
                if ((!paymentForm.password_missing && !paymentForm.can_save_credentials) || (this.x != null && this.A0)) {
                    this.M.setVisibility(8);
                    wtbVarArr[0].setVisibility(8);
                    ska skaVar = skaVarArr[2];
                    lxb.Z(skaVar, skaVar.getContext(), R.drawable.greydivider_bottom, nwb.b7);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kh6.M0(2131747087, null));
                if (this.D0.password_missing) {
                    A0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = kh6.M0(2131747086, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        wtbVarArr[0].getTextView().setMovementMethod(new xl((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new sa8(this), i, i2 - 1, 33);
                    }
                }
                this.M.setEnabled(true);
                wtbVarArr[0].setText(spannableStringBuilder);
                this.M.setVisibility(0);
                wtbVarArr[0].setVisibility(0);
                ska skaVar2 = skaVarArr[2];
                lxb.Z(skaVar2, skaVar2.getContext(), R.drawable.greydivider, nwb.b7);
            }
        }
    }

    public final void R0() {
        this.S0[0] = h0(this.u0);
        this.S.a(kh6.M0(2131747019, null), this.S0[0], true);
        TextView textView = this.V;
        if (textView != null) {
            textView.setText(kh6.a0("PaymentCheckoutPay", null, 2131747077, this.S0[0]));
        }
        if (this.t0 != null) {
            int themedColor = getThemedColor(nwb.Ti);
            int childCount = this.t0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.t0.getChildAt(i);
                if (textView2.getTag().equals(this.I0)) {
                    nwb.C1(themedColor, textView2.getBackground());
                    lxb.X(textView2, nwb.Ui, this.Z0);
                } else {
                    nwb.C1(536870911 & themedColor, textView2.getBackground());
                    lxb.X(textView2, nwb.Z8, this.Z0);
                }
                textView2.invalidate();
            }
        }
    }

    public final void a0() {
        if (njc.h(this.currentAccount).y != null && njc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            njc.h(this.currentAccount).y = null;
            njc.h(this.currentAccount).u(false);
        }
        if (njc.h(this.currentAccount).y != null) {
            E0();
            return;
        }
        if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            bm.D3(2.5f, this.f[1], null);
            return;
        }
        String obj = this.f[1].getText().toString();
        N0(true, true);
        J0(true);
        TL_account.getPassword getpassword = new TL_account.getPassword();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpassword, new zb5(this, obj, getpassword, (byte) 27), (this.X0 ? 8 : 0) | 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.J6));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.h7));
        hashSet.add(Integer.valueOf(nwb.g7));
        hashSet.add(Integer.valueOf(nwb.E7));
        hashSet.add(Integer.valueOf(nwb.D7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    public final void b0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        pg0 M0 = nwb.M0(true);
        hxb M = lxb.M(nwb.d6);
        hxb M2 = lxb.M(nwb.i6);
        frameLayout.setBackground(M0);
        lxb.j(frameLayout, M0, M, M2, null);
        this.P.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Q = frameLayout2;
        frameLayout2.setClickable(true);
        this.Q.setFocusable(true);
        this.Q.setBackgroundResource(R.drawable.googlepay_button_no_shadow_background);
        String str = this.L0;
        FrameLayout frameLayout3 = this.Q;
        if (str == null) {
            frameLayout3.setPadding(bm.M(10.0f), bm.M(2.0f), bm.M(10.0f), bm.M(2.0f));
        } else {
            frameLayout3.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        }
        this.P.addView(this.Q, k1f.c(48.0f, -1));
        this.Q.setOnClickListener(new u98(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.Q.addView(linearLayout, k1f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(R.drawable.buy_with_googlepay_button_content);
        linearLayout.addView(imageView, k1f.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(R.drawable.googlepay_button_overlay);
        this.Q.addView(imageView2, k1f.c(-1.0f, -1));
    }

    public final void c0(String str) {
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
                    str = ze8.i(telephonyManager.getLine1Number(), false);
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
            mf4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0307, code lost:
    
        if (r15.email_requested == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x0fec, code lost:
    
        if (r10.email_requested == false) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:647:0x1a68, code lost:
    
        if (r0 != null) goto L640;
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
    /* JADX WARN: Removed duplicated region for block: B:680:0x1c12  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0493  */
    /* JADX WARN: Type inference failed for: r12v172, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v173, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r8v142, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v171, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        int i;
        byte b;
        int i2;
        String str;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo;
        char c;
        TLRPC.PaymentForm paymentForm;
        SpannableStringBuilder spannableStringBuilder;
        byte b2;
        byte b3;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo2;
        boolean z;
        int i3;
        int i4;
        byte b4;
        int i5;
        int i6;
        TLRPC.TL_invoice tL_invoice;
        ska skaVar;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo3;
        TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo4;
        String str2;
        FrameLayout frameLayout;
        int i7;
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
        switch (this.v0) {
            case 0:
                this.actionBar.setTitle(kh6.L0(2131747041));
                break;
            case 1:
                this.actionBar.setTitle(kh6.L0(2131747040));
                break;
            case 2:
            case 3:
                TLRPC.TL_paymentFormMethod tL_paymentFormMethod = this.G0;
                if (tL_paymentFormMethod != null && !TextUtils.isEmpty(tL_paymentFormMethod.title)) {
                    this.actionBar.setTitle(this.G0.title);
                    break;
                } else {
                    this.actionBar.setTitle(kh6.L0(2131747091));
                    break;
                }
                break;
            case 4:
                boolean z2 = this.D0.invoice.test;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z2) {
                    aVar.setTitle("Test ".concat(kh6.L0(2131747084)));
                    break;
                } else {
                    aVar.setTitle(kh6.L0(2131747084));
                    break;
                }
            case 5:
                boolean z3 = this.D0.invoice.test;
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z3) {
                    aVar2.setTitle("Test ".concat(kh6.L0(2131747048)));
                    break;
                } else {
                    aVar2.setTitle(kh6.L0(2131747048));
                    break;
                }
            case 6:
                this.actionBar.setTitle(kh6.L0(2131747059));
                break;
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ia8(this));
        s6 x = this.actionBar.x();
        byte b8 = this.v0;
        int i8 = 6;
        final byte b9 = 3;
        if (b8 == 0 || b8 == 1 || b8 == 2 || b8 == 3 || b8 == 4 || b8 == 6) {
            this.n = x.h(1, R.drawable.ic_ab_done, bm.M(56.0f), kh6.L0(2131751312));
            dz2 dz2Var = new dz2(context, 1);
            this.r = dz2Var;
            dz2Var.setAlpha(0.0f);
            this.r.setScaleX(0.1f);
            this.r.setScaleY(0.1f);
            this.r.setVisibility(4);
            this.n.addView(this.r, k1f.c(-1.0f, -1));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.fragmentView = frameLayout2;
        lxb.h(nwb.a7, getResourceProvider(), frameLayout2);
        ScrollView scrollView = new ScrollView(context);
        this.F = scrollView;
        scrollView.setFillViewport(true);
        bm.x3(this.F, getThemedColor(nwb.s8));
        frameLayout2.addView(this.F, k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, this.v0 == 4 ? 48.0f : 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.R = linearLayout;
        linearLayout.setOrientation(1);
        int i9 = 0;
        this.R.setClipChildren(false);
        int i10 = -2;
        this.F.addView(this.R, new FrameLayout.LayoutParams(-1, -2));
        byte b10 = this.v0;
        String str6 = "";
        byte b11 = 9;
        int i11 = 1;
        String str7 = null;
        if (b10 == 0) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            } catch (Exception e) {
                e = e;
                i4 = i9;
            }
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    String[] split = readLine.split(";");
                    this.a.add(i9, split[2]);
                    i4 = i9;
                    try {
                        this.b.put(split[2], split[i4]);
                        this.c.put(split[i4], split[2]);
                        hashMap2.put(split[1], split[2]);
                        if (split.length > 3) {
                            this.d.put(split[i4], split[3]);
                        }
                        hashMap.put(split[1], split[2]);
                        i9 = i4;
                    } catch (Exception e2) {
                        e = e2;
                    }
                } else {
                    i4 = i9;
                    bufferedReader.close();
                    Collections.sort(this.a, new wa((byte) 9));
                    b4 = 10;
                    this.f = new EditTextBoldCursor[10];
                    i5 = i4;
                    while (i5 < b4) {
                        if (i5 == 0) {
                            this.J[i4] = new zk5(context, this.Z0);
                            lxb.h(nwb.d6, getResourceProvider(), this.J[i4]);
                            this.J[i4].setText(kh6.L0(2131747047));
                            this.R.addView(this.J[i4], k1f.o(-1, -2));
                        } else if (i5 == i8) {
                            this.L[i4] = new ska(context, (Object) null);
                            this.R.addView(this.L[i4], k1f.o(-1, -2));
                            this.J[i11] = new zk5(context, this.Z0);
                            lxb.h(nwb.d6, getResourceProvider(), this.J[i11]);
                            this.J[i11].setText(kh6.L0(2131747037));
                            this.R.addView(this.J[i11], k1f.o(-1, -2));
                        }
                        if (i5 == 8) {
                            ?? linearLayout2 = new LinearLayout(context);
                            ?? r12 = i4;
                            linearLayout2.setClipChildren(r12);
                            linearLayout2.setOrientation(r12 == true ? 1 : 0);
                            this.R.addView(linearLayout2, k1f.o(-1, 50));
                            lxb.h(nwb.d6, getResourceProvider(), linearLayout2);
                            frameLayout = linearLayout2;
                        } else if (i5 == b11) {
                            frameLayout = (ViewGroup) this.f[8].getParent();
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            this.R.addView(frameLayout, k1f.o(-1, 50));
                            int i12 = nwb.d6;
                            lxb.h(i12, getResourceProvider(), frameLayout);
                            int i13 = i5 != 5 ? i11 : 0;
                            if (i13 != 0) {
                                if (i5 == 7 && !this.D0.invoice.phone_requested) {
                                    i7 = i8;
                                } else if (i5 == i8) {
                                    TLRPC.TL_invoice tL_invoice2 = this.D0.invoice;
                                    i7 = i8;
                                    if (!tL_invoice2.phone_requested) {
                                    }
                                    if (i13 != 0) {
                                        q82 q82Var = new q82(context, (byte) 16);
                                        lxb.h(i12, getResourceProvider(), q82Var);
                                        this.K.add(q82Var);
                                        frameLayout.addView(q82Var, new FrameLayout.LayoutParams(-1, i11, 83));
                                    }
                                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                                    if (i5 != b11) {
                                        editTextBoldCursorArr[i5] = new tl5(context);
                                    } else {
                                        editTextBoldCursorArr[i5] = new EditTextBoldCursor(context);
                                    }
                                    this.f[i5].setTag(Integer.valueOf(i5));
                                    this.f[i5].setTextSize(1, 16.0f);
                                    lxb.D(this.f[i5], nwb.H6, getResourceProvider());
                                    EditTextBoldCursor editTextBoldCursor = this.f[i5];
                                    int i14 = nwb.G6;
                                    lxb.X(editTextBoldCursor, i14, getResourceProvider());
                                    this.f[i5].setBackgroundDrawable(null);
                                    lxb.v(this.f[i5], i14, getResourceProvider());
                                    this.f[i5].setCursorSize(bm.M(20.0f));
                                    this.f[i5].setCursorWidth(1.5f);
                                    if (i5 == 4) {
                                        final byte b12 = 0;
                                        this.f[i5].setOnTouchListener(new View.OnTouchListener(this) { // from class: v98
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
                                                                r03 r03Var = new r03(null, false);
                                                                r03Var.n = true;
                                                                r03Var.r = new w98(pVar, (byte) 4);
                                                                pVar.presentFragment(r03Var);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (pVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                r03 r03Var2 = new r03(null, false);
                                                                r03Var2.n = true;
                                                                r03Var2.r = new w98(pVar, (byte) 2);
                                                                pVar.presentFragment(r03Var2);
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
                                        this.f[i5].setInputType(0);
                                    }
                                    if (i5 != b11 || i5 == 8) {
                                        this.f[i5].setInputType(b9);
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.f;
                                        if (i5 == 7) {
                                            editTextBoldCursorArr2[i5].setInputType(1);
                                        } else {
                                            editTextBoldCursorArr2[i5].setInputType(16385);
                                        }
                                    }
                                    this.f[i5].setImeOptions(268435461);
                                    switch (i5) {
                                        case 0:
                                            this.f[i5].setHint(kh6.L0(2131747046));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo5 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo5 != null && (tL_postAddress = tL_paymentRequestedInfo5.shipping_address) != null) {
                                                this.f[i5].setText(tL_postAddress.street_line1);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            this.f[i5].setHint(kh6.L0(2131747045));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo6 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo6 != null && (tL_postAddress2 = tL_paymentRequestedInfo6.shipping_address) != null) {
                                                this.f[i5].setText(tL_postAddress2.street_line2);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            this.f[i5].setHint(kh6.L0(2131747044));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo7 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo7 != null && (tL_postAddress3 = tL_paymentRequestedInfo7.shipping_address) != null) {
                                                this.f[i5].setText(tL_postAddress3.city);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            this.f[i5].setHint(kh6.L0(2131747034));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo8 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo8 != null && (tL_postAddress4 = tL_paymentRequestedInfo8.shipping_address) != null) {
                                                this.f[i5].setText(tL_postAddress4.state);
                                                break;
                                            }
                                            break;
                                        case 4:
                                            this.f[i5].setHint(kh6.L0(2131747043));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo9 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo9 != null && (tL_postAddress5 = tL_paymentRequestedInfo9.shipping_address) != null) {
                                                String str8 = (String) hashMap2.get(tL_postAddress5.country_iso2);
                                                String str9 = this.D0.saved_info.shipping_address.country_iso2;
                                                this.C0 = str9;
                                                EditTextBoldCursor editTextBoldCursor2 = this.f[i5];
                                                if (str8 == null) {
                                                    str8 = str9;
                                                }
                                                editTextBoldCursor2.setText(str8);
                                                break;
                                            }
                                            break;
                                        case 5:
                                            this.f[i5].setHint(kh6.L0(2131747033));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo10 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo10 != null && (tL_postAddress6 = tL_paymentRequestedInfo10.shipping_address) != null) {
                                                this.f[i5].setText(tL_postAddress6.post_code);
                                                break;
                                            }
                                            break;
                                        case 6:
                                            this.f[i5].setHint(kh6.L0(2131747039));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo11 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo11 != null && (str4 = tL_paymentRequestedInfo11.name) != null) {
                                                this.f[i5].setText(str4);
                                                break;
                                            }
                                            break;
                                        case 7:
                                            this.f[i5].setHint(kh6.L0(2131747042));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo12 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo12 != null && (str5 = tL_paymentRequestedInfo12.email) != null) {
                                                this.f[i5].setText(str5);
                                                break;
                                            }
                                            break;
                                    }
                                    EditTextBoldCursor editTextBoldCursor3 = this.f[i5];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    if (i5 != 8) {
                                        TextView textView = new TextView(context);
                                        this.I = textView;
                                        textView.setText("+");
                                        lxb.X(this.I, i14, getResourceProvider());
                                        this.I.setTextSize(1, 16.0f);
                                        frameLayout.addView(this.I, k1f.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                                        this.f[i5].setPadding(bm.M(10.0f), 0, 0, 0);
                                        this.f[i5].setGravity(19);
                                        this.f[i5].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                                        frameLayout.addView(this.f[i5], k1f.k(0.0f, 12.0f, 21.0f, 6.0f, 55, -2));
                                        this.f[i5].addTextChangedListener(new ja8(this, (byte) 1));
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.f;
                                        if (i5 == b11) {
                                            editTextBoldCursorArr3[i5].setPadding(0, 0, 0, 0);
                                            this.f[i5].setGravity(19);
                                            frameLayout.addView(this.f[i5], k1f.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                                            this.f[i5].addTextChangedListener(new yl2(this, (byte) 4));
                                        } else {
                                            editTextBoldCursorArr3[i5].setPadding(0, 0, 0, bm.M(6.0f));
                                            this.f[i5].setGravity(kh6.a0 ? (byte) 5 : b9);
                                            frameLayout.addView(this.f[i5], k1f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                                        }
                                    }
                                    this.f[i5].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t98
                                        public final /* synthetic */ p b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView2, int i15, KeyEvent keyEvent) {
                                            byte b13 = b9;
                                            p pVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    if (i15 == 6) {
                                                        pVar.n.performClick();
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (i15 == 6) {
                                                        pVar.G0(false);
                                                        break;
                                                    }
                                                    break;
                                                case 2:
                                                    if (i15 != 6) {
                                                        if (i15 == 5) {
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
                                                    if (i15 == 5) {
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
                                                    } else if (i15 == 6) {
                                                        pVar.n.performClick();
                                                    }
                                                    break;
                                                default:
                                                    if (i15 == 5) {
                                                        int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                        while (true) {
                                                            int i16 = intValue3 + 1;
                                                            EditTextBoldCursor[] editTextBoldCursorArr5 = pVar.f;
                                                            if (i16 < editTextBoldCursorArr5.length) {
                                                                intValue3 = i16 == 4 ? intValue3 + 2 : i16;
                                                                if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                    pVar.f[intValue3].requestFocus();
                                                                }
                                                            }
                                                        }
                                                    } else if (i15 == 6) {
                                                        pVar.n.performClick();
                                                    }
                                                    break;
                                            }
                                            return true;
                                        }
                                    });
                                    if (i5 != b11) {
                                        TLRPC.TL_invoice tL_invoice3 = this.D0.invoice;
                                        if (tL_invoice3.email_to_provider || tL_invoice3.phone_to_provider) {
                                            TLRPC.User user = null;
                                            int i15 = 0;
                                            while (i15 < this.D0.users.size()) {
                                                TLRPC.User user2 = this.D0.users.get(i15);
                                                String str10 = str6;
                                                byte b13 = b11;
                                                byte b14 = b9;
                                                if (user2.id == this.D0.provider_id) {
                                                    user = user2;
                                                }
                                                i15++;
                                                str6 = str10;
                                                b11 = b13;
                                                b9 = b14;
                                            }
                                            b5 = b11;
                                            str3 = str6;
                                            b6 = b9;
                                            String n = user != null ? sx2.n(user.first_name, user.last_name) : str3;
                                            this.N[1] = new wtb(context, this.Z0);
                                            lxb.Z(this.N[1], context, R.drawable.greydivider_bottom, nwb.b7);
                                            this.R.addView(this.N[1], k1f.o(-1, -2));
                                            TLRPC.TL_invoice tL_invoice4 = this.D0.invoice;
                                            boolean z4 = tL_invoice4.email_to_provider;
                                            if (z4 && tL_invoice4.phone_to_provider) {
                                                this.N[1].setText(kh6.Y(2131747051, "PaymentPhoneEmailToProvider", n));
                                            } else {
                                                wtb[] wtbVarArr = this.N;
                                                if (z4) {
                                                    wtbVarArr[1].setText(kh6.Y(2131747069, "PaymentEmailToProvider", n));
                                                } else {
                                                    wtbVarArr[1].setText(kh6.Y(2131747050, "PaymentPhoneToProvider", n));
                                                }
                                            }
                                        } else {
                                            this.L[1] = new ska(context, (Object) null);
                                            this.R.addView(this.L[1], k1f.o(-1, -2));
                                            b5 = b11;
                                            str3 = str6;
                                            b6 = b9;
                                        }
                                        ktb ktbVar = new ktb(context, this.Z0);
                                        this.M = ktbVar;
                                        lxb.Q(ktbVar, nwb.M0(true), lxb.M(nwb.d6), lxb.M(nwb.i6));
                                        this.M.f(kh6.L0(2131747036), this.U0, false);
                                        this.R.addView(this.M, k1f.o(-1, -2));
                                        b7 = 10;
                                        this.M.setOnClickListener(new u98(this, b7));
                                        this.N[0] = new wtb(context, this.Z0);
                                        lxb.Z(this.N[0], context, R.drawable.greydivider_bottom, nwb.b7);
                                        this.N[0].setText(kh6.L0(2131747035));
                                        this.R.addView(this.N[0], k1f.o(-1, -2));
                                    } else {
                                        b5 = b11;
                                        str3 = str6;
                                        b6 = b9;
                                        b7 = 10;
                                    }
                                    i5++;
                                    b4 = b7;
                                    str6 = str3;
                                    i8 = i7;
                                    b11 = b5;
                                    b9 = b6;
                                    i11 = 1;
                                    i4 = 0;
                                }
                                i13 = 0;
                                if (i13 != 0) {
                                }
                                EditTextBoldCursor[] editTextBoldCursorArr4 = this.f;
                                if (i5 != b11) {
                                }
                                this.f[i5].setTag(Integer.valueOf(i5));
                                this.f[i5].setTextSize(1, 16.0f);
                                lxb.D(this.f[i5], nwb.H6, getResourceProvider());
                                EditTextBoldCursor editTextBoldCursor4 = this.f[i5];
                                int i142 = nwb.G6;
                                lxb.X(editTextBoldCursor4, i142, getResourceProvider());
                                this.f[i5].setBackgroundDrawable(null);
                                lxb.v(this.f[i5], i142, getResourceProvider());
                                this.f[i5].setCursorSize(bm.M(20.0f));
                                this.f[i5].setCursorWidth(1.5f);
                                if (i5 == 4) {
                                }
                                if (i5 != b11) {
                                }
                                this.f[i5].setInputType(b9);
                                this.f[i5].setImeOptions(268435461);
                                switch (i5) {
                                }
                                EditTextBoldCursor editTextBoldCursor32 = this.f[i5];
                                editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
                                if (i5 != 8) {
                                }
                                this.f[i5].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t98
                                    public final /* synthetic */ p b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView2, int i152, KeyEvent keyEvent) {
                                        byte b132 = b9;
                                        p pVar = this.b;
                                        switch (b132) {
                                            case 0:
                                                if (i152 == 6) {
                                                    pVar.n.performClick();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (i152 == 6) {
                                                    pVar.G0(false);
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                if (i152 != 6) {
                                                    if (i152 == 5) {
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
                                                if (i152 == 5) {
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
                                                } else if (i152 == 6) {
                                                    pVar.n.performClick();
                                                }
                                                break;
                                            default:
                                                if (i152 == 5) {
                                                    int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                    while (true) {
                                                        int i16 = intValue3 + 1;
                                                        EditTextBoldCursor[] editTextBoldCursorArr5 = pVar.f;
                                                        if (i16 < editTextBoldCursorArr5.length) {
                                                            intValue3 = i16 == 4 ? intValue3 + 2 : i16;
                                                            if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                pVar.f[intValue3].requestFocus();
                                                            }
                                                        }
                                                    }
                                                } else if (i152 == 6) {
                                                    pVar.n.performClick();
                                                }
                                                break;
                                        }
                                        return true;
                                    }
                                });
                                if (i5 != b11) {
                                }
                                i5++;
                                b4 = b7;
                                str6 = str3;
                                i8 = i7;
                                b11 = b5;
                                b9 = b6;
                                i11 = 1;
                                i4 = 0;
                            }
                            i7 = i8;
                            if (i13 != 0) {
                            }
                            EditTextBoldCursor[] editTextBoldCursorArr42 = this.f;
                            if (i5 != b11) {
                            }
                            this.f[i5].setTag(Integer.valueOf(i5));
                            this.f[i5].setTextSize(1, 16.0f);
                            lxb.D(this.f[i5], nwb.H6, getResourceProvider());
                            EditTextBoldCursor editTextBoldCursor42 = this.f[i5];
                            int i1422 = nwb.G6;
                            lxb.X(editTextBoldCursor42, i1422, getResourceProvider());
                            this.f[i5].setBackgroundDrawable(null);
                            lxb.v(this.f[i5], i1422, getResourceProvider());
                            this.f[i5].setCursorSize(bm.M(20.0f));
                            this.f[i5].setCursorWidth(1.5f);
                            if (i5 == 4) {
                            }
                            if (i5 != b11) {
                            }
                            this.f[i5].setInputType(b9);
                            this.f[i5].setImeOptions(268435461);
                            switch (i5) {
                            }
                            EditTextBoldCursor editTextBoldCursor322 = this.f[i5];
                            editTextBoldCursor322.setSelection(editTextBoldCursor322.length());
                            if (i5 != 8) {
                            }
                            this.f[i5].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t98
                                public final /* synthetic */ p b;

                                {
                                    this.b = this;
                                }

                                @Override // android.widget.TextView.OnEditorActionListener
                                public final boolean onEditorAction(TextView textView2, int i152, KeyEvent keyEvent) {
                                    byte b132 = b9;
                                    p pVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (i152 == 6) {
                                                pVar.n.performClick();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (i152 == 6) {
                                                pVar.G0(false);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (i152 != 6) {
                                                if (i152 == 5) {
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
                                            if (i152 == 5) {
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
                                            } else if (i152 == 6) {
                                                pVar.n.performClick();
                                            }
                                            break;
                                        default:
                                            if (i152 == 5) {
                                                int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                while (true) {
                                                    int i16 = intValue3 + 1;
                                                    EditTextBoldCursor[] editTextBoldCursorArr5 = pVar.f;
                                                    if (i16 < editTextBoldCursorArr5.length) {
                                                        intValue3 = i16 == 4 ? intValue3 + 2 : i16;
                                                        if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                            pVar.f[intValue3].requestFocus();
                                                        }
                                                    }
                                                }
                                            } else if (i152 == 6) {
                                                pVar.n.performClick();
                                            }
                                            break;
                                    }
                                    return true;
                                }
                            });
                            if (i5 != b11) {
                            }
                            i5++;
                            b4 = b7;
                            str6 = str3;
                            i8 = i7;
                            b11 = b5;
                            b9 = b6;
                            i11 = 1;
                            i4 = 0;
                        }
                        i7 = i8;
                        EditTextBoldCursor[] editTextBoldCursorArr422 = this.f;
                        if (i5 != b11) {
                        }
                        this.f[i5].setTag(Integer.valueOf(i5));
                        this.f[i5].setTextSize(1, 16.0f);
                        lxb.D(this.f[i5], nwb.H6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor422 = this.f[i5];
                        int i14222 = nwb.G6;
                        lxb.X(editTextBoldCursor422, i14222, getResourceProvider());
                        this.f[i5].setBackgroundDrawable(null);
                        lxb.v(this.f[i5], i14222, getResourceProvider());
                        this.f[i5].setCursorSize(bm.M(20.0f));
                        this.f[i5].setCursorWidth(1.5f);
                        if (i5 == 4) {
                        }
                        if (i5 != b11) {
                        }
                        this.f[i5].setInputType(b9);
                        this.f[i5].setImeOptions(268435461);
                        switch (i5) {
                        }
                        EditTextBoldCursor editTextBoldCursor3222 = this.f[i5];
                        editTextBoldCursor3222.setSelection(editTextBoldCursor3222.length());
                        if (i5 != 8) {
                        }
                        this.f[i5].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t98
                            public final /* synthetic */ p b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i152, KeyEvent keyEvent) {
                                byte b132 = b9;
                                p pVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i152 == 6) {
                                            pVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i152 == 6) {
                                            pVar.G0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i152 != 6) {
                                            if (i152 == 5) {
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
                                        if (i152 == 5) {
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
                                        } else if (i152 == 6) {
                                            pVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i152 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i16 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr5 = pVar.f;
                                                if (i16 < editTextBoldCursorArr5.length) {
                                                    intValue3 = i16 == 4 ? intValue3 + 2 : i16;
                                                    if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                        pVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i152 == 6) {
                                            pVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i5 != b11) {
                        }
                        i5++;
                        b4 = b7;
                        str6 = str3;
                        i8 = i7;
                        b11 = b5;
                        b9 = b6;
                        i11 = 1;
                        i4 = 0;
                    }
                    byte b15 = b11;
                    int i16 = i8;
                    byte b16 = b9;
                    if (this.D0.invoice.name_requested) {
                        i6 = 8;
                        ((ViewGroup) this.f[i16].getParent()).setVisibility(8);
                    } else {
                        i6 = 8;
                    }
                    if (!this.D0.invoice.phone_requested) {
                        ((ViewGroup) this.f[i6].getParent()).setVisibility(i6);
                    }
                    if (!this.D0.invoice.email_requested) {
                        ((ViewGroup) this.f[7].getParent()).setVisibility(i6);
                    }
                    tL_invoice = this.D0.invoice;
                    if (!tL_invoice.phone_requested) {
                        this.f[b15].setImeOptions(268435462);
                    } else if (tL_invoice.email_requested) {
                        this.f[7].setImeOptions(268435462);
                    } else {
                        boolean z5 = tL_invoice.name_requested;
                        EditTextBoldCursor[] editTextBoldCursorArr5 = this.f;
                        if (z5) {
                            editTextBoldCursorArr5[i16].setImeOptions(268435462);
                        } else {
                            editTextBoldCursorArr5[5].setImeOptions(268435462);
                        }
                    }
                    skaVar = this.L[1];
                    if (skaVar == null) {
                        TLRPC.TL_invoice tL_invoice5 = this.D0.invoice;
                        skaVar.setVisibility((tL_invoice5.name_requested || tL_invoice5.phone_requested || tL_invoice5.email_requested) ? 0 : 8);
                    } else {
                        wtb wtbVar = this.N[1];
                        if (wtbVar != null) {
                            TLRPC.TL_invoice tL_invoice6 = this.D0.invoice;
                            wtbVar.setVisibility((tL_invoice6.name_requested || tL_invoice6.phone_requested || tL_invoice6.email_requested) ? 0 : 8);
                        }
                    }
                    zk5 zk5Var = this.J[1];
                    TLRPC.TL_invoice tL_invoice7 = this.D0.invoice;
                    zk5Var.setVisibility((!tL_invoice7.name_requested || tL_invoice7.phone_requested || tL_invoice7.email_requested) ? 0 : 8);
                    if (!this.D0.invoice.shipping_address_requested) {
                        this.J[0].setVisibility(8);
                        this.L[0].setVisibility(8);
                        ((ViewGroup) this.f[0].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[1].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[2].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[b16].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[4].getParent()).setVisibility(8);
                        ((ViewGroup) this.f[5].getParent()).setVisibility(8);
                    }
                    tL_paymentRequestedInfo3 = this.D0.saved_info;
                    if (tL_paymentRequestedInfo3 != null || TextUtils.isEmpty(tL_paymentRequestedInfo3.phone)) {
                        c0(null);
                    } else {
                        c0(this.D0.saved_info.phone);
                    }
                    if (this.f[8].length() == 0) {
                        TLRPC.PaymentForm paymentForm2 = this.D0;
                        if (paymentForm2.invoice.phone_requested && ((tL_paymentRequestedInfo4 = paymentForm2.saved_info) == null || TextUtils.isEmpty(tL_paymentRequestedInfo4.phone))) {
                            try {
                                TelephonyManager telephonyManager = (TelephonyManager) org.telegram.messenger.a.b.getSystemService("phone");
                                if (telephonyManager != null) {
                                    str7 = telephonyManager.getSimCountryIso().toUpperCase();
                                }
                            } catch (Exception e3) {
                                mf4.f(e3);
                            }
                            if (str7 != null && (str2 = (String) hashMap.get(str7)) != null && this.a.indexOf(str2) != -1) {
                                this.f[8].setText((CharSequence) this.b.get(str2));
                            }
                        }
                    }
                }
                e = e2;
                mf4.f(e);
                Collections.sort(this.a, new wa((byte) 9));
                b4 = 10;
                this.f = new EditTextBoldCursor[10];
                i5 = i4;
                while (i5 < b4) {
                }
                byte b152 = b11;
                int i162 = i8;
                byte b162 = b9;
                if (this.D0.invoice.name_requested) {
                }
                if (!this.D0.invoice.phone_requested) {
                }
                if (!this.D0.invoice.email_requested) {
                }
                tL_invoice = this.D0.invoice;
                if (!tL_invoice.phone_requested) {
                }
                skaVar = this.L[1];
                if (skaVar == null) {
                }
                zk5 zk5Var2 = this.J[1];
                TLRPC.TL_invoice tL_invoice72 = this.D0.invoice;
                zk5Var2.setVisibility((!tL_invoice72.name_requested || tL_invoice72.phone_requested || tL_invoice72.email_requested) ? 0 : 8);
                if (!this.D0.invoice.shipping_address_requested) {
                }
                tL_paymentRequestedInfo3 = this.D0.saved_info;
                if (tL_paymentRequestedInfo3 != null) {
                }
                c0(null);
                if (this.f[8].length() == 0) {
                }
            }
        } else {
            int i17 = 3;
            byte b17 = 17;
            int i18 = 2131747085;
            if (b10 == 2) {
                if (this.D0.native_params != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.D0.native_params.data);
                        String optString = jSONObject.optString("google_pay_public_key");
                        if (!TextUtils.isEmpty(optString)) {
                            this.L0 = optString;
                        }
                        this.M0 = jSONObject.optString("acquirer_bank_country");
                        this.N0 = jSONObject.optJSONObject("gpay_parameters");
                    } catch (Exception e4) {
                        mf4.f(e4);
                    }
                }
                if (this.T0 || this.G0 != null) {
                    if (this.L0 != null || this.N0 != null) {
                        k0(context);
                    }
                    b0(context);
                    this.R.addView(this.P, k1f.o(-1, 50));
                    this.A0 = true;
                    N0(true, true);
                    this.r.setVisibility(0);
                    this.n.setEnabled(false);
                    this.n.getContentView().setVisibility(4);
                    bm.u(context, true);
                    oa8 oa8Var = new oa8(this, context);
                    this.x = oa8Var;
                    oa8Var.getSettings().setJavaScriptEnabled(true);
                    this.x.getSettings().setDomStorageEnabled(true);
                    this.x.getSettings().setSupportZoom(true);
                    this.x.getSettings().setBuiltInZoomControls(true);
                    this.x.getSettings().setDisplayZoomControls(false);
                    this.x.getSettings().setUseWideViewPort(true);
                    this.x.getSettings().setMixedContentMode(0);
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                    this.x.addJavascriptInterface(new PaymentFormActivity$TelegramWebviewProxy(this), "TelegramWebviewProxy");
                    this.x.setWebViewClient(new ha8(this, context, (byte) 1));
                    this.R.addView(this.x, k1f.c(-2.0f, -1));
                    this.L[2] = new ska(context, (Object) null);
                    this.R.addView(this.L[2], k1f.o(-1, -2));
                    ktb ktbVar2 = new ktb(context, this.Z0);
                    this.M = ktbVar2;
                    lxb.Q(ktbVar2, nwb.M0(true), lxb.M(nwb.d6), lxb.M(nwb.i6));
                    this.M.f(kh6.L0(2131747088), this.V0, false);
                    this.R.addView(this.M, k1f.o(-1, -2));
                    this.M.setOnClickListener(new u98(this, (byte) 11));
                    this.N[0] = new wtb(context, this.Z0);
                    lxb.Z(this.N[0], context, R.drawable.greydivider_bottom, nwb.b7);
                    Q0();
                    this.R.addView(this.N[0], k1f.o(-1, -2));
                } else {
                    if (this.D0.native_params != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(this.D0.native_params.data);
                            try {
                                this.h0 = jSONObject2.getBoolean("need_country");
                            } catch (Exception unused) {
                                this.h0 = false;
                            }
                            try {
                                this.i0 = jSONObject2.getBoolean("need_zip");
                            } catch (Exception unused2) {
                                this.i0 = false;
                            }
                            try {
                                this.j0 = jSONObject2.getBoolean("need_cardholder_name");
                            } catch (Exception unused3) {
                                this.j0 = false;
                            }
                            if (jSONObject2.has("public_token")) {
                                this.k0 = jSONObject2.getString("public_token");
                            } else {
                                try {
                                    this.k0 = jSONObject2.getString("publishable_key");
                                } catch (Exception unused4) {
                                    this.k0 = "";
                                }
                            }
                            this.l0 = !jSONObject2.optBoolean("google_pay_hidden", false);
                        } catch (Exception e5) {
                            mf4.f(e5);
                        }
                    }
                    if (this.l0 && ((!TextUtils.isEmpty(this.k0) && "stripe".equals(this.D0.native_provider)) || this.N0 != null)) {
                        k0(context);
                    }
                    int i19 = 6;
                    this.f = new EditTextBoldCursor[6];
                    int i20 = 0;
                    while (i20 < i19) {
                        if (i20 == 0) {
                            this.J[0] = new zk5(context, this.Z0);
                            lxb.h(nwb.d6, getResourceProvider(), this.J[0]);
                            this.J[0].setText(kh6.L0(i18));
                            this.R.addView(this.J[0], k1f.o(-1, -2));
                        } else if (i20 == 4) {
                            this.J[1] = new zk5(context, this.Z0);
                            lxb.h(nwb.d6, getResourceProvider(), this.J[1]);
                            this.J[1].setText(kh6.L0(2131747094));
                            this.R.addView(this.J[1], k1f.o(-1, -2));
                        }
                        boolean z6 = (i20 == i17 || i20 == 5 || (i20 == 4 && !this.i0)) ? false : true;
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setClipChildren(false);
                        int i21 = nwb.d6;
                        lxb.h(i21, getResourceProvider(), frameLayout3);
                        this.R.addView(frameLayout3, k1f.o(-1, 50));
                        this.f[i20] = new EditTextBoldCursor(context);
                        this.f[i20].setTag(Integer.valueOf(i20));
                        this.f[i20].setTextSize(1, 16.0f);
                        lxb.D(this.f[i20], nwb.H6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor5 = this.f[i20];
                        int i22 = nwb.G6;
                        lxb.X(editTextBoldCursor5, i22, getResourceProvider());
                        this.f[i20].setBackgroundDrawable(null);
                        lxb.v(this.f[i20], i22, getResourceProvider());
                        this.f[i20].setCursorSize(bm.M(20.0f));
                        this.f[i20].setCursorWidth(1.5f);
                        if (i20 == 3) {
                            this.f[i20].setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
                            this.f[i20].setInputType(dv7.N1);
                            this.f[i20].setTypeface(Typeface.DEFAULT);
                            this.f[i20].setTransformationMethod(PasswordTransformationMethod.getInstance());
                        } else if (i20 == 0) {
                            this.f[i20].setInputType(3);
                        } else if (i20 == 4) {
                            final byte b18 = 1;
                            this.f[i20].setOnTouchListener(new View.OnTouchListener(this) { // from class: v98
                                public final /* synthetic */ p b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view, MotionEvent motionEvent) {
                                    byte b132 = b18;
                                    p pVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (pVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    r03 r03Var = new r03(null, false);
                                                    r03Var.n = true;
                                                    r03Var.r = new w98(pVar, (byte) 4);
                                                    pVar.presentFragment(r03Var);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                        default:
                                            if (pVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    r03 r03Var2 = new r03(null, false);
                                                    r03Var2.n = true;
                                                    r03Var2.r = new w98(pVar, (byte) 2);
                                                    pVar.presentFragment(r03Var2);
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
                            this.f[i20].setInputType(0);
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr6 = this.f;
                            if (i20 == 1) {
                                editTextBoldCursorArr6[i20].setInputType(16386);
                            } else if (i20 == 2) {
                                editTextBoldCursorArr6[i20].setInputType(4097);
                            } else {
                                editTextBoldCursorArr6[i20].setInputType(16385);
                            }
                        }
                        this.f[i20].setImeOptions(268435461);
                        if (i20 == 0) {
                            this.f[i20].setHint(kh6.L0(2131747089));
                        } else if (i20 == 1) {
                            this.f[i20].setHint(kh6.L0(2131747092));
                        } else if (i20 == 2) {
                            this.f[i20].setHint(kh6.L0(2131747090));
                        } else if (i20 == 3) {
                            this.f[i20].setHint(kh6.L0(2131747093));
                        } else if (i20 == 4) {
                            this.f[i20].setHint(kh6.L0(2131747043));
                        } else if (i20 == 5) {
                            this.f[i20].setHint(kh6.L0(2131747033));
                        }
                        if (i20 == 0) {
                            this.f[i20].addTextChangedListener(new pa8(this));
                        } else if (i20 == 1) {
                            this.f[i20].addTextChangedListener(new qa8(this));
                        }
                        this.f[i20].setPadding(0, 0, 0, bm.M(6.0f));
                        this.f[i20].setGravity(kh6.a0 ? 5 : 3);
                        frameLayout3.addView(this.f[i20], k1f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b19 = 4;
                        this.f[i20].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t98
                            public final /* synthetic */ p b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i152, KeyEvent keyEvent) {
                                byte b132 = b19;
                                p pVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i152 == 6) {
                                            pVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i152 == 6) {
                                            pVar.G0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i152 != 6) {
                                            if (i152 == 5) {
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
                                        if (i152 == 5) {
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
                                        } else if (i152 == 6) {
                                            pVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i152 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i163 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = pVar.f;
                                                if (i163 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i163 == 4 ? intValue3 + 2 : i163;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        pVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i152 == 6) {
                                            pVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i20 == 3) {
                            this.L[0] = new ska(context, (Object) null);
                            this.R.addView(this.L[0], k1f.o(-1, -2));
                            i3 = i18;
                        } else if (i20 == 5) {
                            this.L[2] = new ska(context, (Object) null);
                            this.R.addView(this.L[2], k1f.o(-1, -2));
                            ktb ktbVar3 = new ktb(context, this.Z0);
                            this.M = ktbVar3;
                            i3 = i18;
                            lxb.Q(ktbVar3, nwb.M0(true), lxb.M(i21), lxb.M(nwb.i6));
                            this.M.f(kh6.L0(2131747088), this.V0, false);
                            this.R.addView(this.M, k1f.o(-1, -2));
                            this.M.setOnClickListener(new u98(this, (byte) 12));
                            this.N[0] = new wtb(context, this.Z0);
                            lxb.Z(this.N[0], context, R.drawable.greydivider_bottom, nwb.b7);
                            Q0();
                            this.R.addView(this.N[0], k1f.o(-1, -2));
                        } else {
                            i3 = i18;
                            if (i20 == 0) {
                                b0(context);
                                frameLayout3.addView(this.P, k1f.d(-2, -2.0f, (kh6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 4.0f, 0.0f));
                            }
                        }
                        if (z6) {
                            q82 q82Var2 = new q82(context, b17);
                            lxb.h(i21, getResourceProvider(), q82Var2);
                            this.K.add(q82Var2);
                            frameLayout3.addView(q82Var2, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        if ((i20 == 4 && !this.h0) || ((i20 == 5 && !this.i0) || (i20 == 2 && !this.j0))) {
                            frameLayout3.setVisibility(8);
                        }
                        i20++;
                        i18 = i3;
                        i19 = 6;
                        i17 = 3;
                    }
                    if (!this.h0 && !this.i0) {
                        this.J[1].setVisibility(8);
                        this.L[0].setVisibility(8);
                    }
                    boolean z7 = this.i0;
                    EditTextBoldCursor[] editTextBoldCursorArr7 = this.f;
                    if (z7) {
                        editTextBoldCursorArr7[5].setImeOptions(268435462);
                    } else {
                        editTextBoldCursorArr7[3].setImeOptions(268435462);
                    }
                }
            } else if (b10 == 1) {
                ArrayList<TLRPC.TL_shippingOption> arrayList = this.F0.shipping_options;
                int size = arrayList == null ? 0 : arrayList.size();
                this.h = new pa9[size];
                int i23 = 0;
                while (i23 < size) {
                    TLRPC.TL_shippingOption tL_shippingOption = this.F0.shipping_options.get(i23);
                    this.h[i23] = new pa9(context);
                    this.h[i23].setTag(Integer.valueOf(i23));
                    lxb.Q(this.h[i23], nwb.M0(true), lxb.M(nwb.d6), lxb.M(nwb.i6));
                    this.h[i23].c(bh4.y(h0(tL_shippingOption.prices), " - ", tL_shippingOption.title), i23 == 0, i23 != size + (-1));
                    this.h[i23].setOnClickListener(new u98(this, (byte) 13));
                    this.R.addView(this.h[i23]);
                    i23++;
                }
                this.N[0] = new wtb(context, this.Z0);
                lxb.Z(this.N[0], context, R.drawable.greydivider_bottom, nwb.b7);
                this.R.addView(this.N[0], k1f.o(-1, -2));
            } else if (b10 == 3) {
                this.f = new EditTextBoldCursor[2];
                int i24 = 0;
                for (int i25 = 2; i24 < i25; i25 = 2) {
                    if (i24 == 0) {
                        z = false;
                        this.J[0] = new zk5(context, this.Z0);
                        lxb.h(nwb.d6, getResourceProvider(), this.J[0]);
                        this.J[0].setText(kh6.L0(2131747085));
                        this.R.addView(this.J[0], k1f.o(-1, -2));
                    } else {
                        z = false;
                    }
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    frameLayout4.setClipChildren(z);
                    this.R.addView(frameLayout4, k1f.o(-1, 50));
                    int i26 = nwb.d6;
                    lxb.h(i26, getResourceProvider(), frameLayout4);
                    boolean z8 = i24 != 1;
                    if (z8) {
                        if (i24 != 7 || this.D0.invoice.phone_requested) {
                            if (i24 == 6) {
                                TLRPC.TL_invoice tL_invoice8 = this.D0.invoice;
                                if (!tL_invoice8.phone_requested) {
                                }
                            }
                        }
                        z8 = false;
                    }
                    if (z8) {
                        q82 q82Var3 = new q82(context, (byte) 14);
                        lxb.h(i26, getResourceProvider(), q82Var3);
                        this.K.add(q82Var3);
                        frameLayout4.addView(q82Var3, new FrameLayout.LayoutParams(-1, 1, 83));
                    }
                    this.f[i24] = new EditTextBoldCursor(context);
                    this.f[i24].setTag(Integer.valueOf(i24));
                    this.f[i24].setTextSize(1, 16.0f);
                    lxb.D(this.f[i24], nwb.H6, getResourceProvider());
                    EditTextBoldCursor editTextBoldCursor6 = this.f[i24];
                    int i27 = nwb.G6;
                    lxb.X(editTextBoldCursor6, i27, getResourceProvider());
                    this.f[i24].setBackgroundDrawable(null);
                    lxb.v(this.f[i24], i27, getResourceProvider());
                    this.f[i24].setCursorSize(bm.M(20.0f));
                    this.f[i24].setCursorWidth(1.5f);
                    EditTextBoldCursor[] editTextBoldCursorArr8 = this.f;
                    if (i24 == 0) {
                        editTextBoldCursorArr8[i24].setOnTouchListener(new m12((byte) 16));
                        this.f[i24].setInputType(0);
                    } else {
                        editTextBoldCursorArr8[i24].setInputType(dv7.M1);
                        this.f[i24].setTypeface(Typeface.DEFAULT);
                    }
                    this.f[i24].setImeOptions(268435462);
                    if (i24 == 0) {
                        EditTextBoldCursor editTextBoldCursor7 = this.f[i24];
                        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.z0;
                        editTextBoldCursor7.setText(tL_paymentSavedCredentialsCard == null ? "" : tL_paymentSavedCredentialsCard.title);
                    } else if (i24 == 1) {
                        this.f[i24].setHint(kh6.L0(2131748461));
                        this.f[i24].requestFocus();
                    }
                    this.f[i24].setPadding(0, 0, 0, bm.M(6.0f));
                    this.f[i24].setGravity(kh6.a0 ? 5 : 3);
                    frameLayout4.addView(this.f[i24], k1f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    final byte b20 = 0;
                    this.f[i24].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t98
                        public final /* synthetic */ p b;

                        {
                            this.b = this;
                        }

                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView2, int i152, KeyEvent keyEvent) {
                            byte b132 = b20;
                            p pVar = this.b;
                            switch (b132) {
                                case 0:
                                    if (i152 == 6) {
                                        pVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (i152 == 6) {
                                        pVar.G0(false);
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (i152 != 6) {
                                        if (i152 == 5) {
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
                                    if (i152 == 5) {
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
                                    } else if (i152 == 6) {
                                        pVar.n.performClick();
                                    }
                                    break;
                                default:
                                    if (i152 == 5) {
                                        int intValue3 = ((Integer) textView2.getTag()).intValue();
                                        while (true) {
                                            int i163 = intValue3 + 1;
                                            EditTextBoldCursor[] editTextBoldCursorArr52 = pVar.f;
                                            if (i163 < editTextBoldCursorArr52.length) {
                                                intValue3 = i163 == 4 ? intValue3 + 2 : i163;
                                                if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                    pVar.f[intValue3].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i152 == 6) {
                                        pVar.n.performClick();
                                    }
                                    break;
                            }
                            return true;
                        }
                    });
                    if (i24 == 1) {
                        this.N[0] = new wtb(context, this.Z0);
                        wtb wtbVar2 = this.N[0];
                        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard2 = this.z0;
                        wtbVar2.setText(kh6.Y(2131747072, "PaymentConfirmationMessage", tL_paymentSavedCredentialsCard2 == null ? "" : tL_paymentSavedCredentialsCard2.title));
                        wtb wtbVar3 = this.N[0];
                        int i28 = nwb.b7;
                        lxb.Z(wtbVar3, context, R.drawable.greydivider, i28);
                        this.R.addView(this.N[0], k1f.o(-1, -2));
                        this.O[0] = new evb(context, this.Z0);
                        lxb.Q(this.O[0], nwb.M0(true), lxb.M(i26), lxb.M(nwb.i6));
                        this.O[0].b(kh6.L0(2131747071), false);
                        this.R.addView(this.O[0], k1f.o(-1, -2));
                        this.O[0].setOnClickListener(new u98(this, b20));
                        this.N[1] = new wtb(context, this.Z0);
                        lxb.Z(this.N[1], context, R.drawable.greydivider_bottom, i28);
                        this.R.addView(this.N[1], k1f.o(-1, -2));
                    }
                    i24++;
                }
            } else if (b10 == 4 || b10 == 5) {
                va8 va8Var = new va8(context);
                this.Y = va8Var;
                lxb.h(nwb.d6, getResourceProvider(), va8Var);
                pa7 pa7Var = this.O0;
                if (pa7Var != null) {
                    this.Y.b((TLRPC.TL_messageMediaInvoice) pa7Var.k.media, this.q0);
                } else {
                    TLRPC.PaymentReceipt paymentReceipt = this.E0;
                    if (paymentReceipt != null) {
                        this.Y.c(paymentReceipt, this.q0);
                    } else if (this.P0 != null || this.c1 != null) {
                        va8 va8Var2 = this.Y;
                        TLRPC.PaymentForm paymentForm3 = this.D0;
                        va8Var2.a(paymentForm3.title, paymentForm3.description, paymentForm3.photo, this.q0, paymentForm3);
                    }
                }
                this.R.addView(this.Y, k1f.o(-1, -2));
                this.L[0] = new ska(context, (Object) null);
                this.R.addView(this.L[0], k1f.o(-1, -2));
                ArrayList arrayList2 = new ArrayList(this.D0.invoice.prices);
                this.u0 = arrayList2;
                TLRPC.TL_shippingOption tL_shippingOption2 = this.H0;
                if (tL_shippingOption2 != null) {
                    arrayList2.addAll(tL_shippingOption2.prices);
                }
                this.S0 = new String[1];
                for (int i29 = 0; i29 < this.u0.size(); i29++) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = (TLRPC.TL_labeledPrice) this.u0.get(i29);
                    iub iubVar = new iub(context);
                    lxb.h(nwb.d6, getResourceProvider(), iubVar);
                    iubVar.a(tL_labeledPrice.label, kh6.D0().p(tL_labeledPrice.amount, this.D0.invoice.currency), false);
                    this.R.addView(iubVar);
                }
                if (this.v0 == 5 && this.I0 != null) {
                    iub iubVar2 = new iub(context);
                    lxb.h(nwb.d6, getResourceProvider(), iubVar2);
                    iubVar2.a(kh6.L0(2131747023), kh6.D0().p(this.I0.longValue(), this.D0.invoice.currency), false);
                    this.R.addView(iubVar2);
                }
                iub iubVar3 = new iub(context);
                this.S = iubVar3;
                int i30 = nwb.d6;
                lxb.h(i30, getResourceProvider(), iubVar3);
                this.S0[0] = h0(this.u0);
                this.S.a(kh6.L0(2131747019), this.S0[0], true);
                float f = 14.0f;
                if (this.v0 != 4 || (this.D0.invoice.flags & 256) == 0) {
                    i = -2;
                    b = 5;
                } else {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.setClipChildren(false);
                    lxb.h(i30, getResourceProvider(), frameLayout5);
                    this.R.addView(frameLayout5, k1f.o(-1, this.D0.invoice.suggested_tip_amounts.isEmpty() ? 40 : 78));
                    frameLayout5.setOnClickListener(new u98(this, (byte) 1));
                    iub iubVar4 = new iub(context);
                    lxb.h(i30, getResourceProvider(), iubVar4);
                    iubVar4.a(kh6.L0(2131747022), "", false);
                    frameLayout5.addView(iubVar4);
                    this.f = new EditTextBoldCursor[]{new EditTextBoldCursor(context)};
                    this.f[0].setTag(0);
                    this.f[0].setTextSize(1, 16.0f);
                    EditTextBoldCursor editTextBoldCursor8 = this.f[0];
                    int i31 = nwb.z6;
                    lxb.D(editTextBoldCursor8, i31, getResourceProvider());
                    lxb.X(this.f[0], i31, getResourceProvider());
                    this.f[0].setBackgroundDrawable(null);
                    lxb.v(this.f[0], nwb.G6, getResourceProvider());
                    this.f[0].setCursorSize(bm.M(20.0f));
                    this.f[0].setCursorWidth(1.5f);
                    this.f[0].setInputType(3);
                    this.f[0].setImeOptions(268435462);
                    this.f[0].setHint(kh6.D0().p(0L, this.D0.invoice.currency));
                    this.f[0].setPadding(0, 0, 0, bm.M(6.0f));
                    this.f[0].setGravity(kh6.a0 ? 3 : 5);
                    frameLayout5.addView(this.f[0], k1f.d(-1, -2.0f, 51, 21.0f, 9.0f, 21.0f, 1.0f));
                    this.f[0].addTextChangedListener(new z98(this));
                    this.f[0].setOnEditorActionListener(new gi((byte) 4));
                    this.f[0].requestFocus();
                    if (!this.D0.invoice.suggested_tip_amounts.isEmpty()) {
                        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                        horizontalScrollView.setHorizontalScrollBarEnabled(false);
                        horizontalScrollView.setVerticalScrollBarEnabled(false);
                        horizontalScrollView.setClipToPadding(false);
                        horizontalScrollView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                        horizontalScrollView.setFillViewport(true);
                        frameLayout5.addView(horizontalScrollView, k1f.d(-1, 30.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[1];
                        int size2 = this.D0.invoice.suggested_tip_amounts.size();
                        aa8 aa8Var = new aa8(context, size2, iArr, iArr2);
                        this.t0 = aa8Var;
                        aa8Var.setOrientation(0);
                        horizontalScrollView.addView(this.t0, k1f.x(-1, 30, 51));
                        int themedColor = getThemedColor(nwb.Ti);
                        int i32 = 0;
                        while (i32 < size2) {
                            boolean z9 = kh6.a0;
                            TLRPC.PaymentForm paymentForm4 = this.D0;
                            long longValue = z9 ? paymentForm4.invoice.suggested_tip_amounts.get((size2 - i32) - 1).longValue() : paymentForm4.invoice.suggested_tip_amounts.get(i32).longValue();
                            String p = kh6.D0().p(longValue, this.D0.invoice.currency);
                            TextView textView2 = new TextView(context);
                            textView2.setTextSize(1, f);
                            textView2.setTypeface(bm.o());
                            textView2.setLines(1);
                            textView2.setTag(Long.valueOf(longValue));
                            textView2.setMaxLines(1);
                            textView2.setText(p);
                            textView2.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
                            lxb.X(textView2, nwb.Z8, getResourceProvider());
                            textView2.setBackground(nwb.b0(bm.M(15.0f), themedColor & 536870911));
                            textView2.setSingleLine(true);
                            textView2.setGravity(b17);
                            this.t0.addView(textView2, k1f.t(-2, -1, 19, 0, 0, i32 != size2 + (-1) ? 9 : 0, 0));
                            textView2.setOnClickListener(new xg(this, textView2, longValue, (byte) 5));
                            int M = bm.M(30.0f) + ((int) Math.ceil(textView2.getPaint().measureText(p)));
                            textView2.setTag(R.id.width_tag, Integer.valueOf(M));
                            iArr[0] = Math.max(iArr[0], M);
                            iArr2[0] = iArr2[0] + M;
                            i32++;
                            i10 = -2;
                            b17 = 17;
                            f = 14.0f;
                        }
                    }
                    i = i10;
                    b = 5;
                }
                this.R.addView(this.S);
                this.L[2] = new ska(context, (Object) null);
                lxb.Z(this.L[2], context, R.drawable.greydivider_bottom, nwb.b7);
                this.R.addView(this.L[2], k1f.o(-1, i));
                this.Z[0] = new ba8(context);
                lxb.Q(this.Z[0], nwb.M0(true), lxb.M(nwb.d6), lxb.M(nwb.i6));
                rtb rtbVar = this.Z[0];
                String str11 = this.y0;
                rtbVar.b(R.drawable.msg_payment_card, (str11 == null || str11.length() <= 1) ? this.y0 : this.y0.substring(0, 1).toUpperCase() + this.y0.substring(1), kh6.L0(2131747080), true);
                if (this.W0 || this.X0) {
                    String str12 = this.y0;
                    i2 = (str12 == null || str12.length() <= 1) ? 8 : 0;
                } else {
                    i2 = 0;
                }
                this.Z[0].setVisibility(i2);
                this.R.addView(this.Z[0]);
                if (this.v0 == 4) {
                    this.Z[0].setOnClickListener(new u98(this, (byte) 2));
                }
                TLRPC.User user3 = null;
                for (int i33 = 0; i33 < this.D0.users.size(); i33++) {
                    TLRPC.User user4 = this.D0.users.get(i33);
                    if (user4.id == this.D0.provider_id) {
                        user3 = user4;
                    }
                }
                char c2 = 1;
                this.Z[1] = new rtb(context);
                rtb rtbVar2 = this.Z[1];
                pg0 M0 = nwb.M0(true);
                int i34 = nwb.d6;
                hxb M2 = lxb.M(i34);
                int i35 = nwb.i6;
                lxb.Q(rtbVar2, M0, M2, lxb.M(i35));
                if (user3 != null) {
                    rtb rtbVar3 = this.Z[1];
                    str = sx2.n(user3.first_name, user3.last_name);
                    String L0 = kh6.L0(2131747075);
                    TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo = this.J0;
                    rtbVar3.b(R.drawable.msg_payment_provider, str, L0, ((tL_payments_validateRequestedInfo == null || (tL_payments_validateRequestedInfo.info.shipping_address == null && this.H0 == null)) && ((tL_paymentRequestedInfo2 = this.D0.saved_info) == null || tL_paymentRequestedInfo2.shipping_address == null)) ? false : true);
                    c2 = 1;
                    this.R.addView(this.Z[1]);
                } else {
                    str = "";
                }
                this.Z[c2].setVisibility(user3 != null ? i2 : 8);
                TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo2 = this.J0;
                if (tL_payments_validateRequestedInfo2 == null) {
                    if (this.W0) {
                        TLRPC.PaymentForm paymentForm5 = this.D0;
                        if (paymentForm5 != null) {
                            tL_paymentRequestedInfo = paymentForm5.saved_info;
                        }
                    }
                    if (this.v0 == 4) {
                        this.G = !this.W0;
                        if (this.c1 instanceof TLRPC.TL_inputInvoiceStars) {
                            this.G = true;
                        }
                        this.X = new ra8(this, context);
                        View view = new View(context);
                        lxb.R(view, nwb.f0(getThemedColor(i35), 2, -1), null, lxb.M(i35), this.Z0);
                        this.X.addView(view, k1f.c(-1.0f, -1));
                        frameLayout2.addView(this.X, k1f.e(-1, 48, 80));
                        this.X.setOnClickListener(new ix5(this, str, (byte) 19));
                        TextView textView3 = new TextView(context);
                        this.V = textView3;
                        int i36 = nwb.Ui;
                        lxb.X(textView3, i36, getResourceProvider());
                        this.V.setText(kh6.Z(2131747077, this.S0[0]));
                        this.V.setTextSize(1, 14.0f);
                        this.V.setGravity(17);
                        this.V.setTypeface(bm.o());
                        this.X.addView(this.V, k1f.c(-1.0f, -1));
                        dz2 dz2Var2 = new dz2(context, 0);
                        this.s = dz2Var2;
                        dz2Var2.setVisibility(4);
                        int themedColor2 = getThemedColor(i36);
                        this.s.a(805306367 & themedColor2, themedColor2);
                        this.X.addView(this.s, k1f.c(-1.0f, -1));
                        this.X.a(this.G, false);
                        this.V.setAlpha(!this.G ? 0.8f : 1.0f);
                        this.n.setEnabled(false);
                        this.n.getContentView().setVisibility(4);
                        bm.u(context, true);
                        try {
                            ga8 ga8Var = new ga8(context);
                            this.x = ga8Var;
                            ga8Var.setBackgroundColor(-1);
                            this.x.getSettings().setJavaScriptEnabled(true);
                            this.x.getSettings().setDomStorageEnabled(true);
                            this.x.getSettings().setSupportZoom(true);
                            this.x.getSettings().setBuiltInZoomControls(true);
                            this.x.getSettings().setDisplayZoomControls(false);
                            this.x.getSettings().setUseWideViewPort(true);
                            this.x.getSettings().setMixedContentMode(0);
                            CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                            this.x.setWebViewClient(new ha8(this, context, (byte) 0));
                        } catch (Exception e6) {
                            mf4.f(e6);
                        }
                        this.W = null;
                        if (this.D0.invoice.terms_url != null) {
                            fe9 fe9Var = new fe9(context, getResourceProvider());
                            this.W = fe9Var;
                            fe9Var.setChecked(this.G);
                            if (TextUtils.isEmpty(this.q0)) {
                                String L02 = kh6.L0(2131747082);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L02);
                                int indexOf = L02.indexOf(42);
                                int lastIndexOf = L02.lastIndexOf(42);
                                spannableStringBuilder = spannableStringBuilder2;
                                spannableStringBuilder = spannableStringBuilder2;
                                if (indexOf != -1 && lastIndexOf != -1) {
                                    SpannableString spannableString = new SpannableString(L02.substring(indexOf + 1, lastIndexOf));
                                    spannableString.setSpan(new wgc(this.D0.invoice.terms_url), 0, spannableString.length(), 33);
                                    int i37 = lastIndexOf + 1;
                                    spannableStringBuilder2.replace(indexOf, i37, (CharSequence) spannableString);
                                    L02.substring(0, indexOf);
                                    spannableString.toString();
                                    L02.substring(i37);
                                    spannableStringBuilder = spannableStringBuilder2;
                                }
                            } else {
                                String L03 = kh6.L0(2131747083);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L03);
                                int indexOf2 = L03.indexOf(42);
                                int lastIndexOf2 = L03.lastIndexOf(42);
                                if (indexOf2 != -1 && lastIndexOf2 != -1) {
                                    SpannableString spannableString2 = new SpannableString(L03.substring(indexOf2 + 1, lastIndexOf2));
                                    spannableString2.setSpan(new wgc(this.D0.invoice.terms_url), 0, spannableString2.length(), 33);
                                    int i38 = lastIndexOf2 + 1;
                                    spannableStringBuilder3.replace(indexOf2, i38, (CharSequence) spannableString2);
                                    L03 = L03.substring(0, indexOf2) + ((Object) spannableString2) + L03.substring(i38);
                                }
                                int indexOf3 = L03.indexOf("%1$s");
                                spannableStringBuilder = spannableStringBuilder3;
                                if (indexOf3 != -1) {
                                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 4, (CharSequence) this.q0);
                                    spannableStringBuilder3.setSpan(new pgc(bm.o()), indexOf3, this.q0.length() + indexOf3, 33);
                                    spannableStringBuilder = spannableStringBuilder3;
                                }
                            }
                            this.W.setText(spannableStringBuilder);
                            fe9 fe9Var2 = this.W;
                            int i39 = nwb.d6;
                            int themedColor3 = getThemedColor(i39);
                            int i40 = nwb.i6;
                            lxb.R(fe9Var2, nwb.g0(themedColor3, getThemedColor(i40)), lxb.M(i39), lxb.M(i40), getResourceProvider());
                            this.W.setOnClickListener(new u98(this, (byte) 7));
                            frameLayout2.addView(this.W, k1f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 48.0f));
                        }
                        WebView webView = this.x;
                        if (webView != null) {
                            frameLayout2.addView(webView, k1f.c(-1.0f, -1));
                            this.x.setVisibility(8);
                        }
                    }
                    this.L[1] = new ska(context, (Object) null);
                    lxb.Z(this.L[1], context, R.drawable.greydivider_bottom, nwb.b7);
                    if (i2 == 0 && this.v0 == 4 && this.J0 == null && ((paymentForm = this.D0) == null || paymentForm.saved_info == null)) {
                        c = 1;
                        this.L[1].setVisibility(i2);
                    } else {
                        c = 1;
                    }
                    this.R.addView(this.L[c], k1f.o(-1, i));
                } else {
                    tL_paymentRequestedInfo = tL_payments_validateRequestedInfo2.info;
                }
                this.Z[2] = new rtb(context);
                this.Z[2].setVisibility(8);
                this.R.addView(this.Z[2]);
                if (tL_paymentRequestedInfo.shipping_address != null) {
                    this.Z[2].setVisibility(0);
                    byte b21 = this.v0;
                    rtb[] rtbVarArr = this.Z;
                    if (b21 == 4) {
                        lxb.Q(rtbVarArr[2], nwb.M0(true), lxb.M(i34), lxb.M(i35));
                        b2 = 3;
                        this.Z[2].setOnClickListener(new u98(this, b2));
                    } else {
                        b2 = 3;
                        lxb.h(i34, getResourceProvider(), rtbVarArr[2]);
                    }
                } else {
                    b2 = 3;
                }
                this.Z[b2] = new rtb(context);
                this.Z[b2].setVisibility(8);
                this.R.addView(this.Z[b2]);
                if (tL_paymentRequestedInfo.name != null) {
                    this.Z[b2].setVisibility(0);
                    byte b22 = this.v0;
                    rtb[] rtbVarArr2 = this.Z;
                    b3 = 4;
                    if (b22 == 4) {
                        lxb.Q(rtbVarArr2[b2], nwb.M0(true), lxb.M(i34), lxb.M(i35));
                        this.Z[b2].setOnClickListener(new u98(this, b3));
                    } else {
                        lxb.h(i34, getResourceProvider(), rtbVarArr2[b2]);
                    }
                } else {
                    b3 = 4;
                }
                this.Z[b3] = new rtb(context);
                this.Z[b3].setVisibility(8);
                this.R.addView(this.Z[b3]);
                if (tL_paymentRequestedInfo.phone != null) {
                    this.Z[b3].setVisibility(0);
                    byte b23 = this.v0;
                    rtb[] rtbVarArr3 = this.Z;
                    if (b23 == b3) {
                        lxb.Q(rtbVarArr3[b3], nwb.M0(true), lxb.M(i34), lxb.M(i35));
                        this.Z[b3].setOnClickListener(new u98(this, b));
                    } else {
                        lxb.h(i34, getResourceProvider(), rtbVarArr3[b3]);
                    }
                }
                this.Z[b] = new rtb(context);
                this.Z[b].setVisibility(8);
                this.R.addView(this.Z[b]);
                if (tL_paymentRequestedInfo.email != null) {
                    this.Z[b].setVisibility(0);
                    byte b24 = this.v0;
                    rtb[] rtbVarArr4 = this.Z;
                    if (b24 == 4) {
                        lxb.Q(rtbVarArr4[b], nwb.M0(true), lxb.M(i34), lxb.M(i35));
                        this.Z[b].setOnClickListener(new u98(this, (byte) 6));
                    } else {
                        lxb.h(i34, getResourceProvider(), rtbVarArr4[b]);
                    }
                }
                if (this.H0 != null) {
                    this.Z[6] = new rtb(context);
                    lxb.h(i34, getResourceProvider(), this.Z[6]);
                    this.Z[6].b(R.drawable.msg_payment_delivery, this.H0.title, kh6.L0(2131747074), false);
                    this.R.addView(this.Z[6]);
                }
                H0(tL_paymentRequestedInfo);
                if (this.v0 == 4) {
                }
                this.L[1] = new ska(context, (Object) null);
                lxb.Z(this.L[1], context, R.drawable.greydivider_bottom, nwb.b7);
                if (i2 == 0) {
                }
                c = 1;
                this.R.addView(this.L[c], k1f.o(-1, i));
            } else if (b10 == 6) {
                zw3 zw3Var = new zw3(context);
                this.T = zw3Var;
                zw3Var.a(kh6.L0(2131747113));
                zw3 zw3Var2 = this.T;
                int i41 = nwb.d6;
                lxb.h(i41, getResourceProvider(), zw3Var2);
                EditTextBoldCursor textView4 = this.T.getTextView();
                textView4.setInputType(3);
                textView4.setImeOptions(6);
                final byte b25 = 1;
                textView4.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t98
                    public final /* synthetic */ p b;

                    {
                        this.b = this;
                    }

                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView22, int i152, KeyEvent keyEvent) {
                        byte b132 = b25;
                        p pVar = this.b;
                        switch (b132) {
                            case 0:
                                if (i152 == 6) {
                                    pVar.n.performClick();
                                    break;
                                }
                                break;
                            case 1:
                                if (i152 == 6) {
                                    pVar.G0(false);
                                    break;
                                }
                                break;
                            case 2:
                                if (i152 != 6) {
                                    if (i152 == 5) {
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
                                if (i152 == 5) {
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
                                } else if (i152 == 6) {
                                    pVar.n.performClick();
                                }
                                break;
                            default:
                                if (i152 == 5) {
                                    int intValue3 = ((Integer) textView22.getTag()).intValue();
                                    while (true) {
                                        int i163 = intValue3 + 1;
                                        EditTextBoldCursor[] editTextBoldCursorArr52 = pVar.f;
                                        if (i163 < editTextBoldCursorArr52.length) {
                                            intValue3 = i163 == 4 ? intValue3 + 2 : i163;
                                            if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                pVar.f[intValue3].requestFocus();
                                            }
                                        }
                                    }
                                } else if (i152 == 6) {
                                    pVar.n.performClick();
                                }
                                break;
                        }
                        return true;
                    }
                });
                textView4.addTextChangedListener(new ja8(this, (byte) 0));
                this.R.addView(this.T, k1f.o(-1, -2));
                this.N[2] = new wtb(context, this.Z0);
                lxb.Z(this.N[2], context, R.drawable.greydivider, nwb.b7);
                this.R.addView(this.N[2], k1f.o(-1, -2));
                this.O[1] = new evb(context, this.Z0);
                evb evbVar = this.O[1];
                pg0 M02 = nwb.M0(true);
                hxb M3 = lxb.M(i41);
                int i42 = nwb.i6;
                lxb.Q(evbVar, M02, M3, lxb.M(i42));
                evb evbVar2 = this.O[1];
                int i43 = nwb.G6;
                evbVar2.setTag(Integer.valueOf(i43));
                lxb.X(this.O[1].getTextView(), i43, getResourceProvider());
                this.O[1].b(kh6.L0(2131745784), true);
                this.R.addView(this.O[1], k1f.o(-1, -2));
                this.O[1].setOnClickListener(new u98(this, (byte) 8));
                this.O[0] = new evb(context, this.Z0);
                lxb.Q(this.O[0], nwb.M0(true), lxb.M(i41), lxb.M(i42));
                evb evbVar3 = this.O[0];
                int i44 = nwb.p7;
                evbVar3.setTag(Integer.valueOf(i44));
                lxb.X(this.O[0].getTextView(), i44, getResourceProvider());
                this.O[0].b(kh6.L0(2131754944), false);
                this.R.addView(this.O[0], k1f.o(-1, -2));
                this.O[0].setOnClickListener(new u98(this, b11));
                this.f = new EditTextBoldCursor[3];
                int i45 = 0;
                for (int i46 = 3; i45 < i46; i46 = 3) {
                    if (i45 == 0) {
                        this.J[0] = new zk5(context, this.Z0);
                        lxb.h(nwb.d6, getResourceProvider(), this.J[0]);
                        this.J[0].setText(kh6.L0(2131747052));
                        this.R.addView(this.J[0], k1f.o(-1, -2));
                    } else if (i45 == 2) {
                        this.J[1] = new zk5(context, this.Z0);
                        lxb.h(nwb.d6, getResourceProvider(), this.J[1]);
                        this.J[1].setText(kh6.L0(2131747056));
                        this.R.addView(this.J[1], k1f.o(-1, -2));
                    }
                    FrameLayout frameLayout6 = new FrameLayout(context);
                    frameLayout6.setClipChildren(false);
                    this.R.addView(frameLayout6, k1f.o(-1, 50));
                    int i47 = nwb.d6;
                    lxb.h(i47, getResourceProvider(), frameLayout6);
                    if (i45 == 0) {
                        q82 q82Var4 = new q82(context, (byte) 15);
                        lxb.h(i47, getResourceProvider(), q82Var4);
                        this.K.add(q82Var4);
                        frameLayout6.addView(q82Var4, new FrameLayout.LayoutParams(-1, 1, 83));
                    }
                    this.f[i45] = new EditTextBoldCursor(context);
                    this.f[i45].setTag(Integer.valueOf(i45));
                    this.f[i45].setTextSize(1, 16.0f);
                    lxb.D(this.f[i45], nwb.H6, getResourceProvider());
                    EditTextBoldCursor editTextBoldCursor9 = this.f[i45];
                    int i48 = nwb.G6;
                    lxb.X(editTextBoldCursor9, i48, getResourceProvider());
                    this.f[i45].setBackgroundDrawable(null);
                    lxb.v(this.f[i45], i48, getResourceProvider());
                    this.f[i45].setCursorSize(bm.M(20.0f));
                    this.f[i45].setCursorWidth(1.5f);
                    if (i45 == 0 || i45 == 1) {
                        this.f[i45].setInputType(dv7.M1);
                        this.f[i45].setTypeface(Typeface.DEFAULT);
                        this.f[i45].setImeOptions(268435461);
                    } else {
                        this.f[i45].setInputType(33);
                        this.f[i45].setImeOptions(268435462);
                    }
                    if (i45 == 0) {
                        this.f[i45].setHint(kh6.L0(2131747055));
                        this.f[i45].requestFocus();
                    } else if (i45 == 1) {
                        this.f[i45].setHint(kh6.L0(2131747053));
                    } else if (i45 == 2) {
                        this.f[i45].setHint(kh6.L0(2131747058));
                    }
                    this.f[i45].setPadding(0, 0, 0, bm.M(6.0f));
                    this.f[i45].setGravity(kh6.a0 ? 5 : 3);
                    frameLayout6.addView(this.f[i45], k1f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    final byte b26 = 2;
                    this.f[i45].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t98
                        public final /* synthetic */ p b;

                        {
                            this.b = this;
                        }

                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView22, int i152, KeyEvent keyEvent) {
                            byte b132 = b26;
                            p pVar = this.b;
                            switch (b132) {
                                case 0:
                                    if (i152 == 6) {
                                        pVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (i152 == 6) {
                                        pVar.G0(false);
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (i152 != 6) {
                                        if (i152 == 5) {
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
                                    if (i152 == 5) {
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
                                    } else if (i152 == 6) {
                                        pVar.n.performClick();
                                    }
                                    break;
                                default:
                                    if (i152 == 5) {
                                        int intValue3 = ((Integer) textView22.getTag()).intValue();
                                        while (true) {
                                            int i163 = intValue3 + 1;
                                            EditTextBoldCursor[] editTextBoldCursorArr52 = pVar.f;
                                            if (i163 < editTextBoldCursorArr52.length) {
                                                intValue3 = i163 == 4 ? intValue3 + 2 : i163;
                                                if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                    pVar.f[intValue3].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i152 == 6) {
                                        pVar.n.performClick();
                                    }
                                    break;
                            }
                            return true;
                        }
                    });
                    if (i45 == 1) {
                        this.N[0] = new wtb(context, this.Z0);
                        this.N[0].setText(kh6.L0(2131747054));
                        lxb.Z(this.N[0], context, R.drawable.greydivider, nwb.b7);
                        this.R.addView(this.N[0], k1f.o(-1, -2));
                    } else if (i45 == 2) {
                        this.N[1] = new wtb(context, this.Z0);
                        this.N[1].setText(kh6.L0(2131747057));
                        lxb.Z(this.N[1], context, R.drawable.greydivider_bottom, nwb.b7);
                        this.R.addView(this.N[1], k1f.o(-1, -2));
                    }
                    i45++;
                }
                P0();
            }
        }
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.r0) {
            TLRPC.PaymentForm paymentForm = this.D0;
            paymentForm.password_missing = false;
            paymentForm.can_save_credentials = true;
            Q0();
            return;
        }
        if (i == dv7.t0) {
            TLRPC.PaymentForm paymentForm2 = this.D0;
            paymentForm2.password_missing = true;
            paymentForm2.can_save_credentials = false;
            Q0();
            return;
        }
        if (i == dv7.c1) {
            this.b1 = true;
            removeSelfFromStack();
        }
    }

    public final long e0() {
        TLRPC.InputInvoice inputInvoice = this.c1;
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

    public final long f0() {
        TLRPC.InputPeer inputPeer;
        TLRPC.InputInvoice inputInvoice = this.c1;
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
        return gi3.m(inputPeer);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String g0(ArrayList arrayList) {
        String str;
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((TLRPC.TL_labeledPrice) arrayList.get(i)).amount;
        }
        kh6.D0();
        String upperCase = this.D0.invoice.currency.toUpperCase();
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
    public final iwb getResourceProvider() {
        return this.Z0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new nxb(this.F, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s8));
        arrayList.add(new nxb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.C8));
        arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new nxb((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
                i++;
            }
        } else {
            arrayList.add(new nxb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G6));
            arrayList.add(new nxb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.H6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            zk5[] zk5VarArr = this.J;
            if (i3 >= zk5VarArr.length) {
                break;
            }
            arrayList.add(new nxb(zk5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
            i3++;
        }
        for (int i4 = 0; i4 < this.L.length; i4++) {
        }
        for (int i5 = 0; i5 < this.N.length; i5++) {
        }
        int i6 = 0;
        while (true) {
            ArrayList arrayList2 = this.K;
            if (i6 >= arrayList2.size()) {
                break;
            }
            arrayList.add(new nxb((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new nxb(this.M, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        arrayList.add(new nxb(this.M, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.N6));
        for (int i8 = 0; i8 < this.O.length; i8++) {
        }
        arrayList.add(new nxb(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.s6));
        while (true) {
            rtb[] rtbVarArr = this.Z;
            if (i7 >= rtbVarArr.length) {
                arrayList.add(new nxb(this.X, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
                arrayList.add(new nxb(this.X, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.i6));
                return arrayList;
            }
            arrayList.add(new nxb(rtbVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.d6));
            i7++;
        }
    }

    public final String h0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((TLRPC.TL_labeledPrice) arrayList.get(i)).amount;
        }
        Long l = this.I0;
        if (l != null) {
            j += l.longValue();
        }
        return kh6.D0().p(j, this.D0.invoice.currency);
    }

    public final void i0() {
        int i;
        int i2;
        boolean z;
        byte b = this.v0;
        byte b2 = 3;
        byte b3 = 2;
        if (b == 0) {
            ta8 ta8Var = this.U;
            if (ta8Var != null) {
                ta8Var.d(this.J0);
                finishFragment();
                return;
            }
            if (this.D0.invoice.flexible) {
                i = 1;
            } else if (this.z0 == null && this.x0 == null) {
                i = 2;
            } else {
                if (njc.h(this.currentAccount).y != null && njc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                    njc.h(this.currentAccount).y = null;
                    njc.h(this.currentAccount).u(false);
                }
                i = njc.h(this.currentAccount).y != null ? 4 : 3;
            }
            if (i == 2 && this.z0 == null && this.x0 == null && !this.D0.additional_methods.isEmpty()) {
                M0(new s98(this, b3));
                return;
            }
            p pVar = new p(this.c1, this.D0, this.O0, this.P0, i, this.F0, null, null, this.x0, this.y0, this.J0, this.V0, this.K0, this.s0, this.X0);
            pVar.d1 = this.d1;
            pVar.e1 = this.e1;
            presentFragment(pVar, this.T0);
            return;
        }
        if (b == 1) {
            if (this.x0 == null && this.y0 == null) {
                if (this.z0 != null) {
                    if (njc.h(this.currentAccount).y != null && njc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        njc.h(this.currentAccount).y = null;
                        njc.h(this.currentAccount).u(false);
                    }
                    if (njc.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.y0 == null && this.z0 == null && this.x0 == null && !this.D0.additional_methods.isEmpty()) {
                    M0(new s98(this, b3));
                    return;
                }
                p pVar2 = new p(this.c1, this.D0, this.O0, this.P0, i2, this.F0, this.H0, this.I0, this.x0, this.y0, this.J0, this.V0, this.K0, this.s0, this.X0);
                pVar2.d1 = this.d1;
                pVar2.e1 = this.e1;
                presentFragment(pVar2, this.T0);
                return;
            }
            i2 = 4;
            if (i2 != 2) {
            }
            p pVar22 = new p(this.c1, this.D0, this.O0, this.P0, i2, this.F0, this.H0, this.I0, this.x0, this.y0, this.J0, this.V0, this.K0, this.s0, this.X0);
            pVar22.d1 = this.d1;
            pVar22.e1 = this.e1;
            presentFragment(pVar22, this.T0);
            return;
        }
        if (b == 2) {
            TLRPC.PaymentForm paymentForm = this.D0;
            if (paymentForm.password_missing && (z = this.V0)) {
                p pVar3 = new p(this.c1, paymentForm, this.O0, this.P0, 6, this.F0, this.H0, this.I0, this.x0, this.y0, this.J0, z, this.K0, this.s0, this.X0);
                this.g0 = pVar3;
                pVar3.d1 = this.d1;
                pVar3.e1 = this.e1;
                pVar3.I0(this.b0);
                p pVar4 = this.g0;
                pVar4.U = new la8(this);
                presentFragment(pVar4, this.T0);
                return;
            }
            ta8 ta8Var2 = this.U;
            if (ta8Var2 != null) {
                ta8Var2.c(this.x0, this.y0, this.V0, this.K0, null);
                finishFragment();
                return;
            } else {
                p pVar5 = new p(this.c1, paymentForm, this.O0, this.P0, 4, this.F0, this.H0, this.I0, this.x0, this.y0, this.J0, this.V0, this.K0, this.s0, this.X0);
                pVar5.d1 = this.d1;
                pVar5.e1 = this.e1;
                presentFragment(pVar5, this.T0);
                return;
            }
        }
        if (b == 3) {
            p pVar6 = new p(this.c1, this.D0, this.O0, this.P0, this.w0 ? 4 : 2, this.F0, this.H0, this.I0, this.x0, this.y0, this.J0, this.V0, this.K0, this.s0, this.X0);
            pVar6.d1 = this.d1;
            pVar6.e1 = this.e1;
            presentFragment(pVar6, true);
            return;
        }
        if (b != 4) {
            if (b == 6) {
                if (this.U.c(this.x0, this.y0, this.V0, this.K0, this.z0)) {
                    finishFragment();
                    return;
                }
                p pVar7 = new p(this.c1, this.D0, this.O0, this.P0, 4, this.F0, this.H0, this.I0, this.x0, this.y0, this.J0, this.V0, this.K0, this.s0, false);
                pVar7.d1 = this.d1;
                pVar7.e1 = this.e1;
                presentFragment(pVar7, true);
                return;
            }
            return;
        }
        boolean z2 = this.W0;
        int i3 = dv7.c1;
        if (z2) {
            dv7.f(this.currentAccount).n(this, i3);
        }
        dv7.f(this.currentAccount).k(i3, new Object[0]);
        if (getMessagesController().e4 != null) {
            bm.g3(new s98(this, b2), 500L);
        } else {
            if (B0(getParentLayout(), getParentActivity()) || isFinishing()) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.H;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j0(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, pa7 pa7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.v0 = i;
        this.s0 = eVar;
        this.x0 = str2;
        this.K0 = tL_inputPaymentCredentialsGooglePay;
        this.F0 = tL_payments_validatedRequestedInfo;
        this.D0 = paymentForm;
        this.H0 = tL_shippingOption;
        this.I0 = l;
        this.O0 = pa7Var;
        this.P0 = str;
        this.c1 = inputInvoice;
        this.V0 = z;
        this.X0 = z2;
        this.T0 = ("stripe".equals(paymentForm.native_provider) || "smartglocal".equals(this.D0.native_provider)) ? false : true;
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(paymentForm.bot_id));
        this.m0 = X1;
        if (X1 != null) {
            this.q0 = X1.first_name;
        } else {
            this.q0 = "";
        }
        this.r0 = paymentForm.title;
        this.J0 = tL_payments_validateRequestedInfo;
        this.U0 = true;
        if (z || this.v0 == 4) {
            this.V0 = z;
        } else {
            this.V0 = !this.D0.saved_credentials.isEmpty();
        }
        if (str3 != null) {
            this.y0 = str3;
        } else {
            if (this.D0.saved_credentials.isEmpty()) {
                return;
            }
            TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.D0.saved_credentials.get(0);
            this.z0 = tL_paymentSavedCredentialsCard;
            this.y0 = tL_paymentSavedCredentialsCard.title;
        }
    }

    public final void k0(Context context) {
        Optional empty;
        if (getParentActivity() != null) {
            m10 m10Var = new m10();
            byte b = this.D0.invoice.test ? (byte) 3 : (byte) 1;
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                jh6.j(op9.k(b, "Invalid environment value "));
                return;
            }
            m10Var.a = b;
            this.e = new ae4(context, mxc.a, new lxc(m10Var), j55.c);
            byte b2 = 0;
            try {
                JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                put.put("allowedPaymentMethods", new JSONArray().put(d0()));
                empty = Optional.of(put);
            } catch (JSONException unused) {
                empty = Optional.empty();
            }
            if (empty.isPresent()) {
                String jSONObject = ((JSONObject) empty.get()).toString();
                ez5 ez5Var = new ez5();
                o5f.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
                ez5Var.f = jSONObject;
                ae4 ae4Var = this.e;
                ae4Var.getClass();
                isb b3 = jsb.b();
                b3.d = (char) 23705;
                b3.a = new sm9((Object) ez5Var, (byte) 24);
                ae4Var.e(0, b3.a()).addOnCompleteListener(getParentActivity(), new w98(this, b2));
            }
        }
    }

    public final void l0(TLObject tLObject, TLRPC.TL_error tL_error, TL_account.getTmpPassword gettmppassword) {
        N0(true, false);
        J0(false);
        if (tLObject != null) {
            this.w0 = true;
            njc.h(this.currentAccount).y = (TL_account.tmpPassword) tLObject;
            njc.h(this.currentAccount).u(false);
            i0();
            return;
        }
        if (!tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            dk.c0(this.currentAccount, tL_error, this, gettmppassword, new Object[0]);
            return;
        }
        try {
            this.f[1].performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bm.D3(3.25f, this.f[1], null);
        this.f[1].setText("");
    }

    public final /* synthetic */ void m0(TL_account.Password password, byte[] bArr) {
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? b0a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.period = 1800;
        qr7 qr7Var = new qr7(this, gettmppassword, (byte) 6);
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            qr7Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = b0a.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        gettmppassword.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(gettmppassword, qr7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        qr7Var.run(null, tL_error2);
    }

    public final void n0(TLRPC.TL_error tL_error, TLObject tLObject, String str, TL_account.getPassword getpassword) {
        if (tL_error != null) {
            dk.c0(this.currentAccount, tL_error, this, getpassword, new Object[0]);
            N0(true, false);
            J0(false);
            return;
        }
        TL_account.Password password = (TL_account.Password) tLObject;
        if (!TwoStepVerificationActivity.b0(password, false)) {
            dk.u0(getParentActivity(), kh6.M0(2131743408, null), true);
        } else if (password.has_password) {
            Utilities.e.b(new sj7(this, password, bm.j1(str), (byte) 27));
        } else {
            this.w0 = false;
            i0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00cb, code lost:
    
        if (r8.phone_requested == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d7, code lost:
    
        if (r23.K0 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00e1, code lost:
    
        if (r2.invoice.flexible != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o0(View view, String str) {
        int i;
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        fe9 fe9Var = this.W;
        if (fe9Var != null && !this.G) {
            this.a0 = -this.a0;
            bm.D3(this.a0, fe9Var.getTextView(), null);
            bm.D3(this.a0, this.W.getCheckBox(), null);
            try {
                this.W.performHapticFeedback(3, 2);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        boolean z = this.W0;
        byte b = 1;
        if (z && this.D0.saved_info != null && this.J0 == null) {
            J0(true);
            y38 y38Var = new y38(this, view, (byte) 11);
            if (this.R0) {
                return;
            }
            N0(true, true);
            TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo2 = new TLRPC.TL_payments_validateRequestedInfo();
            this.J0 = tL_payments_validateRequestedInfo2;
            TLRPC.InputInvoice inputInvoice = this.c1;
            if (inputInvoice != null) {
                tL_payments_validateRequestedInfo2.invoice = inputInvoice;
            } else {
                if (this.O0 != null) {
                    TLRPC.TL_inputInvoiceMessage tL_inputInvoiceMessage = new TLRPC.TL_inputInvoiceMessage();
                    tL_inputInvoiceMessage.peer = getMessagesController().m1(this.O0.k.peer_id);
                    tL_inputInvoiceMessage.msg_id = this.O0.f1();
                    tL_payments_validateRequestedInfo = this.J0;
                    tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceMessage;
                } else {
                    TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = new TLRPC.TL_inputInvoiceSlug();
                    tL_inputInvoiceSlug.slug = this.P0;
                    tL_payments_validateRequestedInfo = this.J0;
                    tL_payments_validateRequestedInfo.invoice = tL_inputInvoiceSlug;
                }
                tL_payments_validateRequestedInfo2 = tL_payments_validateRequestedInfo;
            }
            tL_payments_validateRequestedInfo2.save = true;
            tL_payments_validateRequestedInfo2.info = this.D0.saved_info;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_validateRequestedInfo2, new zb5(this, y38Var, tL_payments_validateRequestedInfo2, (byte) 26), (this.X0 ? 8 : 0) | 2);
            return;
        }
        if (z) {
            TLRPC.PaymentForm paymentForm = this.D0;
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
                            M0(new gd(view, (byte) 4));
                            return;
                        } else {
                            p pVar = new p(this.c1, this.D0, this.O0, this.P0, i, this.F0, this.H0, this.I0, this.x0, this.y0, this.J0, this.V0, null, this.s0, this.X0);
                            pVar.d1 = this.d1;
                            pVar.e1 = this.e1;
                            presentFragment(pVar);
                            return;
                        }
                    }
                }
                i = (this.z0 == null && this.x0 == null && this.K0 == null) ? 2 : 1;
                if (i != 2) {
                }
                p pVar2 = new p(this.c1, this.D0, this.O0, this.P0, i, this.F0, this.H0, this.I0, this.x0, this.y0, this.J0, this.V0, null, this.s0, this.X0);
                pVar2.d1 = this.d1;
                pVar2.e1 = this.e1;
                presentFragment(pVar2);
                return;
            }
            if (this.z0 == null) {
                if (this.x0 == null) {
                }
            }
            if (this.H0 == null) {
            }
        }
        if (!this.D0.password_missing && this.z0 != null) {
            if (njc.h(this.currentAccount).y != null && njc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                njc.h(this.currentAccount).y = null;
                njc.h(this.currentAccount).u(false);
            }
            if (njc.h(this.currentAccount).y == null) {
                this.Y0 = true;
                p pVar3 = new p(this.c1, this.D0, this.O0, this.P0, 3, this.F0, this.H0, this.I0, null, this.y0, this.J0, this.V0, null, this.s0, this.X0);
                pVar3.d1 = this.d1;
                pVar3.e1 = this.e1;
                presentFragment(pVar3);
                this.Y0 = false;
                return;
            }
            if (this.W0) {
                this.W0 = false;
                dv7.f(this.currentAccount).n(this, dv7.c1);
            }
        }
        TLRPC.User user = this.m0;
        if (user == null || user.verified) {
            O0(this.S0[0]);
            return;
        }
        String str2 = "payment_warning_" + this.m0.id;
        SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
        if (sharedPreferences.getBoolean(str2, false)) {
            O0(this.S0[0]);
            return;
        }
        sharedPreferences.edit().putBoolean(str2, true).commit();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131747018, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.a0("PaymentWarningText", null, 2131747017, this.q0, str);
        alertDialog$Builder.j(kh6.M0(2131751729, null), new w98(this, b));
        showDialog(deVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            bm.f3(new yb5((Object) this, i2, (Object) intent, (byte) 25));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        WebView webView = this.x;
        if (webView == null || !this.E) {
            return !this.Q0;
        }
        if (z) {
            webView.loadUrl(this.y);
            this.E = false;
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        super.onBecomeFullyVisible();
        if (this.v0 == 4 && this.Y0) {
            this.Y0 = false;
            this.X.callOnClick();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.r0);
        dv7.f(this.currentAccount).b(this, dv7.t0);
        if (this.v0 != 4 || this.W0) {
            dv7.f(this.currentAccount).a(this, dv7.c1);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ta8 ta8Var = this.U;
        if (ta8Var != null) {
            ta8Var.b();
        }
        int i = 0;
        bm.u(getParentActivity(), false);
        if (!this.b1) {
            this.g1 = 2;
            if (this.a1 != null) {
                jq5 jq5Var = this.parentLayout;
                if (jq5Var != null && jq5Var.getFragmentStack() != null) {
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
                    this.a1.d(this.g1);
                }
            }
        }
        dv7.f(this.currentAccount).n(this, dv7.r0);
        dv7.f(this.currentAccount).n(this, dv7.t0);
        if (this.v0 != 4 || this.W0) {
            dv7.f(this.currentAccount).n(this, dv7.c1);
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
                mf4.g(e, true);
            }
        }
        try {
            byte b = this.v0;
            if ((b == 2 || b == 6) && (bna.r.length() == 0 || bna.z)) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                bm.i2();
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
        super.onFragmentDestroy();
        this.R0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        try {
            byte b = this.v0;
            if ((b == 2 || b == 6) && !this.D0.invoice.test) {
                getParentActivity().getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                bm.i2();
            } else if (bna.r.length() == 0 || bna.z) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                bm.i2();
            }
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.F;
            if (scrollView != null) {
                bm.x3(scrollView, getThemedColor(nwb.s8));
            }
            if (this.f == null) {
                return;
            }
            getThemedColor(nwb.G6);
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    lxb.l(editTextBoldCursor, 30, nwb.G6, this.Z0);
                }
                i++;
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z || z2) {
            return;
        }
        WebView webView = this.x;
        byte b = this.v0;
        if (webView != null) {
            if (b != 4) {
                TLRPC.TL_paymentFormMethod tL_paymentFormMethod = this.G0;
                if (tL_paymentFormMethod != null) {
                    String str = tL_paymentFormMethod.url;
                    this.y = str;
                    webView.loadUrl(str);
                    return;
                } else {
                    String str2 = this.D0.url;
                    this.y = str2;
                    webView.loadUrl(str2);
                    return;
                }
            }
            return;
        }
        byte b2 = 0;
        if (b == 2) {
            bm.g3(new s98(this, b2), 100L);
            return;
        }
        if (b == 3) {
            this.f[1].requestFocus();
            bm.H3(this.f[1]);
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
        if (b != 6 || this.c0) {
            return;
        }
        this.f[0].requestFocus();
        bm.H3(this.f[0]);
    }

    public final void p0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new wg2((byte) 0), this.X0 ? (byte) 8 : (byte) 0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131745783, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = kh6.M0(R.string.AppName, null);
        alertDialog$Builder.j(kh6.M0(2131747497, null), null);
        showDialog(deVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar) {
        C0(eVar);
        return super.presentFragment(eVar);
    }

    public final void q0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e Q;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            y7b.n1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.Z0);
            return;
        }
        if (!(tLObject instanceof TLRPC.PaymentReceipt) || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        jh0 jh0Var = new jh0();
        jh0Var.a = true;
        p pVar = new p((TLRPC.PaymentReceipt) tLObject);
        pVar.d1 = this.d1;
        pVar.e1 = this.e1;
        Q.showAsSheet(pVar, jh0Var);
    }

    public final /* synthetic */ void r0(e41 e41Var, boolean z, TLRPC.Message[] messageArr) {
        e41Var.b();
        byte b = 0;
        if (!z) {
            TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
            tL_payments_getPaymentReceipt.msg_id = messageArr[0].id;
            tL_payments_getPaymentReceipt.peer = xi7.s1(this.currentAccount).m1(messageArr[0].peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getPaymentReceipt, new r98(this, b), 2);
            return;
        }
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        if (S != null) {
            S.presentFragment(kw1.fa(messageArr[0].id, pa7.B0(messageArr[0])));
        }
    }

    public final void s0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e Q;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            y7b.n1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.Z0);
            return;
        }
        if (!(tLObject instanceof TLRPC.PaymentReceipt) || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        jh0 jh0Var = new jh0();
        jh0Var.a = true;
        p pVar = new p((TLRPC.PaymentReceipt) tLObject);
        pVar.d1 = this.d1;
        pVar.e1 = this.e1;
        Q.showAsSheet(pVar, jh0Var);
    }

    public final /* synthetic */ void t0(e41 e41Var, boolean z, TLRPC.Message message) {
        e41Var.b();
        if (!z) {
            TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
            tL_payments_getPaymentReceipt.msg_id = message.id;
            tL_payments_getPaymentReceipt.peer = xi7.s1(this.currentAccount).m1(message.peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getPaymentReceipt, new r98(this, (byte) 3), 2);
            return;
        }
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        if (S != null) {
            S.presentFragment(kw1.fa(message.id, pa7.B0(message)));
        }
    }

    public final /* synthetic */ void u0(TLRPC.TL_error tL_error, TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm) {
        dk.c0(this.currentAccount, tL_error, this, tL_payments_sendPaymentForm, new Object[0]);
        J0(false);
        N0(false, false);
        this.b1 = true;
        this.g1 = 4;
        ua8 ua8Var = this.a1;
        if (ua8Var != null) {
            ua8Var.d(4);
        }
    }

    public final /* synthetic */ void v0(TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo) {
        this.F0 = tL_payments_validatedRequestedInfo;
        byte b = 0;
        if (this.D0.saved_info != null && !this.U0) {
            TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
            tL_payments_clearSavedInfo.info = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_clearSavedInfo, new wg2(b), this.X0 ? 8 : 0);
        }
        i0();
        J0(false);
        N0(true, false);
    }

    public final /* synthetic */ void w0(TLObject tLObject, TLRPC.TL_error tL_error) {
        J0(false);
        N0(true, false);
        if (tL_error != null) {
            String str = tL_error.text;
            str.getClass();
            switch (str) {
                case "ADDRESS_CITY_INVALID":
                    K0(2);
                    break;
                case "ADDRESS_STREET_LINE1_INVALID":
                    K0(0);
                    break;
                case "ADDRESS_COUNTRY_INVALID":
                    K0(4);
                    break;
                case "REQ_INFO_NAME_INVALID":
                    K0(6);
                    break;
                case "ADDRESS_POSTCODE_INVALID":
                    K0(5);
                    break;
                case "ADDRESS_STATE_INVALID":
                    K0(3);
                    break;
                case "REQ_INFO_PHONE_INVALID":
                    K0(9);
                    break;
                case "ADDRESS_STREET_LINE2_INVALID":
                    K0(1);
                    break;
                case "REQ_INFO_EMAIL_INVALID":
                    K0(7);
                    break;
                default:
                    dk.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    break;
            }
        }
    }

    public final void x0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new ca1((byte) 8, this, z), 8);
            return;
        }
        N0(true, false);
        if (z) {
            TL_account.Password password = this.b0;
            password.has_password = false;
            password.current_algo = null;
            this.U.a(password);
            finishFragment();
            return;
        }
        if (tL_error == null) {
            if (!(tLObject instanceof TLRPC.TL_boolTrue) || getParentActivity() == null) {
                return;
            }
            i0();
            return;
        }
        if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                L0(kh6.M0(R.string.AppName, null), kh6.M0(2131747111, null));
                return;
            } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                L0(kh6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                L0(kh6.M0(R.string.AppName, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        this.d0 = Utilities.z(tL_error.text).intValue();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(kh6.M0(2131747497, null), new ns6(this, str, (byte) 16));
        String M0 = kh6.M0(2131742312, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = kh6.M0(2131742313, null);
        Dialog showDialog = showDialog(deVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    public final /* synthetic */ void y0(boolean z, String str, String str2, TL_account.updatePasswordSettings updatepasswordsettings) {
        ik1 ik1Var = new ik1((Object) this, z, (Object) str, (byte) 13);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, ik1Var, 10);
            return;
        }
        byte[] j1 = bm.j1(str2);
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = this.b0.new_algo;
        if (!(passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            ik1Var.run(null, tL_error);
            return;
        }
        updatepasswordsettings.new_settings.new_password_hash = b0a.b(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        if (updatepasswordsettings.new_settings.new_password_hash == null) {
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "ALGO_INVALID";
            ik1Var.run(null, tL_error2);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, ik1Var, 10);
    }

    public final /* synthetic */ void z0(TLObject tLObject, TLRPC.TL_error tL_error) {
        J0(false);
        N0(true, false);
        if (tL_error != null) {
            dk.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        C0(eVar);
        return super.presentFragment(eVar, z);
    }

    public p(TLRPC.PaymentForm paymentForm, pa7 pa7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.H = true;
        this.J = new zk5[3];
        this.K = new ArrayList();
        this.L = new ska[3];
        this.N = new wtb[3];
        this.O = new evb[2];
        this.Z = new rtb[7];
        this.a0 = -4.5f;
        this.d0 = 6;
        this.W0 = true;
        j0(null, paymentForm, pa7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public p(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, pa7 pa7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.H = true;
        this.J = new zk5[3];
        this.K = new ArrayList();
        this.L = new ska[3];
        this.N = new wtb[3];
        this.O = new evb[2];
        this.Z = new rtb[7];
        this.a0 = -4.5f;
        this.d0 = 6;
        j0(inputInvoice, paymentForm, pa7Var, str, i, tL_payments_validatedRequestedInfo, tL_shippingOption, l, str2, str3, tL_payments_validateRequestedInfo, z, tL_inputPaymentCredentialsGooglePay, eVar, z2);
    }

    public p(TLRPC.PaymentForm paymentForm, TLRPC.InputInvoice inputInvoice, org.telegram.ui.ActionBar.e eVar) {
        this(inputInvoice, paymentForm, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.W0 = true;
    }
}
