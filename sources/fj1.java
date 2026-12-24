// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fj1 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ h8c f;

    public /* synthetic */ fj1(Object obj, Context context, int i, long j, h8c h8cVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = h8cVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final i01 i01Var = (i01) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final h8c h8cVar = this.f;
                cn.g3(new Runnable() { // from class: gj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        i01 i01Var2 = i01Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    i01Var2.dismiss();
                                    rj1.R0(context, i, userFull2.starref_program, j, h8cVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    i01Var2.dismiss();
                                    rj1.R0(context, i, userFull2.starref_program, j, h8cVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final i01 i01Var2 = (i01) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final h8c h8cVar2 = this.f;
                cn.g3(new Runnable() { // from class: gj1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        i01 i01Var22 = i01Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    i01Var22.dismiss();
                                    rj1.R0(context2, i2, userFull22.starref_program, j2, h8cVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    i01Var22.dismiss();
                                    rj1.R0(context2, i2, userFull22.starref_program, j2, h8cVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((i01[]) obj2)[0].dismiss();
                rj1.S0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
