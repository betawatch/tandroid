// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh1 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ iwb f;

    public /* synthetic */ mh1(Object obj, Context context, int i, long j, iwb iwbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = iwbVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final vy0 vy0Var = (vy0) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final iwb iwbVar = this.f;
                bm.f3(new Runnable() { // from class: nh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        vy0 vy0Var2 = vy0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    vy0Var2.dismiss();
                                    yh1.J0(context, i, userFull2.starref_program, j, iwbVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    vy0Var2.dismiss();
                                    yh1.J0(context, i, userFull2.starref_program, j, iwbVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final vy0 vy0Var2 = (vy0) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final iwb iwbVar2 = this.f;
                bm.f3(new Runnable() { // from class: nh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        vy0 vy0Var22 = vy0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    vy0Var22.dismiss();
                                    yh1.J0(context2, i2, userFull22.starref_program, j2, iwbVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    vy0Var22.dismiss();
                                    yh1.J0(context2, i2, userFull22.starref_program, j2, iwbVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((vy0[]) obj2)[0].dismiss();
                yh1.K0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
