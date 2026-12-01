// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class n96 {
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
            String a = c64.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? c64.a(sb.toString()) : null;
            String str = this.e;
            m96 m96Var = new m96();
            m96Var.g = str;
            m96Var.h = a;
            m96Var.i = a2;
            this.c.add(m96Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
