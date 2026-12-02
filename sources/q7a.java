// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q7a implements Runnable {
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

    public /* synthetic */ q7a(a8 a8Var, t2b t2bVar, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.b = a8Var;
        this.s = t2bVar;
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
                t2b t2bVar = ((r7a) obj).c.P1;
                a8Var7.j(pf6.M0(t2bVar.e ? 2131750148 : 2131750149, null), t2bVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                a8Var6.setChecked(TLObject.hasFlag(t2bVar.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(t2bVar.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(t2bVar.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(t2bVar.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(t2bVar.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(t2bVar.g, 512));
                    break;
                }
                break;
            default:
                t2b t2bVar2 = (t2b) obj;
                if (a8Var7 != null) {
                    a8Var7.j(pf6.M0(t2bVar2.e ? 2131750148 : 2131750149, null), t2bVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                a8Var6.setChecked(TLObject.hasFlag(t2bVar2.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(t2bVar2.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(t2bVar2.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(t2bVar2.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(t2bVar2.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(t2bVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q7a(r7a r7aVar, a8 a8Var, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.s = r7aVar;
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
