// default package

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class fve {
    public static final q06 a = new q06(new int[]{0, 2, 1}, 3);
    public static final q06 b = new q06(new int[]{0, 2, 1, 3, 4}, 5);
    public static final q06 c = new q06(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final q06 d = q06.c(2, 1, 6, 5, 3, 4);
    public static final q06 e = q06.c(2, 1, 7, 5, 6, 3, 4);

    public static mt7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = ghe.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                rmf.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(lu8.d(new te8(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    rmf.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new cve(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new mt7(arrayList);
    }
}
