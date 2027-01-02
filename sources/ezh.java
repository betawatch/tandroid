// default package

import android.content.SharedPreferences;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ezh {
    public static void a() {
        SharedPreferences.Editor edit = rd7.g1().edit();
        for (ai5 ai5Var : ai5.values()) {
            edit.remove(ai5Var.a);
        }
        edit.apply();
    }
}
