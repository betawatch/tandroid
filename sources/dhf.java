// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class dhf {
    public static String a(msd msdVar) {
        String str;
        StringBuilder sb = new StringBuilder(msdVar.size());
        for (int i = 0; i < msdVar.size(); i++) {
            int j = msdVar.j(i);
            if (j == 34) {
                str = "\\\"";
            } else if (j == 39) {
                str = "\\'";
            } else if (j != 92) {
                switch (j) {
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
                        if (j < 32 || j > 126) {
                            sb.append('\\');
                            sb.append((char) (((j >>> 6) & 3) + 48));
                            sb.append((char) (((j >>> 3) & 7) + 48));
                            j = (j & 7) + 48;
                        }
                        sb.append((char) j);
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
