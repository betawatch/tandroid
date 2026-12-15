// default package

import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ir1(uv7 uv7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = uv7Var;
        this.b = i;
        this.e = objArr;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        byte b2 = 2;
        final byte b3 = 1;
        int i2 = this.b;
        int i3 = this.c;
        Object obj = this.e;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ((gw1) obj2).didReceivedNotification(i2, i3, (Object[]) obj);
                break;
            case 1:
                db7 messageObject = ((lm1) obj).getMessageObject();
                gw1 gw1Var = ((ku1) obj2).a.R;
                gw1Var.qb(this.b, messageObject.f1(), true, db7.B0(messageObject.k) == gw1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                yd2 yd2Var = (yd2) obj;
                gw1 gw1Var2 = ((qv1) obj2).a;
                if (gw1Var2.P1 != null) {
                    yd2Var.getLocationInWindow(new int[2]);
                    gw1Var2.P1.setTranslationY(ds1.k(520.0f, r1[1] - r3.getTop(), i2));
                    gw1Var2.P1.p(0.0f, (-bm.M(16.0f)) + r1[0] + i3);
                    gw1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final mm3 mm3Var = (mm3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                nm3 nm3Var = mm3Var.h;
                om3 om3Var = mm3Var.i;
                ArrayList arrayList = om3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    om3Var.Y0 = null;
                    nm3Var.a.invalidate();
                    int M0 = nm3Var.c.M0();
                    if (M0 == i2 - 1) {
                        nm3Var.c.m(M0).requestLayout();
                    }
                    if (om3Var.getMessagesController().G2(dialog.id, false)) {
                        om3Var.getMessagesController().g2();
                        nm3Var.y.D();
                        nm3Var.b(true);
                        break;
                    } else {
                        int b4 = om3Var.getMessagesController().b(om3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            nm3Var.y.D();
                            nm3Var.b(true);
                        }
                        if (om3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = joa.m1;
                                if (z) {
                                    joa.m1 = !z;
                                    SharedPreferences.Editor edit = oj7.e1().edit();
                                    edit.putBoolean("archiveHidden", joa.m1);
                                    edit.apply();
                                }
                                nm3Var.y.D();
                                if (i3 == 0) {
                                    om3Var.V4(true, true);
                                    nm3Var.b(true);
                                    om3Var.I2();
                                } else {
                                    nm3Var.b(true);
                                    if (!joa.m1 && nm3Var.c.K0() == 0) {
                                        om3Var.g2 = true;
                                        nm3Var.a.B0(0, -bm.M(joa.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) om3Var).currentAccount;
                                om3Var.T1.add(0, (TLRPC.Dialog) om3Var.o3(i, nm3Var.s, om3Var.Y2, false).get(0));
                                nm3Var.b(true);
                                bm.g3(new Runnable() { // from class: lm3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        mm3 mm3Var2 = mm3Var;
                                        switch (b5) {
                                            case 0:
                                                mm3Var2.i.V4(false, true);
                                                break;
                                            default:
                                                mm3Var2.i.V4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                hh9 M = nm3Var.a.M(0);
                                if (M != null) {
                                    View view = M.a;
                                    if (view instanceof ki3) {
                                        ki3 ki3Var = (ki3) view;
                                        if (ki3Var.a2.n == 2) {
                                            ki3Var.b2 = true;
                                            ki3Var.c2 = 0.0f;
                                            gyb.s1.P(true, 0.0f);
                                            gyb.s1.start();
                                            ki3Var.invalidate();
                                        }
                                    }
                                }
                                bm.g3(new Runnable() { // from class: lm3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        mm3 mm3Var2 = mm3Var;
                                        switch (b5) {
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
                            SharedPreferences e1 = oj7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || joa.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView w3 = om3Var.w3();
                            if (w3 != null) {
                                w3.l(dialog.id, r6 != 0 ? 2 : 3, null, new sl7((Object) mm3Var, (Object) dialog, i4, (byte) 19));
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
                r94 r94Var = ((m94) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                r94Var.q1(surface);
                r94Var.U = surface;
                r94Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                ut5 ut5Var = ((et5) obj2).b;
                if (i2 != 1) {
                    ut5Var.s.b(new ys5(ut5Var, str, b2));
                }
                uv7.f(i3).k(uv7.b2, str, Integer.valueOf(i2));
                break;
            case 7:
                oj7 oj7Var = (oj7) obj2;
                oj7Var.k1.clear();
                oj7Var.r1.clear();
                cm7 messagesStorage = oj7Var.getMessagesStorage();
                messagesStorage.I();
                oj7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                oj7Var.O1().p();
                break;
            case 8:
                wi7 wi7Var = (wi7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                wi7Var.h.k4(photos_photos.users, false);
                wi7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                wi7 wi7Var2 = (wi7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                oj7 oj7Var2 = wi7Var2.h;
                oj7Var2.k4(messages_messages.users, false);
                oj7Var2.d4(messages_messages.chats, false);
                TLRPC.TL_photos_photos tL_photos_photos = new TLRPC.TL_photos_photos();
                tL_photos_photos.count = messages_messages.count;
                int i5 = 0;
                for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                    TLRPC.MessageAction messageAction = messages_messages.messages.get(i6).action;
                    if (messageAction != null) {
                        TLRPC.Photo photo = messageAction.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            tL_photos_photos.photos.add(photo);
                        }
                    }
                    i5++;
                }
                if (i2 == 0 && messages_messages.messages.size() >= messages_messages.count) {
                    tL_photos_photos.count -= i5;
                }
                wi7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                cm7 cm7Var = (cm7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = cm7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
                    executeFast.bindInteger(1, i2);
                    executeFast.bindInteger(2, i3);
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
                    cm7Var.p(e, true);
                    return;
                }
            default:
                uv7 uv7Var = (uv7) obj2;
                uv7Var.l((Object[]) obj, i2, false);
                uv7Var.q.remove(i3);
                break;
        }
    }

    public /* synthetic */ ir1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ ir1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ ir1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
