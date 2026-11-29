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
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class g02 {
    public static final g02 d;
    public static final g02 e;
    public static final /* synthetic */ g02[] f;
    public final f02 a;
    public final f02 b;
    public final int c;

    static {
        f02 f02Var = f02.a;
        f02 f02Var2 = f02.b;
        g02 g02Var = new g02("VOICE_TO_VIDEO", 0, f02Var, f02Var2, R.raw.voice_and_video);
        d = g02Var;
        f02 f02Var3 = f02.c;
        f02 f02Var4 = f02.d;
        g02 g02Var2 = new g02("STICKER_TO_KEYBOARD", 1, f02Var3, f02Var4, R.raw.sticker_to_keyboard);
        f02 f02Var5 = f02.e;
        g02 g02Var3 = new g02("SMILE_TO_KEYBOARD", 2, f02Var5, f02Var4, R.raw.smile_to_keyboard);
        g02 g02Var4 = new g02("VIDEO_TO_VOICE", 3, f02Var2, f02Var, R.raw.voice_and_video);
        e = g02Var4;
        g02 g02Var5 = new g02("KEYBOARD_TO_STICKER", 4, f02Var4, f02Var3, R.raw.keyboard_to_sticker);
        f02 f02Var6 = f02.f;
        f = new g02[]{g02Var, g02Var2, g02Var3, g02Var4, g02Var5, new g02("KEYBOARD_TO_GIF", 5, f02Var4, f02Var6, R.raw.keyboard_to_gif), new g02("KEYBOARD_TO_SMILE", 6, f02Var4, f02Var5, R.raw.keyboard_to_smile), new g02("GIF_TO_KEYBOARD", 7, f02Var6, f02Var4, R.raw.gif_to_keyboard), new g02("GIF_TO_SMILE", 8, f02Var6, f02Var5, R.raw.gif_to_smile), new g02("SMILE_TO_GIF", 9, f02Var5, f02Var6, R.raw.smile_to_gif), new g02("SMILE_TO_STICKER", 10, f02Var5, f02Var3, R.raw.smile_to_sticker), new g02("STICKER_TO_SMILE", 11, f02Var3, f02Var5, R.raw.sticker_to_smile)};
    }

    public g02(String str, int i, f02 f02Var, f02 f02Var2, int i2) {
        this.a = f02Var;
        this.b = f02Var2;
        this.c = i2;
    }

    public static g02 valueOf(String str) {
        return (g02) Enum.valueOf(g02.class, str);
    }

    public static g02[] values() {
        return (g02[]) f.clone();
    }
}
