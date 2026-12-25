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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class tu0 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ tu0(int i, ef efVar, Context context, long j, z6c z6cVar, ww0 ww0Var, o oVar) {
        this.b = i;
        this.d = efVar;
        this.e = context;
        this.c = j;
        this.f = z6cVar;
        this.g = ww0Var;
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
                cn.g3(new wu0(tLObject, this.b, (ef) obj5, (Context) obj3, this.c, (z6c) obj4, (ww0) obj2, (o) obj));
                break;
            case 1:
                cn.g3(new wu0(this.b, tL_error, (mv0) obj5, (TLRPC.TL_inputCheckPasswordSRP) obj3, (TwoStepVerificationActivity) obj4, (m10) obj2, (e) obj, this.c));
                break;
            case 2:
                ul5 ul5Var = (ul5) obj5;
                HashSet hashSet = (HashSet) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj4;
                dh2 dh2Var = (dh2) obj2;
                String str = (String) obj;
                boolean z = tLObject instanceof TLRPC.Updates;
                long j = this.c;
                if (z) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    cq7.w1(ul5Var.a).e4(updates, false);
                    cn.g3(new gj2(ul5Var, updates, j, (byte) 26));
                } else {
                    ul5Var.getClass();
                    if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                        hashSet.add(Long.valueOf(j));
                    }
                }
                if (atomicInteger.incrementAndGet() == i && !hashSet.isEmpty()) {
                    cn.g3(new ti5((Object) ul5Var, (Object) hashSet, (Object) dh2Var, (Object) str, (byte) 0));
                    break;
                }
                break;
            case 3:
                String str2 = LaunchActivity.I1;
                cn.g3(new wu0((LaunchActivity) obj5, tLObject, this.b, (String) obj3, (String) obj4, (TLRPC.User) obj2, (String) obj, this.c));
                break;
            default:
                Activity activity = (Activity) obj5;
                z6c z6cVar = (z6c) obj4;
                byte[] bArr = (byte[]) obj3;
                wx1 wx1Var = (wx1) obj2;
                qh7 qh7Var = (qh7) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        cn.h3(new wr9(wx1Var, activity, z6cVar, qh7Var, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultChooseOption)) {
                    if (!(tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultReported)) {
                        if (tLObject instanceof TLRPC.TL_channels_sponsoredMessageReportResultAdsHidden) {
                            cn.h3(new to1(wx1Var, i, qh7Var), 200L);
                            break;
                        }
                    } else {
                        cn.h3(new wr9(wx1Var, activity, z6cVar, qh7Var, (byte) 0), 200L);
                        break;
                    }
                } else {
                    cn.g3(new p27(tLObject, (Object) activity, (Object) z6cVar, this.c, (Object) bArr, (Object) wx1Var, (Object) qh7Var, (byte) 4));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tu0(int i, mv0 mv0Var, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity, m10 m10Var, e eVar, long j) {
        this.b = i;
        this.d = mv0Var;
        this.e = tL_inputCheckPasswordSRP;
        this.f = twoStepVerificationActivity;
        this.g = m10Var;
        this.h = eVar;
        this.c = j;
    }

    public /* synthetic */ tu0(ul5 ul5Var, long j, HashSet hashSet, AtomicInteger atomicInteger, int i, dh2 dh2Var, String str) {
        this.d = ul5Var;
        this.c = j;
        this.e = hashSet;
        this.f = atomicInteger;
        this.b = i;
        this.g = dh2Var;
        this.h = str;
    }

    public /* synthetic */ tu0(Activity activity, z6c z6cVar, long j, byte[] bArr, wx1 wx1Var, qh7 qh7Var, int i) {
        this.d = activity;
        this.f = z6cVar;
        this.c = j;
        this.e = bArr;
        this.g = wx1Var;
        this.h = qh7Var;
        this.b = i;
    }

    public /* synthetic */ tu0(LaunchActivity launchActivity, int i, String str, String str2, TLRPC.User user, String str3, long j) {
        this.d = launchActivity;
        this.b = i;
        this.e = str;
        this.f = str2;
        this.g = user;
        this.h = str3;
        this.c = j;
    }
}
