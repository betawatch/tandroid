// default package

import java.util.Locale;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bkb {
    public String A;
    public boolean B;
    public boolean C;
    public String D;
    public String E;
    public String F;
    public boolean G;
    public boolean H;
    public String a;
    public String b;
    public String c;
    public boolean d;
    public String e;
    public String f;
    public String g;
    public boolean h;
    public String i;
    public String j;
    public String k;
    public boolean l;
    public String m;
    public String n;
    public String o;
    public String p;
    public String q;
    public boolean r;
    public boolean s;
    public String t;
    public String u;
    public String v;
    public boolean w;
    public boolean x;
    public String y;
    public String z;

    public static jqa a(b8c b8cVar) {
        String str;
        double d = b8cVar.current;
        double d2 = b8cVar.previous;
        int i = (int) (d - d2);
        float abs = d2 == 0.0d ? 0.0f : Math.abs((i / ((float) d2)) * 100.0f);
        boolean z = false;
        String p0 = an.p0((int) b8cVar.current, 0);
        boolean z2 = true;
        if (i != 0 && abs != 0.0f) {
            int i2 = (int) abs;
            if (abs == i2) {
                Locale locale = Locale.ENGLISH;
                str = ((i > 0 ? "+" : "") + an.p0(i, 0)) + " (" + i2 + "%)";
            } else {
                str = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i > 0 ? "+" : "") + an.p0(i, 0), Float.valueOf(abs), "%");
            }
        }
        boolean z3 = i >= 0;
        if (i == 0 && b8cVar.current == 0.0d) {
            z2 = false;
        }
        Boolean valueOf = Boolean.valueOf(z3);
        Boolean valueOf2 = Boolean.valueOf(z2);
        jqa jqaVar = new jqa((byte) 17, z);
        jqaVar.b = p0;
        jqaVar.e = str;
        jqaVar.c = valueOf;
        jqaVar.d = valueOf2;
        return jqaVar;
    }
}
