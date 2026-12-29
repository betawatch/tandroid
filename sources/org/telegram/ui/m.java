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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m extends org.telegram.ui.ActionBar.e implements ax7 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public tkc C0;
    public boolean D0;
    public d03 E0;
    public String F0;
    public shd G0;
    public boolean H;
    public final whd H0;
    public ScrollView I;
    public gjd I0;
    public boolean J;
    public rkc J0;
    public boolean K;
    public qrc K0;
    public TextView L;
    public Long L0;
    public final bm5[] M;
    public eae M0;
    public final ArrayList N;
    public e8c N0;
    public final tma[] O;
    public String O0;
    public tie P;
    public String P0;
    public final fje[] Q;
    public JSONObject Q0;
    public final nke[] R;
    public dc7 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public rje V;
    public String[] V0;
    public cy3 W;
    public boolean W0;
    public fd8 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public bg9 Z;
    public boolean Z0;
    public final ArrayList a;
    public ed8 a0;
    public boolean a1;
    public final HashMap b;
    public hd8 b0;
    public boolean b1;
    public final HashMap c;
    public final aje[] c0;
    public ule c1;
    public final HashMap d;
    public float d0;
    public gd8 d1;
    public if4 e;
    public j6d e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public c7c f1;
    public int g0;
    public ubf g1;
    public pc9[] h;
    public ic8 h0;
    public ubf h1;
    public boolean i0;
    public y22 i1;
    public m j0;
    public int j1;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public r7 n;
    public String n0;
    public boolean o0;
    public k2d p0;
    public boolean q0;
    public ty2 r;
    public boolean r0;
    public ty2 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public sc8 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public m(whd whdVar) {
        super(null);
        eae eaeVar;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new bm5[3];
        this.N = new ArrayList();
        this.O = new tma[3];
        this.Q = new fje[3];
        this.R = new nke[2];
        this.c0 = new aje[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        thd thdVar = new thd();
        this.G0 = thdVar;
        this.H0 = whdVar;
        thdVar.bot_id = whdVar.bot_id;
        thdVar.invoice = whdVar.invoice;
        thdVar.provider_id = whdVar.provider_id;
        thdVar.users = whdVar.users;
        this.K0 = whdVar.shipping;
        long j = whdVar.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(whdVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = whdVar.title;
        if (whdVar.info != null) {
            this.M0 = new eae();
            if (this.R0 != null) {
                e7c e7cVar = new e7c();
                e7cVar.peer = getMessagesController().n1(whdVar.bot_id);
                eaeVar = this.M0;
                eaeVar.invoice = e7cVar;
            } else {
                i7c i7cVar = new i7c();
                i7cVar.slug = this.S0;
                eaeVar = this.M0;
                eaeVar.invoice = i7cVar;
            }
            eaeVar.info = whdVar.info;
        }
        this.B0 = whdVar.credentials_title;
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
        if (tLObject instanceof yhd) {
            l9b.v1(getParentActivity(), this.currentAccount, (yhd) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof whd) || (R = LaunchActivity.R()) == null) {
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        m mVar = new m((whd) tLObject);
        mVar.g1 = this.g1;
        mVar.h1 = this.h1;
        R.showAsSheet(mVar, ai0Var);
    }

    public final void B0(o41 o41Var, boolean z, TLRPC.Message message) {
        o41Var.b();
        if (!z) {
            o8e o8eVar = new o8e();
            o8eVar.msg_id = message.id;
            o8eVar.peer = mk7.w1(this.currentAccount).p1(message.peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(o8eVar, new hc8(this, (byte) 3), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(yv1.qa(message.id, dc7.E0(message)));
        }
    }

    public final /* synthetic */ void C0(TLRPC.TL_error tL_error, t9e t9eVar) {
        qk.c0(this.currentAccount, tL_error, this, t9eVar, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        gd8 gd8Var = this.d1;
        if (gd8Var != null) {
            gd8Var.d(4);
        }
    }

    public final void D0(gjd gjdVar) {
        this.I0 = gjdVar;
        if (this.G0.saved_info != null && !this.X0) {
            u7e u7eVar = new u7e();
            u7eVar.info = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(u7eVar, new bg1((byte) 2), this.a1 ? 8 : 0);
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
                    qk.c0(this.currentAccount, tL_error, this, tLObject, new Object[0]);
                    break;
            }
        }
    }

    public final void F0(TLRPC.TL_error tL_error, boolean z, TLObject tLObject, String str) {
        if (tL_error != null && "SRP_ID_INVALID".equals(tL_error.text)) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new la1(this, z, (byte) 8), 8);
            return;
        }
        V0(true, false);
        if (z) {
            j6d j6dVar = this.e0;
            j6dVar.has_password = false;
            j6dVar.current_algo = null;
            this.X.w(j6dVar);
            finishFragment();
            return;
        }
        if (tL_error == null) {
            if (!mob.d(psb.b, tLObject) || getParentActivity() == null) {
                return;
            }
            q0();
            return;
        }
        if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                T0(fj6.M0(R.string.AppName, null), fj6.M0(2131746977, null));
                return;
            } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                T0(fj6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.A(tL_error.text).intValue();
                T0(fj6.M0(R.string.AppName, null), fj6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? fj6.G(intValue, "Seconds", new Object[0]) : fj6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        this.g0 = Utilities.A(tL_error.text).intValue();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fj6.M0(2131747363, null), new ao6(this, str, (byte) 22));
        String M0 = fj6.M0(2131742132, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = fj6.M0(2131742133, null);
        Dialog showDialog = showDialog(zeVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    public final /* synthetic */ void G0(boolean z, String str, String str2, dqd dqdVar) {
        mk1 mk1Var = new mk1((Object) this, z, (Object) str, (byte) 13);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(dqdVar, mk1Var, 10);
            return;
        }
        byte[] k12 = nm.k1(str2);
        nkc nkcVar = this.e0.new_algo;
        if (!(nkcVar instanceof okc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            mk1Var.run(null, tL_error);
            return;
        }
        dqdVar.new_settings.new_password_hash = i0i.b(k12, (okc) nkcVar);
        if (dqdVar.new_settings.new_password_hash == null) {
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "ALGO_INVALID";
            mk1Var.run(null, tL_error2);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(dqdVar, mk1Var, 10);
    }

    public final /* synthetic */ void H0(TLRPC.TL_error tL_error, TLMethod tLMethod) {
        R0(false);
        V0(true, false);
        if (tL_error != null) {
            qk.c0(this.currentAccount, tL_error, this, tLMethod, new Object[0]);
        }
    }

    public final void I0() {
        if (this.i0) {
            return;
        }
        this.i0 = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new rnd(), new hc8(this, (byte) 1), 10);
    }

    public final boolean J0(lr5 lr5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (lr5Var != null) {
                ArrayList arrayList = new ArrayList(lr5Var.getFragmentStack());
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
        if (((str != null && str.equalsIgnoreCase((String) getMessagesController().r4.W0.g) && this.S0 == null) || (this.S0 != null && ((String) getMessagesController().r4.Y0.g) != null && Objects.equals(this.S0, (String) getMessagesController().r4.Y0.g))) && lr5Var != null) {
            ArrayList arrayList2 = new ArrayList(lr5Var.getFragmentStack());
            int size2 = arrayList2.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj2;
                if ((eVar2 instanceof yv1) || (eVar2 instanceof PremiumPreviewFragment)) {
                    eVar2.removeSelfFromStack();
                }
            }
            PremiumPreviewFragment premiumPreviewFragment = new PremiumPreviewFragment(0, null);
            premiumPreviewFragment.t0 = true;
            ((ActionBarLayout) lr5Var).T(premiumPreviewFragment, !isFinishing());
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
        nm.x1(this.fragmentView);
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
        qe1 qe1Var = new qe1(this.f[0].getText().toString(), num, num2, this.f[3].getText().toString(), this.f[2].getText().toString(), null, null, null, null, this.f[5].getText().toString(), this.f[4].getText().toString(), null, null, null, null, null, null);
        this.B0 = qe1Var.c() + " *" + qe1Var.d();
        boolean z3 = num != null && num2 != null && t9f.h(this.currentAccount).d().startsWith("7") && "smartglocal".equals(this.G0.native_provider) && (num2.intValue() > 22 || (num2.intValue() == 22 && num.intValue() > 1));
        String str = (String) qe1Var.a;
        if (!v1i.d(str)) {
            String replaceAll = str.trim().replaceAll("\\s+|-", "");
            if (!v1i.d(replaceAll) && replaceAll != null) {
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
                                String c = qe1Var.c();
                                byte b = 16;
                                if (!"American Express".equals(c) ? !(!"Diners Club".equals(c) ? replaceAll.length() != 16 : replaceAll.length() != 14) : replaceAll.length() == 15) {
                                    if (!z3) {
                                        Object obj = qe1Var.m;
                                        Integer num4 = (Integer) obj;
                                        if (num4 != null && num4.intValue() >= 1 && num4.intValue() <= 12) {
                                            Object obj2 = qe1Var.n;
                                            Integer num5 = (Integer) obj2;
                                            if (num5 != null) {
                                                int a = gkh.a(num5.intValue());
                                                if (fm5.I == null) {
                                                    fm5.I = new fm5(b);
                                                }
                                                if (a >= Calendar.getInstance().get(1)) {
                                                    Integer num6 = (Integer) obj;
                                                    if (num6 != null && num6.intValue() >= 1 && num6.intValue() <= 12 && (num3 = (Integer) obj2) != null) {
                                                        int a2 = gkh.a(num3.intValue());
                                                        if (fm5.I == null) {
                                                            fm5.I = new fm5(b);
                                                        }
                                                        if (a2 >= Calendar.getInstance().get(1)) {
                                                            int intValue = ((Integer) obj2).intValue();
                                                            int intValue2 = ((Integer) obj).intValue();
                                                            int a3 = gkh.a(intValue);
                                                            if (fm5.I == null) {
                                                                fm5.I = new fm5(b);
                                                            }
                                                            if (a3 >= Calendar.getInstance().get(1)) {
                                                                if (fm5.I == null) {
                                                                    fm5.I = new fm5(b);
                                                                }
                                                                Calendar calendar = Calendar.getInstance();
                                                                if (gkh.a(intValue) != calendar.get(1) || intValue2 >= calendar.get(2) + 1) {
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
                                    String str2 = (String) qe1Var.b;
                                    if (!v1i.d(str2)) {
                                        String trim = str2.trim();
                                        String c2 = qe1Var.c();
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
                                                            hj8 hj8Var = new hj8((Object) new ll2((byte) 28), (byte) 23);
                                                            ll2.P5(str3);
                                                            vc8 vc8Var = new vc8(this);
                                                            try {
                                                                ll2.P5(str3);
                                                                new rnb(hj8Var, str3, qe1Var, vc8Var).execute(new Void[0]);
                                                            } catch (y60 e) {
                                                                vc8Var.a(e);
                                                            }
                                                        } else if ("smartglocal".equals(this.G0.native_provider)) {
                                                            new zc8(this, qe1Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                                        }
                                                        return;
                                                    } catch (Exception e2) {
                                                        ug4.g(e2, true);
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
        t9e t9eVar = new t9e();
        c7c c7cVar = this.f1;
        if (c7cVar != null) {
            t9eVar.invoice = c7cVar;
        } else if (this.R0 != null) {
            e7c e7cVar = new e7c();
            e7cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
            e7cVar.msg_id = this.R0.j1();
            t9eVar.invoice = e7cVar;
        } else {
            i7c i7cVar = new i7c();
            i7cVar.slug = this.S0;
            t9eVar.invoice = i7cVar;
        }
        t9eVar.form_id = this.G0.form_id;
        if (t9f.h(this.currentAccount).y == null || this.C0 == null) {
            e8c e8cVar = this.N0;
            if (e8cVar != null) {
                t9eVar.credentials = e8cVar;
            } else {
                d8c d8cVar = new d8c();
                t9eVar.credentials = d8cVar;
                d8cVar.save = this.Y0;
                d8cVar.data = new d0c();
                t9eVar.credentials.data.data = this.A0;
            }
        } else {
            f8c f8cVar = new f8c();
            t9eVar.credentials = f8cVar;
            f8cVar.id = this.C0.id;
            f8cVar.tmp_password = t9f.h(this.currentAccount).y.tmp_password;
        }
        gjd gjdVar = this.I0;
        if (gjdVar != null && (str = gjdVar.id) != null) {
            t9eVar.requested_info_id = str;
            t9eVar.flags |= 1;
        }
        qrc qrcVar = this.K0;
        if (qrcVar != null) {
            t9eVar.shipping_option_id = qrcVar.id;
            t9eVar.flags |= 2;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            t9eVar.tip_amount = l != null ? l.longValue() : 0L;
            t9eVar.flags |= 4;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(t9eVar, new se7(this, t9eVar, (byte) 8), (this.a1 ? 8 : 0) | 2);
    }

    public final void N0() {
        eae eaeVar;
        if (this.U0) {
            return;
        }
        V0(true, true);
        eae eaeVar2 = new eae();
        this.M0 = eaeVar2;
        c7c c7cVar = this.f1;
        if (c7cVar != null) {
            eaeVar2.invoice = c7cVar;
        } else {
            if (this.R0 != null) {
                e7c e7cVar = new e7c();
                e7cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
                e7cVar.msg_id = this.R0.j1();
                eaeVar = this.M0;
                eaeVar.invoice = e7cVar;
            } else {
                i7c i7cVar = new i7c();
                i7cVar.slug = this.S0;
                eaeVar = this.M0;
                eaeVar.invoice = i7cVar;
            }
            eaeVar2 = eaeVar;
        }
        eaeVar2.save = this.X0;
        eaeVar2.info = new skc();
        if (this.G0.invoice.name_requested) {
            this.M0.info.name = this.f[6].getText().toString();
            this.M0.info.flags |= 1;
        }
        if (this.G0.invoice.phone_requested) {
            this.M0.info.phone = "+" + this.f[8].getText().toString() + this.f[9].getText().toString();
            skc skcVar = this.M0.info;
            skcVar.flags = skcVar.flags | 2;
        }
        byte b = 7;
        if (this.G0.invoice.email_requested) {
            this.M0.info.email = this.f[7].getText().toString().trim();
            this.M0.info.flags |= 4;
        }
        if (this.G0.invoice.shipping_address_requested) {
            this.M0.info.shipping_address = new qmc();
            this.M0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.M0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.M0.info.shipping_address.city = this.f[2].getText().toString();
            this.M0.info.shipping_address.state = this.f[3].getText().toString();
            qmc qmcVar = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            qmcVar.country_iso2 = str;
            qmcVar.post_code = this.f[5].getText().toString();
            this.M0.info.flags |= 8;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(this.M0, new se7(this, this.M0, b), (this.a1 ? 8 : 0) | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        byte b = 2;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                cy3 cy3Var = this.W;
                try {
                    cy3Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                nm.F3(2.5f, cy3Var, null);
                return;
            } else {
                V0(true, true);
                rmd rmdVar = new rmd();
                rmdVar.code = text;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(rmdVar, new hc8(this, b), 10);
                return;
            }
        }
        dqd dqdVar = new dqd();
        if (z) {
            this.n.setVisibility(0);
            k6d k6dVar = new k6d();
            dqdVar.new_settings = k6dVar;
            k6dVar.flags = 2;
            k6dVar.email = "";
            dqdVar.password = new o5c();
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
                    Toast.makeText(getParentActivity(), fj6.M0(2131746978, null), 0).show();
                } catch (Exception e) {
                    ug4.g(e, true);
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
            dqdVar.password = new o5c();
            k6d k6dVar2 = new k6d();
            dqdVar.new_settings = k6dVar2;
            int i = k6dVar2.flags;
            k6dVar2.flags = i | 1;
            k6dVar2.hint = "";
            k6dVar2.new_algo = this.e0.new_algo;
            k6dVar2.flags = i | 3;
            k6dVar2.email = obj2.trim();
            str = obj2;
        }
        V0(true, true);
        Utilities.e.b(new li7((Object) this, z, (Object) str, (Object) obj, (Object) dqdVar, (byte) 15));
    }

    public final void P0(skc skcVar) {
        qmc qmcVar = skcVar.shipping_address;
        aje[] ajeVarArr = this.c0;
        if (qmcVar != null) {
            String str = qmcVar.street_line1;
            String str2 = qmcVar.street_line2;
            String str3 = qmcVar.city;
            String str4 = qmcVar.state;
            String str5 = qmcVar.country_iso2;
            String str6 = qmcVar.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            zt6.x(sb, ", ", str4, ", ", str5);
            ajeVarArr[2].b(R.drawable.msg_payment_address, h50.k(sb, ", ", str6), fj6.M0(2131746913, null), true);
        }
        ajeVarArr[2].setVisibility(skcVar.shipping_address != null ? 0 : 8);
        String str7 = skcVar.name;
        if (str7 != null) {
            ajeVarArr[3].b(R.drawable.msg_contacts, str7, fj6.M0(2131746944, null), true);
        }
        ajeVarArr[3].setVisibility(skcVar.name != null ? 0 : 8);
        if (skcVar.phone != null) {
            ajeVarArr[4].b(R.drawable.msg_calls, kh8.g().f(skcVar.phone), fj6.M0(2131746942, null), (skcVar.email == null && this.K0 == null) ? false : true);
        }
        ajeVarArr[4].setVisibility(skcVar.phone != null ? 0 : 8);
        String str8 = skcVar.email;
        if (str8 != null) {
            ajeVarArr[5].b(R.drawable.msg_mention, str8, fj6.M0(2131746947, null), this.K0 != null);
        }
        ajeVarArr[5].setVisibility(skcVar.email != null ? 0 : 8);
    }

    public final void Q0(j6d j6dVar) {
        if (j6dVar == null || !j6dVar.has_password) {
            this.e0 = j6dVar;
            this.f0 = (j6dVar == null || TextUtils.isEmpty(j6dVar.email_unconfirmed_pattern)) ? false : true;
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
        aje ajeVar = this.c0[0];
        if (ajeVar != null) {
            ajeVar.setEnabled(!this.T0);
        }
    }

    public final void S0(int i) {
        EditTextBoldCursor editTextBoldCursor = this.f[i];
        try {
            editTextBoldCursor.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        nm.F3(2.5f, editTextBoldCursor, null);
    }

    public final void T0(String str, String str2) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void U0(Runnable runnable) {
        Integer valueOf = Integer.valueOf(R.drawable.msg_payment_card);
        dz0 j = nu8.j(getParentActivity(), false, 1, null);
        j.R = fj6.M0(2131746946, null);
        j.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        tkc tkcVar = this.C0;
        if (tkcVar != null) {
            arrayList.add(tkcVar.title);
            arrayList2.add(valueOf);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(valueOf);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<tkc> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            tkc tkcVar2 = arrayList4.get(i);
            i++;
            tkc tkcVar3 = tkcVar2;
            tkc tkcVar4 = this.C0;
            if (tkcVar4 == null || !Objects.equals(tkcVar3.id, tkcVar4.id)) {
                arrayList.add(tkcVar3.title);
                arrayList2.add(valueOf);
                arrayList3.add(tkcVar3);
            }
        }
        ArrayList<rkc> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            rkc rkcVar = arrayList5.get(i2);
            i2++;
            arrayList.add(rkcVar.title);
            arrayList2.add(Integer.valueOf(R.drawable.msg_payment_provider));
        }
        arrayList.add(fj6.M0(2131746945, null));
        arrayList2.add(Integer.valueOf(R.drawable.msg_addbot));
        int[] iArr = new int[arrayList2.size()];
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            iArr[i3] = ((Integer) arrayList2.get(i3)).intValue();
        }
        CharSequence[] charSequenceArr = (CharSequence[]) arrayList.toArray(new CharSequence[0]);
        gi giVar = new gi(this, runnable, arrayList3, arrayList, (byte) 1);
        j.O = charSequenceArr;
        j.P = iArr;
        j.N = giVar;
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
                    animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<ty2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ty2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ty2, Float>) property3, 1.0f));
                } else {
                    this.Y.setVisibility(0);
                    this.a0.setEnabled(true);
                    AnimatorSet animatorSet3 = this.w;
                    ty2 ty2Var = this.s;
                    Property property4 = View.SCALE_X;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ty2Var, (Property<ty2, Float>) property4, 0.1f);
                    ty2 ty2Var2 = this.s;
                    Property property5 = View.SCALE_Y;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ty2Var2, (Property<ty2, Float>) property5, 0.1f);
                    ty2 ty2Var3 = this.s;
                    Property property6 = View.ALPHA;
                    animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ty2Var3, (Property<ty2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property6, 1.0f));
                }
                this.w.addListener(new ad8(this, z2, b));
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
            animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<ty2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<ty2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<ty2, Float>) property9, 1.0f));
        } else if (this.x != null) {
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.r, (Property<ty2, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<ty2, Float>) View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<ty2, Float>) View.ALPHA, 0.0f));
        } else {
            this.n.getContentView().setVisibility(0);
            this.n.setEnabled(true);
            AnimatorSet animatorSet6 = this.w;
            ty2 ty2Var4 = this.r;
            Property property10 = View.SCALE_X;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ty2Var4, (Property<ty2, Float>) property10, 0.1f);
            ty2 ty2Var5 = this.r;
            Property property11 = View.SCALE_Y;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ty2Var5, (Property<ty2, Float>) property11, 0.1f);
            ty2 ty2Var6 = this.r;
            Property property12 = View.ALPHA;
            animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ty2Var6, (Property<ty2, Float>) property12, 0.0f));
            if (!isFinishing()) {
                this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property12, 1.0f));
            }
        }
        this.w.addListener(new ad8(this, z2, b2));
        this.w.setDuration(150L);
        this.w.start();
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131746886, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(fj6.a0("PaymentTransactionMessage2", null, 2131746887, str, this.t0, this.u0));
        alertDialog$Builder.j(fj6.M0(2131751694, null), new mc8(this, (byte) 5));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        showDialog(zeVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            fje[] fjeVarArr = this.Q;
            if (fjeVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                j6d j6dVar = this.e0;
                ArrayList arrayList = this.N;
                bm5[] bm5VarArr = this.M;
                nke[] nkeVarArr = this.R;
                if (j6dVar == null) {
                    V0(true, true);
                    fjeVarArr[2].setVisibility(8);
                    nkeVarArr[0].setVisibility(8);
                    nkeVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    bm5VarArr[0].setVisibility(8);
                    bm5VarArr[1].setVisibility(8);
                    fjeVarArr[0].setVisibility(8);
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
                    fjeVarArr[2].setVisibility(8);
                    nkeVarArr[0].setVisibility(8);
                    nkeVarArr[1].setVisibility(8);
                    fjeVarArr[1].setText(fj6.M0(2131746923, null));
                    this.W.setVisibility(8);
                    bm5VarArr[0].setVisibility(0);
                    bm5VarArr[1].setVisibility(0);
                    fjeVarArr[0].setVisibility(0);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(0);
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((View) arrayList.get(i4)).setVisibility(0);
                    }
                    return;
                }
                fje fjeVar = fjeVarArr[2];
                String str = this.e0.email_unconfirmed_pattern;
                if (str == null) {
                    str = "";
                }
                fjeVar.setText(fj6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                fjeVarArr[2].setVisibility(0);
                nkeVarArr[0].setVisibility(0);
                nkeVarArr[1].setVisibility(0);
                this.W.setVisibility(0);
                fjeVarArr[1].setText("");
                bm5VarArr[0].setVisibility(8);
                bm5VarArr[1].setVisibility(8);
                fjeVarArr[0].setVisibility(8);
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
        fje[] fjeVarArr = this.Q;
        if (fjeVarArr[0] != null) {
            tma[] tmaVarArr = this.O;
            if (tmaVarArr[2] != null) {
                shd shdVar = this.G0;
                if ((!shdVar.password_missing && !shdVar.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    fjeVarArr[0].setVisibility(8);
                    tma tmaVar = tmaVarArr[2];
                    ane.Z(tmaVar, tmaVar.getContext(), R.drawable.greydivider_bottom, yle.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131746953, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = fj6.M0(2131746952, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        fjeVarArr[0].getTextView().setMovementMethod(new jm((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new s41(this, (byte) 11), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                fjeVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                fjeVarArr[0].setVisibility(0);
                tma tmaVar2 = tmaVarArr[2];
                ane.Z(tmaVar2, tmaVar2.getContext(), R.drawable.greydivider, yle.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = p0(this.x0);
        this.V.a(fj6.M0(2131746885, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(fj6.a0("PaymentCheckoutPay", null, 2131746943, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(yle.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    yle.B1(themedColor, textView2.getBackground());
                    ane.X(textView2, yle.Oi, this.c1);
                } else {
                    yle.B1(536870911 & themedColor, textView2.getBackground());
                    ane.X(textView2, yle.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.D6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.b7));
        hashSet.add(Integer.valueOf(yle.a7));
        hashSet.add(Integer.valueOf(yle.y7));
        hashSet.add(Integer.valueOf(yle.x7));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x030a, code lost:
    
        if (r13.email_requested == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0fe0, code lost:
    
        if (r12.email_requested == false) goto L458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:646:0x1a5d, code lost:
    
        if (r0 != null) goto L638;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05fb  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0311  */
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
    /* JADX WARN: Removed duplicated region for block: B:50:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x19aa  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x19c3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x1a01  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x1a49  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x1a53  */
    /* JADX WARN: Removed duplicated region for block: B:649:0x1a81  */
    /* JADX WARN: Removed duplicated region for block: B:654:0x1ad9  */
    /* JADX WARN: Removed duplicated region for block: B:659:0x1b33  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x1b8a  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x1bc6  */
    /* JADX WARN: Removed duplicated region for block: B:673:0x1b6c  */
    /* JADX WARN: Removed duplicated region for block: B:675:0x1b15  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x1abb  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x1c02  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x1ea9  */
    /* JADX WARN: Removed duplicated region for block: B:726:0x1a60  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x1a4b  */
    /* JADX WARN: Removed duplicated region for block: B:733:0x1a41  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0496  */
    /* JADX WARN: Type inference failed for: r0v107, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v117, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v128, types: [android.webkit.WebSettings] */
    /* JADX WARN: Type inference failed for: r0v132, types: [android.webkit.WebSettings] */
    /* JADX WARN: Type inference failed for: r0v92, types: [ed8] */
    /* JADX WARN: Type inference failed for: r0v94, types: [android.view.View, r7] */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r2v101, types: [aje[]] */
    /* JADX WARN: Type inference failed for: r2v102, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v108, types: [aje[]] */
    /* JADX WARN: Type inference failed for: r2v109, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v115, types: [aje[]] */
    /* JADX WARN: Type inference failed for: r2v116, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v91, types: [aje[]] */
    /* JADX WARN: Type inference failed for: r2v92, types: [aje] */
    /* JADX WARN: Type inference failed for: r2v94, types: [aje[]] */
    /* JADX WARN: Type inference failed for: r2v95, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v172, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v177 */
    /* JADX WARN: Type inference failed for: r4v178, types: [k2d] */
    /* JADX WARN: Type inference failed for: r4v192 */
    /* JADX WARN: Type inference failed for: r4v193 */
    /* JADX WARN: Type inference failed for: r4v211, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v227 */
    /* JADX WARN: Type inference failed for: r4v30, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r4v34, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v150, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v151, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.text.SpannableString, java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [android.text.SpannableString, java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.StringBuilder] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        ?? r13;
        int i;
        String str2;
        int i2;
        int i3;
        k2d k2dVar;
        String str3;
        eae eaeVar;
        skc skcVar;
        char c;
        shd shdVar;
        CharSequence charSequence;
        byte b;
        byte b2;
        byte b3;
        skc skcVar2;
        boolean z;
        int i4;
        byte b4;
        int i5;
        int i6;
        lcc lccVar;
        tma tmaVar;
        skc skcVar3;
        skc skcVar4;
        String str4;
        String str5;
        TelephonyManager telephonyManager;
        FrameLayout frameLayout;
        int i7;
        byte b5;
        byte b6;
        byte b7;
        qmc qmcVar;
        qmc qmcVar2;
        qmc qmcVar3;
        qmc qmcVar4;
        qmc qmcVar5;
        qmc qmcVar6;
        String str6;
        String str7;
        BufferedReader bufferedReader;
        switch (this.y0) {
            case 0:
                this.actionBar.setTitle(fj6.L0(2131746907));
                break;
            case 1:
                this.actionBar.setTitle(fj6.L0(2131746906));
                break;
            case 2:
            case 3:
                rkc rkcVar = this.J0;
                if (rkcVar != null && !TextUtils.isEmpty(rkcVar.title)) {
                    this.actionBar.setTitle(this.J0.title);
                    break;
                } else {
                    this.actionBar.setTitle(fj6.L0(2131746957));
                    break;
                }
                break;
            case 4:
                boolean z2 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z2) {
                    aVar.setTitle("Test ".concat(fj6.L0(2131746950)));
                    break;
                } else {
                    aVar.setTitle(fj6.L0(2131746950));
                    break;
                }
            case 5:
                boolean z3 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z3) {
                    aVar2.setTitle("Test ".concat(fj6.L0(2131746914)));
                    break;
                } else {
                    aVar2.setTitle(fj6.L0(2131746914));
                    break;
                }
            case 6:
                this.actionBar.setTitle(fj6.L0(2131746925));
                break;
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 19));
        r6 y = this.actionBar.y();
        byte b8 = this.y0;
        int i8 = 6;
        final byte b9 = 3;
        if (b8 == 0 || b8 == 1 || b8 == 2 || b8 == 3 || b8 == 4 || b8 == 6) {
            this.n = y.g(1, R.drawable.ic_ab_done, nm.M(56.0f), fj6.L0(2131751277));
            ty2 ty2Var = new ty2(context, 1);
            this.r = ty2Var;
            ty2Var.setAlpha(0.0f);
            this.r.setScaleX(0.1f);
            this.r.setScaleY(0.1f);
            this.r.setVisibility(4);
            this.n.addView(this.r, euh.c(-1.0f, -1));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.fragmentView = frameLayout2;
        ane.h(yle.U6, getResourceProvider(), frameLayout2);
        ScrollView scrollView = new ScrollView(context);
        this.I = scrollView;
        scrollView.setFillViewport(true);
        nm.z3(this.I, getThemedColor(yle.m8));
        frameLayout2.addView(this.I, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, this.y0 == 4 ? 48.0f : 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        int i9 = 0;
        this.U.setClipChildren(false);
        this.I.addView(this.U, new FrameLayout.LayoutParams(-1, -2));
        byte b10 = this.y0;
        int i10 = 1;
        byte b11 = 9;
        Drawable drawable = null;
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
                    Collections.sort(this.a, new ua((byte) 9));
                    b4 = 10;
                    this.f = new EditTextBoldCursor[10];
                    i5 = i4;
                    while (i5 < b4) {
                        if (i5 == 0) {
                            this.M[i4] = new bm5(context, this.c1);
                            ane.h(yle.X5, getResourceProvider(), this.M[i4]);
                            this.M[i4].setText(fj6.L0(2131746913));
                            this.U.addView(this.M[i4], euh.o(-1, -2));
                        } else if (i5 == i8) {
                            this.O[i4] = new tma(context, drawable);
                            this.U.addView(this.O[i4], euh.o(-1, -2));
                            this.M[i10] = new bm5(context, this.c1);
                            ane.h(yle.X5, getResourceProvider(), this.M[i10]);
                            this.M[i10].setText(fj6.L0(2131746903));
                            this.U.addView(this.M[i10], euh.o(-1, -2));
                        }
                        if (i5 == 8) {
                            ?? linearLayout2 = new LinearLayout(context);
                            ?? r5 = i4;
                            linearLayout2.setClipChildren(r5);
                            linearLayout2.setOrientation(r5 == true ? 1 : 0);
                            this.U.addView(linearLayout2, euh.o(-1, 50));
                            ane.h(yle.X5, getResourceProvider(), linearLayout2);
                            frameLayout = linearLayout2;
                        } else if (i5 == b11) {
                            frameLayout = (ViewGroup) this.f[8].getParent();
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            this.U.addView(frameLayout, euh.o(-1, 50));
                            int i11 = yle.X5;
                            ane.h(i11, getResourceProvider(), frameLayout);
                            int i12 = i5 != 5 ? i10 : 0;
                            if (i12 != 0) {
                                if (i5 == 7 && !this.G0.invoice.phone_requested) {
                                    i7 = i8;
                                } else if (i5 == i8) {
                                    lcc lccVar2 = this.G0.invoice;
                                    i7 = i8;
                                    if (!lccVar2.phone_requested) {
                                    }
                                    if (i12 != 0) {
                                        h82 h82Var = new h82(context, (byte) 17);
                                        ane.h(i11, getResourceProvider(), h82Var);
                                        this.N.add(h82Var);
                                        frameLayout.addView(h82Var, new FrameLayout.LayoutParams(-1, i10, 83));
                                    }
                                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                                    if (i5 != b11) {
                                        editTextBoldCursorArr[i5] = new vm5(context);
                                    } else {
                                        editTextBoldCursorArr[i5] = new EditTextBoldCursor(context);
                                    }
                                    this.f[i5].setTag(Integer.valueOf(i5));
                                    this.f[i5].setTextSize(1, 16.0f);
                                    ane.D(this.f[i5], yle.B6, getResourceProvider());
                                    EditTextBoldCursor editTextBoldCursor = this.f[i5];
                                    int i13 = yle.A6;
                                    ane.X(editTextBoldCursor, i13, getResourceProvider());
                                    this.f[i5].setBackgroundDrawable(drawable);
                                    ane.v(this.f[i5], i13, getResourceProvider());
                                    this.f[i5].setCursorSize(nm.M(20.0f));
                                    this.f[i5].setCursorWidth(1.5f);
                                    if (i5 == 4) {
                                        final byte b12 = 0;
                                        this.f[i5].setOnTouchListener(new View.OnTouchListener(this) { // from class: lc8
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
                                                                h03 h03Var = new h03(null, false);
                                                                h03Var.n = true;
                                                                h03Var.r = new mc8(mVar, (byte) 4);
                                                                mVar.presentFragment(h03Var);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (mVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                h03 h03Var2 = new h03(null, false);
                                                                h03Var2.n = true;
                                                                h03Var2.r = new mc8(mVar, (byte) 2);
                                                                mVar.presentFragment(h03Var2);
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
                                            this.f[i5].setHint(fj6.L0(2131746912));
                                            skc skcVar5 = this.G0.saved_info;
                                            if (skcVar5 != null && (qmcVar = skcVar5.shipping_address) != null) {
                                                this.f[i5].setText(qmcVar.street_line1);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            this.f[i5].setHint(fj6.L0(2131746911));
                                            skc skcVar6 = this.G0.saved_info;
                                            if (skcVar6 != null && (qmcVar2 = skcVar6.shipping_address) != null) {
                                                this.f[i5].setText(qmcVar2.street_line2);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            this.f[i5].setHint(fj6.L0(2131746910));
                                            skc skcVar7 = this.G0.saved_info;
                                            if (skcVar7 != null && (qmcVar3 = skcVar7.shipping_address) != null) {
                                                this.f[i5].setText(qmcVar3.city);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            this.f[i5].setHint(fj6.L0(2131746900));
                                            skc skcVar8 = this.G0.saved_info;
                                            if (skcVar8 != null && (qmcVar4 = skcVar8.shipping_address) != null) {
                                                this.f[i5].setText(qmcVar4.state);
                                                break;
                                            }
                                            break;
                                        case 4:
                                            this.f[i5].setHint(fj6.L0(2131746909));
                                            skc skcVar9 = this.G0.saved_info;
                                            if (skcVar9 != null && (qmcVar5 = skcVar9.shipping_address) != null) {
                                                String str8 = (String) hashMap2.get(qmcVar5.country_iso2);
                                                String str9 = this.G0.saved_info.shipping_address.country_iso2;
                                                this.F0 = str9;
                                                EditTextBoldCursor editTextBoldCursor2 = this.f[i5];
                                                if (str8 == null) {
                                                    str8 = str9;
                                                }
                                                editTextBoldCursor2.setText(str8);
                                                break;
                                            }
                                            break;
                                        case 5:
                                            this.f[i5].setHint(fj6.L0(2131746899));
                                            skc skcVar10 = this.G0.saved_info;
                                            if (skcVar10 != null && (qmcVar6 = skcVar10.shipping_address) != null) {
                                                this.f[i5].setText(qmcVar6.post_code);
                                                break;
                                            }
                                            break;
                                        case 6:
                                            this.f[i5].setHint(fj6.L0(2131746905));
                                            skc skcVar11 = this.G0.saved_info;
                                            if (skcVar11 != null && (str6 = skcVar11.name) != null) {
                                                this.f[i5].setText(str6);
                                                break;
                                            }
                                            break;
                                        case 7:
                                            this.f[i5].setHint(fj6.L0(2131746908));
                                            skc skcVar12 = this.G0.saved_info;
                                            if (skcVar12 != null && (str7 = skcVar12.email) != null) {
                                                this.f[i5].setText(str7);
                                                break;
                                            }
                                            break;
                                    }
                                    EditTextBoldCursor editTextBoldCursor3 = this.f[i5];
                                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                                    if (i5 != 8) {
                                        TextView textView = new TextView(context);
                                        this.L = textView;
                                        textView.setText("+");
                                        ane.X(this.L, i13, getResourceProvider());
                                        this.L.setTextSize(1, 16.0f);
                                        frameLayout.addView(this.L, euh.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                                        this.f[i5].setPadding(nm.M(10.0f), 0, 0, 0);
                                        this.f[i5].setGravity(19);
                                        this.f[i5].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                                        frameLayout.addView(this.f[i5], euh.k(0.0f, 12.0f, 21.0f, 6.0f, 55, -2));
                                        this.f[i5].addTextChangedListener(new yc8(this, (byte) 1));
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.f;
                                        if (i5 == b11) {
                                            editTextBoldCursorArr3[i5].setPadding(0, 0, 0, 0);
                                            this.f[i5].setGravity(19);
                                            frameLayout.addView(this.f[i5], euh.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                                            this.f[i5].addTextChangedListener(new ul2(this, (byte) 4));
                                        } else {
                                            editTextBoldCursorArr3[i5].setPadding(0, 0, 0, nm.M(6.0f));
                                            this.f[i5].setGravity(fj6.a0 ? (byte) 5 : b9);
                                            frameLayout.addView(this.f[i5], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                                        }
                                    }
                                    this.f[i5].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jc8
                                        public final /* synthetic */ m b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView2, int i14, KeyEvent keyEvent) {
                                            byte b13 = b9;
                                            m mVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    if (i14 == 6) {
                                                        mVar.n.performClick();
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (i14 == 6) {
                                                        mVar.O0(false);
                                                        break;
                                                    }
                                                    break;
                                                case 2:
                                                    if (i14 != 6) {
                                                        if (i14 == 5) {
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
                                                    if (i14 == 5) {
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
                                                    } else if (i14 == 6) {
                                                        mVar.n.performClick();
                                                    }
                                                    break;
                                                default:
                                                    if (i14 == 5) {
                                                        int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                        while (true) {
                                                            int i15 = intValue3 + 1;
                                                            EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                            if (i15 < editTextBoldCursorArr5.length) {
                                                                intValue3 = i15 == 4 ? intValue3 + 2 : i15;
                                                                if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                    mVar.f[intValue3].requestFocus();
                                                                }
                                                            }
                                                        }
                                                    } else if (i14 == 6) {
                                                        mVar.n.performClick();
                                                    }
                                                    break;
                                            }
                                            return true;
                                        }
                                    });
                                    if (i5 != b11) {
                                        lcc lccVar3 = this.G0.invoice;
                                        if (lccVar3.email_to_provider || lccVar3.phone_to_provider) {
                                            ?? r4 = drawable;
                                            int i14 = 0;
                                            while (i14 < this.G0.users.size()) {
                                                k2d k2dVar2 = this.G0.users.get(i14);
                                                byte b13 = b9;
                                                byte b14 = b11;
                                                if (k2dVar2.id == this.G0.provider_id) {
                                                    r4 = k2dVar2;
                                                }
                                                i14++;
                                                b9 = b13;
                                                b11 = b14;
                                                r4 = r4;
                                            }
                                            b5 = b11;
                                            b6 = b9;
                                            String o = r4 != 0 ? jx2.o(r4.first_name, r4.last_name) : "";
                                            this.Q[1] = new fje(context, this.c1);
                                            ane.Z(this.Q[1], context, R.drawable.greydivider_bottom, yle.V6);
                                            this.U.addView(this.Q[1], euh.o(-1, -2));
                                            lcc lccVar4 = this.G0.invoice;
                                            boolean z4 = lccVar4.email_to_provider;
                                            if (z4 && lccVar4.phone_to_provider) {
                                                this.Q[1].setText(fj6.Y(2131746917, "PaymentPhoneEmailToProvider", o));
                                            } else {
                                                fje[] fjeVarArr = this.Q;
                                                if (z4) {
                                                    fjeVarArr[1].setText(fj6.Y(2131746935, "PaymentEmailToProvider", o));
                                                } else {
                                                    fjeVarArr[1].setText(fj6.Y(2131746916, "PaymentPhoneToProvider", o));
                                                }
                                            }
                                        } else {
                                            this.O[1] = new tma(context, drawable);
                                            this.U.addView(this.O[1], euh.o(-1, -2));
                                            b5 = b11;
                                            b6 = b9;
                                        }
                                        tie tieVar = new tie(context, this.c1);
                                        this.P = tieVar;
                                        ane.Q(tieVar, yle.L0(true), ane.M(yle.X5), ane.M(yle.c6));
                                        this.P.f(fj6.L0(2131746902), this.X0, false);
                                        this.U.addView(this.P, euh.o(-1, -2));
                                        b7 = 10;
                                        this.P.setOnClickListener(new kc8(this, b7));
                                        this.Q[0] = new fje(context, this.c1);
                                        ane.Z(this.Q[0], context, R.drawable.greydivider_bottom, yle.V6);
                                        this.Q[0].setText(fj6.L0(2131746901));
                                        this.U.addView(this.Q[0], euh.o(-1, -2));
                                    } else {
                                        b5 = b11;
                                        b6 = b9;
                                        b7 = 10;
                                    }
                                    i5++;
                                    b4 = b7;
                                    i8 = i7;
                                    b9 = b6;
                                    b11 = b5;
                                    drawable = null;
                                    i10 = 1;
                                    i4 = 0;
                                }
                                i12 = 0;
                                if (i12 != 0) {
                                }
                                EditTextBoldCursor[] editTextBoldCursorArr4 = this.f;
                                if (i5 != b11) {
                                }
                                this.f[i5].setTag(Integer.valueOf(i5));
                                this.f[i5].setTextSize(1, 16.0f);
                                ane.D(this.f[i5], yle.B6, getResourceProvider());
                                EditTextBoldCursor editTextBoldCursor4 = this.f[i5];
                                int i132 = yle.A6;
                                ane.X(editTextBoldCursor4, i132, getResourceProvider());
                                this.f[i5].setBackgroundDrawable(drawable);
                                ane.v(this.f[i5], i132, getResourceProvider());
                                this.f[i5].setCursorSize(nm.M(20.0f));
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
                                this.f[i5].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jc8
                                    public final /* synthetic */ m b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView2, int i142, KeyEvent keyEvent) {
                                        byte b132 = b9;
                                        m mVar = this.b;
                                        switch (b132) {
                                            case 0:
                                                if (i142 == 6) {
                                                    mVar.n.performClick();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (i142 == 6) {
                                                    mVar.O0(false);
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                if (i142 != 6) {
                                                    if (i142 == 5) {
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
                                                if (i142 == 5) {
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
                                                } else if (i142 == 6) {
                                                    mVar.n.performClick();
                                                }
                                                break;
                                            default:
                                                if (i142 == 5) {
                                                    int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                    while (true) {
                                                        int i15 = intValue3 + 1;
                                                        EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                        if (i15 < editTextBoldCursorArr5.length) {
                                                            intValue3 = i15 == 4 ? intValue3 + 2 : i15;
                                                            if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                mVar.f[intValue3].requestFocus();
                                                            }
                                                        }
                                                    }
                                                } else if (i142 == 6) {
                                                    mVar.n.performClick();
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
                                i8 = i7;
                                b9 = b6;
                                b11 = b5;
                                drawable = null;
                                i10 = 1;
                                i4 = 0;
                            }
                            i7 = i8;
                            if (i12 != 0) {
                            }
                            EditTextBoldCursor[] editTextBoldCursorArr42 = this.f;
                            if (i5 != b11) {
                            }
                            this.f[i5].setTag(Integer.valueOf(i5));
                            this.f[i5].setTextSize(1, 16.0f);
                            ane.D(this.f[i5], yle.B6, getResourceProvider());
                            EditTextBoldCursor editTextBoldCursor42 = this.f[i5];
                            int i1322 = yle.A6;
                            ane.X(editTextBoldCursor42, i1322, getResourceProvider());
                            this.f[i5].setBackgroundDrawable(drawable);
                            ane.v(this.f[i5], i1322, getResourceProvider());
                            this.f[i5].setCursorSize(nm.M(20.0f));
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
                            this.f[i5].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jc8
                                public final /* synthetic */ m b;

                                {
                                    this.b = this;
                                }

                                @Override // android.widget.TextView.OnEditorActionListener
                                public final boolean onEditorAction(TextView textView2, int i142, KeyEvent keyEvent) {
                                    byte b132 = b9;
                                    m mVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (i142 == 6) {
                                                mVar.n.performClick();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (i142 == 6) {
                                                mVar.O0(false);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (i142 != 6) {
                                                if (i142 == 5) {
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
                                            if (i142 == 5) {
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
                                            } else if (i142 == 6) {
                                                mVar.n.performClick();
                                            }
                                            break;
                                        default:
                                            if (i142 == 5) {
                                                int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                while (true) {
                                                    int i15 = intValue3 + 1;
                                                    EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                    if (i15 < editTextBoldCursorArr5.length) {
                                                        intValue3 = i15 == 4 ? intValue3 + 2 : i15;
                                                        if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                            mVar.f[intValue3].requestFocus();
                                                        }
                                                    }
                                                }
                                            } else if (i142 == 6) {
                                                mVar.n.performClick();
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
                            i8 = i7;
                            b9 = b6;
                            b11 = b5;
                            drawable = null;
                            i10 = 1;
                            i4 = 0;
                        }
                        i7 = i8;
                        EditTextBoldCursor[] editTextBoldCursorArr422 = this.f;
                        if (i5 != b11) {
                        }
                        this.f[i5].setTag(Integer.valueOf(i5));
                        this.f[i5].setTextSize(1, 16.0f);
                        ane.D(this.f[i5], yle.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor422 = this.f[i5];
                        int i13222 = yle.A6;
                        ane.X(editTextBoldCursor422, i13222, getResourceProvider());
                        this.f[i5].setBackgroundDrawable(drawable);
                        ane.v(this.f[i5], i13222, getResourceProvider());
                        this.f[i5].setCursorSize(nm.M(20.0f));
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
                        this.f[i5].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jc8
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i142, KeyEvent keyEvent) {
                                byte b132 = b9;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i142 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i142 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i142 != 6) {
                                            if (i142 == 5) {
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
                                        if (i142 == 5) {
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
                                        } else if (i142 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i142 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i15 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                if (i15 < editTextBoldCursorArr5.length) {
                                                    intValue3 = i15 == 4 ? intValue3 + 2 : i15;
                                                    if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i142 == 6) {
                                            mVar.n.performClick();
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
                        i8 = i7;
                        b9 = b6;
                        b11 = b5;
                        drawable = null;
                        i10 = 1;
                        i4 = 0;
                    }
                    byte b15 = b11;
                    int i15 = i8;
                    byte b16 = b9;
                    if (this.G0.invoice.name_requested) {
                        i6 = 8;
                        ((ViewGroup) this.f[i15].getParent()).setVisibility(8);
                    } else {
                        i6 = 8;
                    }
                    if (!this.G0.invoice.phone_requested) {
                        ((ViewGroup) this.f[i6].getParent()).setVisibility(i6);
                    }
                    if (!this.G0.invoice.email_requested) {
                        ((ViewGroup) this.f[7].getParent()).setVisibility(i6);
                    }
                    lccVar = this.G0.invoice;
                    if (!lccVar.phone_requested) {
                        this.f[b15].setImeOptions(268435462);
                    } else if (lccVar.email_requested) {
                        this.f[7].setImeOptions(268435462);
                    } else {
                        boolean z5 = lccVar.name_requested;
                        EditTextBoldCursor[] editTextBoldCursorArr5 = this.f;
                        if (z5) {
                            editTextBoldCursorArr5[i15].setImeOptions(268435462);
                        } else {
                            editTextBoldCursorArr5[5].setImeOptions(268435462);
                        }
                    }
                    tmaVar = this.O[1];
                    if (tmaVar == null) {
                        lcc lccVar5 = this.G0.invoice;
                        tmaVar.setVisibility((lccVar5.name_requested || lccVar5.phone_requested || lccVar5.email_requested) ? 0 : 8);
                    } else {
                        fje fjeVar = this.Q[1];
                        if (fjeVar != null) {
                            lcc lccVar6 = this.G0.invoice;
                            fjeVar.setVisibility((lccVar6.name_requested || lccVar6.phone_requested || lccVar6.email_requested) ? 0 : 8);
                        }
                    }
                    bm5 bm5Var = this.M[1];
                    lcc lccVar7 = this.G0.invoice;
                    bm5Var.setVisibility((!lccVar7.name_requested || lccVar7.phone_requested || lccVar7.email_requested) ? 0 : 8);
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
                    skcVar3 = this.G0.saved_info;
                    if (skcVar3 != null || TextUtils.isEmpty(skcVar3.phone)) {
                        k0(null);
                    } else {
                        k0(this.G0.saved_info.phone);
                    }
                    if (this.f[8].length() == 0) {
                        shd shdVar2 = this.G0;
                        if (shdVar2.invoice.phone_requested && ((skcVar4 = shdVar2.saved_info) == null || TextUtils.isEmpty(skcVar4.phone))) {
                            try {
                                telephonyManager = (TelephonyManager) org.telegram.messenger.a.b.getSystemService("phone");
                            } catch (Exception e3) {
                                ug4.f(e3);
                            }
                            if (telephonyManager != null) {
                                str4 = telephonyManager.getSimCountryIso().toUpperCase();
                                if (str4 != null && (str5 = (String) hashMap.get(str4)) != null && this.a.indexOf(str5) != -1) {
                                    this.f[8].setText((CharSequence) this.b.get(str5));
                                }
                            }
                            str4 = null;
                            if (str4 != null) {
                                this.f[8].setText((CharSequence) this.b.get(str5));
                            }
                        }
                    }
                }
                e = e2;
                ug4.f(e);
                Collections.sort(this.a, new ua((byte) 9));
                b4 = 10;
                this.f = new EditTextBoldCursor[10];
                i5 = i4;
                while (i5 < b4) {
                }
                byte b152 = b11;
                int i152 = i8;
                byte b162 = b9;
                if (this.G0.invoice.name_requested) {
                }
                if (!this.G0.invoice.phone_requested) {
                }
                if (!this.G0.invoice.email_requested) {
                }
                lccVar = this.G0.invoice;
                if (!lccVar.phone_requested) {
                }
                tmaVar = this.O[1];
                if (tmaVar == null) {
                }
                bm5 bm5Var2 = this.M[1];
                lcc lccVar72 = this.G0.invoice;
                bm5Var2.setVisibility((!lccVar72.name_requested || lccVar72.phone_requested || lccVar72.email_requested) ? 0 : 8);
                if (!this.G0.invoice.shipping_address_requested) {
                }
                skcVar3 = this.G0.saved_info;
                if (skcVar3 != null) {
                }
                k0(null);
                if (this.f[8].length() == 0) {
                }
            }
        } else {
            int i16 = 3;
            byte b17 = 16;
            byte b18 = 12;
            int i17 = 2131746951;
            if (b10 == 2) {
                d0c d0cVar = this.G0.native_params;
                if (d0cVar != null) {
                    try {
                        JSONObject c2 = j0i.c(d0cVar.data);
                        String optString = c2.optString("google_pay_public_key");
                        if (!TextUtils.isEmpty(optString)) {
                            this.O0 = optString;
                        }
                        this.P0 = c2.optString("acquirer_bank_country");
                        this.Q0 = c2.optJSONObject("gpay_parameters");
                    } catch (Exception e4) {
                        ug4.f(e4);
                    }
                }
                if (this.W0 || this.J0 != null) {
                    if (this.O0 != null || this.Q0 != null) {
                        s0(context);
                    }
                    j0(context);
                    this.U.addView(this.S, euh.o(-1, 50));
                    this.D0 = true;
                    V0(true, true);
                    this.r.setVisibility(0);
                    this.n.setEnabled(false);
                    this.n.getContentView().setVisibility(4);
                    nm.u(context, true);
                    bd8 bd8Var = new bd8(this, context);
                    this.x = bd8Var;
                    bd8Var.getSettings().setJavaScriptEnabled(true);
                    this.x.getSettings().setDomStorageEnabled(true);
                    this.x.getSettings().setSupportZoom(true);
                    this.x.getSettings().setBuiltInZoomControls(true);
                    this.x.getSettings().setDisplayZoomControls(false);
                    this.x.getSettings().setUseWideViewPort(true);
                    this.x.getSettings().setMixedContentMode(0);
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                    this.x.addJavascriptInterface(new PaymentFormActivity$TelegramWebviewProxy(this), "TelegramWebviewProxy");
                    this.x.setWebViewClient(new xc8(this, context, (byte) 1));
                    this.U.addView(this.x, euh.c(-2.0f, -1));
                    this.O[2] = new tma(context, (Object) null);
                    this.U.addView(this.O[2], euh.o(-1, -2));
                    tie tieVar2 = new tie(context, this.c1);
                    this.P = tieVar2;
                    ane.Q(tieVar2, yle.L0(true), ane.M(yle.X5), ane.M(yle.c6));
                    this.P.f(fj6.L0(2131746954), this.Y0, false);
                    this.U.addView(this.P, euh.o(-1, -2));
                    this.P.setOnClickListener(new kc8(this, (byte) 11));
                    this.Q[0] = new fje(context, this.c1);
                    ane.Z(this.Q[0], context, R.drawable.greydivider_bottom, yle.V6);
                    Y0();
                    this.U.addView(this.Q[0], euh.o(-1, -2));
                } else {
                    d0c d0cVar2 = this.G0.native_params;
                    if (d0cVar2 != null) {
                        try {
                            JSONObject c3 = j0i.c(d0cVar2.data);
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
                            ug4.f(e5);
                        }
                    }
                    if (this.o0 && ((!TextUtils.isEmpty(this.n0) && "stripe".equals(this.G0.native_provider)) || this.Q0 != null)) {
                        s0(context);
                    }
                    int i18 = 6;
                    this.f = new EditTextBoldCursor[6];
                    int i19 = 0;
                    while (i19 < i18) {
                        if (i19 == 0) {
                            this.M[0] = new bm5(context, this.c1);
                            ane.h(yle.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(fj6.L0(i17));
                            this.U.addView(this.M[0], euh.o(-1, -2));
                        } else if (i19 == 4) {
                            this.M[1] = new bm5(context, this.c1);
                            ane.h(yle.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(fj6.L0(2131746960));
                            this.U.addView(this.M[1], euh.o(-1, -2));
                        }
                        boolean z6 = (i19 == i16 || i19 == 5 || (i19 == 4 && !this.l0)) ? false : true;
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setClipChildren(false);
                        int i20 = yle.X5;
                        ane.h(i20, getResourceProvider(), frameLayout3);
                        this.U.addView(frameLayout3, euh.o(-1, 50));
                        this.f[i19] = new EditTextBoldCursor(context);
                        this.f[i19].setTag(Integer.valueOf(i19));
                        this.f[i19].setTextSize(1, 16.0f);
                        ane.D(this.f[i19], yle.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor5 = this.f[i19];
                        int i21 = yle.A6;
                        ane.X(editTextBoldCursor5, i21, getResourceProvider());
                        this.f[i19].setBackgroundDrawable(null);
                        ane.v(this.f[i19], i21, getResourceProvider());
                        this.f[i19].setCursorSize(nm.M(20.0f));
                        this.f[i19].setCursorWidth(1.5f);
                        if (i19 == 3) {
                            this.f[i19].setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
                            this.f[i19].setInputType(ex7.N1);
                            this.f[i19].setTypeface(Typeface.DEFAULT);
                            this.f[i19].setTransformationMethod(PasswordTransformationMethod.getInstance());
                        } else if (i19 == 0) {
                            this.f[i19].setInputType(3);
                        } else if (i19 == 4) {
                            final byte b19 = 1;
                            this.f[i19].setOnTouchListener(new View.OnTouchListener(this) { // from class: lc8
                                public final /* synthetic */ m b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnTouchListener
                                public final boolean onTouch(View view, MotionEvent motionEvent) {
                                    byte b132 = b19;
                                    m mVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (mVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    h03 h03Var = new h03(null, false);
                                                    h03Var.n = true;
                                                    h03Var.r = new mc8(mVar, (byte) 4);
                                                    mVar.presentFragment(h03Var);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                        default:
                                            if (mVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    h03 h03Var2 = new h03(null, false);
                                                    h03Var2.n = true;
                                                    h03Var2.r = new mc8(mVar, (byte) 2);
                                                    mVar.presentFragment(h03Var2);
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
                            this.f[i19].setInputType(0);
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr6 = this.f;
                            if (i19 == 1) {
                                editTextBoldCursorArr6[i19].setInputType(16386);
                            } else if (i19 == 2) {
                                editTextBoldCursorArr6[i19].setInputType(4097);
                            } else {
                                editTextBoldCursorArr6[i19].setInputType(16385);
                            }
                        }
                        this.f[i19].setImeOptions(268435461);
                        if (i19 == 0) {
                            this.f[i19].setHint(fj6.L0(2131746955));
                        } else if (i19 == 1) {
                            this.f[i19].setHint(fj6.L0(2131746958));
                        } else if (i19 == 2) {
                            this.f[i19].setHint(fj6.L0(2131746956));
                        } else if (i19 == 3) {
                            this.f[i19].setHint(fj6.L0(2131746959));
                        } else if (i19 == 4) {
                            this.f[i19].setHint(fj6.L0(2131746909));
                        } else if (i19 == 5) {
                            this.f[i19].setHint(fj6.L0(2131746899));
                        }
                        if (i19 == 0) {
                            this.f[i19].addTextChangedListener(new cd8(this));
                        } else if (i19 == 1) {
                            this.f[i19].addTextChangedListener(new dd8(this));
                        }
                        int i22 = i17;
                        this.f[i19].setPadding(0, 0, 0, nm.M(6.0f));
                        this.f[i19].setGravity(fj6.a0 ? 5 : 3);
                        frameLayout3.addView(this.f[i19], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b20 = 4;
                        this.f[i19].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jc8
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i142, KeyEvent keyEvent) {
                                byte b132 = b20;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i142 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i142 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i142 != 6) {
                                            if (i142 == 5) {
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
                                        if (i142 == 5) {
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
                                        } else if (i142 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i142 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i153 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i153 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i153 == 4 ? intValue3 + 2 : i153;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i142 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i19 == 3) {
                            this.O[0] = new tma(context, (Object) null);
                            this.U.addView(this.O[0], euh.o(-1, -2));
                        } else if (i19 == 5) {
                            this.O[2] = new tma(context, (Object) null);
                            this.U.addView(this.O[2], euh.o(-1, -2));
                            tie tieVar3 = new tie(context, this.c1);
                            this.P = tieVar3;
                            ane.Q(tieVar3, yle.L0(true), ane.M(i20), ane.M(yle.c6));
                            this.P.f(fj6.L0(2131746954), this.Y0, false);
                            this.U.addView(this.P, euh.o(-1, -2));
                            this.P.setOnClickListener(new kc8(this, b18));
                            this.Q[0] = new fje(context, this.c1);
                            ane.Z(this.Q[0], context, R.drawable.greydivider_bottom, yle.V6);
                            Y0();
                            this.U.addView(this.Q[0], euh.o(-1, -2));
                        } else if (i19 == 0) {
                            j0(context);
                            frameLayout3.addView(this.S, euh.d(-2, -2.0f, (fj6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 4.0f, 0.0f));
                        }
                        if (z6) {
                            h82 h82Var2 = new h82(context, (byte) 18);
                            ane.h(i20, getResourceProvider(), h82Var2);
                            this.N.add(h82Var2);
                            frameLayout3.addView(h82Var2, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        if ((i19 == 4 && !this.k0) || ((i19 == 5 && !this.l0) || (i19 == 2 && !this.m0))) {
                            frameLayout3.setVisibility(8);
                        }
                        i19++;
                        i17 = i22;
                        i18 = 6;
                        i16 = 3;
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
                ArrayList<qrc> arrayList = this.I0.shipping_options;
                int size = arrayList == null ? 0 : arrayList.size();
                this.h = new pc9[size];
                int i23 = 0;
                while (i23 < size) {
                    qrc qrcVar = this.I0.shipping_options.get(i23);
                    this.h[i23] = new pc9(context);
                    this.h[i23].setTag(Integer.valueOf(i23));
                    ane.Q(this.h[i23], yle.L0(true), ane.M(yle.X5), ane.M(yle.c6));
                    this.h[i23].c(zt6.o(p0(qrcVar.prices), " - ", qrcVar.title), i23 == 0, i23 != size + (-1));
                    this.h[i23].setOnClickListener(new kc8(this, (byte) 13));
                    this.U.addView(this.h[i23]);
                    i23++;
                }
                this.Q[0] = new fje(context, this.c1);
                ane.Z(this.Q[0], context, R.drawable.greydivider_bottom, yle.V6);
                this.U.addView(this.Q[0], euh.o(-1, -2));
            } else {
                int i24 = ex7.M1;
                if (b10 == 3) {
                    this.f = new EditTextBoldCursor[2];
                    int i25 = 0;
                    for (int i26 = 2; i25 < i26; i26 = 2) {
                        if (i25 == 0) {
                            z = false;
                            this.M[0] = new bm5(context, this.c1);
                            ane.h(yle.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(fj6.L0(2131746951));
                            this.U.addView(this.M[0], euh.o(-1, -2));
                        } else {
                            z = false;
                        }
                        FrameLayout frameLayout4 = new FrameLayout(context);
                        frameLayout4.setClipChildren(z);
                        this.U.addView(frameLayout4, euh.o(-1, 50));
                        int i27 = yle.X5;
                        ane.h(i27, getResourceProvider(), frameLayout4);
                        boolean z8 = i25 != 1;
                        if (z8) {
                            if (i25 != 7 || this.G0.invoice.phone_requested) {
                                if (i25 == 6) {
                                    lcc lccVar8 = this.G0.invoice;
                                    if (!lccVar8.phone_requested) {
                                    }
                                }
                            }
                            z8 = false;
                        }
                        if (z8) {
                            h82 h82Var3 = new h82(context, (byte) 15);
                            ane.h(i27, getResourceProvider(), h82Var3);
                            this.N.add(h82Var3);
                            frameLayout4.addView(h82Var3, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        this.f[i25] = new EditTextBoldCursor(context);
                        this.f[i25].setTag(Integer.valueOf(i25));
                        this.f[i25].setTextSize(1, 16.0f);
                        ane.D(this.f[i25], yle.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor6 = this.f[i25];
                        int i28 = yle.A6;
                        ane.X(editTextBoldCursor6, i28, getResourceProvider());
                        this.f[i25].setBackgroundDrawable(null);
                        ane.v(this.f[i25], i28, getResourceProvider());
                        this.f[i25].setCursorSize(nm.M(20.0f));
                        this.f[i25].setCursorWidth(1.5f);
                        EditTextBoldCursor[] editTextBoldCursorArr8 = this.f;
                        if (i25 == 0) {
                            editTextBoldCursorArr8[i25].setOnTouchListener(new r52((byte) 12));
                            this.f[i25].setInputType(0);
                        } else {
                            editTextBoldCursorArr8[i25].setInputType(ex7.M1);
                            this.f[i25].setTypeface(Typeface.DEFAULT);
                        }
                        this.f[i25].setImeOptions(268435462);
                        if (i25 == 0) {
                            EditTextBoldCursor editTextBoldCursor7 = this.f[i25];
                            tkc tkcVar = this.C0;
                            editTextBoldCursor7.setText(tkcVar == null ? "" : tkcVar.title);
                        } else if (i25 == 1) {
                            this.f[i25].setHint(fj6.L0(2131748332));
                            this.f[i25].requestFocus();
                        }
                        this.f[i25].setPadding(0, 0, 0, nm.M(6.0f));
                        this.f[i25].setGravity(fj6.a0 ? 5 : 3);
                        frameLayout4.addView(this.f[i25], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b21 = 0;
                        this.f[i25].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jc8
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i142, KeyEvent keyEvent) {
                                byte b132 = b21;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i142 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i142 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i142 != 6) {
                                            if (i142 == 5) {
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
                                        if (i142 == 5) {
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
                                        } else if (i142 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i142 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i153 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i153 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i153 == 4 ? intValue3 + 2 : i153;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i142 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i25 == 1) {
                            this.Q[0] = new fje(context, this.c1);
                            fje fjeVar2 = this.Q[0];
                            tkc tkcVar2 = this.C0;
                            fjeVar2.setText(fj6.Y(2131746938, "PaymentConfirmationMessage", tkcVar2 == null ? "" : tkcVar2.title));
                            fje fjeVar3 = this.Q[0];
                            int i29 = yle.V6;
                            ane.Z(fjeVar3, context, R.drawable.greydivider, i29);
                            this.U.addView(this.Q[0], euh.o(-1, -2));
                            this.R[0] = new nke(context, this.c1);
                            ane.Q(this.R[0], yle.L0(true), ane.M(i27), ane.M(yle.c6));
                            this.R[0].b(fj6.L0(2131746937), false);
                            this.U.addView(this.R[0], euh.o(-1, -2));
                            this.R[0].setOnClickListener(new kc8(this, b21));
                            this.Q[1] = new fje(context, this.c1);
                            ane.Z(this.Q[1], context, R.drawable.greydivider_bottom, i29);
                            this.U.addView(this.Q[1], euh.o(-1, -2));
                        }
                        i25++;
                    }
                } else if (b10 == 4 || b10 == 5) {
                    hd8 hd8Var = new hd8(context);
                    this.b0 = hd8Var;
                    ane.h(yle.X5, getResourceProvider(), hd8Var);
                    dc7 dc7Var = this.R0;
                    if (dc7Var != null) {
                        this.b0.b((TLRPC.TL_messageMediaInvoice) dc7Var.k.media, this.t0);
                    } else {
                        whd whdVar = this.H0;
                        if (whdVar != null) {
                            this.b0.c(whdVar, this.t0);
                        } else if (this.S0 != null || this.f1 != null) {
                            hd8 hd8Var2 = this.b0;
                            shd shdVar3 = this.G0;
                            hd8Var2.a(shdVar3.title, shdVar3.description, shdVar3.photo, this.t0, shdVar3);
                        }
                    }
                    this.U.addView(this.b0, euh.o(-1, -2));
                    this.O[0] = new tma(context, (Object) null);
                    this.U.addView(this.O[0], euh.o(-1, -2));
                    ArrayList arrayList2 = new ArrayList(this.G0.invoice.prices);
                    this.x0 = arrayList2;
                    qrc qrcVar2 = this.K0;
                    if (qrcVar2 != null) {
                        arrayList2.addAll(qrcVar2.prices);
                    }
                    this.V0 = new String[1];
                    for (int i30 = 0; i30 < this.x0.size(); i30++) {
                        ddc ddcVar = (ddc) this.x0.get(i30);
                        rje rjeVar = new rje(context);
                        ane.h(yle.X5, getResourceProvider(), rjeVar);
                        rjeVar.a(ddcVar.label, fj6.D0().p(ddcVar.amount, this.G0.invoice.currency), false);
                        this.U.addView(rjeVar);
                    }
                    if (this.y0 == 5 && this.L0 != null) {
                        rje rjeVar2 = new rje(context);
                        ane.h(yle.X5, getResourceProvider(), rjeVar2);
                        rjeVar2.a(fj6.L0(2131746889), fj6.D0().p(this.L0.longValue(), this.G0.invoice.currency), false);
                        this.U.addView(rjeVar2);
                    }
                    rje rjeVar3 = new rje(context);
                    this.V = rjeVar3;
                    int i31 = yle.X5;
                    ane.h(i31, getResourceProvider(), rjeVar3);
                    this.V0[0] = p0(this.x0);
                    this.V.a(fj6.L0(2131746885), this.V0[0], true);
                    float f = 14.0f;
                    if (this.y0 != 4 || (this.G0.invoice.flags & 256) == 0) {
                        str = "";
                    } else {
                        FrameLayout frameLayout5 = new FrameLayout(context);
                        frameLayout5.setClipChildren(false);
                        ane.h(i31, getResourceProvider(), frameLayout5);
                        this.U.addView(frameLayout5, euh.o(-1, this.G0.invoice.suggested_tip_amounts.isEmpty() ? 40 : 78));
                        frameLayout5.setOnClickListener(new kc8(this, (byte) 1));
                        rje rjeVar4 = new rje(context);
                        ane.h(i31, getResourceProvider(), rjeVar4);
                        rjeVar4.a(fj6.L0(2131746888), "", false);
                        frameLayout5.addView(rjeVar4);
                        this.f = new EditTextBoldCursor[]{new EditTextBoldCursor(context)};
                        this.f[0].setTag(0);
                        this.f[0].setTextSize(1, 16.0f);
                        EditTextBoldCursor editTextBoldCursor8 = this.f[0];
                        int i32 = yle.t6;
                        ane.D(editTextBoldCursor8, i32, getResourceProvider());
                        ane.X(this.f[0], i32, getResourceProvider());
                        this.f[0].setBackgroundDrawable(null);
                        ane.v(this.f[0], yle.A6, getResourceProvider());
                        this.f[0].setCursorSize(nm.M(20.0f));
                        this.f[0].setCursorWidth(1.5f);
                        this.f[0].setInputType(3);
                        this.f[0].setImeOptions(268435462);
                        str = "";
                        this.f[0].setHint(fj6.D0().p(0L, this.G0.invoice.currency));
                        this.f[0].setPadding(0, 0, 0, nm.M(6.0f));
                        this.f[0].setGravity(fj6.a0 ? 3 : 5);
                        frameLayout5.addView(this.f[0], euh.d(-1, -2.0f, 51, 21.0f, 9.0f, 21.0f, 1.0f));
                        this.f[0].addTextChangedListener(new rc8(this));
                        this.f[0].setOnEditorActionListener(new xi((byte) 4));
                        this.f[0].requestFocus();
                        if (this.G0.invoice.suggested_tip_amounts.isEmpty()) {
                            r13 = 0;
                            i = 8;
                            this.U.addView(this.V);
                            this.O[2] = new tma(context, (Object) null);
                            ane.Z(this.O[2], context, R.drawable.greydivider_bottom, yle.V6);
                            this.U.addView(this.O[2], euh.o(-1, -2));
                            this.c0[r13] = new tc8(context);
                            ane.Q(this.c0[r13], yle.L0(true), ane.M(yle.X5), ane.M(yle.c6));
                            aje ajeVar = this.c0[r13];
                            String str10 = this.B0;
                            ajeVar.b(R.drawable.msg_payment_card, (str10 != null || str10.length() <= 1) ? this.B0 : this.B0.substring(r13, 1).toUpperCase() + this.B0.substring(1), fj6.L0(2131746946), true);
                            i2 = ((!this.Z0 || this.a1) && ((str2 = this.B0) == null || str2.length() <= 1)) ? i : r13;
                            this.c0[r13].setVisibility(i2);
                            this.U.addView(this.c0[r13]);
                            if (this.y0 == 4) {
                                this.c0[r13].setOnClickListener(new kc8(this, (byte) 2));
                            }
                            k2dVar = null;
                            for (i3 = r13; i3 < this.G0.users.size(); i3++) {
                                k2d k2dVar3 = this.G0.users.get(i3);
                                if (k2dVar3.id == this.G0.provider_id) {
                                    k2dVar = k2dVar3;
                                }
                            }
                            char c4 = 1;
                            this.c0[1] = new aje(context);
                            aje ajeVar2 = this.c0[1];
                            qw9 L0 = yle.L0(true);
                            int i33 = yle.X5;
                            wme M = ane.M(i33);
                            int i34 = yle.c6;
                            ane.Q(ajeVar2, L0, M, ane.M(i34));
                            if (k2dVar == null) {
                                aje ajeVar3 = this.c0[1];
                                str3 = jx2.o(k2dVar.first_name, k2dVar.last_name);
                                String L02 = fj6.L0(2131746941);
                                eae eaeVar2 = this.M0;
                                ajeVar3.b(R.drawable.msg_payment_provider, str3, L02, ((eaeVar2 == null || (eaeVar2.info.shipping_address == null && this.K0 == null)) && ((skcVar2 = this.G0.saved_info) == null || skcVar2.shipping_address == null)) ? r13 : true);
                                c4 = 1;
                                this.U.addView(this.c0[1]);
                            } else {
                                str3 = str;
                            }
                            this.c0[c4].setVisibility(k2dVar == null ? i2 : i);
                            eaeVar = this.M0;
                            if (eaeVar != null) {
                                if (this.Z0) {
                                    shd shdVar4 = this.G0;
                                    if (shdVar4 != null) {
                                        skcVar = shdVar4.saved_info;
                                    }
                                }
                                if (this.y0 == 4) {
                                    this.J = !this.Z0;
                                    if (this.f1 instanceof q7c) {
                                        this.J = true;
                                    }
                                    this.a0 = new ed8(this, context);
                                    View view = new View(context);
                                    ane.R(view, yle.d0(getThemedColor(i34), 2, -1), null, ane.M(i34), this.c1);
                                    this.a0.addView(view, euh.c(-1.0f, -1));
                                    frameLayout2.addView(this.a0, euh.e(-1, 48, 80));
                                    this.a0.setOnClickListener(new wy5(this, str3, (byte) 19));
                                    TextView textView2 = new TextView(context);
                                    this.Y = textView2;
                                    int i35 = yle.Oi;
                                    ane.X(textView2, i35, getResourceProvider());
                                    TextView textView3 = this.Y;
                                    Object[] objArr = new Object[1];
                                    objArr[r13] = this.V0[r13];
                                    textView3.setText(fj6.Z(2131746943, objArr));
                                    this.Y.setTextSize(1, 14.0f);
                                    this.Y.setGravity(17);
                                    this.Y.setTypeface(nm.o());
                                    this.a0.addView(this.Y, euh.c(-1.0f, -1));
                                    ty2 ty2Var2 = new ty2(context, r13);
                                    this.s = ty2Var2;
                                    ty2Var2.setVisibility(4);
                                    int themedColor = getThemedColor(i35);
                                    this.s.a(805306367 & themedColor, themedColor);
                                    this.a0.addView(this.s, euh.c(-1.0f, -1));
                                    this.a0.a(this.J, r13);
                                    this.Y.setAlpha(!this.J ? 0.8f : 1.0f);
                                    this.n.setEnabled(r13);
                                    this.n.getContentView().setVisibility(4);
                                    nm.u(context, true);
                                    try {
                                        wc8 wc8Var = new wc8(context);
                                        this.x = wc8Var;
                                        wc8Var.setBackgroundColor(-1);
                                        this.x.getSettings().setJavaScriptEnabled(true);
                                        this.x.getSettings().setDomStorageEnabled(true);
                                        this.x.getSettings().setSupportZoom(true);
                                        this.x.getSettings().setBuiltInZoomControls(true);
                                        this.x.getSettings().setDisplayZoomControls(r13);
                                        this.x.getSettings().setUseWideViewPort(true);
                                        this.x.getSettings().setMixedContentMode(r13);
                                        CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                                        this.x.setWebViewClient(new xc8(this, context, r13));
                                    } catch (Exception e6) {
                                        ug4.f(e6);
                                    }
                                    this.Z = null;
                                    if (this.G0.invoice.terms_url != null) {
                                        bg9 bg9Var = new bg9(context, getResourceProvider());
                                        this.Z = bg9Var;
                                        bg9Var.setChecked(this.J);
                                        if (TextUtils.isEmpty(this.t0)) {
                                            ?? L03 = fj6.L0(2131746948);
                                            ?? spannableStringBuilder = new SpannableStringBuilder(L03);
                                            int indexOf = L03.indexOf(42);
                                            int lastIndexOf = L03.lastIndexOf(42);
                                            charSequence = spannableStringBuilder;
                                            charSequence = spannableStringBuilder;
                                            if (indexOf != -1 && lastIndexOf != -1) {
                                                ?? spannableString = new SpannableString(L03.substring(indexOf + 1, lastIndexOf));
                                                spannableString.setSpan(new z6f(this.G0.invoice.terms_url), r13, spannableString.length(), 33);
                                                int i36 = lastIndexOf + 1;
                                                spannableStringBuilder.replace(indexOf, i36, spannableString);
                                                L03.substring(r13, indexOf);
                                                spannableString.toString();
                                                L03.substring(i36);
                                                charSequence = spannableStringBuilder;
                                            }
                                        } else {
                                            ?? L04 = fj6.L0(2131746949);
                                            ?? spannableStringBuilder2 = new SpannableStringBuilder(L04);
                                            int indexOf2 = L04.indexOf(42);
                                            int lastIndexOf2 = L04.lastIndexOf(42);
                                            String str11 = L04;
                                            str11 = L04;
                                            if (indexOf2 != -1 && lastIndexOf2 != -1) {
                                                ?? spannableString2 = new SpannableString(L04.substring(indexOf2 + 1, lastIndexOf2));
                                                spannableString2.setSpan(new z6f(this.G0.invoice.terms_url), r13, spannableString2.length(), 33);
                                                int i37 = lastIndexOf2 + 1;
                                                spannableStringBuilder2.replace(indexOf2, i37, spannableString2);
                                                str11 = L04.substring(r13, indexOf2) + spannableString2 + L04.substring(i37);
                                            }
                                            int indexOf3 = str11.indexOf("%1$s");
                                            charSequence = spannableStringBuilder2;
                                            if (indexOf3 != -1) {
                                                spannableStringBuilder2.replace(indexOf3, indexOf3 + 4, this.t0);
                                                spannableStringBuilder2.setSpan(new s6f(nm.o()), indexOf3, this.t0.length() + indexOf3, 33);
                                                charSequence = spannableStringBuilder2;
                                            }
                                        }
                                        this.Z.setText(charSequence);
                                        bg9 bg9Var2 = this.Z;
                                        int i38 = yle.X5;
                                        int themedColor2 = getThemedColor(i38);
                                        int i39 = yle.c6;
                                        ane.R(bg9Var2, yle.e0(themedColor2, getThemedColor(i39)), ane.M(i38), ane.M(i39), getResourceProvider());
                                        this.Z.setOnClickListener(new kc8(this, (byte) 7));
                                        frameLayout2.addView(this.Z, euh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 48.0f));
                                    }
                                    WebView webView = this.x;
                                    if (webView != null) {
                                        frameLayout2.addView(webView, euh.c(-1.0f, -1));
                                        this.x.setVisibility(i);
                                    }
                                }
                                this.O[1] = new tma(context, (Object) null);
                                ane.Z(this.O[1], context, R.drawable.greydivider_bottom, yle.V6);
                                if (i2 == 0 && this.y0 == 4 && this.M0 == null && ((shdVar = this.G0) == null || shdVar.saved_info == null)) {
                                    c = 1;
                                    this.O[1].setVisibility(i2);
                                } else {
                                    c = 1;
                                }
                                this.U.addView(this.O[c], euh.o(-1, -2));
                            } else {
                                skcVar = eaeVar.info;
                            }
                            this.c0[2] = new aje(context);
                            this.c0[2].setVisibility(i);
                            this.U.addView(this.c0[2]);
                            if (skcVar.shipping_address == null) {
                                this.c0[2].setVisibility(r13);
                                byte b22 = this.y0;
                                aje[] ajeVarArr = this.c0;
                                if (b22 == 4) {
                                    ane.Q(ajeVarArr[2], yle.L0(true), ane.M(i33), ane.M(i34));
                                    b = 3;
                                    this.c0[2].setOnClickListener(new kc8(this, b));
                                } else {
                                    b = 3;
                                    ane.h(i33, getResourceProvider(), ajeVarArr[2]);
                                }
                            } else {
                                b = 3;
                            }
                            this.c0[b] = new aje(context);
                            this.c0[b].setVisibility(i);
                            this.U.addView(this.c0[b]);
                            if (skcVar.name == null) {
                                this.c0[b].setVisibility(r13);
                                byte b23 = this.y0;
                                aje[] ajeVarArr2 = this.c0;
                                b2 = 4;
                                if (b23 == 4) {
                                    ane.Q(ajeVarArr2[b], yle.L0(true), ane.M(i33), ane.M(i34));
                                    this.c0[b].setOnClickListener(new kc8(this, b2));
                                } else {
                                    ane.h(i33, getResourceProvider(), ajeVarArr2[b]);
                                }
                            } else {
                                b2 = 4;
                            }
                            this.c0[b2] = new aje(context);
                            this.c0[b2].setVisibility(i);
                            this.U.addView(this.c0[b2]);
                            if (skcVar.phone == null) {
                                this.c0[b2].setVisibility(r13);
                                byte b24 = this.y0;
                                aje[] ajeVarArr3 = this.c0;
                                if (b24 == b2) {
                                    ane.Q(ajeVarArr3[b2], yle.L0(true), ane.M(i33), ane.M(i34));
                                    b3 = 5;
                                    this.c0[b2].setOnClickListener(new kc8(this, b3));
                                } else {
                                    b3 = 5;
                                    ane.h(i33, getResourceProvider(), ajeVarArr3[b2]);
                                }
                            } else {
                                b3 = 5;
                            }
                            this.c0[b3] = new aje(context);
                            this.c0[b3].setVisibility(i);
                            this.U.addView(this.c0[b3]);
                            if (skcVar.email != null) {
                                this.c0[b3].setVisibility(r13);
                                byte b25 = this.y0;
                                aje[] ajeVarArr4 = this.c0;
                                if (b25 == 4) {
                                    ane.Q(ajeVarArr4[b3], yle.L0(true), ane.M(i33), ane.M(i34));
                                    this.c0[b3].setOnClickListener(new kc8(this, (byte) 6));
                                } else {
                                    ane.h(i33, getResourceProvider(), ajeVarArr4[b3]);
                                }
                            }
                            if (this.K0 != null) {
                                this.c0[6] = new aje(context);
                                ane.h(i33, getResourceProvider(), this.c0[6]);
                                this.c0[6].b(R.drawable.msg_payment_delivery, this.K0.title, fj6.L0(2131746940), r13);
                                this.U.addView(this.c0[6]);
                            }
                            P0(skcVar);
                            if (this.y0 == 4) {
                            }
                            this.O[1] = new tma(context, (Object) null);
                            ane.Z(this.O[1], context, R.drawable.greydivider_bottom, yle.V6);
                            if (i2 == 0) {
                            }
                            c = 1;
                            this.U.addView(this.O[c], euh.o(-1, -2));
                        } else {
                            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                            horizontalScrollView.setHorizontalScrollBarEnabled(false);
                            horizontalScrollView.setVerticalScrollBarEnabled(false);
                            horizontalScrollView.setClipToPadding(false);
                            horizontalScrollView.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                            horizontalScrollView.setFillViewport(true);
                            frameLayout5.addView(horizontalScrollView, euh.d(-1, 30.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[1];
                            int size2 = this.G0.invoice.suggested_tip_amounts.size();
                            sc8 sc8Var = new sc8(context, size2, iArr, iArr2);
                            this.w0 = sc8Var;
                            sc8Var.setOrientation(0);
                            horizontalScrollView.addView(this.w0, euh.x(-1, 30, 51));
                            int themedColor3 = getThemedColor(yle.Ni);
                            int i40 = 0;
                            while (i40 < size2) {
                                boolean z9 = fj6.a0;
                                shd shdVar5 = this.G0;
                                long longValue = z9 ? shdVar5.invoice.suggested_tip_amounts.get((size2 - i40) - 1).longValue() : shdVar5.invoice.suggested_tip_amounts.get(i40).longValue();
                                String p = fj6.D0().p(longValue, this.G0.invoice.currency);
                                TextView k = y69.k(context, 1, f);
                                k.setTypeface(nm.o());
                                k.setLines(1);
                                k.setTag(Long.valueOf(longValue));
                                k.setMaxLines(1);
                                k.setText(p);
                                k.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
                                ane.X(k, yle.T8, getResourceProvider());
                                k.setBackground(yle.Z(nm.M(15.0f), themedColor3 & 536870911));
                                k.setSingleLine(true);
                                k.setGravity(17);
                                this.w0.addView(k, euh.t(-2, -1, 19, 0, 0, i40 != size2 + (-1) ? 9 : 0, 0));
                                k.setOnClickListener(new uh(this, k, longValue, (byte) 5));
                                int M2 = nm.M(30.0f) + ((int) Math.ceil(k.getPaint().measureText(p)));
                                k.setTag(R.id.width_tag, Integer.valueOf(M2));
                                iArr[0] = Math.max(iArr[0], M2);
                                iArr2[0] = iArr2[0] + M2;
                                i40++;
                                f = 14.0f;
                            }
                        }
                    }
                    i = 8;
                    r13 = 0;
                    this.U.addView(this.V);
                    this.O[2] = new tma(context, (Object) null);
                    ane.Z(this.O[2], context, R.drawable.greydivider_bottom, yle.V6);
                    this.U.addView(this.O[2], euh.o(-1, -2));
                    this.c0[r13] = new tc8(context);
                    ane.Q(this.c0[r13], yle.L0(true), ane.M(yle.X5), ane.M(yle.c6));
                    aje ajeVar4 = this.c0[r13];
                    String str102 = this.B0;
                    if (str102 != null) {
                    }
                    ajeVar4.b(R.drawable.msg_payment_card, (str102 != null || str102.length() <= 1) ? this.B0 : this.B0.substring(r13, 1).toUpperCase() + this.B0.substring(1), fj6.L0(2131746946), true);
                    if (this.Z0) {
                    }
                    this.c0[r13].setVisibility(i2);
                    this.U.addView(this.c0[r13]);
                    if (this.y0 == 4) {
                    }
                    k2dVar = null;
                    while (i3 < this.G0.users.size()) {
                    }
                    char c42 = 1;
                    this.c0[1] = new aje(context);
                    aje ajeVar22 = this.c0[1];
                    qw9 L05 = yle.L0(true);
                    int i332 = yle.X5;
                    wme M3 = ane.M(i332);
                    int i342 = yle.c6;
                    ane.Q(ajeVar22, L05, M3, ane.M(i342));
                    if (k2dVar == null) {
                    }
                    this.c0[c42].setVisibility(k2dVar == null ? i2 : i);
                    eaeVar = this.M0;
                    if (eaeVar != null) {
                    }
                    this.c0[2] = new aje(context);
                    this.c0[2].setVisibility(i);
                    this.U.addView(this.c0[2]);
                    if (skcVar.shipping_address == null) {
                    }
                    this.c0[b] = new aje(context);
                    this.c0[b].setVisibility(i);
                    this.U.addView(this.c0[b]);
                    if (skcVar.name == null) {
                    }
                    this.c0[b2] = new aje(context);
                    this.c0[b2].setVisibility(i);
                    this.U.addView(this.c0[b2]);
                    if (skcVar.phone == null) {
                    }
                    this.c0[b3] = new aje(context);
                    this.c0[b3].setVisibility(i);
                    this.U.addView(this.c0[b3]);
                    if (skcVar.email != null) {
                    }
                    if (this.K0 != null) {
                    }
                    P0(skcVar);
                    if (this.y0 == 4) {
                    }
                    this.O[1] = new tma(context, (Object) null);
                    ane.Z(this.O[1], context, R.drawable.greydivider_bottom, yle.V6);
                    if (i2 == 0) {
                    }
                    c = 1;
                    this.U.addView(this.O[c], euh.o(-1, -2));
                } else if (b10 == 6) {
                    cy3 cy3Var = new cy3(context);
                    this.W = cy3Var;
                    cy3Var.a(fj6.L0(2131746979));
                    cy3 cy3Var2 = this.W;
                    int i41 = yle.X5;
                    ane.h(i41, getResourceProvider(), cy3Var2);
                    EditTextBoldCursor textView4 = this.W.getTextView();
                    textView4.setInputType(3);
                    textView4.setImeOptions(6);
                    final byte b26 = 1;
                    textView4.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jc8
                        public final /* synthetic */ m b;

                        {
                            this.b = this;
                        }

                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView22, int i142, KeyEvent keyEvent) {
                            byte b132 = b26;
                            m mVar = this.b;
                            switch (b132) {
                                case 0:
                                    if (i142 == 6) {
                                        mVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (i142 == 6) {
                                        mVar.O0(false);
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (i142 != 6) {
                                        if (i142 == 5) {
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
                                    if (i142 == 5) {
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
                                    } else if (i142 == 6) {
                                        mVar.n.performClick();
                                    }
                                    break;
                                default:
                                    if (i142 == 5) {
                                        int intValue3 = ((Integer) textView22.getTag()).intValue();
                                        while (true) {
                                            int i153 = intValue3 + 1;
                                            EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                            if (i153 < editTextBoldCursorArr52.length) {
                                                intValue3 = i153 == 4 ? intValue3 + 2 : i153;
                                                if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                    mVar.f[intValue3].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i142 == 6) {
                                        mVar.n.performClick();
                                    }
                                    break;
                            }
                            return true;
                        }
                    });
                    textView4.addTextChangedListener(new yc8(this, (byte) 0));
                    this.U.addView(this.W, euh.o(-1, -2));
                    this.Q[2] = new fje(context, this.c1);
                    ane.Z(this.Q[2], context, R.drawable.greydivider, yle.V6);
                    this.U.addView(this.Q[2], euh.o(-1, -2));
                    this.R[1] = new nke(context, this.c1);
                    nke nkeVar = this.R[1];
                    qw9 L06 = yle.L0(true);
                    wme M4 = ane.M(i41);
                    int i42 = yle.c6;
                    ane.Q(nkeVar, L06, M4, ane.M(i42));
                    nke nkeVar2 = this.R[1];
                    int i43 = yle.A6;
                    nkeVar2.setTag(Integer.valueOf(i43));
                    ane.X(this.R[1].getTextView(), i43, getResourceProvider());
                    this.R[1].b(fj6.L0(2131745649), true);
                    this.U.addView(this.R[1], euh.o(-1, -2));
                    this.R[1].setOnClickListener(new kc8(this, (byte) 8));
                    this.R[0] = new nke(context, this.c1);
                    ane.Q(this.R[0], yle.L0(true), ane.M(i41), ane.M(i42));
                    nke nkeVar3 = this.R[0];
                    int i44 = yle.j7;
                    nkeVar3.setTag(Integer.valueOf(i44));
                    ane.X(this.R[0].getTextView(), i44, getResourceProvider());
                    this.R[0].b(fj6.L0(2131754944), false);
                    this.U.addView(this.R[0], euh.o(-1, -2));
                    this.R[0].setOnClickListener(new kc8(this, b11));
                    this.f = new EditTextBoldCursor[3];
                    int i45 = 0;
                    for (int i46 = 3; i45 < i46; i46 = 3) {
                        if (i45 == 0) {
                            this.M[0] = new bm5(context, this.c1);
                            ane.h(yle.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(fj6.L0(2131746918));
                            this.U.addView(this.M[0], euh.o(-1, -2));
                        } else if (i45 == 2) {
                            this.M[1] = new bm5(context, this.c1);
                            ane.h(yle.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(fj6.L0(2131746922));
                            this.U.addView(this.M[1], euh.o(-1, -2));
                        }
                        FrameLayout frameLayout6 = new FrameLayout(context);
                        frameLayout6.setClipChildren(false);
                        this.U.addView(frameLayout6, euh.o(-1, 50));
                        int i47 = yle.X5;
                        ane.h(i47, getResourceProvider(), frameLayout6);
                        if (i45 == 0) {
                            h82 h82Var4 = new h82(context, b17);
                            ane.h(i47, getResourceProvider(), h82Var4);
                            this.N.add(h82Var4);
                            frameLayout6.addView(h82Var4, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        this.f[i45] = new EditTextBoldCursor(context);
                        this.f[i45].setTag(Integer.valueOf(i45));
                        this.f[i45].setTextSize(1, 16.0f);
                        ane.D(this.f[i45], yle.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor9 = this.f[i45];
                        int i48 = yle.A6;
                        ane.X(editTextBoldCursor9, i48, getResourceProvider());
                        this.f[i45].setBackgroundDrawable(null);
                        ane.v(this.f[i45], i48, getResourceProvider());
                        this.f[i45].setCursorSize(nm.M(20.0f));
                        this.f[i45].setCursorWidth(1.5f);
                        if (i45 == 0 || i45 == 1) {
                            this.f[i45].setInputType(i24);
                            this.f[i45].setTypeface(Typeface.DEFAULT);
                            this.f[i45].setImeOptions(268435461);
                        } else {
                            this.f[i45].setInputType(33);
                            this.f[i45].setImeOptions(268435462);
                        }
                        if (i45 == 0) {
                            this.f[i45].setHint(fj6.L0(2131746921));
                            this.f[i45].requestFocus();
                        } else if (i45 == 1) {
                            this.f[i45].setHint(fj6.L0(2131746919));
                        } else if (i45 == 2) {
                            this.f[i45].setHint(fj6.L0(2131746924));
                        }
                        this.f[i45].setPadding(0, 0, 0, nm.M(6.0f));
                        this.f[i45].setGravity(fj6.a0 ? 5 : 3);
                        frameLayout6.addView(this.f[i45], euh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b27 = 2;
                        this.f[i45].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: jc8
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView22, int i142, KeyEvent keyEvent) {
                                byte b132 = b27;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i142 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i142 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i142 != 6) {
                                            if (i142 == 5) {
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
                                        if (i142 == 5) {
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
                                        } else if (i142 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i142 == 5) {
                                            int intValue3 = ((Integer) textView22.getTag()).intValue();
                                            while (true) {
                                                int i153 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i153 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i153 == 4 ? intValue3 + 2 : i153;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i142 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i45 == 1) {
                            this.Q[0] = new fje(context, this.c1);
                            this.Q[0].setText(fj6.L0(2131746920));
                            ane.Z(this.Q[0], context, R.drawable.greydivider, yle.V6);
                            this.U.addView(this.Q[0], euh.o(-1, -2));
                        } else if (i45 == 2) {
                            this.Q[1] = new fje(context, this.c1);
                            this.Q[1].setText(fj6.L0(2131746923));
                            ane.Z(this.Q[1], context, R.drawable.greydivider_bottom, yle.V6);
                            this.U.addView(this.Q[1], euh.o(-1, -2));
                        }
                        i45++;
                        i24 = ex7.M1;
                    }
                    X0();
                }
            }
        }
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r0) {
            shd shdVar = this.G0;
            shdVar.password_missing = false;
            shdVar.can_save_credentials = true;
            Y0();
            return;
        }
        if (i == ex7.t0) {
            shd shdVar2 = this.G0;
            shdVar2.password_missing = true;
            shdVar2.can_save_credentials = false;
            Y0();
            return;
        }
        if (i == ex7.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ule getResourceProvider() {
        return this.c1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w8));
        arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new cne((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
                i++;
            }
        } else {
            arrayList.add(new cne((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
            arrayList.add(new cne((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            bm5[] bm5VarArr = this.M;
            if (i3 >= bm5VarArr.length) {
                break;
            }
            arrayList.add(new cne(bm5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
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
            arrayList.add(new cne((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new cne(this.P, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.G6));
        arrayList.add(new cne(this.P, 0, new Class[]{tie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new cne(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m6));
        while (true) {
            aje[] ajeVarArr = this.c0;
            if (i7 >= ajeVarArr.length) {
                arrayList.add(new cne(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
                arrayList.add(new cne(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.c6));
                return arrayList;
            }
            arrayList.add(new cne(ajeVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
            i7++;
        }
    }

    public final void i0() {
        if (t9f.h(this.currentAccount).y != null && t9f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            t9f.h(this.currentAccount).y = null;
            t9f.h(this.currentAccount).u(false);
        }
        if (t9f.h(this.currentAccount).y != null) {
            M0();
            return;
        }
        if (this.f[1].length() == 0) {
            try {
                this.f[1].performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            nm.F3(2.5f, this.f[1], null);
            return;
        }
        String obj = this.f[1].getText().toString();
        V0(true, true);
        R0(true);
        rnd rndVar = new rnd();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(rndVar, new pc8(this, obj, rndVar, r1), (this.a1 ? (byte) 8 : (byte) 0) | 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.K;
    }

    public final void j0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        qw9 L0 = yle.L0(true);
        wme M = ane.M(yle.X5);
        wme M2 = ane.M(yle.c6);
        frameLayout.setBackground(L0);
        ane.j(frameLayout, L0, M, M2, null);
        this.S.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.T = frameLayout2;
        frameLayout2.setClickable(true);
        this.T.setFocusable(true);
        this.T.setBackgroundResource(R.drawable.googlepay_button_no_shadow_background);
        String str = this.O0;
        FrameLayout frameLayout3 = this.T;
        if (str == null) {
            frameLayout3.setPadding(nm.M(10.0f), nm.M(2.0f), nm.M(10.0f), nm.M(2.0f));
        } else {
            frameLayout3.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        }
        this.S.addView(this.T, euh.c(48.0f, -1));
        this.T.setOnClickListener(new kc8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, euh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(R.drawable.buy_with_googlepay_button_content);
        linearLayout.addView(imageView, euh.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(R.drawable.googlepay_button_overlay);
        this.T.addView(imageView2, euh.c(-1.0f, -1));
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
                    str = kh8.i(telephonyManager.getLine1Number(), false);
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
            ug4.g(e, true);
        }
    }

    public final long m0() {
        c7c c7cVar = this.f1;
        if (!(c7cVar instanceof q7c)) {
            return 0L;
        }
        dbc dbcVar = ((q7c) c7cVar).purpose;
        if (dbcVar instanceof jbc) {
            return ((jbc) dbcVar).stars;
        }
        if (dbcVar instanceof lbc) {
            return ((lbc) dbcVar).stars;
        }
        if (dbcVar instanceof kbc) {
            return ((kbc) dbcVar).stars;
        }
        return 0L;
    }

    public final long n0() {
        g8c g8cVar;
        c7c c7cVar = this.f1;
        if (!(c7cVar instanceof q7c)) {
            return 0L;
        }
        dbc dbcVar = ((q7c) c7cVar).purpose;
        if (dbcVar instanceof jbc) {
            sbc sbcVar = ((jbc) dbcVar).user_id;
            if (sbcVar != null) {
                return sbcVar.user_id;
            }
            return 0L;
        }
        if (!(dbcVar instanceof kbc) || (g8cVar = ((kbc) dbcVar).boost_peer) == null) {
            return 0L;
        }
        return gj3.m(g8cVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String o0(ArrayList arrayList) {
        String str;
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((ddc) arrayList.get(i)).amount;
        }
        fj6.D0();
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
            nm.h3(new nb5((Object) this, i2, (Object) intent, (byte) 25));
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
        ex7.f(this.currentAccount).b(this, ex7.r0);
        ex7.f(this.currentAccount).b(this, ex7.t0);
        if (this.y0 != 4 || this.Z0) {
            ex7.f(this.currentAccount).a(this, ex7.c1);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        fd8 fd8Var = this.X;
        if (fd8Var != null) {
            fd8Var.t();
        }
        int i = 0;
        nm.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                lr5 lr5Var = this.parentLayout;
                if (lr5Var != null && lr5Var.getFragmentStack() != null) {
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
        ex7.f(this.currentAccount).n(this, ex7.r0);
        ex7.f(this.currentAccount).n(this, ex7.t0);
        if (this.y0 != 4 || this.Z0) {
            ex7.f(this.currentAccount).n(this, ex7.c1);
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
                ug4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (apa.q.length() == 0 || apa.y)) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                nm.j2();
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        super.onFragmentDestroy();
        this.U0 = true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && !this.G0.invoice.test) {
                getParentActivity().getWindow().setFlags(TLObject.FLAG_13, TLObject.FLAG_13);
                nm.j2();
            } else if (apa.q.length() == 0 || apa.y) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                nm.j2();
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                nm.z3(scrollView, getThemedColor(yle.m8));
            }
            if (this.f == null) {
                return;
            }
            getThemedColor(yle.A6);
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    ane.l(editTextBoldCursor, 30, yle.A6, this.c1);
                }
                i++;
            }
        } catch (Exception e) {
            ug4.g(e, true);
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
                rkc rkcVar = this.J0;
                if (rkcVar != null) {
                    String str = rkcVar.url;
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
            nm.i3(new ic8(this, b2), 100L);
            return;
        }
        if (b == 3) {
            this.f[1].requestFocus();
            nm.J3(this.f[1]);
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
        nm.J3(this.f[0]);
    }

    public final String p0(ArrayList arrayList) {
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((ddc) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return fj6.D0().p(j, this.G0.invoice.currency);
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
            fd8 fd8Var = this.X;
            if (fd8Var != null) {
                fd8Var.N(this.M0);
                finishFragment();
                return;
            }
            if (this.G0.invoice.flexible) {
                i = 1;
            } else if (this.C0 == null && this.A0 == null) {
                i = 2;
            } else {
                if (t9f.h(this.currentAccount).y != null && t9f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                    t9f.h(this.currentAccount).y = null;
                    t9f.h(this.currentAccount).u(false);
                }
                i = t9f.h(this.currentAccount).y != null ? 4 : 3;
            }
            if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                U0(new ic8(this, b3));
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
                    if (t9f.h(this.currentAccount).y != null && t9f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        t9f.h(this.currentAccount).y = null;
                        t9f.h(this.currentAccount).u(false);
                    }
                    if (t9f.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new ic8(this, b3));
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
            shd shdVar = this.G0;
            if (shdVar.password_missing && (z = this.Y0)) {
                m mVar3 = new m(this.f1, shdVar, this.R0, this.S0, 6, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, z, this.N0, this.v0, this.a1);
                this.j0 = mVar3;
                mVar3.g1 = this.g1;
                mVar3.h1 = this.h1;
                mVar3.Q0(this.e0);
                m mVar4 = this.j0;
                mVar4.X = new uc8(this, (byte) 1);
                presentFragment(mVar4, this.W0);
                return;
            }
            fd8 fd8Var2 = this.X;
            if (fd8Var2 != null) {
                fd8Var2.v(this.A0, this.B0, this.Y0, this.N0, null);
                finishFragment();
                return;
            } else {
                m mVar5 = new m(this.f1, shdVar, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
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
                if (this.X.v(this.A0, this.B0, this.Y0, this.N0, this.C0)) {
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
        int i3 = ex7.c1;
        if (z2) {
            ex7.f(this.currentAccount).n(this, i3);
        }
        ex7.f(this.currentAccount).k(i3, new Object[0]);
        if (getMessagesController().h4 != null) {
            nm.i3(new ic8(this, b2), 500L);
        } else {
            if (J0(getParentLayout(), getParentActivity()) || isFinishing()) {
                return;
            }
            finishFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(c7c c7cVar, shd shdVar, dc7 dc7Var, String str, int i, gjd gjdVar, qrc qrcVar, Long l, String str2, String str3, eae eaeVar, boolean z, e8c e8cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = e8cVar;
        this.I0 = gjdVar;
        this.G0 = shdVar;
        this.K0 = qrcVar;
        this.L0 = l;
        this.R0 = dc7Var;
        this.S0 = str;
        this.f1 = c7cVar;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(shdVar.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        k2d b2 = getMessagesController().b2(Long.valueOf(shdVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = shdVar.title;
        this.M0 = eaeVar;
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
            tkc tkcVar = this.G0.saved_credentials.get(0);
            this.C0 = tkcVar;
            this.B0 = tkcVar.title;
        }
    }

    public final void s0(Context context) {
        Optional empty;
        if (getParentActivity() != null) {
            z10 z10Var = new z10();
            byte b = this.G0.invoice.test ? (byte) 3 : (byte) 1;
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                ej6.j(mob.j(b, "Invalid environment value "));
                return;
            }
            z10Var.a = b;
            this.e = new if4(context, tpf.a, new spf(z10Var), t75.c);
            byte b2 = 0;
            try {
                JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                put.put("allowedPaymentMethods", new JSONArray().put(l0()));
                empty = Optional.of(put);
            } catch (JSONException unused) {
                empty = Optional.empty();
            }
            if (empty.isPresent()) {
                String jSONObject = ((JSONObject) empty.get()).toString();
                p06 p06Var = new p06();
                ryh.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
                p06Var.f = jSONObject;
                if4 if4Var = this.e;
                if4Var.getClass();
                the b3 = uhe.b();
                b3.d = (char) 23705;
                b3.a = new h39(p06Var, (byte) 28);
                if4Var.e(0, b3.a()).addOnCompleteListener(getParentActivity(), new mc8(this, b2));
            }
        }
    }

    public final void t0(TLObject tLObject, TLRPC.TL_error tL_error, znd zndVar) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            t9f.h(this.currentAccount).y = (j7d) tLObject;
            t9f.h(this.currentAccount).u(false);
            q0();
            return;
        }
        if (!tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            qk.c0(this.currentAccount, tL_error, this, zndVar, new Object[0]);
            return;
        }
        try {
            this.f[1].performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        nm.F3(3.25f, this.f[1], null);
        this.f[1].setText("");
    }

    public final void u0(j6d j6dVar, byte[] bArr) {
        nkc nkcVar = j6dVar.current_algo;
        byte[] c = nkcVar instanceof okc ? i0i.c(bArr, (okc) nkcVar) : null;
        znd zndVar = new znd();
        zndVar.period = 1800;
        se7 se7Var = new se7(this, zndVar, (byte) 9);
        nkc nkcVar2 = j6dVar.current_algo;
        if (!(nkcVar2 instanceof okc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            se7Var.run(null, tL_error);
            return;
        }
        p5c d = i0i.d(c, j6dVar.srp_id, j6dVar.srp_B, (okc) nkcVar2);
        zndVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(zndVar, se7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        se7Var.run(null, tL_error2);
    }

    public final void v0(TLRPC.TL_error tL_error, TLObject tLObject, String str, rnd rndVar) {
        if (tL_error != null) {
            qk.c0(this.currentAccount, tL_error, this, rndVar, new Object[0]);
            V0(true, false);
            R0(false);
            return;
        }
        j6d j6dVar = (j6d) tLObject;
        if (!TwoStepVerificationActivity.j0(j6dVar, false)) {
            qk.u0(getParentActivity(), fj6.M0(2131743235, null), true);
        } else if (j6dVar.has_password) {
            Utilities.e.b(new s28((Object) this, (Object) j6dVar, (Object) nm.k1(str), (byte) 11));
        } else {
            this.z0 = false;
            q0();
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
        eae eaeVar;
        bg9 bg9Var = this.Z;
        if (bg9Var != null && !this.J) {
            this.d0 = -this.d0;
            nm.F3(this.d0, bg9Var.getTextView(), null);
            nm.F3(this.d0, this.Z.getCheckBox(), null);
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
            lv7 lv7Var = new lv7(this, view, b2);
            if (this.U0) {
                return;
            }
            V0(true, true);
            eae eaeVar2 = new eae();
            this.M0 = eaeVar2;
            c7c c7cVar = this.f1;
            if (c7cVar != null) {
                eaeVar2.invoice = c7cVar;
            } else {
                if (this.R0 != null) {
                    e7c e7cVar = new e7c();
                    e7cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
                    e7cVar.msg_id = this.R0.j1();
                    eaeVar = this.M0;
                    eaeVar.invoice = e7cVar;
                } else {
                    i7c i7cVar = new i7c();
                    i7cVar.slug = this.S0;
                    eaeVar = this.M0;
                    eaeVar.invoice = i7cVar;
                }
                eaeVar2 = eaeVar;
            }
            eaeVar2.save = true;
            eaeVar2.info = this.G0.saved_info;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(eaeVar2, new oe5(this, lv7Var, eaeVar2, b2), (this.a1 ? 8 : 0) | 2);
            return;
        }
        if (z) {
            shd shdVar = this.G0;
            skc skcVar = shdVar.saved_info;
            if (skcVar == null) {
                lcc lccVar = shdVar.invoice;
                if (!lccVar.shipping_address_requested) {
                    if (!lccVar.email_requested) {
                        if (!lccVar.name_requested) {
                        }
                    }
                }
                if (skcVar == null) {
                    lcc lccVar2 = shdVar.invoice;
                    if (lccVar2.shipping_address_requested || lccVar2.email_requested || lccVar2.name_requested || lccVar2.phone_requested) {
                        i = 0;
                        if (i != 2 && !shdVar.additional_methods.isEmpty()) {
                            Objects.requireNonNull(view);
                            U0(new de(view, (byte) 4));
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
            if (t9f.h(this.currentAccount).y != null && t9f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                t9f.h(this.currentAccount).y = null;
                t9f.h(this.currentAccount).u(false);
            }
            if (t9f.h(this.currentAccount).y == null) {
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
                ex7.f(this.currentAccount).n(this, ex7.c1);
            }
        }
        k2d k2dVar = this.p0;
        if (k2dVar == null || k2dVar.verified) {
            W0(this.V0[0]);
            return;
        }
        String str2 = "payment_warning_" + this.p0.id;
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).c4;
        if (sharedPreferences.getBoolean(str2, false)) {
            W0(this.V0[0]);
            return;
        }
        sharedPreferences.edit().putBoolean(str2, true).commit();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131746884, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.a0("PaymentWarningText", null, 2131746883, this.t0, str);
        alertDialog$Builder.j(fj6.M0(2131751694, null), new mc8(this, b));
        showDialog(zeVar);
    }

    public final void x0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new ood(), new bg1((byte) 2), this.a1 ? 8 : 0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = fj6.M0(2131745648, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = fj6.M0(R.string.AppName, null);
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        showDialog(zeVar);
    }

    public final void y0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof yhd) {
            l9b.v1(getParentActivity(), this.currentAccount, (yhd) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof whd) || (R = LaunchActivity.R()) == null) {
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        m mVar = new m((whd) tLObject);
        mVar.g1 = this.g1;
        mVar.h1 = this.h1;
        R.showAsSheet(mVar, ai0Var);
    }

    public final void z0(o41 o41Var, boolean z, TLRPC.Message[] messageArr) {
        o41Var.b();
        byte b = 0;
        if (!z) {
            o8e o8eVar = new o8e();
            o8eVar.msg_id = messageArr[0].id;
            o8eVar.peer = mk7.w1(this.currentAccount).p1(messageArr[0].peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(o8eVar, new hc8(this, b), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(yv1.qa(messageArr[0].id, dc7.E0(messageArr[0])));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public m(shd shdVar, dc7 dc7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new bm5[3];
        this.N = new ArrayList();
        this.O = new tma[3];
        this.Q = new fje[3];
        this.R = new nke[2];
        this.c0 = new aje[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        r0(null, shdVar, dc7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public m(c7c c7cVar, shd shdVar, dc7 dc7Var, String str, int i, gjd gjdVar, qrc qrcVar, Long l, String str2, String str3, eae eaeVar, boolean z, e8c e8cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new bm5[3];
        this.N = new ArrayList();
        this.O = new tma[3];
        this.Q = new fje[3];
        this.R = new nke[2];
        this.c0 = new aje[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        r0(c7cVar, shdVar, dc7Var, str, i, gjdVar, qrcVar, l, str2, str3, eaeVar, z, e8cVar, eVar, z2);
    }

    public m(shd shdVar, c7c c7cVar, org.telegram.ui.ActionBar.e eVar) {
        this(c7cVar, shdVar, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
