// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class njf implements eq2, olh, kt3 {
    public static njf b;
    public final /* synthetic */ byte a;

    public /* synthetic */ njf(byte b2) {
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
                                        if ((((i6 + jq7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = gui.a(bArr, i4, i);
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
                            i2 = gui.a(bArr, i4, i);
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

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        switch (this.a) {
            case 2:
                return new kh7();
            default:
                ci2 ci2Var = new ci2();
                yw ywVar = new yw((byte) 15);
                ReferenceQueue referenceQueue = ci2Var.a;
                Set set = ci2Var.b;
                set.add(new o0h(ci2Var, referenceQueue, set, ywVar));
                Thread thread = new Thread(new qt4((Object) referenceQueue, (Object) set, (byte) 19), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return ci2Var;
        }
    }

    @Override // kt3
    public final ke0 b(Context context, String str, jt3 jt3Var) {
        ke0 ke0Var = new ke0();
        ke0Var.a = jt3Var.b(context, str);
        int i = 1;
        int a = jt3Var.a(context, str, true);
        ke0Var.b = a;
        int i2 = ke0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                ke0Var.c = i;
                return ke0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        ke0Var.c = i;
        return ke0Var;
    }

    @Override // olh
    public final xnh zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // olh
    public final boolean zzc(Class cls) {
        return false;
    }
}
