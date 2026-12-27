// default package

import android.content.SharedPreferences;
import org.telegram.messenger.Utilities;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ns5 {
    public static final ns5 d;
    public static final ns5 e;
    public static final ns5 f;
    public static final ns5 h;
    public static final ns5 n;
    public static final ns5 r;
    public static final ns5 s;
    public static final ns5 w;
    public static final ns5 x;
    public static final /* synthetic */ ns5[] y;
    public final String a;
    public final byte b;
    public final float c;

    static {
        ns5 ns5Var = new ns5("RoundHint2", 0, "needShowRoundHint2", 3, 0.2f);
        d = ns5Var;
        ns5 ns5Var2 = new ns5("RoundHintChannel2", 1, "needShowRoundHintChannel2", 3, 0.2f);
        e = ns5Var2;
        ns5 ns5Var3 = new ns5("ChannelSuggestHint", 2, "channelsuggesthint", 3, 0.2f);
        f = ns5Var3;
        ns5 ns5Var4 = new ns5("ChannelGiftHint", 3, "channelgifthint", 3, 0.2f);
        h = ns5Var4;
        ns5 ns5Var5 = new ns5("GroupEmojiPackHintShown", 4, "groupEmojiPackShownHint", 1, 1.0f);
        n = ns5Var5;
        ns5 ns5Var6 = new ns5("AccountSwitchHint", 5, "accountswitchhint", 3, 1.0f);
        r = ns5Var6;
        ns5 ns5Var7 = new ns5("GiftMessageHint", 6, "giftMessaheHint", 3, 1.0f);
        s = ns5Var7;
        ns5 ns5Var8 = new ns5("PlaybackSpeedHint", 7, "playbackspeedhint", 3, 0.2f);
        w = ns5Var8;
        ns5 ns5Var9 = new ns5();
        x = ns5Var9;
        y = new ns5[]{ns5Var, ns5Var2, ns5Var3, ns5Var4, ns5Var5, ns5Var6, ns5Var7, ns5Var8, ns5Var9};
    }

    public ns5() {
        this.a = "hints_controller_" + this;
        this.b = (byte) 3;
        this.c = 1.0f;
    }

    public static ns5 valueOf(String str) {
        return (ns5) Enum.valueOf(ns5.class, str);
    }

    public static ns5[] values() {
        return (ns5[]) y.clone();
    }

    public final void a() {
        wp7.g1().edit().putInt(this.a, this.b).apply();
    }

    public final void b() {
        SharedPreferences g1 = wp7.g1();
        String str = this.a;
        wp7.g1().edit().putInt(str, g1.getInt(str, 0) + 1).apply();
    }

    public final boolean c() {
        if (wp7.g1().getInt(this.a, 0) < this.b) {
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
    public ns5(String str, int i, String str2, int i2, float f2) {
        this.a = str2;
        this.b = i2;
        this.c = f2;
    }
}
