// default package

import android.text.Layout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p9e {
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;
    public String l;
    public Layout.Alignment o;
    public Layout.Alignment p;
    public lnd r;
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

    public final void a(p9e p9eVar) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (p9eVar != null) {
            if (!this.c && p9eVar.c) {
                this.b = p9eVar.b;
                this.c = true;
            }
            if (this.h == -1) {
                this.h = p9eVar.h;
            }
            if (this.i == -1) {
                this.i = p9eVar.i;
            }
            if (this.a == null && (str = p9eVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = p9eVar.f;
            }
            if (this.g == -1) {
                this.g = p9eVar.g;
            }
            if (this.n == -1) {
                this.n = p9eVar.n;
            }
            if (this.o == null && (alignment2 = p9eVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = p9eVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = p9eVar.q;
            }
            if (this.j == -1) {
                this.j = p9eVar.j;
                this.k = p9eVar.k;
            }
            if (this.r == null) {
                this.r = p9eVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = p9eVar.s;
            }
            if (this.t == null) {
                this.t = p9eVar.t;
            }
            if (this.u == null) {
                this.u = p9eVar.u;
            }
            if (this.v == null) {
                this.v = p9eVar.v;
            }
            if (!this.e && p9eVar.e) {
                this.d = p9eVar.d;
                this.e = true;
            }
            if (this.m != -1 || (i = p9eVar.m) == -1) {
                return;
            }
            this.m = i;
        }
    }
}
