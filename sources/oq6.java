// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import org.telegram.messenger.MrzRecognizer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class oq6 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ byte e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oq6(ut6 ut6Var, boolean z, int i, ArrayList arrayList) {
        this.b = ut6Var;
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
        qnc V;
        RandomAccessFile randomAccessFile;
        boolean z;
        boolean z2;
        dj7 dj7Var;
        dj7 i3;
        byte b = this.a;
        boolean z3 = this.c;
        byte b2 = this.e;
        ArrayList arrayList = this.d;
        Object obj = this.b;
        boolean z4 = false;
        switch (b) {
            case 0:
                ut6 ut6Var = (ut6) obj;
                SharedPreferences.Editor edit = rd7.w1(ut6Var.currentAccount).e4.edit();
                if (z3) {
                    ut6Var.n0 = false;
                    ut6Var.o0 = true;
                    edit.putLong("lastGifLoadTime", System.currentTimeMillis()).apply();
                } else {
                    ut6Var.k0[b2] = false;
                    ut6Var.l0[b2] = true;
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
                        ut6Var.m0 = arrayList;
                    } else {
                        ut6Var.j0[b2] = arrayList;
                    }
                    if (b2 == 3) {
                        ut6Var.q1();
                    }
                    ut6Var.getNotificationCenter().k(89, Boolean.valueOf(z3), Integer.valueOf(b2));
                    break;
                }
                break;
            case 1:
                ut6 ut6Var2 = (ut6) obj;
                if (z3) {
                    ut6Var2.m0 = arrayList;
                    ut6Var2.n0 = false;
                    c = 1;
                    ut6Var2.o0 = true;
                } else {
                    c = 1;
                    ut6Var2.j0[b2] = arrayList;
                    ut6Var2.k0[b2] = false;
                    ut6Var2.l0[b2] = true;
                }
                if (b2 == 3) {
                    ut6Var2.q1();
                }
                jq7 notificationCenter = ut6Var2.getNotificationCenter();
                Boolean valueOf = Boolean.valueOf(z3);
                Integer valueOf2 = Integer.valueOf(b2);
                Object[] objArr = new Object[2];
                objArr[0] = valueOf;
                objArr[c] = valueOf2;
                notificationCenter.k(89, objArr);
                ut6Var2.Z0(z3, false, false, b2);
                break;
            default:
                i48 i48Var = (i48) obj;
                byte b3 = i48Var.W0;
                i = 4;
                int min = Math.min((b3 == 0 || b3 == 4) ? 20 : 1, arrayList.size());
                i2 = 0;
                boolean z5 = false;
                while (i2 < min) {
                    t6a t6aVar = (t6a) arrayList.get(i2);
                    H = uo5.H(t6aVar.c, t6aVar.a, 2048.0f, 2048.0f, z4);
                    if (H != null && (V = uo5.V(H, 2048.0f, 2048.0f, 89, jq7.q5, jq7.q5)) != null) {
                        ktc ktcVar = new ktc();
                        ktcVar.dc_id = (int) V.location.volume_id;
                        ktcVar.id = r0.local_id;
                        ktcVar.date = (int) (System.currentTimeMillis() / 1000);
                        vz0 vz0Var = i48Var.F1;
                        vz0Var.getClass();
                        StringBuilder sb = new StringBuilder();
                        sb.append(sc4.B(i));
                        sb.append("/");
                        sb.append(ktcVar.dc_id);
                        sb.append("_");
                        String s = tm6.s(sb, ktcVar.id, ".jpg");
                        i48 i48Var2 = (i48) vz0Var.e;
                        byte[] bArr = new byte[(int) new File(s).length()];
                        try {
                            randomAccessFile = new RandomAccessFile(s, "rws");
                            try {
                                randomAccessFile.readFully(bArr);
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            randomAccessFile = null;
                        }
                        ll2 l1 = i48Var2.l1(bArr);
                        try {
                            randomAccessFile.seek(0L);
                            randomAccessFile.write((byte[]) l1.d);
                            randomAccessFile.close();
                        } catch (Exception unused3) {
                        }
                        cy9 cy9Var = new cy9((dy9) l1.f, ktcVar, s, (byte[]) l1.e, (byte[]) l1.b);
                        cy9Var.i = b2;
                        pm.h3(new oc4((Object) i48Var, (Object) cy9Var, (int) b2, (byte) 13));
                        if (z3 && !z5) {
                            try {
                                z2 = i48Var.J.type == kuc.c;
                                if (!z2 || (dj7Var = MrzRecognizer.i(H)) == null) {
                                    try {
                                        dj7Var = MrzRecognizer.j(H);
                                        break;
                                    } catch (Exception unused4) {
                                        break;
                                    }
                                }
                                if (dj7Var == null) {
                                    try {
                                        pm.h3(new qo7(i48Var, dj7Var, (byte) 25));
                                        z5 = true;
                                    } catch (Throwable th) {
                                        th = th;
                                        z = true;
                                        z5 = true;
                                        xc4.g(th, z);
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
                yda.z();
                break;
        }
        return;
        dj7Var = (z2 || (i3 = MrzRecognizer.i(H)) == null) ? null : i3;
        if (dj7Var == null) {
        }
        i2++;
        i = 4;
        z4 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oq6(ut6 ut6Var, boolean z, ArrayList arrayList, int i) {
        this.b = ut6Var;
        this.c = z;
        this.d = arrayList;
        this.e = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ oq6(i48 i48Var, ArrayList arrayList, int i, boolean z) {
        this.b = i48Var;
        this.d = arrayList;
        this.e = i;
        this.c = z;
    }
}
