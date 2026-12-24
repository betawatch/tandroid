// default package

import java.io.File;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ul4 extends dc6 implements a15 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ul4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // a15
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = vl4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    vl4.d.remove(file.getAbsolutePath());
                }
                return nuc.a;
            case 1:
                ((vq5) this.c).dispose();
                return nuc.a;
            case 2:
                File file2 = (File) ((z09) this.c).invoke();
                String name = file2.getName();
                name.getClass();
                int lastIndexOf = name.lastIndexOf(46, name.length() - 1);
                if ((lastIndexOf != -1 ? name.substring(lastIndexOf + 1, name.length()) : "").equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    absoluteFile.getClass();
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            default:
                return p5e.c((x4d) this.c);
        }
    }
}
