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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dk3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((ek3) ((ab7) this.b).c).i.b((l3d) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                rk3 rk3Var = (rk3) ((ew6) this.c).a;
                try {
                    rk3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    rk3Var.l(e);
                    return;
                }
            case 2:
                ((gq3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 3:
                gq3 gq3Var = (gq3) this.b;
                i01[] i01VarArr = (i01[]) this.c;
                i01 i01Var = i01VarArr[0];
                if (i01Var != null) {
                    i01Var.dismiss();
                    i01VarArr[0] = null;
                }
                cn.h3(new gn3(gq3Var, (byte) 27), 300L);
                break;
            case 4:
                gq3 gq3Var2 = (gq3) this.b;
                gq3Var2.getMessagesController().c((ArrayList) this.c, (gq3Var2.b3 == 0 && gq3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                po3 po3Var = (po3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                gq3 gq3Var3 = po3Var.a;
                gq3Var3.M2 = null;
                txa txaVar = gq3Var3.L2;
                if (txaVar != null && txaVar.h) {
                    txaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                dp3 dp3Var = (dp3) this.b;
                e[] eVarArr = (e[]) this.c;
                dp3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                xp3 xp3Var = (xp3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                gq3 gq3Var4 = xp3Var.b;
                boolean z = gq3Var4.Q4(gq3Var4.i0[0]) && !gq3Var4.X1;
                gq3Var4.c5(true, true);
                gq3Var4.P2();
                if (z && gq3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = gq3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) gq3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && gq3Var4.P4(gq3Var4.i0[0], dialog)) {
                            gq3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        gq3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (gq3Var4.getMessagesController().y2(j2) || gq3Var4.getMessagesController().F2(j2)) {
                        pq7 messagesController = gq3Var4.getMessagesController();
                        et7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new ij2((Object) messagesStorage, j, (Object) new tn7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    gq3Var4.getMessagesController().A3(j, 0L);
                    int i3 = dialog2.top_message;
                    gq3Var4.getMessagesController().v3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((xp3) this.b).c((vp7) this.c);
                break;
            case 9:
                xq3 xq3Var = (xq3) this.b;
                TLObject tLObject = (TLObject) this.c;
                uq3 uq3Var = xq3Var.b;
                ArrayList arrayList2 = xq3Var.h;
                int i4 = xq3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    pq7.v1(i4).o4(popularappbots.users, false);
                    et7.a0(i4).q1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    xq3Var.g = str;
                    xq3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    xq3Var.f = currentTimeMillis;
                    if (!xq3Var.i) {
                        xq3Var.i = true;
                        String str2 = xq3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = ide.f(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        et7 a0 = et7.a0(i4);
                        a0.a.b(new sn7((Object) xq3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    xq3Var.c = false;
                    uq3Var.run();
                    break;
                } else {
                    xq3Var.g = null;
                    xq3Var.e = true;
                    xq3Var.c = false;
                    uq3Var.run();
                    break;
                }
            case 10:
                es3 es3Var = (es3) this.b;
                View view = (View) this.c;
                es3Var.q0 = false;
                es3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                lfa lfaVar = (lfa) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = lfaVar.w0;
                ArrayList arrayList4 = lfaVar.O;
                lfaVar.W = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        lfaVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    pq7.v1(i6).o4(tL_contacts_sponsoredPeers.users, true);
                    pq7.v1(i6).h4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    lfaVar.f();
                    break;
                }
                break;
            case 12:
                lfa lfaVar2 = (lfa) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                lfaVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    et7.a0(lfaVar2.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 13:
                ((ks3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((ms3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                zqb zqbVar = (zqb) this.c;
                ft3[] ft3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    zqbVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                et3 et3Var = (et3) this.c;
                ft3[] ft3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    et3Var.a(null, null, true);
                    break;
                }
                break;
            case 17:
                lt3 lt3Var = (lt3) this.b;
                su3 su3Var = (su3) this.c;
                byte[] bArr = new byte[3200];
                while (!lt3Var.d) {
                    int read = lt3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            tk4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        lt3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        su3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((ut3) this.b).b((ns3) this.c);
                break;
            case 19:
                ut3 ut3Var = (ut3) this.b;
                xu3 xu3Var = (xu3) this.c;
                if (ut3Var.J == xu3Var && ut3Var.r == 1) {
                    xu3Var.o();
                    break;
                }
                break;
            case 20:
                ((hj2) this.b).a((ns3) this.c);
                break;
            case 21:
                cn.g3(new n53(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 22:
                xu3 xu3Var2 = (xu3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!xu3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                rv3 rv3Var = (rv3) this.b;
                qv3 qv3Var = (qv3) this.c;
                rv3Var.g--;
                SparseIntArray sparseIntArray = rv3Var.b;
                int i10 = sparseIntArray.get(qv3Var.index) - 1;
                int i11 = qv3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    rv3Var.c.remove(qv3Var);
                    rv3Var.a.add(qv3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                g04 g04Var = (g04) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(cn.M(26.0f), cn.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                cn.g3(new dk3(g04Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((g04) this.b).setImage((Bitmap) this.c);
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
                y24 y24Var = (y24) this.b;
                fi7 fi7Var = (fi7) this.c;
                yx1 yx1Var = y24Var.a;
                iob iobVar = new iob(yx1Var.getParentActivity(), y24Var.a, fi7.n1(fi7Var.k), null, yx1Var.e0, yx1Var.getResourceProvider());
                boolean c8 = yx1Var.c8();
                iobVar.j0 = c8;
                iobVar.h = c8;
                yx1Var.showDialog(iobVar);
                break;
        }
    }
}
