// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ll2 extends r99 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ ll2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // r99
    public final int b() {
        switch (this.c) {
            case 0:
                return jl2.a().size();
            default:
                return ((x77) this.f).N.size();
        }
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                ml2 ml2Var = (ml2) na9Var.a;
                jl2 jl2Var = (jl2) jl2.a().get(i);
                boolean z = i == ml2Var.s;
                ml2Var.setDrawable(new kl2(jl2Var, false));
                ml2Var.b(jl2Var.equals(((nl2) callback).b), z);
                ml2Var.s = i;
                break;
            default:
                x77 x77Var = (x77) callback;
                ArrayList arrayList = x77Var.N;
                y57 y57Var = (y57) arrayList.get((b() - 1) - i);
                ec2 ec2Var = (ec2) na9Var.a;
                t57 j = x77Var.j(y57Var);
                ec2Var.setInvalidatesParent(j != null);
                ec2Var.z3(y57Var, j, false, false, false, false);
                if (!x77Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !y57Var.m5()) {
                    x77Var.Q = ec2Var;
                    Point point = gl.q;
                    ec2Var.B3(point.x, point.y);
                    x77Var.R = y57Var.e1();
                    break;
                }
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ml2 ml2Var = new ml2((Activity) context);
                ml2Var.setLayoutParams(new z99(gl.M(46.0f), gl.M(56.0f)));
                ml2Var.setBackground(pqb.f0(553648127, 1, -1));
                return new v89(ml2Var);
            default:
                x77 x77Var = (x77) this.f;
                w77 w77Var = new w77(x77Var, context, x77Var.c, (kqb) this.e);
                w77Var.setDelegate(new og5((byte) 22));
                return new v89(w77Var);
        }
    }

    @Override // r99
    public final void y(na9 na9Var) {
        switch (this.c) {
            case 0:
                ml2 ml2Var = (ml2) na9Var.a;
                ((nl4) this.e).a(ml2Var);
                int i = ml2Var.s;
                if (i >= 0 && i < jl2.a().size()) {
                    jl2 jl2Var = (jl2) jl2.a().get(ml2Var.s);
                    ml2Var.setDrawable(new kl2(jl2Var, false));
                    ml2Var.b(jl2Var.equals(((nl2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // r99
    public final void z(na9 na9Var) {
        switch (this.c) {
            case 0:
                nl4 nl4Var = (nl4) this.e;
                nl4Var.d.remove((ml2) na9Var.a);
                break;
        }
    }
}
