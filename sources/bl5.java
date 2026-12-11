// default package

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class bl5 extends y1 {
    public final /* synthetic */ byte a;
    public final rl0 b;
    public final Serializable c;

    public bl5() {
        this.a = (byte) 1;
        this.b = new wu5();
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
                    ((wu5) this.b).g = sb.toString();
                    break;
                } while (i2 == -1);
                StringBuilder sb2 = new StringBuilder();
                while (i < size + 1) {
                }
                ((wu5) this.b).g = sb2.toString();
                break;
        }
    }

    @Override // y1
    public final rl0 e() {
        byte b = this.a;
        rl0 rl0Var = this.b;
        switch (b) {
            case 0:
                return (al5) rl0Var;
            default:
                return (wu5) rl0Var;
        }
    }

    @Override // y1
    public final void g(fv5 fv5Var) {
        switch (this.a) {
            case 0:
                fv5Var.a((String) this.c, (al5) this.b);
                break;
        }
    }

    @Override // y1
    public final qm2 h(vr3 vr3Var) {
        switch (this.a) {
            case 0:
                return null;
            default:
                if (vr3Var.g >= 4) {
                    return new qm2(-1, vr3Var.c + 4, false);
                }
                if (vr3Var.h) {
                    return qm2.a(vr3Var.e);
                }
                return null;
        }
    }

    public bl5(int i, String str) {
        this.a = (byte) 0;
        al5 al5Var = new al5();
        this.b = al5Var;
        al5Var.g = i;
        this.c = str;
    }
}
