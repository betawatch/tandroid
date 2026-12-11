// default package

import java.io.IOException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cse extends IOException {
    public cse(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
