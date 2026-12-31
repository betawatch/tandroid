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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class tl6 extends e implements ss7 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public ji6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public ahd M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public m9f Q;
    public ds4 R;
    public c27 S;
    public int T;
    public final boolean[] U;
    public bf V;
    public ca1 W;
    public jl6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final iqa[] b;
    public b29 b0;
    public s53 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public ju5 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public il6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public xi3 k0;
    public TextView l0;
    public boolean m0;
    public Dialog n;
    public boolean n0;
    public final boolean[] o0;
    public final Runnable[] p0;
    public final boolean[] q0;
    public final ArrayList r;
    public boolean r0;
    public final ArrayList s;
    public Space s0;
    public View t0;
    public boolean u0;
    public boolean v0;
    public boolean w;
    public vv5 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public okd y0;
    public int z0;

    static {
        G0 = oia.o() <= 1 ? (short) 150 : (short) 100;
    }

    public tl6(int i) {
        super(null);
        this.b = new iqa[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.H = true;
        this.I = false;
        this.J = (byte) 0;
        this.O = new AnimatorSet[2];
        this.U = new boolean[]{true, false};
        this.e0 = false;
        this.o0 = new boolean[2];
        this.p0 = new Runnable[2];
        this.q0 = new boolean[2];
        this.currentAccount = i;
        this.y = true;
    }

    public static void B1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void C1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(ave.d0(i, 1, -1));
            } else if (i != i2) {
                ave.G1(background, i, true);
            }
        }
    }

    public static String E1(Exception exc) {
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

    public static Bundle N1(int i, boolean z) {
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
            qe4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, oh2 oh2Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = rf6.M0(2131745599, null);
            bfVar.X = rf6.M0(2131753679, "BannedPhoneNumber");
        } else if (oh2Var == null || (list = (List) oh2Var.c) == null || list.isEmpty() || ((oy2) oh2Var.b) == null) {
            bfVar.V = rf6.M0(2131745599, null);
            bfVar.X = rf6.M0(2131748821, null);
        } else {
            Iterator it = ((List) oh2Var.c).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (oc8.i(str, false).length() - ((oy2) oh2Var.b).c.length() < i) {
                bfVar.V = rf6.M0(2131742166, null);
                bfVar.X = pm.X2(rf6.a0("ShortNumberInfo", null, 2131744879, ((oy2) oh2Var.b).a, (String) oh2Var.d));
            } else {
                bfVar.V = rf6.M0(2131745599, null);
                bfVar.X = rf6.M0(2131748821, null);
            }
        }
        alertDialog$Builder.h(rf6.M0(2131753016, "BotHelp"), new li(str, eVar, z));
        alertDialog$Builder.j(rf6.M0(2131747363, "OK"), null);
        eVar.showDialog(bfVar);
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        pm.F3(3.5f, view, null);
        if (z && (view instanceof m08)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            m08 m08Var = (m08) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = m08Var.getAttachedEditText();
            m00 m00Var = new m00(attachedEditText, atomicReference, false, (byte) 5);
            m08Var.a(1.0f);
            tb5 tb5Var = new tb5((Object) m08Var, (Object) view, (Object) attachedEditText, (Object) m00Var, (byte) 15);
            atomicReference.set(tb5Var);
            view.postDelayed(tb5Var, 2000L);
            view.setTag(R.id.timeout_callback, tb5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(m00Var);
            }
        }
    }

    public static void X1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(zo6.o(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(zo6.o(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(zo6.o(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                X1((Bundle) obj, editor, str2);
            }
        }
    }

    public final void D1() {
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

    public final void F1(final Bundle bundle, final ngd ngdVar, boolean z) {
        final byte b = 1;
        if (ngdVar instanceof bhd) {
            bhd bhdVar = (bhd) ngdVar;
            bundle.putString("product", bhdVar.store_product);
            bundle.putString("phoneHash", bhdVar.phone_code_hash);
            bundle.putString("support_email_address", bhdVar.support_email_address);
            bundle.putString("support_email_subject", bhdVar.support_email_subject);
            bundle.putString("currency", bhdVar.currency);
            bundle.putInt("premium_days", bhdVar.premium_days);
            bundle.putLong("amount", bhdVar.amount);
            a2(18, true, bundle, true);
            return;
        }
        ogd ogdVar = ngdVar.type;
        byte b2 = 12;
        byte b3 = 14;
        final byte b4 = 0;
        if ((ogdVar instanceof sgd) && !ogdVar.verifiedFirebase && !this.x0) {
            if (!b.b.hasServices()) {
                qe4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                Y1(bundle, ngdVar, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            sgd sgdVar = (sgd) ngdVar.type;
            R1(0, true);
            this.x0 = true;
            String string = bundle.getString("phoneFormated");
            if (sgdVar.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(sgdVar.play_integrity_nonce, 8));
                qe4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(sgdVar.play_integrity_project_id).build()).addOnSuccessListener(new li6(this, bundle, ngdVar, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: mi6
                    public final /* synthetic */ tl6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b5 = b4;
                        ngd ngdVar2 = ngdVar;
                        Bundle bundle2 = bundle;
                        tl6 tl6Var = this.b;
                        switch (b5) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + tl6.E1(exc);
                                qe4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                tl6Var.Y1(bundle2, ngdVar2, str2);
                                break;
                            default:
                                qe4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + tl6.E1(exc);
                                qe4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                tl6Var.Y1(bundle2, ngdVar2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            fd4 fd4Var = new fd4(a.b, qw9.a, null, new yj2(b3));
            byte[] bArr = ngdVar.type.nonce;
            String str2 = n21.f;
            rfg rfgVar = fd4Var.i;
            ceh cehVar = new ceh(rfgVar, bArr, str2);
            rfgVar.b.d(0, cehVar);
            zpg.a(cehVar, new w6b(new rw9(), b2)).addOnSuccessListener(new li6(this, string, ngdVar, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: mi6
                public final /* synthetic */ tl6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b5 = b;
                    ngd ngdVar2 = ngdVar;
                    Bundle bundle2 = bundle;
                    tl6 tl6Var = this.b;
                    switch (b5) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + tl6.E1(exc);
                            qe4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            tl6Var.Y1(bundle2, ngdVar2, str22);
                            break;
                        default:
                            qe4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + tl6.E1(exc);
                            qe4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            tl6Var.Y1(bundle2, ngdVar2, str3);
                            break;
                    }
                }
            });
            return;
        }
        bundle.putString("phoneHash", ngdVar.phone_code_hash);
        igd igdVar = ngdVar.next_type;
        if (igdVar == igd.a) {
            bundle.putInt("nextType", 4);
        } else if (igdVar == igd.b) {
            bundle.putInt("nextType", 3);
        } else if (igdVar == igd.e) {
            bundle.putInt("nextType", 2);
        } else if (igdVar == igd.d) {
            bundle.putInt("nextType", 11);
        } else if (igdVar == igd.c) {
            bundle.putInt("nextType", 15);
        }
        if (ngdVar.type instanceof pgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            bundle.putInt("length", ngdVar.type.length);
            a2(1, z, bundle, false);
            return;
        }
        int i = ngdVar.timeout;
        if (i == 0) {
            boolean z2 = n21.a;
            i = 60;
            ngdVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        ogd ogdVar2 = ngdVar.type;
        if (ogdVar2 instanceof qgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", ngdVar.type.length);
            a2(4, z, bundle, false);
            return;
        }
        if (ogdVar2 instanceof tgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", ngdVar.type.pattern);
            a2(3, z, bundle, false);
            return;
        }
        if ((ogdVar2 instanceof xgd) || (ogdVar2 instanceof sgd)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", ngdVar.type.length);
            bundle.putBoolean("firebase", ngdVar.type instanceof sgd);
            a2(2, z, bundle, false);
            return;
        }
        if (ogdVar2 instanceof ugd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", ngdVar.type.url);
            bundle.putInt("length", ngdVar.type.length);
            a2(15, z, bundle, false);
            return;
        }
        if (ogdVar2 instanceof vgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", ngdVar.type.length);
            bundle.putString("prefix", ngdVar.type.prefix);
            a2(11, z, bundle, false);
            return;
        }
        if (ogdVar2 instanceof wgd) {
            bundle.putBoolean("googleSignInAllowed", ogdVar2.google_signin_allowed);
            a2(12, z, bundle, false);
            return;
        }
        if (ogdVar2 instanceof rgd) {
            bundle.putBoolean("googleSignInAllowed", ogdVar2.google_signin_allowed);
            bundle.putString("emailPattern", ngdVar.type.email_pattern);
            bundle.putInt("length", ngdVar.type.length);
            bundle.putInt("nextPhoneLoginDate", ngdVar.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", ngdVar.type.reset_available_period);
            bundle.putInt("resetPendingDate", ngdVar.type.reset_pending_date);
            a2(14, z, bundle, false);
            return;
        }
        if (ogdVar2 instanceof zgd) {
            String str3 = ogdVar2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            a2(16, z, bundle, false);
            return;
        }
        if (ogdVar2 instanceof ygd) {
            String str4 = ogdVar2.beginning;
            if (str4 != null) {
                bundle.putString("beginning", str4);
            }
            a2(17, z, bundle, false);
        }
    }

    public final HashSet G1() {
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
            qe4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean H1() {
        return this.b[this.a].a() && !pm.E1();
    }

    public final boolean I1() {
        return this.J == 4 && !getConnectionsManager().isTestBackend();
    }

    public final void J1(Bundle bundle, ngd ngdVar, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            qe4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, ngdVar, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        s0e s0eVar = new s0e();
        s0eVar.phone_number = str;
        s0eVar.phone_code_hash = ngdVar.phone_code_hash;
        s0eVar.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(s0eVar, new pi6((byte) 0, this, ngdVar, bundle, z), 10);
    }

    public final void K1(String str, ngd ngdVar, Bundle bundle, boolean z, rw9 rw9Var) {
        tl6 tl6Var;
        boolean optBoolean;
        boolean optBoolean2;
        oig oigVar = ((pki) ((qi9) rw9Var.a)).b;
        String str2 = oigVar == null ? null : oigVar.a;
        if (str2 == null) {
            qe4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            Y1(bundle, ngdVar, "SAFETYNET_NULL_JWS");
            return;
        }
        s0e s0eVar = new s0e();
        s0eVar.phone_number = str;
        s0eVar.phone_code_hash = ngdVar.phone_code_hash;
        s0eVar.safety_net_token = str2;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            qe4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, ngdVar, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            tl6Var = null;
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            optBoolean = jSONObject.optBoolean("basicIntegrity");
            optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
        } catch (JSONException e) {
            e = e;
            tl6Var = this;
        }
        try {
            if (!optBoolean) {
                if (optBoolean2) {
                    qe4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                    Y1(bundle, ngdVar, "SAFETYNET_BASICINTEGRITY_FALSE");
                    return;
                } else {
                    qe4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                    Y1(bundle, ngdVar, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                    return;
                }
            }
            if (optBoolean2) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(s0eVar, new pi6((byte) 1, this, ngdVar, bundle, z), 10);
            } else {
                if (optBoolean2) {
                    return;
                }
                qe4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                Y1(bundle, ngdVar, "SAFETYNET_CTSPROFILEMATCH_FALSE");
            }
        } catch (JSONException e2) {
            e = e2;
            qe4.g(e, true);
            qe4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
            tl6Var.Y1(bundle, ngdVar, "SAFETYNET_JSON_EXCEPTION");
        }
    }

    public final void L1(jxb jxbVar, String str, String str2, String str3) {
        O1(false, true);
        if (jxbVar == null) {
            if (str == null || str2 == null || str3 == null) {
                a2(0, true, null, true);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("phoneFormated", str);
            bundle.putString("phoneHash", str2);
            bundle.putString("code", str3);
            a2(5, true, bundle, false);
            return;
        }
        if (jxbVar.text.equals("2FA_RECENT_CONFIRM")) {
            P1(rf6.M0(2131745599, null), rf6.M0(2131745643, "ResetAccountCancelledAlert"));
            return;
        }
        if (!jxbVar.text.startsWith("2FA_CONFIRM_WAIT_")) {
            P1(rf6.M0(2131745599, null), jxbVar.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.A(jxbVar.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        a2(8, true, bundle2, false);
    }

    public final void M1(String str, String str2, String str3) {
        R1(0, true);
        awd awdVar = new awd();
        awdVar.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(awdVar, new gv0(this, str, str2, str3), 10);
    }

    public final void O1(boolean z, boolean z2) {
        bf bfVar;
        if (this.T != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.T, true);
            }
            this.T = 0;
        }
        byte b = this.J;
        if ((b == 1 || b == 4) && (bfVar = this.V) != null) {
            bfVar.dismiss();
            this.V = null;
        }
        c2(false, z2, false);
    }

    public final void P1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = str;
        bfVar.X = str2;
        alertDialog$Builder.j(rf6.M0(2131747363, "OK"), null);
        showDialog(bfVar);
    }

    public final void R1(int i, boolean z) {
        byte b = this.J;
        if ((b != 1 && b != 4) || i != 0) {
            this.T = i;
            c2(true, z, false);
        } else {
            if (this.V != null || getParentActivity() == null || getParentActivity().isFinishing()) {
                return;
            }
            bf bfVar = new bf(3, null, getParentActivity());
            this.V = bfVar;
            bfVar.m0 = false;
            bfVar.show();
        }
    }

    public final void S1(fgd fgdVar, boolean z) {
        gg7.w1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(fgdVar.user.id);
        zhf.h(this.currentAccount).b();
        gg7.w1(this.currentAccount).O();
        zhf.h(this.currentAccount).Y = this.H;
        zhf.h(this.currentAccount).v(fgdVar.user);
        zhf.h(this.currentAccount).u(true);
        wi7 c0 = wi7.c0(this.currentAccount);
        c0.a.b(new wh7(c0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(fgdVar.user);
        wi7.c0(this.currentAccount).s1(arrayList, null, true, true);
        gg7.w1(this.currentAccount).n4(fgdVar.user, false, false);
        uv2 r = uv2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new yu2(r, (byte) 0));
        Utilities.d.b(new je7(gg7.w1(this.currentAccount), (byte) 5));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        hoa n = hoa.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new ui3(n, j, z, z2, str, i));
        gg7.w1(this.currentAccount).c3(true);
        gg7.w1(this.currentAccount).s3();
        gg7.w1(this.currentAccount).K(false);
        byte[] bArr = fgdVar.future_auth_token;
        if (bArr != null) {
            boolean z3 = n21.a;
            qe4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = z1h.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, fgdVar);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((fgd) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((fgd) arrayList2.get(i3)).getObjectSize());
                    ((fgd) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            qe4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            gg7 w1 = gg7.w1(this.currentAccount);
            w1.Z1.put(0, true);
            w1.a2.put(0, true);
        }
        cw6.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = fgdVar.setup_password_required;
        int i4 = fgdVar.otherwise_relogin_days;
        if (getParentActivity() != null) {
            pm.p3(getParentActivity(), false);
        }
        D1();
        if (!(getParentActivity() instanceof LaunchActivity)) {
            if (getParentActivity() instanceof ExternalActionActivity) {
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
                externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
                externalActionActivity.c.Z();
                ActionBarLayout actionBarLayout = externalActionActivity.d;
                if (actionBarLayout != null) {
                    actionBarLayout.Z();
                }
                cqa cqaVar = externalActionActivity.e;
                if (cqaVar != null) {
                    cqaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.u0 = true;
            ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new v74((byte) 2, z));
            this.u0 = false;
            finishFragment();
            return;
        }
        if (z && z4) {
            nef nefVar = new nef(6, null);
            nefVar.M = i4;
            nefVar.N = true;
            presentFragment(nefVar, true);
        } else {
            Bundle m = os2.m("afterSignup", z);
            hn6 hn6Var = new hn6();
            hn6Var.A0(m);
            presentFragment(hn6Var, true);
        }
        ws7.f(this.currentAccount).k(ws7.l0, new Object[0]);
        rf6.D0().V0(this.currentAccount, true);
        mi9.e0(true);
    }

    public final void T1() {
        if (this.U[this.N ? 1 : 0]) {
            if (this.Z.getTag() == null) {
                this.b[this.a].h(null);
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = rf6.M0(2131744250, "StopLoadingTitle");
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131744251, "StopLoading");
            alertDialog$Builder.j(rf6.M0(2131742621, "WaitMore"), null);
            alertDialog$Builder.g(rf6.M0(2131744259, "Stop"), new ni6(this, (byte) 0));
            showDialog(bfVar);
        }
    }

    public final void V1() {
        int i = this.i0;
        if (i > 0) {
            i--;
            this.i0 = i;
        }
        if (i > 0 || !this.h0) {
            return;
        }
        this.h0 = false;
        int i2 = this.a;
        if (i2 == 0) {
            iqa iqaVar = this.b[i2];
            if (iqaVar instanceof sl6) {
                int i3 = sl6.o0;
                ((sl6) iqaVar).s();
            }
        }
    }

    public final void W1(String str, ngd ngdVar) {
        if (this.fragmentView == null) {
            this.w0 = new vv5(this, str, ngdVar, (byte) 26);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, ngdVar, true);
    }

    public final void Y1(Bundle bundle, ngd ngdVar, String str) {
        if (this.x0) {
            O1(false, true);
            this.x0 = false;
            t0e t0eVar = new t0e();
            t0eVar.phone_number = bundle.getString("phoneFormated");
            t0eVar.phone_code_hash = ngdVar.phone_code_hash;
            t0eVar.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(t0eVar, new sy3(this, bundle, (byte) 20), 10);
        }
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.e0 == z && z2) {
            return;
        }
        this.e0 = z;
        byte b = 0;
        if (pm.E1()) {
            z = false;
        }
        if (z) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(t43.f);
            this.d.addUpdateListener(new ki6(this, b));
            this.d.addListener(new ti6(this, b));
            this.d.start();
            return;
        }
        pm.D2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(dv3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new ki6(this, b2));
        this.d.addListener(new ti6(this, b2));
        this.d.start();
    }

    public final void a2(int i, boolean z, Bundle bundle, boolean z2) {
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
            this.N = true;
            b2(false, z);
            c2(false, z, false);
            this.N = false;
            c2(false, z, false);
            if (!z) {
                b2(true, false);
            }
        } else {
            this.N = false;
            b2(false, z);
            c2(false, z, false);
            if (i != 8) {
                this.N = true;
            }
        }
        iqa[] iqaVarArr = this.b;
        if (!z) {
            this.Y.setVisibility((iqaVarArr[i].b() || this.y) ? 0 : 8);
            iqaVarArr[this.a].setVisibility(8);
            iqaVarArr[this.a].g();
            this.a = i;
            iqaVarArr[i].m(bundle, false);
            iqaVarArr[i].setVisibility(0);
            setParentActivityTitle(iqaVarArr[i].getHeaderName());
            iqaVarArr[i].j();
            Z1(iqaVarArr[i].a(), false);
            return;
        }
        iqa iqaVar = iqaVarArr[this.a];
        iqa iqaVar2 = iqaVarArr[i];
        this.a = i;
        this.Y.setVisibility((iqaVar2.b() || this.y) ? 0 : 8);
        iqaVar2.m(bundle, false);
        setParentActivityTitle(iqaVar2.getHeaderName());
        iqaVar2.j();
        Point point = pm.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        iqaVar2.setX(i2);
        iqaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new ux(this, z3, iqaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(iqaVar, (Property<iqa, Float>) property, i3), ObjectAnimator.ofFloat(iqaVar2, (Property<iqa, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        Z1(iqaVar2.a(), true);
    }

    public final void b2(boolean z, boolean z2) {
        TimeInterpolator timeInterpolator;
        boolean z3 = this.N;
        boolean z4 = !z3;
        boolean[] zArr = this.U;
        if (zArr[z3 ? 1 : 0] != z) {
            AnimatorSet[] animatorSetArr = this.O;
            AnimatorSet animatorSet = animatorSetArr[z3 ? 1 : 0];
            if (animatorSet != null) {
                if (z2) {
                    animatorSet.removeAllListeners();
                }
                animatorSetArr[this.N ? 1 : 0].cancel();
            }
            boolean z5 = this.N;
            zArr[z5 ? 1 : 0] = z;
            if (!z2) {
                if (z3) {
                    return;
                }
                this.R.e(z, z2);
                return;
            }
            animatorSetArr[z5 ? 1 : 0] = new AnimatorSet();
            if (!z3) {
                this.R.e(z, z2);
            }
            animatorSetArr[this.N ? 1 : 0].addListener(new z5(this, z4, z, (byte) 4));
            int i = ws7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = pm.F;
                i = ws7.d3;
            } else {
                timeInterpolator = pm.G;
            }
            animatorSetArr[this.N ? 1 : 0].setDuration(i);
            animatorSetArr[this.N ? 1 : 0].setInterpolator(timeInterpolator);
            animatorSetArr[this.N ? 1 : 0].start();
        }
    }

    public final void c2(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.o0;
        if (z2 && zArr[this.N ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pm.h3(new oi6(this, z, z2, z3));
            return;
        }
        boolean z4 = this.N;
        boolean[] zArr2 = this.q0;
        if (z3 || !z4) {
            zArr2[z4 ? 1 : 0] = false;
            zArr[z4 ? 1 : 0] = z;
        } else {
            zArr[z4 ? 1 : 0] = z;
            if (z2) {
                boolean z5 = zArr2[z4 ? 1 : 0];
                Runnable[] runnableArr = this.p0;
                if (z5) {
                    pm.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.N ? 1 : 0] = false;
                    return;
                } else if (z) {
                    oi6 oi6Var = new oi6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = oi6Var;
                    pm.i3(oi6Var, 2000L);
                    zArr2[this.N ? 1 : 0] = true;
                    return;
                }
            }
        }
        AnimatorSet animatorSet = this.P;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        if (!z4) {
            this.R.b.a(z, z2);
            return;
        }
        float f = 0.0f;
        float f2 = 1.0f;
        if (z2) {
            this.P = new AnimatorSet();
            if (z) {
                f2 = 0.0f;
                f = 1.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            ofFloat.addListener(new ij4(this, z, (byte) 11));
            ofFloat.addUpdateListener(new ki6(this, (byte) 2));
            this.P.playTogether(ofFloat);
            this.P.setDuration(150L);
            this.P.start();
            return;
        }
        RadialProgressView radialProgressView = this.Z;
        if (z) {
            radialProgressView.setVisibility(0);
            this.Z.setScaleX(1.0f);
            this.Z.setScaleY(1.0f);
            this.Z.setAlpha(1.0f);
            return;
        }
        radialProgressView.setTag(null);
        this.Z.setVisibility(4);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.Z.setAlpha(0.0f);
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
                    qe4.g(e, true);
                }
            }
            if (this.u0) {
                this.t0 = this.fragmentView;
            }
            this.fragmentView = null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && !this.u0) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0467  */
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
        iqa[] iqaVarArr;
        int i;
        iqa[] iqaVarArr2;
        byte b;
        vv5 vv5Var;
        int i2;
        View view = this.t0;
        if (view != null) {
            this.fragmentView = view;
            this.t0 = null;
            return view;
        }
        final byte b2 = 0;
        this.actionBar.setAddToContainer(false);
        byte b3 = 6;
        this.actionBar.setActionBarMenuOnItemClick(new uv5(this, b3));
        this.N = false;
        boolean[] zArr = this.U;
        final byte b4 = 1;
        zArr[0] = true;
        zArr[1] = false;
        ca1 ca1Var = new ca1((byte) 5, context, this);
        this.W = ca1Var;
        ca1Var.setDelegate(new dx0(this, b4));
        this.fragmentView = this.W;
        byte b5 = 4;
        je jeVar = new je(this, context, b5);
        jeVar.setFillViewport(true);
        this.W.addView(jeVar, g2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c0 = linearLayout;
        linearLayout.setOrientation(1);
        jeVar.addView(this.c0, g2i.x(-1, -2, 51));
        Space space = new Space(context);
        this.s0 = space;
        space.setMinimumHeight(pm.S1() ? 0 : pm.m);
        this.c0.addView(this.s0);
        ju5 ju5Var = new ju5(b5, context, this);
        this.d0 = ju5Var;
        this.c0.addView(ju5Var, g2i.l(1.0f, -1, 0));
        s53 s53Var = new s53(context);
        this.c = s53Var;
        s53Var.setViewToFindFocus(this.d0);
        this.c0.addView(this.c, g2i.o(-1, ws7.G3));
        sl6 sl6Var = new sl6(this, context);
        iqa[] iqaVarArr3 = this.b;
        iqaVarArr3[0] = sl6Var;
        iqaVarArr3[1] = new yk6(this, context, 1);
        final byte b6 = 2;
        iqaVarArr3[2] = new yk6(this, context, 2);
        iqaVarArr3[3] = new yk6(this, context, 3);
        iqaVarArr3[4] = new yk6(this, context, 4);
        iqaVarArr3[5] = new gk6(this, context);
        iqaVarArr3[6] = new nj6(this, context);
        iqaVarArr3[7] = new yj6(this, context);
        iqaVarArr3[8] = new hk6(this, context);
        iqaVarArr3[9] = new jj6(this, context, 0);
        iqaVarArr3[10] = new jj6(this, context, 1);
        iqaVarArr3[11] = new yk6(this, context, 11);
        iqaVarArr3[12] = new kk6(this, context);
        iqaVarArr3[13] = new ej6(this, context, true);
        iqaVarArr3[14] = new ej6(this, context, false);
        iqaVarArr3[15] = new yk6(this, context, 15);
        iqaVarArr3[16] = new vj6(this, context, 16);
        iqaVarArr3[17] = new vj6(this, context, 17);
        int i3 = 18;
        iqaVarArr3[18] = new dl6(this, context);
        int i4 = 0;
        while (i4 < iqaVarArr3.length) {
            iqaVarArr3[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.d0.addView(iqaVarArr3[i4], g2i.d(-1, -1.0f, 17, pm.S1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, pm.S1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle N1 = this.J == 0 ? N1(this.currentAccount, this.y) : null;
        if (N1 != null && ((i2 = N1.getInt("currentViewNum", 0)) < 0 || i2 >= iqaVarArr3.length)) {
            N1 = null;
        }
        if (N1 != null) {
            this.a = N1.getInt("currentViewNum", 0);
            this.H = N1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                iqaVarArr = iqaVarArr3;
                if (i5 != 6) {
                    if (i5 == 7 && ((yj6) iqaVarArr[7]).h == null) {
                        this.a = 0;
                        D1();
                        N1 = null;
                    }
                    ds4 ds4Var = new ds4(this.resourceProvider, context, false);
                    this.R = ds4Var;
                    ds4Var.e(zArr[0], false);
                    this.S = new c27(this.R);
                    this.W.addView(this.R, g2i.d(56, 56.0f, (!rf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.R.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                        public final /* synthetic */ tl6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b2;
                            tl6 tl6Var = this.b;
                            switch (b7) {
                                case 0:
                                    tl6Var.T1();
                                    break;
                                case 1:
                                    if (tl6Var.onBackPressed(true)) {
                                        tl6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    xi3 xi3Var = tl6Var.k0;
                                    if (xi3Var != null) {
                                        xi3Var.run();
                                    }
                                    tl6Var.finishFragment();
                                    break;
                                default:
                                    tl6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((ata) this.S.c).b(new e30(this, b3));
                    ImageView imageView = new ImageView(context);
                    this.Y = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                        public final /* synthetic */ tl6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b4;
                            tl6 tl6Var = this.b;
                            switch (b7) {
                                case 0:
                                    tl6Var.T1();
                                    break;
                                case 1:
                                    if (tl6Var.onBackPressed(true)) {
                                        tl6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    xi3 xi3Var = tl6Var.k0;
                                    if (xi3Var != null) {
                                        xi3Var.run();
                                    }
                                    tl6Var.finishFragment();
                                    break;
                                default:
                                    tl6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.Y.setContentDescription(rf6.M0(2131754874, null));
                    int M = pm.M(4.0f);
                    this.Y.setPadding(M, M, M, M);
                    this.W.addView(this.Y, g2i.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.k0 != null) {
                        TextView textView = new TextView(context);
                        this.l0 = textView;
                        textView.setGravity(19);
                        this.l0.setTextSize(1, 15.0f);
                        this.l0.setLineSpacing(pm.M(2.0f), 1.0f);
                        this.l0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                        this.l0.setText(rf6.M0(2131742126, null));
                        bwe.X(this.l0, ave.k6, null);
                        this.W.addView(this.l0, g2i.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                            public final /* synthetic */ tl6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b7 = b6;
                                tl6 tl6Var = this.b;
                                switch (b7) {
                                    case 0:
                                        tl6Var.T1();
                                        break;
                                    case 1:
                                        if (tl6Var.onBackPressed(true)) {
                                            tl6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        xi3 xi3Var = tl6Var.k0;
                                        if (xi3Var != null) {
                                            xi3Var.run();
                                        }
                                        tl6Var.finishFragment();
                                        break;
                                    default:
                                        tl6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.a0 = imageView2;
                    b29 b29Var = new b29(context);
                    this.b0 = b29Var;
                    imageView2.setImageDrawable(b29Var);
                    final byte b7 = 3;
                    this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                        public final /* synthetic */ tl6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b7;
                            tl6 tl6Var = this.b;
                            switch (b72) {
                                case 0:
                                    tl6Var.T1();
                                    break;
                                case 1:
                                    if (tl6Var.onBackPressed(true)) {
                                        tl6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    xi3 xi3Var = tl6Var.k0;
                                    if (xi3Var != null) {
                                        xi3Var.run();
                                    }
                                    tl6Var.finishFragment();
                                    break;
                                default:
                                    tl6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.a0.setAlpha(0.0f);
                    this.a0.setVisibility(8);
                    this.W.addView(this.a0, g2i.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    h2(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.Z = radialProgressView;
                    radialProgressView.setSize(pm.M(20.0f));
                    this.Z.setAlpha(0.0f);
                    this.Z.setScaleX(0.1f);
                    this.Z.setScaleY(0.1f);
                    this.W.addView(this.Z, g2i.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    m9f m9fVar = new m9f(context);
                    this.Q = m9fVar;
                    m9fVar.setTransformType(0);
                    this.Q.setProgress(1.0f);
                    this.Q.setDrawBackground(false);
                    this.R.setContentDescription(rf6.M0(2131751277, null));
                    this.R.addView(this.Q, g2i.e(56, 56, 17));
                    this.R.a(this.Q);
                    if (N1 != null) {
                    }
                    i = 0;
                    iqaVarArr2 = iqaVarArr;
                    while (i < iqaVarArr2.length) {
                    }
                    this.f = false;
                    g2();
                    b = this.J;
                    if (b != 1) {
                    }
                    F1(this.L, this.M, false);
                    vv5Var = this.w0;
                    if (vv5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((nj6) iqaVarArr[6]).n == null) {
                    this.a = 0;
                    D1();
                    N1 = null;
                }
                ds4 ds4Var2 = new ds4(this.resourceProvider, context, false);
                this.R = ds4Var2;
                ds4Var2.e(zArr[0], false);
                this.S = new c27(this.R);
                this.W.addView(this.R, g2i.d(56, 56.0f, (!rf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.R.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                    public final /* synthetic */ tl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b2;
                        tl6 tl6Var = this.b;
                        switch (b72) {
                            case 0:
                                tl6Var.T1();
                                break;
                            case 1:
                                if (tl6Var.onBackPressed(true)) {
                                    tl6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                xi3 xi3Var = tl6Var.k0;
                                if (xi3Var != null) {
                                    xi3Var.run();
                                }
                                tl6Var.finishFragment();
                                break;
                            default:
                                tl6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((ata) this.S.c).b(new e30(this, b3));
                ImageView imageView3 = new ImageView(context);
                this.Y = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                    public final /* synthetic */ tl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b4;
                        tl6 tl6Var = this.b;
                        switch (b72) {
                            case 0:
                                tl6Var.T1();
                                break;
                            case 1:
                                if (tl6Var.onBackPressed(true)) {
                                    tl6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                xi3 xi3Var = tl6Var.k0;
                                if (xi3Var != null) {
                                    xi3Var.run();
                                }
                                tl6Var.finishFragment();
                                break;
                            default:
                                tl6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.Y.setContentDescription(rf6.M0(2131754874, null));
                int M2 = pm.M(4.0f);
                this.Y.setPadding(M2, M2, M2, M2);
                this.W.addView(this.Y, g2i.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.k0 != null && !this.m0 && this.n0) {
                    TextView textView2 = new TextView(context);
                    this.l0 = textView2;
                    textView2.setGravity(19);
                    this.l0.setTextSize(1, 15.0f);
                    this.l0.setLineSpacing(pm.M(2.0f), 1.0f);
                    this.l0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                    this.l0.setText(rf6.M0(2131742126, null));
                    bwe.X(this.l0, ave.k6, null);
                    this.W.addView(this.l0, g2i.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                        public final /* synthetic */ tl6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b6;
                            tl6 tl6Var = this.b;
                            switch (b72) {
                                case 0:
                                    tl6Var.T1();
                                    break;
                                case 1:
                                    if (tl6Var.onBackPressed(true)) {
                                        tl6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    xi3 xi3Var = tl6Var.k0;
                                    if (xi3Var != null) {
                                        xi3Var.run();
                                    }
                                    tl6Var.finishFragment();
                                    break;
                                default:
                                    tl6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.a0 = imageView22;
                b29 b29Var2 = new b29(context);
                this.b0 = b29Var2;
                imageView22.setImageDrawable(b29Var2);
                final byte b72 = 3;
                this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                    public final /* synthetic */ tl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b72;
                        tl6 tl6Var = this.b;
                        switch (b722) {
                            case 0:
                                tl6Var.T1();
                                break;
                            case 1:
                                if (tl6Var.onBackPressed(true)) {
                                    tl6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                xi3 xi3Var = tl6Var.k0;
                                if (xi3Var != null) {
                                    xi3Var.run();
                                }
                                tl6Var.finishFragment();
                                break;
                            default:
                                tl6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.a0.setAlpha(0.0f);
                this.a0.setVisibility(8);
                this.W.addView(this.a0, g2i.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                h2(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.Z = radialProgressView2;
                radialProgressView2.setSize(pm.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.W.addView(this.Z, g2i.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                m9f m9fVar2 = new m9f(context);
                this.Q = m9fVar2;
                m9fVar2.setTransformType(0);
                this.Q.setProgress(1.0f);
                this.Q.setDrawBackground(false);
                this.R.setContentDescription(rf6.M0(2131751277, null));
                this.R.addView(this.Q, g2i.e(56, 56, 17));
                this.R.a(this.Q);
                if (N1 != null) {
                    this.f = true;
                }
                i = 0;
                iqaVarArr2 = iqaVarArr;
                while (i < iqaVarArr2.length) {
                    iqa iqaVar = iqaVarArr2[i];
                    if (N1 != null) {
                        if (i < 1 || i > 4) {
                            iqaVar.k(N1);
                        } else if (i == this.a) {
                            iqaVar.k(N1);
                        }
                    }
                    if (this.a == i) {
                        this.Y.setVisibility((iqaVar.b() || this.y || this.J == 2) ? 0 : 8);
                        iqaVar.setVisibility(0);
                        iqaVar.j();
                        Z1(iqaVar.a(), false);
                        this.N = false;
                        b2(i == 0 || i == 5 || i == b3 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.N = true;
                        }
                    } else if (iqaVar.getVisibility() != 8) {
                        iqaVar.setVisibility(8);
                        iqaVar.g();
                    }
                    i++;
                    b3 = 6;
                }
                this.f = false;
                g2();
                b = this.J;
                if (b != 1 || b == 4) {
                    F1(this.L, this.M, false);
                }
                vv5Var = this.w0;
                if (vv5Var != null) {
                    this.w0 = null;
                    vv5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = N1.getInt("open");
            if (i6 != 0) {
                iqaVarArr = iqaVarArr3;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    D1();
                    N1 = null;
                }
                ds4 ds4Var22 = new ds4(this.resourceProvider, context, false);
                this.R = ds4Var22;
                ds4Var22.e(zArr[0], false);
                this.S = new c27(this.R);
                this.W.addView(this.R, g2i.d(56, 56.0f, (!rf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.R.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                    public final /* synthetic */ tl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b2;
                        tl6 tl6Var = this.b;
                        switch (b722) {
                            case 0:
                                tl6Var.T1();
                                break;
                            case 1:
                                if (tl6Var.onBackPressed(true)) {
                                    tl6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                xi3 xi3Var = tl6Var.k0;
                                if (xi3Var != null) {
                                    xi3Var.run();
                                }
                                tl6Var.finishFragment();
                                break;
                            default:
                                tl6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((ata) this.S.c).b(new e30(this, b3));
                ImageView imageView32 = new ImageView(context);
                this.Y = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                    public final /* synthetic */ tl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b4;
                        tl6 tl6Var = this.b;
                        switch (b722) {
                            case 0:
                                tl6Var.T1();
                                break;
                            case 1:
                                if (tl6Var.onBackPressed(true)) {
                                    tl6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                xi3 xi3Var = tl6Var.k0;
                                if (xi3Var != null) {
                                    xi3Var.run();
                                }
                                tl6Var.finishFragment();
                                break;
                            default:
                                tl6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.Y.setContentDescription(rf6.M0(2131754874, null));
                int M22 = pm.M(4.0f);
                this.Y.setPadding(M22, M22, M22, M22);
                this.W.addView(this.Y, g2i.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.k0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.a0 = imageView222;
                b29 b29Var22 = new b29(context);
                this.b0 = b29Var22;
                imageView222.setImageDrawable(b29Var22);
                final byte b722 = 3;
                this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
                    public final /* synthetic */ tl6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b7222 = b722;
                        tl6 tl6Var = this.b;
                        switch (b7222) {
                            case 0:
                                tl6Var.T1();
                                break;
                            case 1:
                                if (tl6Var.onBackPressed(true)) {
                                    tl6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                xi3 xi3Var = tl6Var.k0;
                                if (xi3Var != null) {
                                    xi3Var.run();
                                }
                                tl6Var.finishFragment();
                                break;
                            default:
                                tl6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.a0.setAlpha(0.0f);
                this.a0.setVisibility(8);
                this.W.addView(this.a0, g2i.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                h2(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.Z = radialProgressView22;
                radialProgressView22.setSize(pm.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.W.addView(this.Z, g2i.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                m9f m9fVar22 = new m9f(context);
                this.Q = m9fVar22;
                m9fVar22.setTransformType(0);
                this.Q.setProgress(1.0f);
                this.Q.setDrawBackground(false);
                this.R.setContentDescription(rf6.M0(2131751277, null));
                this.R.addView(this.Q, g2i.e(56, 56, 17));
                this.R.a(this.Q);
                if (N1 != null) {
                }
                i = 0;
                iqaVarArr2 = iqaVarArr;
                while (i < iqaVarArr2.length) {
                }
                this.f = false;
                g2();
                b = this.J;
                if (b != 1) {
                }
                F1(this.L, this.M, false);
                vv5Var = this.w0;
                if (vv5Var != null) {
                }
                return this.fragmentView;
            }
        }
        iqaVarArr = iqaVarArr3;
        ds4 ds4Var222 = new ds4(this.resourceProvider, context, false);
        this.R = ds4Var222;
        ds4Var222.e(zArr[0], false);
        this.S = new c27(this.R);
        this.W.addView(this.R, g2i.d(56, 56.0f, (!rf6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.R.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
            public final /* synthetic */ tl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7222 = b2;
                tl6 tl6Var = this.b;
                switch (b7222) {
                    case 0:
                        tl6Var.T1();
                        break;
                    case 1:
                        if (tl6Var.onBackPressed(true)) {
                            tl6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        xi3 xi3Var = tl6Var.k0;
                        if (xi3Var != null) {
                            xi3Var.run();
                        }
                        tl6Var.finishFragment();
                        break;
                    default:
                        tl6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((ata) this.S.c).b(new e30(this, b3));
        ImageView imageView322 = new ImageView(context);
        this.Y = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
            public final /* synthetic */ tl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7222 = b4;
                tl6 tl6Var = this.b;
                switch (b7222) {
                    case 0:
                        tl6Var.T1();
                        break;
                    case 1:
                        if (tl6Var.onBackPressed(true)) {
                            tl6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        xi3 xi3Var = tl6Var.k0;
                        if (xi3Var != null) {
                            xi3Var.run();
                        }
                        tl6Var.finishFragment();
                        break;
                    default:
                        tl6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.Y.setContentDescription(rf6.M0(2131754874, null));
        int M222 = pm.M(4.0f);
        this.Y.setPadding(M222, M222, M222, M222);
        this.W.addView(this.Y, g2i.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.k0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.a0 = imageView2222;
        b29 b29Var222 = new b29(context);
        this.b0 = b29Var222;
        imageView2222.setImageDrawable(b29Var222);
        final byte b7222 = 3;
        this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: ri6
            public final /* synthetic */ tl6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b72222 = b7222;
                tl6 tl6Var = this.b;
                switch (b72222) {
                    case 0:
                        tl6Var.T1();
                        break;
                    case 1:
                        if (tl6Var.onBackPressed(true)) {
                            tl6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        xi3 xi3Var = tl6Var.k0;
                        if (xi3Var != null) {
                            xi3Var.run();
                        }
                        tl6Var.finishFragment();
                        break;
                    default:
                        tl6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.a0.setAlpha(0.0f);
        this.a0.setVisibility(8);
        this.W.addView(this.a0, g2i.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        h2(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.Z = radialProgressView222;
        radialProgressView222.setSize(pm.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.W.addView(this.Z, g2i.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        m9f m9fVar222 = new m9f(context);
        this.Q = m9fVar222;
        m9fVar222.setTransformType(0);
        this.Q.setProgress(1.0f);
        this.Q.setDrawBackground(false);
        this.R.setContentDescription(rf6.M0(2131751277, null));
        this.R.addView(this.Q, g2i.e(56, 56, 17));
        this.R.a(this.Q);
        if (N1 != null) {
        }
        i = 0;
        iqaVarArr2 = iqaVarArr;
        while (i < iqaVarArr2.length) {
        }
        this.f = false;
        g2();
        b = this.J;
        if (b != 1) {
        }
        F1(this.L, this.M, false);
        vv5Var = this.w0;
        if (vv5Var != null) {
        }
        return this.fragmentView;
    }

    public final boolean d2(View view) {
        if (H1()) {
            return true;
        }
        return pm.J3(view);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.V1) {
            h2(true, false);
            return;
        }
        if (i == ws7.u1 && this.n0) {
            gg7 messagesController = getMessagesController();
            if (messagesController.A3.contains("SETUP_LOGIN_EMAIL") || messagesController.A3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    public final void e2(boolean z, boolean z2) {
        if (z == this.E0) {
            return;
        }
        ji6 ji6Var = this.F0;
        if (ji6Var != null) {
            pm.r(ji6Var);
            this.F0 = null;
        }
        this.E0 = z;
        this.a0.clearAnimation();
        ImageView imageView = this.a0;
        if (z2) {
            imageView.setVisibility(0);
            this.a0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new yhf(this, z, (byte) 27)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            this.a0.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    public final void f2(String str, String str2, String str3) {
        if (this.Z.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131745625, "ResetMyAccountWarningText");
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = rf6.M0(2131745627, "ResetMyAccountWarning");
        alertDialog$Builder.j(rf6.M0(2131745626, "ResetMyAccountWarningReset"), new zu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
        showDialog(bfVar);
    }

    public final void g2() {
        this.fragmentView.setBackgroundColor(ave.v0(null, ave.X5, false));
        ImageView imageView = this.Y;
        int i = ave.A6;
        int v0 = ave.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = ave.c6;
        int v02 = ave.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = ave.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = ave.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = ave.J9;
        radialProgressView.setProgressColor(ave.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(ave.v0(null, ave.I9, false));
        this.Q.setBackgroundColor(ave.v0(null, i3, false));
        for (iqa iqaVar : this.b) {
            iqaVar.updateColors();
        }
        s53 s53Var = this.c;
        q53 q53Var = s53Var.a;
        int v05 = ave.v0(null, ave.A6, false);
        if (v05 != s53Var.s || q53Var.getColorFilter() == null) {
            s53Var.s = v05;
            q53Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = ave.v0(null, ave.c6, false);
        int p = en2.p(v06, 30);
        boolean z = v06 != s53Var.w;
        s53Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = s53Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    s53.a(i4, view);
                } else if (z) {
                    ave.G1(view.getBackground(), v06, false);
                    ave.G1(view.getBackground(), p, true);
                }
                if (view instanceof r53) {
                    ((r53) view).updateColors();
                }
            }
            i4++;
        }
        il6 il6Var = this.f0;
        if (il6Var != null) {
            int i5 = il6.J;
            il6Var.b();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return eai.a(new q20(this, (byte) 9), ave.A6, ave.x6, ave.B6, ave.c6, ave.J9, ave.I9, ave.e6, ave.f6, ave.C6, ave.k7, ave.s6, ave.c7, ave.k6, ave.Fi, ave.K9, ave.j7, ave.D6, ave.S6, ave.Q6, ave.R6, ave.b5, ave.k5, ave.d5);
    }

    public final void h2(boolean z, boolean z2) {
        if (this.b0 != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.D0 != connectionState || z2) {
                this.D0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                byte b = 1;
                boolean z3 = sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(sharedPreferences.getString("proxy_ip", ""));
                int i = this.D0;
                boolean z4 = i == 3 || i == 5;
                boolean z5 = i == 1 || i == 2 || i == 4;
                if (z3) {
                    this.b0.b(true, z4, z);
                    e2(true, z);
                    return;
                }
                if ((!getMessagesController().q3 || oia.v1.isEmpty()) && !z5) {
                    e2(false, z);
                    return;
                }
                this.b0.b(true, z4, z);
                if (this.E0) {
                    return;
                }
                ji6 ji6Var = this.F0;
                if (ji6Var != null) {
                    pm.r(ji6Var);
                }
                this.E0 = true;
                ji6 ji6Var2 = new ji6(this, b);
                this.F0 = ji6Var2;
                pm.i3(ji6Var2, 5000L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return en2.h(ave.v0(null, ave.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.n0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        gk6 gk6Var = (gk6) this.b[5];
        if (gk6Var != null) {
            gk6Var.R.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            iqa[] iqaVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (iqa iqaVar : iqaVarArr) {
                        if (iqaVar != null) {
                            iqaVar.f();
                        }
                    }
                    D1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    iqaVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    iqaVarArr[i].c(true);
                    a2(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && iqaVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((gk6) iqaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    iqaVarArr[i].c(true);
                    a2(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    iqaVarArr[i].c(true);
                    a2(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    iqaVarArr[i].c(true);
                    a2(12, true, null, true);
                    return false;
                }
            } else if (z && iqaVarArr[i].c(true)) {
                a2(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        il6 il6Var = this.f0;
        if (il6Var != null) {
            int i = il6.J;
            il6Var.a();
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
            pm.i3(new ji6(this, b), 200L);
            this.i0++;
            try {
                getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
            } catch (Exception unused2) {
                V1();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ws7.V1);
        getNotificationCenter().b(this, ws7.u1);
        if (this.J == 0) {
            gg7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new r6e(), new ja7(messagesController, (byte) 0), 10);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            iqa[] iqaVarArr = this.b;
            if (i >= iqaVarArr.length) {
                break;
            }
            iqa iqaVar = iqaVarArr[i];
            if (iqaVar != null) {
                iqaVar.f();
            }
            i++;
        }
        bf bfVar = this.V;
        if (bfVar != null) {
            bfVar.dismiss();
            this.V = null;
        }
        for (Runnable runnable : this.p0) {
            if (runnable != null) {
                pm.r(runnable);
            }
        }
        getNotificationCenter().n(this, ws7.V1);
        getNotificationCenter().n(this, ws7.u1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        pm.D2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            V1();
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
                sl6 sl6Var = (sl6) this.b[i2];
                int i3 = sl6.o0;
                Activity parentActivity = sl6Var.n0.getParentActivity();
                if (parentActivity != null) {
                    if (v4.j(a.b)) {
                        sl6Var.R = true;
                        sl6Var.h(null);
                        return;
                    } else {
                        if (parentActivity.shouldShowRequestPermissionRationale(v4.l())) {
                            return;
                        }
                        sl6Var.b0 = true;
                        sl6Var.v();
                        return;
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
                iqa iqaVar = this.b[i4];
                ((sl6) iqaVar).R = true;
                iqaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i5 = this.a;
            if (i5 == 0) {
                ((sl6) this.b[i5]).p();
            }
            V1();
            return;
        }
        if (i == 20) {
            if (z) {
                ((gk6) this.b[5]).R.l();
            }
        } else if (i == 151 && z) {
            gk6 gk6Var = (gk6) this.b[5];
            gk6Var.post(new si6(gk6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        iqa iqaVar;
        int i;
        iqa[] iqaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        pm.a3(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                iqa iqaVar2 = iqaVarArr[i2];
                if ((iqaVar2 instanceof yk6) && (i = ((yk6) iqaVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    iqaVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (iqaVar = iqaVarArr[i3]) != null) {
            iqaVar.j();
        }
        if (H1()) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= iqaVarArr.length) {
            return;
        }
        iqaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.Y == null || this.b0 == null || this.a0 == null || this.Z == null || this.R == null || this.Q == null || this.c == null) {
                return;
            }
            for (iqa iqaVar : this.b) {
                if (iqaVar == null) {
                    return;
                }
            }
            g2();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.H ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                iqa iqaVar = this.b[i];
                if (iqaVar != null) {
                    iqaVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            sb.append(this.y ? "_" + this.currentAccount : "");
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            X1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public tl6() {
        super(null);
        this.b = new iqa[19];
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.w = true;
        this.x = true;
        this.H = true;
        this.I = false;
        this.J = (byte) 0;
        this.O = new AnimatorSet[2];
        this.U = new boolean[]{true, false};
        this.e0 = false;
        this.o0 = new boolean[2];
        this.p0 = new Runnable[2];
        this.q0 = new boolean[2];
    }
}
