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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class m extends org.telegram.ui.ActionBar.e implements ss7 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public anc C0;
    public boolean D0;
    public oy2 E0;
    public String F0;
    public hqd G0;
    public boolean H;
    public final lqd H0;
    public ScrollView I;
    public asd I0;
    public boolean J;
    public ymc J0;
    public boolean K;
    public zvc K0;
    public TextView L;
    public Long L0;
    public final xi5[] M;
    public fje M0;
    public final ArrayList N;
    public f4c N0;
    public final iga[] O;
    public String O0;
    public vre P;
    public String P0;
    public final hse[] Q;
    public JSONObject Q0;
    public final pte[] R;
    public z77 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public tse V;
    public String[] V0;
    public lw3 W;
    public boolean W0;
    public q88 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public qa9 Z;
    public boolean Z0;
    public final ArrayList a;
    public p88 a0;
    public boolean a1;
    public final HashMap b;
    public s88 b0;
    public boolean b1;
    public final HashMap c;
    public final cse[] c0;
    public wue c1;
    public final HashMap d;
    public float d0;
    public r88 d1;
    public fd4 e;
    public led e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public g2c f1;
    public int g0;
    public yjf g1;
    public h79[] h;
    public r78 h0;
    public yjf h1;
    public boolean i0;
    public u12 i1;
    public m j0;
    public int j1;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public t7 n;
    public String n0;
    public boolean o0;
    public s8d p0;
    public boolean q0;
    public ex2 r;
    public boolean r0;
    public ex2 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public c88 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public m(lqd lqdVar) {
        super(null);
        fje fjeVar;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new xi5[3];
        this.N = new ArrayList();
        this.O = new iga[3];
        this.Q = new hse[3];
        this.R = new pte[2];
        this.c0 = new cse[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        iqd iqdVar = new iqd();
        this.G0 = iqdVar;
        this.H0 = lqdVar;
        iqdVar.bot_id = lqdVar.bot_id;
        iqdVar.invoice = lqdVar.invoice;
        iqdVar.provider_id = lqdVar.provider_id;
        iqdVar.users = lqdVar.users;
        this.K0 = lqdVar.shipping;
        long j = lqdVar.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        s8d b2 = getMessagesController().b2(Long.valueOf(lqdVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = lqdVar.title;
        if (lqdVar.info != null) {
            this.M0 = new fje();
            if (this.R0 != null) {
                i2c i2cVar = new i2c();
                i2cVar.peer = getMessagesController().n1(lqdVar.bot_id);
                fjeVar = this.M0;
                fjeVar.invoice = i2cVar;
            } else {
                m2c m2cVar = new m2c();
                m2cVar.slug = this.S0;
                fjeVar = this.M0;
                fjeVar.invoice = m2cVar;
            }
            fjeVar.info = lqdVar.info;
        }
        this.B0 = lqdVar.credentials_title;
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

    public final void A0(c41 c41Var, boolean z, fac facVar) {
        c41Var.b();
        if (!z) {
            phe pheVar = new phe();
            pheVar.msg_id = facVar.id;
            pheVar.peer = gg7.w1(this.currentAccount).p1(facVar.peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(pheVar, new s78(this, (byte) 3), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(wu1.qa(facVar.id, z77.E0(facVar)));
        }
    }

    public final /* synthetic */ void B0(jxb jxbVar, uie uieVar) {
        sk.c0(this.currentAccount, jxbVar, this, uieVar, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        r88 r88Var = this.d1;
        if (r88Var != null) {
            r88Var.d(4);
        }
    }

    public final void C0(asd asdVar) {
        this.I0 = asdVar;
        if (this.G0.saved_info != null && !this.X0) {
            vge vgeVar = new vge();
            vgeVar.info = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(vgeVar, new mf1((byte) 2), this.a1 ? 8 : 0);
        }
        p0();
        R0(false);
        V0(true, false);
    }

    public final /* synthetic */ void D0(jxb jxbVar, TLObject tLObject) {
        R0(false);
        V0(true, false);
        if (jxbVar != null) {
            String str = jxbVar.text;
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
                    sk.c0(this.currentAccount, jxbVar, this, tLObject, new Object[0]);
                    break;
            }
        }
    }

    public final void E0(jxb jxbVar, boolean z, TLObject tLObject, String str) {
        if (jxbVar != null && "SRP_ID_INVALID".equals(jxbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new twd(), new x91(this, z, (byte) 8), 8);
            return;
        }
        V0(true, false);
        if (z) {
            led ledVar = this.e0;
            ledVar.has_password = false;
            ledVar.current_algo = null;
            this.X.Y(ledVar);
            finishFragment();
            return;
        }
        if (jxbVar == null) {
            if (!loa.d(flb.b, tLObject) || getParentActivity() == null) {
                return;
            }
            p0();
            return;
        }
        if (!jxbVar.text.equals("EMAIL_UNCONFIRMED") && !jxbVar.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (jxbVar.text.equals("EMAIL_INVALID")) {
                T0(rf6.M0(R.string.AppName, null), rf6.M0(2131746977, null));
                return;
            } else if (!jxbVar.text.startsWith("FLOOD_WAIT")) {
                T0(rf6.M0(R.string.AppName, null), jxbVar.text);
                return;
            } else {
                int intValue = Utilities.A(jxbVar.text).intValue();
                T0(rf6.M0(R.string.AppName, null), rf6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? rf6.G(intValue, "Seconds", new Object[0]) : rf6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        this.g0 = Utilities.A(jxbVar.text).intValue();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(rf6.M0(2131747363, null), new jk6(this, str, (byte) 21));
        String M0 = rf6.M0(2131742130, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = rf6.M0(2131742131, null);
        Dialog showDialog = showDialog(bfVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    public final void F0(boolean z, String str, String str2, fzd fzdVar) {
        vj1 vj1Var = new vj1((Object) this, z, (Object) str, (byte) 13);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(fzdVar, vj1Var, 10);
            return;
        }
        byte[] k12 = pm.k1(str2);
        umc umcVar = this.e0.new_algo;
        if (!(umcVar instanceof vmc)) {
            jxb jxbVar = new jxb();
            jxbVar.text = "PASSWORD_HASH_INVALID";
            vj1Var.run(null, jxbVar);
            return;
        }
        fzdVar.new_settings.new_password_hash = k8i.b(k12, (vmc) umcVar);
        if (fzdVar.new_settings.new_password_hash == null) {
            jxb jxbVar2 = new jxb();
            jxbVar2.text = "ALGO_INVALID";
            vj1Var.run(null, jxbVar2);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(fzdVar, vj1Var, 10);
    }

    public final /* synthetic */ void H0(jxb jxbVar, TLMethod tLMethod) {
        R0(false);
        V0(true, false);
        if (jxbVar != null) {
            sk.c0(this.currentAccount, jxbVar, this, tLMethod, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new twd(), new s78(this, (byte) 0), 10);
    }

    public final boolean J0(fo5 fo5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (fo5Var != null) {
                ArrayList arrayList = new ArrayList(fo5Var.getFragmentStack());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj;
                    if (eVar instanceof m) {
                        eVar.removeSelfFromStack();
                    }
                }
                return true;
            }
            return false;
        }
        String str = this.p0.username;
        if (((str != null && str.equalsIgnoreCase((String) getMessagesController().r4.W0.g) && this.S0 == null) || (this.S0 != null && ((String) getMessagesController().r4.Y0.g) != null && Objects.equals(this.S0, (String) getMessagesController().r4.Y0.g))) && fo5Var != null) {
            ArrayList arrayList2 = new ArrayList(fo5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof wu1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) fo5Var).T(premiumPreviewFragment, !isFinishing());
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
        pm.x1(this.fragmentView);
        if (eVar instanceof m) {
            m mVar = (m) eVar;
            mVar.d1 = this.d1;
            mVar.c1 = this.c1;
            mVar.b1 = this.b1;
            mVar.C0 = this.C0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0232, code lost:
    
        if (r9 == false) goto L101;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L0() {
        Integer num;
        Integer num2;
        boolean z;
        Integer num3;
        boolean z2;
        String[] split = this.f[1].getText().toString().split("/");
        if (split.length == 2) {
            Integer A = Utilities.A(split[0]);
            num2 = Utilities.A(split[1]);
            num = A;
        } else {
            num = null;
            num2 = null;
        }
        be1 be1Var = new be1(this.f[0].getText().toString(), num, num2, this.f[3].getText().toString(), this.f[2].getText().toString(), null, null, null, null, this.f[5].getText().toString(), this.f[4].getText().toString(), null, null, null, null, null, null);
        this.B0 = be1Var.c() + " *" + be1Var.d();
        boolean z3 = num != null && num2 != null && zhf.h(this.currentAccount).d().startsWith("7") && "smartglocal".equals(this.G0.native_provider) && (num2.intValue() > 22 || (num2.intValue() == 22 && num.intValue() > 1));
        String str = (String) be1Var.a;
        if (!yai.d(str)) {
            String replaceAll = str.trim().replaceAll("\\s+|-", "");
            if (!yai.d(replaceAll) && replaceAll != null) {
                int i = 0;
                while (true) {
                    if (i >= replaceAll.length()) {
                        int length = replaceAll.length() - 1;
                        boolean z4 = true;
                        int i2 = 0;
                        while (true) {
                            if (length >= 0) {
                                char charAt = replaceAll.charAt(length);
                                if (!Character.isDigit(charAt)) {
                                    break;
                                }
                                int parseInt = Integer.parseInt(String.valueOf(charAt));
                                boolean z5 = !z4;
                                if (!z4) {
                                    parseInt <<= 1;
                                }
                                if (parseInt > 9) {
                                    parseInt -= 9;
                                }
                                i2 += parseInt;
                                length--;
                                z4 = z5;
                            } else if (i2 % 10 == 0) {
                                String c = be1Var.c();
                                byte b = 16;
                                if (!"American Express".equals(c) ? !(!"Diners Club".equals(c) ? replaceAll.length() != 16 : replaceAll.length() != 14) : replaceAll.length() == 15) {
                                    if (!z3) {
                                        Object obj = be1Var.m;
                                        Integer num4 = (Integer) obj;
                                        if (num4 != null && num4.intValue() >= 1 && num4.intValue() <= 12) {
                                            Object obj2 = be1Var.n;
                                            Integer num5 = (Integer) obj2;
                                            if (num5 != null) {
                                                int a = tsh.a(num5.intValue());
                                                if (bj5.I == null) {
                                                    bj5.I = new bj5(b);
                                                }
                                                if (a >= Calendar.getInstance().get(1)) {
                                                    Integer num6 = (Integer) obj;
                                                    if (num6 != null && num6.intValue() >= 1 && num6.intValue() <= 12 && (num3 = (Integer) obj2) != null) {
                                                        int a2 = tsh.a(num3.intValue());
                                                        if (bj5.I == null) {
                                                            bj5.I = new bj5(b);
                                                        }
                                                        if (a2 >= Calendar.getInstance().get(1)) {
                                                            int intValue = ((Integer) obj2).intValue();
                                                            int intValue2 = ((Integer) obj).intValue();
                                                            int a3 = tsh.a(intValue);
                                                            if (bj5.I == null) {
                                                                bj5.I = new bj5(b);
                                                            }
                                                            if (a3 >= Calendar.getInstance().get(1)) {
                                                                if (bj5.I == null) {
                                                                    bj5.I = new bj5(b);
                                                                }
                                                                Calendar calendar = Calendar.getInstance();
                                                                if (tsh.a(intValue) != calendar.get(1) || intValue2 >= calendar.get(2) + 1) {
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
                                    String str2 = (String) be1Var.b;
                                    if (!yai.d(str2)) {
                                        String trim = str2.trim();
                                        String c2 = be1Var.c();
                                        boolean z6 = (c2 == null && trim.length() >= 3 && trim.length() <= 4) || ("American Express".equals(c2) && trim.length() == 4) || trim.length() == 3;
                                        if (trim != null) {
                                            int i3 = 0;
                                            while (true) {
                                                if (i3 < trim.length()) {
                                                    if (!Character.isDigit(trim.charAt(i3))) {
                                                        break;
                                                    } else {
                                                        i3++;
                                                    }
                                                } else if (z6) {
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
                                                            je8 je8Var = new je8(new fk7((byte) 28), (byte) 23);
                                                            fk7.c1(str3);
                                                            f88 f88Var = new f88(this);
                                                            try {
                                                                fk7.c1(str3);
                                                                new igb(je8Var, str3, be1Var, f88Var).execute(new Void[0]);
                                                            } catch (t60 e) {
                                                                f88Var.a(e);
                                                            }
                                                        } else if ("smartglocal".equals(this.G0.native_provider)) {
                                                            new k88(this, be1Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                                        }
                                                        return;
                                                    } catch (Exception e2) {
                                                        qe4.g(e2, true);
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
                    } else if (!Character.isDigit(replaceAll.charAt(i))) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        }
        S0(0);
    }

    public final void M0() {
        String str;
        if (this.U0) {
            return;
        }
        V0(false, true);
        uie uieVar = new uie();
        g2c g2cVar = this.f1;
        if (g2cVar != null) {
            uieVar.invoice = g2cVar;
        } else if (this.R0 != null) {
            i2c i2cVar = new i2c();
            i2cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
            i2cVar.msg_id = this.R0.j1();
            uieVar.invoice = i2cVar;
        } else {
            m2c m2cVar = new m2c();
            m2cVar.slug = this.S0;
            uieVar.invoice = m2cVar;
        }
        uieVar.form_id = this.G0.form_id;
        if (zhf.h(this.currentAccount).y == null || this.C0 == null) {
            f4c f4cVar = this.N0;
            if (f4cVar != null) {
                uieVar.credentials = f4cVar;
            } else {
                e4c e4cVar = new e4c();
                uieVar.credentials = e4cVar;
                e4cVar.save = this.Y0;
                e4cVar.data = new nub();
                uieVar.credentials.data.data = this.A0;
            }
        } else {
            g4c g4cVar = new g4c();
            uieVar.credentials = g4cVar;
            g4cVar.id = this.C0.id;
            g4cVar.tmp_password = zhf.h(this.currentAccount).y.tmp_password;
        }
        asd asdVar = this.I0;
        if (asdVar != null && (str = asdVar.id) != null) {
            uieVar.requested_info_id = str;
            uieVar.flags |= 1;
        }
        zvc zvcVar = this.K0;
        if (zvcVar != null) {
            uieVar.shipping_option_id = zvcVar.id;
            uieVar.flags |= 2;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            uieVar.tip_amount = l != null ? l.longValue() : 0L;
            uieVar.flags |= 4;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(uieVar, new pa7(this, uieVar, (byte) 8), (this.a1 ? 8 : 0) | 2);
    }

    public final void N0() {
        fje fjeVar;
        if (this.U0) {
            return;
        }
        V0(true, true);
        fje fjeVar2 = new fje();
        this.M0 = fjeVar2;
        g2c g2cVar = this.f1;
        if (g2cVar != null) {
            fjeVar2.invoice = g2cVar;
        } else {
            if (this.R0 != null) {
                i2c i2cVar = new i2c();
                i2cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
                i2cVar.msg_id = this.R0.j1();
                fjeVar = this.M0;
                fjeVar.invoice = i2cVar;
            } else {
                m2c m2cVar = new m2c();
                m2cVar.slug = this.S0;
                fjeVar = this.M0;
                fjeVar.invoice = m2cVar;
            }
            fjeVar2 = fjeVar;
        }
        fjeVar2.save = this.X0;
        fjeVar2.info = new zmc();
        if (this.G0.invoice.name_requested) {
            this.M0.info.name = this.f[6].getText().toString();
            this.M0.info.flags |= 1;
        }
        if (this.G0.invoice.phone_requested) {
            this.M0.info.phone = "+" + this.f[8].getText().toString() + this.f[9].getText().toString();
            zmc zmcVar = this.M0.info;
            zmcVar.flags = zmcVar.flags | 2;
        }
        byte b = 7;
        if (this.G0.invoice.email_requested) {
            this.M0.info.email = this.f[7].getText().toString().trim();
            this.M0.info.flags |= 4;
        }
        if (this.G0.invoice.shipping_address_requested) {
            this.M0.info.shipping_address = new mpc();
            this.M0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.M0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.M0.info.shipping_address.city = this.f[2].getText().toString();
            this.M0.info.shipping_address.state = this.f[3].getText().toString();
            mpc mpcVar = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            mpcVar.country_iso2 = str;
            mpcVar.post_code = this.f[5].getText().toString();
            this.M0.info.flags |= 8;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(this.M0, new pa7(this, this.M0, b), (this.a1 ? 8 : 0) | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        byte b = 2;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                lw3 lw3Var = this.W;
                try {
                    lw3Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pm.F3(2.5f, lw3Var, null);
                return;
            } else {
                V0(true, true);
                tvd tvdVar = new tvd();
                tvdVar.code = text;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tvdVar, new s78(this, b), 10);
                return;
            }
        }
        fzd fzdVar = new fzd();
        if (z) {
            this.n.setVisibility(0);
            med medVar = new med();
            fzdVar.new_settings = medVar;
            medVar.flags = 2;
            medVar.email = "";
            fzdVar.password = new s0c();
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
                    Toast.makeText(getParentActivity(), rf6.M0(2131746978, null), 0).show();
                } catch (Exception e) {
                    qe4.g(e, true);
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
            fzdVar.password = new s0c();
            med medVar2 = new med();
            fzdVar.new_settings = medVar2;
            int i = medVar2.flags;
            medVar2.flags = i | 1;
            medVar2.hint = "";
            medVar2.new_algo = this.e0.new_algo;
            medVar2.flags = i | 3;
            medVar2.email = obj2.trim();
            str = obj2;
        }
        V0(true, true);
        Utilities.e.b(new sd7((Object) this, z, (Object) str, (Object) obj, (Object) fzdVar, (byte) 15));
    }

    public final void P0(zmc zmcVar) {
        mpc mpcVar = zmcVar.shipping_address;
        cse[] cseVarArr = this.c0;
        if (mpcVar != null) {
            String str = mpcVar.street_line1;
            String str2 = mpcVar.street_line2;
            String str3 = mpcVar.city;
            String str4 = mpcVar.state;
            String str5 = mpcVar.country_iso2;
            String str6 = mpcVar.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            dd8.r(sb, ", ", str4, ", ", str5);
            cseVarArr[2].b(R.drawable.msg_payment_address, c50.k(sb, ", ", str6), rf6.M0(2131746913, null), true);
        }
        cseVarArr[2].setVisibility(zmcVar.shipping_address != null ? 0 : 8);
        String str7 = zmcVar.name;
        if (str7 != null) {
            cseVarArr[3].b(R.drawable.msg_contacts, str7, rf6.M0(2131746944, null), true);
        }
        cseVarArr[3].setVisibility(zmcVar.name != null ? 0 : 8);
        if (zmcVar.phone != null) {
            cseVarArr[4].b(R.drawable.msg_calls, oc8.g().f(zmcVar.phone), rf6.M0(2131746942, null), (zmcVar.email == null && this.K0 == null) ? false : true);
        }
        cseVarArr[4].setVisibility(zmcVar.phone != null ? 0 : 8);
        String str8 = zmcVar.email;
        if (str8 != null) {
            cseVarArr[5].b(R.drawable.msg_mention, str8, rf6.M0(2131746947, null), this.K0 != null);
        }
        cseVarArr[5].setVisibility(zmcVar.email != null ? 0 : 8);
    }

    public final void Q0(led ledVar) {
        if (ledVar == null || !ledVar.has_password) {
            this.e0 = ledVar;
            this.f0 = (ledVar == null || TextUtils.isEmpty(ledVar.email_unconfirmed_pattern)) ? false : true;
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
        cse cseVar = this.c0[0];
        if (cseVar != null) {
            cseVar.setEnabled(!this.T0);
        }
    }

    public final void S0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        pm.F3(2.5f, editTextBoldCursor, null);
    }

    public final void T0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    public final void U0(Runnable runnable) {
        Integer valueOf = Integer.valueOf(R.drawable.msg_payment_card);
        sy0 j = qp8.j(getParentActivity(), false, 1, null);
        j.R = rf6.M0(2131746946, null);
        j.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        anc ancVar = this.C0;
        if (ancVar != null) {
            arrayList.add(ancVar.title);
            arrayList2.add(valueOf);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(valueOf);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<anc> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            anc ancVar2 = arrayList4.get(i);
            i++;
            anc ancVar3 = ancVar2;
            anc ancVar4 = this.C0;
            if (ancVar4 == null || !Objects.equals(ancVar3.id, ancVar4.id)) {
                arrayList.add(ancVar3.title);
                arrayList2.add(valueOf);
                arrayList3.add(ancVar3);
            }
        }
        ArrayList<ymc> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            ymc ymcVar = arrayList5.get(i2);
            i2++;
            arrayList.add(ymcVar.title);
            arrayList2.add(Integer.valueOf(R.drawable.msg_payment_provider));
        }
        arrayList.add(rf6.M0(2131746945, null));
        arrayList2.add(Integer.valueOf(R.drawable.msg_addbot));
        int[] iArr = new int[arrayList2.size()];
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        ji jiVar = new ji(this, runnable, arrayList3, arrayList, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = jiVar;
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
                    animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<ex2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ex2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ex2, Float>) property3, 1.0f));
                } else {
                    this.Y.setVisibility(0);
                    this.a0.setEnabled(true);
                    AnimatorSet animatorSet3 = this.w;
                    ex2 ex2Var = this.s;
                    Property property4 = View.SCALE_X;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ex2Var, (Property<ex2, Float>) property4, 0.1f);
                    ex2 ex2Var2 = this.s;
                    Property property5 = View.SCALE_Y;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ex2Var2, (Property<ex2, Float>) property5, 0.1f);
                    ex2 ex2Var3 = this.s;
                    Property property6 = View.ALPHA;
                    animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ex2Var3, (Property<ex2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property6, 1.0f));
                }
                this.w.addListener(new l88(this, z2, b));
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
            animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<ex2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<ex2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<ex2, Float>) property9, 1.0f));
        } else if (this.x != null) {
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.r, (Property<ex2, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<ex2, Float>) View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<ex2, Float>) View.ALPHA, 0.0f));
        } else {
            this.n.getContentView().setVisibility(0);
            this.n.setEnabled(true);
            AnimatorSet animatorSet6 = this.w;
            ex2 ex2Var4 = this.r;
            Property property10 = View.SCALE_X;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ex2Var4, (Property<ex2, Float>) property10, 0.1f);
            ex2 ex2Var5 = this.r;
            Property property11 = View.SCALE_Y;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ex2Var5, (Property<ex2, Float>) property11, 0.1f);
            ex2 ex2Var6 = this.r;
            Property property12 = View.ALPHA;
            animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ex2Var6, (Property<ex2, Float>) property12, 0.0f));
            if (!isFinishing()) {
                this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property12, 1.0f));
            }
        }
        this.w.addListener(new l88(this, z2, b2));
        this.w.setDuration(150L);
        this.w.start();
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131746886, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.a0("PaymentTransactionMessage2", null, 2131746887, str, this.t0, this.u0));
        alertDialog$Builder.j(rf6.M0(2131751694, null), new w78(this, (byte) 5));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        showDialog(bfVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            hse[] hseVarArr = this.Q;
            if (hseVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                led ledVar = this.e0;
                ArrayList arrayList = this.N;
                xi5[] xi5VarArr = this.M;
                pte[] pteVarArr = this.R;
                if (ledVar == null) {
                    V0(true, true);
                    hseVarArr[2].setVisibility(8);
                    pteVarArr[0].setVisibility(8);
                    pteVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    xi5VarArr[0].setVisibility(8);
                    xi5VarArr[1].setVisibility(8);
                    hseVarArr[0].setVisibility(8);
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
                    hseVarArr[2].setVisibility(8);
                    pteVarArr[0].setVisibility(8);
                    pteVarArr[1].setVisibility(8);
                    hseVarArr[1].setText(rf6.M0(2131746923, null));
                    this.W.setVisibility(8);
                    xi5VarArr[0].setVisibility(0);
                    xi5VarArr[1].setVisibility(0);
                    hseVarArr[0].setVisibility(0);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(0);
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((View) arrayList.get(i4)).setVisibility(0);
                    }
                    return;
                }
                hse hseVar = hseVarArr[2];
                String str = this.e0.email_unconfirmed_pattern;
                if (str == null) {
                    str = "";
                }
                hseVar.setText(rf6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                hseVarArr[2].setVisibility(0);
                pteVarArr[0].setVisibility(0);
                pteVarArr[1].setVisibility(0);
                this.W.setVisibility(0);
                hseVarArr[1].setText("");
                xi5VarArr[0].setVisibility(8);
                xi5VarArr[1].setVisibility(8);
                hseVarArr[0].setVisibility(8);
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
        hse[] hseVarArr = this.Q;
        if (hseVarArr[0] != null) {
            iga[] igaVarArr = this.O;
            if (igaVarArr[2] != null) {
                hqd hqdVar = this.G0;
                if ((!hqdVar.password_missing && !hqdVar.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    hseVarArr[0].setVisibility(8);
                    iga igaVar = igaVarArr[2];
                    bwe.Z(igaVar, igaVar.getContext(), R.drawable.greydivider_bottom, ave.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131746953, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = rf6.M0(2131746952, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        hseVarArr[0].getTextView().setMovementMethod(new lm((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new g41(this, (byte) 11), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                hseVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                hseVarArr[0].setVisibility(0);
                iga igaVar2 = igaVarArr[2];
                bwe.Z(igaVar2, igaVar2.getContext(), R.drawable.greydivider, ave.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = o0(this.x0);
        this.V.a(rf6.M0(2131746885, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(rf6.a0("PaymentCheckoutPay", null, 2131746943, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(ave.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    ave.B1(themedColor, textView2.getBackground());
                    bwe.X(textView2, ave.Oi, this.c1);
                } else {
                    ave.B1(536870911 & themedColor, textView2.getBackground());
                    bwe.X(textView2, ave.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.D6));
        hashSet.add(Integer.valueOf(ave.v6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.y7));
        hashSet.add(Integer.valueOf(ave.x7));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0309, code lost:
    
        if (r15.email_requested == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0fe0, code lost:
    
        if (r14.email_requested == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:652:0x1a54, code lost:
    
        if (r0 != null) goto L634;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05f8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x078e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x07c5  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x1c06  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0495  */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v103, types: [s8d] */
    /* JADX WARN: Type inference failed for: r4v117 */
    /* JADX WARN: Type inference failed for: r4v118 */
    /* JADX WARN: Type inference failed for: r4v136, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v158 */
    /* JADX WARN: Type inference failed for: r4v97, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r8v208, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v209, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        zmc zmcVar;
        char c;
        hqd hqdVar;
        SpannableStringBuilder spannableStringBuilder;
        byte b;
        byte b2;
        byte b3;
        zmc zmcVar2;
        boolean z;
        int i;
        byte b4;
        int i2;
        int i3;
        p8c p8cVar;
        iga igaVar;
        zmc zmcVar3;
        zmc zmcVar4;
        String str2;
        String str3;
        TelephonyManager telephonyManager;
        FrameLayout frameLayout;
        int i4;
        byte b5;
        byte b6;
        byte b7;
        mpc mpcVar;
        mpc mpcVar2;
        mpc mpcVar3;
        mpc mpcVar4;
        mpc mpcVar5;
        mpc mpcVar6;
        String str4;
        String str5;
        BufferedReader bufferedReader;
        switch (this.y0) {
            case 0:
                this.actionBar.setTitle(rf6.L0(2131746907));
                break;
            case 1:
                this.actionBar.setTitle(rf6.L0(2131746906));
                break;
            case 2:
            case 3:
                ymc ymcVar = this.J0;
                if (ymcVar != null && !TextUtils.isEmpty(ymcVar.title)) {
                    this.actionBar.setTitle(this.J0.title);
                    break;
                } else {
                    this.actionBar.setTitle(rf6.L0(2131746957));
                    break;
                }
                break;
            case 4:
                boolean z2 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z2) {
                    aVar.setTitle("Test ".concat(rf6.L0(2131746950)));
                    break;
                } else {
                    aVar.setTitle(rf6.L0(2131746950));
                    break;
                }
            case 5:
                boolean z3 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z3) {
                    aVar2.setTitle("Test ".concat(rf6.L0(2131746914)));
                    break;
                } else {
                    aVar2.setTitle(rf6.L0(2131746914));
                    break;
                }
            case 6:
                this.actionBar.setTitle(rf6.L0(2131746925));
                break;
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 21));
        t6 y = this.actionBar.y();
        byte b8 = this.y0;
        int i5 = 6;
        final byte b9 = 3;
        if (b8 == 0 || b8 == 1 || b8 == 2 || b8 == 3 || b8 == 4 || b8 == 6) {
            this.n = y.g(1, R.drawable.ic_ab_done, pm.M(56.0f), rf6.L0(2131751277));
            ex2 ex2Var = new ex2(context, 1);
            this.r = ex2Var;
            ex2Var.setAlpha(0.0f);
            this.r.setScaleX(0.1f);
            this.r.setScaleY(0.1f);
            this.r.setVisibility(4);
            this.n.addView(this.r, g2i.c(-1.0f, -1));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.fragmentView = frameLayout2;
        bwe.h(ave.U6, getResourceProvider(), frameLayout2);
        ScrollView scrollView = new ScrollView(context);
        this.I = scrollView;
        scrollView.setFillViewport(true);
        pm.z3(this.I, getThemedColor(ave.m8));
        frameLayout2.addView(this.I, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, this.y0 == 4 ? 48.0f : 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        int i6 = 0;
        this.U.setClipChildren(false);
        int i7 = -2;
        this.I.addView(this.U, new FrameLayout.LayoutParams(-1, -2));
        byte b10 = this.y0;
        String str6 = "";
        int i8 = 1;
        byte b11 = 9;
        Drawable drawable = null;
        if (b10 == 0) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(context.getResources().getAssets().open("countries.txt")));
            } catch (Exception e) {
                e = e;
                i = i6;
            }
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    String[] split = readLine.split(";");
                    this.a.add(i6, split[2]);
                    i = i6;
                    try {
                        this.b.put(split[2], split[i]);
                        this.c.put(split[i], split[2]);
                        hashMap2.put(split[1], split[2]);
                        if (split.length > 3) {
                            this.d.put(split[i], split[3]);
                        }
                        hashMap.put(split[1], split[2]);
                        i6 = i;
                    } catch (Exception e2) {
                        e = e2;
                    }
                } else {
                    i = i6;
                    bufferedReader.close();
                    Collections.sort(this.a, new wa((byte) 9));
                    b4 = 10;
                    this.f = new EditTextBoldCursor[10];
                    i2 = i;
                    while (i2 < b4) {
                        if (i2 == 0) {
                            this.M[i] = new xi5(context, this.c1);
                            bwe.h(ave.X5, getResourceProvider(), this.M[i]);
                            this.M[i].setText(rf6.L0(2131746913));
                            this.U.addView(this.M[i], g2i.o(-1, -2));
                        } else if (i2 == i5) {
                            this.O[i] = new iga(context, drawable);
                            this.U.addView(this.O[i], g2i.o(-1, -2));
                            this.M[i8] = new xi5(context, this.c1);
                            bwe.h(ave.X5, getResourceProvider(), this.M[i8]);
                            this.M[i8].setText(rf6.L0(2131746903));
                            this.U.addView(this.M[i8], g2i.o(-1, -2));
                        }
                        if (i2 == 8) {
                            ?? linearLayout2 = new LinearLayout(context);
                            ?? r8 = i;
                            linearLayout2.setClipChildren(r8);
                            linearLayout2.setOrientation(r8 == true ? 1 : 0);
                            this.U.addView(linearLayout2, g2i.o(-1, 50));
                            bwe.h(ave.X5, getResourceProvider(), linearLayout2);
                            frameLayout = linearLayout2;
                        } else if (i2 == b11) {
                            frameLayout = (ViewGroup) this.f[8].getParent();
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            this.U.addView(frameLayout, g2i.o(-1, 50));
                            int i9 = ave.X5;
                            bwe.h(i9, getResourceProvider(), frameLayout);
                            int i10 = i2 != 5 ? i8 : 0;
                            if (i10 != 0) {
                                if (i2 == 7 && !this.G0.invoice.phone_requested) {
                                    i4 = i5;
                                } else if (i2 == i5) {
                                    p8c p8cVar2 = this.G0.invoice;
                                    i4 = i5;
                                    if (!p8cVar2.phone_requested) {
                                    }
                                    if (i10 != 0) {
                                        b72 b72Var = new b72(context, (byte) 17);
                                        bwe.h(i9, getResourceProvider(), b72Var);
                                        this.N.add(b72Var);
                                        frameLayout.addView(b72Var, new FrameLayout.LayoutParams(-1, i8, 83));
                                    }
                                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                                    if (i2 != b11) {
                                        editTextBoldCursorArr[i2] = new rj5(context);
                                    } else {
                                        editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
                                    }
                                    this.f[i2].setTag(Integer.valueOf(i2));
                                    this.f[i2].setTextSize(1, 16.0f);
                                    bwe.D(this.f[i2], ave.B6, getResourceProvider());
                                    EditTextBoldCursor editTextBoldCursor = this.f[i2];
                                    int i11 = ave.A6;
                                    bwe.X(editTextBoldCursor, i11, getResourceProvider());
                                    this.f[i2].setBackgroundDrawable(drawable);
                                    bwe.v(this.f[i2], i11, getResourceProvider());
                                    this.f[i2].setCursorSize(pm.M(20.0f));
                                    this.f[i2].setCursorWidth(1.5f);
                                    if (i2 == 4) {
                                        final byte b12 = 0;
                                        this.f[i2].setOnTouchListener(new View.OnTouchListener(this) { // from class: v78
                                            public final /* synthetic */ m b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // android.view.View.OnTouchListener
                                            public final boolean onTouch(View view, MotionEvent motionEvent) {
                                                byte b13 = b12;
                                                m mVar = this.b;
                                                switch (b13) {
                                                    case 0:
                                                        if (mVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                sy2 sy2Var = new sy2(null, false);
                                                                sy2Var.n = true;
                                                                sy2Var.r = new w78(mVar, (byte) 4);
                                                                mVar.presentFragment(sy2Var);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (mVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                sy2 sy2Var2 = new sy2(null, false);
                                                                sy2Var2.n = true;
                                                                sy2Var2.r = new w78(mVar, (byte) 2);
                                                                mVar.presentFragment(sy2Var2);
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
                                        this.f[i2].setInputType(0);
                                    }
                                    if (i2 != b11 || i2 == 8) {
                                        this.f[i2].setInputType(b9);
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr2 = this.f;
                                        if (i2 == 7) {
                                            editTextBoldCursorArr2[i2].setInputType(1);
                                        } else {
                                            editTextBoldCursorArr2[i2].setInputType(16385);
                                        }
                                    }
                                    this.f[i2].setImeOptions(268435461);
                                    switch (i2) {
                                        case 0:
                                            this.f[i2].setHint(rf6.L0(2131746912));
                                            zmc zmcVar5 = this.G0.saved_info;
                                            if (zmcVar5 != null && (mpcVar = zmcVar5.shipping_address) != null) {
                                                this.f[i2].setText(mpcVar.street_line1);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            this.f[i2].setHint(rf6.L0(2131746911));
                                            zmc zmcVar6 = this.G0.saved_info;
                                            if (zmcVar6 != null && (mpcVar2 = zmcVar6.shipping_address) != null) {
                                                this.f[i2].setText(mpcVar2.street_line2);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            this.f[i2].setHint(rf6.L0(2131746910));
                                            zmc zmcVar7 = this.G0.saved_info;
                                            if (zmcVar7 != null && (mpcVar3 = zmcVar7.shipping_address) != null) {
                                                this.f[i2].setText(mpcVar3.city);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            this.f[i2].setHint(rf6.L0(2131746900));
                                            zmc zmcVar8 = this.G0.saved_info;
                                            if (zmcVar8 != null && (mpcVar4 = zmcVar8.shipping_address) != null) {
                                                this.f[i2].setText(mpcVar4.state);
                                                break;
                                            }
                                            break;
                                        case 4:
                                            this.f[i2].setHint(rf6.L0(2131746909));
                                            zmc zmcVar9 = this.G0.saved_info;
                                            if (zmcVar9 != null && (mpcVar5 = zmcVar9.shipping_address) != null) {
                                                String str7 = (String) hashMap2.get(mpcVar5.country_iso2);
                                                String str8 = this.G0.saved_info.shipping_address.country_iso2;
                                                this.F0 = str8;
                                                EditTextBoldCursor editTextBoldCursor2 = this.f[i2];
                                                if (str7 == null) {
                                                    str7 = str8;
                                                }
                                                editTextBoldCursor2.setText(str7);
                                                break;
                                            }
                                            break;
                                        case 5:
                                            this.f[i2].setHint(rf6.L0(2131746899));
                                            zmc zmcVar10 = this.G0.saved_info;
                                            if (zmcVar10 != null && (mpcVar6 = zmcVar10.shipping_address) != null) {
                                                this.f[i2].setText(mpcVar6.post_code);
                                                break;
                                            }
                                            break;
                                        case 6:
                                            this.f[i2].setHint(rf6.L0(2131746905));
                                            zmc zmcVar11 = this.G0.saved_info;
                                            if (zmcVar11 != null && (str4 = zmcVar11.name) != null) {
                                                this.f[i2].setText(str4);
                                                break;
                                            }
                                            break;
                                        case 7:
                                            this.f[i2].setHint(rf6.L0(2131746908));
                                            zmc zmcVar12 = this.G0.saved_info;
                                            if (zmcVar12 != null && (str5 = zmcVar12.email) != null) {
                                                this.f[i2].setText(str5);
                                                break;
                                            }
                                            break;
                                    }
                                    EditTextBoldCursor editTextBoldCursor3 = this.f[i2];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    if (i2 != 8) {
                                        TextView textView = new TextView(context);
                                        this.L = textView;
                                        textView.setText("+");
                                        bwe.X(this.L, i11, getResourceProvider());
                                        this.L.setTextSize(1, 16.0f);
                                        frameLayout.addView(this.L, g2i.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                                        this.f[i2].setPadding(pm.M(10.0f), 0, 0, 0);
                                        this.f[i2].setGravity(19);
                                        this.f[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                                        frameLayout.addView(this.f[i2], g2i.k(0.0f, 12.0f, 21.0f, 6.0f, 55, -2));
                                        this.f[i2].addTextChangedListener(new j88(this, (byte) 1));
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.f;
                                        if (i2 == b11) {
                                            editTextBoldCursorArr3[i2].setPadding(0, 0, 0, 0);
                                            this.f[i2].setGravity(19);
                                            frameLayout.addView(this.f[i2], g2i.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                                            this.f[i2].addTextChangedListener(new hk2(this, (byte) 4));
                                        } else {
                                            editTextBoldCursorArr3[i2].setPadding(0, 0, 0, pm.M(6.0f));
                                            this.f[i2].setGravity(rf6.a0 ? (byte) 5 : b9);
                                            frameLayout.addView(this.f[i2], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                                        }
                                    }
                                    this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t78
                                        public final /* synthetic */ m b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView2, int i12, KeyEvent keyEvent) {
                                            byte b13 = b9;
                                            m mVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    if (i12 == 6) {
                                                        mVar.n.performClick();
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (i12 == 6) {
                                                        mVar.O0(false);
                                                        break;
                                                    }
                                                    break;
                                                case 2:
                                                    if (i12 != 6) {
                                                        if (i12 == 5) {
                                                            int intValue = ((Integer) textView2.getTag()).intValue();
                                                            if (intValue != 0) {
                                                                if (intValue == 1) {
                                                                    mVar.f[2].requestFocus();
                                                                    break;
                                                                }
                                                            } else {
                                                                mVar.f[1].requestFocus();
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        mVar.n.performClick();
                                                        break;
                                                    }
                                                    break;
                                                case 3:
                                                    if (i12 == 5) {
                                                        int intValue2 = ((Integer) textView2.getTag()).intValue();
                                                        while (true) {
                                                            intValue2++;
                                                            EditTextBoldCursor[] editTextBoldCursorArr4 = mVar.f;
                                                            if (intValue2 < editTextBoldCursorArr4.length) {
                                                                if (intValue2 != 4 && ((View) editTextBoldCursorArr4[intValue2].getParent()).getVisibility() == 0) {
                                                                    mVar.f[intValue2].requestFocus();
                                                                }
                                                            }
                                                        }
                                                    } else if (i12 == 6) {
                                                        mVar.n.performClick();
                                                    }
                                                    break;
                                                default:
                                                    if (i12 == 5) {
                                                        int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                        while (true) {
                                                            int i13 = intValue3 + 1;
                                                            EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                            if (i13 < editTextBoldCursorArr5.length) {
                                                                intValue3 = i13 == 4 ? intValue3 + 2 : i13;
                                                                if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                    mVar.f[intValue3].requestFocus();
                                                                }
                                                            }
                                                        }
                                                    } else if (i12 == 6) {
                                                        mVar.n.performClick();
                                                    }
                                                    break;
                                            }
                                            return true;
                                        }
                                    });
                                    if (i2 != b11) {
                                        p8c p8cVar3 = this.G0.invoice;
                                        if (p8cVar3.email_to_provider || p8cVar3.phone_to_provider) {
                                            ?? r4 = drawable;
                                            int i12 = 0;
                                            while (i12 < this.G0.users.size()) {
                                                s8d s8dVar = this.G0.users.get(i12);
                                                byte b13 = b9;
                                                byte b14 = b11;
                                                if (s8dVar.id == this.G0.provider_id) {
                                                    r4 = s8dVar;
                                                }
                                                i12++;
                                                b9 = b13;
                                                b11 = b14;
                                                r4 = r4;
                                            }
                                            b5 = b11;
                                            b6 = b9;
                                            String o = r4 != 0 ? uv2.o(r4.first_name, r4.last_name) : "";
                                            this.Q[1] = new hse(context, this.c1);
                                            bwe.Z(this.Q[1], context, R.drawable.greydivider_bottom, ave.V6);
                                            this.U.addView(this.Q[1], g2i.o(-1, -2));
                                            p8c p8cVar4 = this.G0.invoice;
                                            boolean z4 = p8cVar4.email_to_provider;
                                            if (z4 && p8cVar4.phone_to_provider) {
                                                this.Q[1].setText(rf6.Y(2131746917, "PaymentPhoneEmailToProvider", o));
                                            } else {
                                                hse[] hseVarArr = this.Q;
                                                if (z4) {
                                                    hseVarArr[1].setText(rf6.Y(2131746935, "PaymentEmailToProvider", o));
                                                } else {
                                                    hseVarArr[1].setText(rf6.Y(2131746916, "PaymentPhoneToProvider", o));
                                                }
                                            }
                                        } else {
                                            this.O[1] = new iga(context, drawable);
                                            this.U.addView(this.O[1], g2i.o(-1, -2));
                                            b5 = b11;
                                            b6 = b9;
                                        }
                                        vre vreVar = new vre(context, this.c1);
                                        this.P = vreVar;
                                        bwe.Q(vreVar, ave.L0(true), bwe.M(ave.X5), bwe.M(ave.c6));
                                        this.P.f(rf6.L0(2131746902), this.X0, false);
                                        this.U.addView(this.P, g2i.o(-1, -2));
                                        b7 = 10;
                                        this.P.setOnClickListener(new u78(this, b7));
                                        this.Q[0] = new hse(context, this.c1);
                                        bwe.Z(this.Q[0], context, R.drawable.greydivider_bottom, ave.V6);
                                        this.Q[0].setText(rf6.L0(2131746901));
                                        this.U.addView(this.Q[0], g2i.o(-1, -2));
                                    } else {
                                        b5 = b11;
                                        b6 = b9;
                                        b7 = 10;
                                    }
                                    i2++;
                                    b4 = b7;
                                    i5 = i4;
                                    b9 = b6;
                                    b11 = b5;
                                    drawable = null;
                                    i8 = 1;
                                    i = 0;
                                }
                                i10 = 0;
                                if (i10 != 0) {
                                }
                                EditTextBoldCursor[] editTextBoldCursorArr4 = this.f;
                                if (i2 != b11) {
                                }
                                this.f[i2].setTag(Integer.valueOf(i2));
                                this.f[i2].setTextSize(1, 16.0f);
                                bwe.D(this.f[i2], ave.B6, getResourceProvider());
                                EditTextBoldCursor editTextBoldCursor4 = this.f[i2];
                                int i112 = ave.A6;
                                bwe.X(editTextBoldCursor4, i112, getResourceProvider());
                                this.f[i2].setBackgroundDrawable(drawable);
                                bwe.v(this.f[i2], i112, getResourceProvider());
                                this.f[i2].setCursorSize(pm.M(20.0f));
                                this.f[i2].setCursorWidth(1.5f);
                                if (i2 == 4) {
                                }
                                if (i2 != b11) {
                                }
                                this.f[i2].setInputType(b9);
                                this.f[i2].setImeOptions(268435461);
                                switch (i2) {
                                }
                                EditTextBoldCursor editTextBoldCursor32 = this.f[i2];
                                editTextBoldCursor32.setSelection(editTextBoldCursor32.length());
                                if (i2 != 8) {
                                }
                                this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t78
                                    public final /* synthetic */ m b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView2, int i122, KeyEvent keyEvent) {
                                        byte b132 = b9;
                                        m mVar = this.b;
                                        switch (b132) {
                                            case 0:
                                                if (i122 == 6) {
                                                    mVar.n.performClick();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (i122 == 6) {
                                                    mVar.O0(false);
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                if (i122 != 6) {
                                                    if (i122 == 5) {
                                                        int intValue = ((Integer) textView2.getTag()).intValue();
                                                        if (intValue != 0) {
                                                            if (intValue == 1) {
                                                                mVar.f[2].requestFocus();
                                                                break;
                                                            }
                                                        } else {
                                                            mVar.f[1].requestFocus();
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    mVar.n.performClick();
                                                    break;
                                                }
                                                break;
                                            case 3:
                                                if (i122 == 5) {
                                                    int intValue2 = ((Integer) textView2.getTag()).intValue();
                                                    while (true) {
                                                        intValue2++;
                                                        EditTextBoldCursor[] editTextBoldCursorArr42 = mVar.f;
                                                        if (intValue2 < editTextBoldCursorArr42.length) {
                                                            if (intValue2 != 4 && ((View) editTextBoldCursorArr42[intValue2].getParent()).getVisibility() == 0) {
                                                                mVar.f[intValue2].requestFocus();
                                                            }
                                                        }
                                                    }
                                                } else if (i122 == 6) {
                                                    mVar.n.performClick();
                                                }
                                                break;
                                            default:
                                                if (i122 == 5) {
                                                    int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                    while (true) {
                                                        int i13 = intValue3 + 1;
                                                        EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                        if (i13 < editTextBoldCursorArr5.length) {
                                                            intValue3 = i13 == 4 ? intValue3 + 2 : i13;
                                                            if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                mVar.f[intValue3].requestFocus();
                                                            }
                                                        }
                                                    }
                                                } else if (i122 == 6) {
                                                    mVar.n.performClick();
                                                }
                                                break;
                                        }
                                        return true;
                                    }
                                });
                                if (i2 != b11) {
                                }
                                i2++;
                                b4 = b7;
                                i5 = i4;
                                b9 = b6;
                                b11 = b5;
                                drawable = null;
                                i8 = 1;
                                i = 0;
                            }
                            i4 = i5;
                            if (i10 != 0) {
                            }
                            EditTextBoldCursor[] editTextBoldCursorArr42 = this.f;
                            if (i2 != b11) {
                            }
                            this.f[i2].setTag(Integer.valueOf(i2));
                            this.f[i2].setTextSize(1, 16.0f);
                            bwe.D(this.f[i2], ave.B6, getResourceProvider());
                            EditTextBoldCursor editTextBoldCursor42 = this.f[i2];
                            int i1122 = ave.A6;
                            bwe.X(editTextBoldCursor42, i1122, getResourceProvider());
                            this.f[i2].setBackgroundDrawable(drawable);
                            bwe.v(this.f[i2], i1122, getResourceProvider());
                            this.f[i2].setCursorSize(pm.M(20.0f));
                            this.f[i2].setCursorWidth(1.5f);
                            if (i2 == 4) {
                            }
                            if (i2 != b11) {
                            }
                            this.f[i2].setInputType(b9);
                            this.f[i2].setImeOptions(268435461);
                            switch (i2) {
                            }
                            EditTextBoldCursor editTextBoldCursor322 = this.f[i2];
                            editTextBoldCursor322.setSelection(editTextBoldCursor322.length());
                            if (i2 != 8) {
                            }
                            this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t78
                                public final /* synthetic */ m b;

                                {
                                    this.b = this;
                                }

                                @Override // android.widget.TextView.OnEditorActionListener
                                public final boolean onEditorAction(TextView textView2, int i122, KeyEvent keyEvent) {
                                    byte b132 = b9;
                                    m mVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (i122 == 6) {
                                                mVar.n.performClick();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (i122 == 6) {
                                                mVar.O0(false);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (i122 != 6) {
                                                if (i122 == 5) {
                                                    int intValue = ((Integer) textView2.getTag()).intValue();
                                                    if (intValue != 0) {
                                                        if (intValue == 1) {
                                                            mVar.f[2].requestFocus();
                                                            break;
                                                        }
                                                    } else {
                                                        mVar.f[1].requestFocus();
                                                        break;
                                                    }
                                                }
                                            } else {
                                                mVar.n.performClick();
                                                break;
                                            }
                                            break;
                                        case 3:
                                            if (i122 == 5) {
                                                int intValue2 = ((Integer) textView2.getTag()).intValue();
                                                while (true) {
                                                    intValue2++;
                                                    EditTextBoldCursor[] editTextBoldCursorArr422 = mVar.f;
                                                    if (intValue2 < editTextBoldCursorArr422.length) {
                                                        if (intValue2 != 4 && ((View) editTextBoldCursorArr422[intValue2].getParent()).getVisibility() == 0) {
                                                            mVar.f[intValue2].requestFocus();
                                                        }
                                                    }
                                                }
                                            } else if (i122 == 6) {
                                                mVar.n.performClick();
                                            }
                                            break;
                                        default:
                                            if (i122 == 5) {
                                                int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                while (true) {
                                                    int i13 = intValue3 + 1;
                                                    EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                    if (i13 < editTextBoldCursorArr5.length) {
                                                        intValue3 = i13 == 4 ? intValue3 + 2 : i13;
                                                        if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                            mVar.f[intValue3].requestFocus();
                                                        }
                                                    }
                                                }
                                            } else if (i122 == 6) {
                                                mVar.n.performClick();
                                            }
                                            break;
                                    }
                                    return true;
                                }
                            });
                            if (i2 != b11) {
                            }
                            i2++;
                            b4 = b7;
                            i5 = i4;
                            b9 = b6;
                            b11 = b5;
                            drawable = null;
                            i8 = 1;
                            i = 0;
                        }
                        i4 = i5;
                        EditTextBoldCursor[] editTextBoldCursorArr422 = this.f;
                        if (i2 != b11) {
                        }
                        this.f[i2].setTag(Integer.valueOf(i2));
                        this.f[i2].setTextSize(1, 16.0f);
                        bwe.D(this.f[i2], ave.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor422 = this.f[i2];
                        int i11222 = ave.A6;
                        bwe.X(editTextBoldCursor422, i11222, getResourceProvider());
                        this.f[i2].setBackgroundDrawable(drawable);
                        bwe.v(this.f[i2], i11222, getResourceProvider());
                        this.f[i2].setCursorSize(pm.M(20.0f));
                        this.f[i2].setCursorWidth(1.5f);
                        if (i2 == 4) {
                        }
                        if (i2 != b11) {
                        }
                        this.f[i2].setInputType(b9);
                        this.f[i2].setImeOptions(268435461);
                        switch (i2) {
                        }
                        EditTextBoldCursor editTextBoldCursor3222 = this.f[i2];
                        editTextBoldCursor3222.setSelection(editTextBoldCursor3222.length());
                        if (i2 != 8) {
                        }
                        this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t78
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i122, KeyEvent keyEvent) {
                                byte b132 = b9;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i122 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i122 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i122 != 6) {
                                            if (i122 == 5) {
                                                int intValue = ((Integer) textView2.getTag()).intValue();
                                                if (intValue != 0) {
                                                    if (intValue == 1) {
                                                        mVar.f[2].requestFocus();
                                                        break;
                                                    }
                                                } else {
                                                    mVar.f[1].requestFocus();
                                                    break;
                                                }
                                            }
                                        } else {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (i122 == 5) {
                                            int intValue2 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                intValue2++;
                                                EditTextBoldCursor[] editTextBoldCursorArr4222 = mVar.f;
                                                if (intValue2 < editTextBoldCursorArr4222.length) {
                                                    if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue2].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i122 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i122 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i13 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                if (i13 < editTextBoldCursorArr5.length) {
                                                    intValue3 = i13 == 4 ? intValue3 + 2 : i13;
                                                    if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i122 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i2 != b11) {
                        }
                        i2++;
                        b4 = b7;
                        i5 = i4;
                        b9 = b6;
                        b11 = b5;
                        drawable = null;
                        i8 = 1;
                        i = 0;
                    }
                    byte b15 = b11;
                    int i13 = i5;
                    byte b16 = b9;
                    if (this.G0.invoice.name_requested) {
                        i3 = 8;
                        ((ViewGroup) this.f[i13].getParent()).setVisibility(8);
                    } else {
                        i3 = 8;
                    }
                    if (!this.G0.invoice.phone_requested) {
                        ((ViewGroup) this.f[i3].getParent()).setVisibility(i3);
                    }
                    if (!this.G0.invoice.email_requested) {
                        ((ViewGroup) this.f[7].getParent()).setVisibility(i3);
                    }
                    p8cVar = this.G0.invoice;
                    if (!p8cVar.phone_requested) {
                        this.f[b15].setImeOptions(268435462);
                    } else if (p8cVar.email_requested) {
                        this.f[7].setImeOptions(268435462);
                    } else {
                        boolean z5 = p8cVar.name_requested;
                        EditTextBoldCursor[] editTextBoldCursorArr5 = this.f;
                        if (z5) {
                            editTextBoldCursorArr5[i13].setImeOptions(268435462);
                        } else {
                            editTextBoldCursorArr5[5].setImeOptions(268435462);
                        }
                    }
                    igaVar = this.O[1];
                    if (igaVar == null) {
                        p8c p8cVar5 = this.G0.invoice;
                        igaVar.setVisibility((p8cVar5.name_requested || p8cVar5.phone_requested || p8cVar5.email_requested) ? 0 : 8);
                    } else {
                        hse hseVar = this.Q[1];
                        if (hseVar != null) {
                            p8c p8cVar6 = this.G0.invoice;
                            hseVar.setVisibility((p8cVar6.name_requested || p8cVar6.phone_requested || p8cVar6.email_requested) ? 0 : 8);
                        }
                    }
                    xi5 xi5Var = this.M[1];
                    p8c p8cVar7 = this.G0.invoice;
                    xi5Var.setVisibility((!p8cVar7.name_requested || p8cVar7.phone_requested || p8cVar7.email_requested) ? 0 : 8);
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
                    zmcVar3 = this.G0.saved_info;
                    if (zmcVar3 != null || TextUtils.isEmpty(zmcVar3.phone)) {
                        j0(null);
                    } else {
                        j0(this.G0.saved_info.phone);
                    }
                    if (this.f[8].length() == 0) {
                        hqd hqdVar2 = this.G0;
                        if (hqdVar2.invoice.phone_requested && ((zmcVar4 = hqdVar2.saved_info) == null || TextUtils.isEmpty(zmcVar4.phone))) {
                            try {
                                telephonyManager = (TelephonyManager) org.telegram.messenger.a.b.getSystemService("phone");
                            } catch (Exception e3) {
                                qe4.f(e3);
                            }
                            if (telephonyManager != null) {
                                str2 = telephonyManager.getSimCountryIso().toUpperCase();
                                if (str2 != null && (str3 = (String) hashMap.get(str2)) != null && this.a.indexOf(str3) != -1) {
                                    this.f[8].setText((CharSequence) this.b.get(str3));
                                }
                            }
                            str2 = null;
                            if (str2 != null) {
                                this.f[8].setText((CharSequence) this.b.get(str3));
                            }
                        }
                    }
                }
                e = e2;
                qe4.f(e);
                Collections.sort(this.a, new wa((byte) 9));
                b4 = 10;
                this.f = new EditTextBoldCursor[10];
                i2 = i;
                while (i2 < b4) {
                }
                byte b152 = b11;
                int i132 = i5;
                byte b162 = b9;
                if (this.G0.invoice.name_requested) {
                }
                if (!this.G0.invoice.phone_requested) {
                }
                if (!this.G0.invoice.email_requested) {
                }
                p8cVar = this.G0.invoice;
                if (!p8cVar.phone_requested) {
                }
                igaVar = this.O[1];
                if (igaVar == null) {
                }
                xi5 xi5Var2 = this.M[1];
                p8c p8cVar72 = this.G0.invoice;
                xi5Var2.setVisibility((!p8cVar72.name_requested || p8cVar72.phone_requested || p8cVar72.email_requested) ? 0 : 8);
                if (!this.G0.invoice.shipping_address_requested) {
                }
                zmcVar3 = this.G0.saved_info;
                if (zmcVar3 != null) {
                }
                j0(null);
                if (this.f[8].length() == 0) {
                }
            }
        } else {
            int i14 = 3;
            byte b17 = 18;
            byte b18 = 16;
            byte b19 = 12;
            int i15 = 2131746951;
            if (b10 == 2) {
                nub nubVar = this.G0.native_params;
                if (nubVar != null) {
                    try {
                        JSONObject c2 = l8i.c(nubVar.data);
                        String optString = c2.optString("google_pay_public_key");
                        if (!TextUtils.isEmpty(optString)) {
                            this.O0 = optString;
                        }
                        this.P0 = c2.optString("acquirer_bank_country");
                        this.Q0 = c2.optJSONObject("gpay_parameters");
                    } catch (Exception e4) {
                        qe4.f(e4);
                    }
                }
                if (this.W0 || this.J0 != null) {
                    if (this.O0 != null || this.Q0 != null) {
                        r0(context);
                    }
                    i0(context);
                    this.U.addView(this.S, g2i.o(-1, 50));
                    this.D0 = true;
                    V0(true, true);
                    this.r.setVisibility(0);
                    this.n.setEnabled(false);
                    this.n.getContentView().setVisibility(4);
                    pm.u(context, true);
                    m88 m88Var = new m88(this, context);
                    this.x = m88Var;
                    m88Var.getSettings().setJavaScriptEnabled(true);
                    this.x.getSettings().setDomStorageEnabled(true);
                    this.x.getSettings().setSupportZoom(true);
                    this.x.getSettings().setBuiltInZoomControls(true);
                    this.x.getSettings().setDisplayZoomControls(false);
                    this.x.getSettings().setUseWideViewPort(true);
                    this.x.getSettings().setMixedContentMode(0);
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                    this.x.addJavascriptInterface(new PaymentFormActivity$TelegramWebviewProxy(this), "TelegramWebviewProxy");
                    this.x.setWebViewClient(new i88(this, context, (byte) 1));
                    this.U.addView(this.x, g2i.c(-2.0f, -1));
                    this.O[2] = new iga(context, (Object) null);
                    this.U.addView(this.O[2], g2i.o(-1, -2));
                    vre vreVar2 = new vre(context, this.c1);
                    this.P = vreVar2;
                    bwe.Q(vreVar2, ave.L0(true), bwe.M(ave.X5), bwe.M(ave.c6));
                    this.P.f(rf6.L0(2131746954), this.Y0, false);
                    this.U.addView(this.P, g2i.o(-1, -2));
                    this.P.setOnClickListener(new u78(this, (byte) 11));
                    this.Q[0] = new hse(context, this.c1);
                    bwe.Z(this.Q[0], context, R.drawable.greydivider_bottom, ave.V6);
                    Y0();
                    this.U.addView(this.Q[0], g2i.o(-1, -2));
                } else {
                    nub nubVar2 = this.G0.native_params;
                    if (nubVar2 != null) {
                        try {
                            JSONObject c3 = l8i.c(nubVar2.data);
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
                            qe4.f(e5);
                        }
                    }
                    if (this.o0 && ((!TextUtils.isEmpty(this.n0) && "stripe".equals(this.G0.native_provider)) || this.Q0 != null)) {
                        r0(context);
                    }
                    int i16 = 6;
                    this.f = new EditTextBoldCursor[6];
                    int i17 = 0;
                    while (i17 < i16) {
                        if (i17 == 0) {
                            this.M[0] = new xi5(context, this.c1);
                            bwe.h(ave.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(rf6.L0(i15));
                            this.U.addView(this.M[0], g2i.o(-1, -2));
                        } else if (i17 == 4) {
                            this.M[1] = new xi5(context, this.c1);
                            bwe.h(ave.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(rf6.L0(2131746960));
                            this.U.addView(this.M[1], g2i.o(-1, -2));
                        }
                        boolean z6 = (i17 == i14 || i17 == 5 || (i17 == 4 && !this.l0)) ? false : true;
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setClipChildren(false);
                        int i18 = ave.X5;
                        bwe.h(i18, getResourceProvider(), frameLayout3);
                        int i19 = i15;
                        this.U.addView(frameLayout3, g2i.o(-1, 50));
                        this.f[i17] = new EditTextBoldCursor(context);
                        this.f[i17].setTag(Integer.valueOf(i17));
                        this.f[i17].setTextSize(1, 16.0f);
                        bwe.D(this.f[i17], ave.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor5 = this.f[i17];
                        int i20 = ave.A6;
                        bwe.X(editTextBoldCursor5, i20, getResourceProvider());
                        this.f[i17].setBackgroundDrawable(null);
                        bwe.v(this.f[i17], i20, getResourceProvider());
                        this.f[i17].setCursorSize(pm.M(20.0f));
                        this.f[i17].setCursorWidth(1.5f);
                        if (i17 == 3) {
                            this.f[i17].setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
                            this.f[i17].setInputType(ws7.N1);
                            this.f[i17].setTypeface(Typeface.DEFAULT);
                            this.f[i17].setTransformationMethod(PasswordTransformationMethod.getInstance());
                        } else if (i17 == 0) {
                            this.f[i17].setInputType(3);
                        } else if (i17 == 4) {
                            final byte b20 = 1;
                            this.f[i17].setOnTouchListener(new View.OnTouchListener(this) { // from class: v78
                                public final /* synthetic */ m b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view, MotionEvent motionEvent) {
                                    byte b132 = b20;
                                    m mVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (mVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    sy2 sy2Var = new sy2(null, false);
                                                    sy2Var.n = true;
                                                    sy2Var.r = new w78(mVar, (byte) 4);
                                                    mVar.presentFragment(sy2Var);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                        default:
                                            if (mVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    sy2 sy2Var2 = new sy2(null, false);
                                                    sy2Var2.n = true;
                                                    sy2Var2.r = new w78(mVar, (byte) 2);
                                                    mVar.presentFragment(sy2Var2);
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
                            this.f[i17].setInputType(0);
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr6 = this.f;
                            if (i17 == 1) {
                                editTextBoldCursorArr6[i17].setInputType(16386);
                            } else if (i17 == 2) {
                                editTextBoldCursorArr6[i17].setInputType(4097);
                            } else {
                                editTextBoldCursorArr6[i17].setInputType(16385);
                            }
                        }
                        this.f[i17].setImeOptions(268435461);
                        if (i17 == 0) {
                            this.f[i17].setHint(rf6.L0(2131746955));
                        } else if (i17 == 1) {
                            this.f[i17].setHint(rf6.L0(2131746958));
                        } else if (i17 == 2) {
                            this.f[i17].setHint(rf6.L0(2131746956));
                        } else if (i17 == 3) {
                            this.f[i17].setHint(rf6.L0(2131746959));
                        } else if (i17 == 4) {
                            this.f[i17].setHint(rf6.L0(2131746909));
                        } else if (i17 == 5) {
                            this.f[i17].setHint(rf6.L0(2131746899));
                        }
                        if (i17 == 0) {
                            this.f[i17].addTextChangedListener(new n88(this));
                        } else if (i17 == 1) {
                            this.f[i17].addTextChangedListener(new o88(this));
                        }
                        this.f[i17].setPadding(0, 0, 0, pm.M(6.0f));
                        this.f[i17].setGravity(rf6.a0 ? 5 : 3);
                        frameLayout3.addView(this.f[i17], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b21 = 4;
                        this.f[i17].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t78
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i122, KeyEvent keyEvent) {
                                byte b132 = b21;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i122 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i122 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i122 != 6) {
                                            if (i122 == 5) {
                                                int intValue = ((Integer) textView2.getTag()).intValue();
                                                if (intValue != 0) {
                                                    if (intValue == 1) {
                                                        mVar.f[2].requestFocus();
                                                        break;
                                                    }
                                                } else {
                                                    mVar.f[1].requestFocus();
                                                    break;
                                                }
                                            }
                                        } else {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (i122 == 5) {
                                            int intValue2 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                intValue2++;
                                                EditTextBoldCursor[] editTextBoldCursorArr4222 = mVar.f;
                                                if (intValue2 < editTextBoldCursorArr4222.length) {
                                                    if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue2].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i122 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i122 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i133 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i133 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i133 == 4 ? intValue3 + 2 : i133;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i122 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i17 == 3) {
                            this.O[0] = new iga(context, (Object) null);
                            this.U.addView(this.O[0], g2i.o(-1, -2));
                        } else if (i17 == 5) {
                            this.O[2] = new iga(context, (Object) null);
                            this.U.addView(this.O[2], g2i.o(-1, -2));
                            vre vreVar3 = new vre(context, this.c1);
                            this.P = vreVar3;
                            bwe.Q(vreVar3, ave.L0(true), bwe.M(i18), bwe.M(ave.c6));
                            this.P.f(rf6.L0(2131746954), this.Y0, false);
                            this.U.addView(this.P, g2i.o(-1, -2));
                            this.P.setOnClickListener(new u78(this, b19));
                            this.Q[0] = new hse(context, this.c1);
                            bwe.Z(this.Q[0], context, R.drawable.greydivider_bottom, ave.V6);
                            Y0();
                            this.U.addView(this.Q[0], g2i.o(-1, -2));
                        } else if (i17 == 0) {
                            i0(context);
                            frameLayout3.addView(this.S, g2i.d(-2, -2.0f, (rf6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 4.0f, 0.0f));
                        }
                        if (z6) {
                            b72 b72Var2 = new b72(context, b17);
                            bwe.h(i18, getResourceProvider(), b72Var2);
                            this.N.add(b72Var2);
                            frameLayout3.addView(b72Var2, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        if ((i17 == 4 && !this.k0) || ((i17 == 5 && !this.l0) || (i17 == 2 && !this.m0))) {
                            frameLayout3.setVisibility(8);
                        }
                        i17++;
                        i15 = i19;
                        i16 = 6;
                        i14 = 3;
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
                ArrayList<zvc> arrayList = this.I0.shipping_options;
                int size = arrayList == null ? 0 : arrayList.size();
                this.h = new h79[size];
                int i21 = 0;
                while (i21 < size) {
                    zvc zvcVar = this.I0.shipping_options.get(i21);
                    this.h[i21] = new h79(context);
                    this.h[i21].setTag(Integer.valueOf(i21));
                    bwe.Q(this.h[i21], ave.L0(true), bwe.M(ave.X5), bwe.M(ave.c6));
                    this.h[i21].c(zo6.o(o0(zvcVar.prices), " - ", zvcVar.title), i21 == 0, i21 != size + (-1));
                    this.h[i21].setOnClickListener(new u78(this, (byte) 13));
                    this.U.addView(this.h[i21]);
                    i21++;
                }
                this.Q[0] = new hse(context, this.c1);
                bwe.Z(this.Q[0], context, R.drawable.greydivider_bottom, ave.V6);
                this.U.addView(this.Q[0], g2i.o(-1, -2));
            } else {
                int i22 = ws7.M1;
                if (b10 == 3) {
                    this.f = new EditTextBoldCursor[2];
                    int i23 = 0;
                    for (int i24 = 2; i23 < i24; i24 = 2) {
                        if (i23 == 0) {
                            z = false;
                            this.M[0] = new xi5(context, this.c1);
                            bwe.h(ave.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(rf6.L0(2131746951));
                            this.U.addView(this.M[0], g2i.o(-1, -2));
                        } else {
                            z = false;
                        }
                        FrameLayout frameLayout4 = new FrameLayout(context);
                        frameLayout4.setClipChildren(z);
                        this.U.addView(frameLayout4, g2i.o(-1, 50));
                        int i25 = ave.X5;
                        bwe.h(i25, getResourceProvider(), frameLayout4);
                        boolean z8 = i23 != 1;
                        if (z8) {
                            if (i23 != 7 || this.G0.invoice.phone_requested) {
                                if (i23 == 6) {
                                    p8c p8cVar8 = this.G0.invoice;
                                    if (!p8cVar8.phone_requested) {
                                    }
                                }
                            }
                            z8 = false;
                        }
                        if (z8) {
                            b72 b72Var3 = new b72(context, (byte) 15);
                            bwe.h(i25, getResourceProvider(), b72Var3);
                            this.N.add(b72Var3);
                            frameLayout4.addView(b72Var3, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        this.f[i23] = new EditTextBoldCursor(context);
                        this.f[i23].setTag(Integer.valueOf(i23));
                        this.f[i23].setTextSize(1, 16.0f);
                        bwe.D(this.f[i23], ave.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor6 = this.f[i23];
                        int i26 = ave.A6;
                        bwe.X(editTextBoldCursor6, i26, getResourceProvider());
                        this.f[i23].setBackgroundDrawable(null);
                        bwe.v(this.f[i23], i26, getResourceProvider());
                        this.f[i23].setCursorSize(pm.M(20.0f));
                        this.f[i23].setCursorWidth(1.5f);
                        EditTextBoldCursor[] editTextBoldCursorArr8 = this.f;
                        if (i23 == 0) {
                            editTextBoldCursorArr8[i23].setOnTouchListener(new n42((byte) 12));
                            this.f[i23].setInputType(0);
                        } else {
                            editTextBoldCursorArr8[i23].setInputType(ws7.M1);
                            this.f[i23].setTypeface(Typeface.DEFAULT);
                        }
                        this.f[i23].setImeOptions(268435462);
                        if (i23 == 0) {
                            EditTextBoldCursor editTextBoldCursor7 = this.f[i23];
                            anc ancVar = this.C0;
                            editTextBoldCursor7.setText(ancVar == null ? "" : ancVar.title);
                        } else if (i23 == 1) {
                            this.f[i23].setHint(rf6.L0(2131748332));
                            this.f[i23].requestFocus();
                        }
                        this.f[i23].setPadding(0, 0, 0, pm.M(6.0f));
                        this.f[i23].setGravity(rf6.a0 ? 5 : 3);
                        frameLayout4.addView(this.f[i23], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b22 = 0;
                        this.f[i23].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t78
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i122, KeyEvent keyEvent) {
                                byte b132 = b22;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i122 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i122 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i122 != 6) {
                                            if (i122 == 5) {
                                                int intValue = ((Integer) textView2.getTag()).intValue();
                                                if (intValue != 0) {
                                                    if (intValue == 1) {
                                                        mVar.f[2].requestFocus();
                                                        break;
                                                    }
                                                } else {
                                                    mVar.f[1].requestFocus();
                                                    break;
                                                }
                                            }
                                        } else {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (i122 == 5) {
                                            int intValue2 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                intValue2++;
                                                EditTextBoldCursor[] editTextBoldCursorArr4222 = mVar.f;
                                                if (intValue2 < editTextBoldCursorArr4222.length) {
                                                    if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue2].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i122 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i122 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i133 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i133 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i133 == 4 ? intValue3 + 2 : i133;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i122 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i23 == 1) {
                            this.Q[0] = new hse(context, this.c1);
                            hse hseVar2 = this.Q[0];
                            anc ancVar2 = this.C0;
                            hseVar2.setText(rf6.Y(2131746938, "PaymentConfirmationMessage", ancVar2 == null ? "" : ancVar2.title));
                            hse hseVar3 = this.Q[0];
                            int i27 = ave.V6;
                            bwe.Z(hseVar3, context, R.drawable.greydivider, i27);
                            this.U.addView(this.Q[0], g2i.o(-1, -2));
                            this.R[0] = new pte(context, this.c1);
                            bwe.Q(this.R[0], ave.L0(true), bwe.M(i25), bwe.M(ave.c6));
                            this.R[0].b(rf6.L0(2131746937), false);
                            this.U.addView(this.R[0], g2i.o(-1, -2));
                            this.R[0].setOnClickListener(new u78(this, b22));
                            this.Q[1] = new hse(context, this.c1);
                            bwe.Z(this.Q[1], context, R.drawable.greydivider_bottom, i27);
                            this.U.addView(this.Q[1], g2i.o(-1, -2));
                        }
                        i23++;
                    }
                } else if (b10 == 4 || b10 == 5) {
                    s88 s88Var = new s88(context);
                    this.b0 = s88Var;
                    bwe.h(ave.X5, getResourceProvider(), s88Var);
                    z77 z77Var = this.R0;
                    if (z77Var != null) {
                        this.b0.b((TLRPC.TL_messageMediaInvoice) z77Var.k.media, this.t0);
                    } else {
                        lqd lqdVar = this.H0;
                        if (lqdVar != null) {
                            this.b0.c(lqdVar, this.t0);
                        } else if (this.S0 != null || this.f1 != null) {
                            s88 s88Var2 = this.b0;
                            hqd hqdVar3 = this.G0;
                            s88Var2.a(hqdVar3.title, hqdVar3.description, hqdVar3.photo, this.t0, hqdVar3);
                        }
                    }
                    this.U.addView(this.b0, g2i.o(-1, -2));
                    this.O[0] = new iga(context, (Object) null);
                    this.U.addView(this.O[0], g2i.o(-1, -2));
                    ArrayList arrayList2 = new ArrayList(this.G0.invoice.prices);
                    this.x0 = arrayList2;
                    zvc zvcVar2 = this.K0;
                    if (zvcVar2 != null) {
                        arrayList2.addAll(zvcVar2.prices);
                    }
                    this.V0 = new String[1];
                    for (int i28 = 0; i28 < this.x0.size(); i28++) {
                        i9c i9cVar = (i9c) this.x0.get(i28);
                        tse tseVar = new tse(context);
                        bwe.h(ave.X5, getResourceProvider(), tseVar);
                        tseVar.a(i9cVar.label, rf6.D0().p(i9cVar.amount, this.G0.invoice.currency), false);
                        this.U.addView(tseVar);
                    }
                    if (this.y0 == 5 && this.L0 != null) {
                        tse tseVar2 = new tse(context);
                        bwe.h(ave.X5, getResourceProvider(), tseVar2);
                        tseVar2.a(rf6.L0(2131746889), rf6.D0().p(this.L0.longValue(), this.G0.invoice.currency), false);
                        this.U.addView(tseVar2);
                    }
                    tse tseVar3 = new tse(context);
                    this.V = tseVar3;
                    int i29 = ave.X5;
                    bwe.h(i29, getResourceProvider(), tseVar3);
                    this.V0[0] = o0(this.x0);
                    this.V.a(rf6.L0(2131746885), this.V0[0], true);
                    float f = 14.0f;
                    if (this.y0 == 4 && (this.G0.invoice.flags & 256) != 0) {
                        FrameLayout frameLayout5 = new FrameLayout(context);
                        frameLayout5.setClipChildren(false);
                        bwe.h(i29, getResourceProvider(), frameLayout5);
                        this.U.addView(frameLayout5, g2i.o(-1, this.G0.invoice.suggested_tip_amounts.isEmpty() ? 40 : 78));
                        frameLayout5.setOnClickListener(new u78(this, (byte) 1));
                        tse tseVar4 = new tse(context);
                        bwe.h(i29, getResourceProvider(), tseVar4);
                        tseVar4.a(rf6.L0(2131746888), "", false);
                        frameLayout5.addView(tseVar4);
                        this.f = new EditTextBoldCursor[]{new EditTextBoldCursor(context)};
                        this.f[0].setTag(0);
                        this.f[0].setTextSize(1, 16.0f);
                        EditTextBoldCursor editTextBoldCursor8 = this.f[0];
                        int i30 = ave.t6;
                        bwe.D(editTextBoldCursor8, i30, getResourceProvider());
                        bwe.X(this.f[0], i30, getResourceProvider());
                        this.f[0].setBackgroundDrawable(null);
                        bwe.v(this.f[0], ave.A6, getResourceProvider());
                        this.f[0].setCursorSize(pm.M(20.0f));
                        this.f[0].setCursorWidth(1.5f);
                        this.f[0].setInputType(3);
                        this.f[0].setImeOptions(268435462);
                        this.f[0].setHint(rf6.D0().p(0L, this.G0.invoice.currency));
                        this.f[0].setPadding(0, 0, 0, pm.M(6.0f));
                        this.f[0].setGravity(rf6.a0 ? 3 : 5);
                        frameLayout5.addView(this.f[0], g2i.d(-1, -2.0f, 51, 21.0f, 9.0f, 21.0f, 1.0f));
                        this.f[0].addTextChangedListener(new b88(this));
                        this.f[0].setOnEditorActionListener(new aj((byte) 4));
                        this.f[0].requestFocus();
                        if (!this.G0.invoice.suggested_tip_amounts.isEmpty()) {
                            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                            horizontalScrollView.setHorizontalScrollBarEnabled(false);
                            horizontalScrollView.setVerticalScrollBarEnabled(false);
                            horizontalScrollView.setClipToPadding(false);
                            horizontalScrollView.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
                            horizontalScrollView.setFillViewport(true);
                            frameLayout5.addView(horizontalScrollView, g2i.d(-1, 30.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[1];
                            int size2 = this.G0.invoice.suggested_tip_amounts.size();
                            c88 c88Var = new c88(context, size2, iArr, iArr2);
                            this.w0 = c88Var;
                            c88Var.setOrientation(0);
                            horizontalScrollView.addView(this.w0, g2i.x(-1, 30, 51));
                            int themedColor = getThemedColor(ave.Ni);
                            int i31 = 0;
                            while (i31 < size2) {
                                boolean z9 = rf6.a0;
                                hqd hqdVar4 = this.G0;
                                long longValue = z9 ? hqdVar4.invoice.suggested_tip_amounts.get((size2 - i31) - 1).longValue() : hqdVar4.invoice.suggested_tip_amounts.get(i31).longValue();
                                String p = rf6.D0().p(longValue, this.G0.invoice.currency);
                                TextView k = dd8.k(context, 1, f);
                                k.setTypeface(pm.o());
                                k.setLines(1);
                                k.setTag(Long.valueOf(longValue));
                                k.setMaxLines(1);
                                k.setText(p);
                                k.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
                                bwe.X(k, ave.T8, getResourceProvider());
                                k.setBackground(ave.Z(pm.M(15.0f), themedColor & 536870911));
                                k.setSingleLine(true);
                                k.setGravity(17);
                                this.w0.addView(k, g2i.t(-2, -1, 19, 0, 0, i31 != size2 + (-1) ? 9 : 0, 0));
                                k.setOnClickListener(new wh(this, k, longValue, (byte) 5));
                                int M = pm.M(30.0f) + ((int) Math.ceil(k.getPaint().measureText(p)));
                                k.setTag(R.id.width_tag, Integer.valueOf(M));
                                iArr[0] = Math.max(iArr[0], M);
                                iArr2[0] = iArr2[0] + M;
                                i31++;
                                i7 = -2;
                                f = 14.0f;
                            }
                        }
                    }
                    int i32 = i7;
                    this.U.addView(this.V);
                    this.O[2] = new iga(context, (Object) null);
                    bwe.Z(this.O[2], context, R.drawable.greydivider_bottom, ave.V6);
                    this.U.addView(this.O[2], g2i.o(-1, i32));
                    this.c0[0] = new d88(context);
                    bwe.Q(this.c0[0], ave.L0(true), bwe.M(ave.X5), bwe.M(ave.c6));
                    cse cseVar = this.c0[0];
                    String str9 = this.B0;
                    cseVar.b(R.drawable.msg_payment_card, (str9 == null || str9.length() <= 1) ? this.B0 : this.B0.substring(0, 1).toUpperCase() + this.B0.substring(1), rf6.L0(2131746946), true);
                    int i33 = ((this.Z0 || this.a1) && ((str = this.B0) == null || str.length() <= 1)) ? 8 : 0;
                    this.c0[0].setVisibility(i33);
                    this.U.addView(this.c0[0]);
                    if (this.y0 == 4) {
                        this.c0[0].setOnClickListener(new u78(this, (byte) 2));
                    }
                    s8d s8dVar2 = null;
                    for (int i34 = 0; i34 < this.G0.users.size(); i34++) {
                        s8d s8dVar3 = this.G0.users.get(i34);
                        if (s8dVar3.id == this.G0.provider_id) {
                            s8dVar2 = s8dVar3;
                        }
                    }
                    char c4 = 1;
                    this.c0[1] = new cse(context);
                    cse cseVar2 = this.c0[1];
                    rq9 L0 = ave.L0(true);
                    int i35 = ave.X5;
                    xve M2 = bwe.M(i35);
                    int i36 = ave.c6;
                    bwe.Q(cseVar2, L0, M2, bwe.M(i36));
                    if (s8dVar2 != null) {
                        cse cseVar3 = this.c0[1];
                        str6 = uv2.o(s8dVar2.first_name, s8dVar2.last_name);
                        String L02 = rf6.L0(2131746941);
                        fje fjeVar = this.M0;
                        cseVar3.b(R.drawable.msg_payment_provider, str6, L02, ((fjeVar == null || (fjeVar.info.shipping_address == null && this.K0 == null)) && ((zmcVar2 = this.G0.saved_info) == null || zmcVar2.shipping_address == null)) ? false : true);
                        c4 = 1;
                        this.U.addView(this.c0[1]);
                    }
                    this.c0[c4].setVisibility(s8dVar2 != null ? i33 : 8);
                    fje fjeVar2 = this.M0;
                    if (fjeVar2 == null) {
                        if (this.Z0) {
                            hqd hqdVar5 = this.G0;
                            if (hqdVar5 != null) {
                                zmcVar = hqdVar5.saved_info;
                            }
                        }
                        if (this.y0 == 4) {
                            this.J = !this.Z0;
                            if (this.f1 instanceof u2c) {
                                this.J = true;
                            }
                            this.a0 = new p88(this, context);
                            View view = new View(context);
                            bwe.R(view, ave.d0(getThemedColor(i36), 2, -1), null, bwe.M(i36), this.c1);
                            this.a0.addView(view, g2i.c(-1.0f, -1));
                            frameLayout2.addView(this.a0, g2i.e(-1, 48, 80));
                            this.a0.setOnClickListener(new kx5(this, str6, (byte) 18));
                            TextView textView2 = new TextView(context);
                            this.Y = textView2;
                            int i37 = ave.Oi;
                            bwe.X(textView2, i37, getResourceProvider());
                            this.Y.setText(rf6.Z(2131746943, this.V0[0]));
                            this.Y.setTextSize(1, 14.0f);
                            this.Y.setGravity(17);
                            this.Y.setTypeface(pm.o());
                            this.a0.addView(this.Y, g2i.c(-1.0f, -1));
                            ex2 ex2Var2 = new ex2(context, 0);
                            this.s = ex2Var2;
                            ex2Var2.setVisibility(4);
                            int themedColor2 = getThemedColor(i37);
                            this.s.a(805306367 & themedColor2, themedColor2);
                            this.a0.addView(this.s, g2i.c(-1.0f, -1));
                            this.a0.a(this.J, false);
                            this.Y.setAlpha(!this.J ? 0.8f : 1.0f);
                            this.n.setEnabled(false);
                            this.n.getContentView().setVisibility(4);
                            pm.u(context, true);
                            try {
                                h88 h88Var = new h88(context);
                                this.x = h88Var;
                                h88Var.setBackgroundColor(-1);
                                this.x.getSettings().setJavaScriptEnabled(true);
                                this.x.getSettings().setDomStorageEnabled(true);
                                this.x.getSettings().setSupportZoom(true);
                                this.x.getSettings().setBuiltInZoomControls(true);
                                this.x.getSettings().setDisplayZoomControls(false);
                                this.x.getSettings().setUseWideViewPort(true);
                                this.x.getSettings().setMixedContentMode(0);
                                CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                                this.x.setWebViewClient(new i88(this, context, (byte) 0));
                            } catch (Exception e6) {
                                qe4.f(e6);
                            }
                            this.Z = null;
                            if (this.G0.invoice.terms_url != null) {
                                qa9 qa9Var = new qa9(context, getResourceProvider());
                                this.Z = qa9Var;
                                qa9Var.setChecked(this.J);
                                if (TextUtils.isEmpty(this.t0)) {
                                    String L03 = rf6.L0(2131746948);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L03);
                                    int indexOf = L03.indexOf(42);
                                    int lastIndexOf = L03.lastIndexOf(42);
                                    spannableStringBuilder = spannableStringBuilder2;
                                    spannableStringBuilder = spannableStringBuilder2;
                                    if (indexOf != -1 && lastIndexOf != -1) {
                                        SpannableString spannableString = new SpannableString(L03.substring(indexOf + 1, lastIndexOf));
                                        spannableString.setSpan(new eff(this.G0.invoice.terms_url), 0, spannableString.length(), 33);
                                        int i38 = lastIndexOf + 1;
                                        spannableStringBuilder2.replace(indexOf, i38, (CharSequence) spannableString);
                                        L03.substring(0, indexOf);
                                        spannableString.toString();
                                        L03.substring(i38);
                                        spannableStringBuilder = spannableStringBuilder2;
                                    }
                                } else {
                                    String L04 = rf6.L0(2131746949);
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L04);
                                    int indexOf2 = L04.indexOf(42);
                                    int lastIndexOf2 = L04.lastIndexOf(42);
                                    if (indexOf2 != -1 && lastIndexOf2 != -1) {
                                        SpannableString spannableString2 = new SpannableString(L04.substring(indexOf2 + 1, lastIndexOf2));
                                        spannableString2.setSpan(new eff(this.G0.invoice.terms_url), 0, spannableString2.length(), 33);
                                        int i39 = lastIndexOf2 + 1;
                                        spannableStringBuilder3.replace(indexOf2, i39, (CharSequence) spannableString2);
                                        L04 = L04.substring(0, indexOf2) + ((Object) spannableString2) + L04.substring(i39);
                                    }
                                    int indexOf3 = L04.indexOf("%1$s");
                                    spannableStringBuilder = spannableStringBuilder3;
                                    if (indexOf3 != -1) {
                                        spannableStringBuilder3.replace(indexOf3, indexOf3 + 4, (CharSequence) this.t0);
                                        spannableStringBuilder3.setSpan(new xef(pm.o()), indexOf3, this.t0.length() + indexOf3, 33);
                                        spannableStringBuilder = spannableStringBuilder3;
                                    }
                                }
                                this.Z.setText(spannableStringBuilder);
                                qa9 qa9Var2 = this.Z;
                                int i40 = ave.X5;
                                int themedColor3 = getThemedColor(i40);
                                int i41 = ave.c6;
                                bwe.R(qa9Var2, ave.e0(themedColor3, getThemedColor(i41)), bwe.M(i40), bwe.M(i41), getResourceProvider());
                                this.Z.setOnClickListener(new u78(this, (byte) 7));
                                frameLayout2.addView(this.Z, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 48.0f));
                            }
                            WebView webView = this.x;
                            if (webView != null) {
                                frameLayout2.addView(webView, g2i.c(-1.0f, -1));
                                this.x.setVisibility(8);
                            }
                        }
                        this.O[1] = new iga(context, (Object) null);
                        bwe.Z(this.O[1], context, R.drawable.greydivider_bottom, ave.V6);
                        if (i33 == 0 && this.y0 == 4 && this.M0 == null && ((hqdVar = this.G0) == null || hqdVar.saved_info == null)) {
                            c = 1;
                            this.O[1].setVisibility(i33);
                        } else {
                            c = 1;
                        }
                        this.U.addView(this.O[c], g2i.o(-1, i32));
                    } else {
                        zmcVar = fjeVar2.info;
                    }
                    this.c0[2] = new cse(context);
                    this.c0[2].setVisibility(8);
                    this.U.addView(this.c0[2]);
                    if (zmcVar.shipping_address != null) {
                        this.c0[2].setVisibility(0);
                        byte b23 = this.y0;
                        cse[] cseVarArr = this.c0;
                        if (b23 == 4) {
                            bwe.Q(cseVarArr[2], ave.L0(true), bwe.M(i35), bwe.M(i36));
                            b = 3;
                            this.c0[2].setOnClickListener(new u78(this, b));
                        } else {
                            b = 3;
                            bwe.h(i35, getResourceProvider(), cseVarArr[2]);
                        }
                    } else {
                        b = 3;
                    }
                    this.c0[b] = new cse(context);
                    this.c0[b].setVisibility(8);
                    this.U.addView(this.c0[b]);
                    if (zmcVar.name != null) {
                        this.c0[b].setVisibility(0);
                        byte b24 = this.y0;
                        cse[] cseVarArr2 = this.c0;
                        b2 = 4;
                        if (b24 == 4) {
                            bwe.Q(cseVarArr2[b], ave.L0(true), bwe.M(i35), bwe.M(i36));
                            this.c0[b].setOnClickListener(new u78(this, b2));
                        } else {
                            bwe.h(i35, getResourceProvider(), cseVarArr2[b]);
                        }
                    } else {
                        b2 = 4;
                    }
                    this.c0[b2] = new cse(context);
                    this.c0[b2].setVisibility(8);
                    this.U.addView(this.c0[b2]);
                    if (zmcVar.phone != null) {
                        this.c0[b2].setVisibility(0);
                        byte b25 = this.y0;
                        cse[] cseVarArr3 = this.c0;
                        if (b25 == b2) {
                            bwe.Q(cseVarArr3[b2], ave.L0(true), bwe.M(i35), bwe.M(i36));
                            b3 = 5;
                            this.c0[b2].setOnClickListener(new u78(this, b3));
                        } else {
                            b3 = 5;
                            bwe.h(i35, getResourceProvider(), cseVarArr3[b2]);
                        }
                    } else {
                        b3 = 5;
                    }
                    this.c0[b3] = new cse(context);
                    this.c0[b3].setVisibility(8);
                    this.U.addView(this.c0[b3]);
                    if (zmcVar.email != null) {
                        this.c0[b3].setVisibility(0);
                        byte b26 = this.y0;
                        cse[] cseVarArr4 = this.c0;
                        if (b26 == 4) {
                            bwe.Q(cseVarArr4[b3], ave.L0(true), bwe.M(i35), bwe.M(i36));
                            this.c0[b3].setOnClickListener(new u78(this, (byte) 6));
                        } else {
                            bwe.h(i35, getResourceProvider(), cseVarArr4[b3]);
                        }
                    }
                    if (this.K0 != null) {
                        this.c0[6] = new cse(context);
                        bwe.h(i35, getResourceProvider(), this.c0[6]);
                        this.c0[6].b(R.drawable.msg_payment_delivery, this.K0.title, rf6.L0(2131746940), false);
                        this.U.addView(this.c0[6]);
                    }
                    P0(zmcVar);
                    if (this.y0 == 4) {
                    }
                    this.O[1] = new iga(context, (Object) null);
                    bwe.Z(this.O[1], context, R.drawable.greydivider_bottom, ave.V6);
                    if (i33 == 0) {
                    }
                    c = 1;
                    this.U.addView(this.O[c], g2i.o(-1, i32));
                } else if (b10 == 6) {
                    lw3 lw3Var = new lw3(context);
                    this.W = lw3Var;
                    lw3Var.a(rf6.L0(2131746979));
                    lw3 lw3Var2 = this.W;
                    int i42 = ave.X5;
                    bwe.h(i42, getResourceProvider(), lw3Var2);
                    EditTextBoldCursor textView3 = this.W.getTextView();
                    textView3.setInputType(3);
                    textView3.setImeOptions(6);
                    final byte b27 = 1;
                    textView3.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t78
                        public final /* synthetic */ m b;

                        {
                            this.b = this;
                        }

                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView22, int i122, KeyEvent keyEvent) {
                            byte b132 = b27;
                            m mVar = this.b;
                            switch (b132) {
                                case 0:
                                    if (i122 == 6) {
                                        mVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (i122 == 6) {
                                        mVar.O0(false);
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (i122 != 6) {
                                        if (i122 == 5) {
                                            int intValue = ((Integer) textView22.getTag()).intValue();
                                            if (intValue != 0) {
                                                if (intValue == 1) {
                                                    mVar.f[2].requestFocus();
                                                    break;
                                                }
                                            } else {
                                                mVar.f[1].requestFocus();
                                                break;
                                            }
                                        }
                                    } else {
                                        mVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 3:
                                    if (i122 == 5) {
                                        int intValue2 = ((Integer) textView22.getTag()).intValue();
                                        while (true) {
                                            intValue2++;
                                            EditTextBoldCursor[] editTextBoldCursorArr4222 = mVar.f;
                                            if (intValue2 < editTextBoldCursorArr4222.length) {
                                                if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                    mVar.f[intValue2].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i122 == 6) {
                                        mVar.n.performClick();
                                    }
                                    break;
                                default:
                                    if (i122 == 5) {
                                        int intValue3 = ((Integer) textView22.getTag()).intValue();
                                        while (true) {
                                            int i133 = intValue3 + 1;
                                            EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                            if (i133 < editTextBoldCursorArr52.length) {
                                                intValue3 = i133 == 4 ? intValue3 + 2 : i133;
                                                if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                    mVar.f[intValue3].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i122 == 6) {
                                        mVar.n.performClick();
                                    }
                                    break;
                            }
                            return true;
                        }
                    });
                    textView3.addTextChangedListener(new j88(this, (byte) 0));
                    this.U.addView(this.W, g2i.o(-1, -2));
                    this.Q[2] = new hse(context, this.c1);
                    bwe.Z(this.Q[2], context, R.drawable.greydivider, ave.V6);
                    this.U.addView(this.Q[2], g2i.o(-1, -2));
                    this.R[1] = new pte(context, this.c1);
                    pte pteVar = this.R[1];
                    rq9 L05 = ave.L0(true);
                    xve M3 = bwe.M(i42);
                    int i43 = ave.c6;
                    bwe.Q(pteVar, L05, M3, bwe.M(i43));
                    pte pteVar2 = this.R[1];
                    int i44 = ave.A6;
                    pteVar2.setTag(Integer.valueOf(i44));
                    bwe.X(this.R[1].getTextView(), i44, getResourceProvider());
                    this.R[1].b(rf6.L0(2131745649), true);
                    this.U.addView(this.R[1], g2i.o(-1, -2));
                    this.R[1].setOnClickListener(new u78(this, (byte) 8));
                    this.R[0] = new pte(context, this.c1);
                    bwe.Q(this.R[0], ave.L0(true), bwe.M(i42), bwe.M(i43));
                    pte pteVar3 = this.R[0];
                    int i45 = ave.j7;
                    pteVar3.setTag(Integer.valueOf(i45));
                    bwe.X(this.R[0].getTextView(), i45, getResourceProvider());
                    this.R[0].b(rf6.L0(2131754944), false);
                    this.U.addView(this.R[0], g2i.o(-1, -2));
                    this.R[0].setOnClickListener(new u78(this, b11));
                    this.f = new EditTextBoldCursor[3];
                    int i46 = 0;
                    for (int i47 = 3; i46 < i47; i47 = 3) {
                        if (i46 == 0) {
                            this.M[0] = new xi5(context, this.c1);
                            bwe.h(ave.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(rf6.L0(2131746918));
                            this.U.addView(this.M[0], g2i.o(-1, -2));
                        } else if (i46 == 2) {
                            this.M[1] = new xi5(context, this.c1);
                            bwe.h(ave.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(rf6.L0(2131746922));
                            this.U.addView(this.M[1], g2i.o(-1, -2));
                        }
                        FrameLayout frameLayout6 = new FrameLayout(context);
                        frameLayout6.setClipChildren(false);
                        this.U.addView(frameLayout6, g2i.o(-1, 50));
                        int i48 = ave.X5;
                        bwe.h(i48, getResourceProvider(), frameLayout6);
                        if (i46 == 0) {
                            b72 b72Var4 = new b72(context, b18);
                            bwe.h(i48, getResourceProvider(), b72Var4);
                            this.N.add(b72Var4);
                            frameLayout6.addView(b72Var4, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        this.f[i46] = new EditTextBoldCursor(context);
                        this.f[i46].setTag(Integer.valueOf(i46));
                        this.f[i46].setTextSize(1, 16.0f);
                        bwe.D(this.f[i46], ave.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor9 = this.f[i46];
                        int i49 = ave.A6;
                        bwe.X(editTextBoldCursor9, i49, getResourceProvider());
                        this.f[i46].setBackgroundDrawable(null);
                        bwe.v(this.f[i46], i49, getResourceProvider());
                        this.f[i46].setCursorSize(pm.M(20.0f));
                        this.f[i46].setCursorWidth(1.5f);
                        if (i46 == 0 || i46 == 1) {
                            this.f[i46].setInputType(i22);
                            this.f[i46].setTypeface(Typeface.DEFAULT);
                            this.f[i46].setImeOptions(268435461);
                        } else {
                            this.f[i46].setInputType(33);
                            this.f[i46].setImeOptions(268435462);
                        }
                        if (i46 == 0) {
                            this.f[i46].setHint(rf6.L0(2131746921));
                            this.f[i46].requestFocus();
                        } else if (i46 == 1) {
                            this.f[i46].setHint(rf6.L0(2131746919));
                        } else if (i46 == 2) {
                            this.f[i46].setHint(rf6.L0(2131746924));
                        }
                        this.f[i46].setPadding(0, 0, 0, pm.M(6.0f));
                        this.f[i46].setGravity(rf6.a0 ? 5 : 3);
                        frameLayout6.addView(this.f[i46], g2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b28 = 2;
                        this.f[i46].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: t78
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView22, int i122, KeyEvent keyEvent) {
                                byte b132 = b28;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i122 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i122 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i122 != 6) {
                                            if (i122 == 5) {
                                                int intValue = ((Integer) textView22.getTag()).intValue();
                                                if (intValue != 0) {
                                                    if (intValue == 1) {
                                                        mVar.f[2].requestFocus();
                                                        break;
                                                    }
                                                } else {
                                                    mVar.f[1].requestFocus();
                                                    break;
                                                }
                                            }
                                        } else {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 3:
                                        if (i122 == 5) {
                                            int intValue2 = ((Integer) textView22.getTag()).intValue();
                                            while (true) {
                                                intValue2++;
                                                EditTextBoldCursor[] editTextBoldCursorArr4222 = mVar.f;
                                                if (intValue2 < editTextBoldCursorArr4222.length) {
                                                    if (intValue2 != 4 && ((View) editTextBoldCursorArr4222[intValue2].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue2].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i122 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i122 == 5) {
                                            int intValue3 = ((Integer) textView22.getTag()).intValue();
                                            while (true) {
                                                int i133 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i133 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i133 == 4 ? intValue3 + 2 : i133;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i122 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i46 == 1) {
                            this.Q[0] = new hse(context, this.c1);
                            this.Q[0].setText(rf6.L0(2131746920));
                            bwe.Z(this.Q[0], context, R.drawable.greydivider, ave.V6);
                            this.U.addView(this.Q[0], g2i.o(-1, -2));
                        } else if (i46 == 2) {
                            this.Q[1] = new hse(context, this.c1);
                            this.Q[1].setText(rf6.L0(2131746923));
                            bwe.Z(this.Q[1], context, R.drawable.greydivider_bottom, ave.V6);
                            this.U.addView(this.Q[1], g2i.o(-1, -2));
                        }
                        i46++;
                        i22 = ws7.M1;
                        b18 = 16;
                    }
                    X0();
                }
            }
        }
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r0) {
            hqd hqdVar = this.G0;
            hqdVar.password_missing = false;
            hqdVar.can_save_credentials = true;
            Y0();
            return;
        }
        if (i == ws7.t0) {
            hqd hqdVar2 = this.G0;
            hqdVar2.password_missing = true;
            hqdVar2.can_save_credentials = false;
            Y0();
            return;
        }
        if (i == ws7.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    public final void f0() {
        if (zhf.h(this.currentAccount).y != null && zhf.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            zhf.h(this.currentAccount).y = null;
            zhf.h(this.currentAccount).u(false);
        }
        if (zhf.h(this.currentAccount).y != null) {
            M0();
            return;
        }
        if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            pm.F3(2.5f, this.f[1], null);
            return;
        }
        String obj = this.f[1].getText().toString();
        V0(true, true);
        R0(true);
        twd twdVar = new twd();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(twdVar, new z78(this, obj, twdVar, r1), (this.a1 ? (byte) 8 : (byte) 0) | 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wue getResourceProvider() {
        return this.c1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new dwe((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
                i++;
            }
        } else {
            arrayList.add(new dwe((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.A6));
            arrayList.add(new dwe((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            xi5[] xi5VarArr = this.M;
            if (i3 >= xi5VarArr.length) {
                break;
            }
            arrayList.add(new dwe(xi5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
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
            arrayList.add(new dwe((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new dwe(this.P, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.G6));
        arrayList.add(new dwe(this.P, 0, new Class[]{vre.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, ave.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new dwe(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m6));
        while (true) {
            cse[] cseVarArr = this.c0;
            if (i7 >= cseVarArr.length) {
                arrayList.add(new dwe(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
                arrayList.add(new dwe(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.c6));
                return arrayList;
            }
            arrayList.add(new dwe(cseVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.X5));
            i7++;
        }
    }

    public final void i0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        rq9 L0 = ave.L0(true);
        xve M = bwe.M(ave.X5);
        xve M2 = bwe.M(ave.c6);
        frameLayout.setBackground(L0);
        bwe.j(frameLayout, L0, M, M2, null);
        this.S.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.setClickable(true);
        this.T.setFocusable(true);
        this.T.setBackgroundResource(R.drawable.googlepay_button_no_shadow_background);
        String str = this.O0;
        FrameLayout frameLayout3 = this.T;
        if (str == null) {
            frameLayout3.setPadding(pm.M(10.0f), pm.M(2.0f), pm.M(10.0f), pm.M(2.0f));
        } else {
            frameLayout3.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
        }
        this.S.addView(this.T, g2i.c(48.0f, -1));
        this.T.setOnClickListener(new u78(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, g2i.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(R.drawable.buy_with_googlepay_button_content);
        linearLayout.addView(imageView, g2i.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(R.drawable.googlepay_button_overlay);
        this.T.addView(imageView2, g2i.c(-1.0f, -1));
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
                    str = oc8.i(telephonyManager.getLine1Number(), false);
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
            qe4.g(e, true);
        }
    }

    public final long l0() {
        g2c g2cVar = this.f1;
        if (!(g2cVar instanceof u2c)) {
            return 0L;
        }
        h7c h7cVar = ((u2c) g2cVar).purpose;
        if (h7cVar instanceof n7c) {
            return ((n7c) h7cVar).stars;
        }
        if (h7cVar instanceof p7c) {
            return ((p7c) h7cVar).stars;
        }
        if (h7cVar instanceof o7c) {
            return ((o7c) h7cVar).stars;
        }
        return 0L;
    }

    public final long m0() {
        h4c h4cVar;
        g2c g2cVar = this.f1;
        if (!(g2cVar instanceof u2c)) {
            return 0L;
        }
        h7c h7cVar = ((u2c) g2cVar).purpose;
        if (h7cVar instanceof n7c) {
            w7c w7cVar = ((n7c) h7cVar).user_id;
            if (w7cVar != null) {
                return w7cVar.user_id;
            }
            return 0L;
        }
        if (!(h7cVar instanceof o7c) || (h4cVar = ((o7c) h7cVar).boost_peer) == null) {
            return 0L;
        }
        return nth.m(h4cVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String n0(ArrayList arrayList) {
        String str;
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((i9c) arrayList.get(i)).amount;
        }
        rf6.D0();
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
            j += ((i9c) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return rf6.D0().p(j, this.G0.invoice.currency);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            pm.h3(new t85((Object) this, i2, (Object) intent, (byte) 25));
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
        ws7.f(this.currentAccount).b(this, ws7.r0);
        ws7.f(this.currentAccount).b(this, ws7.t0);
        if (this.y0 != 4 || this.Z0) {
            ws7.f(this.currentAccount).a(this, ws7.c1);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        q88 q88Var = this.X;
        if (q88Var != null) {
            q88Var.Q();
        }
        int i = 0;
        pm.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                fo5 fo5Var = this.parentLayout;
                if (fo5Var != null && fo5Var.getFragmentStack() != null) {
                    int indexOf = this.parentLayout.getFragmentStack().indexOf(this);
                    if (indexOf == -1) {
                        indexOf = this.parentLayout.getFragmentStack().size();
                    }
                    while (true) {
                        if (i >= this.parentLayout.getFragmentStack().size()) {
                            i = indexOf;
                            break;
                        } else if (((org.telegram.ui.ActionBar.e) this.parentLayout.getFragmentStack().get(i)) instanceof m) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    i -= indexOf;
                }
                if (i == 0) {
                    this.d1.d(this.j1);
                }
            }
        }
        ws7.f(this.currentAccount).n(this, ws7.r0);
        ws7.f(this.currentAccount).n(this, ws7.t0);
        if (this.y0 != 4 || this.Z0) {
            ws7.f(this.currentAccount).n(this, ws7.c1);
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
                qe4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (oia.q.length() == 0 || oia.y)) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                pm.j2();
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
        super.onFragmentDestroy();
        this.U0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        pm.a3(getParentActivity(), this.classGuid);
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && !this.G0.invoice.test) {
                getParentActivity().getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                pm.j2();
            } else if (oia.q.length() == 0 || oia.y) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                pm.j2();
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                pm.z3(scrollView, getThemedColor(ave.m8));
            }
            if (this.f == null) {
                return;
            }
            getThemedColor(ave.A6);
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    bwe.l(editTextBoldCursor, 30, ave.A6, this.c1);
                }
                i++;
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
                ymc ymcVar = this.J0;
                if (ymcVar != null) {
                    String str = ymcVar.url;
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
            pm.i3(new r78(this, b2), 100L);
            return;
        }
        if (b == 3) {
            this.f[1].requestFocus();
            pm.J3(this.f[1]);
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
        pm.J3(this.f[0]);
    }

    public final void p0() {
        int i;
        int i2;
        boolean z;
        byte b = this.y0;
        byte b2 = 3;
        byte b3 = 2;
        if (b == 0) {
            q88 q88Var = this.X;
            if (q88Var != null) {
                q88Var.G0(this.M0);
                finishFragment();
                return;
            }
            if (this.G0.invoice.flexible) {
                i = 1;
            } else if (this.C0 == null && this.A0 == null) {
                i = 2;
            } else {
                if (zhf.h(this.currentAccount).y != null && zhf.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                    zhf.h(this.currentAccount).y = null;
                    zhf.h(this.currentAccount).u(false);
                }
                i = zhf.h(this.currentAccount).y != null ? 4 : 3;
            }
            if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                U0(new r78(this, b3));
                return;
            }
            m mVar = new m(this.f1, this.G0, this.R0, this.S0, i, this.I0, null, null, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
            mVar.g1 = this.g1;
            mVar.h1 = this.h1;
            presentFragment(mVar, this.W0);
            return;
        }
        if (b == 1) {
            if (this.A0 == null && this.B0 == null) {
                if (this.C0 != null) {
                    if (zhf.h(this.currentAccount).y != null && zhf.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        zhf.h(this.currentAccount).y = null;
                        zhf.h(this.currentAccount).u(false);
                    }
                    if (zhf.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new r78(this, b3));
                    return;
                }
                m mVar2 = new m(this.f1, this.G0, this.R0, this.S0, i2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                mVar2.g1 = this.g1;
                mVar2.h1 = this.h1;
                presentFragment(mVar2, this.W0);
                return;
            }
            i2 = 4;
            if (i2 != 2) {
            }
            m mVar22 = new m(this.f1, this.G0, this.R0, this.S0, i2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
            mVar22.g1 = this.g1;
            mVar22.h1 = this.h1;
            presentFragment(mVar22, this.W0);
            return;
        }
        if (b == 2) {
            hqd hqdVar = this.G0;
            if (hqdVar.password_missing && (z = this.Y0)) {
                m mVar3 = new m(this.f1, hqdVar, this.R0, this.S0, 6, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, z, this.N0, this.v0, this.a1);
                this.j0 = mVar3;
                mVar3.g1 = this.g1;
                mVar3.h1 = this.h1;
                mVar3.Q0(this.e0);
                m mVar4 = this.j0;
                mVar4.X = new e88(this, (byte) 1);
                presentFragment(mVar4, this.W0);
                return;
            }
            q88 q88Var2 = this.X;
            if (q88Var2 != null) {
                q88Var2.R(this.A0, this.B0, this.Y0, this.N0, null);
                finishFragment();
                return;
            } else {
                m mVar5 = new m(this.f1, hqdVar, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
                mVar5.g1 = this.g1;
                mVar5.h1 = this.h1;
                presentFragment(mVar5, this.W0);
                return;
            }
        }
        if (b == 3) {
            m mVar6 = new m(this.f1, this.G0, this.R0, this.S0, this.z0 ? 4 : 2, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
            mVar6.g1 = this.g1;
            mVar6.h1 = this.h1;
            presentFragment(mVar6, true);
            return;
        }
        if (b != 4) {
            if (b == 6) {
                if (this.X.R(this.A0, this.B0, this.Y0, this.N0, this.C0)) {
                    finishFragment();
                    return;
                }
                m mVar7 = new m(this.f1, this.G0, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, false);
                mVar7.g1 = this.g1;
                mVar7.h1 = this.h1;
                presentFragment(mVar7, true);
                return;
            }
            return;
        }
        boolean z2 = this.Z0;
        int i3 = ws7.c1;
        if (z2) {
            ws7.f(this.currentAccount).n(this, i3);
        }
        ws7.f(this.currentAccount).k(i3, new Object[0]);
        if (getMessagesController().h4 != null) {
            pm.i3(new r78(this, b2), 500L);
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
    public final void q0(g2c g2cVar, hqd hqdVar, z77 z77Var, String str, int i, asd asdVar, zvc zvcVar, Long l, String str2, String str3, fje fjeVar, boolean z, f4c f4cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = f4cVar;
        this.I0 = asdVar;
        this.G0 = hqdVar;
        this.K0 = zvcVar;
        this.L0 = l;
        this.R0 = z77Var;
        this.S0 = str;
        this.f1 = g2cVar;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(hqdVar.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        s8d b2 = getMessagesController().b2(Long.valueOf(hqdVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = hqdVar.title;
        this.M0 = fjeVar;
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
            anc ancVar = this.G0.saved_credentials.get(0);
            this.C0 = ancVar;
            this.B0 = ancVar.title;
        }
    }

    public final void r0(Context context) {
        Optional empty;
        if (getParentActivity() != null) {
            u10 u10Var = new u10();
            byte b = this.G0.invoice.test ? (byte) 3 : (byte) 1;
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                qf6.j(loa.k(b, "Invalid environment value "));
                return;
            }
            u10Var.a = b;
            this.e = new fd4(context, wxf.a, new vxf(u10Var), y45.c);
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
                dx5 dx5Var = new dx5();
                z6i.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
                dx5Var.f = jSONObject;
                fd4 fd4Var = this.e;
                fd4Var.getClass();
                wqe b3 = xqe.b();
                b3.d = (char) 23705;
                b3.a = new y6g((Object) dx5Var, (byte) 4);
                fd4Var.e(0, b3.a()).addOnCompleteListener(getParentActivity(), new w78(this, b2));
            }
        }
    }

    public final void s0(TLObject tLObject, jxb jxbVar, bxd bxdVar) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            zhf.h(this.currentAccount).y = (lfd) tLObject;
            zhf.h(this.currentAccount).u(false);
            p0();
            return;
        }
        if (!jxbVar.text.equals("PASSWORD_HASH_INVALID")) {
            sk.c0(this.currentAccount, jxbVar, this, bxdVar, new Object[0]);
            return;
        }
        try {
            this.f[1].performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        pm.F3(3.25f, this.f[1], null);
        this.f[1].setText("");
    }

    public final void t0(led ledVar, byte[] bArr) {
        umc umcVar = ledVar.current_algo;
        byte[] c = umcVar instanceof vmc ? k8i.c(bArr, (vmc) umcVar) : null;
        bxd bxdVar = new bxd();
        bxdVar.period = 1800;
        pa7 pa7Var = new pa7(this, bxdVar, (byte) 9);
        umc umcVar2 = ledVar.current_algo;
        if (!(umcVar2 instanceof vmc)) {
            jxb jxbVar = new jxb();
            jxbVar.text = "PASSWORD_HASH_INVALID";
            pa7Var.run(null, jxbVar);
            return;
        }
        t0c d = k8i.d(c, ledVar.srp_id, ledVar.srp_B, (vmc) umcVar2);
        bxdVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(bxdVar, pa7Var, 10);
            return;
        }
        jxb jxbVar2 = new jxb();
        jxbVar2.text = "ALGO_INVALID";
        pa7Var.run(null, jxbVar2);
    }

    public final void u0(jxb jxbVar, TLObject tLObject, String str, twd twdVar) {
        if (jxbVar != null) {
            sk.c0(this.currentAccount, jxbVar, this, twdVar, new Object[0]);
            V0(true, false);
            R0(false);
            return;
        }
        led ledVar = (led) tLObject;
        if (!TwoStepVerificationActivity.i0(ledVar, false)) {
            sk.u0(getParentActivity(), rf6.M0(2131743233, null), true);
        } else if (ledVar.has_password) {
            Utilities.e.b(new ky7((Object) this, (Object) ledVar, (Object) pm.k1(str), (byte) 10));
        } else {
            this.z0 = false;
            p0();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c9, code lost:
    
        if (r8.phone_requested == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x00d5, code lost:
    
        if (r23.N0 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x00df, code lost:
    
        if (r2.invoice.flexible != false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v0(View view, String str) {
        int i;
        fje fjeVar;
        qa9 qa9Var = this.Z;
        if (qa9Var != null && !this.J) {
            this.d0 = -this.d0;
            pm.F3(this.d0, qa9Var.getTextView(), null);
            pm.F3(this.d0, this.Z.getCheckBox(), null);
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
            byte b2 = 29;
            dr7 dr7Var = new dr7(this, view, b2);
            if (this.U0) {
                return;
            }
            V0(true, true);
            fje fjeVar2 = new fje();
            this.M0 = fjeVar2;
            g2c g2cVar = this.f1;
            if (g2cVar != null) {
                fjeVar2.invoice = g2cVar;
            } else {
                if (this.R0 != null) {
                    i2c i2cVar = new i2c();
                    i2cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
                    i2cVar.msg_id = this.R0.j1();
                    fjeVar = this.M0;
                    fjeVar.invoice = i2cVar;
                } else {
                    m2c m2cVar = new m2c();
                    m2cVar.slug = this.S0;
                    fjeVar = this.M0;
                    fjeVar.invoice = m2cVar;
                }
                fjeVar2 = fjeVar;
            }
            fjeVar2.save = true;
            fjeVar2.info = this.G0.saved_info;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(fjeVar2, new ub5(this, dr7Var, fjeVar2, b2), (this.a1 ? 8 : 0) | 2);
            return;
        }
        if (z) {
            hqd hqdVar = this.G0;
            zmc zmcVar = hqdVar.saved_info;
            if (zmcVar == null) {
                p8c p8cVar = hqdVar.invoice;
                if (!p8cVar.shipping_address_requested) {
                    if (!p8cVar.email_requested) {
                        if (!p8cVar.name_requested) {
                        }
                    }
                }
                if (zmcVar == null) {
                    p8c p8cVar2 = hqdVar.invoice;
                    if (p8cVar2.shipping_address_requested || p8cVar2.email_requested || p8cVar2.name_requested || p8cVar2.phone_requested) {
                        i = 0;
                        if (i != 2 && !hqdVar.additional_methods.isEmpty()) {
                            Objects.requireNonNull(view);
                            U0(new fe(view, (byte) 4));
                            return;
                        } else {
                            m mVar = new m(this.f1, this.G0, this.R0, this.S0, i, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, null, this.v0, this.a1);
                            mVar.g1 = this.g1;
                            mVar.h1 = this.h1;
                            presentFragment(mVar);
                            return;
                        }
                    }
                }
                i = (this.C0 == null && this.A0 == null && this.N0 == null) ? 2 : 1;
                if (i != 2) {
                }
                m mVar2 = new m(this.f1, this.G0, this.R0, this.S0, i, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, null, this.v0, this.a1);
                mVar2.g1 = this.g1;
                mVar2.h1 = this.h1;
                presentFragment(mVar2);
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
            if (zhf.h(this.currentAccount).y != null && zhf.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                zhf.h(this.currentAccount).y = null;
                zhf.h(this.currentAccount).u(false);
            }
            if (zhf.h(this.currentAccount).y == null) {
                this.b1 = true;
                m mVar3 = new m(this.f1, this.G0, this.R0, this.S0, 3, this.I0, this.K0, this.L0, null, this.B0, this.M0, this.Y0, null, this.v0, this.a1);
                mVar3.g1 = this.g1;
                mVar3.h1 = this.h1;
                presentFragment(mVar3);
                this.b1 = false;
                return;
            }
            if (this.Z0) {
                this.Z0 = false;
                ws7.f(this.currentAccount).n(this, ws7.c1);
            }
        }
        s8d s8dVar = this.p0;
        if (s8dVar == null || s8dVar.verified) {
            W0(this.V0[0]);
            return;
        }
        String str2 = "payment_warning_" + this.p0.id;
        SharedPreferences sharedPreferences = gg7.w1(this.currentAccount).c4;
        if (sharedPreferences.getBoolean(str2, false)) {
            W0(this.V0[0]);
            return;
        }
        sharedPreferences.edit().putBoolean(str2, true).commit();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131746884, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.a0("PaymentWarningText", null, 2131746883, this.t0, str);
        alertDialog$Builder.j(rf6.M0(2131751694, null), new w78(this, b));
        showDialog(bfVar);
    }

    public final void w0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new qxd(), new mf1((byte) 2), this.a1 ? 8 : 0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131745648, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = rf6.M0(R.string.AppName, null);
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        showDialog(bfVar);
    }

    public final void x0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof nqd) {
            n2b.v1(getParentActivity(), this.currentAccount, (nqd) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof lqd) || (R = LaunchActivity.R()) == null) {
            return;
        }
        uh0 uh0Var = new uh0();
        uh0Var.a = true;
        m mVar = new m((lqd) tLObject);
        mVar.g1 = this.g1;
        mVar.h1 = this.h1;
        R.showAsSheet(mVar, uh0Var);
    }

    public final void y0(c41 c41Var, boolean z, fac[] facVarArr) {
        c41Var.b();
        if (!z) {
            phe pheVar = new phe();
            pheVar.msg_id = facVarArr[0].id;
            pheVar.peer = gg7.w1(this.currentAccount).p1(facVarArr[0].peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(pheVar, new s78(this, (byte) 1), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(wu1.qa(facVarArr[0].id, z77.E0(facVarArr[0])));
        }
    }

    public final void z0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof nqd) {
            n2b.v1(getParentActivity(), this.currentAccount, (nqd) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof lqd) || (R = LaunchActivity.R()) == null) {
            return;
        }
        uh0 uh0Var = new uh0();
        uh0Var.a = true;
        m mVar = new m((lqd) tLObject);
        mVar.g1 = this.g1;
        mVar.h1 = this.h1;
        R.showAsSheet(mVar, uh0Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public m(hqd hqdVar, z77 z77Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new xi5[3];
        this.N = new ArrayList();
        this.O = new iga[3];
        this.Q = new hse[3];
        this.R = new pte[2];
        this.c0 = new cse[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        q0(null, hqdVar, z77Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public m(g2c g2cVar, hqd hqdVar, z77 z77Var, String str, int i, asd asdVar, zvc zvcVar, Long l, String str2, String str3, fje fjeVar, boolean z, f4c f4cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new xi5[3];
        this.N = new ArrayList();
        this.O = new iga[3];
        this.Q = new hse[3];
        this.R = new pte[2];
        this.c0 = new cse[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        q0(g2cVar, hqdVar, z77Var, str, i, asdVar, zvcVar, l, str2, str3, fjeVar, z, f4cVar, eVar, z2);
    }

    public m(hqd hqdVar, g2c g2cVar, org.telegram.ui.ActionBar.e eVar) {
        this(g2cVar, hqdVar, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
