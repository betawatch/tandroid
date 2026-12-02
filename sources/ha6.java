// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ha6 {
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
            String a = w64.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? w64.a(sb.toString()) : null;
            String str = this.e;
            ga6 ga6Var = new ga6();
            ga6Var.g = str;
            ga6Var.h = a;
            ga6Var.i = a2;
            this.c.add(ga6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
