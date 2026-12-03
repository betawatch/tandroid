// default package

import java.io.File;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class tf4 extends x26 implements ku4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tf4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // ku4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = uf4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    uf4.d.remove(file.getAbsolutePath());
                }
                return gfc.a;
            case 1:
                ((ei5) this.c).dispose();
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
                return fod.c((unc) this.c);
        }
    }
}
