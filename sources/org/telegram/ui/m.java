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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class m extends org.telegram.ui.ActionBar.e implements uv7 {
    public static final List k1 = Arrays.asList("http", "https");
    public static final List l1 = Collections.singletonList("tg");
    public String A0;
    public String B0;
    public bic C0;
    public boolean D0;
    public b03 E0;
    public String F0;
    public yed G0;
    public boolean H;
    public final cfd H0;
    public ScrollView I;
    public mgd I0;
    public boolean J;
    public zhc J0;
    public boolean K;
    public yoc K0;
    public TextView L;
    public Long L0;
    public final zl5[] M;
    public h7e M0;
    public final ArrayList N;
    public n5c N0;
    public final yka[] O;
    public String O0;
    public xfe P;
    public String P0;
    public final jge[] Q;
    public JSONObject Q0;
    public final rhe[] R;
    public xa7 R0;
    public FrameLayout S;
    public String S0;
    public FrameLayout T;
    public boolean T0;
    public LinearLayout U;
    public boolean U0;
    public vge V;
    public String[] V0;
    public by3 W;
    public boolean W0;
    public lb8 X;
    public boolean X0;
    public TextView Y;
    public boolean Y0;
    public je9 Z;
    public boolean Z0;
    public final ArrayList a;
    public kb8 a0;
    public boolean a1;
    public final HashMap b;
    public nb8 b0;
    public boolean b1;
    public final HashMap c;
    public final ege[] c0;
    public wie c1;
    public final HashMap d;
    public float d0;
    public mb8 d1;
    public hf4 e;
    public p3d e0;
    public boolean e1;
    public EditTextBoldCursor[] f;
    public boolean f0;
    public l4c f1;
    public int g0;
    public d8f g1;
    public wa9[] h;
    public qa8 h0;
    public d8f h1;
    public boolean i0;
    public x22 i1;
    public m j0;
    public int j1;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public r7 n;
    public String n0;
    public boolean o0;
    public qzc p0;
    public boolean q0;
    public ry2 r;
    public boolean r0;
    public ry2 s;
    public boolean s0;
    public String t0;
    public String u0;
    public org.telegram.ui.ActionBar.e v0;
    public AnimatorSet w;
    public ya8 w0;
    public WebView x;
    public ArrayList x0;
    public String y;
    public byte y0;
    public boolean z0;

    public m(cfd cfdVar) {
        super(null);
        h7e h7eVar;
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new zl5[3];
        this.N = new ArrayList();
        this.O = new yka[3];
        this.Q = new jge[3];
        this.R = new rhe[2];
        this.c0 = new ege[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.y0 = (byte) 5;
        zed zedVar = new zed();
        this.G0 = zedVar;
        this.H0 = cfdVar;
        zedVar.bot_id = cfdVar.bot_id;
        zedVar.invoice = cfdVar.invoice;
        zedVar.provider_id = cfdVar.provider_id;
        zedVar.users = cfdVar.users;
        this.K0 = cfdVar.shipping;
        long j = cfdVar.tip_amount;
        if (j != 0) {
            this.L0 = Long.valueOf(j);
        }
        qzc b2 = getMessagesController().b2(Long.valueOf(cfdVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = cfdVar.title;
        if (cfdVar.info != null) {
            this.M0 = new h7e();
            if (this.R0 != null) {
                n4c n4cVar = new n4c();
                n4cVar.peer = getMessagesController().n1(cfdVar.bot_id);
                h7eVar = this.M0;
                h7eVar.invoice = n4cVar;
            } else {
                r4c r4cVar = new r4c();
                r4cVar.slug = this.S0;
                h7eVar = this.M0;
                h7eVar.invoice = r4cVar;
            }
            h7eVar.info = cfdVar.info;
        }
        this.B0 = cfdVar.credentials_title;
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
        if (tLObject instanceof efd) {
            s7b.v1(getParentActivity(), this.currentAccount, (efd) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof cfd) || (R = LaunchActivity.R()) == null) {
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        m mVar = new m((cfd) tLObject);
        mVar.g1 = this.g1;
        mVar.h1 = this.h1;
        R.showAsSheet(mVar, ai0Var);
    }

    public final void B0(n41 n41Var, boolean z, TLRPC.Message message) {
        n41Var.b();
        if (!z) {
            r5e r5eVar = new r5e();
            r5eVar.msg_id = message.id;
            r5eVar.peer = gj7.w1(this.currentAccount).p1(message.peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(r5eVar, new pa8(this, (byte) 3), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(yv1.qa(message.id, xa7.E0(message)));
        }
    }

    public final /* synthetic */ void C0(TLRPC.TL_error tL_error, w6e w6eVar) {
        qk.c0(this.currentAccount, tL_error, this, w6eVar, new Object[0]);
        R0(false);
        V0(false, false);
        this.e1 = true;
        this.j1 = 4;
        mb8 mb8Var = this.d1;
        if (mb8Var != null) {
            mb8Var.d(4);
        }
    }

    public final void D0(mgd mgdVar) {
        this.I0 = mgdVar;
        if (this.G0.saved_info != null && !this.X0) {
            x4e x4eVar = new x4e();
            x4eVar.info = true;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(x4eVar, new ag1((byte) 2), this.a1 ? 8 : 0);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new ka1(this, z, (byte) 8), 8);
            return;
        }
        V0(true, false);
        if (z) {
            p3d p3dVar = this.e0;
            p3dVar.has_password = false;
            p3dVar.current_algo = null;
            this.X.w(p3dVar);
            finishFragment();
            return;
        }
        if (tL_error == null) {
            if (!emb.d(hqb.b, tLObject) || getParentActivity() == null) {
                return;
            }
            q0();
            return;
        }
        if (!tL_error.text.equals("EMAIL_UNCONFIRMED") && !tL_error.text.startsWith("EMAIL_UNCONFIRMED_")) {
            if (tL_error.text.equals("EMAIL_INVALID")) {
                T0(ki6.M0(R.string.AppName, null), ki6.M0(2131747010, null));
                return;
            } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
                T0(ki6.M0(R.string.AppName, null), tL_error.text);
                return;
            } else {
                int intValue = Utilities.A(tL_error.text).intValue();
                T0(ki6.M0(R.string.AppName, null), ki6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? ki6.G(intValue, "Seconds", new Object[0]) : ki6.G(intValue / 60, "Minutes", new Object[0])));
                return;
            }
        }
        this.g0 = Utilities.A(tL_error.text).intValue();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        alertDialog$Builder.j(ki6.M0(2131747396, null), new ln6(this, str, (byte) 21));
        String M0 = ki6.M0(2131742167, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = ki6.M0(2131742168, null);
        Dialog showDialog = showDialog(zeVar);
        if (showDialog != null) {
            showDialog.setCanceledOnTouchOutside(false);
            showDialog.setCancelable(false);
        }
    }

    public final /* synthetic */ void G0(boolean z, String str, String str2, ind indVar) {
        lk1 lk1Var = new lk1((Object) this, z, (Object) str, (byte) 13);
        if (z) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(indVar, lk1Var, 10);
            return;
        }
        byte[] k12 = nm.k1(str2);
        vhc vhcVar = this.e0.new_algo;
        if (!(vhcVar instanceof whc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            lk1Var.run(null, tL_error);
            return;
        }
        indVar.new_settings.new_password_hash = qwh.b(k12, (whc) vhcVar);
        if (indVar.new_settings.new_password_hash == null) {
            TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
            tL_error2.text = "ALGO_INVALID";
            lk1Var.run(null, tL_error2);
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(indVar, lk1Var, 10);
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wkd(), new pa8(this, (byte) 1), 10);
    }

    public final boolean J0(jr5 jr5Var, Activity activity) {
        int i = 0;
        if (this.f1 != null) {
            if (jr5Var != null) {
                ArrayList arrayList = new ArrayList(jr5Var.getFragmentStack());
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
        if (((str != null && str.equalsIgnoreCase((String) getMessagesController().r4.U0.g) && this.S0 == null) || (this.S0 != null && ((String) getMessagesController().r4.W0.g) != null && Objects.equals(this.S0, (String) getMessagesController().r4.W0.g))) && jr5Var != null) {
            ArrayList arrayList2 = new ArrayList(jr5Var.getFragmentStack());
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
            ((ActionBarLayout) jr5Var).T(premiumPreviewFragment, !isFinishing());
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
        pe1 pe1Var = new pe1(this.f[0].getText().toString(), num, num2, this.f[3].getText().toString(), this.f[2].getText().toString(), null, null, null, null, this.f[5].getText().toString(), this.f[4].getText().toString(), null, null, null, null, null, null);
        this.B0 = pe1Var.c() + " *" + pe1Var.d();
        boolean z3 = num != null && num2 != null && b6f.h(this.currentAccount).d().startsWith("7") && "smartglocal".equals(this.G0.native_provider) && (num2.intValue() > 22 || (num2.intValue() == 22 && num.intValue() > 1));
        String str = (String) pe1Var.a;
        if (!xyh.d(str)) {
            String replaceAll = str.trim().replaceAll("\\s+|-", "");
            if (!xyh.d(replaceAll) && replaceAll != null) {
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
                                String c = pe1Var.c();
                                byte b = 16;
                                if (!"American Express".equals(c) ? !(!"Diners Club".equals(c) ? replaceAll.length() != 16 : replaceAll.length() != 14) : replaceAll.length() == 15) {
                                    if (!z3) {
                                        Object obj = pe1Var.m;
                                        Integer num4 = (Integer) obj;
                                        if (num4 != null && num4.intValue() >= 1 && num4.intValue() <= 12) {
                                            Object obj2 = pe1Var.n;
                                            Integer num5 = (Integer) obj2;
                                            if (num5 != null) {
                                                int a = rgh.a(num5.intValue());
                                                if (dm5.I == null) {
                                                    dm5.I = new dm5(b);
                                                }
                                                if (a >= Calendar.getInstance().get(1)) {
                                                    Integer num6 = (Integer) obj;
                                                    if (num6 != null && num6.intValue() >= 1 && num6.intValue() <= 12 && (num3 = (Integer) obj2) != null) {
                                                        int a2 = rgh.a(num3.intValue());
                                                        if (dm5.I == null) {
                                                            dm5.I = new dm5(b);
                                                        }
                                                        if (a2 >= Calendar.getInstance().get(1)) {
                                                            int intValue = ((Integer) obj2).intValue();
                                                            int intValue2 = ((Integer) obj).intValue();
                                                            int a3 = rgh.a(intValue);
                                                            if (dm5.I == null) {
                                                                dm5.I = new dm5(b);
                                                            }
                                                            if (a3 >= Calendar.getInstance().get(1)) {
                                                                if (dm5.I == null) {
                                                                    dm5.I = new dm5(b);
                                                                }
                                                                Calendar calendar = Calendar.getInstance();
                                                                if (rgh.a(intValue) != calendar.get(1) || intValue2 >= calendar.get(2) + 1) {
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
                                    String str2 = (String) pe1Var.b;
                                    if (!xyh.d(str2)) {
                                        String trim = str2.trim();
                                        String c2 = pe1Var.c();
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
                                                            ph8 ph8Var = new ph8((Object) new kl2((byte) 28), (byte) 23);
                                                            kl2.P5(str3);
                                                            bb8 bb8Var = new bb8(this);
                                                            try {
                                                                kl2.P5(str3);
                                                                new rlb(ph8Var, str3, pe1Var, bb8Var).execute(new Void[0]);
                                                            } catch (y60 e) {
                                                                bb8Var.a(e);
                                                            }
                                                        } else if ("smartglocal".equals(this.G0.native_provider)) {
                                                            new fb8(this, pe1Var).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, null, null, null);
                                                        }
                                                        return;
                                                    } catch (Exception e2) {
                                                        tg4.g(e2, true);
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
        w6e w6eVar = new w6e();
        l4c l4cVar = this.f1;
        if (l4cVar != null) {
            w6eVar.invoice = l4cVar;
        } else if (this.R0 != null) {
            n4c n4cVar = new n4c();
            n4cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
            n4cVar.msg_id = this.R0.j1();
            w6eVar.invoice = n4cVar;
        } else {
            r4c r4cVar = new r4c();
            r4cVar.slug = this.S0;
            w6eVar.invoice = r4cVar;
        }
        w6eVar.form_id = this.G0.form_id;
        if (b6f.h(this.currentAccount).y == null || this.C0 == null) {
            n5c n5cVar = this.N0;
            if (n5cVar != null) {
                w6eVar.credentials = n5cVar;
            } else {
                m5c m5cVar = new m5c();
                w6eVar.credentials = m5cVar;
                m5cVar.save = this.Y0;
                m5cVar.data = new vxb();
                w6eVar.credentials.data.data = this.A0;
            }
        } else {
            o5c o5cVar = new o5c();
            w6eVar.credentials = o5cVar;
            o5cVar.id = this.C0.id;
            o5cVar.tmp_password = b6f.h(this.currentAccount).y.tmp_password;
        }
        mgd mgdVar = this.I0;
        if (mgdVar != null && (str = mgdVar.id) != null) {
            w6eVar.requested_info_id = str;
            w6eVar.flags |= 1;
        }
        yoc yocVar = this.K0;
        if (yocVar != null) {
            w6eVar.shipping_option_id = yocVar.id;
            w6eVar.flags |= 2;
        }
        if ((this.G0.invoice.flags & 256) != 0) {
            Long l = this.L0;
            w6eVar.tip_amount = l != null ? l.longValue() : 0L;
            w6eVar.flags |= 4;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(w6eVar, new eh7(this, w6eVar, (byte) 7), (this.a1 ? 8 : 0) | 2);
    }

    public final void N0() {
        h7e h7eVar;
        if (this.U0) {
            return;
        }
        V0(true, true);
        h7e h7eVar2 = new h7e();
        this.M0 = h7eVar2;
        l4c l4cVar = this.f1;
        if (l4cVar != null) {
            h7eVar2.invoice = l4cVar;
        } else {
            if (this.R0 != null) {
                n4c n4cVar = new n4c();
                n4cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
                n4cVar.msg_id = this.R0.j1();
                h7eVar = this.M0;
                h7eVar.invoice = n4cVar;
            } else {
                r4c r4cVar = new r4c();
                r4cVar.slug = this.S0;
                h7eVar = this.M0;
                h7eVar.invoice = r4cVar;
            }
            h7eVar2 = h7eVar;
        }
        h7eVar2.save = this.X0;
        h7eVar2.info = new aic();
        byte b = 6;
        if (this.G0.invoice.name_requested) {
            this.M0.info.name = this.f[6].getText().toString();
            this.M0.info.flags |= 1;
        }
        if (this.G0.invoice.phone_requested) {
            this.M0.info.phone = "+" + this.f[8].getText().toString() + this.f[9].getText().toString();
            aic aicVar = this.M0.info;
            aicVar.flags = aicVar.flags | 2;
        }
        if (this.G0.invoice.email_requested) {
            this.M0.info.email = this.f[7].getText().toString().trim();
            this.M0.info.flags |= 4;
        }
        if (this.G0.invoice.shipping_address_requested) {
            this.M0.info.shipping_address = new yjc();
            this.M0.info.shipping_address.street_line1 = this.f[0].getText().toString();
            this.M0.info.shipping_address.street_line2 = this.f[1].getText().toString();
            this.M0.info.shipping_address.city = this.f[2].getText().toString();
            this.M0.info.shipping_address.state = this.f[3].getText().toString();
            yjc yjcVar = this.M0.info.shipping_address;
            String str = this.F0;
            if (str == null) {
                str = "";
            }
            yjcVar.country_iso2 = str;
            yjcVar.post_code = this.f[5].getText().toString();
            this.M0.info.flags |= 8;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(this.M0, new eh7(this, this.M0, b), (this.a1 ? 8 : 0) | 2);
    }

    public final void O0(boolean z) {
        String obj;
        String str;
        byte b = 2;
        if (!z && this.W.getVisibility() == 0) {
            String text = this.W.getText();
            if (text.length() == 0) {
                by3 by3Var = this.W;
                try {
                    by3Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                nm.F3(2.5f, by3Var, null);
                return;
            } else {
                V0(true, true);
                wjd wjdVar = new wjd();
                wjdVar.code = text;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(wjdVar, new pa8(this, b), 10);
                return;
            }
        }
        ind indVar = new ind();
        if (z) {
            this.n.setVisibility(0);
            q3d q3dVar = new q3d();
            indVar.new_settings = q3dVar;
            q3dVar.flags = 2;
            q3dVar.email = "";
            indVar.password = new x2c();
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
                    Toast.makeText(getParentActivity(), ki6.M0(2131747011, null), 0).show();
                } catch (Exception e) {
                    tg4.g(e, true);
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
            indVar.password = new x2c();
            q3d q3dVar2 = new q3d();
            indVar.new_settings = q3dVar2;
            int i = q3dVar2.flags;
            q3dVar2.flags = i | 1;
            q3dVar2.hint = "";
            q3dVar2.new_algo = this.e0.new_algo;
            q3dVar2.flags = i | 3;
            q3dVar2.email = obj2.trim();
            str = obj2;
        }
        V0(true, true);
        Utilities.e.b(new gh7((Object) this, z, (Object) str, (Object) obj, (Object) indVar, (byte) 15));
    }

    public final void P0(aic aicVar) {
        yjc yjcVar = aicVar.shipping_address;
        ege[] egeVarArr = this.c0;
        if (yjcVar != null) {
            String str = yjcVar.street_line1;
            String str2 = yjcVar.street_line2;
            String str3 = yjcVar.city;
            String str4 = yjcVar.state;
            String str5 = yjcVar.country_iso2;
            String str6 = yjcVar.post_code;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(", ");
            sb.append(str3);
            ss6.x(sb, ", ", str4, ", ", str5);
            egeVarArr[2].b(R.drawable.msg_payment_address, h50.k(sb, ", ", str6), ki6.M0(2131746946, null), true);
        }
        egeVarArr[2].setVisibility(aicVar.shipping_address != null ? 0 : 8);
        String str7 = aicVar.name;
        if (str7 != null) {
            egeVarArr[3].b(R.drawable.msg_contacts, str7, ki6.M0(2131746977, null), true);
        }
        egeVarArr[3].setVisibility(aicVar.name != null ? 0 : 8);
        if (aicVar.phone != null) {
            egeVarArr[4].b(R.drawable.msg_calls, sf8.g().f(aicVar.phone), ki6.M0(2131746975, null), (aicVar.email == null && this.K0 == null) ? false : true);
        }
        egeVarArr[4].setVisibility(aicVar.phone != null ? 0 : 8);
        String str8 = aicVar.email;
        if (str8 != null) {
            egeVarArr[5].b(R.drawable.msg_mention, str8, ki6.M0(2131746980, null), this.K0 != null);
        }
        egeVarArr[5].setVisibility(aicVar.email != null ? 0 : 8);
    }

    public final void Q0(p3d p3dVar) {
        if (p3dVar == null || !p3dVar.has_password) {
            this.e0 = p3dVar;
            this.f0 = (p3dVar == null || TextUtils.isEmpty(p3dVar.email_unconfirmed_pattern)) ? false : true;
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
        ege egeVar = this.c0[0];
        if (egeVar != null) {
            egeVar.setEnabled(!this.T0);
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
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        showDialog(zeVar);
    }

    public final void U0(Runnable runnable) {
        Integer valueOf = Integer.valueOf(R.drawable.msg_payment_card);
        dz0 j = vs8.j(getParentActivity(), false, 1, null);
        j.R = ki6.M0(2131746979, null);
        j.S = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        bic bicVar = this.C0;
        if (bicVar != null) {
            arrayList.add(bicVar.title);
            arrayList2.add(valueOf);
        } else {
            String str = this.B0;
            if (str != null) {
                arrayList.add(str);
                arrayList2.add(valueOf);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList<bic> arrayList4 = this.G0.saved_credentials;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            bic bicVar2 = arrayList4.get(i);
            i++;
            bic bicVar3 = bicVar2;
            bic bicVar4 = this.C0;
            if (bicVar4 == null || !Objects.equals(bicVar3.id, bicVar4.id)) {
                arrayList.add(bicVar3.title);
                arrayList2.add(valueOf);
                arrayList3.add(bicVar3);
            }
        }
        ArrayList<zhc> arrayList5 = this.G0.additional_methods;
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            zhc zhcVar = arrayList5.get(i2);
            i2++;
            arrayList.add(zhcVar.title);
            arrayList2.add(Integer.valueOf(R.drawable.msg_payment_provider));
        }
        arrayList.add(ki6.M0(2131746978, null));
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
                    animatorSet2.playTogether(ofFloat, ofFloat2, ObjectAnimator.ofFloat(textView3, (Property<TextView, Float>) property3, 0.0f), ObjectAnimator.ofFloat(this.s, (Property<ry2, Float>) property, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ry2, Float>) property2, 1.0f), ObjectAnimator.ofFloat(this.s, (Property<ry2, Float>) property3, 1.0f));
                } else {
                    this.Y.setVisibility(0);
                    this.a0.setEnabled(true);
                    AnimatorSet animatorSet3 = this.w;
                    ry2 ry2Var = this.s;
                    Property property4 = View.SCALE_X;
                    ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(ry2Var, (Property<ry2, Float>) property4, 0.1f);
                    ry2 ry2Var2 = this.s;
                    Property property5 = View.SCALE_Y;
                    ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ry2Var2, (Property<ry2, Float>) property5, 0.1f);
                    ry2 ry2Var3 = this.s;
                    Property property6 = View.ALPHA;
                    animatorSet3.playTogether(ofFloat3, ofFloat4, ObjectAnimator.ofFloat(ry2Var3, (Property<ry2, Float>) property6, 0.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property4, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property5, 1.0f), ObjectAnimator.ofFloat(this.Y, (Property<TextView, Float>) property6, 1.0f));
                }
                this.w.addListener(new gb8(this, z2, b));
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
            animatorSet5.playTogether(ofFloat5, ofFloat6, ObjectAnimator.ofFloat(contentView3, (Property<View, Float>) property9, 0.0f), ObjectAnimator.ofFloat(this.r, (Property<ry2, Float>) property7, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<ry2, Float>) property8, 1.0f), ObjectAnimator.ofFloat(this.r, (Property<ry2, Float>) property9, 1.0f));
        } else if (this.x != null) {
            animatorSet4.playTogether(ObjectAnimator.ofFloat(this.r, (Property<ry2, Float>) View.SCALE_X, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<ry2, Float>) View.SCALE_Y, 0.1f), ObjectAnimator.ofFloat(this.r, (Property<ry2, Float>) View.ALPHA, 0.0f));
        } else {
            this.n.getContentView().setVisibility(0);
            this.n.setEnabled(true);
            AnimatorSet animatorSet6 = this.w;
            ry2 ry2Var4 = this.r;
            Property property10 = View.SCALE_X;
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(ry2Var4, (Property<ry2, Float>) property10, 0.1f);
            ry2 ry2Var5 = this.r;
            Property property11 = View.SCALE_Y;
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(ry2Var5, (Property<ry2, Float>) property11, 0.1f);
            ry2 ry2Var6 = this.r;
            Property property12 = View.ALPHA;
            animatorSet6.playTogether(ofFloat7, ofFloat8, ObjectAnimator.ofFloat(ry2Var6, (Property<ry2, Float>) property12, 0.0f));
            if (!isFinishing()) {
                this.w.playTogether(ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property10, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property11, 1.0f), ObjectAnimator.ofFloat(this.n.getContentView(), (Property<View, Float>) property12, 1.0f));
            }
        }
        this.w.addListener(new gb8(this, z2, b2));
        this.w.setDuration(150L);
        this.w.start();
    }

    public final void W0(String str) {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131746919, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(ki6.a0("PaymentTransactionMessage2", null, 2131746920, str, this.t0, this.u0));
        alertDialog$Builder.j(ki6.M0(2131751694, null), new ua8(this, (byte) 5));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        showDialog(zeVar);
    }

    public final void X0() {
        if (this.y0 == 6) {
            jge[] jgeVarArr = this.Q;
            if (jgeVarArr[2] != null) {
                int i = 0;
                this.n.setVisibility(0);
                p3d p3dVar = this.e0;
                ArrayList arrayList = this.N;
                zl5[] zl5VarArr = this.M;
                rhe[] rheVarArr = this.R;
                if (p3dVar == null) {
                    V0(true, true);
                    jgeVarArr[2].setVisibility(8);
                    rheVarArr[0].setVisibility(8);
                    rheVarArr[1].setVisibility(8);
                    this.W.setVisibility(8);
                    zl5VarArr[0].setVisibility(8);
                    zl5VarArr[1].setVisibility(8);
                    jgeVarArr[0].setVisibility(8);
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
                    jgeVarArr[2].setVisibility(8);
                    rheVarArr[0].setVisibility(8);
                    rheVarArr[1].setVisibility(8);
                    jgeVarArr[1].setText(ki6.M0(2131746956, null));
                    this.W.setVisibility(8);
                    zl5VarArr[0].setVisibility(0);
                    zl5VarArr[1].setVisibility(0);
                    jgeVarArr[0].setVisibility(0);
                    for (int i3 = 0; i3 < 3; i3++) {
                        ((View) this.f[i3].getParent()).setVisibility(0);
                    }
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        ((View) arrayList.get(i4)).setVisibility(0);
                    }
                    return;
                }
                jge jgeVar = jgeVarArr[2];
                String str = this.e0.email_unconfirmed_pattern;
                if (str == null) {
                    str = "";
                }
                jgeVar.setText(ki6.a0("EmailPasswordConfirmText2", null, 2131751122, str));
                jgeVarArr[2].setVisibility(0);
                rheVarArr[0].setVisibility(0);
                rheVarArr[1].setVisibility(0);
                this.W.setVisibility(0);
                jgeVarArr[1].setText("");
                zl5VarArr[0].setVisibility(8);
                zl5VarArr[1].setVisibility(8);
                jgeVarArr[0].setVisibility(8);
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
        jge[] jgeVarArr = this.Q;
        if (jgeVarArr[0] != null) {
            yka[] ykaVarArr = this.O;
            if (ykaVarArr[2] != null) {
                yed yedVar = this.G0;
                if ((!yedVar.password_missing && !yedVar.can_save_credentials) || (this.x != null && this.D0)) {
                    this.P.setVisibility(8);
                    jgeVarArr[0].setVisibility(8);
                    yka ykaVar = ykaVarArr[2];
                    cke.Z(ykaVar, ykaVar.getContext(), R.drawable.greydivider_bottom, aje.V6);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ki6.M0(2131746986, null));
                if (this.G0.password_missing) {
                    I0();
                    spannableStringBuilder.append((CharSequence) "\n");
                    int length = spannableStringBuilder.length();
                    String M0 = ki6.M0(2131746985, null);
                    int indexOf = M0.indexOf(42);
                    int lastIndexOf = M0.lastIndexOf(42);
                    spannableStringBuilder.append((CharSequence) M0);
                    if (indexOf != -1 && lastIndexOf != -1) {
                        int i = indexOf + length;
                        int i2 = lastIndexOf + length;
                        jgeVarArr[0].getTextView().setMovementMethod(new jm((byte) 0));
                        spannableStringBuilder.replace(i2, i2 + 1, (CharSequence) "");
                        spannableStringBuilder.replace(i, i + 1, (CharSequence) "");
                        spannableStringBuilder.setSpan(new r41(this, (byte) 11), i, i2 - 1, 33);
                    }
                }
                this.P.setEnabled(true);
                jgeVarArr[0].setText(spannableStringBuilder);
                this.P.setVisibility(0);
                jgeVarArr[0].setVisibility(0);
                yka ykaVar2 = ykaVarArr[2];
                cke.Z(ykaVar2, ykaVar2.getContext(), R.drawable.greydivider, aje.V6);
            }
        }
    }

    public final void Z0() {
        this.V0[0] = p0(this.x0);
        this.V.a(ki6.M0(2131746918, null), this.V0[0], true);
        TextView textView = this.Y;
        if (textView != null) {
            textView.setText(ki6.a0("PaymentCheckoutPay", null, 2131746976, this.V0[0]));
        }
        if (this.w0 != null) {
            int themedColor = getThemedColor(aje.Ni);
            int childCount = this.w0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                TextView textView2 = (TextView) this.w0.getChildAt(i);
                if (textView2.getTag().equals(this.L0)) {
                    aje.B1(themedColor, textView2.getBackground());
                    cke.X(textView2, aje.Oi, this.c1);
                } else {
                    aje.B1(536870911 & themedColor, textView2.getBackground());
                    cke.X(textView2, aje.T8, this.c1);
                }
                textView2.invalidate();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.D6));
        hashSet.add(Integer.valueOf(aje.v6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.b7));
        hashSet.add(Integer.valueOf(aje.a7));
        hashSet.add(Integer.valueOf(aje.y7));
        hashSet.add(Integer.valueOf(aje.x7));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    /* JADX WARN: Code restructure failed: missing block: B:180:0x0309, code lost:
    
        if (r15.email_requested == false) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x0fe2, code lost:
    
        if (r12.email_requested == false) goto L457;
     */
    /* JADX WARN: Code restructure failed: missing block: B:650:0x1a4e, code lost:
    
        if (r0 != null) goto L632;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x05fa  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x077a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0853  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x08e0  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x1bf8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0495  */
    /* JADX WARN: Type inference failed for: r12v232, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v233, types: [android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r4v106, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v145, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        String str;
        aic aicVar;
        char c;
        yed yedVar;
        SpannableStringBuilder spannableStringBuilder;
        byte b;
        byte b2;
        byte b3;
        aic aicVar2;
        boolean z;
        int i;
        byte b4;
        int i2;
        int i3;
        u9c u9cVar;
        yka ykaVar;
        aic aicVar3;
        aic aicVar4;
        String str2;
        FrameLayout frameLayout;
        int i4;
        byte b5;
        String str3;
        byte b6;
        byte b7;
        yjc yjcVar;
        yjc yjcVar2;
        yjc yjcVar3;
        yjc yjcVar4;
        yjc yjcVar5;
        yjc yjcVar6;
        String str4;
        String str5;
        BufferedReader bufferedReader;
        switch (this.y0) {
            case 0:
                this.actionBar.setTitle(ki6.L0(2131746940));
                break;
            case 1:
                this.actionBar.setTitle(ki6.L0(2131746939));
                break;
            case 2:
            case 3:
                zhc zhcVar = this.J0;
                if (zhcVar != null && !TextUtils.isEmpty(zhcVar.title)) {
                    this.actionBar.setTitle(this.J0.title);
                    break;
                } else {
                    this.actionBar.setTitle(ki6.L0(2131746990));
                    break;
                }
                break;
            case 4:
                boolean z2 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar = this.actionBar;
                if (z2) {
                    aVar.setTitle("Test ".concat(ki6.L0(2131746983)));
                    break;
                } else {
                    aVar.setTitle(ki6.L0(2131746983));
                    break;
                }
            case 5:
                boolean z3 = this.G0.invoice.test;
                org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
                if (z3) {
                    aVar2.setTitle("Test ".concat(ki6.L0(2131746947)));
                    break;
                } else {
                    aVar2.setTitle(ki6.L0(2131746947));
                    break;
                }
            case 6:
                this.actionBar.setTitle(ki6.L0(2131746958));
                break;
        }
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new fz5(this, (byte) 18));
        r6 y = this.actionBar.y();
        byte b8 = this.y0;
        int i5 = 6;
        final byte b9 = 3;
        if (b8 == 0 || b8 == 1 || b8 == 2 || b8 == 3 || b8 == 4 || b8 == 6) {
            this.n = y.g(1, R.drawable.ic_ab_done, nm.M(56.0f), ki6.L0(2131751277));
            ry2 ry2Var = new ry2(context, 1);
            this.r = ry2Var;
            ry2Var.setAlpha(0.0f);
            this.r.setScaleX(0.1f);
            this.r.setScaleY(0.1f);
            this.r.setVisibility(4);
            this.n.addView(this.r, nqh.c(-1.0f, -1));
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.fragmentView = frameLayout2;
        cke.h(aje.U6, getResourceProvider(), frameLayout2);
        ScrollView scrollView = new ScrollView(context);
        this.I = scrollView;
        scrollView.setFillViewport(true);
        nm.z3(this.I, getThemedColor(aje.m8));
        frameLayout2.addView(this.I, nqh.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, this.y0 == 4 ? 48.0f : 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.U = linearLayout;
        linearLayout.setOrientation(1);
        int i6 = 0;
        this.U.setClipChildren(false);
        this.I.addView(this.U, new FrameLayout.LayoutParams(-1, -2));
        byte b10 = this.y0;
        String str6 = "";
        byte b11 = 9;
        int i7 = 1;
        String str7 = null;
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
                    Collections.sort(this.a, new ua((byte) 9));
                    b4 = 10;
                    this.f = new EditTextBoldCursor[10];
                    i2 = i;
                    while (i2 < b4) {
                        if (i2 == 0) {
                            this.M[i] = new zl5(context, this.c1);
                            cke.h(aje.X5, getResourceProvider(), this.M[i]);
                            this.M[i].setText(ki6.L0(2131746946));
                            this.U.addView(this.M[i], nqh.o(-1, -2));
                        } else if (i2 == i5) {
                            this.O[i] = new yka(context, (Object) null);
                            this.U.addView(this.O[i], nqh.o(-1, -2));
                            this.M[i7] = new zl5(context, this.c1);
                            cke.h(aje.X5, getResourceProvider(), this.M[i7]);
                            this.M[i7].setText(ki6.L0(2131746936));
                            this.U.addView(this.M[i7], nqh.o(-1, -2));
                        }
                        if (i2 == 8) {
                            ?? linearLayout2 = new LinearLayout(context);
                            ?? r12 = i;
                            linearLayout2.setClipChildren(r12);
                            linearLayout2.setOrientation(r12 == true ? 1 : 0);
                            this.U.addView(linearLayout2, nqh.o(-1, 50));
                            cke.h(aje.X5, getResourceProvider(), linearLayout2);
                            frameLayout = linearLayout2;
                        } else if (i2 == b11) {
                            frameLayout = (ViewGroup) this.f[8].getParent();
                        } else {
                            frameLayout = new FrameLayout(context);
                            frameLayout.setClipChildren(false);
                            this.U.addView(frameLayout, nqh.o(-1, 50));
                            int i8 = aje.X5;
                            cke.h(i8, getResourceProvider(), frameLayout);
                            int i9 = i2 != 5 ? i7 : 0;
                            if (i9 != 0) {
                                if (i2 == 7 && !this.G0.invoice.phone_requested) {
                                    i4 = i5;
                                } else if (i2 == i5) {
                                    u9c u9cVar2 = this.G0.invoice;
                                    i4 = i5;
                                    if (!u9cVar2.phone_requested) {
                                    }
                                    if (i9 != 0) {
                                        g82 g82Var = new g82(context, (byte) 17);
                                        cke.h(i8, getResourceProvider(), g82Var);
                                        this.N.add(g82Var);
                                        frameLayout.addView(g82Var, new FrameLayout.LayoutParams(-1, i7, 83));
                                    }
                                    EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                                    if (i2 != b11) {
                                        editTextBoldCursorArr[i2] = new tm5(context);
                                    } else {
                                        editTextBoldCursorArr[i2] = new EditTextBoldCursor(context);
                                    }
                                    this.f[i2].setTag(Integer.valueOf(i2));
                                    this.f[i2].setTextSize(1, 16.0f);
                                    cke.D(this.f[i2], aje.B6, getResourceProvider());
                                    EditTextBoldCursor editTextBoldCursor = this.f[i2];
                                    int i10 = aje.A6;
                                    cke.X(editTextBoldCursor, i10, getResourceProvider());
                                    this.f[i2].setBackgroundDrawable(null);
                                    cke.v(this.f[i2], i10, getResourceProvider());
                                    this.f[i2].setCursorSize(nm.M(20.0f));
                                    this.f[i2].setCursorWidth(1.5f);
                                    if (i2 == 4) {
                                        final byte b12 = 0;
                                        this.f[i2].setOnTouchListener(new View.OnTouchListener(this) { // from class: ta8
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
                                                                f03 f03Var = new f03(null, false);
                                                                f03Var.n = true;
                                                                f03Var.r = new ua8(mVar, (byte) 4);
                                                                mVar.presentFragment(f03Var);
                                                                break;
                                                            }
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        if (mVar.getParentActivity() != null) {
                                                            if (motionEvent.getAction() == 1) {
                                                                f03 f03Var2 = new f03(null, false);
                                                                f03Var2.n = true;
                                                                f03Var2.r = new ua8(mVar, (byte) 2);
                                                                mVar.presentFragment(f03Var2);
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
                                            this.f[i2].setHint(ki6.L0(2131746945));
                                            aic aicVar5 = this.G0.saved_info;
                                            if (aicVar5 != null && (yjcVar = aicVar5.shipping_address) != null) {
                                                this.f[i2].setText(yjcVar.street_line1);
                                                break;
                                            }
                                            break;
                                        case 1:
                                            this.f[i2].setHint(ki6.L0(2131746944));
                                            aic aicVar6 = this.G0.saved_info;
                                            if (aicVar6 != null && (yjcVar2 = aicVar6.shipping_address) != null) {
                                                this.f[i2].setText(yjcVar2.street_line2);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            this.f[i2].setHint(ki6.L0(2131746943));
                                            aic aicVar7 = this.G0.saved_info;
                                            if (aicVar7 != null && (yjcVar3 = aicVar7.shipping_address) != null) {
                                                this.f[i2].setText(yjcVar3.city);
                                                break;
                                            }
                                            break;
                                        case 3:
                                            this.f[i2].setHint(ki6.L0(2131746933));
                                            aic aicVar8 = this.G0.saved_info;
                                            if (aicVar8 != null && (yjcVar4 = aicVar8.shipping_address) != null) {
                                                this.f[i2].setText(yjcVar4.state);
                                                break;
                                            }
                                            break;
                                        case 4:
                                            this.f[i2].setHint(ki6.L0(2131746942));
                                            aic aicVar9 = this.G0.saved_info;
                                            if (aicVar9 != null && (yjcVar5 = aicVar9.shipping_address) != null) {
                                                String str8 = (String) hashMap2.get(yjcVar5.country_iso2);
                                                String str9 = this.G0.saved_info.shipping_address.country_iso2;
                                                this.F0 = str9;
                                                EditTextBoldCursor editTextBoldCursor2 = this.f[i2];
                                                if (str8 == null) {
                                                    str8 = str9;
                                                }
                                                editTextBoldCursor2.setText(str8);
                                                break;
                                            }
                                            break;
                                        case 5:
                                            this.f[i2].setHint(ki6.L0(2131746932));
                                            aic aicVar10 = this.G0.saved_info;
                                            if (aicVar10 != null && (yjcVar6 = aicVar10.shipping_address) != null) {
                                                this.f[i2].setText(yjcVar6.post_code);
                                                break;
                                            }
                                            break;
                                        case 6:
                                            this.f[i2].setHint(ki6.L0(2131746938));
                                            aic aicVar11 = this.G0.saved_info;
                                            if (aicVar11 != null && (str4 = aicVar11.name) != null) {
                                                this.f[i2].setText(str4);
                                                break;
                                            }
                                            break;
                                        case 7:
                                            this.f[i2].setHint(ki6.L0(2131746941));
                                            aic aicVar12 = this.G0.saved_info;
                                            if (aicVar12 != null && (str5 = aicVar12.email) != null) {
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
                                        cke.X(this.L, i10, getResourceProvider());
                                        this.L.setTextSize(1, 16.0f);
                                        frameLayout.addView(this.L, nqh.k(21.0f, 12.0f, 0.0f, 6.0f, -2, -2));
                                        this.f[i2].setPadding(nm.M(10.0f), 0, 0, 0);
                                        this.f[i2].setGravity(19);
                                        this.f[i2].setFilters(new InputFilter[]{new InputFilter.LengthFilter(5)});
                                        frameLayout.addView(this.f[i2], nqh.k(0.0f, 12.0f, 21.0f, 6.0f, 55, -2));
                                        this.f[i2].addTextChangedListener(new eb8(this, (byte) 1));
                                    } else {
                                        EditTextBoldCursor[] editTextBoldCursorArr3 = this.f;
                                        if (i2 == b11) {
                                            editTextBoldCursorArr3[i2].setPadding(0, 0, 0, 0);
                                            this.f[i2].setGravity(19);
                                            frameLayout.addView(this.f[i2], nqh.k(0.0f, 12.0f, 21.0f, 6.0f, -1, -2));
                                            this.f[i2].addTextChangedListener(new tl2(this, (byte) 4));
                                        } else {
                                            editTextBoldCursorArr3[i2].setPadding(0, 0, 0, nm.M(6.0f));
                                            this.f[i2].setGravity(ki6.a0 ? (byte) 5 : b9);
                                            frameLayout.addView(this.f[i2], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                                        }
                                    }
                                    this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ra8
                                        public final /* synthetic */ m b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.widget.TextView.OnEditorActionListener
                                        public final boolean onEditorAction(TextView textView2, int i11, KeyEvent keyEvent) {
                                            byte b13 = b9;
                                            m mVar = this.b;
                                            switch (b13) {
                                                case 0:
                                                    if (i11 == 6) {
                                                        mVar.n.performClick();
                                                        break;
                                                    }
                                                    break;
                                                case 1:
                                                    if (i11 == 6) {
                                                        mVar.O0(false);
                                                        break;
                                                    }
                                                    break;
                                                case 2:
                                                    if (i11 != 6) {
                                                        if (i11 == 5) {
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
                                                    if (i11 == 5) {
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
                                                    } else if (i11 == 6) {
                                                        mVar.n.performClick();
                                                    }
                                                    break;
                                                default:
                                                    if (i11 == 5) {
                                                        int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                        while (true) {
                                                            int i12 = intValue3 + 1;
                                                            EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                            if (i12 < editTextBoldCursorArr5.length) {
                                                                intValue3 = i12 == 4 ? intValue3 + 2 : i12;
                                                                if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                    mVar.f[intValue3].requestFocus();
                                                                }
                                                            }
                                                        }
                                                    } else if (i11 == 6) {
                                                        mVar.n.performClick();
                                                    }
                                                    break;
                                            }
                                            return true;
                                        }
                                    });
                                    if (i2 != b11) {
                                        u9c u9cVar3 = this.G0.invoice;
                                        if (u9cVar3.email_to_provider || u9cVar3.phone_to_provider) {
                                            qzc qzcVar = null;
                                            int i11 = 0;
                                            while (i11 < this.G0.users.size()) {
                                                qzc qzcVar2 = this.G0.users.get(i11);
                                                String str10 = str6;
                                                byte b13 = b11;
                                                byte b14 = b9;
                                                if (qzcVar2.id == this.G0.provider_id) {
                                                    qzcVar = qzcVar2;
                                                }
                                                i11++;
                                                str6 = str10;
                                                b11 = b13;
                                                b9 = b14;
                                            }
                                            b5 = b11;
                                            str3 = str6;
                                            b6 = b9;
                                            String o = qzcVar != null ? hx2.o(qzcVar.first_name, qzcVar.last_name) : str3;
                                            this.Q[1] = new jge(context, this.c1);
                                            cke.Z(this.Q[1], context, R.drawable.greydivider_bottom, aje.V6);
                                            this.U.addView(this.Q[1], nqh.o(-1, -2));
                                            u9c u9cVar4 = this.G0.invoice;
                                            boolean z4 = u9cVar4.email_to_provider;
                                            if (z4 && u9cVar4.phone_to_provider) {
                                                this.Q[1].setText(ki6.Y(2131746950, "PaymentPhoneEmailToProvider", o));
                                            } else {
                                                jge[] jgeVarArr = this.Q;
                                                if (z4) {
                                                    jgeVarArr[1].setText(ki6.Y(2131746968, "PaymentEmailToProvider", o));
                                                } else {
                                                    jgeVarArr[1].setText(ki6.Y(2131746949, "PaymentPhoneToProvider", o));
                                                }
                                            }
                                        } else {
                                            this.O[1] = new yka(context, (Object) null);
                                            this.U.addView(this.O[1], nqh.o(-1, -2));
                                            b5 = b11;
                                            str3 = str6;
                                            b6 = b9;
                                        }
                                        xfe xfeVar = new xfe(context, this.c1);
                                        this.P = xfeVar;
                                        cke.Q(xfeVar, aje.L0(true), cke.M(aje.X5), cke.M(aje.c6));
                                        this.P.f(ki6.L0(2131746935), this.X0, false);
                                        this.U.addView(this.P, nqh.o(-1, -2));
                                        b7 = 10;
                                        this.P.setOnClickListener(new sa8(this, b7));
                                        this.Q[0] = new jge(context, this.c1);
                                        cke.Z(this.Q[0], context, R.drawable.greydivider_bottom, aje.V6);
                                        this.Q[0].setText(ki6.L0(2131746934));
                                        this.U.addView(this.Q[0], nqh.o(-1, -2));
                                    } else {
                                        b5 = b11;
                                        str3 = str6;
                                        b6 = b9;
                                        b7 = 10;
                                    }
                                    i2++;
                                    b4 = b7;
                                    str6 = str3;
                                    i5 = i4;
                                    b11 = b5;
                                    b9 = b6;
                                    i7 = 1;
                                    i = 0;
                                }
                                i9 = 0;
                                if (i9 != 0) {
                                }
                                EditTextBoldCursor[] editTextBoldCursorArr4 = this.f;
                                if (i2 != b11) {
                                }
                                this.f[i2].setTag(Integer.valueOf(i2));
                                this.f[i2].setTextSize(1, 16.0f);
                                cke.D(this.f[i2], aje.B6, getResourceProvider());
                                EditTextBoldCursor editTextBoldCursor4 = this.f[i2];
                                int i102 = aje.A6;
                                cke.X(editTextBoldCursor4, i102, getResourceProvider());
                                this.f[i2].setBackgroundDrawable(null);
                                cke.v(this.f[i2], i102, getResourceProvider());
                                this.f[i2].setCursorSize(nm.M(20.0f));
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
                                this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ra8
                                    public final /* synthetic */ m b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // android.widget.TextView.OnEditorActionListener
                                    public final boolean onEditorAction(TextView textView2, int i112, KeyEvent keyEvent) {
                                        byte b132 = b9;
                                        m mVar = this.b;
                                        switch (b132) {
                                            case 0:
                                                if (i112 == 6) {
                                                    mVar.n.performClick();
                                                    break;
                                                }
                                                break;
                                            case 1:
                                                if (i112 == 6) {
                                                    mVar.O0(false);
                                                    break;
                                                }
                                                break;
                                            case 2:
                                                if (i112 != 6) {
                                                    if (i112 == 5) {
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
                                                if (i112 == 5) {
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
                                                } else if (i112 == 6) {
                                                    mVar.n.performClick();
                                                }
                                                break;
                                            default:
                                                if (i112 == 5) {
                                                    int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                    while (true) {
                                                        int i12 = intValue3 + 1;
                                                        EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                        if (i12 < editTextBoldCursorArr5.length) {
                                                            intValue3 = i12 == 4 ? intValue3 + 2 : i12;
                                                            if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                                mVar.f[intValue3].requestFocus();
                                                            }
                                                        }
                                                    }
                                                } else if (i112 == 6) {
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
                                str6 = str3;
                                i5 = i4;
                                b11 = b5;
                                b9 = b6;
                                i7 = 1;
                                i = 0;
                            }
                            i4 = i5;
                            if (i9 != 0) {
                            }
                            EditTextBoldCursor[] editTextBoldCursorArr42 = this.f;
                            if (i2 != b11) {
                            }
                            this.f[i2].setTag(Integer.valueOf(i2));
                            this.f[i2].setTextSize(1, 16.0f);
                            cke.D(this.f[i2], aje.B6, getResourceProvider());
                            EditTextBoldCursor editTextBoldCursor42 = this.f[i2];
                            int i1022 = aje.A6;
                            cke.X(editTextBoldCursor42, i1022, getResourceProvider());
                            this.f[i2].setBackgroundDrawable(null);
                            cke.v(this.f[i2], i1022, getResourceProvider());
                            this.f[i2].setCursorSize(nm.M(20.0f));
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
                            this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ra8
                                public final /* synthetic */ m b;

                                {
                                    this.b = this;
                                }

                                @Override // android.widget.TextView.OnEditorActionListener
                                public final boolean onEditorAction(TextView textView2, int i112, KeyEvent keyEvent) {
                                    byte b132 = b9;
                                    m mVar = this.b;
                                    switch (b132) {
                                        case 0:
                                            if (i112 == 6) {
                                                mVar.n.performClick();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (i112 == 6) {
                                                mVar.O0(false);
                                                break;
                                            }
                                            break;
                                        case 2:
                                            if (i112 != 6) {
                                                if (i112 == 5) {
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
                                            if (i112 == 5) {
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
                                            } else if (i112 == 6) {
                                                mVar.n.performClick();
                                            }
                                            break;
                                        default:
                                            if (i112 == 5) {
                                                int intValue3 = ((Integer) textView2.getTag()).intValue();
                                                while (true) {
                                                    int i12 = intValue3 + 1;
                                                    EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                    if (i12 < editTextBoldCursorArr5.length) {
                                                        intValue3 = i12 == 4 ? intValue3 + 2 : i12;
                                                        if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                            mVar.f[intValue3].requestFocus();
                                                        }
                                                    }
                                                }
                                            } else if (i112 == 6) {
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
                            str6 = str3;
                            i5 = i4;
                            b11 = b5;
                            b9 = b6;
                            i7 = 1;
                            i = 0;
                        }
                        i4 = i5;
                        EditTextBoldCursor[] editTextBoldCursorArr422 = this.f;
                        if (i2 != b11) {
                        }
                        this.f[i2].setTag(Integer.valueOf(i2));
                        this.f[i2].setTextSize(1, 16.0f);
                        cke.D(this.f[i2], aje.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor422 = this.f[i2];
                        int i10222 = aje.A6;
                        cke.X(editTextBoldCursor422, i10222, getResourceProvider());
                        this.f[i2].setBackgroundDrawable(null);
                        cke.v(this.f[i2], i10222, getResourceProvider());
                        this.f[i2].setCursorSize(nm.M(20.0f));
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
                        this.f[i2].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ra8
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i112, KeyEvent keyEvent) {
                                byte b132 = b9;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i112 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i112 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i112 != 6) {
                                            if (i112 == 5) {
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
                                        if (i112 == 5) {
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
                                        } else if (i112 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i112 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i12 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr5 = mVar.f;
                                                if (i12 < editTextBoldCursorArr5.length) {
                                                    intValue3 = i12 == 4 ? intValue3 + 2 : i12;
                                                    if (((View) editTextBoldCursorArr5[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i112 == 6) {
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
                        str6 = str3;
                        i5 = i4;
                        b11 = b5;
                        b9 = b6;
                        i7 = 1;
                        i = 0;
                    }
                    byte b15 = b11;
                    int i12 = i5;
                    byte b16 = b9;
                    if (this.G0.invoice.name_requested) {
                        i3 = 8;
                        ((ViewGroup) this.f[i12].getParent()).setVisibility(8);
                    } else {
                        i3 = 8;
                    }
                    if (!this.G0.invoice.phone_requested) {
                        ((ViewGroup) this.f[i3].getParent()).setVisibility(i3);
                    }
                    if (!this.G0.invoice.email_requested) {
                        ((ViewGroup) this.f[7].getParent()).setVisibility(i3);
                    }
                    u9cVar = this.G0.invoice;
                    if (!u9cVar.phone_requested) {
                        this.f[b15].setImeOptions(268435462);
                    } else if (u9cVar.email_requested) {
                        this.f[7].setImeOptions(268435462);
                    } else {
                        boolean z5 = u9cVar.name_requested;
                        EditTextBoldCursor[] editTextBoldCursorArr5 = this.f;
                        if (z5) {
                            editTextBoldCursorArr5[i12].setImeOptions(268435462);
                        } else {
                            editTextBoldCursorArr5[5].setImeOptions(268435462);
                        }
                    }
                    ykaVar = this.O[1];
                    if (ykaVar == null) {
                        u9c u9cVar5 = this.G0.invoice;
                        ykaVar.setVisibility((u9cVar5.name_requested || u9cVar5.phone_requested || u9cVar5.email_requested) ? 0 : 8);
                    } else {
                        jge jgeVar = this.Q[1];
                        if (jgeVar != null) {
                            u9c u9cVar6 = this.G0.invoice;
                            jgeVar.setVisibility((u9cVar6.name_requested || u9cVar6.phone_requested || u9cVar6.email_requested) ? 0 : 8);
                        }
                    }
                    zl5 zl5Var = this.M[1];
                    u9c u9cVar7 = this.G0.invoice;
                    zl5Var.setVisibility((!u9cVar7.name_requested || u9cVar7.phone_requested || u9cVar7.email_requested) ? 0 : 8);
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
                    aicVar3 = this.G0.saved_info;
                    if (aicVar3 != null || TextUtils.isEmpty(aicVar3.phone)) {
                        k0(null);
                    } else {
                        k0(this.G0.saved_info.phone);
                    }
                    if (this.f[8].length() == 0) {
                        yed yedVar2 = this.G0;
                        if (yedVar2.invoice.phone_requested && ((aicVar4 = yedVar2.saved_info) == null || TextUtils.isEmpty(aicVar4.phone))) {
                            try {
                                TelephonyManager telephonyManager = (TelephonyManager) org.telegram.messenger.a.b.getSystemService("phone");
                                if (telephonyManager != null) {
                                    str7 = telephonyManager.getSimCountryIso().toUpperCase();
                                }
                            } catch (Exception e3) {
                                tg4.f(e3);
                            }
                            if (str7 != null && (str2 = (String) hashMap.get(str7)) != null && this.a.indexOf(str2) != -1) {
                                this.f[8].setText((CharSequence) this.b.get(str2));
                            }
                        }
                    }
                }
                e = e2;
                tg4.f(e);
                Collections.sort(this.a, new ua((byte) 9));
                b4 = 10;
                this.f = new EditTextBoldCursor[10];
                i2 = i;
                while (i2 < b4) {
                }
                byte b152 = b11;
                int i122 = i5;
                byte b162 = b9;
                if (this.G0.invoice.name_requested) {
                }
                if (!this.G0.invoice.phone_requested) {
                }
                if (!this.G0.invoice.email_requested) {
                }
                u9cVar = this.G0.invoice;
                if (!u9cVar.phone_requested) {
                }
                ykaVar = this.O[1];
                if (ykaVar == null) {
                }
                zl5 zl5Var2 = this.M[1];
                u9c u9cVar72 = this.G0.invoice;
                zl5Var2.setVisibility((!u9cVar72.name_requested || u9cVar72.phone_requested || u9cVar72.email_requested) ? 0 : 8);
                if (!this.G0.invoice.shipping_address_requested) {
                }
                aicVar3 = this.G0.saved_info;
                if (aicVar3 != null) {
                }
                k0(null);
                if (this.f[8].length() == 0) {
                }
            }
        } else {
            String str11 = "";
            int i13 = 3;
            byte b17 = 16;
            byte b18 = 12;
            int i14 = 2131746984;
            if (b10 == 2) {
                vxb vxbVar = this.G0.native_params;
                if (vxbVar != null) {
                    try {
                        JSONObject c2 = twh.c(vxbVar.data);
                        String optString = c2.optString("google_pay_public_key");
                        if (!TextUtils.isEmpty(optString)) {
                            this.O0 = optString;
                        }
                        this.P0 = c2.optString("acquirer_bank_country");
                        this.Q0 = c2.optJSONObject("gpay_parameters");
                    } catch (Exception e4) {
                        tg4.f(e4);
                    }
                }
                if (this.W0 || this.J0 != null) {
                    if (this.O0 != null || this.Q0 != null) {
                        s0(context);
                    }
                    j0(context);
                    this.U.addView(this.S, nqh.o(-1, 50));
                    this.D0 = true;
                    V0(true, true);
                    this.r.setVisibility(0);
                    this.n.setEnabled(false);
                    this.n.getContentView().setVisibility(4);
                    nm.u(context, true);
                    hb8 hb8Var = new hb8(this, context);
                    this.x = hb8Var;
                    hb8Var.getSettings().setJavaScriptEnabled(true);
                    this.x.getSettings().setDomStorageEnabled(true);
                    this.x.getSettings().setSupportZoom(true);
                    this.x.getSettings().setBuiltInZoomControls(true);
                    this.x.getSettings().setDisplayZoomControls(false);
                    this.x.getSettings().setUseWideViewPort(true);
                    this.x.getSettings().setMixedContentMode(0);
                    CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                    this.x.addJavascriptInterface(new PaymentFormActivity$TelegramWebviewProxy(this), "TelegramWebviewProxy");
                    this.x.setWebViewClient(new db8(this, context, (byte) 1));
                    this.U.addView(this.x, nqh.c(-2.0f, -1));
                    this.O[2] = new yka(context, (Object) null);
                    this.U.addView(this.O[2], nqh.o(-1, -2));
                    xfe xfeVar2 = new xfe(context, this.c1);
                    this.P = xfeVar2;
                    cke.Q(xfeVar2, aje.L0(true), cke.M(aje.X5), cke.M(aje.c6));
                    this.P.f(ki6.L0(2131746987), this.Y0, false);
                    this.U.addView(this.P, nqh.o(-1, -2));
                    this.P.setOnClickListener(new sa8(this, (byte) 11));
                    this.Q[0] = new jge(context, this.c1);
                    cke.Z(this.Q[0], context, R.drawable.greydivider_bottom, aje.V6);
                    Y0();
                    this.U.addView(this.Q[0], nqh.o(-1, -2));
                } else {
                    vxb vxbVar2 = this.G0.native_params;
                    if (vxbVar2 != null) {
                        try {
                            JSONObject c3 = twh.c(vxbVar2.data);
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
                                    this.n0 = str11;
                                }
                            }
                            this.o0 = !c3.optBoolean("google_pay_hidden", false);
                        } catch (Exception e5) {
                            tg4.f(e5);
                        }
                    }
                    if (this.o0 && ((!TextUtils.isEmpty(this.n0) && "stripe".equals(this.G0.native_provider)) || this.Q0 != null)) {
                        s0(context);
                    }
                    int i15 = 6;
                    this.f = new EditTextBoldCursor[6];
                    int i16 = 0;
                    while (i16 < i15) {
                        if (i16 == 0) {
                            this.M[0] = new zl5(context, this.c1);
                            cke.h(aje.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(ki6.L0(i14));
                            this.U.addView(this.M[0], nqh.o(-1, -2));
                        } else if (i16 == 4) {
                            this.M[1] = new zl5(context, this.c1);
                            cke.h(aje.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(ki6.L0(2131746993));
                            this.U.addView(this.M[1], nqh.o(-1, -2));
                        }
                        boolean z6 = (i16 == i13 || i16 == 5 || (i16 == 4 && !this.l0)) ? false : true;
                        FrameLayout frameLayout3 = new FrameLayout(context);
                        frameLayout3.setClipChildren(false);
                        int i17 = aje.X5;
                        cke.h(i17, getResourceProvider(), frameLayout3);
                        this.U.addView(frameLayout3, nqh.o(-1, 50));
                        this.f[i16] = new EditTextBoldCursor(context);
                        this.f[i16].setTag(Integer.valueOf(i16));
                        this.f[i16].setTextSize(1, 16.0f);
                        cke.D(this.f[i16], aje.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor5 = this.f[i16];
                        int i18 = aje.A6;
                        cke.X(editTextBoldCursor5, i18, getResourceProvider());
                        this.f[i16].setBackgroundDrawable(null);
                        cke.v(this.f[i16], i18, getResourceProvider());
                        this.f[i16].setCursorSize(nm.M(20.0f));
                        this.f[i16].setCursorWidth(1.5f);
                        if (i16 == 3) {
                            this.f[i16].setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
                            this.f[i16].setInputType(yv7.N1);
                            this.f[i16].setTypeface(Typeface.DEFAULT);
                            this.f[i16].setTransformationMethod(PasswordTransformationMethod.getInstance());
                        } else if (i16 == 0) {
                            this.f[i16].setInputType(3);
                        } else if (i16 == 4) {
                            final byte b19 = 1;
                            this.f[i16].setOnTouchListener(new View.OnTouchListener(this) { // from class: ta8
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
                                                    f03 f03Var = new f03(null, false);
                                                    f03Var.n = true;
                                                    f03Var.r = new ua8(mVar, (byte) 4);
                                                    mVar.presentFragment(f03Var);
                                                    break;
                                                }
                                            } else {
                                                break;
                                            }
                                            break;
                                        default:
                                            if (mVar.getParentActivity() != null) {
                                                if (motionEvent.getAction() == 1) {
                                                    f03 f03Var2 = new f03(null, false);
                                                    f03Var2.n = true;
                                                    f03Var2.r = new ua8(mVar, (byte) 2);
                                                    mVar.presentFragment(f03Var2);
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
                            this.f[i16].setInputType(0);
                        } else {
                            EditTextBoldCursor[] editTextBoldCursorArr6 = this.f;
                            if (i16 == 1) {
                                editTextBoldCursorArr6[i16].setInputType(16386);
                            } else if (i16 == 2) {
                                editTextBoldCursorArr6[i16].setInputType(4097);
                            } else {
                                editTextBoldCursorArr6[i16].setInputType(16385);
                            }
                        }
                        this.f[i16].setImeOptions(268435461);
                        if (i16 == 0) {
                            this.f[i16].setHint(ki6.L0(2131746988));
                        } else if (i16 == 1) {
                            this.f[i16].setHint(ki6.L0(2131746991));
                        } else if (i16 == 2) {
                            this.f[i16].setHint(ki6.L0(2131746989));
                        } else if (i16 == 3) {
                            this.f[i16].setHint(ki6.L0(2131746992));
                        } else if (i16 == 4) {
                            this.f[i16].setHint(ki6.L0(2131746942));
                        } else if (i16 == 5) {
                            this.f[i16].setHint(ki6.L0(2131746932));
                        }
                        if (i16 == 0) {
                            this.f[i16].addTextChangedListener(new ib8(this));
                        } else if (i16 == 1) {
                            this.f[i16].addTextChangedListener(new jb8(this));
                        }
                        int i19 = i14;
                        this.f[i16].setPadding(0, 0, 0, nm.M(6.0f));
                        this.f[i16].setGravity(ki6.a0 ? 5 : 3);
                        frameLayout3.addView(this.f[i16], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b20 = 4;
                        this.f[i16].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ra8
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i112, KeyEvent keyEvent) {
                                byte b132 = b20;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i112 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i112 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i112 != 6) {
                                            if (i112 == 5) {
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
                                        if (i112 == 5) {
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
                                        } else if (i112 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i112 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i123 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i123 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i123 == 4 ? intValue3 + 2 : i123;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i112 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i16 == 3) {
                            this.O[0] = new yka(context, (Object) null);
                            this.U.addView(this.O[0], nqh.o(-1, -2));
                        } else if (i16 == 5) {
                            this.O[2] = new yka(context, (Object) null);
                            this.U.addView(this.O[2], nqh.o(-1, -2));
                            xfe xfeVar3 = new xfe(context, this.c1);
                            this.P = xfeVar3;
                            cke.Q(xfeVar3, aje.L0(true), cke.M(i17), cke.M(aje.c6));
                            this.P.f(ki6.L0(2131746987), this.Y0, false);
                            this.U.addView(this.P, nqh.o(-1, -2));
                            this.P.setOnClickListener(new sa8(this, b18));
                            this.Q[0] = new jge(context, this.c1);
                            cke.Z(this.Q[0], context, R.drawable.greydivider_bottom, aje.V6);
                            Y0();
                            this.U.addView(this.Q[0], nqh.o(-1, -2));
                        } else if (i16 == 0) {
                            j0(context);
                            frameLayout3.addView(this.S, nqh.d(-2, -2.0f, (ki6.a0 ? 3 : 5) | 16, 0.0f, 0.0f, 4.0f, 0.0f));
                        }
                        if (z6) {
                            g82 g82Var2 = new g82(context, (byte) 18);
                            cke.h(i17, getResourceProvider(), g82Var2);
                            this.N.add(g82Var2);
                            frameLayout3.addView(g82Var2, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        if ((i16 == 4 && !this.k0) || ((i16 == 5 && !this.l0) || (i16 == 2 && !this.m0))) {
                            frameLayout3.setVisibility(8);
                        }
                        i16++;
                        i14 = i19;
                        i15 = 6;
                        i13 = 3;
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
                ArrayList<yoc> arrayList = this.I0.shipping_options;
                int size = arrayList == null ? 0 : arrayList.size();
                this.h = new wa9[size];
                int i20 = 0;
                while (i20 < size) {
                    yoc yocVar = this.I0.shipping_options.get(i20);
                    this.h[i20] = new wa9(context);
                    this.h[i20].setTag(Integer.valueOf(i20));
                    cke.Q(this.h[i20], aje.L0(true), cke.M(aje.X5), cke.M(aje.c6));
                    this.h[i20].c(ss6.o(p0(yocVar.prices), " - ", yocVar.title), i20 == 0, i20 != size + (-1));
                    this.h[i20].setOnClickListener(new sa8(this, (byte) 13));
                    this.U.addView(this.h[i20]);
                    i20++;
                }
                this.Q[0] = new jge(context, this.c1);
                cke.Z(this.Q[0], context, R.drawable.greydivider_bottom, aje.V6);
                this.U.addView(this.Q[0], nqh.o(-1, -2));
            } else {
                int i21 = yv7.M1;
                if (b10 == 3) {
                    this.f = new EditTextBoldCursor[2];
                    int i22 = 0;
                    for (int i23 = 2; i22 < i23; i23 = 2) {
                        if (i22 == 0) {
                            z = false;
                            this.M[0] = new zl5(context, this.c1);
                            cke.h(aje.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(ki6.L0(2131746984));
                            this.U.addView(this.M[0], nqh.o(-1, -2));
                        } else {
                            z = false;
                        }
                        FrameLayout frameLayout4 = new FrameLayout(context);
                        frameLayout4.setClipChildren(z);
                        this.U.addView(frameLayout4, nqh.o(-1, 50));
                        int i24 = aje.X5;
                        cke.h(i24, getResourceProvider(), frameLayout4);
                        boolean z8 = i22 != 1;
                        if (z8) {
                            if (i22 != 7 || this.G0.invoice.phone_requested) {
                                if (i22 == 6) {
                                    u9c u9cVar8 = this.G0.invoice;
                                    if (!u9cVar8.phone_requested) {
                                    }
                                }
                            }
                            z8 = false;
                        }
                        if (z8) {
                            g82 g82Var3 = new g82(context, (byte) 15);
                            cke.h(i24, getResourceProvider(), g82Var3);
                            this.N.add(g82Var3);
                            frameLayout4.addView(g82Var3, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        this.f[i22] = new EditTextBoldCursor(context);
                        this.f[i22].setTag(Integer.valueOf(i22));
                        this.f[i22].setTextSize(1, 16.0f);
                        cke.D(this.f[i22], aje.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor6 = this.f[i22];
                        int i25 = aje.A6;
                        cke.X(editTextBoldCursor6, i25, getResourceProvider());
                        this.f[i22].setBackgroundDrawable(null);
                        cke.v(this.f[i22], i25, getResourceProvider());
                        this.f[i22].setCursorSize(nm.M(20.0f));
                        this.f[i22].setCursorWidth(1.5f);
                        EditTextBoldCursor[] editTextBoldCursorArr8 = this.f;
                        if (i22 == 0) {
                            editTextBoldCursorArr8[i22].setOnTouchListener(new q52((byte) 12));
                            this.f[i22].setInputType(0);
                        } else {
                            editTextBoldCursorArr8[i22].setInputType(yv7.M1);
                            this.f[i22].setTypeface(Typeface.DEFAULT);
                        }
                        this.f[i22].setImeOptions(268435462);
                        if (i22 == 0) {
                            EditTextBoldCursor editTextBoldCursor7 = this.f[i22];
                            bic bicVar = this.C0;
                            editTextBoldCursor7.setText(bicVar == null ? str11 : bicVar.title);
                        } else if (i22 == 1) {
                            this.f[i22].setHint(ki6.L0(2131748365));
                            this.f[i22].requestFocus();
                        }
                        this.f[i22].setPadding(0, 0, 0, nm.M(6.0f));
                        this.f[i22].setGravity(ki6.a0 ? 5 : 3);
                        frameLayout4.addView(this.f[i22], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b21 = 0;
                        this.f[i22].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ra8
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView2, int i112, KeyEvent keyEvent) {
                                byte b132 = b21;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i112 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i112 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i112 != 6) {
                                            if (i112 == 5) {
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
                                        if (i112 == 5) {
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
                                        } else if (i112 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i112 == 5) {
                                            int intValue3 = ((Integer) textView2.getTag()).intValue();
                                            while (true) {
                                                int i123 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i123 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i123 == 4 ? intValue3 + 2 : i123;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i112 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i22 == 1) {
                            this.Q[0] = new jge(context, this.c1);
                            jge jgeVar2 = this.Q[0];
                            bic bicVar2 = this.C0;
                            jgeVar2.setText(ki6.Y(2131746971, "PaymentConfirmationMessage", bicVar2 == null ? str11 : bicVar2.title));
                            jge jgeVar3 = this.Q[0];
                            int i26 = aje.V6;
                            cke.Z(jgeVar3, context, R.drawable.greydivider, i26);
                            this.U.addView(this.Q[0], nqh.o(-1, -2));
                            this.R[0] = new rhe(context, this.c1);
                            cke.Q(this.R[0], aje.L0(true), cke.M(i24), cke.M(aje.c6));
                            this.R[0].b(ki6.L0(2131746970), false);
                            this.U.addView(this.R[0], nqh.o(-1, -2));
                            this.R[0].setOnClickListener(new sa8(this, b21));
                            this.Q[1] = new jge(context, this.c1);
                            cke.Z(this.Q[1], context, R.drawable.greydivider_bottom, i26);
                            this.U.addView(this.Q[1], nqh.o(-1, -2));
                        }
                        i22++;
                    }
                } else if (b10 == 4 || b10 == 5) {
                    nb8 nb8Var = new nb8(context);
                    this.b0 = nb8Var;
                    cke.h(aje.X5, getResourceProvider(), nb8Var);
                    xa7 xa7Var = this.R0;
                    if (xa7Var != null) {
                        this.b0.b((TLRPC.TL_messageMediaInvoice) xa7Var.k.media, this.t0);
                    } else {
                        cfd cfdVar = this.H0;
                        if (cfdVar != null) {
                            this.b0.c(cfdVar, this.t0);
                        } else if (this.S0 != null || this.f1 != null) {
                            nb8 nb8Var2 = this.b0;
                            yed yedVar3 = this.G0;
                            nb8Var2.a(yedVar3.title, yedVar3.description, yedVar3.photo, this.t0, yedVar3);
                        }
                    }
                    this.U.addView(this.b0, nqh.o(-1, -2));
                    this.O[0] = new yka(context, (Object) null);
                    this.U.addView(this.O[0], nqh.o(-1, -2));
                    ArrayList arrayList2 = new ArrayList(this.G0.invoice.prices);
                    this.x0 = arrayList2;
                    yoc yocVar2 = this.K0;
                    if (yocVar2 != null) {
                        arrayList2.addAll(yocVar2.prices);
                    }
                    this.V0 = new String[1];
                    for (int i27 = 0; i27 < this.x0.size(); i27++) {
                        mac macVar = (mac) this.x0.get(i27);
                        vge vgeVar = new vge(context);
                        cke.h(aje.X5, getResourceProvider(), vgeVar);
                        vgeVar.a(macVar.label, ki6.D0().p(macVar.amount, this.G0.invoice.currency), false);
                        this.U.addView(vgeVar);
                    }
                    if (this.y0 == 5 && this.L0 != null) {
                        vge vgeVar2 = new vge(context);
                        cke.h(aje.X5, getResourceProvider(), vgeVar2);
                        vgeVar2.a(ki6.L0(2131746922), ki6.D0().p(this.L0.longValue(), this.G0.invoice.currency), false);
                        this.U.addView(vgeVar2);
                    }
                    vge vgeVar3 = new vge(context);
                    this.V = vgeVar3;
                    int i28 = aje.X5;
                    cke.h(i28, getResourceProvider(), vgeVar3);
                    this.V0[0] = p0(this.x0);
                    this.V.a(ki6.L0(2131746918), this.V0[0], true);
                    float f = 14.0f;
                    if (this.y0 == 4 && (this.G0.invoice.flags & 256) != 0) {
                        FrameLayout frameLayout5 = new FrameLayout(context);
                        frameLayout5.setClipChildren(false);
                        cke.h(i28, getResourceProvider(), frameLayout5);
                        this.U.addView(frameLayout5, nqh.o(-1, this.G0.invoice.suggested_tip_amounts.isEmpty() ? 40 : 78));
                        frameLayout5.setOnClickListener(new sa8(this, (byte) 1));
                        vge vgeVar4 = new vge(context);
                        cke.h(i28, getResourceProvider(), vgeVar4);
                        vgeVar4.a(ki6.L0(2131746921), str11, false);
                        frameLayout5.addView(vgeVar4);
                        this.f = new EditTextBoldCursor[]{new EditTextBoldCursor(context)};
                        this.f[0].setTag(0);
                        this.f[0].setTextSize(1, 16.0f);
                        EditTextBoldCursor editTextBoldCursor8 = this.f[0];
                        int i29 = aje.t6;
                        cke.D(editTextBoldCursor8, i29, getResourceProvider());
                        cke.X(this.f[0], i29, getResourceProvider());
                        this.f[0].setBackgroundDrawable(null);
                        cke.v(this.f[0], aje.A6, getResourceProvider());
                        this.f[0].setCursorSize(nm.M(20.0f));
                        this.f[0].setCursorWidth(1.5f);
                        this.f[0].setInputType(3);
                        this.f[0].setImeOptions(268435462);
                        this.f[0].setHint(ki6.D0().p(0L, this.G0.invoice.currency));
                        this.f[0].setPadding(0, 0, 0, nm.M(6.0f));
                        this.f[0].setGravity(ki6.a0 ? 3 : 5);
                        frameLayout5.addView(this.f[0], nqh.d(-1, -2.0f, 51, 21.0f, 9.0f, 21.0f, 1.0f));
                        this.f[0].addTextChangedListener(new xa8(this));
                        this.f[0].setOnEditorActionListener(new xi((byte) 4));
                        this.f[0].requestFocus();
                        if (!this.G0.invoice.suggested_tip_amounts.isEmpty()) {
                            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
                            horizontalScrollView.setHorizontalScrollBarEnabled(false);
                            horizontalScrollView.setVerticalScrollBarEnabled(false);
                            horizontalScrollView.setClipToPadding(false);
                            horizontalScrollView.setPadding(nm.M(21.0f), 0, nm.M(21.0f), 0);
                            horizontalScrollView.setFillViewport(true);
                            frameLayout5.addView(horizontalScrollView, nqh.d(-1, 30.0f, 51, 0.0f, 44.0f, 0.0f, 0.0f));
                            int[] iArr = new int[1];
                            int[] iArr2 = new int[1];
                            int size2 = this.G0.invoice.suggested_tip_amounts.size();
                            ya8 ya8Var = new ya8(context, size2, iArr, iArr2);
                            this.w0 = ya8Var;
                            ya8Var.setOrientation(0);
                            horizontalScrollView.addView(this.w0, nqh.x(-1, 30, 51));
                            int themedColor = getThemedColor(aje.Ni);
                            int i30 = 0;
                            while (i30 < size2) {
                                boolean z9 = ki6.a0;
                                yed yedVar4 = this.G0;
                                long longValue = z9 ? yedVar4.invoice.suggested_tip_amounts.get((size2 - i30) - 1).longValue() : yedVar4.invoice.suggested_tip_amounts.get(i30).longValue();
                                String p = ki6.D0().p(longValue, this.G0.invoice.currency);
                                TextView k = g59.k(context, 1, f);
                                k.setTypeface(nm.o());
                                k.setLines(1);
                                k.setTag(Long.valueOf(longValue));
                                k.setMaxLines(1);
                                k.setText(p);
                                k.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
                                cke.X(k, aje.T8, getResourceProvider());
                                k.setBackground(aje.Z(nm.M(15.0f), themedColor & 536870911));
                                k.setSingleLine(true);
                                k.setGravity(17);
                                this.w0.addView(k, nqh.t(-2, -1, 19, 0, 0, i30 != size2 + (-1) ? 9 : 0, 0));
                                int[] iArr3 = iArr2;
                                k.setOnClickListener(new uh(this, k, longValue, (byte) 5));
                                int M = nm.M(30.0f) + ((int) Math.ceil(k.getPaint().measureText(p)));
                                k.setTag(R.id.width_tag, Integer.valueOf(M));
                                iArr[0] = Math.max(iArr[0], M);
                                iArr3[0] = iArr3[0] + M;
                                i30++;
                                iArr2 = iArr3;
                                f = 14.0f;
                            }
                        }
                    }
                    this.U.addView(this.V);
                    this.O[2] = new yka(context, (Object) null);
                    cke.Z(this.O[2], context, R.drawable.greydivider_bottom, aje.V6);
                    this.U.addView(this.O[2], nqh.o(-1, -2));
                    this.c0[0] = new za8(context);
                    cke.Q(this.c0[0], aje.L0(true), cke.M(aje.X5), cke.M(aje.c6));
                    ege egeVar = this.c0[0];
                    String str12 = this.B0;
                    egeVar.b(R.drawable.msg_payment_card, (str12 == null || str12.length() <= 1) ? this.B0 : this.B0.substring(0, 1).toUpperCase() + this.B0.substring(1), ki6.L0(2131746979), true);
                    int i31 = ((this.Z0 || this.a1) && ((str = this.B0) == null || str.length() <= 1)) ? 8 : 0;
                    this.c0[0].setVisibility(i31);
                    this.U.addView(this.c0[0]);
                    if (this.y0 == 4) {
                        this.c0[0].setOnClickListener(new sa8(this, (byte) 2));
                    }
                    qzc qzcVar3 = null;
                    for (int i32 = 0; i32 < this.G0.users.size(); i32++) {
                        qzc qzcVar4 = this.G0.users.get(i32);
                        if (qzcVar4.id == this.G0.provider_id) {
                            qzcVar3 = qzcVar4;
                        }
                    }
                    char c4 = 1;
                    this.c0[1] = new ege(context);
                    ege egeVar2 = this.c0[1];
                    wu9 L0 = aje.L0(true);
                    int i33 = aje.X5;
                    yje M2 = cke.M(i33);
                    int i34 = aje.c6;
                    cke.Q(egeVar2, L0, M2, cke.M(i34));
                    if (qzcVar3 != null) {
                        ege egeVar3 = this.c0[1];
                        String o2 = hx2.o(qzcVar3.first_name, qzcVar3.last_name);
                        String L02 = ki6.L0(2131746974);
                        h7e h7eVar = this.M0;
                        egeVar3.b(R.drawable.msg_payment_provider, o2, L02, ((h7eVar == null || (h7eVar.info.shipping_address == null && this.K0 == null)) && ((aicVar2 = this.G0.saved_info) == null || aicVar2.shipping_address == null)) ? false : true);
                        c4 = 1;
                        this.U.addView(this.c0[1]);
                        str11 = o2;
                    }
                    this.c0[c4].setVisibility(qzcVar3 != null ? i31 : 8);
                    h7e h7eVar2 = this.M0;
                    if (h7eVar2 == null) {
                        if (this.Z0) {
                            yed yedVar5 = this.G0;
                            if (yedVar5 != null) {
                                aicVar = yedVar5.saved_info;
                            }
                        }
                        if (this.y0 == 4) {
                            this.J = !this.Z0;
                            if (this.f1 instanceof z4c) {
                                this.J = true;
                            }
                            this.a0 = new kb8(this, context);
                            View view = new View(context);
                            cke.R(view, aje.d0(getThemedColor(i34), 2, -1), null, cke.M(i34), this.c1);
                            this.a0.addView(view, nqh.c(-1.0f, -1));
                            frameLayout2.addView(this.a0, nqh.e(-1, 48, 80));
                            this.a0.setOnClickListener(new vy5(this, str11, (byte) 19));
                            TextView textView2 = new TextView(context);
                            this.Y = textView2;
                            int i35 = aje.Oi;
                            cke.X(textView2, i35, getResourceProvider());
                            this.Y.setText(ki6.Z(2131746976, this.V0[0]));
                            this.Y.setTextSize(1, 14.0f);
                            this.Y.setGravity(17);
                            this.Y.setTypeface(nm.o());
                            this.a0.addView(this.Y, nqh.c(-1.0f, -1));
                            ry2 ry2Var2 = new ry2(context, 0);
                            this.s = ry2Var2;
                            ry2Var2.setVisibility(4);
                            int themedColor2 = getThemedColor(i35);
                            this.s.a(805306367 & themedColor2, themedColor2);
                            this.a0.addView(this.s, nqh.c(-1.0f, -1));
                            this.a0.a(this.J, false);
                            this.Y.setAlpha(!this.J ? 0.8f : 1.0f);
                            this.n.setEnabled(false);
                            this.n.getContentView().setVisibility(4);
                            nm.u(context, true);
                            try {
                                cb8 cb8Var = new cb8(context);
                                this.x = cb8Var;
                                cb8Var.setBackgroundColor(-1);
                                this.x.getSettings().setJavaScriptEnabled(true);
                                this.x.getSettings().setDomStorageEnabled(true);
                                this.x.getSettings().setSupportZoom(true);
                                this.x.getSettings().setBuiltInZoomControls(true);
                                this.x.getSettings().setDisplayZoomControls(false);
                                this.x.getSettings().setUseWideViewPort(true);
                                this.x.getSettings().setMixedContentMode(0);
                                CookieManager.getInstance().setAcceptThirdPartyCookies(this.x, true);
                                this.x.setWebViewClient(new db8(this, context, (byte) 0));
                            } catch (Exception e6) {
                                tg4.f(e6);
                            }
                            this.Z = null;
                            if (this.G0.invoice.terms_url != null) {
                                je9 je9Var = new je9(context, getResourceProvider());
                                this.Z = je9Var;
                                je9Var.setChecked(this.J);
                                if (TextUtils.isEmpty(this.t0)) {
                                    String L03 = ki6.L0(2131746981);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L03);
                                    int indexOf = L03.indexOf(42);
                                    int lastIndexOf = L03.lastIndexOf(42);
                                    spannableStringBuilder = spannableStringBuilder2;
                                    spannableStringBuilder = spannableStringBuilder2;
                                    if (indexOf != -1 && lastIndexOf != -1) {
                                        SpannableString spannableString = new SpannableString(L03.substring(indexOf + 1, lastIndexOf));
                                        spannableString.setSpan(new h3f(this.G0.invoice.terms_url), 0, spannableString.length(), 33);
                                        int i36 = lastIndexOf + 1;
                                        spannableStringBuilder2.replace(indexOf, i36, (CharSequence) spannableString);
                                        L03.substring(0, indexOf);
                                        spannableString.toString();
                                        L03.substring(i36);
                                        spannableStringBuilder = spannableStringBuilder2;
                                    }
                                } else {
                                    String L04 = ki6.L0(2131746982);
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(L04);
                                    int indexOf2 = L04.indexOf(42);
                                    int lastIndexOf2 = L04.lastIndexOf(42);
                                    if (indexOf2 != -1 && lastIndexOf2 != -1) {
                                        SpannableString spannableString2 = new SpannableString(L04.substring(indexOf2 + 1, lastIndexOf2));
                                        spannableString2.setSpan(new h3f(this.G0.invoice.terms_url), 0, spannableString2.length(), 33);
                                        int i37 = lastIndexOf2 + 1;
                                        spannableStringBuilder3.replace(indexOf2, i37, (CharSequence) spannableString2);
                                        L04 = L04.substring(0, indexOf2) + ((Object) spannableString2) + L04.substring(i37);
                                    }
                                    int indexOf3 = L04.indexOf("%1$s");
                                    spannableStringBuilder = spannableStringBuilder3;
                                    if (indexOf3 != -1) {
                                        spannableStringBuilder3.replace(indexOf3, indexOf3 + 4, (CharSequence) this.t0);
                                        spannableStringBuilder3.setSpan(new a3f(nm.o()), indexOf3, this.t0.length() + indexOf3, 33);
                                        spannableStringBuilder = spannableStringBuilder3;
                                    }
                                }
                                this.Z.setText(spannableStringBuilder);
                                je9 je9Var2 = this.Z;
                                int i38 = aje.X5;
                                int themedColor3 = getThemedColor(i38);
                                int i39 = aje.c6;
                                cke.R(je9Var2, aje.e0(themedColor3, getThemedColor(i39)), cke.M(i38), cke.M(i39), getResourceProvider());
                                this.Z.setOnClickListener(new sa8(this, (byte) 7));
                                frameLayout2.addView(this.Z, nqh.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 48.0f));
                            }
                            WebView webView = this.x;
                            if (webView != null) {
                                frameLayout2.addView(webView, nqh.c(-1.0f, -1));
                                this.x.setVisibility(8);
                            }
                        }
                        this.O[1] = new yka(context, (Object) null);
                        cke.Z(this.O[1], context, R.drawable.greydivider_bottom, aje.V6);
                        if (i31 == 0 && this.y0 == 4 && this.M0 == null && ((yedVar = this.G0) == null || yedVar.saved_info == null)) {
                            c = 1;
                            this.O[1].setVisibility(i31);
                        } else {
                            c = 1;
                        }
                        this.U.addView(this.O[c], nqh.o(-1, -2));
                    } else {
                        aicVar = h7eVar2.info;
                    }
                    this.c0[2] = new ege(context);
                    this.c0[2].setVisibility(8);
                    this.U.addView(this.c0[2]);
                    if (aicVar.shipping_address != null) {
                        this.c0[2].setVisibility(0);
                        byte b22 = this.y0;
                        ege[] egeVarArr = this.c0;
                        if (b22 == 4) {
                            cke.Q(egeVarArr[2], aje.L0(true), cke.M(i33), cke.M(i34));
                            b = 3;
                            this.c0[2].setOnClickListener(new sa8(this, b));
                        } else {
                            b = 3;
                            cke.h(i33, getResourceProvider(), egeVarArr[2]);
                        }
                    } else {
                        b = 3;
                    }
                    this.c0[b] = new ege(context);
                    this.c0[b].setVisibility(8);
                    this.U.addView(this.c0[b]);
                    if (aicVar.name != null) {
                        this.c0[b].setVisibility(0);
                        byte b23 = this.y0;
                        ege[] egeVarArr2 = this.c0;
                        b2 = 4;
                        if (b23 == 4) {
                            cke.Q(egeVarArr2[b], aje.L0(true), cke.M(i33), cke.M(i34));
                            this.c0[b].setOnClickListener(new sa8(this, b2));
                        } else {
                            cke.h(i33, getResourceProvider(), egeVarArr2[b]);
                        }
                    } else {
                        b2 = 4;
                    }
                    this.c0[b2] = new ege(context);
                    this.c0[b2].setVisibility(8);
                    this.U.addView(this.c0[b2]);
                    if (aicVar.phone != null) {
                        this.c0[b2].setVisibility(0);
                        byte b24 = this.y0;
                        ege[] egeVarArr3 = this.c0;
                        if (b24 == b2) {
                            cke.Q(egeVarArr3[b2], aje.L0(true), cke.M(i33), cke.M(i34));
                            b3 = 5;
                            this.c0[b2].setOnClickListener(new sa8(this, b3));
                        } else {
                            b3 = 5;
                            cke.h(i33, getResourceProvider(), egeVarArr3[b2]);
                        }
                    } else {
                        b3 = 5;
                    }
                    this.c0[b3] = new ege(context);
                    this.c0[b3].setVisibility(8);
                    this.U.addView(this.c0[b3]);
                    if (aicVar.email != null) {
                        this.c0[b3].setVisibility(0);
                        byte b25 = this.y0;
                        ege[] egeVarArr4 = this.c0;
                        if (b25 == 4) {
                            cke.Q(egeVarArr4[b3], aje.L0(true), cke.M(i33), cke.M(i34));
                            this.c0[b3].setOnClickListener(new sa8(this, (byte) 6));
                        } else {
                            cke.h(i33, getResourceProvider(), egeVarArr4[b3]);
                        }
                    }
                    if (this.K0 != null) {
                        this.c0[6] = new ege(context);
                        cke.h(i33, getResourceProvider(), this.c0[6]);
                        this.c0[6].b(R.drawable.msg_payment_delivery, this.K0.title, ki6.L0(2131746973), false);
                        this.U.addView(this.c0[6]);
                    }
                    P0(aicVar);
                    if (this.y0 == 4) {
                    }
                    this.O[1] = new yka(context, (Object) null);
                    cke.Z(this.O[1], context, R.drawable.greydivider_bottom, aje.V6);
                    if (i31 == 0) {
                    }
                    c = 1;
                    this.U.addView(this.O[c], nqh.o(-1, -2));
                } else if (b10 == 6) {
                    by3 by3Var = new by3(context);
                    this.W = by3Var;
                    by3Var.a(ki6.L0(2131747012));
                    by3 by3Var2 = this.W;
                    int i40 = aje.X5;
                    cke.h(i40, getResourceProvider(), by3Var2);
                    EditTextBoldCursor textView3 = this.W.getTextView();
                    textView3.setInputType(3);
                    textView3.setImeOptions(6);
                    final byte b26 = 1;
                    textView3.setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ra8
                        public final /* synthetic */ m b;

                        {
                            this.b = this;
                        }

                        @Override // android.widget.TextView.OnEditorActionListener
                        public final boolean onEditorAction(TextView textView22, int i112, KeyEvent keyEvent) {
                            byte b132 = b26;
                            m mVar = this.b;
                            switch (b132) {
                                case 0:
                                    if (i112 == 6) {
                                        mVar.n.performClick();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (i112 == 6) {
                                        mVar.O0(false);
                                        break;
                                    }
                                    break;
                                case 2:
                                    if (i112 != 6) {
                                        if (i112 == 5) {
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
                                    if (i112 == 5) {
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
                                    } else if (i112 == 6) {
                                        mVar.n.performClick();
                                    }
                                    break;
                                default:
                                    if (i112 == 5) {
                                        int intValue3 = ((Integer) textView22.getTag()).intValue();
                                        while (true) {
                                            int i123 = intValue3 + 1;
                                            EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                            if (i123 < editTextBoldCursorArr52.length) {
                                                intValue3 = i123 == 4 ? intValue3 + 2 : i123;
                                                if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                    mVar.f[intValue3].requestFocus();
                                                }
                                            }
                                        }
                                    } else if (i112 == 6) {
                                        mVar.n.performClick();
                                    }
                                    break;
                            }
                            return true;
                        }
                    });
                    textView3.addTextChangedListener(new eb8(this, (byte) 0));
                    this.U.addView(this.W, nqh.o(-1, -2));
                    this.Q[2] = new jge(context, this.c1);
                    cke.Z(this.Q[2], context, R.drawable.greydivider, aje.V6);
                    this.U.addView(this.Q[2], nqh.o(-1, -2));
                    this.R[1] = new rhe(context, this.c1);
                    rhe rheVar = this.R[1];
                    wu9 L05 = aje.L0(true);
                    yje M3 = cke.M(i40);
                    int i41 = aje.c6;
                    cke.Q(rheVar, L05, M3, cke.M(i41));
                    rhe rheVar2 = this.R[1];
                    int i42 = aje.A6;
                    rheVar2.setTag(Integer.valueOf(i42));
                    cke.X(this.R[1].getTextView(), i42, getResourceProvider());
                    this.R[1].b(ki6.L0(2131745682), true);
                    this.U.addView(this.R[1], nqh.o(-1, -2));
                    this.R[1].setOnClickListener(new sa8(this, (byte) 8));
                    this.R[0] = new rhe(context, this.c1);
                    cke.Q(this.R[0], aje.L0(true), cke.M(i40), cke.M(i41));
                    rhe rheVar3 = this.R[0];
                    int i43 = aje.j7;
                    rheVar3.setTag(Integer.valueOf(i43));
                    cke.X(this.R[0].getTextView(), i43, getResourceProvider());
                    this.R[0].b(ki6.L0(2131754944), false);
                    this.U.addView(this.R[0], nqh.o(-1, -2));
                    this.R[0].setOnClickListener(new sa8(this, b11));
                    this.f = new EditTextBoldCursor[3];
                    int i44 = 0;
                    for (int i45 = 3; i44 < i45; i45 = 3) {
                        if (i44 == 0) {
                            this.M[0] = new zl5(context, this.c1);
                            cke.h(aje.X5, getResourceProvider(), this.M[0]);
                            this.M[0].setText(ki6.L0(2131746951));
                            this.U.addView(this.M[0], nqh.o(-1, -2));
                        } else if (i44 == 2) {
                            this.M[1] = new zl5(context, this.c1);
                            cke.h(aje.X5, getResourceProvider(), this.M[1]);
                            this.M[1].setText(ki6.L0(2131746955));
                            this.U.addView(this.M[1], nqh.o(-1, -2));
                        }
                        FrameLayout frameLayout6 = new FrameLayout(context);
                        frameLayout6.setClipChildren(false);
                        this.U.addView(frameLayout6, nqh.o(-1, 50));
                        int i46 = aje.X5;
                        cke.h(i46, getResourceProvider(), frameLayout6);
                        if (i44 == 0) {
                            g82 g82Var4 = new g82(context, b17);
                            cke.h(i46, getResourceProvider(), g82Var4);
                            this.N.add(g82Var4);
                            frameLayout6.addView(g82Var4, new FrameLayout.LayoutParams(-1, 1, 83));
                        }
                        this.f[i44] = new EditTextBoldCursor(context);
                        this.f[i44].setTag(Integer.valueOf(i44));
                        this.f[i44].setTextSize(1, 16.0f);
                        cke.D(this.f[i44], aje.B6, getResourceProvider());
                        EditTextBoldCursor editTextBoldCursor9 = this.f[i44];
                        int i47 = aje.A6;
                        cke.X(editTextBoldCursor9, i47, getResourceProvider());
                        this.f[i44].setBackgroundDrawable(null);
                        cke.v(this.f[i44], i47, getResourceProvider());
                        this.f[i44].setCursorSize(nm.M(20.0f));
                        this.f[i44].setCursorWidth(1.5f);
                        if (i44 == 0 || i44 == 1) {
                            this.f[i44].setInputType(i21);
                            this.f[i44].setTypeface(Typeface.DEFAULT);
                            this.f[i44].setImeOptions(268435461);
                        } else {
                            this.f[i44].setInputType(33);
                            this.f[i44].setImeOptions(268435462);
                        }
                        if (i44 == 0) {
                            this.f[i44].setHint(ki6.L0(2131746954));
                            this.f[i44].requestFocus();
                        } else if (i44 == 1) {
                            this.f[i44].setHint(ki6.L0(2131746952));
                        } else if (i44 == 2) {
                            this.f[i44].setHint(ki6.L0(2131746957));
                        }
                        this.f[i44].setPadding(0, 0, 0, nm.M(6.0f));
                        this.f[i44].setGravity(ki6.a0 ? 5 : 3);
                        frameLayout6.addView(this.f[i44], nqh.d(-1, -2.0f, 51, 21.0f, 12.0f, 21.0f, 6.0f));
                        final byte b27 = 2;
                        this.f[i44].setOnEditorActionListener(new TextView.OnEditorActionListener(this) { // from class: ra8
                            public final /* synthetic */ m b;

                            {
                                this.b = this;
                            }

                            @Override // android.widget.TextView.OnEditorActionListener
                            public final boolean onEditorAction(TextView textView22, int i112, KeyEvent keyEvent) {
                                byte b132 = b27;
                                m mVar = this.b;
                                switch (b132) {
                                    case 0:
                                        if (i112 == 6) {
                                            mVar.n.performClick();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (i112 == 6) {
                                            mVar.O0(false);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        if (i112 != 6) {
                                            if (i112 == 5) {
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
                                        if (i112 == 5) {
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
                                        } else if (i112 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                    default:
                                        if (i112 == 5) {
                                            int intValue3 = ((Integer) textView22.getTag()).intValue();
                                            while (true) {
                                                int i123 = intValue3 + 1;
                                                EditTextBoldCursor[] editTextBoldCursorArr52 = mVar.f;
                                                if (i123 < editTextBoldCursorArr52.length) {
                                                    intValue3 = i123 == 4 ? intValue3 + 2 : i123;
                                                    if (((View) editTextBoldCursorArr52[intValue3].getParent()).getVisibility() == 0) {
                                                        mVar.f[intValue3].requestFocus();
                                                    }
                                                }
                                            }
                                        } else if (i112 == 6) {
                                            mVar.n.performClick();
                                        }
                                        break;
                                }
                                return true;
                            }
                        });
                        if (i44 == 1) {
                            this.Q[0] = new jge(context, this.c1);
                            this.Q[0].setText(ki6.L0(2131746953));
                            cke.Z(this.Q[0], context, R.drawable.greydivider, aje.V6);
                            this.U.addView(this.Q[0], nqh.o(-1, -2));
                        } else if (i44 == 2) {
                            this.Q[1] = new jge(context, this.c1);
                            this.Q[1].setText(ki6.L0(2131746956));
                            cke.Z(this.Q[1], context, R.drawable.greydivider_bottom, aje.V6);
                            this.U.addView(this.Q[1], nqh.o(-1, -2));
                        }
                        i44++;
                        i21 = yv7.M1;
                    }
                    X0();
                }
            }
        }
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r0) {
            yed yedVar = this.G0;
            yedVar.password_missing = false;
            yedVar.can_save_credentials = true;
            Y0();
            return;
        }
        if (i == yv7.t0) {
            yed yedVar2 = this.G0;
            yedVar2.password_missing = true;
            yedVar2.can_save_credentials = false;
            Y0();
            return;
        }
        if (i == yv7.c1) {
            this.e1 = true;
            removeSelfFromStack();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final wie getResourceProvider() {
        return this.c1;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.I, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        if (this.f != null) {
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    break;
                }
                arrayList.add(new eke((View) editTextBoldCursorArr[i].getParent(), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                i++;
            }
        } else {
            arrayList.add(new eke((View) null, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.A6));
            arrayList.add(new eke((View) null, TLObject.FLAG_23, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.B6));
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.length; i2++) {
            }
        }
        int i3 = 0;
        while (true) {
            zl5[] zl5VarArr = this.M;
            if (i3 >= zl5VarArr.length) {
                break;
            }
            arrayList.add(new eke(zl5VarArr[i3], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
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
            arrayList.add(new eke((View) arrayList2.get(i6), 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
            i6++;
        }
        int i7 = 1;
        arrayList.add(new eke(this.P, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.G6));
        arrayList.add(new eke(this.P, 0, new Class[]{xfe.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, aje.H6));
        for (int i8 = 0; i8 < this.R.length; i8++) {
        }
        arrayList.add(new eke(this.Y, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m6));
        while (true) {
            ege[] egeVarArr = this.c0;
            if (i7 >= egeVarArr.length) {
                arrayList.add(new eke(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
                arrayList.add(new eke(this.a0, TLObject.FLAG_28, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.c6));
                return arrayList;
            }
            arrayList.add(new eke(egeVarArr[i7], 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.X5));
            i7++;
        }
    }

    public final void i0() {
        if (b6f.h(this.currentAccount).y != null && b6f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
            b6f.h(this.currentAccount).y = null;
            b6f.h(this.currentAccount).u(false);
        }
        if (b6f.h(this.currentAccount).y != null) {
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
        wkd wkdVar = new wkd();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wkdVar, new me5(this, obj, wkdVar, (byte) 27), (this.a1 ? 8 : 0) | 2);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return this.K;
    }

    public final void j0(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        wu9 L0 = aje.L0(true);
        yje M = cke.M(aje.X5);
        yje M2 = cke.M(aje.c6);
        frameLayout.setBackground(L0);
        cke.j(frameLayout, L0, M, M2, null);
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
        this.S.addView(this.T, nqh.c(48.0f, -1));
        this.T.setOnClickListener(new sa8(this, (byte) 14));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setWeightSum(2.0f);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(1);
        linearLayout.setDuplicateParentStateEnabled(true);
        this.T.addView(linearLayout, nqh.c(-1.0f, -1));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setDuplicateParentStateEnabled(true);
        imageView.setImageResource(R.drawable.buy_with_googlepay_button_content);
        linearLayout.addView(imageView, nqh.l(1.0f, -1, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView2.setDuplicateParentStateEnabled(true);
        imageView2.setImageResource(R.drawable.googlepay_button_overlay);
        this.T.addView(imageView2, nqh.c(-1.0f, -1));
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
                    str = sf8.i(telephonyManager.getLine1Number(), false);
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
            tg4.g(e, true);
        }
    }

    public final long m0() {
        l4c l4cVar = this.f1;
        if (!(l4cVar instanceof z4c)) {
            return 0L;
        }
        m8c m8cVar = ((z4c) l4cVar).purpose;
        if (m8cVar instanceof s8c) {
            return ((s8c) m8cVar).stars;
        }
        if (m8cVar instanceof u8c) {
            return ((u8c) m8cVar).stars;
        }
        if (m8cVar instanceof t8c) {
            return ((t8c) m8cVar).stars;
        }
        return 0L;
    }

    public final long n0() {
        p5c p5cVar;
        l4c l4cVar = this.f1;
        if (!(l4cVar instanceof z4c)) {
            return 0L;
        }
        m8c m8cVar = ((z4c) l4cVar).purpose;
        if (m8cVar instanceof s8c) {
            b9c b9cVar = ((s8c) m8cVar).user_id;
            if (b9cVar != null) {
                return b9cVar.user_id;
            }
            return 0L;
        }
        if (!(m8cVar instanceof t8c) || (p5cVar = ((t8c) m8cVar).boost_peer) == null) {
            return 0L;
        }
        return fj3.m(p5cVar);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String o0(ArrayList arrayList) {
        String str;
        double d;
        long j = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            j += ((mac) arrayList.get(i)).amount;
        }
        ki6.D0();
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
            nm.h3(new lb5((Object) this, i2, (Object) intent, (byte) 25));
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
        yv7.f(this.currentAccount).b(this, yv7.r0);
        yv7.f(this.currentAccount).b(this, yv7.t0);
        if (this.y0 != 4 || this.Z0) {
            yv7.f(this.currentAccount).a(this, yv7.c1);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        lb8 lb8Var = this.X;
        if (lb8Var != null) {
            lb8Var.t();
        }
        int i = 0;
        nm.u(getParentActivity(), false);
        if (!this.e1) {
            this.j1 = 2;
            if (this.d1 != null) {
                jr5 jr5Var = this.parentLayout;
                if (jr5Var != null && jr5Var.getFragmentStack() != null) {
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
        yv7.f(this.currentAccount).n(this, yv7.r0);
        yv7.f(this.currentAccount).n(this, yv7.t0);
        if (this.y0 != 4 || this.Z0) {
            yv7.f(this.currentAccount).n(this, yv7.c1);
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
                tg4.g(e, true);
            }
        }
        try {
            byte b = this.y0;
            if ((b == 2 || b == 6) && (fna.q.length() == 0 || fna.y)) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                nm.j2();
            }
        } catch (Throwable th) {
            tg4.g(th, true);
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
            } else if (fna.q.length() == 0 || fna.y) {
                getParentActivity().getWindow().clearFlags(TLObject.FLAG_13);
                nm.j2();
            }
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ScrollView scrollView = this.I;
            if (scrollView != null) {
                nm.z3(scrollView, getThemedColor(aje.m8));
            }
            if (this.f == null) {
                return;
            }
            getThemedColor(aje.A6);
            int i = 0;
            while (true) {
                EditTextBoldCursor[] editTextBoldCursorArr = this.f;
                if (i >= editTextBoldCursorArr.length) {
                    return;
                }
                EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[i];
                if (editTextBoldCursor != null) {
                    cke.l(editTextBoldCursor, 30, aje.A6, this.c1);
                }
                i++;
            }
        } catch (Exception e) {
            tg4.g(e, true);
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
                zhc zhcVar = this.J0;
                if (zhcVar != null) {
                    String str = zhcVar.url;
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
            nm.i3(new qa8(this, b2), 100L);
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
            j += ((mac) arrayList.get(i)).amount;
        }
        Long l = this.L0;
        if (l != null) {
            j += l.longValue();
        }
        return ki6.D0().p(j, this.G0.invoice.currency);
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
            lb8 lb8Var = this.X;
            if (lb8Var != null) {
                lb8Var.N(this.M0);
                finishFragment();
                return;
            }
            if (this.G0.invoice.flexible) {
                i = 1;
            } else if (this.C0 == null && this.A0 == null) {
                i = 2;
            } else {
                if (b6f.h(this.currentAccount).y != null && b6f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                    b6f.h(this.currentAccount).y = null;
                    b6f.h(this.currentAccount).u(false);
                }
                i = b6f.h(this.currentAccount).y != null ? 4 : 3;
            }
            if (i == 2 && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                U0(new qa8(this, b3));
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
                    if (b6f.h(this.currentAccount).y != null && b6f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                        b6f.h(this.currentAccount).y = null;
                        b6f.h(this.currentAccount).u(false);
                    }
                    if (b6f.h(this.currentAccount).y == null) {
                        i2 = 3;
                    }
                } else {
                    i2 = 2;
                }
                if (i2 != 2 && this.B0 == null && this.C0 == null && this.A0 == null && !this.G0.additional_methods.isEmpty()) {
                    U0(new qa8(this, b3));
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
            yed yedVar = this.G0;
            if (yedVar.password_missing && (z = this.Y0)) {
                m mVar3 = new m(this.f1, yedVar, this.R0, this.S0, 6, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, z, this.N0, this.v0, this.a1);
                this.j0 = mVar3;
                mVar3.g1 = this.g1;
                mVar3.h1 = this.h1;
                mVar3.Q0(this.e0);
                m mVar4 = this.j0;
                mVar4.X = new ab8(this, (byte) 1);
                presentFragment(mVar4, this.W0);
                return;
            }
            lb8 lb8Var2 = this.X;
            if (lb8Var2 != null) {
                lb8Var2.v(this.A0, this.B0, this.Y0, this.N0, null);
                finishFragment();
                return;
            } else {
                m mVar5 = new m(this.f1, yedVar, this.R0, this.S0, 4, this.I0, this.K0, this.L0, this.A0, this.B0, this.M0, this.Y0, this.N0, this.v0, this.a1);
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
        int i3 = yv7.c1;
        if (z2) {
            yv7.f(this.currentAccount).n(this, i3);
        }
        yv7.f(this.currentAccount).k(i3, new Object[0]);
        if (getMessagesController().h4 != null) {
            nm.i3(new qa8(this, b2), 500L);
        } else {
            if (J0(getParentLayout(), getParentActivity()) || isFinishing()) {
                return;
            }
            finishFragment();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r0(l4c l4cVar, yed yedVar, xa7 xa7Var, String str, int i, mgd mgdVar, yoc yocVar, Long l, String str2, String str3, h7e h7eVar, boolean z, n5c n5cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        if (eVar != null) {
            this.currentAccount = eVar.getCurrentAccount();
        }
        this.y0 = i;
        this.v0 = eVar;
        this.A0 = str2;
        this.N0 = n5cVar;
        this.I0 = mgdVar;
        this.G0 = yedVar;
        this.K0 = yocVar;
        this.L0 = l;
        this.R0 = xa7Var;
        this.S0 = str;
        this.f1 = l4cVar;
        this.Y0 = z;
        this.a1 = z2;
        this.W0 = ("stripe".equals(yedVar.native_provider) || "smartglocal".equals(this.G0.native_provider)) ? false : true;
        qzc b2 = getMessagesController().b2(Long.valueOf(yedVar.bot_id));
        this.p0 = b2;
        if (b2 != null) {
            this.t0 = b2.first_name;
        } else {
            this.t0 = "";
        }
        this.u0 = yedVar.title;
        this.M0 = h7eVar;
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
            bic bicVar = this.G0.saved_credentials.get(0);
            this.C0 = bicVar;
            this.B0 = bicVar.title;
        }
    }

    public final void s0(Context context) {
        Optional empty;
        if (getParentActivity() != null) {
            z10 z10Var = new z10();
            byte b = this.G0.invoice.test ? (byte) 3 : (byte) 1;
            if (b != 2 && b != 1 && b != 3) {
                Locale locale = Locale.US;
                ji6.l(emb.j(b, "Invalid environment value "));
                return;
            }
            z10Var.a = b;
            this.e = new hf4(context, zlf.a, new ylf(z10Var), s75.c);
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
                o06 o06Var = new o06();
                dvh.i(jSONObject, "isReadyToPayRequestJson cannot be null!");
                o06Var.f = jSONObject;
                hf4 hf4Var = this.e;
                hf4Var.getClass();
                xee b3 = yee.b();
                b3.d = (char) 23705;
                b3.a = new q19(o06Var, (byte) 28);
                hf4Var.e(0, b3.a()).addOnCompleteListener(getParentActivity(), new ua8(this, b2));
            }
        }
    }

    public final void t0(TLObject tLObject, TLRPC.TL_error tL_error, eld eldVar) {
        V0(true, false);
        R0(false);
        if (tLObject != null) {
            this.z0 = true;
            b6f.h(this.currentAccount).y = (p4d) tLObject;
            b6f.h(this.currentAccount).u(false);
            q0();
            return;
        }
        if (!tL_error.text.equals("PASSWORD_HASH_INVALID")) {
            qk.c0(this.currentAccount, tL_error, this, eldVar, new Object[0]);
            return;
        }
        try {
            this.f[1].performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        nm.F3(3.25f, this.f[1], null);
        this.f[1].setText("");
    }

    public final void u0(p3d p3dVar, byte[] bArr) {
        vhc vhcVar = p3dVar.current_algo;
        byte[] c = vhcVar instanceof whc ? qwh.c(bArr, (whc) vhcVar) : null;
        eld eldVar = new eld();
        eldVar.period = 1800;
        eh7 eh7Var = new eh7(this, eldVar, (byte) 8);
        vhc vhcVar2 = p3dVar.current_algo;
        if (!(vhcVar2 instanceof whc)) {
            TLRPC.TL_error tL_error = new TLRPC.TL_error();
            tL_error.text = "PASSWORD_HASH_INVALID";
            eh7Var.run(null, tL_error);
            return;
        }
        y2c d = qwh.d(c, p3dVar.srp_id, p3dVar.srp_B, (whc) vhcVar2);
        eldVar.password = d;
        if (d != null) {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(eldVar, eh7Var, 10);
            return;
        }
        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
        tL_error2.text = "ALGO_INVALID";
        eh7Var.run(null, tL_error2);
    }

    public final void v0(TLRPC.TL_error tL_error, TLObject tLObject, String str, wkd wkdVar) {
        if (tL_error != null) {
            qk.c0(this.currentAccount, tL_error, this, wkdVar, new Object[0]);
            V0(true, false);
            R0(false);
            return;
        }
        p3d p3dVar = (p3d) tLObject;
        if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
            qk.u0(getParentActivity(), ki6.M0(2131743269, null), true);
        } else if (p3dVar.has_password) {
            Utilities.e.b(new o28((Object) this, (Object) p3dVar, (Object) nm.k1(str), (byte) 8));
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
        h7e h7eVar;
        je9 je9Var = this.Z;
        if (je9Var != null && !this.J) {
            this.d0 = -this.d0;
            nm.F3(this.d0, je9Var.getTextView(), null);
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
            wu7 wu7Var = new wu7(this, view, (byte) 24);
            if (this.U0) {
                return;
            }
            V0(true, true);
            h7e h7eVar2 = new h7e();
            this.M0 = h7eVar2;
            l4c l4cVar = this.f1;
            if (l4cVar != null) {
                h7eVar2.invoice = l4cVar;
            } else {
                if (this.R0 != null) {
                    n4c n4cVar = new n4c();
                    n4cVar.peer = getMessagesController().p1(this.R0.k.peer_id);
                    n4cVar.msg_id = this.R0.j1();
                    h7eVar = this.M0;
                    h7eVar.invoice = n4cVar;
                } else {
                    r4c r4cVar = new r4c();
                    r4cVar.slug = this.S0;
                    h7eVar = this.M0;
                    h7eVar.invoice = r4cVar;
                }
                h7eVar2 = h7eVar;
            }
            h7eVar2.save = true;
            h7eVar2.info = this.G0.saved_info;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(h7eVar2, new me5(this, wu7Var, h7eVar2, (byte) 26), (this.a1 ? 8 : 0) | 2);
            return;
        }
        if (z) {
            yed yedVar = this.G0;
            aic aicVar = yedVar.saved_info;
            if (aicVar == null) {
                u9c u9cVar = yedVar.invoice;
                if (!u9cVar.shipping_address_requested) {
                    if (!u9cVar.email_requested) {
                        if (!u9cVar.name_requested) {
                        }
                    }
                }
                if (aicVar == null) {
                    u9c u9cVar2 = yedVar.invoice;
                    if (u9cVar2.shipping_address_requested || u9cVar2.email_requested || u9cVar2.name_requested || u9cVar2.phone_requested) {
                        i = 0;
                        if (i != 2 && !yedVar.additional_methods.isEmpty()) {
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
            if (b6f.h(this.currentAccount).y != null && b6f.h(this.currentAccount).y.valid_until < ConnectionsManager.getInstance(this.currentAccount).getCurrentTime() + 60) {
                b6f.h(this.currentAccount).y = null;
                b6f.h(this.currentAccount).u(false);
            }
            if (b6f.h(this.currentAccount).y == null) {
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
                yv7.f(this.currentAccount).n(this, yv7.c1);
            }
        }
        qzc qzcVar = this.p0;
        if (qzcVar == null || qzcVar.verified) {
            W0(this.V0[0]);
            return;
        }
        String str2 = "payment_warning_" + this.p0.id;
        SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
        if (sharedPreferences.getBoolean(str2, false)) {
            W0(this.V0[0]);
            return;
        }
        sharedPreferences.edit().putBoolean(str2, true).commit();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131746917, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = ki6.a0("PaymentWarningText", null, 2131746916, this.t0, str);
        alertDialog$Builder.j(ki6.M0(2131751694, null), new ua8(this, b));
        showDialog(zeVar);
    }

    public final void x0() {
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new tld(), new ag1((byte) 2), this.a1 ? 8 : 0);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ki6.M0(2131745681, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = ki6.M0(R.string.AppName, null);
        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
        showDialog(zeVar);
    }

    public final void y0(TLObject tLObject) {
        org.telegram.ui.ActionBar.e R;
        if (tLObject instanceof efd) {
            s7b.v1(getParentActivity(), this.currentAccount, (efd) tLObject, this.c1);
            return;
        }
        if (!(tLObject instanceof cfd) || (R = LaunchActivity.R()) == null) {
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        m mVar = new m((cfd) tLObject);
        mVar.g1 = this.g1;
        mVar.h1 = this.h1;
        R.showAsSheet(mVar, ai0Var);
    }

    public final void z0(n41 n41Var, boolean z, TLRPC.Message[] messageArr) {
        n41Var.b();
        byte b = 0;
        if (!z) {
            r5e r5eVar = new r5e();
            r5eVar.msg_id = messageArr[0].id;
            r5eVar.peer = gj7.w1(this.currentAccount).p1(messageArr[0].peer_id);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(r5eVar, new pa8(this, b), 2);
            return;
        }
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(yv1.qa(messageArr[0].id, xa7.E0(messageArr[0])));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean presentFragment(org.telegram.ui.ActionBar.e eVar, boolean z) {
        K0(eVar);
        return super.presentFragment(eVar, z);
    }

    public m(yed yedVar, xa7 xa7Var, String str, org.telegram.ui.ActionBar.e eVar) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new zl5[3];
        this.N = new ArrayList();
        this.O = new yka[3];
        this.Q = new jge[3];
        this.R = new rhe[2];
        this.c0 = new ege[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        this.Z0 = true;
        r0(null, yedVar, xa7Var, str, 4, null, null, null, null, null, null, false, null, eVar, false);
    }

    public m(l4c l4cVar, yed yedVar, xa7 xa7Var, String str, int i, mgd mgdVar, yoc yocVar, Long l, String str2, String str3, h7e h7eVar, boolean z, n5c n5cVar, org.telegram.ui.ActionBar.e eVar, boolean z2) {
        super(null);
        this.a = new ArrayList();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
        this.K = true;
        this.M = new zl5[3];
        this.N = new ArrayList();
        this.O = new yka[3];
        this.Q = new jge[3];
        this.R = new rhe[2];
        this.c0 = new ege[7];
        this.d0 = -4.5f;
        this.g0 = 6;
        r0(l4cVar, yedVar, xa7Var, str, i, mgdVar, yocVar, l, str2, str3, h7eVar, z, n5cVar, eVar, z2);
    }

    public m(yed yedVar, l4c l4cVar, org.telegram.ui.ActionBar.e eVar) {
        this(l4cVar, yedVar, null, null, 4, null, null, null, null, null, null, false, null, eVar, false);
        this.Z0 = true;
    }
}
