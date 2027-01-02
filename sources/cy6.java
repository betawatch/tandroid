// default package

import android.os.Bundle;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cy6 {
    public static final n8a f;
    public static final n8a g;
    public static final pi8 h;
    public static final pi8 i;
    public final n8a a;
    public final pi8 b;
    public final xp5 c;
    public final xp5 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        da9 da9Var = m8a.d;
        int i3 = 0;
        while (true) {
            int i4 = da9Var.d;
            i2 = da9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new m8a(((Integer) da9Var.get(i3)).intValue()));
            i3++;
        }
        da9 da9Var2 = m8a.e;
        for (int i5 = 0; i5 < da9Var2.d; i5++) {
            hashSet.add(new m8a(((Integer) da9Var2.get(i5)).intValue()));
        }
        f = new n8a(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new m8a(((Integer) da9Var.get(i6)).intValue()));
        }
        g = new n8a(hashSet2);
        vm7 vm7Var = new vm7((byte) 22);
        da9 da9Var3 = m8a.f;
        vm7Var.k0(da9Var3);
        vm7Var.k0(m8a.g);
        vm7Var.k0(m8a.d);
        vm7Var.k0(m8a.e);
        new n8a((HashSet) vm7Var.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < da9Var3.d; i7++) {
            hashSet3.add(new m8a(((Integer) da9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new m8a(((Integer) da9Var.get(i8)).intValue()));
        }
        new n8a(hashSet3);
        oi8 oi8Var = new oi8();
        xk4 xk4Var = oi8.b;
        n41 n41Var = oi8Var.a;
        n41Var.e(xk4Var);
        n41Var.e(oi8.c);
        h = oi8Var.b();
        oi8 oi8Var2 = new oi8();
        oi8Var2.a.e(xk4Var);
        i = oi8Var2.b();
    }

    public cy6(n8a n8aVar, pi8 pi8Var, xp5 xp5Var, xp5 xp5Var2, Bundle bundle) {
        this.a = n8aVar;
        this.b = pi8Var;
        this.c = xp5Var;
        this.d = xp5Var2;
        this.e = bundle;
    }
}
