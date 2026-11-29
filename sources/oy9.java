// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class oy9 extends eme {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ sy9 j;

    public oy9(sy9 sy9Var, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = sy9Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = arrayList;
        this.g = i6;
        this.h = i7;
        this.i = arrayList2;
    }

    @Override // eme
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // eme
    public final boolean b(int i, int i2) {
        s67 s67Var;
        sy9 sy9Var = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == sy9Var.s) {
                return true;
            }
            if (i == this.c && i2 == sy9Var.y) {
                return true;
            }
        }
        s67 s67Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            s67Var = (i < i4 || i >= this.h) ? null : (s67) this.i.get(i - i4);
        } else {
            s67Var = (s67) this.f.get(i - i3);
        }
        int i5 = sy9Var.w;
        if (i2 < i5 || i2 >= sy9Var.x) {
            int i6 = sy9Var.E;
            if (i2 >= i6 && i2 < sy9Var.F) {
                s67Var2 = (s67) sy9Var.f.get(i2 - i6);
            }
        } else {
            s67Var2 = (s67) sy9Var.e.get(i2 - i5);
        }
        return (s67Var2 == null || s67Var == null || s67Var2.F0() == null || s67Var.F0() == null || s67Var2.F0().id != s67Var.F0().id) ? false : true;
    }

    @Override // eme
    public final int c() {
        return this.j.r;
    }

    @Override // eme
    public final int d() {
        return this.a;
    }
}
