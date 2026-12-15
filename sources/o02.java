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
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class o02 {
    public static final o02 d;
    public static final o02 e;
    public static final /* synthetic */ o02[] f;
    public final n02 a;
    public final n02 b;
    public final int c;

    static {
        n02 n02Var = n02.a;
        n02 n02Var2 = n02.b;
        o02 o02Var = new o02("VOICE_TO_VIDEO", 0, n02Var, n02Var2, R.raw.voice_and_video);
        d = o02Var;
        n02 n02Var3 = n02.c;
        n02 n02Var4 = n02.d;
        o02 o02Var2 = new o02("STICKER_TO_KEYBOARD", 1, n02Var3, n02Var4, R.raw.sticker_to_keyboard);
        n02 n02Var5 = n02.e;
        o02 o02Var3 = new o02("SMILE_TO_KEYBOARD", 2, n02Var5, n02Var4, R.raw.smile_to_keyboard);
        o02 o02Var4 = new o02("VIDEO_TO_VOICE", 3, n02Var2, n02Var, R.raw.voice_and_video);
        e = o02Var4;
        o02 o02Var5 = new o02("KEYBOARD_TO_STICKER", 4, n02Var4, n02Var3, R.raw.keyboard_to_sticker);
        n02 n02Var6 = n02.f;
        f = new o02[]{o02Var, o02Var2, o02Var3, o02Var4, o02Var5, new o02("KEYBOARD_TO_GIF", 5, n02Var4, n02Var6, R.raw.keyboard_to_gif), new o02("KEYBOARD_TO_SMILE", 6, n02Var4, n02Var5, R.raw.keyboard_to_smile), new o02("GIF_TO_KEYBOARD", 7, n02Var6, n02Var4, R.raw.gif_to_keyboard), new o02("GIF_TO_SMILE", 8, n02Var6, n02Var5, R.raw.gif_to_smile), new o02("SMILE_TO_GIF", 9, n02Var5, n02Var6, R.raw.smile_to_gif), new o02("SMILE_TO_STICKER", 10, n02Var5, n02Var3, R.raw.smile_to_sticker), new o02("STICKER_TO_SMILE", 11, n02Var3, n02Var5, R.raw.sticker_to_smile)};
    }

    public o02(String str, int i, n02 n02Var, n02 n02Var2, int i2) {
        this.a = n02Var;
        this.b = n02Var2;
        this.c = i2;
    }

    public static o02 valueOf(String str) {
        return (o02) Enum.valueOf(o02.class, str);
    }

    public static o02[] values() {
        return (o02[]) f.clone();
    }
}
