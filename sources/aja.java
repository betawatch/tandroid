// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class aja extends kp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ zja d;

    public /* synthetic */ aja(zja zjaVar, byte b) {
        this.c = b;
        this.d = zjaVar;
    }

    @Override // kp
    public final int i(int i) {
        byte b = this.c;
        zja zjaVar = this.d;
        switch (b) {
            case 0:
                if (i == 0) {
                    return zjaVar.y1.J;
                }
                return 1;
            case 1:
                wja wjaVar = zjaVar.D1;
                return (i == wjaVar.x || i == wjaVar.y || i == wjaVar.E || i == wjaVar.G || wjaVar.d(i) == 0) ? 4 : 1;
            default:
                if (i == 0) {
                    return zjaVar.z1.J;
                }
                return 1;
        }
    }
}
