// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lw5 extends gr5 {
    public static final Pattern e = Pattern.compile("(\\${2})([\\s\\S]+?)\\1");

    @Override // gr5
    public final wk6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        mw5 mw5Var = new mw5();
        mw5Var.g = sr2.n(2, 2, a);
        return mw5Var;
    }

    @Override // gr5
    public final char c() {
        return '$';
    }
}
