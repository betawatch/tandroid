// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qg1 implements View.OnClickListener {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ ave d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Context f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ qg1(int i, ny0 ny0Var, ave aveVar, LinearLayout linearLayout, long j, Context context, opb opbVar) {
        this.b = i;
        this.c = ny0Var;
        this.d = aveVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = opbVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long j;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                opb opbVar = (opb) obj3;
                ny0 ny0Var = (ny0) obj2;
                v97 v97Var = (v97) obj;
                if (!opbVar.revoked) {
                    v97Var.run();
                    break;
                } else {
                    int i = this.b;
                    w8d b2 = rd7.w1(i).b2(Long.valueOf(opbVar.bot_id));
                    if (b2 != null) {
                        rd7.w1(i).i3(b2, 0, true, new rg1(ny0Var, this.f, i, this.e, this.d, (byte) 0));
                        break;
                    }
                }
                break;
            case 1:
                ny0 ny0Var2 = (ny0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                opb opbVar2 = (opb) obj3;
                int i2 = this.b;
                nu0 g = nu0.g(i2);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, yhf.h(i2).f());
                ViewGroup viewGroup = ny0Var2.b;
                ave aveVar = this.d;
                uv5 uv5Var = new uv5(viewGroup, aveVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    if (tLObject instanceof w8d) {
                        j = ((w8d) tLObject).id;
                    } else {
                        if (tLObject instanceof jlb) {
                            jlb jlbVar = (jlb) tLObject;
                            if (lc2.V(jlbVar)) {
                                j = -jlbVar.id;
                            }
                        }
                        i3 = i4;
                    }
                    ave aveVar2 = aveVar;
                    opb opbVar3 = opbVar2;
                    aveVar = aveVar2;
                    uv5Var.f(tLObject, j == this.e, new xi(i2, j, ny0Var2, opbVar3, aveVar2, this.f));
                    opbVar2 = opbVar3;
                    i3 = i4;
                }
                uv5Var.t = false;
                uv5Var.s = (short) 0;
                uv5Var.Y(5);
                uv5Var.d0(pm.M(24.0f), 0.0f);
                uv5Var.c0();
                break;
            default:
                r77 r77Var = (r77) obj3;
                xjf xjfVar = (xjf) obj;
                if (((ku1) obj2) != null && r77Var.q1.h0) {
                    int i5 = this.b;
                    if (!rd7.w1(i5).B2()) {
                        nva v = nva.v(i5, false);
                        wk m = v.e ? wk.m(v.m()) : null;
                        if (!r77Var.l1 && (m == null || m.b < r77Var.u1.b)) {
                            long a = r77Var.u1.a();
                            long j2 = this.e;
                            new dxa(this.f, this.d, a, 13, dp4.h(i5, j2), null, j2).show();
                            break;
                        } else {
                            xjfVar.a(new s77(r77Var.u1, r77Var.v1));
                            r77Var.dismiss();
                            break;
                        }
                    } else {
                        kzg.b(i5);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ qg1(r77 r77Var, ku1 ku1Var, int i, Context context, ave aveVar, long j, xjf xjfVar) {
        this.h = r77Var;
        this.c = ku1Var;
        this.b = i;
        this.f = context;
        this.d = aveVar;
        this.e = j;
        this.n = xjfVar;
    }

    public /* synthetic */ qg1(opb opbVar, int i, ny0 ny0Var, Context context, long j, ave aveVar, v97 v97Var) {
        this.h = opbVar;
        this.b = i;
        this.c = ny0Var;
        this.f = context;
        this.e = j;
        this.d = aveVar;
        this.n = v97Var;
    }
}
