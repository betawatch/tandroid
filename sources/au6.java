// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class au6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ au6(iu6 iu6Var, boolean z, int i, ArrayList arrayList) {
        this.b = iu6Var;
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
        Bitmap G;
        TLRPC.PhotoSize T;
        RandomAccessFile randomAccessFile;
        boolean z;
        boolean z2;
        jk7 jk7Var;
        jk7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                iu6 iu6Var = (iu6) obj;
                SharedPreferences.Editor edit = ye7.t1(iu6Var.currentAccount).Z3.edit();
                if (z3) {
                    iu6Var.k0 = false;
                    iu6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    iu6Var.h0[b2] = false;
                    iu6Var.i0[b2] = true;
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
                        iu6Var.j0 = arrayList;
                    } else {
                        iu6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        iu6Var.p1();
                    }
                    iu6Var.getNotificationCenter().k(87, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                iu6 iu6Var2 = (iu6) obj;
                if (z3) {
                    iu6Var2.j0 = arrayList;
                    iu6Var2.k0 = false;
                    c = 1;
                    iu6Var2.l0 = true;
                } else {
                    c = 1;
                    iu6Var2.g0[b2] = arrayList;
                    iu6Var2.h0[b2] = false;
                    iu6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    iu6Var2.p1();
                }
                op7 notificationCenter = iu6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(87, objArr);
                iu6Var2.Y0(z3, false, false, b2);
                break;
            default:
                j38 j38Var = (j38) obj;
                byte b3 = j38Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    iaa iaaVar = (iaa) arrayList.get(i2);
                    G = dp5.G(iaaVar.c, iaaVar.a, 2048.0f, 2048.0f, z4);
                    if (G != null && (T = dp5.T(G, 2048.0f, 2048.0f, 89, op7.q5, op7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) T.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        r28 r28Var = j38Var.C1;
                        r28Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(ad4.z(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = ow6.p(sb, tL_secureFile.id, ".jpg");
                        j38 j38Var2 = r28Var.d;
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
                        hn2 d1 = j38Var2.d1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) d1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        h1a h1aVar = new h1a((i1a) d1.f, tL_secureFile, p, (byte[]) d1.e, (byte[]) d1.b);
                        h1aVar.i = b2;
                        hm.c3(new vc4((Object) j38Var, (Object) h1aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = j38Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (jk7Var = MrzRecognizer.i(G)) == null) {
                                    try {
                                        jk7Var = MrzRecognizer.j(G);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (jk7Var == null) {
                                    try {
                                        hm.c3(new vn7(j38Var, jk7Var, (byte) 21));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        fd4.g(th, z);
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
                rha.x();
                break;
        }
        return;
        jk7Var = (z2 || (i3 = MrzRecognizer.i(G)) == null) ? null : i3;
        if (jk7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ au6(iu6 iu6Var, boolean z, ArrayList arrayList, int i) {
        this.b = iu6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ au6(j38 j38Var, ArrayList arrayList, int i, boolean z) {
        this.b = j38Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
