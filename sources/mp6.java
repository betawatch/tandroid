// default package

import java.util.AbstractList;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class mp6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final vp6 d;
    public final AbstractList e;
    public final cu4 f;
    public final kg4 g;

    public mp6(cu4 cu4Var, kg4 kg4Var) {
        this.a = cu4Var.b;
        this.c = cu4Var.c;
        this.b = cu4Var.a == 2;
        fu4 fu4Var = cu4Var.d;
        this.d = fu4Var != null ? kg4Var.b0(fu4Var) : null;
        this.e = new vu4(cu4Var.e, kg4Var);
        this.f = cu4Var;
        this.g = kg4Var;
    }

    public mp6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
