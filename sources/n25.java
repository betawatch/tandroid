// default package

import android.content.ClipData;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n25 implements iz9, fd, zg2, r73, js5, ycc, lc1, OnSuccessListener, OnFailureListener, ha9, qu7, ga9, d94 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n25(p25 p25Var, h22 h22Var) {
        this.a = (byte) 3;
        this.b = p25Var;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 28:
                ql6 ql6Var = (ql6) obj;
                ql6Var.setScaleX(hl.S1(1.0f, 1.019f, f));
                ql6Var.setScaleY(hl.S1(1.0f, 1.019f, f));
                break;
            default:
                ((lo6) obj).b0();
                break;
        }
    }

    @Override // iz9
    public final boolean C1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // iz9
    public final ik6 D0() {
        byte b = this.a;
        return null;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        h46 h46Var = (h46) this.b;
        os5 I0 = hl.I0(a7dVar, false);
        if (!h46Var.a.equals(I0)) {
            h46Var.a = I0;
            h46Var.requestLayout();
        }
        int childCount = h46Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            hlc.b(h46Var.getChildAt(i), a7dVar);
        }
        return a7dVar;
    }

    @Override // d94
    public final void X(float f, int i) {
        byte b = this.a;
    }

    @Override // iz9
    public final void X1(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // iz9
    public final ik6 Z0() {
        byte b = this.a;
        return null;
    }

    @Override // zg2
    public final void b() {
        hi5 hi5Var = (hi5) this.b;
        float progress = 1.0f - (hi5Var.w.getProgress() * 0.143f);
        de0 de0Var = hi5Var.a;
        de0Var.setScaleX(progress);
        de0Var.setScaleY(progress);
        hi5Var.invalidate();
    }

    @Override // r73
    public final t73 createDataSource() {
        return ((r73) ((pdd) this.b).b).createDataSource();
    }

    @Override // ha9
    public final boolean d(int i, View view) {
        return ((LanguageSelectActivity) this.b).j0(i, view);
    }

    @Override // js5
    public final boolean e(bj4 bj4Var, int i, Bundle bundle) {
        iw2 iw2Var;
        hp hpVar = (hp) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((ls5) bj4Var.b).g();
                Parcelable parcelable = (Parcelable) ((ls5) bj4Var.b).k();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        ls5 ls5Var = (ls5) bj4Var.b;
        ClipData clipData = new ClipData(ls5Var.getDescription(), new ClipData.Item(ls5Var.e()));
        if (i2 >= 31) {
            iw2Var = new hw2(clipData, 2);
        } else {
            jw2 jw2Var = new jw2();
            jw2Var.b = clipData;
            jw2Var.c = (byte) 2;
            iw2Var = jw2Var;
        }
        iw2Var.c(ls5Var.h());
        iw2Var.setExtras(bundle);
        return hlc.j(hpVar, iw2Var.build()) == null;
    }

    @Override // ycc
    public final void g() {
        pf8 pf8Var = (pf8) this.b;
        TextView textView = pf8Var.o1;
        boolean a = pf8Var.v0.a();
        ImageView imageView = pf8Var.m1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // lc1
    public final long get() {
        return ((pf8) ((h44) this.b).b).getCaptionsVideoPosition();
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        int Y;
        wa6 wa6Var = (wa6) this.b;
        ArrayList arrayList = wa6Var.s;
        if (view == null || i < 0 || i >= arrayList.size()) {
            return;
        }
        qa6 qa6Var = (qa6) arrayList.get(i);
        int i2 = qa6Var.a;
        int i3 = qa6Var.e;
        if (i2 == 3 || i2 == 4) {
            if (oa6.f()) {
                wa6Var.e = e31.b0(wa6Var).M(new dh0(0.1f, xrb.w0(null, xrb.Y5, false)), xd6.M0(2131748615, null)).j();
                return;
            }
            if (qa6Var.a == 3 && Integer.bitCount(i3) > 1 && (!xd6.a0 ? f >= view.getMeasuredWidth() - hl.M(75.0f) : f <= hl.M(75.0f)) && (Y = wa6Var.Y(i3)) != -1) {
                wa6Var.n[Y] = !r6[Y];
                wa6Var.c0();
                wa6Var.b0();
                return;
            }
            boolean z = (oa6.d(true) & i3) > 0;
            int d = oa6.d(true);
            oa6.i = !z ? d | i3 : d & (~i3);
            oa6.k();
            wa6Var.c0();
        } else if (i2 == 5 && qa6Var.f) {
            SharedPreferences e1 = ef7.e1();
            boolean z2 = e1.getBoolean("view_animations", true);
            SharedPreferences.Editor edit = e1.edit();
            boolean z3 = !z2;
            edit.putBoolean("view_animations", z3);
            qia.y1 = Boolean.valueOf(z3);
            edit.commit();
            ((pob) view).setChecked(z3);
        }
        n05.f();
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ((i16) this.b).n(exc);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ((j16) this.b).a((String) obj);
    }

    @Override // iz9
    public final void p(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 7:
                re5 re5Var = (re5) obj;
                te5 te5Var = re5Var.J;
                te5Var.t0(re5Var.I);
                if (re5Var.h == null && !re5Var.f.e() && re5Var.b() == 0) {
                    te5Var.s.e(false, true);
                }
                re5Var.f();
                break;
            default:
                kv5 kv5Var = (kv5) obj;
                ov5 ov5Var = kv5Var.n;
                ov5Var.K0(kv5Var.f - 1);
                if (kv5Var.h == null && !kv5Var.e.e() && kv5Var.b() <= 2) {
                    ov5Var.t1.e(false, true);
                }
                kv5Var.f();
                break;
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        return false;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        int i2;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 8:
                ((ff5) obj).Y(true);
                break;
            case 13:
                ov5 ov5Var = (ov5) obj;
                ik6 ik6Var = ov5Var.Z1;
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < ik6Var.m(); i3++) {
                    arrayList.add(ef7.s1(ov5Var.a).X1(Long.valueOf(ik6Var.j(i3))));
                }
                ne5 ne5Var = ov5Var.f2;
                if (ne5Var != null) {
                    ne5Var.g(0, arrayList);
                }
                ov5Var.dismiss();
                break;
            case 16:
                ((fd8) obj).run();
                break;
            case 18:
                ((t06) obj).a.Z1.p();
                break;
            case 22:
                String str = LaunchActivity.C1;
                hl.g((StringBuilder) obj);
                break;
            case 25:
                nh6 nh6Var = (nh6) obj;
                Bundle bundle = new Bundle();
                bundle.putString("phone", nh6Var.J);
                bundle.putString("ephone", nh6Var.K);
                bundle.putString("phoneFormated", nh6Var.M);
                TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = new TLRPC.TL_auth_resetLoginEmail();
                tL_auth_resetLoginEmail.phone_number = nh6Var.M;
                tL_auth_resetLoginEmail.phone_code_hash = nh6Var.N;
                nh6Var.a0.getConnectionsManager().sendRequest(tL_auth_resetLoginEmail, new fh6(nh6Var, bundle, tL_auth_resetLoginEmail, b2), 10);
                break;
            case 26:
                vh6 vh6Var = (vh6) obj;
                vh6Var.E.N1(vh6Var.s, vh6Var.w, vh6Var.x);
                break;
            default:
                ni6 ni6Var = (ni6) obj;
                ak6 ak6Var = ni6Var.H;
                ak6Var.A1(0, true);
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Forgot password";
                i2 = ((e) ak6Var).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(deleteaccount, new o35(ni6Var, (byte) 7), 10);
                break;
        }
    }

    public /* synthetic */ n25(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void f(ArrayList arrayList) {
    }

    private final void i(ArrayList arrayList) {
    }

    private final void a(float f, int i) {
    }

    private final void c(float f, int i) {
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
    }
}
