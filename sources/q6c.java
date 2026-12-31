// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class q6c extends TLObject {
    public long access_hash;
    public long id;
    public String short_name;

    public static q6c a(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        switch (i) {
            case -2044933984:
                tLObject = new c7c();
                break;
            case -1645763991:
                tLObject = new a7c();
                break;
            case -930399486:
                tLObject = new b7c();
                break;
            case -427863538:
                tLObject = new t6c();
                break;
            case -4838507:
                tLObject = new z6c();
                break;
            case 42402760:
                tLObject = new s6c();
                break;
            case 80008398:
                tLObject = new y6c();
                break;
            case 485912992:
                tLObject = new d7c();
                break;
            case 701560302:
                tLObject = new w6c();
                break;
            case 1153562857:
                tLObject = new x6c();
                break;
            case 1232373075:
                tLObject = new v6c();
                break;
            case 2044861011:
                u6c u6cVar = new u6c();
                u6cVar.emoticon = "";
                tLObject = u6cVar;
                break;
            default:
                tLObject = null;
                break;
        }
        return (q6c) TLObject.TLdeserialize("InputStickerSet", tLObject, inputSerializedData, i, z);
    }
}
