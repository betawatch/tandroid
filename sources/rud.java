// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rud implements kv2, qze, oz3 {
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
                                        if ((((i6 + v28.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = l8g.a(bArr, i4, i);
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
                            i2 = l8g.a(bArr, i4, i);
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

    @Override // oz3
    public final lf0 a(Context context, String str, nz3 nz3Var) {
        lf0 lf0Var = new lf0();
        lf0Var.a = nz3Var.b(context, str);
        int i = 1;
        int a = nz3Var.a(context, str, true);
        lf0Var.b = a;
        int i2 = lf0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                lf0Var.c = i;
                return lf0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        lf0Var.c = i;
        return lf0Var;
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        switch (this.a) {
            case 1:
                return new tt7();
            default:
                dn2 dn2Var = new dn2();
                rx rxVar = new rx((byte) 15);
                ReferenceQueue referenceQueue = dn2Var.a;
                Set set = dn2Var.b;
                set.add(new ree(dn2Var, referenceQueue, set, rxVar));
                Thread thread = new Thread(new d25((Object) referenceQueue, (Object) set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return dn2Var;
        }
    }

    @Override // qze
    public final a2f zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // qze
    public final boolean zzc(Class cls) {
        return false;
    }
}
