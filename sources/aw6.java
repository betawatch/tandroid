// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class aw6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ aw6(iw6 iw6Var, boolean z, int i, ArrayList arrayList) {
        this.b = iw6Var;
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
        hm7 hm7Var;
        hm7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                iw6 iw6Var = (iw6) obj;
                SharedPreferences.Editor edit = ah7.s1(iw6Var.currentAccount).b4.edit();
                if (z3) {
                    iw6Var.k0 = false;
                    iw6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    iw6Var.h0[b2] = false;
                    iw6Var.i0[b2] = true;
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
                        iw6Var.j0 = arrayList;
                    } else {
                        iw6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        iw6Var.p1();
                    }
                    iw6Var.getNotificationCenter().k(87, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                iw6 iw6Var2 = (iw6) obj;
                if (z3) {
                    iw6Var2.j0 = arrayList;
                    iw6Var2.k0 = false;
                    c = 1;
                    iw6Var2.l0 = true;
                } else {
                    c = 1;
                    iw6Var2.g0[b2] = arrayList;
                    iw6Var2.h0[b2] = false;
                    iw6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    iw6Var2.p1();
                }
                es7 notificationCenter = iw6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(87, objArr);
                iw6Var2.Y0(z3, false, false, b2);
                break;
            default:
                b68 b68Var = (b68) obj;
                byte b3 = b68Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    cda cdaVar = (cda) arrayList.get(i2);
                    H = dr5.H(cdaVar.c, cdaVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (U = dr5.U(H, 2048.0f, 2048.0f, 89, es7.q5, es7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        i58 i58Var = b68Var.C1;
                        i58Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(qe4.A(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = x07.p(sb, tL_secureFile.id, ".jpg");
                        b68 b68Var2 = i58Var.d;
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
                        sn2 d1 = b68Var2.d1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) d1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        z3a z3aVar = new z3a((a4a) d1.f, tL_secureFile, p, (byte[]) d1.e, (byte[]) d1.b);
                        z3aVar.i = b2;
                        pl.e3(new le4((Object) b68Var, (Object) z3aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = b68Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (hm7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        hm7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (hm7Var == null) {
                                    try {
                                        pl.e3(new sp7(b68Var, hm7Var, (byte) 25));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        ve4.g(th, z);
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
                mka.x();
                break;
        }
        return;
        hm7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (hm7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ aw6(iw6 iw6Var, boolean z, ArrayList arrayList, int i) {
        this.b = iw6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ aw6(b68 b68Var, ArrayList arrayList, int i, boolean z) {
        this.b = b68Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
