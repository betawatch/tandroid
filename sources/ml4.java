// default package

import java.io.File;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ml4 extends tb6 implements t05 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ml4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // t05
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = nl4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    nl4.d.remove(file.getAbsolutePath());
                }
                return fce.a;
            case 1:
                ((kq5) this.c).dispose();
                return fce.a;
            case 2:
                File file2 = (File) ((wz8) this.c).invoke();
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
                return jnf.c((ome) this.c);
        }
    }
}
