// default package

import java.io.File;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hg4 extends m36 implements yu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hg4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // yu4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = ig4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    ig4.d.remove(file.getAbsolutePath());
                }
                return chc.a;
            case 1:
                ((ti5) this.c).dispose();
                return chc.a;
            case 2:
                File file2 = (File) ((uq8) this.c).invoke();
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
                return ypd.c((qpc) this.c);
        }
    }
}
