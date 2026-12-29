// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class id6 {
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
            String a = b84.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? b84.a(sb.toString()) : null;
            String str = this.e;
            hd6 hd6Var = new hd6();
            hd6Var.g = str;
            hd6Var.h = a;
            hd6Var.i = a2;
            this.c.add(hd6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
