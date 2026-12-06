// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class qw6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qw6(yw6 yw6Var, boolean z, int i, ArrayList arrayList) {
        this.b = yw6Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0106, code lost:
    
        if (r8 == null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        int i;
        boolean z;
        Bitmap H;
        boolean z2;
        TLRPC.PhotoSize U;
        RandomAccessFile randomAccessFile;
        boolean z3;
        ym7 ym7Var;
        ym7 i2;
        byte b = this.a;
        boolean z4 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z5 = false;
        switch (b) {
            case 0:
                yw6 yw6Var = (yw6) obj;
                SharedPreferences.Editor edit = qh7.s1(yw6Var.currentAccount).b4.edit();
                if (z4) {
                    yw6Var.k0 = false;
                    yw6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    yw6Var.h0[b2] = false;
                    yw6Var.i0[b2] = true;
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
                        yw6Var.j0 = arrayList;
                    } else {
                        yw6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        yw6Var.p1();
                    }
                    yw6Var.getNotificationCenter().k(89, Boolean.valueOf(z4), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                yw6 yw6Var2 = (yw6) obj;
                if (z4) {
                    yw6Var2.j0 = arrayList;
                    yw6Var2.k0 = false;
                    c = 1;
                    yw6Var2.l0 = true;
                } else {
                    c = 1;
                    yw6Var2.g0[b2] = arrayList;
                    yw6Var2.h0[b2] = false;
                    yw6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    yw6Var2.p1();
                }
                yt7 notificationCenter = yw6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z4);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                yw6Var2.Y0(z4, false, false, b2);
                break;
            default:
                r78 r78Var = (r78) obj;
                byte b3 = r78Var.T0;
                byte b4 = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i = 0;
                z = false;
                while (i < min) {
                    uea ueaVar = (uea) arrayList.get(i);
                    H = rr5.H(ueaVar.c, ueaVar.a, 2048.0f, 2048.0f, z5);
                    if (H == null || (U = rr5.U(H, 2048.0f, 2048.0f, 89, yt7.q5, yt7.q5)) == null) {
                        z2 = z;
                    } else {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        z68 z68Var = r78Var.C1;
                        z68Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(df4.A(4));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = ez6.p(sb, tL_secureFile.id, ".jpg");
                        r78 r78Var2 = z68Var.d;
                        byte[] bArr = new byte[(int) new File(p).length()];
                        try {
                            randomAccessFile = new RandomAccessFile(p, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        vn2 d1 = r78Var2.d1(bArr);
                        z2 = z;
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) d1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        r5a r5aVar = new r5a((s5a) d1.f, tL_secureFile, p, (byte[]) d1.e, (byte[]) d1.b);
                        r5aVar.i = b2;
                        ul.e3(new ye4((Object) r78Var, (Object) r5aVar, (int) b2, (byte) 13));
                        if (z4 && !z2) {
                            try {
                                z3 = r78Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z3 || (ym7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        ym7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                z = z2;
                            }
                            if (ym7Var != null) {
                                try {
                                    ul.e3(new b58(r78Var, ym7Var, b4));
                                    z = true;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z = true;
                                    if4.g(th, true);
                                    i++;
                                    z5 = false;
                                }
                                i++;
                                z5 = false;
                            }
                        }
                    }
                    z = z2;
                    i++;
                    z5 = false;
                }
                fma.x();
                break;
        }
        return;
        ym7Var = (z3 || (i2 = MrzRecognizer.i(H)) == null) ? null : i2;
        if (ym7Var != null) {
        }
        z = z2;
        i++;
        z5 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qw6(yw6 yw6Var, boolean z, ArrayList arrayList, int i) {
        this.b = yw6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qw6(r78 r78Var, ArrayList arrayList, int i, boolean z) {
        this.b = r78Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
