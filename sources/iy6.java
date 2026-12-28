// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class iy6 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iy6(sy6 sy6Var, boolean z, int i, ArrayList arrayList) {
        this.b = sy6Var;
        this.c = z;
        this.e = i;
        this.d = arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x010d, code lost:
    
        if (r2 != null) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0134 A[SYNTHETIC] */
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
        to7 to7Var;
        RandomAccessFile randomAccessFile;
        boolean z;
        boolean z2;
        to7 i5;
        to7 j;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                sy6 sy6Var = (sy6) obj;
                SharedPreferences.Editor edit = gj7.w1(sy6Var.currentAccount).e4.edit();
                if (z3) {
                    sy6Var.n0 = false;
                    sy6Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    sy6Var.k0[b2] = false;
                    sy6Var.l0[b2] = true;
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
                        sy6Var.m0 = arrayList;
                    } else {
                        sy6Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        sy6Var.q1();
                    }
                    sy6Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                sy6 sy6Var2 = (sy6) obj;
                if (z3) {
                    sy6Var2.m0 = arrayList;
                    sy6Var2.n0 = false;
                    c = 1;
                    sy6Var2.o0 = true;
                } else {
                    c = 1;
                    sy6Var2.j0[b2] = arrayList;
                    sy6Var2.k0[b2] = false;
                    sy6Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    sy6Var2.q1();
                }
                yv7 notificationCenter = sy6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                sy6Var2.Z0(z3, false, false, b2);
                break;
            default:
                u98 u98Var = (u98) obj;
                byte b3 = u98Var.W0;
                i = 4;
                min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    ufa ufaVar = (ufa) arrayList.get(i2);
                    H = xt5.H(ufaVar.c, ufaVar.a, 2048.0f, 2048.0f, z4);
                    if (H == null || (U = xt5.U(H, 2048.0f, 2048.0f, 89, yv7.q5, yv7.q5)) == null) {
                        i3 = i;
                        i4 = min;
                    } else {
                        rmc rmcVar = new rmc();
                        i3 = i;
                        i4 = min;
                        rmcVar.dc_id = (int) U.location.volume_id;
                        rmcVar.id = r0.local_id;
                        rmcVar.date = (int) (System.currentTimeMillis() / 1000);
                        l01 l01Var = u98Var.F1;
                        l01Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(og4.B(i3));
                        sb.append("/");
                        sb.append(rmcVar.dc_id);
                        sb.append("_");
                        String r = ss6.r(sb, rmcVar.id, ".jpg");
                        u98 u98Var2 = (u98) l01Var.e;
                        byte[] bArr = new byte[(int) new File(r).length()];
                        to7Var = null;
                        try {
                            randomAccessFile = new RandomAccessFile(r, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        un2 l1 = u98Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        r6a r6aVar = new r6a((s6a) l1.f, rmcVar, r, (byte[]) l1.e, (byte[]) l1.b);
                        r6aVar.i = b2;
                        nm.h3(new kg4((Object) u98Var, (Object) r6aVar, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = u98Var.J.type == rnc.c;
                                if (!z2 || (j = MrzRecognizer.i(H)) == null) {
                                    try {
                                        j = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                to7Var = j;
                                if (to7Var == null) {
                                    try {
                                        nm.h3(new wu7(u98Var, to7Var, (byte) 20));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        tg4.g(th, z);
                                        i2++;
                                        i = i3;
                                        min = i4;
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
                    i = i3;
                    min = i4;
                    z4 = false;
                }
                fna.z();
                break;
        }
        return;
        if (!z2 && (i5 = MrzRecognizer.i(H)) != null) {
            to7Var = i5;
        }
        if (to7Var == null) {
        }
        i2++;
        i = i3;
        min = i4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iy6(sy6 sy6Var, boolean z, ArrayList arrayList, int i) {
        this.b = sy6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ iy6(u98 u98Var, ArrayList arrayList, int i, boolean z) {
        this.b = u98Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
