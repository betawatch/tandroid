// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cl5 extends y1 {
    public final /* synthetic */ byte a;
    public final ql0 b;
    public final Serializable c;

    public cl5() {
        this.a = (byte) 1;
        this.b = new xu5();
        this.c = new ArrayList();
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        switch (this.a) {
            case 1:
                ((ArrayList) this.c).add(charSequence);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[LOOP:2: B:19:0x003b->B:21:0x003f, LOOP_END] */
    @Override // y1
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
                    ((xu5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((xu5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final ql0 e() {
        byte b = this.a;
        ql0 ql0Var = this.b;
        switch (b) {
            case 0:
                return (bl5) ql0Var;
            default:
                return (xu5) ql0Var;
        }
    }

    @Override // y1
    public final void g(gv5 gv5Var) {
        switch (this.a) {
            case 0:
                gv5Var.a((String) this.c, (bl5) this.b);
                break;
        }
    }

    @Override // y1
    public final qm2 h(xr3 xr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (xr3Var.g >= 4) {
                    return new qm2(-1, xr3Var.c + 4, false);
                }
                if (xr3Var.h) {
                    return qm2.a(xr3Var.e);
                }
                return null;
        }
    }

    public cl5(int i, String str) {
        this.a = (byte) 0;
        bl5 bl5Var = new bl5();
        this.b = bl5Var;
        bl5Var.g = i;
        this.c = str;
    }
}
