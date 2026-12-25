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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bk3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((ck3) ((la7) this.b).c).i.b((a2d) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                pk3 pk3Var = (pk3) ((bw6) this.c).a;
                try {
                    pk3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    pk3Var.l(e);
                    return;
                }
            case 2:
                ((eq3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 3:
                eq3 eq3Var = (eq3) this.b;
                h01[] h01VarArr = (h01[]) this.c;
                h01 h01Var = h01VarArr[0];
                if (h01Var != null) {
                    h01Var.dismiss();
                    h01VarArr[0] = null;
                }
                cn.h3(new en3(eq3Var, (byte) 27), 300L);
                break;
            case 4:
                eq3 eq3Var2 = (eq3) this.b;
                eq3Var2.getMessagesController().c((ArrayList) this.c, (eq3Var2.b3 == 0 && eq3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                no3 no3Var = (no3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                eq3 eq3Var3 = no3Var.a;
                eq3Var3.M2 = null;
                swa swaVar = eq3Var3.L2;
                if (swaVar != null && swaVar.h) {
                    swaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                bp3 bp3Var = (bp3) this.b;
                e[] eVarArr = (e[]) this.c;
                bp3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                vp3 vp3Var = (vp3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                eq3 eq3Var4 = vp3Var.b;
                boolean z = eq3Var4.Q4(eq3Var4.i0[0]) && !eq3Var4.X1;
                eq3Var4.c5(true, true);
                eq3Var4.P2();
                if (z && eq3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = eq3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) eq3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && eq3Var4.P4(eq3Var4.i0[0], dialog)) {
                            eq3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        eq3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (eq3Var4.getMessagesController().z2(j2) || eq3Var4.getMessagesController().G2(j2)) {
                        cq7 messagesController = eq3Var4.getMessagesController();
                        qs7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new gj2((Object) messagesStorage, j, (Object) new en7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    eq3Var4.getMessagesController().B3(j, 0L);
                    int i3 = dialog2.top_message;
                    eq3Var4.getMessagesController().w3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((vp3) this.b).c((ip7) this.c);
                break;
            case 9:
                vq3 vq3Var = (vq3) this.b;
                TLObject tLObject = (TLObject) this.c;
                sq3 sq3Var = vq3Var.b;
                ArrayList arrayList2 = vq3Var.h;
                int i4 = vq3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    cq7.w1(i4).p4(popularappbots.users, false);
                    qs7.a0(i4).q1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    vq3Var.g = str;
                    vq3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    vq3Var.f = currentTimeMillis;
                    if (!vq3Var.i) {
                        vq3Var.i = true;
                        String str2 = vq3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = u9e.f(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        qs7 a0 = qs7.a0(i4);
                        a0.a.b(new dn7((Object) vq3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    vq3Var.c = false;
                    sq3Var.run();
                    break;
                } else {
                    vq3Var.g = null;
                    vq3Var.e = true;
                    vq3Var.c = false;
                    sq3Var.run();
                    break;
                }
            case 10:
                cs3 cs3Var = (cs3) this.b;
                View view = (View) this.c;
                cs3Var.q0 = false;
                cs3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                lea leaVar = (lea) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = leaVar.w0;
                ArrayList arrayList4 = leaVar.O;
                leaVar.W = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        leaVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    cq7.w1(i6).p4(tL_contacts_sponsoredPeers.users, true);
                    cq7.w1(i6).i4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    leaVar.f();
                    break;
                }
                break;
            case 12:
                lea leaVar2 = (lea) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                leaVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    qs7.a0(leaVar2.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 13:
                ((is3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((ks3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                aqb aqbVar = (aqb) this.c;
                dt3[] dt3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    aqbVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                ct3 ct3Var = (ct3) this.c;
                dt3[] dt3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    ct3Var.a(null, null, true);
                    break;
                }
                break;
            case 17:
                jt3 jt3Var = (jt3) this.b;
                qu3 qu3Var = (qu3) this.c;
                byte[] bArr = new byte[3200];
                while (!jt3Var.d) {
                    int read = jt3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            rk4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        jt3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        qu3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((st3) this.b).b((ls3) this.c);
                break;
            case 19:
                st3 st3Var = (st3) this.b;
                vu3 vu3Var = (vu3) this.c;
                if (st3Var.J == vu3Var && st3Var.r == 1) {
                    vu3Var.o();
                    break;
                }
                break;
            case 20:
                ((fj2) this.b).a((ls3) this.c);
                break;
            case 21:
                cn.g3(new l53(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 22:
                vu3 vu3Var2 = (vu3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!vu3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                pv3 pv3Var = (pv3) this.b;
                ov3 ov3Var = (ov3) this.c;
                pv3Var.g--;
                SparseIntArray sparseIntArray = pv3Var.b;
                int i10 = sparseIntArray.get(ov3Var.index) - 1;
                int i11 = ov3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    pv3Var.c.remove(ov3Var);
                    pv3Var.a.add(ov3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                e04 e04Var = (e04) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(cn.M(26.0f), cn.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                cn.g3(new bk3(e04Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((e04) this.b).setImage((Bitmap) this.c);
                break;
            case 26:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                Canvas canvas2 = (Canvas) this.c;
                Field field = EditTextBoldCursor.I1;
                editTextBoldCursor.s0.draw(canvas2);
                break;
            case 27:
                ((EglRenderer) this.b).lambda$releaseEglSurface$4((Runnable) this.c);
                break;
            case 28:
                ((EglRenderer) this.b).lambda$release$0((CountDownLatch) this.c);
                break;
            default:
                w24 w24Var = (w24) this.b;
                qh7 qh7Var = (qh7) this.c;
                wx1 wx1Var = w24Var.a;
                jnb jnbVar = new jnb(wx1Var.getParentActivity(), w24Var.a, qh7.n1(qh7Var.k), null, wx1Var.e0, wx1Var.getResourceProvider());
                boolean d8 = wx1Var.d8();
                jnbVar.j0 = d8;
                jnbVar.h = d8;
                wx1Var.showDialog(jnbVar);
                break;
        }
    }
}
