// default package

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rmd {
    public static final rmd a;
    public static final /* synthetic */ rmd[] b;

    static {
        rmd rmdVar = new rmd("DEFAULT", 0);
        a = rmdVar;
        b = new rmd[]{rmdVar, new rmd("SIGNED", 1), new rmd("FIXED", 2)};
    }

    public static rmd[] values() {
        return (rmd[]) b.clone();
    }
}
