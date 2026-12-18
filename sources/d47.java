// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class d47 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d47(l47 l47Var, boolean z, int i, ArrayList arrayList) {
        this.b = l47Var;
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
        pu7 pu7Var;
        RandomAccessFile randomAccessFile;
        boolean z;
        boolean z2;
        pu7 i5;
        pu7 j;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                l47 l47Var = (l47) obj;
                SharedPreferences.Editor edit = ep7.s1(l47Var.currentAccount).e4.edit();
                if (z3) {
                    l47Var.n0 = false;
                    l47Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    l47Var.k0[b2] = false;
                    l47Var.l0[b2] = true;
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
                        l47Var.m0 = arrayList;
                    } else {
                        l47Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        l47Var.p1();
                    }
                    l47Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                l47 l47Var2 = (l47) obj;
                if (z3) {
                    l47Var2.m0 = arrayList;
                    l47Var2.n0 = false;
                    c = 1;
                    l47Var2.o0 = true;
                } else {
                    c = 1;
                    l47Var2.j0[b2] = arrayList;
                    l47Var2.k0[b2] = false;
                    l47Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    l47Var2.p1();
                }
                v18 notificationCenter = l47Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                l47Var2.Y0(z3, false, false, b2);
                break;
            default:
                lg8 lg8Var = (lg8) obj;
                byte b3 = lg8Var.W0;
                i = 4;
                min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    moa moaVar = (moa) arrayList.get(i2);
                    H = py5.H(moaVar.c, moaVar.a, 2048.0f, 2048.0f, z4);
                    if (H == null || (U = py5.U(H, 2048.0f, 2048.0f, 89, v18.q5, v18.q5)) == null) {
                        i3 = i;
                        i4 = min;
                    } else {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        i3 = i;
                        i4 = min;
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        qf8 qf8Var = lg8Var.F1;
                        qf8Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(kj4.A(i3));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = ny6.p(sb, tL_secureFile.id, ".jpg");
                        lg8 lg8Var2 = qf8Var.d;
                        byte[] bArr = new byte[(int) new File(p).length()];
                        pu7Var = null;
                        try {
                            randomAccessFile = new RandomAccessFile(p, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        pp2 l1 = lg8Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        dfa dfaVar = new dfa((efa) l1.f, tL_secureFile, p, (byte[]) l1.e, (byte[]) l1.b);
                        dfaVar.i = b2;
                        cm.f3(new fj4((Object) lg8Var, (Object) dfaVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = lg8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (j = MrzRecognizer.i(H)) == null) {
                                    try {
                                        j = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                pu7Var = j;
                                if (pu7Var == null) {
                                    try {
                                        cm.f3(new j18(lg8Var, pu7Var, (byte) 20));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        pj4.g(th, z);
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
                hwa.x();
                break;
        }
        return;
        if (!z2 && (i5 = MrzRecognizer.i(H)) != null) {
            pu7Var = i5;
        }
        if (pu7Var == null) {
        }
        i2++;
        z4 = false;
        i = i3;
        min = i4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d47(l47 l47Var, boolean z, ArrayList arrayList, int i) {
        this.b = l47Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ d47(lg8 lg8Var, ArrayList arrayList, int i, boolean z) {
        this.b = lg8Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
