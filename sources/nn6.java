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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nn6 extends e implements zu7 {
    public static final short C0;
    public boolean A0;
    public fk6 B0;
    public boolean E;
    public boolean F;
    public byte G;
    public String H;
    public Bundle I;
    public TLRPC.TL_auth_sentCode J;
    public boolean K;
    public final AnimatorSet[] L;
    public AnimatorSet M;
    public ibc N;
    public it4 O;
    public kv9 P;
    public int Q;
    public final boolean[] R;
    public de S;
    public ha1 T;
    public cn6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public n59 Y;
    public LinearLayout Z;
    public int a;
    public i46 a0;
    public final nva[] b;
    public boolean b0;
    public t73 c;
    public bn6 c0;
    public ValueAnimator d;
    public boolean d0;
    public boolean e;
    public boolean e0;
    public boolean f;
    public int f0;
    public Runnable g0;
    public Dialog h;
    public lj3 h0;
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
    public ry5 s0;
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
        C0 = bna.o() <= 1 ? (short) 150 : (short) 100;
    }

    public nn6(int i) {
        super(null);
        this.b = new nva[19];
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

    public static void A1(e eVar, String str, xo3 xo3Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = kh6.M0(2131745734, null);
            deVar.U = kh6.M0(2131753710, "BannedPhoneNumber");
        } else if (xo3Var == null || (list = (List) xo3Var.d) == null || list.isEmpty() || ((n03) xo3Var.b) == null) {
            deVar.S = kh6.M0(2131745734, null);
            deVar.U = kh6.M0(2131748917, null);
        } else {
            Iterator it = ((List) xo3Var.d).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (ze8.i(str, false).length() - ((n03) xo3Var.b).c.length() < i) {
                deVar.S = kh6.M0(2131742348, null);
                deVar.U = bm.V2(kh6.a0("ShortNumberInfo", null, 2131745020, ((n03) xo3Var.b).a, (String) xo3Var.c));
            } else {
                deVar.S = kh6.M0(2131745734, null);
                deVar.U = kh6.M0(2131748917, null);
            }
        }
        alertDialog$Builder.h(kh6.M0(2131753047, "BotHelp"), new vh(str, eVar, z));
        alertDialog$Builder.j(kh6.M0(2131747497, "OK"), null);
        eVar.showDialog(deVar);
    }

    public static void E1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bm.D3(3.5f, view, null);
        if (z && (view instanceof c28)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            c28 c28Var = (c28) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = c28Var.getAttachedEditText();
            b00 b00Var = new b00(attachedEditText, atomicReference, false, (byte) 5);
            c28Var.a(1.0f);
            tb5 tb5Var = new tb5(c28Var, view, attachedEditText, b00Var, (byte) 15);
            atomicReference.set(tb5Var);
            view.postDelayed(tb5Var, 2000L);
            view.setTag(R.id.timeout_callback, tb5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(b00Var);
            }
        }
    }

    public static void H1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(bh4.y(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(bh4.y(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(bh4.y(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                H1((Bundle) obj, editor, str2);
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
                imageView.setBackground(nwb.f0(i, 1, -1));
            } else if (i != i2) {
                nwb.H1(background, i, true);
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
            mf4.g(e, true);
            return null;
        }
    }

    public final void B1(int i, boolean z) {
        if (this.G != 1 || i != 0) {
            this.Q = i;
            M1(true, z, false);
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

    public final void C1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        xi7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        njc.h(this.currentAccount).b();
        xi7.s1(this.currentAccount).O();
        njc.h(this.currentAccount).V = this.E;
        njc.h(this.currentAccount).v(tL_auth_authorization.user);
        njc.h(this.currentAccount).u(true);
        ml7 a0 = ml7.a0(this.currentAccount);
        a0.a.b(new lk7(a0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        ml7.a0(this.currentAccount).o1(arrayList, null, true, true);
        xi7.s1(this.currentAccount).j4(tL_auth_authorization.user, false, false);
        sx2 r = sx2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new ww2(r, (byte) 0));
        Utilities.d.b(new kg7(xi7.s1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        Utilities.d.b(new lta(ota.b(this.currentAccount), (byte) 3));
        xi7.s1(this.currentAccount).a3(true);
        xi7.s1(this.currentAccount).p3();
        xi7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = o21.a;
            mf4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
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
            mf4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            xi7 s1 = xi7.s1(this.currentAccount);
            s1.W1.put(0, true);
            s1.X1.put(0, true);
        }
        dy6.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            bm.n3(getParentActivity(), false);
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
                hva hvaVar = externalActionActivity.e;
                if (hvaVar != null) {
                    hvaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.r0 = true;
            ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new t84((byte) 2, z));
            this.r0 = false;
            finishFragment();
            return;
        }
        if (z && z3) {
            fgc fgcVar = new fgc(6, null);
            fgcVar.H = i3;
            fgcVar.I = true;
            presentFragment(fgcVar, true);
        } else {
            Bundle k = lu2.k("afterSignup", z);
            cp6 cp6Var = new cp6();
            cp6Var.t0(k);
            presentFragment(cp6Var, true);
        }
        dv7.f(this.currentAccount).k(dv7.l0, new Object[0]);
        kh6.D0().V0(this.currentAccount, true);
        am9.Z(true);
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
            String M0 = kh6.M0(2131744422, "StopLoadingTitle");
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = kh6.M0(2131744423, "StopLoading");
            alertDialog$Builder.j(kh6.M0(2131742798, "WaitMore"), null);
            alertDialog$Builder.g(kh6.M0(2131744431, "Stop"), new hk6(this, (byte) 0));
            showDialog(deVar);
        }
    }

    public final void F1() {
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
            nva nvaVar = this.b[i2];
            if (nvaVar instanceof mn6) {
                int i3 = mn6.i0;
                ((mn6) nvaVar).s();
            }
        }
    }

    public final void G1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.s0 = new ry5(this, str, auth_sentcode, (byte) 20);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        q1(bundle, auth_sentcode, true);
    }

    public final void I1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (this.t0) {
            y1(false, true);
            this.t0 = false;
            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
            tL_auth_resendCode.phone_number = bundle.getString("phoneFormated");
            tL_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
            tL_auth_resendCode.flags |= 1;
            tL_auth_resendCode.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new zy3(this, bundle, (byte) 19), 10);
        }
    }

    public final void J1(boolean z, boolean z2) {
        if (this.b0 == z && z2) {
            return;
        }
        this.b0 = z;
        byte b = 0;
        if (bm.D1()) {
            z = false;
        }
        if (z) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(t63.f);
            this.d.addUpdateListener(new gk6(this, b));
            this.d.addListener(new pk6(this, b));
            this.d.start();
            return;
        }
        bm.C2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(pv3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new gk6(this, b2));
        this.d.addListener(new pk6(this, b2));
        this.d.start();
    }

    public final void K1(int i, boolean z, Bundle bundle, boolean z2) {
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
            L1(false, z);
            M1(false, z, false);
            this.K = false;
            M1(false, z, false);
            if (!z) {
                L1(true, false);
            }
        } else {
            this.K = false;
            L1(false, z);
            M1(false, z, false);
            if (i != 8) {
                this.K = true;
            }
        }
        nva[] nvaVarArr = this.b;
        if (!z) {
            this.V.setVisibility((nvaVarArr[i].b() || this.y) ? 0 : 8);
            nvaVarArr[this.a].setVisibility(8);
            nvaVarArr[this.a].g();
            this.a = i;
            nvaVarArr[i].m(bundle, false);
            nvaVarArr[i].setVisibility(0);
            setParentActivityTitle(nvaVarArr[i].getHeaderName());
            nvaVarArr[i].j();
            J1(nvaVarArr[i].a(), false);
            return;
        }
        nva nvaVar = nvaVarArr[this.a];
        nva nvaVar2 = nvaVarArr[i];
        this.a = i;
        this.V.setVisibility((nvaVar2.b() || this.y) ? 0 : 8);
        nvaVar2.m(bundle, false);
        setParentActivityTitle(nvaVar2.getHeaderName());
        nvaVar2.j();
        Point point = bm.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        nvaVar2.setX(i2);
        nvaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new nx(this, z3, nvaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(nvaVar, (Property<nva, Float>) property, i3), ObjectAnimator.ofFloat(nvaVar2, (Property<nva, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        J1(nvaVar2.a(), true);
    }

    public final void L1(boolean z, boolean z2) {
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
            int i = dv7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = bm.F;
                i = dv7.d3;
            } else {
                timeInterpolator = bm.G;
            }
            animatorSetArr[this.K ? 1 : 0].setDuration(i);
            animatorSetArr[this.K ? 1 : 0].setInterpolator(timeInterpolator);
            animatorSetArr[this.K ? 1 : 0].start();
        }
    }

    public final void M1(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.l0;
        if (z2 && zArr[this.K ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            bm.f3(new kk6(this, z, z2, z3));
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
                    kk6 kk6Var = new kk6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = kk6Var;
                    bm.g3(kk6Var, 2000L);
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
            ofFloat.addListener(new si4((byte) 12, this, z));
            ofFloat.addUpdateListener(new gk6(this, (byte) 2));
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

    public final boolean N1(View view) {
        if (s1()) {
            return true;
        }
        return bm.H3(view);
    }

    public final void O1(boolean z, boolean z2) {
        if (z == this.A0) {
            return;
        }
        fk6 fk6Var = this.B0;
        if (fk6Var != null) {
            bm.r(fk6Var);
            this.B0 = null;
        }
        this.A0 = z;
        this.X.clearAnimation();
        ImageView imageView = this.X;
        if (z2) {
            imageView.setVisibility(0);
            this.X.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new mjc((byte) 26, this, z)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            this.X.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    public final void P1(String str, String str2, String str3) {
        if (this.W.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131745760, "ResetMyAccountWarningText");
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = kh6.M0(2131745762, "ResetMyAccountWarning");
        alertDialog$Builder.j(kh6.M0(2131745761, "ResetMyAccountWarningReset"), new lu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(kh6.M0(2131752563, "Cancel"), null);
        showDialog(deVar);
    }

    public final void Q1() {
        this.fragmentView.setBackgroundColor(nwb.x0(null, nwb.d6, false));
        ImageView imageView = this.V;
        int i = nwb.G6;
        int x0 = nwb.x0(null, i, false);
        m1(imageView, x0, this.v0, PorterDuff.Mode.SRC_ATOP);
        this.v0 = x0;
        ImageView imageView2 = this.V;
        int i2 = nwb.i6;
        int x02 = nwb.x0(null, i2, false);
        n1(imageView2, x02, this.w0);
        this.w0 = x02;
        int x03 = nwb.x0(null, i, false);
        if (x03 != this.x0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(x03, PorterDuff.Mode.SRC_IN));
            this.x0 = x03;
        }
        ImageView imageView3 = this.X;
        int x04 = nwb.x0(null, i2, false);
        n1(imageView3, x04, this.y0);
        this.y0 = x04;
        RadialProgressView radialProgressView = this.W;
        int i3 = nwb.P9;
        radialProgressView.setProgressColor(nwb.x0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(nwb.x0(null, nwb.O9, false));
        this.N.setBackgroundColor(nwb.x0(null, i3, false));
        for (nva nvaVar : this.b) {
            nvaVar.updateColors();
        }
        t73 t73Var = this.c;
        r73 r73Var = t73Var.a;
        int x05 = nwb.x0(null, nwb.G6, false);
        if (x05 != t73Var.s || r73Var.getColorFilter() == null) {
            t73Var.s = x05;
            r73Var.setColorFilter(x05, PorterDuff.Mode.SRC_ATOP);
        }
        int x06 = nwb.x0(null, nwb.i6, false);
        int o = vo2.o(x06, 30);
        boolean z = x06 != t73Var.w;
        t73Var.w = x06;
        int i4 = 0;
        while (true) {
            View[] viewArr = t73Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    t73.a(i4, view);
                } else if (z) {
                    nwb.H1(view.getBackground(), x06, false);
                    nwb.H1(view.getBackground(), o, true);
                }
                if (view instanceof s73) {
                    ((s73) view).updateColors();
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

    public final void R1(boolean z, boolean z2) {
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
                    O1(true, z);
                    return;
                }
                if ((!getMessagesController().n3 || bna.u1.isEmpty()) && !z5) {
                    O1(false, z);
                    return;
                }
                this.Y.b(true, z4, z);
                if (this.A0) {
                    return;
                }
                fk6 fk6Var = this.B0;
                if (fk6Var != null) {
                    bm.r(fk6Var);
                }
                this.A0 = true;
                fk6 fk6Var2 = new fk6(this, b);
                this.B0 = fk6Var2;
                bm.g3(fk6Var2, 5000L);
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
                    mf4.g(e, true);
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
                    mf4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i;
        View view = this.q0;
        if (view != null) {
            this.fragmentView = view;
            this.q0 = null;
            return view;
        }
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        byte b2 = 5;
        this.actionBar.setActionBarMenuOnItemClick(new rx5(this, b2));
        this.K = false;
        boolean[] zArr = this.R;
        final byte b3 = 1;
        zArr[0] = true;
        zArr[1] = false;
        ha1 ha1Var = new ha1(b2, context, this);
        this.T = ha1Var;
        ha1Var.setDelegate(new gx0(this, b3));
        this.fragmentView = this.T;
        jd jdVar = new jd(this, context, (byte) 4);
        jdVar.setFillViewport(true);
        this.T.addView(jdVar, k1f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z = linearLayout;
        linearLayout.setOrientation(1);
        jdVar.addView(this.Z, k1f.x(-1, -2, 51));
        Space space = new Space(context);
        this.p0 = space;
        space.setMinimumHeight(bm.R1() ? 0 : bm.m);
        this.Z.addView(this.p0);
        i46 i46Var = new i46((byte) 2, context, this);
        this.a0 = i46Var;
        this.Z.addView(i46Var, k1f.l(1.0f, -1, 0));
        t73 t73Var = new t73(context);
        this.c = t73Var;
        t73Var.setViewToFindFocus(this.a0);
        this.Z.addView(this.c, k1f.o(-1, dv7.G3));
        mn6 mn6Var = new mn6(this, context);
        nva[] nvaVarArr = this.b;
        nvaVarArr[0] = mn6Var;
        nvaVarArr[1] = new rm6(this, context, 1);
        nvaVarArr[2] = new rm6(this, context, 2);
        nvaVarArr[3] = new rm6(this, context, 3);
        nvaVarArr[4] = new rm6(this, context, 4);
        nvaVarArr[5] = new am6(this, context);
        byte b4 = 6;
        nvaVarArr[6] = new il6(this, context);
        nvaVarArr[7] = new tl6(this, context);
        nvaVarArr[8] = new bm6(this, context);
        nvaVarArr[9] = new fl6(this, context, 0);
        nvaVarArr[10] = new fl6(this, context, 1);
        nvaVarArr[11] = new rm6(this, context, 11);
        nvaVarArr[12] = new dm6(this, context);
        nvaVarArr[13] = new al6(this, context, true);
        nvaVarArr[14] = new al6(this, context, false);
        nvaVarArr[15] = new rm6(this, context, 15);
        nvaVarArr[16] = new pl6(this, context, 16);
        nvaVarArr[17] = new pl6(this, context, 17);
        int i2 = 18;
        nvaVarArr[18] = new wm6(this, context);
        int i3 = 0;
        while (i3 < nvaVarArr.length) {
            nvaVarArr[i3].setVisibility(i3 == 0 ? 0 : 8);
            this.a0.addView(nvaVarArr[i3], k1f.d(-1, -1.0f, 17, bm.R1() ? 26.0f : 18.0f, i3 != i2 ? 30.0f : 0.0f, bm.R1() ? 26.0f : 18.0f, 0.0f));
            i3++;
            i2 = 18;
        }
        Bundle x1 = this.G == 0 ? x1(this.currentAccount, this.y) : null;
        if (x1 != null && ((i = x1.getInt("currentViewNum", 0)) < 0 || i >= nvaVarArr.length)) {
            x1 = null;
        }
        if (x1 != null) {
            this.a = x1.getInt("currentViewNum", 0);
            this.E = x1.getInt("syncContacts", 1) == 1;
            int i4 = this.a;
            if (i4 >= 1 && i4 <= 4) {
                int i5 = x1.getInt("open");
                if (i5 != 0 && Math.abs((System.currentTimeMillis() / 1000) - i5) >= 86400) {
                    this.a = 0;
                    o1();
                    x1 = null;
                }
            } else if (i4 == 6) {
                if (((il6) nvaVarArr[6]).n == null) {
                    this.a = 0;
                    o1();
                    x1 = null;
                }
            } else if (i4 == 7 && ((tl6) nvaVarArr[7]).h == null) {
                this.a = 0;
                o1();
                x1 = null;
            }
        }
        it4 it4Var = new it4(this.resourceProvider, context, false);
        this.O = it4Var;
        it4Var.e(zArr[0], false);
        this.P = new kv9(this.O);
        this.T.addView(this.O, k1f.d(56, 56.0f, (kh6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: nk6
            public final /* synthetic */ nn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b;
                nn6 nn6Var = this.b;
                switch (b5) {
                    case 0:
                        nn6Var.D1();
                        break;
                    case 1:
                        if (nn6Var.onBackPressed(true)) {
                            nn6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        lj3 lj3Var = nn6Var.h0;
                        if (lj3Var != null) {
                            lj3Var.run();
                        }
                        nn6Var.finishFragment();
                        break;
                    default:
                        nn6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((fya) this.P.c).b(new q20(this, b4));
        ImageView imageView = new ImageView(context);
        this.V = imageView;
        imageView.setImageResource(R.drawable.ic_ab_back);
        this.V.setOnClickListener(new View.OnClickListener(this) { // from class: nk6
            public final /* synthetic */ nn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b5 = b3;
                nn6 nn6Var = this.b;
                switch (b5) {
                    case 0:
                        nn6Var.D1();
                        break;
                    case 1:
                        if (nn6Var.onBackPressed(true)) {
                            nn6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        lj3 lj3Var = nn6Var.h0;
                        if (lj3Var != null) {
                            lj3Var.run();
                        }
                        nn6Var.finishFragment();
                        break;
                    default:
                        nn6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.V.setContentDescription(kh6.M0(2131754874, null));
        int M = bm.M(4.0f);
        this.V.setPadding(M, M, M, M);
        this.T.addView(this.V, k1f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.h0 != null && !this.j0 && this.k0) {
            TextView textView = new TextView(context);
            this.i0 = textView;
            textView.setGravity(19);
            this.i0.setTextSize(1, 15.0f);
            this.i0.setLineSpacing(bm.M(2.0f), 1.0f);
            this.i0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
            this.i0.setText(kh6.M0(2131742308, null));
            lxb.X(this.i0, nwb.q6, null);
            this.T.addView(this.i0, k1f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
            final byte b5 = 2;
            this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: nk6
                public final /* synthetic */ nn6 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b52 = b5;
                    nn6 nn6Var = this.b;
                    switch (b52) {
                        case 0:
                            nn6Var.D1();
                            break;
                        case 1:
                            if (nn6Var.onBackPressed(true)) {
                                nn6Var.finishFragment();
                                break;
                            }
                            break;
                        case 2:
                            lj3 lj3Var = nn6Var.h0;
                            if (lj3Var != null) {
                                lj3Var.run();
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
        n59 n59Var = new n59(context);
        this.Y = n59Var;
        imageView2.setImageDrawable(n59Var);
        final byte b6 = 3;
        this.X.setOnClickListener(new View.OnClickListener(this) { // from class: nk6
            public final /* synthetic */ nn6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b52 = b6;
                nn6 nn6Var = this.b;
                switch (b52) {
                    case 0:
                        nn6Var.D1();
                        break;
                    case 1:
                        if (nn6Var.onBackPressed(true)) {
                            nn6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        lj3 lj3Var = nn6Var.h0;
                        if (lj3Var != null) {
                            lj3Var.run();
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
        this.T.addView(this.X, k1f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        R1(false, true);
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.W = radialProgressView;
        radialProgressView.setSize(bm.M(20.0f));
        this.W.setAlpha(0.0f);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.T.addView(this.W, k1f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        ibc ibcVar = new ibc(context);
        this.N = ibcVar;
        ibcVar.setTransformType(0);
        this.N.setProgress(1.0f);
        this.N.setDrawBackground(false);
        this.O.setContentDescription(kh6.M0(2131751312, null));
        this.O.addView(this.N, k1f.e(56, 56, 17));
        this.O.a(this.N);
        if (x1 != null) {
            this.f = true;
        }
        int i6 = 0;
        while (i6 < nvaVarArr.length) {
            nva nvaVar = nvaVarArr[i6];
            if (x1 != null) {
                if (i6 < 1 || i6 > 4) {
                    nvaVar.k(x1);
                } else if (i6 == this.a) {
                    nvaVar.k(x1);
                }
            }
            if (this.a == i6) {
                this.V.setVisibility((nvaVar.b() || this.y || this.G == 2) ? 0 : 8);
                nvaVar.setVisibility(0);
                nvaVar.j();
                J1(nvaVar.a(), false);
                this.K = false;
                L1(i6 == 0 || i6 == 5 || i6 == 6 || i6 == 9 || i6 == 10 || i6 == 12, false);
                if (i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                    this.K = true;
                }
            } else if (nvaVar.getVisibility() != 8) {
                nvaVar.setVisibility(8);
                nvaVar.g();
            }
            i6++;
        }
        this.f = false;
        Q1();
        if (this.G == 1) {
            q1(this.I, this.J, false);
        }
        ry5 ry5Var = this.s0;
        if (ry5Var != null) {
            this.s0 = null;
            ry5Var.run();
        }
        return this.fragmentView;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V1) {
            R1(true, false);
            return;
        }
        if (i == dv7.u1 && this.k0) {
            xi7 messagesController = getMessagesController();
            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL") || messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return o8f.a(new c20(this, (byte) 9), nwb.G6, nwb.D6, nwb.H6, nwb.i6, nwb.P9, nwb.O9, nwb.k6, nwb.l6, nwb.I6, nwb.q7, nwb.y6, nwb.i7, nwb.q6, nwb.Li, nwb.Q9, nwb.p7, nwb.J6, nwb.Y6, nwb.W6, nwb.X6, nwb.h5, nwb.q5, nwb.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return vo2.h(nwb.x0(null, nwb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.k0;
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
        am6 am6Var = (am6) this.b[5];
        if (am6Var != null) {
            am6Var.N.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.k0 || this.a != 12) {
            int i = this.a;
            nva[] nvaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (nva nvaVar : nvaVarArr) {
                        if (nvaVar != null) {
                            nvaVar.f();
                        }
                    }
                    o1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    nvaVarArr[i].c(true);
                    K1(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    nvaVarArr[i].c(true);
                    K1(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && nvaVarArr[i].c(false)) {
                    K1(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((am6) nvaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    nvaVarArr[i].c(true);
                    K1(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    nvaVarArr[i].c(true);
                    K1(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    nvaVarArr[i].c(true);
                    K1(12, true, null, true);
                    return false;
                }
            } else if (z && nvaVarArr[i].c(true)) {
                K1(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        J1(this.b[this.a].a(), false);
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
            bm.g3(new fk6(this, b), 200L);
            this.f0++;
            try {
                getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
            } catch (Exception unused2) {
                F1();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, dv7.V1);
        getNotificationCenter().b(this, dv7.u1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            nva[] nvaVarArr = this.b;
            if (i >= nvaVarArr.length) {
                break;
            }
            nva nvaVar = nvaVarArr[i];
            if (nvaVar != null) {
                nvaVar.f();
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
        getNotificationCenter().n(this, dv7.V1);
        getNotificationCenter().n(this, dv7.u1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        bm.C2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (i == 7 && (strArr.length == 0 || iArr.length == 0)) {
            F1();
            return;
        }
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        byte b = 0;
        boolean z = iArr[0] == 0;
        nva[] nvaVarArr = this.b;
        if (i == 6) {
            this.w = false;
            int i2 = this.a;
            if (i2 == 0) {
                nva nvaVar = nvaVarArr[i2];
                ((mn6) nvaVar).O = true;
                nvaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i3 = this.a;
            if (i3 == 0) {
                ((mn6) nvaVarArr[i3]).p();
            }
            F1();
            return;
        }
        if (i == 20) {
            if (z) {
                ((am6) nvaVarArr[5]).N.l();
            }
        } else if (i == 151 && z) {
            am6 am6Var = (am6) nvaVarArr[5];
            am6Var.post(new ok6(am6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        nva nvaVar;
        int i;
        nva[] nvaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        bm.Y2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                nva nvaVar2 = nvaVarArr[i2];
                if ((nvaVar2 instanceof rm6) && (i = ((rm6) nvaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    nvaVarArr[this.a].c(true);
                    K1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (nvaVar = nvaVarArr[i3]) != null) {
            nvaVar.j();
        }
        if (s1()) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= nvaVarArr.length) {
            return;
        }
        nvaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.V == null || this.Y == null || this.X == null || this.W == null || this.O == null || this.N == null || this.c == null) {
                return;
            }
            for (nva nvaVar : this.b) {
                if (nvaVar == null) {
                    return;
                }
            }
            Q1();
        } catch (Exception e) {
            mf4.g(e, true);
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
            K1(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        final byte b2 = 0;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.t0) {
            if (!b.b.hasServices()) {
                mf4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                I1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
            B1(0, true);
            this.t0 = true;
            String string = bundle.getString("phoneFormated");
            if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                mf4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new ik6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: jk6
                    public final /* synthetic */ nn6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b3 = b2;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        nn6 nn6Var = this.b;
                        switch (b3) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + nn6.p1(exc);
                                mf4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                nn6Var.I1(bundle2, auth_sentcode2, str2);
                                break;
                            default:
                                mf4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + nn6.p1(exc);
                                mf4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                nn6Var.I1(bundle2, auth_sentcode2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            ae4 ae4Var = new ae4(a.b, p0a.a, null, new zrf((byte) 13));
            byte[] bArr = auth_sentcode.type.nonce;
            String str2 = o21.f;
            tfd tfdVar = ae4Var.i;
            mee meeVar = new mee(tfdVar, bArr, str2);
            tfdVar.b.d(0, meeVar);
            zpd.a(meeVar, new ehd(new q0a(), b2)).addOnSuccessListener(new ik6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: jk6
                public final /* synthetic */ nn6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b3 = b;
                    TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                    Bundle bundle2 = bundle;
                    nn6 nn6Var = this.b;
                    switch (b3) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + nn6.p1(exc);
                            mf4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            nn6Var.I1(bundle2, auth_sentcode2, str22);
                            break;
                        default:
                            mf4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + nn6.p1(exc);
                            mf4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            nn6Var.I1(bundle2, auth_sentcode2, str3);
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
            K1(1, z, bundle, false);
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
            K1(4, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            K1(3, z, bundle, false);
            return;
        }
        if ((auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) || (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            K1(2, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", auth_sentcode.type.url);
            bundle.putInt("length", auth_sentcode.type.length);
            K1(15, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putString("prefix", auth_sentcode.type.prefix);
            K1(11, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            K1(12, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
            bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
            K1(14, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
            String str3 = auth_sentcodetype2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            K1(16, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
            String str4 = auth_sentcodetype2.beginning;
            if (str4 != null) {
                bundle.putString("beginning", str4);
            }
            K1(17, z, bundle, false);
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
            mf4.g(e, true);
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
            mf4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean s1() {
        return this.b[this.a].a() && !bm.D1();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.E ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                nva nvaVar = this.b[i];
                if (nvaVar != null) {
                    nvaVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            sb.append(this.y ? "_" + this.currentAccount : "");
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            H1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final /* synthetic */ void t1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            mf4.b("Resend firebase sms because integrity token = null");
            I1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new lk6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void u1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, q0a q0aVar) {
        qid qidVar = ((elf) ((em9) q0aVar.a)).b;
        String str2 = qidVar == null ? null : qidVar.a;
        if (str2 == null) {
            mf4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            I1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.safety_net_token = str2;
        tL_auth_requestFirebaseSms.flags |= 1;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            mf4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            I1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            boolean optBoolean = jSONObject.optBoolean("basicIntegrity");
            boolean optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
            try {
                if (!optBoolean) {
                    if (optBoolean2) {
                        mf4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        I1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    } else {
                        mf4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        I1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    }
                }
                if (optBoolean2) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new lk6((byte) 0, this, bundle, auth_sentcode, z), 10);
                } else {
                    if (optBoolean2) {
                        return;
                    }
                    mf4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                    I1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                }
            } catch (JSONException e) {
                e = e;
                mf4.g(e, true);
                mf4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                I1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public final void v1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        y1(false, true);
        if (tL_error == null) {
            if (str == null || str2 == null || str3 == null) {
                K1(0, true, null, true);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("phoneFormated", str);
            bundle.putString("phoneHash", str2);
            bundle.putString("code", str3);
            K1(5, true, bundle, false);
            return;
        }
        if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            z1(kh6.M0(2131745734, null), kh6.M0(2131745778, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            z1(kh6.M0(2131745734, null), tL_error.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        K1(8, true, bundle2, false);
    }

    public final void w1(String str, String str2, String str3) {
        B1(0, true);
        TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
        deleteaccount.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deleteaccount, new jv0(this, str, str2, str3), 10);
    }

    public final void y1(boolean z, boolean z2) {
        de deVar;
        if (this.Q != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Q, true);
            }
            this.Q = 0;
        }
        if (this.G == 1 && (deVar = this.S) != null) {
            deVar.dismiss();
            this.S = null;
        }
        M1(false, z2, false);
    }

    public final void z1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        alertDialog$Builder.j(kh6.M0(2131747497, "OK"), null);
        showDialog(deVar);
    }

    public nn6() {
        super(null);
        this.b = new nva[19];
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
