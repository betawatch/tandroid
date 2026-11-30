// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class gt6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gt6(ot6 ot6Var, boolean z, int i, ArrayList arrayList) {
        this.b = ot6Var;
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
        oj7 oj7Var;
        oj7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                ot6 ot6Var = (ot6) obj;
                SharedPreferences.Editor edit = ce7.s1(ot6Var.currentAccount).Z3.edit();
                if (z3) {
                    ot6Var.k0 = false;
                    ot6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    ot6Var.h0[b2] = false;
                    ot6Var.i0[b2] = true;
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
                        ot6Var.j0 = arrayList;
                    } else {
                        ot6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        ot6Var.p1();
                    }
                    ot6Var.getNotificationCenter().k(87, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                ot6 ot6Var2 = (ot6) obj;
                if (z3) {
                    ot6Var2.j0 = arrayList;
                    ot6Var2.k0 = false;
                    c = 1;
                    ot6Var2.l0 = true;
                } else {
                    c = 1;
                    ot6Var2.g0[b2] = arrayList;
                    ot6Var2.h0[b2] = false;
                    ot6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    ot6Var2.p1();
                }
                ep7 notificationCenter = ot6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(87, objArr);
                ot6Var2.Y0(z3, false, false, b2);
                break;
            default:
                z28 z28Var = (z28) obj;
                byte b3 = z28Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    daa daaVar = (daa) arrayList.get(i2);
                    G = ho5.G(daaVar.c, daaVar.a, 2048.0f, 2048.0f, z4);
                    if (G != null && (T = ho5.T(G, 2048.0f, 2048.0f, 89, ep7.q5, ep7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) T.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        h28 h28Var = z28Var.C1;
                        h28Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(tc4.A(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String p = uv6.p(sb, tL_secureFile.id, ".jpg");
                        z28 z28Var2 = h28Var.d;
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
                        jm2 c1 = z28Var2.c1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) c1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        z0a z0aVar = new z0a((a1a) c1.f, tL_secureFile, p, (byte[]) c1.e, (byte[]) c1.b);
                        z0aVar.i = b2;
                        gl.d3(new oc4((Object) z28Var, (Object) z0aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = z28Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (oj7Var = MrzRecognizer.i(G)) == null) {
                                    try {
                                        oj7Var = MrzRecognizer.j(G);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (oj7Var == null) {
                                    try {
                                        gl.d3(new an7(z28Var, oj7Var, (byte) 24));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        yc4.g(th, z);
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
                kha.x();
                break;
        }
        return;
        oj7Var = (z2 || (i3 = MrzRecognizer.i(G)) == null) ? null : i3;
        if (oj7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gt6(ot6 ot6Var, boolean z, ArrayList arrayList, int i) {
        this.b = ot6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gt6(z28 z28Var, ArrayList arrayList, int i, boolean z) {
        this.b = z28Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
