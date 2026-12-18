// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gi6 {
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
            String a = pa4.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? pa4.a(sb.toString()) : null;
            String str = this.e;
            fi6 fi6Var = new fi6();
            fi6Var.g = str;
            fi6Var.h = a;
            fi6Var.i = a2;
            this.c.add(fi6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
