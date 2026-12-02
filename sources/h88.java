// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h88 implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ as7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h88(as7 as7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = as7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ((h98) as7Var).H0((boolean[]) obj4, this.b, this.c, (e88) obj3, (tza) obj, (j11) obj2);
                break;
            default:
                q0b q0bVar = (q0b) as7Var;
                qz4 qz4Var = (qz4) obj3;
                ((j11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    cza czaVar = q0bVar.I2;
                    if (czaVar != null) {
                        czaVar.b(this.b, this.c, qz4Var != null);
                    }
                    if (qz4Var != null) {
                        ol.d3(new jz4(qz4Var, (byte) 3));
                        q0bVar.M0 = true;
                    }
                    q0bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
