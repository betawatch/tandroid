// default package

import java.io.File;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class nl4 extends vb6 implements u05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nl4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // u05
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = ol4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    ol4.d.remove(file.getAbsolutePath());
                }
                return rde.a;
            case 1:
                ((mq5) this.c).dispose();
                return rde.a;
            case 2:
                File file2 = (File) ((w09) this.c).invoke();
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
                return xof.c((doe) this.c);
        }
    }
}
