// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class bdf {
    public static String a(pod podVar) {
        String str;
        StringBuilder sb = new StringBuilder(podVar.size());
        for (int i = 0; i < podVar.size(); i++) {
            int j = podVar.j(i);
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
