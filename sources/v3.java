// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v3 {
    public static final v3 c;
    public static final v3 d;
    public final boolean a;
    public final CancellationException b;

    static {
        if (d4.d) {
            d = null;
            c = null;
        } else {
            d = new v3(false, null);
            c = new v3(true, null);
        }
    }

    public v3(boolean z, CancellationException cancellationException) {
        this.a = z;
        this.b = cancellationException;
    }
}
