// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class q1a implements Runnable {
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

    public /* synthetic */ q1a(c8 c8Var, eva evaVar, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.b = c8Var;
        this.s = evaVar;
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
                eva evaVar = ((r1a) obj).c.S1;
                c8Var7.k(md6.M0(evaVar.e ? 2131750075 : 2131750076, null), evaVar.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                c8Var6.setChecked(TLObject.hasFlag(evaVar.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(evaVar.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(evaVar.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(evaVar.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(evaVar.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(evaVar.g, 512));
                    break;
                }
                break;
            default:
                eva evaVar2 = (eva) obj;
                if (c8Var7 != null) {
                    c8Var7.k(md6.M0(evaVar2.e ? 2131750075 : 2131750076, null), evaVar2.e ? R.drawable.menu_sort_value : R.drawable.menu_sort_date, null);
                }
                c8Var6.setChecked(TLObject.hasFlag(evaVar2.g, 1));
                c8Var5.setChecked(TLObject.hasFlag(evaVar2.g, 2));
                c8Var4.setChecked(TLObject.hasFlag(evaVar2.g, 4));
                c8Var3.setChecked(TLObject.hasFlag(evaVar2.g, 8));
                if (z) {
                    c8Var2.setChecked(TLObject.hasFlag(evaVar2.g, 256));
                    c8Var.setChecked(TLObject.hasFlag(evaVar2.g, 512));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q1a(r1a r1aVar, c8 c8Var, c8 c8Var2, c8 c8Var3, c8 c8Var4, c8 c8Var5, boolean z, c8 c8Var6, c8 c8Var7) {
        this.s = r1aVar;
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
