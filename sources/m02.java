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
/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class m02 {
    public static final m02 d;
    public static final m02 e;
    public static final /* synthetic */ m02[] f;
    public final l02 a;
    public final l02 b;
    public final int c;

    static {
        l02 l02Var = l02.a;
        l02 l02Var2 = l02.b;
        m02 m02Var = new m02("VOICE_TO_VIDEO", 0, l02Var, l02Var2, R.raw.voice_and_video);
        d = m02Var;
        l02 l02Var3 = l02.c;
        l02 l02Var4 = l02.d;
        m02 m02Var2 = new m02("STICKER_TO_KEYBOARD", 1, l02Var3, l02Var4, R.raw.sticker_to_keyboard);
        l02 l02Var5 = l02.e;
        m02 m02Var3 = new m02("SMILE_TO_KEYBOARD", 2, l02Var5, l02Var4, R.raw.smile_to_keyboard);
        m02 m02Var4 = new m02("VIDEO_TO_VOICE", 3, l02Var2, l02Var, R.raw.voice_and_video);
        e = m02Var4;
        m02 m02Var5 = new m02("KEYBOARD_TO_STICKER", 4, l02Var4, l02Var3, R.raw.keyboard_to_sticker);
        l02 l02Var6 = l02.f;
        f = new m02[]{m02Var, m02Var2, m02Var3, m02Var4, m02Var5, new m02("KEYBOARD_TO_GIF", 5, l02Var4, l02Var6, R.raw.keyboard_to_gif), new m02("KEYBOARD_TO_SMILE", 6, l02Var4, l02Var5, R.raw.keyboard_to_smile), new m02("GIF_TO_KEYBOARD", 7, l02Var6, l02Var4, R.raw.gif_to_keyboard), new m02("GIF_TO_SMILE", 8, l02Var6, l02Var5, R.raw.gif_to_smile), new m02("SMILE_TO_GIF", 9, l02Var5, l02Var6, R.raw.smile_to_gif), new m02("SMILE_TO_STICKER", 10, l02Var5, l02Var3, R.raw.smile_to_sticker), new m02("STICKER_TO_SMILE", 11, l02Var3, l02Var5, R.raw.sticker_to_smile)};
    }

    public m02(String str, int i, l02 l02Var, l02 l02Var2, int i2) {
        this.a = l02Var;
        this.b = l02Var2;
        this.c = i2;
    }

    public static m02 valueOf(String str) {
        return (m02) Enum.valueOf(m02.class, str);
    }

    public static m02[] values() {
        return (m02[]) f.clone();
    }
}
