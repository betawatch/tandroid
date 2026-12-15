// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ftb {
    public static final ftb e = new ftb(false, new ctb(TLObject.FLAG_31, -2147483647), itb.U, 0.0f);
    public final boolean a;
    public final ctb b;
    public final usb c;
    public final float d;

    public ftb(boolean z, ctb ctbVar, usb usbVar, float f) {
        this.a = z;
        this.b = ctbVar;
        this.c = usbVar;
        this.d = f;
    }

    public final usb a(boolean z) {
        usb usbVar = itb.U;
        usb usbVar2 = this.c;
        return usbVar2 != usbVar ? usbVar2 : this.d == 0.0f ? z ? itb.V : itb.W : itb.a0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ftb.class != obj.getClass()) {
            return false;
        }
        ftb ftbVar = (ftb) obj;
        return this.c.equals(ftbVar.c) && this.b.equals(ftbVar.b);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }
}
