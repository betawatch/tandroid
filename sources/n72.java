// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n72 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;

    public /* synthetic */ n72(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override // vhc
    public final void a(Object obj) {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(new ul8((String) obj));
                break;
            case 1:
                r0d r0dVar = (r0d) obj;
                if (r0dVar != null) {
                    vhcVar.a(r0dVar);
                    break;
                }
                break;
            case 2:
                String str = (String) obj;
                x75.m("disconnect session", str);
                vhcVar.a(str);
                break;
            case 3:
                int[] iArr = (int[]) obj;
                boolean z = false;
                if (iArr.length >= 1 && iArr[0] == 0) {
                    z = true;
                }
                vhcVar.a(Boolean.valueOf(z));
                break;
            case 4:
                vhcVar.a((TL_stars.StarGift) obj);
                break;
            default:
                vhcVar.a((Boolean) obj);
                break;
        }
    }
}
