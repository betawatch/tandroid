// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cd6 {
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
            String a = u74.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? u74.a(sb.toString()) : null;
            String str = this.e;
            bd6 bd6Var = new bd6();
            bd6Var.g = str;
            bd6Var.h = a;
            bd6Var.i = a2;
            this.c.add(bd6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
