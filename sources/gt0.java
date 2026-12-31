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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt0 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ gt0(int i, bf bfVar, Context context, long j, wue wueVar, hv0 hv0Var, p pVar) {
        this.b = i;
        this.d = bfVar;
        this.e = context;
        this.c = j;
        this.f = wueVar;
        this.g = hv0Var;
        this.h = pVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                pm.h3(new it0(tLObject, this.b, (bf) obj5, (Context) obj3, this.c, (wue) obj4, (hv0) obj2, (p) obj));
                break;
            case 1:
                pm.h3(new it0(this.b, jxbVar, (xt0) obj5, (t0c) obj3, (TwoStepVerificationActivity) obj4, (t00) obj2, (e) obj, this.c));
                break;
            case 2:
                rd5 rd5Var = (rd5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                ed2 ed2Var = (ed2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof g8d;
                long j = this.c;
                if (z) {
                    g8d g8dVar = (g8d) tLObject;
                    gg7.w1(rd5Var.a).d4(g8dVar, false);
                    pm.h3(new bf2(rd5Var, g8dVar, j, (byte) 26));
                } else {
                    rd5Var.getClass();
                    if (jxbVar != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(jxbVar.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    pm.h3(new tb5((Object) rd5Var, (Object) hashSet, (Object) ed2Var, (Object) str, (byte) 0));
                    break;
                }
                break;
            case 3:
                String str2 = LaunchActivity.I1;
                pm.h3(new it0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (s8d) obj2, (String) obj, this.c));
                break;
            default:
                Activity activity = (Activity) obj5;
                wue wueVar = (wue) obj4;
                byte[] bArr = (byte[]) obj3;
                wu1 wu1Var = (wu1) obj2;
                z77 z77Var = (z77) obj;
                if (tLObject == null) {
                    if (jxbVar != null && "AD_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                        pm.i3(new tf9(wu1Var, activity, wueVar, z77Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof nhd)) {
                    if (!(tLObject instanceof ohd)) {
                        if (tLObject instanceof mhd) {
                            pm.i3(new mm1(wu1Var, i, z77Var), 200L);
                            break;
                        }
                    } else {
                        pm.i3(new tf9(wu1Var, activity, wueVar, z77Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    pm.h3(new gt6(tLObject, (Object) activity, (Object) wueVar, this.c, (Object) bArr, (Object) wu1Var, (Object) z77Var, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gt0(int i, xt0 xt0Var, t0c t0cVar, TwoStepVerificationActivity twoStepVerificationActivity, t00 t00Var, e eVar, long j) {
        this.b = i;
        this.d = xt0Var;
        this.e = t0cVar;
        this.f = twoStepVerificationActivity;
        this.g = t00Var;
        this.h = eVar;
        this.c = j;
    }

    public /* synthetic */ gt0(rd5 rd5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, ed2 ed2Var, String str) {
        this.d = rd5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = ed2Var;
        this.h = str;
    }

    public /* synthetic */ gt0(Activity activity, wue wueVar, long j, byte[] bArr, wu1 wu1Var, z77 z77Var, int i) {
        this.d = activity;
        this.f = wueVar;
        this.c = j;
        this.e = bArr;
        this.g = wu1Var;
        this.h = z77Var;
        this.b = i;
    }

    public /* synthetic */ gt0(LaunchActivity launchActivity, int i, String str, String str2, s8d s8dVar, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = s8dVar;
        this.h = str3;
        this.c = j;
    }
}
