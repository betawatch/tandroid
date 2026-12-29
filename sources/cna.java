// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class cna extends ena {
    public final /* synthetic */ byte f;
    public final /* synthetic */ bna g;
    public final /* synthetic */ fna h;

    public /* synthetic */ cna(fna fnaVar, bna bnaVar, byte b) {
        this.f = b;
        this.h = fnaVar;
        this.g = bnaVar;
    }

    @Override // ena
    public final void a() {
        byte b = this.f;
        fna fnaVar = this.h;
        switch (b) {
            case 0:
                vma vmaVar = fnaVar.h;
                float f = vmaVar.i;
                float f2 = vmaVar.j;
                this.d = f;
                this.e = f2;
                break;
            default:
                vma vmaVar2 = fnaVar.h;
                float f3 = vmaVar2.d;
                float f4 = vmaVar2.e;
                this.d = f3;
                this.e = f4;
                break;
        }
    }

    @Override // ena
    public final void b(float f, float f2) {
        byte b = this.f;
        bna bnaVar = this.g;
        fna fnaVar = this.h;
        switch (b) {
            case 0:
                vma vmaVar = fnaVar.h;
                vmaVar.i = f;
                vmaVar.j = f2;
                this.d = f;
                this.e = f2;
                bnaVar.a();
                break;
            default:
                vma vmaVar2 = fnaVar.h;
                vmaVar2.d = f;
                vmaVar2.e = f2;
                this.d = f;
                this.e = f2;
                bnaVar.a();
                break;
        }
    }
}
