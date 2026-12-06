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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class im6 extends e implements ut7 {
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
    public oac N;
    public ct4 O;
    public ou9 P;
    public int Q;
    public final boolean[] R;
    public wd S;
    public ca1 T;
    public xl6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public d49 Y;
    public LinearLayout Z;
    public int a;
    public p66 a0;
    public final qua[] b;
    public boolean b0;
    public n73 c;
    public wl6 c0;
    public ValueAnimator d;
    public boolean d0;
    public boolean e;
    public Runnable e0;
    public boolean f;
    public gj3 f0;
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
    public dx5 q0;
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
    public aj6 z0;

    static {
        A0 = fma.o() <= 1 ? (short) 150 : (short) 100;
    }

    public im6(int i) {
        super(null);
        this.b = new qua[19];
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

    public static void A1(e eVar, String str, uo3 uo3Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        wd wdVar = alertDialog$Builder.a;
        if (z) {
            wdVar.S = fg6.M0(2131745743, null);
            wdVar.U = fg6.M0(2131753710, "BannedPhoneNumber");
        } else if (uo3Var == null || (list = (List) uo3Var.d) == null || list.isEmpty() || ((i03) uo3Var.b) == null) {
            wdVar.S = fg6.M0(2131745743, null);
            wdVar.U = fg6.M0(2131748926, null);
        } else {
            Iterator it = ((List) uo3Var.d).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (ud8.i(str, false).length() - ((i03) uo3Var.b).c.length() < i) {
                wdVar.S = fg6.M0(2131742357, null);
                wdVar.U = ul.U2(fg6.a0("ShortNumberInfo", null, 2131745029, ((i03) uo3Var.b).a, (String) uo3Var.c));
            } else {
                wdVar.S = fg6.M0(2131745743, null);
                wdVar.U = fg6.M0(2131748926, null);
            }
        }
        alertDialog$Builder.h(fg6.M0(2131753047, "BotHelp"), new ph(str, eVar, z));
        alertDialog$Builder.j(fg6.M0(2131747506, "OK"), null);
        eVar.showDialog(wdVar);
    }

    public static void E1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        ul.C3(3.5f, view, null);
        if (z && (view instanceof x08)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            x08 x08Var = (x08) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = x08Var.getAttachedEditText();
            vz vzVar = new vz(attachedEditText, atomicReference, false, (byte) 5);
            x08Var.a(1.0f);
            oa5 oa5Var = new oa5(x08Var, view, attachedEditText, vzVar, (byte) 15);
            atomicReference.set(oa5Var);
            view.postDelayed(oa5Var, 2000L);
            view.setTag(R.id.timeout_callback, oa5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(vzVar);
            }
        }
    }

    public static void G1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(xg4.y(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(xg4.y(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(xg4.y(str, "_|_", str2), ((Boolean) obj).booleanValue());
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
                imageView.setBackground(svb.f0(i, 1, -1));
            } else if (i != i2) {
                svb.H1(background, i, true);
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
            if4.g(e, true);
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
            wd wdVar = new wd(3, null, getParentActivity());
            this.S = wdVar;
            wdVar.j0 = false;
            wdVar.show();
        }
    }

    public final void C1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        qh7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        uic.h(this.currentAccount).b();
        qh7.s1(this.currentAccount).O();
        uic.h(this.currentAccount).V = this.E;
        uic.h(this.currentAccount).v(tL_auth_authorization.user);
        uic.h(this.currentAccount).u(true);
        gk7 a0 = gk7.a0(this.currentAccount);
        a0.a.b(new fj7(a0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        gk7.a0(this.currentAccount).o1(arrayList, null, true, true);
        qh7.s1(this.currentAccount).j4(tL_auth_authorization.user, false, false);
        nx2 r = nx2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new rw2(r, (byte) 0));
        Utilities.d.b(new ef7(qh7.s1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        Utilities.d.b(new psa(rsa.b(this.currentAccount), (byte) 3));
        qh7.s1(this.currentAccount).a3(true);
        qh7.s1(this.currentAccount).p3();
        qh7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = j21.a;
            if4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = t50.b();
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
            if4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            qh7 s1 = qh7.s1(this.currentAccount);
            s1.W1.put(0, true);
            s1.X1.put(0, true);
        }
        yw6.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            ul.m3(getParentActivity(), false);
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
                kua kuaVar = externalActionActivity.e;
                if (kuaVar != null) {
                    kuaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.p0 = true;
            ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new p84((byte) 2, z));
            this.p0 = false;
            finishFragment();
            return;
        }
        if (z && z3) {
            lfc lfcVar = new lfc(6, null);
            lfcVar.H = i3;
            lfcVar.I = true;
            presentFragment(lfcVar, true);
        } else {
            Bundle k = gu2.k("afterSignup", z);
            wn6 wn6Var = new wn6();
            wn6Var.t0(k);
            presentFragment(wn6Var, true);
        }
        yt7.f(this.currentAccount).k(yt7.l0, new Object[0]);
        fg6.D0().V0(this.currentAccount, true);
        gl9.Z(true);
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
            String M0 = fg6.M0(2131744431, "StopLoadingTitle");
            wd wdVar = alertDialog$Builder.a;
            wdVar.S = M0;
            wdVar.U = fg6.M0(2131744432, "StopLoading");
            alertDialog$Builder.j(fg6.M0(2131742807, "WaitMore"), null);
            alertDialog$Builder.g(fg6.M0(2131744440, "Stop"), new cj6(this, (byte) 0));
            showDialog(wdVar);
        }
    }

    public final void F1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.q0 = new dx5(this, str, auth_sentcode, (byte) 21);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new vy3(this, bundle, (byte) 19), 10);
        }
    }

    public final void I1(boolean z, boolean z2) {
        if (this.b0 == z && z2) {
            return;
        }
        this.b0 = z;
        byte b = 0;
        if (ul.C1()) {
            z = false;
        }
        if (z) {
            ul.v1(this.fragmentView);
            ul.Y2(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(n63.f);
            this.d.addUpdateListener(new bj6(this, b));
            this.d.addListener(new kj6(this, b));
            this.d.start();
            return;
        }
        ul.B2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(lv3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new bj6(this, b2));
        this.d.addListener(new kj6(this, b2));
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
        qua[] quaVarArr = this.b;
        if (!z) {
            this.V.setVisibility((quaVarArr[i].b() || this.y) ? 0 : 8);
            quaVarArr[this.a].setVisibility(8);
            quaVarArr[this.a].g();
            this.a = i;
            quaVarArr[i].m(bundle, false);
            quaVarArr[i].setVisibility(0);
            setParentActivityTitle(quaVarArr[i].getHeaderName());
            quaVarArr[i].j();
            I1(quaVarArr[i].a(), false);
            return;
        }
        qua quaVar = quaVarArr[this.a];
        qua quaVar2 = quaVarArr[i];
        this.a = i;
        this.V.setVisibility((quaVar2.b() || this.y) ? 0 : 8);
        quaVar2.m(bundle, false);
        setParentActivityTitle(quaVar2.getHeaderName());
        quaVar2.j();
        Point point = ul.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        quaVar2.setX(i2);
        quaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new ix(this, z3, quaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(quaVar, (Property<qua, Float>) property, i3), ObjectAnimator.ofFloat(quaVar2, (Property<qua, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        I1(quaVar2.a(), true);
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
            int i = yt7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = ul.F;
                i = yt7.d3;
            } else {
                timeInterpolator = ul.G;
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
            ul.e3(new fj6(this, z, z2, z3));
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
                    ul.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.K ? 1 : 0] = false;
                    return;
                } else if (z) {
                    fj6 fj6Var = new fj6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = fj6Var;
                    ul.f3(fj6Var, 2000L);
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
            ofFloat.addListener(new oi4((byte) 12, this, z));
            ofFloat.addUpdateListener(new bj6(this, (byte) 2));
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
        return ul.G3(view);
    }

    public final void N1(boolean z, boolean z2) {
        if (z == this.y0) {
            return;
        }
        aj6 aj6Var = this.z0;
        if (aj6Var != null) {
            ul.r(aj6Var);
            this.z0 = null;
        }
        this.y0 = z;
        this.X.clearAnimation();
        ImageView imageView = this.X;
        if (z2) {
            imageView.setVisibility(0);
            this.X.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new tic((byte) 26, this, z)).start();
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
        String M0 = fg6.M0(2131745769, "ResetMyAccountWarningText");
        wd wdVar = alertDialog$Builder.a;
        wdVar.U = M0;
        wdVar.S = fg6.M0(2131745771, "ResetMyAccountWarning");
        alertDialog$Builder.j(fg6.M0(2131745770, "ResetMyAccountWarningReset"), new gu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
        showDialog(wdVar);
    }

    public final void P1() {
        this.fragmentView.setBackgroundColor(svb.x0(null, svb.d6, false));
        ImageView imageView = this.V;
        int i = svb.G6;
        int x0 = svb.x0(null, i, false);
        m1(imageView, x0, this.t0, PorterDuff.Mode.SRC_ATOP);
        this.t0 = x0;
        ImageView imageView2 = this.V;
        int i2 = svb.i6;
        int x02 = svb.x0(null, i2, false);
        n1(imageView2, x02, this.u0);
        this.u0 = x02;
        int x03 = svb.x0(null, i, false);
        if (x03 != this.v0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(x03, PorterDuff.Mode.SRC_IN));
            this.v0 = x03;
        }
        ImageView imageView3 = this.X;
        int x04 = svb.x0(null, i2, false);
        n1(imageView3, x04, this.w0);
        this.w0 = x04;
        RadialProgressView radialProgressView = this.W;
        int i3 = svb.P9;
        radialProgressView.setProgressColor(svb.x0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(svb.x0(null, svb.O9, false));
        this.N.setBackgroundColor(svb.x0(null, i3, false));
        for (qua quaVar : this.b) {
            quaVar.updateColors();
        }
        n73 n73Var = this.c;
        l73 l73Var = n73Var.a;
        int x05 = svb.x0(null, svb.G6, false);
        if (x05 != n73Var.s || l73Var.getColorFilter() == null) {
            n73Var.s = x05;
            l73Var.setColorFilter(x05, PorterDuff.Mode.SRC_ATOP);
        }
        int x06 = svb.x0(null, svb.i6, false);
        int o = qo2.o(x06, 30);
        boolean z = x06 != n73Var.w;
        n73Var.w = x06;
        int i4 = 0;
        while (true) {
            View[] viewArr = n73Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    n73.a(i4, view);
                } else if (z) {
                    svb.H1(view.getBackground(), x06, false);
                    svb.H1(view.getBackground(), o, true);
                }
                if (view instanceof m73) {
                    ((m73) view).updateColors();
                }
            }
            i4++;
        }
        wl6 wl6Var = this.c0;
        if (wl6Var != null) {
            int i5 = wl6.G;
            wl6Var.b();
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
                if ((!getMessagesController().n3 || fma.u1.isEmpty()) && !z5) {
                    N1(false, z);
                    return;
                }
                this.Y.b(true, z4, z);
                if (this.y0) {
                    return;
                }
                aj6 aj6Var = this.z0;
                if (aj6Var != null) {
                    ul.r(aj6Var);
                }
                this.y0 = true;
                aj6 aj6Var2 = new aj6(this, b);
                this.z0 = aj6Var2;
                ul.f3(aj6Var2, 5000L);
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
                    if4.g(e, true);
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
                    if4.g(e2, true);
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
        qua[] quaVarArr;
        int i;
        qua[] quaVarArr2;
        dx5 dx5Var;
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
        this.actionBar.setActionBarMenuOnItemClick(new mw5(this, b2));
        this.K = false;
        boolean[] zArr = this.R;
        final byte b3 = 1;
        zArr[0] = true;
        zArr[1] = false;
        ca1 ca1Var = new ca1(b2, context, this);
        this.T = ca1Var;
        ca1Var.setDelegate(new bx0(this, b3));
        this.fragmentView = this.T;
        kd kdVar = new kd(this, context, (byte) 4);
        kdVar.setFillViewport(true);
        this.T.addView(kdVar, n0f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z = linearLayout;
        linearLayout.setOrientation(1);
        kdVar.addView(this.Z, n0f.x(-1, -2, 51));
        Space space = new Space(context);
        this.n0 = space;
        space.setMinimumHeight(ul.Q1() ? 0 : ul.m);
        this.Z.addView(this.n0);
        p66 p66Var = new p66(b3, context, this);
        this.a0 = p66Var;
        this.Z.addView(p66Var, n0f.l(1.0f, -1, 0));
        n73 n73Var = new n73(context);
        this.c = n73Var;
        n73Var.setViewToFindFocus(this.a0);
        this.Z.addView(this.c, n0f.o(-1, yt7.G3));
        hm6 hm6Var = new hm6(this, context);
        qua[] quaVarArr3 = this.b;
        quaVarArr3[0] = hm6Var;
        quaVarArr3[1] = new ll6(this, context, 1);
        final byte b4 = 2;
        quaVarArr3[2] = new ll6(this, context, 2);
        quaVarArr3[3] = new ll6(this, context, 3);
        quaVarArr3[4] = new ll6(this, context, 4);
        quaVarArr3[5] = new uk6(this, context);
        byte b5 = 6;
        quaVarArr3[6] = new dk6(this, context);
        quaVarArr3[7] = new nk6(this, context);
        quaVarArr3[8] = new vk6(this, context);
        quaVarArr3[9] = new ak6(this, context, 0);
        quaVarArr3[10] = new ak6(this, context, 1);
        quaVarArr3[11] = new ll6(this, context, 11);
        quaVarArr3[12] = new xk6(this, context);
        quaVarArr3[13] = new vj6(this, context, true);
        quaVarArr3[14] = new vj6(this, context, false);
        quaVarArr3[15] = new ll6(this, context, 15);
        quaVarArr3[16] = new kk6(this, context, 16);
        quaVarArr3[17] = new kk6(this, context, 17);
        int i3 = 18;
        quaVarArr3[18] = new rl6(this, context);
        int i4 = 0;
        while (i4 < quaVarArr3.length) {
            quaVarArr3[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.a0.addView(quaVarArr3[i4], n0f.d(-1, -1.0f, 17, ul.Q1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, ul.Q1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle x1 = this.G == 0 ? x1(this.currentAccount, this.y) : null;
        if (x1 != null && ((i2 = x1.getInt("currentViewNum", 0)) < 0 || i2 >= quaVarArr3.length)) {
            x1 = null;
        }
        if (x1 != null) {
            this.a = x1.getInt("currentViewNum", 0);
            this.E = x1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                quaVarArr = quaVarArr3;
                if (i5 != 6) {
                    if (i5 == 7 && ((nk6) quaVarArr[7]).h == null) {
                        this.a = 0;
                        o1();
                        x1 = null;
                    }
                    ct4 ct4Var = new ct4(this.resourceProvider, context, false);
                    this.O = ct4Var;
                    ct4Var.e(zArr[0], false);
                    this.P = new ou9(this.O);
                    this.T.addView(this.O, n0f.d(56, 56.0f, (!fg6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                        public final /* synthetic */ im6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b;
                            im6 im6Var = this.b;
                            switch (b6) {
                                case 0:
                                    im6Var.D1();
                                    break;
                                case 1:
                                    if (im6Var.onBackPressed(true)) {
                                        im6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    gj3 gj3Var = im6Var.f0;
                                    if (gj3Var != null) {
                                        gj3Var.run();
                                    }
                                    im6Var.finishFragment();
                                    break;
                                default:
                                    im6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((jxa) this.P.c).b(new l20(this, b5));
                    ImageView imageView = new ImageView(context);
                    this.V = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                        public final /* synthetic */ im6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b3;
                            im6 im6Var = this.b;
                            switch (b6) {
                                case 0:
                                    im6Var.D1();
                                    break;
                                case 1:
                                    if (im6Var.onBackPressed(true)) {
                                        im6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    gj3 gj3Var = im6Var.f0;
                                    if (gj3Var != null) {
                                        gj3Var.run();
                                    }
                                    im6Var.finishFragment();
                                    break;
                                default:
                                    im6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.V.setContentDescription(fg6.M0(2131754874, null));
                    int M = ul.M(4.0f);
                    this.V.setPadding(M, M, M, M);
                    this.T.addView(this.V, n0f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.f0 != null) {
                        TextView textView = new TextView(context);
                        this.g0 = textView;
                        textView.setGravity(19);
                        this.g0.setTextSize(1, 15.0f);
                        this.g0.setLineSpacing(ul.M(2.0f), 1.0f);
                        this.g0.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                        this.g0.setText(fg6.M0(2131742317, null));
                        qwb.X(this.g0, svb.q6, null);
                        this.T.addView(this.g0, n0f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                            public final /* synthetic */ im6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b6 = b4;
                                im6 im6Var = this.b;
                                switch (b6) {
                                    case 0:
                                        im6Var.D1();
                                        break;
                                    case 1:
                                        if (im6Var.onBackPressed(true)) {
                                            im6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        gj3 gj3Var = im6Var.f0;
                                        if (gj3Var != null) {
                                            gj3Var.run();
                                        }
                                        im6Var.finishFragment();
                                        break;
                                    default:
                                        im6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.X = imageView2;
                    d49 d49Var = new d49(context);
                    this.Y = d49Var;
                    imageView2.setImageDrawable(d49Var);
                    final byte b6 = 3;
                    this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                        public final /* synthetic */ im6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b6;
                            im6 im6Var = this.b;
                            switch (b62) {
                                case 0:
                                    im6Var.D1();
                                    break;
                                case 1:
                                    if (im6Var.onBackPressed(true)) {
                                        im6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    gj3 gj3Var = im6Var.f0;
                                    if (gj3Var != null) {
                                        gj3Var.run();
                                    }
                                    im6Var.finishFragment();
                                    break;
                                default:
                                    im6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.X.setAlpha(0.0f);
                    this.X.setVisibility(8);
                    this.T.addView(this.X, n0f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    Q1(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.W = radialProgressView;
                    radialProgressView.setSize(ul.M(20.0f));
                    this.W.setAlpha(0.0f);
                    this.W.setScaleX(0.1f);
                    this.W.setScaleY(0.1f);
                    this.T.addView(this.W, n0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    oac oacVar = new oac(context);
                    this.N = oacVar;
                    oacVar.setTransformType(0);
                    this.N.setProgress(1.0f);
                    this.N.setDrawBackground(false);
                    this.O.setContentDescription(fg6.M0(2131751312, null));
                    this.O.addView(this.N, n0f.e(56, 56, 17));
                    this.O.a(this.N);
                    if (x1 != null) {
                    }
                    i = 0;
                    quaVarArr2 = quaVarArr;
                    while (i < quaVarArr2.length) {
                    }
                    this.f = false;
                    P1();
                    if (this.G == 1) {
                    }
                    dx5Var = this.q0;
                    if (dx5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((dk6) quaVarArr[6]).n == null) {
                    this.a = 0;
                    o1();
                    x1 = null;
                }
                ct4 ct4Var2 = new ct4(this.resourceProvider, context, false);
                this.O = ct4Var2;
                ct4Var2.e(zArr[0], false);
                this.P = new ou9(this.O);
                this.T.addView(this.O, n0f.d(56, 56.0f, (!fg6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                    public final /* synthetic */ im6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b;
                        im6 im6Var = this.b;
                        switch (b62) {
                            case 0:
                                im6Var.D1();
                                break;
                            case 1:
                                if (im6Var.onBackPressed(true)) {
                                    im6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                gj3 gj3Var = im6Var.f0;
                                if (gj3Var != null) {
                                    gj3Var.run();
                                }
                                im6Var.finishFragment();
                                break;
                            default:
                                im6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((jxa) this.P.c).b(new l20(this, b5));
                ImageView imageView3 = new ImageView(context);
                this.V = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                    public final /* synthetic */ im6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b3;
                        im6 im6Var = this.b;
                        switch (b62) {
                            case 0:
                                im6Var.D1();
                                break;
                            case 1:
                                if (im6Var.onBackPressed(true)) {
                                    im6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                gj3 gj3Var = im6Var.f0;
                                if (gj3Var != null) {
                                    gj3Var.run();
                                }
                                im6Var.finishFragment();
                                break;
                            default:
                                im6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(fg6.M0(2131754874, null));
                int M2 = ul.M(4.0f);
                this.V.setPadding(M2, M2, M2, M2);
                this.T.addView(this.V, n0f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.f0 != null && !this.h0 && this.i0) {
                    TextView textView2 = new TextView(context);
                    this.g0 = textView2;
                    textView2.setGravity(19);
                    this.g0.setTextSize(1, 15.0f);
                    this.g0.setLineSpacing(ul.M(2.0f), 1.0f);
                    this.g0.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
                    this.g0.setText(fg6.M0(2131742317, null));
                    qwb.X(this.g0, svb.q6, null);
                    this.T.addView(this.g0, n0f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                        public final /* synthetic */ im6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b4;
                            im6 im6Var = this.b;
                            switch (b62) {
                                case 0:
                                    im6Var.D1();
                                    break;
                                case 1:
                                    if (im6Var.onBackPressed(true)) {
                                        im6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    gj3 gj3Var = im6Var.f0;
                                    if (gj3Var != null) {
                                        gj3Var.run();
                                    }
                                    im6Var.finishFragment();
                                    break;
                                default:
                                    im6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.X = imageView22;
                d49 d49Var2 = new d49(context);
                this.Y = d49Var2;
                imageView22.setImageDrawable(d49Var2);
                final byte b62 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                    public final /* synthetic */ im6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b62;
                        im6 im6Var = this.b;
                        switch (b622) {
                            case 0:
                                im6Var.D1();
                                break;
                            case 1:
                                if (im6Var.onBackPressed(true)) {
                                    im6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                gj3 gj3Var = im6Var.f0;
                                if (gj3Var != null) {
                                    gj3Var.run();
                                }
                                im6Var.finishFragment();
                                break;
                            default:
                                im6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, n0f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                Q1(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.W = radialProgressView2;
                radialProgressView2.setSize(ul.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, n0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                oac oacVar2 = new oac(context);
                this.N = oacVar2;
                oacVar2.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(fg6.M0(2131751312, null));
                this.O.addView(this.N, n0f.e(56, 56, 17));
                this.O.a(this.N);
                if (x1 != null) {
                    this.f = true;
                }
                i = 0;
                quaVarArr2 = quaVarArr;
                while (i < quaVarArr2.length) {
                    qua quaVar = quaVarArr2[i];
                    if (x1 != null) {
                        if (i < 1 || i > 4) {
                            quaVar.k(x1);
                        } else if (i == this.a) {
                            quaVar.k(x1);
                        }
                    }
                    if (this.a == i) {
                        this.V.setVisibility((quaVar.b() || this.y || this.G == 2) ? 0 : 8);
                        quaVar.setVisibility(0);
                        quaVar.j();
                        I1(quaVar.a(), false);
                        this.K = false;
                        K1(i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.K = true;
                        }
                    } else if (quaVar.getVisibility() != 8) {
                        quaVar.setVisibility(8);
                        quaVar.g();
                    }
                    i++;
                }
                this.f = false;
                P1();
                if (this.G == 1) {
                    q1(this.I, this.J, false);
                }
                dx5Var = this.q0;
                if (dx5Var != null) {
                    this.q0 = null;
                    dx5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = x1.getInt("open");
            if (i6 != 0) {
                quaVarArr = quaVarArr3;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    o1();
                    x1 = null;
                }
                ct4 ct4Var22 = new ct4(this.resourceProvider, context, false);
                this.O = ct4Var22;
                ct4Var22.e(zArr[0], false);
                this.P = new ou9(this.O);
                this.T.addView(this.O, n0f.d(56, 56.0f, (!fg6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                    public final /* synthetic */ im6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b;
                        im6 im6Var = this.b;
                        switch (b622) {
                            case 0:
                                im6Var.D1();
                                break;
                            case 1:
                                if (im6Var.onBackPressed(true)) {
                                    im6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                gj3 gj3Var = im6Var.f0;
                                if (gj3Var != null) {
                                    gj3Var.run();
                                }
                                im6Var.finishFragment();
                                break;
                            default:
                                im6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((jxa) this.P.c).b(new l20(this, b5));
                ImageView imageView32 = new ImageView(context);
                this.V = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                    public final /* synthetic */ im6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b3;
                        im6 im6Var = this.b;
                        switch (b622) {
                            case 0:
                                im6Var.D1();
                                break;
                            case 1:
                                if (im6Var.onBackPressed(true)) {
                                    im6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                gj3 gj3Var = im6Var.f0;
                                if (gj3Var != null) {
                                    gj3Var.run();
                                }
                                im6Var.finishFragment();
                                break;
                            default:
                                im6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(fg6.M0(2131754874, null));
                int M22 = ul.M(4.0f);
                this.V.setPadding(M22, M22, M22, M22);
                this.T.addView(this.V, n0f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.f0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.X = imageView222;
                d49 d49Var22 = new d49(context);
                this.Y = d49Var22;
                imageView222.setImageDrawable(d49Var22);
                final byte b622 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
                    public final /* synthetic */ im6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b6222 = b622;
                        im6 im6Var = this.b;
                        switch (b6222) {
                            case 0:
                                im6Var.D1();
                                break;
                            case 1:
                                if (im6Var.onBackPressed(true)) {
                                    im6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                gj3 gj3Var = im6Var.f0;
                                if (gj3Var != null) {
                                    gj3Var.run();
                                }
                                im6Var.finishFragment();
                                break;
                            default:
                                im6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, n0f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                Q1(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.W = radialProgressView22;
                radialProgressView22.setSize(ul.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, n0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                oac oacVar22 = new oac(context);
                this.N = oacVar22;
                oacVar22.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(fg6.M0(2131751312, null));
                this.O.addView(this.N, n0f.e(56, 56, 17));
                this.O.a(this.N);
                if (x1 != null) {
                }
                i = 0;
                quaVarArr2 = quaVarArr;
                while (i < quaVarArr2.length) {
                }
                this.f = false;
                P1();
                if (this.G == 1) {
                }
                dx5Var = this.q0;
                if (dx5Var != null) {
                }
                return this.fragmentView;
            }
        }
        quaVarArr = quaVarArr3;
        ct4 ct4Var222 = new ct4(this.resourceProvider, context, false);
        this.O = ct4Var222;
        ct4Var222.e(zArr[0], false);
        this.P = new ou9(this.O);
        this.T.addView(this.O, n0f.d(56, 56.0f, (!fg6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
            public final /* synthetic */ im6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b;
                im6 im6Var = this.b;
                switch (b6222) {
                    case 0:
                        im6Var.D1();
                        break;
                    case 1:
                        if (im6Var.onBackPressed(true)) {
                            im6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        gj3 gj3Var = im6Var.f0;
                        if (gj3Var != null) {
                            gj3Var.run();
                        }
                        im6Var.finishFragment();
                        break;
                    default:
                        im6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((jxa) this.P.c).b(new l20(this, b5));
        ImageView imageView322 = new ImageView(context);
        this.V = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
            public final /* synthetic */ im6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b3;
                im6 im6Var = this.b;
                switch (b6222) {
                    case 0:
                        im6Var.D1();
                        break;
                    case 1:
                        if (im6Var.onBackPressed(true)) {
                            im6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        gj3 gj3Var = im6Var.f0;
                        if (gj3Var != null) {
                            gj3Var.run();
                        }
                        im6Var.finishFragment();
                        break;
                    default:
                        im6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.V.setContentDescription(fg6.M0(2131754874, null));
        int M222 = ul.M(4.0f);
        this.V.setPadding(M222, M222, M222, M222);
        this.T.addView(this.V, n0f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.f0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.X = imageView2222;
        d49 d49Var222 = new d49(context);
        this.Y = d49Var222;
        imageView2222.setImageDrawable(d49Var222);
        final byte b6222 = 3;
        this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ij6
            public final /* synthetic */ im6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62222 = b6222;
                im6 im6Var = this.b;
                switch (b62222) {
                    case 0:
                        im6Var.D1();
                        break;
                    case 1:
                        if (im6Var.onBackPressed(true)) {
                            im6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        gj3 gj3Var = im6Var.f0;
                        if (gj3Var != null) {
                            gj3Var.run();
                        }
                        im6Var.finishFragment();
                        break;
                    default:
                        im6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.X.setAlpha(0.0f);
        this.X.setVisibility(8);
        this.T.addView(this.X, n0f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        Q1(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.W = radialProgressView222;
        radialProgressView222.setSize(ul.M(20.0f));
        this.W.setAlpha(0.0f);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.T.addView(this.W, n0f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        oac oacVar222 = new oac(context);
        this.N = oacVar222;
        oacVar222.setTransformType(0);
        this.N.setProgress(1.0f);
        this.N.setDrawBackground(false);
        this.O.setContentDescription(fg6.M0(2131751312, null));
        this.O.addView(this.N, n0f.e(56, 56, 17));
        this.O.a(this.N);
        if (x1 != null) {
        }
        i = 0;
        quaVarArr2 = quaVarArr;
        while (i < quaVarArr2.length) {
        }
        this.f = false;
        P1();
        if (this.G == 1) {
        }
        dx5Var = this.q0;
        if (dx5Var != null) {
        }
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.V1) {
            Q1(true, false);
            return;
        }
        if (i == yt7.u1 && this.i0) {
            qh7 messagesController = getMessagesController();
            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL") || messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return r7f.a(new x10(this, (byte) 9), svb.G6, svb.D6, svb.H6, svb.i6, svb.P9, svb.O9, svb.k6, svb.l6, svb.I6, svb.q7, svb.y6, svb.i7, svb.q6, svb.Li, svb.Q9, svb.p7, svb.J6, svb.Y6, svb.W6, svb.X6, svb.h5, svb.q5, svb.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return qo2.h(svb.x0(null, svb.d6, true)) > 0.699999988079071d;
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
        uk6 uk6Var = (uk6) this.b[5];
        if (uk6Var != null) {
            uk6Var.N.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.i0 || this.a != 12) {
            int i = this.a;
            qua[] quaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (qua quaVar : quaVarArr) {
                        if (quaVar != null) {
                            quaVar.f();
                        }
                    }
                    o1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    quaVarArr[i].c(true);
                    J1(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    quaVarArr[i].c(true);
                    J1(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && quaVarArr[i].c(false)) {
                    J1(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((uk6) quaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    quaVarArr[i].c(true);
                    J1(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    quaVarArr[i].c(true);
                    J1(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    quaVarArr[i].c(true);
                    J1(12, true, null, true);
                    return false;
                }
            } else if (z && quaVarArr[i].c(true)) {
                J1(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        I1(this.b[this.a].a(), false);
        wl6 wl6Var = this.c0;
        if (wl6Var != null) {
            int i = wl6.G;
            wl6Var.a();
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
                ul.f3(new aj6(this, b), 200L);
                getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
            }
        } catch (Exception unused) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, yt7.V1);
        getNotificationCenter().b(this, yt7.u1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            qua[] quaVarArr = this.b;
            if (i >= quaVarArr.length) {
                break;
            }
            qua quaVar = quaVarArr[i];
            if (quaVar != null) {
                quaVar.f();
            }
            i++;
        }
        wd wdVar = this.S;
        if (wdVar != null) {
            wdVar.dismiss();
            this.S = null;
        }
        for (Runnable runnable : this.k0) {
            if (runnable != null) {
                ul.r(runnable);
            }
        }
        getNotificationCenter().n(this, yt7.V1);
        getNotificationCenter().n(this, yt7.u1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        ul.B2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        byte b = 0;
        boolean z = iArr[0] == 0;
        qua[] quaVarArr = this.b;
        if (i == 6) {
            this.w = false;
            int i2 = this.a;
            if (i2 == 0) {
                qua quaVar = quaVarArr[i2];
                ((hm6) quaVar).O = true;
                quaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i3 = this.a;
            if (i3 == 0) {
                ((hm6) quaVarArr[i3]).p();
                return;
            }
            return;
        }
        if (i == 20) {
            if (z) {
                ((uk6) quaVarArr[5]).N.l();
            }
        } else if (i == 151 && z) {
            uk6 uk6Var = (uk6) quaVarArr[5];
            uk6Var.post(new jj6(uk6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        qua quaVar;
        int i;
        qua[] quaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        ul.X2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                qua quaVar2 = quaVarArr[i2];
                if ((quaVar2 instanceof ll6) && (i = ((ll6) quaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    quaVarArr[this.a].c(true);
                    J1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (quaVar = quaVarArr[i3]) != null) {
            quaVar.j();
        }
        if (s1()) {
            ul.v1(this.fragmentView);
            ul.Y2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= quaVarArr.length) {
            return;
        }
        quaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.V == null || this.Y == null || this.X == null || this.W == null || this.O == null || this.N == null || this.c == null) {
                return;
            }
            for (qua quaVar : this.b) {
                if (quaVar == null) {
                    return;
                }
            }
            P1();
        } catch (Exception e) {
            if4.g(e, true);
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
                if4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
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
                if4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new dj6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: ej6
                    public final /* synthetic */ im6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b3 = b2;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        im6 im6Var = this.b;
                        switch (b3) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + im6.p1(exc);
                                if4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                im6Var.H1(bundle2, auth_sentcode2, str2);
                                break;
                            default:
                                if4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + im6.p1(exc);
                                if4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                im6Var.H1(bundle2, auth_sentcode2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            wd4 wd4Var = new wd4(a.b, uz9.a, null, new grf((byte) 13));
            byte[] bArr = auth_sentcode.type.nonce;
            String str2 = j21.f;
            afd afdVar = wd4Var.i;
            tde tdeVar = new tde(afdVar, bArr, str2);
            afdVar.b.d(0, tdeVar);
            gpd.a(tdeVar, new n59((Object) new vz9(), (byte) 27)).addOnSuccessListener(new dj6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: ej6
                public final /* synthetic */ im6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b3 = b;
                    TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                    Bundle bundle2 = bundle;
                    im6 im6Var = this.b;
                    switch (b3) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + im6.p1(exc);
                            if4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            im6Var.H1(bundle2, auth_sentcode2, str22);
                            break;
                        default:
                            if4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + im6.p1(exc);
                            if4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            im6Var.H1(bundle2, auth_sentcode2, str3);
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
            boolean z2 = j21.a;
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
            if4.g(e, true);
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
            if4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean s1() {
        return this.b[this.a].a() && !ul.C1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.E ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                qua quaVar = this.b[i];
                if (quaVar != null) {
                    quaVar.l(bundle2);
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
            if4.g(e, true);
        }
    }

    public final /* synthetic */ void t1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            if4.b("Resend firebase sms because integrity token = null");
            H1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new gj6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void u1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, vz9 vz9Var) {
        xhd xhdVar = ((lkf) ((kl9) vz9Var.a)).b;
        String str2 = xhdVar == null ? null : xhdVar.a;
        if (str2 == null) {
            if4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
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
            if4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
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
                        if4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        H1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    } else {
                        if4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        H1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    }
                }
                if (optBoolean2) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new gj6((byte) 0, this, bundle, auth_sentcode, z), 10);
                } else {
                    if (optBoolean2) {
                        return;
                    }
                    if4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                    H1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                }
            } catch (JSONException e) {
                e = e;
                if4.g(e, true);
                if4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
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
            z1(fg6.M0(2131745743, null), fg6.M0(2131745787, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            z1(fg6.M0(2131745743, null), tL_error.text);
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
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deleteaccount, new ev0(this, str, str2, str3), 10);
    }

    public final void y1(boolean z, boolean z2) {
        wd wdVar;
        if (this.Q != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Q, true);
            }
            this.Q = 0;
        }
        if (this.G == 1 && (wdVar = this.S) != null) {
            wdVar.dismiss();
            this.S = null;
        }
        L1(false, z2, false);
    }

    public final void z1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = str;
        wdVar.U = str2;
        alertDialog$Builder.j(fg6.M0(2131747506, "OK"), null);
        showDialog(wdVar);
    }

    public im6() {
        super(null);
        this.b = new qua[19];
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
