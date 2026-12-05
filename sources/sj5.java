// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sj5 extends y1 {
    public final /* synthetic */ byte a;
    public final fl0 b;
    public final Serializable c;

    public sj5() {
        this.a = (byte) 1;
        this.b = new mt5();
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
                    ((mt5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((mt5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final fl0 e() {
        byte b = this.a;
        fl0 fl0Var = this.b;
        switch (b) {
            case 0:
                return (rj5) fl0Var;
            default:
                return (mt5) fl0Var;
        }
    }

    @Override // y1
    public final void g(vt5 vt5Var) {
        switch (this.a) {
            case 0:
                vt5Var.a((String) this.c, (rj5) this.b);
                break;
        }
    }

    @Override // y1
    public final hm2 h(pr3 pr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (pr3Var.g >= 4) {
                    return new hm2(-1, pr3Var.c + 4, false);
                }
                if (pr3Var.h) {
                    return hm2.a(pr3Var.e);
                }
                return null;
        }
    }

    public sj5(int i, String str) {
        this.a = (byte) 0;
        rj5 rj5Var = new rj5();
        this.b = rj5Var;
        rj5Var.g = i;
        this.c = str;
    }
}
