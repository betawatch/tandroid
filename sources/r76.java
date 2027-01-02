// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r76 {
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
            String a = j44.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? j44.a(sb.toString()) : null;
            String str = this.e;
            q76 q76Var = new q76();
            q76Var.g = str;
            q76Var.h = a;
            q76Var.i = a2;
            this.c.add(q76Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
