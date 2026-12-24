// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jz6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jz6(uz6 uz6Var, boolean z, int i, ArrayList arrayList) {
        this.b = uz6Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0100, code lost:
    
        if (r8 == null) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125 A[SYNTHETIC] */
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
        wp7 wp7Var;
        wp7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                uz6 uz6Var = (uz6) obj;
                SharedPreferences.Editor edit = pk7.u1(uz6Var.currentAccount).b4.edit();
                if (z3) {
                    uz6Var.k0 = false;
                    uz6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    uz6Var.h0[b2] = false;
                    uz6Var.i0[b2] = true;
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
                        uz6Var.j0 = arrayList;
                    } else {
                        uz6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        uz6Var.q1();
                    }
                    uz6Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                uz6 uz6Var2 = (uz6) obj;
                if (z3) {
                    uz6Var2.j0 = arrayList;
                    uz6Var2.k0 = false;
                    c = 1;
                    uz6Var2.l0 = true;
                } else {
                    c = 1;
                    uz6Var2.g0[b2] = arrayList;
                    uz6Var2.h0[b2] = false;
                    uz6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    uz6Var2.q1();
                }
                xw7 notificationCenter = uz6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                uz6Var2.Z0(z3, false, false, b2);
                break;
            default:
                jb8 jb8Var = (jb8) obj;
                byte b3 = jb8Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    oia oiaVar = (oia) arrayList.get(i2);
                    H = fu5.H(oiaVar.c, oiaVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (U = fu5.U(H, 2048.0f, 2048.0f, 89, xw7.q5, xw7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        qa8 qa8Var = jb8Var.C1;
                        qa8Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(uf4.B(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = j47.p(sb, tL_secureFile.id, ".jpg");
                        jb8 jb8Var2 = qa8Var.d;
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
                        ko2 e1 = jb8Var2.e1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) e1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        i9a i9aVar = new i9a((j9a) e1.f, tL_secureFile, p, (byte[]) e1.e, (byte[]) e1.b);
                        i9aVar.i = b2;
                        byte b4 = 13;
                        bm.g3(new pf4(jb8Var, i9aVar, b2, b4));
                        if (z3 && !z5) {
                            try {
                                z2 = jb8Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (wp7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        wp7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (wp7Var == null) {
                                    try {
                                        bm.g3(new b08(jb8Var, wp7Var, b4));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        zf4.g(th, z);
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
                hqa.z();
                break;
        }
        return;
        wp7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (wp7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jz6(uz6 uz6Var, boolean z, ArrayList arrayList, int i) {
        this.b = uz6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jz6(jb8 jb8Var, ArrayList arrayList, int i, boolean z) {
        this.b = jb8Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
