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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class m extends org.telegram.ui.ActionBar.e implements fq7 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public xlc C0;
    public boolean D0;
    public ox2 E0;
    public String F0;
    public mqd G0;
    public boolean H;
    public final qqd H0;
    public ScrollView I;
    public fsd I0;
    public boolean J;
    public vlc J0;
    public boolean K;
    public wvc K0;
    public TextView L;
    public Long L0;
    public final bh5[] M;
    public nje M0;
    public final ArrayList N;
    public p2c N0;
    public final uba[] O;
    public String O0;
    public ase P;
    public String P0;
    public final mse[] Q;
    public JSONObject Q0;
    public final tte[] R;
    public n57 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public yse V;
    public String[] V0;
    public bv3 W;
    public boolean W0;
    public a68 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public a79 Z;
    public boolean Z0;
    public final ArrayList a;
    public z58 a0;
    public boolean a1;
    public final HashMap b;
    public up0 b0;
    public boolean b1;
    public final HashMap c;
    public final hse[] c0;
    public ave c1;
    public final HashMap d;
    public float d0;
    public b68 d1;
    public mb4 e;
    public oed e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public n0c f1;
    public int g0;
    public xjf g1;
    public t39[] h;
    public c58 h0;
    public xjf h1;
    public boolean i0;
    public h12 i1;
    public m j0;
    public int j1;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public t7 n;
    public String n0;
    public boolean o0;
    public w8d p0;
    public boolean q0;
    public fw2 r;
    public boolean r0;
    public fw2 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public n58 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public m(qqd qqdVar) {
        super(null);
        nje njeVar;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new bh5[3];
        this.N = new ArrayList();
        this.O = new uba[3];
        this.Q = new mse[3];
        this.R = new tte[2];
        this.c0 = new hse[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        nqd nqdVar = new nqd();
        this.G0 = nqdVar;
        this.H0 = qqdVar;
        nqdVar.bot_id = qqdVar.bot_id;
        nqdVar.invoice = qqdVar.invoice;
        nqdVar.provider_id = qqdVar.provider_id;
        nqdVar.users = qqdVar.users;
        this.K0 = qqdVar.shipping;
        long j = qqdVar.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        w8d b2 = getMessagesController().b2(Long.valueOf(qqdVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = qqdVar.title;
        if (qqdVar.info != null) {
            this.M0 = new nje();
            if (this.R0 != null) {
                p0c p0cVar = new p0c();
                p0cVar.peer = getMessagesController().n1(qqdVar.bot_id);
                njeVar = this.M0;
                njeVar.invoice = p0cVar;
            } else {
                t0c t0cVar = new t0c();
                t0cVar.slug = this.S0;
                njeVar = this.M0;
                njeVar.invoice = t0cVar;
            }
            njeVar.info = qqdVar.info;
        }
        this.B0 = qqdVar.credentials_title;
    }

    public static JSONObject j0() {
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
        if (tLObject instanceof sqd) {
            oxa.v1(getParentActivity(), this.currentAccount, (sqd) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof qqd) || (R = LaunchActivity.R()) == null) {
            return;
        }
        th0 th0Var = new th0();
        th0Var.a = true;
        m mVar = new m((qqd) tLObject);
        mVar.g1 = this.g1;
        mVar.h1 = this.h1;
        R.showAsSheet(mVar, th0Var);
    }

    public final void B0(w31 w31Var, boolean z, a9c a9cVar) {
        w31Var.b();
        if (!z) {
            xhe xheVar = new xhe();
            xheVar.msg_id = a9cVar.id;
            xheVar.peer = rd7.w1(this.currentAccount).p1(a9cVar.peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(xheVar, new d58(this, (byte) 3), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(ku1.qa(a9cVar.id, n57.E0(a9cVar)));
        }
    }

    public final /* synthetic */ void C0(bvb bvbVar, cje cjeVar) {
        sk.c0(this.currentAccount, bvbVar, this, cjeVar, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        b68 b68Var = this.d1;
        if (b68Var != null) {
            b68Var.c(4);
        }
    }

    public final void D0(fsd fsdVar) {
        this.I0 = fsdVar;
        if (this.G0.saved_info != null && !this.X0) {
            dhe dheVar = new dhe();
            dheVar.info = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(dheVar, new gf1((byte) 2), this.a1 ? 8 : 0);
        }
        p0();
        R0(false);
        V0(true, false);
    }

    public final /* synthetic */ void E0(bvb bvbVar, TLObject tLObject) {
        R0(false);
        V0(true, false);
        if (bvbVar != null) {
            String str = bvbVar.text;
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
                    sk.c0(this.currentAccount, bvbVar, this, tLObject, new Object[0]);
                    break;
            }
        }
    }

    public final void F0(bvb bvbVar, boolean z, TLObject tLObject, String str) {
        if (bvbVar != null && "SRP_ID_INVALID".equals(bvbVar.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new r91(this, z, (byte) 8), 8);
            return;
        }
        V0(true, false);
        if (z) {
            oed oedVar = this.e0;
            oedVar.has_password = false;
            oedVar.current_algo = null;
            this.X.D(oedVar);
            finishFragment();
            return;
        }
        if (bvbVar == null) {
            if (!dja.b(xfb.b, tLObject) || getParentActivity() == null) {
                return;
            }
            p0();
            return;
        }
        if (!bvbVar.text.equals("EMAIL_UNCONFIRMED") && !bvbVar.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (bvbVar.text.equals("EMAIL_INVALID")) {
                T0(md6.M0(R.string.AppName, null), md6.M0(2131746977, null));
                return;
            } else if (!bvbVar.text.startsWith("FLOOD_WAIT")) {
                T0(md6.M0(R.string.AppName, null), bvbVar.text);
                return;
            } else {
                int intValue = Utilities.A(bvbVar.text).intValue();
                T0(md6.M0(R.string.AppName, null), md6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? md6.G(intValue, "Seconds", new Object[0]) : md6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        this.g0 = Utilities.A(bvbVar.text).intValue();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(md6.M0(2131747363, null), new fi6(this, str, (byte) 21));
        String M0 = md6.M0(2131742068, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = md6.M0(2131742069, null);
        Dialog showDialog = showDialog(bfVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    public final void G0(boolean z, String str, String str2, kzd kzdVar) {
        oj1 oj1Var = new oj1((Object) this, z, (Object) str, (byte) 13);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(kzdVar, oj1Var, 10);
            return;
        }
        byte[] k12 = pm.k1(str2);
        rlc rlcVar = this.e0.new_algo;
        if (!(rlcVar instanceof slc)) {
            bvb bvbVar = new bvb();
            bvbVar.text = "PASSWORD_HASH_INVALID";
            oj1Var.run(null, bvbVar);
            return;
        }
        kzdVar.new_settings.new_password_hash = x8i.b(k12, (slc) rlcVar);
        if (kzdVar.new_settings.new_password_hash == null) {
            bvb bvbVar2 = new bvb();
            bvbVar2.text = "ALGO_INVALID";
            oj1Var.run(null, bvbVar2);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(kzdVar, oj1Var, 10);
    }

    public final /* synthetic */ void H0(bvb bvbVar, TLMethod tLMethod) {
        R0(false);
        V0(true, false);
        if (bvbVar != null) {
            sk.c0(this.currentAccount, bvbVar, this, tLMethod, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ywd(), new d58(this, (byte) 0), 10);
    }

    public final boolean J0(hm5 hm5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (hm5Var != null) {
                ArrayList arrayList = new ArrayList(hm5Var.getFragmentStack());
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
        if (((str != null && str.equalsIgnoreCase((String) getMessagesController().r4.W0.g) && this.S0 == null) || (this.S0 != null && ((String) getMessagesController().r4.Y0.g) != null && Objects.equals(this.S0, (String) getMessagesController().r4.Y0.g))) && hm5Var != null) {
            ArrayList arrayList2 = new ArrayList(hm5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof ku1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) hm5Var).T(premiumPreviewFragment, !isFinishing());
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
        byte b = 0;
        if (split.length == 2) {
            Integer A = Utilities.A(split[0]);
            num2 = Utilities.A(split[1]);
            num = A;
        } else {
            num = null;
            num2 = null;
        }
        vd1 vd1Var = new vd1(this.f[0].getText().toString(), num, num2, this.f[3].getText().toString(), this.f[2].getText().toString(), null, null, null, null, this.f[5].getText().toString(), this.f[4].getText().toString(), null, null, null, null, null, null);
        this.B0 = vd1Var.c() + " *" + vd1Var.d();
        boolean z3 = num != null && num2 != null && yhf.h(this.currentAccount).d().startsWith("7") && "smartglocal".equals(this.G0.native_provider) && (num2.intValue() > 22 || (num2.intValue() == 22 && num.intValue() > 1));
        String str = (String) vd1Var.a;
        if (!sbi.d(str)) {
            String replaceAll = str.trim().replaceAll("\\s+|-", "");
            if (!sbi.d(replaceAll) && replaceAll != null) {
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
                                String c = vd1Var.c();
                                byte b2 = 16;
                                if (!"American Express".equals(c) ? !(!"Diners Club".equals(c) ? replaceAll.length() != 16 : replaceAll.length() != 14) : replaceAll.length() == 15) {
                                    if (!z3) {
                                        Object obj = vd1Var.m;
                                        Integer num4 = (Integer) obj;
                                        if (num4 != null && num4.intValue() >= 1 && num4.intValue() <= 12) {
                                            Object obj2 = vd1Var.n;
                                            Integer num5 = (Integer) obj2;
                                            if (num5 != null) {
                                                int a = rsh.a(num5.intValue());
                                                if (fh5.I == null) {
                                                    fh5.I = new fh5(b2);
                                                }
                                                if (a >= Calendar.getInstance().get(1)) {
                                                    Integer num6 = (Integer) obj;
                                                    if (num6 != null && num6.intValue() >= 1 && num6.intValue() <= 12 && (num3 = (Integer) obj2) != null) {
                                                        int a2 = rsh.a(num3.intValue());
                                                        if (fh5.I == null) {
                                                            fh5.I = new fh5(b2);
                                                        }
                                                        if (a2 >= Calendar.getInstance().get(1)) {
                                                            int intValue = ((Integer) obj2).intValue();
                                                            int intValue2 = ((Integer) obj).intValue();
                                                            int a3 = rsh.a(intValue);
                                                            if (fh5.I == null) {
                                                                fh5.I = new fh5(b2);
                                                            }
                                                            if (a3 >= Calendar.getInstance().get(1)) {
                                                                if (fh5.I == null) {
                                                                    fh5.I = new fh5(b2);
                                                                }
                                                                Calendar calendar = Calendar.getInstance();
                                                                if (rsh.a(intValue) != calendar.get(1) || intValue2 >= calendar.get(2) + 1) {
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
                                    String str2 = (String) vd1Var.b;
                                    if (!sbi.d(str2)) {
                                        String trim = str2.trim();
                                        String c2 = vd1Var.c();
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
                                                            abb abbVar = new abb(new qh7((byte) 28), b);
                                                            qh7.b0(str3);
                                                            q58 q58Var = new q58(this);
                                                            try {
                                                                qh7.b0(str3);
                                                                new zab(abbVar, str3, vd1Var, q58Var).execute(new Void[0]);
                                                            } catch (s60 e) {
                                                                q58Var.a(e);
                                                            }
                                                        } else if ("smartglocal".equals(this.G0.native_provider)) {
                                                            new u58(this, vd1Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                                        }
                                                        return;
                                                    } catch (Exception e2) {
                                                        xc4.g(e2, true);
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
        cje cjeVar = new cje();
        n0c n0cVar = this.f1;
        if (n0cVar != null) {
            cjeVar.invoice = n0cVar;
        } else if (this.R0 != null) {
            p0c p0cVar = new p0c();
            p0cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
            p0cVar.msg_id = this.R0.j1();
            cjeVar.invoice = p0cVar;
        } else {
            t0c t0cVar = new t0c();
            t0cVar.slug = this.S0;
            cjeVar.invoice = t0cVar;
        }
        cjeVar.form_id = this.G0.form_id;
        if (yhf.h(this.currentAccount).y == null || this.C0 == null) {
            p2c p2cVar = this.N0;
            if (p2cVar != null) {
                cjeVar.credentials = p2cVar;
            } else {
                o2c o2cVar = new o2c();
                o2cVar.save = this.Y0;
                vpb vpbVar = new vpb();
                o2cVar.data = vpbVar;
                vpbVar.data = this.A0;
                cjeVar.credentials = o2cVar;
            }
        } else {
            q2c q2cVar = new q2c();
            q2cVar.id = this.C0.id;
            q2cVar.tmp_password = yhf.h(this.currentAccount).y.tmp_password;
            cjeVar.credentials = q2cVar;
        }
        fsd fsdVar = this.I0;
        if (fsdVar != null && (str = fsdVar.id) != null) {
            cjeVar.requested_info_id = str;
        }
        wvc wvcVar = this.K0;
        if (wvcVar != null) {
            cjeVar.shipping_option_id = wvcVar.id;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            cjeVar.tip_amount = l != null ? l.longValue() : 0L;
            cjeVar.flags |= 4;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(cjeVar, new c87(this, cjeVar, (byte) 8), (this.a1 ? 8 : 0) | 2);
    }

    public final void N0() {
        nje njeVar;
        if (this.U0) {
            return;
        }
        V0(true, true);
        nje njeVar2 = new nje();
        this.M0 = njeVar2;
        n0c n0cVar = this.f1;
        if (n0cVar != null) {
            njeVar2.invoice = n0cVar;
        } else {
            if (this.R0 != null) {
                p0c p0cVar = new p0c();
                p0cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
                p0cVar.msg_id = this.R0.j1();
                njeVar = this.M0;
                njeVar.invoice = p0cVar;
            } else {
                t0c t0cVar = new t0c();
                t0cVar.slug = this.S0;
                njeVar = this.M0;
                njeVar.invoice = t0cVar;
            }
            njeVar2 = njeVar;
        }
        njeVar2.save = this.X0;
        njeVar2.info = new wlc();
        if (this.G0.invoice.name_requested) {
            this.M0.info.name = this.f[6].getText().toString();
        }
        if (this.G0.invoice.phone_requested) {
            this.M0.info.phone = "+" + this.f[8].getText().toString() + this.f[9].getText().toString();
        }
        byte b = 7;
        if (this.G0.invoice.email_requested) {
            this.M0.info.email = this.f[7].getText().toString().trim();
        }
        if (this.G0.invoice.shipping_address_requested) {
            this.M0.info.shipping_address = new voc();
            this.M0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.M0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.M0.info.shipping_address.city = this.f[2].getText().toString();
            this.M0.info.shipping_address.state = this.f[3].getText().toString();
            voc vocVar = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            vocVar.country_iso2 = str;
            vocVar.post_code = this.f[5].getText().toString();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(this.M0, new c87(this, this.M0, b), (this.a1 ? 8 : 0) | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        byte b = 2;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                bv3 bv3Var = this.W;
                try {
                    bv3Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                pm.F3(2.5f, bv3Var, null);
                return;
            } else {
                V0(true, true);
                yvd yvdVar = new yvd();
                yvdVar.code = text;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(yvdVar, new d58(this, b), 10);
                return;
            }
        }
        kzd kzdVar = new kzd();
        if (z) {
            this.n.setVisibility(0);
            ped pedVar = new ped();
            kzdVar.new_settings = pedVar;
            pedVar.flags = 2;
            pedVar.email = "";
            kzdVar.password = new xyb();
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
                    Toast.makeText(getParentActivity(), md6.M0(2131746978, null), 0).show();
                } catch (Exception e) {
                    xc4.g(e, true);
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
            kzdVar.password = new xyb();
            ped pedVar2 = new ped();
            kzdVar.new_settings = pedVar2;
            pedVar2.flags |= 1;
            pedVar2.hint = "";
            pedVar2.new_algo = this.e0.new_algo;
            pedVar2.email = obj2.trim();
            str = obj2;
        }
        V0(true, true);
        Utilities.e.b(new fb7((Object) this, z, (Object) str, (Object) obj, (Object) kzdVar, (byte) 15));
    }

    public final void P0(wlc wlcVar) {
        voc vocVar = wlcVar.shipping_address;
        hse[] hseVarArr = this.c0;
        if (vocVar != null) {
            String str = vocVar.street_line1;
            String str2 = vocVar.street_line2;
            String str3 = vocVar.city;
            String str4 = vocVar.state;
            String str5 = vocVar.country_iso2;
            String str6 = vocVar.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            s98.r(sb, ", ", str4, ", ", str5);
            hseVarArr[2].b(R.drawable.msg_payment_address, b50.k(sb, ", ", str6), md6.M0(2131746913, null), true);
        }
        hseVarArr[2].setVisibility(wlcVar.shipping_address != null ? 0 : 8);
        String str7 = wlcVar.name;
        if (str7 != null) {
            hseVarArr[3].b(R.drawable.msg_contacts, str7, md6.M0(2131746944, null), true);
        }
        hseVarArr[3].setVisibility(wlcVar.name != null ? 0 : 8);
        if (wlcVar.phone != null) {
            hseVarArr[4].b(R.drawable.msg_calls, x98.g().f(wlcVar.phone), md6.M0(2131746942, null), (wlcVar.email == null && this.K0 == null) ? false : true);
        }
        hseVarArr[4].setVisibility(wlcVar.phone != null ? 0 : 8);
        String str8 = wlcVar.email;
        if (str8 != null) {
            hseVarArr[5].b(R.drawable.msg_mention, str8, md6.M0(2131746947, null), this.K0 != null);
        }
        hseVarArr[5].setVisibility(wlcVar.email != null ? 0 : 8);
    }

    public final void Q0(oed oedVar) {
        if (oedVar == null || !oedVar.has_password) {
            this.e0 = oedVar;
            this.f0 = (oedVar == null || TextUtils.isEmpty(oedVar.email_unconfirmed_pattern)) ? false : true;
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
        hse hseVar = this.c0[0];
        if (hseVar != null) {
            hseVar.setEnabled(!this.T0);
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
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        showDialog(bfVar);
    }

    public final void U0(Runnable runnable) {
        Integer valueOf = Integer.valueOf(R.drawable.msg_payment_card);
        ny0 j = qm8.j(getParentActivity(), false, 1, null);
        j.R = md6.M0(2131746946, null);
        j.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        xlc xlcVar = this.C0;
        if (xlcVar != null) {
            arrayList.add(xlcVar.title);
            arrayList2.add(valueOf);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(valueOf);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<xlc> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            xlc xlcVar2 = arrayList4.get(i);
            i++;
            xlc xlcVar3 = xlcVar2;
            xlc xlcVar4 = this.C0;
            if (xlcVar4 == null || !Objects.equals(xlcVar3.id, xlcVar4.id)) {
                arrayList.add(xlcVar3.title);
                arrayList2.add(valueOf);
                arrayList3.add(xlcVar3);
            }
        }
        ArrayList<vlc> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            vlc vlcVar = arrayList5.get(i2);
            i2++;
            arrayList.add(vlcVar.title);
            arrayList2.add(Integer.valueOf(R.drawable.msg_payment_provider));
        }
        arrayList.add(md6.M0(2131746945, null));
        arrayList2.add(Integer.valueOf(R.drawable.msg_addbot));
        int[] iArr = new int[arrayList2.size()];
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        ki kiVar = new ki(this, runnable, arrayList3, arrayList, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = kiVar;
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
                    animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<fw2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<fw2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<fw2, Float>) property3, 1.0f));
                } else {
                    this.Y.setVisibility(0);
                    this.a0.setEnabled(true);
                    AnimatorSet animatorSet3 = this.w;
                    fw2 fw2Var = this.s;
                    Property property4 = View.SCALE_X;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(fw2Var, (Property<fw2, Float>) property4, 0.1f);
                    fw2 fw2Var2 = this.s;
                    Property property5 = View.SCALE_Y;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(fw2Var2, (Property<fw2, Float>) property5, 0.1f);
                    fw2 fw2Var3 = this.s;
                    Property property6 = View.ALPHA;
                    animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(fw2Var3, (Property<fw2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property6, 1.0f));
                }
                this.w.addListener(new v58(this, z2, b));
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
            animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<fw2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<fw2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<fw2, Float>) property9, 1.0f));
        } else if (this.x != null) {
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.r, (Property<fw2, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<fw2, Float>) View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<fw2, Float>) View.ALPHA, 0.0f));
        } else {
            this.n.getContentView().setVisibility(0);
            this.n.setEnabled(true);
            AnimatorSet animatorSet6 = this.w;
            fw2 fw2Var4 = this.r;
            Property property10 = View.SCALE_X;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(fw2Var4, (Property<fw2, Float>) property10, 0.1f);
            fw2 fw2Var5 = this.r;
            Property property11 = View.SCALE_Y;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(fw2Var5, (Property<fw2, Float>) property11, 0.1f);
            fw2 fw2Var6 = this.r;
            Property property12 = View.ALPHA;
            animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(fw2Var6, (Property<fw2, Float>) property12, 0.0f));
            if (!isFinishing()) {
                this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property12, 1.0f));
            }
        }
        this.w.addListener(new v58(this, z2, b2));
        this.w.setDuration(150L);
        this.w.start();
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131746886, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(md6.a0("PaymentTransactionMessage2", null, 2131746887, str, this.t0, this.u0));
        alertDialog$Builder.j(md6.M0(2131751694, null), new h58(this, (byte) 5));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        showDialog(bfVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            mse[] mseVarArr = this.Q;
            if (mseVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                oed oedVar = this.e0;
                ArrayList arrayList = this.N;
                bh5[] bh5VarArr = this.M;
                tte[] tteVarArr = this.R;
                if (oedVar == null) {
                    V0(true, true);
                    mseVarArr[2].setVisibility(8);
                    tteVarArr[0].setVisibility(8);
                    tteVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    bh5VarArr[0].setVisibility(8);
                    bh5VarArr[1].setVisibility(8);
                    mseVarArr[0].setVisibility(8);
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
                    mseVarArr[2].setVisibility(8);
                    tteVarArr[0].setVisibility(8);
                    tteVarArr[1].setVisibility(8);
                    mseVarArr[1].setText(md6.M0(2131746923, null));
                    this.W.setVisibility(8);
                    bh5VarArr[0].setVisibility(0);
                    bh5VarArr[1].setVisibility(0);
                    mseVarArr[0].setVisibility(0);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(0);
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((View) arrayList.get(i4)).setVisibility(0);
                    }
                    return;
                }
                mse mseVar = mseVarArr[2];
                String str = this.e0.email_unconfirmed_pattern;
                if (str == null) {
                    str = "";
                }
                mseVar.setText(md6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                mseVarArr[2].setVisibility(0);
                tteVarArr[0].setVisibility(0);
                tteVarArr[1].setVisibility(0);
                this.W.setVisibility(0);
                mseVarArr[1].setText("");
                bh5VarArr[0].setVisibility(8);
                bh5VarArr[1].setVisibility(8);
                mseVarArr[0].setVisibility(8);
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
        mse[] mseVarArr = this.Q;
        if (mseVarArr[0] != null) {
            uba[] ubaVarArr = this.O;
            if (ubaVarArr[2] != null) {
                mqd mqdVar = this.G0;
                if ((!mqdVar.password_missing && !mqdVar.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    mseVarArr[0].setVisibility(8);
                    uba ubaVar = ubaVarArr[2];
                    fwe.Z(ubaVar, ubaVar.getContext(), R.drawable.greydivider_bottom, eve.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131746953, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = md6.M0(2131746952, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        mseVarArr[0].getTextView().setMovementMethod(new lm((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new a41(this, (byte) 11), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                mseVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                mseVarArr[0].setVisibility(0);
                uba ubaVar2 = ubaVarArr[2];
                fwe.Z(ubaVar2, ubaVar2.getContext(), R.drawable.greydivider, eve.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = n0(this.x0);
        this.V.a(md6.M0(2131746885, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(md6.a0("PaymentCheckoutPay", null, 2131746943, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(eve.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    eve.B1(themedColor, textView2.getBackground());
                    fwe.X(textView2, eve.Oi, this.c1);
                } else {
                    eve.B1(536870911 & themedColor, textView2.getBackground());
                    fwe.X(textView2, eve.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eve.D6));
        hashSet.add(Integer.valueOf(eve.v6));
        hashSet.add(Integer.valueOf(eve.F6));
        hashSet.add(Integer.valueOf(eve.b7));
        hashSet.add(Integer.valueOf(eve.a7));
        hashSet.add(Integer.valueOf(eve.y7));
        hashSet.add(Integer.valueOf(eve.x7));
        hashSet.add(Integer.valueOf(eve.X6));
        hashSet.add(Integer.valueOf(eve.n8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.p8));
        hashSet.add(Integer.valueOf(eve.m8));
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
    /* JADX WARN: Type inference failed for: r4v103, types: [w8d] */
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
        wlc wlcVar;
        char c;
        mqd mqdVar;
        SpannableStringBuilder spannableStringBuilder;
        byte b;
        byte b2;
        byte b3;
        wlc wlcVar2;
        boolean z;
        int i;
        byte b4;
        int i2;
        int i3;
        z6c z6cVar;
        uba ubaVar;
        wlc wlcVar3;
        wlc wlcVar4;
        String str2;
        String str3;
        TelephonyManager telephonyManager;
        FrameLayout frameLayout;
        int i4;
        byte b5;
        byte b6;
        byte b7;
        voc vocVar;
        voc vocVar2;
        voc vocVar3;
        voc vocVar4;
        voc vocVar5;
        voc vocVar6;
        String str4;
        String str5;
        BufferedReader bufferedReader;
        switch (this.y0) {
            case 0:
                this.actionBar.setTitle(md6.L0(2131746907));
                break;
            case 1:
                this.actionBar.setTitle(md6.L0(2131746906));
                break;
            case 2:
            case 3:
                vlc vlcVar = this.J0;
                if (vlcVar != null && !TextUtils.isEmpty(vlcVar.title)) {
                    this.actionBar.setTitle(this.J0.title);
                    break;
                } else {
                    this.actionBar.setTitle(md6.L0(2131746957));
                    break;
                }
                break;
            case 4:
                boolean z2 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z2) {
                    aVar.setTitle("Test ".concat(md6.L0(2131746950)));
                    break;
                } else {
                    aVar.setTitle(md6.L0(2131746950));
                    break;
                }
            case 5:
                boolean z3 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z3) {
                    aVar2.setTitle("Test ".concat(md6.L0(2131746914)));
                    break;
                } else {
                    aVar2.setTitle(md6.L0(2131746914));
                    break;
                }
            case 6:
                this.actionBar.setTitle(md6.L0(2131746925));
                break;
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 22));
        t6 y = this.actionBar.y();
        byte b8 = this.y0;
        int i5 = 6;
        final byte b9 = 3;
        if (b8 == 0 || b8 == 1 || b8 == 2 || b8 == 3 || b8 == 4 || b8 == 6) {
            this.n = y.g(1, R.drawable.ic_ab_done, pm.M(56.0f), md6.L0(2131751277));
            fw2 fw2Var = new fw2(context, 1);
            this.r = fw2Var;
            fw2Var.setAlpha(0.0f);
            this.r.setScaleX(0.1f);
            this.r.setScaleY(0.1f);
            this.r.setVisibility(4);
            this.n.addView(this.r, f2i.c(-1.0f, -1));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.fragmentView = frameLayout2;
        fwe.h(eve.U6, getResourceProvider(), frameLayout2);
        ScrollView scrollView = new ScrollView(context);
        this.I = scrollView;
        scrollView.setFillViewport(true);
        pm.z3(this.I, getThemedColor(eve.m8));
        frameLayout2.addView(this.I, f2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, this.y0 == 4 ? 48.0f : 0.0f));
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
                            this.M[i] = new bh5(context, this.c1);
                            fwe.h(eve.X5, getResourceProvider(), this.M[i]);
                            this.M[i].setText(md6.L0(2131746913));
                            this.U.addView(this.M[i], f2i.o(-1, -2));
                        } else if (i2 == i5) {
                            this.O[i] = new uba(context, drawable);
                            this.U.addView(this.O[i], f2i.o(-1, -2));
                            this.M[i8] = new bh5(context, this.c1);
                            fwe.h(eve.X5, getResourceProvider(), this.M[i8]);
                            this.M[i8].setText(md6.L0(2131746903));
                            this.U.addView(this.M[i8], f2i.o(-1, -2));
                        }
                        if (i2 == 8) {
                            ?? linearLayout2 = new LinearLayout(context);
                            ?? r8 = i;
                            linearLayout2.setClipChildren(r8);
                            linearLayout2.setOrientation(r8 == true ? 1 : 0);
                            this.U.addView(linearLayout2, f2i.o(-1, 50));
                            fwe.h(eve.X5, getResourceProvider(), linearLayout2);
                            frameLayout = linearLayout2;
                        } else if (i2 == b11) {
                            frameLayout = (ViewGroup) this.f[8].getParent();
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            this.U.addView(frameLayout, f2i.o(-1, 50));
                            int i9 = eve.X5;
                            fwe.h(i9, getResourceProvider(), frameLayout);
                            int i10 = i2 != 5 ? i8 : 0;
                            if (i10 != 0) {
                                if (i2 == 7 && !this.G0.invoice.phone_requested) {
                                    i4 = i5;
                                } else if (i2 == i5) {
                                    z6c z6cVar2 = this.G0.invoice;
                                    i4 = i5;
                                    if (!z6cVar2.phone_requested) {
                                    }
                                    if (i10 != 0) {
                                        m62 m62Var = new m62(context, (byte) 17);
                                        fwe.h(i9, getResourceProvider(), m62Var);
                                        this.N.add(m62Var);
                                        frameLayout.addView(m62Var, new FrameLayout.LayoutParams(-1, i8, 83));
                                    }
                                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                                    if (i2 != b11) {
                                        editTextBoldCursorArr[i2] = new th5(context);
                                    } else {
                                        editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
                                    }
                                    this.f[i2].setTag(Integer.valueOf(i2));
                                    this.f[i2].setTextSize(1, 16.0f);
                                    fwe.D(this.f[i2], eve.B6, getResourceProvider());
                                    EditTextBoldCursor editTextBoldCursor = this.f[i2];
                                    int i11 = eve.A6;
                                    fwe.X(editTextBoldCursor, i11, getResourceProvider());
                                    this.f[i2].setBackgroundDrawable(drawable);
                                    fwe.v(this.f[i2], i11, getResourceProvider());
                                    this.f[i2].setCursorSize(pm.M(20.0f));
                                    this.f[i2].setCursorWidth(1.5f);
                                    if (i2 == 4) {
                                        final byte b12 = 0;
                                        this.f[i2].setOnTouchListener(new View.OnTouchListener(this) { // from class: g58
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
                                                                sx2 sx2Var = new sx2(null, false);
                                                                sx2Var.n = true;
                                                                sx2Var.r = new h58(mVar, (byte) 4);
                                                                mVar.presentFragment(sx2Var);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (mVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                sx2 sx2Var2 = new sx2(null, false);
                                                                sx2Var2.n = true;
                                                                sx2Var2.r = new h58(mVar, (byte) 2);
                                                                mVar.presentFragment(sx2Var2);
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
                                            this.f[i2].setHint(md6.L0(2131746912));
                                            wlc wlcVar5 = this.G0.saved_info;
                                            if (wlcVar5 != null && (vocVar = wlcVar5.shipping_address) != null) {
                                                this.f[i2].setText(vocVar.street_line1);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            this.f[i2].setHint(md6.L0(2131746911));
                                            wlc wlcVar6 = this.G0.saved_info;
                                            if (wlcVar6 != null && (vocVar2 = wlcVar6.shipping_address) != null) {
                                                this.f[i2].setText(vocVar2.street_line2);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            this.f[i2].setHint(md6.L0(2131746910));
                                            wlc wlcVar7 = this.G0.saved_info;
                                            if (wlcVar7 != null && (vocVar3 = wlcVar7.shipping_address) != null) {
                                                this.f[i2].setText(vocVar3.city);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            this.f[i2].setHint(md6.L0(2131746900));
                                            wlc wlcVar8 = this.G0.saved_info;
                                            if (wlcVar8 != null && (vocVar4 = wlcVar8.shipping_address) != null) {
                                                this.f[i2].setText(vocVar4.state);
                                                break;
                                            }
                                            break;
                                        case 4:
                                            this.f[i2].setHint(md6.L0(2131746909));
                                            wlc wlcVar9 = this.G0.saved_info;
                                            if (wlcVar9 != null && (vocVar5 = wlcVar9.shipping_address) != null) {
                                                String str7 = (String) hashMap2.get(vocVar5.country_iso2);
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
                                            this.f[i2].setHint(md6.L0(2131746899));
                                            wlc wlcVar10 = this.G0.saved_info;
                                            if (wlcVar10 != null && (vocVar6 = wlcVar10.shipping_address) != null) {
                                                this.f[i2].setText(vocVar6.post_code);
                                                break;
                                            }
                                            break;
                                        case 6:
                                            this.f[i2].setHint(md6.L0(2131746905));
                                            wlc wlcVar11 = this.G0.saved_info;
                                            if (wlcVar11 != null && (str4 = wlcVar11.name) != null) {
                                                this.f[i2].setText(str4);
                                                break;
                                            }
                                            break;
                                        case 7:
                                            this.f[i2].setHint(md6.L0(2131746908));
                                            wlc wlcVar12 = this.G0.saved_info;
                                            if (wlcVar12 != null && (str5 = wlcVar12.email) != null) {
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
                                        fwe.X(this.L, i11, getResourceProvider());
                                        this.L.setTextSize(1, 16.0f);
                                        frameLayout.addView(this.L, f2i.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                                        this.f[i2].setPadding(pm.M(10.0f), 0, 0, 0);
                                        this.f[i2].setGravity(19);
                                        this.f[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                                        frameLayout.addView(this.f[i2], f2i.k(0.0f, 12.0f, 21.0f, 6.0f, 55, -2));
                                        this.f[i2].addTextChangedListener(new t58(this, (byte) 1));
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.f;
                                        if (i2 == b11) {
                                            editTextBoldCursorArr3[i2].setPadding(0, 0, 0, 0);
                                            this.f[i2].setGravity(19);
                                            frameLayout.addView(this.f[i2], f2i.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                                            this.f[i2].addTextChangedListener(new lj2(this, (byte) 4));
                                        } else {
                                            editTextBoldCursorArr3[i2].setPadding(0, 0, 0, pm.M(6.0f));
                                            this.f[i2].setGravity(md6.a0 ? (byte) 5 : b9);
                                            frameLayout.addView(this.f[i2], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                                        }
                                    }
                                    this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: e58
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
                                        z6c z6cVar3 = this.G0.invoice;
                                        if (z6cVar3.email_to_provider || z6cVar3.phone_to_provider) {
                                            ?? r4 = drawable;
                                            int i12 = 0;
                                            while (i12 < this.G0.users.size()) {
                                                w8d w8dVar = this.G0.users.get(i12);
                                                byte b13 = b9;
                                                byte b14 = b11;
                                                if (w8dVar.id == this.G0.provider_id) {
                                                    r4 = w8dVar;
                                                }
                                                i12++;
                                                b9 = b13;
                                                b11 = b14;
                                                r4 = r4;
                                            }
                                            b5 = b11;
                                            b6 = b9;
                                            String o = r4 != 0 ? wu2.o(r4.first_name, r4.last_name) : "";
                                            this.Q[1] = new mse(context, this.c1);
                                            fwe.Z(this.Q[1], context, R.drawable.greydivider_bottom, eve.V6);
                                            this.U.addView(this.Q[1], f2i.o(-1, -2));
                                            z6c z6cVar4 = this.G0.invoice;
                                            boolean z4 = z6cVar4.email_to_provider;
                                            if (z4 && z6cVar4.phone_to_provider) {
                                                this.Q[1].setText(md6.Y(2131746917, "PaymentPhoneEmailToProvider", o));
                                            } else {
                                                mse[] mseVarArr = this.Q;
                                                if (z4) {
                                                    mseVarArr[1].setText(md6.Y(2131746935, "PaymentEmailToProvider", o));
                                                } else {
                                                    mseVarArr[1].setText(md6.Y(2131746916, "PaymentPhoneToProvider", o));
                                                }
                                            }
                                        } else {
                                            this.O[1] = new uba(context, drawable);
                                            this.U.addView(this.O[1], f2i.o(-1, -2));
                                            b5 = b11;
                                            b6 = b9;
                                        }
                                        ase aseVar = new ase(context, this.c1);
                                        this.P = aseVar;
                                        fwe.Q(aseVar, eve.L0(true), fwe.M(eve.X5), fwe.M(eve.c6));
                                        this.P.f(md6.L0(2131746902), this.X0, false);
                                        this.U.addView(this.P, f2i.o(-1, -2));
                                        b7 = 10;
                                        this.P.setOnClickListener(new f58(this, b7));
                                        this.Q[0] = new mse(context, this.c1);
                                        fwe.Z(this.Q[0], context, R.drawable.greydivider_bottom, eve.V6);
                                        this.Q[0].setText(md6.L0(2131746901));
                                        this.U.addView(this.Q[0], f2i.o(-1, -2));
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
                                fwe.D(this.f[i2], eve.B6, getResourceProvider());
                                EditTextBoldCursor editTextBoldCursor4 = this.f[i2];
                                int i112 = eve.A6;
                                fwe.X(editTextBoldCursor4, i112, getResourceProvider());
                                this.f[i2].setBackgroundDrawable(drawable);
                                fwe.v(this.f[i2], i112, getResourceProvider());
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
                                this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: e58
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
                            fwe.D(this.f[i2], eve.B6, getResourceProvider());
                            EditTextBoldCursor editTextBoldCursor42 = this.f[i2];
                            int i1122 = eve.A6;
                            fwe.X(editTextBoldCursor42, i1122, getResourceProvider());
                            this.f[i2].setBackgroundDrawable(drawable);
                            fwe.v(this.f[i2], i1122, getResourceProvider());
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
                            this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: e58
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
                        fwe.D(this.f[i2], eve.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor422 = this.f[i2];
                        int i11222 = eve.A6;
                        fwe.X(editTextBoldCursor422, i11222, getResourceProvider());
                        this.f[i2].setBackgroundDrawable(drawable);
                        fwe.v(this.f[i2], i11222, getResourceProvider());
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
                        this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: e58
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
                    z6cVar = this.G0.invoice;
                    if (!z6cVar.phone_requested) {
                        this.f[b15].setImeOptions(268435462);
                    } else if (z6cVar.email_requested) {
                        this.f[7].setImeOptions(268435462);
                    } else {
                        boolean z5 = z6cVar.name_requested;
                        EditTextBoldCursor[] editTextBoldCursorArr5 = this.f;
                        if (z5) {
                            editTextBoldCursorArr5[i13].setImeOptions(268435462);
                        } else {
                            editTextBoldCursorArr5[5].setImeOptions(268435462);
                        }
                    }
                    ubaVar = this.O[1];
                    if (ubaVar == null) {
                        z6c z6cVar5 = this.G0.invoice;
                        ubaVar.setVisibility((z6cVar5.name_requested || z6cVar5.phone_requested || z6cVar5.email_requested) ? 0 : 8);
                    } else {
                        mse mseVar = this.Q[1];
                        if (mseVar != null) {
                            z6c z6cVar6 = this.G0.invoice;
                            mseVar.setVisibility((z6cVar6.name_requested || z6cVar6.phone_requested || z6cVar6.email_requested) ? 0 : 8);
                        }
                    }
                    bh5 bh5Var = this.M[1];
                    z6c z6cVar7 = this.G0.invoice;
                    bh5Var.setVisibility((!z6cVar7.name_requested || z6cVar7.phone_requested || z6cVar7.email_requested) ? 0 : 8);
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
                    wlcVar3 = this.G0.saved_info;
                    if (wlcVar3 != null || TextUtils.isEmpty(wlcVar3.phone)) {
                        i0(null);
                    } else {
                        i0(this.G0.saved_info.phone);
                    }
                    if (this.f[8].length() == 0) {
                        mqd mqdVar2 = this.G0;
                        if (mqdVar2.invoice.phone_requested && ((wlcVar4 = mqdVar2.saved_info) == null || TextUtils.isEmpty(wlcVar4.phone))) {
                            try {
                                telephonyManager = (TelephonyManager) org.telegram.messenger.a.b.getSystemService("phone");
                            } catch (Exception e3) {
                                xc4.f(e3);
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
                xc4.f(e);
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
                z6cVar = this.G0.invoice;
                if (!z6cVar.phone_requested) {
                }
                ubaVar = this.O[1];
                if (ubaVar == null) {
                }
                bh5 bh5Var2 = this.M[1];
                z6c z6cVar72 = this.G0.invoice;
                bh5Var2.setVisibility((!z6cVar72.name_requested || z6cVar72.phone_requested || z6cVar72.email_requested) ? 0 : 8);
                if (!this.G0.invoice.shipping_address_requested) {
                }
                wlcVar3 = this.G0.saved_info;
                if (wlcVar3 != null) {
                }
                i0(null);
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
                vpb vpbVar = this.G0.native_params;
                if (vpbVar != null) {
                    try {
                        JSONObject c2 = y8i.c(vpbVar.data);
                        String optString = c2.optString("google_pay_public_key");
                        if (!TextUtils.isEmpty(optString)) {
                            this.O0 = optString;
                        }
                        this.P0 = c2.optString("acquirer_bank_country");
                        this.Q0 = c2.optJSONObject("gpay_parameters");
                    } catch (Exception e4) {
                        xc4.f(e4);
                    }
                }
                if (this.W0 || this.J0 != null) {
                    if (this.O0 != null || this.Q0 != null) {
                        s0(context);
                    }
                    h0(context);
                    this.U.addView(this.S, f2i.o(-1, 50));
                    this.D0 = true;
                    V0(true, true);
                    this.r.setVisibility(0);
                    this.n.setEnabled(false);
                    this.n.getContentView().setVisibility(4);
                    pm.u(context, true);
                    w58 w58Var = new w58(this, context);
                    this.x = w58Var;
                    w58Var.getSettings().setJavaScriptEnabled(true);
                    this.x.getSettings().setDomStorageEnabled(true);
                    this.x.getSettings().setSupportZoom(true);
                    this.x.getSettings().setBuiltInZoomControls(true);
                    this.x.getSettings().setDisplayZoomControls(false);
                    this.x.getSettings().setUseWideViewPort(true);
                    this.x.getSettings().setMixedContentMode(0);
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                    this.x.addJavascriptInterface(new PaymentFormActivity$TelegramWebviewProxy(this), "TelegramWebviewProxy");
                    this.x.setWebViewClient(new s58(this, context, (byte) 1));
                    this.U.addView(this.x, f2i.c(-2.0f, -1));
                    this.O[2] = new uba(context, (Object) null);
                    this.U.addView(this.O[2], f2i.o(-1, -2));
                    ase aseVar2 = new ase(context, this.c1);
                    this.P = aseVar2;
                    fwe.Q(aseVar2, eve.L0(true), fwe.M(eve.X5), fwe.M(eve.c6));
                    this.P.f(md6.L0(2131746954), this.Y0, false);
                    this.U.addView(this.P, f2i.o(-1, -2));
                    this.P.setOnClickListener(new f58(this, (byte) 11));
                    this.Q[0] = new mse(context, this.c1);
                    fwe.Z(this.Q[0], context, R.drawable.greydivider_bottom, eve.V6);
                    Y0();
                    this.U.addView(this.Q[0], f2i.o(-1, -2));
                } else {
                    vpb vpbVar2 = this.G0.native_params;
                    if (vpbVar2 != null) {
                        try {
                            JSONObject c3 = y8i.c(vpbVar2.data);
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
                            xc4.f(e5);
                        }
                    }
                    if (this.o0 && ((!TextUtils.isEmpty(this.n0) && "stripe".equals(this.G0.native_provider)) || this.Q0 != null)) {
                        s0(context);
                    }
                    int i16 = 6;
                    this.f = new EditTextBoldCursor[6];
                    int i17 = 0;
                    while (i17 < i16) {
                        if (i17 == 0) {
                            this.M[0] = new bh5(context, this.c1);
                            fwe.h(eve.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(md6.L0(i15));
                            this.U.addView(this.M[0], f2i.o(-1, -2));
                        } else if (i17 == 4) {
                            this.M[1] = new bh5(context, this.c1);
                            fwe.h(eve.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(md6.L0(2131746960));
                            this.U.addView(this.M[1], f2i.o(-1, -2));
                        }
                        boolean z6 = (i17 == i14 || i17 == 5 || (i17 == 4 && !this.l0)) ? false : true;
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setClipChildren(false);
                        int i18 = eve.X5;
                        fwe.h(i18, getResourceProvider(), frameLayout3);
                        int i19 = i15;
                        this.U.addView(frameLayout3, f2i.o(-1, 50));
                        this.f[i17] = new EditTextBoldCursor(context);
                        this.f[i17].setTag(Integer.valueOf(i17));
                        this.f[i17].setTextSize(1, 16.0f);
                        fwe.D(this.f[i17], eve.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor5 = this.f[i17];
                        int i20 = eve.A6;
                        fwe.X(editTextBoldCursor5, i20, getResourceProvider());
                        this.f[i17].setBackgroundDrawable(null);
                        fwe.v(this.f[i17], i20, getResourceProvider());
                        this.f[i17].setCursorSize(pm.M(20.0f));
                        this.f[i17].setCursorWidth(1.5f);
                        if (i17 == 3) {
                            this.f[i17].setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
                            this.f[i17].setInputType(jq7.N1);
                            this.f[i17].setTypeface(Typeface.DEFAULT);
                            this.f[i17].setTransformationMethod(PasswordTransformationMethod.getInstance());
                        } else if (i17 == 0) {
                            this.f[i17].setInputType(3);
                        } else if (i17 == 4) {
                            final byte b20 = 1;
                            this.f[i17].setOnTouchListener(new View.OnTouchListener(this) { // from class: g58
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
                                                    sx2 sx2Var = new sx2(null, false);
                                                    sx2Var.n = true;
                                                    sx2Var.r = new h58(mVar, (byte) 4);
                                                    mVar.presentFragment(sx2Var);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                        default:
                                            if (mVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    sx2 sx2Var2 = new sx2(null, false);
                                                    sx2Var2.n = true;
                                                    sx2Var2.r = new h58(mVar, (byte) 2);
                                                    mVar.presentFragment(sx2Var2);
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
                            this.f[i17].setHint(md6.L0(2131746955));
                        } else if (i17 == 1) {
                            this.f[i17].setHint(md6.L0(2131746958));
                        } else if (i17 == 2) {
                            this.f[i17].setHint(md6.L0(2131746956));
                        } else if (i17 == 3) {
                            this.f[i17].setHint(md6.L0(2131746959));
                        } else if (i17 == 4) {
                            this.f[i17].setHint(md6.L0(2131746909));
                        } else if (i17 == 5) {
                            this.f[i17].setHint(md6.L0(2131746899));
                        }
                        if (i17 == 0) {
                            this.f[i17].addTextChangedListener(new x58(this));
                        } else if (i17 == 1) {
                            this.f[i17].addTextChangedListener(new y58(this));
                        }
                        this.f[i17].setPadding(0, 0, 0, pm.M(6.0f));
                        this.f[i17].setGravity(md6.a0 ? 5 : 3);
                        frameLayout3.addView(this.f[i17], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b21 = 4;
                        this.f[i17].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: e58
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
                            this.O[0] = new uba(context, (Object) null);
                            this.U.addView(this.O[0], f2i.o(-1, -2));
                        } else if (i17 == 5) {
                            this.O[2] = new uba(context, (Object) null);
                            this.U.addView(this.O[2], f2i.o(-1, -2));
                            ase aseVar3 = new ase(context, this.c1);
                            this.P = aseVar3;
                            fwe.Q(aseVar3, eve.L0(true), fwe.M(i18), fwe.M(eve.c6));
                            this.P.f(md6.L0(2131746954), this.Y0, false);
                            this.U.addView(this.P, f2i.o(-1, -2));
                            this.P.setOnClickListener(new f58(this, b19));
                            this.Q[0] = new mse(context, this.c1);
                            fwe.Z(this.Q[0], context, R.drawable.greydivider_bottom, eve.V6);
                            Y0();
                            this.U.addView(this.Q[0], f2i.o(-1, -2));
                        } else if (i17 == 0) {
                            h0(context);
                            frameLayout3.addView(this.S, f2i.d(-2, -2.0f, (md6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 4.0f, 0.0f));
                        }
                        if (z6) {
                            m62 m62Var2 = new m62(context, b17);
                            fwe.h(i18, getResourceProvider(), m62Var2);
                            this.N.add(m62Var2);
                            frameLayout3.addView(m62Var2, new FrameLayout.LayoutParams(-1, 1, 83));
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
                ArrayList<wvc> arrayList = this.I0.shipping_options;
                int size = arrayList == null ? 0 : arrayList.size();
                this.h = new t39[size];
                int i21 = 0;
                while (i21 < size) {
                    wvc wvcVar = this.I0.shipping_options.get(i21);
                    this.h[i21] = new t39(context);
                    this.h[i21].setTag(Integer.valueOf(i21));
                    fwe.Q(this.h[i21], eve.L0(true), fwe.M(eve.X5), fwe.M(eve.c6));
                    this.h[i21].c(tm6.p(n0(wvcVar.prices), " - ", wvcVar.title), i21 == 0, i21 != size + (-1));
                    this.h[i21].setOnClickListener(new f58(this, (byte) 13));
                    this.U.addView(this.h[i21]);
                    i21++;
                }
                this.Q[0] = new mse(context, this.c1);
                fwe.Z(this.Q[0], context, R.drawable.greydivider_bottom, eve.V6);
                this.U.addView(this.Q[0], f2i.o(-1, -2));
            } else {
                int i22 = jq7.M1;
                if (b10 == 3) {
                    this.f = new EditTextBoldCursor[2];
                    int i23 = 0;
                    for (int i24 = 2; i23 < i24; i24 = 2) {
                        if (i23 == 0) {
                            z = false;
                            this.M[0] = new bh5(context, this.c1);
                            fwe.h(eve.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(md6.L0(2131746951));
                            this.U.addView(this.M[0], f2i.o(-1, -2));
                        } else {
                            z = false;
                        }
                        FrameLayout frameLayout4 = new FrameLayout(context);
                        frameLayout4.setClipChildren(z);
                        this.U.addView(frameLayout4, f2i.o(-1, 50));
                        int i25 = eve.X5;
                        fwe.h(i25, getResourceProvider(), frameLayout4);
                        boolean z8 = i23 != 1;
                        if (z8) {
                            if (i23 != 7 || this.G0.invoice.phone_requested) {
                                if (i23 == 6) {
                                    z6c z6cVar8 = this.G0.invoice;
                                    if (!z6cVar8.phone_requested) {
                                    }
                                }
                            }
                            z8 = false;
                        }
                        if (z8) {
                            m62 m62Var3 = new m62(context, (byte) 15);
                            fwe.h(i25, getResourceProvider(), m62Var3);
                            this.N.add(m62Var3);
                            frameLayout4.addView(m62Var3, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        this.f[i23] = new EditTextBoldCursor(context);
                        this.f[i23].setTag(Integer.valueOf(i23));
                        this.f[i23].setTextSize(1, 16.0f);
                        fwe.D(this.f[i23], eve.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor6 = this.f[i23];
                        int i26 = eve.A6;
                        fwe.X(editTextBoldCursor6, i26, getResourceProvider());
                        this.f[i23].setBackgroundDrawable(null);
                        fwe.v(this.f[i23], i26, getResourceProvider());
                        this.f[i23].setCursorSize(pm.M(20.0f));
                        this.f[i23].setCursorWidth(1.5f);
                        EditTextBoldCursor[] editTextBoldCursorArr8 = this.f;
                        if (i23 == 0) {
                            editTextBoldCursorArr8[i23].setOnTouchListener(new a42((byte) 12));
                            this.f[i23].setInputType(0);
                        } else {
                            editTextBoldCursorArr8[i23].setInputType(jq7.M1);
                            this.f[i23].setTypeface(Typeface.DEFAULT);
                        }
                        this.f[i23].setImeOptions(268435462);
                        if (i23 == 0) {
                            EditTextBoldCursor editTextBoldCursor7 = this.f[i23];
                            xlc xlcVar = this.C0;
                            editTextBoldCursor7.setText(xlcVar == null ? "" : xlcVar.title);
                        } else if (i23 == 1) {
                            this.f[i23].setHint(md6.L0(2131748332));
                            this.f[i23].requestFocus();
                        }
                        this.f[i23].setPadding(0, 0, 0, pm.M(6.0f));
                        this.f[i23].setGravity(md6.a0 ? 5 : 3);
                        frameLayout4.addView(this.f[i23], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b22 = 0;
                        this.f[i23].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: e58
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
                            this.Q[0] = new mse(context, this.c1);
                            mse mseVar2 = this.Q[0];
                            xlc xlcVar2 = this.C0;
                            mseVar2.setText(md6.Y(2131746938, "PaymentConfirmationMessage", xlcVar2 == null ? "" : xlcVar2.title));
                            mse mseVar3 = this.Q[0];
                            int i27 = eve.V6;
                            fwe.Z(mseVar3, context, R.drawable.greydivider, i27);
                            this.U.addView(this.Q[0], f2i.o(-1, -2));
                            this.R[0] = new tte(context, this.c1);
                            fwe.Q(this.R[0], eve.L0(true), fwe.M(i25), fwe.M(eve.c6));
                            this.R[0].b(md6.L0(2131746937), false);
                            this.U.addView(this.R[0], f2i.o(-1, -2));
                            this.R[0].setOnClickListener(new f58(this, b22));
                            this.Q[1] = new mse(context, this.c1);
                            fwe.Z(this.Q[1], context, R.drawable.greydivider_bottom, i27);
                            this.U.addView(this.Q[1], f2i.o(-1, -2));
                        }
                        i23++;
                    }
                } else if (b10 == 4 || b10 == 5) {
                    up0 up0Var = new up0(context);
                    this.b0 = up0Var;
                    fwe.h(eve.X5, getResourceProvider(), up0Var);
                    n57 n57Var = this.R0;
                    if (n57Var != null) {
                        this.b0.c((wec) n57Var.k.media, this.t0);
                    } else {
                        qqd qqdVar = this.H0;
                        if (qqdVar != null) {
                            this.b0.d(qqdVar, this.t0);
                        } else if (this.S0 != null || this.f1 != null) {
                            up0 up0Var2 = this.b0;
                            mqd mqdVar3 = this.G0;
                            up0Var2.b(mqdVar3.title, mqdVar3.description, mqdVar3.photo, this.t0, mqdVar3);
                        }
                    }
                    this.U.addView(this.b0, f2i.o(-1, -2));
                    this.O[0] = new uba(context, (Object) null);
                    this.U.addView(this.O[0], f2i.o(-1, -2));
                    ArrayList arrayList2 = new ArrayList(this.G0.invoice.prices);
                    this.x0 = arrayList2;
                    wvc wvcVar2 = this.K0;
                    if (wvcVar2 != null) {
                        arrayList2.addAll(wvcVar2.prices);
                    }
                    this.V0 = new String[1];
                    for (int i28 = 0; i28 < this.x0.size(); i28++) {
                        d8c d8cVar = (d8c) this.x0.get(i28);
                        yse yseVar = new yse(context);
                        fwe.h(eve.X5, getResourceProvider(), yseVar);
                        yseVar.a(d8cVar.label, md6.D0().p(d8cVar.amount, this.G0.invoice.currency), false);
                        this.U.addView(yseVar);
                    }
                    if (this.y0 == 5 && this.L0 != null) {
                        yse yseVar2 = new yse(context);
                        fwe.h(eve.X5, getResourceProvider(), yseVar2);
                        yseVar2.a(md6.L0(2131746889), md6.D0().p(this.L0.longValue(), this.G0.invoice.currency), false);
                        this.U.addView(yseVar2);
                    }
                    yse yseVar3 = new yse(context);
                    this.V = yseVar3;
                    int i29 = eve.X5;
                    fwe.h(i29, getResourceProvider(), yseVar3);
                    this.V0[0] = n0(this.x0);
                    this.V.a(md6.L0(2131746885), this.V0[0], true);
                    float f = 14.0f;
                    if (this.y0 == 4 && (this.G0.invoice.flags & 256) != 0) {
                        FrameLayout frameLayout5 = new FrameLayout(context);
                        frameLayout5.setClipChildren(false);
                        fwe.h(i29, getResourceProvider(), frameLayout5);
                        this.U.addView(frameLayout5, f2i.o(-1, this.G0.invoice.suggested_tip_amounts.isEmpty() ? 40 : 78));
                        frameLayout5.setOnClickListener(new f58(this, (byte) 1));
                        yse yseVar4 = new yse(context);
                        fwe.h(i29, getResourceProvider(), yseVar4);
                        yseVar4.a(md6.L0(2131746888), "", false);
                        frameLayout5.addView(yseVar4);
                        this.f = new EditTextBoldCursor[]{new EditTextBoldCursor(context)};
                        this.f[0].setTag(0);
                        this.f[0].setTextSize(1, 16.0f);
                        EditTextBoldCursor editTextBoldCursor8 = this.f[0];
                        int i30 = eve.t6;
                        fwe.D(editTextBoldCursor8, i30, getResourceProvider());
                        fwe.X(this.f[0], i30, getResourceProvider());
                        this.f[0].setBackgroundDrawable(null);
                        fwe.v(this.f[0], eve.A6, getResourceProvider());
                        this.f[0].setCursorSize(pm.M(20.0f));
                        this.f[0].setCursorWidth(1.5f);
                        this.f[0].setInputType(3);
                        this.f[0].setImeOptions(268435462);
                        this.f[0].setHint(md6.D0().p(0L, this.G0.invoice.currency));
                        this.f[0].setPadding(0, 0, 0, pm.M(6.0f));
                        this.f[0].setGravity(md6.a0 ? 3 : 5);
                        frameLayout5.addView(this.f[0], f2i.d(-1, -2.0f, 51, 21.0f, 9.0f, 21.0f, 1.0f));
                        this.f[0].addTextChangedListener(new m58(this));
                        this.f[0].setOnEditorActionListener(new zi((byte) 4));
                        this.f[0].requestFocus();
                        if (!this.G0.invoice.suggested_tip_amounts.isEmpty()) {
                            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                            horizontalScrollView.setHorizontalScrollBarEnabled(false);
                            horizontalScrollView.setVerticalScrollBarEnabled(false);
                            horizontalScrollView.setClipToPadding(false);
                            horizontalScrollView.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
                            horizontalScrollView.setFillViewport(true);
                            frameLayout5.addView(horizontalScrollView, f2i.d(-1, 30.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[1];
                            int size2 = this.G0.invoice.suggested_tip_amounts.size();
                            n58 n58Var = new n58(context, size2, iArr, iArr2);
                            this.w0 = n58Var;
                            n58Var.setOrientation(0);
                            horizontalScrollView.addView(this.w0, f2i.x(-1, 30, 51));
                            int themedColor = getThemedColor(eve.Ni);
                            int i31 = 0;
                            while (i31 < size2) {
                                boolean z9 = md6.a0;
                                mqd mqdVar4 = this.G0;
                                long longValue = z9 ? mqdVar4.invoice.suggested_tip_amounts.get((size2 - i31) - 1).longValue() : mqdVar4.invoice.suggested_tip_amounts.get(i31).longValue();
                                String p = md6.D0().p(longValue, this.G0.invoice.currency);
                                TextView k = s98.k(context, 1, f);
                                k.setTypeface(pm.o());
                                k.setLines(1);
                                k.setTag(Long.valueOf(longValue));
                                k.setMaxLines(1);
                                k.setText(p);
                                k.setPadding(pm.M(15.0f), 0, pm.M(15.0f), 0);
                                fwe.X(k, eve.T8, getResourceProvider());
                                k.setBackground(eve.Z(pm.M(15.0f), themedColor & 536870911));
                                k.setSingleLine(true);
                                k.setGravity(17);
                                this.w0.addView(k, f2i.t(-2, -1, 19, 0, 0, i31 != size2 + (-1) ? 9 : 0, 0));
                                k.setOnClickListener(new yh(this, k, longValue, (byte) 5));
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
                    this.O[2] = new uba(context, (Object) null);
                    fwe.Z(this.O[2], context, R.drawable.greydivider_bottom, eve.V6);
                    this.U.addView(this.O[2], f2i.o(-1, i32));
                    this.c0[0] = new o58(context);
                    fwe.Q(this.c0[0], eve.L0(true), fwe.M(eve.X5), fwe.M(eve.c6));
                    hse hseVar = this.c0[0];
                    String str9 = this.B0;
                    hseVar.b(R.drawable.msg_payment_card, (str9 == null || str9.length() <= 1) ? this.B0 : this.B0.substring(0, 1).toUpperCase() + this.B0.substring(1), md6.L0(2131746946), true);
                    int i33 = ((this.Z0 || this.a1) && ((str = this.B0) == null || str.length() <= 1)) ? 8 : 0;
                    this.c0[0].setVisibility(i33);
                    this.U.addView(this.c0[0]);
                    if (this.y0 == 4) {
                        this.c0[0].setOnClickListener(new f58(this, (byte) 2));
                    }
                    w8d w8dVar2 = null;
                    for (int i34 = 0; i34 < this.G0.users.size(); i34++) {
                        w8d w8dVar3 = this.G0.users.get(i34);
                        if (w8dVar3.id == this.G0.provider_id) {
                            w8dVar2 = w8dVar3;
                        }
                    }
                    char c4 = 1;
                    this.c0[1] = new hse(context);
                    hse hseVar2 = this.c0[1];
                    km9 L0 = eve.L0(true);
                    int i35 = eve.X5;
                    bwe M2 = fwe.M(i35);
                    int i36 = eve.c6;
                    fwe.Q(hseVar2, L0, M2, fwe.M(i36));
                    if (w8dVar2 != null) {
                        hse hseVar3 = this.c0[1];
                        str6 = wu2.o(w8dVar2.first_name, w8dVar2.last_name);
                        String L02 = md6.L0(2131746941);
                        nje njeVar = this.M0;
                        hseVar3.b(R.drawable.msg_payment_provider, str6, L02, ((njeVar == null || (njeVar.info.shipping_address == null && this.K0 == null)) && ((wlcVar2 = this.G0.saved_info) == null || wlcVar2.shipping_address == null)) ? false : true);
                        c4 = 1;
                        this.U.addView(this.c0[1]);
                    }
                    this.c0[c4].setVisibility(w8dVar2 != null ? i33 : 8);
                    nje njeVar2 = this.M0;
                    if (njeVar2 == null) {
                        if (this.Z0) {
                            mqd mqdVar5 = this.G0;
                            if (mqdVar5 != null) {
                                wlcVar = mqdVar5.saved_info;
                            }
                        }
                        if (this.y0 == 4) {
                            this.J = !this.Z0;
                            if (this.f1 instanceof b1c) {
                                this.J = true;
                            }
                            this.a0 = new z58(this, context);
                            View view = new View(context);
                            fwe.R(view, eve.d0(getThemedColor(i36), 2, -1), null, fwe.M(i36), this.c1);
                            this.a0.addView(view, f2i.c(-1.0f, -1));
                            frameLayout2.addView(this.a0, f2i.e(-1, 48, 80));
                            this.a0.setOnClickListener(new iv5(this, str6, (byte) 18));
                            TextView textView2 = new TextView(context);
                            this.Y = textView2;
                            int i37 = eve.Oi;
                            fwe.X(textView2, i37, getResourceProvider());
                            this.Y.setText(md6.Z(2131746943, this.V0[0]));
                            this.Y.setTextSize(1, 14.0f);
                            this.Y.setGravity(17);
                            this.Y.setTypeface(pm.o());
                            this.a0.addView(this.Y, f2i.c(-1.0f, -1));
                            fw2 fw2Var2 = new fw2(context, 0);
                            this.s = fw2Var2;
                            fw2Var2.setVisibility(4);
                            int themedColor2 = getThemedColor(i37);
                            this.s.a(805306367 & themedColor2, themedColor2);
                            this.a0.addView(this.s, f2i.c(-1.0f, -1));
                            this.a0.a(this.J, false);
                            this.Y.setAlpha(!this.J ? 0.8f : 1.0f);
                            this.n.setEnabled(false);
                            this.n.getContentView().setVisibility(4);
                            pm.u(context, true);
                            try {
                                r58 r58Var = new r58(context);
                                this.x = r58Var;
                                r58Var.setBackgroundColor(-1);
                                this.x.getSettings().setJavaScriptEnabled(true);
                                this.x.getSettings().setDomStorageEnabled(true);
                                this.x.getSettings().setSupportZoom(true);
                                this.x.getSettings().setBuiltInZoomControls(true);
                                this.x.getSettings().setDisplayZoomControls(false);
                                this.x.getSettings().setUseWideViewPort(true);
                                this.x.getSettings().setMixedContentMode(0);
                                CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                                this.x.setWebViewClient(new s58(this, context, (byte) 0));
                            } catch (Exception e6) {
                                xc4.f(e6);
                            }
                            this.Z = null;
                            if (this.G0.invoice.terms_url != null) {
                                a79 a79Var = new a79(context, getResourceProvider());
                                this.Z = a79Var;
                                a79Var.setChecked(this.J);
                                if (TextUtils.isEmpty(this.t0)) {
                                    String L03 = md6.L0(2131746948);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L03);
                                    int indexOf = L03.indexOf(42);
                                    int lastIndexOf = L03.lastIndexOf(42);
                                    spannableStringBuilder = spannableStringBuilder2;
                                    spannableStringBuilder = spannableStringBuilder2;
                                    if (indexOf != -1 && lastIndexOf != -1) {
                                        SpannableString spannableString = new SpannableString(L03.substring(indexOf + 1, lastIndexOf));
                                        spannableString.setSpan(new dff(this.G0.invoice.terms_url), 0, spannableString.length(), 33);
                                        int i38 = lastIndexOf + 1;
                                        spannableStringBuilder2.replace(indexOf, i38, (CharSequence) spannableString);
                                        L03.substring(0, indexOf);
                                        spannableString.toString();
                                        L03.substring(i38);
                                        spannableStringBuilder = spannableStringBuilder2;
                                    }
                                } else {
                                    String L04 = md6.L0(2131746949);
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L04);
                                    int indexOf2 = L04.indexOf(42);
                                    int lastIndexOf2 = L04.lastIndexOf(42);
                                    if (indexOf2 != -1 && lastIndexOf2 != -1) {
                                        SpannableString spannableString2 = new SpannableString(L04.substring(indexOf2 + 1, lastIndexOf2));
                                        spannableString2.setSpan(new dff(this.G0.invoice.terms_url), 0, spannableString2.length(), 33);
                                        int i39 = lastIndexOf2 + 1;
                                        spannableStringBuilder3.replace(indexOf2, i39, (CharSequence) spannableString2);
                                        L04 = L04.substring(0, indexOf2) + ((Object) spannableString2) + L04.substring(i39);
                                    }
                                    int indexOf3 = L04.indexOf("%1$s");
                                    spannableStringBuilder = spannableStringBuilder3;
                                    if (indexOf3 != -1) {
                                        spannableStringBuilder3.replace(indexOf3, indexOf3 + 4, (CharSequence) this.t0);
                                        spannableStringBuilder3.setSpan(new wef(pm.o()), indexOf3, this.t0.length() + indexOf3, 33);
                                        spannableStringBuilder = spannableStringBuilder3;
                                    }
                                }
                                this.Z.setText(spannableStringBuilder);
                                a79 a79Var2 = this.Z;
                                int i40 = eve.X5;
                                int themedColor3 = getThemedColor(i40);
                                int i41 = eve.c6;
                                fwe.R(a79Var2, eve.e0(themedColor3, getThemedColor(i41)), fwe.M(i40), fwe.M(i41), getResourceProvider());
                                this.Z.setOnClickListener(new f58(this, (byte) 7));
                                frameLayout2.addView(this.Z, f2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 48.0f));
                            }
                            WebView webView = this.x;
                            if (webView != null) {
                                frameLayout2.addView(webView, f2i.c(-1.0f, -1));
                                this.x.setVisibility(8);
                            }
                        }
                        this.O[1] = new uba(context, (Object) null);
                        fwe.Z(this.O[1], context, R.drawable.greydivider_bottom, eve.V6);
                        if (i33 == 0 && this.y0 == 4 && this.M0 == null && ((mqdVar = this.G0) == null || mqdVar.saved_info == null)) {
                            c = 1;
                            this.O[1].setVisibility(i33);
                        } else {
                            c = 1;
                        }
                        this.U.addView(this.O[c], f2i.o(-1, i32));
                    } else {
                        wlcVar = njeVar2.info;
                    }
                    this.c0[2] = new hse(context);
                    this.c0[2].setVisibility(8);
                    this.U.addView(this.c0[2]);
                    if (wlcVar.shipping_address != null) {
                        this.c0[2].setVisibility(0);
                        byte b23 = this.y0;
                        hse[] hseVarArr = this.c0;
                        if (b23 == 4) {
                            fwe.Q(hseVarArr[2], eve.L0(true), fwe.M(i35), fwe.M(i36));
                            b = 3;
                            this.c0[2].setOnClickListener(new f58(this, b));
                        } else {
                            b = 3;
                            fwe.h(i35, getResourceProvider(), hseVarArr[2]);
                        }
                    } else {
                        b = 3;
                    }
                    this.c0[b] = new hse(context);
                    this.c0[b].setVisibility(8);
                    this.U.addView(this.c0[b]);
                    if (wlcVar.name != null) {
                        this.c0[b].setVisibility(0);
                        byte b24 = this.y0;
                        hse[] hseVarArr2 = this.c0;
                        b2 = 4;
                        if (b24 == 4) {
                            fwe.Q(hseVarArr2[b], eve.L0(true), fwe.M(i35), fwe.M(i36));
                            this.c0[b].setOnClickListener(new f58(this, b2));
                        } else {
                            fwe.h(i35, getResourceProvider(), hseVarArr2[b]);
                        }
                    } else {
                        b2 = 4;
                    }
                    this.c0[b2] = new hse(context);
                    this.c0[b2].setVisibility(8);
                    this.U.addView(this.c0[b2]);
                    if (wlcVar.phone != null) {
                        this.c0[b2].setVisibility(0);
                        byte b25 = this.y0;
                        hse[] hseVarArr3 = this.c0;
                        if (b25 == b2) {
                            fwe.Q(hseVarArr3[b2], eve.L0(true), fwe.M(i35), fwe.M(i36));
                            b3 = 5;
                            this.c0[b2].setOnClickListener(new f58(this, b3));
                        } else {
                            b3 = 5;
                            fwe.h(i35, getResourceProvider(), hseVarArr3[b2]);
                        }
                    } else {
                        b3 = 5;
                    }
                    this.c0[b3] = new hse(context);
                    this.c0[b3].setVisibility(8);
                    this.U.addView(this.c0[b3]);
                    if (wlcVar.email != null) {
                        this.c0[b3].setVisibility(0);
                        byte b26 = this.y0;
                        hse[] hseVarArr4 = this.c0;
                        if (b26 == 4) {
                            fwe.Q(hseVarArr4[b3], eve.L0(true), fwe.M(i35), fwe.M(i36));
                            this.c0[b3].setOnClickListener(new f58(this, (byte) 6));
                        } else {
                            fwe.h(i35, getResourceProvider(), hseVarArr4[b3]);
                        }
                    }
                    if (this.K0 != null) {
                        this.c0[6] = new hse(context);
                        fwe.h(i35, getResourceProvider(), this.c0[6]);
                        this.c0[6].b(R.drawable.msg_payment_delivery, this.K0.title, md6.L0(2131746940), false);
                        this.U.addView(this.c0[6]);
                    }
                    P0(wlcVar);
                    if (this.y0 == 4) {
                    }
                    this.O[1] = new uba(context, (Object) null);
                    fwe.Z(this.O[1], context, R.drawable.greydivider_bottom, eve.V6);
                    if (i33 == 0) {
                    }
                    c = 1;
                    this.U.addView(this.O[c], f2i.o(-1, i32));
                } else if (b10 == 6) {
                    bv3 bv3Var = new bv3(context);
                    this.W = bv3Var;
                    bv3Var.a(md6.L0(2131746979));
                    bv3 bv3Var2 = this.W;
                    int i42 = eve.X5;
                    fwe.h(i42, getResourceProvider(), bv3Var2);
                    EditTextBoldCursor textView3 = this.W.getTextView();
                    textView3.setInputType(3);
                    textView3.setImeOptions(6);
                    final byte b27 = 1;
                    textView3.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: e58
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
                    textView3.addTextChangedListener(new t58(this, (byte) 0));
                    this.U.addView(this.W, f2i.o(-1, -2));
                    this.Q[2] = new mse(context, this.c1);
                    fwe.Z(this.Q[2], context, R.drawable.greydivider, eve.V6);
                    this.U.addView(this.Q[2], f2i.o(-1, -2));
                    this.R[1] = new tte(context, this.c1);
                    tte tteVar = this.R[1];
                    km9 L05 = eve.L0(true);
                    bwe M3 = fwe.M(i42);
                    int i43 = eve.c6;
                    fwe.Q(tteVar, L05, M3, fwe.M(i43));
                    tte tteVar2 = this.R[1];
                    int i44 = eve.A6;
                    tteVar2.setTag(Integer.valueOf(i44));
                    fwe.X(this.R[1].getTextView(), i44, getResourceProvider());
                    this.R[1].b(md6.L0(2131745649), true);
                    this.U.addView(this.R[1], f2i.o(-1, -2));
                    this.R[1].setOnClickListener(new f58(this, (byte) 8));
                    this.R[0] = new tte(context, this.c1);
                    fwe.Q(this.R[0], eve.L0(true), fwe.M(i42), fwe.M(i43));
                    tte tteVar3 = this.R[0];
                    int i45 = eve.j7;
                    tteVar3.setTag(Integer.valueOf(i45));
                    fwe.X(this.R[0].getTextView(), i45, getResourceProvider());
                    this.R[0].b(md6.L0(2131754944), false);
                    this.U.addView(this.R[0], f2i.o(-1, -2));
                    this.R[0].setOnClickListener(new f58(this, b11));
                    this.f = new EditTextBoldCursor[3];
                    int i46 = 0;
                    for (int i47 = 3; i46 < i47; i47 = 3) {
                        if (i46 == 0) {
                            this.M[0] = new bh5(context, this.c1);
                            fwe.h(eve.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(md6.L0(2131746918));
                            this.U.addView(this.M[0], f2i.o(-1, -2));
                        } else if (i46 == 2) {
                            this.M[1] = new bh5(context, this.c1);
                            fwe.h(eve.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(md6.L0(2131746922));
                            this.U.addView(this.M[1], f2i.o(-1, -2));
                        }
                        FrameLayout frameLayout6 = new FrameLayout(context);
                        frameLayout6.setClipChildren(false);
                        this.U.addView(frameLayout6, f2i.o(-1, 50));
                        int i48 = eve.X5;
                        fwe.h(i48, getResourceProvider(), frameLayout6);
                        if (i46 == 0) {
                            m62 m62Var4 = new m62(context, b18);
                            fwe.h(i48, getResourceProvider(), m62Var4);
                            this.N.add(m62Var4);
                            frameLayout6.addView(m62Var4, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        this.f[i46] = new EditTextBoldCursor(context);
                        this.f[i46].setTag(Integer.valueOf(i46));
                        this.f[i46].setTextSize(1, 16.0f);
                        fwe.D(this.f[i46], eve.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor9 = this.f[i46];
                        int i49 = eve.A6;
                        fwe.X(editTextBoldCursor9, i49, getResourceProvider());
                        this.f[i46].setBackgroundDrawable(null);
                        fwe.v(this.f[i46], i49, getResourceProvider());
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
                            this.f[i46].setHint(md6.L0(2131746921));
                            this.f[i46].requestFocus();
                        } else if (i46 == 1) {
                            this.f[i46].setHint(md6.L0(2131746919));
                        } else if (i46 == 2) {
                            this.f[i46].setHint(md6.L0(2131746924));
                        }
                        this.f[i46].setPadding(0, 0, 0, pm.M(6.0f));
                        this.f[i46].setGravity(md6.a0 ? 5 : 3);
                        frameLayout6.addView(this.f[i46], f2i.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b28 = 2;
                        this.f[i46].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: e58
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
                            this.Q[0] = new mse(context, this.c1);
                            this.Q[0].setText(md6.L0(2131746920));
                            fwe.Z(this.Q[0], context, R.drawable.greydivider, eve.V6);
                            this.U.addView(this.Q[0], f2i.o(-1, -2));
                        } else if (i46 == 2) {
                            this.Q[1] = new mse(context, this.c1);
                            this.Q[1].setText(md6.L0(2131746923));
                            fwe.Z(this.Q[1], context, R.drawable.greydivider_bottom, eve.V6);
                            this.U.addView(this.Q[1], f2i.o(-1, -2));
                        }
                        i46++;
                        i22 = jq7.M1;
                        b18 = 16;
                    }
                    X0();
                }
            }
        }
        return this.fragmentView;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.r0) {
            mqd mqdVar = this.G0;
            mqdVar.password_missing = false;
            mqdVar.can_save_credentials = true;
            Y0();
            return;
        }
        if (i == jq7.t0) {
            mqd mqdVar2 = this.G0;
            mqdVar2.password_missing = true;
            mqdVar2.can_save_credentials = false;
            Y0();
            return;
        }
        if (i == jq7.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    public final void g0() {
        if (yhf.h(this.currentAccount).y != null && yhf.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            yhf.h(this.currentAccount).y = null;
            yhf.h(this.currentAccount).u(false);
        }
        if (yhf.h(this.currentAccount).y != null) {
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
        ywd ywdVar = new ywd();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ywdVar, new k58(this, obj, ywdVar, r1), (this.a1 ? (byte) 8 : (byte) 0) | 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ave getResourceProvider() {
        return this.c1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new hwe(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m8));
        arrayList.add(new hwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.w8));
        arrayList.add(new hwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new hwe((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
                i++;
            }
        } else {
            arrayList.add(new hwe((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.A6));
            arrayList.add(new hwe((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            bh5[] bh5VarArr = this.M;
            if (i3 >= bh5VarArr.length) {
                break;
            }
            arrayList.add(new hwe(bh5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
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
            arrayList.add(new hwe((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new hwe(this.P, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.G6));
        arrayList.add(new hwe(this.P, 0, new Class[]{ase.class}, new String[]{"checkBox"}, (Drawable[]) null, (gwe) null, eve.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new hwe(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.m6));
        while (true) {
            hse[] hseVarArr = this.c0;
            if (i7 >= hseVarArr.length) {
                arrayList.add(new hwe(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
                arrayList.add(new hwe(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.c6));
                return arrayList;
            }
            arrayList.add(new hwe(hseVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (gwe) null, eve.X5));
            i7++;
        }
    }

    public final void h0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        km9 L0 = eve.L0(true);
        bwe M = fwe.M(eve.X5);
        bwe M2 = fwe.M(eve.c6);
        frameLayout.setBackground(L0);
        fwe.j(frameLayout, L0, M, M2, null);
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
        this.S.addView(this.T, f2i.c(48.0f, -1));
        this.T.setOnClickListener(new f58(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, f2i.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(R.drawable.buy_with_googlepay_button_content);
        linearLayout.addView(imageView, f2i.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(R.drawable.googlepay_button_overlay);
        this.T.addView(imageView2, f2i.c(-1.0f, -1));
    }

    public final void i0(String str) {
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
                    str = x98.i(telephonyManager.getLine1Number(), false);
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
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.K;
    }

    public final long k0() {
        n0c n0cVar = this.f1;
        if (!(n0cVar instanceof b1c)) {
            return 0L;
        }
        r5c r5cVar = ((b1c) n0cVar).purpose;
        if (r5cVar instanceof x5c) {
            return ((x5c) r5cVar).stars;
        }
        if (r5cVar instanceof z5c) {
            return ((z5c) r5cVar).stars;
        }
        if (r5cVar instanceof y5c) {
            return ((y5c) r5cVar).stars;
        }
        return 0L;
    }

    public final long l0() {
        r2c r2cVar;
        n0c n0cVar = this.f1;
        if (!(n0cVar instanceof b1c)) {
            return 0L;
        }
        r5c r5cVar = ((b1c) n0cVar).purpose;
        if (r5cVar instanceof x5c) {
            g6c g6cVar = ((x5c) r5cVar).user_id;
            if (g6cVar != null) {
                return g6cVar.user_id;
            }
            return 0L;
        }
        if (!(r5cVar instanceof y5c) || (r2cVar = ((y5c) r5cVar).boost_peer) == null) {
            return 0L;
        }
        return pth.m(r2cVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String m0(ArrayList arrayList) {
        String str;
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((d8c) arrayList.get(i)).amount;
        }
        md6.D0();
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

    public final String n0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((d8c) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return md6.D0().p(j, this.G0.invoice.currency);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        if (i == 991) {
            pm.h3(new x65((Object) this, i2, (Object) intent, (byte) 25));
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
        jq7.f(this.currentAccount).b(this, jq7.r0);
        jq7.f(this.currentAccount).b(this, jq7.t0);
        if (this.y0 != 4 || this.Z0) {
            jq7.f(this.currentAccount).a(this, jq7.c1);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        a68 a68Var = this.X;
        if (a68Var != null) {
            a68Var.z();
        }
        int i = 0;
        pm.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                hm5 hm5Var = this.parentLayout;
                if (hm5Var != null && hm5Var.getFragmentStack() != null) {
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
                    this.d1.c(this.j1);
                }
            }
        }
        jq7.f(this.currentAccount).n(this, jq7.r0);
        jq7.f(this.currentAccount).n(this, jq7.t0);
        if (this.y0 != 4 || this.Z0) {
            jq7.f(this.currentAccount).n(this, jq7.c1);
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
                xc4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (yda.q.length() == 0 || yda.y)) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                pm.j2();
            }
        } catch (Throwable th) {
            xc4.g(th, true);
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
            } else if (yda.q.length() == 0 || yda.y) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                pm.j2();
            }
        } catch (Throwable th) {
            xc4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                pm.z3(scrollView, getThemedColor(eve.m8));
            }
            if (this.f == null) {
                return;
            }
            getThemedColor(eve.A6);
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    fwe.l(editTextBoldCursor, 30, eve.A6, this.c1);
                }
                i++;
            }
        } catch (Exception e) {
            xc4.g(e, true);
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
                vlc vlcVar = this.J0;
                if (vlcVar != null) {
                    String str = vlcVar.url;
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
            pm.i3(new c58(this, b2), 100L);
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
            a68 a68Var = this.X;
            if (a68Var != null) {
                a68Var.Z(this.M0);
                finishFragment();
                return;
            }
            if (this.G0.invoice.flexible) {
                i = 1;
            } else if (this.C0 == null && this.A0 == null) {
                i = 2;
            } else {
                if (yhf.h(this.currentAccount).y != null && yhf.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                    yhf.h(this.currentAccount).y = null;
                    yhf.h(this.currentAccount).u(false);
                }
                i = yhf.h(this.currentAccount).y != null ? 4 : 3;
            }
            if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                U0(new c58(this, b3));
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
                    if (yhf.h(this.currentAccount).y != null && yhf.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        yhf.h(this.currentAccount).y = null;
                        yhf.h(this.currentAccount).u(false);
                    }
                    if (yhf.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new c58(this, b3));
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
            mqd mqdVar = this.G0;
            if (mqdVar.password_missing && (z = this.Y0)) {
                m mVar3 = new m(this.f1, mqdVar, this.R0, this.S0, 6, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, z, this.N0, this.v0, this.a1);
                this.j0 = mVar3;
                mVar3.g1 = this.g1;
                mVar3.h1 = this.h1;
                mVar3.Q0(this.e0);
                m mVar4 = this.j0;
                mVar4.X = new p58(this, (byte) 1);
                presentFragment(mVar4, this.W0);
                return;
            }
            a68 a68Var2 = this.X;
            if (a68Var2 != null) {
                a68Var2.A(this.A0, this.B0, this.Y0, this.N0, null);
                finishFragment();
                return;
            } else {
                m mVar5 = new m(this.f1, mqdVar, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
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
                if (this.X.A(this.A0, this.B0, this.Y0, this.N0, this.C0)) {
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
        int i3 = jq7.c1;
        if (z2) {
            jq7.f(this.currentAccount).n(this, i3);
        }
        jq7.f(this.currentAccount).k(i3, new Object[0]);
        if (getMessagesController().h4 != null) {
            pm.i3(new c58(this, b2), 500L);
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
    public final void r0(n0c n0cVar, mqd mqdVar, n57 n57Var, String str, int i, fsd fsdVar, wvc wvcVar, Long l, String str2, String str3, nje njeVar, boolean z, p2c p2cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = p2cVar;
        this.I0 = fsdVar;
        this.G0 = mqdVar;
        this.K0 = wvcVar;
        this.L0 = l;
        this.R0 = n57Var;
        this.S0 = str;
        this.f1 = n0cVar;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(mqdVar.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        w8d b2 = getMessagesController().b2(Long.valueOf(mqdVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = mqdVar.title;
        this.M0 = njeVar;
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
            xlc xlcVar = this.G0.saved_credentials.get(0);
            this.C0 = xlcVar;
            this.B0 = xlcVar.title;
        }
    }

    public final void s0(Context context) {
        Optional empty;
        if (getParentActivity() != null) {
            t10 t10Var = new t10();
            byte b = this.G0.invoice.test ? (byte) 3 : (byte) 1;
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                ld6.l(dja.j(b, "Invalid environment value "));
                return;
            }
            t10Var.a = b;
            this.e = new mb4(context, uxf.a, new txf(t10Var), c35.c);
            byte b2 = 0;
            try {
                JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                put.put("allowedPaymentMethods", new JSONArray().put(j0()));
                empty = Optional.of(put);
            } catch (JSONException unused) {
                empty = Optional.empty();
            }
            if (empty.isPresent()) {
                String jSONObject = ((JSONObject) empty.get()).toString();
                bv5 bv5Var = new bv5();
                c7i.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
                bv5Var.f = jSONObject;
                mb4 mb4Var = this.e;
                mb4Var.getClass();
                bre b3 = cre.b();
                b3.d = (char) 23705;
                b3.a = new pcb(bv5Var, (byte) 11);
                mb4Var.e(0, b3.a()).addOnCompleteListener(getParentActivity(), new h58(this, b2));
            }
        }
    }

    public final void t0(TLObject tLObject, bvb bvbVar, gxd gxdVar) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            yhf.h(this.currentAccount).y = (ofd) tLObject;
            yhf.h(this.currentAccount).u(false);
            p0();
            return;
        }
        if (!bvbVar.text.equals("PASSWORD_HASH_INVALID")) {
            sk.c0(this.currentAccount, bvbVar, this, gxdVar, new Object[0]);
            return;
        }
        try {
            this.f[1].performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        pm.F3(3.25f, this.f[1], null);
        this.f[1].setText("");
    }

    public final void u0(oed oedVar, byte[] bArr) {
        rlc rlcVar = oedVar.current_algo;
        byte[] c = rlcVar instanceof slc ? x8i.c(bArr, (slc) rlcVar) : null;
        gxd gxdVar = new gxd();
        gxdVar.period = 1800;
        c87 c87Var = new c87(this, gxdVar, (byte) 9);
        rlc rlcVar2 = oedVar.current_algo;
        if (!(rlcVar2 instanceof slc)) {
            bvb bvbVar = new bvb();
            bvbVar.text = "PASSWORD_HASH_INVALID";
            c87Var.run(null, bvbVar);
            return;
        }
        yyb d = x8i.d(c, oedVar.srp_id, oedVar.srp_B, (slc) rlcVar2);
        gxdVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(gxdVar, c87Var, 10);
            return;
        }
        bvb bvbVar2 = new bvb();
        bvbVar2.text = "ALGO_INVALID";
        c87Var.run(null, bvbVar2);
    }

    public final void v0(bvb bvbVar, TLObject tLObject, String str, ywd ywdVar) {
        if (bvbVar != null) {
            sk.c0(this.currentAccount, bvbVar, this, ywdVar, new Object[0]);
            V0(true, false);
            R0(false);
            return;
        }
        oed oedVar = (oed) tLObject;
        if (!TwoStepVerificationActivity.h0(oedVar, false)) {
            sk.u0(getParentActivity(), md6.M0(2131743171, null), true);
        } else if (oedVar.has_password) {
            Utilities.e.b(new uv7((Object) this, (Object) oedVar, (Object) pm.k1(str), (byte) 10));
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
    public final void w0(View view, String str) {
        int i;
        nje njeVar;
        a79 a79Var = this.Z;
        if (a79Var != null && !this.J) {
            this.d0 = -this.d0;
            pm.F3(this.d0, a79Var.getTextView(), null);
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
            qo7 qo7Var = new qo7(this, view, b2);
            if (this.U0) {
                return;
            }
            V0(true, true);
            nje njeVar2 = new nje();
            this.M0 = njeVar2;
            n0c n0cVar = this.f1;
            if (n0cVar != null) {
                njeVar2.invoice = n0cVar;
            } else {
                if (this.R0 != null) {
                    p0c p0cVar = new p0c();
                    p0cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
                    p0cVar.msg_id = this.R0.j1();
                    njeVar = this.M0;
                    njeVar.invoice = p0cVar;
                } else {
                    t0c t0cVar = new t0c();
                    t0cVar.slug = this.S0;
                    njeVar = this.M0;
                    njeVar.invoice = t0cVar;
                }
                njeVar2 = njeVar;
            }
            njeVar2.save = true;
            njeVar2.info = this.G0.saved_info;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(njeVar2, new y95(this, qo7Var, njeVar2, b2), (this.a1 ? 8 : 0) | 2);
            return;
        }
        if (z) {
            mqd mqdVar = this.G0;
            wlc wlcVar = mqdVar.saved_info;
            if (wlcVar == null) {
                z6c z6cVar = mqdVar.invoice;
                if (!z6cVar.shipping_address_requested) {
                    if (!z6cVar.email_requested) {
                        if (!z6cVar.name_requested) {
                        }
                    }
                }
                if (wlcVar == null) {
                    z6c z6cVar2 = mqdVar.invoice;
                    if (z6cVar2.shipping_address_requested || z6cVar2.email_requested || z6cVar2.name_requested || z6cVar2.phone_requested) {
                        i = 0;
                        if (i != 2 && !mqdVar.additional_methods.isEmpty()) {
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
            if (yhf.h(this.currentAccount).y != null && yhf.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                yhf.h(this.currentAccount).y = null;
                yhf.h(this.currentAccount).u(false);
            }
            if (yhf.h(this.currentAccount).y == null) {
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
                jq7.f(this.currentAccount).n(this, jq7.c1);
            }
        }
        w8d w8dVar = this.p0;
        if (w8dVar == null || w8dVar.verified) {
            W0(this.V0[0]);
            return;
        }
        String str2 = "payment_warning_" + this.p0.id;
        SharedPreferences sharedPreferences = rd7.w1(this.currentAccount).c4;
        if (sharedPreferences.getBoolean(str2, false)) {
            W0(this.V0[0]);
            return;
        }
        sharedPreferences.edit().putBoolean(str2, true).commit();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131746884, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.a0("PaymentWarningText", null, 2131746883, this.t0, str);
        alertDialog$Builder.j(md6.M0(2131751694, null), new h58(this, b));
        showDialog(bfVar);
    }

    public final void x0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new vxd(), new gf1((byte) 2), this.a1 ? 8 : 0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = md6.M0(2131745648, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = md6.M0(R.string.AppName, null);
        alertDialog$Builder.j(md6.M0(2131747363, null), null);
        showDialog(bfVar);
    }

    public final void y0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof sqd) {
            oxa.v1(getParentActivity(), this.currentAccount, (sqd) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof qqd) || (R = LaunchActivity.R()) == null) {
            return;
        }
        th0 th0Var = new th0();
        th0Var.a = true;
        m mVar = new m((qqd) tLObject);
        mVar.g1 = this.g1;
        mVar.h1 = this.h1;
        R.showAsSheet(mVar, th0Var);
    }

    public final void z0(w31 w31Var, boolean z, a9c[] a9cVarArr) {
        w31Var.b();
        if (!z) {
            xhe xheVar = new xhe();
            xheVar.msg_id = a9cVarArr[0].id;
            xheVar.peer = rd7.w1(this.currentAccount).p1(a9cVarArr[0].peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(xheVar, new d58(this, (byte) 1), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(ku1.qa(a9cVarArr[0].id, n57.E0(a9cVarArr[0])));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public m(mqd mqdVar, n57 n57Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new bh5[3];
        this.N = new ArrayList();
        this.O = new uba[3];
        this.Q = new mse[3];
        this.R = new tte[2];
        this.c0 = new hse[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        r0(null, mqdVar, n57Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public m(n0c n0cVar, mqd mqdVar, n57 n57Var, String str, int i, fsd fsdVar, wvc wvcVar, Long l, String str2, String str3, nje njeVar, boolean z, p2c p2cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new bh5[3];
        this.N = new ArrayList();
        this.O = new uba[3];
        this.Q = new mse[3];
        this.R = new tte[2];
        this.c0 = new hse[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        r0(n0cVar, mqdVar, n57Var, str, i, fsdVar, wvcVar, l, str2, str3, njeVar, z, p2cVar, eVar, z2);
    }

    public m(mqd mqdVar, n0c n0cVar, org.telegram.ui.ActionBar.e eVar) {
        this(n0cVar, mqdVar, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
