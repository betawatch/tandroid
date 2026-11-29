// default package

import java.io.File;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class de4 extends x06 implements us4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ de4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // us4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = ee4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    ee4.d.remove(file.getAbsolutePath());
                }
                return icc.a;
            case 1:
                ((dg5) this.c).dispose();
                return icc.a;
            case 2:
                File file2 = (File) ((km8) this.c).invoke();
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
                return tkd.c((vkc) this.c);
        }
    }
}
