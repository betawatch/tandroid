// default package

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class fwa implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ave d;
    public final /* synthetic */ long e;
    public final /* synthetic */ KeyEvent.Callback f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Context r;
    public final /* synthetic */ Object s;

    public /* synthetic */ fwa(e61 e61Var, int i, iyc iycVar, ny0[] ny0VarArr, long j, Activity activity, ave aveVar, boolean z, String str) {
        this.f = e61Var;
        this.b = i;
        this.h = iycVar;
        this.n = ny0VarArr;
        this.e = j;
        this.r = activity;
        this.d = aveVar;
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
                e61 e61Var = (e61) callback;
                iyc iycVar = (iyc) obj3;
                ny0[] ny0VarArr = (ny0[]) obj2;
                Activity activity = (Activity) this.r;
                String str = (String) obj;
                if (!e61Var.U) {
                    int i = this.b;
                    nva v = nva.v(i, false);
                    long j = this.e;
                    s00 s00Var = new s00(e61Var, iycVar, i, ny0VarArr, j, (byte) 12);
                    if (v.f.amount >= iycVar.pricing.amount) {
                        s00Var.run();
                        break;
                    } else {
                        new dxa(activity, this.d, iycVar.pricing.amount, z ? 8 : j < 0 ? 2 : 7, str, s00Var, j).show();
                        break;
                    }
                }
                break;
            default:
                fya fyaVar = (fya) callback;
                n57 n57Var = (n57) obj3;
                ku1 ku1Var = (ku1) obj2;
                jlb jlbVar = (jlb) obj;
                if (!fyaVar.M1) {
                    long value = fyaVar.r1.getValue();
                    if ((fyaVar.K1 != null || (n57Var != null && ku1Var != null)) && fyaVar.Q1 == null) {
                        int i2 = this.b;
                        if (!rd7.w1(i2).B2()) {
                            nva v2 = nva.v(i2, false);
                            sa7 sa7Var = new sa7((Object) fyaVar, value, (Object) v2, (Object) n57Var, (Object) ku1Var, (byte) 21);
                            if (v2.e && v2.m().amount < value) {
                                Context context = this.r;
                                ave aveVar = this.d;
                                long j2 = this.e;
                                if (!z) {
                                    new dxa(context, aveVar, value, 5, jlbVar == null ? "" : jlbVar.title, sa7Var, j2).show();
                                    break;
                                } else {
                                    new dxa(context, aveVar, value, 17, pth.r(i2, j2), sa7Var, j2).show();
                                    break;
                                }
                            } else {
                                sa7Var.run();
                                break;
                            }
                        } else {
                            kzg.b(i2);
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ fwa(fya fyaVar, n57 n57Var, ku1 ku1Var, int i, boolean z, Context context, ave aveVar, long j, jlb jlbVar) {
        this.f = fyaVar;
        this.h = n57Var;
        this.n = ku1Var;
        this.b = i;
        this.c = z;
        this.r = context;
        this.d = aveVar;
        this.e = j;
        this.s = jlbVar;
    }
}
