// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mia extends oia {
    public final /* synthetic */ byte f;
    public final /* synthetic */ lia g;
    public final /* synthetic */ pia h;

    public /* synthetic */ mia(pia piaVar, lia liaVar, byte b) {
        this.f = b;
        this.h = piaVar;
        this.g = liaVar;
    }

    @Override // oia
    public final void a() {
        byte b = this.f;
        pia piaVar = this.h;
        switch (b) {
            case 0:
                gia giaVar = piaVar.h;
                float f = giaVar.i;
                float f2 = giaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                gia giaVar2 = piaVar.h;
                float f3 = giaVar2.d;
                float f4 = giaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // oia
    public final void b(float f, float f2) {
        byte b = this.f;
        lia liaVar = this.g;
        pia piaVar = this.h;
        switch (b) {
            case 0:
                gia giaVar = piaVar.h;
                giaVar.i = f;
                giaVar.j = f2;
                this.d = f;
                this.e = f2;
                liaVar.a();
                break;
            default:
                gia giaVar2 = piaVar.h;
                giaVar2.d = f;
                giaVar2.e = f2;
                this.d = f;
                this.e = f2;
                liaVar.a();
                break;
        }
    }
}
