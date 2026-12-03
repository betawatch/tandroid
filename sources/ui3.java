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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ui3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ui3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((rl3) this.b).e4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 1:
                rl3 rl3Var = (rl3) this.b;
                ky0[] ky0VarArr = (ky0[]) this.c;
                ky0 ky0Var = ky0VarArr[0];
                if (ky0Var != null) {
                    ky0Var.dismiss();
                    ky0VarArr[0] = null;
                }
                ol.e3(new pi3(rl3Var, (byte) 27), 300L);
                break;
            case 2:
                rl3 rl3Var2 = (rl3) this.b;
                rl3Var2.getMessagesController().c((ArrayList) this.c, (rl3Var2.Y2 == 0 && rl3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 3:
                ak3 ak3Var = (ak3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                rl3 rl3Var3 = ak3Var.a;
                rl3Var3.J2 = null;
                gka gkaVar = rl3Var3.I2;
                if (gkaVar != null && gkaVar.h) {
                    gkaVar.e(charSequence, false);
                    break;
                }
                break;
            case 4:
                ok3 ok3Var = (ok3) this.b;
                e[] eVarArr = (e[]) this.c;
                ok3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 5:
                il3 il3Var = (il3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                rl3 rl3Var4 = il3Var.b;
                boolean z = rl3Var4.I4(rl3Var4.f0[0]) && !rl3Var4.U1;
                rl3Var4.U4(true, true);
                rl3Var4.I2();
                if (z && rl3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = rl3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) rl3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && rl3Var4.H4(rl3Var4.f0[0], dialog)) {
                            rl3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        rl3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (rl3Var4.getMessagesController().u2(j2) || rl3Var4.getMessagesController().B2(j2)) {
                        yg7 messagesController = rl3Var4.getMessagesController();
                        oj7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new kg2((Object) messagesStorage, j, (Object) new ae7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    rl3Var4.getMessagesController().v3(j, 0L);
                    int i3 = dialog2.top_message;
                    rl3Var4.getMessagesController().q3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 6:
                ((il3) this.b).c((eg7) this.c);
                break;
            case 7:
                im3 im3Var = (im3) this.b;
                TLObject tLObject = (TLObject) this.c;
                em3 em3Var = im3Var.b;
                ArrayList arrayList2 = im3Var.h;
                int i4 = im3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    yg7.s1(i4).i4(popularappbots.users, false);
                    oj7.a0(i4).n1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    im3Var.g = str;
                    im3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    im3Var.f = currentTimeMillis;
                    if (!im3Var.i) {
                        im3Var.i = true;
                        String str2 = im3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = t5f.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        oj7 a0 = oj7.a0(i4);
                        a0.a.c(new ge7((Object) im3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    im3Var.c = false;
                    em3Var.run();
                    break;
                } else {
                    im3Var.g = null;
                    im3Var.e = true;
                    im3Var.c = false;
                    em3Var.run();
                    break;
                }
            case 8:
                qn3 qn3Var = (qn3) this.b;
                View view = (View) this.c;
                qn3Var.n0 = false;
                qn3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 9:
                r2a r2aVar = (r2a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = r2aVar.t0;
                ArrayList arrayList4 = r2aVar.L;
                r2aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        r2aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    yg7.s1(i6).i4(tL_contacts_sponsoredPeers.users, true);
                    yg7.s1(i6).b4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    r2aVar.f();
                    break;
                }
                break;
            case 10:
                r2a r2aVar2 = (r2a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                r2aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    oj7.a0(r2aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 11:
                ((wn3) this.b).b((ArrayList) this.c);
                break;
            case 12:
                ((yn3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 13:
                boolean[] zArr = (boolean[]) this.b;
                ddb ddbVar = (ddb) this.c;
                lo3[] lo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    ddbVar.a(null, null, true);
                    break;
                }
                break;
            case 14:
                boolean[] zArr2 = (boolean[]) this.b;
                ko3 ko3Var = (ko3) this.c;
                lo3[] lo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    ko3Var.a(null, null, true);
                    break;
                }
                break;
            case 15:
                so3 so3Var = (so3) this.b;
                yp3 yp3Var = (yp3) this.c;
                byte[] bArr = new byte[3200];
                while (!so3Var.d) {
                    int read = so3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            ue4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        so3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        yp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 16:
                ((cp3) this.b).c((zn3) this.c);
                break;
            case 17:
                cp3 cp3Var = (cp3) this.b;
                dq3 dq3Var = (dq3) this.c;
                if (cp3Var.G == dq3Var && cp3Var.r == 1) {
                    dq3Var.n();
                    break;
                }
                break;
            case 18:
                ((jg2) this.b).a((zn3) this.c);
                break;
            case 19:
                ol.d3(new en3(this.c, Math.min(DictationLid.k((byte[]) this.b).length, 960000) / 32, (byte) 2));
                break;
            case 20:
                dq3 dq3Var2 = (dq3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!dq3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 21:
                wq3 wq3Var = (wq3) this.b;
                vq3 vq3Var = (vq3) this.c;
                wq3Var.g--;
                SparseIntArray sparseIntArray = wq3Var.b;
                int i10 = sparseIntArray.get(vq3Var.index) - 1;
                int i11 = vq3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    wq3Var.c.remove(vq3Var);
                    wq3Var.a.add(vq3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 22:
                mv3 mv3Var = (mv3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(ol.M(26.0f), ol.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                ol.d3(new ui3(mv3Var, decodeFile, (byte) 23));
                break;
            case 23:
                ((mv3) this.b).setImage((Bitmap) this.c);
                break;
            case 24:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                Canvas canvas2 = (Canvas) this.c;
                Field field = EditTextBoldCursor.F1;
                editTextBoldCursor.p0.draw(canvas2);
                break;
            case 25:
                ((EglRenderer) this.b).lambda$releaseEglSurface$4((Runnable) this.c);
                break;
            case 26:
                ((EglRenderer) this.b).lambda$release$0((CountDownLatch) this.c);
                break;
            case 27:
                wx3 wx3Var = (wx3) this.b;
                s87 s87Var = (s87) this.c;
                bw1 bw1Var = wx3Var.a;
                mab mabVar = new mab(bw1Var.getParentActivity(), wx3Var.a, s87.j1(s87Var.k), null, bw1Var.a0, bw1Var.getResourceProvider());
                boolean X7 = bw1Var.X7();
                mabVar.g0 = X7;
                mabVar.h = X7;
                bw1Var.showDialog(mabVar);
                break;
            case 28:
                jy3 jy3Var = (jy3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ly3 ly3Var = jy3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    cz3 cz3Var = ly3Var.r;
                    int i12 = cz3.y1;
                    yg7.s1(cz3Var.a).i4(tL_contacts_resolvedPeer.users, false);
                    yg7.s1(cz3Var.a).b4(tL_contacts_resolvedPeer.chats, false);
                    oj7.a0(cz3Var.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                jy3Var.n = true;
                jy3Var.F();
                break;
            default:
                yg7.s1(((zz3) this.b).a.a).u5((TLRPC.EmojiStatus) this.c, null);
                break;
        }
    }
}
