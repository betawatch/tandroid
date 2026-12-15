// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class dy6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dy6(my6 my6Var, boolean z, int i, ArrayList arrayList) {
        this.b = my6Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x010a, code lost:
    
        if (r2 != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x011c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0130 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        int i;
        int min;
        int i2;
        Bitmap H;
        int i3;
        int i4;
        boolean z;
        TLRPC.PhotoSize U;
        oo7 oo7Var;
        RandomAccessFile randomAccessFile;
        boolean z2;
        boolean z3;
        oo7 i5;
        oo7 j;
        byte b = this.a;
        boolean z4 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z5 = false;
        switch (b) {
            case 0:
                my6 my6Var = (my6) obj;
                SharedPreferences.Editor edit = ij7.s1(my6Var.currentAccount).b4.edit();
                if (z4) {
                    my6Var.k0 = false;
                    my6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    my6Var.h0[b2] = false;
                    my6Var.i0[b2] = true;
                    if (b2 == 0) {
                        edit.putLong("lastStickersLoadTime", System.currentTimeMillis()).apply();
                    } else if (b2 == 1) {
                        edit.putLong("lastStickersLoadTimeMask", System.currentTimeMillis()).apply();
                    } else if (b2 == 3) {
                        edit.putLong("lastStickersLoadTimeGreet", System.currentTimeMillis()).apply();
                    } else if (b2 == 5) {
                        edit.putLong("lastStickersLoadTimeEmojiPacks", System.currentTimeMillis()).apply();
                    } else if (b2 == 7) {
                        edit.putLong("lastStickersLoadTimePremiumStickers", System.currentTimeMillis()).apply();
                    } else {
                        edit.putLong("lastStickersLoadTimeFavs", System.currentTimeMillis()).apply();
                    }
                }
                if (arrayList != null) {
                    if (z4) {
                        my6Var.j0 = arrayList;
                    } else {
                        my6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        my6Var.p1();
                    }
                    my6Var.getNotificationCenter().k(89, Boolean.valueOf(z4), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                my6 my6Var2 = (my6) obj;
                if (z4) {
                    my6Var2.j0 = arrayList;
                    my6Var2.k0 = false;
                    c = 1;
                    my6Var2.l0 = true;
                } else {
                    c = 1;
                    my6Var2.g0[b2] = arrayList;
                    my6Var2.h0[b2] = false;
                    my6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    my6Var2.p1();
                }
                ov7 notificationCenter = my6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z4);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                my6Var2.Y0(z4, false, false, b2);
                break;
            default:
                o98 o98Var = (o98) obj;
                byte b3 = o98Var.T0;
                i = 4;
                min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z6 = false;
                while (i2 < min) {
                    mga mgaVar = (mga) arrayList.get(i2);
                    H = pt5.H(mgaVar.c, mgaVar.a, 2048.0f, 2048.0f, z5);
                    if (H == null || (U = pt5.U(H, 2048.0f, 2048.0f, 89, ov7.q5, ov7.q5)) == null) {
                        i3 = i;
                        i4 = min;
                        z = z4;
                    } else {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        i3 = i;
                        i4 = min;
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        u88 u88Var = o98Var.C1;
                        u88Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(uf4.A(i3));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = a37.p(sb, tL_secureFile.id, ".jpg");
                        o98 o98Var2 = u88Var.d;
                        byte[] bArr = new byte[(int) new File(p).length()];
                        oo7Var = null;
                        try {
                            randomAccessFile = new RandomAccessFile(p, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        mo2 e1 = o98Var2.e1(bArr);
                        z = z4;
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) e1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        h7a h7aVar = new h7a((i7a) e1.f, tL_secureFile, p, (byte[]) e1.e, (byte[]) e1.b);
                        h7aVar.i = b2;
                        bm.f3(new pf4((Object) o98Var, (Object) h7aVar, (int) b2, (byte) 13));
                        if (z && !z6) {
                            try {
                                z3 = o98Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z3 || (j = MrzRecognizer.i(H)) == null) {
                                    try {
                                        j = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                oo7Var = j;
                                if (oo7Var == null) {
                                    try {
                                        bm.f3(new p48(o98Var, oo7Var, (byte) 7));
                                        z6 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z2 = true;
                                        z6 = true;
                                        zf4.g(th, z2);
                                        i2++;
                                        i = i3;
                                        min = i4;
                                        z4 = z;
                                        z5 = false;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z2 = true;
                            }
                        }
                    }
                    i2++;
                    i = i3;
                    min = i4;
                    z4 = z;
                    z5 = false;
                }
                doa.x();
                break;
        }
        return;
        if (!z3 && (i5 = MrzRecognizer.i(H)) != null) {
            oo7Var = i5;
        }
        if (oo7Var == null) {
        }
        i2++;
        i = i3;
        min = i4;
        z4 = z;
        z5 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dy6(my6 my6Var, boolean z, ArrayList arrayList, int i) {
        this.b = my6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ dy6(o98 o98Var, ArrayList arrayList, int i, boolean z) {
        this.b = o98Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
