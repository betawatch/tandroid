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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ak6 extends e implements hq7 {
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
    public u6c N;
    public br4 O;
    public er9 P;
    public int Q;
    public final boolean[] R;
    public id S;
    public y81 T;
    public pj6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public r09 Y;
    public LinearLayout Z;
    public int a;
    public i46 a0;
    public final xqa[] b;
    public boolean b0;
    public v53 c;
    public oj6 c0;
    public ValueAnimator d;
    public boolean d0;
    public boolean e;
    public Runnable e0;
    public boolean f;
    public oh3 f0;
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
    public ou5 q0;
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
    public sg6 z0;

    static {
        A0 = qia.o() <= 1 ? (short) 150 : (short) 100;
    }

    public ak6(int i) {
        super(null);
        this.b = new xqa[19];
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

    public static void D1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        hl.B3(3.5f, view, null);
        if (z && (view instanceof nx7)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            nx7 nx7Var = (nx7) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = nx7Var.getAttachedEditText();
            qy qyVar = new qy(attachedEditText, atomicReference, false, (byte) 5);
            nx7Var.a(1.0f);
            h85 h85Var = new h85(nx7Var, view, attachedEditText, qyVar, (byte) 15);
            atomicReference.set(h85Var);
            view.postDelayed(h85Var, 2000L);
            view.setTag(R.id.timeout_callback, h85Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(qyVar);
            }
        }
    }

    public static void F1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(uv6.o(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(uv6.o(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(uv6.o(str, "_|_", str2), ((Boolean) obj).booleanValue());
                } else {
                    editor.putBoolean(str2, ((Boolean) obj).booleanValue());
                }
            } else if (obj instanceof Bundle) {
                F1((Bundle) obj, editor, str2);
            }
        }
    }

    public static void l1(ImageView imageView, int i, int i2, PorterDuff.Mode mode) {
        if (imageView != null) {
            if (i != i2 || imageView.getColorFilter() == null) {
                imageView.setColorFilter(new PorterDuffColorFilter(i, mode));
            }
        }
    }

    public static void m1(ImageView imageView, int i, int i2) {
        if (imageView != null) {
            Drawable background = imageView.getBackground();
            if (background == null) {
                imageView.setBackground(xrb.f0(i, 1, -1));
            } else if (i != i2) {
                xrb.F1(background, i, true);
            }
        }
    }

    public static String o1(Exception exc) {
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

    public static Bundle w1(int i, boolean z) {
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
            ed4.g(e, true);
            return null;
        }
    }

    public static void z1(e eVar, String str, cn3 cn3Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        id idVar = alertDialog$Builder.a;
        if (z) {
            idVar.S = xd6.M0(2131745790, null);
            idVar.U = xd6.M0(2131753710, "BannedPhoneNumber");
        } else if (cn3Var == null || (list = (List) cn3Var.d) == null || list.isEmpty() || ((ry2) cn3Var.b) == null) {
            idVar.S = xd6.M0(2131745790, null);
            idVar.U = xd6.M0(2131748925, null);
        } else {
            Iterator it = ((List) cn3Var.d).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (ka8.h(str, false).length() - ((ry2) cn3Var.b).c.length() < i) {
                idVar.S = xd6.M0(2131742407, null);
                idVar.U = hl.T2(xd6.a0("ShortNumberInfo", null, 2131745076, ((ry2) cn3Var.b).a, (String) cn3Var.c));
            } else {
                idVar.S = xd6.M0(2131745790, null);
                idVar.U = xd6.M0(2131748925, null);
            }
        }
        alertDialog$Builder.h(xd6.M0(2131753046, "BotHelp"), new bh(str, eVar, z));
        alertDialog$Builder.j(xd6.M0(2131747550, "OK"), null);
        eVar.showDialog(idVar);
    }

    public final void A1(int i, boolean z) {
        if (this.G != 1 || i != 0) {
            this.Q = i;
            K1(true, z, false);
        } else {
            if (this.S != null || getParentActivity() == null || getParentActivity().isFinishing()) {
                return;
            }
            id idVar = new id(3, null, getParentActivity());
            this.S = idVar;
            idVar.j0 = false;
            idVar.show();
        }
    }

    public final void B1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        ef7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        wec.h(this.currentAccount).b();
        ef7.s1(this.currentAccount).O();
        wec.h(this.currentAccount).V = this.E;
        wec.h(this.currentAccount).v(tL_auth_authorization.user);
        wec.h(this.currentAccount).u(true);
        uh7 a0 = uh7.a0(this.currentAccount);
        a0.a.c(new ug7(a0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        uh7.a0(this.currentAccount).n1(arrayList, null, true, true);
        ef7.s1(this.currentAccount).i4(tL_auth_authorization.user, false, false);
        wv2 r = wv2.r(this.currentAccount);
        r.a = null;
        Utilities.e.c(new av2(r, (byte) 0));
        Utilities.d.c(new zc7(ef7.s1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        ef7.s1(this.currentAccount).a3(true);
        ef7.s1(this.currentAccount).p3();
        ef7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = g11.a;
            ed4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = q40.b();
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
            ed4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            ef7 s1 = ef7.s1(this.currentAccount);
            s1.U1.put(0, true);
            s1.V1.put(0, true);
        }
        qu6.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            hl.l3(getParentActivity(), false);
        }
        n1();
        if (!(getParentActivity() instanceof LaunchActivity)) {
            if (getParentActivity() instanceof ExternalActionActivity) {
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) getParentActivity();
                externalActionActivity.d(externalActionActivity.h, externalActionActivity.n, externalActionActivity.w, true, externalActionActivity.r, externalActionActivity.s ? 1 : 0);
                externalActionActivity.c.Z();
                ActionBarLayout actionBarLayout = externalActionActivity.d;
                if (actionBarLayout != null) {
                    actionBarLayout.Z();
                }
                rqa rqaVar = externalActionActivity.e;
                if (rqaVar != null) {
                    rqaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.p0 = true;
            ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new v64((byte) 2, z));
            this.p0 = false;
            finishFragment();
            return;
        }
        if (z && z3) {
            nbc nbcVar = new nbc(6, null);
            nbcVar.H = i3;
            nbcVar.I = true;
            presentFragment(nbcVar, true);
        } else {
            Bundle l = ls2.l("afterSignup", z);
            ol6 ol6Var = new ol6();
            ol6Var.s0(l);
            presentFragment(ol6Var, true);
        }
        lq7.f(this.currentAccount).k(lq7.j0, new Object[0]);
        xd6.D0().V0(this.currentAccount, true);
        vh9.Y(true);
    }

    public final void C1() {
        if (this.R[this.K ? 1 : 0]) {
            if (this.W.getTag() == null) {
                this.b[this.a].h(null);
                return;
            }
            if (getParentActivity() == null) {
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = xd6.M0(2131744481, "StopLoadingTitle");
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            idVar.U = xd6.M0(2131744482, "StopLoading");
            alertDialog$Builder.j(xd6.M0(2131742857, "WaitMore"), null);
            alertDialog$Builder.g(xd6.M0(2131744490, "Stop"), new ug6(this, (byte) 0));
            showDialog(idVar);
        }
    }

    public final void E1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.q0 = new ou5((Object) this, (Object) str, (Object) auth_sentcode, (byte) 21);
            return;
        }
        this.e = true;
        Bundle bundle = new Bundle();
        bundle.putString("phone", "+" + str);
        bundle.putString("ephone", "+" + str);
        bundle.putString("phoneFormated", str);
        p1(bundle, auth_sentcode, true);
    }

    public final void G1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str) {
        if (this.r0) {
            x1(false, true);
            this.r0 = false;
            TLRPC.TL_auth_resendCode tL_auth_resendCode = new TLRPC.TL_auth_resendCode();
            tL_auth_resendCode.phone_number = bundle.getString("phoneFormated");
            tL_auth_resendCode.phone_code_hash = auth_sentcode.phone_code_hash;
            tL_auth_resendCode.flags |= 1;
            tL_auth_resendCode.reason = str;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new yw3(this, bundle, (byte) 19), 10);
        }
    }

    public final void H1(boolean z, boolean z2) {
        if (this.b0 == z && z2) {
            return;
        }
        this.b0 = z;
        byte b = 0;
        if (hl.B1()) {
            z = false;
        }
        if (z) {
            hl.u1(this.fragmentView);
            hl.X2(getParentActivity(), this.classGuid);
            if (!z2) {
                this.c.setVisibility(0);
                return;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
            this.d = duration;
            duration.setInterpolator(v43.f);
            this.d.addUpdateListener(new tg6(this, b));
            this.d.addListener(new ch6(this, b));
            this.d.start();
            return;
        }
        hl.A2(getParentActivity(), this.classGuid);
        if (!z2) {
            this.c.setVisibility(8);
            return;
        }
        ValueAnimator duration2 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
        this.d = duration2;
        duration2.setInterpolator(rt3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new tg6(this, b2));
        this.d.addListener(new ch6(this, b2));
        this.d.start();
    }

    public final void I1(int i, boolean z, Bundle bundle, boolean z2) {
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
            J1(false, z);
            K1(false, z, false);
            this.K = false;
            K1(false, z, false);
            if (!z) {
                J1(true, false);
            }
        } else {
            this.K = false;
            J1(false, z);
            K1(false, z, false);
            if (i != 8) {
                this.K = true;
            }
        }
        xqa[] xqaVarArr = this.b;
        if (!z) {
            this.V.setVisibility((xqaVarArr[i].b() || this.y) ? 0 : 8);
            xqaVarArr[this.a].setVisibility(8);
            xqaVarArr[this.a].g();
            this.a = i;
            xqaVarArr[i].m(bundle, false);
            xqaVarArr[i].setVisibility(0);
            setParentActivityTitle(xqaVarArr[i].getHeaderName());
            xqaVarArr[i].j();
            H1(xqaVarArr[i].a(), false);
            return;
        }
        xqa xqaVar = xqaVarArr[this.a];
        xqa xqaVar2 = xqaVarArr[i];
        this.a = i;
        this.V.setVisibility((xqaVar2.b() || this.y) ? 0 : 8);
        xqaVar2.m(bundle, false);
        setParentActivityTitle(xqaVar2.getHeaderName());
        xqaVar2.j();
        Point point = hl.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        xqaVar2.setX(i2);
        xqaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new qw(this, z3, xqaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(xqaVar, (Property<xqa, Float>) property, i3), ObjectAnimator.ofFloat(xqaVar2, (Property<xqa, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        H1(xqaVar2.a(), true);
    }

    public final void J1(boolean z, boolean z2) {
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
            int i = lq7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = hl.F;
                i = lq7.d3;
            } else {
                timeInterpolator = hl.G;
            }
            animatorSetArr[this.K ? 1 : 0].setDuration(i);
            animatorSetArr[this.K ? 1 : 0].setInterpolator(timeInterpolator);
            animatorSetArr[this.K ? 1 : 0].start();
        }
    }

    public final void K1(boolean z, boolean z2, boolean z3) {
        boolean[] zArr = this.j0;
        if (z2 && zArr[this.K ? 1 : 0] == z && !z3) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            hl.d3(new xg6(this, z, z2, z3));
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
                    hl.r(runnableArr[z4 ? 1 : 0]);
                    zArr2[this.K ? 1 : 0] = false;
                    return;
                } else if (z) {
                    xg6 xg6Var = new xg6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = xg6Var;
                    hl.e3(xg6Var, 2000L);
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
            ofFloat.addListener(new jg4((byte) 12, this, z));
            ofFloat.addUpdateListener(new tg6(this, (byte) 2));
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

    public final boolean L1(View view) {
        if (r1()) {
            return true;
        }
        return hl.F3(view);
    }

    public final void M1(boolean z, boolean z2) {
        if (z == this.y0) {
            return;
        }
        sg6 sg6Var = this.z0;
        if (sg6Var != null) {
            hl.r(sg6Var);
            this.z0 = null;
        }
        this.y0 = z;
        this.X.clearAnimation();
        ImageView imageView = this.X;
        if (z2) {
            imageView.setVisibility(0);
            this.X.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new vec((byte) 26, this, z)).start();
        } else {
            imageView.setVisibility(z ? 0 : 8);
            this.X.setAlpha(z ? 1.0f : 0.0f);
        }
    }

    public final void N1(String str, String str2, String str3) {
        if (this.W.getTag() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xd6.M0(2131745816, "ResetMyAccountWarningText");
        id idVar = alertDialog$Builder.a;
        idVar.U = M0;
        idVar.S = xd6.M0(2131745818, "ResetMyAccountWarning");
        alertDialog$Builder.j(xd6.M0(2131745817, "ResetMyAccountWarningReset"), new ot((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
        showDialog(idVar);
    }

    public final void O1() {
        this.fragmentView.setBackgroundColor(xrb.w0(null, xrb.d6, false));
        ImageView imageView = this.V;
        int i = xrb.G6;
        int w0 = xrb.w0(null, i, false);
        l1(imageView, w0, this.t0, PorterDuff.Mode.SRC_ATOP);
        this.t0 = w0;
        ImageView imageView2 = this.V;
        int i2 = xrb.i6;
        int w02 = xrb.w0(null, i2, false);
        m1(imageView2, w02, this.u0);
        this.u0 = w02;
        int w03 = xrb.w0(null, i, false);
        if (w03 != this.v0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(w03, PorterDuff.Mode.SRC_IN));
            this.v0 = w03;
        }
        ImageView imageView3 = this.X;
        int w04 = xrb.w0(null, i2, false);
        m1(imageView3, w04, this.w0);
        this.w0 = w04;
        RadialProgressView radialProgressView = this.W;
        int i3 = xrb.P9;
        radialProgressView.setProgressColor(xrb.w0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(xrb.w0(null, xrb.O9, false));
        this.N.setBackgroundColor(xrb.w0(null, i3, false));
        for (xqa xqaVar : this.b) {
            xqaVar.updateColors();
        }
        v53 v53Var = this.c;
        t53 t53Var = v53Var.a;
        int w05 = xrb.w0(null, xrb.G6, false);
        if (w05 != v53Var.s || t53Var.getColorFilter() == null) {
            v53Var.s = w05;
            t53Var.setColorFilter(w05, PorterDuff.Mode.SRC_ATOP);
        }
        int w06 = xrb.w0(null, xrb.i6, false);
        int o = fn2.o(w06, 30);
        boolean z = w06 != v53Var.w;
        v53Var.w = w06;
        int i4 = 0;
        while (true) {
            View[] viewArr = v53Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    v53.a(i4, view);
                } else if (z) {
                    xrb.F1(view.getBackground(), w06, false);
                    xrb.F1(view.getBackground(), o, true);
                }
                if (view instanceof u53) {
                    ((u53) view).updateColors();
                }
            }
            i4++;
        }
        oj6 oj6Var = this.c0;
        if (oj6Var != null) {
            int i5 = oj6.G;
            oj6Var.b();
        }
    }

    public final void P1(boolean z, boolean z2) {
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
                    M1(true, z);
                    return;
                }
                if ((!getMessagesController().l3 || qia.v1.isEmpty()) && !z5) {
                    M1(false, z);
                    return;
                }
                this.Y.b(true, z4, z);
                if (this.y0) {
                    return;
                }
                sg6 sg6Var = this.z0;
                if (sg6Var != null) {
                    hl.r(sg6Var);
                }
                this.y0 = true;
                sg6 sg6Var2 = new sg6(this, b);
                this.z0 = sg6Var2;
                hl.e3(sg6Var2, 5000L);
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
                    ed4.g(e, true);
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
                    ed4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03dc  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View createView(Context context) {
        xqa[] xqaVarArr;
        int i;
        ou5 ou5Var;
        int i2;
        View view = this.o0;
        if (view != null) {
            this.fragmentView = view;
            this.o0 = null;
            return view;
        }
        final byte b = 0;
        this.actionBar.setAddToContainer(false);
        byte b2 = 6;
        this.actionBar.setActionBarMenuOnItemClick(new co5(this, b2));
        this.K = false;
        boolean[] zArr = this.R;
        final byte b3 = 1;
        zArr[0] = true;
        zArr[1] = false;
        y81 y81Var = new y81((byte) 5, context, this);
        this.T = y81Var;
        y81Var.setDelegate(new yv0(this, b3));
        this.fragmentView = this.T;
        yc ycVar = new yc(this, context, (byte) 4);
        ycVar.setFillViewport(true);
        this.T.addView(ycVar, rwe.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z = linearLayout;
        linearLayout.setOrientation(1);
        ycVar.addView(this.Z, rwe.x(-1, -2, 51));
        Space space = new Space(context);
        this.n0 = space;
        space.setMinimumHeight(hl.P1() ? 0 : hl.m);
        this.Z.addView(this.n0);
        i46 i46Var = new i46(b3, context, this);
        this.a0 = i46Var;
        this.Z.addView(i46Var, rwe.l(1.0f, -1, 0));
        v53 v53Var = new v53(context);
        this.c = v53Var;
        v53Var.setViewToFindFocus(this.a0);
        this.Z.addView(this.c, rwe.o(-1, lq7.F3));
        zj6 zj6Var = new zj6(this, context);
        xqa[] xqaVarArr2 = this.b;
        xqaVarArr2[0] = zj6Var;
        xqaVarArr2[1] = new dj6(this, context, 1);
        final byte b4 = 2;
        xqaVarArr2[2] = new dj6(this, context, 2);
        xqaVarArr2[3] = new dj6(this, context, 3);
        xqaVarArr2[4] = new dj6(this, context, 4);
        xqaVarArr2[5] = new mi6(this, context);
        xqaVarArr2[6] = new vh6(this, context);
        byte b5 = 7;
        xqaVarArr2[7] = new fi6(this, context);
        xqaVarArr2[8] = new ni6(this, context);
        xqaVarArr2[9] = new sh6(this, context, 0);
        xqaVarArr2[10] = new sh6(this, context, 1);
        xqaVarArr2[11] = new dj6(this, context, 11);
        xqaVarArr2[12] = new pi6(this, context);
        xqaVarArr2[13] = new nh6(this, context, true);
        xqaVarArr2[14] = new nh6(this, context, false);
        xqaVarArr2[15] = new dj6(this, context, 15);
        xqaVarArr2[16] = new ci6(this, context, 16);
        xqaVarArr2[17] = new ci6(this, context, 17);
        int i3 = 18;
        xqaVarArr2[18] = new jj6(this, context);
        int i4 = 0;
        while (i4 < xqaVarArr2.length) {
            xqaVarArr2[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.a0.addView(xqaVarArr2[i4], rwe.d(-1, -1.0f, 17, hl.P1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, hl.P1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle w1 = this.G == 0 ? w1(this.currentAccount, this.y) : null;
        if (w1 != null && ((i2 = w1.getInt("currentViewNum", 0)) < 0 || i2 >= xqaVarArr2.length)) {
            w1 = null;
        }
        if (w1 != null) {
            this.a = w1.getInt("currentViewNum", 0);
            this.E = w1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                xqaVarArr = xqaVarArr2;
                if (i5 != 6) {
                    if (i5 == 7 && ((fi6) xqaVarArr[7]).h == null) {
                        this.a = 0;
                        n1();
                        w1 = null;
                    }
                    br4 br4Var = new br4(this.resourceProvider, context, false);
                    this.O = br4Var;
                    br4Var.e(zArr[0], false);
                    this.P = new er9(this.O);
                    this.T.addView(this.O, rwe.d(56, 56.0f, (!xd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                        public final /* synthetic */ ak6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b;
                            ak6 ak6Var = this.b;
                            switch (b6) {
                                case 0:
                                    ak6Var.C1();
                                    break;
                                case 1:
                                    if (ak6Var.onBackPressed(true)) {
                                        ak6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    oh3 oh3Var = ak6Var.f0;
                                    if (oh3Var != null) {
                                        oh3Var.run();
                                    }
                                    ak6Var.finishFragment();
                                    break;
                                default:
                                    ak6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((pta) this.P.c).b(new h10(this, b5));
                    ImageView imageView = new ImageView(context);
                    this.V = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                        public final /* synthetic */ ak6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b3;
                            ak6 ak6Var = this.b;
                            switch (b6) {
                                case 0:
                                    ak6Var.C1();
                                    break;
                                case 1:
                                    if (ak6Var.onBackPressed(true)) {
                                        ak6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    oh3 oh3Var = ak6Var.f0;
                                    if (oh3Var != null) {
                                        oh3Var.run();
                                    }
                                    ak6Var.finishFragment();
                                    break;
                                default:
                                    ak6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.V.setContentDescription(xd6.M0(2131754874, null));
                    int M = hl.M(4.0f);
                    this.V.setPadding(M, M, M, M);
                    this.T.addView(this.V, rwe.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.f0 != null) {
                        TextView textView = new TextView(context);
                        this.g0 = textView;
                        textView.setGravity(19);
                        this.g0.setTextSize(1, 15.0f);
                        this.g0.setLineSpacing(hl.M(2.0f), 1.0f);
                        this.g0.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                        this.g0.setText(xd6.M0(2131742367, null));
                        vsb.X(this.g0, xrb.q6, null);
                        this.T.addView(this.g0, rwe.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                            public final /* synthetic */ ak6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b6 = b4;
                                ak6 ak6Var = this.b;
                                switch (b6) {
                                    case 0:
                                        ak6Var.C1();
                                        break;
                                    case 1:
                                        if (ak6Var.onBackPressed(true)) {
                                            ak6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        oh3 oh3Var = ak6Var.f0;
                                        if (oh3Var != null) {
                                            oh3Var.run();
                                        }
                                        ak6Var.finishFragment();
                                        break;
                                    default:
                                        ak6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.X = imageView2;
                    r09 r09Var = new r09(context);
                    this.Y = r09Var;
                    imageView2.setImageDrawable(r09Var);
                    final byte b6 = 3;
                    this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                        public final /* synthetic */ ak6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b6;
                            ak6 ak6Var = this.b;
                            switch (b62) {
                                case 0:
                                    ak6Var.C1();
                                    break;
                                case 1:
                                    if (ak6Var.onBackPressed(true)) {
                                        ak6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    oh3 oh3Var = ak6Var.f0;
                                    if (oh3Var != null) {
                                        oh3Var.run();
                                    }
                                    ak6Var.finishFragment();
                                    break;
                                default:
                                    ak6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.X.setAlpha(0.0f);
                    this.X.setVisibility(8);
                    this.T.addView(this.X, rwe.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    P1(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.W = radialProgressView;
                    radialProgressView.setSize(hl.M(20.0f));
                    this.W.setAlpha(0.0f);
                    this.W.setScaleX(0.1f);
                    this.W.setScaleY(0.1f);
                    this.T.addView(this.W, rwe.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    u6c u6cVar = new u6c(context);
                    this.N = u6cVar;
                    u6cVar.setTransformType(0);
                    this.N.setProgress(1.0f);
                    this.N.setDrawBackground(false);
                    this.O.setContentDescription(xd6.M0(2131751311, null));
                    this.O.addView(this.N, rwe.e(56, 56, 17));
                    this.O.a(this.N);
                    if (w1 != null) {
                    }
                    i = 0;
                    while (i < xqaVarArr.length) {
                    }
                    this.f = false;
                    O1();
                    if (this.G == 1) {
                    }
                    ou5Var = this.q0;
                    if (ou5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((vh6) xqaVarArr[6]).n == null) {
                    this.a = 0;
                    n1();
                    w1 = null;
                }
                br4 br4Var2 = new br4(this.resourceProvider, context, false);
                this.O = br4Var2;
                br4Var2.e(zArr[0], false);
                this.P = new er9(this.O);
                this.T.addView(this.O, rwe.d(56, 56.0f, (!xd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ ak6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b;
                        ak6 ak6Var = this.b;
                        switch (b62) {
                            case 0:
                                ak6Var.C1();
                                break;
                            case 1:
                                if (ak6Var.onBackPressed(true)) {
                                    ak6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                oh3 oh3Var = ak6Var.f0;
                                if (oh3Var != null) {
                                    oh3Var.run();
                                }
                                ak6Var.finishFragment();
                                break;
                            default:
                                ak6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((pta) this.P.c).b(new h10(this, b5));
                ImageView imageView3 = new ImageView(context);
                this.V = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ ak6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b3;
                        ak6 ak6Var = this.b;
                        switch (b62) {
                            case 0:
                                ak6Var.C1();
                                break;
                            case 1:
                                if (ak6Var.onBackPressed(true)) {
                                    ak6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                oh3 oh3Var = ak6Var.f0;
                                if (oh3Var != null) {
                                    oh3Var.run();
                                }
                                ak6Var.finishFragment();
                                break;
                            default:
                                ak6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(xd6.M0(2131754874, null));
                int M2 = hl.M(4.0f);
                this.V.setPadding(M2, M2, M2, M2);
                this.T.addView(this.V, rwe.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.f0 != null && !this.h0 && this.i0) {
                    TextView textView2 = new TextView(context);
                    this.g0 = textView2;
                    textView2.setGravity(19);
                    this.g0.setTextSize(1, 15.0f);
                    this.g0.setLineSpacing(hl.M(2.0f), 1.0f);
                    this.g0.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
                    this.g0.setText(xd6.M0(2131742367, null));
                    vsb.X(this.g0, xrb.q6, null);
                    this.T.addView(this.g0, rwe.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.g0.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                        public final /* synthetic */ ak6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b4;
                            ak6 ak6Var = this.b;
                            switch (b62) {
                                case 0:
                                    ak6Var.C1();
                                    break;
                                case 1:
                                    if (ak6Var.onBackPressed(true)) {
                                        ak6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    oh3 oh3Var = ak6Var.f0;
                                    if (oh3Var != null) {
                                        oh3Var.run();
                                    }
                                    ak6Var.finishFragment();
                                    break;
                                default:
                                    ak6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.X = imageView22;
                r09 r09Var2 = new r09(context);
                this.Y = r09Var2;
                imageView22.setImageDrawable(r09Var2);
                final byte b62 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ ak6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b62;
                        ak6 ak6Var = this.b;
                        switch (b622) {
                            case 0:
                                ak6Var.C1();
                                break;
                            case 1:
                                if (ak6Var.onBackPressed(true)) {
                                    ak6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                oh3 oh3Var = ak6Var.f0;
                                if (oh3Var != null) {
                                    oh3Var.run();
                                }
                                ak6Var.finishFragment();
                                break;
                            default:
                                ak6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, rwe.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                P1(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.W = radialProgressView2;
                radialProgressView2.setSize(hl.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, rwe.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                u6c u6cVar2 = new u6c(context);
                this.N = u6cVar2;
                u6cVar2.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(xd6.M0(2131751311, null));
                this.O.addView(this.N, rwe.e(56, 56, 17));
                this.O.a(this.N);
                if (w1 != null) {
                    this.f = true;
                }
                i = 0;
                while (i < xqaVarArr.length) {
                    xqa xqaVar = xqaVarArr[i];
                    if (w1 != null) {
                        if (i < 1 || i > 4) {
                            xqaVar.k(w1);
                        } else if (i == this.a) {
                            xqaVar.k(w1);
                        }
                    }
                    if (this.a == i) {
                        this.V.setVisibility((xqaVar.b() || this.y || this.G == 2) ? 0 : 8);
                        xqaVar.setVisibility(0);
                        xqaVar.j();
                        H1(xqaVar.a(), false);
                        this.K = false;
                        J1(i == 0 || i == 5 || i == b2 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.K = true;
                        }
                    } else if (xqaVar.getVisibility() != 8) {
                        xqaVar.setVisibility(8);
                        xqaVar.g();
                    }
                    i++;
                    b2 = 6;
                }
                this.f = false;
                O1();
                if (this.G == 1) {
                    p1(this.I, this.J, false);
                }
                ou5Var = this.q0;
                if (ou5Var != null) {
                    this.q0 = null;
                    ou5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = w1.getInt("open");
            if (i6 != 0) {
                xqaVarArr = xqaVarArr2;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    n1();
                    w1 = null;
                }
                br4 br4Var22 = new br4(this.resourceProvider, context, false);
                this.O = br4Var22;
                br4Var22.e(zArr[0], false);
                this.P = new er9(this.O);
                this.T.addView(this.O, rwe.d(56, 56.0f, (!xd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ ak6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b;
                        ak6 ak6Var = this.b;
                        switch (b622) {
                            case 0:
                                ak6Var.C1();
                                break;
                            case 1:
                                if (ak6Var.onBackPressed(true)) {
                                    ak6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                oh3 oh3Var = ak6Var.f0;
                                if (oh3Var != null) {
                                    oh3Var.run();
                                }
                                ak6Var.finishFragment();
                                break;
                            default:
                                ak6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((pta) this.P.c).b(new h10(this, b5));
                ImageView imageView32 = new ImageView(context);
                this.V = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ ak6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b3;
                        ak6 ak6Var = this.b;
                        switch (b622) {
                            case 0:
                                ak6Var.C1();
                                break;
                            case 1:
                                if (ak6Var.onBackPressed(true)) {
                                    ak6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                oh3 oh3Var = ak6Var.f0;
                                if (oh3Var != null) {
                                    oh3Var.run();
                                }
                                ak6Var.finishFragment();
                                break;
                            default:
                                ak6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(xd6.M0(2131754874, null));
                int M22 = hl.M(4.0f);
                this.V.setPadding(M22, M22, M22, M22);
                this.T.addView(this.V, rwe.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.f0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.X = imageView222;
                r09 r09Var22 = new r09(context);
                this.Y = r09Var22;
                imageView222.setImageDrawable(r09Var22);
                final byte b622 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
                    public final /* synthetic */ ak6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b6222 = b622;
                        ak6 ak6Var = this.b;
                        switch (b6222) {
                            case 0:
                                ak6Var.C1();
                                break;
                            case 1:
                                if (ak6Var.onBackPressed(true)) {
                                    ak6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                oh3 oh3Var = ak6Var.f0;
                                if (oh3Var != null) {
                                    oh3Var.run();
                                }
                                ak6Var.finishFragment();
                                break;
                            default:
                                ak6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, rwe.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                P1(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.W = radialProgressView22;
                radialProgressView22.setSize(hl.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, rwe.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                u6c u6cVar22 = new u6c(context);
                this.N = u6cVar22;
                u6cVar22.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(xd6.M0(2131751311, null));
                this.O.addView(this.N, rwe.e(56, 56, 17));
                this.O.a(this.N);
                if (w1 != null) {
                }
                i = 0;
                while (i < xqaVarArr.length) {
                }
                this.f = false;
                O1();
                if (this.G == 1) {
                }
                ou5Var = this.q0;
                if (ou5Var != null) {
                }
                return this.fragmentView;
            }
        }
        xqaVarArr = xqaVarArr2;
        br4 br4Var222 = new br4(this.resourceProvider, context, false);
        this.O = br4Var222;
        br4Var222.e(zArr[0], false);
        this.P = new er9(this.O);
        this.T.addView(this.O, rwe.d(56, 56.0f, (!xd6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
            public final /* synthetic */ ak6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b;
                ak6 ak6Var = this.b;
                switch (b6222) {
                    case 0:
                        ak6Var.C1();
                        break;
                    case 1:
                        if (ak6Var.onBackPressed(true)) {
                            ak6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        oh3 oh3Var = ak6Var.f0;
                        if (oh3Var != null) {
                            oh3Var.run();
                        }
                        ak6Var.finishFragment();
                        break;
                    default:
                        ak6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((pta) this.P.c).b(new h10(this, b5));
        ImageView imageView322 = new ImageView(context);
        this.V = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
            public final /* synthetic */ ak6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b3;
                ak6 ak6Var = this.b;
                switch (b6222) {
                    case 0:
                        ak6Var.C1();
                        break;
                    case 1:
                        if (ak6Var.onBackPressed(true)) {
                            ak6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        oh3 oh3Var = ak6Var.f0;
                        if (oh3Var != null) {
                            oh3Var.run();
                        }
                        ak6Var.finishFragment();
                        break;
                    default:
                        ak6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.V.setContentDescription(xd6.M0(2131754874, null));
        int M222 = hl.M(4.0f);
        this.V.setPadding(M222, M222, M222, M222);
        this.T.addView(this.V, rwe.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.f0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.X = imageView2222;
        r09 r09Var222 = new r09(context);
        this.Y = r09Var222;
        imageView2222.setImageDrawable(r09Var222);
        final byte b6222 = 3;
        this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ah6
            public final /* synthetic */ ak6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62222 = b6222;
                ak6 ak6Var = this.b;
                switch (b62222) {
                    case 0:
                        ak6Var.C1();
                        break;
                    case 1:
                        if (ak6Var.onBackPressed(true)) {
                            ak6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        oh3 oh3Var = ak6Var.f0;
                        if (oh3Var != null) {
                            oh3Var.run();
                        }
                        ak6Var.finishFragment();
                        break;
                    default:
                        ak6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.X.setAlpha(0.0f);
        this.X.setVisibility(8);
        this.T.addView(this.X, rwe.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        P1(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.W = radialProgressView222;
        radialProgressView222.setSize(hl.M(20.0f));
        this.W.setAlpha(0.0f);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.T.addView(this.W, rwe.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        u6c u6cVar222 = new u6c(context);
        this.N = u6cVar222;
        u6cVar222.setTransformType(0);
        this.N.setProgress(1.0f);
        this.N.setDrawBackground(false);
        this.O.setContentDescription(xd6.M0(2131751311, null));
        this.O.addView(this.N, rwe.e(56, 56, 17));
        this.O.a(this.N);
        if (w1 != null) {
        }
        i = 0;
        while (i < xqaVarArr.length) {
        }
        this.f = false;
        O1();
        if (this.G == 1) {
        }
        ou5Var = this.q0;
        if (ou5Var != null) {
        }
        return this.fragmentView;
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.T1) {
            P1(true, false);
            return;
        }
        if (i == lq7.s1 && this.i0) {
            ef7 messagesController = getMessagesController();
            if (messagesController.v3.contains("SETUP_LOGIN_EMAIL") || messagesController.v3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return s3f.a(new t00(this, (byte) 9), xrb.G6, xrb.D6, xrb.H6, xrb.i6, xrb.P9, xrb.O9, xrb.k6, xrb.l6, xrb.I6, xrb.q7, xrb.y6, xrb.i7, xrb.q6, xrb.Ni, xrb.Q9, xrb.p7, xrb.J6, xrb.Y6, xrb.W6, xrb.X6, xrb.h5, xrb.q5, xrb.j5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fn2.h(xrb.w0(null, xrb.d6, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.i0;
    }

    public final void n1() {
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
        mi6 mi6Var = (mi6) this.b[5];
        if (mi6Var != null) {
            mi6Var.N.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.i0 || this.a != 12) {
            int i = this.a;
            xqa[] xqaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (xqa xqaVar : xqaVarArr) {
                        if (xqaVar != null) {
                            xqaVar.e();
                        }
                    }
                    n1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    xqaVarArr[i].c(true);
                    I1(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    xqaVarArr[i].c(true);
                    I1(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && xqaVarArr[i].c(false)) {
                    I1(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((mi6) xqaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    xqaVarArr[i].c(true);
                    I1(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    xqaVarArr[i].c(true);
                    I1(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    xqaVarArr[i].c(true);
                    I1(12, true, null, true);
                    return false;
                }
            } else if (z && xqaVarArr[i].c(true)) {
                I1(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        H1(this.b[this.a].a(), false);
        oj6 oj6Var = this.c0;
        if (oj6Var != null) {
            int i = oj6.G;
            oj6Var.a();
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
                hl.e3(new sg6(this, b), 200L);
                getParentActivity().requestPermissions((String[]) arrayList2.toArray(new String[0]), 7);
            }
        } catch (Exception unused) {
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        getNotificationCenter().b(this, lq7.T1);
        getNotificationCenter().b(this, lq7.s1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            xqa[] xqaVarArr = this.b;
            if (i >= xqaVarArr.length) {
                break;
            }
            xqa xqaVar = xqaVarArr[i];
            if (xqaVar != null) {
                xqaVar.e();
            }
            i++;
        }
        id idVar = this.S;
        if (idVar != null) {
            idVar.dismiss();
            this.S = null;
        }
        for (Runnable runnable : this.k0) {
            if (runnable != null) {
                hl.r(runnable);
            }
        }
        getNotificationCenter().n(this, lq7.T1);
        getNotificationCenter().n(this, lq7.s1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(true, false);
        }
        hl.A2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        byte b = 0;
        boolean z = iArr[0] == 0;
        xqa[] xqaVarArr = this.b;
        if (i == 6) {
            this.w = false;
            int i2 = this.a;
            if (i2 == 0) {
                xqa xqaVar = xqaVarArr[i2];
                ((zj6) xqaVar).O = true;
                xqaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i3 = this.a;
            if (i3 == 0) {
                ((zj6) xqaVarArr[i3]).p();
                return;
            }
            return;
        }
        if (i == 20) {
            if (z) {
                ((mi6) xqaVarArr[5]).N.l();
            }
        } else if (i == 151 && z) {
            mi6 mi6Var = (mi6) xqaVarArr[5];
            mi6Var.post(new bh6(mi6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        xqa xqaVar;
        int i;
        xqa[] xqaVarArr = this.b;
        super.onResume();
        if (this.y) {
            ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
        }
        hl.W2(getParentActivity(), this.classGuid);
        View view = this.fragmentView;
        if (view != null) {
            view.requestLayout();
        }
        try {
            int i2 = this.a;
            if (i2 >= 1 && i2 <= 4) {
                xqa xqaVar2 = xqaVarArr[i2];
                if ((xqaVar2 instanceof dj6) && (i = ((dj6) xqaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    xqaVarArr[this.a].c(true);
                    I1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (xqaVar = xqaVarArr[i3]) != null) {
            xqaVar.j();
        }
        if (r1()) {
            hl.u1(this.fragmentView);
            hl.X2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= xqaVarArr.length) {
            return;
        }
        xqaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.V == null || this.Y == null || this.X == null || this.W == null || this.O == null || this.N == null || this.c == null) {
                return;
            }
            for (xqa xqaVar : this.b) {
                if (xqaVar == null) {
                    return;
                }
            }
            O1();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void p1(final Bundle bundle, final TLRPC.auth_SentCode auth_sentcode, boolean z) {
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
            I1(18, true, bundle, true);
            return;
        }
        TLRPC.auth_SentCodeType auth_sentcodetype = auth_sentcode.type;
        final byte b2 = 0;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.r0) {
            if (!b.b.hasServices()) {
                ed4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
                G1(bundle, auth_sentcode, "GOOGLE_PLAY_SERVICES_NOT_AVAILABLE");
                return;
            }
            TLRPC.TL_auth_sentCodeTypeFirebaseSms tL_auth_sentCodeTypeFirebaseSms = (TLRPC.TL_auth_sentCodeTypeFirebaseSms) auth_sentcode.type;
            A1(0, true);
            this.r0 = true;
            String string = bundle.getString("phoneFormated");
            if (tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce != null) {
                IntegrityManager create = IntegrityManagerFactory.create(getParentActivity());
                String str = new String(Base64.encode(tL_auth_sentCodeTypeFirebaseSms.play_integrity_nonce, 8));
                ed4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new vg6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: wg6
                    public final /* synthetic */ ak6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b3 = b2;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        ak6 ak6Var = this.b;
                        switch (b3) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + ak6.o1(exc);
                                ed4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                ak6Var.G1(bundle2, auth_sentcode2, str2);
                                break;
                            default:
                                ed4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + ak6.o1(exc);
                                ed4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                ak6Var.G1(bundle2, auth_sentcode2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            sb4 sb4Var = new sb4(a.b, jw9.a, null, new jnf((byte) 13));
            byte[] bArr = auth_sentcode.type.nonce;
            String str2 = g11.f;
            dbd dbdVar = sb4Var.i;
            x9e x9eVar = new x9e(dbdVar, bArr, str2);
            dbdVar.b.d(0, x9eVar);
            ild.a(x9eVar, new eb9((Object) new kw9(), (byte) 23)).addOnSuccessListener(new vg6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: wg6
                public final /* synthetic */ ak6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b3 = b;
                    TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                    Bundle bundle2 = bundle;
                    ak6 ak6Var = this.b;
                    switch (b3) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + ak6.o1(exc);
                            ed4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            ak6Var.G1(bundle2, auth_sentcode2, str22);
                            break;
                        default:
                            ed4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + ak6.o1(exc);
                            ed4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            ak6Var.G1(bundle2, auth_sentcode2, str3);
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
            I1(1, z, bundle, false);
            return;
        }
        int i = auth_sentcode.timeout;
        if (i == 0) {
            boolean z2 = g11.a;
            i = 60;
            auth_sentcode.timeout = 60;
        }
        bundle.putInt("timeout", i * 1000);
        TLRPC.auth_SentCodeType auth_sentcodetype2 = auth_sentcode.type;
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 4);
            bundle.putInt("length", auth_sentcode.type.length);
            I1(4, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFlashCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 3);
            bundle.putString("pattern", auth_sentcode.type.pattern);
            I1(3, z, bundle, false);
            return;
        }
        if ((auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSms) || (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms)) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putBoolean("firebase", auth_sentcode.type instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms);
            I1(2, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeFragmentSms) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 15);
            bundle.putString("url", auth_sentcode.type.url);
            bundle.putInt("length", auth_sentcode.type.length);
            I1(15, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeMissedCall) {
            bundle.putInt(TeXSymbolParser.TYPE_ATTR, 11);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putString("prefix", auth_sentcode.type.prefix);
            I1(11, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSetUpEmailRequired) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            I1(12, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
            bundle.putBoolean("googleSignInAllowed", auth_sentcodetype2.google_signin_allowed);
            bundle.putString("emailPattern", auth_sentcode.type.email_pattern);
            bundle.putInt("length", auth_sentcode.type.length);
            bundle.putInt("nextPhoneLoginDate", auth_sentcode.type.next_phone_login_date);
            bundle.putInt("resetAvailablePeriod", auth_sentcode.type.reset_available_period);
            bundle.putInt("resetPendingDate", auth_sentcode.type.reset_pending_date);
            I1(14, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
            String str3 = auth_sentcodetype2.beginning;
            if (str3 != null) {
                bundle.putString("beginning", str3);
            }
            I1(16, z, bundle, false);
            return;
        }
        if (auth_sentcodetype2 instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
            String str4 = auth_sentcodetype2.beginning;
            if (str4 != null) {
                bundle.putString("beginning", str4);
            }
            I1(17, z, bundle, false);
        }
    }

    public final HashSet q1() {
        HashSet hashSet = new HashSet();
        try {
            String line1Number = ((TelephonyManager) a.b.getSystemService("phone")).getLine1Number();
            if (!TextUtils.isEmpty(line1Number)) {
                hashSet.add(line1Number);
            }
        } catch (Exception e) {
            ed4.g(e, true);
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
            ed4.g(e2, true);
        }
        return hashSet;
    }

    public final boolean r1() {
        return this.b[this.a].a() && !hl.B1();
    }

    public final /* synthetic */ void s1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            ed4.b("Resend firebase sms because integrity token = null");
            G1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new yg6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("currentViewNum", this.a);
            bundle2.putInt("syncContacts", this.E ? 1 : 0);
            for (int i = 0; i <= this.a; i++) {
                xqa xqaVar = this.b[i];
                if (xqaVar != null) {
                    xqaVar.l(bundle2);
                }
            }
            Context context = a.b;
            StringBuilder sb = new StringBuilder();
            sb.append("logininfo2");
            sb.append(this.y ? "_" + this.currentAccount : "");
            SharedPreferences.Editor edit = context.getSharedPreferences(sb.toString(), 0).edit();
            edit.clear();
            F1(bundle2, edit, null);
            edit.commit();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void t1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, kw9 kw9Var) {
        aed aedVar = ((ogf) ((zh9) kw9Var.a)).b;
        String str2 = aedVar == null ? null : aedVar.a;
        if (str2 == null) {
            ed4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
            G1(bundle, auth_sentcode, "SAFETYNET_NULL_JWS");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.safety_net_token = str2;
        tL_auth_requestFirebaseSms.flags |= 1;
        String[] split = str2.split("\\.");
        if (split.length <= 0) {
            ed4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
            G1(bundle, auth_sentcode, "SAFETYNET_CANT_SPLIT");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(Base64.decode(split[1].getBytes(StandardCharsets.UTF_8), 0)));
            boolean optBoolean = jSONObject.optBoolean("basicIntegrity");
            boolean optBoolean2 = jSONObject.optBoolean("ctsProfileMatch");
            try {
                if (!optBoolean) {
                    if (optBoolean2) {
                        ed4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        G1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    } else {
                        ed4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        G1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    }
                }
                if (optBoolean2) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new yg6((byte) 0, this, bundle, auth_sentcode, z), 10);
                } else {
                    if (optBoolean2) {
                        return;
                    }
                    ed4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                    G1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                }
            } catch (JSONException e) {
                e = e;
                ed4.g(e, true);
                ed4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
                G1(bundle, auth_sentcode, "SAFETYNET_JSON_EXCEPTION");
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public final void u1(TLRPC.TL_error tL_error, String str, String str2, String str3) {
        x1(false, true);
        if (tL_error == null) {
            if (str == null || str2 == null || str3 == null) {
                I1(0, true, null, true);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("phoneFormated", str);
            bundle.putString("phoneHash", str2);
            bundle.putString("code", str3);
            I1(5, true, bundle, false);
            return;
        }
        if (tL_error.text.equals("2FA_RECENT_CONFIRM")) {
            y1(xd6.M0(2131745790, null), xd6.M0(2131745834, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            y1(xd6.M0(2131745790, null), tL_error.text);
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("phoneFormated", str);
        bundle2.putString("phoneHash", str2);
        bundle2.putString("code", str3);
        bundle2.putInt("startTime", ConnectionsManager.getInstance(this.currentAccount).getCurrentTime());
        bundle2.putInt("waitTime", Utilities.z(tL_error.text.replace("2FA_CONFIRM_WAIT_", "")).intValue());
        I1(8, true, bundle2, false);
    }

    public final void v1(String str, String str2, String str3) {
        A1(0, true);
        TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
        deleteaccount.reason = "Forgot password";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(deleteaccount, new au0(this, str, str2, str3), 10);
    }

    public final void x1(boolean z, boolean z2) {
        id idVar;
        if (this.Q != 0) {
            if (z) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Q, true);
            }
            this.Q = 0;
        }
        if (this.G == 1 && (idVar = this.S) != null) {
            idVar.dismiss();
            this.S = null;
        }
        K1(false, z2, false);
    }

    public final void y1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        id idVar = alertDialog$Builder.a;
        idVar.S = str;
        idVar.U = str2;
        alertDialog$Builder.j(xd6.M0(2131747550, "OK"), null);
        showDialog(idVar);
    }

    public ak6() {
        super(null);
        this.b = new xqa[19];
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
