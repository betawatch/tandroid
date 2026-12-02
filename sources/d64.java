// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class d64 extends qt5 {
    public static final Pattern e = Pattern.compile("^&(?:#x[a-f0-9]{1,6}|#[0-9]{1,7}|[a-z][a-z0-9]{1,31});", 2);

    @Override // qt5
    public final ym6 b() {
        String a = a(e);
        if (a != null) {
            return e(yl5.a(a));
        }
        return null;
    }

    @Override // qt5
    public final char c() {
        return '&';
    }
}
