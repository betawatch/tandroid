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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((uj3) ((ea7) this.b).c).i.b((cle) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                ik3 ik3Var = (ik3) ((gk3) this.c).b;
                try {
                    ik3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    ik3Var.l(e);
                    return;
                }
            case 2:
                ((yp3) this.b).m4((TLRPC.TL_attachMenuBot) this.c);
                break;
            case 3:
                yp3 yp3Var = (yp3) this.b;
                d01[] d01VarArr = (d01[]) this.c;
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                    d01VarArr[0] = null;
                }
                an.i3(new ym3(yp3Var, (byte) 27), 300L);
                break;
            case 4:
                yp3 yp3Var2 = (yp3) this.b;
                yp3Var2.getMessagesController().c((ArrayList) this.c, (yp3Var2.b3 == 0 && yp3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                ho3 ho3Var = (ho3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                yp3 yp3Var3 = ho3Var.a;
                yp3Var3.M2 = null;
                kwa kwaVar = yp3Var3.L2;
                if (kwaVar != null && kwaVar.h) {
                    kwaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                vo3 vo3Var = (vo3) this.b;
                e[] eVarArr = (e[]) this.c;
                vo3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                pp3 pp3Var = (pp3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                yp3 yp3Var4 = pp3Var.b;
                boolean z = yp3Var4.Q4(yp3Var4.i0[0]) && !yp3Var4.X1;
                yp3Var4.c5(true, true);
                yp3Var4.P2();
                if (z && yp3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((TLRPC.Dialog) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = yp3Var4.W1.size() - 1; size >= 0; size--) {
                        TLRPC.Dialog dialog = (TLRPC.Dialog) yp3Var4.W1.get(size);
                        if (!(dialog instanceof TLRPC.TL_dialogFolder) && hashSet.contains(Long.valueOf(dialog.id)) && yp3Var4.P4(yp3Var4.i0[0], dialog)) {
                            yp3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        yp3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((TLRPC.Dialog) arrayList.get(i2)).id;
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) arrayList.get(i2);
                    if (yp3Var4.getMessagesController().z2(j2) || yp3Var4.getMessagesController().G2(j2)) {
                        wp7 messagesController = yp3Var4.getMessagesController();
                        ms7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new yi2((Object) messagesStorage, j, (Object) new ym7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    yp3Var4.getMessagesController().B3(j, 0L);
                    int i3 = dialog2.top_message;
                    yp3Var4.getMessagesController().w3(j, i3, i3, dialog2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((pp3) this.b).c((cp7) this.c);
                break;
            case 9:
                pq3 pq3Var = (pq3) this.b;
                TLObject tLObject = (TLObject) this.c;
                mq3 mq3Var = pq3Var.b;
                ArrayList arrayList2 = pq3Var.h;
                int i4 = pq3Var.a;
                if (tLObject instanceof dhc) {
                    dhc dhcVar = (dhc) tLObject;
                    wp7.w1(i4).q4(dhcVar.users, false);
                    ms7.b0(i4).r1(dhcVar.users, null, false, true);
                    arrayList2.addAll(dhcVar.users);
                    String str = dhcVar.next_offset;
                    pq3Var.g = str;
                    pq3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    pq3Var.f = currentTimeMillis;
                    if (!pq3Var.i) {
                        pq3Var.i = true;
                        String str2 = pq3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = vsf.f(i5, 1, ((TLRPC.User) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        ms7 b0 = ms7.b0(i4);
                        b0.a.b(new fn7((Object) pq3Var, (Object) b0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    pq3Var.c = false;
                    mq3Var.run();
                    break;
                } else {
                    pq3Var.g = null;
                    pq3Var.e = true;
                    pq3Var.c = false;
                    mq3Var.run();
                    break;
                }
            case 10:
                xr3 xr3Var = (xr3) this.b;
                View view = (View) this.c;
                xr3Var.q0 = false;
                xr3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                xr3 xr3Var2 = (xr3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = xr3Var2.w0;
                ArrayList arrayList4 = xr3Var2.O;
                xr3Var2.W = 0;
                if (tLObject2 instanceof dic) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        xr3Var2.f();
                        break;
                    }
                } else if (tLObject2 instanceof cic) {
                    cic cicVar = (cic) tLObject2;
                    wp7.w1(i6).q4(cicVar.users, true);
                    wp7.w1(i6).j4(cicVar.chats, true);
                    arrayList4.addAll(cicVar.peers);
                    xr3Var2.f();
                    break;
                }
                break;
            case 12:
                eea eeaVar = (eea) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                eeaVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    ms7.b0(eeaVar.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 13:
                ((ds3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((fs3) this.b).d(null, ((ckc) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                tpb tpbVar = (tpb) this.c;
                xs3[] xs3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    tpbVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                ws3 ws3Var = (ws3) this.c;
                xs3[] xs3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    ws3Var.a(null, null, true);
                    break;
                }
                break;
            case 17:
                dt3 dt3Var = (dt3) this.b;
                lu3 lu3Var = (lu3) this.c;
                byte[] bArr = new byte[3200];
                while (!dt3Var.d) {
                    int read = dt3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            lk4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        dt3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        lu3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((mt3) this.b).b((gs3) this.c);
                break;
            case 19:
                mt3 mt3Var = (mt3) this.b;
                qu3 qu3Var = (qu3) this.c;
                if (mt3Var.J == qu3Var && mt3Var.r == 1) {
                    qu3Var.o();
                    break;
                }
                break;
            case 20:
                ((xi2) this.b).a((gs3) this.c);
                break;
            case 21:
                an.h3(new e53(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 22:
                qu3 qu3Var2 = (qu3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!qu3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                kv3 kv3Var = (kv3) this.b;
                jv3 jv3Var = (jv3) this.c;
                kv3Var.g--;
                SparseIntArray sparseIntArray = kv3Var.b;
                int i10 = sparseIntArray.get(jv3Var.index) - 1;
                int i11 = jv3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    kv3Var.c.remove(jv3Var);
                    kv3Var.a.add(jv3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                zz3 zz3Var = (zz3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(an.M(26.0f), an.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                an.h3(new tj3(zz3Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((zz3) this.b).setImage((Bitmap) this.c);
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
                s24 s24Var = (s24) this.b;
                hh7 hh7Var = (hh7) this.c;
                qx1 qx1Var = s24Var.a;
                cnb cnbVar = new cnb(qx1Var.getParentActivity(), s24Var.a, hh7.n1(hh7Var.k), null, qx1Var.e0, qx1Var.getResourceProvider());
                boolean g8 = qx1Var.g8();
                cnbVar.j0 = g8;
                cnbVar.h = g8;
                qx1Var.showDialog(cnbVar);
                break;
        }
    }
}
