// default package

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class ttc {
    public static final lr5 a = new lr5(new int[]{0, 2, 1}, 3);
    public static final lr5 b = new lr5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final lr5 c = new lr5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final lr5 d = lr5.c(2, 1, 6, 5, 3, 4);
    public static final lr5 e = lr5.c(2, 1, 7, 5, 6, 3, 4);

    public static gj7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = jhc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                ald.f("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(di8.d(new m28(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    ald.g("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new qtc(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new gj7(arrayList);
    }
}
