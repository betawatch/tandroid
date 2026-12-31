// default package

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum gl1 {
    /* JADX INFO: Fake field, exist only in values array */
    EF18(new int[]{2, 0}, (Charset) null, "IBM437"),
    /* JADX INFO: Fake field, exist only in values array */
    EF40(new int[]{1, 3}, StandardCharsets.ISO_8859_1, "ISO-8859-1"),
    /* JADX INFO: Fake field, exist only in values array */
    EF54(4, "ISO-8859-2"),
    /* JADX INFO: Fake field, exist only in values array */
    EF68(5, "ISO-8859-3"),
    /* JADX INFO: Fake field, exist only in values array */
    EF82(6, "ISO-8859-4"),
    /* JADX INFO: Fake field, exist only in values array */
    EF96(7, "ISO-8859-5"),
    /* JADX INFO: Fake field, exist only in values array */
    EF115(8, "ISO-8859-6"),
    /* JADX INFO: Fake field, exist only in values array */
    EF134(9, "ISO-8859-7"),
    /* JADX INFO: Fake field, exist only in values array */
    EF153(10, "ISO-8859-8"),
    /* JADX INFO: Fake field, exist only in values array */
    EF172(11, "ISO-8859-9"),
    /* JADX INFO: Fake field, exist only in values array */
    EF189(12, "ISO-8859-10"),
    /* JADX INFO: Fake field, exist only in values array */
    EF208(13, "ISO-8859-11", "x-iso-8859-11"),
    /* JADX INFO: Fake field, exist only in values array */
    EF229(15, "ISO-8859-13"),
    /* JADX INFO: Fake field, exist only in values array */
    EF248(16, "ISO-8859-14"),
    /* JADX INFO: Fake field, exist only in values array */
    EF267(17, "ISO-8859-15"),
    /* JADX INFO: Fake field, exist only in values array */
    EF288(18, "ISO-8859-16"),
    /* JADX INFO: Fake field, exist only in values array */
    EF307(20, "Shift_JIS"),
    /* JADX INFO: Fake field, exist only in values array */
    EF326(21, "windows-1250"),
    /* JADX INFO: Fake field, exist only in values array */
    EF347(22, "windows-1251"),
    /* JADX INFO: Fake field, exist only in values array */
    EF368(23, "windows-1252"),
    /* JADX INFO: Fake field, exist only in values array */
    EF387(24, "windows-1256"),
    /* JADX INFO: Fake field, exist only in values array */
    EF408(25, StandardCharsets.UTF_16BE, "UTF-16BE", "UnicodeBig"),
    /* JADX INFO: Fake field, exist only in values array */
    EF427(26, StandardCharsets.UTF_8, "UTF-8"),
    /* JADX INFO: Fake field, exist only in values array */
    EF452(new int[]{27, ws7.z2}, StandardCharsets.US_ASCII, "US-ASCII"),
    /* JADX INFO: Fake field, exist only in values array */
    EF474(new int[]{28}, (Charset) null, new String[0]),
    /* JADX INFO: Fake field, exist only in values array */
    EF497(29, "GB2312", "EUC_CN", "GBK"),
    /* JADX INFO: Fake field, exist only in values array */
    EF516(30, "EUC-KR");

    public static final HashMap d = new HashMap();
    public static final HashMap e = new HashMap();
    public final int[] a;
    public final Charset b;
    public final String[] c;

    static {
        for (gl1 gl1Var : values()) {
            for (int i : gl1Var.a) {
                d.put(Integer.valueOf(i), gl1Var);
            }
            e.put(gl1Var.name(), gl1Var);
            for (String str : gl1Var.c) {
                e.put(str, gl1Var);
            }
        }
    }

    gl1(int i, String... strArr) {
        this(new int[]{i}, (Charset) null, strArr);
    }

    public static gl1 a(Charset charset) {
        gl1 gl1Var = (gl1) e.get(charset.name());
        if (gl1Var == null || gl1Var.b != null || Charset.isSupported(gl1Var.name())) {
            return gl1Var;
        }
        return null;
    }

    gl1(int i, Charset charset, String... strArr) {
        this(new int[]{i}, charset, strArr);
    }

    gl1(int[] iArr, Charset charset, String... strArr) {
        this.a = iArr;
        this.b = charset;
        this.c = strArr;
    }
}
