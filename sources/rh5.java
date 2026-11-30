// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rh5 extends y1 {
    public final /* synthetic */ byte a;
    public final hk0 b;
    public final Serializable c;

    public rh5() {
        this.a = (byte) 1;
        this.b = new nr5();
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
                    ((nr5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((nr5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final hk0 e() {
        byte b = this.a;
        hk0 hk0Var = this.b;
        switch (b) {
            case 0:
                return (qh5) hk0Var;
            default:
                return (nr5) hk0Var;
        }
    }

    @Override // y1
    public final void g(wr5 wr5Var) {
        switch (this.a) {
            case 0:
                wr5Var.a((String) this.c, (qh5) this.b);
                break;
        }
    }

    @Override // y1
    public final al2 h(zp3 zp3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (zp3Var.g >= 4) {
                    return new al2(-1, zp3Var.c + 4, false);
                }
                if (zp3Var.h) {
                    return al2.a(zp3Var.e);
                }
                return null;
        }
    }

    public rh5(int i, String str) {
        this.a = (byte) 0;
        qh5 qh5Var = new qh5();
        this.b = qh5Var;
        qh5Var.g = i;
        this.c = str;
    }
}
