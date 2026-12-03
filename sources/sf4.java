// default package

import java.io.File;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class sf4 extends w26 implements ju4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sf4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // ju4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = tf4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    tf4.d.remove(file.getAbsolutePath());
                }
                return ffc.a;
            case 1:
                ((di5) this.c).dispose();
                return ffc.a;
            case 2:
                File file2 = (File) ((dp8) this.c).invoke();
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
                return eod.c((tnc) this.c);
        }
    }
}
