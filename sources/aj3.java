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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class aj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((xl3) this.b).e4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 1:
                xl3 xl3Var = (xl3) this.b;
                qy0[] qy0VarArr = (qy0[]) this.c;
                qy0 qy0Var = qy0VarArr[0];
                if (qy0Var != null) {
                    qy0Var.dismiss();
                    qy0VarArr[0] = null;
                }
                ul.f3(new vi3(xl3Var, (byte) 27), 300L);
                break;
            case 2:
                xl3 xl3Var2 = (xl3) this.b;
                xl3Var2.getMessagesController().c((ArrayList) this.c, (xl3Var2.Y2 == 0 && xl3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 3:
                gk3 gk3Var = (gk3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                xl3 xl3Var3 = gk3Var.a;
                xl3Var3.J2 = null;
                zla zlaVar = xl3Var3.I2;
                if (zlaVar != null && zlaVar.h) {
                    zlaVar.e(charSequence, false);
                    break;
                }
                break;
            case 4:
                uk3 uk3Var = (uk3) this.b;
                e[] eVarArr = (e[]) this.c;
                uk3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 5:
                ol3 ol3Var = (ol3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                xl3 xl3Var4 = ol3Var.b;
                boolean z = xl3Var4.I4(xl3Var4.f0[0]) && !xl3Var4.U1;
                xl3Var4.U4(true, true);
                xl3Var4.H2();
                if (z && xl3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = xl3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) xl3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && xl3Var4.H4(xl3Var4.f0[0], dialog)) {
                            xl3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        xl3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (xl3Var4.getMessagesController().v2(j2) || xl3Var4.getMessagesController().C2(j2)) {
                        qh7 messagesController = xl3Var4.getMessagesController();
                        gk7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new pg2((Object) messagesStorage, j, (Object) new ue7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    xl3Var4.getMessagesController().w3(j, 0L);
                    int i3 = dialog2.top_message;
                    xl3Var4.getMessagesController().r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 6:
                ((ol3) this.b).c((wg7) this.c);
                break;
            case 7:
                om3 om3Var = (om3) this.b;
                TLObject tLObject = (TLObject) this.c;
                km3 km3Var = om3Var.b;
                ArrayList arrayList2 = om3Var.h;
                int i4 = om3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    qh7.s1(i4).k4(popularappbots.users, false);
                    gk7.a0(i4).o1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    om3Var.g = str;
                    om3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    om3Var.f = currentTimeMillis;
                    if (!om3Var.i) {
                        om3Var.i = true;
                        String str2 = om3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = o7f.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        gk7 a0 = gk7.a0(i4);
                        a0.a.b(new af7((Object) om3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    om3Var.c = false;
                    km3Var.run();
                    break;
                } else {
                    om3Var.g = null;
                    om3Var.e = true;
                    om3Var.c = false;
                    km3Var.run();
                    break;
                }
            case 8:
                wn3 wn3Var = (wn3) this.b;
                View view = (View) this.c;
                wn3Var.n0 = false;
                wn3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 9:
                j4a j4aVar = (j4a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = j4aVar.t0;
                ArrayList arrayList4 = j4aVar.L;
                j4aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        j4aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    qh7.s1(i6).k4(tL_contacts_sponsoredPeers.users, true);
                    qh7.s1(i6).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    j4aVar.f();
                    break;
                }
                break;
            case 10:
                j4a j4aVar2 = (j4a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                j4aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    gk7.a0(j4aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 11:
                ((co3) this.b).b((ArrayList) this.c);
                break;
            case 12:
                ((eo3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 13:
                boolean[] zArr = (boolean[]) this.b;
                cfb cfbVar = (cfb) this.c;
                so3[] so3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    cfbVar.a(null, null, true);
                    break;
                }
                break;
            case 14:
                boolean[] zArr2 = (boolean[]) this.b;
                ro3 ro3Var = (ro3) this.c;
                so3[] so3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    ro3Var.a(null, null, true);
                    break;
                }
                break;
            case 15:
                zo3 zo3Var = (zo3) this.b;
                eq3 eq3Var = (eq3) this.c;
                byte[] bArr = new byte[3200];
                while (!zo3Var.d) {
                    int read = zo3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            if4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        zo3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        eq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 16:
                ((ip3) this.b).c((fo3) this.c);
                break;
            case 17:
                ip3 ip3Var = (ip3) this.b;
                jq3 jq3Var = (jq3) this.c;
                if (ip3Var.G == jq3Var && ip3Var.r == 1) {
                    jq3Var.n();
                    break;
                }
                break;
            case 18:
                ((og2) this.b).a((fo3) this.c);
                break;
            case 19:
                ul.e3(new kn3(this.c, Math.min(DictationLid.k((byte[]) this.b).length, 960000) / 32, (byte) 2));
                break;
            case 20:
                jq3 jq3Var2 = (jq3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!jq3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 21:
                cr3 cr3Var = (cr3) this.b;
                br3 br3Var = (br3) this.c;
                cr3Var.g--;
                SparseIntArray sparseIntArray = cr3Var.b;
                int i10 = sparseIntArray.get(br3Var.index) - 1;
                int i11 = br3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    cr3Var.c.remove(br3Var);
                    cr3Var.a.add(br3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 22:
                sv3 sv3Var = (sv3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(ul.M(26.0f), ul.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                ul.e3(new aj3(sv3Var, decodeFile, (byte) 23));
                break;
            case 23:
                ((sv3) this.b).setImage((Bitmap) this.c);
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
                cy3 cy3Var = (cy3) this.b;
                k97 k97Var = (k97) this.c;
                gw1 gw1Var = cy3Var.a;
                icb icbVar = new icb(gw1Var.getParentActivity(), cy3Var.a, k97.k1(k97Var.k), null, gw1Var.a0, gw1Var.getResourceProvider());
                boolean X7 = gw1Var.X7();
                icbVar.g0 = X7;
                icbVar.h = X7;
                gw1Var.showDialog(icbVar);
                break;
            case 28:
                py3 py3Var = (py3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ry3 ry3Var = py3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    iz3 iz3Var = ry3Var.r;
                    int i12 = iz3.y1;
                    qh7.s1(iz3Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    qh7.s1(iz3Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    gk7.a0(iz3Var.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                py3Var.n = true;
                py3Var.F();
                break;
            default:
                qh7.s1(((e04) this.b).a.a).w5((TLRPC.EmojiStatus) this.c, null);
                break;
        }
    }
}
