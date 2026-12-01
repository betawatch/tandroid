// default package

import android.os.Bundle;
import android.text.TextUtils;
import j$.util.Objects;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class fea {
    public static final de9 d;
    public static final de9 e;
    public static final de9 f;
    public static final de9 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public final int a;
    public final String b;
    public final Bundle c;

    static {
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        d = de9Var;
        e = or5.u(40010);
        Object[] objArr = {50000, 50001, 50002, 50003, 50004, 50005, 50006};
        o0f.a(7, objArr);
        f = or5.o(7, objArr);
        g = de9Var;
        String str = mhc.a;
        h = "0";
        i = "1";
        j = "2";
    }

    public fea(int i2) {
        y1f.e("commandCode shouldn't be COMMAND_CODE_CUSTOM", i2 != 0);
        this.a = i2;
        this.b = "";
        this.c = Bundle.EMPTY;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putInt(h, this.a);
        bundle.putString(i, this.b);
        bundle.putBundle(j, this.c);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fea)) {
            return false;
        }
        fea feaVar = (fea) obj;
        return this.a == feaVar.a && TextUtils.equals(this.b, feaVar.b);
    }

    public final int hashCode() {
        return Objects.hash(this.b, Integer.valueOf(this.a));
    }

    public fea(String str, Bundle bundle) {
        this.a = 0;
        this.b = str;
        bundle.getClass();
        this.c = new Bundle(bundle);
    }
}
