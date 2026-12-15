// default package

import java.io.File;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ah4 extends n56 implements qv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ah4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // qv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = bh4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    bh4.d.remove(file.getAbsolutePath());
                }
                return mjc.a;
            case 1:
                ((tk5) this.c).dispose();
                return mjc.a;
            case 2:
                File file2 = (File) ((ss8) this.c).invoke();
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
                return msd.c((bsc) this.c);
        }
    }
}
