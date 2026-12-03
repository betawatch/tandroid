// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ia6 {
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
            String a = x64.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? x64.a(sb.toString()) : null;
            String str = this.e;
            ha6 ha6Var = new ha6();
            ha6Var.g = str;
            ha6Var.h = a;
            ha6Var.i = a2;
            this.c.add(ha6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
