// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rr5 extends x1 {
    public final /* synthetic */ byte a;
    public final en0 b;
    public final Serializable c;

    public rr5() {
        this.a = (byte) 1;
        this.b = new q16();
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
                    ((q16) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((q16) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // x1
    public final en0 e() {
        byte b = this.a;
        en0 en0Var = this.b;
        switch (b) {
            case 0:
                return (qr5) en0Var;
            default:
                return (q16) en0Var;
        }
    }

    @Override // x1
    public final void g(z16 z16Var) {
        switch (this.a) {
            case 0:
                z16Var.a((String) this.c, (qr5) this.b);
                break;
        }
    }

    @Override // x1
    public final zo2 h(cw3 cw3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (cw3Var.g >= 4) {
                    return new zo2(-1, cw3Var.c + 4, false);
                }
                if (cw3Var.h) {
                    return zo2.a(cw3Var.e);
                }
                return null;
        }
    }

    public rr5(int i, String str) {
        this.a = (byte) 0;
        qr5 qr5Var = new qr5();
        this.b = qr5Var;
        qr5Var.g = i;
        this.c = str;
    }
}
