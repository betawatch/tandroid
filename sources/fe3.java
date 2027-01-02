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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                ((ge3) ((yg2) this.b).c).i.h((bpf) this.c);
                break;
            case 1:
                Callable callable = (Callable) this.b;
                ue3 ue3Var = (ue3) ((se3) this.c).b;
                try {
                    ue3Var.k(callable.call());
                    break;
                } catch (Exception e) {
                    ue3Var.l(e);
                    return;
                }
            case 2:
                ((dk3) this.b).m4((efb) this.c);
                break;
            case 3:
                dk3 dk3Var = (dk3) this.b;
                ny0[] ny0VarArr = (ny0[]) this.c;
                ny0 ny0Var = ny0VarArr[0];
                if (ny0Var != null) {
                    ny0Var.dismiss();
                    ny0VarArr[0] = null;
                }
                pm.i3(new ih3(dk3Var, (byte) 27), 300L);
                break;
            case 4:
                dk3 dk3Var2 = (dk3) this.b;
                dk3Var2.getMessagesController().c((ArrayList) this.c, (dk3Var2.b3 == 0 && dk3Var2.d3 == 0) ? 0 : 1, -1, null, 0L);
                break;
            case 5:
                ri3 ri3Var = (ri3) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                dk3 dk3Var3 = ri3Var.a;
                dk3Var3.M2 = null;
                tda tdaVar = dk3Var3.L2;
                if (tdaVar != null && tdaVar.h) {
                    tdaVar.e(charSequence, false);
                    break;
                }
                break;
            case 6:
                xy6 xy6Var = (xy6) this.b;
                e[] eVarArr = (e[]) this.c;
                ((dk3) xy6Var.c).removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                    break;
                } else {
                    eVarArr[0].finishFragment();
                    break;
                }
            case 7:
                nf3 nf3Var = (nf3) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                dk3 dk3Var4 = (dk3) nf3Var.c;
                boolean z = dk3Var4.Q4(dk3Var4.i0[0]) && !dk3Var4.X1;
                dk3Var4.c5(true, true);
                dk3Var4.P2();
                if (z && dk3Var4.W1 != null) {
                    HashSet hashSet = new HashSet();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(Long.valueOf(((krb) arrayList.get(i)).id));
                    }
                    boolean z2 = false;
                    for (int size = dk3Var4.W1.size() - 1; size >= 0; size--) {
                        krb krbVar = (krb) dk3Var4.W1.get(size);
                        if (!(krbVar instanceof asb) && hashSet.contains(Long.valueOf(krbVar.id)) && dk3Var4.P4(dk3Var4.i0[0], krbVar)) {
                            dk3Var4.W1.remove(size);
                            z2 = true;
                        }
                    }
                    if (z2) {
                        dk3Var4.i0[0].b(false);
                    }
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    long j2 = ((krb) arrayList.get(i2)).id;
                    krb krbVar2 = (krb) arrayList.get(i2);
                    if (dk3Var4.getMessagesController().z2(j2) || dk3Var4.getMessagesController().G2(j2)) {
                        rd7 messagesController = dk3Var4.getMessagesController();
                        hg7 messagesStorage = messagesController.getMessagesStorage();
                        j = j2;
                        messagesStorage.a.b(new ge2((Object) messagesStorage, j, (Object) new va7(messagesController, j2), (byte) 5));
                    } else {
                        j = j2;
                    }
                    dk3Var4.getMessagesController().z3(j, 0L);
                    int i3 = krbVar2.top_message;
                    dk3Var4.getMessagesController().u3(j, i3, i3, krbVar2.last_message_date, false, 0L, 0, true, 0);
                }
                break;
            case 8:
                ((nf3) this.b).f0((xc7) this.c);
                break;
            case 9:
                uk3 uk3Var = (uk3) this.b;
                TLObject tLObject = (TLObject) this.c;
                rk3 rk3Var = uk3Var.b;
                ArrayList arrayList2 = uk3Var.h;
                int i4 = uk3Var.a;
                if (tLObject instanceof ghd) {
                    ghd ghdVar = (ghd) tLObject;
                    rd7.w1(i4).o4(ghdVar.users, false);
                    hg7.c0(i4).s1(ghdVar.users, null, false, true);
                    arrayList2.addAll(ghdVar.users);
                    String str = ghdVar.next_offset;
                    uk3Var.g = str;
                    uk3Var.e = str == null;
                    long currentTimeMillis = System.currentTimeMillis();
                    uk3Var.f = currentTimeMillis;
                    if (!uk3Var.i) {
                        uk3Var.i = true;
                        String str2 = uk3Var.g;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str2;
                        ArrayList arrayList3 = new ArrayList();
                        for (int i5 = 0; i5 < arrayList2.size(); i5 = zlg.f(i5, 1, ((w8d) arrayList2.get(i5)).id, arrayList3)) {
                        }
                        hg7 c0 = hg7.c0(i4);
                        c0.a.b(new sa7((Object) uk3Var, (Object) c0, (Object) arrayList3, currentTimeMillis, (Object) str3, (byte) 5));
                    }
                    uk3Var.c = false;
                    rk3Var.run();
                    break;
                } else {
                    uk3Var.g = null;
                    uk3Var.e = true;
                    uk3Var.c = false;
                    rk3Var.run();
                    break;
                }
            case 10:
                uw9 uw9Var = (uw9) this.b;
                View view = (View) this.c;
                uw9Var.q0 = false;
                uw9Var.s0 = null;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 11:
                uw9 uw9Var2 = (uw9) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i6 = uw9Var2.w0;
                ArrayList arrayList4 = uw9Var2.O;
                uw9Var2.W = 0;
                if (tLObject2 instanceof pid) {
                    if (!arrayList4.isEmpty()) {
                        arrayList4.clear();
                        uw9Var2.f();
                        break;
                    }
                } else if (tLObject2 instanceof oid) {
                    oid oidVar = (oid) tLObject2;
                    rd7.w1(i6).o4(oidVar.users, true);
                    rd7.w1(i6).h4(oidVar.chats, true);
                    arrayList4.addAll(oidVar.peers);
                    uw9Var2.f();
                    break;
                }
                break;
            case 12:
                uw9 uw9Var3 = (uw9) this.b;
                StringBuilder sb = (StringBuilder) this.c;
                uw9Var3.getClass();
                try {
                    sb.insert(0, "DELETE FROM search_recent WHERE ");
                    hg7.c0(uw9Var3.w0).b.executeFast(sb.toString()).stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 13:
                ((gm3) this.b).b((ArrayList) this.c);
                break;
            case 14:
                ((im3) this.b).f(null, ((dmd) this.c).result_text.text);
                break;
            case 15:
                boolean[] zArr = (boolean[]) this.b;
                r4b r4bVar = (r4b) this.c;
                ym3[] ym3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    r4bVar.a(null, null, true);
                    break;
                }
                break;
            case 16:
                boolean[] zArr2 = (boolean[]) this.b;
                xm3 xm3Var = (xm3) this.c;
                ym3[] ym3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    xm3Var.a(null, null, true);
                    break;
                }
                break;
            case 17:
                en3 en3Var = (en3) this.b;
                no3 no3Var = (no3) this.c;
                byte[] bArr = new byte[3200];
                while (!en3Var.d) {
                    int read = en3Var.e.read(bArr, 0, 3200);
                    if (read <= 0) {
                        if (read < 0) {
                            xc4.b("Dictation: audio read " + read);
                            break;
                        }
                    } else {
                        en3Var.a(read, bArr);
                        int i7 = read / 2;
                        double d = 0.0d;
                        for (int i8 = 0; i8 < i7; i8++) {
                            int i9 = i8 << 1;
                            double d2 = (short) ((bArr[i9] & 255) | (bArr[i9 + 1] << 8));
                            d += d2 * d2;
                        }
                        no3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, Math.sqrt(d / Math.max(1, i7)))) * 20.0d) - 42.0d) / 30.0d)));
                    }
                }
                break;
            case 18:
                ((on3) this.b).c((jm3) this.c);
                break;
            case 19:
                on3 on3Var = (on3) this.b;
                so3 so3Var = (so3) this.c;
                if (on3Var.J == so3Var && on3Var.r == 1) {
                    so3Var.o();
                    break;
                }
                break;
            case 20:
                ((fe2) this.b).a((jm3) this.c);
                break;
            case 21:
                pm.h3(new wz2(this.c, Math.min(DictationLid.k(DictationLid.c, (byte[]) this.b, false).length, 960000) / 32, (byte) 4));
                break;
            case 22:
                so3 so3Var2 = (so3) this.b;
                Runnable runnable = (Runnable) this.c;
                if (!so3Var2.i) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                mp3 mp3Var = (mp3) this.b;
                lp3 lp3Var = (lp3) this.c;
                mp3Var.g--;
                SparseIntArray sparseIntArray = mp3Var.b;
                int i10 = sparseIntArray.get(lp3Var.index) - 1;
                int i11 = lp3Var.index;
                if (i10 == 0) {
                    sparseIntArray.delete(i11);
                    mp3Var.c.remove(lp3Var);
                    mp3Var.a.add(lp3Var);
                    break;
                } else {
                    sparseIntArray.put(i11, i10);
                    break;
                }
            case 24:
                au3 au3Var = (au3) this.b;
                Bitmap decodeFile = BitmapFactory.decodeFile((String) this.c);
                Canvas canvas = new Canvas(Bitmap.createBitmap(pm.M(26.0f), pm.M(26.0f), Bitmap.Config.ARGB_8888));
                Paint paint = new Paint(3);
                canvas.translate(r2.getWidth() / 2.0f, r2.getHeight() / 2.0f);
                float max = Math.max(r2.getWidth() / decodeFile.getWidth(), r2.getHeight() / decodeFile.getHeight());
                canvas.scale(max, max);
                canvas.drawBitmap(decodeFile, (-decodeFile.getWidth()) / 2.0f, (-decodeFile.getHeight()) / 2.0f, paint);
                pm.h3(new fe3(au3Var, decodeFile, (byte) 25));
                break;
            case 25:
                ((au3) this.b).setImage((Bitmap) this.c);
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
                pw3 pw3Var = (pw3) this.b;
                n57 n57Var = (n57) this.c;
                ku1 ku1Var = pw3Var.a;
                i2b i2bVar = new i2b(ku1Var.getParentActivity(), pw3Var.a, n57.o1(n57Var.k), null, ku1Var.e0, ku1Var.getResourceProvider());
                boolean g8 = ku1Var.g8();
                i2bVar.j0 = g8;
                i2bVar.h = g8;
                ku1Var.showDialog(i2bVar);
                break;
        }
    }
}
