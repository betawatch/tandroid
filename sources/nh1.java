// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh1 implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ cyb f;

    public /* synthetic */ nh1(Object obj, Context context, int i, long j, cyb cybVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = cybVar;
    }

    @Override // cnc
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
                final cyb cybVar = this.f;
                bm.f3(new Runnable() { // from class: oh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        vy0 vy0Var2 = vy0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    vy0Var2.dismiss();
                                    zh1.K0(context, i, userFull2.starref_program, j, cybVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    vy0Var2.dismiss();
                                    zh1.K0(context, i, userFull2.starref_program, j, cybVar, true);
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
                final cyb cybVar2 = this.f;
                bm.f3(new Runnable() { // from class: oh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        vy0 vy0Var22 = vy0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    vy0Var22.dismiss();
                                    zh1.K0(context2, i2, userFull22.starref_program, j2, cybVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    vy0Var22.dismiss();
                                    zh1.K0(context2, i2, userFull22.starref_program, j2, cybVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((vy0[]) obj2)[0].dismiss();
                zh1.L0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
