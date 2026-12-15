// default package

import java.io.File;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bh4 extends o56 implements rv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // rv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = ch4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    ch4.d.remove(file.getAbsolutePath());
                }
                return ojc.a;
            case 1:
                ((uk5) this.c).dispose();
                return ojc.a;
            case 2:
                File file2 = (File) ((ts8) this.c).invoke();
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
                return osd.c((dsc) this.c);
        }
    }
}
