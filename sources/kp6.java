// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kp6 extends yt5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override // yt5
    public final jn6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ez5 ez5Var = new ez5();
        ez5Var.g = zt2.m(1, 1, a);
        return ez5Var;
    }

    @Override // yt5
    public final char c() {
        return '$';
    }
}
