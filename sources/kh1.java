// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh1 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ k0c f;

    public /* synthetic */ kh1(Object obj, Context context, int i, long j, k0c k0cVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = k0cVar;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final ry0 ry0Var = (ry0) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final k0c k0cVar = this.f;
                bm.g3(new Runnable() { // from class: lh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ry0 ry0Var2 = ry0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    ry0Var2.dismiss();
                                    wh1.K0(context, i, userFull2.starref_program, j, k0cVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    ry0Var2.dismiss();
                                    wh1.K0(context, i, userFull2.starref_program, j, k0cVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final ry0 ry0Var2 = (ry0) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final k0c k0cVar2 = this.f;
                bm.g3(new Runnable() { // from class: lh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ry0 ry0Var22 = ry0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    ry0Var22.dismiss();
                                    wh1.K0(context2, i2, userFull22.starref_program, j2, k0cVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    ry0Var22.dismiss();
                                    wh1.K0(context2, i2, userFull22.starref_program, j2, k0cVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((ry0[]) obj2)[0].dismiss();
                wh1.L0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
