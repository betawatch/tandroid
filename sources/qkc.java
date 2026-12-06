// default package

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qkc {
    public static final Pattern b = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static qkc c;
    public final fje a;

    public qkc(fje fjeVar) {
        this.a = fjeVar;
    }

    public final boolean a(lb0 lb0Var) {
        if (TextUtils.isEmpty(lb0Var.c)) {
            return true;
        }
        long j = lb0Var.f + lb0Var.e;
        this.a.getClass();
        return j < (System.currentTimeMillis() / 1000) + 3600;
    }
}
