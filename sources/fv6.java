// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class fv6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fv6(nv6 nv6Var, boolean z, int i, ArrayList arrayList) {
        this.b = nv6Var;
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
        rl7 rl7Var;
        rl7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                nv6 nv6Var = (nv6) obj;
                SharedPreferences.Editor edit = fg7.s1(nv6Var.currentAccount).Z3.edit();
                if (z3) {
                    nv6Var.k0 = false;
                    nv6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    nv6Var.h0[b2] = false;
                    nv6Var.i0[b2] = true;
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
                        nv6Var.j0 = arrayList;
                    } else {
                        nv6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        nv6Var.p1();
                    }
                    nv6Var.getNotificationCenter().k(87, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                nv6 nv6Var2 = (nv6) obj;
                if (z3) {
                    nv6Var2.j0 = arrayList;
                    nv6Var2.k0 = false;
                    c = 1;
                    nv6Var2.l0 = true;
                } else {
                    c = 1;
                    nv6Var2.g0[b2] = arrayList;
                    nv6Var2.h0[b2] = false;
                    nv6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    nv6Var2.p1();
                }
                or7 notificationCenter = nv6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(87, objArr);
                nv6Var2.Y0(z3, false, false, b2);
                break;
            default:
                l58 l58Var = (l58) obj;
                byte b3 = l58Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    nca ncaVar = (nca) arrayList.get(i2);
                    G = hq5.G(ncaVar.c, ncaVar.a, 2048.0f, 2048.0f, z4);
                    if (G != null && (T = hq5.T(G, 2048.0f, 2048.0f, 89, or7.q5, or7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) T.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        s48 s48Var = l58Var.C1;
                        s48Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(ud4.A(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String q = rw6.q(sb, tL_secureFile.id, ".jpg");
                        l58 l58Var2 = s48Var.d;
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
                        dn2 d1 = l58Var2.d1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) d1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        j3a j3aVar = new j3a((k3a) d1.f, tL_secureFile, q, (byte[]) d1.e, (byte[]) d1.b);
                        j3aVar.i = b2;
                        gl.d3(new pd4((Object) l58Var, (Object) j3aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = l58Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (rl7Var = MrzRecognizer.i(G)) == null) {
                                    try {
                                        rl7Var = MrzRecognizer.j(G);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (rl7Var == null) {
                                    try {
                                        gl.d3(new cp7(l58Var, rl7Var, (byte) 25));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        zd4.g(th, z);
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
                wja.x();
                break;
        }
        return;
        rl7Var = (z2 || (i3 = MrzRecognizer.i(G)) == null) ? null : i3;
        if (rl7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fv6(nv6 nv6Var, boolean z, ArrayList arrayList, int i) {
        this.b = nv6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fv6(l58 l58Var, ArrayList arrayList, int i, boolean z) {
        this.b = l58Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
