// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class hrd implements et2, doe, vv3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ hrd(byte b) {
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
                                        if ((((i6 + sv7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = axf.a(bArr, i4, i);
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
                            i2 = axf.a(bArr, i4, i);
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

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 0:
                return new cn7();
            default:
                zk2 zk2Var = new zk2();
                pw pwVar = new pw((byte) 15);
                ReferenceQueue referenceQueue = zk2Var.a;
                Set set = zk2Var.b;
                set.add(new c3e(zk2Var, referenceQueue, set, pwVar));
                Thread thread = new Thread(new n1e(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return zk2Var;
        }
    }

    @Override // vv3
    public final ae0 a(Context context, String str, uv3 uv3Var) {
        ae0 ae0Var = new ae0();
        ae0Var.a = uv3Var.b(context, str);
        int i = 1;
        int a = uv3Var.a(context, str, true);
        ae0Var.b = a;
        int i2 = ae0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                ae0Var.c = i;
                return ae0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        ae0Var.c = i;
        return ae0Var;
    }

    @Override // doe
    public final nqe zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // doe
    public final boolean zzc(Class cls) {
        return false;
    }
}
