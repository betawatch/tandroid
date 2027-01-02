// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ei4 {
    public final int a;
    public final int b;
    public final String c;
    public final byte d;
    public final ihc e;
    public TLObject f;
    public ci4 g;
    public boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    public ei4(int i, int i2, String str) {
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

    public final boolean b(ei4 ei4Var) {
        if (this.d != ei4Var.d) {
            return a() && ei4Var.a();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ei4(int i, int i2, ihc ihcVar, int i3) {
        this.h = true;
        this.a = i;
        this.b = i2;
        this.e = ihcVar;
        this.d = i3;
    }
}
