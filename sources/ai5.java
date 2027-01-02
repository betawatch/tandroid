// default package

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ai5 {
    public static final ai5 d;
    public static final ai5 e;
    public static final ai5 f;
    public static final ai5 h;
    public static final ai5 n;
    public static final ai5 r;
    public static final ai5 s;
    public static final ai5 w;
    public static final ai5 x;
    public static final /* synthetic */ ai5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        ai5 ai5Var = new ai5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = ai5Var;
        ai5 ai5Var2 = new ai5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = ai5Var2;
        ai5 ai5Var3 = new ai5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = ai5Var3;
        ai5 ai5Var4 = new ai5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = ai5Var4;
        ai5 ai5Var5 = new ai5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = ai5Var5;
        ai5 ai5Var6 = new ai5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = ai5Var6;
        ai5 ai5Var7 = new ai5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = ai5Var7;
        ai5 ai5Var8 = new ai5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = ai5Var8;
        ai5 ai5Var9 = new ai5();
        x = ai5Var9;
        y = new ai5[]{ai5Var, ai5Var2, ai5Var3, ai5Var4, ai5Var5, ai5Var6, ai5Var7, ai5Var8, ai5Var9};
    }

    public ai5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static ai5 valueOf(String str) {
        return (ai5) Enum.valueOf(ai5.class, str);
    }

    public static ai5[] values() {
        return (ai5[]) y.clone();
    }

    public final void a() {
        rd7.g1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences g1 = rd7.g1();
        String str = this.a;
        rd7.g1().edit().putInt(str, g1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (rd7.g1().getInt(this.a, 0) < this.b) {
            float f2 = this.c;
            if (f2 >= 1.0f) {
                return true;
            }
            if (f2 > 0.0f && Utilities.c.nextFloat() < f2) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ai5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
