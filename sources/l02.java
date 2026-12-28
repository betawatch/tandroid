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
/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l02 {
    public static final l02 d;
    public static final l02 e;
    public static final /* synthetic */ l02[] f;
    public final k02 a;
    public final k02 b;
    public final int c;

    static {
        k02 k02Var = k02.a;
        k02 k02Var2 = k02.b;
        l02 l02Var = new l02("VOICE_TO_VIDEO", 0, k02Var, k02Var2, R.raw.voice_and_video);
        d = l02Var;
        k02 k02Var3 = k02.c;
        k02 k02Var4 = k02.d;
        l02 l02Var2 = new l02("STICKER_TO_KEYBOARD", 1, k02Var3, k02Var4, R.raw.sticker_to_keyboard);
        k02 k02Var5 = k02.e;
        l02 l02Var3 = new l02("SMILE_TO_KEYBOARD", 2, k02Var5, k02Var4, R.raw.smile_to_keyboard);
        l02 l02Var4 = new l02("VIDEO_TO_VOICE", 3, k02Var2, k02Var, R.raw.voice_and_video);
        e = l02Var4;
        l02 l02Var5 = new l02("KEYBOARD_TO_STICKER", 4, k02Var4, k02Var3, R.raw.keyboard_to_sticker);
        k02 k02Var6 = k02.f;
        f = new l02[]{l02Var, l02Var2, l02Var3, l02Var4, l02Var5, new l02("KEYBOARD_TO_GIF", 5, k02Var4, k02Var6, R.raw.keyboard_to_gif), new l02("KEYBOARD_TO_SMILE", 6, k02Var4, k02Var5, R.raw.keyboard_to_smile), new l02("GIF_TO_KEYBOARD", 7, k02Var6, k02Var4, R.raw.gif_to_keyboard), new l02("GIF_TO_SMILE", 8, k02Var6, k02Var5, R.raw.gif_to_smile), new l02("SMILE_TO_GIF", 9, k02Var5, k02Var6, R.raw.smile_to_gif), new l02("SMILE_TO_STICKER", 10, k02Var5, k02Var3, R.raw.smile_to_sticker), new l02("STICKER_TO_SMILE", 11, k02Var3, k02Var5, R.raw.sticker_to_smile)};
    }

    public l02(String str, int i, k02 k02Var, k02 k02Var2, int i2) {
        this.a = k02Var;
        this.b = k02Var2;
        this.c = i2;
    }

    public static l02 valueOf(String str) {
        return (l02) Enum.valueOf(l02.class, str);
    }

    public static l02[] values() {
        return (l02[]) f.clone();
    }
}
