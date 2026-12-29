// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class pz6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pz6(zz6 zz6Var, boolean z, int i, ArrayList arrayList) {
        this.b = zz6Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0107, code lost:
    
        if (r2 == null) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012e A[SYNTHETIC] */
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
        yp7 yp7Var;
        yp7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                zz6 zz6Var = (zz6) obj;
                SharedPreferences.Editor edit = mk7.w1(zz6Var.currentAccount).e4.edit();
                if (z3) {
                    zz6Var.n0 = false;
                    zz6Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    zz6Var.k0[b2] = false;
                    zz6Var.l0[b2] = true;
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
                        zz6Var.m0 = arrayList;
                    } else {
                        zz6Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        zz6Var.q1();
                    }
                    zz6Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                zz6 zz6Var2 = (zz6) obj;
                if (z3) {
                    zz6Var2.m0 = arrayList;
                    zz6Var2.n0 = false;
                    c = 1;
                    zz6Var2.o0 = true;
                } else {
                    c = 1;
                    zz6Var2.j0[b2] = arrayList;
                    zz6Var2.k0[b2] = false;
                    zz6Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    zz6Var2.q1();
                }
                ex7 notificationCenter = zz6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                zz6Var2.Z0(z3, false, false, b2);
                break;
            default:
                mb8 mb8Var = (mb8) obj;
                byte b3 = mb8Var.W0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    nha nhaVar = (nha) arrayList.get(i2);
                    H = zt5.H(nhaVar.c, nhaVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (U = zt5.U(H, 2048.0f, 2048.0f, 89, ex7.q5, ex7.q5)) != null) {
                        jpc jpcVar = new jpc();
                        jpcVar.dc_id = (int) U.location.volume_id;
                        jpcVar.id = r0.local_id;
                        jpcVar.date = (int) (System.currentTimeMillis() / 1000);
                        l01 l01Var = mb8Var.F1;
                        l01Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(pg4.B(i));
                        sb.append("/");
                        sb.append(jpcVar.dc_id);
                        sb.append("_");
                        String r = zt6.r(sb, jpcVar.id, ".jpg");
                        mb8 mb8Var2 = (mb8) l01Var.e;
                        byte[] bArr = new byte[(int) new File(r).length()];
                        try {
                            randomAccessFile = new RandomAccessFile(r, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        vn2 l1 = mb8Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        n8a n8aVar = new n8a((o8a) l1.f, jpcVar, r, (byte[]) l1.e, (byte[]) l1.b);
                        n8aVar.i = b2;
                        nm.h3(new lg4((Object) mb8Var, (Object) n8aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = mb8Var.J.type == jqc.c;
                                if (!z2 || (yp7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        yp7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (yp7Var == null) {
                                    try {
                                        nm.h3(new lv7(mb8Var, yp7Var, (byte) 25));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        ug4.g(th, z);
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
                apa.z();
                break;
        }
        return;
        yp7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (yp7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pz6(zz6 zz6Var, boolean z, ArrayList arrayList, int i) {
        this.b = zz6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pz6(mb8 mb8Var, ArrayList arrayList, int i, boolean z) {
        this.b = mb8Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
