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
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kz1 {
    public static final kz1 d;
    public static final kz1 e;
    public static final /* synthetic */ kz1[] f;
    public final jz1 a;
    public final jz1 b;
    public final int c;

    static {
        jz1 jz1Var = jz1.a;
        jz1 jz1Var2 = jz1.b;
        kz1 kz1Var = new kz1("VOICE_TO_VIDEO", 0, jz1Var, jz1Var2, R.raw.voice_and_video);
        d = kz1Var;
        jz1 jz1Var3 = jz1.c;
        jz1 jz1Var4 = jz1.d;
        kz1 kz1Var2 = new kz1("STICKER_TO_KEYBOARD", 1, jz1Var3, jz1Var4, R.raw.sticker_to_keyboard);
        jz1 jz1Var5 = jz1.e;
        kz1 kz1Var3 = new kz1("SMILE_TO_KEYBOARD", 2, jz1Var5, jz1Var4, R.raw.smile_to_keyboard);
        kz1 kz1Var4 = new kz1("VIDEO_TO_VOICE", 3, jz1Var2, jz1Var, R.raw.voice_and_video);
        e = kz1Var4;
        kz1 kz1Var5 = new kz1("KEYBOARD_TO_STICKER", 4, jz1Var4, jz1Var3, R.raw.keyboard_to_sticker);
        jz1 jz1Var6 = jz1.f;
        f = new kz1[]{kz1Var, kz1Var2, kz1Var3, kz1Var4, kz1Var5, new kz1("KEYBOARD_TO_GIF", 5, jz1Var4, jz1Var6, R.raw.keyboard_to_gif), new kz1("KEYBOARD_TO_SMILE", 6, jz1Var4, jz1Var5, R.raw.keyboard_to_smile), new kz1("GIF_TO_KEYBOARD", 7, jz1Var6, jz1Var4, R.raw.gif_to_keyboard), new kz1("GIF_TO_SMILE", 8, jz1Var6, jz1Var5, R.raw.gif_to_smile), new kz1("SMILE_TO_GIF", 9, jz1Var5, jz1Var6, R.raw.smile_to_gif), new kz1("SMILE_TO_STICKER", 10, jz1Var5, jz1Var3, R.raw.smile_to_sticker), new kz1("STICKER_TO_SMILE", 11, jz1Var3, jz1Var5, R.raw.sticker_to_smile)};
    }

    public kz1(String str, int i, jz1 jz1Var, jz1 jz1Var2, int i2) {
        this.a = jz1Var;
        this.b = jz1Var2;
        this.c = i2;
    }

    public static kz1 valueOf(String str) {
        return (kz1) Enum.valueOf(kz1.class, str);
    }

    public static kz1[] values() {
        return (kz1[]) f.clone();
    }
}
