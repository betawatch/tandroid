// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class frd implements et2, boe, uv3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ frd(byte b) {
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
                                        if ((((i6 + rv7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = ywf.a(bArr, i4, i);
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
                            i2 = ywf.a(bArr, i4, i);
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
                return new bn7();
            default:
                zk2 zk2Var = new zk2();
                pw pwVar = new pw((byte) 15);
                ReferenceQueue referenceQueue = zk2Var.a;
                Set set = zk2Var.b;
                set.add(new a3e(zk2Var, referenceQueue, set, pwVar));
                Thread thread = new Thread(new l1e(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return zk2Var;
        }
    }

    @Override // uv3
    public final ae0 a(Context context, String str, tv3 tv3Var) {
        ae0 ae0Var = new ae0();
        ae0Var.a = tv3Var.b(context, str);
        int i = 1;
        int a = tv3Var.a(context, str, true);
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

    @Override // boe
    public final lqe zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // boe
    public final boolean zzc(Class cls) {
        return false;
    }
}
