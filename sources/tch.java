// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class tch {
    public static String a(nnf nnfVar) {
        String str;
        StringBuilder sb = new StringBuilder(nnfVar.size());
        for (int i = 0; i < nnfVar.size(); i++) {
            int h = nnfVar.h(i);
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
