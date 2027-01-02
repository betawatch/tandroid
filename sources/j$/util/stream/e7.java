package j$.util.stream;

import j$.util.Map;
import j$.util.Spliterator;
import java.util.EnumMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DISTINCT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class e7 {
    public static final e7 DISTINCT;
    public static final e7 ORDERED;
    public static final e7 SHORT_CIRCUIT;
    public static final e7 SIZED;
    public static final e7 SORTED;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public static final int m;
    public static final int n;
    public static final int o;
    public static final int p;
    public static final int q;
    public static final int r;
    public static final int s;
    public static final int t;
    public static final int u;
    public static final /* synthetic */ e7[] v;
    public final Map a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    static {
        d7 d7Var = d7.SPLITERATOR;
        c7 o2 = o(d7Var);
        d7 d7Var2 = d7.STREAM;
        o2.a(d7Var2);
        d7 d7Var3 = d7.OP;
        ((EnumMap) o2.a).put((EnumMap) d7Var3, (d7) 3);
        e7 e7Var = new e7("DISTINCT", 0, 0, o2);
        DISTINCT = e7Var;
        c7 o3 = o(d7Var);
        o3.a(d7Var2);
        ((EnumMap) o3.a).put((EnumMap) d7Var3, (d7) 3);
        e7 e7Var2 = new e7("SORTED", 1, 1, o3);
        SORTED = e7Var2;
        c7 o4 = o(d7Var);
        o4.a(d7Var2);
        ((EnumMap) o4.a).put((EnumMap) d7Var3, (d7) 3);
        d7 d7Var4 = d7.TERMINAL_OP;
        ((EnumMap) o4.a).put((EnumMap) d7Var4, (d7) 2);
        d7 d7Var5 = d7.UPSTREAM_TERMINAL_OP;
        ((EnumMap) o4.a).put((EnumMap) d7Var5, (d7) 2);
        e7 e7Var3 = new e7("ORDERED", 2, 2, o4);
        ORDERED = e7Var3;
        c7 o5 = o(d7Var);
        o5.a(d7Var2);
        ((EnumMap) o5.a).put((EnumMap) d7Var3, (d7) 2);
        e7 e7Var4 = new e7("SIZED", 3, 3, o5);
        SIZED = e7Var4;
        c7 o6 = o(d7Var3);
        o6.a(d7Var4);
        int i2 = 0;
        e7 e7Var5 = new e7("SHORT_CIRCUIT", 4, 12, o6);
        SHORT_CIRCUIT = e7Var5;
        v = new e7[]{e7Var, e7Var2, e7Var3, e7Var4, e7Var5};
        f = k(d7Var);
        g = k(d7Var2);
        h = k(d7Var3);
        k(d7Var4);
        k(d7Var5);
        for (e7 e7Var6 : values()) {
            i2 |= e7Var6.e;
        }
        i = i2;
        int i3 = g;
        j = i3;
        int i4 = i3 << 1;
        k = i4;
        l = i3 | i4;
        e7 e7Var7 = DISTINCT;
        m = e7Var7.c;
        n = e7Var7.d;
        e7 e7Var8 = SORTED;
        o = e7Var8.c;
        p = e7Var8.d;
        e7 e7Var9 = ORDERED;
        q = e7Var9.c;
        r = e7Var9.d;
        e7 e7Var10 = SIZED;
        s = e7Var10.c;
        t = e7Var10.d;
        u = SHORT_CIRCUIT.c;
    }

    public e7(String str, int i2, int i3, c7 c7Var) {
        for (d7 d7Var : d7.values()) {
            Map.-EL.putIfAbsent(c7Var.a, d7Var, 0);
        }
        this.a = c7Var.a;
        int i4 = i3 << 1;
        this.b = i4;
        this.c = 1 << i4;
        this.d = 2 << i4;
        this.e = 3 << i4;
    }

    public static int j(int i2, int i3) {
        return (i3 & (i2 == 0 ? i : ~(((j & i2) << 1) | i2 | ((k & i2) >> 1)))) | i2;
    }

    public static int k(d7 d7Var) {
        int i2 = 0;
        for (e7 e7Var : values()) {
            i2 |= ((Integer) ((EnumMap) e7Var.a).get(d7Var)).intValue() << e7Var.b;
        }
        return i2;
    }

    public static int l(Spliterator spliterator) {
        int characteristics = spliterator.characteristics();
        int i2 = characteristics & 4;
        int i3 = f;
        return (i2 == 0 || spliterator.getComparator() == null) ? characteristics & i3 : characteristics & i3 & (-5);
    }

    public static c7 o(d7 d7Var) {
        c7 c7Var = new c7(new EnumMap(d7.class));
        c7Var.a(d7Var);
        return c7Var;
    }

    public static e7 valueOf(String str) {
        return (e7) Enum.valueOf(e7.class, str);
    }

    public static e7[] values() {
        return (e7[]) v.clone();
    }

    public final boolean n(int i2) {
        return (i2 & this.e) == this.c;
    }
}
