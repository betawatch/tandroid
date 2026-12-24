// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class pj6 {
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
            String a = wb4.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? wb4.a(sb.toString()) : null;
            String str = this.e;
            oj6 oj6Var = new oj6();
            oj6Var.g = str;
            oj6Var.h = a;
            oj6Var.i = a2;
            this.c.add(oj6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
