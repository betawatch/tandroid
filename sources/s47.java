// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class s47 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s47(c57 c57Var, boolean z, int i, ArrayList arrayList) {
        this.b = c57Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0106, code lost:
    
        if (r2 != null) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x012d A[SYNTHETIC] */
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
        TLRPC.PhotoSize U;
        jv7 jv7Var;
        RandomAccessFile randomAccessFile;
        boolean z;
        boolean z2;
        jv7 i5;
        jv7 j;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                c57 c57Var = (c57) obj;
                SharedPreferences.Editor edit = wp7.w1(c57Var.currentAccount).e4.edit();
                if (z3) {
                    c57Var.n0 = false;
                    c57Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    c57Var.k0[b2] = false;
                    c57Var.l0[b2] = true;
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
                        c57Var.m0 = arrayList;
                    } else {
                        c57Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        c57Var.q1();
                    }
                    c57Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                c57 c57Var2 = (c57) obj;
                if (z3) {
                    c57Var2.m0 = arrayList;
                    c57Var2.n0 = false;
                    c = 1;
                    c57Var2.o0 = true;
                } else {
                    c = 1;
                    c57Var2.j0[b2] = arrayList;
                    c57Var2.k0[b2] = false;
                    c57Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    c57Var2.q1();
                }
                q28 notificationCenter = c57Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                c57Var2.Z0(z3, false, false, b2);
                break;
            default:
                rg8 rg8Var = (rg8) obj;
                byte b3 = rg8Var.W0;
                i = 4;
                min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    woa woaVar = (woa) arrayList.get(i2);
                    H = lz5.H(woaVar.c, woaVar.a, 2048.0f, 2048.0f, z4);
                    if (H == null || (U = lz5.U(H, 2048.0f, 2048.0f, 89, q28.q5, q28.q5)) == null) {
                        i3 = i;
                        i4 = min;
                    } else {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        i3 = i;
                        i4 = min;
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        yf8 yf8Var = rg8Var.F1;
                        yf8Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(gk4.B(i3));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String q = cz6.q(sb, tL_secureFile.id, ".jpg");
                        rg8 rg8Var2 = yf8Var.d;
                        byte[] bArr = new byte[(int) new File(q).length()];
                        jv7Var = null;
                        try {
                            randomAccessFile = new RandomAccessFile(q, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        iq2 l1 = rg8Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        nfa nfaVar = new nfa((ofa) l1.f, tL_secureFile, q, (byte[]) l1.e, (byte[]) l1.b);
                        nfaVar.i = b2;
                        an.h3(new bk4((Object) rg8Var, (Object) nfaVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = rg8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (j = MrzRecognizer.i(H)) == null) {
                                    try {
                                        j = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                jv7Var = j;
                                if (jv7Var == null) {
                                    try {
                                        an.h3(new n18(rg8Var, jv7Var, (byte) 20));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        lk4.g(th, z);
                                        i2++;
                                        z4 = false;
                                        i = i3;
                                        min = i4;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                z = true;
                            }
                        }
                    }
                    i2++;
                    z4 = false;
                    i = i3;
                    min = i4;
                }
                pwa.z();
                break;
        }
        return;
        if (!z2 && (i5 = MrzRecognizer.i(H)) != null) {
            jv7Var = i5;
        }
        if (jv7Var == null) {
        }
        i2++;
        z4 = false;
        i = i3;
        min = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s47(c57 c57Var, boolean z, ArrayList arrayList, int i) {
        this.b = c57Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ s47(rg8 rg8Var, ArrayList arrayList, int i, boolean z) {
        this.b = rg8Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
