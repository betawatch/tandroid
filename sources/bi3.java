// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.Log;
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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bi3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((yk3) this.b).d4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 1:
                yk3 yk3Var = (yk3) this.b;
                yx0[] yx0VarArr = (yx0[]) this.c;
                yx0 yx0Var = yx0VarArr[0];
                if (yx0Var != null) {
                    yx0Var.dismiss();
                    yx0VarArr[0] = null;
                }
                gl.e3(new wh3(yk3Var, (byte) 27), 300L);
                break;
            case 2:
                yk3 yk3Var2 = (yk3) this.b;
                yk3Var2.getMessagesController().c((ArrayList) this.c, (yk3Var2.Y2 == 0 && yk3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 3:
                hj3 hj3Var = (hj3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                yk3 yk3Var3 = hj3Var.a;
                yk3Var3.J2 = null;
                qja qjaVar = yk3Var3.I2;
                if (qjaVar != null && qjaVar.h) {
                    qjaVar.e(charSequence, false);
                    break;
                }
                break;
            case 4:
                vj3 vj3Var = (vj3) this.b;
                e[] eVarArr = (e[]) this.c;
                vj3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 5:
                pk3 pk3Var = (pk3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                yk3 yk3Var4 = pk3Var.b;
                boolean z = yk3Var4.H4(yk3Var4.f0[0]) && !yk3Var4.U1;
                yk3Var4.T4(true, true);
                yk3Var4.H2();
                if (z && yk3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = yk3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) yk3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && yk3Var4.G4(yk3Var4.f0[0], dialog)) {
                            yk3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        yk3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (yk3Var4.getMessagesController().v2(j2) || yk3Var4.getMessagesController().C2(j2)) {
                        fg7 messagesController = yk3Var4.getMessagesController();
                        vi7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new xf2((Object) messagesStorage, j, (Object) new id7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    yk3Var4.getMessagesController().w3(j, 0L);
                    int i3 = dialog2.top_message;
                    yk3Var4.getMessagesController().r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 6:
                ((pk3) this.b).c((lf7) this.c);
                break;
            case 7:
                pl3 pl3Var = (pl3) this.b;
                TLObject tLObject = (TLObject) this.c;
                ll3 ll3Var = pl3Var.b;
                ArrayList arrayList2 = pl3Var.h;
                int i4 = pl3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    fg7.s1(i4).j4(popularappbots.users, false);
                    vi7.a0(i4).n1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    pl3Var.g = str;
                    pl3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    pl3Var.f = currentTimeMillis;
                    if (!pl3Var.i) {
                        pl3Var.i = true;
                        String str2 = pl3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = tte.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        vi7 a0 = vi7.a0(i4);
                        a0.a.c(new od7((Object) pl3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    pl3Var.c = false;
                    ll3Var.run();
                    break;
                } else {
                    pl3Var.g = null;
                    pl3Var.e = true;
                    pl3Var.c = false;
                    ll3Var.run();
                    break;
                }
            case 8:
                ym3 ym3Var = (ym3) this.b;
                View view = (View) this.c;
                ym3Var.n0 = false;
                ym3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 9:
                ym3 ym3Var2 = (ym3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = ym3Var2.t0;
                ArrayList arrayList4 = ym3Var2.L;
                ym3Var2.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        ym3Var2.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    fg7.s1(i6).j4(tL_contacts_sponsoredPeers.users, true);
                    fg7.s1(i6).c4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    ym3Var2.f();
                    break;
                }
                break;
            case 10:
                b2a b2aVar = (b2a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                b2aVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    vi7.a0(b2aVar.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 11:
                ((en3) this.b).b((ArrayList) this.c);
                break;
            case 12:
                ((gn3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 13:
                boolean[] zArr = (boolean[]) this.b;
                kcb kcbVar = (kcb) this.c;
                tn3[] tn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    kcbVar.a(null, null, true);
                    break;
                }
                break;
            case 14:
                boolean[] zArr2 = (boolean[]) this.b;
                sn3 sn3Var = (sn3) this.c;
                tn3[] tn3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    sn3Var.a(null, null, true);
                    break;
                }
                break;
            case 15:
                yn3 yn3Var = (yn3) this.b;
                ep3 ep3Var = (ep3) this.c;
                byte[] bArr = new byte[3200];
                while (!yn3Var.d) {
                    int read = yn3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            Log.d("Dictation", "audio read " + read);
                            break;
                        }
                    } else {
                        yn3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        ep3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 16:
                ((io3) this.b).c((hn3) this.c);
                break;
            case 17:
                io3 io3Var = (io3) this.b;
                jp3 jp3Var = (jp3) this.c;
                if (io3Var.G == jp3Var && io3Var.r == 1) {
                    jp3Var.l();
                    break;
                }
                break;
            case 18:
                ((wf2) this.b).a((hn3) this.c);
                break;
            case 19:
                gl.d3(new lm3(this.c, DictationLid.k((byte[]) this.b).length / 32, (byte) 2));
                break;
            case 20:
                jp3 jp3Var2 = (jp3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!jp3Var2.h) {
                    runnable.run();
                    break;
                }
                break;
            case 21:
                cq3 cq3Var = (cq3) this.b;
                bq3 bq3Var = (bq3) this.c;
                cq3Var.g--;
                SparseIntArray sparseIntArray = cq3Var.b;
                int i10 = sparseIntArray.get(bq3Var.index) - 1;
                int i11 = bq3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    cq3Var.c.remove(bq3Var);
                    cq3Var.a.add(bq3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 22:
                tu3 tu3Var = (tu3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(gl.M(26.0f), gl.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                gl.d3(new bi3(tu3Var, decodeFile, (byte) 23));
                break;
            case 23:
                ((tu3) this.b).setImage((Bitmap) this.c);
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
                dx3 dx3Var = (dx3) this.b;
                a87 a87Var = (a87) this.c;
                ov1 ov1Var = dx3Var.a;
                t9b t9bVar = new t9b(ov1Var.getParentActivity(), dx3Var.a, a87.j1(a87Var.k), null, ov1Var.a0, ov1Var.getResourceProvider());
                boolean W7 = ov1Var.W7();
                t9bVar.g0 = W7;
                t9bVar.h = W7;
                ov1Var.showDialog(t9bVar);
                break;
            case 28:
                qx3 qx3Var = (qx3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                sx3 sx3Var = qx3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    jy3 jy3Var = sx3Var.r;
                    int i12 = jy3.y1;
                    fg7.s1(jy3Var.a).j4(tL_contacts_resolvedPeer.users, false);
                    fg7.s1(jy3Var.a).c4(tL_contacts_resolvedPeer.chats, false);
                    vi7.a0(jy3Var.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                qx3Var.n = true;
                qx3Var.F();
                break;
            default:
                fg7.s1(((fz3) this.b).a.a).v5((TLRPC.EmojiStatus) this.c, null);
                break;
        }
    }
}
