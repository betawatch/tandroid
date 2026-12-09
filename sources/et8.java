// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class et8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt8 b;

    public /* synthetic */ et8(lt8 lt8Var, byte b) {
        this.a = b;
        this.b = lt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lt8 lt8Var = this.b;
        switch (b) {
            case 0:
                v11.u(lt8Var.getContext(), "https://" + xi7.s1(lt8Var.P1).P2 + "/nft/" + lt8Var.u2.slug);
                break;
            case 1:
                try {
                    lt8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                lt8Var.f2.c(lt8Var.B2);
                break;
            default:
                lt8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
