// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tq5 extends x1 {
    public final /* synthetic */ byte a;
    public final hm0 b;
    public final Serializable c;

    public tq5() {
        this.a = (byte) 1;
        this.b = new r06();
        this.c = new ArrayList();
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((ArrayList) this.c).add(charSequence);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[LOOP:2: B:19:0x003b->B:21:0x003f, LOOP_END] */
    @Override // x1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        int i;
        int i2;
        switch (this.a) {
            case 1:
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                do {
                    size--;
                    if (size >= 0) {
                        CharSequence charSequence = (CharSequence) arrayList.get(size);
                        int length = charSequence.length();
                        i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                char charAt = charSequence.charAt(i2);
                                if (charAt != ' ') {
                                    switch (charAt) {
                                    }
                                }
                                i2++;
                            } else {
                                i2 = -1;
                            }
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    for (i = 0; i < size + 1; i++) {
                        sb.append((CharSequence) arrayList.get(i));
                        sb.append('\n');
                    }
                    ((r06) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((r06) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // x1
    public final hm0 e() {
        byte b = this.a;
        hm0 hm0Var = this.b;
        switch (b) {
            case 0:
                return (sq5) hm0Var;
            default:
                return (r06) hm0Var;
        }
    }

    @Override // x1
    public final void g(a16 a16Var) {
        switch (this.a) {
            case 0:
                a16Var.a((String) this.c, (sq5) this.b);
                break;
        }
    }

    @Override // x1
    public final fo2 h(bv3 bv3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (bv3Var.g >= 4) {
                    return new fo2(-1, bv3Var.c + 4, false);
                }
                if (bv3Var.h) {
                    return fo2.a(bv3Var.e);
                }
                return null;
        }
    }

    public tq5(int i, String str) {
        this.a = (byte) 0;
        sq5 sq5Var = new sq5();
        this.b = sq5Var;
        sq5Var.g = i;
        this.c = str;
    }
}
