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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ie3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ie3(Object obj, Object obj2, byte b) {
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
                pe3 pe3Var = (pe3) ((pdd) this.c).b;
                try {
                    pe3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    pe3Var.l(e);
                    return;
                }
            case 1:
                ((gk3) this.b).d4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 2:
                gk3 gk3Var = (gk3) this.b;
                nx0[] nx0VarArr = (nx0[]) this.c;
                nx0 nx0Var = nx0VarArr[0];
                if (nx0Var != null) {
                    nx0Var.dismiss();
                    nx0VarArr[0] = null;
                }
                hl.e3(new dh3(gk3Var, (byte) 27), 300L);
                break;
            case 3:
                gk3 gk3Var2 = (gk3) this.b;
                gk3Var2.getMessagesController().c((ArrayList) this.c, (gk3Var2.Y2 == 0 && gk3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 4:
                oi3 oi3Var = (oi3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                gk3 gk3Var3 = oi3Var.a;
                gk3Var3.J2 = null;
                lia liaVar = gk3Var3.I2;
                if (liaVar != null && liaVar.h) {
                    liaVar.e(charSequence, false);
                    break;
                }
                break;
            case 5:
                cj3 cj3Var = (cj3) this.b;
                e[] eVarArr = (e[]) this.c;
                cj3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 6:
                wj3 wj3Var = (wj3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                gk3 gk3Var4 = wj3Var.b;
                boolean z = gk3Var4.H4(gk3Var4.f0[0]) && !gk3Var4.U1;
                gk3Var4.T4(true, true);
                gk3Var4.H2();
                if (z && gk3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = gk3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) gk3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && gk3Var4.G4(gk3Var4.f0[0], dialog)) {
                            gk3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        gk3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (gk3Var4.getMessagesController().v2(j2) || gk3Var4.getMessagesController().C2(j2)) {
                        ef7 messagesController = gk3Var4.getMessagesController();
                        uh7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new ef2((Object) messagesStorage, j, (Object) new hc7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    gk3Var4.getMessagesController().w3(j, 0L);
                    int i3 = dialog2.top_message;
                    gk3Var4.getMessagesController().r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 7:
                ((wj3) this.b).c((ke7) this.c);
                break;
            case 8:
                xk3 xk3Var = (xk3) this.b;
                TLObject tLObject = (TLObject) this.c;
                tk3 tk3Var = xk3Var.b;
                ArrayList arrayList2 = xk3Var.h;
                int i4 = xk3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ef7.s1(i4).j4(popularappbots.users, false);
                    uh7.a0(i4).n1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    xk3Var.g = str;
                    xk3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    xk3Var.f = currentTimeMillis;
                    if (!xk3Var.i) {
                        xk3Var.i = true;
                        String str2 = xk3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = rse.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        uh7 a0 = uh7.a0(i4);
                        a0.a.c(new nc7((Object) xk3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    xk3Var.c = false;
                    tk3Var.run();
                    break;
                } else {
                    xk3Var.g = null;
                    xk3Var.e = true;
                    xk3Var.c = false;
                    tk3Var.run();
                    break;
                }
            case 9:
                fm3 fm3Var = (fm3) this.b;
                View view = (View) this.c;
                fm3Var.n0 = false;
                fm3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 10:
                z0a z0aVar = (z0a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = z0aVar.t0;
                ArrayList arrayList4 = z0aVar.L;
                z0aVar.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        z0aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    ef7.s1(i6).j4(tL_contacts_sponsoredPeers.users, true);
                    ef7.s1(i6).c4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    z0aVar.f();
                    break;
                }
                break;
            case 11:
                z0a z0aVar2 = (z0a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                z0aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    uh7.a0(z0aVar2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            case 12:
                ((lm3) this.b).b((ArrayList) this.c);
                break;
            case 13:
                ((nm3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 14:
                boolean[] zArr = (boolean[]) this.b;
                fbb fbbVar = (fbb) this.c;
                an3[] an3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    fbbVar.a(null, null, true);
                    break;
                }
                break;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                zm3 zm3Var = (zm3) this.c;
                an3[] an3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    zm3Var.a(null, null, true);
                    break;
                }
                break;
            case 16:
                fn3 fn3Var = (fn3) this.b;
                ko3 ko3Var = (ko3) this.c;
                byte[] bArr = new byte[3200];
                while (!fn3Var.d) {
                    int read = fn3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            Log.d("Dictation", "audio read " + read);
                            break;
                        }
                    } else {
                        fn3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        ko3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 17:
                ((on3) this.b).c((om3) this.c);
                break;
            case 18:
                on3 on3Var = (on3) this.b;
                po3 po3Var = (po3) this.c;
                if (on3Var.G == po3Var && on3Var.r == 1) {
                    po3Var.l();
                    break;
                }
                break;
            case 19:
                ((df2) this.b).a((om3) this.c);
                break;
            case 20:
                hl.d3(new tl3(this.c, DictationLid.k((byte[]) this.b).length / 32, (byte) 2));
                break;
            case 21:
                po3 po3Var2 = (po3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!po3Var2.h) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                ip3 ip3Var = (ip3) this.b;
                hp3 hp3Var = (hp3) this.c;
                ip3Var.g--;
                SparseIntArray sparseIntArray = ip3Var.b;
                int i10 = sparseIntArray.get(hp3Var.index) - 1;
                int i11 = hp3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    ip3Var.c.remove(hp3Var);
                    ip3Var.a.add(hp3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 23:
                yt3 yt3Var = (yt3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(hl.M(26.0f), hl.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                hl.d3(new ie3(yt3Var, decodeFile, (byte) 24));
                break;
            case 24:
                ((yt3) this.b).setImage((Bitmap) this.c);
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
                fw3 fw3Var = (fw3) this.b;
                a77 a77Var = (a77) this.c;
                cv1 cv1Var = fw3Var.a;
                p8b p8bVar = new p8b(cv1Var.getParentActivity(), fw3Var.a, a77.j1(a77Var.k), null, cv1Var.a0, cv1Var.getResourceProvider());
                boolean W7 = cv1Var.W7();
                p8bVar.i0 = W7;
                p8bVar.n = W7;
                cv1Var.showDialog(p8bVar);
                break;
            default:
                rw3 rw3Var = (rw3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                tw3 tw3Var = rw3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    lx3 lx3Var = tw3Var.r;
                    int i12 = lx3.C1;
                    ef7.s1(lx3Var.a).j4(tL_contacts_resolvedPeer.users, false);
                    ef7.s1(lx3Var.a).c4(tL_contacts_resolvedPeer.chats, false);
                    uh7.a0(lx3Var.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                rw3Var.n = true;
                rw3Var.F();
                break;
        }
    }
}
