// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.BackupAgent;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_deleteAccount_layer142;
import org.telegram.tlgen.TLMethod_auth_requestFirebaseSms;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_help_getAppConfig;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cp6 extends e implements tw7 {
    public static final short D0;
    public int A0;
    public boolean B0;
    public rl6 C0;
    public boolean E;
    public boolean F;
    public byte G;
    public String H;
    public Bundle I;
    public TLRPC.TL_auth_sentCode J;
    public boolean K;
    public final AnimatorSet[] L;
    public AnimatorSet M;
    public vfc N;
    public wt4 O;
    public on9 P;
    public int Q;
    public final boolean[] R;
    public de S;
    public ha1 T;
    public qo6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public e89 Y;
    public LinearLayout Z;
    public int a;
    public bm6 a0;
    public final uya[] b;
    public boolean b0;
    public a83 c;
    public po6 c0;
    public ValueAnimator d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public int f0;
    public Runnable g0;
    public Dialog h;
    public yj3 h0;
    public TextView i0;
    public boolean j0;
    public boolean k0;
    public final boolean[] l0;
    public final Runnable[] m0;
    public Dialog n;
    public final boolean[] n0;
    public boolean o0;
    public Space p0;
    public View q0;
    public final ArrayList r;
    public boolean r0;
    public final ArrayList s;
    public boolean s0;
    public sz5 t0;
    public boolean u0;
    public TLRPC.TL_help_termsOfService v0;
    public boolean w;
    public int w0;
    public boolean x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    static {
        D0 = hqa.o() <= 1 ? (short) 150 : (short) 100;
    }

    public cp6(int i) {
        super(null);
        this.b = new uya[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.E = true;
        this.F = false;
        this.G = (byte) 0;
        this.L = new AnimatorSet[2];
        this.R = new boolean[]{true, false};
        this.b0 = false;
        this.l0 = new boolean[2];
        this.m0 = new Runnable[2];
        this.n0 = new boolean[2];
        this.currentAccount = i;
        this.y = true;
    }

    public static Bundle G1(int i, boolean z) {
        try {
            Bundle bundle = new Bundle();
            Context context = a.b;
            String str = z ? "_" + i : "";
            for (Map.Entry<String, ?> entry : context.getSharedPreferences("logininfo2".concat(str), 0).getAll().entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                String[] split = key.split("_\\|_");
                if (split.length == 1) {
                    if (value instanceof String) {
                        bundle.putString(key, (String) value);
                    } else if (value instanceof Integer) {
                        bundle.putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        bundle.putBoolean(key, ((Boolean) value).booleanValue());
                    }
                } else if (split.length == 2) {
                    Bundle bundle2 = bundle.getBundle(split[0]);
                    if (bundle2 == null) {
                        bundle2 = new Bundle();
                        bundle.putBundle(split[0], bundle2);
                    }
                    if (value instanceof String) {
                        bundle2.putString(split[1], (String) value);
                    } else if (value instanceof Integer) {
                        bundle2.putInt(split[1], ((Integer) value).intValue());
                    } else if (value instanceof Boolean) {
                        bundle2.putBoolean(split[1], ((Boolean) value).booleanValue());
                    }
                }
            }
            return bundle;
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }

    public static void J1(e eVar, String str, ue3 ue3Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = wi6.M0(2131745660, null);
            deVar.U = wi6.M0(2131753711, "BannedPhoneNumber");
        } else if (ue3Var == null || (list = (List) ue3Var.c) == null || list.isEmpty() || ((u03) ue3Var.b) == null) {
            deVar.S = wi6.M0(2131745660, null);
            deVar.U = wi6.M0(2131748851, null);
        } else {
            Iterator it = ((List) ue3Var.c).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (mh8.i(str, false).length() - ((u03) ue3Var.b).c.length() < i) {
                deVar.S = wi6.M0(2131742231, null);
                deVar.U = bm.W2(wi6.a0("ShortNumberInfo", null, 2131744940, ((u03) ue3Var.b).a, (String) ue3Var.d));
            } else {
                deVar.S = wi6.M0(2131745660, null);
                deVar.U = wi6.M0(2131748851, null);
            }
        }
        alertDialog$Builder.h(wi6.M0(2131753048, "BotHelp"), new vh(str, eVar, z));
        alertDialog$Builder.j(wi6.M0(2131747424, "OK"), null);
        eVar.showDialog(deVar);
    }

    public static void N1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bm.E3(3.5f, view, null);
        if (z && (view instanceof n48)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            n48 n48Var = (n48) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = n48Var.getAttachedEditText();
            c00 c00Var = new c00(attachedEditText, atomicReference, false, (byte) 5);
            n48Var.a(1.0f);
            hd5 hd5Var = new hd5((Object) n48Var, (Object) view, (Object) attachedEditText, (Object) c00Var, (byte) 14);
            atomicReference.set(hd5Var);
            view.postDelayed(hd5Var, 2000L);
            view.setTag(R.id.timeout_callback, hd5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(c00Var);
            }
        }
    }

    public static void Q1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(ho4.x(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(ho4.x(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(ho4.x(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                Q1((Bundle) obj, editor, str2);
            }
        }
    }

    public static void u1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void v1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(p0c.d0(i, 1, -1));
            } else if (i != i2) {
                p0c.F1(background, i, true);
            }
        }
    }

    public static String x1(Exception exc) {
        if (exc == null) {
            return "NULL";
        }
        String simpleName = exc.getClass().getSimpleName();
        if (exc.getMessage() != null) {
            if (simpleName.length() > 0) {
                simpleName = simpleName.concat(" ");
            }
            simpleName = simpleName + exc.getMessage();
        }
        return simpleName.toUpperCase().replaceAll(" ", "_");
    }

    public final boolean A1() {
        return this.b[this.a].a() && !bm.E1();
    }

    public final boolean B1() {
        return this.G == 4 && !getConnectionsManager().isTestBackend();
    }

    public final /* synthetic */ void C1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            zf4.b("Resend firebase sms because integrity token = null");
            R1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLMethod_auth_requestFirebaseSms tLMethod_auth_requestFirebaseSms = new TLMethod_auth_requestFirebaseSms();
        tLMethod_auth_requestFirebaseSms.phone_number = str;
        tLMethod_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tLMethod_auth_requestFirebaseSms.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_auth_requestFirebaseSms, new xl6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void D1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, m3a m3aVar) {
        cp6 cp6Var;
        boolean optBoolean;
        boolean optBoolean2;
        xnd xndVar = ((lqf) ((cp9) m3aVar.a)).b;
        String str2 = xndVar == null ? null : xndVar.a;
        if (str2 == null) {
            zf4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            R1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
            return;
        }
        TLMethod_auth_requestFirebaseSms tLMethod_auth_requestFirebaseSms = new TLMethod_auth_requestFirebaseSms();
        tLMethod_auth_requestFirebaseSms.phone_number = str;
        tLMethod_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tLMethod_auth_requestFirebaseSms.safety_net_token = str2;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            zf4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            R1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            cp6Var = null;
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            optBoolean = jSONObject.optBoolean("basicIntegrity");
            optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
        } catch (JSONException e) {
            e = e;
            cp6Var = this;
        }
        try {
            if (!optBoolean) {
                if (optBoolean2) {
                    zf4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                    R1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                    return;
                } else {
                    zf4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                    R1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                    return;
                }
            }
            if (optBoolean2) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_auth_requestFirebaseSms, new xl6((byte) 0, this, bundle, auth_sentcode, z), 10);
            } else {
                if (optBoolean2) {
                    return;
                }
                zf4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                R1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
            }
        } catch (JSONException e2) {
            e = e2;
            zf4.g(e, true);
            zf4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
            cp6Var.R1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
        }
    }

    public final void E1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        H1(false, true);
        if (tL_error == null) {
            if (str == null || str2 == null || str3 == null) {
                T1(0, true, null, true);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("phoneFormated", str);
            bundle.putString("phoneHash", str2);
            bundle.putString("code", str3);
            T1(5, true, bundle, false);
            return;
        }
        if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            I1(wi6.M0(2131745660, null), wi6.M0(2131745704, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            I1(wi6.M0(2131745660, null), tL_error.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        T1(8, true, bundle2, false);
    }

    public final void F1(String str, String str2, String str3) {
        K1(0, true);
        TLMethod_account_deleteAccount_layer142 tLMethod_account_deleteAccount_layer142 = new TLMethod_account_deleteAccount_layer142();
        tLMethod_account_deleteAccount_layer142.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_account_deleteAccount_layer142, new fv0(this, str, str2, str3), 10);
    }

    public final void H1(boolean z, boolean z2) {
        de deVar;
        if (this.Q != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Q, true);
            }
            this.Q = 0;
        }
        byte b = this.G;
        if ((b == 1 || b == 4) && (deVar = this.S) != null) {
            deVar.dismiss();
            this.S = null;
        }
        V1(false, z2, false);
    }

    public final void I1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        alertDialog$Builder.j(wi6.M0(2131747424, "OK"), null);
        showDialog(deVar);
    }

    public final void K1(int i, boolean z) {
        byte b = this.G;
        if ((b != 1 && b != 4) || i != 0) {
            this.Q = i;
            V1(true, z, false);
        } else {
            if (this.S != null || getParentActivity() == null || getParentActivity().isFinishing()) {
                return;
            }
            de deVar = new de(3, null, getParentActivity());
            this.S = deVar;
            deVar.j0 = false;
            deVar.show();
        }
    }

    public final void L1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        pk7.u1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        znc.h(this.currentAccount).b();
        pk7.u1(this.currentAccount).O();
        znc.h(this.currentAccount).V = this.E;
        znc.h(this.currentAccount).v(tL_auth_authorization.user);
        znc.h(this.currentAccount).u(true);
        en7 a0 = en7.a0(this.currentAccount);
        a0.a.b(new em7(a0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        en7.a0(this.currentAccount).q1(arrayList, null, true, true);
        pk7.u1(this.currentAccount).l4(tL_auth_authorization.user, false, false);
        yx2 r = yx2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new ex2(r, (byte) 0));
        Utilities.d.b(new ai7(pk7.u1(this.currentAccount), (byte) 10));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        swa n = swa.n(this.currentAccount);
        boolean z2 = this.s0;
        long j = n.K;
        int i = n.L;
        String str = n.M;
        n.K = 0L;
        n.L = -1;
        n.M = null;
        Utilities.d.b(new ak3(n, j, z, z2, str, i));
        pk7.u1(this.currentAccount).b3(true);
        pk7.u1(this.currentAccount).r3();
        pk7.u1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z3 = l21.a;
            zf4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = z50.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, tL_auth_authorization);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((TLRPC.TL_auth_authorization) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((TLRPC.TL_auth_authorization) arrayList2.get(i3)).getObjectSize());
                    ((TLRPC.TL_auth_authorization) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            zf4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            pk7 u1 = pk7.u1(this.currentAccount);
            u1.W1.put(0, true);
            u1.X1.put(0, true);
        }
        uz6.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = tL_auth_authorization.setup_password_required;
        int i4 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            bm.o3(getParentActivity(), false);
        }
        w1();
        if (!(getParentActivity() instanceof LaunchActivity)) {
            if (getParentActivity() instanceof ExternalActionActivity) {
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
                externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
                externalActionActivity.c.Y();
                ActionBarLayout actionBarLayout = externalActionActivity.d;
                if (actionBarLayout != null) {
                    actionBarLayout.Y();
                }
                oya oyaVar = externalActionActivity.e;
                if (oyaVar != null) {
                    oyaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.r0 = true;
            ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new g94((byte) 2, z));
            this.r0 = false;
            finishFragment();
            return;
        }
        if (z && z4) {
            lkc lkcVar = new lkc(6, null);
            lkcVar.J = i4;
            lkcVar.K = true;
            presentFragment(lkcVar, true);
        } else {
            Bundle j2 = xu2.j("afterSignup", z);
            qq6 qq6Var = new qq6();
            qq6Var.u0(j2);
            presentFragment(qq6Var, true);
        }
        xw7.f(this.currentAccount).k(xw7.l0, new Object[0]);
        wi6.D0().V0(this.currentAccount, true);
        yo9.Z(true);
    }

    public final void M1() {
        if (this.R[this.K ? 1 : 0]) {
            if (this.W.getTag() == null) {
                this.b[this.a].h(null);
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = wi6.M0(2131744313, "StopLoadingTitle");
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = wi6.M0(2131744314, "StopLoading");
            alertDialog$Builder.j(wi6.M0(2131742686, "WaitMore"), null);
            alertDialog$Builder.g(wi6.M0(2131744322, "Stop"), new tl6(this, (byte) 0));
            showDialog(deVar);
        }
    }

    public final void O1() {
        int i = this.f0;
        if (i > 0) {
            i--;
            this.f0 = i;
        }
        if (i > 0 || !this.e0) {
            return;
        }
        this.e0 = false;
        int i2 = this.a;
        if (i2 == 0) {
            uya uyaVar = this.b[i2];
            if (uyaVar instanceof bp6) {
                int i3 = bp6.k0;
                ((bp6) uyaVar).s();
            }
        }
    }

    public final void P1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.t0 = new sz5(this, str, auth_sentcode, (byte) 24);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        y1(bundle, auth_sentcode, true);
    }

    public final void R1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (this.u0) {
            H1(false, true);
            this.u0 = false;
            TLMethod_auth_resendCode tLMethod_auth_resendCode = new TLMethod_auth_resendCode();
            tLMethod_auth_resendCode.phone_number = bundle.getString("phoneFormated");
            tLMethod_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
            tLMethod_auth_resendCode.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_auth_resendCode, new oz3(this, bundle, (byte) 20), 10);
        }
    }

    public final void S1(boolean z, boolean z2) {
        if (this.b0 == z && z2) {
            return;
        }
        this.b0 = z;
        byte b = 0;
        if (bm.E1()) {
            z = false;
        }
        if (z) {
            bm.x1(this.fragmentView);
            bm.a3(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(a73.f);
            this.d.addUpdateListener(new sl6(this, b));
            this.d.addListener(new cm6(this, b));
            this.d.start();
            return;
        }
        bm.D2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(fw3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new sl6(this, b2));
        this.d.addListener(new cm6(this, b2));
        this.d.start();
    }

    public final void T1(int i, boolean z, Bundle bundle, boolean z2) {
        byte b = 6;
        boolean z3 = i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12 || i == 17 || i == 16;
        if (i == this.a) {
            z = false;
        }
        if (z3) {
            if (i == 0) {
                this.w = true;
                this.x = true;
            }
            this.K = true;
            U1(false, z);
            V1(false, z, false);
            this.K = false;
            V1(false, z, false);
            if (!z) {
                U1(true, false);
            }
        } else {
            this.K = false;
            U1(false, z);
            V1(false, z, false);
            if (i != 8) {
                this.K = true;
            }
        }
        uya[] uyaVarArr = this.b;
        if (!z) {
            this.V.setVisibility((uyaVarArr[i].b() || this.y) ? 0 : 8);
            uyaVarArr[this.a].setVisibility(8);
            uyaVarArr[this.a].g();
            this.a = i;
            uyaVarArr[i].m(bundle, false);
            uyaVarArr[i].setVisibility(0);
            setParentActivityTitle(uyaVarArr[i].getHeaderName());
            uyaVarArr[i].j();
            S1(uyaVarArr[i].a(), false);
            return;
        }
        uya uyaVar = uyaVarArr[this.a];
        uya uyaVar2 = uyaVarArr[i];
        this.a = i;
        this.V.setVisibility((uyaVar2.b() || this.y) ? 0 : 8);
        uyaVar2.m(bundle, false);
        setParentActivityTitle(uyaVar2.getHeaderName());
        uyaVar2.j();
        Point point = bm.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        uyaVar2.setX(i2);
        uyaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new nx(this, z3, uyaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(uyaVar, (Property<uya, Float>) property, i3), ObjectAnimator.ofFloat(uyaVar2, (Property<uya, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        S1(uyaVar2.a(), true);
    }

    public final void U1(boolean z, boolean z2) {
        TimeInterpolator timeInterpolator;
        boolean z3 = this.K;
        boolean z4 = !z3;
        boolean[] zArr = this.R;
        if (zArr[z3 ? 1 : 0] != z) {
            AnimatorSet[] animatorSetArr = this.L;
            AnimatorSet animatorSet = animatorSetArr[z3 ? 1 : 0];
            if (animatorSet != null) {
                if (z2) {
                    animatorSet.removeAllListeners();
                }
                animatorSetArr[this.K ? 1 : 0].cancel();
            }
            boolean z5 = this.K;
            zArr[z5 ? 1 : 0] = z;
            if (!z2) {
                if (z3) {
                    return;
                }
                this.O.e(z, z2);
                return;
            }
            animatorSetArr[z5 ? 1 : 0] = new AnimatorSet();
            if (!z3) {
                this.O.e(z, z2);
            }
            animatorSetArr[this.K ? 1 : 0].addListener(new y5(this, z4, z, (byte) 4));
            int i = xw7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = bm.F;
                i = xw7.d3;
            } else {
                timeInterpolator = bm.G;
            }
            animatorSetArr[this.K ? 1 : 0].setDuration(i);
            animatorSetArr[this.K ? 1 : 0].setInterpolator(timeInterpolator);
            animatorSetArr[this.K ? 1 : 0].start();
        }
    }

    public final void V1(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.l0;
        if (z2 && zArr[this.K ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.g3(new wl6(this, z, z2, z3));
            return;
        }
        boolean z4 = this.K;
        boolean[] zArr2 = this.n0;
        if (z3 || !z4) {
            zArr2[z4 ? 1 : 0] = false;
            zArr[z4 ? 1 : 0] = z;
        } else {
            zArr[z4 ? 1 : 0] = z;
            if (z2) {
                boolean z5 = zArr2[z4 ? 1 : 0];
                Runnable[] runnableArr = this.m0;
                if (z5) {
                    bm.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.K ? 1 : 0] = false;
                    return;
                } else if (z) {
                    wl6 wl6Var = new wl6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = wl6Var;
                    bm.h3(wl6Var, 2000L);
                    zArr2[this.K ? 1 : 0] = true;
                    return;
                }
            }
        }
        AnimatorSet animatorSet = this.M;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!z4) {
            this.O.b.a(z, z2);
            return;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            this.M = new AnimatorSet();
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addListener(new xk4((byte) 11, this, z));
            ofFloat.addUpdateListener(new sl6(this, (byte) 2));
            this.M.playTogether(ofFloat);
            this.M.setDuration(150L);
            this.M.start();
            return;
        }
        RadialProgressView radialProgressView = this.W;
        if (z) {
            radialProgressView.setVisibility(0);
            this.W.setScaleX(1.0f);
            this.W.setScaleY(1.0f);
            this.W.setAlpha(1.0f);
            return;
        }
        radialProgressView.setTag(null);
        this.W.setVisibility(4);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.W.setAlpha(0.0f);
    }

    public final boolean W1(View view) {
        if (A1()) {
            return true;
        }
        return bm.I3(view);
    }

    public final void X1(boolean z, boolean z2) {
        if (z == this.B0) {
            return;
        }
        rl6 rl6Var = this.C0;
        if (rl6Var != null) {
            bm.r(rl6Var);
            this.C0 = null;
        }
        this.B0 = z;
        this.X.clearAnimation();
        ImageView imageView = this.X;
        if (z2) {
            imageView.setVisibility(0);
            this.X.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new ync((byte) 26, this, z)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            this.X.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    public final void Y1(String str, String str2, String str3) {
        if (this.W.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(2131745686, "ResetMyAccountWarningText");
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = wi6.M0(2131745688, "ResetMyAccountWarning");
        alertDialog$Builder.j(wi6.M0(2131745687, "ResetMyAccountWarningReset"), new mu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
        showDialog(deVar);
    }

    public final void Z1() {
        this.fragmentView.setBackgroundColor(p0c.v0(null, p0c.X5, false));
        ImageView imageView = this.V;
        int i = p0c.A6;
        int v0 = p0c.v0(null, i, false);
        u1(imageView, v0, this.w0, PorterDuff.Mode.SRC_ATOP);
        this.w0 = v0;
        ImageView imageView2 = this.V;
        int i2 = p0c.c6;
        int v02 = p0c.v0(null, i2, false);
        v1(imageView2, v02, this.x0);
        this.x0 = v02;
        int v03 = p0c.v0(null, i, false);
        if (v03 != this.y0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.y0 = v03;
        }
        ImageView imageView3 = this.X;
        int v04 = p0c.v0(null, i2, false);
        v1(imageView3, v04, this.z0);
        this.z0 = v04;
        RadialProgressView radialProgressView = this.W;
        int i3 = p0c.J9;
        radialProgressView.setProgressColor(p0c.v0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(p0c.v0(null, p0c.I9, false));
        this.N.setBackgroundColor(p0c.v0(null, i3, false));
        for (uya uyaVar : this.b) {
            uyaVar.updateColors();
        }
        a83 a83Var = this.c;
        y73 y73Var = a83Var.a;
        int v05 = p0c.v0(null, p0c.A6, false);
        if (v05 != a83Var.s || y73Var.getColorFilter() == null) {
            a83Var.s = v05;
            y73Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = p0c.v0(null, p0c.c6, false);
        int p = fp2.p(v06, 30);
        boolean z = v06 != a83Var.w;
        a83Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = a83Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    a83.a(i4, view);
                } else if (z) {
                    p0c.F1(view.getBackground(), v06, false);
                    p0c.F1(view.getBackground(), p, true);
                }
                if (view instanceof z73) {
                    ((z73) view).updateColors();
                }
            }
            i4++;
        }
        po6 po6Var = this.c0;
        if (po6Var != null) {
            int i5 = po6.G;
            po6Var.b();
        }
    }

    public final void a2(boolean z, boolean z2) {
        if (this.Y != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.A0 != connectionState || z2) {
                this.A0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                byte b = 1;
                boolean z3 = sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(sharedPreferences.getString("proxy_ip", ""));
                int i = this.A0;
                boolean z4 = i == 3 || i == 5;
                boolean z5 = i == 1 || i == 2 || i == 4;
                if (z3) {
                    this.Y.b(true, z4, z);
                    X1(true, z);
                    return;
                }
                if ((!getMessagesController().n3 || hqa.w1.isEmpty()) && !z5) {
                    X1(false, z);
                    return;
                }
                this.Y.b(true, z4, z);
                if (this.B0) {
                    return;
                }
                rl6 rl6Var = this.C0;
                if (rl6Var != null) {
                    bm.r(rl6Var);
                }
                this.B0 = true;
                rl6 rl6Var2 = new rl6(this, b);
                this.C0 = rl6Var2;
                bm.h3(rl6Var2, 5000L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            if (this.r0) {
                this.q0 = this.fragmentView;
            }
            this.fragmentView = null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && !this.r0) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03da  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        uya[] uyaVarArr;
        int i;
        uya[] uyaVarArr2;
        byte b;
        sz5 sz5Var;
        int i2;
        View view = this.q0;
        if (view != null) {
            this.fragmentView = view;
            this.q0 = null;
            return view;
        }
        final byte b2 = 0;
        this.actionBar.setAddToContainer(false);
        byte b3 = 5;
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, b3));
        this.K = false;
        boolean[] zArr = this.R;
        final byte b4 = 1;
        zArr[0] = true;
        zArr[1] = false;
        ha1 ha1Var = new ha1(b3, context, this);
        this.T = ha1Var;
        ha1Var.setDelegate(new cx0(this, b4));
        this.fragmentView = this.T;
        jd jdVar = new jd(this, context, (byte) 4);
        jdVar.setFillViewport(true);
        this.T.addView(jdVar, o6f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z = linearLayout;
        linearLayout.setOrientation(1);
        jdVar.addView(this.Z, o6f.x(-1, -2, 51));
        Space space = new Space(context);
        this.p0 = space;
        space.setMinimumHeight(bm.S1() ? 0 : bm.m);
        this.Z.addView(this.p0);
        bm6 bm6Var = new bm6(b2, context, this);
        this.a0 = bm6Var;
        this.Z.addView(bm6Var, o6f.l(1.0f, -1, 0));
        a83 a83Var = new a83(context);
        this.c = a83Var;
        a83Var.setViewToFindFocus(this.a0);
        this.Z.addView(this.c, o6f.o(-1, xw7.G3));
        bp6 bp6Var = new bp6(this, context);
        uya[] uyaVarArr3 = this.b;
        uyaVarArr3[0] = bp6Var;
        uyaVarArr3[1] = new fo6(this, context, 1);
        final byte b5 = 2;
        uyaVarArr3[2] = new fo6(this, context, 2);
        uyaVarArr3[3] = new fo6(this, context, 3);
        uyaVarArr3[4] = new fo6(this, context, 4);
        uyaVarArr3[5] = new nn6(this, context);
        byte b6 = 6;
        uyaVarArr3[6] = new vm6(this, context);
        uyaVarArr3[7] = new gn6(this, context);
        uyaVarArr3[8] = new on6(this, context);
        uyaVarArr3[9] = new sm6(this, context, 0);
        uyaVarArr3[10] = new sm6(this, context, 1);
        uyaVarArr3[11] = new fo6(this, context, 11);
        uyaVarArr3[12] = new qn6(this, context);
        uyaVarArr3[13] = new nm6(this, context, true);
        uyaVarArr3[14] = new nm6(this, context, false);
        uyaVarArr3[15] = new fo6(this, context, 15);
        uyaVarArr3[16] = new cn6(this, context, 16);
        uyaVarArr3[17] = new cn6(this, context, 17);
        int i3 = 18;
        uyaVarArr3[18] = new ko6(this, context);
        int i4 = 0;
        while (i4 < uyaVarArr3.length) {
            uyaVarArr3[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.a0.addView(uyaVarArr3[i4], o6f.d(-1, -1.0f, 17, bm.S1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, bm.S1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle G1 = this.G == 0 ? G1(this.currentAccount, this.y) : null;
        if (G1 != null && ((i2 = G1.getInt("currentViewNum", 0)) < 0 || i2 >= uyaVarArr3.length)) {
            G1 = null;
        }
        if (G1 != null) {
            this.a = G1.getInt("currentViewNum", 0);
            this.E = G1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                uyaVarArr = uyaVarArr3;
                if (i5 != 6) {
                    if (i5 == 7 && ((gn6) uyaVarArr[7]).h == null) {
                        this.a = 0;
                        w1();
                        G1 = null;
                    }
                    wt4 wt4Var = new wt4(this.resourceProvider, context, false);
                    this.O = wt4Var;
                    wt4Var.e(zArr[0], false);
                    this.P = new on9(this.O);
                    this.T.addView(this.O, o6f.d(56, 56.0f, (!wi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.O.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                        public final /* synthetic */ cp6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b2;
                            cp6 cp6Var = this.b;
                            switch (b7) {
                                case 0:
                                    cp6Var.M1();
                                    break;
                                case 1:
                                    if (cp6Var.onBackPressed(true)) {
                                        cp6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    yj3 yj3Var = cp6Var.h0;
                                    if (yj3Var != null) {
                                        yj3Var.run();
                                    }
                                    cp6Var.finishFragment();
                                    break;
                                default:
                                    cp6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((l1b) this.P.c).b(new p20(this, b6));
                    ImageView imageView = new ImageView(context);
                    this.V = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.V.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                        public final /* synthetic */ cp6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b4;
                            cp6 cp6Var = this.b;
                            switch (b7) {
                                case 0:
                                    cp6Var.M1();
                                    break;
                                case 1:
                                    if (cp6Var.onBackPressed(true)) {
                                        cp6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    yj3 yj3Var = cp6Var.h0;
                                    if (yj3Var != null) {
                                        yj3Var.run();
                                    }
                                    cp6Var.finishFragment();
                                    break;
                                default:
                                    cp6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.V.setContentDescription(wi6.M0(2131754874, null));
                    int M = bm.M(4.0f);
                    this.V.setPadding(M, M, M, M);
                    this.T.addView(this.V, o6f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.h0 != null) {
                        TextView textView = new TextView(context);
                        this.i0 = textView;
                        textView.setGravity(19);
                        this.i0.setTextSize(1, 15.0f);
                        this.i0.setLineSpacing(bm.M(2.0f), 1.0f);
                        this.i0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                        this.i0.setText(wi6.M0(2131742191, null));
                        r1c.X(this.i0, p0c.k6, null);
                        this.T.addView(this.i0, o6f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                            public final /* synthetic */ cp6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b7 = b5;
                                cp6 cp6Var = this.b;
                                switch (b7) {
                                    case 0:
                                        cp6Var.M1();
                                        break;
                                    case 1:
                                        if (cp6Var.onBackPressed(true)) {
                                            cp6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        yj3 yj3Var = cp6Var.h0;
                                        if (yj3Var != null) {
                                            yj3Var.run();
                                        }
                                        cp6Var.finishFragment();
                                        break;
                                    default:
                                        cp6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.X = imageView2;
                    e89 e89Var = new e89(context);
                    this.Y = e89Var;
                    imageView2.setImageDrawable(e89Var);
                    final byte b7 = 3;
                    this.X.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                        public final /* synthetic */ cp6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b7;
                            cp6 cp6Var = this.b;
                            switch (b72) {
                                case 0:
                                    cp6Var.M1();
                                    break;
                                case 1:
                                    if (cp6Var.onBackPressed(true)) {
                                        cp6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    yj3 yj3Var = cp6Var.h0;
                                    if (yj3Var != null) {
                                        yj3Var.run();
                                    }
                                    cp6Var.finishFragment();
                                    break;
                                default:
                                    cp6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.X.setAlpha(0.0f);
                    this.X.setVisibility(8);
                    this.T.addView(this.X, o6f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    a2(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.W = radialProgressView;
                    radialProgressView.setSize(bm.M(20.0f));
                    this.W.setAlpha(0.0f);
                    this.W.setScaleX(0.1f);
                    this.W.setScaleY(0.1f);
                    this.T.addView(this.W, o6f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    vfc vfcVar = new vfc(context);
                    this.N = vfcVar;
                    vfcVar.setTransformType(0);
                    this.N.setProgress(1.0f);
                    this.N.setDrawBackground(false);
                    this.O.setContentDescription(wi6.M0(2131751310, null));
                    this.O.addView(this.N, o6f.e(56, 56, 17));
                    this.O.a(this.N);
                    if (G1 != null) {
                    }
                    i = 0;
                    uyaVarArr2 = uyaVarArr;
                    while (i < uyaVarArr2.length) {
                    }
                    this.f = false;
                    Z1();
                    b = this.G;
                    if (b != 1) {
                    }
                    y1(this.I, this.J, false);
                    sz5Var = this.t0;
                    if (sz5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((vm6) uyaVarArr[6]).n == null) {
                    this.a = 0;
                    w1();
                    G1 = null;
                }
                wt4 wt4Var2 = new wt4(this.resourceProvider, context, false);
                this.O = wt4Var2;
                wt4Var2.e(zArr[0], false);
                this.P = new on9(this.O);
                this.T.addView(this.O, o6f.d(56, 56.0f, (!wi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                    public final /* synthetic */ cp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b2;
                        cp6 cp6Var = this.b;
                        switch (b72) {
                            case 0:
                                cp6Var.M1();
                                break;
                            case 1:
                                if (cp6Var.onBackPressed(true)) {
                                    cp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = cp6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                cp6Var.finishFragment();
                                break;
                            default:
                                cp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((l1b) this.P.c).b(new p20(this, b6));
                ImageView imageView3 = new ImageView(context);
                this.V = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                    public final /* synthetic */ cp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b4;
                        cp6 cp6Var = this.b;
                        switch (b72) {
                            case 0:
                                cp6Var.M1();
                                break;
                            case 1:
                                if (cp6Var.onBackPressed(true)) {
                                    cp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = cp6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                cp6Var.finishFragment();
                                break;
                            default:
                                cp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(wi6.M0(2131754874, null));
                int M2 = bm.M(4.0f);
                this.V.setPadding(M2, M2, M2, M2);
                this.T.addView(this.V, o6f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.h0 != null && !this.j0 && this.k0) {
                    TextView textView2 = new TextView(context);
                    this.i0 = textView2;
                    textView2.setGravity(19);
                    this.i0.setTextSize(1, 15.0f);
                    this.i0.setLineSpacing(bm.M(2.0f), 1.0f);
                    this.i0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                    this.i0.setText(wi6.M0(2131742191, null));
                    r1c.X(this.i0, p0c.k6, null);
                    this.T.addView(this.i0, o6f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                        public final /* synthetic */ cp6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b5;
                            cp6 cp6Var = this.b;
                            switch (b72) {
                                case 0:
                                    cp6Var.M1();
                                    break;
                                case 1:
                                    if (cp6Var.onBackPressed(true)) {
                                        cp6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    yj3 yj3Var = cp6Var.h0;
                                    if (yj3Var != null) {
                                        yj3Var.run();
                                    }
                                    cp6Var.finishFragment();
                                    break;
                                default:
                                    cp6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.X = imageView22;
                e89 e89Var2 = new e89(context);
                this.Y = e89Var2;
                imageView22.setImageDrawable(e89Var2);
                final byte b72 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                    public final /* synthetic */ cp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b72;
                        cp6 cp6Var = this.b;
                        switch (b722) {
                            case 0:
                                cp6Var.M1();
                                break;
                            case 1:
                                if (cp6Var.onBackPressed(true)) {
                                    cp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = cp6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                cp6Var.finishFragment();
                                break;
                            default:
                                cp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, o6f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                a2(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.W = radialProgressView2;
                radialProgressView2.setSize(bm.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, o6f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                vfc vfcVar2 = new vfc(context);
                this.N = vfcVar2;
                vfcVar2.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(wi6.M0(2131751310, null));
                this.O.addView(this.N, o6f.e(56, 56, 17));
                this.O.a(this.N);
                if (G1 != null) {
                    this.f = true;
                }
                i = 0;
                uyaVarArr2 = uyaVarArr;
                while (i < uyaVarArr2.length) {
                    uya uyaVar = uyaVarArr2[i];
                    if (G1 != null) {
                        if (i < 1 || i > 4) {
                            uyaVar.k(G1);
                        } else if (i == this.a) {
                            uyaVar.k(G1);
                        }
                    }
                    if (this.a == i) {
                        this.V.setVisibility((uyaVar.b() || this.y || this.G == 2) ? 0 : 8);
                        uyaVar.setVisibility(0);
                        uyaVar.j();
                        S1(uyaVar.a(), false);
                        this.K = false;
                        U1(i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.K = true;
                        }
                    } else if (uyaVar.getVisibility() != 8) {
                        uyaVar.setVisibility(8);
                        uyaVar.g();
                    }
                    i++;
                }
                this.f = false;
                Z1();
                b = this.G;
                if (b != 1 || b == 4) {
                    y1(this.I, this.J, false);
                }
                sz5Var = this.t0;
                if (sz5Var != null) {
                    this.t0 = null;
                    sz5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = G1.getInt("open");
            if (i6 != 0) {
                uyaVarArr = uyaVarArr3;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    w1();
                    G1 = null;
                }
                wt4 wt4Var22 = new wt4(this.resourceProvider, context, false);
                this.O = wt4Var22;
                wt4Var22.e(zArr[0], false);
                this.P = new on9(this.O);
                this.T.addView(this.O, o6f.d(56, 56.0f, (!wi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                    public final /* synthetic */ cp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b2;
                        cp6 cp6Var = this.b;
                        switch (b722) {
                            case 0:
                                cp6Var.M1();
                                break;
                            case 1:
                                if (cp6Var.onBackPressed(true)) {
                                    cp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = cp6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                cp6Var.finishFragment();
                                break;
                            default:
                                cp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((l1b) this.P.c).b(new p20(this, b6));
                ImageView imageView32 = new ImageView(context);
                this.V = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                    public final /* synthetic */ cp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b4;
                        cp6 cp6Var = this.b;
                        switch (b722) {
                            case 0:
                                cp6Var.M1();
                                break;
                            case 1:
                                if (cp6Var.onBackPressed(true)) {
                                    cp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = cp6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                cp6Var.finishFragment();
                                break;
                            default:
                                cp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(wi6.M0(2131754874, null));
                int M22 = bm.M(4.0f);
                this.V.setPadding(M22, M22, M22, M22);
                this.T.addView(this.V, o6f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.h0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.X = imageView222;
                e89 e89Var22 = new e89(context);
                this.Y = e89Var22;
                imageView222.setImageDrawable(e89Var22);
                final byte b722 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
                    public final /* synthetic */ cp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b7222 = b722;
                        cp6 cp6Var = this.b;
                        switch (b7222) {
                            case 0:
                                cp6Var.M1();
                                break;
                            case 1:
                                if (cp6Var.onBackPressed(true)) {
                                    cp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = cp6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                cp6Var.finishFragment();
                                break;
                            default:
                                cp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, o6f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                a2(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.W = radialProgressView22;
                radialProgressView22.setSize(bm.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, o6f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                vfc vfcVar22 = new vfc(context);
                this.N = vfcVar22;
                vfcVar22.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(wi6.M0(2131751310, null));
                this.O.addView(this.N, o6f.e(56, 56, 17));
                this.O.a(this.N);
                if (G1 != null) {
                }
                i = 0;
                uyaVarArr2 = uyaVarArr;
                while (i < uyaVarArr2.length) {
                }
                this.f = false;
                Z1();
                b = this.G;
                if (b != 1) {
                }
                y1(this.I, this.J, false);
                sz5Var = this.t0;
                if (sz5Var != null) {
                }
                return this.fragmentView;
            }
        }
        uyaVarArr = uyaVarArr3;
        wt4 wt4Var222 = new wt4(this.resourceProvider, context, false);
        this.O = wt4Var222;
        wt4Var222.e(zArr[0], false);
        this.P = new on9(this.O);
        this.T.addView(this.O, o6f.d(56, 56.0f, (!wi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
            public final /* synthetic */ cp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7222 = b2;
                cp6 cp6Var = this.b;
                switch (b7222) {
                    case 0:
                        cp6Var.M1();
                        break;
                    case 1:
                        if (cp6Var.onBackPressed(true)) {
                            cp6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        yj3 yj3Var = cp6Var.h0;
                        if (yj3Var != null) {
                            yj3Var.run();
                        }
                        cp6Var.finishFragment();
                        break;
                    default:
                        cp6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((l1b) this.P.c).b(new p20(this, b6));
        ImageView imageView322 = new ImageView(context);
        this.V = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.V.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
            public final /* synthetic */ cp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7222 = b4;
                cp6 cp6Var = this.b;
                switch (b7222) {
                    case 0:
                        cp6Var.M1();
                        break;
                    case 1:
                        if (cp6Var.onBackPressed(true)) {
                            cp6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        yj3 yj3Var = cp6Var.h0;
                        if (yj3Var != null) {
                            yj3Var.run();
                        }
                        cp6Var.finishFragment();
                        break;
                    default:
                        cp6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.V.setContentDescription(wi6.M0(2131754874, null));
        int M222 = bm.M(4.0f);
        this.V.setPadding(M222, M222, M222, M222);
        this.T.addView(this.V, o6f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.h0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.X = imageView2222;
        e89 e89Var222 = new e89(context);
        this.Y = e89Var222;
        imageView2222.setImageDrawable(e89Var222);
        final byte b7222 = 3;
        this.X.setOnClickListener(new View.OnClickListener(this) { // from class: zl6
            public final /* synthetic */ cp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b72222 = b7222;
                cp6 cp6Var = this.b;
                switch (b72222) {
                    case 0:
                        cp6Var.M1();
                        break;
                    case 1:
                        if (cp6Var.onBackPressed(true)) {
                            cp6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        yj3 yj3Var = cp6Var.h0;
                        if (yj3Var != null) {
                            yj3Var.run();
                        }
                        cp6Var.finishFragment();
                        break;
                    default:
                        cp6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.X.setAlpha(0.0f);
        this.X.setVisibility(8);
        this.T.addView(this.X, o6f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        a2(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.W = radialProgressView222;
        radialProgressView222.setSize(bm.M(20.0f));
        this.W.setAlpha(0.0f);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.T.addView(this.W, o6f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        vfc vfcVar222 = new vfc(context);
        this.N = vfcVar222;
        vfcVar222.setTransformType(0);
        this.N.setProgress(1.0f);
        this.N.setDrawBackground(false);
        this.O.setContentDescription(wi6.M0(2131751310, null));
        this.O.addView(this.N, o6f.e(56, 56, 17));
        this.O.a(this.N);
        if (G1 != null) {
        }
        i = 0;
        uyaVarArr2 = uyaVarArr;
        while (i < uyaVarArr2.length) {
        }
        this.f = false;
        Z1();
        b = this.G;
        if (b != 1) {
        }
        y1(this.I, this.J, false);
        sz5Var = this.t0;
        if (sz5Var != null) {
        }
        return this.fragmentView;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.V1) {
            a2(true, false);
            return;
        }
        if (i == xw7.u1 && this.k0) {
            pk7 messagesController = getMessagesController();
            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL") || messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return sdf.a(new b20(this, (byte) 9), p0c.A6, p0c.x6, p0c.B6, p0c.c6, p0c.J9, p0c.I9, p0c.e6, p0c.f6, p0c.C6, p0c.k7, p0c.s6, p0c.c7, p0c.k6, p0c.Fi, p0c.K9, p0c.j7, p0c.D6, p0c.S6, p0c.Q6, p0c.R6, p0c.b5, p0c.k5, p0c.d5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fp2.h(p0c.v0(null, p0c.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.k0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        nn6 nn6Var = (nn6) this.b[5];
        if (nn6Var != null) {
            nn6Var.O.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.k0 || this.a != 12) {
            int i = this.a;
            uya[] uyaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (uya uyaVar : uyaVarArr) {
                        if (uyaVar != null) {
                            uyaVar.f();
                        }
                    }
                    w1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    uyaVarArr[i].c(true);
                    T1(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    uyaVarArr[i].c(true);
                    T1(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && uyaVarArr[i].c(false)) {
                    T1(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((nn6) uyaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    uyaVarArr[i].c(true);
                    T1(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    uyaVarArr[i].c(true);
                    T1(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    uyaVarArr[i].c(true);
                    T1(12, true, null, true);
                    return false;
                }
            } else if (z && uyaVarArr[i].c(true)) {
                T1(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        S1(this.b[this.a].a(), false);
        po6 po6Var = this.c0;
        if (po6Var != null) {
            int i = po6.G;
            po6Var.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        byte b = 0;
        if (dialog == this.h) {
            ArrayList arrayList = this.r;
            if (!arrayList.isEmpty() && getParentActivity() != null) {
                try {
                    getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
        }
        if (dialog == this.n) {
            ArrayList arrayList2 = this.s;
            if (arrayList2.isEmpty() || getParentActivity() == null) {
                return;
            }
            bm.h3(new rl6(this, b), 200L);
            this.f0++;
            try {
                getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
            } catch (Exception unused2) {
                O1();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, xw7.V1);
        getNotificationCenter().b(this, xw7.u1);
        if (this.G == 0) {
            pk7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new TLMethod_help_getAppConfig(), new ye7(messagesController, (byte) 24), 10);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            uya[] uyaVarArr = this.b;
            if (i >= uyaVarArr.length) {
                break;
            }
            uya uyaVar = uyaVarArr[i];
            if (uyaVar != null) {
                uyaVar.f();
            }
            i++;
        }
        de deVar = this.S;
        if (deVar != null) {
            deVar.dismiss();
            this.S = null;
        }
        for (Runnable runnable : this.m0) {
            if (runnable != null) {
                bm.r(runnable);
            }
        }
        getNotificationCenter().n(this, xw7.V1);
        getNotificationCenter().n(this, xw7.u1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        bm.D2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            O1();
            return;
        }
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        byte b = 0;
        boolean z = iArr[0] == 0;
        if (i == 241) {
            int i2 = this.a;
            if (i2 == 0) {
                bp6 bp6Var = (bp6) this.b[i2];
                int i3 = bp6.k0;
                Activity parentActivity = bp6Var.j0.getParentActivity();
                if (parentActivity != null) {
                    if (xwa.b(a.b)) {
                        bp6Var.O = true;
                        bp6Var.h(null);
                        return;
                    } else {
                        if (bp6Var.V || parentActivity.shouldShowRequestPermissionRationale(xwa.c())) {
                            return;
                        }
                        try {
                            parentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a.b.getPackageName())));
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (i == 6) {
            this.w = false;
            int i4 = this.a;
            if (i4 == 0) {
                uya uyaVar = this.b[i4];
                ((bp6) uyaVar).O = true;
                uyaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i5 = this.a;
            if (i5 == 0) {
                ((bp6) this.b[i5]).p();
            }
            O1();
            return;
        }
        if (i == 20) {
            if (z) {
                ((nn6) this.b[5]).O.l();
            }
        } else if (i == 151 && z) {
            nn6 nn6Var = (nn6) this.b[5];
            nn6Var.post(new am6(nn6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        uya uyaVar;
        int i;
        uya[] uyaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        bm.Z2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                uya uyaVar2 = uyaVarArr[i2];
                if ((uyaVar2 instanceof fo6) && (i = ((fo6) uyaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    uyaVarArr[this.a].c(true);
                    T1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (uyaVar = uyaVarArr[i3]) != null) {
            uyaVar.j();
        }
        if (A1()) {
            bm.x1(this.fragmentView);
            bm.a3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= uyaVarArr.length) {
            return;
        }
        uyaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.V == null || this.Y == null || this.X == null || this.W == null || this.O == null || this.N == null || this.c == null) {
                return;
            }
            for (uya uyaVar : this.b) {
                if (uyaVar == null) {
                    return;
                }
            }
            Z1();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.E ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                uya uyaVar = this.b[i];
                if (uyaVar != null) {
                    uyaVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            sb.append(this.y ? "_" + this.currentAccount : "");
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            Q1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void w1() {
        String str;
        Context context = a.b;
        if (this.y) {
            str = "_" + this.currentAccount;
        } else {
            str = "";
        }
        SharedPreferences.Editor edit = context.getSharedPreferences("logininfo2".concat(str), 0).edit();
        edit.clear();
        edit.commit();
    }

    public final void y1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
        final byte b = 1;
        if (auth_sentcode instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
            TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) auth_sentcode;
            bundle.putString("product", tL_auth_sentCodePaymentRequired.store_product);
            bundle.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
            bundle.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
            bundle.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
            bundle.putString("currency", tL_auth_sentCodePaymentRequired.currency);
            bundle.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
            bundle.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
            T1(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        final byte b2 = 0;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.u0) {
            if (!b.b.hasServices()) {
                zf4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                R1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
            K1(0, true);
            this.u0 = true;
            String string = bundle.getString("phoneFormated");
            if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                zf4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new ul6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: vl6
                    public final /* synthetic */ cp6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b3 = b2;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        cp6 cp6Var = this.b;
                        switch (b3) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + cp6.x1(exc);
                                zf4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                cp6Var.R1(bundle2, auth_sentcode2, str2);
                                break;
                            default:
                                zf4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + cp6.x1(exc);
                                zf4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                cp6Var.R1(bundle2, auth_sentcode2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            ne4 ne4Var = new ne4(a.b, l3a.a, null, new gxf((byte) 13));
            byte[] bArr = auth_sentcode.type.nonce;
            String str2 = l21.f;
            bld bldVar = ne4Var.i;
            uje ujeVar = new uje(bldVar, bArr, str2);
            bldVar.b.d(0, ujeVar);
            dvd.a(ujeVar, new k59((Object) new m3a(), (byte) 25)).addOnSuccessListener(new ul6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: vl6
                public final /* synthetic */ cp6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b3 = b;
                    TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                    Bundle bundle2 = bundle;
                    cp6 cp6Var = this.b;
                    switch (b3) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + cp6.x1(exc);
                            zf4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            cp6Var.R1(bundle2, auth_sentcode2, str22);
                            break;
                        default:
                            zf4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + cp6.x1(exc);
                            zf4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            cp6Var.R1(bundle2, auth_sentcode2, str3);
                            break;
                    }
                }
            });
            return;
        }
        bundle.putString("phoneHash", auth_sentcode.phone_code_hash);
        TLRPC.auth_CodeType auth_codetype = auth_sentcode.next_type;
        if (auth_codetype instanceof TLRPC.TL_auth_codeTypeCall) {
            bundle.putInt("nextType", 4);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeFlashCall) {
            bundle.putInt("nextType", 3);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeSms) {
            bundle.putInt("nextType", 2);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeMissedCall) {
            bundle.putInt("nextType", 11);
        } else if (auth_codetype instanceof TLRPC.TL_auth_codeTypeFragmentSms) {
            bundle.putInt("nextType", 15);
        }
        if (auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeApp) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            bundle.putInt("length", auth_sentcode.type.length);
            T1(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = l21.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", auth_sentcode.type.length);
            T1(4, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            T1(3, z, bundle, false);
            return;
        }
        if ((auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) || (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            T1(2, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", auth_sentcode.type.url);
            bundle.putInt("length", auth_sentcode.type.length);
            T1(15, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putString("prefix", auth_sentcode.type.prefix);
            T1(11, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            T1(12, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
            bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
            T1(14, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
            String str3 = auth_sentcodetype2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            T1(16, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
            String str4 = auth_sentcodetype2.beginning;
            if (str4 != null) {
                bundle.putString("beginning", str4);
            }
            T1(17, z, bundle, false);
        }
    }

    public final HashSet z1() {
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            SubscriptionManager from = SubscriptionManager.from(getParentActivity());
            int i = Build.VERSION.SDK_INT;
            List<SubscriptionInfo> completeActiveSubscriptionInfoList = i >= 30 ? from.getCompleteActiveSubscriptionInfoList() : null;
            if ((completeActiveSubscriptionInfoList == null || completeActiveSubscriptionInfoList.isEmpty()) && i >= 28) {
                completeActiveSubscriptionInfoList = from.getAccessibleSubscriptionInfoList();
            }
            if (completeActiveSubscriptionInfoList == null || completeActiveSubscriptionInfoList.isEmpty()) {
                completeActiveSubscriptionInfoList = from.getActiveSubscriptionInfoList();
            }
            if (completeActiveSubscriptionInfoList != null) {
                for (int i2 = 0; i2 < completeActiveSubscriptionInfoList.size(); i2++) {
                    String number = completeActiveSubscriptionInfoList.get(i2).getNumber();
                    if (!TextUtils.isEmpty(number)) {
                        hashSet.add(number);
                    }
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
        return hashSet;
    }

    public cp6() {
        super(null);
        this.b = new uya[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.E = true;
        this.F = false;
        this.G = (byte) 0;
        this.L = new AnimatorSet[2];
        this.R = new boolean[]{true, false};
        this.b0 = false;
        this.l0 = new boolean[2];
        this.m0 = new Runnable[2];
        this.n0 = new boolean[2];
    }
}
