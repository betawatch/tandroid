// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg1 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ trb f;

    public /* synthetic */ dg1(Object obj, Context context, int i, long j, trb trbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = trbVar;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final nx0 nx0Var = (nx0) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final trb trbVar = this.f;
                hl.d3(new Runnable() { // from class: eg1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        nx0 nx0Var2 = nx0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    nx0Var2.dismiss();
                                    pg1.I0(context, i, userFull2.starref_program, j, trbVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    nx0Var2.dismiss();
                                    pg1.I0(context, i, userFull2.starref_program, j, trbVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final nx0 nx0Var2 = (nx0) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final trb trbVar2 = this.f;
                hl.d3(new Runnable() { // from class: eg1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        nx0 nx0Var22 = nx0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    nx0Var22.dismiss();
                                    pg1.I0(context2, i2, userFull22.starref_program, j2, trbVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    nx0Var22.dismiss();
                                    pg1.I0(context2, i2, userFull22.starref_program, j2, trbVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((nx0[]) obj2)[0].dismiss();
                pg1.J0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
