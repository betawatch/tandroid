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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t25 implements Continuation, l0a, ed, sh2, l83, ft5, fec, wc1, OnSuccessListener, OnFailureListener, kb9, vv7, jb9, y94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t25(m35 m35Var, x22 x22Var) {
        this.a = (byte) 4;
        this.b = m35Var;
    }

    @Override // l0a
    public final boolean F1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // l0a
    public final fl6 G0() {
        byte b = this.a;
        return null;
    }

    @Override // l0a
    public final void a2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // sh2
    public final void b() {
        ej5 ej5Var = (ej5) this.b;
        float progress = 1.0f - (ej5Var.w.getProgress() * 0.143f);
        ne0 ne0Var = ej5Var.a;
        ne0Var.setScaleX(progress);
        ne0Var.setScaleY(progress);
        ej5Var.invalidate();
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override // l83
    public final n83 createDataSource() {
        return ((l83) ((l25) this.b).a).createDataSource();
    }

    @Override // l0a
    public final fl6 e1() {
        byte b = this.a;
        return null;
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ft5
    public final boolean g(th4 th4Var, int i, Bundle bundle) {
        bx2 bx2Var;
        gp gpVar = (gp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ht5) th4Var.b).h();
                Parcelable parcelable = (Parcelable) ((ht5) th4Var.b).k();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        ht5 ht5Var = (ht5) th4Var.b;
        ClipData clipData = new ClipData(ht5Var.getDescription(), new ClipData.Item(ht5Var.f()));
        if (i2 >= 31) {
            bx2Var = new ax2(clipData, 2);
        } else {
            cx2 cx2Var = new cx2();
            cx2Var.b = clipData;
            cx2Var.c = (byte) 2;
            bx2Var = cx2Var;
        }
        bx2Var.c(ht5Var.i());
        bx2Var.setExtras(bundle);
        return pmc.j(gpVar, bx2Var.build()) == null;
    }

    @Override // wc1
    public final long get() {
        return ((ug8) ((eo3) this.b).b).getCaptionsVideoPosition();
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        int Z;
        ub6 ub6Var = (ub6) this.b;
        ArrayList arrayList = ub6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ob6 ob6Var = (ob6) arrayList.get(i);
        int i2 = ob6Var.a;
        int i3 = ob6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (mb6.f()) {
                ub6Var.e = p31.b0(ub6Var).M(new nh0(0.1f, etb.w0(null, etb.Y5, false)), ue6.M0(2131748612, null)).j();
                return;
            }
            if (ob6Var.a == 3 && Integer.bitCount(i3) > 1 && (!ue6.a0 ? f >= view.getMeasuredWidth() - gl.M(75.0f) : f <= gl.M(75.0f)) && (Z = ub6Var.Z(i3)) != -1) {
                ub6Var.n[Z] = !r6[Z];
                ub6Var.d0();
                ub6Var.c0();
                return;
            }
            boolean z = (mb6.d(true) & i3) > 0;
            int d = mb6.d(true);
            mb6.i = !z ? d | i3 : d & (~i3);
            mb6.k();
            ub6Var.d0();
        } else if (i2 == 5 && ob6Var.f) {
            SharedPreferences e1 = fg7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            wja.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((xpb) view).setChecked(z3);
        }
        j15.f();
    }

    @Override // fec
    public final void i() {
        ug8 ug8Var = (ug8) this.b;
        TextView textView = ug8Var.o1;
        boolean a = ug8Var.v0.a();
        ImageView imageView = ug8Var.m1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // l0a
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                pf5 pf5Var = (pf5) obj;
                rf5 rf5Var = pf5Var.J;
                rf5Var.u0(pf5Var.I);
                if (pf5Var.h == null && !pf5Var.f.e() && pf5Var.b() == 0) {
                    rf5Var.s.e(false, true);
                }
                pf5Var.f();
                break;
            default:
                iw5 iw5Var = (iw5) obj;
                mw5 mw5Var = iw5Var.n;
                mw5Var.E0(iw5Var.f - 1);
                if (iw5Var.h == null && !iw5Var.e.e() && iw5Var.b() <= 2) {
                    mw5Var.p1.e(false, true);
                }
                iw5Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((f26) this.b).l(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((g26) this.b).a((String) obj);
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        e56 e56Var = (e56) this.b;
        kt5 I0 = gl.I0(f8dVar, false);
        if (!e56Var.a.equals(I0)) {
            e56Var.a = I0;
            e56Var.requestLayout();
        }
        int childCount = e56Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            pmc.b(e56Var.getChildAt(i), f8dVar);
        }
        return f8dVar;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((cg5) obj).Z(true);
                break;
            case 14:
                mw5 mw5Var = (mw5) obj;
                fl6 fl6Var = mw5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < fl6Var.m(); i3++) {
                    arrayList.add(fg7.s1(mw5Var.a).X1(Long.valueOf(fl6Var.j(i3))));
                }
                lf5 lf5Var = mw5Var.b2;
                if (lf5Var != null) {
                    lf5Var.g(0, arrayList);
                }
                mw5Var.dismiss();
                break;
            case 17:
                ((je8) obj).run();
                break;
            case 19:
                ((q16) obj).a.Z1.p();
                break;
            case 23:
                String str = LaunchActivity.C1;
                gl.g((StringBuilder) obj);
                break;
            case 26:
                ki6 ki6Var = (ki6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", ki6Var.J);
                bundle.putString("ephone", ki6Var.K);
                bundle.putString("phoneFormated", ki6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = ki6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = ki6Var.N;
                ki6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ci6(ki6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 27:
                si6 si6Var = (si6) obj;
                si6Var.E.O1(si6Var.s, si6Var.w, si6Var.x);
                break;
            default:
                kj6 kj6Var = (kj6) obj;
                xk6 xk6Var = kj6Var.H;
                xk6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) xk6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new l45(kj6Var, (byte) 7), 10);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        dn2 dn2Var = (dn2) this.b;
        dn2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((qk4) ((rk4) dn2Var.d)).c.j().delete();
        return dn2Var.F();
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        nm6 nm6Var = (nm6) this.b;
        nm6Var.setScaleX(gl.S1(1.0f, 1.019f, f));
        nm6Var.setScaleY(gl.S1(1.0f, 1.019f, f));
    }

    public /* synthetic */ t25(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(ArrayList arrayList) {
    }

    private final void d(ArrayList arrayList) {
    }

    @Override // y94
    public final void D(float f, int i) {
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
