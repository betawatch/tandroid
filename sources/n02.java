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
/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class n02 {
    public static final n02 d;
    public static final n02 e;
    public static final /* synthetic */ n02[] f;
    public final m02 a;
    public final m02 b;
    public final int c;

    static {
        m02 m02Var = m02.a;
        m02 m02Var2 = m02.b;
        n02 n02Var = new n02("VOICE_TO_VIDEO", 0, m02Var, m02Var2, R.raw.voice_and_video);
        d = n02Var;
        m02 m02Var3 = m02.c;
        m02 m02Var4 = m02.d;
        n02 n02Var2 = new n02("STICKER_TO_KEYBOARD", 1, m02Var3, m02Var4, R.raw.sticker_to_keyboard);
        m02 m02Var5 = m02.e;
        n02 n02Var3 = new n02("SMILE_TO_KEYBOARD", 2, m02Var5, m02Var4, R.raw.smile_to_keyboard);
        n02 n02Var4 = new n02("VIDEO_TO_VOICE", 3, m02Var2, m02Var, R.raw.voice_and_video);
        e = n02Var4;
        n02 n02Var5 = new n02("KEYBOARD_TO_STICKER", 4, m02Var4, m02Var3, R.raw.keyboard_to_sticker);
        m02 m02Var6 = m02.f;
        f = new n02[]{n02Var, n02Var2, n02Var3, n02Var4, n02Var5, new n02("KEYBOARD_TO_GIF", 5, m02Var4, m02Var6, R.raw.keyboard_to_gif), new n02("KEYBOARD_TO_SMILE", 6, m02Var4, m02Var5, R.raw.keyboard_to_smile), new n02("GIF_TO_KEYBOARD", 7, m02Var6, m02Var4, R.raw.gif_to_keyboard), new n02("GIF_TO_SMILE", 8, m02Var6, m02Var5, R.raw.gif_to_smile), new n02("SMILE_TO_GIF", 9, m02Var5, m02Var6, R.raw.smile_to_gif), new n02("SMILE_TO_STICKER", 10, m02Var5, m02Var3, R.raw.smile_to_sticker), new n02("STICKER_TO_SMILE", 11, m02Var3, m02Var5, R.raw.sticker_to_smile)};
    }

    public n02(String str, int i, m02 m02Var, m02 m02Var2, int i2) {
        this.a = m02Var;
        this.b = m02Var2;
        this.c = i2;
    }

    public static n02 valueOf(String str) {
        return (n02) Enum.valueOf(n02.class, str);
    }

    public static n02[] values() {
        return (n02[]) f.clone();
    }
}
