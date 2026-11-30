// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class p86 {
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
            String a = g54.a(this.f);
            StringBuilder sb = this.h;
            String a2 = sb != null ? g54.a(sb.toString()) : null;
            String str = this.e;
            o86 o86Var = new o86();
            o86Var.g = str;
            o86Var.h = a;
            o86Var.i = a2;
            this.c.add(o86Var);
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }
}
