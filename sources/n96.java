// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
            String a = b64.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? b64.a(sb.toString()) : null;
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
