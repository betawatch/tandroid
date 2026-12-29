// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class k9g implements qs2, heh, kw3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ k9g(byte b) {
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
                                        if ((((i6 + ex7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = cni.a(bArr, i4, i);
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
                            i2 = cni.a(bArr, i4, i);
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

    @Override // kw3
    public final qe0 a(Context context, String str, jw3 jw3Var) {
        qe0 qe0Var = new qe0();
        qe0Var.a = jw3Var.b(context, str);
        int i = 1;
        int a = jw3Var.a(context, str, true);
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

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        switch (this.a) {
            case 1:
                return new fo7();
            default:
                kk2 kk2Var = new kk2();
                bx bxVar = new bx((byte) 15);
                ReferenceQueue referenceQueue = kk2Var.a;
                Set set = kk2Var.b;
                set.add(new htg(kk2Var, referenceQueue, set, bxVar));
                Thread thread = new Thread(new ay4((Object) referenceQueue, (Object) set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return kk2Var;
        }
    }

    @Override // heh
    public final qgh zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // heh
    public final boolean zzc(Class cls) {
        return false;
    }
}
