// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cea extends k7f {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ int g;
    public final /* synthetic */ int h;
    public final /* synthetic */ ArrayList i;
    public final /* synthetic */ gea j;

    public cea(gea geaVar, int i, int i2, int i3, int i4, int i5, ArrayList arrayList, int i6, int i7, ArrayList arrayList2) {
        this.j = geaVar;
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

    @Override // k7f
    public final boolean a(int i, int i2) {
        return b(i, i2);
    }

    @Override // k7f
    public final boolean b(int i, int i2) {
        fi7 fi7Var;
        gea geaVar = this.j;
        if (i >= 0 && i2 >= 0) {
            if (i == this.b && i2 == geaVar.s) {
                return true;
            }
            if (i == this.c && i2 == geaVar.y) {
                return true;
            }
        }
        fi7 fi7Var2 = null;
        int i3 = this.d;
        if (i < i3 || i >= this.e) {
            int i4 = this.g;
            fi7Var = (i < i4 || i >= this.h) ? null : (fi7) this.i.get(i - i4);
        } else {
            fi7Var = (fi7) this.f.get(i - i3);
        }
        int i5 = geaVar.w;
        if (i2 < i5 || i2 >= geaVar.x) {
            int i6 = geaVar.H;
            if (i2 >= i6 && i2 < geaVar.I) {
                fi7Var2 = (fi7) geaVar.f.get(i2 - i6);
            }
        } else {
            fi7Var2 = (fi7) geaVar.e.get(i2 - i5);
        }
        return (fi7Var2 == null || fi7Var == null || fi7Var2.I0() == null || fi7Var.I0() == null || fi7Var2.I0().id != fi7Var.I0().id) ? false : true;
    }

    @Override // k7f
    public final int c() {
        return this.j.r;
    }

    @Override // k7f
    public final int d() {
        return this.a;
    }
}
