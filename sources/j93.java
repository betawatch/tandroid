// default package

import java.io.IOException;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class j93 extends IOException {
    public final int a;

    public j93(int i) {
        this.a = i;
    }

    public j93(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public j93(String str, int i) {
        super(str);
        this.a = i;
    }

    public j93(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
