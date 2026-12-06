// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ih1 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ nvb f;

    public /* synthetic */ ih1(Object obj, Context context, int i, long j, nvb nvbVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = nvbVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final qy0 qy0Var = (qy0) obj2;
                final TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final nvb nvbVar = this.f;
                ul.e3(new Runnable() { // from class: jh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        qy0 qy0Var2 = qy0Var;
                        TLRPC.UserFull userFull2 = userFull;
                        switch (b3) {
                            case 0:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    qy0Var2.dismiss();
                                    uh1.J0(context, i, userFull2.starref_program, j, nvbVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull2 != null && userFull2.starref_program != null) {
                                    qy0Var2.dismiss();
                                    uh1.J0(context, i, userFull2.starref_program, j, nvbVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final qy0 qy0Var2 = (qy0) obj2;
                final TLRPC.UserFull userFull2 = (TLRPC.UserFull) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final nvb nvbVar2 = this.f;
                ul.e3(new Runnable() { // from class: jh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        qy0 qy0Var22 = qy0Var2;
                        TLRPC.UserFull userFull22 = userFull2;
                        switch (b32) {
                            case 0:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    qy0Var22.dismiss();
                                    uh1.J0(context2, i2, userFull22.starref_program, j2, nvbVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (userFull22 != null && userFull22.starref_program != null) {
                                    qy0Var22.dismiss();
                                    uh1.J0(context2, i2, userFull22.starref_program, j2, nvbVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((qy0[]) obj2)[0].dismiss();
                uh1.K0(this.c, this.d, (TL_payments.connectedBotStarRef) obj, this.e, this.f);
                break;
        }
    }
}
