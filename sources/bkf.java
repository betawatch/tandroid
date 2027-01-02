// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bkf {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static bkf c;
    public final cri a;

    public bkf(cri criVar) {
        this.a = criVar;
    }

    public final boolean a(ec0 ec0Var) {
        if (TextUtils.isEmpty(ec0Var.c)) {
            return true;
        }
        long j = ec0Var.f + ec0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
