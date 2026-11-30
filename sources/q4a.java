// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q4a implements Runnable {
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

    public /* synthetic */ q4a(a8 a8Var, nza nzaVar, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.b = a8Var;
        this.s = nzaVar;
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
                nza nzaVar = ((r4a) obj).c.T1;
                a8Var7.j(sc6.M0(nzaVar.e ? 2131750148 : 2131750149, null), nzaVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                a8Var6.setChecked(TLObject.hasFlag(nzaVar.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(nzaVar.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(nzaVar.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(nzaVar.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(nzaVar.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(nzaVar.g, 512));
                    break;
                }
                break;
            default:
                nza nzaVar2 = (nza) obj;
                if (a8Var7 != null) {
                    a8Var7.j(sc6.M0(nzaVar2.e ? 2131750148 : 2131750149, null), nzaVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                a8Var6.setChecked(TLObject.hasFlag(nzaVar2.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(nzaVar2.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(nzaVar2.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(nzaVar2.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(nzaVar2.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(nzaVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q4a(r4a r4aVar, a8 a8Var, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.s = r4aVar;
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
