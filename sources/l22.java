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
/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class l22 {
    public static final l22 d;
    public static final l22 e;
    public static final /* synthetic */ l22[] f;
    public final k22 a;
    public final k22 b;
    public final int c;

    static {
        k22 k22Var = k22.a;
        k22 k22Var2 = k22.b;
        l22 l22Var = new l22("VOICE_TO_VIDEO", 0, k22Var, k22Var2, R.raw.voice_and_video);
        d = l22Var;
        k22 k22Var3 = k22.c;
        k22 k22Var4 = k22.d;
        l22 l22Var2 = new l22("STICKER_TO_KEYBOARD", 1, k22Var3, k22Var4, R.raw.sticker_to_keyboard);
        k22 k22Var5 = k22.e;
        l22 l22Var3 = new l22("SMILE_TO_KEYBOARD", 2, k22Var5, k22Var4, R.raw.smile_to_keyboard);
        l22 l22Var4 = new l22("VIDEO_TO_VOICE", 3, k22Var2, k22Var, R.raw.voice_and_video);
        e = l22Var4;
        l22 l22Var5 = new l22("KEYBOARD_TO_STICKER", 4, k22Var4, k22Var3, R.raw.keyboard_to_sticker);
        k22 k22Var6 = k22.f;
        f = new l22[]{l22Var, l22Var2, l22Var3, l22Var4, l22Var5, new l22("KEYBOARD_TO_GIF", 5, k22Var4, k22Var6, R.raw.keyboard_to_gif), new l22("KEYBOARD_TO_SMILE", 6, k22Var4, k22Var5, R.raw.keyboard_to_smile), new l22("GIF_TO_KEYBOARD", 7, k22Var6, k22Var4, R.raw.gif_to_keyboard), new l22("GIF_TO_SMILE", 8, k22Var6, k22Var5, R.raw.gif_to_smile), new l22("SMILE_TO_GIF", 9, k22Var5, k22Var6, R.raw.smile_to_gif), new l22("SMILE_TO_STICKER", 10, k22Var5, k22Var3, R.raw.smile_to_sticker), new l22("STICKER_TO_SMILE", 11, k22Var3, k22Var5, R.raw.sticker_to_smile)};
    }

    public l22(String str, int i, k22 k22Var, k22 k22Var2, int i2) {
        this.a = k22Var;
        this.b = k22Var2;
        this.c = i2;
    }

    public static l22 valueOf(String str) {
        return (l22) Enum.valueOf(l22.class, str);
    }

    public static l22[] values() {
        return (l22[]) f.clone();
    }
}
