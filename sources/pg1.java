// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg1 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ atb f;

    public /* synthetic */ pg1(Object obj, Context context, int i, long j, atb atbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = atbVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final yx0 yx0Var = (yx0) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final atb atbVar = this.f;
                gl.d3(new Runnable() { // from class: qg1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        yx0 yx0Var2 = yx0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    yx0Var2.dismiss();
                                    bh1.J0(context, i, userFull2.starref_program, j, atbVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    yx0Var2.dismiss();
                                    bh1.J0(context, i, userFull2.starref_program, j, atbVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final yx0 yx0Var2 = (yx0) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final atb atbVar2 = this.f;
                gl.d3(new Runnable() { // from class: qg1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        yx0 yx0Var22 = yx0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    yx0Var22.dismiss();
                                    bh1.J0(context2, i2, userFull22.starref_program, j2, atbVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    yx0Var22.dismiss();
                                    bh1.J0(context2, i2, userFull22.starref_program, j2, atbVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((yx0[]) obj2)[0].dismiss();
                bh1.K0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
