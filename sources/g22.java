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
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g22 {
    public static final g22 d;
    public static final g22 e;
    public static final /* synthetic */ g22[] f;
    public final f22 a;
    public final f22 b;
    public final int c;

    static {
        f22 f22Var = f22.a;
        f22 f22Var2 = f22.b;
        g22 g22Var = new g22("VOICE_TO_VIDEO", 0, f22Var, f22Var2, R.raw.voice_and_video);
        d = g22Var;
        f22 f22Var3 = f22.c;
        f22 f22Var4 = f22.d;
        g22 g22Var2 = new g22("STICKER_TO_KEYBOARD", 1, f22Var3, f22Var4, R.raw.sticker_to_keyboard);
        f22 f22Var5 = f22.e;
        g22 g22Var3 = new g22("SMILE_TO_KEYBOARD", 2, f22Var5, f22Var4, R.raw.smile_to_keyboard);
        g22 g22Var4 = new g22("VIDEO_TO_VOICE", 3, f22Var2, f22Var, R.raw.voice_and_video);
        e = g22Var4;
        g22 g22Var5 = new g22("KEYBOARD_TO_STICKER", 4, f22Var4, f22Var3, R.raw.keyboard_to_sticker);
        f22 f22Var6 = f22.f;
        f = new g22[]{g22Var, g22Var2, g22Var3, g22Var4, g22Var5, new g22("KEYBOARD_TO_GIF", 5, f22Var4, f22Var6, R.raw.keyboard_to_gif), new g22("KEYBOARD_TO_SMILE", 6, f22Var4, f22Var5, R.raw.keyboard_to_smile), new g22("GIF_TO_KEYBOARD", 7, f22Var6, f22Var4, R.raw.gif_to_keyboard), new g22("GIF_TO_SMILE", 8, f22Var6, f22Var5, R.raw.gif_to_smile), new g22("SMILE_TO_GIF", 9, f22Var5, f22Var6, R.raw.smile_to_gif), new g22("SMILE_TO_STICKER", 10, f22Var5, f22Var3, R.raw.smile_to_sticker), new g22("STICKER_TO_SMILE", 11, f22Var3, f22Var5, R.raw.sticker_to_smile)};
    }

    public g22(String str, int i, f22 f22Var, f22 f22Var2, int i2) {
        this.a = f22Var;
        this.b = f22Var2;
        this.c = i2;
    }

    public static g22 valueOf(String str) {
        return (g22) Enum.valueOf(g22.class, str);
    }

    public static g22[] values() {
        return (g22[]) f.clone();
    }
}
