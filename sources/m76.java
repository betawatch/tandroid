// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class m76 {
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
            String a = d54.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? d54.a(sb.toString()) : null;
            String str = this.e;
            l76 l76Var = new l76();
            l76Var.g = str;
            l76Var.h = a;
            l76Var.i = a2;
            this.c.add(l76Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
