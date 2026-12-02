// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
