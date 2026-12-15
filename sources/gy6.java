// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gy6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gy6(py6 py6Var, boolean z, int i, ArrayList arrayList) {
        this.b = py6Var;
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
        ro7 ro7Var;
        ro7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                py6 py6Var = (py6) obj;
                SharedPreferences.Editor edit = lj7.s1(py6Var.currentAccount).b4.edit();
                if (z3) {
                    py6Var.k0 = false;
                    py6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    py6Var.h0[b2] = false;
                    py6Var.i0[b2] = true;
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
                        py6Var.j0 = arrayList;
                    } else {
                        py6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        py6Var.p1();
                    }
                    py6Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                py6 py6Var2 = (py6) obj;
                if (z3) {
                    py6Var2.j0 = arrayList;
                    py6Var2.k0 = false;
                    c = 1;
                    py6Var2.l0 = true;
                } else {
                    c = 1;
                    py6Var2.g0[b2] = arrayList;
                    py6Var2.h0[b2] = false;
                    py6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    py6Var2.p1();
                }
                rv7 notificationCenter = py6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                py6Var2.Y0(z3, false, false, b2);
                break;
            default:
                r98 r98Var = (r98) obj;
                byte b3 = r98Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    pga pgaVar = (pga) arrayList.get(i2);
                    H = rt5.H(pgaVar.c, pgaVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (U = rt5.U(H, 2048.0f, 2048.0f, 89, rv7.q5, rv7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) U.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        x88 x88Var = r98Var.C1;
                        x88Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(wf4.A(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = d37.p(sb, tL_secureFile.id, ".jpg");
                        r98 r98Var2 = x88Var.d;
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
                        mo2 e1 = r98Var2.e1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) e1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        k7a k7aVar = new k7a((l7a) e1.f, tL_secureFile, p, (byte[]) e1.e, (byte[]) e1.b);
                        k7aVar.i = b2;
                        bm.f3(new rf4((Object) r98Var, (Object) k7aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = r98Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (ro7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        ro7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (ro7Var == null) {
                                    try {
                                        bm.f3(new g28(r98Var, ro7Var, (byte) 8));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        bg4.g(th, z);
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
                goa.x();
                break;
        }
        return;
        ro7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (ro7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gy6(py6 py6Var, boolean z, ArrayList arrayList, int i) {
        this.b = py6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gy6(r98 r98Var, ArrayList arrayList, int i, boolean z) {
        this.b = r98Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
