// default package

import android.util.Pair;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class o77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r77 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ y07 d;

    public /* synthetic */ o77(r77 r77Var, Pair pair, y07 y07Var, byte b) {
        this.a = b;
        this.b = r77Var;
        this.c = pair;
        this.d = y07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y07 y07Var = this.d;
        Pair pair = this.c;
        r77 r77Var = this.b;
        switch (b) {
            case 0:
                jc3 jc3Var = r77Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                h77 h77Var = (h77) pair.second;
                h77Var.getClass();
                jc3Var.d(intValue, h77Var, y07Var);
                break;
            default:
                r77Var.b.i.b(((Integer) pair.first).intValue(), (h77) pair.second, y07Var);
                break;
        }
    }
}
