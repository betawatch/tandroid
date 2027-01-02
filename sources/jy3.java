// default package

import java.io.IOException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class jy3 {
    public static final ky3 a;

    static {
        try {
            a = new ky3();
        } catch (IOException e) {
            cp3.e("Unable to open emoji.pack", e);
        }
    }
}
