// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class n57 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n57(x57 x57Var, boolean z, int i, ArrayList arrayList) {
        this.b = x57Var;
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
        bw7 bw7Var;
        bw7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                x57 x57Var = (x57) obj;
                SharedPreferences.Editor edit = pq7.v1(x57Var.currentAccount).e4.edit();
                if (z3) {
                    x57Var.n0 = false;
                    x57Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    x57Var.k0[b2] = false;
                    x57Var.l0[b2] = true;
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
                        x57Var.m0 = arrayList;
                    } else {
                        x57Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        x57Var.q1();
                    }
                    x57Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                x57 x57Var2 = (x57) obj;
                if (z3) {
                    x57Var2.m0 = arrayList;
                    x57Var2.n0 = false;
                    c = 1;
                    x57Var2.o0 = true;
                } else {
                    c = 1;
                    x57Var2.j0[b2] = arrayList;
                    x57Var2.k0[b2] = false;
                    x57Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    x57Var2.q1();
                }
                j38 notificationCenter = x57Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                x57Var2.Z0(z3, false, false, b2);
                break;
            default:
                wh8 wh8Var = (wh8) obj;
                byte b3 = wh8Var.W0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    dqa dqaVar = (dqa) arrayList.get(i2);
                    H = wz5.H(dqaVar.c, dqaVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (U = wz5.U(H, 2048.0f, 2048.0f, 89, j38.q5, j38.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        dh8 dh8Var = wh8Var.F1;
                        dh8Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(ok4.B(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = yz6.p(sb, tL_secureFile.id, ".jpg");
                        wh8 wh8Var2 = dh8Var.d;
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
                        rq2 l1 = wh8Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        tga tgaVar = new tga((uga) l1.f, tL_secureFile, p, (byte[]) l1.e, (byte[]) l1.b);
                        tgaVar.i = b2;
                        cn.g3(new jk4((Object) wh8Var, (Object) tgaVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = wh8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (bw7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        bw7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (bw7Var == null) {
                                    try {
                                        cn.g3(new d28(wh8Var, bw7Var, (byte) 23));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        tk4.g(th, z);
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
                yxa.z();
                break;
        }
        return;
        bw7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (bw7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n57(x57 x57Var, boolean z, ArrayList arrayList, int i) {
        this.b = x57Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ n57(wh8 wh8Var, ArrayList arrayList, int i, boolean z) {
        this.b = wh8Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
