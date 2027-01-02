// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s34 extends gr5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // gr5
    public final wk6 b() {
        String a = a(e);
        if (a != null) {
            return e(qj5.a(a));
        }
        return null;
    }

    @Override // gr5
    public final char c() {
        return '&';
    }
}
