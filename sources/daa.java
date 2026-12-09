// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class daa implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c8 b;
    public final /* synthetic */ c8 c;
    public final /* synthetic */ c8 d;
    public final /* synthetic */ c8 e;
    public final /* synthetic */ c8 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ c8 n;
    public final /* synthetic */ c8 r;
    public final /* synthetic */ Object s;

    public /* synthetic */ daa(c8 c8Var, j5b j5bVar, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.b = c8Var;
        this.s = j5bVar;
        this.c = c8Var2;
        this.d = c8Var3;
        this.e = c8Var4;
        this.f = c8Var5;
        this.h = z;
        this.n = c8Var6;
        this.r = c8Var7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c8 c8Var = this.r;
        c8 c8Var2 = this.n;
        boolean z = this.h;
        c8 c8Var3 = this.f;
        c8 c8Var4 = this.e;
        c8 c8Var5 = this.d;
        c8 c8Var6 = this.c;
        Object obj = this.s;
        c8 c8Var7 = this.b;
        switch (b) {
            case 0:
                j5b j5bVar = ((eaa) obj).c.P1;
                c8Var7.k(kh6.M0(j5bVar.e ? 2131750149 : 2131750150, null), j5bVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                c8Var6.setChecked(TLObject.hasFlag(j5bVar.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(j5bVar.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(j5bVar.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(j5bVar.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(j5bVar.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(j5bVar.g, 512));
                    break;
                }
                break;
            default:
                j5b j5bVar2 = (j5b) obj;
                if (c8Var7 != null) {
                    c8Var7.k(kh6.M0(j5bVar2.e ? 2131750149 : 2131750150, null), j5bVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                c8Var6.setChecked(TLObject.hasFlag(j5bVar2.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(j5bVar2.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(j5bVar2.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(j5bVar2.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(j5bVar2.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(j5bVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ daa(eaa eaaVar, c8 c8Var, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.s = eaaVar;
        this.b = c8Var;
        this.c = c8Var2;
        this.d = c8Var3;
        this.e = c8Var4;
        this.f = c8Var5;
        this.h = z;
        this.n = c8Var6;
        this.r = c8Var7;
    }
}
