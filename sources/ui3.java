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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                ly0[] ly0VarArr = (ly0[]) this.c;
                ly0 ly0Var = ly0VarArr[0];
                if (ly0Var != null) {
                    ly0Var.dismiss();
                    ly0VarArr[0] = null;
                }
                pl.f3(new pi3(rl3Var, (byte) 27), 300L);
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
                nla nlaVar = rl3Var3.I2;
                if (nlaVar != null && nlaVar.h) {
                    nlaVar.e(charSequence, false);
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
                    if (rl3Var4.getMessagesController().v2(j2) || rl3Var4.getMessagesController().C2(j2)) {
                        kh7 messagesController = rl3Var4.getMessagesController();
                        ak7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new kg2((Object) messagesStorage, j, (Object) new pe7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    rl3Var4.getMessagesController().w3(j, 0L);
                    int i3 = dialog2.top_message;
                    rl3Var4.getMessagesController().r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 6:
                ((il3) this.b).c((qg7) this.c);
                break;
            case 7:
                im3 im3Var = (im3) this.b;
                TLObject tLObject = (TLObject) this.c;
                em3 em3Var = im3Var.b;
                ArrayList arrayList2 = im3Var.h;
                int i4 = im3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    kh7.s1(i4).k4(popularappbots.users, false);
                    ak7.a0(i4).o1(popularappbots.users, null, false, true);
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
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = iwe.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        ak7 a0 = ak7.a0(i4);
                        a0.a.b(new me7((Object) im3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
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
                z3a z3aVar = (z3a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = z3aVar.t0;
                ArrayList arrayList4 = z3aVar.L;
                z3aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        z3aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    kh7.s1(i6).k4(tL_contacts_sponsoredPeers.users, true);
                    kh7.s1(i6).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    z3aVar.f();
                    break;
                }
                break;
            case 10:
                z3a z3aVar2 = (z3a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                z3aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    ak7.a0(z3aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    ef4.g(e, true);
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
                teb tebVar = (teb) this.c;
                mo3[] mo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    tebVar.a(null, null, true);
                    break;
                }
                break;
            case 14:
                boolean[] zArr2 = (boolean[]) this.b;
                lo3 lo3Var = (lo3) this.c;
                mo3[] mo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    lo3Var.a(null, null, true);
                    break;
                }
                break;
            case 15:
                to3 to3Var = (to3) this.b;
                zp3 zp3Var = (zp3) this.c;
                byte[] bArr = new byte[3200];
                while (!to3Var.d) {
                    int read = to3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            ef4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        to3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        zp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 16:
                ((dp3) this.b).c((zn3) this.c);
                break;
            case 17:
                dp3 dp3Var = (dp3) this.b;
                eq3 eq3Var = (eq3) this.c;
                if (dp3Var.G == eq3Var && dp3Var.r == 1) {
                    eq3Var.n();
                    break;
                }
                break;
            case 18:
                ((jg2) this.b).a((zn3) this.c);
                break;
            case 19:
                pl.e3(new en3(this.c, Math.min(DictationLid.k((byte[]) this.b).length, 960000) / 32, (byte) 2));
                break;
            case 20:
                eq3 eq3Var2 = (eq3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!eq3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 21:
                xq3 xq3Var = (xq3) this.b;
                wq3 wq3Var = (wq3) this.c;
                xq3Var.g--;
                SparseIntArray sparseIntArray = xq3Var.b;
                int i10 = sparseIntArray.get(wq3Var.index) - 1;
                int i11 = wq3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    xq3Var.c.remove(wq3Var);
                    xq3Var.a.add(wq3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 22:
                ov3 ov3Var = (ov3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(pl.M(26.0f), pl.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                pl.e3(new ui3(ov3Var, decodeFile, (byte) 23));
                break;
            case 23:
                ((ov3) this.b).setImage((Bitmap) this.c);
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
                yx3 yx3Var = (yx3) this.b;
                e97 e97Var = (e97) this.c;
                bw1 bw1Var = yx3Var.a;
                zbb zbbVar = new zbb(bw1Var.getParentActivity(), yx3Var.a, e97.k1(e97Var.k), null, bw1Var.a0, bw1Var.getResourceProvider());
                boolean X7 = bw1Var.X7();
                zbbVar.g0 = X7;
                zbbVar.h = X7;
                bw1Var.showDialog(zbbVar);
                break;
            case 28:
                ly3 ly3Var = (ly3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ny3 ny3Var = ly3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    ez3 ez3Var = ny3Var.r;
                    int i12 = ez3.y1;
                    kh7.s1(ez3Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    kh7.s1(ez3Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    ak7.a0(ez3Var.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                ly3Var.n = true;
                ly3Var.F();
                break;
            default:
                kh7.s1(((a04) this.b).a.a).w5((TLRPC.EmojiStatus) this.c, null);
                break;
        }
    }
}
