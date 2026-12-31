// default package

import java.io.File;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qf4 extends n26 implements hu4 {
    public static final qf4 c;
    public static final qf4 d;
    public static final qf4 e;
    public final /* synthetic */ byte b;

    static {
        int i = 1;
        c = new qf4(i, (byte) 0);
        d = new qf4(i, (byte) 1);
        e = new qf4(i, (byte) 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qf4(int i, byte b) {
        super(i);
        this.b = b;
    }

    @Override // hu4
    public final Object invoke(Object obj) {
        String valueOf;
        int i;
        switch (this.b) {
            case 0:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new rpa(absolutePath);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object value = entry.getValue();
                if (value instanceof byte[]) {
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "[");
                    int i2 = 0;
                    for (byte b : (byte[]) value) {
                        i2++;
                        if (i2 > 1) {
                            sb.append((CharSequence) ", ");
                        }
                        sb.append((CharSequence) String.valueOf((int) b));
                    }
                    sb.append((CharSequence) "]");
                    valueOf = sb.toString();
                } else {
                    valueOf = String.valueOf(entry.getValue());
                }
                return zo6.q(((hp8) entry.getKey()).a, " = ", valueOf, new StringBuilder("  "));
            default:
                ArrayList arrayList = ((zdg) obj).a;
                ArrayList arrayList2 = new ArrayList(bm2.c(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    vdg vdgVar = (vdg) obj2;
                    int i4 = vdgVar.c;
                    if (i4 == 0) {
                        i = 0;
                    } else if (i4 != 1) {
                        i = 2;
                        if (i4 != 2) {
                            i = 3;
                            if (i4 != 3) {
                                i = 4;
                                if (i4 != 4) {
                                    scg.f(vdgVar.c, "Unknown capability status: ");
                                    return null;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        i = 1;
                    }
                    arrayList2.add(new glf(vdgVar.a, i, vdgVar.b));
                }
                return arrayList2;
        }
    }
}
