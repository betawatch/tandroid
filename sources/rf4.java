// default package

import java.io.File;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class rf4 extends n26 implements fu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rf4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // fu4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = sf4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    sf4.d.remove(file.getAbsolutePath());
                }
                return fgf.a;
            case 1:
                ((yh5) this.c).dispose();
                return fgf.a;
            case 2:
                File file2 = (File) ((gp8) this.c).invoke();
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
                return pqg.c((sqf) this.c);
        }
    }
}
