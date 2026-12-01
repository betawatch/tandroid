// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7a implements Runnable {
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

    public /* synthetic */ b7a(a8 a8Var, a2b a2bVar, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.b = a8Var;
        this.s = a2bVar;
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
                a2b a2bVar = ((c7a) obj).c.P1;
                a8Var7.j(ue6.M0(a2bVar.e ? 2131750148 : 2131750149, null), a2bVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                a8Var6.setChecked(TLObject.hasFlag(a2bVar.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(a2bVar.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(a2bVar.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(a2bVar.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(a2bVar.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(a2bVar.g, 512));
                    break;
                }
                break;
            default:
                a2b a2bVar2 = (a2b) obj;
                if (a8Var7 != null) {
                    a8Var7.j(ue6.M0(a2bVar2.e ? 2131750148 : 2131750149, null), a2bVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                a8Var6.setChecked(TLObject.hasFlag(a2bVar2.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(a2bVar2.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(a2bVar2.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(a2bVar2.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(a2bVar2.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(a2bVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ b7a(c7a c7aVar, a8 a8Var, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.s = c7aVar;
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
