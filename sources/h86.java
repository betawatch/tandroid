// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class h86 {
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
            String a = z54.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? z54.a(sb.toString()) : null;
            String str = this.e;
            g86 g86Var = new g86();
            g86Var.g = str;
            g86Var.h = a;
            g86Var.i = a2;
            this.c.add(g86Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
