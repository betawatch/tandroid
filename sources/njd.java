// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class njd implements zr2, lge, du3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ njd(byte b) {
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
                                        if ((((i6 + op7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = hpf.a(bArr, i4, i);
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
                            i2 = hpf.a(bArr, i4, i);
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

    @Override // du3
    public final rd0 a(Context context, String str, cu3 cu3Var) {
        rd0 rd0Var = new rd0();
        rd0Var.a = cu3Var.b(context, str);
        int i = 1;
        int a = cu3Var.a(context, str, true);
        rd0Var.b = a;
        int i2 = rd0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                rd0Var.c = i;
                return rd0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        rd0Var.c = i;
        return rd0Var;
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        switch (this.a) {
            case 0:
                return new pi7();
            default:
                wj2 wj2Var = new wj2();
                sw swVar = new sw((byte) 15);
                ReferenceQueue referenceQueue = wj2Var.a;
                Set set = wj2Var.b;
                set.add(new jvd(wj2Var, referenceQueue, set, swVar));
                Thread thread = new Thread(new ttd(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return wj2Var;
        }
    }

    @Override // lge
    public final vie zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // lge
    public final boolean zzc(Class cls) {
        return false;
    }
}
