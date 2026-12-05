// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class kw6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kw6(sw6 sw6Var, boolean z, int i, ArrayList arrayList) {
        this.b = sw6Var;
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
        sm7 sm7Var;
        RandomAccessFile randomAccessFile;
        boolean z2;
        boolean z3;
        sm7 i5;
        sm7 j;
        byte b = this.a;
        boolean z4 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z5 = false;
        switch (b) {
            case 0:
                sw6 sw6Var = (sw6) obj;
                SharedPreferences.Editor edit = kh7.s1(sw6Var.currentAccount).b4.edit();
                if (z4) {
                    sw6Var.k0 = false;
                    sw6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    sw6Var.h0[b2] = false;
                    sw6Var.i0[b2] = true;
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
                        sw6Var.j0 = arrayList;
                    } else {
                        sw6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        sw6Var.p1();
                    }
                    sw6Var.getNotificationCenter().k(89, Boolean.valueOf(z4), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                sw6 sw6Var2 = (sw6) obj;
                if (z4) {
                    sw6Var2.j0 = arrayList;
                    sw6Var2.k0 = false;
                    c = 1;
                    sw6Var2.l0 = true;
                } else {
                    c = 1;
                    sw6Var2.g0[b2] = arrayList;
                    sw6Var2.h0[b2] = false;
                    sw6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    sw6Var2.p1();
                }
                rt7 notificationCenter = sw6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z4);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                sw6Var2.Y0(z4, false, false, b2);
                break;
            default:
                k78 k78Var = (k78) obj;
                byte b3 = k78Var.T0;
                i = 4;
                min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z6 = false;
                while (i2 < min) {
                    jea jeaVar = (jea) arrayList.get(i2);
                    H = kr5.H(jeaVar.c, jeaVar.a, 2048.0f, 2048.0f, z5);
                    if (H == null || (U = kr5.U(H, 2048.0f, 2048.0f, 89, rt7.q5, rt7.q5)) == null) {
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
                        s68 s68Var = k78Var.C1;
                        s68Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(ze4.A(i3));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String q = wx6.q(sb, tL_secureFile.id, ".jpg");
                        k78 k78Var2 = s68Var.d;
                        byte[] bArr = new byte[(int) new File(q).length()];
                        sm7Var = null;
                        try {
                            randomAccessFile = new RandomAccessFile(q, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        rn2 d1 = k78Var2.d1(bArr);
                        z = z4;
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) d1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        h5a h5aVar = new h5a((i5a) d1.f, tL_secureFile, q, (byte[]) d1.e, (byte[]) d1.b);
                        h5aVar.i = b2;
                        pl.e3(new ue4((Object) k78Var, (Object) h5aVar, (int) b2, (byte) 13));
                        if (z && !z6) {
                            try {
                                z3 = k78Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z3 || (j = MrzRecognizer.i(H)) == null) {
                                    try {
                                        j = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                sm7Var = j;
                                if (sm7Var == null) {
                                    try {
                                        pl.e3(new s38(k78Var, sm7Var, (byte) 5));
                                        z6 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z2 = true;
                                        z6 = true;
                                        ef4.g(th, z2);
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
                tla.x();
                break;
        }
        return;
        if (!z3 && (i5 = MrzRecognizer.i(H)) != null) {
            sm7Var = i5;
        }
        if (sm7Var == null) {
        }
        i2++;
        i = i3;
        min = i4;
        z4 = z;
        z5 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kw6(sw6 sw6Var, boolean z, ArrayList arrayList, int i) {
        this.b = sw6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kw6(k78 k78Var, ArrayList arrayList, int i, boolean z) {
        this.b = k78Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
