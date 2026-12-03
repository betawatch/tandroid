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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class o35 implements Continuation, b1a, md, fi2, e93, au5, afc, id1, OnSuccessListener, OnFailureListener, cc9, lw7, bc9, ta4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o35(h45 h45Var, k32 k32Var) {
        this.a = (byte) 4;
        this.b = h45Var;
    }

    @Override // b1a
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        hn6 hn6Var = (hn6) this.b;
        hn6Var.setScaleX(ol.S1(1.0f, 1.019f, f));
        hn6Var.setScaleY(ol.S1(1.0f, 1.019f, f));
    }

    @Override // b1a
    public final am6 D0() {
        byte b = this.a;
        return null;
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // au5
    public final boolean a(co4 co4Var, int i, Bundle bundle) {
        ux2 ux2Var;
        tp tpVar = (tp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((cu5) co4Var.b).h();
                Parcelable parcelable = (Parcelable) ((cu5) co4Var.b).l();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        cu5 cu5Var = (cu5) co4Var.b;
        ClipData clipData = new ClipData(cu5Var.getDescription(), new ClipData.Item(cu5Var.f()));
        if (i2 >= 31) {
            ux2Var = new tx2(clipData, 2);
        } else {
            vx2 vx2Var = new vx2();
            vx2Var.b = clipData;
            vx2Var.c = (byte) 2;
            ux2Var = vx2Var;
        }
        ux2Var.c(cu5Var.i());
        ux2Var.setExtras(bundle);
        return knc.j(tpVar, ux2Var.build()) == null;
    }

    @Override // b1a
    public final am6 a1() {
        byte b = this.a;
        return null;
    }

    @Override // fi2
    public final void b() {
        zj5 zj5Var = (zj5) this.b;
        float progress = 1.0f - (zj5Var.w.getProgress() * 0.143f);
        af0 af0Var = zj5Var.a;
        af0Var.setScaleX(progress);
        af0Var.setScaleY(progress);
        zj5Var.invalidate();
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override // e93
    public final g93 createDataSource() {
        return ((e93) ((uu2) this.b).a).createDataSource();
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // id1
    public final long get() {
        return ((kh8) ((zo3) this.b).b).getCaptionsVideoPosition();
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        int Z;
        oc6 oc6Var = (oc6) this.b;
        ArrayList arrayList = oc6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ic6 ic6Var = (ic6) arrayList.get(i);
        int i2 = ic6Var.a;
        int i3 = ic6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (gc6.f()) {
                oc6Var.e = b41.b0(oc6Var).M(new ai0(0.1f, xtb.w0(null, xtb.Y5, false)), pf6.M0(2131748612, null)).j();
                return;
            }
            if (ic6Var.a == 3 && Integer.bitCount(i3) > 1 && (!pf6.a0 ? f >= view.getMeasuredWidth() - ol.M(75.0f) : f <= ol.M(75.0f)) && (Z = oc6Var.Z(i3)) != -1) {
                oc6Var.n[Z] = !r6[Z];
                oc6Var.d0();
                oc6Var.c0();
                return;
            }
            boolean z = (gc6.d(true) & i3) > 0;
            int d = gc6.d(true);
            gc6.i = !z ? d | i3 : d & (~i3);
            gc6.k();
            oc6Var.d0();
        } else if (i2 == 5 && ic6Var.f) {
            SharedPreferences e1 = zg7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            mka.x1 = Boolean.valueOf(z3);
            edit.commit();
            ((qqb) view).setChecked(z3);
        }
        e25.f();
    }

    @Override // afc
    public final void i() {
        kh8 kh8Var = (kh8) this.b;
        TextView textView = kh8Var.s1;
        boolean a = kh8Var.z0.a();
        ImageView imageView = kh8Var.q1;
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
                ((xg5) obj).Z(true);
                break;
            case 14:
                hx5 hx5Var = (hx5) obj;
                am6 am6Var = hx5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < am6Var.m(); i3++) {
                    arrayList.add(zg7.s1(hx5Var.a).X1(Long.valueOf(am6Var.j(i3))));
                }
                gg5 gg5Var = hx5Var.b2;
                if (gg5Var != null) {
                    gg5Var.g(0, arrayList);
                }
                hx5Var.dismiss();
                break;
            case 17:
                ((ze8) obj).run();
                break;
            case 19:
                ((l26) obj).a.d2.p();
                break;
            case 23:
                String str = LaunchActivity.C1;
                ol.g((StringBuilder) obj);
                break;
            case 26:
                fj6 fj6Var = (fj6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", fj6Var.J);
                bundle.putString("ephone", fj6Var.K);
                bundle.putString("phoneFormated", fj6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = fj6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = fj6Var.N;
                fj6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new xi6(fj6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 27:
                nj6 nj6Var = (nj6) obj;
                nj6Var.E.O1(nj6Var.s, nj6Var.w, nj6Var.x);
                break;
            default:
                fk6 fk6Var = (fk6) obj;
                sl6 sl6Var = fk6Var.H;
                sl6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) sl6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new g55(fk6Var, (byte) 7), 10);
                break;
        }
    }

    @Override // b1a
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                kg5 kg5Var = (kg5) obj;
                mg5 mg5Var = kg5Var.J;
                mg5Var.u0(kg5Var.I);
                if (kg5Var.h == null && !kg5Var.f.e() && kg5Var.b() == 0) {
                    mg5Var.s.e(false, true);
                }
                kg5Var.f();
                break;
            default:
                dx5 dx5Var = (dx5) obj;
                hx5 hx5Var = dx5Var.n;
                hx5Var.E0(dx5Var.f - 1);
                if (dx5Var.h == null && !dx5Var.e.e() && dx5Var.b() <= 2) {
                    hx5Var.p1.e(false, true);
                }
                dx5Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((a36) this.b).l(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((b36) this.b).a((String) obj);
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        z56 z56Var = (z56) this.b;
        fu5 I0 = ol.I0(e9dVar, false);
        if (!z56Var.a.equals(I0)) {
            z56Var.a = I0;
            z56Var.requestLayout();
        }
        int childCount = z56Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            knc.b(z56Var.getChildAt(i), e9dVar);
        }
        return e9dVar;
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
        ((kl4) ((ll4) rn2Var.d)).c.m().delete();
        return rn2Var.E();
    }

    public /* synthetic */ o35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void d(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override // ta4
    public final void G(float f, int i) {
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
