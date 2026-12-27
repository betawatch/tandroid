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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((vj3) ((sa7) this.b).c).i.b((rme) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                jk3 jk3Var = (jk3) ((hk3) this.c).b;
                try {
                    jk3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    jk3Var.l(e);
                    return;
                }
            case 2:
                ((zp3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 3:
                zp3 zp3Var = (zp3) this.b;
                d01[] d01VarArr = (d01[]) this.c;
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    d01VarArr[0] = null;
                }
                an.i3(new zm3(zp3Var, (byte) 27), 300L);
                break;
            case 4:
                zp3 zp3Var2 = (zp3) this.b;
                zp3Var2.getMessagesController().c((ArrayList) this.c, (zp3Var2.b3 == 0 && zp3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                io3 io3Var = (io3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                zp3 zp3Var3 = io3Var.a;
                zp3Var3.M2 = null;
                kxa kxaVar = zp3Var3.L2;
                if (kxaVar != null && kxaVar.h) {
                    kxaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                wo3 wo3Var = (wo3) this.b;
                e[] eVarArr = (e[]) this.c;
                wo3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                qp3 qp3Var = (qp3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                zp3 zp3Var4 = qp3Var.b;
                boolean z = zp3Var4.Q4(zp3Var4.i0[0]) && !zp3Var4.X1;
                zp3Var4.c5(true, true);
                zp3Var4.P2();
                if (z && zp3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = zp3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) zp3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && zp3Var4.P4(zp3Var4.i0[0], dialog)) {
                            zp3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        zp3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (zp3Var4.getMessagesController().z2(j2) || zp3Var4.getMessagesController().G2(j2)) {
                        kq7 messagesController = zp3Var4.getMessagesController();
                        at7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new zi2((Object) messagesStorage, j, (Object) new nn7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    zp3Var4.getMessagesController().B3(j, 0L);
                    int i3 = dialog2.top_message;
                    zp3Var4.getMessagesController().w3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((qp3) this.b).c((qp7) this.c);
                break;
            case 9:
                qq3 qq3Var = (qq3) this.b;
                TLObject tLObject = (TLObject) this.c;
                nq3 nq3Var = qq3Var.b;
                ArrayList arrayList2 = qq3Var.h;
                int i4 = qq3Var.a;
                if (tLObject instanceof lic) {
                    lic licVar = (lic) tLObject;
                    kq7.w1(i4).q4(licVar.users, false);
                    at7.b0(i4).r1(licVar.users, null, false, true);
                    arrayList2.addAll(licVar.users);
                    String str = licVar.next_offset;
                    qq3Var.g = str;
                    qq3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    qq3Var.f = currentTimeMillis;
                    if (!qq3Var.i) {
                        qq3Var.i = true;
                        String str2 = qq3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = kuf.f(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        at7 b0 = at7.b0(i4);
                        b0.a.b(new un7((Object) qq3Var, (Object) b0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    qq3Var.c = false;
                    nq3Var.run();
                    break;
                } else {
                    qq3Var.g = null;
                    qq3Var.e = true;
                    qq3Var.c = false;
                    nq3Var.run();
                    break;
                }
            case 10:
                yr3 yr3Var = (yr3) this.b;
                View view = (View) this.c;
                yr3Var.q0 = false;
                yr3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                yr3 yr3Var2 = (yr3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = yr3Var2.w0;
                ArrayList arrayList4 = yr3Var2.O;
                yr3Var2.W = 0;
                if (tLObject2 instanceof ljc) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        yr3Var2.f();
                        break;
                    }
                } else if (tLObject2 instanceof kjc) {
                    kjc kjcVar = (kjc) tLObject2;
                    kq7.w1(i6).q4(kjcVar.users, true);
                    kq7.w1(i6).j4(kjcVar.chats, true);
                    arrayList4.addAll(kjcVar.peers);
                    yr3Var2.f();
                    break;
                }
                break;
            case 12:
                dfa dfaVar = (dfa) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                dfaVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    at7.b0(dfaVar.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 13:
                ((es3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((gs3) this.b).d(null, ((klc) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                sqb sqbVar = (sqb) this.c;
                ys3[] ys3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    sqbVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                xs3 xs3Var = (xs3) this.c;
                ys3[] ys3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    xs3Var.a(null, null, true);
                    break;
                }
                break;
            case 17:
                et3 et3Var = (et3) this.b;
                mu3 mu3Var = (mu3) this.c;
                byte[] bArr = new byte[3200];
                while (!et3Var.d) {
                    int read = et3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            mk4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        et3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        mu3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((nt3) this.b).b((hs3) this.c);
                break;
            case 19:
                nt3 nt3Var = (nt3) this.b;
                ru3 ru3Var = (ru3) this.c;
                if (nt3Var.J == ru3Var && nt3Var.r == 1) {
                    ru3Var.o();
                    break;
                }
                break;
            case 20:
                ((yi2) this.b).a((hs3) this.c);
                break;
            case 21:
                an.h3(new f53(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 22:
                ru3 ru3Var2 = (ru3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!ru3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                lv3 lv3Var = (lv3) this.b;
                kv3 kv3Var = (kv3) this.c;
                lv3Var.g--;
                SparseIntArray sparseIntArray = lv3Var.b;
                int i10 = sparseIntArray.get(kv3Var.index) - 1;
                int i11 = kv3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    lv3Var.c.remove(kv3Var);
                    lv3Var.a.add(kv3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                a04 a04Var = (a04) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(an.M(26.0f), an.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                an.h3(new uj3(a04Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((a04) this.b).setImage((Bitmap) this.c);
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
                t24 t24Var = (t24) this.b;
                vh7 vh7Var = (vh7) this.c;
                rx1 rx1Var = t24Var.a;
                bob bobVar = new bob(rx1Var.getParentActivity(), t24Var.a, vh7.n1(vh7Var.k), null, rx1Var.e0, rx1Var.getResourceProvider());
                boolean g8 = rx1Var.g8();
                bobVar.j0 = g8;
                bobVar.h = g8;
                rx1Var.showDialog(bobVar);
                break;
        }
    }
}
