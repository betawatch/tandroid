// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kj5 extends y1 {
    public final /* synthetic */ byte a;
    public final fl0 b;
    public final Serializable c;

    public kj5() {
        this.a = (byte) 1;
        this.b = new ft5();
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
                    ((ft5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((ft5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final fl0 e() {
        byte b = this.a;
        fl0 fl0Var = this.b;
        switch (b) {
            case 0:
                return (jj5) fl0Var;
            default:
                return (ft5) fl0Var;
        }
    }

    @Override // y1
    public final void g(ot5 ot5Var) {
        switch (this.a) {
            case 0:
                ot5Var.a((String) this.c, (jj5) this.b);
                break;
        }
    }

    @Override // y1
    public final im2 h(or3 or3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (or3Var.g >= 4) {
                    return new im2(-1, or3Var.c + 4, false);
                }
                if (or3Var.h) {
                    return im2.a(or3Var.e);
                }
                return null;
        }
    }

    public kj5(int i, String str) {
        this.a = (byte) 0;
        jj5 jj5Var = new jj5();
        this.b = jj5Var;
        jj5Var.g = i;
        this.c = str;
    }
}
