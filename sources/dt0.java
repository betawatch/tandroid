// default package

import android.app.Activity;
import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dt0 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ dt0(int i, bf bfVar, Context context, long j, ave aveVar, dv0 dv0Var, p pVar) {
        this.b = i;
        this.d = bfVar;
        this.e = context;
        this.c = j;
        this.f = aveVar;
        this.g = dv0Var;
        this.h = pVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                pm.h3(new ft0(tLObject, this.b, (bf) obj5, (Context) obj3, this.c, (ave) obj4, (dv0) obj2, (p) obj));
                break;
            case 1:
                pm.h3(new ft0(this.b, bvbVar, (ut0) obj5, (yyb) obj3, (TwoStepVerificationActivity) obj4, (s00) obj2, (e) obj, this.c));
                break;
            case 2:
                vb5 vb5Var = (vb5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                jc2 jc2Var = (jc2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof k8d;
                long j = this.c;
                if (z) {
                    k8d k8dVar = (k8d) tLObject;
                    rd7.w1(vb5Var.a).d4(k8dVar, false);
                    pm.h3(new ge2(vb5Var, k8dVar, j, (byte) 26));
                } else {
                    vb5Var.getClass();
                    if (bvbVar != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(bvbVar.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    pm.h3(new x95((Object) vb5Var, (Object) hashSet, (Object) jc2Var, (Object) str, (byte) 0));
                    break;
                }
                break;
            case 3:
                String str2 = LaunchActivity.I1;
                pm.h3(new ft0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (w8d) obj2, (String) obj, this.c));
                break;
            default:
                Activity activity = (Activity) obj5;
                ave aveVar = (ave) obj4;
                byte[] bArr = (byte[]) obj3;
                ku1 ku1Var = (ku1) obj2;
                n57 n57Var = (n57) obj;
                if (tLObject == null) {
                    if (bvbVar != null && "AD_EXPIRED".equalsIgnoreCase(bvbVar.text)) {
                        pm.i3(new ac9(ku1Var, activity, aveVar, n57Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof rhd)) {
                    if (!(tLObject instanceof shd)) {
                        if (tLObject instanceof qhd) {
                            pm.i3(new fm1(ku1Var, i, n57Var), 200L);
                            break;
                        }
                    } else {
                        pm.i3(new ac9(ku1Var, activity, aveVar, n57Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    pm.h3(new br6(tLObject, (Object) activity, (Object) aveVar, this.c, (Object) bArr, (Object) ku1Var, (Object) n57Var, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dt0(int i, ut0 ut0Var, yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity, s00 s00Var, e eVar, long j) {
        this.b = i;
        this.d = ut0Var;
        this.e = yybVar;
        this.f = twoStepVerificationActivity;
        this.g = s00Var;
        this.h = eVar;
        this.c = j;
    }

    public /* synthetic */ dt0(vb5 vb5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, jc2 jc2Var, String str) {
        this.d = vb5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = jc2Var;
        this.h = str;
    }

    public /* synthetic */ dt0(Activity activity, ave aveVar, long j, byte[] bArr, ku1 ku1Var, n57 n57Var, int i) {
        this.d = activity;
        this.f = aveVar;
        this.c = j;
        this.e = bArr;
        this.g = ku1Var;
        this.h = n57Var;
        this.b = i;
    }

    public /* synthetic */ dt0(LaunchActivity launchActivity, int i, String str, String str2, w8d w8dVar, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = w8dVar;
        this.h = str3;
        this.c = j;
    }
}
