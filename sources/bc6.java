// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bc6 {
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
            String a = d74.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? d74.a(sb.toString()) : null;
            String str = this.e;
            ac6 ac6Var = new ac6();
            ac6Var.g = str;
            ac6Var.h = a;
            ac6Var.i = a2;
            this.c.add(ac6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
