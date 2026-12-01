// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class gv6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gv6(ov6 ov6Var, boolean z, int i, ArrayList arrayList) {
        this.b = ov6Var;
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
                ov6 ov6Var = (ov6) obj;
                SharedPreferences.Editor edit = fg7.s1(ov6Var.currentAccount).Z3.edit();
                if (z3) {
                    ov6Var.k0 = false;
                    ov6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    ov6Var.h0[b2] = false;
                    ov6Var.i0[b2] = true;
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
                        ov6Var.j0 = arrayList;
                    } else {
                        ov6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        ov6Var.p1();
                    }
                    ov6Var.getNotificationCenter().k(87, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                ov6 ov6Var2 = (ov6) obj;
                if (z3) {
                    ov6Var2.j0 = arrayList;
                    ov6Var2.k0 = false;
                    c = 1;
                    ov6Var2.l0 = true;
                } else {
                    c = 1;
                    ov6Var2.g0[b2] = arrayList;
                    ov6Var2.h0[b2] = false;
                    ov6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    ov6Var2.p1();
                }
                nr7 notificationCenter = ov6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(87, objArr);
                ov6Var2.Y0(z3, false, false, b2);
                break;
            default:
                j58 j58Var = (j58) obj;
                byte b3 = j58Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    mca mcaVar = (mca) arrayList.get(i2);
                    G = iq5.G(mcaVar.c, mcaVar.a, 2048.0f, 2048.0f, z4);
                    if (G != null && (T = iq5.T(G, 2048.0f, 2048.0f, 89, nr7.q5, nr7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) T.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        r48 r48Var = j58Var.C1;
                        r48Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(vd4.A(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String q = sw6.q(sb, tL_secureFile.id, ".jpg");
                        j58 j58Var2 = r48Var.d;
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
                        dn2 c1 = j58Var2.c1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) c1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        i3a i3aVar = new i3a((j3a) c1.f, tL_secureFile, q, (byte[]) c1.e, (byte[]) c1.b);
                        i3aVar.i = b2;
                        gl.d3(new qd4((Object) j58Var, (Object) i3aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = j58Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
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
                                        gl.d3(new cp7(j58Var, rl7Var, (byte) 24));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        ae4.g(th, z);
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
                vja.x();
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
    public /* synthetic */ gv6(ov6 ov6Var, boolean z, ArrayList arrayList, int i) {
        this.b = ov6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gv6(j58 j58Var, ArrayList arrayList, int i, boolean z) {
        this.b = j58Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
