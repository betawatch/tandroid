// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bm5 extends y1 {
    public final /* synthetic */ byte a;
    public final rl0 b;
    public final Serializable c;

    public bm5() {
        this.a = (byte) 1;
        this.b = new wv5();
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
                    ((wv5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((wv5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final rl0 e() {
        byte b = this.a;
        rl0 rl0Var = this.b;
        switch (b) {
            case 0:
                return (am5) rl0Var;
            default:
                return (wv5) rl0Var;
        }
    }

    @Override // y1
    public final void g(fw5 fw5Var) {
        switch (this.a) {
            case 0:
                fw5Var.a((String) this.c, (am5) this.b);
                break;
        }
    }

    @Override // y1
    public final cn2 h(ms3 ms3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (ms3Var.g >= 4) {
                    return new cn2(-1, ms3Var.c + 4, false);
                }
                if (ms3Var.h) {
                    return cn2.a(ms3Var.e);
                }
                return null;
        }
    }

    public bm5(int i, String str) {
        this.a = (byte) 0;
        am5 am5Var = new am5();
        this.b = am5Var;
        am5Var.g = i;
        this.c = str;
    }
}
