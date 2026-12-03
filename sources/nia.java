// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class nia extends pia {
    public final /* synthetic */ byte f;
    public final /* synthetic */ mia g;
    public final /* synthetic */ qia h;

    public /* synthetic */ nia(qia qiaVar, mia miaVar, byte b) {
        this.f = b;
        this.h = qiaVar;
        this.g = miaVar;
    }

    @Override // pia
    public final void a() {
        byte b = this.f;
        qia qiaVar = this.h;
        switch (b) {
            case 0:
                hia hiaVar = qiaVar.h;
                float f = hiaVar.i;
                float f2 = hiaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                hia hiaVar2 = qiaVar.h;
                float f3 = hiaVar2.d;
                float f4 = hiaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // pia
    public final void b(float f, float f2) {
        byte b = this.f;
        mia miaVar = this.g;
        qia qiaVar = this.h;
        switch (b) {
            case 0:
                hia hiaVar = qiaVar.h;
                hiaVar.i = f;
                hiaVar.j = f2;
                this.d = f;
                this.e = f2;
                miaVar.a();
                break;
            default:
                hia hiaVar2 = qiaVar.h;
                hiaVar2.d = f;
                hiaVar2.e = f2;
                this.d = f;
                this.e = f2;
                miaVar.a();
                break;
        }
    }
}
