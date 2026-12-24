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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cr1(int i, int i2, String str, String str2) {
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
                ((zv1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                break;
            case 1:
                du1 du1Var = (du1) this.d;
                im1 im1Var = (im1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                fc7 messageObject = im1Var.getMessageObject();
                zv1 zv1Var = du1Var.a.R;
                zv1Var.sb(i3, messageObject.i1(), true, fc7.E0(messageObject.k) == zv1Var.e7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                jv1 jv1Var = (jv1) this.d;
                yd2 yd2Var = (yd2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                zv1 zv1Var2 = jv1Var.a;
                if (zv1Var2.Q1 != null) {
                    yd2Var.getLocationInWindow(new int[2]);
                    zv1Var2.Q1.setTranslationY(xr1.k(520.0f, r5[1] - r3.getTop(), i5));
                    zv1Var2.Q1.p(0.0f, (-bm.M(16.0f)) + r5[0] + i6);
                    zv1Var2.Q1.x();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final mm3 mm3Var = (mm3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i7 = this.b;
                int i8 = this.c;
                nm3 nm3Var = mm3Var.h;
                om3 om3Var = mm3Var.i;
                ArrayList arrayList = om3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    om3Var.Y0 = null;
                    nm3Var.a.invalidate();
                    int M0 = nm3Var.c.M0();
                    if (M0 == i7 - 1) {
                        nm3Var.c.m(M0).requestLayout();
                    }
                    if (om3Var.getMessagesController().H2(dialog.id, false)) {
                        om3Var.getMessagesController().i2();
                        nm3Var.y.D();
                        nm3Var.b(true);
                        break;
                    } else {
                        int b3 = om3Var.getMessagesController().b(om3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b3 != 2 || i8 != 0) {
                            nm3Var.y.D();
                            nm3Var.b(true);
                        }
                        if (om3Var.Y2 == 0) {
                            if (b3 == 2) {
                                boolean z = hqa.n1;
                                if (z) {
                                    hqa.n1 = !z;
                                    SharedPreferences.Editor edit = pk7.e1().edit();
                                    edit.putBoolean("archiveHidden", hqa.n1);
                                    edit.apply();
                                }
                                nm3Var.y.D();
                                if (i8 == 0) {
                                    om3Var.V4(true, true);
                                    nm3Var.b(true);
                                    om3Var.I2();
                                } else {
                                    nm3Var.b(true);
                                    if (!hqa.n1 && nm3Var.c.K0() == 0) {
                                        om3Var.g2 = true;
                                        nm3Var.a.C0(0, -bm.M(hqa.m1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) om3Var).currentAccount;
                                om3Var.T1.add(0, (TLRPC.Dialog) om3Var.o3(i, nm3Var.s, om3Var.Y2, false).get(0));
                                nm3Var.b(true);
                                bm.h3(new Runnable() { // from class: lm3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        mm3 mm3Var2 = mm3Var;
                                        switch (b4) {
                                            case 0:
                                                mm3Var2.i.V4(false, true);
                                                break;
                                            default:
                                                mm3Var2.i.V4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                cj9 N = nm3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof ii3) {
                                        ii3 ii3Var = (ii3) view;
                                        if (ii3Var.a2.n == 2) {
                                            ii3Var.b2 = true;
                                            ii3Var.c2 = 0.0f;
                                            p0c.s1.P(true, 0.0f);
                                            p0c.s1.start();
                                            ii3Var.invalidate();
                                        }
                                    }
                                }
                                bm.h3(new Runnable() { // from class: lm3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        mm3 mm3Var2 = mm3Var;
                                        switch (b4) {
                                            case 0:
                                                mm3Var2.i.V4(false, true);
                                                break;
                                            default:
                                                mm3Var2.i.V4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = pk7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || hqa.n1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView w3 = om3Var.w3();
                            if (w3 != null) {
                                w3.l(dialog.id, r6 != 0 ? 2 : 3, null, new um7((Object) mm3Var, (Object) dialog, i9, (byte) 19));
                            }
                        }
                        if (om3Var.Y2 != 0 && om3Var.T1.isEmpty()) {
                            nm3Var.a.setEmptyView(null);
                            nm3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                j94 j94Var = (j94) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                o94 o94Var = j94Var.a;
                Surface surface = new Surface(surfaceTexture);
                o94Var.q1(surface);
                o94Var.U = surface;
                o94Var.f1(i10, i11);
                break;
            case 6:
                pt5 pt5Var = (pt5) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                fu5 fu5Var = pt5Var.b;
                if (i12 != 1) {
                    fu5Var.s.b(new jt5(fu5Var, str, b));
                }
                xw7.f(i13).k(xw7.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                pk7 pk7Var = (pk7) this.d;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.e;
                int i14 = this.b;
                int i15 = this.c;
                pk7Var.k1.clear();
                pk7Var.r1.clear();
                en7 messagesStorage = pk7Var.getMessagesStorage();
                messagesStorage.I();
                pk7Var.D4(true, messagesStorage.w, updates_difference.pts, i14, i15);
                pk7Var.Q1().p();
                break;
            case 8:
                yj7 yj7Var = (yj7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i16 = this.b;
                int i17 = this.c;
                yj7Var.h.m4(photos_photos.users, false);
                yj7Var.d(i16, i17, photos_photos);
                break;
            case 9:
                yj7 yj7Var2 = (yj7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i18 = this.b;
                int i19 = this.c;
                pk7 pk7Var2 = yj7Var2.h;
                pk7Var2.m4(messages_messages.users, false);
                pk7Var2.f4(messages_messages.chats, false);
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
                yj7Var2.d(i18, i19, tL_photos_photos);
                break;
            case 10:
                en7 en7Var = (en7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = en7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    en7Var.p(e, true);
                    return;
                }
            case 11:
                xw7 xw7Var = (xw7) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                xw7Var.l(objArr, i24, false);
                xw7Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                co9 co9Var = (co9) this.e;
                int i27 = this.c;
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = str2;
                TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
                tLMethod_payments_getSavedStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                ConnectionsManager.getInstance(i26).sendRequest(tLMethod_payments_getSavedStarGift, new fh7(co9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                a5c a5cVar = (a5c) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != a5cVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    a5cVar.k = -1;
                    if (bitmap == null) {
                        a5cVar.h.put(i29, true);
                        a5cVar.a.invalidate();
                        break;
                    } else {
                        if (a5cVar.g.size() >= a5cVar.i) {
                            SparseArray sparseArray = a5cVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                z4c z4cVar = (z4c) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = z4cVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        z4c z4cVar2 = new z4c();
                        z4cVar2.a = bitmap;
                        z4cVar2.b = SystemClock.uptimeMillis();
                        a5cVar.g.put(i29, z4cVar2);
                        a5cVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ cr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ cr1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ cr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
