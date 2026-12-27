// default package

import android.os.Bundle;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class j97 {
    public static final xqa f;
    public static final xqa g;
    public static final vv8 h;
    public static final vv8 i;
    public final xqa a;
    public final vv8 b;
    public final r06 c;
    public final r06 d;
    public final Bundle e;

    static {
        int i2;
        HashSet hashSet = new HashSet();
        up9 up9Var = wqa.d;
        int i3 = 0;
        while (true) {
            int i4 = up9Var.d;
            i2 = up9Var.d;
            if (i3 >= i4) {
                break;
            }
            hashSet.add(new wqa(((Integer) up9Var.get(i3)).intValue()));
            i3++;
        }
        up9 up9Var2 = wqa.e;
        for (int i5 = 0; i5 < up9Var2.d; i5++) {
            hashSet.add(new wqa(((Integer) up9Var2.get(i5)).intValue()));
        }
        f = new xqa(hashSet);
        HashSet hashSet2 = new HashSet();
        for (int i6 = 0; i6 < i2; i6++) {
            hashSet2.add(new wqa(((Integer) up9Var.get(i6)).intValue()));
        }
        g = new xqa(hashSet2);
        h8a h8aVar = new h8a((byte) 3);
        up9 up9Var3 = wqa.f;
        h8aVar.a(up9Var3);
        h8aVar.a(wqa.g);
        h8aVar.a(wqa.d);
        h8aVar.a(wqa.e);
        new xqa((HashSet) h8aVar.b);
        HashSet hashSet3 = new HashSet();
        for (int i7 = 0; i7 < up9Var3.d; i7++) {
            hashSet3.add(new wqa(((Integer) up9Var3.get(i7)).intValue()));
        }
        for (int i8 = 0; i8 < i2; i8++) {
            hashSet3.add(new wqa(((Integer) up9Var.get(i8)).intValue()));
        }
        new xqa(hashSet3);
        uv8 uv8Var = new uv8();
        zs4 zs4Var = uv8.b;
        g61 g61Var = uv8Var.a;
        g61Var.c(zs4Var);
        g61Var.c(uv8.c);
        h = uv8Var.b();
        uv8 uv8Var2 = new uv8();
        uv8Var2.a.c(zs4Var);
        i = uv8Var2.b();
    }

    public j97(xqa xqaVar, vv8 vv8Var, r06 r06Var, r06 r06Var2, Bundle bundle) {
        this.a = xqaVar;
        this.b = vv8Var;
        this.c = r06Var;
        this.d = r06Var2;
        this.e = bundle;
    }
}
