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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class p extends org.telegram.ui.ActionBar.e implements ov7 {
    public static final List h1 = Arrays.asList("http", "https");
    public static final List i1 = Collections.singletonList("tg");
    public boolean A0;
    public x03 B0;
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
    public final wl5[] J;
    public TLRPC.TL_payments_validateRequestedInfo J0;
    public final ArrayList K;
    public TLRPC.TL_inputPaymentCredentialsGooglePay K0;
    public final ama[] L;
    public String L0;
    public cvb M;
    public String M0;
    public final ovb[] N;
    public JSONObject N0;
    public final wwb[] O;
    public bb7 O0;
    public FrameLayout P;
    public String P0;
    public FrameLayout Q;
    public boolean Q0;
    public LinearLayout R;
    public boolean R0;
    public awb S;
    public String[] S0;
    public ox3 T;
    public boolean T0;
    public qb8 U;
    public boolean U0;
    public TextView V;
    public boolean V0;
    public cf9 W;
    public boolean W0;
    public ob8 X;
    public boolean X0;
    public sb8 Y;
    public boolean Y0;
    public final jvb[] Z;
    public ayb Z0;
    public final ArrayList a;
    public float a0;
    public rb8 a1;
    public final HashMap b;
    public TL_account.Password b0;
    public boolean b1;
    public final HashMap c;
    public boolean c0;
    public TLRPC.InputInvoice c1;
    public final HashMap d;
    public int d0;
    public zmc d1;
    public qe4 e;
    public oa8 e0;
    public zmc e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public d32 f1;
    public p g0;
    public int g1;
    public lb9[] h;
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
    public nz2 r;
    public String r0;
    public nz2 s;
    public org.telegram.ui.ActionBar.e s0;
    public xa8 t0;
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
        this.J = new wl5[3];
        this.K = new ArrayList();
        this.L = new ama[3];
        this.N = new ovb[3];
        this.O = new wwb[2];
        this.Z = new jvb[7];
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

    public static JSONObject e0() {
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

    public final /* synthetic */ void A0(TLObject tLObject, TLRPC.TL_error tL_error) {
        K0(false);
        O0(true, false);
        if (tL_error != null) {
            dk.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
        }
    }

    public final void B0() {
        if (this.f0) {
            return;
        }
        this.f0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new na8(this, (byte) 1), 10);
    }

    public final boolean C0(gr5 gr5Var, Activity activity) {
        int i = 0;
        if (this.c1 != null) {
            if (gr5Var != null) {
                ArrayList arrayList = new ArrayList(gr5Var.getFragmentStack());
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
        if (((str != null && str.equalsIgnoreCase(getMessagesController().n4.N0.f) && this.P0 == null) || (this.P0 != null && getMessagesController().n4.P0.f != null && Objects.equals(this.P0, getMessagesController().n4.P0.f))) && gr5Var != null) {
            ArrayList arrayList2 = new ArrayList(gr5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof gw1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.q0 = true;
            ((ActionBarLayout) gr5Var).S(premiumPreviewFragment, !isFinishing());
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

    public final void D0(org.telegram.ui.ActionBar.e eVar) {
        bm.w1(this.fragmentView);
        if (eVar instanceof p) {
            p pVar = (p) eVar;
            pVar.a1 = this.a1;
            pVar.Z0 = this.Z0;
            pVar.Y0 = this.Y0;
            pVar.z0 = this.z0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0232, code lost:
    
        if (r9 == false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E0() {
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
        ne1 ne1Var = new ne1(this.f[0].getText().toString(), num, num2, this.f[3].getText().toString(), this.f[2].getText().toString(), null, null, null, null, this.f[5].getText().toString(), this.f[4].getText().toString(), null, null, null, null, null, null);
        this.y0 = ne1Var.c() + " *" + ne1Var.d();
        boolean z4 = num != null && num2 != null && glc.h(this.currentAccount).d().startsWith("7") && "smartglocal".equals(this.D0.native_provider) && (num2.intValue() > 22 || (num2.intValue() == 22 && num.intValue() > 1));
        String str = (String) ne1Var.a;
        if (!waf.d(str)) {
            String replaceAll = str.trim().replaceAll("\\s+|-", "");
            if (!waf.d(replaceAll) && replaceAll != null) {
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
                                String c = ne1Var.c();
                                byte b = 15;
                                if (!"American Express".equals(c) ? !(!"Diners Club".equals(c) ? replaceAll.length() != 16 : replaceAll.length() != 14) : replaceAll.length() == 15) {
                                    if (!z4) {
                                        Object obj = ne1Var.m;
                                        Integer num4 = (Integer) obj;
                                        if (num4 != null && num4.intValue() >= 1 && num4.intValue() <= 12) {
                                            Object obj2 = ne1Var.n;
                                            Integer num5 = (Integer) obj2;
                                            if (num5 != null) {
                                                int a = ete.a(num5.intValue());
                                                if (aff.G == null) {
                                                    aff.G = new aff(b);
                                                }
                                                if (a >= Calendar.getInstance().get(1)) {
                                                    Integer num6 = (Integer) obj;
                                                    if (num6 != null && num6.intValue() >= 1 && num6.intValue() <= 12 && (num3 = (Integer) obj2) != null) {
                                                        int a2 = ete.a(num3.intValue());
                                                        if (aff.G == null) {
                                                            aff.G = new aff(b);
                                                        }
                                                        if (a2 >= Calendar.getInstance().get(1)) {
                                                            int intValue = ((Integer) obj2).intValue();
                                                            int intValue2 = ((Integer) obj).intValue();
                                                            int a3 = ete.a(intValue);
                                                            if (aff.G == null) {
                                                                aff.G = new aff(b);
                                                            }
                                                            if (a3 >= Calendar.getInstance().get(1)) {
                                                                if (aff.G == null) {
                                                                    aff.G = new aff(b);
                                                                }
                                                                Calendar calendar = Calendar.getInstance();
                                                                if (ete.a(intValue) != calendar.get(1) || intValue2 >= calendar.get(2) + 1) {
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
                                        L0(1);
                                        return;
                                    }
                                    if (this.j0 && this.f[2].length() == 0) {
                                        L0(2);
                                        return;
                                    }
                                    String str2 = (String) ne1Var.b;
                                    if (!waf.d(str2)) {
                                        String trim = str2.trim();
                                        String c2 = ne1Var.c();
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
                                                        L0(4);
                                                        return;
                                                    }
                                                    if (this.i0 && this.f[5].length() == 0) {
                                                        L0(5);
                                                        return;
                                                    }
                                                    O0(true, true);
                                                    try {
                                                        if ("stripe".equals(this.D0.native_provider)) {
                                                            String str3 = this.k0;
                                                            byte b2 = 26;
                                                            jv8 jv8Var = new jv8(new wtf(b2), (byte) 20);
                                                            wtf.U3(str3);
                                                            pd3 pd3Var = new pd3(this, b2);
                                                            try {
                                                                wtf.U3(str3);
                                                                new rnb(jv8Var, str3, ne1Var, pd3Var).execute(new Void[0]);
                                                            } catch (f60 e) {
                                                                pd3Var.I(e);
                                                            }
                                                        } else if ("smartglocal".equals(this.D0.native_provider)) {
                                                            new jb8(this, ne1Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                                        }
                                                        return;
                                                    } catch (Exception e2) {
                                                        cg4.g(e2, true);
                                                        return;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    L0(3);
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
        L0(0);
    }

    public final void F0() {
        String str;
        if (this.R0) {
            return;
        }
        O0(false, true);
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
        if (glc.h(this.currentAccount).y == null || this.z0 == null) {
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
            tL_inputPaymentCredentialsSaved.tmp_password = glc.h(this.currentAccount).y.tmp_password;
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_sendPaymentForm, new ds7(this, tL_payments_sendPaymentForm, (byte) 5), (this.X0 ? 8 : 0) | 2);
    }

    public final void G0() {
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        if (this.R0) {
            return;
        }
        O0(true, true);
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(this.J0, new ds7(this, this.J0, b), (this.X0 ? 8 : 0) | 2);
    }

    public final void H0(boolean z) {
        String obj;
        String str;
        byte b = 2;
        if (!z && this.T.getVisibility() == 0) {
            String text = this.T.getText();
            if (text.length() == 0) {
                ox3 ox3Var = this.T;
                try {
                    ox3Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                bm.D3(2.5f, ox3Var, null);
                return;
            } else {
                O0(true, true);
                TL_account.confirmPasswordEmail confirmpasswordemail = new TL_account.confirmPasswordEmail();
                confirmpasswordemail.code = text;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(confirmpasswordemail, new na8(this, b), 10);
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
                L0(0);
                return;
            }
            if (!obj.equals(this.f[1].getText().toString())) {
                try {
                    Toast.makeText(getParentActivity(), ii6.M0(2131747088, null), 0).show();
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                L0(1);
                return;
            }
            String obj2 = this.f[2].getText().toString();
            if (obj2.length() < 3) {
                L0(2);
                return;
            }
            int lastIndexOf = obj2.lastIndexOf(46);
            int lastIndexOf2 = obj2.lastIndexOf(64);
            if (lastIndexOf2 < 0 || lastIndexOf < lastIndexOf2) {
                L0(2);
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
        O0(true, true);
        Utilities.e.b(new jh7((Object) this, z, (Object) str, (Object) obj, (Object) updatepasswordsettings, (byte) 15));
    }

    public final void I0(TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo) {
        TLRPC.TL_postAddress tL_postAddress = tL_paymentRequestedInfo.shipping_address;
        jvb[] jvbVarArr = this.Z;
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
            e37.u(sb, ", ", str4, ", ", str5);
            jvbVarArr[2].b(R.drawable.msg_payment_address, o40.l(sb, ", ", str6), ii6.M0(2131747023, null), true);
        }
        jvbVarArr[2].setVisibility(tL_paymentRequestedInfo.shipping_address != null ? 0 : 8);
        String str7 = tL_paymentRequestedInfo.name;
        if (str7 != null) {
            jvbVarArr[3].b(R.drawable.msg_contacts, str7, ii6.M0(2131747054, null), true);
        }
        jvbVarArr[3].setVisibility(tL_paymentRequestedInfo.name != null ? 0 : 8);
        if (tL_paymentRequestedInfo.phone != null) {
            jvbVarArr[4].b(R.drawable.msg_calls, wf8.g().f(tL_paymentRequestedInfo.phone), ii6.M0(2131747052, null), (tL_paymentRequestedInfo.email == null && this.H0 == null) ? false : true);
        }
        jvbVarArr[4].setVisibility(tL_paymentRequestedInfo.phone != null ? 0 : 8);
        String str8 = tL_paymentRequestedInfo.email;
        if (str8 != null) {
            jvbVarArr[5].b(R.drawable.msg_mention, str8, ii6.M0(2131747057, null), this.H0 != null);
        }
        jvbVarArr[5].setVisibility(tL_paymentRequestedInfo.email != null ? 0 : 8);
    }

    public final void J0(TL_account.Password password) {
        if (password == null || !password.has_password) {
            this.b0 = password;
            this.c0 = (password == null || TextUtils.isEmpty(password.email_unconfirmed_pattern)) ? false : true;
            Q0();
        } else {
            if (getParentActivity() == null) {
                return;
            }
            j0();
        }
    }

    public final void K0(boolean z) {
        this.Q0 = z;
        this.H = !z;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && aVar.getBackButton() != null) {
            this.actionBar.getBackButton().setEnabled(!this.Q0);
        }
        jvb jvbVar = this.Z[0];
        if (jvbVar != null) {
            jvbVar.setEnabled(!this.Q0);
        }
    }

    public final void L0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bm.D3(2.5f, editTextBoldCursor, null);
    }

    public final void M0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        showDialog(deVar);
    }

    public final void N0(Runnable runnable) {
        Integer valueOf = Integer.valueOf(R.drawable.msg_payment_card);
        vy0 i = dt8.i(getParentActivity(), false, 1, null);
        i.O = ii6.M0(2131747056, null);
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
        arrayList.add(ii6.M0(2131747055, null));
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

    public final void O0(boolean z, boolean z2) {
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
                    animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<nz2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<nz2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<nz2, Float>) property3, 1.0f));
                } else {
                    this.V.setVisibility(0);
                    this.X.setEnabled(true);
                    AnimatorSet animatorSet3 = this.w;
                    nz2 nz2Var = this.s;
                    Property property4 = View.SCALE_X;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(nz2Var, (Property<nz2, Float>) property4, 0.1f);
                    nz2 nz2Var2 = this.s;
                    Property property5 = View.SCALE_Y;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(nz2Var2, (Property<nz2, Float>) property5, 0.1f);
                    nz2 nz2Var3 = this.s;
                    Property property6 = View.ALPHA;
                    animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(nz2Var3, (Property<nz2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.V, (Property<TextView, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<TextView, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.V, (Property<TextView, Float>) property6, 1.0f));
                }
                this.w.addListener(new kb8(this, z2, b));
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
            animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<nz2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<nz2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<nz2, Float>) property9, 1.0f));
        } else if (this.x != null) {
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.r, (Property<nz2, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<nz2, Float>) View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<nz2, Float>) View.ALPHA, 0.0f));
        } else {
            this.n.getContentView().setVisibility(0);
            this.n.setEnabled(true);
            AnimatorSet animatorSet6 = this.w;
            nz2 nz2Var4 = this.r;
            Property property10 = View.SCALE_X;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(nz2Var4, (Property<nz2, Float>) property10, 0.1f);
            nz2 nz2Var5 = this.r;
            Property property11 = View.SCALE_Y;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(nz2Var5, (Property<nz2, Float>) property11, 0.1f);
            nz2 nz2Var6 = this.r;
            Property property12 = View.ALPHA;
            animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(nz2Var6, (Property<nz2, Float>) property12, 0.0f));
            if (!isFinishing()) {
                this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property12, 1.0f));
            }
        }
        this.w.addListener(new kb8(this, z2, b2));
        this.w.setDuration(150L);
        this.w.start();
    }

    public final void P0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(2131746996, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = bm.V2(ii6.a0("PaymentTransactionMessage2", null, 2131746997, str, this.q0, this.r0));
        alertDialog$Builder.j(ii6.M0(2131751730, null), new sa8(this, (byte) 5));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        showDialog(deVar);
    }

    public final void Q0() {
        if (this.v0 == 6) {
            ovb[] ovbVarArr = this.N;
            if (ovbVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                TL_account.Password password = this.b0;
                ArrayList arrayList = this.K;
                wl5[] wl5VarArr = this.J;
                wwb[] wwbVarArr = this.O;
                if (password == null) {
                    O0(true, true);
                    ovbVarArr[2].setVisibility(8);
                    wwbVarArr[0].setVisibility(8);
                    wwbVarArr[1].setVisibility(8);
                    this.T.setVisibility(8);
                    wl5VarArr[0].setVisibility(8);
                    wl5VarArr[1].setVisibility(8);
                    ovbVarArr[0].setVisibility(8);
                    for (int i2 = 0; i2 < 3; i2++) {
                        ((View) this.f[i2].getParent()).setVisibility(8);
                    }
                    while (i < arrayList.size()) {
                        ((View) arrayList.get(i)).setVisibility(8);
                        i++;
                    }
                    return;
                }
                O0(true, false);
                if (!this.c0) {
                    ovbVarArr[2].setVisibility(8);
                    wwbVarArr[0].setVisibility(8);
                    wwbVarArr[1].setVisibility(8);
                    ovbVarArr[1].setText(ii6.M0(2131747033, null));
                    this.T.setVisibility(8);
                    wl5VarArr[0].setVisibility(0);
                    wl5VarArr[1].setVisibility(0);
                    ovbVarArr[0].setVisibility(0);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(0);
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((View) arrayList.get(i4)).setVisibility(0);
                    }
                    return;
                }
                ovb ovbVar = ovbVarArr[2];
                String str = this.b0.email_unconfirmed_pattern;
                if (str == null) {
                    str = "";
                }
                ovbVar.setText(ii6.a0("EmailPasswordConfirmText2", null, 2131751158, str));
                ovbVarArr[2].setVisibility(0);
                wwbVarArr[0].setVisibility(0);
                wwbVarArr[1].setVisibility(0);
                this.T.setVisibility(0);
                ovbVarArr[1].setText("");
                wl5VarArr[0].setVisibility(8);
                wl5VarArr[1].setVisibility(8);
                ovbVarArr[0].setVisibility(8);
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

    public final void R0() {
        ovb[] ovbVarArr = this.N;
        if (ovbVarArr[0] != null) {
            ama[] amaVarArr = this.L;
            if (amaVarArr[2] != null) {
                TLRPC.PaymentForm paymentForm = this.D0;
                if ((!paymentForm.password_missing && !paymentForm.can_save_credentials) || (this.x != null && this.A0)) {
                    this.M.setVisibility(8);
                    ovbVarArr[0].setVisibility(8);
                    ama amaVar = amaVarArr[2];
                    gzb.Z(amaVar, amaVar.getContext(), R.drawable.greydivider_bottom, eyb.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ii6.M0(2131747063, null));
                if (this.D0.password_missing) {
                    B0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = ii6.M0(2131747062, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        ovbVarArr[0].getTextView().setMovementMethod(new xl((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new pb8(this), i, i2 - 1, 33);
                    }
                }
                this.M.setEnabled(true);
                ovbVarArr[0].setText(spannableStringBuilder);
                this.M.setVisibility(0);
                ovbVarArr[0].setVisibility(0);
                ama amaVar2 = amaVarArr[2];
                gzb.Z(amaVar2, amaVar2.getContext(), R.drawable.greydivider, eyb.V6);
            }
        }
    }

    public final void S0() {
        this.S0[0] = i0(this.u0);
        this.S.a(ii6.M0(2131746995, null), this.S0[0], true);
        TextView textView = this.V;
        if (textView != null) {
            textView.setText(ii6.a0("PaymentCheckoutPay", null, 2131747053, this.S0[0]));
        }
        if (this.t0 != null) {
            int themedColor = getThemedColor(eyb.Ni);
            int childCount = this.t0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.t0.getChildAt(i);
                if (textView2.getTag().equals(this.I0)) {
                    eyb.A1(themedColor, textView2.getBackground());
                    gzb.X(textView2, eyb.Oi, this.Z0);
                } else {
                    eyb.A1(536870911 & themedColor, textView2.getBackground());
                    gzb.X(textView2, eyb.T8, this.Z0);
                }
                textView2.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.D6));
        hashSet.add(Integer.valueOf(eyb.v6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.b7));
        hashSet.add(Integer.valueOf(eyb.a7));
        hashSet.add(Integer.valueOf(eyb.y7));
        hashSet.add(Integer.valueOf(eyb.x7));
        hashSet.add(Integer.valueOf(eyb.X6));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    public final void b0() {
        if (glc.h(this.currentAccount).y != null && glc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            glc.h(this.currentAccount).y = null;
            glc.h(this.currentAccount).u(false);
        }
        if (glc.h(this.currentAccount).y != null) {
            F0();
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
        O0(true, true);
        K0(true);
        TL_account.getPassword getpassword = new TL_account.getPassword();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(getpassword, new xc5(this, obj, getpassword, (byte) 27), (this.X0 ? 8 : 0) | 2);
    }

    public final void c0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.P = frameLayout;
        xv9 K0 = eyb.K0(true);
        czb M = gzb.M(eyb.X5);
        czb M2 = gzb.M(eyb.c6);
        frameLayout.setBackground(K0);
        gzb.j(frameLayout, K0, M, M2, null);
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
        this.P.addView(this.Q, j3f.c(48.0f, -1));
        this.Q.setOnClickListener(new qa8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.Q.addView(linearLayout, j3f.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(R.drawable.buy_with_googlepay_button_content);
        linearLayout.addView(imageView, j3f.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(R.drawable.googlepay_button_overlay);
        this.Q.addView(imageView2, j3f.c(-1.0f, -1));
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
        ama amaVar;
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
        switch (this.v0) {
            case 0:
                this.actionBar.setTitle(ii6.L0(2131747017));
                break;
            case 1:
                this.actionBar.setTitle(ii6.L0(2131747016));
                break;
            case 2:
            case 3:
                TLRPC.TL_paymentFormMethod tL_paymentFormMethod = this.G0;
                if (tL_paymentFormMethod != null && !TextUtils.isEmpty(tL_paymentFormMethod.title)) {
                    this.actionBar.setTitle(this.G0.title);
                    break;
                } else {
                    this.actionBar.setTitle(ii6.L0(2131747067));
                    break;
                }
                break;
            case 4:
                boolean z2 = this.D0.invoice.test;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z2) {
                    aVar.setTitle("Test ".concat(ii6.L0(2131747060)));
                    break;
                } else {
                    aVar.setTitle(ii6.L0(2131747060));
                    break;
                }
            case 5:
                boolean z3 = this.D0.invoice.test;
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z3) {
                    aVar2.setTitle("Test ".concat(ii6.L0(2131747024)));
                    break;
                } else {
                    aVar2.setTitle(ii6.L0(2131747024));
                    break;
                }
            case 6:
                this.actionBar.setTitle(ii6.L0(2131747035));
                break;
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new fb8(this));
        s6 x = this.actionBar.x();
        byte b8 = this.v0;
        int i6 = 6;
        final byte b9 = 3;
        if (b8 == 0 || b8 == 1 || b8 == 2 || b8 == 3 || b8 == 4 || b8 == 6) {
            this.n = x.g(1, R.drawable.ic_ab_done, bm.M(56.0f), ii6.L0(2131751313));
            nz2 nz2Var = new nz2(context, 1);
            this.r = nz2Var;
            nz2Var.setAlpha(0.0f);
            this.r.setScaleX(0.1f);
            this.r.setScaleY(0.1f);
            this.r.setVisibility(4);
            this.n.addView(this.r, j3f.c(-1.0f, -1));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.fragmentView = frameLayout2;
        gzb.h(eyb.U6, getResourceProvider(), frameLayout2);
        ScrollView scrollView = new ScrollView(context);
        this.F = scrollView;
        scrollView.setFillViewport(true);
        bm.x3(this.F, getThemedColor(eyb.m8));
        frameLayout2.addView(this.F, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, this.v0 == 4 ? 48.0f : 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.R = linearLayout;
        linearLayout.setOrientation(1);
        int i7 = 0;
        this.R.setClipChildren(false);
        int i8 = -2;
        this.F.addView(this.R, new FrameLayout.LayoutParams(-1, -2));
        byte b10 = this.v0;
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
                            this.J[i2] = new wl5(context, this.Z0);
                            gzb.h(eyb.X5, getResourceProvider(), this.J[i2]);
                            this.J[i2].setText(ii6.L0(2131747023));
                            this.R.addView(this.J[i2], j3f.o(-1, -2));
                        } else if (i3 == i6) {
                            this.L[i2] = new ama(context, (Object) null);
                            this.R.addView(this.L[i2], j3f.o(-1, -2));
                            this.J[i9] = new wl5(context, this.Z0);
                            gzb.h(eyb.X5, getResourceProvider(), this.J[i9]);
                            this.J[i9].setText(ii6.L0(2131747013));
                            this.R.addView(this.J[i9], j3f.o(-1, -2));
                        }
                        if (i3 == 8) {
                            ?? linearLayout2 = new LinearLayout(context);
                            ?? r12 = i2;
                            linearLayout2.setClipChildren(r12);
                            linearLayout2.setOrientation(r12 == true ? 1 : 0);
                            this.R.addView(linearLayout2, j3f.o(-1, 50));
                            gzb.h(eyb.X5, getResourceProvider(), linearLayout2);
                            frameLayout = linearLayout2;
                        } else if (i3 == b11) {
                            frameLayout = (ViewGroup) this.f[8].getParent();
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            this.R.addView(frameLayout, j3f.o(-1, 50));
                            int i10 = eyb.X5;
                            gzb.h(i10, getResourceProvider(), frameLayout);
                            int i11 = i3 != 5 ? i9 : 0;
                            if (i11 != 0) {
                                if (i3 == 7 && !this.D0.invoice.phone_requested) {
                                    i5 = i6;
                                } else if (i3 == i6) {
                                    TLRPC.TL_invoice tL_invoice2 = this.D0.invoice;
                                    i5 = i6;
                                    if (!tL_invoice2.phone_requested) {
                                    }
                                    if (i11 != 0) {
                                        n82 n82Var = new n82(context, (byte) 16);
                                        gzb.h(i10, getResourceProvider(), n82Var);
                                        this.K.add(n82Var);
                                        frameLayout.addView(n82Var, new FrameLayout.LayoutParams(-1, i9, 83));
                                    }
                                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                                    if (i3 != b11) {
                                        editTextBoldCursorArr[i3] = new qm5(context);
                                    } else {
                                        editTextBoldCursorArr[i3] = new EditTextBoldCursor(context);
                                    }
                                    this.f[i3].setTag(Integer.valueOf(i3));
                                    this.f[i3].setTextSize(1, 16.0f);
                                    gzb.D(this.f[i3], eyb.B6, getResourceProvider());
                                    EditTextBoldCursor editTextBoldCursor = this.f[i3];
                                    int i12 = eyb.A6;
                                    gzb.X(editTextBoldCursor, i12, getResourceProvider());
                                    this.f[i3].setBackgroundDrawable(null);
                                    gzb.v(this.f[i3], i12, getResourceProvider());
                                    this.f[i3].setCursorSize(bm.M(20.0f));
                                    this.f[i3].setCursorWidth(1.5f);
                                    if (i3 == 4) {
                                        final byte b12 = 0;
                                        this.f[i3].setOnTouchListener(new View.OnTouchListener(this) { // from class: ra8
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
                                                                b13 b13Var = new b13(null, false);
                                                                b13Var.n = true;
                                                                b13Var.r = new sa8(pVar, (byte) 4);
                                                                pVar.presentFragment(b13Var);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (pVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                b13 b13Var2 = new b13(null, false);
                                                                b13Var2.n = true;
                                                                b13Var2.r = new sa8(pVar, (byte) 2);
                                                                pVar.presentFragment(b13Var2);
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
                                            this.f[i3].setHint(ii6.L0(2131747022));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo5 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo5 != null && (tL_postAddress = tL_paymentRequestedInfo5.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress.street_line1);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            this.f[i3].setHint(ii6.L0(2131747021));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo6 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo6 != null && (tL_postAddress2 = tL_paymentRequestedInfo6.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress2.street_line2);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            this.f[i3].setHint(ii6.L0(2131747020));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo7 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo7 != null && (tL_postAddress3 = tL_paymentRequestedInfo7.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress3.city);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            this.f[i3].setHint(ii6.L0(2131747010));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo8 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo8 != null && (tL_postAddress4 = tL_paymentRequestedInfo8.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress4.state);
                                                break;
                                            }
                                            break;
                                        case 4:
                                            this.f[i3].setHint(ii6.L0(2131747019));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo9 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo9 != null && (tL_postAddress5 = tL_paymentRequestedInfo9.shipping_address) != null) {
                                                String str8 = (String) hashMap2.get(tL_postAddress5.country_iso2);
                                                String str9 = this.D0.saved_info.shipping_address.country_iso2;
                                                this.C0 = str9;
                                                EditTextBoldCursor editTextBoldCursor2 = this.f[i3];
                                                if (str8 == null) {
                                                    str8 = str9;
                                                }
                                                editTextBoldCursor2.setText(str8);
                                                break;
                                            }
                                            break;
                                        case 5:
                                            this.f[i3].setHint(ii6.L0(2131747009));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo10 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo10 != null && (tL_postAddress6 = tL_paymentRequestedInfo10.shipping_address) != null) {
                                                this.f[i3].setText(tL_postAddress6.post_code);
                                                break;
                                            }
                                            break;
                                        case 6:
                                            this.f[i3].setHint(ii6.L0(2131747015));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo11 = this.D0.saved_info;
                                            if (tL_paymentRequestedInfo11 != null && (str4 = tL_paymentRequestedInfo11.name) != null) {
                                                this.f[i3].setText(str4);
                                                break;
                                            }
                                            break;
                                        case 7:
                                            this.f[i3].setHint(ii6.L0(2131747018));
                                            TLRPC.TL_paymentRequestedInfo tL_paymentRequestedInfo12 = this.D0.saved_info;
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
                                        this.I = textView;
                                        textView.setText("+");
                                        gzb.X(this.I, i12, getResourceProvider());
                                        this.I.setTextSize(1, 16.0f);
                                        frameLayout.addView(this.I, j3f.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                                        this.f[i3].setPadding(bm.M(10.0f), 0, 0, 0);
                                        this.f[i3].setGravity(19);
                                        this.f[i3].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                                        frameLayout.addView(this.f[i3], j3f.k(0.0f, 12.0f, 21.0f, 6.0f, 55, -2));
                                        this.f[i3].addTextChangedListener(new gb8(this, (byte) 1));
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.f;
                                        if (i3 == b11) {
                                            editTextBoldCursorArr3[i3].setPadding(0, 0, 0, 0);
                                            this.f[i3].setGravity(19);
                                            frameLayout.addView(this.f[i3], j3f.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                                            this.f[i3].addTextChangedListener(new km2(this, (byte) 4));
                                        } else {
                                            editTextBoldCursorArr3[i3].setPadding(0, 0, 0, bm.M(6.0f));
                                            this.f[i3].setGravity(ii6.a0 ? (byte) 5 : b9);
                                            frameLayout.addView(this.f[i3], j3f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                                        }
                                    }
                                    this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pa8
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
                                                        pVar.H0(false);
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
                                        TLRPC.TL_invoice tL_invoice3 = this.D0.invoice;
                                        if (tL_invoice3.email_to_provider || tL_invoice3.phone_to_provider) {
                                            TLRPC.User user = null;
                                            int i13 = 0;
                                            while (i13 < this.D0.users.size()) {
                                                TLRPC.User user2 = this.D0.users.get(i13);
                                                String str10 = str6;
                                                byte b13 = b11;
                                                byte b14 = b9;
                                                if (user2.id == this.D0.provider_id) {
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
                                            String n = user != null ? by2.n(user.first_name, user.last_name) : str3;
                                            this.N[1] = new ovb(context, this.Z0);
                                            gzb.Z(this.N[1], context, R.drawable.greydivider_bottom, eyb.V6);
                                            this.R.addView(this.N[1], j3f.o(-1, -2));
                                            TLRPC.TL_invoice tL_invoice4 = this.D0.invoice;
                                            boolean z4 = tL_invoice4.email_to_provider;
                                            if (z4 && tL_invoice4.phone_to_provider) {
                                                this.N[1].setText(ii6.Y(2131747027, "PaymentPhoneEmailToProvider", n));
                                            } else {
                                                ovb[] ovbVarArr = this.N;
                                                if (z4) {
                                                    ovbVarArr[1].setText(ii6.Y(2131747045, "PaymentEmailToProvider", n));
                                                } else {
                                                    ovbVarArr[1].setText(ii6.Y(2131747026, "PaymentPhoneToProvider", n));
                                                }
                                            }
                                        } else {
                                            this.L[1] = new ama(context, (Object) null);
                                            this.R.addView(this.L[1], j3f.o(-1, -2));
                                            b5 = b11;
                                            str3 = str6;
                                            b6 = b9;
                                        }
                                        cvb cvbVar = new cvb(context, this.Z0);
                                        this.M = cvbVar;
                                        gzb.Q(cvbVar, eyb.K0(true), gzb.M(eyb.X5), gzb.M(eyb.c6));
                                        this.M.f(ii6.L0(2131747012), this.U0, false);
                                        this.R.addView(this.M, j3f.o(-1, -2));
                                        b7 = 10;
                                        this.M.setOnClickListener(new qa8(this, b7));
                                        this.N[0] = new ovb(context, this.Z0);
                                        gzb.Z(this.N[0], context, R.drawable.greydivider_bottom, eyb.V6);
                                        this.N[0].setText(ii6.L0(2131747011));
                                        this.R.addView(this.N[0], j3f.o(-1, -2));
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
                                gzb.D(this.f[i3], eyb.B6, getResourceProvider());
                                EditTextBoldCursor editTextBoldCursor4 = this.f[i3];
                                int i122 = eyb.A6;
                                gzb.X(editTextBoldCursor4, i122, getResourceProvider());
                                this.f[i3].setBackgroundDrawable(null);
                                gzb.v(this.f[i3], i122, getResourceProvider());
                                this.f[i3].setCursorSize(bm.M(20.0f));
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
                                this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pa8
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
                                                    pVar.H0(false);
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
                            gzb.D(this.f[i3], eyb.B6, getResourceProvider());
                            EditTextBoldCursor editTextBoldCursor42 = this.f[i3];
                            int i1222 = eyb.A6;
                            gzb.X(editTextBoldCursor42, i1222, getResourceProvider());
                            this.f[i3].setBackgroundDrawable(null);
                            gzb.v(this.f[i3], i1222, getResourceProvider());
                            this.f[i3].setCursorSize(bm.M(20.0f));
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
                            this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pa8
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
                                                pVar.H0(false);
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
                        gzb.D(this.f[i3], eyb.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor422 = this.f[i3];
                        int i12222 = eyb.A6;
                        gzb.X(editTextBoldCursor422, i12222, getResourceProvider());
                        this.f[i3].setBackgroundDrawable(null);
                        gzb.v(this.f[i3], i12222, getResourceProvider());
                        this.f[i3].setCursorSize(bm.M(20.0f));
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
                        this.f[i3].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pa8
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
                                            pVar.H0(false);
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
                    if (this.D0.invoice.name_requested) {
                        i4 = 8;
                        ((ViewGroup) this.f[i14].getParent()).setVisibility(8);
                    } else {
                        i4 = 8;
                    }
                    if (!this.D0.invoice.phone_requested) {
                        ((ViewGroup) this.f[i4].getParent()).setVisibility(i4);
                    }
                    if (!this.D0.invoice.email_requested) {
                        ((ViewGroup) this.f[7].getParent()).setVisibility(i4);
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
                            editTextBoldCursorArr5[i14].setImeOptions(268435462);
                        } else {
                            editTextBoldCursorArr5[5].setImeOptions(268435462);
                        }
                    }
                    amaVar = this.L[1];
                    if (amaVar == null) {
                        TLRPC.TL_invoice tL_invoice5 = this.D0.invoice;
                        amaVar.setVisibility((tL_invoice5.name_requested || tL_invoice5.phone_requested || tL_invoice5.email_requested) ? 0 : 8);
                    } else {
                        ovb ovbVar = this.N[1];
                        if (ovbVar != null) {
                            TLRPC.TL_invoice tL_invoice6 = this.D0.invoice;
                            ovbVar.setVisibility((tL_invoice6.name_requested || tL_invoice6.phone_requested || tL_invoice6.email_requested) ? 0 : 8);
                        }
                    }
                    wl5 wl5Var = this.J[1];
                    TLRPC.TL_invoice tL_invoice7 = this.D0.invoice;
                    wl5Var.setVisibility((!tL_invoice7.name_requested || tL_invoice7.phone_requested || tL_invoice7.email_requested) ? 0 : 8);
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
                        d0(null);
                    } else {
                        d0(this.D0.saved_info.phone);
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
                                cg4.f(e3);
                            }
                            if (str7 != null && (str2 = (String) hashMap.get(str7)) != null && this.a.indexOf(str2) != -1) {
                                this.f[8].setText((CharSequence) this.b.get(str2));
                            }
                        }
                    }
                }
                e = e2;
                cg4.f(e);
                Collections.sort(this.a, new wa((byte) 9));
                b4 = 10;
                this.f = new EditTextBoldCursor[10];
                i3 = i2;
                while (i3 < b4) {
                }
                byte b152 = b11;
                int i142 = i6;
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
                amaVar = this.L[1];
                if (amaVar == null) {
                }
                wl5 wl5Var2 = this.J[1];
                TLRPC.TL_invoice tL_invoice72 = this.D0.invoice;
                wl5Var2.setVisibility((!tL_invoice72.name_requested || tL_invoice72.phone_requested || tL_invoice72.email_requested) ? 0 : 8);
                if (!this.D0.invoice.shipping_address_requested) {
                }
                tL_paymentRequestedInfo3 = this.D0.saved_info;
                if (tL_paymentRequestedInfo3 != null) {
                }
                d0(null);
                if (this.f[8].length() == 0) {
                }
            }
        } else {
            int i15 = 3;
            byte b17 = 12;
            byte b18 = 17;
            int i16 = 2131747061;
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
                        cg4.f(e4);
                    }
                }
                if (this.T0 || this.G0 != null) {
                    if (this.L0 != null || this.N0 != null) {
                        l0(context);
                    }
                    c0(context);
                    this.R.addView(this.P, j3f.o(-1, 50));
                    this.A0 = true;
                    O0(true, true);
                    this.r.setVisibility(0);
                    this.n.setEnabled(false);
                    this.n.getContentView().setVisibility(4);
                    bm.u(context, true);
                    lb8 lb8Var = new lb8(this, context);
                    this.x = lb8Var;
                    lb8Var.getSettings().setJavaScriptEnabled(true);
                    this.x.getSettings().setDomStorageEnabled(true);
                    this.x.getSettings().setSupportZoom(true);
                    this.x.getSettings().setBuiltInZoomControls(true);
                    this.x.getSettings().setDisplayZoomControls(false);
                    this.x.getSettings().setUseWideViewPort(true);
                    this.x.getSettings().setMixedContentMode(0);
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                    this.x.addJavascriptInterface(new PaymentFormActivity$TelegramWebviewProxy(this), "TelegramWebviewProxy");
                    this.x.setWebViewClient(new eb8(this, context, (byte) 1));
                    this.R.addView(this.x, j3f.c(-2.0f, -1));
                    this.L[2] = new ama(context, (Object) null);
                    this.R.addView(this.L[2], j3f.o(-1, -2));
                    cvb cvbVar2 = new cvb(context, this.Z0);
                    this.M = cvbVar2;
                    gzb.Q(cvbVar2, eyb.K0(true), gzb.M(eyb.X5), gzb.M(eyb.c6));
                    this.M.f(ii6.L0(2131747064), this.V0, false);
                    this.R.addView(this.M, j3f.o(-1, -2));
                    this.M.setOnClickListener(new qa8(this, (byte) 11));
                    this.N[0] = new ovb(context, this.Z0);
                    gzb.Z(this.N[0], context, R.drawable.greydivider_bottom, eyb.V6);
                    R0();
                    this.R.addView(this.N[0], j3f.o(-1, -2));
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
                            cg4.f(e5);
                        }
                    }
                    if (this.l0 && ((!TextUtils.isEmpty(this.k0) && "stripe".equals(this.D0.native_provider)) || this.N0 != null)) {
                        l0(context);
                    }
                    int i17 = 6;
                    this.f = new EditTextBoldCursor[6];
                    int i18 = 0;
                    while (i18 < i17) {
                        if (i18 == 0) {
                            this.J[0] = new wl5(context, this.Z0);
                            gzb.h(eyb.X5, getResourceProvider(), this.J[0]);
                            this.J[0].setText(ii6.L0(i16));
                            this.R.addView(this.J[0], j3f.o(-1, -2));
                        } else if (i18 == 4) {
                            this.J[1] = new wl5(context, this.Z0);
                            gzb.h(eyb.X5, getResourceProvider(), this.J[1]);
                            this.J[1].setText(ii6.L0(2131747070));
                            this.R.addView(this.J[1], j3f.o(-1, -2));
                        }
                        boolean z6 = (i18 == i15 || i18 == 5 || (i18 == 4 && !this.i0)) ? false : true;
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setClipChildren(false);
                        int i19 = eyb.X5;
                        gzb.h(i19, getResourceProvider(), frameLayout3);
                        this.R.addView(frameLayout3, j3f.o(-1, 50));
                        this.f[i18] = new EditTextBoldCursor(context);
                        this.f[i18].setTag(Integer.valueOf(i18));
                        this.f[i18].setTextSize(1, 16.0f);
                        gzb.D(this.f[i18], eyb.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor5 = this.f[i18];
                        int i20 = eyb.A6;
                        gzb.X(editTextBoldCursor5, i20, getResourceProvider());
                        this.f[i18].setBackgroundDrawable(null);
                        gzb.v(this.f[i18], i20, getResourceProvider());
                        this.f[i18].setCursorSize(bm.M(20.0f));
                        this.f[i18].setCursorWidth(1.5f);
                        if (i18 == 3) {
                            this.f[i18].setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
                            this.f[i18].setInputType(sv7.N1);
                            this.f[i18].setTypeface(Typeface.DEFAULT);
                            this.f[i18].setTransformationMethod(PasswordTransformationMethod.getInstance());
                        } else if (i18 == 0) {
                            this.f[i18].setInputType(3);
                        } else if (i18 == 4) {
                            final byte b19 = 1;
                            this.f[i18].setOnTouchListener(new View.OnTouchListener(this) { // from class: ra8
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
                                                    b13 b13Var = new b13(null, false);
                                                    b13Var.n = true;
                                                    b13Var.r = new sa8(pVar, (byte) 4);
                                                    pVar.presentFragment(b13Var);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                        default:
                                            if (pVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    b13 b13Var2 = new b13(null, false);
                                                    b13Var2.n = true;
                                                    b13Var2.r = new sa8(pVar, (byte) 2);
                                                    pVar.presentFragment(b13Var2);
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
                            this.f[i18].setHint(ii6.L0(2131747065));
                        } else if (i18 == 1) {
                            this.f[i18].setHint(ii6.L0(2131747068));
                        } else if (i18 == 2) {
                            this.f[i18].setHint(ii6.L0(2131747066));
                        } else if (i18 == 3) {
                            this.f[i18].setHint(ii6.L0(2131747069));
                        } else if (i18 == 4) {
                            this.f[i18].setHint(ii6.L0(2131747019));
                        } else if (i18 == 5) {
                            this.f[i18].setHint(ii6.L0(2131747009));
                        }
                        if (i18 == 0) {
                            this.f[i18].addTextChangedListener(new mb8(this));
                        } else if (i18 == 1) {
                            this.f[i18].addTextChangedListener(new nb8(this));
                        }
                        int i21 = i16;
                        this.f[i18].setPadding(0, 0, 0, bm.M(6.0f));
                        this.f[i18].setGravity(ii6.a0 ? 5 : 3);
                        frameLayout3.addView(this.f[i18], j3f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b20 = 4;
                        this.f[i18].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pa8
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
                                            pVar.H0(false);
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
                            this.L[0] = new ama(context, (Object) null);
                            this.R.addView(this.L[0], j3f.o(-1, -2));
                        } else if (i18 == 5) {
                            this.L[2] = new ama(context, (Object) null);
                            this.R.addView(this.L[2], j3f.o(-1, -2));
                            cvb cvbVar3 = new cvb(context, this.Z0);
                            this.M = cvbVar3;
                            gzb.Q(cvbVar3, eyb.K0(true), gzb.M(i19), gzb.M(eyb.c6));
                            this.M.f(ii6.L0(2131747064), this.V0, false);
                            this.R.addView(this.M, j3f.o(-1, -2));
                            this.M.setOnClickListener(new qa8(this, b17));
                            this.N[0] = new ovb(context, this.Z0);
                            gzb.Z(this.N[0], context, R.drawable.greydivider_bottom, eyb.V6);
                            R0();
                            this.R.addView(this.N[0], j3f.o(-1, -2));
                        } else if (i18 == 0) {
                            c0(context);
                            frameLayout3.addView(this.P, j3f.d(-2, -2.0f, (ii6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 4.0f, 0.0f));
                        }
                        if (z6) {
                            n82 n82Var2 = new n82(context, b18);
                            gzb.h(i19, getResourceProvider(), n82Var2);
                            this.K.add(n82Var2);
                            frameLayout3.addView(n82Var2, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        if ((i18 == 4 && !this.h0) || ((i18 == 5 && !this.i0) || (i18 == 2 && !this.j0))) {
                            frameLayout3.setVisibility(8);
                        }
                        i18++;
                        i16 = i21;
                        i17 = 6;
                        i15 = 3;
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
                this.h = new lb9[size];
                int i22 = 0;
                while (i22 < size) {
                    TLRPC.TL_shippingOption tL_shippingOption = this.F0.shipping_options.get(i22);
                    this.h[i22] = new lb9(context);
                    this.h[i22].setTag(Integer.valueOf(i22));
                    gzb.Q(this.h[i22], eyb.K0(true), gzb.M(eyb.X5), gzb.M(eyb.c6));
                    this.h[i22].c(jo4.x(i0(tL_shippingOption.prices), " - ", tL_shippingOption.title), i22 == 0, i22 != size + (-1));
                    this.h[i22].setOnClickListener(new qa8(this, (byte) 13));
                    this.R.addView(this.h[i22]);
                    i22++;
                }
                this.N[0] = new ovb(context, this.Z0);
                gzb.Z(this.N[0], context, R.drawable.greydivider_bottom, eyb.V6);
                this.R.addView(this.N[0], j3f.o(-1, -2));
            } else if (b10 == 3) {
                this.f = new EditTextBoldCursor[2];
                int i23 = 0;
                for (int i24 = 2; i23 < i24; i24 = 2) {
                    if (i23 == 0) {
                        z = false;
                        this.J[0] = new wl5(context, this.Z0);
                        gzb.h(eyb.X5, getResourceProvider(), this.J[0]);
                        this.J[0].setText(ii6.L0(2131747061));
                        this.R.addView(this.J[0], j3f.o(-1, -2));
                    } else {
                        z = false;
                    }
                    FrameLayout frameLayout4 = new FrameLayout(context);
                    frameLayout4.setClipChildren(z);
                    this.R.addView(frameLayout4, j3f.o(-1, 50));
                    int i25 = eyb.X5;
                    gzb.h(i25, getResourceProvider(), frameLayout4);
                    boolean z8 = i23 != 1;
                    if (z8) {
                        if (i23 != 7 || this.D0.invoice.phone_requested) {
                            if (i23 == 6) {
                                TLRPC.TL_invoice tL_invoice8 = this.D0.invoice;
                                if (!tL_invoice8.phone_requested) {
                                }
                            }
                        }
                        z8 = false;
                    }
                    if (z8) {
                        n82 n82Var3 = new n82(context, (byte) 14);
                        gzb.h(i25, getResourceProvider(), n82Var3);
                        this.K.add(n82Var3);
                        frameLayout4.addView(n82Var3, new FrameLayout.LayoutParams(-1, 1, 83));
                    }
                    this.f[i23] = new EditTextBoldCursor(context);
                    this.f[i23].setTag(Integer.valueOf(i23));
                    this.f[i23].setTextSize(1, 16.0f);
                    gzb.D(this.f[i23], eyb.B6, getResourceProvider());
                    EditTextBoldCursor editTextBoldCursor6 = this.f[i23];
                    int i26 = eyb.A6;
                    gzb.X(editTextBoldCursor6, i26, getResourceProvider());
                    this.f[i23].setBackgroundDrawable(null);
                    gzb.v(this.f[i23], i26, getResourceProvider());
                    this.f[i23].setCursorSize(bm.M(20.0f));
                    this.f[i23].setCursorWidth(1.5f);
                    EditTextBoldCursor[] editTextBoldCursorArr8 = this.f;
                    if (i23 == 0) {
                        editTextBoldCursorArr8[i23].setOnTouchListener(new y52((byte) 12));
                        this.f[i23].setInputType(0);
                    } else {
                        editTextBoldCursorArr8[i23].setInputType(sv7.M1);
                        this.f[i23].setTypeface(Typeface.DEFAULT);
                    }
                    this.f[i23].setImeOptions(268435462);
                    if (i23 == 0) {
                        EditTextBoldCursor editTextBoldCursor7 = this.f[i23];
                        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard = this.z0;
                        editTextBoldCursor7.setText(tL_paymentSavedCredentialsCard == null ? "" : tL_paymentSavedCredentialsCard.title);
                    } else if (i23 == 1) {
                        this.f[i23].setHint(ii6.L0(2131748444));
                        this.f[i23].requestFocus();
                    }
                    this.f[i23].setPadding(0, 0, 0, bm.M(6.0f));
                    this.f[i23].setGravity(ii6.a0 ? 5 : 3);
                    frameLayout4.addView(this.f[i23], j3f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    final byte b21 = 0;
                    this.f[i23].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pa8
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
                                        pVar.H0(false);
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
                        this.N[0] = new ovb(context, this.Z0);
                        ovb ovbVar2 = this.N[0];
                        TLRPC.TL_paymentSavedCredentialsCard tL_paymentSavedCredentialsCard2 = this.z0;
                        ovbVar2.setText(ii6.Y(2131747048, "PaymentConfirmationMessage", tL_paymentSavedCredentialsCard2 == null ? "" : tL_paymentSavedCredentialsCard2.title));
                        ovb ovbVar3 = this.N[0];
                        int i27 = eyb.V6;
                        gzb.Z(ovbVar3, context, R.drawable.greydivider, i27);
                        this.R.addView(this.N[0], j3f.o(-1, -2));
                        this.O[0] = new wwb(context, this.Z0);
                        gzb.Q(this.O[0], eyb.K0(true), gzb.M(i25), gzb.M(eyb.c6));
                        this.O[0].b(ii6.L0(2131747047), false);
                        this.R.addView(this.O[0], j3f.o(-1, -2));
                        this.O[0].setOnClickListener(new qa8(this, b21));
                        this.N[1] = new ovb(context, this.Z0);
                        gzb.Z(this.N[1], context, R.drawable.greydivider_bottom, i27);
                        this.R.addView(this.N[1], j3f.o(-1, -2));
                    }
                    i23++;
                }
            } else if (b10 == 4 || b10 == 5) {
                sb8 sb8Var = new sb8(context);
                this.Y = sb8Var;
                gzb.h(eyb.X5, getResourceProvider(), sb8Var);
                bb7 bb7Var = this.O0;
                if (bb7Var != null) {
                    this.Y.b((TLRPC.TL_messageMediaInvoice) bb7Var.k.media, this.q0);
                } else {
                    TLRPC.PaymentReceipt paymentReceipt = this.E0;
                    if (paymentReceipt != null) {
                        this.Y.c(paymentReceipt, this.q0);
                    } else if (this.P0 != null || this.c1 != null) {
                        sb8 sb8Var2 = this.Y;
                        TLRPC.PaymentForm paymentForm3 = this.D0;
                        sb8Var2.a(paymentForm3.title, paymentForm3.description, paymentForm3.photo, this.q0, paymentForm3);
                    }
                }
                this.R.addView(this.Y, j3f.o(-1, -2));
                this.L[0] = new ama(context, (Object) null);
                this.R.addView(this.L[0], j3f.o(-1, -2));
                ArrayList arrayList2 = new ArrayList(this.D0.invoice.prices);
                this.u0 = arrayList2;
                TLRPC.TL_shippingOption tL_shippingOption2 = this.H0;
                if (tL_shippingOption2 != null) {
                    arrayList2.addAll(tL_shippingOption2.prices);
                }
                this.S0 = new String[1];
                for (int i28 = 0; i28 < this.u0.size(); i28++) {
                    TLRPC.TL_labeledPrice tL_labeledPrice = (TLRPC.TL_labeledPrice) this.u0.get(i28);
                    awb awbVar = new awb(context);
                    gzb.h(eyb.X5, getResourceProvider(), awbVar);
                    awbVar.a(tL_labeledPrice.label, ii6.D0().p(tL_labeledPrice.amount, this.D0.invoice.currency), false);
                    this.R.addView(awbVar);
                }
                if (this.v0 == 5 && this.I0 != null) {
                    awb awbVar2 = new awb(context);
                    gzb.h(eyb.X5, getResourceProvider(), awbVar2);
                    awbVar2.a(ii6.L0(2131746999), ii6.D0().p(this.I0.longValue(), this.D0.invoice.currency), false);
                    this.R.addView(awbVar2);
                }
                awb awbVar3 = new awb(context);
                this.S = awbVar3;
                int i29 = eyb.X5;
                gzb.h(i29, getResourceProvider(), awbVar3);
                this.S0[0] = i0(this.u0);
                this.S.a(ii6.L0(2131746995), this.S0[0], true);
                float f = 14.0f;
                if (this.v0 == 4 && (this.D0.invoice.flags & 256) != 0) {
                    FrameLayout frameLayout5 = new FrameLayout(context);
                    frameLayout5.setClipChildren(false);
                    gzb.h(i29, getResourceProvider(), frameLayout5);
                    this.R.addView(frameLayout5, j3f.o(-1, this.D0.invoice.suggested_tip_amounts.isEmpty() ? 40 : 78));
                    frameLayout5.setOnClickListener(new qa8(this, (byte) 1));
                    awb awbVar4 = new awb(context);
                    gzb.h(i29, getResourceProvider(), awbVar4);
                    awbVar4.a(ii6.L0(2131746998), "", false);
                    frameLayout5.addView(awbVar4);
                    this.f = new EditTextBoldCursor[]{new EditTextBoldCursor(context)};
                    this.f[0].setTag(0);
                    this.f[0].setTextSize(1, 16.0f);
                    EditTextBoldCursor editTextBoldCursor8 = this.f[0];
                    int i30 = eyb.t6;
                    gzb.D(editTextBoldCursor8, i30, getResourceProvider());
                    gzb.X(this.f[0], i30, getResourceProvider());
                    this.f[0].setBackgroundDrawable(null);
                    gzb.v(this.f[0], eyb.A6, getResourceProvider());
                    this.f[0].setCursorSize(bm.M(20.0f));
                    this.f[0].setCursorWidth(1.5f);
                    this.f[0].setInputType(3);
                    this.f[0].setImeOptions(268435462);
                    this.f[0].setHint(ii6.D0().p(0L, this.D0.invoice.currency));
                    this.f[0].setPadding(0, 0, 0, bm.M(6.0f));
                    this.f[0].setGravity(ii6.a0 ? 3 : 5);
                    frameLayout5.addView(this.f[0], j3f.d(-1, -2.0f, 51, 21.0f, 9.0f, 21.0f, 1.0f));
                    this.f[0].addTextChangedListener(new wa8(this));
                    this.f[0].setOnEditorActionListener(new gi((byte) 4));
                    this.f[0].requestFocus();
                    if (!this.D0.invoice.suggested_tip_amounts.isEmpty()) {
                        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                        horizontalScrollView.setHorizontalScrollBarEnabled(false);
                        horizontalScrollView.setVerticalScrollBarEnabled(false);
                        horizontalScrollView.setClipToPadding(false);
                        horizontalScrollView.setPadding(bm.M(21.0f), 0, bm.M(21.0f), 0);
                        horizontalScrollView.setFillViewport(true);
                        frameLayout5.addView(horizontalScrollView, j3f.d(-1, 30.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                        int[] iArr = new int[1];
                        int[] iArr2 = new int[1];
                        int size2 = this.D0.invoice.suggested_tip_amounts.size();
                        xa8 xa8Var = new xa8(context, size2, iArr, iArr2);
                        this.t0 = xa8Var;
                        xa8Var.setOrientation(0);
                        horizontalScrollView.addView(this.t0, j3f.x(-1, 30, 51));
                        int themedColor = getThemedColor(eyb.Ni);
                        int i31 = 0;
                        while (i31 < size2) {
                            boolean z9 = ii6.a0;
                            TLRPC.PaymentForm paymentForm4 = this.D0;
                            long longValue = z9 ? paymentForm4.invoice.suggested_tip_amounts.get((size2 - i31) - 1).longValue() : paymentForm4.invoice.suggested_tip_amounts.get(i31).longValue();
                            String p = ii6.D0().p(longValue, this.D0.invoice.currency);
                            TextView textView2 = new TextView(context);
                            textView2.setTextSize(1, f);
                            textView2.setTypeface(bm.o());
                            textView2.setLines(1);
                            textView2.setTag(Long.valueOf(longValue));
                            textView2.setMaxLines(1);
                            textView2.setText(p);
                            textView2.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
                            gzb.X(textView2, eyb.T8, getResourceProvider());
                            textView2.setBackground(eyb.Y(bm.M(15.0f), themedColor & 536870911));
                            textView2.setSingleLine(true);
                            textView2.setGravity(17);
                            this.t0.addView(textView2, j3f.t(-2, -1, 19, 0, 0, i31 != size2 + (-1) ? 9 : 0, 0));
                            textView2.setOnClickListener(new xg(this, textView2, longValue, (byte) 5));
                            int M = bm.M(30.0f) + ((int) Math.ceil(textView2.getPaint().measureText(p)));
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
                this.R.addView(this.S);
                this.L[2] = new ama(context, (Object) null);
                gzb.Z(this.L[2], context, R.drawable.greydivider_bottom, eyb.V6);
                this.R.addView(this.L[2], j3f.o(-1, i32));
                this.Z[0] = new ya8(context);
                gzb.Q(this.Z[0], eyb.K0(true), gzb.M(eyb.X5), gzb.M(eyb.c6));
                jvb jvbVar = this.Z[0];
                String str11 = this.y0;
                jvbVar.b(R.drawable.msg_payment_card, (str11 == null || str11.length() <= 1) ? this.y0 : this.y0.substring(0, 1).toUpperCase() + this.y0.substring(1), ii6.L0(2131747056), true);
                if (this.W0 || this.X0) {
                    String str12 = this.y0;
                    i = (str12 == null || str12.length() <= 1) ? 8 : 0;
                } else {
                    i = 0;
                }
                this.Z[0].setVisibility(i);
                this.R.addView(this.Z[0]);
                if (this.v0 == 4) {
                    this.Z[0].setOnClickListener(new qa8(this, (byte) 2));
                }
                TLRPC.User user3 = null;
                for (int i33 = 0; i33 < this.D0.users.size(); i33++) {
                    TLRPC.User user4 = this.D0.users.get(i33);
                    if (user4.id == this.D0.provider_id) {
                        user3 = user4;
                    }
                }
                char c2 = 1;
                this.Z[1] = new jvb(context);
                jvb jvbVar2 = this.Z[1];
                xv9 K0 = eyb.K0(true);
                int i34 = eyb.X5;
                czb M2 = gzb.M(i34);
                int i35 = eyb.c6;
                gzb.Q(jvbVar2, K0, M2, gzb.M(i35));
                if (user3 != null) {
                    jvb jvbVar3 = this.Z[1];
                    str = by2.n(user3.first_name, user3.last_name);
                    String L0 = ii6.L0(2131747051);
                    TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo = this.J0;
                    jvbVar3.b(R.drawable.msg_payment_provider, str, L0, ((tL_payments_validateRequestedInfo == null || (tL_payments_validateRequestedInfo.info.shipping_address == null && this.H0 == null)) && ((tL_paymentRequestedInfo2 = this.D0.saved_info) == null || tL_paymentRequestedInfo2.shipping_address == null)) ? false : true);
                    c2 = 1;
                    this.R.addView(this.Z[1]);
                } else {
                    str = "";
                }
                this.Z[c2].setVisibility(user3 != null ? i : 8);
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
                        this.X = new ob8(this, context);
                        View view = new View(context);
                        gzb.R(view, eyb.c0(getThemedColor(i35), 2, -1), null, gzb.M(i35), this.Z0);
                        this.X.addView(view, j3f.c(-1.0f, -1));
                        frameLayout2.addView(this.X, j3f.e(-1, 48, 80));
                        this.X.setOnClickListener(new fy5(this, str, (byte) 19));
                        TextView textView3 = new TextView(context);
                        this.V = textView3;
                        int i36 = eyb.Oi;
                        gzb.X(textView3, i36, getResourceProvider());
                        this.V.setText(ii6.Z(2131747053, this.S0[0]));
                        this.V.setTextSize(1, 14.0f);
                        this.V.setGravity(17);
                        this.V.setTypeface(bm.o());
                        this.X.addView(this.V, j3f.c(-1.0f, -1));
                        nz2 nz2Var2 = new nz2(context, 0);
                        this.s = nz2Var2;
                        nz2Var2.setVisibility(4);
                        int themedColor2 = getThemedColor(i36);
                        this.s.a(805306367 & themedColor2, themedColor2);
                        this.X.addView(this.s, j3f.c(-1.0f, -1));
                        this.X.a(this.G, false);
                        this.V.setAlpha(!this.G ? 0.8f : 1.0f);
                        this.n.setEnabled(false);
                        this.n.getContentView().setVisibility(4);
                        bm.u(context, true);
                        try {
                            db8 db8Var = new db8(context);
                            this.x = db8Var;
                            db8Var.setBackgroundColor(-1);
                            this.x.getSettings().setJavaScriptEnabled(true);
                            this.x.getSettings().setDomStorageEnabled(true);
                            this.x.getSettings().setSupportZoom(true);
                            this.x.getSettings().setBuiltInZoomControls(true);
                            this.x.getSettings().setDisplayZoomControls(false);
                            this.x.getSettings().setUseWideViewPort(true);
                            this.x.getSettings().setMixedContentMode(0);
                            CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                            this.x.setWebViewClient(new eb8(this, context, (byte) 0));
                        } catch (Exception e6) {
                            cg4.f(e6);
                        }
                        this.W = null;
                        if (this.D0.invoice.terms_url != null) {
                            cf9 cf9Var = new cf9(context, getResourceProvider());
                            this.W = cf9Var;
                            cf9Var.setChecked(this.G);
                            if (TextUtils.isEmpty(this.q0)) {
                                String L02 = ii6.L0(2131747058);
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L02);
                                int indexOf = L02.indexOf(42);
                                int lastIndexOf = L02.lastIndexOf(42);
                                spannableStringBuilder = spannableStringBuilder2;
                                spannableStringBuilder = spannableStringBuilder2;
                                if (indexOf != -1 && lastIndexOf != -1) {
                                    SpannableString spannableString = new SpannableString(L02.substring(indexOf + 1, lastIndexOf));
                                    spannableString.setSpan(new mic(this.D0.invoice.terms_url), 0, spannableString.length(), 33);
                                    int i37 = lastIndexOf + 1;
                                    spannableStringBuilder2.replace(indexOf, i37, (CharSequence) spannableString);
                                    L02.substring(0, indexOf);
                                    spannableString.toString();
                                    L02.substring(i37);
                                    spannableStringBuilder = spannableStringBuilder2;
                                }
                            } else {
                                String L03 = ii6.L0(2131747059);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L03);
                                int indexOf2 = L03.indexOf(42);
                                int lastIndexOf2 = L03.lastIndexOf(42);
                                if (indexOf2 != -1 && lastIndexOf2 != -1) {
                                    SpannableString spannableString2 = new SpannableString(L03.substring(indexOf2 + 1, lastIndexOf2));
                                    spannableString2.setSpan(new mic(this.D0.invoice.terms_url), 0, spannableString2.length(), 33);
                                    int i38 = lastIndexOf2 + 1;
                                    spannableStringBuilder3.replace(indexOf2, i38, (CharSequence) spannableString2);
                                    L03 = L03.substring(0, indexOf2) + ((Object) spannableString2) + L03.substring(i38);
                                }
                                int indexOf3 = L03.indexOf("%1$s");
                                spannableStringBuilder = spannableStringBuilder3;
                                if (indexOf3 != -1) {
                                    spannableStringBuilder3.replace(indexOf3, indexOf3 + 4, (CharSequence) this.q0);
                                    spannableStringBuilder3.setSpan(new fic(bm.o()), indexOf3, this.q0.length() + indexOf3, 33);
                                    spannableStringBuilder = spannableStringBuilder3;
                                }
                            }
                            this.W.setText(spannableStringBuilder);
                            cf9 cf9Var2 = this.W;
                            int i39 = eyb.X5;
                            int themedColor3 = getThemedColor(i39);
                            int i40 = eyb.c6;
                            gzb.R(cf9Var2, eyb.d0(themedColor3, getThemedColor(i40)), gzb.M(i39), gzb.M(i40), getResourceProvider());
                            this.W.setOnClickListener(new qa8(this, (byte) 7));
                            frameLayout2.addView(this.W, j3f.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 48.0f));
                        }
                        WebView webView = this.x;
                        if (webView != null) {
                            frameLayout2.addView(webView, j3f.c(-1.0f, -1));
                            this.x.setVisibility(8);
                        }
                    }
                    this.L[1] = new ama(context, (Object) null);
                    gzb.Z(this.L[1], context, R.drawable.greydivider_bottom, eyb.V6);
                    if (i == 0 && this.v0 == 4 && this.J0 == null && ((paymentForm = this.D0) == null || paymentForm.saved_info == null)) {
                        c = 1;
                        this.L[1].setVisibility(i);
                    } else {
                        c = 1;
                    }
                    this.R.addView(this.L[c], j3f.o(-1, i32));
                } else {
                    tL_paymentRequestedInfo = tL_payments_validateRequestedInfo2.info;
                }
                this.Z[2] = new jvb(context);
                this.Z[2].setVisibility(8);
                this.R.addView(this.Z[2]);
                if (tL_paymentRequestedInfo.shipping_address != null) {
                    this.Z[2].setVisibility(0);
                    byte b22 = this.v0;
                    jvb[] jvbVarArr = this.Z;
                    if (b22 == 4) {
                        gzb.Q(jvbVarArr[2], eyb.K0(true), gzb.M(i34), gzb.M(i35));
                        b = 3;
                        this.Z[2].setOnClickListener(new qa8(this, b));
                    } else {
                        b = 3;
                        gzb.h(i34, getResourceProvider(), jvbVarArr[2]);
                    }
                } else {
                    b = 3;
                }
                this.Z[b] = new jvb(context);
                this.Z[b].setVisibility(8);
                this.R.addView(this.Z[b]);
                if (tL_paymentRequestedInfo.name != null) {
                    this.Z[b].setVisibility(0);
                    byte b23 = this.v0;
                    jvb[] jvbVarArr2 = this.Z;
                    b2 = 4;
                    if (b23 == 4) {
                        gzb.Q(jvbVarArr2[b], eyb.K0(true), gzb.M(i34), gzb.M(i35));
                        this.Z[b].setOnClickListener(new qa8(this, b2));
                    } else {
                        gzb.h(i34, getResourceProvider(), jvbVarArr2[b]);
                    }
                } else {
                    b2 = 4;
                }
                this.Z[b2] = new jvb(context);
                this.Z[b2].setVisibility(8);
                this.R.addView(this.Z[b2]);
                if (tL_paymentRequestedInfo.phone != null) {
                    this.Z[b2].setVisibility(0);
                    byte b24 = this.v0;
                    jvb[] jvbVarArr3 = this.Z;
                    if (b24 == b2) {
                        gzb.Q(jvbVarArr3[b2], eyb.K0(true), gzb.M(i34), gzb.M(i35));
                        b3 = 5;
                        this.Z[b2].setOnClickListener(new qa8(this, b3));
                    } else {
                        b3 = 5;
                        gzb.h(i34, getResourceProvider(), jvbVarArr3[b2]);
                    }
                } else {
                    b3 = 5;
                }
                this.Z[b3] = new jvb(context);
                this.Z[b3].setVisibility(8);
                this.R.addView(this.Z[b3]);
                if (tL_paymentRequestedInfo.email != null) {
                    this.Z[b3].setVisibility(0);
                    byte b25 = this.v0;
                    jvb[] jvbVarArr4 = this.Z;
                    if (b25 == 4) {
                        gzb.Q(jvbVarArr4[b3], eyb.K0(true), gzb.M(i34), gzb.M(i35));
                        this.Z[b3].setOnClickListener(new qa8(this, (byte) 6));
                    } else {
                        gzb.h(i34, getResourceProvider(), jvbVarArr4[b3]);
                    }
                }
                if (this.H0 != null) {
                    this.Z[6] = new jvb(context);
                    gzb.h(i34, getResourceProvider(), this.Z[6]);
                    this.Z[6].b(R.drawable.msg_payment_delivery, this.H0.title, ii6.L0(2131747050), false);
                    this.R.addView(this.Z[6]);
                }
                I0(tL_paymentRequestedInfo);
                if (this.v0 == 4) {
                }
                this.L[1] = new ama(context, (Object) null);
                gzb.Z(this.L[1], context, R.drawable.greydivider_bottom, eyb.V6);
                if (i == 0) {
                }
                c = 1;
                this.R.addView(this.L[c], j3f.o(-1, i32));
            } else if (b10 == 6) {
                ox3 ox3Var = new ox3(context);
                this.T = ox3Var;
                ox3Var.a(ii6.L0(2131747089));
                ox3 ox3Var2 = this.T;
                int i41 = eyb.X5;
                gzb.h(i41, getResourceProvider(), ox3Var2);
                EditTextBoldCursor textView4 = this.T.getTextView();
                textView4.setInputType(3);
                textView4.setImeOptions(6);
                final byte b26 = 1;
                textView4.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pa8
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
                                    pVar.H0(false);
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
                textView4.addTextChangedListener(new gb8(this, (byte) 0));
                this.R.addView(this.T, j3f.o(-1, -2));
                this.N[2] = new ovb(context, this.Z0);
                gzb.Z(this.N[2], context, R.drawable.greydivider, eyb.V6);
                this.R.addView(this.N[2], j3f.o(-1, -2));
                this.O[1] = new wwb(context, this.Z0);
                wwb wwbVar = this.O[1];
                xv9 K02 = eyb.K0(true);
                czb M3 = gzb.M(i41);
                int i42 = eyb.c6;
                gzb.Q(wwbVar, K02, M3, gzb.M(i42));
                wwb wwbVar2 = this.O[1];
                int i43 = eyb.A6;
                wwbVar2.setTag(Integer.valueOf(i43));
                gzb.X(this.O[1].getTextView(), i43, getResourceProvider());
                this.O[1].b(ii6.L0(2131745760), true);
                this.R.addView(this.O[1], j3f.o(-1, -2));
                this.O[1].setOnClickListener(new qa8(this, (byte) 8));
                this.O[0] = new wwb(context, this.Z0);
                gzb.Q(this.O[0], eyb.K0(true), gzb.M(i41), gzb.M(i42));
                wwb wwbVar3 = this.O[0];
                int i44 = eyb.j7;
                wwbVar3.setTag(Integer.valueOf(i44));
                gzb.X(this.O[0].getTextView(), i44, getResourceProvider());
                this.O[0].b(ii6.L0(2131754944), false);
                this.R.addView(this.O[0], j3f.o(-1, -2));
                this.O[0].setOnClickListener(new qa8(this, b11));
                this.f = new EditTextBoldCursor[3];
                int i45 = 0;
                for (int i46 = 3; i45 < i46; i46 = 3) {
                    if (i45 == 0) {
                        this.J[0] = new wl5(context, this.Z0);
                        gzb.h(eyb.X5, getResourceProvider(), this.J[0]);
                        this.J[0].setText(ii6.L0(2131747028));
                        this.R.addView(this.J[0], j3f.o(-1, -2));
                    } else if (i45 == 2) {
                        this.J[1] = new wl5(context, this.Z0);
                        gzb.h(eyb.X5, getResourceProvider(), this.J[1]);
                        this.J[1].setText(ii6.L0(2131747032));
                        this.R.addView(this.J[1], j3f.o(-1, -2));
                    }
                    FrameLayout frameLayout6 = new FrameLayout(context);
                    frameLayout6.setClipChildren(false);
                    this.R.addView(frameLayout6, j3f.o(-1, 50));
                    int i47 = eyb.X5;
                    gzb.h(i47, getResourceProvider(), frameLayout6);
                    if (i45 == 0) {
                        n82 n82Var4 = new n82(context, (byte) 15);
                        gzb.h(i47, getResourceProvider(), n82Var4);
                        this.K.add(n82Var4);
                        frameLayout6.addView(n82Var4, new FrameLayout.LayoutParams(-1, 1, 83));
                    }
                    this.f[i45] = new EditTextBoldCursor(context);
                    this.f[i45].setTag(Integer.valueOf(i45));
                    this.f[i45].setTextSize(1, 16.0f);
                    gzb.D(this.f[i45], eyb.B6, getResourceProvider());
                    EditTextBoldCursor editTextBoldCursor9 = this.f[i45];
                    int i48 = eyb.A6;
                    gzb.X(editTextBoldCursor9, i48, getResourceProvider());
                    this.f[i45].setBackgroundDrawable(null);
                    gzb.v(this.f[i45], i48, getResourceProvider());
                    this.f[i45].setCursorSize(bm.M(20.0f));
                    this.f[i45].setCursorWidth(1.5f);
                    if (i45 == 0 || i45 == 1) {
                        this.f[i45].setInputType(sv7.M1);
                        this.f[i45].setTypeface(Typeface.DEFAULT);
                        this.f[i45].setImeOptions(268435461);
                    } else {
                        this.f[i45].setInputType(33);
                        this.f[i45].setImeOptions(268435462);
                    }
                    if (i45 == 0) {
                        this.f[i45].setHint(ii6.L0(2131747031));
                        this.f[i45].requestFocus();
                    } else if (i45 == 1) {
                        this.f[i45].setHint(ii6.L0(2131747029));
                    } else if (i45 == 2) {
                        this.f[i45].setHint(ii6.L0(2131747034));
                    }
                    this.f[i45].setPadding(0, 0, 0, bm.M(6.0f));
                    this.f[i45].setGravity(ii6.a0 ? 5 : 3);
                    frameLayout6.addView(this.f[i45], j3f.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                    final byte b27 = 2;
                    this.f[i45].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: pa8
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
                                        pVar.H0(false);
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
                        this.N[0] = new ovb(context, this.Z0);
                        this.N[0].setText(ii6.L0(2131747030));
                        gzb.Z(this.N[0], context, R.drawable.greydivider, eyb.V6);
                        this.R.addView(this.N[0], j3f.o(-1, -2));
                    } else if (i45 == 2) {
                        this.N[1] = new ovb(context, this.Z0);
                        this.N[1].setText(ii6.L0(2131747033));
                        gzb.Z(this.N[1], context, R.drawable.greydivider_bottom, eyb.V6);
                        this.R.addView(this.N[1], j3f.o(-1, -2));
                    }
                    i45++;
                }
                Q0();
            }
        }
        return this.fragmentView;
    }

    public final void d0(String str) {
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
                    str = wf8.i(telephonyManager.getLine1Number(), false);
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
            cg4.g(e, true);
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.r0) {
            TLRPC.PaymentForm paymentForm = this.D0;
            paymentForm.password_missing = false;
            paymentForm.can_save_credentials = true;
            R0();
            return;
        }
        if (i == sv7.t0) {
            TLRPC.PaymentForm paymentForm2 = this.D0;
            paymentForm2.password_missing = true;
            paymentForm2.can_save_credentials = false;
            R0();
            return;
        }
        if (i == sv7.c1) {
            this.b1 = true;
            removeSelfFromStack();
        }
    }

    public final long f0() {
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

    public final long g0() {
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
        return si3.m(inputPeer);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ayb getResourceProvider() {
        return this.Z0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.F, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m8));
        arrayList.add(new izb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.w8));
        arrayList.add(new izb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new izb((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
                i++;
            }
        } else {
            arrayList.add(new izb((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A6));
            arrayList.add(new izb((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            wl5[] wl5VarArr = this.J;
            if (i3 >= wl5VarArr.length) {
                break;
            }
            arrayList.add(new izb(wl5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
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
            arrayList.add(new izb((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new izb(this.M, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.G6));
        arrayList.add(new izb(this.M, 0, new Class[]{cvb.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, eyb.H6));
        for (int i8 = 0; i8 < this.O.length; i8++) {
        }
        arrayList.add(new izb(this.V, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.m6));
        while (true) {
            jvb[] jvbVarArr = this.Z;
            if (i7 >= jvbVarArr.length) {
                arrayList.add(new izb(this.X, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
                arrayList.add(new izb(this.X, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.c6));
                return arrayList;
            }
            arrayList.add(new izb(jvbVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.X5));
            i7++;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String h0(ArrayList arrayList) {
        String str;
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((TLRPC.TL_labeledPrice) arrayList.get(i)).amount;
        }
        ii6.D0();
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

    public final String i0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((TLRPC.TL_labeledPrice) arrayList.get(i)).amount;
        }
        Long l = this.I0;
        if (l != null) {
            j += l.longValue();
        }
        return ii6.D0().p(j, this.D0.invoice.currency);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.H;
    }

    public final void j0() {
        int i;
        int i2;
        boolean z;
        byte b = this.v0;
        byte b2 = 3;
        byte b3 = 2;
        if (b == 0) {
            qb8 qb8Var = this.U;
            if (qb8Var != null) {
                qb8Var.d(this.J0);
                finishFragment();
                return;
            }
            if (this.D0.invoice.flexible) {
                i = 1;
            } else if (this.z0 == null && this.x0 == null) {
                i = 2;
            } else {
                if (glc.h(this.currentAccount).y != null && glc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                    glc.h(this.currentAccount).y = null;
                    glc.h(this.currentAccount).u(false);
                }
                i = glc.h(this.currentAccount).y != null ? 4 : 3;
            }
            if (i == 2 && this.z0 == null && this.x0 == null && !this.D0.additional_methods.isEmpty()) {
                N0(new oa8(this, b3));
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
                    if (glc.h(this.currentAccount).y != null && glc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        glc.h(this.currentAccount).y = null;
                        glc.h(this.currentAccount).u(false);
                    }
                    if (glc.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.y0 == null && this.z0 == null && this.x0 == null && !this.D0.additional_methods.isEmpty()) {
                    N0(new oa8(this, b3));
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
                pVar3.J0(this.b0);
                p pVar4 = this.g0;
                pVar4.U = new ib8(this);
                presentFragment(pVar4, this.T0);
                return;
            }
            qb8 qb8Var2 = this.U;
            if (qb8Var2 != null) {
                qb8Var2.c(this.x0, this.y0, this.V0, this.K0, null);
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
        int i3 = sv7.c1;
        if (z2) {
            sv7.f(this.currentAccount).n(this, i3);
        }
        sv7.f(this.currentAccount).k(i3, new Object[0]);
        if (getMessagesController().e4 != null) {
            bm.g3(new oa8(this, b2), 500L);
        } else {
            if (C0(getParentLayout(), getParentActivity()) || isFinishing()) {
                return;
            }
            finishFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k0(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, bb7 bb7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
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
        this.O0 = bb7Var;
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

    public final void l0(Context context) {
        Optional empty;
        if (getParentActivity() != null) {
            l10 l10Var = new l10();
            byte b = this.D0.invoice.test ? (byte) 3 : (byte) 1;
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                hi6.j(qs9.j(b, "Invalid environment value "));
                return;
            }
            l10Var.a = b;
            this.e = new qe4(context, hzc.a, new gzc(l10Var), c65.c);
            byte b2 = 0;
            try {
                JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                put.put("allowedPaymentMethods", new JSONArray().put(e0()));
                empty = Optional.of(put);
            } catch (JSONException unused) {
                empty = Optional.empty();
            }
            if (empty.isPresent()) {
                String jSONObject = ((JSONObject) empty.get()).toString();
                b06 b06Var = new b06();
                l7f.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
                b06Var.f = jSONObject;
                qe4 qe4Var = this.e;
                qe4Var.getClass();
                aub b3 = bub.b();
                b3.d = (char) 23705;
                b3.a = new a09(b06Var, (byte) 27);
                qe4Var.e(0, b3.a()).addOnCompleteListener(getParentActivity(), new sa8(this, b2));
            }
        }
    }

    public final void m0(TLObject tLObject, TLRPC.TL_error tL_error, TL_account.getTmpPassword gettmppassword) {
        O0(true, false);
        K0(false);
        if (tLObject != null) {
            this.w0 = true;
            glc.h(this.currentAccount).y = (TL_account.tmpPassword) tLObject;
            glc.h(this.currentAccount).u(false);
            j0();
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

    public final /* synthetic */ void n0(TL_account.Password password, byte[] bArr) {
        TLRPC.PasswordKdfAlgo passwordKdfAlgo = password.current_algo;
        byte[] c = passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow ? c1a.c(bArr, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo) : null;
        TL_account.getTmpPassword gettmppassword = new TL_account.getTmpPassword();
        gettmppassword.period = 1800;
        ds7 ds7Var = new ds7(this, gettmppassword, (byte) 6);
        TLRPC.PasswordKdfAlgo passwordKdfAlgo2 = password.current_algo;
        if (!(passwordKdfAlgo2 instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            ds7Var.run(null, tL_error);
            return;
        }
        TLRPC.TL_inputCheckPasswordSRP d = c1a.d(c, password.srp_id, password.srp_B, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo2);
        gettmppassword.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(gettmppassword, ds7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        ds7Var.run(null, tL_error2);
    }

    public final void o0(TLRPC.TL_error tL_error, TLObject tLObject, String str, TL_account.getPassword getpassword) {
        byte b = 1;
        if (tL_error != null) {
            dk.c0(this.currentAccount, tL_error, this, getpassword, new Object[0]);
            O0(true, false);
            K0(false);
            return;
        }
        TL_account.Password password = (TL_account.Password) tLObject;
        if (!TwoStepVerificationActivity.c0(password, false)) {
            dk.u0(getParentActivity(), ii6.M0(2131743378, null), true);
        } else if (password.has_password) {
            Utilities.e.b(new va8(this, password, bm.j1(str), b));
        } else {
            this.w0 = false;
            j0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            bm.f3(new wc5((Object) this, i2, (Object) intent, (byte) 26));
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
        sv7.f(this.currentAccount).b(this, sv7.r0);
        sv7.f(this.currentAccount).b(this, sv7.t0);
        if (this.v0 != 4 || this.W0) {
            sv7.f(this.currentAccount).a(this, sv7.c1);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        qb8 qb8Var = this.U;
        if (qb8Var != null) {
            qb8Var.b();
        }
        int i = 0;
        bm.u(getParentActivity(), false);
        if (!this.b1) {
            this.g1 = 2;
            if (this.a1 != null) {
                gr5 gr5Var = this.parentLayout;
                if (gr5Var != null && gr5Var.getFragmentStack() != null) {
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
                    this.a1.c(this.g1);
                }
            }
        }
        sv7.f(this.currentAccount).n(this, sv7.r0);
        sv7.f(this.currentAccount).n(this, sv7.t0);
        if (this.v0 != 4 || this.W0) {
            sv7.f(this.currentAccount).n(this, sv7.c1);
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
                cg4.g(e, true);
            }
        }
        try {
            byte b = this.v0;
            if ((b == 2 || b == 6) && (hoa.r.length() == 0 || hoa.z)) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                bm.i2();
            }
        } catch (Throwable th) {
            cg4.g(th, true);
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
            } else if (hoa.r.length() == 0 || hoa.z) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                bm.i2();
            }
        } catch (Throwable th) {
            cg4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.F;
            if (scrollView != null) {
                bm.x3(scrollView, getThemedColor(eyb.m8));
            }
            if (this.f == null) {
                return;
            }
            getThemedColor(eyb.A6);
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    gzb.l(editTextBoldCursor, 30, eyb.A6, this.Z0);
                }
                i++;
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
            bm.g3(new oa8(this, b2), 100L);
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
    public final void p0(View view, String str) {
        int i;
        TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo;
        cf9 cf9Var = this.W;
        if (cf9Var != null && !this.G) {
            this.a0 = -this.a0;
            bm.D3(this.a0, cf9Var.getTextView(), null);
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
            K0(true);
            h28 h28Var = new h28(this, view, (byte) 12);
            if (this.R0) {
                return;
            }
            O0(true, true);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_validateRequestedInfo2, new xc5(this, h28Var, tL_payments_validateRequestedInfo2, (byte) 26), (this.X0 ? 8 : 0) | 2);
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
                            N0(new gd(view, (byte) 4));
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
            if (glc.h(this.currentAccount).y != null && glc.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                glc.h(this.currentAccount).y = null;
                glc.h(this.currentAccount).u(false);
            }
            if (glc.h(this.currentAccount).y == null) {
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
                sv7.f(this.currentAccount).n(this, sv7.c1);
            }
        }
        TLRPC.User user = this.m0;
        if (user == null || user.verified) {
            P0(this.S0[0]);
            return;
        }
        String str2 = "payment_warning_" + this.m0.id;
        SharedPreferences sharedPreferences = mj7.s1(this.currentAccount).Z3;
        if (sharedPreferences.getBoolean(str2, false)) {
            P0(this.S0[0]);
            return;
        }
        sharedPreferences.edit().putBoolean(str2, true).commit();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(2131746994, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.a0("PaymentWarningText", null, 2131746993, this.q0, str);
        alertDialog$Builder.j(ii6.M0(2131751730, null), new sa8(this, b));
        showDialog(deVar);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar) {
        D0(eVar);
        return super.presentFragment(eVar);
    }

    public final void q0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resendPasswordEmail(), new eh2((byte) 0), this.X0 ? (byte) 8 : (byte) 0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ii6.M0(2131745759, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = ii6.M0(R.string.AppName, null);
        alertDialog$Builder.j(ii6.M0(2131747473, null), null);
        showDialog(deVar);
    }

    public final void r0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e Q;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            k9b.o1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.Z0);
            return;
        }
        if (!(tLObject instanceof TLRPC.PaymentReceipt) || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        p pVar = new p((TLRPC.PaymentReceipt) tLObject);
        pVar.d1 = this.d1;
        pVar.e1 = this.e1;
        Q.showAsSheet(pVar, kh0Var);
    }

    public final /* synthetic */ void s0(e41 e41Var, boolean z, TLRPC.Message[] messageArr) {
        e41Var.b();
        byte b = 0;
        if (!z) {
            TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
            tL_payments_getPaymentReceipt.msg_id = messageArr[0].id;
            tL_payments_getPaymentReceipt.peer = mj7.s1(this.currentAccount).m1(messageArr[0].peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getPaymentReceipt, new na8(this, b), 2);
            return;
        }
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        if (S != null) {
            S.presentFragment(gw1.ca(messageArr[0].id, bb7.B0(messageArr[0])));
        }
    }

    public final void t0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e Q;
        if (tLObject instanceof TLRPC.TL_payments_paymentReceiptStars) {
            k9b.o1(getParentActivity(), this.currentAccount, (TLRPC.TL_payments_paymentReceiptStars) tLObject, this.Z0);
            return;
        }
        if (!(tLObject instanceof TLRPC.PaymentReceipt) || (Q = LaunchActivity.Q()) == null) {
            return;
        }
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        p pVar = new p((TLRPC.PaymentReceipt) tLObject);
        pVar.d1 = this.d1;
        pVar.e1 = this.e1;
        Q.showAsSheet(pVar, kh0Var);
    }

    public final /* synthetic */ void u0(e41 e41Var, boolean z, TLRPC.Message message) {
        e41Var.b();
        if (!z) {
            TLRPC.TL_payments_getPaymentReceipt tL_payments_getPaymentReceipt = new TLRPC.TL_payments_getPaymentReceipt();
            tL_payments_getPaymentReceipt.msg_id = message.id;
            tL_payments_getPaymentReceipt.peer = mj7.s1(this.currentAccount).m1(message.peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getPaymentReceipt, new na8(this, (byte) 3), 2);
            return;
        }
        org.telegram.ui.ActionBar.e S = LaunchActivity.S();
        if (S != null) {
            S.presentFragment(gw1.ca(message.id, bb7.B0(message)));
        }
    }

    public final /* synthetic */ void v0(TLRPC.TL_error tL_error, TLRPC.TL_payments_sendPaymentForm tL_payments_sendPaymentForm) {
        dk.c0(this.currentAccount, tL_error, this, tL_payments_sendPaymentForm, new Object[0]);
        K0(false);
        O0(false, false);
        this.b1 = true;
        this.g1 = 4;
        rb8 rb8Var = this.a1;
        if (rb8Var != null) {
            rb8Var.c(4);
        }
    }

    public final /* synthetic */ void w0(TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo) {
        this.F0 = tL_payments_validatedRequestedInfo;
        byte b = 0;
        if (this.D0.saved_info != null && !this.U0) {
            TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
            tL_payments_clearSavedInfo.info = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_clearSavedInfo, new eh2(b), this.X0 ? 8 : 0);
        }
        j0();
        K0(false);
        O0(true, false);
    }

    public final /* synthetic */ void x0(TLObject tLObject, TLRPC.TL_error tL_error) {
        K0(false);
        O0(true, false);
        if (tL_error != null) {
            String str = tL_error.text;
            str.getClass();
            switch (str) {
                case "ADDRESS_CITY_INVALID":
                    L0(2);
                    break;
                case "ADDRESS_STREET_LINE1_INVALID":
                    L0(0);
                    break;
                case "ADDRESS_COUNTRY_INVALID":
                    L0(4);
                    break;
                case "REQ_INFO_NAME_INVALID":
                    L0(6);
                    break;
                case "ADDRESS_POSTCODE_INVALID":
                    L0(5);
                    break;
                case "ADDRESS_STATE_INVALID":
                    L0(3);
                    break;
                case "REQ_INFO_PHONE_INVALID":
                    L0(9);
                    break;
                case "ADDRESS_STREET_LINE2_INVALID":
                    L0(1);
                    break;
                case "REQ_INFO_EMAIL_INVALID":
                    L0(7);
                    break;
                default:
                    dk.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    break;
            }
        }
    }

    public final void y0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new fa1((byte) 8, this, z), 8);
            return;
        }
        O0(true, false);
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
            j0();
            return;
        }
        if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                M0(ii6.M0(R.string.AppName, null), ii6.M0(2131747087, null));
                return;
            } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                M0(ii6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.z(tL_error.text).intValue();
                M0(ii6.M0(R.string.AppName, null), ii6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? ii6.G(intValue, "Seconds", new Object[0]) : ii6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        this.d0 = Utilities.z(tL_error.text).intValue();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ii6.M0(2131747473, null), new ht6(this, str, (byte) 18));
        String M0 = ii6.M0(2131742278, null);
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = ii6.M0(2131742279, null);
        Dialog showDialog = showDialog(deVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    public final /* synthetic */ void z0(boolean z, String str, String str2, TL_account.updatePasswordSettings updatepasswordsettings) {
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
        updatepasswordsettings.new_settings.new_password_hash = c1a.b(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
        if (updatepasswordsettings.new_settings.new_password_hash == null) {
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "ALGO_INVALID";
            ik1Var.run(null, tL_error2);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(updatepasswordsettings, ik1Var, 10);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        D0(eVar);
        return super.presentFragment(eVar, z);
    }

    public p(TLRPC.PaymentForm paymentForm, bb7 bb7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.H = true;
        this.J = new wl5[3];
        this.K = new ArrayList();
        this.L = new ama[3];
        this.N = new ovb[3];
        this.O = new wwb[2];
        this.Z = new jvb[7];
        this.a0 = -4.5f;
        this.d0 = 6;
        this.W0 = true;
        k0(null, paymentForm, bb7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public p(TLRPC.InputInvoice inputInvoice, TLRPC.PaymentForm paymentForm, bb7 bb7Var, String str, int i, TLRPC.TL_payments_validatedRequestedInfo tL_payments_validatedRequestedInfo, TLRPC.TL_shippingOption tL_shippingOption, Long l, String str2, String str3, TLRPC.TL_payments_validateRequestedInfo tL_payments_validateRequestedInfo, boolean z, TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.H = true;
        this.J = new wl5[3];
        this.K = new ArrayList();
        this.L = new ama[3];
        this.N = new ovb[3];
        this.O = new wwb[2];
        this.Z = new jvb[7];
        this.a0 = -4.5f;
        this.d0 = 6;
        k0(inputInvoice, paymentForm, bb7Var, str, i, tL_payments_validatedRequestedInfo, tL_shippingOption, l, str2, str3, tL_payments_validateRequestedInfo, z, tL_inputPaymentCredentialsGooglePay, eVar, z2);
    }

    public p(TLRPC.PaymentForm paymentForm, TLRPC.InputInvoice inputInvoice, org.telegram.ui.ActionBar.e eVar) {
        this(inputInvoice, paymentForm, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.W0 = true;
    }
}
