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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oq1(or7 or7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = or7Var;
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
                ((ov1) obj2).didReceivedNotification(i2, i3, (Object[]) obj);
                break;
            case 1:
                z77 messageObject = ((rl1) obj).getMessageObject();
                ov1 ov1Var = ((st1) obj2).a.R;
                ov1Var.tb(this.b, messageObject.e1(), true, z77.B0(messageObject.k) == ov1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                yc2 yc2Var = (yc2) obj;
                ov1 ov1Var2 = ((yu1) obj2).a;
                if (ov1Var2.P1 != null) {
                    yc2Var.getLocationInWindow(new int[2]);
                    ov1Var2.P1.setTranslationY(m00.A(520.0f, r1[1] - r3.getTop(), i2));
                    ov1Var2.P1.p(0.0f, (-gl.M(16.0f)) + r1[0] + i3);
                    ov1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final wk3 wk3Var = (wk3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                xk3 xk3Var = wk3Var.h;
                yk3 yk3Var = wk3Var.i;
                ArrayList arrayList = yk3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    yk3Var.Y0 = null;
                    xk3Var.a.invalidate();
                    int M0 = xk3Var.c.M0();
                    if (M0 == i2 - 1) {
                        xk3Var.c.m(M0).requestLayout();
                    }
                    if (yk3Var.getMessagesController().G2(dialog.id, false)) {
                        yk3Var.getMessagesController().g2();
                        xk3Var.y.D();
                        xk3Var.b(true);
                        break;
                    } else {
                        int b4 = yk3Var.getMessagesController().b(yk3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            xk3Var.y.D();
                            xk3Var.b(true);
                        }
                        if (yk3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = wja.m1;
                                if (z) {
                                    wja.m1 = !z;
                                    SharedPreferences.Editor edit = fg7.e1().edit();
                                    edit.putBoolean("archiveHidden", wja.m1);
                                    edit.apply();
                                }
                                xk3Var.y.D();
                                if (i3 == 0) {
                                    yk3Var.U4(true, true);
                                    xk3Var.b(true);
                                    yk3Var.I2();
                                } else {
                                    xk3Var.b(true);
                                    if (!wja.m1 && xk3Var.c.K0() == 0) {
                                        yk3Var.g2 = true;
                                        xk3Var.a.A0(0, -gl.M(wja.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) yk3Var).currentAccount;
                                yk3Var.T1.add(0, (TLRPC.Dialog) yk3Var.o3(i, xk3Var.s, yk3Var.Y2, false).get(0));
                                xk3Var.b(true);
                                gl.e3(new Runnable() { // from class: vk3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        wk3 wk3Var2 = wk3Var;
                                        switch (b5) {
                                            case 0:
                                                wk3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                wk3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                zc9 L = xk3Var.a.L(0);
                                if (L != null) {
                                    View view = L.a;
                                    if (view instanceof tg3) {
                                        tg3 tg3Var = (tg3) view;
                                        if (tg3Var.b2.n == 2) {
                                            tg3Var.c2 = true;
                                            tg3Var.d2 = 0.0f;
                                            etb.u1.O(true, 0.0f);
                                            etb.u1.start();
                                            tg3Var.invalidate();
                                        }
                                    }
                                }
                                gl.e3(new Runnable() { // from class: vk3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        wk3 wk3Var2 = wk3Var;
                                        switch (b5) {
                                            case 0:
                                                wk3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                wk3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = fg7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || wja.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView w3 = yk3Var.w3();
                            if (w3 != null) {
                                w3.l(dialog.id, r6 != 0 ? 2 : 3, null, new li7((Object) wk3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (yk3Var.Y2 != 0 && yk3Var.T1.isEmpty()) {
                            xk3Var.a.setEmptyView(null);
                            xk3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                y74 y74Var = ((t74) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                y74Var.q1(surface);
                y74Var.U = surface;
                y74Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                hq5 hq5Var = ((rp5) obj2).b;
                if (i2 != 1) {
                    hq5Var.s.c(new lp5(hq5Var, str, b2));
                }
                or7.f(i3).k(or7.Z1, str, Integer.valueOf(i2));
                break;
            case 7:
                fg7 fg7Var = (fg7) obj2;
                fg7Var.i1.clear();
                fg7Var.p1.clear();
                vi7 messagesStorage = fg7Var.getMessagesStorage();
                messagesStorage.I();
                fg7Var.A4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                fg7Var.O1().p();
                break;
            case 8:
                of7 of7Var = (of7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                of7Var.h.j4(photos_photos.users, false);
                of7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                of7 of7Var2 = (of7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                fg7 fg7Var2 = of7Var2.h;
                fg7Var2.j4(messages_messages.users, false);
                fg7Var2.c4(messages_messages.chats, false);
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
                of7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                vi7 vi7Var = (vi7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = vi7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    vi7Var.p(e, true);
                    return;
                }
            default:
                or7 or7Var = (or7) obj2;
                or7Var.l((Object[]) obj, i2, false);
                or7Var.q.remove(i3);
                break;
        }
    }

    public /* synthetic */ oq1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ oq1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ oq1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
