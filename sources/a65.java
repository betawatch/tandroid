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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a65 implements Continuation, p4a, vd, aj2, aa3, qw5, hjc, wd1, OnSuccessListener, OnFailureListener, uf9, wz7, tf9, qb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a65(t65 t65Var, p32 p32Var) {
        this.a = (byte) 4;
        this.b = t65Var;
    }

    @Override // p4a
    public final uo6 S0() {
        byte b = this.a;
        return null;
    }

    @Override // p4a
    public final boolean T1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // aj2
    public final void a() {
        pm5 pm5Var = (pm5) this.b;
        float progress = 1.0f - (pm5Var.w.getProgress() * 0.143f);
        mf0 mf0Var = pm5Var.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        pm5Var.invalidate();
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        return ((LanguageSelectActivity) this.b).l0(i, view);
    }

    @Override // aa3
    public final ca3 createDataSource() {
        return ((aa3) ((yi9) this.b).a).createDataSource();
    }

    @Override // qw5
    public final boolean d(xl4 xl4Var, int i, Bundle bundle) {
        ny2 ny2Var;
        hq hqVar = (hq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((sw5) xl4Var.b).h();
                Parcelable parcelable = (Parcelable) ((sw5) xl4Var.b).j();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        sw5 sw5Var = (sw5) xl4Var.b;
        ClipData clipData = new ClipData(sw5Var.getDescription(), new ClipData.Item(sw5Var.e()));
        if (i2 >= 31) {
            ny2Var = new my2(clipData, 2);
        } else {
            oy2 oy2Var = new oy2();
            oy2Var.b = clipData;
            oy2Var.c = (byte) 2;
            ny2Var = oy2Var;
        }
        ny2Var.c(sw5Var.i());
        ny2Var.setExtras(bundle);
        return trc.j(hqVar, ny2Var.build()) == null;
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        int a0;
        hf6 hf6Var = (hf6) this.b;
        ArrayList arrayList = hf6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        bf6 bf6Var = (bf6) arrayList.get(i);
        int i2 = bf6Var.a;
        int i3 = bf6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (ze6.f()) {
                hf6Var.e = m41.b0(hf6Var).M(new mi0(0.1f, eyb.v0(null, eyb.S5, false)), ii6.M0(2131748587, null)).j();
                return;
            }
            if (bf6Var.a == 3 && Integer.bitCount(i3) > 1 && (!ii6.a0 ? f >= view.getMeasuredWidth() - bm.M(75.0f) : f <= bm.M(75.0f)) && (a0 = hf6Var.a0(i3)) != -1) {
                hf6Var.n[a0] = !r6[a0];
                hf6Var.e0();
                hf6Var.d0();
                return;
            }
            boolean z = (ze6.d(true) & i3) > 0;
            int d = ze6.d(true);
            ze6.i = !z ? d | i3 : d & (~i3);
            ze6.k();
            hf6Var.e0();
        } else if (i2 == 5 && bf6Var.f) {
            SharedPreferences e1 = mj7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            hoa.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((yub) view).setChecked(z3);
        }
        m45.f();
    }

    @Override // wd1
    public final long get() {
        return ((zk8) ((w64) this.b).a).getCaptionsVideoPosition();
    }

    @Override // hjc
    public final void i() {
        zk8 zk8Var = (zk8) this.b;
        TextView textView = zk8Var.Z0;
        boolean a = zk8Var.g0.a();
        ImageView imageView = zk8Var.X0;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // p4a
    public final void l2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 9:
                ((mj5) obj).a0(true);
                break;
            case 14:
                xz5 xz5Var = (xz5) obj;
                uo6 uo6Var = xz5Var.V1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < uo6Var.m(); i3++) {
                    arrayList.add(mj7.s1(xz5Var.a).X1(Long.valueOf(uo6Var.j(i3))));
                }
                wi5 wi5Var = xz5Var.b2;
                if (wi5Var != null) {
                    wi5Var.f(0, arrayList);
                }
                xz5Var.dismiss();
                break;
            case 17:
                ((pi8) obj).run();
                break;
            case 19:
                ((c56) obj).a.K1.p();
                break;
            case 23:
                String str = LaunchActivity.D1;
                bm.g((StringBuilder) obj);
                break;
            case 26:
                yl6 yl6Var = (yl6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", yl6Var.J);
                bundle.putString("ephone", yl6Var.K);
                bundle.putString("phoneFormated", yl6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = yl6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = yl6Var.N;
                yl6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new ql6(yl6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 27:
                gm6 gm6Var = (gm6) obj;
                gm6Var.E.Q1(gm6Var.s, gm6Var.w, gm6Var.x);
                break;
            default:
                zm6 zm6Var = (zm6) obj;
                lo6 lo6Var = zm6Var.H;
                lo6Var.C1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) lo6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new s75(zm6Var, (byte) 7), 10);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((r56) this.b).k(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((s56) this.b).a((String) obj);
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        s86 s86Var = (s86) this.b;
        vw5 I0 = bm.I0(pddVar, false);
        if (!s86Var.a.equals(I0)) {
            s86Var.a = I0;
            s86Var.requestLayout();
        }
        int childCount = s86Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            trc.b(s86Var.getChildAt(i), pddVar);
        }
        return pddVar;
    }

    @Override // p4a
    public final void s(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 8:
                aj5 aj5Var = (aj5) obj;
                cj5 cj5Var = aj5Var.J;
                cj5Var.v0(aj5Var.I);
                if (aj5Var.h == null && !aj5Var.f.e() && aj5Var.b() == 0) {
                    cj5Var.s.e(false, true);
                }
                aj5Var.f();
                break;
            default:
                tz5 tz5Var = (tz5) obj;
                xz5 xz5Var = tz5Var.n;
                xz5Var.E0(tz5Var.f - 1);
                if (tz5Var.h == null && !tz5Var.e.e() && tz5Var.b() <= 2) {
                    xz5Var.p1.e(false, true);
                }
                tz5Var.f();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        mo2 mo2Var = (mo2) this.b;
        mo2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((rm4) ((sm4) mo2Var.d)).c.v().delete();
        return mo2Var.F();
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        bq6 bq6Var = (bq6) this.b;
        bq6Var.setScaleX(bm.U1(1.0f, 1.019f, f));
        bq6Var.setScaleY(bm.U1(1.0f, 1.019f, f));
    }

    @Override // p4a
    public final uo6 u1() {
        byte b = this.a;
        return null;
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    public /* synthetic */ a65(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
