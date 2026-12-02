// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ stb f;

    public /* synthetic */ ch1(Object obj, Context context, int i, long j, stb stbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = stbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final ky0 ky0Var = (ky0) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final stb stbVar = this.f;
                ol.d3(new Runnable() { // from class: dh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ky0 ky0Var2 = ky0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    ky0Var2.dismiss();
                                    oh1.J0(context, i, userFull2.starref_program, j, stbVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    ky0Var2.dismiss();
                                    oh1.J0(context, i, userFull2.starref_program, j, stbVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final ky0 ky0Var2 = (ky0) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final stb stbVar2 = this.f;
                ol.d3(new Runnable() { // from class: dh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ky0 ky0Var22 = ky0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    ky0Var22.dismiss();
                                    oh1.J0(context2, i2, userFull22.starref_program, j2, stbVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    ky0Var22.dismiss();
                                    oh1.J0(context2, i2, userFull22.starref_program, j2, stbVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((ky0[]) obj2)[0].dismiss();
                oh1.K0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
