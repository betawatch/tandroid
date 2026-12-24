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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ct0 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ct0(int i, de deVar, Context context, long j, k0c k0cVar, gv0 gv0Var, p pVar) {
        this.b = i;
        this.d = deVar;
        this.e = context;
        this.c = j;
        this.f = k0cVar;
        this.g = gv0Var;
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
                bm.g3(new ft0(tLObject, this.b, (de) obj5, (Context) obj3, this.c, (k0c) obj4, (gv0) obj2, (p) obj));
                break;
            case 1:
                bm.g3(new ft0(this.b, tL_error, (vt0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (h00) obj2, (e) obj, this.c));
                break;
            case 2:
                jg5 jg5Var = (jg5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                ze2 ze2Var = (ze2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pk7.u1(jg5Var.a).b4(updates, false);
                    bm.g3(new bh2(jg5Var, updates, j, (byte) 24));
                } else {
                    jg5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    bm.g3(new hd5((Object) jg5Var, (Object) hashSet, (Object) ze2Var, (Object) str, (byte) 0));
                    break;
                }
                break;
            case 3:
                String str2 = LaunchActivity.G1;
                bm.g3(new ft0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                break;
            default:
                Activity activity = (Activity) obj5;
                k0c k0cVar = (k0c) obj4;
                byte[] bArr = (byte[]) obj3;
                zv1 zv1Var = (zv1) obj2;
                fc7 fc7Var = (fc7) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        bm.h3(new cm9(zv1Var, activity, k0cVar, fc7Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            bm.h3(new ym1(zv1Var, i, fc7Var), 200L);
                            break;
                        }
                    } else {
                        bm.h3(new cm9(zv1Var, activity, k0cVar, fc7Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    bm.g3(new ax6(tLObject, (Object) activity, (Object) k0cVar, this.c, (Object) bArr, (Object) zv1Var, (Object) fc7Var, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ct0(int i, vt0 vt0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, h00 h00Var, e eVar, long j) {
        this.b = i;
        this.d = vt0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = h00Var;
        this.h = eVar;
        this.c = j;
    }

    public /* synthetic */ ct0(jg5 jg5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, ze2 ze2Var, String str) {
        this.d = jg5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = ze2Var;
        this.h = str;
    }

    public /* synthetic */ ct0(Activity activity, k0c k0cVar, long j, byte[] bArr, zv1 zv1Var, fc7 fc7Var, int i) {
        this.d = activity;
        this.f = k0cVar;
        this.c = j;
        this.e = bArr;
        this.g = zv1Var;
        this.h = fc7Var;
        this.b = i;
    }

    public /* synthetic */ ct0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
