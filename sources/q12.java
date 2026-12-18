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
/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class q12 {
    public static final q12 d;
    public static final q12 e;
    public static final /* synthetic */ q12[] f;
    public final p12 a;
    public final p12 b;
    public final int c;

    static {
        p12 p12Var = p12.a;
        p12 p12Var2 = p12.b;
        q12 q12Var = new q12("VOICE_TO_VIDEO", 0, p12Var, p12Var2, R.raw.voice_and_video);
        d = q12Var;
        p12 p12Var3 = p12.c;
        p12 p12Var4 = p12.d;
        q12 q12Var2 = new q12("STICKER_TO_KEYBOARD", 1, p12Var3, p12Var4, R.raw.sticker_to_keyboard);
        p12 p12Var5 = p12.e;
        q12 q12Var3 = new q12("SMILE_TO_KEYBOARD", 2, p12Var5, p12Var4, R.raw.smile_to_keyboard);
        q12 q12Var4 = new q12("VIDEO_TO_VOICE", 3, p12Var2, p12Var, R.raw.voice_and_video);
        e = q12Var4;
        q12 q12Var5 = new q12("KEYBOARD_TO_STICKER", 4, p12Var4, p12Var3, R.raw.keyboard_to_sticker);
        p12 p12Var6 = p12.f;
        f = new q12[]{q12Var, q12Var2, q12Var3, q12Var4, q12Var5, new q12("KEYBOARD_TO_GIF", 5, p12Var4, p12Var6, R.raw.keyboard_to_gif), new q12("KEYBOARD_TO_SMILE", 6, p12Var4, p12Var5, R.raw.keyboard_to_smile), new q12("GIF_TO_KEYBOARD", 7, p12Var6, p12Var4, R.raw.gif_to_keyboard), new q12("GIF_TO_SMILE", 8, p12Var6, p12Var5, R.raw.gif_to_smile), new q12("SMILE_TO_GIF", 9, p12Var5, p12Var6, R.raw.smile_to_gif), new q12("SMILE_TO_STICKER", 10, p12Var5, p12Var3, R.raw.smile_to_sticker), new q12("STICKER_TO_SMILE", 11, p12Var3, p12Var5, R.raw.sticker_to_smile)};
    }

    public q12(String str, int i, p12 p12Var, p12 p12Var2, int i2) {
        this.a = p12Var;
        this.b = p12Var2;
        this.c = i2;
    }

    public static q12 valueOf(String str) {
        return (q12) Enum.valueOf(q12.class, str);
    }

    public static q12[] values() {
        return (q12[]) f.clone();
    }
}
