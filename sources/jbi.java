// default package

import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jbi {
    public static void a(i0d i0dVar, NativeByteBuffer nativeByteBuffer) {
        if (nativeByteBuffer == null) {
            return;
        }
        int readInt32 = nativeByteBuffer.readInt32(true);
        if (readInt32 == 1) {
            new o47(i0dVar).readParams(nativeByteBuffer, true);
        } else {
            zi4.h(dja.j(readInt32, "(story) can't read params version = "));
        }
    }

    public static NativeByteBuffer b(i0d i0dVar) {
        if (i0dVar.detectedLng == null && i0dVar.translatedLng == null && !i0dVar.translated && i0dVar.translatedText == null) {
            return null;
        }
        o47 o47Var = new o47(i0dVar);
        try {
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(o47Var.getObjectSize());
            o47Var.serializeToStream(nativeByteBuffer);
            return nativeByteBuffer;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
