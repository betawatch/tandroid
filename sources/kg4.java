// default package

import java.io.File;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class kg4 extends p46 implements bv4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kg4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // bv4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = lg4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    lg4.d.remove(file.getAbsolutePath());
                }
                return mhc.a;
            case 1:
                ((wj5) this.c).dispose();
                return mhc.a;
            case 2:
                File file2 = (File) ((pr8) this.c).invoke();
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
                return kqd.c((aqc) this.c);
        }
    }
}
