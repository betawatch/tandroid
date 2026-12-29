// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class em5 extends x1 {
    public final /* synthetic */ byte a;
    public final im0 b;
    public final Serializable c;

    public em5() {
        this.a = (byte) 1;
        this.b = new cw5();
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
                    ((cw5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((cw5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // x1
    public final im0 e() {
        byte b = this.a;
        im0 im0Var = this.b;
        switch (b) {
            case 0:
                return (dm5) im0Var;
            default:
                return (cw5) im0Var;
        }
    }

    @Override // x1
    public final void g(lw5 lw5Var) {
        switch (this.a) {
            case 0:
                lw5Var.a((String) this.c, (dm5) this.b);
                break;
        }
    }

    @Override // x1
    public final lm2 h(ct3 ct3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (ct3Var.g >= 4) {
                    return new lm2(-1, ct3Var.c + 4, false);
                }
                if (ct3Var.h) {
                    return lm2.a(ct3Var.e);
                }
                return null;
        }
    }

    public em5(int i, String str) {
        this.a = (byte) 0;
        dm5 dm5Var = new dm5();
        this.b = dm5Var;
        dm5Var.g = i;
        this.c = str;
    }
}
