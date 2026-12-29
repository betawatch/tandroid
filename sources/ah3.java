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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ah3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j;
        switch (this.a) {
            case 0:
                ((bh3) ((gj2) this.b).c).i.e((ahf) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                oh3 oh3Var = (oh3) ((be3) this.c).b;
                try {
                    oh3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    oh3Var.l(e);
                    return;
                }
            case 2:
                ((an3) this.b).m4((wrb) this.c);
                break;
            case 3:
                an3 an3Var = (an3) this.b;
                dz0[] dz0VarArr = (dz0[]) this.c;
                dz0 dz0Var = dz0VarArr[0];
                if (dz0Var != null) {
                    dz0Var.dismiss();
                    dz0VarArr[0] = null;
                }
                nm.i3(new ck3(an3Var, (byte) 27), 300L);
                break;
            case 4:
                an3 an3Var2 = (an3) this.b;
                an3Var2.getMessagesController().c((ArrayList) this.c, (an3Var2.b3 == 0 && an3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                ll3 ll3Var = (ll3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                an3 an3Var3 = ll3Var.a;
                an3Var3.M2 = null;
                voa voaVar = an3Var3.L2;
                if (voaVar != null && voaVar.h) {
                    voaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                zl3 zl3Var = (zl3) this.b;
                e[] eVarArr = (e[]) this.c;
                zl3Var.b.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                rm3 rm3Var = (rm3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                an3 an3Var4 = rm3Var.b;
                boolean z = an3Var4.Q4(an3Var4.i0[0]) && !an3Var4.X1;
                an3Var4.c5(true, true);
                an3Var4.P2();
                if (z && an3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((g0c) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = an3Var4.W1.size() - 1; size >= 0; size--) {
                        g0c g0cVar = (g0c) an3Var4.W1.get(size);
                        if (!(g0cVar instanceof s0c) && hashSet.contains(Long.valueOf(g0cVar.id)) && an3Var4.P4(an3Var4.i0[0], g0cVar)) {
                            an3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        an3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((g0c) arrayList.get(i2)).id;
                    g0c g0cVar2 = (g0c) arrayList.get(i2);
                    if (an3Var4.getMessagesController().z2(j2) || an3Var4.getMessagesController().G2(j2)) {
                        mk7 messagesController = an3Var4.getMessagesController();
                        cn7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new og2((Object) messagesStorage, j, (Object) new ih7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    an3Var4.getMessagesController().z3(j, 0L);
                    int i3 = g0cVar2.top_message;
                    an3Var4.getMessagesController().u3(j, i3, i3, g0cVar2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((rm3) this.b).b((sj7) this.c);
                break;
            case 9:
                rn3 rn3Var = (rn3) this.b;
                TLObject tLObject = (TLObject) this.c;
                on3 on3Var = rn3Var.b;
                ArrayList arrayList2 = rn3Var.h;
                int i4 = rn3Var.a;
                if (tLObject instanceof b9d) {
                    b9d b9dVar = (b9d) tLObject;
                    mk7.w1(i4).o4(b9dVar.users, false);
                    cn7.c0(i4).s1(b9dVar.users, null, false, true);
                    arrayList2.addAll(b9dVar.users);
                    String str = b9dVar.next_offset;
                    rn3Var.g = str;
                    rn3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    rn3Var.f = currentTimeMillis;
                    if (!rn3Var.i) {
                        rn3Var.i = true;
                        String str2 = rn3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = zkg.f(i5, 1, ((k2d) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        cn7 c0 = cn7.c0(i4);
                        c0.a.b(new sh7((Object) rn3Var, (Object) c0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    rn3Var.c = false;
                    on3Var.run();
                    break;
                } else {
                    rn3Var.g = null;
                    rn3Var.e = true;
                    rn3Var.c = false;
                    on3Var.run();
                    break;
                }
            case 10:
                yo3 yo3Var = (yo3) this.b;
                View view = (View) this.c;
                yo3Var.q0 = false;
                yo3Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                e7a e7aVar = (e7a) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = e7aVar.w0;
                ArrayList arrayList4 = e7aVar.O;
                e7aVar.W = 0;
                if (tLObject2 instanceof iad) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        e7aVar.f();
                        break;
                    }
                } else if (tLObject2 instanceof had) {
                    had hadVar = (had) tLObject2;
                    mk7.w1(i6).o4(hadVar.users, true);
                    mk7.w1(i6).h4(hadVar.chats, true);
                    arrayList4.addAll(hadVar.peers);
                    e7aVar.f();
                    break;
                }
                break;
            case 12:
                e7a e7aVar2 = (e7a) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                e7aVar2.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    cn7.c0(e7aVar2.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 13:
                ((ep3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((gp3) this.b).d(null, ((sdd) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                bhb bhbVar = (bhb) this.c;
                yp3[] yp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    bhbVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                xp3 xp3Var = (xp3) this.c;
                yp3[] yp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    xp3Var.a(null, null, true);
                    break;
                }
                break;
            case 17:
                eq3 eq3Var = (eq3) this.b;
                mr3 mr3Var = (mr3) this.c;
                byte[] bArr = new byte[3200];
                while (!eq3Var.d) {
                    int read = eq3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            ug4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        eq3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        mr3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((nq3) this.b).b((hp3) this.c);
                break;
            case 19:
                nq3 nq3Var = (nq3) this.b;
                rr3 rr3Var = (rr3) this.c;
                if (nq3Var.J == rr3Var && nq3Var.r == 1) {
                    rr3Var.o();
                    break;
                }
                break;
            case 20:
                ((ng2) this.b).a((hp3) this.c);
                break;
            case 21:
                nm.h3(new l23(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 22:
                rr3 rr3Var2 = (rr3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!rr3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                ls3 ls3Var = (ls3) this.b;
                ks3 ks3Var = (ks3) this.c;
                ls3Var.g--;
                SparseIntArray sparseIntArray = ls3Var.b;
                int i10 = sparseIntArray.get(ks3Var.index) - 1;
                int i11 = ks3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    ls3Var.c.remove(ks3Var);
                    ls3Var.a.add(ks3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                ax3 ax3Var = (ax3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                nm.h3(new ah3(ax3Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((ax3) this.b).setImage((Bitmap) this.c);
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
                sz3 sz3Var = (sz3) this.b;
                dc7 dc7Var = (dc7) this.c;
                yv1 yv1Var = sz3Var.a;
                meb mebVar = new meb(yv1Var.getParentActivity(), sz3Var.a, dc7.o1(dc7Var.k), null, yv1Var.e0, yv1Var.getResourceProvider());
                boolean g8 = yv1Var.g8();
                mebVar.j0 = g8;
                mebVar.h = g8;
                yv1Var.showDialog(mebVar);
                break;
        }
    }
}
