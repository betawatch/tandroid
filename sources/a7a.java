// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a7a implements Runnable {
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

    public /* synthetic */ a7a(a8 a8Var, z1b z1bVar, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.b = a8Var;
        this.s = z1bVar;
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
                z1b z1bVar = ((b7a) obj).c.P1;
                a8Var7.j(ve6.M0(z1bVar.e ? 2131750148 : 2131750149, null), z1bVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                a8Var6.setChecked(TLObject.hasFlag(z1bVar.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(z1bVar.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(z1bVar.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(z1bVar.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(z1bVar.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(z1bVar.g, 512));
                    break;
                }
                break;
            default:
                z1b z1bVar2 = (z1b) obj;
                if (a8Var7 != null) {
                    a8Var7.j(ve6.M0(z1bVar2.e ? 2131750148 : 2131750149, null), z1bVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                a8Var6.setChecked(TLObject.hasFlag(z1bVar2.g, 1));
                a8Var5.setChecked(TLObject.hasFlag(z1bVar2.g, 2));
                a8Var4.setChecked(TLObject.hasFlag(z1bVar2.g, 4));
                a8Var3.setChecked(TLObject.hasFlag(z1bVar2.g, 8));
                if (z) {
                    a8Var2.setChecked(TLObject.hasFlag(z1bVar2.g, 256));
                    a8Var.setChecked(TLObject.hasFlag(z1bVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a7a(b7a b7aVar, a8 a8Var, a8 a8Var2, a8 a8Var3, a8 a8Var4, a8 a8Var5, boolean z, a8 a8Var6, a8 a8Var7) {
        this.s = b7aVar;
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
