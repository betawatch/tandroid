// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh1 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ule f;

    public /* synthetic */ mh1(Object obj, Context context, int i, long j, ule uleVar, byte b) {
        this.a = b;
        this.b = obj;
        this.c = context;
        this.d = i;
        this.e = j;
        this.f = uleVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                final dz0 dz0Var = (dz0) obj2;
                final l2d l2dVar = (l2d) obj;
                final byte b2 = 0;
                final Context context = this.c;
                final int i = this.d;
                final long j = this.e;
                final ule uleVar = this.f;
                nm.h3(new Runnable() { // from class: qh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        dz0 dz0Var2 = dz0Var;
                        l2d l2dVar2 = l2dVar;
                        switch (b3) {
                            case 0:
                                if (l2dVar2 != null && l2dVar2.starref_program != null) {
                                    dz0Var2.dismiss();
                                    bi1.R0(context, i, l2dVar2.starref_program, j, uleVar, true);
                                    break;
                                }
                                break;
                            default:
                                if (l2dVar2 != null && l2dVar2.starref_program != null) {
                                    dz0Var2.dismiss();
                                    bi1.R0(context, i, l2dVar2.starref_program, j, uleVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            case 1:
                final dz0 dz0Var2 = (dz0) obj2;
                final l2d l2dVar2 = (l2d) obj;
                final byte b3 = 1;
                final Context context2 = this.c;
                final int i2 = this.d;
                final long j2 = this.e;
                final ule uleVar2 = this.f;
                nm.h3(new Runnable() { // from class: qh1
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b32 = b3;
                        dz0 dz0Var22 = dz0Var2;
                        l2d l2dVar22 = l2dVar2;
                        switch (b32) {
                            case 0:
                                if (l2dVar22 != null && l2dVar22.starref_program != null) {
                                    dz0Var22.dismiss();
                                    bi1.R0(context2, i2, l2dVar22.starref_program, j2, uleVar2, true);
                                    break;
                                }
                                break;
                            default:
                                if (l2dVar22 != null && l2dVar22.starref_program != null) {
                                    dz0Var22.dismiss();
                                    bi1.R0(context2, i2, l2dVar22.starref_program, j2, uleVar2, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                ((dz0[]) obj2)[0].dismiss();
                bi1.S0(this.c, this.d, (yzb) obj, this.e, this.f);
                break;
        }
    }
}
