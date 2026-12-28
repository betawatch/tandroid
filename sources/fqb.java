// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public enum fqb implements TLEnum {
    a(1527845466),
    b(-1012849566),
    c(-69724536),
    d(-1212997976),
    e(1834973166);

    private final int constructor;

    fqb(int i) {
        this.constructor = i;
    }

    public static fqb a(InputSerializedData inputSerializedData, int i, boolean z) {
        fqb fqbVar;
        switch (i) {
            case -1212997976:
                fqbVar = d;
                break;
            case -1012849566:
                fqbVar = b;
                break;
            case -69724536:
                fqbVar = c;
                break;
            case 1527845466:
                fqbVar = a;
                break;
            case 1834973166:
                fqbVar = e;
                break;
            default:
                fqbVar = null;
                break;
        }
        if (fqbVar == null) {
            TLParseException.doThrowOrLog(inputSerializedData, "BaseTheme", i, z);
        }
        return fqbVar;
    }

    @Override // org.telegram.tgnet.TLEnum
    public final /* synthetic */ boolean is(TLObject tLObject) {
        return emb.d(this, tLObject);
    }

    @Override // org.telegram.tgnet.TLEnum
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(this.constructor);
    }
}
