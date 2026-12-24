// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ek8 implements dyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ f38 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ek8(f38 f38Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = f38Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // dyc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        f38 f38Var = this.d;
        switch (b) {
            case 0:
                ((dl8) f38Var).P0((boolean[]) obj4, this.b, this.c, (bk8) obj3, (pdb) obj, (l31) obj2);
                break;
            default:
                meb mebVar = (meb) f38Var;
                m75 m75Var = (m75) obj3;
                ((l31) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    wcb wcbVar = mebVar.O2;
                    if (wcbVar != null) {
                        wcbVar.a(this.b, this.c, m75Var != null);
                    }
                    if (m75Var != null) {
                        cn.g3(new e75(m75Var, (byte) 3));
                        mebVar.P0 = true;
                    }
                    mebVar.dismiss();
                    break;
                }
                break;
        }
    }
}
