// default package

import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class dza implements Iterator {
    public String b;
    public final CharSequence c;
    public final pl1 d;
    public final /* synthetic */ h39 h;
    public int a = 2;
    public int e = 0;
    public int f = ConnectionsManager.DEFAULT_DATACENTER_ID;

    public dza(h39 h39Var, ul9 ul9Var, CharSequence charSequence) {
        this.h = h39Var;
        this.d = (pl1) ul9Var.b;
        this.c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        int i;
        wyh.q(this.a != 4);
        int F = nu8.F(this.a);
        if (F == 0) {
            return true;
        }
        if (F != 2) {
            this.a = 4;
            int i2 = this.e;
            while (true) {
                int i3 = this.e;
                if (i3 == -1) {
                    this.a = 3;
                    str = null;
                    break;
                }
                sl1 sl1Var = (sl1) this.h.b;
                CharSequence charSequence = this.c;
                int length = charSequence.length();
                wyh.m(i3, length);
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    }
                    if (sl1Var.b(charSequence.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                if (i3 == -1) {
                    i3 = charSequence.length();
                    this.e = -1;
                    i = -1;
                } else {
                    i = i3 + 1;
                    this.e = i;
                }
                if (i == i2) {
                    int i4 = i + 1;
                    this.e = i4;
                    if (i4 > charSequence.length()) {
                        this.e = -1;
                    }
                } else {
                    pl1 pl1Var = this.d;
                    if (i2 < i3) {
                        charSequence.charAt(i2);
                        pl1Var.getClass();
                        charSequence.charAt(i3 - 1);
                        pl1Var.getClass();
                    }
                    int i5 = this.f;
                    if (i5 == 1) {
                        i3 = charSequence.length();
                        this.e = -1;
                        if (i3 > i2) {
                            charSequence.charAt(i3 - 1);
                            pl1Var.getClass();
                        }
                    } else {
                        this.f = i5 - 1;
                    }
                    str = charSequence.subSequence(i2, i3).toString();
                }
            }
            this.b = str;
            if (this.a != 3) {
                this.a = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            wa5.o();
            return null;
        }
        this.a = 2;
        String str = this.b;
        this.b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
