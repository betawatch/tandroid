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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c35 implements ud, Continuation, f3a, oi2, m93, sv5, fhc, td1, OnSuccessListener, OnFailureListener, oe9, ty7, ne9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c35(a65 a65Var, p32 p32Var) {
        this.a = (byte) 5;
        this.b = a65Var;
    }

    @Override // f3a
    public final boolean A1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // f3a
    public final vn6 D0() {
        byte b = this.a;
        return null;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        t76 t76Var = (t76) this.b;
        xv5 I0 = am.I0(kbdVar, false);
        if (!t76Var.a.equals(I0)) {
            t76Var.a = I0;
            t76Var.requestLayout();
        }
        int childCount = t76Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            qpc.b(t76Var.getChildAt(i), kbdVar);
        }
        return kbdVar;
    }

    @Override // f3a
    public final vn6 W0() {
        byte b = this.a;
        return null;
    }

    @Override // f3a
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // oi2
    public final void a() {
        rl5 rl5Var = (rl5) this.b;
        float progress = 1.0f - (rl5Var.w.getProgress() * 0.143f);
        lf0 lf0Var = rl5Var.a;
        lf0Var.setScaleX(progress);
        lf0Var.setScaleY(progress);
        rl5Var.invalidate();
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        int a0;
        ie6 ie6Var = (ie6) this.b;
        ArrayList arrayList = ie6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ce6 ce6Var = (ce6) arrayList.get(i);
        int i2 = ce6Var.a;
        int i3 = ce6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (ae6.f()) {
                ie6Var.e = m41.b0(ie6Var).M(new mi0(0.1f, jwb.x0(null, jwb.Y5, false)), jh6.M0(2131748596, null)).j();
                return;
            }
            if (ce6Var.a == 3 && Integer.bitCount(i3) > 1 && (!jh6.a0 ? f >= view.getMeasuredWidth() - am.M(75.0f) : f <= am.M(75.0f)) && (a0 = ie6Var.a0(i3)) != -1) {
                ie6Var.n[a0] = !r6[a0];
                ie6Var.e0();
                ie6Var.d0();
                return;
            }
            boolean z = (ae6.d(true) & i3) > 0;
            int d = ae6.d(true);
            ae6.i = !z ? d | i3 : d & (~i3);
            ae6.k();
            ie6Var.e0();
        } else if (i2 == 5 && ce6Var.f) {
            SharedPreferences e1 = li7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            uma.x1 = Boolean.valueOf(z3);
            edit.commit();
            ((btb) view).setChecked(z3);
        }
        y35.f();
    }

    @Override // m93
    public final o93 createDataSource() {
        return ((m93) ((a55) this.b).a).createDataSource();
    }

    @Override // oe9
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).l0(i, view);
    }

    @Override // sv5
    public final boolean e(dd3 dd3Var, int i, Bundle bundle) {
        by2 by2Var;
        gq gqVar = (gq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((uv5) dd3Var.b).g();
                Parcelable parcelable = (Parcelable) ((uv5) dd3Var.b).l();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        uv5 uv5Var = (uv5) dd3Var.b;
        ClipData clipData = new ClipData(uv5Var.getDescription(), new ClipData.Item(uv5Var.e()));
        if (i2 >= 31) {
            by2Var = new ay2(clipData, 2);
        } else {
            cy2 cy2Var = new cy2();
            cy2Var.b = clipData;
            cy2Var.c = (byte) 2;
            by2Var = cy2Var;
        }
        by2Var.c(uv5Var.h());
        by2Var.setExtras(bundle);
        return qpc.j(gqVar, by2Var.build()) == null;
    }

    @Override // td1
    public final long get() {
        return ((vj8) ((av4) this.b).a).getCaptionsVideoPosition();
    }

    @Override // fhc
    public final void j() {
        vj8 vj8Var = (vj8) this.b;
        TextView textView = vj8Var.Y0;
        boolean a = vj8Var.f0.a();
        ImageView imageView = vj8Var.W0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // f3a
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ci5 ci5Var = (ci5) obj;
                ei5 ei5Var = ci5Var.J;
                ei5Var.v0(ci5Var.I);
                if (ci5Var.h == null && !ci5Var.f.e() && ci5Var.b() == 0) {
                    ei5Var.s.e(false, true);
                }
                ci5Var.f();
                break;
            default:
                uy5 uy5Var = (uy5) obj;
                yy5 yy5Var = uy5Var.n;
                yy5Var.E0(uy5Var.f - 1);
                if (uy5Var.h == null && !uy5Var.e.e() && uy5Var.b() <= 2) {
                    yy5Var.p1.e(false, true);
                }
                uy5Var.f();
                break;
        }
    }

    @Override // ne9
    public final boolean o0(View view) {
        return false;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((s46) this.b).r(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((t46) this.b).a((String) obj);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e35) obj).z0();
                break;
            case 10:
                ((oi5) obj).a0(true);
                break;
            case 15:
                yy5 yy5Var = (yy5) obj;
                vn6 vn6Var = yy5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < vn6Var.m(); i3++) {
                    arrayList.add(li7.s1(yy5Var.a).X1(Long.valueOf(vn6Var.j(i3))));
                }
                yh5 yh5Var = yy5Var.b2;
                if (yh5Var != null) {
                    yh5Var.h(0, arrayList);
                }
                yy5Var.dismiss();
                break;
            case 18:
                ((kh8) obj).run();
                break;
            case 20:
                ((d46) obj).a.J1.p();
                break;
            case 24:
                String str = LaunchActivity.D1;
                am.g((StringBuilder) obj);
                break;
            case 27:
                zk6 zk6Var = (zk6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", zk6Var.J);
                bundle.putString("ephone", zk6Var.K);
                bundle.putString("phoneFormated", zk6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = zk6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = zk6Var.N;
                zk6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new rk6(zk6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 28:
                hl6 hl6Var = (hl6) obj;
                hl6Var.E.Q1(hl6Var.s, hl6Var.w, hl6Var.x);
                break;
            default:
                am6 am6Var = (am6) obj;
                nn6 nn6Var = am6Var.H;
                nn6Var.C1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) nn6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new z65(am6Var, (byte) 7), 10);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        ao2 ao2Var = (ao2) this.b;
        ao2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((am4) ((bm4) ao2Var.d)).c.q().delete();
        return ao2Var.E();
    }

    public /* synthetic */ c35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void f(ArrayList arrayList) {
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
    }
}
