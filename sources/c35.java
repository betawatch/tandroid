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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c35 implements vd, Continuation, o3a, oi2, o93, tv5, qhc, td1, OnSuccessListener, OnFailureListener, xe9, gz7, we9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c35(a65 a65Var, t32 t32Var) {
        this.a = (byte) 5;
        this.b = a65Var;
    }

    @Override // o3a
    public final boolean D1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // o3a
    public final wn6 E0() {
        byte b = this.a;
        return null;
    }

    @Override // o3a
    public final void Y1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // o3a
    public final wn6 Z0() {
        byte b = this.a;
        return null;
    }

    @Override // oi2
    public final void a() {
        sl5 sl5Var = (sl5) this.b;
        float progress = 1.0f - (sl5Var.w.getProgress() * 0.143f);
        lf0 lf0Var = sl5Var.a;
        lf0Var.setScaleX(progress);
        lf0Var.setScaleY(progress);
        sl5Var.invalidate();
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        int Z;
        je6 je6Var = (je6) this.b;
        ArrayList arrayList = je6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        de6 de6Var = (de6) arrayList.get(i);
        int i2 = de6Var.a;
        int i3 = de6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (be6.f()) {
                je6Var.e = m41.b0(je6Var).M(new li0(0.1f, nwb.x0(null, nwb.Y5, false)), kh6.M0(2131748604, null)).j();
                return;
            }
            if (de6Var.a == 3 && Integer.bitCount(i3) > 1 && (!kh6.a0 ? f >= view.getMeasuredWidth() - bm.M(75.0f) : f <= bm.M(75.0f)) && (Z = je6Var.Z(i3)) != -1) {
                je6Var.n[Z] = !r6[Z];
                je6Var.d0();
                je6Var.c0();
                return;
            }
            boolean z = (be6.d(true) & i3) > 0;
            int d = be6.d(true);
            be6.i = !z ? d | i3 : d & (~i3);
            be6.k();
            je6Var.d0();
        } else if (i2 == 5 && de6Var.f) {
            SharedPreferences e1 = xi7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            bna.x1 = Boolean.valueOf(z3);
            edit.commit();
            ((gtb) view).setChecked(z3);
        }
        y35.f();
    }

    @Override // o93
    public final q93 createDataSource() {
        return ((o93) ((xu9) this.b).b).createDataSource();
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).k0(i, view);
    }

    @Override // tv5
    public final boolean e(wr3 wr3Var, int i, Bundle bundle) {
        ey2 ey2Var;
        gq gqVar = (gq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((vv5) wr3Var.b).g();
                Parcelable parcelable = (Parcelable) ((vv5) wr3Var.b).l();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        vv5 vv5Var = (vv5) wr3Var.b;
        ClipData clipData = new ClipData(vv5Var.getDescription(), new ClipData.Item(vv5Var.e()));
        if (i2 >= 31) {
            ey2Var = new dy2(clipData, 2);
        } else {
            fy2 fy2Var = new fy2();
            fy2Var.b = clipData;
            fy2Var.c = (byte) 2;
            ey2Var = fy2Var;
        }
        ey2Var.c(vv5Var.h());
        ey2Var.setExtras(bundle);
        return aqc.j(gqVar, ey2Var.build()) == null;
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        w76 w76Var = (w76) this.b;
        yv5 I0 = bm.I0(sbdVar, false);
        if (!w76Var.a.equals(I0)) {
            w76Var.a = I0;
            w76Var.requestLayout();
        }
        int childCount = w76Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            aqc.b(w76Var.getChildAt(i), sbdVar);
        }
        return sbdVar;
    }

    @Override // td1
    public final long get() {
        return ((ek8) ((cv4) this.b).a).getCaptionsVideoPosition();
    }

    @Override // qhc
    public final void h() {
        ek8 ek8Var = (ek8) this.b;
        TextView textView = ek8Var.Y0;
        boolean a = ek8Var.f0.a();
        ImageView imageView = ek8Var.W0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e35) obj).z0();
                break;
            case 10:
                ((pi5) obj).Z(true);
                break;
            case 15:
                az5 az5Var = (az5) obj;
                wn6 wn6Var = az5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < wn6Var.m(); i3++) {
                    arrayList.add(xi7.s1(az5Var.a).X1(Long.valueOf(wn6Var.j(i3))));
                }
                yh5 yh5Var = az5Var.b2;
                if (yh5Var != null) {
                    yh5Var.h(0, arrayList);
                }
                az5Var.dismiss();
                break;
            case 18:
                ((th8) obj).run();
                break;
            case 20:
                ((f46) obj).a.J1.p();
                break;
            case 24:
                String str = LaunchActivity.C1;
                bm.g((StringBuilder) obj);
                break;
            case 27:
                al6 al6Var = (al6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", al6Var.J);
                bundle.putString("ephone", al6Var.K);
                bundle.putString("phoneFormated", al6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = al6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = al6Var.N;
                al6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new sk6(al6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 28:
                il6 il6Var = (il6) obj;
                il6Var.E.P1(il6Var.s, il6Var.w, il6Var.x);
                break;
            default:
                bm6 bm6Var = (bm6) obj;
                nn6 nn6Var = bm6Var.H;
                nn6Var.B1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) nn6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new z65(bm6Var, (byte) 7), 10);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((v46) this.b).l(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((w46) this.b).a((String) obj);
    }

    @Override // o3a
    public final void p(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 9:
                ci5 ci5Var = (ci5) obj;
                ei5 ei5Var = ci5Var.J;
                ei5Var.u0(ci5Var.I);
                if (ci5Var.h == null && !ci5Var.f.e() && ci5Var.b() == 0) {
                    ei5Var.s.e(false, true);
                }
                ci5Var.f();
                break;
            default:
                wy5 wy5Var = (wy5) obj;
                az5 az5Var = wy5Var.n;
                az5Var.E0(wy5Var.f - 1);
                if (wy5Var.h == null && !wy5Var.e.e() && wy5Var.b() <= 2) {
                    az5Var.p1.e(false, true);
                }
                wy5Var.f();
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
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
        ((am4) ((bm4) ao2Var.d)).c.p().delete();
        return ao2Var.F();
    }

    public /* synthetic */ c35(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void f(ArrayList arrayList) {
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
