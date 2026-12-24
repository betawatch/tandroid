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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu0 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ uu0(int i, ef efVar, Context context, long j, h8c h8cVar, xw0 xw0Var, o oVar) {
        this.b = i;
        this.d = efVar;
        this.e = context;
        this.c = j;
        this.f = h8cVar;
        this.g = xw0Var;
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
                cn.g3(new xu0(tLObject, this.b, (ef) obj5, (Context) obj3, this.c, (h8c) obj4, (xw0) obj2, (o) obj));
                break;
            case 1:
                cn.g3(new xu0(this.b, tL_error, (nv0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (m10) obj2, (e) obj, this.c));
                break;
            case 2:
                yl5 yl5Var = (yl5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                fh2 fh2Var = (fh2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    pq7.v1(yl5Var.a).d4(updates, false);
                    cn.g3(new ij2(yl5Var, updates, j, (byte) 26));
                } else {
                    yl5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    cn.g3(new xi5((Object) yl5Var, (Object) hashSet, (Object) fh2Var, (Object) str, (byte) 0));
                    break;
                }
                break;
            case 3:
                String str2 = LaunchActivity.J1;
                cn.g3(new xu0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                break;
            default:
                Activity activity = (Activity) obj5;
                h8c h8cVar = (h8c) obj4;
                byte[] bArr = (byte[]) obj3;
                yx1 yx1Var = (yx1) obj2;
                fi7 fi7Var = (fi7) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        cn.h3(new ws9(yx1Var, activity, h8cVar, fi7Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            cn.h3(new vo1(yx1Var, i, fi7Var), 200L);
                            break;
                        }
                    } else {
                        cn.h3(new ws9(yx1Var, activity, h8cVar, fi7Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    cn.g3(new d37(tLObject, (Object) activity, (Object) h8cVar, this.c, (Object) bArr, (Object) yx1Var, (Object) fi7Var, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ uu0(int i, nv0 nv0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, m10 m10Var, e eVar, long j) {
        this.b = i;
        this.d = nv0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = m10Var;
        this.h = eVar;
        this.c = j;
    }

    public /* synthetic */ uu0(yl5 yl5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, fh2 fh2Var, String str) {
        this.d = yl5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = fh2Var;
        this.h = str;
    }

    public /* synthetic */ uu0(Activity activity, h8c h8cVar, long j, byte[] bArr, yx1 yx1Var, fi7 fi7Var, int i) {
        this.d = activity;
        this.f = h8cVar;
        this.c = j;
        this.e = bArr;
        this.g = yx1Var;
        this.h = fi7Var;
        this.b = i;
    }

    public /* synthetic */ uu0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
