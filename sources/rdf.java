// default package

import android.text.Layout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rdf {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public jse r;
    public String t;
    public String u;
    public String v;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    public final void a(rdf rdfVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (rdfVar != null) {
            if (!this.c && rdfVar.c) {
                this.b = rdfVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = rdfVar.h;
            }
            if (this.i == -1) {
                this.i = rdfVar.i;
            }
            if (this.a == null && (str = rdfVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = rdfVar.f;
            }
            if (this.g == -1) {
                this.g = rdfVar.g;
            }
            if (this.n == -1) {
                this.n = rdfVar.n;
            }
            if (this.o == null && (alignment2 = rdfVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = rdfVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = rdfVar.q;
            }
            if (this.j == -1) {
                this.j = rdfVar.j;
                this.k = rdfVar.k;
            }
            if (this.r == null) {
                this.r = rdfVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = rdfVar.s;
            }
            if (this.t == null) {
                this.t = rdfVar.t;
            }
            if (this.u == null) {
                this.u = rdfVar.u;
            }
            if (this.v == null) {
                this.v = rdfVar.v;
            }
            if (!this.e && rdfVar.e) {
                this.d = rdfVar.d;
                this.e = true;
            }
            if (this.m != -1 || (i = rdfVar.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
