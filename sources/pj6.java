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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pj6 extends e implements fq7 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public eg6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public dhd M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public n9f Q;
    public jq4 R;
    public mlf S;
    public int T;
    public final boolean[] U;
    public bf V;
    public w91 W;
    public fj6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final mla[] b;
    public sy8 b0;
    public o43 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public ks5 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public ej6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public uh3 k0;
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
    public vt5 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public skd y0;
    public int z0;

    static {
        G0 = yda.o() <= 1 ? (short) 150 : (short) 100;
    }

    public pj6(int i) {
        super(null);
        this.b = new mla[19];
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
                imageView.setBackground(eve.d0(i, 1, -1));
            } else if (i != i2) {
                eve.G1(background, i, true);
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
            xc4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, qg2 qg2Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        bf bfVar = alertDialog$Builder.a;
        if (z) {
            bfVar.V = md6.M0(2131745599, null);
            bfVar.X = md6.M0(2131753679, "BannedPhoneNumber");
        } else if (qg2Var == null || (list = (List) qg2Var.c) == null || list.isEmpty() || ((ox2) qg2Var.b) == null) {
            bfVar.V = md6.M0(2131745599, null);
            bfVar.X = md6.M0(2131748821, null);
        } else {
            Iterator it = ((List) qg2Var.c).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (x98.i(str, false).length() - ((ox2) qg2Var.b).c.length() < i) {
                bfVar.V = md6.M0(2131742104, null);
                bfVar.X = pm.X2(md6.a0("ShortNumberInfo", null, 2131744879, ((ox2) qg2Var.b).a, (String) qg2Var.d));
            } else {
                bfVar.V = md6.M0(2131745599, null);
                bfVar.X = md6.M0(2131748821, null);
            }
        }
        alertDialog$Builder.h(md6.M0(2131753016, "BotHelp"), new mi(str, eVar, z));
        alertDialog$Builder.j(md6.M0(2131747363, "OK"), null);
        eVar.showDialog(bfVar);
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        pm.F3(3.5f, view, null);
        if (z && (view instanceof wx7)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            wx7 wx7Var = (wx7) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = wx7Var.getAttachedEditText();
            l00 l00Var = new l00(attachedEditText, atomicReference, false, (byte) 6);
            wx7Var.a(1.0f);
            x95 x95Var = new x95((Object) wx7Var, (Object) view, (Object) attachedEditText, (Object) l00Var, (byte) 15);
            atomicReference.set(x95Var);
            view.postDelayed(x95Var, 2000L);
            view.setTag(R.id.timeout_callback, x95Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(l00Var);
            }
        }
    }

    public static void X1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(tm6.p(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(tm6.p(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(tm6.p(str, "_|_", str2), ((Boolean) obj).booleanValue());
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

    public final void F1(final Bundle bundle, final qgd qgdVar, boolean z) {
        final byte b = 1;
        if (qgdVar instanceof ehd) {
            ehd ehdVar = (ehd) qgdVar;
            bundle.putString("product", ehdVar.store_product);
            bundle.putString("phoneHash", ehdVar.phone_code_hash);
            bundle.putString("support_email_address", ehdVar.support_email_address);
            bundle.putString("support_email_subject", ehdVar.support_email_subject);
            bundle.putString("currency", ehdVar.currency);
            bundle.putInt("premium_days", ehdVar.premium_days);
            bundle.putLong("amount", ehdVar.amount);
            a2(18, true, bundle, true);
            return;
        }
        rgd rgdVar = qgdVar.type;
        byte b2 = 14;
        final byte b3 = 0;
        if ((rgdVar instanceof vgd) && !((vgd) rgdVar).verifiedFirebase && !this.x0) {
            if (!b.b.hasServices()) {
                xc4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                Y1(bundle, qgdVar, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            vgd vgdVar = (vgd) qgdVar.type;
            R1(0, true);
            this.x0 = true;
            String string = bundle.getString("phoneFormated");
            if (vgdVar.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(vgdVar.play_integrity_nonce, 8));
                xc4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(vgdVar.play_integrity_project_id).build()).addOnSuccessListener(new gg6(this, bundle, qgdVar, string, vgdVar, z)).addOnFailureListener(new OnFailureListener(this) { // from class: hg6
                    public final /* synthetic */ pj6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b4 = b3;
                        qgd qgdVar2 = qgdVar;
                        Bundle bundle2 = bundle;
                        pj6 pj6Var = this.b;
                        switch (b4) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + pj6.E1(exc);
                                xc4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                pj6Var.Y1(bundle2, qgdVar2, str2);
                                break;
                            default:
                                xc4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + pj6.E1(exc);
                                xc4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                pj6Var.Y1(bundle2, qgdVar2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            mb4 mb4Var = new mb4(a.b, is9.a, null, new cj2(b2));
            byte[] bArr = vgdVar.nonce;
            String str2 = i21.f;
            nfg nfgVar = mb4Var.i;
            vdh vdhVar = new vdh(nfgVar, bArr, str2);
            nfgVar.b.d(0, vdhVar);
            spg.a(vdhVar, new pqf((Object) new js9(), (byte) 5)).addOnSuccessListener(new gg6(this, string, qgdVar, vgdVar, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: hg6
                public final /* synthetic */ pj6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b4 = b;
                    qgd qgdVar2 = qgdVar;
                    Bundle bundle2 = bundle;
                    pj6 pj6Var = this.b;
                    switch (b4) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + pj6.E1(exc);
                            xc4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            pj6Var.Y1(bundle2, qgdVar2, str22);
                            break;
                        default:
                            xc4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + pj6.E1(exc);
                            xc4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            pj6Var.Y1(bundle2, qgdVar2, str3);
                            break;
                    }
                }
            });
            return;
        }
        bundle.putString("phoneHash", qgdVar.phone_code_hash);
        lgd lgdVar = qgdVar.next_type;
        if (lgdVar == lgd.a) {
            bundle.putInt("nextType", 4);
        } else if (lgdVar == lgd.b) {
            bundle.putInt("nextType", 3);
        } else if (lgdVar == lgd.e) {
            bundle.putInt("nextType", 2);
        } else if (lgdVar == lgd.d) {
            bundle.putInt("nextType", 11);
        } else if (lgdVar == lgd.c) {
            bundle.putInt("nextType", 15);
        }
        if (qgdVar.type instanceof sgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            bundle.putInt("length", qgdVar.type.length);
            a2(1, z, bundle, false);
            return;
        }
        int i = qgdVar.timeout;
        if (i == 0) {
            boolean z2 = i21.a;
            i = 60;
            qgdVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        rgd rgdVar2 = qgdVar.type;
        if (rgdVar2 instanceof tgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", qgdVar.type.length);
            a2(4, z, bundle, false);
            return;
        }
        if (rgdVar2 instanceof wgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", ((wgd) qgdVar.type).pattern);
            a2(3, z, bundle, false);
            return;
        }
        if ((rgdVar2 instanceof ahd) || (rgdVar2 instanceof vgd)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", qgdVar.type.length);
            bundle.putBoolean("firebase", qgdVar.type instanceof vgd);
            a2(2, z, bundle, false);
            return;
        }
        if (rgdVar2 instanceof xgd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", ((xgd) qgdVar.type).url);
            bundle.putInt("length", qgdVar.type.length);
            a2(15, z, bundle, false);
            return;
        }
        if (rgdVar2 instanceof ygd) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", qgdVar.type.length);
            bundle.putString("prefix", ((ygd) qgdVar.type).prefix);
            a2(11, z, bundle, false);
            return;
        }
        if (rgdVar2 instanceof zgd) {
            bundle.putBoolean("googleSignInAllowed", rgdVar2.google_signin_allowed);
            a2(12, z, bundle, false);
            return;
        }
        if (rgdVar2 instanceof ugd) {
            bundle.putBoolean("googleSignInAllowed", rgdVar2.google_signin_allowed);
            ugd ugdVar = (ugd) qgdVar.type;
            bundle.putString("emailPattern", ugdVar.email_pattern);
            bundle.putInt("length", qgdVar.type.length);
            bundle.putInt("nextPhoneLoginDate", qgdVar.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", ugdVar.reset_available_period);
            bundle.putInt("resetPendingDate", ugdVar.reset_pending_date);
            a2(14, z, bundle, false);
            return;
        }
        if (rgdVar2 instanceof chd) {
            String str3 = rgdVar2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            a2(16, z, bundle, false);
            return;
        }
        if (rgdVar2 instanceof bhd) {
            String str4 = rgdVar2.beginning;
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
            xc4.g(e, true);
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
            xc4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean H1() {
        return this.b[this.a].a() && !pm.E1();
    }

    public final boolean I1() {
        return this.J == 4 && !getConnectionsManager().isTestBackend();
    }

    public final void J1(Bundle bundle, qgd qgdVar, String str, vgd vgdVar, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            xc4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, qgdVar, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        x0e x0eVar = new x0e();
        x0eVar.phone_number = str;
        x0eVar.phone_code_hash = qgdVar.phone_code_hash;
        x0eVar.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(x0eVar, new kg6(this, vgdVar, bundle, qgdVar, z, (byte) 1), 10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    public final void K1(String str, qgd qgdVar, vgd vgdVar, Bundle bundle, boolean z, js9 js9Var) {
        pj6 pj6Var;
        boolean optBoolean;
        boolean optBoolean2;
        iig iigVar = ((jki) ((ve9) js9Var.a)).b;
        String str2 = iigVar == null ? null : iigVar.a;
        if (str2 == null) {
            xc4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            Y1(bundle, qgdVar, "SAFETYNET_NULL_JWS");
            return;
        }
        x0e x0eVar = new x0e();
        x0eVar.phone_number = str;
        x0eVar.phone_code_hash = qgdVar.phone_code_hash;
        x0eVar.safety_net_token = str2;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            xc4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, qgdVar, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            optBoolean = jSONObject.optBoolean("basicIntegrity");
            pj6Var = "ctsProfileMatch";
            optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
        } catch (JSONException e) {
            e = e;
            pj6Var = this;
        }
        try {
            if (!optBoolean) {
                if (optBoolean2) {
                    xc4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                    Y1(bundle, qgdVar, "SAFETYNET_BASICINTEGRITY_FALSE");
                    return;
                } else {
                    xc4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                    Y1(bundle, qgdVar, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                    return;
                }
            }
            if (optBoolean2) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(x0eVar, new kg6(this, vgdVar, bundle, qgdVar, z, (byte) 0), 10);
            } else {
                if (optBoolean2) {
                    return;
                }
                xc4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                Y1(bundle, qgdVar, "SAFETYNET_CTSPROFILEMATCH_FALSE");
            }
        } catch (JSONException e2) {
            e = e2;
            xc4.g(e, true);
            xc4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
            pj6Var.Y1(bundle, qgdVar, "SAFETYNET_JSON_EXCEPTION");
        }
    }

    public final void L1(bvb bvbVar, String str, String str2, String str3) {
        O1(false, true);
        if (bvbVar == null) {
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
        if (bvbVar.text.equals("2FA_RECENT_CONFIRM")) {
            P1(md6.M0(2131745599, null), md6.M0(2131745643, "ResetAccountCancelledAlert"));
            return;
        }
        if (!bvbVar.text.startsWith("2FA_CONFIRM_WAIT_")) {
            P1(md6.M0(2131745599, null), bvbVar.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.A(bvbVar.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        a2(8, true, bundle2, false);
    }

    public final void M1(String str, String str2, String str3) {
        R1(0, true);
        fwd fwdVar = new fwd();
        fwdVar.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(fwdVar, new cv0(this, str, str2, str3), 10);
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
        alertDialog$Builder.j(md6.M0(2131747363, "OK"), null);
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

    public final void S1(igd igdVar, boolean z) {
        rd7.w1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(igdVar.user.id);
        yhf.h(this.currentAccount).b();
        rd7.w1(this.currentAccount).O();
        yhf.h(this.currentAccount).Y = this.H;
        yhf.h(this.currentAccount).v(igdVar.user);
        yhf.h(this.currentAccount).u(true);
        hg7 c0 = hg7.c0(this.currentAccount);
        c0.a.b(new hf7(c0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(igdVar.user);
        hg7.c0(this.currentAccount).s1(arrayList, null, true, true);
        rd7.w1(this.currentAccount).n4(igdVar.user, false, false);
        wu2 r = wu2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new au2(r, (byte) 0));
        Utilities.d.b(new vb7(rd7.w1(this.currentAccount), (byte) 5));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        lja n = lja.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new rh3(n, j, z, z2, str, i));
        rd7.w1(this.currentAccount).c3(true);
        rd7.w1(this.currentAccount).s3();
        rd7.w1(this.currentAccount).K(false);
        byte[] bArr = igdVar.future_auth_token;
        if (bArr != null) {
            boolean z3 = i21.a;
            xc4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = s1h.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, igdVar);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((igd) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((igd) arrayList2.get(i3)).getObjectSize());
                    ((igd) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            xc4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            rd7 w1 = rd7.w1(this.currentAccount);
            w1.Z1.put(0, true);
            w1.a2.put(0, true);
        }
        ut6.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = igdVar.setup_password_required;
        int i4 = igdVar.otherwise_relogin_days;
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
                gla glaVar = externalActionActivity.e;
                if (glaVar != null) {
                    glaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.u0 = true;
            ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new d64((byte) 2, z));
            this.u0 = false;
            finishFragment();
            return;
        }
        if (z && z4) {
            mef mefVar = new mef(6, null);
            mefVar.M = i4;
            mefVar.N = true;
            presentFragment(mefVar, true);
        } else {
            Bundle m = sr2.m("afterSignup", z);
            dl6 dl6Var = new dl6();
            dl6Var.B0(m);
            presentFragment(dl6Var, true);
        }
        jq7.f(this.currentAccount).k(jq7.l0, new Object[0]);
        md6.D0().V0(this.currentAccount, true);
        re9.e0(true);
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
            String M0 = md6.M0(2131744215, "StopLoadingTitle");
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = md6.M0(2131744216, "StopLoading");
            alertDialog$Builder.j(md6.M0(2131742559, "WaitMore"), null);
            alertDialog$Builder.g(md6.M0(2131744224, "Stop"), new ig6(this, (byte) 0));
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
            mla mlaVar = this.b[i2];
            if (mlaVar instanceof oj6) {
                int i3 = oj6.o0;
                ((oj6) mlaVar).s();
            }
        }
    }

    public final void W1(String str, qgd qgdVar) {
        if (this.fragmentView == null) {
            this.w0 = new vt5(this, str, qgdVar, (byte) 26);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, qgdVar, true);
    }

    public final void Y1(Bundle bundle, qgd qgdVar, String str) {
        if (this.x0) {
            O1(false, true);
            this.x0 = false;
            y0e y0eVar = new y0e();
            y0eVar.phone_number = bundle.getString("phoneFormated");
            y0eVar.phone_code_hash = qgdVar.phone_code_hash;
            y0eVar.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(y0eVar, new fx3(this, bundle, (byte) 20), 10);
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
            duration.setInterpolator(q33.f);
            this.d.addUpdateListener(new fg6(this, b));
            this.d.addListener(new og6(this, b));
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
        duration2.setInterpolator(tt3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new fg6(this, b2));
        this.d.addListener(new og6(this, b2));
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
        mla[] mlaVarArr = this.b;
        if (!z) {
            this.Y.setVisibility((mlaVarArr[i].b() || this.y) ? 0 : 8);
            mlaVarArr[this.a].setVisibility(8);
            mlaVarArr[this.a].f();
            this.a = i;
            mlaVarArr[i].m(bundle, false);
            mlaVarArr[i].setVisibility(0);
            setParentActivityTitle(mlaVarArr[i].getHeaderName());
            mlaVarArr[i].j();
            Z1(mlaVarArr[i].a(), false);
            return;
        }
        mla mlaVar = mlaVarArr[this.a];
        mla mlaVar2 = mlaVarArr[i];
        this.a = i;
        this.Y.setVisibility((mlaVar2.b() || this.y) ? 0 : 8);
        mlaVar2.m(bundle, false);
        setParentActivityTitle(mlaVar2.getHeaderName());
        mlaVar2.j();
        Point point = pm.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        mlaVar2.setX(i2);
        mlaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new ux(this, z3, mlaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(mlaVar, (Property<mla, Float>) property, i3), ObjectAnimator.ofFloat(mlaVar2, (Property<mla, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        Z1(mlaVar2.a(), true);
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
            int i = jq7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = pm.F;
                i = jq7.d3;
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
            pm.h3(new jg6(this, z, z2, z3));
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
                    jg6 jg6Var = new jg6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = jg6Var;
                    pm.i3(jg6Var, 2000L);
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
            ofFloat.addListener(new ph4(this, z, (byte) 11));
            ofFloat.addUpdateListener(new fg6(this, (byte) 2));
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
                    xc4.g(e, true);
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
                    xc4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03dc  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        mla[] mlaVarArr;
        int i;
        byte b;
        vt5 vt5Var;
        int i2;
        View view = this.t0;
        if (view != null) {
            this.fragmentView = view;
            this.t0 = null;
            return view;
        }
        final byte b2 = 0;
        this.actionBar.setAddToContainer(false);
        this.actionBar.setActionBarMenuOnItemClick(new kn5(this, (byte) 7));
        this.N = false;
        boolean[] zArr = this.U;
        final byte b3 = 1;
        zArr[0] = true;
        zArr[1] = false;
        w91 w91Var = new w91((byte) 5, context, this);
        this.W = w91Var;
        w91Var.setDelegate(new zw0(this, b3));
        this.fragmentView = this.W;
        byte b4 = 4;
        je jeVar = new je(this, context, b4);
        jeVar.setFillViewport(true);
        this.W.addView(jeVar, f2i.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c0 = linearLayout;
        linearLayout.setOrientation(1);
        jeVar.addView(this.c0, f2i.x(-1, -2, 51));
        Space space = new Space(context);
        this.s0 = space;
        space.setMinimumHeight(pm.S1() ? 0 : pm.m);
        this.c0.addView(this.s0);
        ks5 ks5Var = new ks5(b4, context, this);
        this.d0 = ks5Var;
        this.c0.addView(ks5Var, f2i.l(1.0f, -1, 0));
        o43 o43Var = new o43(context);
        this.c = o43Var;
        o43Var.setViewToFindFocus(this.d0);
        this.c0.addView(this.c, f2i.o(-1, jq7.G3));
        oj6 oj6Var = new oj6(this, context);
        mla[] mlaVarArr2 = this.b;
        mlaVarArr2[0] = oj6Var;
        mlaVarArr2[1] = new ui6(this, context, 1);
        final byte b5 = 2;
        mlaVarArr2[2] = new ui6(this, context, 2);
        mlaVarArr2[3] = new ui6(this, context, 3);
        mlaVarArr2[4] = new ui6(this, context, 4);
        mlaVarArr2[5] = new bi6(this, context);
        byte b6 = 6;
        mlaVarArr2[6] = new ih6(this, context);
        mlaVarArr2[7] = new th6(this, context);
        mlaVarArr2[8] = new di6(this, context);
        mlaVarArr2[9] = new eh6(this, context, 0);
        mlaVarArr2[10] = new eh6(this, context, 1);
        mlaVarArr2[11] = new ui6(this, context, 11);
        mlaVarArr2[12] = new gi6(this, context);
        mlaVarArr2[13] = new zg6(this, context, true);
        mlaVarArr2[14] = new zg6(this, context, false);
        mlaVarArr2[15] = new ui6(this, context, 15);
        mlaVarArr2[16] = new qh6(this, context, 16);
        mlaVarArr2[17] = new qh6(this, context, 17);
        int i3 = 18;
        mlaVarArr2[18] = new zi6(this, context);
        int i4 = 0;
        while (i4 < mlaVarArr2.length) {
            mlaVarArr2[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.d0.addView(mlaVarArr2[i4], f2i.d(-1, -1.0f, 17, pm.S1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, pm.S1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle N1 = this.J == 0 ? N1(this.currentAccount, this.y) : null;
        if (N1 != null && ((i2 = N1.getInt("currentViewNum", 0)) < 0 || i2 >= mlaVarArr2.length)) {
            N1 = null;
        }
        if (N1 != null) {
            this.a = N1.getInt("currentViewNum", 0);
            this.H = N1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                mlaVarArr = mlaVarArr2;
                if (i5 != 6) {
                    if (i5 == 7 && ((th6) mlaVarArr[7]).h == null) {
                        this.a = 0;
                        D1();
                        N1 = null;
                    }
                    jq4 jq4Var = new jq4(this.resourceProvider, context, false);
                    this.R = jq4Var;
                    jq4Var.e(zArr[0], false);
                    this.S = new mlf(this.R);
                    this.W.addView(this.R, f2i.d(56, 56.0f, (!md6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.R.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                        public final /* synthetic */ pj6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b2;
                            pj6 pj6Var = this.b;
                            switch (b7) {
                                case 0:
                                    pj6Var.T1();
                                    break;
                                case 1:
                                    if (pj6Var.onBackPressed(true)) {
                                        pj6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    uh3 uh3Var = pj6Var.k0;
                                    if (uh3Var != null) {
                                        uh3Var.run();
                                    }
                                    pj6Var.finishFragment();
                                    break;
                                default:
                                    pj6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((eoa) this.S.c).b(new d30(this, b6));
                    ImageView imageView = new ImageView(context);
                    this.Y = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                        public final /* synthetic */ pj6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b7 = b3;
                            pj6 pj6Var = this.b;
                            switch (b7) {
                                case 0:
                                    pj6Var.T1();
                                    break;
                                case 1:
                                    if (pj6Var.onBackPressed(true)) {
                                        pj6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    uh3 uh3Var = pj6Var.k0;
                                    if (uh3Var != null) {
                                        uh3Var.run();
                                    }
                                    pj6Var.finishFragment();
                                    break;
                                default:
                                    pj6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.Y.setContentDescription(md6.M0(2131754874, null));
                    int M = pm.M(4.0f);
                    this.Y.setPadding(M, M, M, M);
                    this.W.addView(this.Y, f2i.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.k0 != null) {
                        TextView textView = new TextView(context);
                        this.l0 = textView;
                        textView.setGravity(19);
                        this.l0.setTextSize(1, 15.0f);
                        this.l0.setLineSpacing(pm.M(2.0f), 1.0f);
                        this.l0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                        this.l0.setText(md6.M0(2131742064, null));
                        fwe.X(this.l0, eve.k6, null);
                        this.W.addView(this.l0, f2i.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                            public final /* synthetic */ pj6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b7 = b5;
                                pj6 pj6Var = this.b;
                                switch (b7) {
                                    case 0:
                                        pj6Var.T1();
                                        break;
                                    case 1:
                                        if (pj6Var.onBackPressed(true)) {
                                            pj6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        uh3 uh3Var = pj6Var.k0;
                                        if (uh3Var != null) {
                                            uh3Var.run();
                                        }
                                        pj6Var.finishFragment();
                                        break;
                                    default:
                                        pj6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.a0 = imageView2;
                    sy8 sy8Var = new sy8(context);
                    this.b0 = sy8Var;
                    imageView2.setImageDrawable(sy8Var);
                    final byte b7 = 3;
                    this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                        public final /* synthetic */ pj6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b7;
                            pj6 pj6Var = this.b;
                            switch (b72) {
                                case 0:
                                    pj6Var.T1();
                                    break;
                                case 1:
                                    if (pj6Var.onBackPressed(true)) {
                                        pj6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    uh3 uh3Var = pj6Var.k0;
                                    if (uh3Var != null) {
                                        uh3Var.run();
                                    }
                                    pj6Var.finishFragment();
                                    break;
                                default:
                                    pj6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.a0.setAlpha(0.0f);
                    this.a0.setVisibility(8);
                    this.W.addView(this.a0, f2i.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    h2(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.Z = radialProgressView;
                    radialProgressView.setSize(pm.M(20.0f));
                    this.Z.setAlpha(0.0f);
                    this.Z.setScaleX(0.1f);
                    this.Z.setScaleY(0.1f);
                    this.W.addView(this.Z, f2i.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    n9f n9fVar = new n9f(context);
                    this.Q = n9fVar;
                    n9fVar.setTransformType(0);
                    this.Q.setProgress(1.0f);
                    this.Q.setDrawBackground(false);
                    this.R.setContentDescription(md6.M0(2131751277, null));
                    this.R.addView(this.Q, f2i.e(56, 56, 17));
                    this.R.a(this.Q);
                    if (N1 != null) {
                    }
                    i = 0;
                    while (i < mlaVarArr.length) {
                    }
                    this.f = false;
                    g2();
                    b = this.J;
                    if (b != 1) {
                    }
                    F1(this.L, this.M, false);
                    vt5Var = this.w0;
                    if (vt5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((ih6) mlaVarArr[6]).n == null) {
                    this.a = 0;
                    D1();
                    N1 = null;
                }
                jq4 jq4Var2 = new jq4(this.resourceProvider, context, false);
                this.R = jq4Var2;
                jq4Var2.e(zArr[0], false);
                this.S = new mlf(this.R);
                this.W.addView(this.R, f2i.d(56, 56.0f, (!md6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.R.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                    public final /* synthetic */ pj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b2;
                        pj6 pj6Var = this.b;
                        switch (b72) {
                            case 0:
                                pj6Var.T1();
                                break;
                            case 1:
                                if (pj6Var.onBackPressed(true)) {
                                    pj6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                uh3 uh3Var = pj6Var.k0;
                                if (uh3Var != null) {
                                    uh3Var.run();
                                }
                                pj6Var.finishFragment();
                                break;
                            default:
                                pj6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((eoa) this.S.c).b(new d30(this, b6));
                ImageView imageView3 = new ImageView(context);
                this.Y = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                    public final /* synthetic */ pj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b72 = b3;
                        pj6 pj6Var = this.b;
                        switch (b72) {
                            case 0:
                                pj6Var.T1();
                                break;
                            case 1:
                                if (pj6Var.onBackPressed(true)) {
                                    pj6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                uh3 uh3Var = pj6Var.k0;
                                if (uh3Var != null) {
                                    uh3Var.run();
                                }
                                pj6Var.finishFragment();
                                break;
                            default:
                                pj6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.Y.setContentDescription(md6.M0(2131754874, null));
                int M2 = pm.M(4.0f);
                this.Y.setPadding(M2, M2, M2, M2);
                this.W.addView(this.Y, f2i.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.k0 != null && !this.m0 && this.n0) {
                    TextView textView2 = new TextView(context);
                    this.l0 = textView2;
                    textView2.setGravity(19);
                    this.l0.setTextSize(1, 15.0f);
                    this.l0.setLineSpacing(pm.M(2.0f), 1.0f);
                    this.l0.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                    this.l0.setText(md6.M0(2131742064, null));
                    fwe.X(this.l0, eve.k6, null);
                    this.W.addView(this.l0, f2i.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                        public final /* synthetic */ pj6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b72 = b5;
                            pj6 pj6Var = this.b;
                            switch (b72) {
                                case 0:
                                    pj6Var.T1();
                                    break;
                                case 1:
                                    if (pj6Var.onBackPressed(true)) {
                                        pj6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    uh3 uh3Var = pj6Var.k0;
                                    if (uh3Var != null) {
                                        uh3Var.run();
                                    }
                                    pj6Var.finishFragment();
                                    break;
                                default:
                                    pj6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.a0 = imageView22;
                sy8 sy8Var2 = new sy8(context);
                this.b0 = sy8Var2;
                imageView22.setImageDrawable(sy8Var2);
                final byte b72 = 3;
                this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                    public final /* synthetic */ pj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b72;
                        pj6 pj6Var = this.b;
                        switch (b722) {
                            case 0:
                                pj6Var.T1();
                                break;
                            case 1:
                                if (pj6Var.onBackPressed(true)) {
                                    pj6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                uh3 uh3Var = pj6Var.k0;
                                if (uh3Var != null) {
                                    uh3Var.run();
                                }
                                pj6Var.finishFragment();
                                break;
                            default:
                                pj6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.a0.setAlpha(0.0f);
                this.a0.setVisibility(8);
                this.W.addView(this.a0, f2i.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                h2(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.Z = radialProgressView2;
                radialProgressView2.setSize(pm.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.W.addView(this.Z, f2i.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                n9f n9fVar2 = new n9f(context);
                this.Q = n9fVar2;
                n9fVar2.setTransformType(0);
                this.Q.setProgress(1.0f);
                this.Q.setDrawBackground(false);
                this.R.setContentDescription(md6.M0(2131751277, null));
                this.R.addView(this.Q, f2i.e(56, 56, 17));
                this.R.a(this.Q);
                if (N1 != null) {
                    this.f = true;
                }
                i = 0;
                while (i < mlaVarArr.length) {
                    mla mlaVar = mlaVarArr[i];
                    if (N1 != null) {
                        if (i < 1 || i > 4) {
                            mlaVar.k(N1);
                        } else if (i == this.a) {
                            mlaVar.k(N1);
                        }
                    }
                    if (this.a == i) {
                        this.Y.setVisibility((mlaVar.b() || this.y || this.J == 2) ? 0 : 8);
                        mlaVar.setVisibility(0);
                        mlaVar.j();
                        Z1(mlaVar.a(), false);
                        this.N = false;
                        b2(i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.N = true;
                        }
                    } else if (mlaVar.getVisibility() != 8) {
                        mlaVar.setVisibility(8);
                        mlaVar.f();
                    }
                    i++;
                }
                this.f = false;
                g2();
                b = this.J;
                if (b != 1 || b == 4) {
                    F1(this.L, this.M, false);
                }
                vt5Var = this.w0;
                if (vt5Var != null) {
                    this.w0 = null;
                    vt5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = N1.getInt("open");
            if (i6 != 0) {
                mlaVarArr = mlaVarArr2;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    D1();
                    N1 = null;
                }
                jq4 jq4Var22 = new jq4(this.resourceProvider, context, false);
                this.R = jq4Var22;
                jq4Var22.e(zArr[0], false);
                this.S = new mlf(this.R);
                this.W.addView(this.R, f2i.d(56, 56.0f, (!md6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.R.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                    public final /* synthetic */ pj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b2;
                        pj6 pj6Var = this.b;
                        switch (b722) {
                            case 0:
                                pj6Var.T1();
                                break;
                            case 1:
                                if (pj6Var.onBackPressed(true)) {
                                    pj6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                uh3 uh3Var = pj6Var.k0;
                                if (uh3Var != null) {
                                    uh3Var.run();
                                }
                                pj6Var.finishFragment();
                                break;
                            default:
                                pj6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((eoa) this.S.c).b(new d30(this, b6));
                ImageView imageView32 = new ImageView(context);
                this.Y = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                    public final /* synthetic */ pj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b722 = b3;
                        pj6 pj6Var = this.b;
                        switch (b722) {
                            case 0:
                                pj6Var.T1();
                                break;
                            case 1:
                                if (pj6Var.onBackPressed(true)) {
                                    pj6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                uh3 uh3Var = pj6Var.k0;
                                if (uh3Var != null) {
                                    uh3Var.run();
                                }
                                pj6Var.finishFragment();
                                break;
                            default:
                                pj6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.Y.setContentDescription(md6.M0(2131754874, null));
                int M22 = pm.M(4.0f);
                this.Y.setPadding(M22, M22, M22, M22);
                this.W.addView(this.Y, f2i.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.k0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.a0 = imageView222;
                sy8 sy8Var22 = new sy8(context);
                this.b0 = sy8Var22;
                imageView222.setImageDrawable(sy8Var22);
                final byte b722 = 3;
                this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
                    public final /* synthetic */ pj6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b7222 = b722;
                        pj6 pj6Var = this.b;
                        switch (b7222) {
                            case 0:
                                pj6Var.T1();
                                break;
                            case 1:
                                if (pj6Var.onBackPressed(true)) {
                                    pj6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                uh3 uh3Var = pj6Var.k0;
                                if (uh3Var != null) {
                                    uh3Var.run();
                                }
                                pj6Var.finishFragment();
                                break;
                            default:
                                pj6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.a0.setAlpha(0.0f);
                this.a0.setVisibility(8);
                this.W.addView(this.a0, f2i.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                h2(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.Z = radialProgressView22;
                radialProgressView22.setSize(pm.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.W.addView(this.Z, f2i.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                n9f n9fVar22 = new n9f(context);
                this.Q = n9fVar22;
                n9fVar22.setTransformType(0);
                this.Q.setProgress(1.0f);
                this.Q.setDrawBackground(false);
                this.R.setContentDescription(md6.M0(2131751277, null));
                this.R.addView(this.Q, f2i.e(56, 56, 17));
                this.R.a(this.Q);
                if (N1 != null) {
                }
                i = 0;
                while (i < mlaVarArr.length) {
                }
                this.f = false;
                g2();
                b = this.J;
                if (b != 1) {
                }
                F1(this.L, this.M, false);
                vt5Var = this.w0;
                if (vt5Var != null) {
                }
                return this.fragmentView;
            }
        }
        mlaVarArr = mlaVarArr2;
        jq4 jq4Var222 = new jq4(this.resourceProvider, context, false);
        this.R = jq4Var222;
        jq4Var222.e(zArr[0], false);
        this.S = new mlf(this.R);
        this.W.addView(this.R, f2i.d(56, 56.0f, (!md6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.R.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
            public final /* synthetic */ pj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7222 = b2;
                pj6 pj6Var = this.b;
                switch (b7222) {
                    case 0:
                        pj6Var.T1();
                        break;
                    case 1:
                        if (pj6Var.onBackPressed(true)) {
                            pj6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        uh3 uh3Var = pj6Var.k0;
                        if (uh3Var != null) {
                            uh3Var.run();
                        }
                        pj6Var.finishFragment();
                        break;
                    default:
                        pj6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((eoa) this.S.c).b(new d30(this, b6));
        ImageView imageView322 = new ImageView(context);
        this.Y = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
            public final /* synthetic */ pj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b7222 = b3;
                pj6 pj6Var = this.b;
                switch (b7222) {
                    case 0:
                        pj6Var.T1();
                        break;
                    case 1:
                        if (pj6Var.onBackPressed(true)) {
                            pj6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        uh3 uh3Var = pj6Var.k0;
                        if (uh3Var != null) {
                            uh3Var.run();
                        }
                        pj6Var.finishFragment();
                        break;
                    default:
                        pj6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.Y.setContentDescription(md6.M0(2131754874, null));
        int M222 = pm.M(4.0f);
        this.Y.setPadding(M222, M222, M222, M222);
        this.W.addView(this.Y, f2i.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.k0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.a0 = imageView2222;
        sy8 sy8Var222 = new sy8(context);
        this.b0 = sy8Var222;
        imageView2222.setImageDrawable(sy8Var222);
        final byte b7222 = 3;
        this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: mg6
            public final /* synthetic */ pj6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b72222 = b7222;
                pj6 pj6Var = this.b;
                switch (b72222) {
                    case 0:
                        pj6Var.T1();
                        break;
                    case 1:
                        if (pj6Var.onBackPressed(true)) {
                            pj6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        uh3 uh3Var = pj6Var.k0;
                        if (uh3Var != null) {
                            uh3Var.run();
                        }
                        pj6Var.finishFragment();
                        break;
                    default:
                        pj6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.a0.setAlpha(0.0f);
        this.a0.setVisibility(8);
        this.W.addView(this.a0, f2i.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        h2(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.Z = radialProgressView222;
        radialProgressView222.setSize(pm.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.W.addView(this.Z, f2i.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        n9f n9fVar222 = new n9f(context);
        this.Q = n9fVar222;
        n9fVar222.setTransformType(0);
        this.Q.setProgress(1.0f);
        this.Q.setDrawBackground(false);
        this.R.setContentDescription(md6.M0(2131751277, null));
        this.R.addView(this.Q, f2i.e(56, 56, 17));
        this.R.a(this.Q);
        if (N1 != null) {
        }
        i = 0;
        while (i < mlaVarArr.length) {
        }
        this.f = false;
        g2();
        b = this.J;
        if (b != 1) {
        }
        F1(this.L, this.M, false);
        vt5Var = this.w0;
        if (vt5Var != null) {
        }
        return this.fragmentView;
    }

    public final boolean d2(View view) {
        if (H1()) {
            return true;
        }
        return pm.J3(view);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.V1) {
            h2(true, false);
            return;
        }
        if (i == jq7.u1 && this.n0) {
            rd7 messagesController = getMessagesController();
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
        eg6 eg6Var = this.F0;
        if (eg6Var != null) {
            pm.r(eg6Var);
            this.F0 = null;
        }
        this.E0 = z;
        this.a0.clearAnimation();
        ImageView imageView = this.a0;
        if (z2) {
            imageView.setVisibility(0);
            this.a0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new xhf(this, z, (byte) 27)).start();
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
        String M0 = md6.M0(2131745625, "ResetMyAccountWarningText");
        bf bfVar = alertDialog$Builder.a;
        bfVar.X = M0;
        bfVar.V = md6.M0(2131745627, "ResetMyAccountWarning");
        alertDialog$Builder.j(md6.M0(2131745626, "ResetMyAccountWarningReset"), new zu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(md6.M0(2131752532, "Cancel"), null);
        showDialog(bfVar);
    }

    public final void g2() {
        this.fragmentView.setBackgroundColor(eve.v0(null, eve.X5, false));
        ImageView imageView = this.Y;
        int i = eve.A6;
        int v0 = eve.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = eve.c6;
        int v02 = eve.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = eve.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = eve.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = eve.J9;
        radialProgressView.setProgressColor(eve.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(eve.v0(null, eve.I9, false));
        this.Q.setBackgroundColor(eve.v0(null, i3, false));
        for (mla mlaVar : this.b) {
            mlaVar.updateColors();
        }
        o43 o43Var = this.c;
        m43 m43Var = o43Var.a;
        int v05 = eve.v0(null, eve.A6, false);
        if (v05 != o43Var.s || m43Var.getColorFilter() == null) {
            o43Var.s = v05;
            m43Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = eve.v0(null, eve.c6, false);
        int p = im2.p(v06, 30);
        boolean z = v06 != o43Var.w;
        o43Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = o43Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    o43.a(i4, view);
                } else if (z) {
                    eve.G1(view.getBackground(), v06, false);
                    eve.G1(view.getBackground(), p, true);
                }
                if (view instanceof n43) {
                    ((n43) view).updateColors();
                }
            }
            i4++;
        }
        ej6 ej6Var = this.f0;
        if (ej6Var != null) {
            int i5 = ej6.J;
            ej6Var.b();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return dbi.a(new p20(this, (byte) 9), eve.A6, eve.x6, eve.B6, eve.c6, eve.J9, eve.I9, eve.e6, eve.f6, eve.C6, eve.k7, eve.s6, eve.c7, eve.k6, eve.Fi, eve.K9, eve.j7, eve.D6, eve.S6, eve.Q6, eve.R6, eve.b5, eve.k5, eve.d5);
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
                if ((!getMessagesController().q3 || yda.v1.isEmpty()) && !z5) {
                    e2(false, z);
                    return;
                }
                this.b0.b(true, z4, z);
                if (this.E0) {
                    return;
                }
                eg6 eg6Var = this.F0;
                if (eg6Var != null) {
                    pm.r(eg6Var);
                }
                this.E0 = true;
                eg6 eg6Var2 = new eg6(this, b);
                this.F0 = eg6Var2;
                pm.i3(eg6Var2, 5000L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return im2.h(eve.v0(null, eve.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.n0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        bi6 bi6Var = (bi6) this.b[5];
        if (bi6Var != null) {
            bi6Var.R.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            mla[] mlaVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (mla mlaVar : mlaVarArr) {
                        if (mlaVar != null) {
                            mlaVar.e();
                        }
                    }
                    D1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    mlaVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    mlaVarArr[i].c(true);
                    a2(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && mlaVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((bi6) mlaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    mlaVarArr[i].c(true);
                    a2(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    mlaVarArr[i].c(true);
                    a2(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    mlaVarArr[i].c(true);
                    a2(12, true, null, true);
                    return false;
                }
            } else if (z && mlaVarArr[i].c(true)) {
                a2(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        ej6 ej6Var = this.f0;
        if (ej6Var != null) {
            int i = ej6.J;
            ej6Var.a();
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
            pm.i3(new eg6(this, b), 200L);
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
        getNotificationCenter().b(this, jq7.V1);
        getNotificationCenter().b(this, jq7.u1);
        if (this.J == 0) {
            rd7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new w6e(), new w77(messagesController, (byte) 0), 10);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            mla[] mlaVarArr = this.b;
            if (i >= mlaVarArr.length) {
                break;
            }
            mla mlaVar = mlaVarArr[i];
            if (mlaVar != null) {
                mlaVar.e();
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
        getNotificationCenter().n(this, jq7.V1);
        getNotificationCenter().n(this, jq7.u1);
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
                oj6 oj6Var = (oj6) this.b[i2];
                int i3 = oj6.o0;
                Activity parentActivity = oj6Var.n0.getParentActivity();
                if (parentActivity != null) {
                    if (v4.j(a.b)) {
                        oj6Var.R = true;
                        oj6Var.h(null);
                        return;
                    } else {
                        if (parentActivity.shouldShowRequestPermissionRationale(v4.l())) {
                            return;
                        }
                        oj6Var.b0 = true;
                        oj6Var.v();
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
                mla mlaVar = this.b[i4];
                ((oj6) mlaVar).R = true;
                mlaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i5 = this.a;
            if (i5 == 0) {
                ((oj6) this.b[i5]).p();
            }
            V1();
            return;
        }
        if (i == 20) {
            if (z) {
                ((bi6) this.b[5]).R.l();
            }
        } else if (i == 151 && z) {
            bi6 bi6Var = (bi6) this.b[5];
            bi6Var.post(new ng6(bi6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        mla mlaVar;
        int i;
        mla[] mlaVarArr = this.b;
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
                mla mlaVar2 = mlaVarArr[i2];
                if ((mlaVar2 instanceof ui6) && (i = ((ui6) mlaVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    mlaVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (mlaVar = mlaVarArr[i3]) != null) {
            mlaVar.j();
        }
        if (H1()) {
            pm.x1(this.fragmentView);
            pm.b3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= mlaVarArr.length) {
            return;
        }
        mlaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.Y == null || this.b0 == null || this.a0 == null || this.Z == null || this.R == null || this.Q == null || this.c == null) {
                return;
            }
            for (mla mlaVar : this.b) {
                if (mlaVar == null) {
                    return;
                }
            }
            g2();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.H ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                mla mlaVar = this.b[i];
                if (mlaVar != null) {
                    mlaVar.l(bundle2);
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
            xc4.g(e, true);
        }
    }

    public pj6() {
        super(null);
        this.b = new mla[19];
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
