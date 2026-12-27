// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pr5 extends x1 {
    public final /* synthetic */ byte a;
    public final en0 b;
    public final Serializable c;

    public pr5() {
        this.a = (byte) 1;
        this.b = new o16();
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
                    ((o16) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((o16) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // x1
    public final en0 e() {
        byte b = this.a;
        en0 en0Var = this.b;
        switch (b) {
            case 0:
                return (or5) en0Var;
            default:
                return (o16) en0Var;
        }
    }

    @Override // x1
    public final void g(x16 x16Var) {
        switch (this.a) {
            case 0:
                x16Var.a((String) this.c, (or5) this.b);
                break;
        }
    }

    @Override // x1
    public final yo2 h(bw3 bw3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (bw3Var.g >= 4) {
                    return new yo2(-1, bw3Var.c + 4, false);
                }
                if (bw3Var.h) {
                    return yo2.a(bw3Var.e);
                }
                return null;
        }
    }

    public pr5(int i, String str) {
        this.a = (byte) 0;
        or5 or5Var = new or5();
        this.b = or5Var;
        or5Var.g = i;
        this.c = str;
    }
}
