// default package

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class rte {
    public static final o06 a = new o06(new int[]{0, 2, 1}, 3);
    public static final o06 b = new o06(new int[]{0, 2, 1, 3, 4}, 5);
    public static final o06 c = new o06(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final o06 d = o06.c(2, 1, 6, 5, 3, 4);
    public static final o06 e = o06.c(2, 1, 7, 5, 6, 3, 4);

    public static ys7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = ufe.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                flf.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(lt8.d(new td8(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    flf.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new ote(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new ys7(arrayList);
    }
}
