// default package

import android.content.Context;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class rod implements os2, nle, cv3 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rod(byte b) {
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
                                        if ((((i6 + yt7.w1) + (i2 << 28)) >> 30) == 0) {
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
                                i2 = luf.a(bArr, i4, i);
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
                            i2 = luf.a(bArr, i4, i);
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

    @Override // cv3
    public final ud0 a(Context context, String str, bv3 bv3Var) {
        ud0 ud0Var = new ud0();
        ud0Var.a = bv3Var.b(context, str);
        int i = 1;
        int a = bv3Var.a(context, str, true);
        ud0Var.b = a;
        int i2 = ud0Var.a;
        if (i2 == 0) {
            i2 = 0;
            if (a == 0) {
                i = 0;
                ud0Var.c = i;
                return ud0Var;
            }
        }
        if (a < i2) {
            i = -1;
        }
        ud0Var.c = i;
        return ud0Var;
    }

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        switch (this.a) {
            case 0:
                return new il7();
            default:
                jk2 jk2Var = new jk2();
                kw kwVar = new kw((byte) 15);
                ReferenceQueue referenceQueue = jk2Var.a;
                Set set = jk2Var.b;
                set.add(new m0e(jk2Var, referenceQueue, set, kwVar));
                Thread thread = new Thread(new xyd(referenceQueue, set, (byte) 16), "MlKitCleaner");
                thread.setDaemon(true);
                thread.start();
                return jk2Var;
        }
    }

    @Override // nle
    public final xne zzb(Class cls) {
        throw new IllegalStateException("This should never be called.");
    }

    @Override // nle
    public final boolean zzc(Class cls) {
        return false;
    }
}
