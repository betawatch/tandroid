// default package

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fd5 implements RequestDelegate {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ fd5(df dfVar, k5 k5Var, r86 r86Var, long j, Context context, e eVar, int i, TLRPC.Peer peer) {
        this.e = dfVar;
        this.f = k5Var;
        this.g = r86Var;
        this.b = j;
        this.h = context;
        this.c = eVar;
        this.d = i;
        this.i = peer;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.i;
        Object obj2 = this.h;
        Object obj3 = this.g;
        Object obj4 = this.c;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                final ConnectionsManager connectionsManager = (ConnectionsManager) obj6;
                final TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) obj5;
                final e eVar = (e) obj4;
                final iv0 iv0Var = (iv0) obj3;
                final k10 k10Var = (k10) obj2;
                final w2c w2cVar = (w2c) obj;
                final long j = this.b;
                final int i = this.d;
                an.h3(new Runnable() { // from class: gd5
                    @Override // java.lang.Runnable
                    public final void run() {
                        TLRPC.TL_error tL_error2 = TLRPC.TL_error.this;
                        ConnectionsManager connectionsManager2 = connectionsManager;
                        TwoStepVerificationActivity twoStepVerificationActivity2 = twoStepVerificationActivity;
                        e eVar2 = eVar;
                        long j2 = j;
                        iv0 iv0Var2 = iv0Var;
                        k10 k10Var2 = k10Var;
                        int i2 = i;
                        if (tL_error2 == null) {
                            bed bedVar = new bed();
                            bedVar.ton = true;
                            bedVar.peer = wp7.w1(i2).n1(aee.h(i2).e());
                            bedVar.tmp_password = ((ogc) tLObject).tmp_password;
                            connectionsManager2.sendRequest(bedVar, new pu0(i2, iv0Var2, w2cVar, twoStepVerificationActivity2, k10Var2, eVar2, j2));
                            return;
                        }
                        if ("SRP_ID_INVALID".equals(tL_error2.text)) {
                            connectionsManager2.sendRequest(new hrc(), new hd5(twoStepVerificationActivity2, eVar2, j2, iv0Var2, k10Var2, i2), 8);
                            return;
                        }
                        byte b2 = 0;
                        md5.a[i2] = false;
                        twoStepVerificationActivity2.B0();
                        if (md5.h(tL_error2, twoStepVerificationActivity2)) {
                            return;
                        }
                        if (!"PASSWORD_MISSING".equals(tL_error2.text)) {
                            if (!"PASSWORD_HASH_INVALID".equals(tL_error2.text)) {
                                twoStepVerificationActivity2.finishFragment();
                            }
                            w51.e0(tL_error2);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, twoStepVerificationActivity2.getResourceProvider(), twoStepVerificationActivity2.getParentActivity());
                        String M0 = oo6.M0(2131751220, null);
                        df dfVar = alertDialog$Builder.a;
                        dfVar.V = M0;
                        dfVar.X = oo6.M0(2131749162, null);
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder.j(oo6.M0(2131751214, null), new id5(twoStepVerificationActivity2, b2));
                        twoStepVerificationActivity2.showDialog(dfVar);
                    }
                });
                break;
            case 1:
                an.h3(new uu0((df) obj6, tLObject, (k5) obj5, (r86) obj3, this.b, (Context) obj2, (e) obj4, this.d, (TLRPC.Peer) obj));
                break;
            case 2:
                an.h3(new uu0((ege) obj6, tLObject, this.d, (Context) obj5, (bqd) obj4, (w51) obj3, (Boolean) obj2, this.b, (o88) obj));
                break;
            default:
                Context context = (Context) obj6;
                bqd bqdVar = (bqd) obj5;
                byte[] bArr = (byte[]) obj4;
                Runnable runnable = (Runnable) obj3;
                w51 w51Var = (w51) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (tLObject == null) {
                    if (tL_error != null && "AD_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                        an.i3(new tr9(runnable, w51Var, context, bqdVar, (byte) 1), 200L);
                        break;
                    }
                } else if (!(tLObject instanceof lhc)) {
                    if (!(tLObject instanceof mhc)) {
                        if (tLObject instanceof khc) {
                            an.i3(new q79((Object) runnable, (Object) w51Var, this.d, (byte) 5), 200L);
                            break;
                        }
                    } else {
                        an.i3(new tr9(runnable, w51Var, context, bqdVar, (byte) 0), 200L);
                        break;
                    }
                } else {
                    an.h3(new hn3((lhc) tLObject, context, bqdVar, this.b, bArr, runnable, w51Var, runnable2, (byte) 1));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fd5(ege egeVar, int i, Context context, bqd bqdVar, w51 w51Var, Boolean bool, long j, o88 o88Var) {
        this.e = egeVar;
        this.d = i;
        this.f = context;
        this.c = bqdVar;
        this.g = w51Var;
        this.h = bool;
        this.b = j;
        this.i = o88Var;
    }

    public /* synthetic */ fd5(Context context, bqd bqdVar, long j, byte[] bArr, Runnable runnable, w51 w51Var, Runnable runnable2, int i) {
        this.e = context;
        this.f = bqdVar;
        this.b = j;
        this.c = bArr;
        this.g = runnable;
        this.h = w51Var;
        this.i = runnable2;
        this.d = i;
    }

    public /* synthetic */ fd5(ConnectionsManager connectionsManager, TwoStepVerificationActivity twoStepVerificationActivity, e eVar, long j, iv0 iv0Var, k10 k10Var, int i, w2c w2cVar) {
        this.e = connectionsManager;
        this.f = twoStepVerificationActivity;
        this.c = eVar;
        this.b = j;
        this.g = iv0Var;
        this.h = k10Var;
        this.d = i;
        this.i = w2cVar;
    }
}
