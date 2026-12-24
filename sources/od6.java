// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class od6 {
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
            String a = r74.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? r74.a(sb.toString()) : null;
            String str = this.e;
            nd6 nd6Var = new nd6();
            nd6Var.g = str;
            nd6Var.h = a;
            nd6Var.i = a2;
            this.c.add(nd6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
