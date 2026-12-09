// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class te8 implements zu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ te8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                if (i == 324) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == i3) {
                        glc glcVar = (glc) obj2;
                        if (glcVar != null) {
                            glcVar.a(iArr);
                        }
                        dv7.e().n(((zu7[]) obj)[0], dv7.u5);
                        break;
                    }
                }
                break;
            default:
                jl9 c0 = jl9.c0(i3);
                if (c0 != null) {
                    ((dv7) obj2).n(this, dv7.I3);
                    ((xx9) obj).a(c0);
                    break;
                }
                break;
        }
    }
}
