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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nn6 extends e implements nu7 {
    public static final short C0;
    public boolean A0;
    public ek6 B0;
    public boolean E;
    public boolean F;
    public byte G;
    public String H;
    public Bundle I;
    public TLRPC.TL_auth_sentCode J;
    public boolean K;
    public final AnimatorSet[] L;
    public AnimatorSet M;
    public cbc N;
    public gt4 O;
    public op9 P;
    public int Q;
    public final boolean[] R;
    public ce S;
    public ha1 T;
    public cn6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public d59 Y;
    public LinearLayout Z;
    public int a;
    public u76 a0;
    public final hva[] b;
    public boolean b0;
    public r73 c;
    public bn6 c0;
    public ValueAnimator d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public int f0;
    public Runnable g0;
    public Dialog h;
    public kj3 h0;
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
    public ty5 s0;
    public boolean t0;
    public TLRPC.TL_help_termsOfService u0;
    public int v0;
    public boolean w;
    public int w0;
    public boolean x;
    public int x0;
    public boolean y;
    public int y0;
    public int z0;

    static {
        C0 = uma.o() <= 1 ? (short) 150 : (short) 100;
    }

    public nn6(int i) {
        super(null);
        this.b = new hva[19];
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

    public static void B1(e eVar, String str, wo3 wo3Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        ce ceVar = alertDialog$Builder.a;
        if (z) {
            ceVar.S = jh6.M0(2131745726, null);
            ceVar.U = jh6.M0(2131753711, "BannedPhoneNumber");
        } else if (wo3Var == null || (list = (List) wo3Var.d) == null || list.isEmpty() || ((k03) wo3Var.b) == null) {
            ceVar.S = jh6.M0(2131745726, null);
            ceVar.U = jh6.M0(2131748909, null);
        } else {
            Iterator it = ((List) wo3Var.d).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (qe8.i(str, false).length() - ((k03) wo3Var.b).c.length() < i) {
                ceVar.S = jh6.M0(2131742334, null);
                ceVar.U = am.V2(jh6.a0("ShortNumberInfo", null, 2131745006, ((k03) wo3Var.b).a, (String) wo3Var.c));
            } else {
                ceVar.S = jh6.M0(2131745726, null);
                ceVar.U = jh6.M0(2131748909, null);
            }
        }
        alertDialog$Builder.h(jh6.M0(2131753048, "BotHelp"), new uh(str, eVar, z));
        alertDialog$Builder.j(jh6.M0(2131747489, "OK"), null);
        eVar.showDialog(ceVar);
    }

    public static void F1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        am.D3(3.5f, view, null);
        if (z && (view instanceof r18)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            r18 r18Var = (r18) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = r18Var.getAttachedEditText();
            a00 a00Var = new a00(attachedEditText, atomicReference, false, (byte) 5);
            r18Var.a(1.0f);
            tb5 tb5Var = new tb5(r18Var, view, attachedEditText, a00Var, (byte) 15);
            atomicReference.set(tb5Var);
            view.postDelayed(tb5Var, 2000L);
            view.setTag(R.id.timeout_callback, tb5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(a00Var);
            }
        }
    }

    public static void I1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(ah4.y(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(ah4.y(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(ah4.y(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                I1((Bundle) obj, editor, str2);
            }
        }
    }

    public static void n1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void o1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(jwb.f0(i, 1, -1));
            } else if (i != i2) {
                jwb.H1(background, i, true);
            }
        }
    }

    public static String q1(Exception exc) {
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

    public static Bundle y1(int i, boolean z) {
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
            lf4.g(e, true);
            return null;
        }
    }

    public final void A1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = str;
        ceVar.U = str2;
        alertDialog$Builder.j(jh6.M0(2131747489, "OK"), null);
        showDialog(ceVar);
    }

    public final void C1(int i, boolean z) {
        if (this.G != 1 || i != 0) {
            this.Q = i;
            N1(true, z, false);
        } else {
            if (this.S != null || getParentActivity() == null || getParentActivity().isFinishing()) {
                return;
            }
            ce ceVar = new ce(3, null, getParentActivity());
            this.S = ceVar;
            ceVar.j0 = false;
            ceVar.show();
        }
    }

    public final void D1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        li7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        djc.h(this.currentAccount).b();
        li7.s1(this.currentAccount).O();
        djc.h(this.currentAccount).V = this.E;
        djc.h(this.currentAccount).v(tL_auth_authorization.user);
        djc.h(this.currentAccount).u(true);
        zk7 a0 = zk7.a0(this.currentAccount);
        a0.a.b(new yj7(a0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        zk7.a0(this.currentAccount).o1(arrayList, null, true, true);
        li7.s1(this.currentAccount).j4(tL_auth_authorization.user, false, false);
        px2 r = px2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new uw2(r, (byte) 0));
        Utilities.d.b(new xf7(li7.s1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        Utilities.d.b(new eta(hta.b(this.currentAccount), (byte) 3));
        li7.s1(this.currentAccount).a3(true);
        li7.s1(this.currentAccount).p3();
        li7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = o21.a;
            lf4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = y50.b();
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
            lf4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            li7 s1 = li7.s1(this.currentAccount);
            s1.W1.put(0, true);
            s1.X1.put(0, true);
        }
        rx6.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            am.n3(getParentActivity(), false);
        }
        p1();
        if (!(getParentActivity() instanceof LaunchActivity)) {
            if (getParentActivity() instanceof ExternalActionActivity) {
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
                externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
                externalActionActivity.c.Y();
                ActionBarLayout actionBarLayout = externalActionActivity.d;
                if (actionBarLayout != null) {
                    actionBarLayout.Y();
                }
                bva bvaVar = externalActionActivity.e;
                if (bvaVar != null) {
                    bvaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.r0 = true;
            ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new s84((byte) 2, z));
            this.r0 = false;
            finishFragment();
            return;
        }
        if (z && z3) {
            tfc tfcVar = new tfc(6, null);
            tfcVar.J = i3;
            tfcVar.K = true;
            presentFragment(tfcVar, true);
        } else {
            Bundle k = ku2.k("afterSignup", z);
            bp6 bp6Var = new bp6();
            bp6Var.u0(k);
            presentFragment(bp6Var, true);
        }
        ru7.f(this.currentAccount).k(ru7.l0, new Object[0]);
        jh6.D0().V0(this.currentAccount, true);
        sl9.a0(true);
    }

    public final void E1() {
        if (this.R[this.K ? 1 : 0]) {
            if (this.W.getTag() == null) {
                this.b[this.a].h(null);
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131744408, "StopLoadingTitle");
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131744409, "StopLoading");
            alertDialog$Builder.j(jh6.M0(2131742784, "WaitMore"), null);
            alertDialog$Builder.g(jh6.M0(2131744417, "Stop"), new gk6(this, (byte) 0));
            showDialog(ceVar);
        }
    }

    public final void G1() {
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
            hva hvaVar = this.b[i2];
            if (hvaVar instanceof mn6) {
                int i3 = mn6.i0;
                ((mn6) hvaVar).s();
            }
        }
    }

    public final void H1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.s0 = new ty5(this, str, auth_sentcode, (byte) 22);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        r1(bundle, auth_sentcode, true);
    }

    public final void J1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (this.t0) {
            z1(false, true);
            this.t0 = false;
            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
            tL_auth_resendCode.phone_number = bundle.getString("phoneFormated");
            tL_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
            tL_auth_resendCode.flags |= 1;
            tL_auth_resendCode.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new xy3(this, bundle, (byte) 19), 10);
        }
    }

    public final void K1(boolean z, boolean z2) {
        if (this.b0 == z && z2) {
            return;
        }
        this.b0 = z;
        byte b = 0;
        if (am.D1()) {
            z = false;
        }
        if (z) {
            am.w1(this.fragmentView);
            am.Z2(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(r63.f);
            this.d.addUpdateListener(new fk6(this, b));
            this.d.addListener(new ok6(this, b));
            this.d.start();
            return;
        }
        am.C2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(nv3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new fk6(this, b2));
        this.d.addListener(new ok6(this, b2));
        this.d.start();
    }

    public final void L1(int i, boolean z, Bundle bundle, boolean z2) {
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
            M1(false, z);
            N1(false, z, false);
            this.K = false;
            N1(false, z, false);
            if (!z) {
                M1(true, false);
            }
        } else {
            this.K = false;
            M1(false, z);
            N1(false, z, false);
            if (i != 8) {
                this.K = true;
            }
        }
        hva[] hvaVarArr = this.b;
        if (!z) {
            this.V.setVisibility((hvaVarArr[i].b() || this.y) ? 0 : 8);
            hvaVarArr[this.a].setVisibility(8);
            hvaVarArr[this.a].g();
            this.a = i;
            hvaVarArr[i].m(bundle, false);
            hvaVarArr[i].setVisibility(0);
            setParentActivityTitle(hvaVarArr[i].getHeaderName());
            hvaVarArr[i].j();
            K1(hvaVarArr[i].a(), false);
            return;
        }
        hva hvaVar = hvaVarArr[this.a];
        hva hvaVar2 = hvaVarArr[i];
        this.a = i;
        this.V.setVisibility((hvaVar2.b() || this.y) ? 0 : 8);
        hvaVar2.m(bundle, false);
        setParentActivityTitle(hvaVar2.getHeaderName());
        hvaVar2.j();
        Point point = am.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        hvaVar2.setX(i2);
        hvaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new mx(this, z3, hvaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(hvaVar, (Property<hva, Float>) property, i3), ObjectAnimator.ofFloat(hvaVar2, (Property<hva, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        K1(hvaVar2.a(), true);
    }

    public final void M1(boolean z, boolean z2) {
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
            int i = ru7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = am.F;
                i = ru7.d3;
            } else {
                timeInterpolator = am.G;
            }
            animatorSetArr[this.K ? 1 : 0].setDuration(i);
            animatorSetArr[this.K ? 1 : 0].setInterpolator(timeInterpolator);
            animatorSetArr[this.K ? 1 : 0].start();
        }
    }

    public final void N1(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.l0;
        if (z2 && zArr[this.K ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            am.f3(new jk6(this, z, z2, z3));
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
                    am.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.K ? 1 : 0] = false;
                    return;
                } else if (z) {
                    jk6 jk6Var = new jk6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = jk6Var;
                    am.g3(jk6Var, 2000L);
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
            ofFloat.addListener(new ri4((byte) 12, this, z));
            ofFloat.addUpdateListener(new fk6(this, (byte) 2));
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

    public final boolean O1(View view) {
        if (t1()) {
            return true;
        }
        return am.H3(view);
    }

    public final void P1(boolean z, boolean z2) {
        if (z == this.A0) {
            return;
        }
        ek6 ek6Var = this.B0;
        if (ek6Var != null) {
            am.r(ek6Var);
            this.B0 = null;
        }
        this.A0 = z;
        this.X.clearAnimation();
        ImageView imageView = this.X;
        if (z2) {
            imageView.setVisibility(0);
            this.X.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new cjc((byte) 26, this, z)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            this.X.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    public final void Q1(String str, String str2, String str3) {
        if (this.W.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = jh6.M0(2131745752, "ResetMyAccountWarningText");
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = M0;
        ceVar.S = jh6.M0(2131745754, "ResetMyAccountWarning");
        alertDialog$Builder.j(jh6.M0(2131745753, "ResetMyAccountWarningReset"), new lu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
        showDialog(ceVar);
    }

    public final void R1() {
        this.fragmentView.setBackgroundColor(jwb.x0(null, jwb.d6, false));
        ImageView imageView = this.V;
        int i = jwb.G6;
        int x0 = jwb.x0(null, i, false);
        n1(imageView, x0, this.v0, PorterDuff.Mode.SRC_ATOP);
        this.v0 = x0;
        ImageView imageView2 = this.V;
        int i2 = jwb.i6;
        int x02 = jwb.x0(null, i2, false);
        o1(imageView2, x02, this.w0);
        this.w0 = x02;
        int x03 = jwb.x0(null, i, false);
        if (x03 != this.x0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(x03, PorterDuff.Mode.SRC_IN));
            this.x0 = x03;
        }
        ImageView imageView3 = this.X;
        int x04 = jwb.x0(null, i2, false);
        o1(imageView3, x04, this.y0);
        this.y0 = x04;
        RadialProgressView radialProgressView = this.W;
        int i3 = jwb.P9;
        radialProgressView.setProgressColor(jwb.x0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(jwb.x0(null, jwb.O9, false));
        this.N.setBackgroundColor(jwb.x0(null, i3, false));
        for (hva hvaVar : this.b) {
            hvaVar.updateColors();
        }
        r73 r73Var = this.c;
        p73 p73Var = r73Var.a;
        int x05 = jwb.x0(null, jwb.G6, false);
        if (x05 != r73Var.s || p73Var.getColorFilter() == null) {
            r73Var.s = x05;
            p73Var.setColorFilter(x05, PorterDuff.Mode.SRC_ATOP);
        }
        int x06 = jwb.x0(null, jwb.i6, false);
        int o = vo2.o(x06, 30);
        boolean z = x06 != r73Var.w;
        r73Var.w = x06;
        int i4 = 0;
        while (true) {
            View[] viewArr = r73Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    r73.a(i4, view);
                } else if (z) {
                    jwb.H1(view.getBackground(), x06, false);
                    jwb.H1(view.getBackground(), o, true);
                }
                if (view instanceof q73) {
                    ((q73) view).updateColors();
                }
            }
            i4++;
        }
        bn6 bn6Var = this.c0;
        if (bn6Var != null) {
            int i5 = bn6.G;
            bn6Var.b();
        }
    }

    public final void S1(boolean z, boolean z2) {
        if (this.Y != null) {
            int connectionState = getConnectionsManager().getConnectionState();
            if (this.z0 != connectionState || z2) {
                this.z0 = connectionState;
                SharedPreferences sharedPreferences = a.b.getSharedPreferences("mainconfig", 0);
                byte b = 1;
                boolean z3 = sharedPreferences.getBoolean("proxy_enabled", false) && !TextUtils.isEmpty(sharedPreferences.getString("proxy_ip", ""));
                int i = this.z0;
                boolean z4 = i == 3 || i == 5;
                boolean z5 = i == 1 || i == 2 || i == 4;
                if (z3) {
                    this.Y.b(true, z4, z);
                    P1(true, z);
                    return;
                }
                if ((!getMessagesController().n3 || uma.u1.isEmpty()) && !z5) {
                    P1(false, z);
                    return;
                }
                this.Y.b(true, z4, z);
                if (this.A0) {
                    return;
                }
                ek6 ek6Var = this.B0;
                if (ek6Var != null) {
                    am.r(ek6Var);
                }
                this.A0 = true;
                ek6 ek6Var2 = new ek6(this, b);
                this.B0 = ek6Var2;
                am.g3(ek6Var2, 5000L);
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
                    lf4.g(e, true);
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
                    lf4.g(e2, true);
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
        hva[] hvaVarArr;
        int i;
        hva[] hvaVarArr2;
        ty5 ty5Var;
        int i2;
        View view = this.q0;
        if (view != null) {
            this.fragmentView = view;
            this.q0 = null;
            return view;
        }
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        byte b2 = 5;
        this.actionBar.setActionBarMenuOnItemClick(new px5(this, b2));
        this.K = false;
        boolean[] zArr = this.R;
        final byte b3 = 1;
        zArr[0] = true;
        zArr[1] = false;
        ha1 ha1Var = new ha1(b2, context, this);
        this.T = ha1Var;
        ha1Var.setDelegate(new gx0(this, b3));
        this.fragmentView = this.T;
        id idVar = new id(this, context, (byte) 4);
        idVar.setFillViewport(true);
        this.T.addView(idVar, b1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z = linearLayout;
        linearLayout.setOrientation(1);
        idVar.addView(this.Z, b1f.x(-1, -2, 51));
        Space space = new Space(context);
        this.p0 = space;
        space.setMinimumHeight(am.R1() ? 0 : am.m);
        this.Z.addView(this.p0);
        u76 u76Var = new u76(b3, context, this);
        this.a0 = u76Var;
        this.Z.addView(u76Var, b1f.l(1.0f, -1, 0));
        r73 r73Var = new r73(context);
        this.c = r73Var;
        r73Var.setViewToFindFocus(this.a0);
        this.Z.addView(this.c, b1f.o(-1, ru7.G3));
        mn6 mn6Var = new mn6(this, context);
        hva[] hvaVarArr3 = this.b;
        hvaVarArr3[0] = mn6Var;
        hvaVarArr3[1] = new qm6(this, context, 1);
        final byte b4 = 2;
        hvaVarArr3[2] = new qm6(this, context, 2);
        hvaVarArr3[3] = new qm6(this, context, 3);
        hvaVarArr3[4] = new qm6(this, context, 4);
        hvaVarArr3[5] = new zl6(this, context);
        byte b5 = 6;
        hvaVarArr3[6] = new hl6(this, context);
        hvaVarArr3[7] = new sl6(this, context);
        hvaVarArr3[8] = new am6(this, context);
        hvaVarArr3[9] = new el6(this, context, 0);
        hvaVarArr3[10] = new el6(this, context, 1);
        hvaVarArr3[11] = new qm6(this, context, 11);
        hvaVarArr3[12] = new cm6(this, context);
        hvaVarArr3[13] = new zk6(this, context, true);
        hvaVarArr3[14] = new zk6(this, context, false);
        hvaVarArr3[15] = new qm6(this, context, 15);
        hvaVarArr3[16] = new ol6(this, context, 16);
        hvaVarArr3[17] = new ol6(this, context, 17);
        int i3 = 18;
        hvaVarArr3[18] = new wm6(this, context);
        int i4 = 0;
        while (i4 < hvaVarArr3.length) {
            hvaVarArr3[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.a0.addView(hvaVarArr3[i4], b1f.d(-1, -1.0f, 17, am.R1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, am.R1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle y1 = this.G == 0 ? y1(this.currentAccount, this.y) : null;
        if (y1 != null && ((i2 = y1.getInt("currentViewNum", 0)) < 0 || i2 >= hvaVarArr3.length)) {
            y1 = null;
        }
        if (y1 != null) {
            this.a = y1.getInt("currentViewNum", 0);
            this.E = y1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                hvaVarArr = hvaVarArr3;
                if (i5 != 6) {
                    if (i5 == 7 && ((sl6) hvaVarArr[7]).h == null) {
                        this.a = 0;
                        p1();
                        y1 = null;
                    }
                    gt4 gt4Var = new gt4(this.resourceProvider, context, false);
                    this.O = gt4Var;
                    gt4Var.e(zArr[0], false);
                    this.P = new op9(this.O);
                    this.T.addView(this.O, b1f.d(56, 56.0f, (!jh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.O.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                        public final /* synthetic */ nn6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b;
                            nn6 nn6Var = this.b;
                            switch (b6) {
                                case 0:
                                    nn6Var.E1();
                                    break;
                                case 1:
                                    if (nn6Var.onBackPressed(true)) {
                                        nn6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    kj3 kj3Var = nn6Var.h0;
                                    if (kj3Var != null) {
                                        kj3Var.run();
                                    }
                                    nn6Var.finishFragment();
                                    break;
                                default:
                                    nn6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((zxa) this.P.c).b(new p20(this, b5));
                    ImageView imageView = new ImageView(context);
                    this.V = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.V.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                        public final /* synthetic */ nn6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b3;
                            nn6 nn6Var = this.b;
                            switch (b6) {
                                case 0:
                                    nn6Var.E1();
                                    break;
                                case 1:
                                    if (nn6Var.onBackPressed(true)) {
                                        nn6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    kj3 kj3Var = nn6Var.h0;
                                    if (kj3Var != null) {
                                        kj3Var.run();
                                    }
                                    nn6Var.finishFragment();
                                    break;
                                default:
                                    nn6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.V.setContentDescription(jh6.M0(2131754874, null));
                    int M = am.M(4.0f);
                    this.V.setPadding(M, M, M, M);
                    this.T.addView(this.V, b1f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.h0 != null) {
                        TextView textView = new TextView(context);
                        this.i0 = textView;
                        textView.setGravity(19);
                        this.i0.setTextSize(1, 15.0f);
                        this.i0.setLineSpacing(am.M(2.0f), 1.0f);
                        this.i0.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                        this.i0.setText(jh6.M0(2131742294, null));
                        hxb.X(this.i0, jwb.q6, null);
                        this.T.addView(this.i0, b1f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                            public final /* synthetic */ nn6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b6 = b4;
                                nn6 nn6Var = this.b;
                                switch (b6) {
                                    case 0:
                                        nn6Var.E1();
                                        break;
                                    case 1:
                                        if (nn6Var.onBackPressed(true)) {
                                            nn6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        kj3 kj3Var = nn6Var.h0;
                                        if (kj3Var != null) {
                                            kj3Var.run();
                                        }
                                        nn6Var.finishFragment();
                                        break;
                                    default:
                                        nn6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.X = imageView2;
                    d59 d59Var = new d59(context);
                    this.Y = d59Var;
                    imageView2.setImageDrawable(d59Var);
                    final byte b6 = 3;
                    this.X.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                        public final /* synthetic */ nn6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b6;
                            nn6 nn6Var = this.b;
                            switch (b62) {
                                case 0:
                                    nn6Var.E1();
                                    break;
                                case 1:
                                    if (nn6Var.onBackPressed(true)) {
                                        nn6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    kj3 kj3Var = nn6Var.h0;
                                    if (kj3Var != null) {
                                        kj3Var.run();
                                    }
                                    nn6Var.finishFragment();
                                    break;
                                default:
                                    nn6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.X.setAlpha(0.0f);
                    this.X.setVisibility(8);
                    this.T.addView(this.X, b1f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    S1(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.W = radialProgressView;
                    radialProgressView.setSize(am.M(20.0f));
                    this.W.setAlpha(0.0f);
                    this.W.setScaleX(0.1f);
                    this.W.setScaleY(0.1f);
                    this.T.addView(this.W, b1f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    cbc cbcVar = new cbc(context);
                    this.N = cbcVar;
                    cbcVar.setTransformType(0);
                    this.N.setProgress(1.0f);
                    this.N.setDrawBackground(false);
                    this.O.setContentDescription(jh6.M0(2131751313, null));
                    this.O.addView(this.N, b1f.e(56, 56, 17));
                    this.O.a(this.N);
                    if (y1 != null) {
                    }
                    i = 0;
                    hvaVarArr2 = hvaVarArr;
                    while (i < hvaVarArr2.length) {
                    }
                    this.f = false;
                    R1();
                    if (this.G == 1) {
                    }
                    ty5Var = this.s0;
                    if (ty5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((hl6) hvaVarArr[6]).n == null) {
                    this.a = 0;
                    p1();
                    y1 = null;
                }
                gt4 gt4Var2 = new gt4(this.resourceProvider, context, false);
                this.O = gt4Var2;
                gt4Var2.e(zArr[0], false);
                this.P = new op9(this.O);
                this.T.addView(this.O, b1f.d(56, 56.0f, (!jh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                    public final /* synthetic */ nn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b;
                        nn6 nn6Var = this.b;
                        switch (b62) {
                            case 0:
                                nn6Var.E1();
                                break;
                            case 1:
                                if (nn6Var.onBackPressed(true)) {
                                    nn6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                kj3 kj3Var = nn6Var.h0;
                                if (kj3Var != null) {
                                    kj3Var.run();
                                }
                                nn6Var.finishFragment();
                                break;
                            default:
                                nn6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((zxa) this.P.c).b(new p20(this, b5));
                ImageView imageView3 = new ImageView(context);
                this.V = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                    public final /* synthetic */ nn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b3;
                        nn6 nn6Var = this.b;
                        switch (b62) {
                            case 0:
                                nn6Var.E1();
                                break;
                            case 1:
                                if (nn6Var.onBackPressed(true)) {
                                    nn6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                kj3 kj3Var = nn6Var.h0;
                                if (kj3Var != null) {
                                    kj3Var.run();
                                }
                                nn6Var.finishFragment();
                                break;
                            default:
                                nn6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(jh6.M0(2131754874, null));
                int M2 = am.M(4.0f);
                this.V.setPadding(M2, M2, M2, M2);
                this.T.addView(this.V, b1f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.h0 != null && !this.j0 && this.k0) {
                    TextView textView2 = new TextView(context);
                    this.i0 = textView2;
                    textView2.setGravity(19);
                    this.i0.setTextSize(1, 15.0f);
                    this.i0.setLineSpacing(am.M(2.0f), 1.0f);
                    this.i0.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
                    this.i0.setText(jh6.M0(2131742294, null));
                    hxb.X(this.i0, jwb.q6, null);
                    this.T.addView(this.i0, b1f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                        public final /* synthetic */ nn6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b4;
                            nn6 nn6Var = this.b;
                            switch (b62) {
                                case 0:
                                    nn6Var.E1();
                                    break;
                                case 1:
                                    if (nn6Var.onBackPressed(true)) {
                                        nn6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    kj3 kj3Var = nn6Var.h0;
                                    if (kj3Var != null) {
                                        kj3Var.run();
                                    }
                                    nn6Var.finishFragment();
                                    break;
                                default:
                                    nn6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.X = imageView22;
                d59 d59Var2 = new d59(context);
                this.Y = d59Var2;
                imageView22.setImageDrawable(d59Var2);
                final byte b62 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                    public final /* synthetic */ nn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b62;
                        nn6 nn6Var = this.b;
                        switch (b622) {
                            case 0:
                                nn6Var.E1();
                                break;
                            case 1:
                                if (nn6Var.onBackPressed(true)) {
                                    nn6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                kj3 kj3Var = nn6Var.h0;
                                if (kj3Var != null) {
                                    kj3Var.run();
                                }
                                nn6Var.finishFragment();
                                break;
                            default:
                                nn6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, b1f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                S1(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.W = radialProgressView2;
                radialProgressView2.setSize(am.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, b1f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                cbc cbcVar2 = new cbc(context);
                this.N = cbcVar2;
                cbcVar2.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(jh6.M0(2131751313, null));
                this.O.addView(this.N, b1f.e(56, 56, 17));
                this.O.a(this.N);
                if (y1 != null) {
                    this.f = true;
                }
                i = 0;
                hvaVarArr2 = hvaVarArr;
                while (i < hvaVarArr2.length) {
                    hva hvaVar = hvaVarArr2[i];
                    if (y1 != null) {
                        if (i < 1 || i > 4) {
                            hvaVar.k(y1);
                        } else if (i == this.a) {
                            hvaVar.k(y1);
                        }
                    }
                    if (this.a == i) {
                        this.V.setVisibility((hvaVar.b() || this.y || this.G == 2) ? 0 : 8);
                        hvaVar.setVisibility(0);
                        hvaVar.j();
                        K1(hvaVar.a(), false);
                        this.K = false;
                        M1(i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.K = true;
                        }
                    } else if (hvaVar.getVisibility() != 8) {
                        hvaVar.setVisibility(8);
                        hvaVar.g();
                    }
                    i++;
                }
                this.f = false;
                R1();
                if (this.G == 1) {
                    r1(this.I, this.J, false);
                }
                ty5Var = this.s0;
                if (ty5Var != null) {
                    this.s0 = null;
                    ty5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = y1.getInt("open");
            if (i6 != 0) {
                hvaVarArr = hvaVarArr3;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    p1();
                    y1 = null;
                }
                gt4 gt4Var22 = new gt4(this.resourceProvider, context, false);
                this.O = gt4Var22;
                gt4Var22.e(zArr[0], false);
                this.P = new op9(this.O);
                this.T.addView(this.O, b1f.d(56, 56.0f, (!jh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                    public final /* synthetic */ nn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b;
                        nn6 nn6Var = this.b;
                        switch (b622) {
                            case 0:
                                nn6Var.E1();
                                break;
                            case 1:
                                if (nn6Var.onBackPressed(true)) {
                                    nn6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                kj3 kj3Var = nn6Var.h0;
                                if (kj3Var != null) {
                                    kj3Var.run();
                                }
                                nn6Var.finishFragment();
                                break;
                            default:
                                nn6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((zxa) this.P.c).b(new p20(this, b5));
                ImageView imageView32 = new ImageView(context);
                this.V = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                    public final /* synthetic */ nn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b3;
                        nn6 nn6Var = this.b;
                        switch (b622) {
                            case 0:
                                nn6Var.E1();
                                break;
                            case 1:
                                if (nn6Var.onBackPressed(true)) {
                                    nn6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                kj3 kj3Var = nn6Var.h0;
                                if (kj3Var != null) {
                                    kj3Var.run();
                                }
                                nn6Var.finishFragment();
                                break;
                            default:
                                nn6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(jh6.M0(2131754874, null));
                int M22 = am.M(4.0f);
                this.V.setPadding(M22, M22, M22, M22);
                this.T.addView(this.V, b1f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.h0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.X = imageView222;
                d59 d59Var22 = new d59(context);
                this.Y = d59Var22;
                imageView222.setImageDrawable(d59Var22);
                final byte b622 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
                    public final /* synthetic */ nn6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b6222 = b622;
                        nn6 nn6Var = this.b;
                        switch (b6222) {
                            case 0:
                                nn6Var.E1();
                                break;
                            case 1:
                                if (nn6Var.onBackPressed(true)) {
                                    nn6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                kj3 kj3Var = nn6Var.h0;
                                if (kj3Var != null) {
                                    kj3Var.run();
                                }
                                nn6Var.finishFragment();
                                break;
                            default:
                                nn6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, b1f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                S1(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.W = radialProgressView22;
                radialProgressView22.setSize(am.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, b1f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                cbc cbcVar22 = new cbc(context);
                this.N = cbcVar22;
                cbcVar22.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(jh6.M0(2131751313, null));
                this.O.addView(this.N, b1f.e(56, 56, 17));
                this.O.a(this.N);
                if (y1 != null) {
                }
                i = 0;
                hvaVarArr2 = hvaVarArr;
                while (i < hvaVarArr2.length) {
                }
                this.f = false;
                R1();
                if (this.G == 1) {
                }
                ty5Var = this.s0;
                if (ty5Var != null) {
                }
                return this.fragmentView;
            }
        }
        hvaVarArr = hvaVarArr3;
        gt4 gt4Var222 = new gt4(this.resourceProvider, context, false);
        this.O = gt4Var222;
        gt4Var222.e(zArr[0], false);
        this.P = new op9(this.O);
        this.T.addView(this.O, b1f.d(56, 56.0f, (!jh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
            public final /* synthetic */ nn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b;
                nn6 nn6Var = this.b;
                switch (b6222) {
                    case 0:
                        nn6Var.E1();
                        break;
                    case 1:
                        if (nn6Var.onBackPressed(true)) {
                            nn6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        kj3 kj3Var = nn6Var.h0;
                        if (kj3Var != null) {
                            kj3Var.run();
                        }
                        nn6Var.finishFragment();
                        break;
                    default:
                        nn6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((zxa) this.P.c).b(new p20(this, b5));
        ImageView imageView322 = new ImageView(context);
        this.V = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.V.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
            public final /* synthetic */ nn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b3;
                nn6 nn6Var = this.b;
                switch (b6222) {
                    case 0:
                        nn6Var.E1();
                        break;
                    case 1:
                        if (nn6Var.onBackPressed(true)) {
                            nn6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        kj3 kj3Var = nn6Var.h0;
                        if (kj3Var != null) {
                            kj3Var.run();
                        }
                        nn6Var.finishFragment();
                        break;
                    default:
                        nn6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.V.setContentDescription(jh6.M0(2131754874, null));
        int M222 = am.M(4.0f);
        this.V.setPadding(M222, M222, M222, M222);
        this.T.addView(this.V, b1f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.h0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.X = imageView2222;
        d59 d59Var222 = new d59(context);
        this.Y = d59Var222;
        imageView2222.setImageDrawable(d59Var222);
        final byte b6222 = 3;
        this.X.setOnClickListener(new View.OnClickListener(this) { // from class: mk6
            public final /* synthetic */ nn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62222 = b6222;
                nn6 nn6Var = this.b;
                switch (b62222) {
                    case 0:
                        nn6Var.E1();
                        break;
                    case 1:
                        if (nn6Var.onBackPressed(true)) {
                            nn6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        kj3 kj3Var = nn6Var.h0;
                        if (kj3Var != null) {
                            kj3Var.run();
                        }
                        nn6Var.finishFragment();
                        break;
                    default:
                        nn6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.X.setAlpha(0.0f);
        this.X.setVisibility(8);
        this.T.addView(this.X, b1f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        S1(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.W = radialProgressView222;
        radialProgressView222.setSize(am.M(20.0f));
        this.W.setAlpha(0.0f);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.T.addView(this.W, b1f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        cbc cbcVar222 = new cbc(context);
        this.N = cbcVar222;
        cbcVar222.setTransformType(0);
        this.N.setProgress(1.0f);
        this.N.setDrawBackground(false);
        this.O.setContentDescription(jh6.M0(2131751313, null));
        this.O.addView(this.N, b1f.e(56, 56, 17));
        this.O.a(this.N);
        if (y1 != null) {
        }
        i = 0;
        hvaVarArr2 = hvaVarArr;
        while (i < hvaVarArr2.length) {
        }
        this.f = false;
        R1();
        if (this.G == 1) {
        }
        ty5Var = this.s0;
        if (ty5Var != null) {
        }
        return this.fragmentView;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.V1) {
            S1(true, false);
            return;
        }
        if (i == ru7.u1 && this.k0) {
            li7 messagesController = getMessagesController();
            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL") || messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return f8f.a(new b20(this, (byte) 9), jwb.G6, jwb.D6, jwb.H6, jwb.i6, jwb.P9, jwb.O9, jwb.k6, jwb.l6, jwb.I6, jwb.q7, jwb.y6, jwb.i7, jwb.q6, jwb.Li, jwb.Q9, jwb.p7, jwb.J6, jwb.Y6, jwb.W6, jwb.X6, jwb.h5, jwb.q5, jwb.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(jwb.x0(null, jwb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.k0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        zl6 zl6Var = (zl6) this.b[5];
        if (zl6Var != null) {
            zl6Var.N.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.k0 || this.a != 12) {
            int i = this.a;
            hva[] hvaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (hva hvaVar : hvaVarArr) {
                        if (hvaVar != null) {
                            hvaVar.f();
                        }
                    }
                    p1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    hvaVarArr[i].c(true);
                    L1(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    hvaVarArr[i].c(true);
                    L1(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && hvaVarArr[i].c(false)) {
                    L1(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((zl6) hvaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    hvaVarArr[i].c(true);
                    L1(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    hvaVarArr[i].c(true);
                    L1(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    hvaVarArr[i].c(true);
                    L1(12, true, null, true);
                    return false;
                }
            } else if (z && hvaVarArr[i].c(true)) {
                L1(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        K1(this.b[this.a].a(), false);
        bn6 bn6Var = this.c0;
        if (bn6Var != null) {
            int i = bn6.G;
            bn6Var.a();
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
            am.g3(new ek6(this, b), 200L);
            this.f0++;
            try {
                getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
            } catch (Exception unused2) {
                G1();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, ru7.V1);
        getNotificationCenter().b(this, ru7.u1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            hva[] hvaVarArr = this.b;
            if (i >= hvaVarArr.length) {
                break;
            }
            hva hvaVar = hvaVarArr[i];
            if (hvaVar != null) {
                hvaVar.f();
            }
            i++;
        }
        ce ceVar = this.S;
        if (ceVar != null) {
            ceVar.dismiss();
            this.S = null;
        }
        for (Runnable runnable : this.m0) {
            if (runnable != null) {
                am.r(runnable);
            }
        }
        getNotificationCenter().n(this, ru7.V1);
        getNotificationCenter().n(this, ru7.u1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        am.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            G1();
            return;
        }
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        byte b = 0;
        boolean z = iArr[0] == 0;
        hva[] hvaVarArr = this.b;
        if (i == 6) {
            this.w = false;
            int i2 = this.a;
            if (i2 == 0) {
                hva hvaVar = hvaVarArr[i2];
                ((mn6) hvaVar).O = true;
                hvaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i3 = this.a;
            if (i3 == 0) {
                ((mn6) hvaVarArr[i3]).p();
            }
            G1();
            return;
        }
        if (i == 20) {
            if (z) {
                ((zl6) hvaVarArr[5]).N.l();
            }
        } else if (i == 151 && z) {
            zl6 zl6Var = (zl6) hvaVarArr[5];
            zl6Var.post(new nk6(zl6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        hva hvaVar;
        int i;
        hva[] hvaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        am.Y2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                hva hvaVar2 = hvaVarArr[i2];
                if ((hvaVar2 instanceof qm6) && (i = ((qm6) hvaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    hvaVarArr[this.a].c(true);
                    L1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (hvaVar = hvaVarArr[i3]) != null) {
            hvaVar.j();
        }
        if (t1()) {
            am.w1(this.fragmentView);
            am.Z2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= hvaVarArr.length) {
            return;
        }
        hvaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.V == null || this.Y == null || this.X == null || this.W == null || this.O == null || this.N == null || this.c == null) {
                return;
            }
            for (hva hvaVar : this.b) {
                if (hvaVar == null) {
                    return;
                }
            }
            R1();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final void p1() {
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

    public final void r1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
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
            L1(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        byte b2 = 3;
        final byte b3 = 0;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.t0) {
            if (!b.b.hasServices()) {
                lf4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                J1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
            C1(0, true);
            this.t0 = true;
            String string = bundle.getString("phoneFormated");
            if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                lf4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new hk6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: ik6
                    public final /* synthetic */ nn6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b4 = b3;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        nn6 nn6Var = this.b;
                        switch (b4) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + nn6.q1(exc);
                                lf4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                nn6Var.J1(bundle2, auth_sentcode2, str2);
                                break;
                            default:
                                lf4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + nn6.q1(exc);
                                lf4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                nn6Var.J1(bundle2, auth_sentcode2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            zd4 zd4Var = new zd4(a.b, g0a.a, null, new rrf((byte) 13));
            byte[] bArr = auth_sentcode.type.nonce;
            String str2 = o21.f;
            mfd mfdVar = zd4Var.i;
            fee feeVar = new fee(mfdVar, bArr, str2);
            mfdVar.b.d(0, feeVar);
            spd.a(feeVar, new r6d(new h0a(), b2)).addOnSuccessListener(new hk6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: ik6
                public final /* synthetic */ nn6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b4 = b;
                    TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                    Bundle bundle2 = bundle;
                    nn6 nn6Var = this.b;
                    switch (b4) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + nn6.q1(exc);
                            lf4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            nn6Var.J1(bundle2, auth_sentcode2, str22);
                            break;
                        default:
                            lf4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + nn6.q1(exc);
                            lf4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            nn6Var.J1(bundle2, auth_sentcode2, str3);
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
            L1(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = o21.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", auth_sentcode.type.length);
            L1(4, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            L1(3, z, bundle, false);
            return;
        }
        if ((auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) || (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            L1(2, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", auth_sentcode.type.url);
            bundle.putInt("length", auth_sentcode.type.length);
            L1(15, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putString("prefix", auth_sentcode.type.prefix);
            L1(11, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            L1(12, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
            bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
            L1(14, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
            String str3 = auth_sentcodetype2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            L1(16, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
            String str4 = auth_sentcodetype2.beginning;
            if (str4 != null) {
                bundle.putString("beginning", str4);
            }
            L1(17, z, bundle, false);
        }
    }

    public final HashSet s1() {
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            lf4.g(e, true);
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
            lf4.g(e2, true);
        }
        return hashSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.E ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                hva hvaVar = this.b[i];
                if (hvaVar != null) {
                    hvaVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            sb.append(this.y ? "_" + this.currentAccount : "");
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            I1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    public final boolean t1() {
        return this.b[this.a].a() && !am.D1();
    }

    public final /* synthetic */ void u1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            lf4.b("Resend firebase sms because integrity token = null");
            J1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new kk6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void v1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, h0a h0aVar) {
        iid iidVar = ((wkf) ((wl9) h0aVar.a)).b;
        String str2 = iidVar == null ? null : iidVar.a;
        if (str2 == null) {
            lf4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            J1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.safety_net_token = str2;
        tL_auth_requestFirebaseSms.flags |= 1;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            lf4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            J1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            boolean optBoolean = jSONObject.optBoolean("basicIntegrity");
            boolean optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
            try {
                if (!optBoolean) {
                    if (optBoolean2) {
                        lf4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        J1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    } else {
                        lf4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        J1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    }
                }
                if (optBoolean2) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new kk6((byte) 0, this, bundle, auth_sentcode, z), 10);
                } else {
                    if (optBoolean2) {
                        return;
                    }
                    lf4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                    J1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                }
            } catch (JSONException e) {
                e = e;
                lf4.g(e, true);
                lf4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                J1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public final void w1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        z1(false, true);
        if (tL_error == null) {
            if (str == null || str2 == null || str3 == null) {
                L1(0, true, null, true);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("phoneFormated", str);
            bundle.putString("phoneHash", str2);
            bundle.putString("code", str3);
            L1(5, true, bundle, false);
            return;
        }
        if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            A1(jh6.M0(2131745726, null), jh6.M0(2131745770, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            A1(jh6.M0(2131745726, null), tL_error.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        L1(8, true, bundle2, false);
    }

    public final void x1(String str, String str2, String str3) {
        C1(0, true);
        TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
        deleteaccount.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deleteaccount, new jv0(this, str, str2, str3), 10);
    }

    public final void z1(boolean z, boolean z2) {
        ce ceVar;
        if (this.Q != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Q, true);
            }
            this.Q = 0;
        }
        if (this.G == 1 && (ceVar = this.S) != null) {
            ceVar.dismiss();
            this.S = null;
        }
        N1(false, z2, false);
    }

    public nn6() {
        super(null);
        this.b = new hva[19];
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
