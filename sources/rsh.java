// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class rsh {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (fh5.I == null) {
            fh5.I = new fh5((byte) 16);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", sr2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
