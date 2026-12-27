// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class g57 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g57(q57 q57Var, boolean z, int i, ArrayList arrayList) {
        this.b = q57Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0100, code lost:
    
        if (r2 == null) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0127 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        int i;
        int i2;
        Bitmap H;
        TLRPC.PhotoSize U;
        RandomAccessFile randomAccessFile;
        boolean z;
        boolean z2;
        xv7 xv7Var;
        xv7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                q57 q57Var = (q57) obj;
                SharedPreferences.Editor edit = kq7.w1(q57Var.currentAccount).e4.edit();
                if (z3) {
                    q57Var.n0 = false;
                    q57Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    q57Var.k0[b2] = false;
                    q57Var.l0[b2] = true;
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
                    if (z3) {
                        q57Var.m0 = arrayList;
                    } else {
                        q57Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        q57Var.q1();
                    }
                    q57Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                q57 q57Var2 = (q57) obj;
                if (z3) {
                    q57Var2.m0 = arrayList;
                    q57Var2.n0 = false;
                    c = 1;
                    q57Var2.o0 = true;
                } else {
                    c = 1;
                    q57Var2.j0[b2] = arrayList;
                    q57Var2.k0[b2] = false;
                    q57Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    q57Var2.q1();
                }
                e38 notificationCenter = q57Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                q57Var2.Z0(z3, false, false, b2);
                break;
            default:
                rh8 rh8Var = (rh8) obj;
                byte b3 = rh8Var.W0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    vpa vpaVar = (vpa) arrayList.get(i2);
                    H = nz5.H(vpaVar.c, vpaVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (U = nz5.U(H, 2048.0f, 2048.0f, 89, e38.q5, e38.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        yg8 yg8Var = rh8Var.F1;
                        yg8Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(hk4.B(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String q = qz6.q(sb, tL_secureFile.id, ".jpg");
                        rh8 rh8Var2 = yg8Var.d;
                        byte[] bArr = new byte[(int) new File(q).length()];
                        try {
                            randomAccessFile = new RandomAccessFile(q, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        jq2 l1 = rh8Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        mga mgaVar = new mga((nga) l1.f, tL_secureFile, q, (byte[]) l1.e, (byte[]) l1.b);
                        mgaVar.i = b2;
                        an.h3(new ck4((Object) rh8Var, (Object) mgaVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = rh8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (xv7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        xv7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (xv7Var == null) {
                                    try {
                                        an.h3(new y18(rh8Var, xv7Var, (byte) 23));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        mk4.g(th, z);
                                        i2++;
                                        i = 4;
                                        z4 = false;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z = true;
                            }
                        }
                    }
                    i2++;
                    i = 4;
                    z4 = false;
                }
                pxa.z();
                break;
        }
        return;
        xv7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (xv7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g57(q57 q57Var, boolean z, ArrayList arrayList, int i) {
        this.b = q57Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ g57(rh8 rh8Var, ArrayList arrayList, int i, boolean z) {
        this.b = rh8Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
