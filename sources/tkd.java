// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tkd implements dr2, rhe, it3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ tkd(byte b) {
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
                                        if ((((i6 + lq7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = nqf.a(bArr, i4, i);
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
                            i2 = nqf.a(bArr, i4, i);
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

    @Override // it3
    public final rc0 a(Context context, String str, ht3 ht3Var) {
        rc0 rc0Var = new rc0();
        rc0Var.a = ht3Var.b(context, str);
        int i = 1;
        int a = ht3Var.a(context, str, true);
        rc0Var.b = a;
        int i2 = rc0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                rc0Var.c = i;
                return rc0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        rc0Var.c = i;
        return rc0Var;
    }

    @Override // dr2
    public final Object b0(km2 km2Var) {
        switch (this.a) {
            case 0:
                return new wi7();
            default:
                yi2 yi2Var = new yi2();
                sv svVar = new sv((byte) 15);
                ReferenceQueue referenceQueue = yi2Var.a;
                Set set = yi2Var.b;
                set.add(new pwd(yi2Var, referenceQueue, set, svVar));
                Thread thread = new Thread(new avd(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return yi2Var;
        }
    }

    @Override // rhe
    public final bke zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // rhe
    public final boolean zzc(Class cls) {
        return false;
    }
}
