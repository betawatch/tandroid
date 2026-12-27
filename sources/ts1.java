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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ts1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ts1(int i, int i2, String str, String str2) {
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
                ((qx1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                break;
            case 1:
                sv1 sv1Var = (sv1) this.d;
                yn1 yn1Var = (yn1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                hh7 messageObject = yn1Var.getMessageObject();
                qx1 qx1Var = sv1Var.a.U;
                qx1Var.Eb(i3, messageObject.i1(), true, hh7.E0(messageObject.k) == qx1Var.i7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                ax1 ax1Var = (ax1) this.d;
                vf2 vf2Var = (vf2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                qx1 qx1Var2 = ax1Var.a;
                if (qx1Var2.T1 != null) {
                    vf2Var.getLocationInWindow(new int[2]);
                    qx1Var2.T1.setTranslationY(wr1.h(520.0f, r5[1] - r3.getTop(), i5));
                    qx1Var2.T1.q(0.0f, (-an.M(16.0f)) + r5[0] + i6);
                    qx1Var2.T1.y();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$24(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final wp3 wp3Var = (wp3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i7 = this.b;
                int i8 = this.c;
                xp3 xp3Var = wp3Var.h;
                yp3 yp3Var = wp3Var.i;
                ArrayList arrayList = yp3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    yp3Var.b1 = null;
                    xp3Var.a.invalidate();
                    int M0 = xp3Var.c.M0();
                    if (M0 == i7 - 1) {
                        xp3Var.c.m(M0).requestLayout();
                    }
                    if (yp3Var.getMessagesController().K2(dialog.id, false)) {
                        yp3Var.getMessagesController().k2();
                        xp3Var.y.D();
                        xp3Var.b(true);
                        break;
                    } else {
                        int b3 = yp3Var.getMessagesController().b(yp3Var.b3 == 0 ? 1 : 0, -1, dialog.id);
                        if (b3 != 2 || i8 != 0) {
                            xp3Var.y.D();
                            xp3Var.b(true);
                        }
                        if (yp3Var.b3 == 0) {
                            if (b3 == 2) {
                                boolean z = pwa.m1;
                                if (z) {
                                    pwa.m1 = !z;
                                    SharedPreferences.Editor edit = wp7.g1().edit();
                                    edit.putBoolean("archiveHidden", pwa.m1);
                                    edit.apply();
                                }
                                xp3Var.y.D();
                                if (i8 == 0) {
                                    yp3Var.c5(true, true);
                                    xp3Var.b(true);
                                    yp3Var.P2();
                                } else {
                                    xp3Var.b(true);
                                    if (!pwa.m1 && xp3Var.c.K0() == 0) {
                                        yp3Var.j2 = true;
                                        xp3Var.a.C0(0, -an.M(pwa.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) yp3Var).currentAccount;
                                yp3Var.W1.add(0, (TLRPC.Dialog) yp3Var.v3(i, xp3Var.s, yp3Var.b3, false).get(0));
                                xp3Var.b(true);
                                an.i3(new Runnable() { // from class: vp3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        wp3 wp3Var2 = wp3Var;
                                        switch (b4) {
                                            case 0:
                                                wp3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                wp3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                qo9 N = xp3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof ul3) {
                                        ul3 ul3Var = (ul3) view;
                                        if (ul3Var.e2.n == 2) {
                                            ul3Var.f2 = true;
                                            ul3Var.g2 = 0.0f;
                                            fqd.s1.P(true, 0.0f);
                                            fqd.s1.start();
                                            ul3Var.invalidate();
                                        }
                                    }
                                }
                                an.i3(new Runnable() { // from class: vp3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        wp3 wp3Var2 = wp3Var;
                                        switch (b4) {
                                            case 0:
                                                wp3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                wp3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences g1 = wp7.g1();
                            r6 = (g1.getBoolean("archivehint_l", false) || pwa.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                g1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = yp3Var.D3();
                            if (D3 != null) {
                                D3.l(dialog.id, r6 != 0 ? 2 : 3, null, new bs7((Object) wp3Var, (Object) dialog, i9, (byte) 19));
                            }
                        }
                        if (yp3Var.b3 != 0 && yp3Var.W1.isEmpty()) {
                            xp3Var.a.setEmptyView(null);
                            xp3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                md4 md4Var = (md4) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                sd4 sd4Var = md4Var.a;
                Surface surface = new Surface(surfaceTexture);
                sd4Var.t1(surface);
                sd4Var.U = surface;
                sd4Var.g1(i10, i11);
                break;
            case 6:
                vy5 vy5Var = (vy5) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                lz5 lz5Var = vy5Var.b;
                if (i12 != 1) {
                    lz5Var.s.b(new py5(lz5Var, str, b));
                }
                q28.f(i13).k(q28.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                wp7 wp7Var = (wp7) this.d;
                woc wocVar = (woc) this.e;
                int i14 = this.b;
                int i15 = this.c;
                wp7Var.n1.clear();
                wp7Var.u1.clear();
                ms7 messagesStorage = wp7Var.getMessagesStorage();
                messagesStorage.J();
                wp7Var.H4(true, messagesStorage.w, wocVar.pts, i14, i15);
                wp7Var.S1().p();
                break;
            case 8:
                fp7 fp7Var = (fp7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i16 = this.b;
                int i17 = this.c;
                fp7Var.h.q4(photos_photos.users, false);
                fp7Var.d(i16, i17, photos_photos);
                break;
            case 9:
                fp7 fp7Var2 = (fp7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i18 = this.b;
                int i19 = this.c;
                wp7 wp7Var2 = fp7Var2.h;
                wp7Var2.q4(messages_messages.users, false);
                wp7Var2.j4(messages_messages.chats, false);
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
                fp7Var2.d(i18, i19, tL_photos_photos);
                break;
            case 10:
                ms7 ms7Var = (ms7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = ms7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    ms7Var.p(e, true);
                    return;
                }
            case 11:
                q28 q28Var = (q28) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                q28Var.l(objArr, i24, false);
                q28Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                qt9 qt9Var = (qt9) this.e;
                int i27 = this.c;
                o3c o3cVar = new o3c();
                o3cVar.slug = str2;
                ncd ncdVar = new ncd();
                ncdVar.stargift.add(o3cVar);
                ConnectionsManager.getInstance(i26).sendRequest(ncdVar, new hm7(qt9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                pud pudVar = (pud) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != pudVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    pudVar.k = -1;
                    if (bitmap == null) {
                        pudVar.h.put(i29, true);
                        pudVar.a.invalidate();
                        break;
                    } else {
                        if (pudVar.g.size() >= pudVar.i) {
                            SparseArray sparseArray = pudVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                oud oudVar = (oud) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = oudVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        oud oudVar2 = new oud();
                        oudVar2.a = bitmap;
                        oudVar2.b = SystemClock.uptimeMillis();
                        pudVar.g.put(i29, oudVar2);
                        pudVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ts1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ ts1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ ts1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
