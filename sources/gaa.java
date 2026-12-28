// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gaa implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ a8 b;
    public final /* synthetic */ a8 c;
    public final /* synthetic */ a8 d;
    public final /* synthetic */ a8 e;
    public final /* synthetic */ a8 f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ a8 n;
    public final /* synthetic */ a8 r;
    public final /* synthetic */ Object s;

    public /* synthetic */ gaa(a8 a8Var, f5b f5bVar, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.b = a8Var;
        this.s = f5bVar;
        this.c = a8Var2;
        this.d = a8Var3;
        this.e = a8Var4;
        this.f = a8Var5;
        this.h = z;
        this.n = a8Var6;
        this.r = a8Var7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a8 a8Var = this.r;
        a8 a8Var2 = this.n;
        boolean z = this.h;
        a8 a8Var3 = this.f;
        a8 a8Var4 = this.e;
        a8 a8Var5 = this.d;
        a8 a8Var6 = this.c;
        Object obj = this.s;
        a8 a8Var7 = this.b;
        switch (b) {
            case 0:
                f5b f5bVar = ((haa) obj).c.S1;
                a8Var7.k(ki6.M0(f5bVar.e ? 2131750075 : 2131750076, null), f5bVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                a8Var6.setChecked(TLObject.hasFlag(f5bVar.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(f5bVar.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(f5bVar.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(f5bVar.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(f5bVar.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(f5bVar.g, 512));
                    break;
                }
                break;
            default:
                f5b f5bVar2 = (f5b) obj;
                if (a8Var7 != null) {
                    a8Var7.k(ki6.M0(f5bVar2.e ? 2131750075 : 2131750076, null), f5bVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                a8Var6.setChecked(TLObject.hasFlag(f5bVar2.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(f5bVar2.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(f5bVar2.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(f5bVar2.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(f5bVar2.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(f5bVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gaa(haa haaVar, a8 a8Var, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.s = haaVar;
        this.b = a8Var;
        this.c = a8Var2;
        this.d = a8Var3;
        this.e = a8Var4;
        this.f = a8Var5;
        this.h = z;
        this.n = a8Var6;
        this.r = a8Var7;
    }
}
