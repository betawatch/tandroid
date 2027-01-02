// default package

import android.animation.ValueAnimator;
import android.content.ClipData;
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
import com.google.mlkit.nl.languageid.IdentifiedLanguage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ix4 implements cr4, vu7, k15, te, Continuation, iv9, dg2, n63, qr5, xff, ed1, OnSuccessListener, OnFailureListener, q79 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ix4(t35 t35Var, nw1 nw1Var) {
        this.a = (byte) 8;
        this.b = t35Var;
    }

    @Override // iv9
    public final xj6 J0() {
        byte b = this.a;
        return null;
    }

    @Override // iv9
    public final void L2(ArrayList arrayList) {
        byte b = this.a;
    }

    @Override // iv9
    public final boolean X1(int i) {
        byte b = this.a;
        return true;
    }

    @Override // cr4
    public final void a(int i) {
        sx4 sx4Var = (sx4) this.b;
        int M = pm.M(144.0f);
        if (i <= 0) {
            M = 0;
        } else if (i <= M) {
            M = i - pm.M(8.0f);
        }
        if (M == sx4Var.I1) {
            return;
        }
        sx4Var.I1 = M;
        ValueAnimator valueAnimator = sx4Var.J1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!sx4Var.q1.isLaidOut()) {
            sx4Var.E0(M);
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(sx4Var.H1, M);
        sx4Var.J1 = ofInt;
        ofInt.addUpdateListener(new v94((Object) sx4Var, (byte) 13));
        sx4Var.J1.setDuration(350L);
        sx4Var.J1.setInterpolator(q33.h);
        sx4Var.J1.start();
    }

    @Override // qr5
    public final boolean b(ya3 ya3Var, int i, Bundle bundle) {
        iv2 iv2Var;
        vq vqVar = (vq) this.b;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((sr5) ya3Var.b).b();
                Parcelable parcelable = (Parcelable) ((sr5) ya3Var.b).d();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        sr5 sr5Var = (sr5) ya3Var.b;
        ClipData clipData = new ClipData(sr5Var.getDescription(), new ClipData.Item(sr5Var.a()));
        if (i2 >= 31) {
            iv2Var = new hv2(clipData, 2);
        } else {
            jv2 jv2Var = new jv2();
            jv2Var.b = clipData;
            jv2Var.c = (byte) 2;
            iv2Var = jv2Var;
        }
        iv2Var.c(sr5Var.c());
        iv2Var.setExtras(bundle);
        return eqf.j(vqVar, iv2Var.build()) == null;
    }

    @Override // n63
    public final p63 createDataSource() {
        return ((n63) ((o53) this.b).b).createDataSource();
    }

    @Override // dg2
    public final void d() {
        sh5 sh5Var = (sh5) this.b;
        float progress = 1.0f - (sh5Var.w.getProgress() * 0.143f);
        vf0 vf0Var = sh5Var.a;
        vf0Var.setScaleX(progress);
        vf0Var.setScaleY(progress);
        sh5Var.invalidate();
    }

    @Override // q79
    public final boolean f(int i, View view) {
        return ((LanguageSelectActivity) this.b).l0(i, view);
    }

    @Override // ed1
    public final long get() {
        return ((ue8) ((o53) this.b).b).getCaptionsVideoPosition();
    }

    @Override // k15
    public final int j() {
        return eve.u0(eve.U6, ((mz4) this.b).K0);
    }

    @Override // xff
    public final void o() {
        ue8 ue8Var = (ue8) this.b;
        TextView textView = ue8Var.d1;
        boolean a = ue8Var.j0.a();
        ImageView imageView = ue8Var.a1;
        imageView.animate().cancel();
        imageView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        imageView.setClickable(a);
        textView.animate().cancel();
        textView.animate().alpha(a ? 1.0f : 0.6f).translationY(0.0f).setDuration(150L).start();
        textView.setClickable(a);
    }

    @Override // iv9
    public final xj6 o1() {
        byte b = this.a;
        return null;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 25:
                ((o06) obj).k(exc);
                break;
            default:
                ((lc6) obj).k(exc);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 24:
                ((p06) obj2).a((String) obj);
                break;
            default:
                ju3 ju3Var = (ju3) obj2;
                List<IdentifiedLanguage> list = (List) obj;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (IdentifiedLanguage identifiedLanguage : list) {
                        if (identifiedLanguage != null) {
                            arrayList.add(new n06(identifiedLanguage.a, identifiedLanguage.b));
                        }
                    }
                }
                Collections.sort(arrayList, new mz2((byte) 29));
                String str = (String) ju3Var.b;
                qjf qjfVar = (qjf) ju3Var.c;
                int i = LocalTranslate.a;
                byte b2 = 1;
                String str2 = null;
                float f = 0.0f;
                try {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, arrayList.size()); i2++) {
                        n06 n06Var = (n06) arrayList.get(i2);
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(n06Var.a);
                        sb.append(' ');
                        sb.append(String.format(Locale.US, "%.2f", Float.valueOf(n06Var.b)));
                    }
                    xc4.b("LocalTranslate: detect [" + ((Object) sb) + "] len=" + str.length() + " \"" + (str.length() > 40 ? str.substring(0, 40) + "…" : str).replace('\n', ' ') + "\"");
                    if (!arrayList.isEmpty()) {
                        n06 n06Var2 = (n06) arrayList.get(0);
                        float f2 = n06Var2.b;
                        String str3 = n06Var2.a;
                        if (f2 >= 0.5f) {
                            if (!"und".equals(str3)) {
                                try {
                                    f = n06Var2.b;
                                    str2 = str3;
                                } catch (Exception e) {
                                    e = e;
                                    str2 = str3;
                                    xc4.g(e, true);
                                    pm.h3(new pu(qjfVar, str2, f, b2));
                                }
                            }
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                pm.h3(new pu(qjfVar, str2, f, b2));
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 3:
                ts1 ts1Var = (ts1) obj;
                switch (ts1Var.k1) {
                    case 0:
                        ku1 ku1Var = (ku1) ts1Var.l1;
                        ku1Var.getMessagesController().Q(ku1Var.getParentActivity(), ku1Var.e, ku1Var, new rc1((Object) ts1Var, (byte) 11));
                        break;
                    default:
                        nf2 nf2Var = (nf2) ts1Var.l1;
                        nf2Var.getMessagesController().Q(nf2Var.getParentActivity(), nf2Var.n, nf2Var, new rc1((Object) ts1Var, (byte) 28));
                        break;
                }
            case 13:
                ((ye5) obj).e0(true);
                break;
            case 18:
                xu5 xu5Var = (xu5) obj;
                xj6 xj6Var = xu5Var.Y1;
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < xj6Var.m(); i2++) {
                    arrayList.add(rd7.w1(xu5Var.a).b2(Long.valueOf(xj6Var.j(i2))));
                }
                ke5 ke5Var = xu5Var.e2;
                if (ke5Var != null) {
                    ke5Var.h(0, arrayList);
                }
                xu5Var.dismiss();
                break;
            case 21:
                ((lc8) obj).run();
                break;
            case 23:
                ((g06) ((kg4) obj).a).O1.p();
                break;
            default:
                String str = LaunchActivity.I1;
                pm.g((StringBuilder) obj);
                break;
        }
    }

    @Override // vu7
    public final mbg r2(View view, mbg mbgVar) {
        ((uy4) this.b).q1.j(mbgVar);
        return mbg.b;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        Exception exception;
        ll2 ll2Var = (ll2) this.b;
        ll2Var.getClass();
        if (task.isSuccessful() || (exception = task.getException()) == null || TextUtils.isEmpty(exception.getMessage()) || !exception.getMessage().contains("FID_ALREADY_USED:")) {
            return task;
        }
        Log.w("FirebaseMessaging", "FID_ALREADY_USED Detected. Retrying with FID cache clearing!");
        ((fj4) ((gj4) ll2Var.d)).c.F().delete();
        return ll2Var.I();
    }

    @Override // iv9
    public final void x(int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                oe5 oe5Var = (oe5) obj;
                qe5 qe5Var = oe5Var.M;
                qe5Var.C0(oe5Var.L);
                if (oe5Var.h == null && !oe5Var.f.e() && oe5Var.b() == 0) {
                    qe5Var.s.e(false, true);
                }
                oe5Var.f();
                break;
            default:
                o22 o22Var = (o22) obj;
                xu5 xu5Var = (xu5) o22Var.r;
                xu5Var.F0(o22Var.f - 1);
                if (o22Var.n == null && !((jv9) o22Var.h).e() && o22Var.b() <= 2) {
                    xu5Var.s1.e(false, true);
                }
                o22Var.f();
                break;
        }
    }

    public /* synthetic */ ix4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(ArrayList arrayList) {
    }

    private final void e(ArrayList arrayList) {
    }
}
