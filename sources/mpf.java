// default package

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class mpf {
    public static final cv5 a = new cv5(new int[]{0, 2, 1}, 3);
    public static final cv5 b = new cv5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final cv5 c = new cv5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final cv5 d = cv5.c(2, 1, 6, 5, 3, 4);
    public static final cv5 e = cv5.c(2, 1, 7, 5, 6, 3, 4);

    public static on7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = lbf.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                tgg.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(tn8.d(new r88(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    tgg.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new ipf(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new on7(arrayList);
    }
}
