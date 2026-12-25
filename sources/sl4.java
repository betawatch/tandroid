// default package

import java.io.File;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class sl4 extends ac6 implements y05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sl4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // y05
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = tl4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    tl4.d.remove(file.getAbsolutePath());
                }
                return etc.a;
            case 1:
                ((rq5) this.c).dispose();
                return etc.a;
            case 2:
                File file2 = (File) ((a09) this.c).invoke();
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
                return h4e.c((m3d) this.c);
        }
    }
}
