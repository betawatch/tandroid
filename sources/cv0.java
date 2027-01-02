// default package

import android.app.Activity;
import android.os.SystemClock;
import android.util.LongSparseArray;
import java.io.File;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PrivacyControlActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class cv0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cv0(pj6 pj6Var, String str, String str2, String str3) {
        this.a = (byte) 7;
        this.b = pj6Var;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        xmd xmdVar = null;
        byte b2 = 1;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                pm.h3(new ib7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 6));
                break;
            case 1:
                sw0 sw0Var = (sw0) obj4;
                sw0Var.getClass();
                pm.h3(new h97((Object) sw0Var, (Object) tLObject, obj3, (String) obj2, (TLObject) bvbVar, obj, (byte) 4));
                break;
            case 2:
                lg1 lg1Var = (lg1) obj4;
                cvb cvbVar = (cvb) obj3;
                boolean[] zArr = (boolean[]) obj2;
                bf bfVar = (bf) obj;
                pg1 pg1Var = lg1Var.a.n;
                if (bvbVar == null) {
                    xmdVar = (xmd) tLObject;
                    for (int i = 0; i < xmdVar.users.size(); i++) {
                        w8d w8dVar = xmdVar.users.get(i);
                        if (pg1Var.E0 == null) {
                            pg1Var.E0 = new HashMap();
                        }
                        pg1Var.E0.put(Long.valueOf(w8dVar.id), w8dVar);
                    }
                }
                pm.h3(new ib7((Object) lg1Var, (Object) cvbVar, (Object) xmdVar, (Object) zArr, (Object) bfVar, (byte) 14));
                break;
            case 3:
                pm.h3(new po1((ba2) obj4, (bf[]) obj3, (jlb) obj2, (ue5) obj, (byte) 8));
                break;
            case 4:
                pm.h3(new ib7(obj4, (Object) bvbVar, obj3, obj2, obj, (byte) 23));
                break;
            case 5:
                pm.h3(new ib7(obj4, (Object) tLObject, obj3, obj2, obj, (byte) 29));
                break;
            case 6:
                pm.h3(new h97(obj4, obj3, (Object) tLObject, obj2, obj, (Object) bvbVar, (byte) 11));
                break;
            case 7:
                pj6 pj6Var = (pj6) obj4;
                pj6Var.getClass();
                pm.h3(new xy4((Object) pj6Var, bvbVar, obj2, obj, obj3, (byte) 16));
                break;
            case 8:
                pm.h3(new h97((o27) obj4, (String) obj2, bvbVar, tLObject, (rd7) obj3, (hg7) obj));
                break;
            case 9:
                rd7 rd7Var = (rd7) obj4;
                zue zueVar = (zue) obj3;
                obd obdVar = (obd) obj;
                String str = (String) obj2;
                mbd mbdVar = (mbd) tLObject;
                File e = h4g.e(zueVar.b);
                if (mbdVar != null) {
                    try {
                        sc4 fileLoader = rd7Var.getFileLoader();
                        dsb dsbVar = mbdVar.document;
                        fileLoader.getClass();
                        pm.E(e, sc4.M(dsbVar, null, true, true));
                    } catch (Exception unused) {
                    }
                }
                pm.h3(new h97((Object) rd7Var, (Object) mbdVar, (Object) obdVar, (Object) zueVar, (Object) e, (Object) str, (byte) 0));
                break;
            case 10:
                rd7 rd7Var2 = (rd7) obj4;
                jlb jlbVar = (jlb) obj3;
                w8d w8dVar2 = (w8d) obj2;
                jlb jlbVar2 = (jlb) obj;
                if (bvbVar == null) {
                    ald aldVar = (ald) tLObject;
                    int i2 = aldVar.offset;
                    if (i2 > 0) {
                        rd7Var2.j0(jlbVar, w8dVar2, jlbVar2, i2);
                    }
                    rd7Var2.a4(aldVar.pts, aldVar.pts_count, jlbVar.id);
                    break;
                }
                break;
            case 11:
                pm.h3(new h97(obj4, obj3, (Object) tLObject, (Object) bvbVar, obj, obj2, (byte) 26));
                break;
            case 12:
                pm.h3(new h97((i48) obj4, bvbVar, (String) obj2, (vz0) obj3, tLObject, (lyd) obj));
                break;
            case 13:
                pm.h3(new wf7((kn5) obj4, bvbVar, (xp7) obj3, (u38) obj2, (uzd) obj, (byte) 3));
                break;
            case 14:
                pm.h3(new wf7((f98) obj4, (l3b) obj3, bvbVar, (i0d) obj2, (h7b) obj, (byte) 7));
                break;
            case 15:
                pm.h3(new wf7((PrivacyControlActivity) obj4, bvbVar, (boolean[]) obj3, (iwb) obj2, (qyd) obj, (byte) 10));
                break;
            case 16:
                pm.h3(new h97(obj4, (Object) tLObject, obj3, (Object) bvbVar, obj, obj2, (byte) 28));
                break;
            case 17:
                jx9 jx9Var = (jx9) obj4;
                Activity activity = (Activity) obj3;
                bf bfVar2 = (bf) obj2;
                w8d w8dVar3 = (w8d) obj;
                if (bvbVar == null) {
                    fmd fmdVar = (fmd) tLObject;
                    if (tLObject instanceof gmd) {
                        byte[] bArr = fmdVar.p;
                        int i3 = fmdVar.g;
                        Pattern pattern = Utilities.a;
                        if (!ConnectionsManager.native_isGoodPrime(bArr, i3)) {
                            pm.h3(new fc7(activity, bfVar2, b2));
                            break;
                        } else {
                            hg7 messagesStorage = jx9Var.getMessagesStorage();
                            byte[] bArr2 = fmdVar.p;
                            messagesStorage.K();
                            messagesStorage.y = bArr2;
                            hg7 messagesStorage2 = jx9Var.getMessagesStorage();
                            int i4 = fmdVar.g;
                            messagesStorage2.K();
                            messagesStorage2.H = i4;
                            hg7 messagesStorage3 = jx9Var.getMessagesStorage();
                            int i5 = fmdVar.version;
                            messagesStorage3.K();
                            messagesStorage3.x = i5;
                            hg7 messagesStorage4 = jx9Var.getMessagesStorage();
                            hg7 messagesStorage5 = jx9Var.getMessagesStorage();
                            messagesStorage5.K();
                            int i6 = messagesStorage5.x;
                            hg7 messagesStorage6 = jx9Var.getMessagesStorage();
                            messagesStorage6.K();
                            int i7 = messagesStorage6.H;
                            hg7 messagesStorage7 = jx9Var.getMessagesStorage();
                            messagesStorage7.K();
                            messagesStorage4.a.b(new kq1((Object) messagesStorage4, i6, i7, (Object) messagesStorage7.y, (byte) 10));
                        }
                    }
                    byte[] bArr3 = new byte[256];
                    for (int i8 = 0; i8 < 256; i8++) {
                        bArr3[i8] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ fmdVar.random[i8]);
                    }
                    jx9Var.getMessagesStorage().K();
                    BigInteger valueOf = BigInteger.valueOf(r0.H);
                    BigInteger bigInteger = new BigInteger(1, bArr3);
                    hg7 messagesStorage8 = jx9Var.getMessagesStorage();
                    messagesStorage8.K();
                    byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, messagesStorage8.y)).toByteArray();
                    if (byteArray.length > 256) {
                        byte[] bArr4 = new byte[256];
                        System.arraycopy(byteArray, 1, bArr4, 0, 256);
                        byteArray = bArr4;
                    }
                    iee ieeVar = new iee();
                    ieeVar.g_a = byteArray;
                    ieeVar.user_id = jx9Var.getMessagesController().u1(w8dVar3);
                    ieeVar.random_id = Utilities.b.nextInt();
                    jx9Var.getConnectionsManager().sendRequest(ieeVar, new wo0((Object) jx9Var, (Object) activity, (Object) bfVar2, (Object) bArr3, (Object) w8dVar3, (byte) 14), 2);
                    break;
                } else {
                    jx9Var.f.clear();
                    pm.h3(new gx9(jx9Var, activity, bfVar2, null == true ? 1 : 0));
                    break;
                }
            case 18:
                u6a u6aVar = (u6a) obj4;
                n57 n57Var = (n57) obj3;
                String str2 = (String) obj2;
                Runnable runnable = (Runnable) obj;
                xj6 xj6Var = u6aVar.x;
                if (bvbVar == null) {
                    xj6Var.k(n57Var.I1(), 0L);
                    u6aVar.getMessagesController().d4((k8d) tLObject, false);
                    xj6Var.k(n57Var.I1(), Long.valueOf(SystemClock.elapsedRealtime()));
                }
                pm.h3(new qv8(u6aVar, str2, runnable, (byte) 26));
                break;
            case 19:
                pm.h3(new ct9((bta) obj4, tLObject, (mz4[]) obj3, (Long) obj2, (y9a) obj, bvbVar, (byte) 7));
                break;
            case 20:
                bta btaVar = (bta) obj4;
                btaVar.getClass();
                pm.h3(new ct9(btaVar, tLObject, (CharSequence) obj3, (kxc) obj2, (w0c) obj, bvbVar, (byte) 8));
                break;
            case 21:
                pm.h3(new jua((nva) obj4, (bf) obj3, tLObject, (i4c) obj2, (xjf) obj, (byte) 3));
                break;
            case 22:
                pm.h3(new ct9((nva) obj4, tLObject, (n57) obj3, (p0c) obj2, (ko1) obj, bvbVar, (byte) 9));
                break;
            case 23:
                dva dvaVar = (dva) obj4;
                dvaVar.getClass();
                pm.h3(new ct9(dvaVar, tLObject, (hxc) obj3, (eva) obj2, (xjf) obj, bvbVar, (byte) 13));
                break;
            case 24:
                sd8 sd8Var = (sd8) obj4;
                o9e o9eVar = (o9e) obj2;
                fja fjaVar = (fja) obj;
                if (bvbVar != null && ud4.r(bvbVar.text) && obj3 != null) {
                    ud4.n(sd8Var.a).u(new Object[]{o9eVar, fjaVar}, obj3);
                    break;
                } else {
                    fjaVar.run(tLObject, bvbVar);
                    break;
                }
            case 25:
                pm.h3(new jua((wq9) obj4, (mce) obj3, tLObject, (ArrayList) obj2, (LongSparseArray) obj, (byte) 6));
                break;
            default:
                s5b s5bVar = (s5b) obj4;
                i0d i0dVar = (i0d) obj3;
                o9e o9eVar2 = (o9e) obj2;
                xfa xfaVar = (xfa) obj;
                if (bvbVar != null && ud4.r(bvbVar.text) && i0dVar != null) {
                    ud4.n(s5bVar.a).u(new Object[]{o9eVar2, xfaVar}, i0dVar);
                    break;
                } else {
                    xfaVar.run(tLObject, bvbVar);
                    break;
                }
        }
    }

    public /* synthetic */ cv0(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public /* synthetic */ cv0(Object obj, Object obj2, Object obj3, String str, byte b) {
        this.a = b;
        this.b = obj;
        this.e = obj2;
        this.d = obj3;
        this.c = str;
    }

    public /* synthetic */ cv0(Object obj, String str, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.e = obj2;
        this.d = obj3;
    }
}
