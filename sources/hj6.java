// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hj6 {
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
            String a = pb4.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? pb4.a(sb.toString()) : null;
            String str = this.e;
            gj6 gj6Var = new gj6();
            gj6Var.g = str;
            gj6Var.h = a;
            gj6Var.i = a2;
            this.c.add(gj6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
