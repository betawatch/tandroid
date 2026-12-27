// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rdf implements dv2, qig, jz3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rdf(byte b) {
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
                                        if ((((i6 + q28.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = mrh.a(bArr, i4, i);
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
                            i2 = mrh.a(bArr, i4, i);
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

    @Override // jz3
    public final jf0 a(Context context, String str, iz3 iz3Var) {
        jf0 jf0Var = new jf0();
        jf0Var.a = iz3Var.b(context, str);
        int i = 1;
        int a = iz3Var.a(context, str, true);
        jf0Var.b = a;
        int i2 = jf0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                jf0Var.c = i;
                return jf0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        jf0Var.c = i;
        return jf0Var;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        switch (this.a) {
            case 1:
                return new pt7();
            default:
                wm2 wm2Var = new wm2();
                px pxVar = new px((byte) 15);
                ReferenceQueue referenceQueue = wm2Var.a;
                Set set = wm2Var.b;
                set.add(new rxf(wm2Var, referenceQueue, set, pxVar));
                Thread thread = new Thread(new y15((Object) referenceQueue, (Object) set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return wm2Var;
        }
    }

    @Override // qig
    public final alg zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // qig
    public final boolean zzc(Class cls) {
        return false;
    }
}
