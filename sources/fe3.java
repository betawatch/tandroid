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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fe3(Object obj, Object obj2, byte b) {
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
                me3 me3Var = (me3) ((wbd) this.c).b;
                try {
                    me3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    me3Var.l(e);
                    return;
                }
            case 1:
                ((dk3) this.b).d4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 2:
                dk3 dk3Var = (dk3) this.b;
                nx0[] nx0VarArr = (nx0[]) this.c;
                nx0 nx0Var = nx0VarArr[0];
                if (nx0Var != null) {
                    nx0Var.dismiss();
                    nx0VarArr[0] = null;
                }
                gl.e3(new ah3(dk3Var, (byte) 27), 300L);
                break;
            case 3:
                dk3 dk3Var2 = (dk3) this.b;
                dk3Var2.getMessagesController().c((ArrayList) this.c, (dk3Var2.Y2 == 0 && dk3Var2.a3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 4:
                li3 li3Var = (li3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                dk3 dk3Var3 = li3Var.a;
                dk3Var3.J2 = null;
                fha fhaVar = dk3Var3.I2;
                if (fhaVar != null && fhaVar.h) {
                    fhaVar.e(charSequence, false);
                    break;
                }
                break;
            case 5:
                zi3 zi3Var = (zi3) this.b;
                e[] eVarArr = (e[]) this.c;
                zi3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 6:
                uj3 uj3Var = (uj3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                dk3 dk3Var4 = uj3Var.b;
                boolean z = dk3Var4.H4(dk3Var4.f0[0]) && !dk3Var4.U1;
                dk3Var4.T4(true, true);
                dk3Var4.H2();
                if (z && dk3Var4.T1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = dk3Var4.T1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) dk3Var4.T1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && dk3Var4.G4(dk3Var4.f0[0], dialog)) {
                            dk3Var4.T1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        dk3Var4.f0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (dk3Var4.getMessagesController().v2(j2) || dk3Var4.getMessagesController().C2(j2)) {
                        ce7 messagesController = dk3Var4.getMessagesController();
                        rg7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.c(new df2((Object) messagesStorage, j, (Object) new fb7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    dk3Var4.getMessagesController().w3(j, 0L);
                    int i3 = dialog2.top_message;
                    dk3Var4.getMessagesController().r3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 7:
                ((uj3) this.b).c((id7) this.c);
                break;
            case 8:
                vk3 vk3Var = (vk3) this.b;
                TLObject tLObject = (TLObject) this.c;
                rk3 rk3Var = vk3Var.b;
                ArrayList arrayList2 = vk3Var.h;
                int i4 = vk3Var.a;
                if (tLObject instanceof TL_bots.popularAppBots) {
                    TL_bots.popularAppBots popularappbots = (TL_bots.popularAppBots) tLObject;
                    ce7.s1(i4).j4(popularappbots.users, false);
                    rg7.a0(i4).n1(popularappbots.users, null, false, true);
                    arrayList2.addAll(popularappbots.users);
                    String str = popularappbots.next_offset;
                    vk3Var.g = str;
                    vk3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    vk3Var.f = currentTimeMillis;
                    if (!vk3Var.i) {
                        vk3Var.i = true;
                        String str2 = vk3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = a2f.c(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        rg7 a0 = rg7.a0(i4);
                        a0.a.c(new lb7((Object) vk3Var, (Object) a0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    vk3Var.c = false;
                    rk3Var.run();
                    break;
                } else {
                    vk3Var.g = null;
                    vk3Var.e = true;
                    vk3Var.c = false;
                    rk3Var.run();
                    break;
                }
            case 9:
                dm3 dm3Var = (dm3) this.b;
                View view = (View) this.c;
                dm3Var.n0 = false;
                dm3Var.p0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 10:
                sz9 sz9Var = (sz9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = sz9Var.t0;
                ArrayList arrayList4 = sz9Var.L;
                sz9Var.T = 0;
                if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeersEmpty) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        sz9Var.f();
                        break;
                    }
                } else if (tLObject2 instanceof TLRPC.TL_contacts_sponsoredPeers) {
                    TLRPC.TL_contacts_sponsoredPeers tL_contacts_sponsoredPeers = (TLRPC.TL_contacts_sponsoredPeers) tLObject2;
                    ce7.s1(i6).j4(tL_contacts_sponsoredPeers.users, true);
                    ce7.s1(i6).c4(tL_contacts_sponsoredPeers.chats, true);
                    arrayList4.addAll(tL_contacts_sponsoredPeers.peers);
                    sz9Var.f();
                    break;
                }
                break;
            case 11:
                sz9 sz9Var2 = (sz9) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                sz9Var2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    rg7.a0(sz9Var2.t0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 12:
                ((jm3) this.b).b((ArrayList) this.c);
                break;
            case 13:
                ((lm3) this.b).c(null, ((TLRPC.TL_composedMessageWithAI) this.c).result_text.text);
                break;
            case 14:
                boolean[] zArr = (boolean[]) this.b;
                wm3 wm3Var = (wm3) this.c;
                xm3[] xm3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    wm3Var.a(null, null, true);
                    break;
                }
                break;
            case 15:
                boolean[] zArr2 = (boolean[]) this.b;
                y9b y9bVar = (y9b) this.c;
                xm3[] xm3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    y9bVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                cn3 cn3Var = (cn3) this.b;
                ho3 ho3Var = (ho3) this.c;
                byte[] bArr = new byte[3200];
                while (!cn3Var.d) {
                    int read = cn3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            Log.d("Dictation", "audio read " + read);
                            break;
                        }
                    } else {
                        cn3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        ho3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 17:
                ((ln3) this.b).c((mm3) this.c);
                break;
            case 18:
                ln3 ln3Var = (ln3) this.b;
                mo3 mo3Var = (mo3) this.c;
                if (ln3Var.G == mo3Var && ln3Var.r == 1) {
                    mo3Var.l();
                    break;
                }
                break;
            case 19:
                ((cf2) this.b).a((mm3) this.c);
                break;
            case 20:
                gl.d3(new rl3(this.c, DictationLid.k((byte[]) this.b).length / 32, (byte) 2));
                break;
            case 21:
                mo3 mo3Var2 = (mo3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!mo3Var2.h) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                fp3 fp3Var = (fp3) this.b;
                ep3 ep3Var = (ep3) this.c;
                fp3Var.g--;
                SparseIntArray sparseIntArray = fp3Var.b;
                int i10 = sparseIntArray.get(ep3Var.index) - 1;
                int i11 = ep3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    fp3Var.c.remove(ep3Var);
                    fp3Var.a.add(ep3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 23:
                ut3 ut3Var = (ut3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(gl.M(26.0f), gl.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                gl.d3(new fe3(ut3Var, decodeFile, (byte) 24));
                break;
            case 24:
                ((ut3) this.b).setImage((Bitmap) this.c);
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
                cw3 cw3Var = (cw3) this.b;
                y57 y57Var = (y57) this.c;
                cv1 cv1Var = cw3Var.a;
                i7b i7bVar = new i7b(cv1Var.getParentActivity(), cw3Var.a, y57.j1(y57Var.k), null, cv1Var.a0, cv1Var.getResourceProvider());
                boolean X7 = cv1Var.X7();
                i7bVar.i0 = X7;
                i7bVar.n = X7;
                cv1Var.showDialog(i7bVar);
                break;
            default:
                ow3 ow3Var = (ow3) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                qw3 qw3Var = ow3Var.s;
                if (tLObject3 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject3;
                    ix3 ix3Var = qw3Var.r;
                    int i12 = ix3.C1;
                    ce7.s1(ix3Var.a).j4(tL_contacts_resolvedPeer.users, false);
                    ce7.s1(ix3Var.a).c4(tL_contacts_resolvedPeer.chats, false);
                    rg7.a0(ix3Var.a).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                }
                ow3Var.n = true;
                ow3Var.F();
                break;
        }
    }
}
