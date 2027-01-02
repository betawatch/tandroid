// default package

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'e' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c41 {
    public static final c41 H;
    public static final c41 I;
    public static final c41 J;
    public static final c41 K;
    public static final c41 L;
    public static final c41 M;
    public static final /* synthetic */ c41[] N;
    public static final c41 e;
    public static final c41 f;
    public static final c41 h;
    public static final c41 n;
    public static final c41 r;
    public static final c41 s;
    public static final c41 w;
    public static final c41 x;
    public static final c41 y;
    public final String a;
    public final int b;
    public final boolean c;
    public final b41 d;

    static {
        b41 b41Var = b41.e;
        c41 c41Var = new c41("PHOTO", 0, "PhotoSavedHint", 2131746796, b41Var);
        e = c41Var;
        c41 c41Var2 = new c41("PHOTOS", 1, "PhotosSavedHint", b41Var);
        f = c41Var2;
        c41 c41Var3 = new c41("VIDEO", 2, "VideoSavedHint", 2131742932, b41Var);
        h = c41Var3;
        c41 c41Var4 = new c41("VIDEOS", 3, "VideosSavedHint", b41Var);
        n = c41Var4;
        c41 c41Var5 = new c41("LIVEPHOTO", 4, "LivePhotoSavedHint", 2131748470, b41Var);
        r = c41Var5;
        c41 c41Var6 = new c41("LIVEPHOTOS", 5, "LivePhotosSavedHint", b41Var);
        s = c41Var6;
        c41 c41Var7 = new c41("MEDIA", 6, "MediaSavedHint", b41Var);
        w = c41Var7;
        b41 b41Var2 = b41.d;
        c41 c41Var8 = new c41("PHOTO_TO_DOWNLOADS", 7, "PhotoSavedToDownloadsHintLinked", 2131746795, b41Var2);
        x = c41Var8;
        c41 c41Var9 = new c41("VIDEO_TO_DOWNLOADS", 8, "VideoSavedToDownloadsHintLinked", 2131742931, b41Var2);
        y = c41Var9;
        c41 c41Var10 = new c41("GIF", 9, "GifSavedHint", 2131750350, b41.h);
        H = c41Var10;
        c41 c41Var11 = new c41("GIF_TO_DOWNLOADS", 10, "GifSavedToDownloadsHintLinked", 2131750349, b41Var2);
        I = c41Var11;
        b41 b41Var3 = b41.f;
        c41 c41Var12 = new c41("AUDIO", 11, "AudioSavedHint", 2131753862, b41Var3);
        J = c41Var12;
        c41 c41Var13 = new c41("AUDIOS", 12, "AudiosSavedHint", b41Var3);
        K = c41Var13;
        c41 c41Var14 = new c41("UNKNOWN", 13, "FileSavedHintLinked", 2131750751, b41Var2);
        L = c41Var14;
        c41 c41Var15 = new c41("UNKNOWNS", 14, "FilesSavedHintLinked", b41Var2);
        M = c41Var15;
        N = new c41[]{c41Var, c41Var2, c41Var3, c41Var4, c41Var5, c41Var6, c41Var7, c41Var8, c41Var9, c41Var10, c41Var11, c41Var12, c41Var13, c41Var14, c41Var15};
    }

    public c41(String str, int i, String str2, b41 b41Var) {
        this.a = str2;
        this.d = b41Var;
        this.b = 0;
        this.c = true;
    }

    public static c41 valueOf(String str) {
        return (c41) Enum.valueOf(c41.class, str);
    }

    public static c41[] values() {
        return (c41[]) N.clone();
    }

    public c41(String str, int i, String str2, int i2, b41 b41Var) {
        this.a = str2;
        this.b = i2;
        this.d = b41Var;
        this.c = false;
    }
}
