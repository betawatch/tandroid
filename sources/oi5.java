// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class oi5 extends y1 {
    public final /* synthetic */ byte a;
    public final sk0 b;
    public final Serializable c;

    public oi5() {
        this.a = (byte) 1;
        this.b = new js5();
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
                    ((js5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((js5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final sk0 e() {
        byte b = this.a;
        sk0 sk0Var = this.b;
        switch (b) {
            case 0:
                return (ni5) sk0Var;
            default:
                return (js5) sk0Var;
        }
    }

    @Override // y1
    public final void g(ss5 ss5Var) {
        switch (this.a) {
            case 0:
                ss5Var.a((String) this.c, (ni5) this.b);
                break;
        }
    }

    @Override // y1
    public final tl2 h(tq3 tq3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (tq3Var.g >= 4) {
                    return new tl2(-1, tq3Var.c + 4, false);
                }
                if (tq3Var.h) {
                    return tl2.a(tq3Var.e);
                }
                return null;
        }
    }

    public oi5(int i, String str) {
        this.a = (byte) 0;
        ni5 ni5Var = new ni5();
        this.b = ni5Var;
        ni5Var.g = i;
        this.c = str;
    }
}
