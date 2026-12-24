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
/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class n22 {
    public static final n22 d;
    public static final n22 e;
    public static final /* synthetic */ n22[] f;
    public final m22 a;
    public final m22 b;
    public final int c;

    static {
        m22 m22Var = m22.a;
        m22 m22Var2 = m22.b;
        n22 n22Var = new n22("VOICE_TO_VIDEO", 0, m22Var, m22Var2, R.raw.voice_and_video);
        d = n22Var;
        m22 m22Var3 = m22.c;
        m22 m22Var4 = m22.d;
        n22 n22Var2 = new n22("STICKER_TO_KEYBOARD", 1, m22Var3, m22Var4, R.raw.sticker_to_keyboard);
        m22 m22Var5 = m22.e;
        n22 n22Var3 = new n22("SMILE_TO_KEYBOARD", 2, m22Var5, m22Var4, R.raw.smile_to_keyboard);
        n22 n22Var4 = new n22("VIDEO_TO_VOICE", 3, m22Var2, m22Var, R.raw.voice_and_video);
        e = n22Var4;
        n22 n22Var5 = new n22("KEYBOARD_TO_STICKER", 4, m22Var4, m22Var3, R.raw.keyboard_to_sticker);
        m22 m22Var6 = m22.f;
        f = new n22[]{n22Var, n22Var2, n22Var3, n22Var4, n22Var5, new n22("KEYBOARD_TO_GIF", 5, m22Var4, m22Var6, R.raw.keyboard_to_gif), new n22("KEYBOARD_TO_SMILE", 6, m22Var4, m22Var5, R.raw.keyboard_to_smile), new n22("GIF_TO_KEYBOARD", 7, m22Var6, m22Var4, R.raw.gif_to_keyboard), new n22("GIF_TO_SMILE", 8, m22Var6, m22Var5, R.raw.gif_to_smile), new n22("SMILE_TO_GIF", 9, m22Var5, m22Var6, R.raw.smile_to_gif), new n22("SMILE_TO_STICKER", 10, m22Var5, m22Var3, R.raw.smile_to_sticker), new n22("STICKER_TO_SMILE", 11, m22Var3, m22Var5, R.raw.sticker_to_smile)};
    }

    public n22(String str, int i, m22 m22Var, m22 m22Var2, int i2) {
        this.a = m22Var;
        this.b = m22Var2;
        this.c = i2;
    }

    public static n22 valueOf(String str) {
        return (n22) Enum.valueOf(n22.class, str);
    }

    public static n22[] values() {
        return (n22[]) f.clone();
    }
}
