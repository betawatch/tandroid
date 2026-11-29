// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ih5 extends y1 {
    public final /* synthetic */ byte a;
    public final hl0 b;
    public final Serializable c;

    public ih5() {
        this.a = (byte) 1;
        this.b = new fr5();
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
                    ((fr5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((fr5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final hl0 e() {
        byte b = this.a;
        hl0 hl0Var = this.b;
        switch (b) {
            case 0:
                return (hh5) hl0Var;
            default:
                return (fr5) hl0Var;
        }
    }

    @Override // y1
    public final void g(or5 or5Var) {
        switch (this.a) {
            case 0:
                or5Var.a((String) this.c, (hh5) this.b);
                break;
        }
    }

    @Override // y1
    public final xl2 h(tq3 tq3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (tq3Var.g >= 4) {
                    return new xl2(-1, tq3Var.c + 4, false);
                }
                if (tq3Var.h) {
                    return xl2.a(tq3Var.e);
                }
                return null;
        }
    }

    public ih5(int i, String str) {
        this.a = (byte) 0;
        hh5 hh5Var = new hh5();
        this.b = hh5Var;
        hh5Var.g = i;
        this.c = str;
    }
}
