// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class g6b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wie d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ g6b(v61 v61Var, int i, qqc qqcVar, dz0[] dz0VarArr, long j, Activity activity, wie wieVar, boolean z, String str) {
        this.f = v61Var;
        this.b = i;
        this.h = qqcVar;
        this.n = dz0VarArr;
        this.e = j;
        this.r = activity;
        this.d = wieVar;
        this.c = z;
        this.s = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.s;
        boolean z = this.c;
        Object obj2 = this.n;
        Object obj3 = this.h;
        KeyEvent.Callback callback = this.f;
        switch (b) {
            case 0:
                v61 v61Var = (v61) callback;
                qqc qqcVar = (qqc) obj3;
                dz0[] dz0VarArr = (dz0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!v61Var.U) {
                    int i = this.b;
                    o5b v = o5b.v(i, false);
                    long j = this.e;
                    v00 v00Var = new v00((Object) v61Var, (Object) qqcVar, i, (Object) dz0VarArr, j, (byte) 11);
                    if (v.f.amount >= qqcVar.pricing.amount) {
                        v00Var.run();
                        break;
                    } else {
                        new h7b(activity, this.d, qqcVar.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, v00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                j8b j8bVar = (j8b) callback;
                xa7 xa7Var = (xa7) obj3;
                yv1 yv1Var = (yv1) obj2;
                tub tubVar = (tub) obj;
                if (!j8bVar.M1) {
                    long value = j8bVar.r1.getValue();
                    if ((j8bVar.K1 != null || (xa7Var != null && yv1Var != null)) && j8bVar.Q1 == null) {
                        int i2 = this.b;
                        if (!gj7.w1(i2).B2()) {
                            o5b v2 = o5b.v(i2, false);
                            mg7 mg7Var = new mg7((Object) j8bVar, value, (Object) v2, (Object) xa7Var, (Object) yv1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                wie wieVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new h7b(context, wieVar, value, 5, tubVar == null ? "" : tubVar.title, mg7Var, j2).show();
                                    break;
                                } else {
                                    new h7b(context, wieVar, value, 17, fj3.r(i2, j2), mg7Var, j2).show();
                                    break;
                                }
                            } else {
                                mg7Var.run();
                                break;
                            }
                        } else {
                            jog.b(i2);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ g6b(j8b j8bVar, xa7 xa7Var, yv1 yv1Var, int i, boolean z, Context context, wie wieVar, long j, tub tubVar) {
        this.f = j8bVar;
        this.h = xa7Var;
        this.n = yv1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = wieVar;
        this.e = j;
        this.s = tubVar;
    }
}
