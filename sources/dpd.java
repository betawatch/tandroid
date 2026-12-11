// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class dpd implements ss2, yle, ev3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ dpd(byte b) {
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
                                        if ((((i6 + ru7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = wuf.a(bArr, i4, i);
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
                            i2 = wuf.a(bArr, i4, i);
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

    @Override // ev3
    public final zd0 a(Context context, String str, dv3 dv3Var) {
        zd0 zd0Var = new zd0();
        zd0Var.a = dv3Var.b(context, str);
        int i = 1;
        int a = dv3Var.a(context, str, true);
        zd0Var.b = a;
        int i2 = zd0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                zd0Var.c = i;
                return zd0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        zd0Var.c = i;
        return zd0Var;
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 0:
                return new bm7();
            default:
                nk2 nk2Var = new nk2();
                ow owVar = new ow((byte) 15);
                ReferenceQueue referenceQueue = nk2Var.a;
                Set set = nk2Var.b;
                set.add(new y0e(nk2Var, referenceQueue, set, owVar));
                Thread thread = new Thread(new jzd(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return nk2Var;
        }
    }

    @Override // yle
    public final ioe zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // yle
    public final boolean zzc(Class cls) {
        return false;
    }
}
