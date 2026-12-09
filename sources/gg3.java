// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.SparseIntArray;
import android.view.View;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gg3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 3;
        switch (this.a) {
            case 0:
                Callable callable = (Callable) this.b;
                ng3 ng3Var = (ng3) ((xu9) this.c).b;
                try {
                    ng3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    ng3Var.l(e);
                    return;
                }
            case 1:
                ((bm3) this.b).e4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 2:
                bm3 bm3Var = (bm3) this.b;
                vy0[] vy0VarArr = (vy0[]) this.c;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                }
                bm.g3(new bj3(bm3Var, (byte) 27), 300L);
                break;
            case 3:
                bm3 bm3Var2 = (bm3) this.b;
                bm3Var2.getMessagesController().c((ArrayList) this.c, (bm3Var2.Y2 == 0 && bm3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 4:
                kk3 kk3Var = (kk3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                bm3 bm3Var3 = kk3Var.a;
                bm3Var3.J2 = null;
                vma vmaVar = bm3Var3.I2;
                if (vmaVar != null && vmaVar.h) {
                    vmaVar.e(charSequence, false);
                    break;
                }
                break;
            case 5:
                yk3 yk3Var = (yk3) this.b;
                e[] eVarArr = (e[]) this.c;
                yk3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 6:
                sl3 sl3Var = (sl3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                bm3 bm3Var4 = sl3Var.b;
                boolean z = bm3Var4.I4(bm3Var4.f0[0]) && !bm3Var4.U1;
                bm3Var4.U4(true, true);
                bm3Var4.H2();
                if (z && bm3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = bm3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) bm3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && bm3Var4.H4(bm3Var4.f0[0], dialog)) {
                            bm3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        bm3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (bm3Var4.getMessagesController().v2(j) || bm3Var4.getMessagesController().C2(j)) {
                        xi7 messagesController = bm3Var4.getMessagesController();
                        ml7 messagesStorage = messagesController.getMessagesStorage();
                        zf7 zf7Var = new zf7(messagesController, j);
                        dr3 dr3Var = messagesStorage.a;
                        tg2 tg2Var = new tg2((Object) messagesStorage, j, (Object) zf7Var, (byte) 5);
                        j = j;
                        dr3Var.b(tg2Var);
                    }
                    bm3Var4.getMessagesController().w3(j, 0L);
                    xi7 messagesController2 = bm3Var4.getMessagesController();
                    int i3 = dialog2.top_message;
                    messagesController2.r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 7:
                ((sl3) this.b).c((di7) this.c);
                break;
            case 8:
                sm3 sm3Var = (sm3) this.b;
                TLObject tLObject = (TLObject) this.c;
                om3 om3Var = sm3Var.b;
                ArrayList arrayList2 = sm3Var.h;
                int i4 = sm3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    xi7.s1(i4).k4(popularappbots.users, false);
                    ml7.a0(i4).o1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    sm3Var.g = str;
                    sm3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    sm3Var.f = currentTimeMillis;
                    if (!sm3Var.i) {
                        sm3Var.i = true;
                        String str2 = sm3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = i8f.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        ml7 a0 = ml7.a0(i4);
                        a0.a.b(new gg7((Object) sm3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    sm3Var.c = false;
                    om3Var.run();
                    break;
                } else {
                    sm3Var.g = null;
                    sm3Var.e = true;
                    sm3Var.c = false;
                    om3Var.run();
                    break;
                }
            case 9:
                zn3 zn3Var = (zn3) this.b;
                View view = (View) this.c;
                zn3Var.n0 = false;
                zn3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 10:
                d5a d5aVar = (d5a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = d5aVar.t0;
                ArrayList arrayList4 = d5aVar.L;
                d5aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        d5aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    xi7.s1(i6).k4(tL_contacts_sponsoredPeers.users, true);
                    xi7.s1(i6).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    d5aVar.f();
                    break;
                }
                break;
            case 11:
                d5a d5aVar2 = (d5a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                d5aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    ml7.a0(d5aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 12:
                ((fo3) this.b).b((ArrayList) this.c);
                break;
            case 13:
                ((ho3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 14:
                boolean[] zArr = (boolean[]) this.b;
                xfb xfbVar = (xfb) this.c;
                vo3[] vo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    xfbVar.a(null, null, true);
                    break;
                }
                break;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                uo3 uo3Var = (uo3) this.c;
                vo3[] vo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    uo3Var.a(null, null, true);
                    break;
                }
                break;
            case 16:
                cp3 cp3Var = (cp3) this.b;
                hq3 hq3Var = (hq3) this.c;
                byte[] bArr = new byte[3200];
                while (!cp3Var.d) {
                    int read = cp3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            mf4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        cp3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        hq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 17:
                ((lp3) this.b).c((io3) this.c);
                break;
            case 18:
                lp3 lp3Var = (lp3) this.b;
                mq3 mq3Var = (mq3) this.c;
                if (lp3Var.G == mq3Var && lp3Var.r == 1) {
                    mq3Var.n();
                    break;
                }
                break;
            case 19:
                ((sg2) this.b).a((io3) this.c);
                break;
            case 20:
                bm.f3(new v23((glc) this.c, Math.min(DictationLid.k((byte[]) this.b).length, 960000) / 32, b));
                break;
            case 21:
                mq3 mq3Var2 = (mq3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!mq3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                fr3 fr3Var = (fr3) this.b;
                er3 er3Var = (er3) this.c;
                fr3Var.g--;
                SparseIntArray sparseIntArray = fr3Var.b;
                int i10 = sparseIntArray.get(er3Var.index) - 1;
                int i11 = er3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    fr3Var.c.remove(er3Var);
                    fr3Var.a.add(er3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 23:
                wv3 wv3Var = (wv3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                bm.f3(new gg3(wv3Var, decodeFile, (byte) 24));
                break;
            case 24:
                ((wv3) this.b).setImage((Bitmap) this.c);
                break;
            case 25:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                Canvas canvas2 = (Canvas) this.c;
                Field field = EditTextBoldCursor.F1;
                editTextBoldCursor.p0.draw(canvas2);
                break;
            case 26:
                ((EglRenderer) this.b).lambda$releaseEglSurface$4((Runnable) this.c);
                break;
            case 27:
                ((EglRenderer) this.b).lambda$release$0((CountDownLatch) this.c);
                break;
            case 28:
                hy3 hy3Var = (hy3) this.b;
                pa7 pa7Var = (pa7) this.c;
                kw1 kw1Var = hy3Var.a;
                fdb fdbVar = new fdb(kw1Var.getParentActivity(), hy3Var.a, pa7.k1(pa7Var.k), null, kw1Var.a0, kw1Var.getResourceProvider());
                boolean X7 = kw1Var.X7();
                fdbVar.g0 = X7;
                fdbVar.h = X7;
                kw1Var.showDialog(fdbVar);
                break;
            default:
                ty3 ty3Var = (ty3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                vy3 vy3Var = ty3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    mz3 mz3Var = vy3Var.r;
                    int i12 = mz3.y1;
                    xi7.s1(mz3Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    xi7.s1(mz3Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    ml7.a0(mz3Var.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                ty3Var.n = true;
                ty3Var.F();
                break;
        }
    }
}
