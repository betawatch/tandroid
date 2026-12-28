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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ir1(int i, int i2, String str, String str2) {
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
                eu1 eu1Var = (eu1) this.d;
                om1 om1Var = (om1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                xa7 messageObject = om1Var.getMessageObject();
                yv1 yv1Var = eu1Var.a.U;
                yv1Var.Eb(i3, messageObject.j1(), true, xa7.E0(messageObject.k) == yv1Var.i7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                kv1 kv1Var = (kv1) this.d;
                od2 od2Var = (od2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                yv1 yv1Var2 = kv1Var.a;
                if (yv1Var2.T1 != null) {
                    od2Var.getLocationInWindow(new int[2]);
                    yv1Var2.T1.setTranslationY(mq1.h(520.0f, r5[1] - r3.getTop(), i5));
                    yv1Var2.T1.q(0.0f, (-nm.M(16.0f)) + r5[0] + i6);
                    yv1Var2.T1.y();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final xm3 xm3Var = (xm3) this.d;
                yxb yxbVar = (yxb) this.e;
                int i7 = this.b;
                int i8 = this.c;
                ym3 ym3Var = xm3Var.h;
                zm3 zm3Var = xm3Var.i;
                ArrayList arrayList = zm3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(yxbVar);
                    int i9 = yxbVar.pinnedNum;
                    zm3Var.b1 = null;
                    ym3Var.a.invalidate();
                    int M0 = ym3Var.c.M0();
                    if (M0 == i7 - 1) {
                        ym3Var.c.m(M0).requestLayout();
                    }
                    if (zm3Var.getMessagesController().K2(yxbVar.id, false)) {
                        zm3Var.getMessagesController().k2();
                        ym3Var.y.D();
                        ym3Var.b(true);
                        break;
                    } else {
                        int b3 = zm3Var.getMessagesController().b(zm3Var.b3 == 0 ? 1 : 0, -1, yxbVar.id);
                        if (b3 != 2 || i8 != 0) {
                            ym3Var.y.D();
                            ym3Var.b(true);
                        }
                        if (zm3Var.b3 == 0) {
                            if (b3 == 2) {
                                boolean z = fna.m1;
                                if (z) {
                                    fna.m1 = !z;
                                    SharedPreferences.Editor edit = gj7.g1().edit();
                                    edit.putBoolean("archiveHidden", fna.m1);
                                    edit.apply();
                                }
                                ym3Var.y.D();
                                if (i8 == 0) {
                                    zm3Var.c5(true, true);
                                    ym3Var.b(true);
                                    zm3Var.P2();
                                } else {
                                    ym3Var.b(true);
                                    if (!fna.m1 && ym3Var.c.K0() == 0) {
                                        zm3Var.j2 = true;
                                        ym3Var.a.C0(0, -nm.M(fna.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) zm3Var).currentAccount;
                                zm3Var.W1.add(0, (yxb) zm3Var.v3(i, ym3Var.s, zm3Var.b3, false).get(0));
                                ym3Var.b(true);
                                nm.i3(new Runnable() { // from class: wm3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        xm3 xm3Var2 = xm3Var;
                                        switch (b4) {
                                            case 0:
                                                xm3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                xm3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                kg9 N = ym3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof xi3) {
                                        xi3 xi3Var = (xi3) view;
                                        if (xi3Var.e2.n == 2) {
                                            xi3Var.f2 = true;
                                            xi3Var.g2 = 0.0f;
                                            aje.s1.P(true, 0.0f);
                                            aje.s1.start();
                                            xi3Var.invalidate();
                                        }
                                    }
                                }
                                nm.i3(new Runnable() { // from class: wm3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        xm3 xm3Var2 = xm3Var;
                                        switch (b4) {
                                            case 0:
                                                xm3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                xm3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences g1 = gj7.g1();
                            r6 = (g1.getBoolean("archivehint_l", false) || fna.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                g1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = zm3Var.D3();
                            if (D3 != null) {
                                D3.l(yxbVar.id, r6 != 0 ? 2 : 3, null, new ll7((Object) xm3Var, (Object) yxbVar, i9, (byte) 19));
                            }
                        }
                        if (zm3Var.b3 != 0 && zm3Var.W1.isEmpty()) {
                            ym3Var.a.setEmptyView(null);
                            ym3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                y94 y94Var = (y94) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                ea4 ea4Var = y94Var.a;
                Surface surface = new Surface(surfaceTexture);
                ea4Var.t1(surface);
                ea4Var.U = surface;
                ea4Var.g1(i10, i11);
                break;
            case 6:
                ne neVar = (ne) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                xt5 xt5Var = (xt5) neVar.c;
                if (i12 != 1) {
                    xt5Var.s.b(new ct5(xt5Var, str, b));
                }
                yv7.f(i13).k(yv7.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                gj7 gj7Var = (gj7) this.d;
                fid fidVar = (fid) this.e;
                int i14 = this.b;
                int i15 = this.c;
                gj7Var.n1.clear();
                gj7Var.u1.clear();
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                messagesStorage.J();
                gj7Var.H4(true, messagesStorage.w, fidVar.pts, i14, i15);
                gj7Var.S1().p();
                break;
            case 8:
                qi7 qi7Var = (qi7) this.d;
                wgd wgdVar = (wgd) this.e;
                int i16 = this.b;
                int i17 = this.c;
                qi7Var.h.q4(wgdVar.users, false);
                qi7Var.d(i16, i17, wgdVar);
                break;
            case 9:
                qi7 qi7Var2 = (qi7) this.d;
                pcd pcdVar = (pcd) this.e;
                int i18 = this.b;
                int i19 = this.c;
                gj7 gj7Var2 = qi7Var2.h;
                gj7Var2.q4(pcdVar.users, false);
                gj7Var2.j4(pcdVar.chats, false);
                xgd xgdVar = new xgd();
                xgdVar.count = pcdVar.count;
                int i20 = 0;
                for (int i21 = 0; i21 < pcdVar.messages.size(); i21++) {
                    ibc ibcVar = pcdVar.messages.get(i21).action;
                    if (ibcVar != null) {
                        TLRPC.Photo photo = ibcVar.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            xgdVar.photos.add(photo);
                        }
                    }
                    i20++;
                }
                if (i18 == 0 && pcdVar.messages.size() >= pcdVar.count) {
                    xgdVar.count -= i20;
                }
                qi7Var2.d(i18, i19, xgdVar);
                break;
            case 10:
                xl7 xl7Var = (xl7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = xl7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    xl7Var.p(e, true);
                    return;
                }
            case 11:
                yv7 yv7Var = (yv7) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                yv7Var.l(objArr, i24, false);
                yv7Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                jl9 jl9Var = (jl9) this.e;
                int i27 = this.c;
                h7c h7cVar = new h7c();
                h7cVar.slug = str2;
                v5e v5eVar = new v5e();
                v5eVar.stargift.add(h7cVar);
                ConnectionsManager.getInstance(i26).sendRequest(v5eVar, new rf7(jl9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                ene eneVar = (ene) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != eneVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    eneVar.k = -1;
                    if (bitmap == null) {
                        eneVar.h.put(i29, true);
                        eneVar.a.invalidate();
                        break;
                    } else {
                        if (eneVar.g.size() >= eneVar.i) {
                            SparseArray sparseArray = eneVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                dne dneVar = (dne) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = dneVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        dne dneVar2 = new dne();
                        dneVar2.a = bitmap;
                        dneVar2.b = SystemClock.uptimeMillis();
                        eneVar.g.put(i29, dneVar2);
                        eneVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ir1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ ir1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ ir1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
