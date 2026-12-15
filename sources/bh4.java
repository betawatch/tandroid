// default package

import java.io.File;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class bh4 extends q56 implements tv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bh4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // tv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = ch4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    ch4.d.remove(file.getAbsolutePath());
                }
                return qjc.a;
            case 1:
                ((wk5) this.c).dispose();
                return qjc.a;
            case 2:
                File file2 = (File) ((vs8) this.c).invoke();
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
                return qsd.c((fsc) this.c);
        }
    }
}
