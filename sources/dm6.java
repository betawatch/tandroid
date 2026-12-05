// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProxyListActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dm6 extends e implements nt7 {
    public static final short A0;
    public boolean E;
    public boolean F;
    public byte G;
    public String H;
    public Bundle I;
    public TLRPC.TL_auth_sentCode J;
    public boolean K;
    public final AnimatorSet[] L;
    public AnimatorSet M;
    public iac N;
    public at4 O;
    public du9 P;
    public int Q;
    public final boolean[] R;
    public qd S;
    public x91 T;
    public sl6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public u39 Y;
    public LinearLayout Z;
    public int a;
    public k66 a0;
    public final hua[] b;
    public boolean b0;
    public j73 c;
    public rl6 c0;
    public ValueAnimator d;
    public boolean d0;
    public boolean e;
    public Runnable e0;
    public boolean f;
    public aj3 f0;
    public TextView g0;
    public Dialog h;
    public boolean h0;
    public boolean i0;
    public final boolean[] j0;
    public final Runnable[] k0;
    public final boolean[] l0;
    public boolean m0;
    public Dialog n;
    public Space n0;
    public View o0;
    public boolean p0;
    public yw5 q0;
    public final ArrayList r;
    public boolean r0;
    public final ArrayList s;
    public TLRPC.TL_help_termsOfService s0;
    public int t0;
    public int u0;
    public int v0;
    public boolean w;
    public int w0;
    public boolean x;
    public int x0;
    public boolean y;
    public boolean y0;
    public vi6 z0;

    static {
        A0 = tla.o() <= 1 ? (short) 150 : (short) 100;
    }

    public dm6(int i) {
        super(null);
        this.b = new hua[19];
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
        this.j0 = new boolean[2];
        this.k0 = new Runnable[2];
        this.l0 = new boolean[2];
        this.currentAccount = i;
        this.y = true;
    }

    public static void A1(e eVar, String str, oo3 oo3Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        qd qdVar = alertDialog$Builder.a;
        if (z) {
            qdVar.S = ag6.M0(2131745742, null);
            qdVar.U = ag6.M0(2131753710, "BannedPhoneNumber");
        } else if (oo3Var == null || (list = (List) oo3Var.d) == null || list.isEmpty() || ((d03) oo3Var.b) == null) {
            qdVar.S = ag6.M0(2131745742, null);
            qdVar.U = ag6.M0(2131748925, null);
        } else {
            Iterator it = ((List) oo3Var.d).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (nd8.i(str, false).length() - ((d03) oo3Var.b).c.length() < i) {
                qdVar.S = ag6.M0(2131742356, null);
                qdVar.U = pl.U2(ag6.a0("ShortNumberInfo", null, 2131745028, ((d03) oo3Var.b).a, (String) oo3Var.c));
            } else {
                qdVar.S = ag6.M0(2131745742, null);
                qdVar.U = ag6.M0(2131748925, null);
            }
        }
        alertDialog$Builder.h(ag6.M0(2131753046, "BotHelp"), new jh(str, eVar, z));
        alertDialog$Builder.j(ag6.M0(2131747505, "OK"), null);
        eVar.showDialog(qdVar);
    }

    public static void E1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        pl.C3(3.5f, view, null);
        if (z && (view instanceof q08)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            q08 q08Var = (q08) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = q08Var.getAttachedEditText();
            qz qzVar = new qz(attachedEditText, atomicReference, false, (byte) 5);
            q08Var.a(1.0f);
            ia5 ia5Var = new ia5(q08Var, view, attachedEditText, qzVar, (byte) 15);
            atomicReference.set(ia5Var);
            view.postDelayed(ia5Var, 2000L);
            view.setTag(R.id.timeout_callback, ia5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(qzVar);
            }
        }
    }

    public static void G1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(wx6.o(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(wx6.o(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(wx6.o(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                G1((Bundle) obj, editor, str2);
            }
        }
    }

    public static void m1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void n1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(lvb.f0(i, 1, -1));
            } else if (i != i2) {
                lvb.F1(background, i, true);
            }
        }
    }

    public static String p1(Exception exc) {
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

    public static Bundle x1(int i, boolean z) {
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
            ef4.g(e, true);
            return null;
        }
    }

    public final void B1(int i, boolean z) {
        if (this.G != 1 || i != 0) {
            this.Q = i;
            L1(true, z, false);
        } else {
            if (this.S != null || getParentActivity() == null || getParentActivity().isFinishing()) {
                return;
            }
            qd qdVar = new qd(3, null, getParentActivity());
            this.S = qdVar;
            qdVar.j0 = false;
            qdVar.show();
        }
    }

    public final void C1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        kh7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        nic.h(this.currentAccount).b();
        kh7.s1(this.currentAccount).O();
        nic.h(this.currentAccount).V = this.E;
        nic.h(this.currentAccount).v(tL_auth_authorization.user);
        nic.h(this.currentAccount).u(true);
        ak7 a0 = ak7.a0(this.currentAccount);
        a0.a.b(new zi7(a0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        ak7.a0(this.currentAccount).o1(arrayList, null, true, true);
        kh7.s1(this.currentAccount).j4(tL_auth_authorization.user, false, false);
        ix2 r = ix2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new mw2(r, (byte) 0));
        Utilities.d.b(new ye7(kh7.s1(this.currentAccount), (byte) 11));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        Utilities.d.b(new csa(esa.b(this.currentAccount), (byte) 3));
        kh7.s1(this.currentAccount).a3(true);
        kh7.s1(this.currentAccount).p3();
        kh7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = e21.a;
            ef4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = o50.b();
            if (b == null) {
                b = new ArrayList();
            }
            b.add(0, tL_auth_authorization);
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
            ArrayList arrayList2 = new ArrayList();
            sharedPreferences.edit().clear().apply();
            for (int i = 0; i < Math.min(20, b.size()); i++) {
                arrayList2.add((TLRPC.TL_auth_authorization) b.get(i));
            }
            if (arrayList2.size() > 0) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putInt("count", arrayList2.size());
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    SerializedData serializedData = new SerializedData(((TLRPC.TL_auth_authorization) arrayList2.get(i2)).getObjectSize());
                    ((TLRPC.TL_auth_authorization) arrayList2.get(i2)).serializeToStream(serializedData);
                    edit.putString("log_in_token_" + i2, Utilities.f(serializedData.toByteArray()));
                }
                edit.apply();
                BackupAgent.a();
            }
        } else {
            ef4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            kh7 s1 = kh7.s1(this.currentAccount);
            s1.W1.put(0, true);
            s1.X1.put(0, true);
        }
        sw6.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            pl.m3(getParentActivity(), false);
        }
        o1();
        if (!(getParentActivity() instanceof LaunchActivity)) {
            if (getParentActivity() instanceof ExternalActionActivity) {
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
                externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
                externalActionActivity.c.Z();
                ActionBarLayout actionBarLayout = externalActionActivity.d;
                if (actionBarLayout != null) {
                    actionBarLayout.Z();
                }
                bua buaVar = externalActionActivity.e;
                if (buaVar != null) {
                    buaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.p0 = true;
            ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new l84((byte) 2, z));
            this.p0 = false;
            finishFragment();
            return;
        }
        if (z && z3) {
            efc efcVar = new efc(6, null);
            efcVar.H = i3;
            efcVar.I = true;
            presentFragment(efcVar, true);
        } else {
            Bundle l = zt2.l("afterSignup", z);
            qn6 qn6Var = new qn6();
            qn6Var.t0(l);
            presentFragment(qn6Var, true);
        }
        rt7.f(this.currentAccount).k(rt7.l0, new Object[0]);
        ag6.D0().V0(this.currentAccount, true);
        vk9.Z(true);
    }

    public final void D1() {
        if (this.R[this.K ? 1 : 0]) {
            if (this.W.getTag() == null) {
                this.b[this.a].h(null);
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = ag6.M0(2131744430, "StopLoadingTitle");
            qd qdVar = alertDialog$Builder.a;
            qdVar.S = M0;
            qdVar.U = ag6.M0(2131744431, "StopLoading");
            alertDialog$Builder.j(ag6.M0(2131742806, "WaitMore"), null);
            alertDialog$Builder.g(ag6.M0(2131744439, "Stop"), new xi6(this, (byte) 0));
            showDialog(qdVar);
        }
    }

    public final void F1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.q0 = new yw5(this, str, auth_sentcode, (byte) 21);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        q1(bundle, auth_sentcode, true);
    }

    public final void H1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (this.r0) {
            y1(false, true);
            this.r0 = false;
            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
            tL_auth_resendCode.phone_number = bundle.getString("phoneFormated");
            tL_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
            tL_auth_resendCode.flags |= 1;
            tL_auth_resendCode.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new ry3(this, bundle, (byte) 19), 10);
        }
    }

    public final void I1(boolean z, boolean z2) {
        if (this.b0 == z && z2) {
            return;
        }
        this.b0 = z;
        byte b = 0;
        if (pl.C1()) {
            z = false;
        }
        if (z) {
            pl.v1(this.fragmentView);
            pl.Y2(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(j63.f);
            this.d.addUpdateListener(new wi6(this, b));
            this.d.addListener(new fj6(this, b));
            this.d.start();
            return;
        }
        pl.B2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(hv3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new wi6(this, b2));
        this.d.addListener(new fj6(this, b2));
        this.d.start();
    }

    public final void J1(int i, boolean z, Bundle bundle, boolean z2) {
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
            K1(false, z);
            L1(false, z, false);
            this.K = false;
            L1(false, z, false);
            if (!z) {
                K1(true, false);
            }
        } else {
            this.K = false;
            K1(false, z);
            L1(false, z, false);
            if (i != 8) {
                this.K = true;
            }
        }
        hua[] huaVarArr = this.b;
        if (!z) {
            this.V.setVisibility((huaVarArr[i].b() || this.y) ? 0 : 8);
            huaVarArr[this.a].setVisibility(8);
            huaVarArr[this.a].g();
            this.a = i;
            huaVarArr[i].m(bundle, false);
            huaVarArr[i].setVisibility(0);
            setParentActivityTitle(huaVarArr[i].getHeaderName());
            huaVarArr[i].j();
            I1(huaVarArr[i].a(), false);
            return;
        }
        hua huaVar = huaVarArr[this.a];
        hua huaVar2 = huaVarArr[i];
        this.a = i;
        this.V.setVisibility((huaVar2.b() || this.y) ? 0 : 8);
        huaVar2.m(bundle, false);
        setParentActivityTitle(huaVar2.getHeaderName());
        huaVar2.j();
        Point point = pl.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        huaVar2.setX(i2);
        huaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new dx(this, z3, huaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(huaVar, (Property<hua, Float>) property, i3), ObjectAnimator.ofFloat(huaVar2, (Property<hua, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        I1(huaVar2.a(), true);
    }

    public final void K1(boolean z, boolean z2) {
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
            int i = rt7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = pl.F;
                i = rt7.d3;
            } else {
                timeInterpolator = pl.G;
            }
            animatorSetArr[this.K ? 1 : 0].setDuration(i);
            animatorSetArr[this.K ? 1 : 0].setInterpolator(timeInterpolator);
            animatorSetArr[this.K ? 1 : 0].start();
        }
    }

    public final void L1(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.j0;
        if (z2 && zArr[this.K ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            pl.e3(new aj6(this, z, z2, z3));
            return;
        }
        boolean z4 = this.K;
        boolean[] zArr2 = this.l0;
        if (z3 || !z4) {
            zArr2[z4 ? 1 : 0] = false;
            zArr[z4 ? 1 : 0] = z;
        } else {
            zArr[z4 ? 1 : 0] = z;
            if (z2) {
                boolean z5 = zArr2[z4 ? 1 : 0];
                Runnable[] runnableArr = this.k0;
                if (z5) {
                    pl.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.K ? 1 : 0] = false;
                    return;
                } else if (z) {
                    aj6 aj6Var = new aj6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = aj6Var;
                    pl.f3(aj6Var, 2000L);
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
            this.O.f(z, z2);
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
            ofFloat.addListener(new ki4((byte) 12, this, z));
            ofFloat.addUpdateListener(new wi6(this, (byte) 2));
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

    public final boolean M1(View view) {
        if (s1()) {
            return true;
        }
        return pl.G3(view);
    }

    public final void N1(boolean z, boolean z2) {
        if (z == this.y0) {
            return;
        }
        vi6 vi6Var = this.z0;
        if (vi6Var != null) {
            pl.r(vi6Var);
            this.z0 = null;
        }
        this.y0 = z;
        this.X.clearAnimation();
        ImageView imageView = this.X;
        if (z2) {
            imageView.setVisibility(0);
            this.X.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new mic((byte) 26, this, z)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            this.X.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    public final void O1(String str, String str2, String str3) {
        if (this.W.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ag6.M0(2131745768, "ResetMyAccountWarningText");
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = M0;
        qdVar.S = ag6.M0(2131745770, "ResetMyAccountWarning");
        alertDialog$Builder.j(ag6.M0(2131745769, "ResetMyAccountWarningReset"), new bu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(ag6.M0(2131752562, "Cancel"), null);
        showDialog(qdVar);
    }

    public final void P1() {
        this.fragmentView.setBackgroundColor(lvb.w0(null, lvb.d6, false));
        ImageView imageView = this.V;
        int i = lvb.G6;
        int w0 = lvb.w0(null, i, false);
        m1(imageView, w0, this.t0, PorterDuff.Mode.SRC_ATOP);
        this.t0 = w0;
        ImageView imageView2 = this.V;
        int i2 = lvb.i6;
        int w02 = lvb.w0(null, i2, false);
        n1(imageView2, w02, this.u0);
        this.u0 = w02;
        int w03 = lvb.w0(null, i, false);
        if (w03 != this.v0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(w03, PorterDuff.Mode.SRC_IN));
            this.v0 = w03;
        }
        ImageView imageView3 = this.X;
        int w04 = lvb.w0(null, i2, false);
        n1(imageView3, w04, this.w0);
        this.w0 = w04;
        RadialProgressView radialProgressView = this.W;
        int i3 = lvb.P9;
        radialProgressView.setProgressColor(lvb.w0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(lvb.w0(null, lvb.O9, false));
        this.N.setBackgroundColor(lvb.w0(null, i3, false));
        for (hua huaVar : this.b) {
            huaVar.updateColors();
        }
        j73 j73Var = this.c;
        h73 h73Var = j73Var.a;
        int w05 = lvb.w0(null, lvb.G6, false);
        if (w05 != j73Var.s || h73Var.getColorFilter() == null) {
            j73Var.s = w05;
            h73Var.setColorFilter(w05, PorterDuff.Mode.SRC_ATOP);
        }
        int w06 = lvb.w0(null, lvb.i6, false);
        int o = mo2.o(w06, 30);
        boolean z = w06 != j73Var.w;
        j73Var.w = w06;
        int i4 = 0;
        while (true) {
            View[] viewArr = j73Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    j73.a(i4, view);
                } else if (z) {
                    lvb.F1(view.getBackground(), w06, false);
                    lvb.F1(view.getBackground(), o, true);
                }
                if (view instanceof i73) {
                    ((i73) view).updateColors();
                }
            }
            i4++;
        }
        rl6 rl6Var = this.c0;
        if (rl6Var != null) {
            int i5 = rl6.G;
            rl6Var.b();
        }
    }

    public final void Q1(boolean z, boolean z2) {
        if (this.Y != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.x0 != connectionState || z2) {
                this.x0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                byte b = 1;
                boolean z3 = sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(sharedPreferences.getString("proxy_ip", ""));
                int i = this.x0;
                boolean z4 = i == 3 || i == 5;
                boolean z5 = i == 1 || i == 2 || i == 4;
                if (z3) {
                    this.Y.b(true, z4, z);
                    N1(true, z);
                    return;
                }
                if ((!getMessagesController().n3 || tla.u1.isEmpty()) && !z5) {
                    N1(false, z);
                    return;
                }
                this.Y.b(true, z4, z);
                if (this.y0) {
                    return;
                }
                vi6 vi6Var = this.z0;
                if (vi6Var != null) {
                    pl.r(vi6Var);
                }
                this.y0 = true;
                vi6 vi6Var2 = new vi6(this, b);
                this.z0 = vi6Var2;
                pl.f3(vi6Var2, 5000L);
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
                    ef4.g(e, true);
                }
            }
            if (this.p0) {
                this.o0 = this.fragmentView;
            }
            this.fragmentView = null;
        }
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null && !this.p0) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    ef4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03da  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        hua[] huaVarArr;
        int i;
        hua[] huaVarArr2;
        yw5 yw5Var;
        int i2;
        View view = this.o0;
        if (view != null) {
            this.fragmentView = view;
            this.o0 = null;
            return view;
        }
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        byte b2 = 5;
        this.actionBar.setActionBarMenuOnItemClick(new hw5(this, b2));
        this.K = false;
        boolean[] zArr = this.R;
        final byte b3 = 1;
        zArr[0] = true;
        zArr[1] = false;
        x91 x91Var = new x91(b2, context, this);
        this.T = x91Var;
        x91Var.setDelegate(new ww0(this, b3));
        this.fragmentView = this.T;
        gd gdVar = new gd(this, context, (byte) 4);
        gdVar.setFillViewport(true);
        this.T.addView(gdVar, j0f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z = linearLayout;
        linearLayout.setOrientation(1);
        gdVar.addView(this.Z, j0f.x(-1, -2, 51));
        Space space = new Space(context);
        this.n0 = space;
        space.setMinimumHeight(pl.Q1() ? 0 : pl.m);
        this.Z.addView(this.n0);
        k66 k66Var = new k66(b3, context, this);
        this.a0 = k66Var;
        this.Z.addView(k66Var, j0f.l(1.0f, -1, 0));
        j73 j73Var = new j73(context);
        this.c = j73Var;
        j73Var.setViewToFindFocus(this.a0);
        this.Z.addView(this.c, j0f.o(-1, rt7.G3));
        cm6 cm6Var = new cm6(this, context);
        hua[] huaVarArr3 = this.b;
        huaVarArr3[0] = cm6Var;
        huaVarArr3[1] = new gl6(this, context, 1);
        final byte b4 = 2;
        huaVarArr3[2] = new gl6(this, context, 2);
        huaVarArr3[3] = new gl6(this, context, 3);
        huaVarArr3[4] = new gl6(this, context, 4);
        huaVarArr3[5] = new pk6(this, context);
        byte b5 = 6;
        huaVarArr3[6] = new yj6(this, context);
        huaVarArr3[7] = new ik6(this, context);
        huaVarArr3[8] = new qk6(this, context);
        huaVarArr3[9] = new vj6(this, context, 0);
        huaVarArr3[10] = new vj6(this, context, 1);
        huaVarArr3[11] = new gl6(this, context, 11);
        huaVarArr3[12] = new sk6(this, context);
        huaVarArr3[13] = new qj6(this, context, true);
        huaVarArr3[14] = new qj6(this, context, false);
        huaVarArr3[15] = new gl6(this, context, 15);
        huaVarArr3[16] = new fk6(this, context, 16);
        huaVarArr3[17] = new fk6(this, context, 17);
        int i3 = 18;
        huaVarArr3[18] = new ml6(this, context);
        int i4 = 0;
        while (i4 < huaVarArr3.length) {
            huaVarArr3[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.a0.addView(huaVarArr3[i4], j0f.d(-1, -1.0f, 17, pl.Q1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, pl.Q1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle x1 = this.G == 0 ? x1(this.currentAccount, this.y) : null;
        if (x1 != null && ((i2 = x1.getInt("currentViewNum", 0)) < 0 || i2 >= huaVarArr3.length)) {
            x1 = null;
        }
        if (x1 != null) {
            this.a = x1.getInt("currentViewNum", 0);
            this.E = x1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                huaVarArr = huaVarArr3;
                if (i5 != 6) {
                    if (i5 == 7 && ((ik6) huaVarArr[7]).h == null) {
                        this.a = 0;
                        o1();
                        x1 = null;
                    }
                    at4 at4Var = new at4(this.resourceProvider, context, false);
                    this.O = at4Var;
                    at4Var.e(zArr[0], false);
                    this.P = new du9(this.O);
                    this.T.addView(this.O, j0f.d(56, 56.0f, (!ag6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.O.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                        public final /* synthetic */ dm6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b;
                            dm6 dm6Var = this.b;
                            switch (b6) {
                                case 0:
                                    dm6Var.D1();
                                    break;
                                case 1:
                                    if (dm6Var.onBackPressed(true)) {
                                        dm6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    aj3 aj3Var = dm6Var.f0;
                                    if (aj3Var != null) {
                                        aj3Var.run();
                                    }
                                    dm6Var.finishFragment();
                                    break;
                                default:
                                    dm6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((axa) this.P.c).b(new g20(this, b5));
                    ImageView imageView = new ImageView(context);
                    this.V = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.V.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                        public final /* synthetic */ dm6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b3;
                            dm6 dm6Var = this.b;
                            switch (b6) {
                                case 0:
                                    dm6Var.D1();
                                    break;
                                case 1:
                                    if (dm6Var.onBackPressed(true)) {
                                        dm6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    aj3 aj3Var = dm6Var.f0;
                                    if (aj3Var != null) {
                                        aj3Var.run();
                                    }
                                    dm6Var.finishFragment();
                                    break;
                                default:
                                    dm6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.V.setContentDescription(ag6.M0(2131754874, null));
                    int M = pl.M(4.0f);
                    this.V.setPadding(M, M, M, M);
                    this.T.addView(this.V, j0f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.f0 != null) {
                        TextView textView = new TextView(context);
                        this.g0 = textView;
                        textView.setGravity(19);
                        this.g0.setTextSize(1, 15.0f);
                        this.g0.setLineSpacing(pl.M(2.0f), 1.0f);
                        this.g0.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                        this.g0.setText(ag6.M0(2131742316, null));
                        jwb.X(this.g0, lvb.q6, null);
                        this.T.addView(this.g0, j0f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                            public final /* synthetic */ dm6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b6 = b4;
                                dm6 dm6Var = this.b;
                                switch (b6) {
                                    case 0:
                                        dm6Var.D1();
                                        break;
                                    case 1:
                                        if (dm6Var.onBackPressed(true)) {
                                            dm6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        aj3 aj3Var = dm6Var.f0;
                                        if (aj3Var != null) {
                                            aj3Var.run();
                                        }
                                        dm6Var.finishFragment();
                                        break;
                                    default:
                                        dm6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.X = imageView2;
                    u39 u39Var = new u39(context);
                    this.Y = u39Var;
                    imageView2.setImageDrawable(u39Var);
                    final byte b6 = 3;
                    this.X.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                        public final /* synthetic */ dm6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b6;
                            dm6 dm6Var = this.b;
                            switch (b62) {
                                case 0:
                                    dm6Var.D1();
                                    break;
                                case 1:
                                    if (dm6Var.onBackPressed(true)) {
                                        dm6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    aj3 aj3Var = dm6Var.f0;
                                    if (aj3Var != null) {
                                        aj3Var.run();
                                    }
                                    dm6Var.finishFragment();
                                    break;
                                default:
                                    dm6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.X.setAlpha(0.0f);
                    this.X.setVisibility(8);
                    this.T.addView(this.X, j0f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    Q1(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.W = radialProgressView;
                    radialProgressView.setSize(pl.M(20.0f));
                    this.W.setAlpha(0.0f);
                    this.W.setScaleX(0.1f);
                    this.W.setScaleY(0.1f);
                    this.T.addView(this.W, j0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    iac iacVar = new iac(context);
                    this.N = iacVar;
                    iacVar.setTransformType(0);
                    this.N.setProgress(1.0f);
                    this.N.setDrawBackground(false);
                    this.O.setContentDescription(ag6.M0(2131751311, null));
                    this.O.addView(this.N, j0f.e(56, 56, 17));
                    this.O.a(this.N);
                    if (x1 != null) {
                    }
                    i = 0;
                    huaVarArr2 = huaVarArr;
                    while (i < huaVarArr2.length) {
                    }
                    this.f = false;
                    P1();
                    if (this.G == 1) {
                    }
                    yw5Var = this.q0;
                    if (yw5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((yj6) huaVarArr[6]).n == null) {
                    this.a = 0;
                    o1();
                    x1 = null;
                }
                at4 at4Var2 = new at4(this.resourceProvider, context, false);
                this.O = at4Var2;
                at4Var2.e(zArr[0], false);
                this.P = new du9(this.O);
                this.T.addView(this.O, j0f.d(56, 56.0f, (!ag6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                    public final /* synthetic */ dm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b;
                        dm6 dm6Var = this.b;
                        switch (b62) {
                            case 0:
                                dm6Var.D1();
                                break;
                            case 1:
                                if (dm6Var.onBackPressed(true)) {
                                    dm6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                aj3 aj3Var = dm6Var.f0;
                                if (aj3Var != null) {
                                    aj3Var.run();
                                }
                                dm6Var.finishFragment();
                                break;
                            default:
                                dm6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((axa) this.P.c).b(new g20(this, b5));
                ImageView imageView3 = new ImageView(context);
                this.V = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                    public final /* synthetic */ dm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b3;
                        dm6 dm6Var = this.b;
                        switch (b62) {
                            case 0:
                                dm6Var.D1();
                                break;
                            case 1:
                                if (dm6Var.onBackPressed(true)) {
                                    dm6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                aj3 aj3Var = dm6Var.f0;
                                if (aj3Var != null) {
                                    aj3Var.run();
                                }
                                dm6Var.finishFragment();
                                break;
                            default:
                                dm6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(ag6.M0(2131754874, null));
                int M2 = pl.M(4.0f);
                this.V.setPadding(M2, M2, M2, M2);
                this.T.addView(this.V, j0f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.f0 != null && !this.h0 && this.i0) {
                    TextView textView2 = new TextView(context);
                    this.g0 = textView2;
                    textView2.setGravity(19);
                    this.g0.setTextSize(1, 15.0f);
                    this.g0.setLineSpacing(pl.M(2.0f), 1.0f);
                    this.g0.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
                    this.g0.setText(ag6.M0(2131742316, null));
                    jwb.X(this.g0, lvb.q6, null);
                    this.T.addView(this.g0, j0f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                        public final /* synthetic */ dm6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b4;
                            dm6 dm6Var = this.b;
                            switch (b62) {
                                case 0:
                                    dm6Var.D1();
                                    break;
                                case 1:
                                    if (dm6Var.onBackPressed(true)) {
                                        dm6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    aj3 aj3Var = dm6Var.f0;
                                    if (aj3Var != null) {
                                        aj3Var.run();
                                    }
                                    dm6Var.finishFragment();
                                    break;
                                default:
                                    dm6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.X = imageView22;
                u39 u39Var2 = new u39(context);
                this.Y = u39Var2;
                imageView22.setImageDrawable(u39Var2);
                final byte b62 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                    public final /* synthetic */ dm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b62;
                        dm6 dm6Var = this.b;
                        switch (b622) {
                            case 0:
                                dm6Var.D1();
                                break;
                            case 1:
                                if (dm6Var.onBackPressed(true)) {
                                    dm6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                aj3 aj3Var = dm6Var.f0;
                                if (aj3Var != null) {
                                    aj3Var.run();
                                }
                                dm6Var.finishFragment();
                                break;
                            default:
                                dm6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, j0f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                Q1(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.W = radialProgressView2;
                radialProgressView2.setSize(pl.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, j0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                iac iacVar2 = new iac(context);
                this.N = iacVar2;
                iacVar2.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(ag6.M0(2131751311, null));
                this.O.addView(this.N, j0f.e(56, 56, 17));
                this.O.a(this.N);
                if (x1 != null) {
                    this.f = true;
                }
                i = 0;
                huaVarArr2 = huaVarArr;
                while (i < huaVarArr2.length) {
                    hua huaVar = huaVarArr2[i];
                    if (x1 != null) {
                        if (i < 1 || i > 4) {
                            huaVar.k(x1);
                        } else if (i == this.a) {
                            huaVar.k(x1);
                        }
                    }
                    if (this.a == i) {
                        this.V.setVisibility((huaVar.b() || this.y || this.G == 2) ? 0 : 8);
                        huaVar.setVisibility(0);
                        huaVar.j();
                        I1(huaVar.a(), false);
                        this.K = false;
                        K1(i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.K = true;
                        }
                    } else if (huaVar.getVisibility() != 8) {
                        huaVar.setVisibility(8);
                        huaVar.g();
                    }
                    i++;
                }
                this.f = false;
                P1();
                if (this.G == 1) {
                    q1(this.I, this.J, false);
                }
                yw5Var = this.q0;
                if (yw5Var != null) {
                    this.q0 = null;
                    yw5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = x1.getInt("open");
            if (i6 != 0) {
                huaVarArr = huaVarArr3;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    o1();
                    x1 = null;
                }
                at4 at4Var22 = new at4(this.resourceProvider, context, false);
                this.O = at4Var22;
                at4Var22.e(zArr[0], false);
                this.P = new du9(this.O);
                this.T.addView(this.O, j0f.d(56, 56.0f, (!ag6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                    public final /* synthetic */ dm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b;
                        dm6 dm6Var = this.b;
                        switch (b622) {
                            case 0:
                                dm6Var.D1();
                                break;
                            case 1:
                                if (dm6Var.onBackPressed(true)) {
                                    dm6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                aj3 aj3Var = dm6Var.f0;
                                if (aj3Var != null) {
                                    aj3Var.run();
                                }
                                dm6Var.finishFragment();
                                break;
                            default:
                                dm6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((axa) this.P.c).b(new g20(this, b5));
                ImageView imageView32 = new ImageView(context);
                this.V = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                    public final /* synthetic */ dm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b3;
                        dm6 dm6Var = this.b;
                        switch (b622) {
                            case 0:
                                dm6Var.D1();
                                break;
                            case 1:
                                if (dm6Var.onBackPressed(true)) {
                                    dm6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                aj3 aj3Var = dm6Var.f0;
                                if (aj3Var != null) {
                                    aj3Var.run();
                                }
                                dm6Var.finishFragment();
                                break;
                            default:
                                dm6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(ag6.M0(2131754874, null));
                int M22 = pl.M(4.0f);
                this.V.setPadding(M22, M22, M22, M22);
                this.T.addView(this.V, j0f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.f0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.X = imageView222;
                u39 u39Var22 = new u39(context);
                this.Y = u39Var22;
                imageView222.setImageDrawable(u39Var22);
                final byte b622 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
                    public final /* synthetic */ dm6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b6222 = b622;
                        dm6 dm6Var = this.b;
                        switch (b6222) {
                            case 0:
                                dm6Var.D1();
                                break;
                            case 1:
                                if (dm6Var.onBackPressed(true)) {
                                    dm6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                aj3 aj3Var = dm6Var.f0;
                                if (aj3Var != null) {
                                    aj3Var.run();
                                }
                                dm6Var.finishFragment();
                                break;
                            default:
                                dm6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, j0f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                Q1(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.W = radialProgressView22;
                radialProgressView22.setSize(pl.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, j0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                iac iacVar22 = new iac(context);
                this.N = iacVar22;
                iacVar22.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(ag6.M0(2131751311, null));
                this.O.addView(this.N, j0f.e(56, 56, 17));
                this.O.a(this.N);
                if (x1 != null) {
                }
                i = 0;
                huaVarArr2 = huaVarArr;
                while (i < huaVarArr2.length) {
                }
                this.f = false;
                P1();
                if (this.G == 1) {
                }
                yw5Var = this.q0;
                if (yw5Var != null) {
                }
                return this.fragmentView;
            }
        }
        huaVarArr = huaVarArr3;
        at4 at4Var222 = new at4(this.resourceProvider, context, false);
        this.O = at4Var222;
        at4Var222.e(zArr[0], false);
        this.P = new du9(this.O);
        this.T.addView(this.O, j0f.d(56, 56.0f, (!ag6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
            public final /* synthetic */ dm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b;
                dm6 dm6Var = this.b;
                switch (b6222) {
                    case 0:
                        dm6Var.D1();
                        break;
                    case 1:
                        if (dm6Var.onBackPressed(true)) {
                            dm6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        aj3 aj3Var = dm6Var.f0;
                        if (aj3Var != null) {
                            aj3Var.run();
                        }
                        dm6Var.finishFragment();
                        break;
                    default:
                        dm6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((axa) this.P.c).b(new g20(this, b5));
        ImageView imageView322 = new ImageView(context);
        this.V = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.V.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
            public final /* synthetic */ dm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b3;
                dm6 dm6Var = this.b;
                switch (b6222) {
                    case 0:
                        dm6Var.D1();
                        break;
                    case 1:
                        if (dm6Var.onBackPressed(true)) {
                            dm6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        aj3 aj3Var = dm6Var.f0;
                        if (aj3Var != null) {
                            aj3Var.run();
                        }
                        dm6Var.finishFragment();
                        break;
                    default:
                        dm6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.V.setContentDescription(ag6.M0(2131754874, null));
        int M222 = pl.M(4.0f);
        this.V.setPadding(M222, M222, M222, M222);
        this.T.addView(this.V, j0f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.f0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.X = imageView2222;
        u39 u39Var222 = new u39(context);
        this.Y = u39Var222;
        imageView2222.setImageDrawable(u39Var222);
        final byte b6222 = 3;
        this.X.setOnClickListener(new View.OnClickListener(this) { // from class: dj6
            public final /* synthetic */ dm6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62222 = b6222;
                dm6 dm6Var = this.b;
                switch (b62222) {
                    case 0:
                        dm6Var.D1();
                        break;
                    case 1:
                        if (dm6Var.onBackPressed(true)) {
                            dm6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        aj3 aj3Var = dm6Var.f0;
                        if (aj3Var != null) {
                            aj3Var.run();
                        }
                        dm6Var.finishFragment();
                        break;
                    default:
                        dm6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.X.setAlpha(0.0f);
        this.X.setVisibility(8);
        this.T.addView(this.X, j0f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        Q1(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.W = radialProgressView222;
        radialProgressView222.setSize(pl.M(20.0f));
        this.W.setAlpha(0.0f);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.T.addView(this.W, j0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        iac iacVar222 = new iac(context);
        this.N = iacVar222;
        iacVar222.setTransformType(0);
        this.N.setProgress(1.0f);
        this.N.setDrawBackground(false);
        this.O.setContentDescription(ag6.M0(2131751311, null));
        this.O.addView(this.N, j0f.e(56, 56, 17));
        this.O.a(this.N);
        if (x1 != null) {
        }
        i = 0;
        huaVarArr2 = huaVarArr;
        while (i < huaVarArr2.length) {
        }
        this.f = false;
        P1();
        if (this.G == 1) {
        }
        yw5Var = this.q0;
        if (yw5Var != null) {
        }
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.V1) {
            Q1(true, false);
            return;
        }
        if (i == rt7.u1 && this.i0) {
            kh7 messagesController = getMessagesController();
            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL") || messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return m7f.a(new s10(this, (byte) 9), lvb.G6, lvb.D6, lvb.H6, lvb.i6, lvb.P9, lvb.O9, lvb.k6, lvb.l6, lvb.I6, lvb.q7, lvb.y6, lvb.i7, lvb.q6, lvb.Ni, lvb.Q9, lvb.p7, lvb.J6, lvb.Y6, lvb.W6, lvb.X6, lvb.h5, lvb.q5, lvb.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return mo2.h(lvb.w0(null, lvb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.i0;
    }

    public final void o1() {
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

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        pk6 pk6Var = (pk6) this.b[5];
        if (pk6Var != null) {
            pk6Var.N.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.i0 || this.a != 12) {
            int i = this.a;
            hua[] huaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (hua huaVar : huaVarArr) {
                        if (huaVar != null) {
                            huaVar.f();
                        }
                    }
                    o1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    huaVarArr[i].c(true);
                    J1(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    huaVarArr[i].c(true);
                    J1(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && huaVarArr[i].c(false)) {
                    J1(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((pk6) huaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    huaVarArr[i].c(true);
                    J1(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    huaVarArr[i].c(true);
                    J1(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    huaVarArr[i].c(true);
                    J1(12, true, null, true);
                    return false;
                }
            } else if (z && huaVarArr[i].c(true)) {
                J1(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        I1(this.b[this.a].a(), false);
        rl6 rl6Var = this.c0;
        if (rl6Var != null) {
            int i = rl6.G;
            rl6Var.a();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onDialogDismiss(Dialog dialog) {
        byte b = 0;
        try {
            if (dialog == this.h) {
                ArrayList arrayList = this.r;
                if (!arrayList.isEmpty() && getParentActivity() != null) {
                    getParentActivity().requestPermissions((String[]) arrayList.toArray(new String[0]), 6);
                    return;
                }
            }
            if (dialog == this.n) {
                ArrayList arrayList2 = this.s;
                if (arrayList2.isEmpty() || getParentActivity() == null) {
                    return;
                }
                pl.f3(new vi6(this, b), 200L);
                getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
            }
        } catch (Exception unused) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, rt7.V1);
        getNotificationCenter().b(this, rt7.u1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            hua[] huaVarArr = this.b;
            if (i >= huaVarArr.length) {
                break;
            }
            hua huaVar = huaVarArr[i];
            if (huaVar != null) {
                huaVar.f();
            }
            i++;
        }
        qd qdVar = this.S;
        if (qdVar != null) {
            qdVar.dismiss();
            this.S = null;
        }
        for (Runnable runnable : this.k0) {
            if (runnable != null) {
                pl.r(runnable);
            }
        }
        getNotificationCenter().n(this, rt7.V1);
        getNotificationCenter().n(this, rt7.u1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        pl.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        byte b = 0;
        boolean z = iArr[0] == 0;
        hua[] huaVarArr = this.b;
        if (i == 6) {
            this.w = false;
            int i2 = this.a;
            if (i2 == 0) {
                hua huaVar = huaVarArr[i2];
                ((cm6) huaVar).O = true;
                huaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i3 = this.a;
            if (i3 == 0) {
                ((cm6) huaVarArr[i3]).p();
                return;
            }
            return;
        }
        if (i == 20) {
            if (z) {
                ((pk6) huaVarArr[5]).N.l();
            }
        } else if (i == 151 && z) {
            pk6 pk6Var = (pk6) huaVarArr[5];
            pk6Var.post(new ej6(pk6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        hua huaVar;
        int i;
        hua[] huaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        pl.X2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                hua huaVar2 = huaVarArr[i2];
                if ((huaVar2 instanceof gl6) && (i = ((gl6) huaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    huaVarArr[this.a].c(true);
                    J1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (huaVar = huaVarArr[i3]) != null) {
            huaVar.j();
        }
        if (s1()) {
            pl.v1(this.fragmentView);
            pl.Y2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= huaVarArr.length) {
            return;
        }
        huaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.V == null || this.Y == null || this.X == null || this.W == null || this.O == null || this.N == null || this.c == null) {
                return;
            }
            for (hua huaVar : this.b) {
                if (huaVar == null) {
                    return;
                }
            }
            P1();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void q1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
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
            J1(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        final byte b2 = 0;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.r0) {
            if (!b.b.hasServices()) {
                ef4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                H1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
            B1(0, true);
            this.r0 = true;
            String string = bundle.getString("phoneFormated");
            if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                ef4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new yi6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: zi6
                    public final /* synthetic */ dm6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b3 = b2;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        dm6 dm6Var = this.b;
                        switch (b3) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + dm6.p1(exc);
                                ef4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                dm6Var.H1(bundle2, auth_sentcode2, str2);
                                break;
                            default:
                                ef4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + dm6.p1(exc);
                                ef4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                dm6Var.H1(bundle2, auth_sentcode2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            sd4 sd4Var = new sd4(a.b, jz9.a, null, new arf((byte) 13));
            byte[] bArr = auth_sentcode.type.nonce;
            String str2 = e21.f;
            ued uedVar = sd4Var.i;
            ode odeVar = new ode(uedVar, bArr, str2);
            uedVar.b.d(0, odeVar);
            bpd.a(odeVar, new e59((Object) new kz9(), (byte) 26)).addOnSuccessListener(new yi6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: zi6
                public final /* synthetic */ dm6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b3 = b;
                    TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                    Bundle bundle2 = bundle;
                    dm6 dm6Var = this.b;
                    switch (b3) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + dm6.p1(exc);
                            ef4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            dm6Var.H1(bundle2, auth_sentcode2, str22);
                            break;
                        default:
                            ef4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + dm6.p1(exc);
                            ef4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            dm6Var.H1(bundle2, auth_sentcode2, str3);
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
            J1(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = e21.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", auth_sentcode.type.length);
            J1(4, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            J1(3, z, bundle, false);
            return;
        }
        if ((auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) || (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            J1(2, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", auth_sentcode.type.url);
            bundle.putInt("length", auth_sentcode.type.length);
            J1(15, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putString("prefix", auth_sentcode.type.prefix);
            J1(11, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            J1(12, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
            bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
            J1(14, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
            String str3 = auth_sentcodetype2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            J1(16, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
            String str4 = auth_sentcodetype2.beginning;
            if (str4 != null) {
                bundle.putString("beginning", str4);
            }
            J1(17, z, bundle, false);
        }
    }

    public final HashSet r1() {
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            ef4.g(e, true);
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
            ef4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean s1() {
        return this.b[this.a].a() && !pl.C1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.E ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                hua huaVar = this.b[i];
                if (huaVar != null) {
                    huaVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            sb.append(this.y ? "_" + this.currentAccount : "");
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            G1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final /* synthetic */ void t1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            ef4.b("Resend firebase sms because integrity token = null");
            H1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new bj6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void u1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, kz9 kz9Var) {
        rhd rhdVar = ((fkf) ((zk9) kz9Var.a)).b;
        String str2 = rhdVar == null ? null : rhdVar.a;
        if (str2 == null) {
            ef4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            H1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.safety_net_token = str2;
        tL_auth_requestFirebaseSms.flags |= 1;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            ef4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            H1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            boolean optBoolean = jSONObject.optBoolean("basicIntegrity");
            boolean optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
            try {
                if (!optBoolean) {
                    if (optBoolean2) {
                        ef4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        H1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    } else {
                        ef4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        H1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    }
                }
                if (optBoolean2) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new bj6((byte) 0, this, bundle, auth_sentcode, z), 10);
                } else {
                    if (optBoolean2) {
                        return;
                    }
                    ef4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                    H1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                }
            } catch (JSONException e) {
                e = e;
                ef4.g(e, true);
                ef4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                H1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public final void v1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        y1(false, true);
        if (tL_error == null) {
            if (str == null || str2 == null || str3 == null) {
                J1(0, true, null, true);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("phoneFormated", str);
            bundle.putString("phoneHash", str2);
            bundle.putString("code", str3);
            J1(5, true, bundle, false);
            return;
        }
        if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            z1(ag6.M0(2131745742, null), ag6.M0(2131745786, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            z1(ag6.M0(2131745742, null), tL_error.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        J1(8, true, bundle2, false);
    }

    public final void w1(String str, String str2, String str3) {
        B1(0, true);
        TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
        deleteaccount.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deleteaccount, new zu0(this, str, str2, str3), 10);
    }

    public final void y1(boolean z, boolean z2) {
        qd qdVar;
        if (this.Q != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Q, true);
            }
            this.Q = 0;
        }
        if (this.G == 1 && (qdVar = this.S) != null) {
            qdVar.dismiss();
            this.S = null;
        }
        L1(false, z2, false);
    }

    public final void z1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = str;
        qdVar.U = str2;
        alertDialog$Builder.j(ag6.M0(2131747505, "OK"), null);
        showDialog(qdVar);
    }

    public dm6() {
        super(null);
        this.b = new hua[19];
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
        this.j0 = new boolean[2];
        this.k0 = new Runnable[2];
        this.l0 = new boolean[2];
    }
}
