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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class kr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kr1(ru7 ru7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = ru7Var;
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
                ((hw1) obj2).didReceivedNotification(i2, i3, (Object[]) obj);
                break;
            case 1:
                ca7 messageObject = ((mm1) obj).getMessageObject();
                hw1 hw1Var = ((lu1) obj2).a.R;
                hw1Var.ub(this.b, messageObject.f1(), true, ca7.B0(messageObject.k) == hw1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                td2 td2Var = (td2) obj;
                hw1 hw1Var2 = ((rv1) obj2).a;
                if (hw1Var2.P1 != null) {
                    td2Var.getLocationInWindow(new int[2]);
                    hw1Var2.P1.setTranslationY(j10.A(520.0f, r1[1] - r3.getTop(), i2));
                    hw1Var2.P1.p(0.0f, (-am.M(16.0f)) + r1[0] + i3);
                    hw1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final yl3 yl3Var = (yl3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                zl3 zl3Var = yl3Var.h;
                am3 am3Var = yl3Var.i;
                ArrayList arrayList = am3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    am3Var.Y0 = null;
                    zl3Var.a.invalidate();
                    int M0 = zl3Var.c.M0();
                    if (M0 == i2 - 1) {
                        zl3Var.c.m(M0).requestLayout();
                    }
                    if (am3Var.getMessagesController().G2(dialog.id, false)) {
                        am3Var.getMessagesController().g2();
                        zl3Var.y.D();
                        zl3Var.b(true);
                        break;
                    } else {
                        int b4 = am3Var.getMessagesController().b(am3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            zl3Var.y.D();
                            zl3Var.b(true);
                        }
                        if (am3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = uma.l1;
                                if (z) {
                                    uma.l1 = !z;
                                    SharedPreferences.Editor edit = li7.e1().edit();
                                    edit.putBoolean("archiveHidden", uma.l1);
                                    edit.apply();
                                }
                                zl3Var.y.D();
                                if (i3 == 0) {
                                    am3Var.V4(true, true);
                                    zl3Var.b(true);
                                    am3Var.I2();
                                } else {
                                    zl3Var.b(true);
                                    if (!uma.l1 && zl3Var.c.K0() == 0) {
                                        am3Var.g2 = true;
                                        zl3Var.a.A0(0, -am.M(uma.k1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) am3Var).currentAccount;
                                am3Var.T1.add(0, (TLRPC.Dialog) am3Var.o3(i, zl3Var.s, am3Var.Y2, false).get(0));
                                zl3Var.b(true);
                                am.g3(new Runnable() { // from class: xl3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        yl3 yl3Var2 = yl3Var;
                                        switch (b5) {
                                            case 0:
                                                yl3Var2.i.V4(false, true);
                                                break;
                                            default:
                                                yl3Var2.i.V4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                zf9 L = zl3Var.a.L(0);
                                if (L != null) {
                                    View view = L.a;
                                    if (view instanceof xh3) {
                                        xh3 xh3Var = (xh3) view;
                                        if (xh3Var.a2.n == 2) {
                                            xh3Var.b2 = true;
                                            xh3Var.c2 = 0.0f;
                                            jwb.u1.P(true, 0.0f);
                                            jwb.u1.start();
                                            xh3Var.invalidate();
                                        }
                                    }
                                }
                                am.g3(new Runnable() { // from class: xl3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        yl3 yl3Var2 = yl3Var;
                                        switch (b5) {
                                            case 0:
                                                yl3Var2.i.V4(false, true);
                                                break;
                                            default:
                                                yl3Var2.i.V4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = li7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || uma.l1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView w3 = am3Var.w3();
                            if (w3 != null) {
                                w3.l(dialog.id, r6 != 0 ? 2 : 3, null, new pk7((Object) yl3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (am3Var.Y2 != 0 && am3Var.T1.isEmpty()) {
                            zl3Var.a.setEmptyView(null);
                            zl3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                a94 a94Var = ((v84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                a94Var.q1(surface);
                a94Var.U = surface;
                a94Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                us5 us5Var = ((es5) obj2).b;
                if (i2 != 1) {
                    us5Var.s.b(new yr5(us5Var, str, b2));
                }
                ru7.f(i3).k(ru7.b2, str, Integer.valueOf(i2));
                break;
            case 7:
                li7 li7Var = (li7) obj2;
                li7Var.k1.clear();
                li7Var.r1.clear();
                zk7 messagesStorage = li7Var.getMessagesStorage();
                messagesStorage.I();
                li7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                li7Var.O1().p();
                break;
            case 8:
                th7 th7Var = (th7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                th7Var.h.k4(photos_photos.users, false);
                th7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                th7 th7Var2 = (th7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                li7 li7Var2 = th7Var2.h;
                li7Var2.k4(messages_messages.users, false);
                li7Var2.d4(messages_messages.chats, false);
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
                th7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                zk7 zk7Var = (zk7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = zk7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    zk7Var.p(e, true);
                    return;
                }
            default:
                ru7 ru7Var = (ru7) obj2;
                ru7Var.l((Object[]) obj, i2, false);
                ru7Var.q.remove(i3);
                break;
        }
    }

    public /* synthetic */ kr1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ kr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ kr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
