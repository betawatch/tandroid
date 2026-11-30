// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class bjd implements cr2, yfe, et3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bjd(byte b) {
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
                                        if ((((i6 + ep7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = vof.a(bArr, i4, i);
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
                            i2 = vof.a(bArr, i4, i);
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

    @Override // et3
    public final rc0 a(Context context, String str, dt3 dt3Var) {
        rc0 rc0Var = new rc0();
        rc0Var.a = dt3Var.b(context, str);
        int i = 1;
        int a = dt3Var.a(context, str, true);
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

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        switch (this.a) {
            case 0:
                return new th7();
            default:
                xi2 xi2Var = new xi2();
                sv svVar = new sv((byte) 15);
                ReferenceQueue referenceQueue = xi2Var.a;
                Set set = xi2Var.b;
                set.add(new wud(xi2Var, referenceQueue, set, svVar));
                Thread thread = new Thread(new ftd(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return xi2Var;
        }
    }

    @Override // yfe
    public final iie zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // yfe
    public final boolean zzc(Class cls) {
        return false;
    }
}
