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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rq1(int i, int i2, String str, String str2) {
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
                ((wu1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                break;
            case 1:
                ht1 ht1Var = (ht1) this.d;
                wl1 wl1Var = (wl1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                z77 messageObject = wl1Var.getMessageObject();
                wu1 wu1Var = ht1Var.a.U;
                wu1Var.Eb(i3, messageObject.j1(), true, z77.E0(messageObject.k) == wu1Var.i7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                iu1 iu1Var = (iu1) this.d;
                hc2 hc2Var = (hc2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                wu1 wu1Var2 = iu1Var.a;
                if (wu1Var2.T1 != null) {
                    hc2Var.getLocationInWindow(new int[2]);
                    wu1Var2.T1.setTranslationY(vp1.h(520.0f, r5[1] - r3.getTop(), i5));
                    wu1Var2.T1.q(0.0f, (-pm.M(16.0f)) + r5[0] + i6);
                    wu1Var2.T1.y();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final hl3 hl3Var = (hl3) this.d;
                qub qubVar = (qub) this.e;
                int i7 = this.b;
                int i8 = this.c;
                il3 il3Var = hl3Var.h;
                jl3 jl3Var = hl3Var.i;
                ArrayList arrayList = jl3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(qubVar);
                    int i9 = qubVar.pinnedNum;
                    jl3Var.b1 = null;
                    il3Var.a.invalidate();
                    int M0 = il3Var.c.M0();
                    if (M0 == i7 - 1) {
                        il3Var.c.m(M0).requestLayout();
                    }
                    if (jl3Var.getMessagesController().K2(qubVar.id, false)) {
                        jl3Var.getMessagesController().k2();
                        il3Var.y.D();
                        il3Var.b(true);
                        break;
                    } else {
                        int b3 = jl3Var.getMessagesController().b(jl3Var.b3 == 0 ? 1 : 0, -1, qubVar.id);
                        if (b3 != 2 || i8 != 0) {
                            il3Var.y.D();
                            il3Var.b(true);
                        }
                        if (jl3Var.b3 == 0) {
                            if (b3 == 2) {
                                boolean z = oia.m1;
                                if (z) {
                                    oia.m1 = !z;
                                    SharedPreferences.Editor edit = gg7.g1().edit();
                                    edit.putBoolean("archiveHidden", oia.m1);
                                    edit.apply();
                                }
                                il3Var.y.D();
                                if (i8 == 0) {
                                    jl3Var.c5(true, true);
                                    il3Var.b(true);
                                    jl3Var.P2();
                                } else {
                                    il3Var.b(true);
                                    if (!oia.m1 && il3Var.c.K0() == 0) {
                                        jl3Var.j2 = true;
                                        il3Var.a.C0(0, -pm.M(oia.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) jl3Var).currentAccount;
                                jl3Var.W1.add(0, (qub) jl3Var.v3(i, il3Var.s, jl3Var.b3, false).get(0));
                                il3Var.b(true);
                                pm.i3(new Runnable() { // from class: gl3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        hl3 hl3Var2 = hl3Var;
                                        switch (b4) {
                                            case 0:
                                                hl3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                hl3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                rc9 N = il3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof hh3) {
                                        hh3 hh3Var = (hh3) view;
                                        if (hh3Var.e2.n == 2) {
                                            hh3Var.f2 = true;
                                            hh3Var.g2 = 0.0f;
                                            ave.s1.P(true, 0.0f);
                                            ave.s1.start();
                                            hh3Var.invalidate();
                                        }
                                    }
                                }
                                pm.i3(new Runnable() { // from class: gl3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        hl3 hl3Var2 = hl3Var;
                                        switch (b4) {
                                            case 0:
                                                hl3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                hl3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences g1 = gg7.g1();
                            r6 = (g1.getBoolean("archivehint_l", false) || oia.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                g1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = jl3Var.D3();
                            if (D3 != null) {
                                D3.l(qubVar.id, r6 != 0 ? 2 : 3, null, new rg7((Object) hl3Var, (Object) qubVar, i9, (byte) 19));
                            }
                        }
                        if (jl3Var.b3 != 0 && jl3Var.W1.isEmpty()) {
                            il3Var.a.setEmptyView(null);
                            il3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                y74 y74Var = (y74) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                e84 e84Var = y74Var.a;
                Surface surface = new Surface(surfaceTexture);
                e84Var.t1(surface);
                e84Var.U = surface;
                e84Var.g1(i10, i11);
                break;
            case 6:
                pe peVar = (pe) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                sq5 sq5Var = (sq5) peVar.c;
                if (i12 != 1) {
                    sq5Var.s.b(new xp5(sq5Var, str, b));
                }
                ws7.f(i13).k(ws7.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                gg7 gg7Var = (gg7) this.d;
                utd utdVar = (utd) this.e;
                int i14 = this.b;
                int i15 = this.c;
                gg7Var.n1.clear();
                gg7Var.u1.clear();
                wi7 messagesStorage = gg7Var.getMessagesStorage();
                messagesStorage.K();
                gg7Var.F4(true, messagesStorage.w, utdVar.pts, i14, i15);
                gg7Var.S1().p();
                break;
            case 8:
                pf7 pf7Var = (pf7) this.d;
                pnd pndVar = (pnd) this.e;
                int i16 = this.b;
                int i17 = this.c;
                gg7 gg7Var2 = pf7Var.h;
                gg7Var2.o4(pndVar.users, false);
                gg7Var2.h4(pndVar.chats, false);
                lsd lsdVar = new lsd();
                lsdVar.count = pndVar.count;
                int i18 = 0;
                for (int i19 = 0; i19 < pndVar.messages.size(); i19++) {
                    gac gacVar = pndVar.messages.get(i19).action;
                    if (gacVar != null) {
                        TLRPC.Photo photo = gacVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            lsdVar.photos.add(photo);
                        }
                    }
                    i18++;
                }
                if (i16 == 0 && pndVar.messages.size() >= pndVar.count) {
                    lsdVar.count -= i18;
                }
                pf7Var.d(i16, i17, lsdVar);
                break;
            case 9:
                pf7 pf7Var2 = (pf7) this.d;
                ksd ksdVar = (ksd) this.e;
                int i20 = this.b;
                int i21 = this.c;
                pf7Var2.h.o4(ksdVar.users, false);
                pf7Var2.d(i20, i21, ksdVar);
                break;
            case 10:
                wi7 wi7Var = (wi7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = wi7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    wi7Var.p(e, true);
                    return;
                }
            case 11:
                ws7 ws7Var = (ws7) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                ws7Var.l(objArr, i24, false);
                ws7Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                li9 li9Var = (li9) this.e;
                int i27 = this.c;
                a6c a6cVar = new a6c();
                a6cVar.slug = str2;
                the theVar = new the();
                theVar.stargift.add(a6cVar);
                ConnectionsManager.getInstance(i26).sendRequest(theVar, new uc7(li9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                bze bzeVar = (bze) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != bzeVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    bzeVar.k = -1;
                    if (bitmap == null) {
                        bzeVar.h.put(i29, true);
                        bzeVar.a.invalidate();
                        break;
                    } else {
                        if (bzeVar.g.size() >= bzeVar.i) {
                            SparseArray sparseArray = bzeVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                aze azeVar = (aze) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = azeVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        aze azeVar2 = new aze();
                        azeVar2.a = bitmap;
                        azeVar2.b = SystemClock.uptimeMillis();
                        bzeVar.g.put(i29, azeVar2);
                        bzeVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ rq1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ rq1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ rq1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
