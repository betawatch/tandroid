// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class oc1 extends em0 {
    public final /* synthetic */ byte s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oc1(int i, nvb nvbVar) {
        super(i, nvbVar);
        this.s = (byte) 2;
    }

    @Override // em0, dm0
    public final int D0() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 301989887;
                }
                return TLObject.FLAG_29;
            default:
                return super.D0();
        }
    }

    @Override // em0, dm0
    public final int D1() {
        switch (this.s) {
            case 2:
                if (c()) {
                    return 83886079;
                }
                return TLObject.FLAG_29;
            default:
                return super.D1();
        }
    }

    @Override // em0, dm0
    public final int U() {
        switch (this.s) {
            case 2:
                return c() ? 117440511 : 285212672;
            default:
                return super.U();
        }
    }

    @Override // em0
    public final boolean c() {
        switch (this.s) {
            case 0:
            case 1:
                return true;
            default:
                return super.c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oc1(nvb nvbVar, int i, float f, byte b) {
        super(nvbVar, i, f);
        this.s = b;
    }
}
