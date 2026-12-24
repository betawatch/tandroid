// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class uuf {
    public static String a(v5e v5eVar) {
        String str;
        StringBuilder sb = new StringBuilder(v5eVar.size());
        for (int i = 0; i < v5eVar.size(); i++) {
            int h = v5eVar.h(i);
            if (h == 34) {
                str = "\\\"";
            } else if (h == 39) {
                str = "\\'";
            } else if (h != 92) {
                switch (h) {
                    case 7:
                        str = "\\a";
                        break;
                    case 8:
                        str = "\\b";
                        break;
                    case 9:
                        str = "\\t";
                        break;
                    case 10:
                        str = "\\n";
                        break;
                    case 11:
                        str = "\\v";
                        break;
                    case 12:
                        str = "\\f";
                        break;
                    case 13:
                        str = "\\r";
                        break;
                    default:
                        if (h < 32 || h > 126) {
                            sb.append('\\');
                            sb.append((char) (((h >>> 6) & 3) + 48));
                            sb.append((char) (((h >>> 3) & 7) + 48));
                            h = (h & 7) + 48;
                        }
                        sb.append((char) h);
                        continue;
                }
            } else {
                str = "\\\\";
            }
            sb.append(str);
        }
        return sb.toString();
    }
}
