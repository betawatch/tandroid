// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ovd {
    public static byte[] a(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        TLObject e = e(keyboardButtonProto);
        if (e instanceof dxb) {
            return ((dxb) e).data;
        }
        return null;
    }

    public static TLObject b(TL_keyboard.KeyboardButtonProto keyboardButtonProto, Class cls) {
        if (keyboardButtonProto == null) {
            return null;
        }
        TLObject e = e(keyboardButtonProto);
        if (cls.isInstance(e)) {
            return (TLObject) cls.cast(e);
        }
        return null;
    }

    public static boolean c(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        return d(keyboardButtonProto, lxb.class) || d(keyboardButtonProto, pib.class);
    }

    public static boolean d(TL_keyboard.KeyboardButtonProto keyboardButtonProto, Class cls) {
        return b(keyboardButtonProto, cls) != null;
    }

    public static TLObject e(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        if (keyboardButtonProto instanceof v7c) {
            return ((v7c) keyboardButtonProto).type;
        }
        if (keyboardButtonProto instanceof q7c) {
            return ((q7c) keyboardButtonProto).type;
        }
        if (keyboardButtonProto instanceof qkc) {
            return ((qkc) keyboardButtonProto).type;
        }
        if (keyboardButtonProto instanceof yrc) {
            return ((yrc) keyboardButtonProto).type;
        }
        return null;
    }
}
