// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ojf implements ar2, vlh, uu3 {
    public static ojf b;
    public final /* synthetic */ byte a;

    public /* synthetic */ ojf(byte b2) {
        this.a = b2;
    }

    public static boolean a(int i, byte[] bArr) {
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
                                        if ((((i6 + ws7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = nui.a(bArr, i4, i);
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
                            i2 = nui.a(bArr, i4, i);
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

    @Override // uu3
    public final le0 b(Context context, String str, tu3 tu3Var) {
        le0 le0Var = new le0();
        le0Var.a = tu3Var.b(context, str);
        int i = 1;
        int a = tu3Var.a(context, str, true);
        le0Var.b = a;
        int i2 = le0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                le0Var.c = i;
                return le0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        le0Var.c = i;
        return le0Var;
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        switch (this.a) {
            case 2:
                return new zj7();
            default:
                yi2 yi2Var = new yi2();
                yw ywVar = new yw((byte) 15);
                ReferenceQueue referenceQueue = yi2Var.a;
                Set set = yi2Var.b;
                set.add(new v0h(yi2Var, referenceQueue, set, ywVar));
                Thread thread = new Thread(new kv4((Object) referenceQueue, (Object) set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return yi2Var;
        }
    }

    @Override // vlh
    public final eoh zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // vlh
    public final boolean zzc(Class cls) {
        return false;
    }
}
