// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d64 extends yt5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // yt5
    public final jn6 b() {
        String a = a(e);
        if (a != null) {
            return e(gm5.a(a));
        }
        return null;
    }

    @Override // yt5
    public final char c() {
        return '&';
    }
}
