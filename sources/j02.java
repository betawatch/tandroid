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
/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class j02 {
    public static final j02 d;
    public static final j02 e;
    public static final /* synthetic */ j02[] f;
    public final i02 a;
    public final i02 b;
    public final int c;

    static {
        i02 i02Var = i02.a;
        i02 i02Var2 = i02.b;
        j02 j02Var = new j02("VOICE_TO_VIDEO", 0, i02Var, i02Var2, R.raw.voice_and_video);
        d = j02Var;
        i02 i02Var3 = i02.c;
        i02 i02Var4 = i02.d;
        j02 j02Var2 = new j02("STICKER_TO_KEYBOARD", 1, i02Var3, i02Var4, R.raw.sticker_to_keyboard);
        i02 i02Var5 = i02.e;
        j02 j02Var3 = new j02("SMILE_TO_KEYBOARD", 2, i02Var5, i02Var4, R.raw.smile_to_keyboard);
        j02 j02Var4 = new j02("VIDEO_TO_VOICE", 3, i02Var2, i02Var, R.raw.voice_and_video);
        e = j02Var4;
        j02 j02Var5 = new j02("KEYBOARD_TO_STICKER", 4, i02Var4, i02Var3, R.raw.keyboard_to_sticker);
        i02 i02Var6 = i02.f;
        f = new j02[]{j02Var, j02Var2, j02Var3, j02Var4, j02Var5, new j02("KEYBOARD_TO_GIF", 5, i02Var4, i02Var6, R.raw.keyboard_to_gif), new j02("KEYBOARD_TO_SMILE", 6, i02Var4, i02Var5, R.raw.keyboard_to_smile), new j02("GIF_TO_KEYBOARD", 7, i02Var6, i02Var4, R.raw.gif_to_keyboard), new j02("GIF_TO_SMILE", 8, i02Var6, i02Var5, R.raw.gif_to_smile), new j02("SMILE_TO_GIF", 9, i02Var5, i02Var6, R.raw.smile_to_gif), new j02("SMILE_TO_STICKER", 10, i02Var5, i02Var3, R.raw.smile_to_sticker), new j02("STICKER_TO_SMILE", 11, i02Var3, i02Var5, R.raw.sticker_to_smile)};
    }

    public j02(String str, int i, i02 i02Var, i02 i02Var2, int i2) {
        this.a = i02Var;
        this.b = i02Var2;
        this.c = i2;
    }

    public static j02 valueOf(String str) {
        return (j02) Enum.valueOf(j02.class, str);
    }

    public static j02[] values() {
        return (j02[]) f.clone();
    }
}
