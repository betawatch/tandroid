// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u96 {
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
            String a = a64.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? a64.a(sb.toString()) : null;
            String str = this.e;
            t96 t96Var = new t96();
            t96Var.g = str;
            t96Var.h = a;
            t96Var.i = a2;
            this.c.add(t96Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
