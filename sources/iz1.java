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
/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iz1 {
    public static final iz1 d;
    public static final iz1 e;
    public static final /* synthetic */ iz1[] f;
    public final hz1 a;
    public final hz1 b;
    public final int c;

    static {
        hz1 hz1Var = hz1.a;
        hz1 hz1Var2 = hz1.b;
        iz1 iz1Var = new iz1("VOICE_TO_VIDEO", 0, hz1Var, hz1Var2, R.raw.voice_and_video);
        d = iz1Var;
        hz1 hz1Var3 = hz1.c;
        hz1 hz1Var4 = hz1.d;
        iz1 iz1Var2 = new iz1("STICKER_TO_KEYBOARD", 1, hz1Var3, hz1Var4, R.raw.sticker_to_keyboard);
        hz1 hz1Var5 = hz1.e;
        iz1 iz1Var3 = new iz1("SMILE_TO_KEYBOARD", 2, hz1Var5, hz1Var4, R.raw.smile_to_keyboard);
        iz1 iz1Var4 = new iz1("VIDEO_TO_VOICE", 3, hz1Var2, hz1Var, R.raw.voice_and_video);
        e = iz1Var4;
        iz1 iz1Var5 = new iz1("KEYBOARD_TO_STICKER", 4, hz1Var4, hz1Var3, R.raw.keyboard_to_sticker);
        hz1 hz1Var6 = hz1.f;
        f = new iz1[]{iz1Var, iz1Var2, iz1Var3, iz1Var4, iz1Var5, new iz1("KEYBOARD_TO_GIF", 5, hz1Var4, hz1Var6, R.raw.keyboard_to_gif), new iz1("KEYBOARD_TO_SMILE", 6, hz1Var4, hz1Var5, R.raw.keyboard_to_smile), new iz1("GIF_TO_KEYBOARD", 7, hz1Var6, hz1Var4, R.raw.gif_to_keyboard), new iz1("GIF_TO_SMILE", 8, hz1Var6, hz1Var5, R.raw.gif_to_smile), new iz1("SMILE_TO_GIF", 9, hz1Var5, hz1Var6, R.raw.smile_to_gif), new iz1("SMILE_TO_STICKER", 10, hz1Var5, hz1Var3, R.raw.smile_to_sticker), new iz1("STICKER_TO_SMILE", 11, hz1Var3, hz1Var5, R.raw.sticker_to_smile)};
    }

    public iz1(String str, int i, hz1 hz1Var, hz1 hz1Var2, int i2) {
        this.a = hz1Var;
        this.b = hz1Var2;
        this.c = i2;
    }

    public static iz1 valueOf(String str) {
        return (iz1) Enum.valueOf(iz1.class, str);
    }

    public static iz1[] values() {
        return (iz1[]) f.clone();
    }
}
