// default package

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class q7c extends TLObject implements TL_keyboard.KeyboardButtonProto {
    public s7c style;
    public String text;
    public jib type;

    public static q7c a(InputSerializedData inputSerializedData, int i, boolean z) {
        u7c u7cVar;
        u7c b = b(i);
        if (b == null) {
            c8c b2 = v7c.b(i);
            if (b2 == null) {
                u7cVar = null;
            } else {
                b2.readParams(inputSerializedData, z);
                u7c u7cVar2 = new u7c();
                u7cVar2.text = b2.text;
                u7cVar2.type = new kib();
                u7cVar = u7cVar2;
            }
            if (u7cVar != null) {
                return u7cVar;
            }
        }
        return (q7c) TLObject.TLdeserialize("KeyboardButton", b, inputSerializedData, i, z);
    }

    public static u7c b(int i) {
        switch (i) {
            case -1598009252:
                return new t7c((byte) 13);
            case -1560655744:
                return new t7c((byte) 14);
            case -1438582451:
                return new t7c((byte) 2);
            case -1318425559:
                return new t7c((byte) 12);
            case -1144565411:
                return new t7c((byte) 5);
            case -916050683:
                return new t7c((byte) 0);
            case -514047120:
                return new t7c((byte) 7);
            case -59151553:
                return new t7c((byte) 9);
            case 45580630:
                return new t7c((byte) 1);
            case 218842764:
                return new t7c((byte) 10);
            case 795322159:
                return new u7c();
            case 1098841487:
                return new t7c((byte) 4);
            case 1406648280:
                return new t7c((byte) 11);
            case 1527715317:
                return new t7c((byte) 3);
            case 2047989634:
                return new t7c((byte) 6);
            case 2098662655:
                return new t7c((byte) 8);
            default:
                return null;
        }
    }
}
