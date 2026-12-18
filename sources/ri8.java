// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ri8 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ r18 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ri8(r18 r18Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = r18Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                ((qj8) r18Var).P0((boolean[]) obj4, this.b, this.c, (oi8) obj3, (sbb) obj, (k21) obj2);
                break;
            default:
                pcb pcbVar = (pcb) r18Var;
                e65 e65Var = (e65) obj3;
                ((k21) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    zab zabVar = pcbVar.O2;
                    if (zabVar != null) {
                        zabVar.a(this.b, this.c, e65Var != null);
                    }
                    if (e65Var != null) {
                        cm.f3(new x55(e65Var, (byte) 3));
                        pcbVar.P0 = true;
                    }
                    pcbVar.dismiss();
                    break;
                }
                break;
        }
    }
}
