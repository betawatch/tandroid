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
/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class i02 {
    public static final i02 d;
    public static final i02 e;
    public static final /* synthetic */ i02[] f;
    public final h02 a;
    public final h02 b;
    public final int c;

    static {
        h02 h02Var = h02.a;
        h02 h02Var2 = h02.b;
        i02 i02Var = new i02("VOICE_TO_VIDEO", 0, h02Var, h02Var2, R.raw.voice_and_video);
        d = i02Var;
        h02 h02Var3 = h02.c;
        h02 h02Var4 = h02.d;
        i02 i02Var2 = new i02("STICKER_TO_KEYBOARD", 1, h02Var3, h02Var4, R.raw.sticker_to_keyboard);
        h02 h02Var5 = h02.e;
        i02 i02Var3 = new i02("SMILE_TO_KEYBOARD", 2, h02Var5, h02Var4, R.raw.smile_to_keyboard);
        i02 i02Var4 = new i02("VIDEO_TO_VOICE", 3, h02Var2, h02Var, R.raw.voice_and_video);
        e = i02Var4;
        i02 i02Var5 = new i02("KEYBOARD_TO_STICKER", 4, h02Var4, h02Var3, R.raw.keyboard_to_sticker);
        h02 h02Var6 = h02.f;
        f = new i02[]{i02Var, i02Var2, i02Var3, i02Var4, i02Var5, new i02("KEYBOARD_TO_GIF", 5, h02Var4, h02Var6, R.raw.keyboard_to_gif), new i02("KEYBOARD_TO_SMILE", 6, h02Var4, h02Var5, R.raw.keyboard_to_smile), new i02("GIF_TO_KEYBOARD", 7, h02Var6, h02Var4, R.raw.gif_to_keyboard), new i02("GIF_TO_SMILE", 8, h02Var6, h02Var5, R.raw.gif_to_smile), new i02("SMILE_TO_GIF", 9, h02Var5, h02Var6, R.raw.smile_to_gif), new i02("SMILE_TO_STICKER", 10, h02Var5, h02Var3, R.raw.smile_to_sticker), new i02("STICKER_TO_SMILE", 11, h02Var3, h02Var5, R.raw.sticker_to_smile)};
    }

    public i02(String str, int i, h02 h02Var, h02 h02Var2, int i2) {
        this.a = h02Var;
        this.b = h02Var2;
        this.c = i2;
    }

    public static i02 valueOf(String str) {
        return (i02) Enum.valueOf(i02.class, str);
    }

    public static i02[] values() {
        return (i02[]) f.clone();
    }
}
