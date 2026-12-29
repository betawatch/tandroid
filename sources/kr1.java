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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kr1(int i, int i2, String str, String str2) {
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
                ((yv1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                break;
            case 1:
                fu1 fu1Var = (fu1) this.d;
                pm1 pm1Var = (pm1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                dc7 messageObject = pm1Var.getMessageObject();
                yv1 yv1Var = fu1Var.a.U;
                yv1Var.Eb(i3, messageObject.j1(), true, dc7.E0(messageObject.k) == yv1Var.i7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                kv1 kv1Var = (kv1) this.d;
                pd2 pd2Var = (pd2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                yv1 yv1Var2 = kv1Var.a;
                if (yv1Var2.T1 != null) {
                    pd2Var.getLocationInWindow(new int[2]);
                    yv1Var2.T1.setTranslationY(oq1.h(520.0f, r5[1] - r3.getTop(), i5));
                    yv1Var2.T1.q(0.0f, (-nm.M(16.0f)) + r5[0] + i6);
                    yv1Var2.T1.y();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final ym3 ym3Var = (ym3) this.d;
                g0c g0cVar = (g0c) this.e;
                int i7 = this.b;
                int i8 = this.c;
                zm3 zm3Var = ym3Var.h;
                an3 an3Var = ym3Var.i;
                ArrayList arrayList = an3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(g0cVar);
                    int i9 = g0cVar.pinnedNum;
                    an3Var.b1 = null;
                    zm3Var.a.invalidate();
                    int M0 = zm3Var.c.M0();
                    if (M0 == i7 - 1) {
                        zm3Var.c.m(M0).requestLayout();
                    }
                    if (an3Var.getMessagesController().K2(g0cVar.id, false)) {
                        an3Var.getMessagesController().k2();
                        zm3Var.y.D();
                        zm3Var.b(true);
                        break;
                    } else {
                        int b3 = an3Var.getMessagesController().b(an3Var.b3 == 0 ? 1 : 0, -1, g0cVar.id);
                        if (b3 != 2 || i8 != 0) {
                            zm3Var.y.D();
                            zm3Var.b(true);
                        }
                        if (an3Var.b3 == 0) {
                            if (b3 == 2) {
                                boolean z = apa.m1;
                                if (z) {
                                    apa.m1 = !z;
                                    SharedPreferences.Editor edit = mk7.g1().edit();
                                    edit.putBoolean("archiveHidden", apa.m1);
                                    edit.apply();
                                }
                                zm3Var.y.D();
                                if (i8 == 0) {
                                    an3Var.c5(true, true);
                                    zm3Var.b(true);
                                    an3Var.P2();
                                } else {
                                    zm3Var.b(true);
                                    if (!apa.m1 && zm3Var.c.K0() == 0) {
                                        an3Var.j2 = true;
                                        zm3Var.a.C0(0, -nm.M(apa.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) an3Var).currentAccount;
                                an3Var.W1.add(0, (g0c) an3Var.v3(i, zm3Var.s, an3Var.b3, false).get(0));
                                zm3Var.b(true);
                                nm.i3(new Runnable() { // from class: xm3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        ym3 ym3Var2 = ym3Var;
                                        switch (b4) {
                                            case 0:
                                                ym3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                ym3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                ci9 N = zm3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof yi3) {
                                        yi3 yi3Var = (yi3) view;
                                        if (yi3Var.e2.n == 2) {
                                            yi3Var.f2 = true;
                                            yi3Var.g2 = 0.0f;
                                            yle.s1.P(true, 0.0f);
                                            yle.s1.start();
                                            yi3Var.invalidate();
                                        }
                                    }
                                }
                                nm.i3(new Runnable() { // from class: xm3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        ym3 ym3Var2 = ym3Var;
                                        switch (b4) {
                                            case 0:
                                                ym3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                ym3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences g1 = mk7.g1();
                            r6 = (g1.getBoolean("archivehint_l", false) || apa.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                g1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = an3Var.D3();
                            if (D3 != null) {
                                D3.l(g0cVar.id, r6 != 0 ? 2 : 3, null, new qm7((Object) ym3Var, (Object) g0cVar, i9, (byte) 19));
                            }
                        }
                        if (an3Var.b3 != 0 && an3Var.W1.isEmpty()) {
                            zm3Var.a.setEmptyView(null);
                            zm3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                z94 z94Var = (z94) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                fa4 fa4Var = z94Var.a;
                Surface surface = new Surface(surfaceTexture);
                fa4Var.t1(surface);
                fa4Var.U = surface;
                fa4Var.g1(i10, i11);
                break;
            case 6:
                ne neVar = (ne) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                zt5 zt5Var = (zt5) neVar.c;
                if (i12 != 1) {
                    zt5Var.s.b(new et5(zt5Var, str, b));
                }
                ex7.f(i13).k(ex7.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                mk7 mk7Var = (mk7) this.d;
                zkd zkdVar = (zkd) this.e;
                int i14 = this.b;
                int i15 = this.c;
                mk7Var.n1.clear();
                mk7Var.u1.clear();
                cn7 messagesStorage = mk7Var.getMessagesStorage();
                messagesStorage.K();
                mk7Var.F4(true, messagesStorage.w, zkdVar.pts, i14, i15);
                mk7Var.S1().p();
                break;
            case 8:
                vj7 vj7Var = (vj7) this.d;
                qjd qjdVar = (qjd) this.e;
                int i16 = this.b;
                int i17 = this.c;
                vj7Var.h.o4(qjdVar.users, false);
                vj7Var.d(i16, i17, qjdVar);
                break;
            case 9:
                vj7 vj7Var2 = (vj7) this.d;
                ifd ifdVar = (ifd) this.e;
                int i18 = this.b;
                int i19 = this.c;
                mk7 mk7Var2 = vj7Var2.h;
                mk7Var2.o4(ifdVar.users, false);
                mk7Var2.h4(ifdVar.chats, false);
                rjd rjdVar = new rjd();
                rjdVar.count = ifdVar.count;
                int i20 = 0;
                for (int i21 = 0; i21 < ifdVar.messages.size(); i21++) {
                    aec aecVar = ifdVar.messages.get(i21).action;
                    if (aecVar != null) {
                        TLRPC.Photo photo = aecVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            rjdVar.photos.add(photo);
                        }
                    }
                    i20++;
                }
                if (i18 == 0 && ifdVar.messages.size() >= ifdVar.count) {
                    rjdVar.count -= i20;
                }
                vj7Var2.d(i18, i19, rjdVar);
                break;
            case 10:
                cn7 cn7Var = (cn7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = cn7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    cn7Var.p(e, true);
                    return;
                }
            case 11:
                ex7 ex7Var = (ex7) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                ex7Var.l(objArr, i24, false);
                ex7Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                yn9 yn9Var = (yn9) this.e;
                int i27 = this.c;
                y9c y9cVar = new y9c();
                y9cVar.slug = str2;
                s8e s8eVar = new s8e();
                s8eVar.stargift.add(y9cVar);
                ConnectionsManager.getInstance(i26).sendRequest(s8eVar, new yg7(yn9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                fqe fqeVar = (fqe) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != fqeVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    fqeVar.k = -1;
                    if (bitmap == null) {
                        fqeVar.h.put(i29, true);
                        fqeVar.a.invalidate();
                        break;
                    } else {
                        if (fqeVar.g.size() >= fqeVar.i) {
                            SparseArray sparseArray = fqeVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                eqe eqeVar = (eqe) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = eqeVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        eqe eqeVar2 = new eqe();
                        eqeVar2.a = bitmap;
                        eqeVar2.b = SystemClock.uptimeMillis();
                        fqeVar.g.put(i29, eqeVar2);
                        fqeVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ kr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ kr1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ kr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
