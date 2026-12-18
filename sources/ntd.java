// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ntd implements ju2, lye, iy3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ntd(byte b) {
        this.a = b;
    }

    public static boolean b(int i, byte[] bArr) {
        int i2;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                break;
            }
            if (bArr[i3] >= 0) {
                i3++;
            } else {
                while (i3 < i) {
                    int i4 = i3 + 1;
                    i2 = bArr[i3];
                    if (i2 < 0) {
                        if (i2 >= -32) {
                            if (i2 >= -16) {
                                if (i4 < i - 2) {
                                    int i5 = i3 + 2;
                                    int i6 = bArr[i4];
                                    if (i6 <= -65) {
                                        if ((((i6 + v18.w1) + (i2 << 28)) >> 30) == 0) {
                                            int i7 = i3 + 3;
                                            if (bArr[i5] <= 65471) {
                                                i3 += 4;
                                                if (bArr[i7] > 65471) {
                                                }
                                            }
                                        }
                                    }
                                    i2 = -1;
                                    break;
                                }
                                i2 = i7g.a(bArr, i4, i);
                                break;
                            }
                            if (i4 < i - 1) {
                                int i8 = i3 + 2;
                                char c = bArr[i4];
                                if (c <= 65471 && ((i2 != -32 || c >= 65440) && (i2 != -19 || c < 65440))) {
                                    i3 += 3;
                                    if (bArr[i8] > 65471) {
                                    }
                                }
                                i2 = -1;
                                break;
                            }
                            i2 = i7g.a(bArr, i4, i);
                            break;
                        }
                        if (i4 < i) {
                            if (i2 >= -62) {
                                i3 += 2;
                                if (bArr[i4] > 65471) {
                                }
                            }
                            i2 = -1;
                            break;
                        }
                        break;
                    }
                    i3 = i4;
                }
            }
        }
        i2 = 0;
        return i2 == 0;
    }

    @Override // iy3
    public final le0 a(Context context, String str, hy3 hy3Var) {
        le0 le0Var = new le0();
        le0Var.a = hy3Var.b(context, str);
        int i = 1;
        int a = hy3Var.a(context, str, true);
        le0Var.b = a;
        int i2 = le0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                le0Var.c = i;
                return le0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        le0Var.c = i;
        return le0Var;
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        switch (this.a) {
            case 1:
                return new vs7();
            default:
                cm2 cm2Var = new cm2();
                rw rwVar = new rw((byte) 15);
                ReferenceQueue referenceQueue = cm2Var.a;
                Set set = cm2Var.b;
                set.add(new jde(cm2Var, referenceQueue, set, rwVar));
                Thread thread = new Thread(new a15((Object) referenceQueue, (Object) set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return cm2Var;
        }
    }

    @Override // lye
    public final v0f zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // lye
    public final boolean zzc(Class cls) {
        return false;
    }
}
