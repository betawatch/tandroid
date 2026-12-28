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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rt0 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ rt0(int i, ze zeVar, Context context, long j, wie wieVar, sv0 sv0Var, p pVar) {
        this.b = i;
        this.d = zeVar;
        this.e = context;
        this.c = j;
        this.f = wieVar;
        this.g = sv0Var;
        this.h = pVar;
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
                nm.h3(new tt0(tLObject, this.b, (ze) obj5, (Context) obj3, this.c, (wie) obj4, (sv0) obj2, (p) obj));
                break;
            case 1:
                nm.h3(new tt0(this.b, tL_error, (iu0) obj5, (y2c) obj3, (TwoStepVerificationActivity) obj4, (v00) obj2, (e) obj, this.c));
                break;
            case 2:
                mg5 mg5Var = (mg5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                ne2 ne2Var = (ne2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof ezc;
                long j = this.c;
                if (z) {
                    ezc ezcVar = (ezc) tLObject;
                    gj7.w1(mg5Var.a).f4(ezcVar, false);
                    nm.h3(new ng2(mg5Var, ezcVar, j, (byte) 26));
                } else {
                    mg5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    nm.h3(new ke5((Object) mg5Var, (Object) hashSet, (Object) ne2Var, (Object) str, (byte) 0));
                    break;
                }
                break;
            case 3:
                String str2 = LaunchActivity.I1;
                nm.h3(new tt0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (qzc) obj2, (String) obj, this.c));
                break;
            default:
                Activity activity = (Activity) obj5;
                wie wieVar = (wie) obj4;
                byte[] bArr = (byte[]) obj3;
                yv1 yv1Var = (yv1) obj2;
                xa7 xa7Var = (xa7) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        nm.i3(new mj9(yv1Var, activity, wieVar, xa7Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof r6d)) {
                    if (!(tLObject instanceof s6d)) {
                        if (tLObject instanceof q6d) {
                            nm.i3(new en1(yv1Var, i, xa7Var), 200L);
                            break;
                        }
                    } else {
                        nm.i3(new mj9(yv1Var, activity, wieVar, xa7Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    nm.h3(new aw6(tLObject, (Object) activity, (Object) wieVar, this.c, (Object) bArr, (Object) yv1Var, (Object) xa7Var, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rt0(int i, iu0 iu0Var, y2c y2cVar, TwoStepVerificationActivity twoStepVerificationActivity, v00 v00Var, e eVar, long j) {
        this.b = i;
        this.d = iu0Var;
        this.e = y2cVar;
        this.f = twoStepVerificationActivity;
        this.g = v00Var;
        this.h = eVar;
        this.c = j;
    }

    public /* synthetic */ rt0(mg5 mg5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, ne2 ne2Var, String str) {
        this.d = mg5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = ne2Var;
        this.h = str;
    }

    public /* synthetic */ rt0(Activity activity, wie wieVar, long j, byte[] bArr, yv1 yv1Var, xa7 xa7Var, int i) {
        this.d = activity;
        this.f = wieVar;
        this.c = j;
        this.e = bArr;
        this.g = yv1Var;
        this.h = xa7Var;
        this.b = i;
    }

    public /* synthetic */ rt0(LaunchActivity launchActivity, int i, String str, String str2, qzc qzcVar, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = qzcVar;
        this.h = str3;
        this.c = j;
    }
}
