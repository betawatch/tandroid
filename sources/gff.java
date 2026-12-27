// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class gff implements ev2, fkg, kz3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ gff(byte b) {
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
                                        if ((((i6 + e38.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = bth.a(bArr, i4, i);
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
                            i2 = bth.a(bArr, i4, i);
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

    @Override // kz3
    public final jf0 a(Context context, String str, jz3 jz3Var) {
        jf0 jf0Var = new jf0();
        jf0Var.a = jz3Var.b(context, str);
        int i = 1;
        int a = jz3Var.a(context, str, true);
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

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 1:
                return new du7();
            default:
                xm2 xm2Var = new xm2();
                px pxVar = new px((byte) 15);
                ReferenceQueue referenceQueue = xm2Var.a;
                Set set = xm2Var.b;
                set.add(new gzf(xm2Var, referenceQueue, set, pxVar));
                Thread thread = new Thread(new z15((Object) referenceQueue, (Object) set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return xm2Var;
        }
    }

    @Override // fkg
    public final pmg zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // fkg
    public final boolean zzc(Class cls) {
        return false;
    }
}
