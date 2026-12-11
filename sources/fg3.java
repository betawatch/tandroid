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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fg3(Object obj, Object obj2, byte b) {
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
                mg3 mg3Var = (mg3) ((a55) this.c).a;
                try {
                    mg3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    mg3Var.l(e);
                    return;
                }
            case 1:
                ((am3) this.b).f4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 2:
                am3 am3Var = (am3) this.b;
                vy0[] vy0VarArr = (vy0[]) this.c;
                vy0 vy0Var = vy0VarArr[0];
                if (vy0Var != null) {
                    vy0Var.dismiss();
                    vy0VarArr[0] = null;
                }
                am.g3(new aj3(am3Var, (byte) 27), 300L);
                break;
            case 3:
                am3 am3Var2 = (am3) this.b;
                am3Var2.getMessagesController().c((ArrayList) this.c, (am3Var2.Y2 == 0 && am3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 4:
                jk3 jk3Var = (jk3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                am3 am3Var3 = jk3Var.a;
                am3Var3.J2 = null;
                oma omaVar = am3Var3.I2;
                if (omaVar != null && omaVar.h) {
                    omaVar.e(charSequence, false);
                    break;
                }
                break;
            case 5:
                xk3 xk3Var = (xk3) this.b;
                e[] eVarArr = (e[]) this.c;
                xk3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 6:
                rl3 rl3Var = (rl3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                am3 am3Var4 = rl3Var.b;
                boolean z = am3Var4.J4(am3Var4.f0[0]) && !am3Var4.U1;
                am3Var4.V4(true, true);
                am3Var4.I2();
                if (z && am3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = am3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) am3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && am3Var4.I4(am3Var4.f0[0], dialog)) {
                            am3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        am3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (am3Var4.getMessagesController().v2(j) || am3Var4.getMessagesController().C2(j)) {
                        li7 messagesController = am3Var4.getMessagesController();
                        zk7 messagesStorage = messagesController.getMessagesStorage();
                        nf7 nf7Var = new nf7(messagesController, j);
                        cr3 cr3Var = messagesStorage.a;
                        sg2 sg2Var = new sg2((Object) messagesStorage, j, (Object) nf7Var, (byte) 5);
                        j = j;
                        cr3Var.b(sg2Var);
                    }
                    am3Var4.getMessagesController().w3(j, 0L);
                    li7 messagesController2 = am3Var4.getMessagesController();
                    int i3 = dialog2.top_message;
                    messagesController2.r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 7:
                ((rl3) this.b).c((qh7) this.c);
                break;
            case 8:
                rm3 rm3Var = (rm3) this.b;
                TLObject tLObject = (TLObject) this.c;
                nm3 nm3Var = rm3Var.b;
                ArrayList arrayList2 = rm3Var.h;
                int i4 = rm3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    li7.s1(i4).k4(popularappbots.users, false);
                    zk7.a0(i4).o1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    rm3Var.g = str;
                    rm3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    rm3Var.f = currentTimeMillis;
                    if (!rm3Var.i) {
                        rm3Var.i = true;
                        String str2 = rm3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = z7f.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        zk7 a0 = zk7.a0(i4);
                        a0.a.b(new tf7((Object) rm3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    rm3Var.c = false;
                    nm3Var.run();
                    break;
                } else {
                    rm3Var.g = null;
                    rm3Var.e = true;
                    rm3Var.c = false;
                    nm3Var.run();
                    break;
                }
            case 9:
                yn3 yn3Var = (yn3) this.b;
                View view = (View) this.c;
                yn3Var.n0 = false;
                yn3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 10:
                v4a v4aVar = (v4a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = v4aVar.t0;
                ArrayList arrayList4 = v4aVar.L;
                v4aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        v4aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    li7.s1(i6).k4(tL_contacts_sponsoredPeers.users, true);
                    li7.s1(i6).d4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    v4aVar.f();
                    break;
                }
                break;
            case 11:
                v4a v4aVar2 = (v4a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                v4aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    zk7.a0(v4aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 12:
                ((eo3) this.b).b((ArrayList) this.c);
                break;
            case 13:
                ((go3) this.b).d(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 14:
                boolean[] zArr = (boolean[]) this.b;
                sfb sfbVar = (sfb) this.c;
                uo3[] uo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    sfbVar.a(null, null, true);
                    break;
                }
                break;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                to3 to3Var = (to3) this.c;
                uo3[] uo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    to3Var.a(null, null, true);
                    break;
                }
                break;
            case 16:
                bp3 bp3Var = (bp3) this.b;
                gq3 gq3Var = (gq3) this.c;
                byte[] bArr = new byte[3200];
                while (!bp3Var.d) {
                    int read = bp3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            lf4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        bp3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        gq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 17:
                ((kp3) this.b).c((ho3) this.c);
                break;
            case 18:
                kp3 kp3Var = (kp3) this.b;
                lq3 lq3Var = (lq3) this.c;
                if (kp3Var.G == lq3Var && kp3Var.r == 1) {
                    lq3Var.n();
                    break;
                }
                break;
            case 19:
                ((rg2) this.b).a((ho3) this.c);
                break;
            case 20:
                am.f3(new t23((xkc) this.c, Math.min(DictationLid.k((byte[]) this.b).length, 960000) / 32, b));
                break;
            case 21:
                lq3 lq3Var2 = (lq3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!lq3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                er3 er3Var = (er3) this.b;
                dr3 dr3Var = (dr3) this.c;
                er3Var.g--;
                SparseIntArray sparseIntArray = er3Var.b;
                int i10 = sparseIntArray.get(dr3Var.index) - 1;
                int i11 = dr3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    er3Var.c.remove(dr3Var);
                    er3Var.a.add(dr3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 23:
                uv3 uv3Var = (uv3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(am.M(26.0f), am.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                am.f3(new fg3(uv3Var, decodeFile, (byte) 24));
                break;
            case 24:
                ((uv3) this.b).setImage((Bitmap) this.c);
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
                ey3 ey3Var = (ey3) this.b;
                ca7 ca7Var = (ca7) this.c;
                hw1 hw1Var = ey3Var.a;
                adb adbVar = new adb(hw1Var.getParentActivity(), ey3Var.a, ca7.k1(ca7Var.k), null, hw1Var.a0, hw1Var.getResourceProvider());
                boolean Y7 = hw1Var.Y7();
                adbVar.g0 = Y7;
                adbVar.h = Y7;
                hw1Var.showDialog(adbVar);
                break;
            default:
                ry3 ry3Var = (ry3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ty3 ty3Var = ry3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    kz3 kz3Var = ty3Var.r;
                    int i12 = kz3.y1;
                    li7.s1(kz3Var.a).k4(tL_contacts_resolvedPeer.users, false);
                    li7.s1(kz3Var.a).d4(tL_contacts_resolvedPeer.chats, false);
                    zk7.a0(kz3Var.a).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                ry3Var.n = true;
                ry3Var.F();
                break;
        }
    }
}
