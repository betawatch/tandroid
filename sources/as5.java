// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class as5 extends x1 {
    public final /* synthetic */ byte a;
    public final in0 b;
    public final Serializable c;

    public as5() {
        this.a = (byte) 1;
        this.b = new y16();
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
                    ((y16) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((y16) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // x1
    public final in0 e() {
        byte b = this.a;
        in0 in0Var = this.b;
        switch (b) {
            case 0:
                return (zr5) in0Var;
            default:
                return (y16) in0Var;
        }
    }

    @Override // x1
    public final void g(h26 h26Var) {
        switch (this.a) {
            case 0:
                h26Var.a((String) this.c, (zr5) this.b);
                break;
        }
    }

    @Override // x1
    public final hp2 h(iw3 iw3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (iw3Var.g >= 4) {
                    return new hp2(-1, iw3Var.c + 4, false);
                }
                if (iw3Var.h) {
                    return hp2.a(iw3Var.e);
                }
                return null;
        }
    }

    public as5(int i, String str) {
        this.a = (byte) 0;
        zr5 zr5Var = new zr5();
        this.b = zr5Var;
        zr5Var.g = i;
        this.c = str;
    }
}
