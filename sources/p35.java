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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p35 implements Continuation, b1a, nd, gi2, f93, bu5, afc, jd1, OnSuccessListener, OnFailureListener, cc9, lw7, bc9, ta4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p35(i45 i45Var, l32 l32Var) {
        this.a = (byte) 4;
        this.b = i45Var;
    }

    @Override // b1a
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        in6 in6Var = (in6) this.b;
        in6Var.setScaleX(pl.T1(1.0f, 1.019f, f));
        in6Var.setScaleY(pl.T1(1.0f, 1.019f, f));
    }

    @Override // b1a
    public final bm6 D0() {
        byte b = this.a;
        return null;
    }

    @Override // b1a
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // bu5
    public final boolean a(do4 do4Var, int i, Bundle bundle) {
        vx2 vx2Var;
        up upVar = (up) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((du5) do4Var.b).h();
                Parcelable parcelable = (Parcelable) ((du5) do4Var.b).l();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        du5 du5Var = (du5) do4Var.b;
        ClipData clipData = new ClipData(du5Var.getDescription(), new ClipData.Item(du5Var.f()));
        if (i2 >= 31) {
            vx2Var = new ux2(clipData, 2);
        } else {
            wx2 wx2Var = new wx2();
            wx2Var.b = clipData;
            wx2Var.c = (byte) 2;
            vx2Var = wx2Var;
        }
        vx2Var.c(du5Var.i());
        vx2Var.setExtras(bundle);
        return knc.j(upVar, vx2Var.build()) == null;
    }

    @Override // b1a
    public final bm6 a1() {
        byte b = this.a;
        return null;
    }

    @Override // gi2
    public final void b() {
        ak5 ak5Var = (ak5) this.b;
        float progress = 1.0f - (ak5Var.w.getProgress() * 0.143f);
        bf0 bf0Var = ak5Var.a;
        bf0Var.setScaleX(progress);
        bf0Var.setScaleY(progress);
        ak5Var.invalidate();
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override // f93
    public final h93 createDataSource() {
        return ((f93) ((vu2) this.b).a).createDataSource();
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // jd1
    public final long get() {
        return ((kh8) ((ap3) this.b).b).getCaptionsVideoPosition();
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        int Z;
        pc6 pc6Var = (pc6) this.b;
        ArrayList arrayList = pc6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        jc6 jc6Var = (jc6) arrayList.get(i);
        int i2 = jc6Var.a;
        int i3 = jc6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (hc6.f()) {
                pc6Var.e = c41.b0(pc6Var).M(new bi0(0.1f, wtb.w0(null, wtb.Y5, false)), qf6.M0(2131748612, null)).j();
                return;
            }
            if (jc6Var.a == 3 && Integer.bitCount(i3) > 1 && (!qf6.a0 ? f >= view.getMeasuredWidth() - pl.M(75.0f) : f <= pl.M(75.0f)) && (Z = pc6Var.Z(i3)) != -1) {
                pc6Var.n[Z] = !r6[Z];
                pc6Var.d0();
                pc6Var.c0();
                return;
            }
            boolean z = (hc6.d(true) & i3) > 0;
            int d = hc6.d(true);
            hc6.i = !z ? d | i3 : d & (~i3);
            hc6.k();
            pc6Var.d0();
        } else if (i2 == 5 && jc6Var.f) {
            SharedPreferences e1 = ah7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            mka.x1 = Boolean.valueOf(z3);
            edit.commit();
            ((qqb) view).setChecked(z3);
        }
        f25.f();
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

    @Override // nd
    public final void n(qd qdVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((yg5) obj).Z(true);
                break;
            case 14:
                ix5 ix5Var = (ix5) obj;
                bm6 bm6Var = ix5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                    arrayList.add(ah7.s1(ix5Var.a).X1(Long.valueOf(bm6Var.j(i3))));
                }
                hg5 hg5Var = ix5Var.b2;
                if (hg5Var != null) {
                    hg5Var.g(0, arrayList);
                }
                ix5Var.dismiss();
                break;
            case 17:
                ((ze8) obj).run();
                break;
            case 19:
                ((m26) obj).a.d2.p();
                break;
            case 23:
                String str = LaunchActivity.C1;
                pl.g((StringBuilder) obj);
                break;
            case 26:
                gj6 gj6Var = (gj6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", gj6Var.J);
                bundle.putString("ephone", gj6Var.K);
                bundle.putString("phoneFormated", gj6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = gj6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = gj6Var.N;
                gj6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new yi6(gj6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 27:
                oj6 oj6Var = (oj6) obj;
                oj6Var.E.O1(oj6Var.s, oj6Var.w, oj6Var.x);
                break;
            default:
                gk6 gk6Var = (gk6) obj;
                tl6 tl6Var = gk6Var.H;
                tl6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) tl6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new h55(gk6Var, (byte) 7), 10);
                break;
        }
    }

    @Override // b1a
    public final void o(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                lg5 lg5Var = (lg5) obj;
                ng5 ng5Var = lg5Var.J;
                ng5Var.u0(lg5Var.I);
                if (lg5Var.h == null && !lg5Var.f.e() && lg5Var.b() == 0) {
                    ng5Var.s.e(false, true);
                }
                lg5Var.f();
                break;
            default:
                ex5 ex5Var = (ex5) obj;
                ix5 ix5Var = ex5Var.n;
                ix5Var.E0(ex5Var.f - 1);
                if (ex5Var.h == null && !ex5Var.e.e() && ex5Var.b() <= 2) {
                    ix5Var.p1.e(false, true);
                }
                ex5Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((b36) this.b).l(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((c36) this.b).a((String) obj);
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        a66 a66Var = (a66) this.b;
        gu5 I0 = pl.I0(d9dVar, false);
        if (!a66Var.a.equals(I0)) {
            a66Var.a = I0;
            a66Var.requestLayout();
        }
        int childCount = a66Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            knc.b(a66Var.getChildAt(i), d9dVar);
        }
        return d9dVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        sn2 sn2Var = (sn2) this.b;
        sn2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((kl4) ((ll4) sn2Var.d)).c.m().delete();
        return sn2Var.E();
    }

    public /* synthetic */ p35(Object obj, byte b) {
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
