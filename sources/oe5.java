// default package

import android.os.Bundle;
import android.widget.Toast;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class oe5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oe5(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        byte b = this.a;
        em1 em1Var = null;
        byte b2 = 8;
        int i2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                nm.h3(new me5((Object) tLObject, obj3, obj2, obj, (byte) 1));
                break;
            case 1:
                dk5 dk5Var = (dk5) obj3;
                String str = (String) obj;
                ek5 ek5Var = dk5Var.r;
                if (Objects.equals(dk5Var.h, (String) obj2) && (tLObject instanceof wed)) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList<juc> arrayList2 = ((wed) tLObject).sets;
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        juc jucVar = arrayList2.get(i3);
                        i3++;
                        juc jucVar2 = jucVar;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = new TLRPC.TL_messages_stickerSet();
                        TLRPC.StickerSet stickerSet = jucVar2.set;
                        tL_messages_stickerSet.set = stickerSet;
                        tL_messages_stickerSet.documents = jucVar2.covers;
                        if (!ek5Var.R || stickerSet.emojis) {
                            arrayList.add(tL_messages_stickerSet);
                        }
                    }
                    String trim = str.toLowerCase(Locale.ROOT).trim();
                    ArrayList arrayList3 = new ArrayList();
                    i = ((e) ek5Var).currentAccount;
                    ArrayList u0 = zz6.e0(i).u0(ek5Var.m0());
                    int size2 = u0.size();
                    while (i2 < size2) {
                        Object obj4 = u0.get(i2);
                        i2++;
                        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj4;
                        String str2 = tL_messages_stickerSet2.set.short_name;
                        Locale locale = Locale.ROOT;
                        if (str2.toLowerCase(locale).contains(trim) || tL_messages_stickerSet2.set.title.toLowerCase(locale).contains(trim)) {
                            arrayList3.add(tL_messages_stickerSet2);
                        }
                    }
                    nm.h3(new me5((Object) dk5Var, (Object) arrayList, (Object) arrayList3, (Object) str, (byte) 4));
                    break;
                }
                break;
            case 2:
                String str3 = LaunchActivity.I1;
                nm.h3(new j35(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 13));
                break;
            case 3:
                String str4 = LaunchActivity.I1;
                nm.h3(new j35(obj3, obj2, (Object) tLObject, obj, (Object) tL_error, (byte) 11));
                break;
            case 4:
                String str5 = LaunchActivity.I1;
                nm.h3(new j35(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 14));
                break;
            case 5:
                nm.h3(new j35(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 15));
                break;
            case 6:
                nm.h3(new hz5((lk6) obj3, (ze[]) obj2, (TLRPC.TL_messageMediaVenue) obj, (byte) 24));
                break;
            case 7:
                nm.h3(new j35((axa) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 17));
                break;
            case 8:
                nm.h3(new j35((axa) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 18));
                break;
            case 9:
                nm.h3(new j35((axa) obj3, tLObject, (Bundle) obj2, tL_error, (TLMethod) obj, (byte) 19));
                break;
            case 10:
                nm.h3(new j35(obj3, (Object) tLObject, obj2, obj, (Object) tL_error, (byte) 21));
                break;
            case 11:
                ((ds6) obj3).e((bs6) obj2, (dee) obj, tLObject, tL_error);
                break;
            case 12:
                ((ds6) obj3).e((bs6) obj2, (fee) obj, tLObject, tL_error);
                break;
            case 13:
                ((AtomicReference) obj3).set(tLObject);
                ((AtomicReference) obj2).set(tL_error);
                ((CountDownLatch) obj).countDown();
                break;
            case 14:
                zz6 zz6Var = (zz6) obj3;
                a0e a0eVar = (a0e) obj;
                if (tL_error != null && rh4.r(tL_error.text) && obj2 != null) {
                    zz6Var.getFileRefController().u(new Object[]{a0eVar}, obj2);
                    break;
                } else {
                    nm.h3(new mz6(zz6Var, (byte) 6));
                    break;
                }
                break;
            case 15:
                zz6 zz6Var2 = (zz6) obj3;
                j5e j5eVar = (j5e) obj;
                if (tL_error != null && rh4.r(tL_error.text) && obj2 != null) {
                    zz6Var2.getFileRefController().u(new Object[]{j5eVar}, obj2);
                    break;
                }
                break;
            case 16:
                nm.h3(new f57(tL_error, (w61) obj3, (j81) obj2, (Runnable) obj, (byte) 5));
                break;
            case 17:
                je7 je7Var = (je7) obj3;
                String str6 = (String) obj2;
                mce mceVar = (mce) obj;
                je7Var.getClass();
                if (tLObject instanceof ztc) {
                    try {
                        em1Var = sbb.n0(new JSONObject(((ztc) tLObject).json.data), 1, false);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                } else if (tLObject instanceof buc) {
                    nm.h3(new y57(je7Var, (buc) tLObject, (byte) 5));
                }
                nm.h3(new j35((Object) je7Var, tL_error, (Object) em1Var, (Object) str6, (Object) mceVar, (byte) 22));
                break;
            case 18:
                ge7 ge7Var = (ge7) obj3;
                String str7 = (String) obj2;
                uy uyVar = (uy) obj;
                if (tLObject instanceof ztc) {
                    try {
                        em1Var = sbb.n0(new JSONObject(((ztc) tLObject).json.data), ge7Var.r.i, false);
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                } else if (tLObject instanceof buc) {
                    Toast.makeText(ge7Var.getContext(), ((buc) tLObject).error, 1).show();
                }
                nm.h3(new f57(ge7Var, em1Var, str7, uyVar, (byte) 6));
                break;
            case 19:
                mk7 mk7Var = (mk7) obj3;
                e eVar = (e) obj2;
                uyd uydVar = (uyd) obj;
                if (tL_error == null) {
                    if (tLObject instanceof efd) {
                        efd efdVar = (efd) tLObject;
                        mk7Var.d4(efdVar.updates, false);
                        nm.h3(new pg2(mk7Var, efdVar, b2));
                        break;
                    }
                } else {
                    nm.h3(new jg7(mk7Var, tL_error, eVar, uydVar, (byte) 2));
                    break;
                }
                break;
            case 20:
                mk7 mk7Var2 = (mk7) obj3;
                e eVar2 = (e) obj2;
                ysd ysdVar = (ysd) obj;
                if (tL_error == null) {
                    y1d y1dVar = (y1d) tLObject;
                    mk7Var2.d4(y1dVar, false);
                    nm.h3(new y57(mk7Var2, y1dVar, (byte) 21));
                    break;
                } else {
                    nm.h3(new jg7(mk7Var2, tL_error, eVar2, ysdVar, (byte) 1));
                    break;
                }
            case 21:
                mk7 mk7Var3 = (mk7) obj3;
                i5e i5eVar = (i5e) obj;
                if (tL_error != null && rh4.r(tL_error.text)) {
                    mk7Var3.getFileRefController().u(new Object[]{i5eVar}, obj2);
                    break;
                }
                break;
            case 22:
                nm.h3(new j35(obj3, tL_error, (Object) tLObject, obj2, obj, (byte) 25));
                break;
            case 23:
                mk7 mk7Var4 = (mk7) obj3;
                dxb dxbVar = (dxb) obj2;
                String str8 = (String) obj;
                if (mob.d(psb.b, tLObject) && dxbVar != null) {
                    nm.h3(new kh7(mk7Var4, dxbVar, str8, (byte) 4));
                    break;
                }
                break;
            case 24:
                mk7 mk7Var5 = (mk7) obj3;
                bxb bxbVar = (bxb) obj2;
                k2d k2dVar = (k2d) obj;
                if (tLObject != null) {
                    qcd qcdVar = (qcd) tLObject;
                    boolean T = qe2.T(bxbVar);
                    int i4 = qcdVar.pts;
                    int i5 = qcdVar.pts_count;
                    if (T) {
                        mk7Var5.a4(i4, i5, bxbVar.id);
                    } else {
                        mk7Var5.b4(i4, -1, i5);
                    }
                    mk7Var5.getMessagesStorage().k2(bxbVar != null ? -bxbVar.id : k2dVar.id, null, false, 0, 0, false, null);
                    break;
                }
                break;
            case 25:
                mk7 mk7Var6 = (mk7) obj3;
                lh7 lh7Var = (lh7) obj2;
                ac2 ac2Var = (ac2) obj;
                mk7Var6.getClass();
                if (tLObject == null) {
                    if (tL_error != null && !"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                        if (ac2Var != null) {
                            ac2Var.run();
                            break;
                        }
                    } else if (lh7Var != null) {
                        lh7Var.run();
                        break;
                    }
                } else {
                    mk7Var6.d4((y1d) tLObject, false);
                    nm.h3(new ei7(mk7Var6, (byte) 11));
                    if (lh7Var != null) {
                        lh7Var.run();
                        break;
                    }
                }
                break;
            case 26:
                nm.h3(new rm7((qt7) obj3, (ead) tLObject, (t5c) obj2, tL_error, (gwd) obj, (byte) 1));
                break;
            case 27:
                nm.h3(new f57((ov7) obj3, (ev) obj2, tLObject, (ic5) obj, (byte) 14));
                break;
            case 28:
                nm.h3(new rm7((ib8) obj3, tL_error, (Bundle) obj2, tLObject, (rrd) obj, (byte) 4));
                break;
            default:
                m mVar = (m) obj3;
                lv7 lv7Var = (lv7) obj2;
                TLMethod tLMethod = (TLMethod) obj;
                mVar.getClass();
                if (!(tLObject instanceof gjd)) {
                    nm.h3(new s28((Object) mVar, (Object) tL_error, (Object) tLMethod, (byte) 9));
                    break;
                } else {
                    nm.h3(new s28(mVar, (gjd) tLObject, lv7Var, b2));
                    break;
                }
        }
    }
}
