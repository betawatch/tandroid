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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jf3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((kf3) ((e17) this.b).c).i.e((dpf) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                xf3 xf3Var = (xf3) ((b93) this.c).a;
                try {
                    xf3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    xf3Var.l(e);
                    return;
                }
            case 2:
                ((jl3) this.b).m4((mkb) this.c);
                break;
            case 3:
                jl3 jl3Var = (jl3) this.b;
                sy0[] sy0VarArr = (sy0[]) this.c;
                sy0 sy0Var = sy0VarArr[0];
                if (sy0Var != null) {
                    sy0Var.dismiss();
                    sy0VarArr[0] = null;
                }
                pm.i3(new li3(jl3Var, (byte) 27), 300L);
                break;
            case 4:
                jl3 jl3Var2 = (jl3) this.b;
                jl3Var2.getMessagesController().c((ArrayList) this.c, (jl3Var2.b3 == 0 && jl3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                vj3 vj3Var = (vj3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                jl3 jl3Var3 = vj3Var.a;
                jl3Var3.M2 = null;
                jia jiaVar = jl3Var3.L2;
                if (jiaVar != null && jiaVar.h) {
                    jiaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                jk3 jk3Var = (jk3) this.b;
                e[] eVarArr = (e[]) this.c;
                jk3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                uh2 uh2Var = (uh2) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                jl3 jl3Var4 = (jl3) uh2Var.c;
                boolean z = jl3Var4.Q4(jl3Var4.i0[0]) && !jl3Var4.X1;
                jl3Var4.c5(true, true);
                jl3Var4.P2();
                if (z && jl3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((qub) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = jl3Var4.W1.size() - 1; size >= 0; size--) {
                        qub qubVar = (qub) jl3Var4.W1.get(size);
                        if (!(qubVar instanceof gvb) && hashSet.contains(Long.valueOf(qubVar.id)) && jl3Var4.P4(jl3Var4.i0[0], qubVar)) {
                            jl3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        jl3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((qub) arrayList.get(i2)).id;
                    qub qubVar2 = (qub) arrayList.get(i2);
                    if (jl3Var4.getMessagesController().z2(j2) || jl3Var4.getMessagesController().G2(j2)) {
                        gg7 messagesController = jl3Var4.getMessagesController();
                        wi7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new bf2((Object) messagesStorage, j, (Object) new id7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    jl3Var4.getMessagesController().z3(j, 0L);
                    int i3 = qubVar2.top_message;
                    jl3Var4.getMessagesController().u3(j, i3, i3, qubVar2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((uh2) this.b).r0((mf7) this.c);
                break;
            case 9:
                am3 am3Var = (am3) this.b;
                TLObject tLObject = (TLObject) this.c;
                xl3 xl3Var = am3Var.b;
                ArrayList arrayList2 = am3Var.h;
                int i4 = am3Var.a;
                if (tLObject instanceof dhd) {
                    dhd dhdVar = (dhd) tLObject;
                    gg7.w1(i4).o4(dhdVar.users, false);
                    wi7.c0(i4).s1(dhdVar.users, null, false, true);
                    arrayList2.addAll(dhdVar.users);
                    String str = dhdVar.next_offset;
                    am3Var.g = str;
                    am3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    am3Var.f = currentTimeMillis;
                    if (!am3Var.i) {
                        am3Var.i = true;
                        String str2 = am3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = emg.f(i5, 1, ((s8d) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        wi7 c0 = wi7.c0(i4);
                        c0.a.b(new fd7((Object) am3Var, (Object) c0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    am3Var.c = false;
                    xl3Var.run();
                    break;
                } else {
                    am3Var.g = null;
                    am3Var.e = true;
                    am3Var.c = false;
                    xl3Var.run();
                    break;
                }
            case 10:
                in3 in3Var = (in3) this.b;
                View view = (View) this.c;
                in3Var.q0 = false;
                in3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                in3 in3Var2 = (in3) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = in3Var2.w0;
                ArrayList arrayList4 = in3Var2.O;
                in3Var2.W = 0;
                if (tLObject2 instanceof kid) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        in3Var2.f();
                        break;
                    }
                } else if (tLObject2 instanceof jid) {
                    jid jidVar = (jid) tLObject2;
                    gg7.w1(i6).o4(jidVar.users, true);
                    gg7.w1(i6).h4(jidVar.chats, true);
                    arrayList4.addAll(jidVar.peers);
                    in3Var2.f();
                    break;
                }
                break;
            case 12:
                e1a e1aVar = (e1a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                e1aVar.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    wi7.c0(e1aVar.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 13:
                ((on3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((qn3) this.b).f(null, ((zld) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                x9b x9bVar = (x9b) this.c;
                io3[] io3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    x9bVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                ho3 ho3Var = (ho3) this.c;
                io3[] io3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    ho3Var.a(null, null, true);
                    break;
                }
                break;
            case 17:
                oo3 oo3Var = (oo3) this.b;
                wp3 wp3Var = (wp3) this.c;
                byte[] bArr = new byte[3200];
                while (!oo3Var.d) {
                    int read = oo3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            qe4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        oo3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        wp3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((xo3) this.b).c((rn3) this.c);
                break;
            case 19:
                xo3 xo3Var = (xo3) this.b;
                bq3 bq3Var = (bq3) this.c;
                if (xo3Var.J == bq3Var && xo3Var.r == 1) {
                    bq3Var.o();
                    break;
                }
                break;
            case 20:
                ((af2) this.b).a((rn3) this.c);
                break;
            case 21:
                pm.h3(new w03(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 22:
                bq3 bq3Var2 = (bq3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!bq3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                vq3 vq3Var = (vq3) this.b;
                uq3 uq3Var = (uq3) this.c;
                vq3Var.g--;
                SparseIntArray sparseIntArray = vq3Var.b;
                int i10 = sparseIntArray.get(uq3Var.index) - 1;
                int i11 = uq3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    vq3Var.c.remove(uq3Var);
                    vq3Var.a.add(uq3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                kv3 kv3Var = (kv3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(pm.M(26.0f), pm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                pm.h3(new jf3(kv3Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((kv3) this.b).setImage((Bitmap) this.c);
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
                by3 by3Var = (by3) this.b;
                z77 z77Var = (z77) this.c;
                wu1 wu1Var = by3Var.a;
                l7b l7bVar = new l7b(wu1Var.getParentActivity(), by3Var.a, z77.n1(z77Var.k), null, wu1Var.e0, wu1Var.getResourceProvider());
                boolean g8 = wu1Var.g8();
                l7bVar.j0 = g8;
                l7bVar.h = g8;
                wu1Var.showDialog(l7bVar);
                break;
        }
    }
}
