// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ga6 {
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
            String a = w64.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? w64.a(sb.toString()) : null;
            String str = this.e;
            fa6 fa6Var = new fa6();
            fa6Var.g = str;
            fa6Var.h = a;
            fa6Var.i = a2;
            this.c.add(fa6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
