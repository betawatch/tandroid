// default package

import java.io.File;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dg4 extends h36 implements tu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dg4(Object obj, byte b) {
        super(0);
        this.b = b;
        this.c = obj;
    }

    @Override // tu4
    public final Object invoke() {
        switch (this.b) {
            case 0:
                Object obj = eg4.e;
                File file = (File) this.c;
                synchronized (obj) {
                    eg4.d.remove(file.getAbsolutePath());
                }
                return vgc.a;
            case 1:
                ((ni5) this.c).dispose();
                return vgc.a;
            case 2:
                File file2 = (File) ((nq8) this.c).invoke();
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
                return upd.c((jpc) this.c);
        }
    }
}
