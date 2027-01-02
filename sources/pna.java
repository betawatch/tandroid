// default package

import java.util.Iterator;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pna implements Iterator {
    public String b;
    public final CharSequence c;
    public final pk1 d;
    public final /* synthetic */ sk1 h;
    public int a = 2;
    public int e = 0;
    public int f = ConnectionsManager.DEFAULT_DATACENTER_ID;

    public pna(u38 u38Var, CharSequence charSequence, sk1 sk1Var) {
        this.h = sk1Var;
        this.d = (pk1) u38Var.b;
        this.c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        int i;
        d7i.q(this.a != 4);
        int F = qm8.F(this.a);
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
                CharSequence charSequence = this.c;
                int length = charSequence.length();
                d7i.m(i3, length);
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    }
                    if (this.h.b(charSequence.charAt(i3))) {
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
                    pk1 pk1Var = this.d;
                    if (i2 < i3) {
                        charSequence.charAt(i2);
                        pk1Var.getClass();
                        charSequence.charAt(i3 - 1);
                        pk1Var.getClass();
                    }
                    int i5 = this.f;
                    if (i5 == 1) {
                        i3 = charSequence.length();
                        this.e = -1;
                        if (i3 > i2) {
                            charSequence.charAt(i3 - 1);
                            pk1Var.getClass();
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
            g65.o();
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
