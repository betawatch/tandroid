// default package

import android.content.ClipData;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n35 implements Continuation, a1a, md, fi2, e93, zt5, zec, id1, OnSuccessListener, OnFailureListener, bc9, kw7, ac9, sa4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n35(g45 g45Var, k32 k32Var) {
        this.a = (byte) 4;
        this.b = g45Var;
    }

    @Override // a1a
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        gn6 gn6Var = (gn6) this.b;
        gn6Var.setScaleX(ol.S1(1.0f, 1.019f, f));
        gn6Var.setScaleY(ol.S1(1.0f, 1.019f, f));
    }

    @Override // a1a
    public final zl6 D0() {
        byte b = this.a;
        return null;
    }

    @Override // a1a
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // zt5
    public final boolean a(bo4 bo4Var, int i, Bundle bundle) {
        ux2 ux2Var;
        tp tpVar = (tp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((bu5) bo4Var.b).h();
                Parcelable parcelable = (Parcelable) ((bu5) bo4Var.b).l();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        bu5 bu5Var = (bu5) bo4Var.b;
        ClipData clipData = new ClipData(bu5Var.getDescription(), new ClipData.Item(bu5Var.f()));
        if (i2 >= 31) {
            ux2Var = new tx2(clipData, 2);
        } else {
            vx2 vx2Var = new vx2();
            vx2Var.b = clipData;
            vx2Var.c = (byte) 2;
            ux2Var = vx2Var;
        }
        ux2Var.c(bu5Var.i());
        ux2Var.setExtras(bundle);
        return jnc.j(tpVar, ux2Var.build()) == null;
    }

    @Override // a1a
    public final zl6 a1() {
        byte b = this.a;
        return null;
    }

    @Override // fi2
    public final void b() {
        yj5 yj5Var = (yj5) this.b;
        float progress = 1.0f - (yj5Var.w.getProgress() * 0.143f);
        af0 af0Var = yj5Var.a;
        af0Var.setScaleX(progress);
        af0Var.setScaleY(progress);
        yj5Var.invalidate();
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override // e93
    public final g93 createDataSource() {
        return ((e93) ((uu2) this.b).a).createDataSource();
    }

    @Override // ac9
    public final boolean f0(View view) {
        return false;
    }

    @Override // id1
    public final long get() {
        return ((jh8) ((zo3) this.b).b).getCaptionsVideoPosition();
    }

    @Override // ac9
    public final void h(float f, float f2, int i, View view) {
        int Z;
        nc6 nc6Var = (nc6) this.b;
        ArrayList arrayList = nc6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        hc6 hc6Var = (hc6) arrayList.get(i);
        int i2 = hc6Var.a;
        int i3 = hc6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (fc6.f()) {
                nc6Var.e = b41.b0(nc6Var).M(new ai0(0.1f, wtb.w0(null, wtb.Y5, false)), of6.M0(2131748612, null)).j();
                return;
            }
            if (hc6Var.a == 3 && Integer.bitCount(i3) > 1 && (!of6.a0 ? f >= view.getMeasuredWidth() - ol.M(75.0f) : f <= ol.M(75.0f)) && (Z = nc6Var.Z(i3)) != -1) {
                nc6Var.n[Z] = !r6[Z];
                nc6Var.d0();
                nc6Var.c0();
                return;
            }
            boolean z = (fc6.d(true) & i3) > 0;
            int d = fc6.d(true);
            fc6.i = !z ? d | i3 : d & (~i3);
            fc6.k();
            nc6Var.d0();
        } else if (i2 == 5 && hc6Var.f) {
            SharedPreferences e1 = yg7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            lka.x1 = Boolean.valueOf(z3);
            edit.commit();
            ((pqb) view).setChecked(z3);
        }
        d25.f();
    }

    @Override // zec
    public final void i() {
        jh8 jh8Var = (jh8) this.b;
        TextView textView = jh8Var.s1;
        boolean a = jh8Var.z0.a();
        ImageView imageView = jh8Var.q1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((wg5) obj).Z(true);
                break;
            case 14:
                gx5 gx5Var = (gx5) obj;
                zl6 zl6Var = gx5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < zl6Var.m(); i3++) {
                    arrayList.add(yg7.s1(gx5Var.a).X1(Long.valueOf(zl6Var.j(i3))));
                }
                fg5 fg5Var = gx5Var.b2;
                if (fg5Var != null) {
                    fg5Var.g(0, arrayList);
                }
                gx5Var.dismiss();
                break;
            case 17:
                ((ye8) obj).run();
                break;
            case 19:
                ((k26) obj).a.d2.p();
                break;
            case 23:
                String str = LaunchActivity.C1;
                ol.g((StringBuilder) obj);
                break;
            case 26:
                ej6 ej6Var = (ej6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ej6Var.J);
                bundle.putString("ephone", ej6Var.K);
                bundle.putString("phoneFormated", ej6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = ej6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = ej6Var.N;
                ej6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new wi6(ej6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 27:
                mj6 mj6Var = (mj6) obj;
                mj6Var.E.O1(mj6Var.s, mj6Var.w, mj6Var.x);
                break;
            default:
                ek6 ek6Var = (ek6) obj;
                rl6 rl6Var = ek6Var.H;
                rl6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) rl6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new f55(ek6Var, (byte) 7), 10);
                break;
        }
    }

    @Override // a1a
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                jg5 jg5Var = (jg5) obj;
                lg5 lg5Var = jg5Var.J;
                lg5Var.u0(jg5Var.I);
                if (jg5Var.h == null && !jg5Var.f.e() && jg5Var.b() == 0) {
                    lg5Var.s.e(false, true);
                }
                jg5Var.f();
                break;
            default:
                cx5 cx5Var = (cx5) obj;
                gx5 gx5Var = cx5Var.n;
                gx5Var.E0(cx5Var.f - 1);
                if (cx5Var.h == null && !cx5Var.e.e() && cx5Var.b() <= 2) {
                    gx5Var.p1.e(false, true);
                }
                cx5Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((z26) this.b).l(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((a36) this.b).a((String) obj);
    }

    @Override // kw7
    public final d9d p0(View view, d9d d9dVar) {
        y56 y56Var = (y56) this.b;
        eu5 I0 = ol.I0(d9dVar, false);
        if (!y56Var.a.equals(I0)) {
            y56Var.a = I0;
            y56Var.requestLayout();
        }
        int childCount = y56Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            jnc.b(y56Var.getChildAt(i), d9dVar);
        }
        return d9dVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        rn2 rn2Var = (rn2) this.b;
        rn2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((jl4) ((kl4) rn2Var.d)).c.m().delete();
        return rn2Var.E();
    }

    public /* synthetic */ n35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void d(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override // sa4
    public final void G(float f, int i) {
    }

    @Override // ac9
    public final void J(View view, float f, float f2) {
    }
}
