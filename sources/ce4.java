// default package

import java.io.File;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ce4 extends f16 implements us4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ce4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // us4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = de4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    de4.d.remove(file.getAbsolutePath());
                }
                return edc.a;
            case 1:
                ((mg5) this.c).dispose();
                return edc.a;
            case 2:
                File file2 = (File) ((jn8) this.c).invoke();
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
                return amd.c((rlc) this.c);
        }
    }
}
