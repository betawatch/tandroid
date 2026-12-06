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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class hr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hr1(yt7 yt7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = yt7Var;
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
                k97 messageObject = ((km1) obj).getMessageObject();
                gw1 gw1Var = ((ku1) obj2).a.R;
                gw1Var.tb(this.b, messageObject.f1(), true, k97.B0(messageObject.k) == gw1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                qd2 qd2Var = (qd2) obj;
                gw1 gw1Var2 = ((qv1) obj2).a;
                if (gw1Var2.P1 != null) {
                    qd2Var.getLocationInWindow(new int[2]);
                    gw1Var2.P1.setTranslationY(f10.A(520.0f, r1[1] - r3.getTop(), i2));
                    gw1Var2.P1.p(0.0f, (-ul.M(16.0f)) + r1[0] + i3);
                    gw1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final vl3 vl3Var = (vl3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                wl3 wl3Var = vl3Var.h;
                xl3 xl3Var = vl3Var.i;
                ArrayList arrayList = xl3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    xl3Var.Y0 = null;
                    wl3Var.a.invalidate();
                    int M0 = wl3Var.c.M0();
                    if (M0 == i2 - 1) {
                        wl3Var.c.m(M0).requestLayout();
                    }
                    if (xl3Var.getMessagesController().G2(dialog.id, false)) {
                        xl3Var.getMessagesController().g2();
                        wl3Var.y.D();
                        wl3Var.b(true);
                        break;
                    } else {
                        int b4 = xl3Var.getMessagesController().b(xl3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            wl3Var.y.D();
                            wl3Var.b(true);
                        }
                        if (xl3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = fma.l1;
                                if (z) {
                                    fma.l1 = !z;
                                    SharedPreferences.Editor edit = qh7.e1().edit();
                                    edit.putBoolean("archiveHidden", fma.l1);
                                    edit.apply();
                                }
                                wl3Var.y.D();
                                if (i3 == 0) {
                                    xl3Var.U4(true, true);
                                    wl3Var.b(true);
                                    xl3Var.H2();
                                } else {
                                    wl3Var.b(true);
                                    if (!fma.l1 && wl3Var.c.K0() == 0) {
                                        xl3Var.g2 = true;
                                        wl3Var.a.A0(0, -ul.M(fma.k1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) xl3Var).currentAccount;
                                xl3Var.T1.add(0, (TLRPC.Dialog) xl3Var.n3(i, wl3Var.s, xl3Var.Y2, false).get(0));
                                wl3Var.b(true);
                                ul.f3(new Runnable() { // from class: ul3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        vl3 vl3Var2 = vl3Var;
                                        switch (b5) {
                                            case 0:
                                                vl3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                vl3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                ef9 L = wl3Var.a.L(0);
                                if (L != null) {
                                    View view = L.a;
                                    if (view instanceof sh3) {
                                        sh3 sh3Var = (sh3) view;
                                        if (sh3Var.a2.n == 2) {
                                            sh3Var.b2 = true;
                                            sh3Var.c2 = 0.0f;
                                            svb.u1.P(true, 0.0f);
                                            svb.u1.start();
                                            sh3Var.invalidate();
                                        }
                                    }
                                }
                                ul.f3(new Runnable() { // from class: ul3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        vl3 vl3Var2 = vl3Var;
                                        switch (b5) {
                                            case 0:
                                                vl3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                vl3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = qh7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || fma.l1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView v3 = xl3Var.v3();
                            if (v3 != null) {
                                v3.l(dialog.id, r6 != 0 ? 2 : 3, null, new wj7((Object) vl3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (xl3Var.Y2 != 0 && xl3Var.T1.isEmpty()) {
                            wl3Var.a.setEmptyView(null);
                            wl3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                x84 x84Var = ((s84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                x84Var.q1(surface);
                x84Var.U = surface;
                x84Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                rr5 rr5Var = ((br5) obj2).b;
                if (i2 != 1) {
                    rr5Var.s.b(new vq5(rr5Var, str, b2));
                }
                yt7.f(i3).k(yt7.b2, str, Integer.valueOf(i2));
                break;
            case 7:
                qh7 qh7Var = (qh7) obj2;
                qh7Var.k1.clear();
                qh7Var.r1.clear();
                gk7 messagesStorage = qh7Var.getMessagesStorage();
                messagesStorage.I();
                qh7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                qh7Var.O1().p();
                break;
            case 8:
                zg7 zg7Var = (zg7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                zg7Var.h.k4(photos_photos.users, false);
                zg7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                zg7 zg7Var2 = (zg7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                qh7 qh7Var2 = zg7Var2.h;
                qh7Var2.k4(messages_messages.users, false);
                qh7Var2.d4(messages_messages.chats, false);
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
                zg7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                gk7 gk7Var = (gk7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = gk7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    gk7Var.p(e, true);
                    return;
                }
            default:
                yt7 yt7Var = (yt7) obj2;
                yt7Var.l((Object[]) obj, i2, false);
                yt7Var.q.remove(i3);
                break;
        }
    }

    public /* synthetic */ hr1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ hr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ hr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
