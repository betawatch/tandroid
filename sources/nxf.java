// default package

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class nxf {
    public static final up5 a = new up5(new int[]{0, 2, 1}, 3);
    public static final up5 b = new up5(new int[]{0, 2, 1, 3, 4}, 5);
    public static final up5 c = new up5(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final up5 d = up5.c(2, 1, 6, 5, 3, 4);
    public static final up5 e = up5.c(2, 1, 7, 5, 6, 3, 4);

    public static tg7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = ojf.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                dog.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(fg8.d(new r18(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    dog.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new jxf(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new tg7(arrayList);
    }
}
