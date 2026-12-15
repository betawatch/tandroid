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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class lo6 extends e implements ov7 {
    public static final short C0;
    public boolean A0;
    public dl6 B0;
    public boolean E;
    public boolean F;
    public byte G;
    public String H;
    public Bundle I;
    public TLRPC.TL_auth_sentCode J;
    public boolean K;
    public final AnimatorSet[] L;
    public AnimatorSet M;
    public edc N;
    public wt4 O;
    public cn9 P;
    public int Q;
    public final boolean[] R;
    public de S;
    public ka1 T;
    public bo6 U;
    public ImageView V;
    public RadialProgressView W;
    public ImageView X;
    public i69 Y;
    public LinearLayout Z;
    public int a;
    public t86 a0;
    public final twa[] b;
    public boolean b0;
    public f83 c;
    public ao6 c0;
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
    public sz5 s0;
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
        C0 = hoa.o() <= 1 ? (short) 150 : (short) 100;
    }

    public lo6(int i) {
        super(null);
        this.b = new twa[19];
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

    public static void B1(e eVar, String str, lp3 lp3Var, boolean z) {
        List list;
        if (eVar == null || eVar.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getParentActivity());
        de deVar = alertDialog$Builder.a;
        if (z) {
            deVar.S = ii6.M0(2131745710, null);
            deVar.U = ii6.M0(2131753711, "BannedPhoneNumber");
        } else if (lp3Var == null || (list = (List) lp3Var.d) == null || list.isEmpty() || ((x03) lp3Var.b) == null) {
            deVar.S = ii6.M0(2131745710, null);
            deVar.U = ii6.M0(2131748900, null);
        } else {
            Iterator it = ((List) lp3Var.d).iterator();
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            while (it.hasNext()) {
                int length = ((String) it.next()).replace(" ", "").length();
                if (length < i) {
                    i = length;
                }
            }
            if (wf8.i(str, false).length() - ((x03) lp3Var.b).c.length() < i) {
                deVar.S = ii6.M0(2131742314, null);
                deVar.U = bm.V2(ii6.a0("ShortNumberInfo", null, 2131744990, ((x03) lp3Var.b).a, (String) lp3Var.c));
            } else {
                deVar.S = ii6.M0(2131745710, null);
                deVar.U = ii6.M0(2131748900, null);
            }
        }
        alertDialog$Builder.h(ii6.M0(2131753048, "BotHelp"), new vh(str, eVar, z));
        alertDialog$Builder.j(ii6.M0(2131747473, "OK"), null);
        eVar.showDialog(deVar);
    }

    public static void F1(View view, boolean z) {
        try {
            view.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bm.D3(3.5f, view, null);
        if (z && (view instanceof y28)) {
            Runnable runnable = (Runnable) view.getTag(R.id.timeout_callback);
            if (runnable != null) {
                view.removeCallbacks(runnable);
            }
            y28 y28Var = (y28) view;
            AtomicReference atomicReference = new AtomicReference();
            EditText attachedEditText = y28Var.getAttachedEditText();
            b00 b00Var = new b00(attachedEditText, atomicReference, false, (byte) 5);
            y28Var.a(1.0f);
            hb5 hb5Var = new hb5(y28Var, view, attachedEditText, b00Var, (byte) 16);
            atomicReference.set(hb5Var);
            view.postDelayed(hb5Var, 2000L);
            view.setTag(R.id.timeout_callback, hb5Var);
            if (attachedEditText != null) {
                attachedEditText.addTextChangedListener(b00Var);
            }
        }
    }

    public static void I1(Bundle bundle, SharedPreferences.Editor editor, String str) {
        for (String str2 : bundle.keySet()) {
            Object obj = bundle.get(str2);
            if (obj instanceof String) {
                if (str != null) {
                    editor.putString(jo4.x(str, "_|_", str2), (String) obj);
                } else {
                    editor.putString(str2, (String) obj);
                }
            } else if (obj instanceof Integer) {
                if (str != null) {
                    editor.putInt(jo4.x(str, "_|_", str2), ((Integer) obj).intValue());
                } else {
                    editor.putInt(str2, ((Integer) obj).intValue());
                }
            } else if (obj instanceof Boolean) {
                if (str != null) {
                    editor.putBoolean(jo4.x(str, "_|_", str2), ((Boolean) obj).booleanValue());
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
                imageView.setBackground(eyb.c0(i, 1, -1));
            } else if (i != i2) {
                eyb.F1(background, i, true);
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
            cg4.g(e, true);
            return null;
        }
    }

    public final void A1(String str, String str2) {
        if (str2 == null || getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        de deVar = alertDialog$Builder.a;
        deVar.S = str;
        deVar.U = str2;
        alertDialog$Builder.j(ii6.M0(2131747473, "OK"), null);
        showDialog(deVar);
    }

    public final void C1(int i, boolean z) {
        if (this.G != 1 || i != 0) {
            this.Q = i;
            N1(true, z, false);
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

    public final void D1(TLRPC.TL_auth_authorization tL_auth_authorization, boolean z) {
        mj7.s1(this.currentAccount).O();
        ConnectionsManager.getInstance(this.currentAccount).setUserId(tL_auth_authorization.user.id);
        glc.h(this.currentAccount).b();
        mj7.s1(this.currentAccount).O();
        glc.h(this.currentAccount).V = this.E;
        glc.h(this.currentAccount).v(tL_auth_authorization.user);
        glc.h(this.currentAccount).u(true);
        am7 a0 = am7.a0(this.currentAccount);
        a0.a.b(new al7(a0, true, 1 == true ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_auth_authorization.user);
        am7.a0(this.currentAccount).q1(arrayList, null, true, true);
        mj7.s1(this.currentAccount).j4(tL_auth_authorization.user, false, false);
        by2 r = by2.r(this.currentAccount);
        r.a = null;
        Utilities.e.b(new hx2(r, (byte) 0));
        Utilities.d.b(new yg7(mj7.s1(this.currentAccount), (byte) 9));
        ConnectionsManager.getInstance(this.currentAccount).updateDcSettings();
        Utilities.d.b(new rua(tua.b(this.currentAccount), (byte) 3));
        mj7.s1(this.currentAccount).a3(true);
        mj7.s1(this.currentAccount).p3();
        mj7.s1(this.currentAccount).K(false);
        byte[] bArr = tL_auth_authorization.future_auth_token;
        if (bArr != null) {
            boolean z2 = o21.a;
            cg4.b("saveLogInToken ".concat(new String(bArr, StandardCharsets.UTF_8)));
            ArrayList b = z50.b();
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
            cg4.b("onAuthSuccess future_auth_token is empty");
        }
        if (z) {
            mj7 s1 = mj7.s1(this.currentAccount);
            s1.W1.put(0, true);
            s1.X1.put(0, true);
        }
        qy6.d0(this.currentAccount).e1("tg_placeholders_android", false, true);
        boolean z3 = tL_auth_authorization.setup_password_required;
        int i3 = tL_auth_authorization.otherwise_relogin_days;
        if (getParentActivity() != null) {
            bm.n3(getParentActivity(), false);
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
                nwa nwaVar = externalActionActivity.e;
                if (nwaVar != null) {
                    nwaVar.setVisibility(0);
                    return;
                }
                return;
            }
            return;
        }
        if (this.y) {
            this.y = false;
            this.r0 = true;
            ((LaunchActivity) getParentActivity()).O0(this.currentAccount, new j94((byte) 2, z));
            this.r0 = false;
            finishFragment();
            return;
        }
        if (z && z3) {
            vhc vhcVar = new vhc(6, null);
            vhcVar.J = i3;
            vhcVar.K = true;
            presentFragment(vhcVar, true);
        } else {
            Bundle j = zu2.j("afterSignup", z);
            zp6 zp6Var = new zp6();
            zp6Var.u0(j);
            presentFragment(zp6Var, true);
        }
        sv7.f(this.currentAccount).k(sv7.l0, new Object[0]);
        ii6.D0().V0(this.currentAccount, true);
        zm9.a0(true);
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
            String M0 = ii6.M0(2131744392, "StopLoadingTitle");
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            deVar.U = ii6.M0(2131744393, "StopLoading");
            alertDialog$Builder.j(ii6.M0(2131742767, "WaitMore"), null);
            alertDialog$Builder.g(ii6.M0(2131744401, "Stop"), new fl6(this, (byte) 0));
            showDialog(deVar);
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
            twa twaVar = this.b[i2];
            if (twaVar instanceof ko6) {
                int i3 = ko6.i0;
                ((ko6) twaVar).s();
            }
        }
    }

    public final void H1(String str, TLRPC.auth_SentCode auth_sentcode) {
        if (this.fragmentView == null) {
            this.s0 = new sz5(this, str, auth_sentcode, (byte) 22);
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
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_resendCode, new oz3(this, bundle, (byte) 19), 10);
        }
    }

    public final void K1(boolean z, boolean z2) {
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
            duration.setInterpolator(f73.f);
            this.d.addUpdateListener(new el6(this, b));
            this.d.addListener(new nl6(this, b));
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
        duration2.setInterpolator(ew3.e);
        byte b2 = 1;
        this.d.addUpdateListener(new el6(this, b2));
        this.d.addListener(new nl6(this, b2));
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
        twa[] twaVarArr = this.b;
        if (!z) {
            this.V.setVisibility((twaVarArr[i].b() || this.y) ? 0 : 8);
            twaVarArr[this.a].setVisibility(8);
            twaVarArr[this.a].g();
            this.a = i;
            twaVarArr[i].m(bundle, false);
            twaVarArr[i].setVisibility(0);
            setParentActivityTitle(twaVarArr[i].getHeaderName());
            twaVarArr[i].j();
            K1(twaVarArr[i].a(), false);
            return;
        }
        twa twaVar = twaVarArr[this.a];
        twa twaVar2 = twaVarArr[i];
        this.a = i;
        this.V.setVisibility((twaVar2.b() || this.y) ? 0 : 8);
        twaVar2.m(bundle, false);
        setParentActivityTitle(twaVar2.getHeaderName());
        twaVar2.j();
        Point point = bm.q;
        int i2 = point.x;
        if (z2) {
            i2 = -i2;
        }
        twaVar2.setX(i2);
        twaVar2.setVisibility(0);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new nx(this, z3, twaVar, b));
        Property property = View.TRANSLATION_X;
        int i3 = point.x;
        if (!z2) {
            i3 = -i3;
        }
        animatorSet.playTogether(ObjectAnimator.ofFloat(twaVar, (Property<twa, Float>) property, i3), ObjectAnimator.ofFloat(twaVar2, (Property<twa, Float>) property, 0.0f));
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
        K1(twaVar2.a(), true);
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
            int i = sv7.f2;
            if (z3) {
                timeInterpolator = null;
            } else if (z) {
                timeInterpolator = bm.F;
                i = sv7.d3;
            } else {
                timeInterpolator = bm.G;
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
            bm.f3(new il6(this, z, z2, z3));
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
                    il6 il6Var = new il6(this, z4 ? 1 : 0, z, z2);
                    runnableArr[z4 ? 1 : 0] = il6Var;
                    bm.g3(il6Var, 2000L);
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
            ofFloat.addListener(new gj4((byte) 12, this, z));
            ofFloat.addUpdateListener(new el6(this, (byte) 2));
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
        return bm.H3(view);
    }

    public final void P1(boolean z, boolean z2) {
        if (z == this.A0) {
            return;
        }
        dl6 dl6Var = this.B0;
        if (dl6Var != null) {
            bm.r(dl6Var);
            this.B0 = null;
        }
        this.A0 = z;
        this.X.clearAnimation();
        ImageView imageView = this.X;
        if (z2) {
            imageView.setVisibility(0);
            this.X.animate().alpha(z ? 1.0f : 0.0f).withEndAction(new elc((byte) 26, this, z)).start();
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
        String M0 = ii6.M0(2131745736, "ResetMyAccountWarningText");
        de deVar = alertDialog$Builder.a;
        deVar.U = M0;
        deVar.S = ii6.M0(2131745738, "ResetMyAccountWarning");
        alertDialog$Builder.j(ii6.M0(2131745737, "ResetMyAccountWarningReset"), new mu((Object) this, (Object) str, (Object) str2, (Object) str3, (byte) 14));
        alertDialog$Builder.g(ii6.M0(2131752564, "Cancel"), null);
        showDialog(deVar);
    }

    public final void R1() {
        this.fragmentView.setBackgroundColor(eyb.v0(null, eyb.X5, false));
        ImageView imageView = this.V;
        int i = eyb.A6;
        int v0 = eyb.v0(null, i, false);
        n1(imageView, v0, this.v0, PorterDuff.Mode.SRC_ATOP);
        this.v0 = v0;
        ImageView imageView2 = this.V;
        int i2 = eyb.c6;
        int v02 = eyb.v0(null, i2, false);
        o1(imageView2, v02, this.w0);
        this.w0 = v02;
        int v03 = eyb.v0(null, i, false);
        if (v03 != this.x0 || this.Y.getColorFilter() == null) {
            this.Y.setColorFilter(new PorterDuffColorFilter(v03, PorterDuff.Mode.SRC_IN));
            this.x0 = v03;
        }
        ImageView imageView3 = this.X;
        int v04 = eyb.v0(null, i2, false);
        o1(imageView3, v04, this.y0);
        this.y0 = v04;
        RadialProgressView radialProgressView = this.W;
        int i3 = eyb.J9;
        radialProgressView.setProgressColor(eyb.v0(null, i3, false));
        this.O.updateColors();
        this.N.setColor(eyb.v0(null, eyb.I9, false));
        this.N.setBackgroundColor(eyb.v0(null, i3, false));
        for (twa twaVar : this.b) {
            twaVar.updateColors();
        }
        f83 f83Var = this.c;
        d83 d83Var = f83Var.a;
        int v05 = eyb.v0(null, eyb.A6, false);
        if (v05 != f83Var.s || d83Var.getColorFilter() == null) {
            f83Var.s = v05;
            d83Var.setColorFilter(v05, PorterDuff.Mode.SRC_ATOP);
        }
        int v06 = eyb.v0(null, eyb.c6, false);
        int o = hp2.o(v06, 30);
        boolean z = v06 != f83Var.w;
        f83Var.w = v06;
        int i4 = 0;
        while (true) {
            View[] viewArr = f83Var.c;
            if (i4 >= viewArr.length) {
                break;
            }
            View view = viewArr[i4];
            if (view != null) {
                if (view.getBackground() == null) {
                    f83.a(i4, view);
                } else if (z) {
                    eyb.F1(view.getBackground(), v06, false);
                    eyb.F1(view.getBackground(), o, true);
                }
                if (view instanceof e83) {
                    ((e83) view).updateColors();
                }
            }
            i4++;
        }
        ao6 ao6Var = this.c0;
        if (ao6Var != null) {
            int i5 = ao6.G;
            ao6Var.b();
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
                if ((!getMessagesController().n3 || hoa.v1.isEmpty()) && !z5) {
                    P1(false, z);
                    return;
                }
                this.Y.b(true, z4, z);
                if (this.A0) {
                    return;
                }
                dl6 dl6Var = this.B0;
                if (dl6Var != null) {
                    bm.r(dl6Var);
                }
                this.A0 = true;
                dl6 dl6Var2 = new dl6(this, b);
                this.B0 = dl6Var2;
                bm.g3(dl6Var2, 5000L);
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
                    cg4.g(e, true);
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
                    cg4.g(e2, true);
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
        twa[] twaVarArr;
        int i;
        twa[] twaVarArr2;
        sz5 sz5Var;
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
        this.actionBar.setActionBarMenuOnItemClick(new oy5(this, b2));
        this.K = false;
        boolean[] zArr = this.R;
        final byte b3 = 1;
        zArr[0] = true;
        zArr[1] = false;
        ka1 ka1Var = new ka1(b2, context, this);
        this.T = ka1Var;
        ka1Var.setDelegate(new gx0(this, b3));
        this.fragmentView = this.T;
        jd jdVar = new jd(this, context, (byte) 4);
        jdVar.setFillViewport(true);
        this.T.addView(jdVar, j3f.c(-1.0f, -1));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z = linearLayout;
        linearLayout.setOrientation(1);
        jdVar.addView(this.Z, j3f.x(-1, -2, 51));
        Space space = new Space(context);
        this.p0 = space;
        space.setMinimumHeight(bm.R1() ? 0 : bm.m);
        this.Z.addView(this.p0);
        t86 t86Var = new t86(b3, context, this);
        this.a0 = t86Var;
        this.Z.addView(t86Var, j3f.l(1.0f, -1, 0));
        f83 f83Var = new f83(context);
        this.c = f83Var;
        f83Var.setViewToFindFocus(this.a0);
        this.Z.addView(this.c, j3f.o(-1, sv7.G3));
        ko6 ko6Var = new ko6(this, context);
        twa[] twaVarArr3 = this.b;
        twaVarArr3[0] = ko6Var;
        twaVarArr3[1] = new pn6(this, context, 1);
        final byte b4 = 2;
        twaVarArr3[2] = new pn6(this, context, 2);
        twaVarArr3[3] = new pn6(this, context, 3);
        twaVarArr3[4] = new pn6(this, context, 4);
        twaVarArr3[5] = new ym6(this, context);
        byte b5 = 6;
        twaVarArr3[6] = new gm6(this, context);
        twaVarArr3[7] = new rm6(this, context);
        twaVarArr3[8] = new zm6(this, context);
        twaVarArr3[9] = new dm6(this, context, 0);
        twaVarArr3[10] = new dm6(this, context, 1);
        twaVarArr3[11] = new pn6(this, context, 11);
        twaVarArr3[12] = new bn6(this, context);
        twaVarArr3[13] = new yl6(this, context, true);
        twaVarArr3[14] = new yl6(this, context, false);
        twaVarArr3[15] = new pn6(this, context, 15);
        twaVarArr3[16] = new nm6(this, context, 16);
        twaVarArr3[17] = new nm6(this, context, 17);
        int i3 = 18;
        twaVarArr3[18] = new vn6(this, context);
        int i4 = 0;
        while (i4 < twaVarArr3.length) {
            twaVarArr3[i4].setVisibility(i4 == 0 ? 0 : 8);
            this.a0.addView(twaVarArr3[i4], j3f.d(-1, -1.0f, 17, bm.R1() ? 26.0f : 18.0f, i4 != i3 ? 30.0f : 0.0f, bm.R1() ? 26.0f : 18.0f, 0.0f));
            i4++;
            i3 = 18;
        }
        Bundle y1 = this.G == 0 ? y1(this.currentAccount, this.y) : null;
        if (y1 != null && ((i2 = y1.getInt("currentViewNum", 0)) < 0 || i2 >= twaVarArr3.length)) {
            y1 = null;
        }
        if (y1 != null) {
            this.a = y1.getInt("currentViewNum", 0);
            this.E = y1.getInt("syncContacts", 1) == 1;
            int i5 = this.a;
            if (i5 < 1 || i5 > 4) {
                twaVarArr = twaVarArr3;
                if (i5 != 6) {
                    if (i5 == 7 && ((rm6) twaVarArr[7]).h == null) {
                        this.a = 0;
                        p1();
                        y1 = null;
                    }
                    wt4 wt4Var = new wt4(this.resourceProvider, context, false);
                    this.O = wt4Var;
                    wt4Var.e(zArr[0], false);
                    this.P = new cn9(this.O);
                    this.T.addView(this.O, j3f.d(56, 56.0f, (!ii6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                    this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                        public final /* synthetic */ lo6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b;
                            lo6 lo6Var = this.b;
                            switch (b6) {
                                case 0:
                                    lo6Var.E1();
                                    break;
                                case 1:
                                    if (lo6Var.onBackPressed(true)) {
                                        lo6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    yj3 yj3Var = lo6Var.h0;
                                    if (yj3Var != null) {
                                        yj3Var.run();
                                    }
                                    lo6Var.finishFragment();
                                    break;
                                default:
                                    lo6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    ((nza) this.P.c).b(new p20(this, b5));
                    ImageView imageView = new ImageView(context);
                    this.V = imageView;
                    imageView.setImageResource(R.drawable.ic_ab_back);
                    this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                        public final /* synthetic */ lo6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b6 = b3;
                            lo6 lo6Var = this.b;
                            switch (b6) {
                                case 0:
                                    lo6Var.E1();
                                    break;
                                case 1:
                                    if (lo6Var.onBackPressed(true)) {
                                        lo6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    yj3 yj3Var = lo6Var.h0;
                                    if (yj3Var != null) {
                                        yj3Var.run();
                                    }
                                    lo6Var.finishFragment();
                                    break;
                                default:
                                    lo6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.V.setContentDescription(ii6.M0(2131754874, null));
                    int M = bm.M(4.0f);
                    this.V.setPadding(M, M, M, M);
                    this.T.addView(this.V, j3f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                    if (this.h0 != null) {
                        TextView textView = new TextView(context);
                        this.i0 = textView;
                        textView.setGravity(19);
                        this.i0.setTextSize(1, 15.0f);
                        this.i0.setLineSpacing(bm.M(2.0f), 1.0f);
                        this.i0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                        this.i0.setText(ii6.M0(2131742274, null));
                        gzb.X(this.i0, eyb.k6, null);
                        this.T.addView(this.i0, j3f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                            public final /* synthetic */ lo6 b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                byte b6 = b4;
                                lo6 lo6Var = this.b;
                                switch (b6) {
                                    case 0:
                                        lo6Var.E1();
                                        break;
                                    case 1:
                                        if (lo6Var.onBackPressed(true)) {
                                            lo6Var.finishFragment();
                                            break;
                                        }
                                        break;
                                    case 2:
                                        yj3 yj3Var = lo6Var.h0;
                                        if (yj3Var != null) {
                                            yj3Var.run();
                                        }
                                        lo6Var.finishFragment();
                                        break;
                                    default:
                                        lo6Var.presentFragment(new ProxyListActivity());
                                        break;
                                }
                            }
                        });
                    }
                    ImageView imageView2 = new ImageView(context);
                    this.X = imageView2;
                    i69 i69Var = new i69(context);
                    this.Y = i69Var;
                    imageView2.setImageDrawable(i69Var);
                    final byte b6 = 3;
                    this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                        public final /* synthetic */ lo6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b6;
                            lo6 lo6Var = this.b;
                            switch (b62) {
                                case 0:
                                    lo6Var.E1();
                                    break;
                                case 1:
                                    if (lo6Var.onBackPressed(true)) {
                                        lo6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    yj3 yj3Var = lo6Var.h0;
                                    if (yj3Var != null) {
                                        yj3Var.run();
                                    }
                                    lo6Var.finishFragment();
                                    break;
                                default:
                                    lo6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                    this.X.setAlpha(0.0f);
                    this.X.setVisibility(8);
                    this.T.addView(this.X, j3f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                    S1(false, true);
                    RadialProgressView radialProgressView = new RadialProgressView(context, null);
                    this.W = radialProgressView;
                    radialProgressView.setSize(bm.M(20.0f));
                    this.W.setAlpha(0.0f);
                    this.W.setScaleX(0.1f);
                    this.W.setScaleY(0.1f);
                    this.T.addView(this.W, j3f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    edc edcVar = new edc(context);
                    this.N = edcVar;
                    edcVar.setTransformType(0);
                    this.N.setProgress(1.0f);
                    this.N.setDrawBackground(false);
                    this.O.setContentDescription(ii6.M0(2131751313, null));
                    this.O.addView(this.N, j3f.e(56, 56, 17));
                    this.O.a(this.N);
                    if (y1 != null) {
                    }
                    i = 0;
                    twaVarArr2 = twaVarArr;
                    while (i < twaVarArr2.length) {
                    }
                    this.f = false;
                    R1();
                    if (this.G == 1) {
                    }
                    sz5Var = this.s0;
                    if (sz5Var != null) {
                    }
                    return this.fragmentView;
                }
                if (((gm6) twaVarArr[6]).n == null) {
                    this.a = 0;
                    p1();
                    y1 = null;
                }
                wt4 wt4Var2 = new wt4(this.resourceProvider, context, false);
                this.O = wt4Var2;
                wt4Var2.e(zArr[0], false);
                this.P = new cn9(this.O);
                this.T.addView(this.O, j3f.d(56, 56.0f, (!ii6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                    public final /* synthetic */ lo6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b;
                        lo6 lo6Var = this.b;
                        switch (b62) {
                            case 0:
                                lo6Var.E1();
                                break;
                            case 1:
                                if (lo6Var.onBackPressed(true)) {
                                    lo6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = lo6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                lo6Var.finishFragment();
                                break;
                            default:
                                lo6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((nza) this.P.c).b(new p20(this, b5));
                ImageView imageView3 = new ImageView(context);
                this.V = imageView3;
                imageView3.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                    public final /* synthetic */ lo6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b62 = b3;
                        lo6 lo6Var = this.b;
                        switch (b62) {
                            case 0:
                                lo6Var.E1();
                                break;
                            case 1:
                                if (lo6Var.onBackPressed(true)) {
                                    lo6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = lo6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                lo6Var.finishFragment();
                                break;
                            default:
                                lo6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(ii6.M0(2131754874, null));
                int M2 = bm.M(4.0f);
                this.V.setPadding(M2, M2, M2, M2);
                this.T.addView(this.V, j3f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.h0 != null && !this.j0 && this.k0) {
                    TextView textView2 = new TextView(context);
                    this.i0 = textView2;
                    textView2.setGravity(19);
                    this.i0.setTextSize(1, 15.0f);
                    this.i0.setLineSpacing(bm.M(2.0f), 1.0f);
                    this.i0.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
                    this.i0.setText(ii6.M0(2131742274, null));
                    gzb.X(this.i0, eyb.k6, null);
                    this.T.addView(this.i0, j3f.d(-2, 30.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                    this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                        public final /* synthetic */ lo6 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            byte b62 = b4;
                            lo6 lo6Var = this.b;
                            switch (b62) {
                                case 0:
                                    lo6Var.E1();
                                    break;
                                case 1:
                                    if (lo6Var.onBackPressed(true)) {
                                        lo6Var.finishFragment();
                                        break;
                                    }
                                    break;
                                case 2:
                                    yj3 yj3Var = lo6Var.h0;
                                    if (yj3Var != null) {
                                        yj3Var.run();
                                    }
                                    lo6Var.finishFragment();
                                    break;
                                default:
                                    lo6Var.presentFragment(new ProxyListActivity());
                                    break;
                            }
                        }
                    });
                }
                ImageView imageView22 = new ImageView(context);
                this.X = imageView22;
                i69 i69Var2 = new i69(context);
                this.Y = i69Var2;
                imageView22.setImageDrawable(i69Var2);
                final byte b62 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                    public final /* synthetic */ lo6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b62;
                        lo6 lo6Var = this.b;
                        switch (b622) {
                            case 0:
                                lo6Var.E1();
                                break;
                            case 1:
                                if (lo6Var.onBackPressed(true)) {
                                    lo6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = lo6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                lo6Var.finishFragment();
                                break;
                            default:
                                lo6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, j3f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                S1(false, true);
                RadialProgressView radialProgressView2 = new RadialProgressView(context, null);
                this.W = radialProgressView2;
                radialProgressView2.setSize(bm.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, j3f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                edc edcVar2 = new edc(context);
                this.N = edcVar2;
                edcVar2.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(ii6.M0(2131751313, null));
                this.O.addView(this.N, j3f.e(56, 56, 17));
                this.O.a(this.N);
                if (y1 != null) {
                    this.f = true;
                }
                i = 0;
                twaVarArr2 = twaVarArr;
                while (i < twaVarArr2.length) {
                    twa twaVar = twaVarArr2[i];
                    if (y1 != null) {
                        if (i < 1 || i > 4) {
                            twaVar.k(y1);
                        } else if (i == this.a) {
                            twaVar.k(y1);
                        }
                    }
                    if (this.a == i) {
                        this.V.setVisibility((twaVar.b() || this.y || this.G == 2) ? 0 : 8);
                        twaVar.setVisibility(0);
                        twaVar.j();
                        K1(twaVar.a(), false);
                        this.K = false;
                        M1(i == 0 || i == 5 || i == 6 || i == 9 || i == 10 || i == 12, false);
                        if (i == 1 || i == 2 || i == 3 || i == 4) {
                            this.K = true;
                        }
                    } else if (twaVar.getVisibility() != 8) {
                        twaVar.setVisibility(8);
                        twaVar.g();
                    }
                    i++;
                }
                this.f = false;
                R1();
                if (this.G == 1) {
                    r1(this.I, this.J, false);
                }
                sz5Var = this.s0;
                if (sz5Var != null) {
                    this.s0 = null;
                    sz5Var.run();
                }
                return this.fragmentView;
            }
            int i6 = y1.getInt("open");
            if (i6 != 0) {
                twaVarArr = twaVarArr3;
                if (Math.abs((System.currentTimeMillis() / 1000) - i6) >= 86400) {
                    this.a = 0;
                    p1();
                    y1 = null;
                }
                wt4 wt4Var22 = new wt4(this.resourceProvider, context, false);
                this.O = wt4Var22;
                wt4Var22.e(zArr[0], false);
                this.P = new cn9(this.O);
                this.T.addView(this.O, j3f.d(56, 56.0f, (!ii6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
                this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                    public final /* synthetic */ lo6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b;
                        lo6 lo6Var = this.b;
                        switch (b622) {
                            case 0:
                                lo6Var.E1();
                                break;
                            case 1:
                                if (lo6Var.onBackPressed(true)) {
                                    lo6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = lo6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                lo6Var.finishFragment();
                                break;
                            default:
                                lo6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                ((nza) this.P.c).b(new p20(this, b5));
                ImageView imageView32 = new ImageView(context);
                this.V = imageView32;
                imageView32.setImageResource(R.drawable.ic_ab_back);
                this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                    public final /* synthetic */ lo6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b622 = b3;
                        lo6 lo6Var = this.b;
                        switch (b622) {
                            case 0:
                                lo6Var.E1();
                                break;
                            case 1:
                                if (lo6Var.onBackPressed(true)) {
                                    lo6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = lo6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                lo6Var.finishFragment();
                                break;
                            default:
                                lo6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.V.setContentDescription(ii6.M0(2131754874, null));
                int M22 = bm.M(4.0f);
                this.V.setPadding(M22, M22, M22, M22);
                this.T.addView(this.V, j3f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
                if (this.h0 != null) {
                }
                ImageView imageView222 = new ImageView(context);
                this.X = imageView222;
                i69 i69Var22 = new i69(context);
                this.Y = i69Var22;
                imageView222.setImageDrawable(i69Var22);
                final byte b622 = 3;
                this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
                    public final /* synthetic */ lo6 b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        byte b6222 = b622;
                        lo6 lo6Var = this.b;
                        switch (b6222) {
                            case 0:
                                lo6Var.E1();
                                break;
                            case 1:
                                if (lo6Var.onBackPressed(true)) {
                                    lo6Var.finishFragment();
                                    break;
                                }
                                break;
                            case 2:
                                yj3 yj3Var = lo6Var.h0;
                                if (yj3Var != null) {
                                    yj3Var.run();
                                }
                                lo6Var.finishFragment();
                                break;
                            default:
                                lo6Var.presentFragment(new ProxyListActivity());
                                break;
                        }
                    }
                });
                this.X.setAlpha(0.0f);
                this.X.setVisibility(8);
                this.T.addView(this.X, j3f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
                S1(false, true);
                RadialProgressView radialProgressView22 = new RadialProgressView(context, null);
                this.W = radialProgressView22;
                radialProgressView22.setSize(bm.M(20.0f));
                this.W.setAlpha(0.0f);
                this.W.setScaleX(0.1f);
                this.W.setScaleY(0.1f);
                this.T.addView(this.W, j3f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
                edc edcVar22 = new edc(context);
                this.N = edcVar22;
                edcVar22.setTransformType(0);
                this.N.setProgress(1.0f);
                this.N.setDrawBackground(false);
                this.O.setContentDescription(ii6.M0(2131751313, null));
                this.O.addView(this.N, j3f.e(56, 56, 17));
                this.O.a(this.N);
                if (y1 != null) {
                }
                i = 0;
                twaVarArr2 = twaVarArr;
                while (i < twaVarArr2.length) {
                }
                this.f = false;
                R1();
                if (this.G == 1) {
                }
                sz5Var = this.s0;
                if (sz5Var != null) {
                }
                return this.fragmentView;
            }
        }
        twaVarArr = twaVarArr3;
        wt4 wt4Var222 = new wt4(this.resourceProvider, context, false);
        this.O = wt4Var222;
        wt4Var222.e(zArr[0], false);
        this.P = new cn9(this.O);
        this.T.addView(this.O, j3f.d(56, 56.0f, (!ii6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f));
        this.O.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
            public final /* synthetic */ lo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b;
                lo6 lo6Var = this.b;
                switch (b6222) {
                    case 0:
                        lo6Var.E1();
                        break;
                    case 1:
                        if (lo6Var.onBackPressed(true)) {
                            lo6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        yj3 yj3Var = lo6Var.h0;
                        if (yj3Var != null) {
                            yj3Var.run();
                        }
                        lo6Var.finishFragment();
                        break;
                    default:
                        lo6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        ((nza) this.P.c).b(new p20(this, b5));
        ImageView imageView322 = new ImageView(context);
        this.V = imageView322;
        imageView322.setImageResource(R.drawable.ic_ab_back);
        this.V.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
            public final /* synthetic */ lo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b6222 = b3;
                lo6 lo6Var = this.b;
                switch (b6222) {
                    case 0:
                        lo6Var.E1();
                        break;
                    case 1:
                        if (lo6Var.onBackPressed(true)) {
                            lo6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        yj3 yj3Var = lo6Var.h0;
                        if (yj3Var != null) {
                            yj3Var.run();
                        }
                        lo6Var.finishFragment();
                        break;
                    default:
                        lo6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.V.setContentDescription(ii6.M0(2131754874, null));
        int M222 = bm.M(4.0f);
        this.V.setPadding(M222, M222, M222, M222);
        this.T.addView(this.V, j3f.d(32, 32.0f, 51, 16.0f, 16.0f, 0.0f, 0.0f));
        if (this.h0 != null) {
        }
        ImageView imageView2222 = new ImageView(context);
        this.X = imageView2222;
        i69 i69Var222 = new i69(context);
        this.Y = i69Var222;
        imageView2222.setImageDrawable(i69Var222);
        final byte b6222 = 3;
        this.X.setOnClickListener(new View.OnClickListener(this) { // from class: ll6
            public final /* synthetic */ lo6 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                byte b62222 = b6222;
                lo6 lo6Var = this.b;
                switch (b62222) {
                    case 0:
                        lo6Var.E1();
                        break;
                    case 1:
                        if (lo6Var.onBackPressed(true)) {
                            lo6Var.finishFragment();
                            break;
                        }
                        break;
                    case 2:
                        yj3 yj3Var = lo6Var.h0;
                        if (yj3Var != null) {
                            yj3Var.run();
                        }
                        lo6Var.finishFragment();
                        break;
                    default:
                        lo6Var.presentFragment(new ProxyListActivity());
                        break;
                }
            }
        });
        this.X.setAlpha(0.0f);
        this.X.setVisibility(8);
        this.T.addView(this.X, j3f.d(32, 32.0f, 53, 16.0f, 16.0f, 16.0f, 16.0f));
        S1(false, true);
        RadialProgressView radialProgressView222 = new RadialProgressView(context, null);
        this.W = radialProgressView222;
        radialProgressView222.setSize(bm.M(20.0f));
        this.W.setAlpha(0.0f);
        this.W.setScaleX(0.1f);
        this.W.setScaleY(0.1f);
        this.T.addView(this.W, j3f.d(32, 32.0f, 53, 0.0f, 16.0f, 16.0f, 0.0f));
        edc edcVar222 = new edc(context);
        this.N = edcVar222;
        edcVar222.setTransformType(0);
        this.N.setProgress(1.0f);
        this.N.setDrawBackground(false);
        this.O.setContentDescription(ii6.M0(2131751313, null));
        this.O.addView(this.N, j3f.e(56, 56, 17));
        this.O.a(this.N);
        if (y1 != null) {
        }
        i = 0;
        twaVarArr2 = twaVarArr;
        while (i < twaVarArr2.length) {
        }
        this.f = false;
        R1();
        if (this.G == 1) {
        }
        sz5Var = this.s0;
        if (sz5Var != null) {
        }
        return this.fragmentView;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.V1) {
            S1(true, false);
            return;
        }
        if (i == sv7.u1 && this.k0) {
            mj7 messagesController = getMessagesController();
            if (messagesController.x3.contains("SETUP_LOGIN_EMAIL") || messagesController.x3.contains("SETUP_LOGIN_EMAIL_NOSKIP")) {
                return;
            }
            finishFragment();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        return laf.a(new b20(this, (byte) 9), eyb.A6, eyb.x6, eyb.B6, eyb.c6, eyb.J9, eyb.I9, eyb.e6, eyb.f6, eyb.C6, eyb.k7, eyb.s6, eyb.c7, eyb.k6, eyb.Fi, eyb.K9, eyb.j7, eyb.D6, eyb.S6, eyb.Q6, eyb.R6, eyb.b5, eyb.k5, eyb.d5);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hp2.h(eyb.v0(null, eyb.X5, true)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.k0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        ym6 ym6Var = (ym6) this.b[5];
        if (ym6Var != null) {
            ym6Var.N.h(i, i2, intent);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        if (!this.k0 || this.a != 12) {
            int i = this.a;
            twa[] twaVarArr = this.b;
            if (i == 0 || (this.G == 3 && i == 12)) {
                if (z) {
                    for (twa twaVar : twaVarArr) {
                        if (twaVar != null) {
                            twaVar.f();
                        }
                    }
                    p1();
                }
                return true;
            }
            if (i == 6) {
                if (z) {
                    twaVarArr[i].c(true);
                    L1(0, true, null, true);
                    return false;
                }
            } else if (i == 7 || i == 8) {
                if (z) {
                    twaVarArr[i].c(true);
                    L1(6, true, null, true);
                }
            } else if ((i >= 1 && i <= 4) || i == 11 || i == 15) {
                if (z && twaVarArr[i].c(false)) {
                    L1(0, true, null, true);
                    return false;
                }
            } else if (i == 5) {
                if (z) {
                    ((ym6) twaVarArr[i]).x.callOnClick();
                    return false;
                }
            } else if (i == 9) {
                if (z) {
                    twaVarArr[i].c(true);
                    L1(7, true, null, true);
                    return false;
                }
            } else if (i == 10) {
                if (z) {
                    twaVarArr[i].c(true);
                    L1(9, true, null, true);
                    return false;
                }
            } else if (i == 13) {
                if (z) {
                    twaVarArr[i].c(true);
                    L1(12, true, null, true);
                    return false;
                }
            } else if (z && twaVarArr[i].c(true)) {
                L1(0, true, null, true);
                return false;
            }
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        K1(this.b[this.a].a(), false);
        ao6 ao6Var = this.c0;
        if (ao6Var != null) {
            int i = ao6.G;
            ao6Var.a();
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
            bm.g3(new dl6(this, b), 200L);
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
        getNotificationCenter().b(this, sv7.V1);
        getNotificationCenter().b(this, sv7.u1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        int i = 0;
        while (true) {
            twa[] twaVarArr = this.b;
            if (i >= twaVarArr.length) {
                break;
            }
            twa twaVar = twaVarArr[i];
            if (twaVar != null) {
                twaVar.f();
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
        getNotificationCenter().n(this, sv7.V1);
        getNotificationCenter().n(this, sv7.u1);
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
            G1();
            return;
        }
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        byte b = 0;
        boolean z = iArr[0] == 0;
        twa[] twaVarArr = this.b;
        if (i == 6) {
            this.w = false;
            int i2 = this.a;
            if (i2 == 0) {
                twa twaVar = twaVarArr[i2];
                ((ko6) twaVar).O = true;
                twaVar.h(null);
                return;
            }
            return;
        }
        if (i == 7) {
            this.x = false;
            int i3 = this.a;
            if (i3 == 0) {
                ((ko6) twaVarArr[i3]).p();
            }
            G1();
            return;
        }
        if (i == 20) {
            if (z) {
                ((ym6) twaVarArr[5]).N.l();
            }
        } else if (i == 151 && z) {
            ym6 ym6Var = (ym6) twaVarArr[5];
            ym6Var.post(new ml6(ym6Var, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        twa twaVar;
        int i;
        twa[] twaVarArr = this.b;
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
                twa twaVar2 = twaVarArr[i2];
                if ((twaVar2 instanceof pn6) && (i = ((pn6) twaVar2).W) != 0 && Math.abs((System.currentTimeMillis() / 1000) - i) >= 86400) {
                    twaVarArr[this.a].c(true);
                    L1(0, false, null, true);
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        int i3 = this.a;
        if (i3 == 0 && !this.d0 && (twaVar = twaVarArr[i3]) != null) {
            twaVar.j();
        }
        if (t1()) {
            bm.w1(this.fragmentView);
            bm.Z2(getParentActivity(), this.classGuid);
        }
        int i4 = this.a;
        if (i4 < 0 || i4 >= twaVarArr.length) {
            return;
        }
        twaVarArr[i4].i();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            if (this.fragmentView == null || this.V == null || this.Y == null || this.X == null || this.W == null || this.O == null || this.N == null || this.c == null) {
                return;
            }
            for (twa twaVar : this.b) {
                if (twaVar == null) {
                    return;
                }
            }
            R1();
        } catch (Exception e) {
            cg4.g(e, true);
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
        final byte b2 = 0;
        if ((auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeFirebaseSms) && !auth_sentcodetype.verifiedFirebase && !this.t0) {
            if (!b.b.hasServices()) {
                cg4.b("{GOOGLE_PLAY_SERVICES_NOT_AVAILABLE} Resend firebase sms because firebase is not available");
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
                cg4.b("getting classic integrity with nonce = ".concat(str));
                create.requestIntegrityToken(IntegrityTokenRequest.builder().setNonce(str).setCloudProjectNumber(tL_auth_sentCodeTypeFirebaseSms.play_integrity_project_id).build()).addOnSuccessListener(new gl6(this, bundle, auth_sentcode, string, z)).addOnFailureListener(new OnFailureListener(this) { // from class: hl6
                    public final /* synthetic */ lo6 b;

                    {
                        this.b = this;
                    }

                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        byte b3 = b2;
                        TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                        Bundle bundle2 = bundle;
                        lo6 lo6Var = this.b;
                        switch (b3) {
                            case 0:
                                String str2 = "PLAYINTEGRITY_EXCEPTION_" + lo6.q1(exc);
                                cg4.e("{" + str2 + "} Resend firebase sms because integrity threw error", exc);
                                lo6Var.J1(bundle2, auth_sentcode2, str2);
                                break;
                            default:
                                cg4.g(exc, true);
                                String str3 = "SAFETYNET_EXCEPTION_" + lo6.q1(exc);
                                cg4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                                lo6Var.J1(bundle2, auth_sentcode2, str3);
                                break;
                        }
                    }
                });
                return;
            }
            qe4 qe4Var = new qe4(a.b, q1a.a, null, new wtf((byte) 13));
            byte[] bArr = auth_sentcode.type.nonce;
            String str2 = o21.f;
            phd phdVar = qe4Var.i;
            jge jgeVar = new jge(phdVar, bArr, str2);
            phdVar.b.d(0, jgeVar);
            wrd.a(jgeVar, new s89((Object) new r1a(), (byte) 24)).addOnSuccessListener(new gl6(this, string, auth_sentcode, bundle, z)).addOnFailureListener(new OnFailureListener(this) { // from class: hl6
                public final /* synthetic */ lo6 b;

                {
                    this.b = this;
                }

                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    byte b3 = b;
                    TLRPC.auth_SentCode auth_sentcode2 = auth_sentcode;
                    Bundle bundle2 = bundle;
                    lo6 lo6Var = this.b;
                    switch (b3) {
                        case 0:
                            String str22 = "PLAYINTEGRITY_EXCEPTION_" + lo6.q1(exc);
                            cg4.e("{" + str22 + "} Resend firebase sms because integrity threw error", exc);
                            lo6Var.J1(bundle2, auth_sentcode2, str22);
                            break;
                        default:
                            cg4.g(exc, true);
                            String str3 = "SAFETYNET_EXCEPTION_" + lo6.q1(exc);
                            cg4.b("{" + str3 + "} Resend firebase sms because of safetynet exception");
                            lo6Var.J1(bundle2, auth_sentcode2, str3);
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
            cg4.g(e, true);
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
            cg4.g(e2, true);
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
                twa twaVar = this.b[i];
                if (twaVar != null) {
                    twaVar.l(bundle2);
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
            cg4.g(e, true);
        }
    }

    public final boolean t1() {
        return this.b[this.a].a() && !bm.D1();
    }

    public final /* synthetic */ void u1(Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z, IntegrityTokenResponse integrityTokenResponse) {
        String str2 = integrityTokenResponse.token();
        if (str2 == null) {
            cg4.b("Resend firebase sms because integrity token = null");
            J1(bundle, auth_sentcode, "PLAYINTEGRITY_TOKEN_NULL");
            return;
        }
        TLRPC.TL_auth_requestFirebaseSms tL_auth_requestFirebaseSms = new TLRPC.TL_auth_requestFirebaseSms();
        tL_auth_requestFirebaseSms.phone_number = str;
        tL_auth_requestFirebaseSms.phone_code_hash = auth_sentcode.phone_code_hash;
        tL_auth_requestFirebaseSms.play_integrity_token = str2;
        tL_auth_requestFirebaseSms.flags |= 4;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new jl6((byte) 1, this, bundle, auth_sentcode, z), 10);
    }

    public final void v1(String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z, r1a r1aVar) {
        nkd nkdVar = ((anf) ((en9) r1aVar.a)).b;
        String str2 = nkdVar == null ? null : nkdVar.a;
        if (str2 == null) {
            cg4.b("{SAFETYNET_NULL_JWS} Resend firebase sms because JWS = null");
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
            cg4.b("{SAFETYNET_CANT_SPLIT} Resend firebase sms because can't split JWS token");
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
                        cg4.b("{SAFETYNET_BASICINTEGRITY_FALSE} Resend firebase sms because basicIntegrity = false");
                        J1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_FALSE");
                        return;
                    } else {
                        cg4.b("{SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false and basicIntegrity = false");
                        J1(bundle, auth_sentcode, "SAFETYNET_BASICINTEGRITY_CTSPROFILEMATCH_FALSE");
                        return;
                    }
                }
                if (optBoolean2) {
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_auth_requestFirebaseSms, new jl6((byte) 0, this, bundle, auth_sentcode, z), 10);
                } else {
                    if (optBoolean2) {
                        return;
                    }
                    cg4.b("{SAFETYNET_CTSPROFILEMATCH_FALSE} Resend firebase sms because ctsProfileMatch = false");
                    J1(bundle, auth_sentcode, "SAFETYNET_CTSPROFILEMATCH_FALSE");
                }
            } catch (JSONException e) {
                e = e;
                cg4.g(e, true);
                cg4.b("{SAFETYNET_JSON_EXCEPTION} Resend firebase sms because of exception");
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
            A1(ii6.M0(2131745710, null), ii6.M0(2131745754, "ResetAccountCancelledAlert"));
            return;
        }
        if (!tL_error.text.startsWith("2FA_CONFIRM_WAIT_")) {
            A1(ii6.M0(2131745710, null), tL_error.text);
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
        N1(false, z2, false);
    }

    public lo6() {
        super(null);
        this.b = new twa[19];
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
