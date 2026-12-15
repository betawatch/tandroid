// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dba implements Runnable {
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

    public /* synthetic */ dba(c8 c8Var, u6b u6bVar, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.b = c8Var;
        this.s = u6bVar;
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
                u6b u6bVar = ((eba) obj).c.P1;
                c8Var7.k(hi6.M0(u6bVar.e ? 2131750146 : 2131750147, null), u6bVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                c8Var6.setChecked(TLObject.hasFlag(u6bVar.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(u6bVar.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(u6bVar.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(u6bVar.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(u6bVar.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(u6bVar.g, 512));
                    break;
                }
                break;
            default:
                u6b u6bVar2 = (u6b) obj;
                if (c8Var7 != null) {
                    c8Var7.k(hi6.M0(u6bVar2.e ? 2131750146 : 2131750147, null), u6bVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                c8Var6.setChecked(TLObject.hasFlag(u6bVar2.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(u6bVar2.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(u6bVar2.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(u6bVar2.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(u6bVar2.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(u6bVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ dba(eba ebaVar, c8 c8Var, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.s = ebaVar;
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
