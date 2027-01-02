// default package

import android.content.Context;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ma7 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ ma7(rd7 rd7Var, Context context, bf bfVar, bg7 bg7Var, long j, x92 x92Var, e eVar, ede edeVar) {
        this.d = rd7Var;
        this.c = context;
        this.e = bfVar;
        this.f = bg7Var;
        this.b = j;
        this.g = x92Var;
        this.h = eVar;
        this.i = edeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final bvb bvbVar) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj6;
                bf bfVar = (bf) obj5;
                bg7 bg7Var = (bg7) obj4;
                x92 x92Var = (x92) obj3;
                e eVar = (e) obj2;
                ede edeVar = (ede) obj;
                Context context = this.c;
                if (bvbVar != null) {
                    if (x92Var != null) {
                        x92Var.run();
                    }
                    pm.h3(new lb7((Object) rd7Var, (Object) bg7Var, (Object) context, (Object) bfVar, (Object) bvbVar, (Object) eVar, (Object) edeVar, (byte) 0));
                    break;
                } else {
                    if (context != null) {
                        pm.h3(new ig(bfVar, context));
                    }
                    k8d k8dVar = (k8d) tLObject;
                    rd7Var.d4(k8dVar, false);
                    pm.h3(new vd6((Object) bg7Var, (Object) k8dVar, this.b, (byte) 6));
                    break;
                }
            default:
                final nva nvaVar = (nva) obj6;
                final qjf qjfVar = (qjf) obj5;
                final String str = (String) obj4;
                final ave aveVar = (ave) obj3;
                final hnb hnbVar = (hnb) obj2;
                final String str2 = (String) obj;
                final long j = this.b;
                final Context context2 = this.c;
                pm.h3(new Runnable() { // from class: hua
                    @Override // java.lang.Runnable
                    public final void run() {
                        h36 h36Var;
                        nva nvaVar2 = nva.this;
                        TLObject tLObject2 = tLObject;
                        qjf qjfVar2 = qjfVar;
                        long j2 = j;
                        String str3 = str;
                        bvb bvbVar2 = bvbVar;
                        Context context3 = context2;
                        ave aveVar2 = aveVar;
                        hnb hnbVar2 = hnbVar;
                        String str4 = str2;
                        e R = LaunchActivity.R();
                        d41 b0 = !pm.w1(R) ? d41.b0(R) : d41.Y();
                        byte b2 = 1;
                        if (!(tLObject2 instanceof uqd)) {
                            if (bvbVar2 == null || !"BALANCE_TOO_LOW".equals(bvbVar2.text)) {
                                qjfVar2.a(0L, Boolean.FALSE);
                                b0.Q(R.raw.error, 36, md6.a0(null, null, 2131743229, bvbVar2 != null ? bvbVar2.text : "FAILED_SEND_STARS")).j();
                                return;
                            } else if (!rd7.w1(nvaVar2.a).n5()) {
                                qjfVar2.a(0L, Boolean.FALSE);
                                nva.d0(context3, aveVar2);
                                return;
                            } else {
                                boolean[] zArr = {false};
                                dxa dxaVar = new dxa(context3, aveVar2, j2, 1, hnbVar2.title, new jua(nvaVar2, zArr, str4, hnbVar2, qjfVar2, (byte) 0), 0L);
                                dxaVar.setOnDismissListener(new kua((byte) 0, qjfVar2, zArr));
                                dxaVar.show();
                                return;
                            }
                        }
                        uqd uqdVar = (uqd) tLObject2;
                        Utilities.d.b(new tta(nvaVar2, uqdVar, b2));
                        k8d k8dVar2 = uqdVar.updates;
                        e2d e2dVar = k8dVar2.update;
                        long j3 = e2dVar instanceof q2d ? -((q2d) e2dVar).channel_id : 0L;
                        if (k8dVar2.updates != null) {
                            for (int i = 0; i < uqdVar.updates.updates.size(); i++) {
                                if (uqdVar.updates.updates.get(i) instanceof q2d) {
                                    j3 = -((q2d) uqdVar.updates.updates.get(i)).channel_id;
                                }
                            }
                        }
                        qjfVar2.a(Long.valueOf(j3), Boolean.TRUE);
                        if (j3 == 0) {
                            b0.I(R.raw.stars_send, md6.M0(2131744408, null), pm.X2(md6.G((int) j2, "StarsSubscriptionCompletedText", str3))).j();
                        }
                        LaunchActivity launchActivity = LaunchActivity.N1;
                        if (launchActivity != null && (h36Var = launchActivity.z0) != null) {
                            h36Var.c(true);
                        }
                        nvaVar2.Q(true);
                        nvaVar2.P();
                    }
                });
                break;
        }
    }

    public /* synthetic */ ma7(nva nvaVar, qjf qjfVar, long j, String str, Context context, ave aveVar, hnb hnbVar, String str2) {
        this.d = nvaVar;
        this.e = qjfVar;
        this.b = j;
        this.f = str;
        this.c = context;
        this.g = aveVar;
        this.h = hnbVar;
        this.i = str2;
    }
}
