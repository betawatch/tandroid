// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mre extends IOException {
    public mre(Exception exc) {
        super("Error in decoding CborValue from bytes", exc);
    }
}
