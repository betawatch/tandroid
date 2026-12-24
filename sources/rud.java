// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class rud implements ct2, nre, wv3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rud(byte b) {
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
                                        if ((((i6 + xw7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = k0g.a(bArr, i4, i);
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
                            i2 = k0g.a(bArr, i4, i);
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

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        switch (this.a) {
            case 0:
                return new go7();
            default:
                zk2 zk2Var = new zk2();
                pw pwVar = new pw((byte) 15);
                ReferenceQueue referenceQueue = zk2Var.a;
                Set set = zk2Var.b;
                set.add(new n6e(zk2Var, referenceQueue, set, pwVar));
                Thread thread = new Thread(new y4e(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return zk2Var;
        }
    }

    @Override // wv3
    public final ae0 a(Context context, String str, vv3 vv3Var) {
        ae0 ae0Var = new ae0();
        ae0Var.a = vv3Var.b(context, str);
        int i = 1;
        int a = vv3Var.a(context, str, true);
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

    @Override // nre
    public final xte zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // nre
    public final boolean zzc(Class cls) {
        return false;
    }
}
