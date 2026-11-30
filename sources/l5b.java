// default package

import java.util.Locale;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l5b {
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

    public static a3d a(TL_stats.TL_statsAbsValueAndPrev tL_statsAbsValueAndPrev) {
        String str;
        double d = tL_statsAbsValueAndPrev.current;
        double d2 = tL_statsAbsValueAndPrev.previous;
        int i = (int) (d - d2);
        float abs = d2 == 0.0d ? 0.0f : Math.abs((i / ((float) d2)) * 100.0f);
        String p0 = hl.p0((int) tL_statsAbsValueAndPrev.current, 0);
        boolean z = true;
        if (i != 0 && abs != 0.0f) {
            int i2 = (int) abs;
            if (abs == i2) {
                Locale locale = Locale.ENGLISH;
                str = ((i > 0 ? "+" : "") + hl.p0(i, 0)) + " (" + i2 + "%)";
            } else {
                str = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i > 0 ? "+" : "") + hl.p0(i, 0), Float.valueOf(abs), "%");
            }
        }
        boolean z2 = i >= 0;
        if (i == 0 && tL_statsAbsValueAndPrev.current == 0.0d) {
            z = false;
        }
        Boolean valueOf = Boolean.valueOf(z2);
        Boolean valueOf2 = Boolean.valueOf(z);
        a3d a3dVar = new a3d((byte) 15, false);
        a3dVar.b = p0;
        a3dVar.c = str;
        a3dVar.d = valueOf;
        a3dVar.e = valueOf2;
        return a3dVar;
    }
}
