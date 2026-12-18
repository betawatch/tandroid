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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                Callable callable = (Callable) this.b;
                nj3 nj3Var = (nj3) ((uu6) this.c).a;
                try {
                    nj3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    nj3Var.l(e);
                    return;
                }
            case 1:
                ((bp3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 2:
                bp3 bp3Var = (bp3) this.b;
                jz0[] jz0VarArr = (jz0[]) this.c;
                jz0 jz0Var = jz0VarArr[0];
                if (jz0Var != null) {
                    jz0Var.dismiss();
                    jz0VarArr[0] = null;
                }
                cm.g3(new bm3(bp3Var, (byte) 27), 300L);
                break;
            case 3:
                bp3 bp3Var2 = (bp3) this.b;
                bp3Var2.getMessagesController().c((ArrayList) this.c, (bp3Var2.b3 == 0 && bp3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 4:
                kn3 kn3Var = (kn3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                bp3 bp3Var3 = kn3Var.a;
                bp3Var3.M2 = null;
                cwa cwaVar = bp3Var3.L2;
                if (cwaVar != null && cwaVar.h) {
                    cwaVar.e(charSequence, false);
                    break;
                }
                break;
            case 5:
                yn3 yn3Var = (yn3) this.b;
                e[] eVarArr = (e[]) this.c;
                yn3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 6:
                so3 so3Var = (so3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                bp3 bp3Var4 = so3Var.b;
                boolean z = bp3Var4.Q4(bp3Var4.i0[0]) && !bp3Var4.X1;
                bp3Var4.c5(true, true);
                bp3Var4.P2();
                if (z && bp3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = bp3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) bp3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && bp3Var4.P4(bp3Var4.i0[0], dialog)) {
                            bp3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        bp3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (bp3Var4.getMessagesController().v2(j2) || bp3Var4.getMessagesController().C2(j2)) {
                        ep7 messagesController = bp3Var4.getMessagesController();
                        sr7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new ei2((Object) messagesStorage, j, (Object) new fm7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    bp3Var4.getMessagesController().w3(j, 0L);
                    int i3 = dialog2.top_message;
                    bp3Var4.getMessagesController().r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 7:
                ((so3) this.b).c((ko7) this.c);
                break;
            case 8:
                sp3 sp3Var = (sp3) this.b;
                TLObject tLObject = (TLObject) this.c;
                op3 op3Var = sp3Var.b;
                ArrayList arrayList2 = sp3Var.h;
                int i4 = sp3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ep7.s1(i4).k4(popularappbots.users, false);
                    sr7.a0(i4).q1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    sp3Var.g = str;
                    sp3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    sp3Var.f = currentTimeMillis;
                    if (!sp3Var.i) {
                        sp3Var.i = true;
                        String str2 = sp3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = mke.f(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        sr7 a0 = sr7.a0(i4);
                        a0.a.b(new lm7((Object) sp3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    sp3Var.c = false;
                    op3Var.run();
                    break;
                } else {
                    sp3Var.g = null;
                    sp3Var.e = true;
                    sp3Var.c = false;
                    op3Var.run();
                    break;
                }
            case 9:
                ar3 ar3Var = (ar3) this.b;
                View view = (View) this.c;
                ar3Var.q0 = false;
                ar3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 10:
                ar3 ar3Var2 = (ar3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = ar3Var2.w0;
                ArrayList arrayList4 = ar3Var2.O;
                ar3Var2.W = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        ar3Var2.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    ep7.s1(i6).k4(tL_contacts_sponsoredPeers.users, true);
                    ep7.s1(i6).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    ar3Var2.f();
                    break;
                }
                break;
            case 11:
                wda wdaVar = (wda) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                wdaVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    sr7.a0(wdaVar.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 12:
                ((gr3) this.b).b((ArrayList) this.c);
                break;
            case 13:
                ((ir3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 14:
                boolean[] zArr = (boolean[]) this.b;
                xr3 xr3Var = (xr3) this.c;
                yr3[] yr3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    xr3Var.a(null, null, true);
                    break;
                }
                break;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                bpb bpbVar = (bpb) this.c;
                yr3[] yr3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    bpbVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                es3 es3Var = (es3) this.b;
                lt3 lt3Var = (lt3) this.c;
                byte[] bArr = new byte[3200];
                while (!es3Var.d) {
                    int read = es3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            pj4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        es3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        lt3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 17:
                ((ns3) this.b).b((jr3) this.c);
                break;
            case 18:
                ns3 ns3Var = (ns3) this.b;
                qt3 qt3Var = (qt3) this.c;
                if (ns3Var.J == qt3Var && ns3Var.r == 1) {
                    qt3Var.o();
                    break;
                }
                break;
            case 19:
                ((di2) this.b).a((jr3) this.c);
                break;
            case 20:
                cm.f3(new k43(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 21:
                qt3 qt3Var2 = (qt3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!qt3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                ku3 ku3Var = (ku3) this.b;
                ju3 ju3Var = (ju3) this.c;
                ku3Var.g--;
                SparseIntArray sparseIntArray = ku3Var.b;
                int i10 = sparseIntArray.get(ju3Var.index) - 1;
                int i11 = ju3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    ku3Var.c.remove(ju3Var);
                    ku3Var.a.add(ju3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 23:
                yy3 yy3Var = (yy3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(cm.M(26.0f), cm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                cm.f3(new gj3(yy3Var, decodeFile, (byte) 24));
                break;
            case 24:
                ((yy3) this.b).setImage((Bitmap) this.c);
                break;
            case 25:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                Canvas canvas2 = (Canvas) this.c;
                Field field = EditTextBoldCursor.I1;
                editTextBoldCursor.s0.draw(canvas2);
                break;
            case 26:
                ((EglRenderer) this.b).lambda$releaseEglSurface$4((Runnable) this.c);
                break;
            case 27:
                ((EglRenderer) this.b).lambda$release$0((CountDownLatch) this.c);
                break;
            case 28:
                q14 q14Var = (q14) this.b;
                ug7 ug7Var = (ug7) this.c;
                zw1 zw1Var = q14Var.a;
                lmb lmbVar = new lmb(zw1Var.getParentActivity(), q14Var.a, ug7.k1(ug7Var.k), null, zw1Var.d0, zw1Var.getResourceProvider());
                boolean b8 = zw1Var.b8();
                lmbVar.j0 = b8;
                lmbVar.h = b8;
                zw1Var.showDialog(lmbVar);
                break;
            default:
                c24 c24Var = (c24) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                e24 e24Var = c24Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    v24 v24Var = e24Var.r;
                    int i12 = v24.B1;
                    ep7.s1(v24Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    ep7.s1(v24Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    sr7.a0(v24Var.a).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                c24Var.n = true;
                c24Var.F();
                break;
        }
    }
}
