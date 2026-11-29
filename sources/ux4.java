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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux4 implements st7, l05, fe, Continuation, jy9, xh2, n83, bs5, ccc, kd1, OnSuccessListener, OnFailureListener, k99, j99 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ux4(p25 p25Var, d32 d32Var) {
        this.a = (byte) 7;
        this.b = p25Var;
    }

    @Override // jy9
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // jy9
    public final zj6 D0() {
        byte b = this.a;
        return null;
    }

    @Override // st7
    public final t5d R(View view, t5d t5dVar) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ay4) obj).q1.j(t5dVar);
                return t5d.b;
            default:
                z36 z36Var = (z36) obj;
                gs5 H0 = hm.H0(t5dVar, false);
                if (!z36Var.a.equals(H0)) {
                    z36Var.a = H0;
                    z36Var.requestLayout();
                }
                int childCount = z36Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    lkc.b(z36Var.getChildAt(i), t5dVar);
                }
                return t5dVar;
        }
    }

    @Override // jy9
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // ccc
    public final void a() {
        re8 re8Var = (re8) this.b;
        TextView textView = re8Var.o1;
        boolean a = re8Var.v0.a();
        ImageView imageView = re8Var.m1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // jy9
    public final zj6 a1() {
        byte b = this.a;
        return null;
    }

    @Override // bs5
    public final boolean b(dj4 dj4Var, int i, Bundle bundle) {
        dx2 dx2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ds5) dj4Var.b).g();
                Parcelable parcelable = (Parcelable) ((ds5) dj4Var.b).k();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        ds5 ds5Var = (ds5) dj4Var.b;
        ClipData clipData = new ClipData(ds5Var.getDescription(), new ClipData.Item(ds5Var.e()));
        if (i2 >= 31) {
            dx2Var = new cx2(clipData, 2);
        } else {
            ex2 ex2Var = new ex2();
            ex2Var.b = clipData;
            ex2Var.c = (byte) 2;
            dx2Var = ex2Var;
        }
        dx2Var.c(ds5Var.h());
        dx2Var.setExtras(bundle);
        return lkc.j(hqVar, dx2Var.build()) == null;
    }

    @Override // n83
    public final p83 createDataSource() {
        return ((n83) ((jcd) this.b).b).createDataSource();
    }

    @Override // k99
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override // xh2
    public final void e() {
        yh5 yh5Var = (yh5) this.b;
        float progress = 1.0f - (yh5Var.w.getProgress() * 0.143f);
        df0 df0Var = yh5Var.a;
        df0Var.setScaleX(progress);
        df0Var.setScaleY(progress);
        yh5Var.invalidate();
    }

    @Override // kd1
    public final long get() {
        return ((re8) ((a54) this.b).b).getCaptionsVideoPosition();
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        int Z;
        oa6 oa6Var = (oa6) this.b;
        ArrayList arrayList = oa6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        ia6 ia6Var = (ia6) arrayList.get(i);
        int i2 = ia6Var.a;
        int i3 = ia6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (ga6.f()) {
                oa6Var.e = d41.b0(oa6Var).M(new di0(0.1f, brb.w0(null, brb.Y5, false)), nd6.M0(2131748591, null)).j();
                return;
            }
            if (ia6Var.a == 3 && Integer.bitCount(i3) > 1 && (!nd6.a0 ? f >= view.getMeasuredWidth() - hm.L(75.0f) : f <= hm.L(75.0f)) && (Z = oa6Var.Z(i3)) != -1) {
                oa6Var.n[Z] = !r6[Z];
                oa6Var.d0();
                oa6Var.c0();
                return;
            }
            boolean z = (ga6.d(true) & i3) > 0;
            int d = ga6.d(true);
            ga6.i = !z ? d | i3 : d & (~i3);
            ga6.k();
            oa6Var.d0();
        } else if (i2 == 5 && ia6Var.f) {
            SharedPreferences f1 = ye7.f1();
            boolean z2 = f1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = f1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            rha.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((tnb) view).setChecked(z3);
        }
        o05.f();
    }

    @Override // l05
    public final int i() {
        return brb.v0(brb.a7, ((uy4) this.b).J0);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((a16) this.b).n(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((b16) this.b).a((String) obj);
    }

    @Override // jy9
    public final void p(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                je5 je5Var = (je5) obj;
                le5 le5Var = je5Var.J;
                le5Var.u0(je5Var.I);
                if (je5Var.h == null && !je5Var.f.e() && je5Var.b() == 0) {
                    le5Var.s.e(false, true);
                }
                je5Var.f();
                break;
            default:
                cv5 cv5Var = (cv5) obj;
                gv5 gv5Var = cv5Var.n;
                gv5Var.K0(cv5Var.f - 1);
                if (cv5Var.h == null && !cv5Var.e.e() && cv5Var.b() <= 2) {
                    gv5Var.t1.e(false, true);
                }
                cv5Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        hn2 hn2Var = (hn2) this.b;
        hn2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((wj4) ((xj4) hn2Var.d)).c.m().delete();
        return hn2Var.E();
    }

    @Override // j99
    public final boolean u(View view) {
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 2:
                ((uz4) obj).F0();
                break;
            case 12:
                ((we5) obj).Z(true);
                break;
            case 17:
                gv5 gv5Var = (gv5) obj;
                zj6 zj6Var = gv5Var.Z1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < zj6Var.m(); i2++) {
                    arrayList.add(ye7.t1(gv5Var.a).Y1(Long.valueOf(zj6Var.j(i2))));
                }
                fe5 fe5Var = gv5Var.f2;
                if (fe5Var != null) {
                    fe5Var.g(0, arrayList);
                }
                gv5Var.dismiss();
                break;
            case 20:
                ((hc8) obj).run();
                break;
            case 22:
                ((l06) obj).a.Z1.p();
                break;
            case 26:
                String str = LaunchActivity.C1;
                hm.g((StringBuilder) obj);
                break;
            default:
                dh6 dh6Var = (dh6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", dh6Var.J);
                bundle.putString("ephone", dh6Var.K);
                bundle.putString("phoneFormated", dh6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = dh6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = dh6Var.N;
                dh6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new vg6(dh6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
        }
    }

    public /* synthetic */ ux4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(ArrayList arrayList) {
    }

    private final void f(ArrayList arrayList) {
    }

    @Override // j99
    public final void r(View view, float f, float f2) {
    }
}
