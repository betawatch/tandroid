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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class at1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ at1(int i, int i2, String str, String str2) {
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
                ((yx1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                break;
            case 1:
                aw1 aw1Var = (aw1) this.d;
                fo1 fo1Var = (fo1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                fi7 messageObject = fo1Var.getMessageObject();
                yx1 yx1Var = aw1Var.a.U;
                yx1Var.Ab(i3, messageObject.i1(), true, fi7.E0(messageObject.k) == yx1Var.h7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                ix1 ix1Var = (ix1) this.d;
                eg2 eg2Var = (eg2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                yx1 yx1Var2 = ix1Var.a;
                if (yx1Var2.T1 != null) {
                    eg2Var.getLocationInWindow(new int[2]);
                    yx1Var2.T1.setTranslationY(ds1.h(520.0f, r5[1] - r3.getTop(), i5));
                    yx1Var2.T1.q(0.0f, (-cn.M(16.0f)) + r5[0] + i6);
                    yx1Var2.T1.y();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final eq3 eq3Var = (eq3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i7 = this.b;
                int i8 = this.c;
                fq3 fq3Var = eq3Var.h;
                gq3 gq3Var = eq3Var.i;
                ArrayList arrayList = gq3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    gq3Var.b1 = null;
                    fq3Var.a.invalidate();
                    int M0 = fq3Var.c.M0();
                    if (M0 == i7 - 1) {
                        fq3Var.c.m(M0).requestLayout();
                    }
                    if (gq3Var.getMessagesController().J2(dialog.id, false)) {
                        gq3Var.getMessagesController().j2();
                        fq3Var.y.D();
                        fq3Var.b(true);
                        break;
                    } else {
                        int b3 = gq3Var.getMessagesController().b(gq3Var.b3 == 0 ? 1 : 0, -1, dialog.id);
                        if (b3 != 2 || i8 != 0) {
                            fq3Var.y.D();
                            fq3Var.b(true);
                        }
                        if (gq3Var.b3 == 0) {
                            if (b3 == 2) {
                                boolean z = yxa.m1;
                                if (z) {
                                    yxa.m1 = !z;
                                    SharedPreferences.Editor edit = pq7.f1().edit();
                                    edit.putBoolean("archiveHidden", yxa.m1);
                                    edit.apply();
                                }
                                fq3Var.y.D();
                                if (i8 == 0) {
                                    gq3Var.c5(true, true);
                                    fq3Var.b(true);
                                    gq3Var.P2();
                                } else {
                                    fq3Var.b(true);
                                    if (!yxa.m1 && fq3Var.c.K0() == 0) {
                                        gq3Var.j2 = true;
                                        fq3Var.a.C0(0, -cn.M(yxa.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) gq3Var).currentAccount;
                                gq3Var.W1.add(0, (TLRPC.Dialog) gq3Var.v3(i, fq3Var.s, gq3Var.b3, false).get(0));
                                fq3Var.b(true);
                                cn.h3(new Runnable() { // from class: dq3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        eq3 eq3Var2 = eq3Var;
                                        switch (b4) {
                                            case 0:
                                                eq3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                eq3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                vp9 N = fq3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof cm3) {
                                        cm3 cm3Var = (cm3) view;
                                        if (cm3Var.d2.n == 2) {
                                            cm3Var.e2 = true;
                                            cm3Var.f2 = 0.0f;
                                            l8c.s1.P(true, 0.0f);
                                            l8c.s1.start();
                                            cm3Var.invalidate();
                                        }
                                    }
                                }
                                cn.h3(new Runnable() { // from class: dq3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        eq3 eq3Var2 = eq3Var;
                                        switch (b4) {
                                            case 0:
                                                eq3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                eq3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences f1 = pq7.f1();
                            r6 = (f1.getBoolean("archivehint_l", false) || yxa.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                f1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = gq3Var.D3();
                            if (D3 != null) {
                                D3.l(dialog.id, r6 != 0 ? 2 : 3, null, new us7((Object) eq3Var, (Object) dialog, i9, (byte) 19));
                            }
                        }
                        if (gq3Var.b3 != 0 && gq3Var.W1.isEmpty()) {
                            fq3Var.a.setEmptyView(null);
                            fq3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                ud4 ud4Var = (ud4) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                ae4 ae4Var = ud4Var.a;
                Surface surface = new Surface(surfaceTexture);
                ae4Var.t1(surface);
                ae4Var.U = surface;
                ae4Var.g1(i10, i11);
                break;
            case 6:
                gz5 gz5Var = (gz5) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                wz5 wz5Var = gz5Var.b;
                if (i12 != 1) {
                    wz5Var.s.b(new az5(wz5Var, str, b));
                }
                j38.f(i13).k(j38.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                pq7 pq7Var = (pq7) this.d;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.e;
                int i14 = this.b;
                int i15 = this.c;
                pq7Var.n1.clear();
                pq7Var.u1.clear();
                et7 messagesStorage = pq7Var.getMessagesStorage();
                messagesStorage.I();
                pq7Var.F4(true, messagesStorage.w, updates_difference.pts, i14, i15);
                pq7Var.R1().p();
                break;
            case 8:
                yp7 yp7Var = (yp7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i16 = this.b;
                int i17 = this.c;
                yp7Var.h.o4(photos_photos.users, false);
                yp7Var.d(i16, i17, photos_photos);
                break;
            case 9:
                yp7 yp7Var2 = (yp7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i18 = this.b;
                int i19 = this.c;
                pq7 pq7Var2 = yp7Var2.h;
                pq7Var2.o4(messages_messages.users, false);
                pq7Var2.h4(messages_messages.chats, false);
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
                yp7Var2.d(i18, i19, tL_photos_photos);
                break;
            case 10:
                et7 et7Var = (et7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = et7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    et7Var.p(e, true);
                    return;
                }
            case 11:
                j38 j38Var = (j38) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                j38Var.l(objArr, i24, false);
                j38Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                vh9 vh9Var = (vh9) this.e;
                int i27 = this.c;
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = str2;
                TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
                tLMethod_payments_getSavedStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                ConnectionsManager.getInstance(i26).sendRequest(tLMethod_payments_getSavedStarGift, new fn7(vh9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                ycc yccVar = (ycc) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != yccVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    yccVar.k = -1;
                    if (bitmap == null) {
                        yccVar.h.put(i29, true);
                        yccVar.a.invalidate();
                        break;
                    } else {
                        if (yccVar.g.size() >= yccVar.i) {
                            SparseArray sparseArray = yccVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                xcc xccVar = (xcc) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = xccVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        xcc xccVar2 = new xcc();
                        xccVar2.a = bitmap;
                        xccVar2.b = SystemClock.uptimeMillis();
                        yccVar.g.put(i29, xccVar2);
                        yccVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ at1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ at1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ at1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
