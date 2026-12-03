// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jj5 extends y1 {
    public final /* synthetic */ byte a;
    public final el0 b;
    public final Serializable c;

    public jj5() {
        this.a = (byte) 1;
        this.b = new et5();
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
                    ((et5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((et5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final el0 e() {
        byte b = this.a;
        el0 el0Var = this.b;
        switch (b) {
            case 0:
                return (ij5) el0Var;
            default:
                return (et5) el0Var;
        }
    }

    @Override // y1
    public final void g(nt5 nt5Var) {
        switch (this.a) {
            case 0:
                nt5Var.a((String) this.c, (ij5) this.b);
                break;
        }
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (nr3Var.g >= 4) {
                    return new hm2(-1, nr3Var.c + 4, false);
                }
                if (nr3Var.h) {
                    return hm2.a(nr3Var.e);
                }
                return null;
        }
    }

    public jj5(int i, String str) {
        this.a = (byte) 0;
        ij5 ij5Var = new ij5();
        this.b = ij5Var;
        ij5Var.g = i;
        this.c = str;
    }
}
