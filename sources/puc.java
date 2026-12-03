// default package

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class puc {
    public static final es5 a = new es5(new int[]{0, 2, 1}, 3);
    public static final es5 b = new es5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final es5 c = new es5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final es5 d = es5.c(2, 1, 6, 5, 3, 4);
    public static final es5 e = es5.c(2, 1, 7, 5, 6, 3, 4);

    public static zj7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = gic.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                amd.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(ti8.d(new c38(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    amd.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new muc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new zj7(arrayList);
    }
}
