// default package

import android.app.Activity;
import android.content.Context;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pu0 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ pu0(int i, df dfVar, Context context, long j, bqd bqdVar, sw0 sw0Var, o oVar) {
        this.b = i;
        this.d = dfVar;
        this.e = context;
        this.c = j;
        this.f = bqdVar;
        this.g = sw0Var;
        this.h = oVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.e;
        Object obj4 = this.f;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                an.h3(new ru0(tLObject, this.b, (df) obj5, (Context) obj3, this.c, (bqd) obj4, (sw0) obj2, (o) obj));
                break;
            case 1:
                an.h3(new ru0(this.b, tL_error, (iv0) obj5, (w2c) obj3, (TwoStepVerificationActivity) obj4, (k10) obj2, (e) obj, this.c));
                break;
            case 2:
                nl5 nl5Var = (nl5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                vg2 vg2Var = (vg2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    wp7.w1(nl5Var.a).f4(updates, false);
                    an.h3(new yi2(nl5Var, updates, j, (byte) 26));
                } else {
                    nl5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    an.h3(new mi5((Object) nl5Var, (Object) hashSet, (Object) vg2Var, (Object) str, (byte) 0));
                    break;
                }
                break;
            case 3:
                String str2 = LaunchActivity.I1;
                an.h3(new ru0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                break;
            default:
                Activity activity = (Activity) obj5;
                bqd bqdVar = (bqd) obj4;
                byte[] bArr = (byte[]) obj3;
                qx1 qx1Var = (qx1) obj2;
                hh7 hh7Var = (hh7) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        an.i3(new rr9(qx1Var, activity, bqdVar, hh7Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof lhc)) {
                    if (!(tLObject instanceof mhc)) {
                        if (tLObject instanceof khc) {
                            an.i3(new oo1(qx1Var, i, hh7Var), 200L);
                            break;
                        }
                    } else {
                        an.i3(new rr9(qx1Var, activity, bqdVar, hh7Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    an.h3(new i27(tLObject, (Object) activity, (Object) bqdVar, this.c, (Object) bArr, (Object) qx1Var, (Object) hh7Var, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pu0(int i, iv0 iv0Var, w2c w2cVar, TwoStepVerificationActivity twoStepVerificationActivity, k10 k10Var, e eVar, long j) {
        this.b = i;
        this.d = iv0Var;
        this.e = w2cVar;
        this.f = twoStepVerificationActivity;
        this.g = k10Var;
        this.h = eVar;
        this.c = j;
    }

    public /* synthetic */ pu0(nl5 nl5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, vg2 vg2Var, String str) {
        this.d = nl5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = vg2Var;
        this.h = str;
    }

    public /* synthetic */ pu0(Activity activity, bqd bqdVar, long j, byte[] bArr, qx1 qx1Var, hh7 hh7Var, int i) {
        this.d = activity;
        this.f = bqdVar;
        this.c = j;
        this.e = bArr;
        this.g = qx1Var;
        this.h = hh7Var;
        this.b = i;
    }

    public /* synthetic */ pu0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
