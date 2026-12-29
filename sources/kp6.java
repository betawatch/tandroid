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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kp6 extends e implements ax7 {
    public static final short G0;
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public boolean E0;
    public am6 F0;
    public boolean H;
    public boolean I;
    public byte J;
    public String K;
    public Bundle L;
    public y8d M;
    public boolean N;
    public final AnimatorSet[] O;
    public AnimatorSet P;
    public c1f Q;
    public ru4 R;
    public cc7 S;
    public int T;
    public final boolean[] U;
    public ze V;
    public qa1 W;
    public ap6 X;
    public ImageView Y;
    public RadialProgressView Z;
    public int a;
    public ImageView a0;
    public final axa[] b;
    public j79 b0;
    public i73 c;
    public LinearLayout c0;
    public ValueAnimator d;
    public tx5 d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public zo6 f0;
    public boolean g0;
    public Dialog h;
    public boolean h0;
    public int i0;
    public Runnable j0;
    public ok3 k0;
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
    public hz5 w0;
    public boolean x;
    public boolean x0;
    public boolean y;
    public icd y0;
    public int z0;

    static {
        G0 = apa.o() <= 1 ? (short) 150 : (short) 100;
    }

    public kp6(int i) {
        super(null);
        this.b = new axa[19];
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
                imageView.setBackground(yle.d0(i, 1, -1));
            } else if (i != i2) {
                yle.G1(background, i, true);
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
            ug4.g(e, true);
            return null;
        }
    }

    public static void Q1(e eVar, String str, cl2 cl2Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        if (z) {
            zeVar.V = fj6.M0(2131745599, null);
            zeVar.X = fj6.M0(2131753679, "BannedPhoneNumber");
        } else if (cl2Var == null || (list = (List) cl2Var.d) == null || list.isEmpty() || ((d03) cl2Var.b) == null) {
            zeVar.V = fj6.M0(2131745599, null);
            zeVar.X = fj6.M0(2131748821, null);
        } else {
            Iterator it = ((List) cl2Var.d).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (kh8.i(str, false).length() - ((d03) cl2Var.b).c.length() < i) {
                zeVar.V = fj6.M0(2131742168, null);
                zeVar.X = nm.X2(fj6.a0("ShortNumberInfo", null, 2131744879, ((d03) cl2Var.b).a, (String) cl2Var.c));
            } else {
                zeVar.V = fj6.M0(2131745599, null);
                zeVar.X = fj6.M0(2131748821, null);
            }
        }
        alertDialog$Builder.h(fj6.M0(2131753016, "BotHelp"), new ii(str, eVar, z));
        alertDialog$Builder.j(fj6.M0(2131747363, "OK"), null);
        eVar.showDialog(zeVar);
    }

    public static void U1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        nm.F3(3.5f, view, null);
        if (z && (view instanceof w48)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            w48 w48Var = (w48) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = w48Var.getAttachedEditText();
            q00 q00Var = new q00(attachedEditText, atomicReference, false, (byte) 5);
            w48Var.a(1.0f);
            me5 me5Var = new me5((Object) w48Var, (Object) view, (Object) attachedEditText, (Object) q00Var, (byte) 15);
            atomicReference.set(me5Var);
            view.postDelayed(me5Var, 2000L);
            view.setTag(R.id.timeout_callback, me5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(q00Var);
            }
        }
    }

    public static void X1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(zt6.o(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(zt6.o(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(zt6.o(str, "_|_", str2), ((Boolean) obj).booleanValue());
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

    public final void F1(final Bundle bundle, final l8d l8dVar, boolean z) {
        final byte b = 1;
        if (l8dVar instanceof z8d) {
            z8d z8dVar = (z8d) l8dVar;
            bundle.putString("product", z8dVar.store_product);
            bundle.putString("phoneHash", z8dVar.phone_code_hash);
            bundle.putString("support_email_address", z8dVar.support_email_address);
            bundle.putString("support_email_subject", z8dVar.support_email_subject);
            bundle.putString("currency", z8dVar.currency);
            bundle.putInt("premium_days", z8dVar.premium_days);
            bundle.putLong("amount", z8dVar.amount);
            a2(18, true, bundle, true);
            return;
        }
        m8d m8dVar = l8dVar.type;
        byte b2 = 14;
        byte b3 = 4;
        final byte b4 = 0;
        if ((m8dVar instanceof q8d) && !m8dVar.verifiedFirebase && !this.x0) {
            if (!b.b.hasServices()) {
                ug4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                Y1(bundle, l8dVar, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            q8d q8dVar = (q8d) l8dVar.type;
            R1(0, true);
            this.x0 = true;
            String string = bundle.getString("phoneFormated");
            if (q8dVar.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(q8dVar.play_integrity_nonce, 8));
                ug4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(q8dVar.play_integrity_project_id).build()).addOnSuccessListener(new cm6(this, bundle, l8dVar, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: dm6
                    public final /* synthetic */ kp6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b5 = b4;
                        l8d l8dVar2 = l8dVar;
                        Bundle bundle2 = bundle;
                        kp6 kp6Var = this.b;
                        switch (b5) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + kp6.E1(exc);
                                ug4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                kp6Var.Y1(bundle2, l8dVar2, str2);
                                break;
                            default:
                                ug4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + kp6.E1(exc);
                                ug4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                kp6Var.Y1(bundle2, l8dVar2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            if4 if4Var = new if4(a.b, o2a.a, null, new ll2(b2));
            byte[] bArr = l8dVar.type.nonce;
            String str2 = z21.f;
            b8g b8gVar = if4Var.i;
            o6h o6hVar = new o6h(b8gVar, bArr, str2);
            b8gVar.b.d(0, o6hVar);
            iig.a(o6hVar, new ovf(new p2a(), b3)).addOnSuccessListener(new cm6(this, string, l8dVar, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: dm6
                public final /* synthetic */ kp6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b5 = b;
                    l8d l8dVar2 = l8dVar;
                    Bundle bundle2 = bundle;
                    kp6 kp6Var = this.b;
                    switch (b5) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + kp6.E1(exc);
                            ug4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            kp6Var.Y1(bundle2, l8dVar2, str22);
                            break;
                        default:
                            ug4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + kp6.E1(exc);
                            ug4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            kp6Var.Y1(bundle2, l8dVar2, str3);
                            break;
                    }
                }
            });
            return;
        }
        bundle.putString("phoneHash", l8dVar.phone_code_hash);
        g8d g8dVar = l8dVar.next_type;
        if (g8dVar == g8d.a) {
            bundle.putInt("nextType", 4);
        } else if (g8dVar == g8d.b) {
            bundle.putInt("nextType", 3);
        } else if (g8dVar == g8d.e) {
            bundle.putInt("nextType", 2);
        } else if (g8dVar == g8d.d) {
            bundle.putInt("nextType", 11);
        } else if (g8dVar == g8d.c) {
            bundle.putInt("nextType", 15);
        }
        if (l8dVar.type instanceof n8d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 1);
            bundle.putInt("length", l8dVar.type.length);
            a2(1, z, bundle, false);
            return;
        }
        int i = l8dVar.timeout;
        if (i == 0) {
            boolean z2 = z21.a;
            i = 60;
            l8dVar.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        m8d m8dVar2 = l8dVar.type;
        if (m8dVar2 instanceof o8d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", l8dVar.type.length);
            a2(4, z, bundle, false);
            return;
        }
        if (m8dVar2 instanceof r8d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", l8dVar.type.pattern);
            a2(3, z, bundle, false);
            return;
        }
        if ((m8dVar2 instanceof v8d) || (m8dVar2 instanceof q8d)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", l8dVar.type.length);
            bundle.putBoolean("firebase", l8dVar.type instanceof q8d);
            a2(2, z, bundle, false);
            return;
        }
        if (m8dVar2 instanceof s8d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", l8dVar.type.url);
            bundle.putInt("length", l8dVar.type.length);
            a2(15, z, bundle, false);
            return;
        }
        if (m8dVar2 instanceof t8d) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", l8dVar.type.length);
            bundle.putString("prefix", l8dVar.type.prefix);
            a2(11, z, bundle, false);
            return;
        }
        if (m8dVar2 instanceof u8d) {
            bundle.putBoolean("googleSignInAllowed", m8dVar2.google_signin_allowed);
            a2(12, z, bundle, false);
            return;
        }
        if (m8dVar2 instanceof p8d) {
            bundle.putBoolean("googleSignInAllowed", m8dVar2.google_signin_allowed);
            bundle.putString("emailPattern", l8dVar.type.email_pattern);
            bundle.putInt("length", l8dVar.type.length);
            bundle.putInt("nextPhoneLoginDate", l8dVar.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", l8dVar.type.reset_available_period);
            bundle.putInt("resetPendingDate", l8dVar.type.reset_pending_date);
            a2(14, z, bundle, false);
            return;
        }
        if (m8dVar2 instanceof x8d) {
            String str3 = m8dVar2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            a2(16, z, bundle, false);
            return;
        }
        if (m8dVar2 instanceof w8d) {
            String str4 = m8dVar2.beginning;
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
            ug4.g(e, true);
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
            ug4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean H1() {
        return this.b[this.a].a() && !nm.E1();
    }

    public final boolean I1() {
        return this.J == 4 && !getConnectionsManager().isTestBackend();
    }

    public final void J1(Bundle bundle, l8d l8dVar, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            ug4.b("Resend firebase sms because integrity token = null");
            Y1(bundle, l8dVar, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        qrd qrdVar = new qrd();
        qrdVar.phone_number = str;
        qrdVar.phone_code_hash = l8dVar.phone_code_hash;
        qrdVar.play_integrity_token = str2;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(qrdVar, new gm6((byte) 0, this, l8dVar, bundle, z), 10);
    }

    public final void K1(String str, l8d l8dVar, Bundle bundle, boolean z, p2a p2aVar) {
        kp6 kp6Var;
        boolean optBoolean;
        boolean optBoolean2;
        yag yagVar = ((cdi) ((do9) p2aVar.a)).b;
        String str2 = yagVar == null ? null : yagVar.a;
        if (str2 == null) {
            ug4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            Y1(bundle, l8dVar, "SAFETYNET_NULL_JWS");
            return;
        }
        qrd qrdVar = new qrd();
        qrdVar.phone_number = str;
        qrdVar.phone_code_hash = l8dVar.phone_code_hash;
        qrdVar.safety_net_token = str2;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            ug4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            Y1(bundle, l8dVar, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            kp6Var = null;
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            optBoolean = jSONObject.optBoolean("basicIntegrity");
            optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
        } catch (JSONException e) {
            e = e;
            kp6Var = this;
        }
        try {
            if (!optBoolean) {
                if (optBoolean2) {
                    ug4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                    Y1(bundle, l8dVar, "SAFETYNET_BASICINTEGRITY_FALSE");
                    return;
                } else {
                    ug4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                    Y1(bundle, l8dVar, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                    return;
                }
            }
            if (optBoolean2) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(qrdVar, new gm6((byte) 1, this, l8dVar, bundle, z), 10);
            } else {
                if (optBoolean2) {
                    return;
                }
                ug4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                Y1(bundle, l8dVar, "SAFETYNET_CTSPROFILEMATCH_FALSE");
            }
        } catch (JSONException e2) {
            e = e2;
            ug4.g(e, true);
            ug4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
            kp6Var.Y1(bundle, l8dVar, "SAFETYNET_JSON_EXCEPTION");
        }
    }

    public final void L1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        O1(false, true);
        if (tL_error == null) {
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
        if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            P1(fj6.M0(2131745599, null), fj6.M0(2131745643, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            P1(fj6.M0(2131745599, null), tL_error.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.A(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        a2(8, true, bundle2, false);
    }

    public final void M1(String str, String str2, String str3) {
        R1(0, true);
        ymd ymdVar = new ymd();
        ymdVar.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ymdVar, new rv0(this, str, str2, str3), 10);
    }

    public final void O1(boolean z, boolean z2) {
        ze zeVar;
        if (this.T != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.T, true);
            }
            this.T = 0;
        }
        byte b = this.J;
        if ((b == 1 || b == 4) && (zeVar = this.V) != null) {
            zeVar.dismiss();
            this.V = null;
        }
        c2(false, z2, false);
    }

    public final void P1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = str;
        zeVar.X = str2;
        alertDialog$Builder.j(fj6.M0(2131747363, "OK"), null);
        showDialog(zeVar);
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
            ze zeVar = new ze(3, null, getParentActivity());
            this.V = zeVar;
            zeVar.m0 = false;
            zeVar.show();
        }
    }

    public final void S1(d8d d8dVar, boolean z) {
        mk7.w1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(d8dVar.user.id);
        t9f.h(this.currentAccount).b();
        mk7.w1(this.currentAccount).O();
        t9f.h(this.currentAccount).Y = this.H;
        t9f.h(this.currentAccount).v(d8dVar.user);
        t9f.h(this.currentAccount).u(true);
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.a.b(new zl7(c0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(d8dVar.user);
        cn7.c0(this.currentAccount).s1(arrayList, null, true, true);
        mk7.w1(this.currentAccount).n4(d8dVar.user, false, false);
        jx2 r = jx2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new nw2(r, (byte) 0));
        Utilities.d.b(new ei7(mk7.w1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        yua n = yua.n(this.currentAccount);
        boolean z2 = this.v0;
        long j = n.N;
        int i = n.O;
        String str = n.P;
        n.N = 0L;
        n.O = -1;
        n.P = null;
        Utilities.d.b(new lk3(n, j, z, z2, str, i));
        mk7.w1(this.currentAccount).c3(true);
        mk7.w1(this.currentAccount).s3();
        mk7.w1(this.currentAccount).K(false);
        byte[] bArr = d8dVar.future_auth_token;
        if (bArr != null) {
            boolean z3 = z21.a;
            ug4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = eug.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, d8dVar);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i2 = 0; i2 < Math.min(20, b.size()); i2++) {
                arrayList2.add((d8d) b.get(i2));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    SerializedData serializedData = new SerializedData(((d8d) arrayList2.get(i3)).getObjectSize());
                    ((d8d) arrayList2.get(i3)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i3, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            ug4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            mk7 w1 = mk7.w1(this.currentAccount);
            w1.Z1.put(0, true);
            w1.a2.put(0, true);
        }
        zz6.e0(this.currentAccount).f1("tg_placeholders_android", false, true);
        boolean z4 = d8dVar.setup_password_required;
        int i4 = d8dVar.otherwise_relogin_days;
        if (getParentActivity() != null) {
            nm.p3(getParentActivity(), false);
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
                uwa uwaVar = externalActionActivity.e;
                if (uwaVar != null) {
                    uwaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.u0 = true;
            ((LaunchActivity) getParentActivity()).Q0(this.currentAccount, new w94((byte) 2, z));
            this.u0 = false;
            finishFragment();
            return;
        }
        if (z && z4) {
            i6f i6fVar = new i6f(6, null);
            i6fVar.M = i4;
            i6fVar.N = true;
            presentFragment(i6fVar, true);
        } else {
            Bundle m = eu2.m("afterSignup", z);
            yq6 yq6Var = new yq6();
            yq6Var.B0(m);
            presentFragment(yq6Var, true);
        }
        ex7.f(this.currentAccount).k(ex7.l0, new Object[0]);
        fj6.D0().V0(this.currentAccount, true);
        zn9.h0(true);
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
            String M0 = fj6.M0(2131744252, "StopLoadingTitle");
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131744253, "StopLoading");
            alertDialog$Builder.j(fj6.M0(2131742623, "WaitMore"), null);
            alertDialog$Builder.g(fj6.M0(2131744261, "Stop"), new em6(this, (byte) 0));
            showDialog(zeVar);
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
            axa axaVar = this.b[i2];
            if (axaVar instanceof jp6) {
                int i3 = jp6.n0;
                ((jp6) axaVar).t();
            }
        }
    }

    public final void W1(String str, l8d l8dVar) {
        if (this.fragmentView == null) {
            this.w0 = new hz5(this, str, l8dVar, (byte) 26);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        F1(bundle, l8dVar, true);
    }

    public final void Y1(Bundle bundle, l8d l8dVar, String str) {
        if (this.x0) {
            O1(false, true);
            this.x0 = false;
            rrd rrdVar = new rrd();
            rrdVar.phone_number = bundle.getString("phoneFormated");
            rrdVar.phone_code_hash = l8dVar.phone_code_hash;
            rrdVar.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(rrdVar, new j04(this, bundle, (byte) 20), 10);
        }
    }

    public final void Z1(boolean z, boolean z2) {
        if (this.e0 == z && z2) {
            return;
        }
        this.e0 = z;
        byte b = 0;
        if (nm.E1()) {
            z = false;
        }
        if (z) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(i63.f);
            this.d.addUpdateListener(new bm6(this, b));
            this.d.addListener(new km6(this, b));
            this.d.start();
            return;
        }
        nm.D2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(tw3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new bm6(this, b2));
        this.d.addListener(new km6(this, b2));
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
        axa[] axaVarArr = this.b;
        if (!z) {
            this.Y.setVisibility((axaVarArr[i].b() || this.y) ? 0 : 8);
            axaVarArr[this.a].setVisibility(8);
            axaVarArr[this.a].g();
            this.a = i;
            axaVarArr[i].m(bundle, false);
            axaVarArr[i].setVisibility(0);
            setParentActivityTitle(axaVarArr[i].getHeaderName());
            axaVarArr[i].j();
            Z1(axaVarArr[i].a(), false);
            return;
        }
        axa axaVar = axaVarArr[this.a];
        axa axaVar2 = axaVarArr[i];
        this.a = i;
        this.Y.setVisibility((axaVar2.b() || this.y) ? 0 : 8);
        axaVar2.m(bundle, false);
        setParentActivityTitle(axaVar2.getHeaderName());
        axaVar2.j();
        Point point = nm.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        axaVar2.setX(i2);
        axaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new yx(this, z3, axaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(axaVar, (Property<axa, Float>) property, i3), ObjectAnimator.ofFloat(axaVar2, (Property<axa, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        Z1(axaVar2.a(), true);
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
            animatorSetArr[this.N ? 1 : 0].addListener(new x5(this, z4, z, (byte) 4));
            int i = ex7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = nm.F;
                i = ex7.d3;
            } else {
                timeInterpolator = nm.G;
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
            nm.h3(new fm6(this, z, z2, z3));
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
                    nm.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.N ? 1 : 0] = false;
                    return;
                } else if (z) {
                    fm6 fm6Var = new fm6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = fm6Var;
                    nm.i3(fm6Var, 2000L);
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
            ofFloat.addListener(new wl4(this, z, (byte) 11));
            ofFloat.addUpdateListener(new bm6(this, (byte) 2));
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
                    ug4.g(e, true);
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
                    ug4.g(e2, true);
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
        axa[] axaVarArr;
        int i;
        axa[] axaVarArr2;
        byte b;
        hz5 hz5Var;
        int i2;
        View view = this.t0;
        if (view != null) {
            this.fragmentView = view;
            this.t0 = null;
            return view;
        }
        final byte b2 = 0;
        this.actionBar.setAddToContainer(false);
        byte b3 = 5;
        this.actionBar.setActionBarMenuOnItemClick(new gz5(this, b3));
        this.N = false;
        boolean[] zArr = this.U;
        final byte b4 = 1;
        zArr[0] = true;
        zArr[1] = false;
        qa1 qa1Var = new qa1(b3, context, this);
        this.W = qa1Var;
        qa1Var.setDelegate(new ox0(this, b4));
        this.fragmentView = this.W;
        byte b5 = 4;
        he heVar = new he(this, context, b5);
        heVar.setFillViewport(true);
        this.W.addView(heVar, euh.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c0 = linearLayout;
        linearLayout.setOrientation(1);
        heVar.addView(this.c0, euh.x(-1, -2, 51));
        Space space = new Space(context);
        this.s0 = space;
        space.setMinimumHeight(nm.S1() ? 0 : nm.m);
        this.c0.addView(this.s0);
        tx5 tx5Var = new tx5(b5, context, this);
        this.d0 = tx5Var;
        this.c0.addView(tx5Var, euh.l(1.0f, -1, 0));
        i73 i73Var = new i73(context);
        this.c = i73Var;
        i73Var.setViewToFindFocus(this.d0);
        this.c0.addView(this.c, euh.o(-1, ex7.G3));
        jp6 jp6Var = new jp6(this, context);
        axa[] axaVarArr3 = this.b;
        axaVarArr3[0] = jp6Var;
        axaVarArr3[1] = new po6(this, context, 1);
        final byte b6 = 2;
        axaVarArr3[2] = new po6(this, context, 2);
        axaVarArr3[3] = new po6(this, context, 3);
        axaVarArr3[4] = new po6(this, context, 4);
        axaVarArr3[5] = new xn6(this, context);
        byte b7 = 6;
        axaVarArr3[6] = new en6(this, context);
        axaVarArr3[7] = new pn6(this, context);
        axaVarArr3[8] = new yn6(this, context);
        axaVarArr3[9] = new an6(this, context, 0);
        axaVarArr3[10] = new an6(this, context, 1);
        axaVarArr3[11] = new po6(this, context, 11);
        axaVarArr3[12] = new bo6(this, context);
        axaVarArr3[13] = new vm6(this, context, true);
        axaVarArr3[14] = new vm6(this, context, false);
        axaVarArr3[15] = new po6(this, context, 15);
        axaVarArr3[16] = new mn6(this, context, 16);
        axaVarArr3[17] = new mn6(this, context, 17);
        int i3 = 18;
        axaVarArr3[18] = new uo6(this, context);
        int i4 = 0;
        while (i4 < axaVarArr3.length) {
            axaVarArr3[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.d0.addView(axaVarArr3[i4], euh.d(-1, -1.0f, 17, nm.S1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, nm.S1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle N1 = this.J == 0 ? N1(this.currentAccount, this.y) : null;
        if (N1 != null && ((i2 = N1.getInt("currentViewNum", 0)) < 0 || i2 >= axaVarArr3.length)) {
            N1 = null;
        }
        if (N1 != null) {
            this.a = N1.getInt("currentViewNum", 0);
            this.H = N1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                axaVarArr = axaVarArr3;
                if (i5 != 6) {
                    if (i5 == 7 && ((pn6) axaVarArr[7]).h == null) {
                        this.a = 0;
                        D1();
                        N1 = null;
                    }
                    ru4 ru4Var = new ru4(this.resourceProvider, context, false);
                    this.R = ru4Var;
                    ru4Var.e(zArr[0], false);
                    this.S = new cc7(this.R);
                    this.W.addView(this.R, euh.d(56, 56.0f, (!fj6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.R.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                        public final /* synthetic */ kp6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b8 = b2;
                            kp6 kp6Var = this.b;
                            switch (b8) {
                                case 0:
                                    kp6Var.T1();
                                    break;
                                case 1:
                                    if (kp6Var.onBackPressed(true)) {
                                        kp6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    ok3 ok3Var = kp6Var.k0;
                                    if (ok3Var != null) {
                                        ok3Var.run();
                                    }
                                    kp6Var.finishFragment();
                                    break;
                                default:
                                    kp6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((sza) this.S.c).b(new j30(this, b7));
                    ImageView imageView = new ImageView(context);
                    this.Y = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                        public final /* synthetic */ kp6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b8 = b4;
                            kp6 kp6Var = this.b;
                            switch (b8) {
                                case 0:
                                    kp6Var.T1();
                                    break;
                                case 1:
                                    if (kp6Var.onBackPressed(true)) {
                                        kp6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    ok3 ok3Var = kp6Var.k0;
                                    if (ok3Var != null) {
                                        ok3Var.run();
                                    }
                                    kp6Var.finishFragment();
                                    break;
                                default:
                                    kp6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.Y.setContentDescription(fj6.M0(2131754874, null));
                    int M = nm.M(4.0f);
                    this.Y.setPadding(M, M, M, M);
                    this.W.addView(this.Y, euh.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.k0 != null) {
                        TextView textView = new TextView(context);
                        this.l0 = textView;
                        textView.setGravity(19);
                        this.l0.setTextSize(1, 15.0f);
                        this.l0.setLineSpacing(nm.M(2.0f), 1.0f);
                        this.l0.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                        this.l0.setText(fj6.M0(2131742128, null));
                        ane.X(this.l0, yle.k6, null);
                        this.W.addView(this.l0, euh.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                            public final /* synthetic */ kp6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b8 = b6;
                                kp6 kp6Var = this.b;
                                switch (b8) {
                                    case 0:
                                        kp6Var.T1();
                                        break;
                                    case 1:
                                        if (kp6Var.onBackPressed(true)) {
                                            kp6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        ok3 ok3Var = kp6Var.k0;
                                        if (ok3Var != null) {
                                            ok3Var.run();
                                        }
                                        kp6Var.finishFragment();
                                        break;
                                    default:
                                        kp6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.a0 = imageView2;
                    j79 j79Var = new j79(context);
                    this.b0 = j79Var;
                    imageView2.setImageDrawable(j79Var);
                    final byte b8 = 3;
                    this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                        public final /* synthetic */ kp6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b82 = b8;
                            kp6 kp6Var = this.b;
                            switch (b82) {
                                case 0:
                                    kp6Var.T1();
                                    break;
                                case 1:
                                    if (kp6Var.onBackPressed(true)) {
                                        kp6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    ok3 ok3Var = kp6Var.k0;
                                    if (ok3Var != null) {
                                        ok3Var.run();
                                    }
                                    kp6Var.finishFragment();
                                    break;
                                default:
                                    kp6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.a0.setAlpha(0.0f);
                    this.a0.setVisibility(8);
                    this.W.addView(this.a0, euh.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    h2(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.Z = radialProgressView;
                    radialProgressView.setSize(nm.M(20.0f));
                    this.Z.setAlpha(0.0f);
                    this.Z.setScaleX(0.1f);
                    this.Z.setScaleY(0.1f);
                    this.W.addView(this.Z, euh.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    c1f c1fVar = new c1f(context);
                    this.Q = c1fVar;
                    c1fVar.setTransformType(0);
                    this.Q.setProgress(1.0f);
                    this.Q.setDrawBackground(false);
                    this.R.setContentDescription(fj6.M0(2131751277, null));
                    this.R.addView(this.Q, euh.e(56, 56, 17));
                    this.R.a(this.Q);
                    if (N1 != null) {
                    }
                    i = 0;
                    axaVarArr2 = axaVarArr;
                    while (i < axaVarArr2.length) {
                    }
                    this.f = false;
                    g2();
                    b = this.J;
                    if (b != 1) {
                    }
                    F1(this.L, this.M, false);
                    hz5Var = this.w0;
                    if (hz5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((en6) axaVarArr[6]).n == null) {
                    this.a = 0;
                    D1();
                    N1 = null;
                }
                ru4 ru4Var2 = new ru4(this.resourceProvider, context, false);
                this.R = ru4Var2;
                ru4Var2.e(zArr[0], false);
                this.S = new cc7(this.R);
                this.W.addView(this.R, euh.d(56, 56.0f, (!fj6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.R.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                    public final /* synthetic */ kp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b82 = b2;
                        kp6 kp6Var = this.b;
                        switch (b82) {
                            case 0:
                                kp6Var.T1();
                                break;
                            case 1:
                                if (kp6Var.onBackPressed(true)) {
                                    kp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                ok3 ok3Var = kp6Var.k0;
                                if (ok3Var != null) {
                                    ok3Var.run();
                                }
                                kp6Var.finishFragment();
                                break;
                            default:
                                kp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((sza) this.S.c).b(new j30(this, b7));
                ImageView imageView3 = new ImageView(context);
                this.Y = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                    public final /* synthetic */ kp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b82 = b4;
                        kp6 kp6Var = this.b;
                        switch (b82) {
                            case 0:
                                kp6Var.T1();
                                break;
                            case 1:
                                if (kp6Var.onBackPressed(true)) {
                                    kp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                ok3 ok3Var = kp6Var.k0;
                                if (ok3Var != null) {
                                    ok3Var.run();
                                }
                                kp6Var.finishFragment();
                                break;
                            default:
                                kp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.Y.setContentDescription(fj6.M0(2131754874, null));
                int M2 = nm.M(4.0f);
                this.Y.setPadding(M2, M2, M2, M2);
                this.W.addView(this.Y, euh.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.k0 != null && !this.m0 && this.n0) {
                    TextView textView2 = new TextView(context);
                    this.l0 = textView2;
                    textView2.setGravity(19);
                    this.l0.setTextSize(1, 15.0f);
                    this.l0.setLineSpacing(nm.M(2.0f), 1.0f);
                    this.l0.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
                    this.l0.setText(fj6.M0(2131742128, null));
                    ane.X(this.l0, yle.k6, null);
                    this.W.addView(this.l0, euh.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                        public final /* synthetic */ kp6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b82 = b6;
                            kp6 kp6Var = this.b;
                            switch (b82) {
                                case 0:
                                    kp6Var.T1();
                                    break;
                                case 1:
                                    if (kp6Var.onBackPressed(true)) {
                                        kp6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    ok3 ok3Var = kp6Var.k0;
                                    if (ok3Var != null) {
                                        ok3Var.run();
                                    }
                                    kp6Var.finishFragment();
                                    break;
                                default:
                                    kp6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.a0 = imageView22;
                j79 j79Var2 = new j79(context);
                this.b0 = j79Var2;
                imageView22.setImageDrawable(j79Var2);
                final byte b82 = 3;
                this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                    public final /* synthetic */ kp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b822 = b82;
                        kp6 kp6Var = this.b;
                        switch (b822) {
                            case 0:
                                kp6Var.T1();
                                break;
                            case 1:
                                if (kp6Var.onBackPressed(true)) {
                                    kp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                ok3 ok3Var = kp6Var.k0;
                                if (ok3Var != null) {
                                    ok3Var.run();
                                }
                                kp6Var.finishFragment();
                                break;
                            default:
                                kp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.a0.setAlpha(0.0f);
                this.a0.setVisibility(8);
                this.W.addView(this.a0, euh.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                h2(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.Z = radialProgressView2;
                radialProgressView2.setSize(nm.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.W.addView(this.Z, euh.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                c1f c1fVar2 = new c1f(context);
                this.Q = c1fVar2;
                c1fVar2.setTransformType(0);
                this.Q.setProgress(1.0f);
                this.Q.setDrawBackground(false);
                this.R.setContentDescription(fj6.M0(2131751277, null));
                this.R.addView(this.Q, euh.e(56, 56, 17));
                this.R.a(this.Q);
                if (N1 != null) {
                    this.f = true;
                }
                i = 0;
                axaVarArr2 = axaVarArr;
                while (i < axaVarArr2.length) {
                    axa axaVar = axaVarArr2[i];
                    if (N1 != null) {
                        if (i < 1 || i > 4) {
                            axaVar.k(N1);
                        } else if (i == this.a) {
                            axaVar.k(N1);
                        }
                    }
                    if (this.a == i) {
                        this.Y.setVisibility((axaVar.b() || this.y || this.J == 2) ? 0 : 8);
                        axaVar.setVisibility(0);
                        axaVar.j();
                        Z1(axaVar.a(), false);
                        this.N = false;
                        b2(i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.N = true;
                        }
                    } else if (axaVar.getVisibility() != 8) {
                        axaVar.setVisibility(8);
                        axaVar.g();
                    }
                    i++;
                }
                this.f = false;
                g2();
                b = this.J;
                if (b != 1 || b == 4) {
                    F1(this.L, this.M, false);
                }
                hz5Var = this.w0;
                if (hz5Var != null) {
                    this.w0 = null;
                    hz5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = N1.getInt("open");
            if (i6 != 0) {
                axaVarArr = axaVarArr3;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    D1();
                    N1 = null;
                }
                ru4 ru4Var22 = new ru4(this.resourceProvider, context, false);
                this.R = ru4Var22;
                ru4Var22.e(zArr[0], false);
                this.S = new cc7(this.R);
                this.W.addView(this.R, euh.d(56, 56.0f, (!fj6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.R.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                    public final /* synthetic */ kp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b822 = b2;
                        kp6 kp6Var = this.b;
                        switch (b822) {
                            case 0:
                                kp6Var.T1();
                                break;
                            case 1:
                                if (kp6Var.onBackPressed(true)) {
                                    kp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                ok3 ok3Var = kp6Var.k0;
                                if (ok3Var != null) {
                                    ok3Var.run();
                                }
                                kp6Var.finishFragment();
                                break;
                            default:
                                kp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((sza) this.S.c).b(new j30(this, b7));
                ImageView imageView32 = new ImageView(context);
                this.Y = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                    public final /* synthetic */ kp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b822 = b4;
                        kp6 kp6Var = this.b;
                        switch (b822) {
                            case 0:
                                kp6Var.T1();
                                break;
                            case 1:
                                if (kp6Var.onBackPressed(true)) {
                                    kp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                ok3 ok3Var = kp6Var.k0;
                                if (ok3Var != null) {
                                    ok3Var.run();
                                }
                                kp6Var.finishFragment();
                                break;
                            default:
                                kp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.Y.setContentDescription(fj6.M0(2131754874, null));
                int M22 = nm.M(4.0f);
                this.Y.setPadding(M22, M22, M22, M22);
                this.W.addView(this.Y, euh.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.k0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.a0 = imageView222;
                j79 j79Var22 = new j79(context);
                this.b0 = j79Var22;
                imageView222.setImageDrawable(j79Var22);
                final byte b822 = 3;
                this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: im6
                    public final /* synthetic */ kp6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b8222 = b822;
                        kp6 kp6Var = this.b;
                        switch (b8222) {
                            case 0:
                                kp6Var.T1();
                                break;
                            case 1:
                                if (kp6Var.onBackPressed(true)) {
                                    kp6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                ok3 ok3Var = kp6Var.k0;
                                if (ok3Var != null) {
                                    ok3Var.run();
                                }
                                kp6Var.finishFragment();
                                break;
                            default:
                                kp6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.a0.setAlpha(0.0f);
                this.a0.setVisibility(8);
                this.W.addView(this.a0, euh.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                h2(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.Z = radialProgressView22;
                radialProgressView22.setSize(nm.M(20.0f));
                this.Z.setAlpha(0.0f);
                this.Z.setScaleX(0.1f);
                this.Z.setScaleY(0.1f);
                this.W.addView(this.Z, euh.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                c1f c1fVar22 = new c1f(context);
                this.Q = c1fVar22;
                c1fVar22.setTransformType(0);
                this.Q.setProgress(1.0f);
                this.Q.setDrawBackground(false);
                this.R.setContentDescription(fj6.M0(2131751277, null));
                this.R.addView(this.Q, euh.e(56, 56, 17));
                this.R.a(this.Q);
                if (N1 != null) {
                }
                i = 0;
                axaVarArr2 = axaVarArr;
                while (i < axaVarArr2.length) {
                }
                this.f = false;
                g2();
                b = this.J;
                if (b != 1) {
                }
                F1(this.L, this.M, false);
                hz5Var = this.w0;
                if (hz5Var != null) {
                }
                return this.fragmentView;
            }
        }
        axaVarArr = axaVarArr3;
        ru4 ru4Var222 = new ru4(this.resourceProvider, context, false);
        this.R = ru4Var222;
        ru4Var222.e(zArr[0], false);
        this.S = new cc7(this.R);
        this.W.addView(this.R, euh.d(56, 56.0f, (!fj6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.R.setOnClickListener(new View.OnClickListener(this) { // from class: im6
            public final /* synthetic */ kp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b8222 = b2;
                kp6 kp6Var = this.b;
                switch (b8222) {
                    case 0:
                        kp6Var.T1();
                        break;
                    case 1:
                        if (kp6Var.onBackPressed(true)) {
                            kp6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        ok3 ok3Var = kp6Var.k0;
                        if (ok3Var != null) {
                            ok3Var.run();
                        }
                        kp6Var.finishFragment();
                        break;
                    default:
                        kp6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((sza) this.S.c).b(new j30(this, b7));
        ImageView imageView322 = new ImageView(context);
        this.Y = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: im6
            public final /* synthetic */ kp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b8222 = b4;
                kp6 kp6Var = this.b;
                switch (b8222) {
                    case 0:
                        kp6Var.T1();
                        break;
                    case 1:
                        if (kp6Var.onBackPressed(true)) {
                            kp6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        ok3 ok3Var = kp6Var.k0;
                        if (ok3Var != null) {
                            ok3Var.run();
                        }
                        kp6Var.finishFragment();
                        break;
                    default:
                        kp6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.Y.setContentDescription(fj6.M0(2131754874, null));
        int M222 = nm.M(4.0f);
        this.Y.setPadding(M222, M222, M222, M222);
        this.W.addView(this.Y, euh.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.k0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.a0 = imageView2222;
        j79 j79Var222 = new j79(context);
        this.b0 = j79Var222;
        imageView2222.setImageDrawable(j79Var222);
        final byte b8222 = 3;
        this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: im6
            public final /* synthetic */ kp6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b82222 = b8222;
                kp6 kp6Var = this.b;
                switch (b82222) {
                    case 0:
                        kp6Var.T1();
                        break;
                    case 1:
                        if (kp6Var.onBackPressed(true)) {
                            kp6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        ok3 ok3Var = kp6Var.k0;
                        if (ok3Var != null) {
                            ok3Var.run();
                        }
                        kp6Var.finishFragment();
                        break;
                    default:
                        kp6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.a0.setAlpha(0.0f);
        this.a0.setVisibility(8);
        this.W.addView(this.a0, euh.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        h2(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.Z = radialProgressView222;
        radialProgressView222.setSize(nm.M(20.0f));
        this.Z.setAlpha(0.0f);
        this.Z.setScaleX(0.1f);
        this.Z.setScaleY(0.1f);
        this.W.addView(this.Z, euh.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        c1f c1fVar222 = new c1f(context);
        this.Q = c1fVar222;
        c1fVar222.setTransformType(0);
        this.Q.setProgress(1.0f);
        this.Q.setDrawBackground(false);
        this.R.setContentDescription(fj6.M0(2131751277, null));
        this.R.addView(this.Q, euh.e(56, 56, 17));
        this.R.a(this.Q);
        if (N1 != null) {
        }
        i = 0;
        axaVarArr2 = axaVarArr;
        while (i < axaVarArr2.length) {
        }
        this.f = false;
        g2();
        b = this.J;
        if (b != 1) {
        }
        F1(this.L, this.M, false);
        hz5Var = this.w0;
        if (hz5Var != null) {
        }
        return this.fragmentView;
    }

    public final boolean d2(View view) {
        if (H1()) {
            return true;
        }
        return nm.J3(view);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.V1) {
            h2(true, false);
            return;
        }
        if (i == ex7.u1 && this.n0) {
            mk7 messagesController = getMessagesController();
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
        am6 am6Var = this.F0;
        if (am6Var != null) {
            nm.r(am6Var);
            this.F0 = null;
        }
        this.E0 = z;
        this.a0.clearAnimation();
        ImageView imageView = this.a0;
        if (z2) {
            imageView.setVisibility(0);
            this.a0.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new s9f(this, z, (byte) 27)).start();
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
        String M0 = fj6.M0(2131745625, "ResetMyAccountWarningText");
        ze zeVar = alertDialog$Builder.a;
        zeVar.X = M0;
        zeVar.V = fj6.M0(2131745627, "ResetMyAccountWarning");
        alertDialog$Builder.j(fj6.M0(2131745626, "ResetMyAccountWarningReset"), new yu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
        showDialog(zeVar);
    }

    public final void g2() {
        this.fragmentView.setBackgroundColor(yle.v0(null, yle.X5, false));
        ImageView imageView = this.Y;
        int i = yle.A6;
        int v0 = yle.v0(null, i, false);
        B1(imageView, v0, this.z0, PorterDuff.Mode.SRC_ATOP);
        this.z0 = v0;
        ImageView imageView2 = this.Y;
        int i2 = yle.c6;
        int v02 = yle.v0(null, i2, false);
        C1(imageView2, v02, this.A0);
        this.A0 = v02;
        int v03 = yle.v0(null, i, false);
        if (v03 != this.B0 || this.b0.getColorFilter() == null) {
            this.b0.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.B0 = v03;
        }
        ImageView imageView3 = this.a0;
        int v04 = yle.v0(null, i2, false);
        C1(imageView3, v04, this.C0);
        this.C0 = v04;
        RadialProgressView radialProgressView = this.Z;
        int i3 = yle.J9;
        radialProgressView.setProgressColor(yle.v0(null, i3, false));
        this.R.updateColors();
        this.Q.setColor(yle.v0(null, yle.I9, false));
        this.Q.setBackgroundColor(yle.v0(null, i3, false));
        for (axa axaVar : this.b) {
            axaVar.updateColors();
        }
        i73 i73Var = this.c;
        g73 g73Var = i73Var.a;
        int v05 = yle.v0(null, yle.A6, false);
        if (v05 != i73Var.s || g73Var.getColorFilter() == null) {
            i73Var.s = v05;
            g73Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = yle.v0(null, yle.c6, false);
        int p = so2.p(v06, 30);
        boolean z = v06 != i73Var.w;
        i73Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = i73Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    i73.a(i4, view);
                } else if (z) {
                    yle.G1(view.getBackground(), v06, false);
                    yle.G1(view.getBackground(), p, true);
                }
                if (view instanceof h73) {
                    ((h73) view).updateColors();
                }
            }
            i4++;
        }
        zo6 zo6Var = this.f0;
        if (zo6Var != null) {
            int i5 = zo6.J;
            zo6Var.b();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return i1i.a(new v20(this, (byte) 9), yle.A6, yle.x6, yle.B6, yle.c6, yle.J9, yle.I9, yle.e6, yle.f6, yle.C6, yle.k7, yle.s6, yle.c7, yle.k6, yle.Fi, yle.K9, yle.j7, yle.D6, yle.S6, yle.Q6, yle.R6, yle.b5, yle.k5, yle.d5);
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
                if ((!getMessagesController().q3 || apa.v1.isEmpty()) && !z5) {
                    e2(false, z);
                    return;
                }
                this.b0.b(true, z4, z);
                if (this.E0) {
                    return;
                }
                am6 am6Var = this.F0;
                if (am6Var != null) {
                    nm.r(am6Var);
                }
                this.E0 = true;
                am6 am6Var2 = new am6(this, b);
                this.F0 = am6Var2;
                nm.i3(am6Var2, 5000L);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return so2.h(yle.v0(null, yle.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.n0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        xn6 xn6Var = (xn6) this.b[5];
        if (xn6Var != null) {
            xn6Var.R.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.n0 || this.a != 12) {
            int i = this.a;
            axa[] axaVarArr = this.b;
            if (i == 0 || (this.J == 3 && i == 12)) {
                if (z) {
                    for (axa axaVar : axaVarArr) {
                        if (axaVar != null) {
                            axaVar.f();
                        }
                    }
                    D1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    axaVarArr[i].c(true);
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    axaVarArr[i].c(true);
                    a2(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && axaVarArr[i].c(false)) {
                    a2(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((xn6) axaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    axaVarArr[i].c(true);
                    a2(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    axaVarArr[i].c(true);
                    a2(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    axaVarArr[i].c(true);
                    a2(12, true, null, true);
                    return false;
                }
            } else if (z && axaVarArr[i].c(true)) {
                a2(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        Z1(this.b[this.a].a(), false);
        zo6 zo6Var = this.f0;
        if (zo6Var != null) {
            int i = zo6.J;
            zo6Var.a();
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
            nm.i3(new am6(this, b), 200L);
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
        getNotificationCenter().b(this, ex7.V1);
        getNotificationCenter().b(this, ex7.u1);
        if (this.J == 0) {
            mk7 messagesController = getMessagesController();
            messagesController.getConnectionsManager().sendRequest(new pxd(), new re7(messagesController, (byte) 25), 10);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            axa[] axaVarArr = this.b;
            if (i >= axaVarArr.length) {
                break;
            }
            axa axaVar = axaVarArr[i];
            if (axaVar != null) {
                axaVar.f();
            }
            i++;
        }
        ze zeVar = this.V;
        if (zeVar != null) {
            zeVar.dismiss();
            this.V = null;
        }
        for (Runnable runnable : this.p0) {
            if (runnable != null) {
                nm.r(runnable);
            }
        }
        getNotificationCenter().n(this, ex7.V1);
        getNotificationCenter().n(this, ex7.u1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        nm.D2(getParentActivity(), this.classGuid);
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
                jp6 jp6Var = (jp6) this.b[i2];
                int i3 = jp6.n0;
                Activity parentActivity = jp6Var.m0.getParentActivity();
                if (parentActivity != null) {
                    if (t4.j(a.b)) {
                        jp6Var.R = true;
                        jp6Var.h(null);
                        return;
                    } else {
                        if (jp6Var.b0 || parentActivity.shouldShowRequestPermissionRationale(t4.l())) {
                            return;
                        }
                        try {
                            parentActivity.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + a.b.getPackageName())));
                            return;
                        } catch (Exception e) {
                            ug4.g(e, true);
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
                axa axaVar = this.b[i4];
                ((jp6) axaVar).R = true;
                axaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i5 = this.a;
            if (i5 == 0) {
                ((jp6) this.b[i5]).q();
            }
            V1();
            return;
        }
        if (i == 20) {
            if (z) {
                ((xn6) this.b[5]).R.l();
            }
        } else if (i == 151 && z) {
            xn6 xn6Var = (xn6) this.b[5];
            xn6Var.post(new jm6(xn6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        axa axaVar;
        int i;
        axa[] axaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        nm.a3(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                axa axaVar2 = axaVarArr[i2];
                if ((axaVar2 instanceof po6) && (i = ((po6) axaVar2).c0) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    axaVarArr[this.a].c(true);
                    a2(0, false, null, true);
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.g0 && (axaVar = axaVarArr[i3]) != null) {
            axaVar.j();
        }
        if (H1()) {
            nm.x1(this.fragmentView);
            nm.b3(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= axaVarArr.length) {
            return;
        }
        axaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.Y == null || this.b0 == null || this.a0 == null || this.Z == null || this.R == null || this.Q == null || this.c == null) {
                return;
            }
            for (axa axaVar : this.b) {
                if (axaVar == null) {
                    return;
                }
            }
            g2();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.H ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                axa axaVar = this.b[i];
                if (axaVar != null) {
                    axaVar.l(bundle2);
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
            ug4.g(e, true);
        }
    }

    public kp6() {
        super(null);
        this.b = new axa[19];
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
