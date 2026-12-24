// default package

import org.telegram.messenger.beta.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class h02 {
    public static final h02 d;
    public static final h02 e;
    public static final /* synthetic */ h02[] f;
    public final g02 a;
    public final g02 b;
    public final int c;

    static {
        g02 g02Var = g02.a;
        g02 g02Var2 = g02.b;
        h02 h02Var = new h02("VOICE_TO_VIDEO", 0, g02Var, g02Var2, R.raw.voice_and_video);
        d = h02Var;
        g02 g02Var3 = g02.c;
        g02 g02Var4 = g02.d;
        h02 h02Var2 = new h02("STICKER_TO_KEYBOARD", 1, g02Var3, g02Var4, R.raw.sticker_to_keyboard);
        g02 g02Var5 = g02.e;
        h02 h02Var3 = new h02("SMILE_TO_KEYBOARD", 2, g02Var5, g02Var4, R.raw.smile_to_keyboard);
        h02 h02Var4 = new h02("VIDEO_TO_VOICE", 3, g02Var2, g02Var, R.raw.voice_and_video);
        e = h02Var4;
        h02 h02Var5 = new h02("KEYBOARD_TO_STICKER", 4, g02Var4, g02Var3, R.raw.keyboard_to_sticker);
        g02 g02Var6 = g02.f;
        f = new h02[]{h02Var, h02Var2, h02Var3, h02Var4, h02Var5, new h02("KEYBOARD_TO_GIF", 5, g02Var4, g02Var6, R.raw.keyboard_to_gif), new h02("KEYBOARD_TO_SMILE", 6, g02Var4, g02Var5, R.raw.keyboard_to_smile), new h02("GIF_TO_KEYBOARD", 7, g02Var6, g02Var4, R.raw.gif_to_keyboard), new h02("GIF_TO_SMILE", 8, g02Var6, g02Var5, R.raw.gif_to_smile), new h02("SMILE_TO_GIF", 9, g02Var5, g02Var6, R.raw.smile_to_gif), new h02("SMILE_TO_STICKER", 10, g02Var5, g02Var3, R.raw.smile_to_sticker), new h02("STICKER_TO_SMILE", 11, g02Var3, g02Var5, R.raw.sticker_to_smile)};
    }

    public h02(String str, int i, g02 g02Var, g02 g02Var2, int i2) {
        this.a = g02Var;
        this.b = g02Var2;
        this.c = i2;
    }

    public static h02 valueOf(String str) {
        return (h02) Enum.valueOf(h02.class, str);
    }

    public static h02[] values() {
        return (h02[]) f.clone();
    }
}
