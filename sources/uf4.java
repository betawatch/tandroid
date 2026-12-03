// default package

import java.io.File;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class uf4 extends y26 implements lu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uf4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // lu4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = vf4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    vf4.d.remove(file.getAbsolutePath());
                }
                return gfc.a;
            case 1:
                ((fi5) this.c).dispose();
                return gfc.a;
            case 2:
                File file2 = (File) ((ep8) this.c).invoke();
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
                return eod.c((unc) this.c);
        }
    }
}
