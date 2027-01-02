// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kq1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = -1;
        byte b = 2;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                ((ku1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                break;
            case 1:
                ys1 ys1Var = (ys1) this.d;
                pl1 pl1Var = (pl1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                n57 messageObject = pl1Var.getMessageObject();
                ku1 ku1Var = ys1Var.a.U;
                ku1Var.Eb(i3, messageObject.j1(), true, n57.E0(messageObject.k) == ku1Var.i7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                wt1 wt1Var = (wt1) this.d;
                nb2 nb2Var = (nb2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                ku1 ku1Var2 = wt1Var.a;
                if (ku1Var2.T1 != null) {
                    nb2Var.getLocationInWindow(new int[2]);
                    ku1Var2.T1.setTranslationY(op1.h(520.0f, r5[1] - r3.getTop(), i5));
                    ku1Var2.T1.q(0.0f, (-pm.M(16.0f)) + r5[0] + i6);
                    ku1Var2.T1.y();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final bk3 bk3Var = (bk3) this.d;
                krb krbVar = (krb) this.e;
                int i7 = this.b;
                int i8 = this.c;
                ck3 ck3Var = bk3Var.h;
                dk3 dk3Var = bk3Var.i;
                ArrayList arrayList = dk3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(krbVar);
                    int i9 = krbVar.pinnedNum;
                    dk3Var.b1 = null;
                    ck3Var.a.invalidate();
                    int M0 = ck3Var.c.M0();
                    if (M0 == i7 - 1) {
                        ck3Var.c.m(M0).requestLayout();
                    }
                    if (dk3Var.getMessagesController().K2(krbVar.id, false)) {
                        dk3Var.getMessagesController().k2();
                        ck3Var.y.D();
                        ck3Var.b(true);
                        break;
                    } else {
                        int b3 = dk3Var.getMessagesController().b(dk3Var.b3 == 0 ? 1 : 0, -1, krbVar.id);
                        if (b3 != 2 || i8 != 0) {
                            ck3Var.y.D();
                            ck3Var.b(true);
                        }
                        if (dk3Var.b3 == 0) {
                            if (b3 == 2) {
                                boolean z = yda.m1;
                                if (z) {
                                    yda.m1 = !z;
                                    SharedPreferences.Editor edit = rd7.g1().edit();
                                    edit.putBoolean("archiveHidden", yda.m1);
                                    edit.apply();
                                }
                                ck3Var.y.D();
                                if (i8 == 0) {
                                    dk3Var.c5(true, true);
                                    ck3Var.b(true);
                                    dk3Var.P2();
                                } else {
                                    ck3Var.b(true);
                                    if (!yda.m1 && ck3Var.c.K0() == 0) {
                                        dk3Var.j2 = true;
                                        ck3Var.a.C0(0, -pm.M(yda.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) dk3Var).currentAccount;
                                dk3Var.W1.add(0, (krb) dk3Var.v3(i, ck3Var.s, dk3Var.b3, false).get(0));
                                ck3Var.b(true);
                                pm.i3(new Runnable() { // from class: ak3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        bk3 bk3Var2 = bk3Var;
                                        switch (b4) {
                                            case 0:
                                                bk3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                bk3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                z89 N = ck3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof fg3) {
                                        fg3 fg3Var = (fg3) view;
                                        if (fg3Var.e2.n == 2) {
                                            fg3Var.f2 = true;
                                            fg3Var.g2 = 0.0f;
                                            eve.s1.P(true, 0.0f);
                                            eve.s1.start();
                                            fg3Var.invalidate();
                                        }
                                    }
                                }
                                pm.i3(new Runnable() { // from class: ak3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        bk3 bk3Var2 = bk3Var;
                                        switch (b4) {
                                            case 0:
                                                bk3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                bk3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences g1 = rd7.g1();
                            r6 = (g1.getBoolean("archivehint_l", false) || yda.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                g1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = dk3Var.D3();
                            if (D3 != null) {
                                D3.l(krbVar.id, r6 != 0 ? 2 : 3, null, new ce7((Object) bk3Var, (Object) krbVar, i9, (byte) 19));
                            }
                        }
                        if (dk3Var.b3 != 0 && dk3Var.W1.isEmpty()) {
                            ck3Var.a.setEmptyView(null);
                            ck3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                g64 g64Var = (g64) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                m64 m64Var = g64Var.a;
                Surface surface = new Surface(surfaceTexture);
                m64Var.t1(surface);
                m64Var.U = surface;
                m64Var.g1(i10, i11);
                break;
            case 6:
                pe peVar = (pe) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                uo5 uo5Var = (uo5) peVar.c;
                if (i12 != 1) {
                    uo5Var.s.b(new zn5(uo5Var, str, b));
                }
                jq7.f(i13).k(jq7.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                rd7 rd7Var = (rd7) this.d;
                ztd ztdVar = (ztd) this.e;
                int i14 = this.b;
                int i15 = this.c;
                rd7Var.n1.clear();
                rd7Var.u1.clear();
                hg7 messagesStorage = rd7Var.getMessagesStorage();
                messagesStorage.K();
                rd7Var.F4(true, messagesStorage.w, ((dud) ztdVar).pts, i14, i15);
                rd7Var.S1().p();
                break;
            case 8:
                ad7 ad7Var = (ad7) this.d;
                und undVar = (und) this.e;
                int i16 = this.b;
                int i17 = this.c;
                rd7 rd7Var2 = ad7Var.h;
                rd7Var2.o4(undVar.users, false);
                rd7Var2.h4(undVar.chats, false);
                rsd rsdVar = new rsd();
                rsdVar.count = undVar.count;
                int i18 = 0;
                for (int i19 = 0; i19 < undVar.messages.size(); i19++) {
                    b9c b9cVar = undVar.messages.get(i19).action;
                    if (b9cVar != null) {
                        TLRPC.Photo photo = b9cVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            rsdVar.photos.add(photo);
                        }
                    }
                    i18++;
                }
                if (i16 == 0 && undVar.messages.size() >= undVar.count) {
                    rsdVar.count -= i18;
                }
                ad7Var.d(i16, i17, rsdVar);
                break;
            case 9:
                ad7 ad7Var2 = (ad7) this.d;
                qsd qsdVar = (qsd) this.e;
                int i20 = this.b;
                int i21 = this.c;
                ad7Var2.h.o4(qsdVar.users, false);
                ad7Var2.d(i20, i21, qsdVar);
                break;
            case 10:
                hg7 hg7Var = (hg7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = hg7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
                    executeFast.bindInteger(1, i22);
                    executeFast.bindInteger(2, i23);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(bArr != null ? bArr.length : 1);
                    if (bArr != null) {
                        nativeByteBuffer.writeBytes(bArr);
                    }
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e) {
                    hg7Var.p(e, true);
                    return;
                }
            case 11:
                jq7 jq7Var = (jq7) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                jq7Var.l(objArr, i24, false);
                jq7Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                qe9 qe9Var = (qe9) this.e;
                int i27 = this.c;
                k4c k4cVar = new k4c();
                k4cVar.slug = str2;
                bie bieVar = new bie();
                bieVar.stargift.add(k4cVar);
                ConnectionsManager.getInstance(i26).sendRequest(bieVar, new ha7(qe9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                fze fzeVar = (fze) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != fzeVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    fzeVar.k = -1;
                    if (bitmap == null) {
                        fzeVar.h.put(i29, true);
                        fzeVar.a.invalidate();
                        break;
                    } else {
                        if (fzeVar.g.size() >= fzeVar.i) {
                            SparseArray sparseArray = fzeVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                eze ezeVar = (eze) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = ezeVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        eze ezeVar2 = new eze();
                        ezeVar2.a = bitmap;
                        ezeVar2.b = SystemClock.uptimeMillis();
                        fzeVar.g.put(i29, ezeVar2);
                        fzeVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ kq1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ kq1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ kq1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
