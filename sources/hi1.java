// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hi1 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ f6c f;

    public /* synthetic */ hi1(Object obj, Context context, int i, long j, f6c f6cVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = f6cVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final jz0 jz0Var = (jz0) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final f6c f6cVar = this.f;
                cm.f3(new Runnable() { // from class: ii1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        jz0 jz0Var2 = jz0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    jz0Var2.dismiss();
                                    ti1.R0(context, i, userFull2.starref_program, j, f6cVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    jz0Var2.dismiss();
                                    ti1.R0(context, i, userFull2.starref_program, j, f6cVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final jz0 jz0Var2 = (jz0) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final f6c f6cVar2 = this.f;
                cm.f3(new Runnable() { // from class: ii1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        jz0 jz0Var22 = jz0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    jz0Var22.dismiss();
                                    ti1.R0(context2, i2, userFull22.starref_program, j2, f6cVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    jz0Var22.dismiss();
                                    ti1.R0(context2, i2, userFull22.starref_program, j2, f6cVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((jz0[]) obj2)[0].dismiss();
                ti1.S0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
