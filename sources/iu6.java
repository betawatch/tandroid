// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class iu6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iu6(qu6 qu6Var, boolean z, int i, ArrayList arrayList) {
        this.b = qu6Var;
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
        qk7 qk7Var;
        qk7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                qu6 qu6Var = (qu6) obj;
                SharedPreferences.Editor edit = ef7.s1(qu6Var.currentAccount).Z3.edit();
                if (z3) {
                    qu6Var.k0 = false;
                    qu6Var.l0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    qu6Var.h0[b2] = false;
                    qu6Var.i0[b2] = true;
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
                        qu6Var.j0 = arrayList;
                    } else {
                        qu6Var.g0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        qu6Var.p1();
                    }
                    qu6Var.getNotificationCenter().k(87, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                qu6 qu6Var2 = (qu6) obj;
                if (z3) {
                    qu6Var2.j0 = arrayList;
                    qu6Var2.k0 = false;
                    c = 1;
                    qu6Var2.l0 = true;
                } else {
                    c = 1;
                    qu6Var2.g0[b2] = arrayList;
                    qu6Var2.h0[b2] = false;
                    qu6Var2.i0[b2] = true;
                }
                if (b2 == 3) {
                    qu6Var2.p1();
                }
                lq7 notificationCenter = qu6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(87, objArr);
                qu6Var2.Y0(z3, false, false, b2);
                break;
            default:
                g48 g48Var = (g48) obj;
                byte b3 = g48Var.T0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    jba jbaVar = (jba) arrayList.get(i2);
                    G = lp5.G(jbaVar.c, jbaVar.a, 2048.0f, 2048.0f, z4);
                    if (G != null && (T = lp5.T(G, 2048.0f, 2048.0f, 89, lq7.q5, lq7.q5)) != null) {
                        TLRPC.TL_secureFile tL_secureFile = new TLRPC.TL_secureFile();
                        tL_secureFile.dc_id = (int) T.location.volume_id;
                        tL_secureFile.id = r0.local_id;
                        tL_secureFile.date = (int) (System.currentTimeMillis() / 1000);
                        o38 o38Var = g48Var.C1;
                        o38Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(zc4.A(i));
                        sb.append("/");
                        sb.append(tL_secureFile.dc_id);
                        sb.append("_");
                        String q = uv6.q(sb, tL_secureFile.id, ".jpg");
                        g48 g48Var2 = o38Var.d;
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
                        km2 c1 = g48Var2.c1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) c1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        g2a g2aVar = new g2a((h2a) c1.f, tL_secureFile, q, (byte[]) c1.e, (byte[]) c1.b);
                        g2aVar.i = b2;
                        hl.d3(new uc4((Object) g48Var, (Object) g2aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = g48Var.G.type instanceof TLRPC.TL_secureValueTypeDriverLicense;
                                if (!z2 || (qk7Var = MrzRecognizer.i(G)) == null) {
                                    try {
                                        qk7Var = MrzRecognizer.j(G);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (qk7Var == null) {
                                    try {
                                        hl.d3(new co7(g48Var, qk7Var, (byte) 25));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        ed4.g(th, z);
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
                qia.x();
                break;
        }
        return;
        qk7Var = (z2 || (i3 = MrzRecognizer.i(G)) == null) ? null : i3;
        if (qk7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iu6(qu6 qu6Var, boolean z, ArrayList arrayList, int i) {
        this.b = qu6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iu6(g48 g48Var, ArrayList arrayList, int i, boolean z) {
        this.b = g48Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
