// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class q5g implements ps2, nah, jw3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ q5g(byte b) {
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
                                        if ((((i6 + yv7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = iji.a(bArr, i4, i);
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
                            i2 = iji.a(bArr, i4, i);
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

    @Override // jw3
    public final qe0 a(Context context, String str, iw3 iw3Var) {
        qe0 qe0Var = new qe0();
        qe0Var.a = iw3Var.b(context, str);
        int i = 1;
        int a = iw3Var.a(context, str, true);
        qe0Var.b = a;
        int i2 = qe0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                qe0Var.c = i;
                return qe0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        qe0Var.c = i;
        return qe0Var;
    }

    @Override // ps2
    public final Object r0(un2 un2Var) {
        switch (this.a) {
            case 1:
                return new an7();
            default:
                jk2 jk2Var = new jk2();
                bx bxVar = new bx((byte) 15);
                ReferenceQueue referenceQueue = jk2Var.a;
                Set set = jk2Var.b;
                set.add(new npg(jk2Var, referenceQueue, set, bxVar));
                Thread thread = new Thread(new zx4((Object) referenceQueue, (Object) set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return jk2Var;
        }
    }

    @Override // nah
    public final wch zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // nah
    public final boolean zzc(Class cls) {
        return false;
    }
}
