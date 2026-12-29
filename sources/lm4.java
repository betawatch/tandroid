// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class lm4 {
    public final int a;
    public final int b;
    public final String c;
    public final byte d;
    public final sic e;
    public TLObject f;
    public jm4 g;
    public boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    public lm4(int i, int i2, String str) {
        this.h = true;
        this.a = i;
        this.c = str;
        this.e = null;
        this.d = i2;
    }

    public final boolean a() {
        byte b = this.d;
        return b == 0 || b == 1 || b == 2 || b == 3 || b == 5;
    }

    public final boolean b(lm4 lm4Var) {
        if (this.d != lm4Var.d) {
            return a() && lm4Var.a();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lm4(int i, int i2, sic sicVar, int i3) {
        this.h = true;
        this.a = i;
        this.b = i2;
        this.e = sicVar;
        this.d = i3;
    }
}
