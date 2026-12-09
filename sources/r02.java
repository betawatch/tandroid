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
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r02 {
    public static final r02 d;
    public static final r02 e;
    public static final /* synthetic */ r02[] f;
    public final q02 a;
    public final q02 b;
    public final int c;

    static {
        q02 q02Var = q02.a;
        q02 q02Var2 = q02.b;
        r02 r02Var = new r02("VOICE_TO_VIDEO", 0, q02Var, q02Var2, R.raw.voice_and_video);
        d = r02Var;
        q02 q02Var3 = q02.c;
        q02 q02Var4 = q02.d;
        r02 r02Var2 = new r02("STICKER_TO_KEYBOARD", 1, q02Var3, q02Var4, R.raw.sticker_to_keyboard);
        q02 q02Var5 = q02.e;
        r02 r02Var3 = new r02("SMILE_TO_KEYBOARD", 2, q02Var5, q02Var4, R.raw.smile_to_keyboard);
        r02 r02Var4 = new r02("VIDEO_TO_VOICE", 3, q02Var2, q02Var, R.raw.voice_and_video);
        e = r02Var4;
        r02 r02Var5 = new r02("KEYBOARD_TO_STICKER", 4, q02Var4, q02Var3, R.raw.keyboard_to_sticker);
        q02 q02Var6 = q02.f;
        f = new r02[]{r02Var, r02Var2, r02Var3, r02Var4, r02Var5, new r02("KEYBOARD_TO_GIF", 5, q02Var4, q02Var6, R.raw.keyboard_to_gif), new r02("KEYBOARD_TO_SMILE", 6, q02Var4, q02Var5, R.raw.keyboard_to_smile), new r02("GIF_TO_KEYBOARD", 7, q02Var6, q02Var4, R.raw.gif_to_keyboard), new r02("GIF_TO_SMILE", 8, q02Var6, q02Var5, R.raw.gif_to_smile), new r02("SMILE_TO_GIF", 9, q02Var5, q02Var6, R.raw.smile_to_gif), new r02("SMILE_TO_STICKER", 10, q02Var5, q02Var3, R.raw.smile_to_sticker), new r02("STICKER_TO_SMILE", 11, q02Var3, q02Var5, R.raw.sticker_to_smile)};
    }

    public r02(String str, int i, q02 q02Var, q02 q02Var2, int i2) {
        this.a = q02Var;
        this.b = q02Var2;
        this.c = i2;
    }

    public static r02 valueOf(String str) {
        return (r02) Enum.valueOf(r02.class, str);
    }

    public static r02[] values() {
        return (r02[]) f.clone();
    }
}
