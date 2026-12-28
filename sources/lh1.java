// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh1 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ wie f;

    public /* synthetic */ lh1(Object obj, Context context, int i, long j, wie wieVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = wieVar;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final dz0 dz0Var = (dz0) obj2;
                final rzc rzcVar = (rzc) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final wie wieVar = this.f;
                nm.h3(new Runnable() { // from class: ph1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        dz0 dz0Var2 = dz0Var;
                        rzc rzcVar2 = rzcVar;
                        switch (b3) {
                            case 0:
                                if (rzcVar2 != null && rzcVar2.starref_program != null) {
                                    dz0Var2.dismiss();
                                    ai1.R0(context, i, rzcVar2.starref_program, j, wieVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (rzcVar2 != null && rzcVar2.starref_program != null) {
                                    dz0Var2.dismiss();
                                    ai1.R0(context, i, rzcVar2.starref_program, j, wieVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final dz0 dz0Var2 = (dz0) obj2;
                final rzc rzcVar2 = (rzc) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final wie wieVar2 = this.f;
                nm.h3(new Runnable() { // from class: ph1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        dz0 dz0Var22 = dz0Var2;
                        rzc rzcVar22 = rzcVar2;
                        switch (b32) {
                            case 0:
                                if (rzcVar22 != null && rzcVar22.starref_program != null) {
                                    dz0Var22.dismiss();
                                    ai1.R0(context2, i2, rzcVar22.starref_program, j2, wieVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (rzcVar22 != null && rzcVar22.starref_program != null) {
                                    dz0Var22.dismiss();
                                    ai1.R0(context2, i2, rzcVar22.starref_program, j2, wieVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((dz0[]) obj2)[0].dismiss();
                ai1.S0(this.c, this.d, (qxb) obj, this.e, this.f);
                break;
        }
    }
}
