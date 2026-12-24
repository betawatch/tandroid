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
import java.util.concurrent.CountDownLatch;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                om3 om3Var = (om3) this.b;
                ry0[] ry0VarArr = (ry0[]) this.c;
                ry0 ry0Var = ry0VarArr[0];
                if (ry0Var != null) {
                    ry0Var.dismiss();
                    ry0VarArr[0] = null;
                }
                bm.h3(new mj3(om3Var, (byte) 27), 300L);
                break;
            case 1:
                om3 om3Var2 = (om3) this.b;
                om3Var2.getMessagesController().c((ArrayList) this.c, (om3Var2.Y2 == 0 && om3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 2:
                wk3 wk3Var = (wk3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                om3 om3Var3 = wk3Var.a;
                om3Var3.J2 = null;
                cqa cqaVar = om3Var3.I2;
                if (cqaVar != null && cqaVar.h) {
                    cqaVar.e(charSequence, false);
                    break;
                }
                break;
            case 3:
                kl3 kl3Var = (kl3) this.b;
                e[] eVarArr = (e[]) this.c;
                kl3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 4:
                em3 em3Var = (em3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                om3 om3Var4 = em3Var.b;
                boolean z = om3Var4.J4(om3Var4.f0[0]) && !om3Var4.U1;
                om3Var4.V4(true, true);
                om3Var4.I2();
                if (z && om3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = om3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) om3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && om3Var4.I4(om3Var4.f0[0], dialog)) {
                            om3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        om3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (om3Var4.getMessagesController().w2(j2) || om3Var4.getMessagesController().D2(j2)) {
                        pk7 messagesController = om3Var4.getMessagesController();
                        en7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new bh2((Object) messagesStorage, j, (Object) new sh7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    om3Var4.getMessagesController().y3(j, 0L);
                    int i3 = dialog2.top_message;
                    om3Var4.getMessagesController().t3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 5:
                ((em3) this.b).c((vj7) this.c);
                break;
            case 6:
                en3 en3Var = (en3) this.b;
                TLObject tLObject = (TLObject) this.c;
                bn3 bn3Var = en3Var.b;
                ArrayList arrayList2 = en3Var.h;
                int i4 = en3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    pk7.u1(i4).m4(popularappbots.users, false);
                    en7.a0(i4).q1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    en3Var.g = str;
                    en3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    en3Var.f = currentTimeMillis;
                    if (!en3Var.i) {
                        en3Var.i = true;
                        String str2 = en3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = odf.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        en7 a0 = en7.a0(i4);
                        a0.a.b(new rh7((Object) en3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    en3Var.c = false;
                    bn3Var.run();
                    break;
                } else {
                    en3Var.g = null;
                    en3Var.e = true;
                    en3Var.c = false;
                    bn3Var.run();
                    break;
                }
            case 7:
                mo3 mo3Var = (mo3) this.b;
                View view = (View) this.c;
                mo3Var.n0 = false;
                mo3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 8:
                mo3 mo3Var2 = (mo3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = mo3Var2.t0;
                ArrayList arrayList4 = mo3Var2.L;
                mo3Var2.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        mo3Var2.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    pk7.u1(i6).m4(tL_contacts_sponsoredPeers.users, true);
                    pk7.u1(i6).f4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    mo3Var2.f();
                    break;
                }
                break;
            case 9:
                b8a b8aVar = (b8a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                b8aVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    en7.a0(b8aVar.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 10:
                ((so3) this.b).b((ArrayList) this.c);
                break;
            case 11:
                ((uo3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 12:
                boolean[] zArr = (boolean[]) this.b;
                ejb ejbVar = (ejb) this.c;
                np3[] np3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    ejbVar.a(null, null, true);
                    break;
                }
                break;
            case 13:
                boolean[] zArr2 = (boolean[]) this.b;
                mp3 mp3Var = (mp3) this.c;
                np3[] np3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    mp3Var.a(null, null, true);
                    break;
                }
                break;
            case 14:
                tp3 tp3Var = (tp3) this.b;
                ar3 ar3Var = (ar3) this.c;
                byte[] bArr = new byte[3200];
                while (!tp3Var.d) {
                    int read = tp3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            zf4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        tp3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        ar3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 15:
                ((cq3) this.b).c((vo3) this.c);
                break;
            case 16:
                cq3 cq3Var = (cq3) this.b;
                fr3 fr3Var = (fr3) this.c;
                if (cq3Var.G == fr3Var && cq3Var.r == 1) {
                    fr3Var.o();
                    break;
                }
                break;
            case 17:
                ((ah2) this.b).a((vo3) this.c);
                break;
            case 18:
                bm.g3(new d33(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 19:
                fr3 fr3Var2 = (fr3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!fr3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 20:
                yr3 yr3Var = (yr3) this.b;
                xr3 xr3Var = (xr3) this.c;
                yr3Var.g--;
                SparseIntArray sparseIntArray = yr3Var.b;
                int i10 = sparseIntArray.get(xr3Var.index) - 1;
                int i11 = xr3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    yr3Var.c.remove(xr3Var);
                    yr3Var.a.add(xr3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 21:
                mw3 mw3Var = (mw3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                bm.g3(new uj3(mw3Var, decodeFile, (byte) 22));
                break;
            case 22:
                ((mw3) this.b).setImage((Bitmap) this.c);
                break;
            case 23:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                Canvas canvas2 = (Canvas) this.c;
                Field field = EditTextBoldCursor.F1;
                editTextBoldCursor.p0.draw(canvas2);
                break;
            case 24:
                ((EglRenderer) this.b).lambda$releaseEglSurface$4((Runnable) this.c);
                break;
            case 25:
                ((EglRenderer) this.b).lambda$release$0((CountDownLatch) this.c);
                break;
            case 26:
                wy3 wy3Var = (wy3) this.b;
                fc7 fc7Var = (fc7) this.c;
                zv1 zv1Var = wy3Var.a;
                ngb ngbVar = new ngb(zv1Var.getParentActivity(), wy3Var.a, fc7.n1(fc7Var.k), null, zv1Var.b0, zv1Var.getResourceProvider());
                boolean V7 = zv1Var.V7();
                ngbVar.g0 = V7;
                ngbVar.h = V7;
                zv1Var.showDialog(ngbVar);
                break;
            case 27:
                hz3 hz3Var = (hz3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                jz3 jz3Var = hz3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    b04 b04Var = jz3Var.r;
                    int i12 = b04.y1;
                    pk7.u1(b04Var.a).m4(tL_contacts_resolvedPeer.users, false);
                    pk7.u1(b04Var.a).f4(tL_contacts_resolvedPeer.chats, false);
                    en7.a0(b04Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                hz3Var.n = true;
                hz3Var.F();
                break;
            case 28:
                pk7.u1(((x04) this.b).a.a).y5((TLRPC.EmojiStatus) this.c, null);
                break;
            default:
                pk7.u1(((k34) this.b).a.d1).y5((TLRPC.EmojiStatus) this.c, null);
                break;
        }
    }
}
