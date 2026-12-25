// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class nj6 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public int a = 1;
    public final StringBuilder b = new StringBuilder();
    public final ArrayList c = new ArrayList();
    public boolean i = false;

    public final void a() {
        if (this.i) {
            String a = ub4.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? ub4.a(sb.toString()) : null;
            String str = this.e;
            mj6 mj6Var = new mj6();
            mj6Var.g = str;
            mj6Var.h = a;
            mj6Var.i = a2;
            this.c.add(mj6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
