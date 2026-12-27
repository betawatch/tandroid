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
/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f22 {
    public static final f22 d;
    public static final f22 e;
    public static final /* synthetic */ f22[] f;
    public final e22 a;
    public final e22 b;
    public final int c;

    static {
        e22 e22Var = e22.a;
        e22 e22Var2 = e22.b;
        f22 f22Var = new f22("VOICE_TO_VIDEO", 0, e22Var, e22Var2, R.raw.voice_and_video);
        d = f22Var;
        e22 e22Var3 = e22.c;
        e22 e22Var4 = e22.d;
        f22 f22Var2 = new f22("STICKER_TO_KEYBOARD", 1, e22Var3, e22Var4, R.raw.sticker_to_keyboard);
        e22 e22Var5 = e22.e;
        f22 f22Var3 = new f22("SMILE_TO_KEYBOARD", 2, e22Var5, e22Var4, R.raw.smile_to_keyboard);
        f22 f22Var4 = new f22("VIDEO_TO_VOICE", 3, e22Var2, e22Var, R.raw.voice_and_video);
        e = f22Var4;
        f22 f22Var5 = new f22("KEYBOARD_TO_STICKER", 4, e22Var4, e22Var3, R.raw.keyboard_to_sticker);
        e22 e22Var6 = e22.f;
        f = new f22[]{f22Var, f22Var2, f22Var3, f22Var4, f22Var5, new f22("KEYBOARD_TO_GIF", 5, e22Var4, e22Var6, R.raw.keyboard_to_gif), new f22("KEYBOARD_TO_SMILE", 6, e22Var4, e22Var5, R.raw.keyboard_to_smile), new f22("GIF_TO_KEYBOARD", 7, e22Var6, e22Var4, R.raw.gif_to_keyboard), new f22("GIF_TO_SMILE", 8, e22Var6, e22Var5, R.raw.gif_to_smile), new f22("SMILE_TO_GIF", 9, e22Var5, e22Var6, R.raw.smile_to_gif), new f22("SMILE_TO_STICKER", 10, e22Var5, e22Var3, R.raw.smile_to_sticker), new f22("STICKER_TO_SMILE", 11, e22Var3, e22Var5, R.raw.sticker_to_smile)};
    }

    public f22(String str, int i, e22 e22Var, e22 e22Var2, int i2) {
        this.a = e22Var;
        this.b = e22Var2;
        this.c = i2;
    }

    public static f22 valueOf(String str) {
        return (f22) Enum.valueOf(f22.class, str);
    }

    public static f22[] values() {
        return (f22[]) f.clone();
    }
}
