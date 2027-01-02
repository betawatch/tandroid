// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ave f;

    public /* synthetic */ rg1(Object obj, Context context, int i, long j, ave aveVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = aveVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final ny0 ny0Var = (ny0) obj2;
                final x8d x8dVar = (x8d) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final ave aveVar = this.f;
                pm.h3(new Runnable() { // from class: vg1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        ny0 ny0Var2 = ny0Var;
                        x8d x8dVar2 = x8dVar;
                        switch (b3) {
                            case 0:
                                if (x8dVar2 != null && x8dVar2.starref_program != null) {
                                    ny0Var2.dismiss();
                                    gh1.R0(context, i, x8dVar2.starref_program, j, aveVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (x8dVar2 != null && x8dVar2.starref_program != null) {
                                    ny0Var2.dismiss();
                                    gh1.R0(context, i, x8dVar2.starref_program, j, aveVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final ny0 ny0Var2 = (ny0) obj2;
                final x8d x8dVar2 = (x8d) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final ave aveVar2 = this.f;
                pm.h3(new Runnable() { // from class: vg1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        ny0 ny0Var22 = ny0Var2;
                        x8d x8dVar22 = x8dVar2;
                        switch (b32) {
                            case 0:
                                if (x8dVar22 != null && x8dVar22.starref_program != null) {
                                    ny0Var22.dismiss();
                                    gh1.R0(context2, i2, x8dVar22.starref_program, j2, aveVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (x8dVar22 != null && x8dVar22.starref_program != null) {
                                    ny0Var22.dismiss();
                                    gh1.R0(context2, i2, x8dVar22.starref_program, j2, aveVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((ny0[]) obj2)[0].dismiss();
                gh1.S0(this.c, this.d, (opb) obj, this.e, this.f);
                break;
        }
    }
}
