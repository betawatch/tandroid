// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
