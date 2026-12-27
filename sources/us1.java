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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ us1(int i, int i2, String str, String str2) {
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
                ((rx1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                break;
            case 1:
                tv1 tv1Var = (tv1) this.d;
                zn1 zn1Var = (zn1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                vh7 messageObject = zn1Var.getMessageObject();
                rx1 rx1Var = tv1Var.a.U;
                rx1Var.Eb(i3, messageObject.i1(), true, vh7.E0(messageObject.k) == rx1Var.i7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                bx1 bx1Var = (bx1) this.d;
                wf2 wf2Var = (wf2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                rx1 rx1Var2 = bx1Var.a;
                if (rx1Var2.T1 != null) {
                    wf2Var.getLocationInWindow(new int[2]);
                    rx1Var2.T1.setTranslationY(xr1.h(520.0f, r5[1] - r3.getTop(), i5));
                    rx1Var2.T1.q(0.0f, (-an.M(16.0f)) + r5[0] + i6);
                    rx1Var2.T1.y();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final xp3 xp3Var = (xp3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i7 = this.b;
                int i8 = this.c;
                yp3 yp3Var = xp3Var.h;
                zp3 zp3Var = xp3Var.i;
                ArrayList arrayList = zp3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    zp3Var.b1 = null;
                    yp3Var.a.invalidate();
                    int M0 = yp3Var.c.M0();
                    if (M0 == i7 - 1) {
                        yp3Var.c.m(M0).requestLayout();
                    }
                    if (zp3Var.getMessagesController().K2(dialog.id, false)) {
                        zp3Var.getMessagesController().k2();
                        yp3Var.y.D();
                        yp3Var.b(true);
                        break;
                    } else {
                        int b3 = zp3Var.getMessagesController().b(zp3Var.b3 == 0 ? 1 : 0, -1, dialog.id);
                        if (b3 != 2 || i8 != 0) {
                            yp3Var.y.D();
                            yp3Var.b(true);
                        }
                        if (zp3Var.b3 == 0) {
                            if (b3 == 2) {
                                boolean z = pxa.m1;
                                if (z) {
                                    pxa.m1 = !z;
                                    SharedPreferences.Editor edit = kq7.g1().edit();
                                    edit.putBoolean("archiveHidden", pxa.m1);
                                    edit.apply();
                                }
                                yp3Var.y.D();
                                if (i8 == 0) {
                                    zp3Var.c5(true, true);
                                    yp3Var.b(true);
                                    zp3Var.P2();
                                } else {
                                    yp3Var.b(true);
                                    if (!pxa.m1 && yp3Var.c.K0() == 0) {
                                        zp3Var.j2 = true;
                                        yp3Var.a.C0(0, -an.M(pxa.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) zp3Var).currentAccount;
                                zp3Var.W1.add(0, (TLRPC.Dialog) zp3Var.v3(i, yp3Var.s, zp3Var.b3, false).get(0));
                                yp3Var.b(true);
                                an.i3(new Runnable() { // from class: wp3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        xp3 xp3Var2 = xp3Var;
                                        switch (b4) {
                                            case 0:
                                                xp3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                xp3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                pp9 N = yp3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof vl3) {
                                        vl3 vl3Var = (vl3) view;
                                        if (vl3Var.e2.n == 2) {
                                            vl3Var.f2 = true;
                                            vl3Var.g2 = 0.0f;
                                            ord.s1.P(true, 0.0f);
                                            ord.s1.start();
                                            vl3Var.invalidate();
                                        }
                                    }
                                }
                                an.i3(new Runnable() { // from class: wp3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        xp3 xp3Var2 = xp3Var;
                                        switch (b4) {
                                            case 0:
                                                xp3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                xp3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences g1 = kq7.g1();
                            r6 = (g1.getBoolean("archivehint_l", false) || pxa.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                g1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = zp3Var.D3();
                            if (D3 != null) {
                                D3.l(dialog.id, r6 != 0 ? 2 : 3, null, new ps7((Object) xp3Var, (Object) dialog, i9, (byte) 19));
                            }
                        }
                        if (zp3Var.b3 != 0 && zp3Var.W1.isEmpty()) {
                            yp3Var.a.setEmptyView(null);
                            yp3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                nd4 nd4Var = (nd4) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                td4 td4Var = nd4Var.a;
                Surface surface = new Surface(surfaceTexture);
                td4Var.t1(surface);
                td4Var.U = surface;
                td4Var.g1(i10, i11);
                break;
            case 6:
                xy5 xy5Var = (xy5) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                nz5 nz5Var = xy5Var.b;
                if (i12 != 1) {
                    nz5Var.s.b(new ry5(nz5Var, str, b));
                }
                e38.f(i13).k(e38.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                kq7 kq7Var = (kq7) this.d;
                eqc eqcVar = (eqc) this.e;
                int i14 = this.b;
                int i15 = this.c;
                kq7Var.n1.clear();
                kq7Var.u1.clear();
                at7 messagesStorage = kq7Var.getMessagesStorage();
                messagesStorage.J();
                kq7Var.H4(true, messagesStorage.w, eqcVar.pts, i14, i15);
                kq7Var.S1().p();
                break;
            case 8:
                tp7 tp7Var = (tp7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i16 = this.b;
                int i17 = this.c;
                tp7Var.h.q4(photos_photos.users, false);
                tp7Var.d(i16, i17, photos_photos);
                break;
            case 9:
                tp7 tp7Var2 = (tp7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i18 = this.b;
                int i19 = this.c;
                kq7 kq7Var2 = tp7Var2.h;
                kq7Var2.q4(messages_messages.users, false);
                kq7Var2.j4(messages_messages.chats, false);
                TLRPC.TL_photos_photos tL_photos_photos = new TLRPC.TL_photos_photos();
                tL_photos_photos.count = messages_messages.count;
                int i20 = 0;
                for (int i21 = 0; i21 < messages_messages.messages.size(); i21++) {
                    TLRPC.MessageAction messageAction = messages_messages.messages.get(i21).action;
                    if (messageAction != null) {
                        TLRPC.Photo photo = messageAction.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            tL_photos_photos.photos.add(photo);
                        }
                    }
                    i20++;
                }
                if (i18 == 0 && messages_messages.messages.size() >= messages_messages.count) {
                    tL_photos_photos.count -= i20;
                }
                tp7Var2.d(i18, i19, tL_photos_photos);
                break;
            case 10:
                at7 at7Var = (at7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = at7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    at7Var.p(e, true);
                    return;
                }
            case 11:
                e38 e38Var = (e38) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                e38Var.l(objArr, i24, false);
                e38Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                pu9 pu9Var = (pu9) this.e;
                int i27 = this.c;
                v4c v4cVar = new v4c();
                v4cVar.slug = str2;
                xdd xddVar = new xdd();
                xddVar.stargift.add(v4cVar);
                ConnectionsManager.getInstance(i26).sendRequest(xddVar, new wm7(pu9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                cwd cwdVar = (cwd) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != cwdVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    cwdVar.k = -1;
                    if (bitmap == null) {
                        cwdVar.h.put(i29, true);
                        cwdVar.a.invalidate();
                        break;
                    } else {
                        if (cwdVar.g.size() >= cwdVar.i) {
                            SparseArray sparseArray = cwdVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                bwd bwdVar = (bwd) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = bwdVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        bwd bwdVar2 = new bwd();
                        bwdVar2.a = bitmap;
                        bwdVar2.b = SystemClock.uptimeMillis();
                        cwdVar.g.put(i29, bwdVar2);
                        cwdVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ us1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ us1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ us1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
