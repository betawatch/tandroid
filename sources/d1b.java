// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class d1b implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ wue d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ d1b(k61 k61Var, int i, fyc fycVar, sy0[] sy0VarArr, long j, Activity activity, wue wueVar, boolean z, String str) {
        this.f = k61Var;
        this.b = i;
        this.h = fycVar;
        this.n = sy0VarArr;
        this.e = j;
        this.r = activity;
        this.d = wueVar;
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
                k61 k61Var = (k61) callback;
                fyc fycVar = (fyc) obj3;
                sy0[] sy0VarArr = (sy0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!k61Var.U) {
                    int i = this.b;
                    l0b v = l0b.v(i, false);
                    long j = this.e;
                    t00 t00Var = new t00(k61Var, fycVar, i, sy0VarArr, j, (byte) 12);
                    if (v.f.amount >= fycVar.pricing.amount) {
                        t00Var.run();
                        break;
                    } else {
                        new c2b(activity, this.d, fycVar.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, t00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                e3b e3bVar = (e3b) callback;
                z77 z77Var = (z77) obj3;
                wu1 wu1Var = (wu1) obj2;
                iqb iqbVar = (iqb) obj;
                if (!e3bVar.M1) {
                    long value = e3bVar.r1.getValue();
                    if ((e3bVar.K1 != null || (z77Var != null && wu1Var != null)) && e3bVar.Q1 == null) {
                        int i2 = this.b;
                        if (!gg7.w1(i2).B2()) {
                            l0b v2 = l0b.v(i2, false);
                            fd7 fd7Var = new fd7((Object) e3bVar, value, (Object) v2, (Object) z77Var, (Object) wu1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                wue wueVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new c2b(context, wueVar, value, 5, iqbVar == null ? "" : iqbVar.title, fd7Var, j2).show();
                                    break;
                                } else {
                                    new c2b(context, wueVar, value, 17, nth.r(i2, j2), fd7Var, j2).show();
                                    break;
                                }
                            } else {
                                fd7Var.run();
                                break;
                            }
                        } else {
                            rzg.b(i2);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ d1b(e3b e3bVar, z77 z77Var, wu1 wu1Var, int i, boolean z, Context context, wue wueVar, long j, iqb iqbVar) {
        this.f = e3bVar;
        this.h = z77Var;
        this.n = wu1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = wueVar;
        this.e = j;
        this.s = iqbVar;
    }
}
