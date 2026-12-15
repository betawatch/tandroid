// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ad6 {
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
            zc6 zc6Var = new zc6();
            zc6Var.g = str;
            zc6Var.h = a;
            zc6Var.i = a2;
            this.c.add(zc6Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
