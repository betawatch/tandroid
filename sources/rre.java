// default package

import java.io.IOException;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class rre extends IOException {
    public rre(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
