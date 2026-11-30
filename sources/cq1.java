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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cq1(ep7 ep7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = ep7Var;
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
                ((cv1) obj2).didReceivedNotification(i2, i3, (Object[]) obj);
                break;
            case 1:
                y57 messageObject = ((fl1) obj).getMessageObject();
                cv1 cv1Var = ((gt1) obj2).a.R;
                cv1Var.sb(this.b, messageObject.e1(), true, y57.B0(messageObject.k) == cv1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                ec2 ec2Var = (ec2) obj;
                cv1 cv1Var2 = ((mu1) obj2).a;
                if (cv1Var2.P1 != null) {
                    ec2Var.getLocationInWindow(new int[2]);
                    cv1Var2.P1.setTranslationY(b00.A(520.0f, r1[1] - r3.getTop(), i2));
                    cv1Var2.P1.p(0.0f, (-gl.M(16.0f)) + r1[0] + i3);
                    cv1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final bk3 bk3Var = (bk3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                ck3 ck3Var = bk3Var.h;
                dk3 dk3Var = bk3Var.i;
                ArrayList arrayList = dk3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    dk3Var.Y0 = null;
                    ck3Var.a.invalidate();
                    int M0 = ck3Var.c.M0();
                    if (M0 == i2 - 1) {
                        ck3Var.c.m(M0).requestLayout();
                    }
                    if (dk3Var.getMessagesController().G2(dialog.id, false)) {
                        dk3Var.getMessagesController().g2();
                        ck3Var.y.D();
                        ck3Var.b(true);
                        break;
                    } else {
                        int b4 = dk3Var.getMessagesController().b(dk3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            ck3Var.y.D();
                            ck3Var.b(true);
                        }
                        if (dk3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = kha.m1;
                                if (z) {
                                    kha.m1 = !z;
                                    SharedPreferences.Editor edit = ce7.e1().edit();
                                    edit.putBoolean("archiveHidden", kha.m1);
                                    edit.apply();
                                }
                                ck3Var.y.D();
                                if (i3 == 0) {
                                    dk3Var.T4(true, true);
                                    ck3Var.b(true);
                                    dk3Var.H2();
                                } else {
                                    ck3Var.b(true);
                                    if (!kha.m1 && ck3Var.c.K0() == 0) {
                                        dk3Var.g2 = true;
                                        ck3Var.a.z0(0, -gl.M(kha.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) dk3Var).currentAccount;
                                dk3Var.T1.add(0, (TLRPC.Dialog) dk3Var.n3(i, ck3Var.s, dk3Var.Y2, false).get(0));
                                ck3Var.b(true);
                                gl.e3(new Runnable() { // from class: ak3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        bk3 bk3Var2 = bk3Var;
                                        switch (b5) {
                                            case 0:
                                                bk3Var2.i.T4(false, true);
                                                break;
                                            default:
                                                bk3Var2.i.T4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                na9 L = ck3Var.a.L(0);
                                if (L != null) {
                                    View view = L.a;
                                    if (view instanceof xf3) {
                                        xf3 xf3Var = (xf3) view;
                                        if (xf3Var.b2.n == 2) {
                                            xf3Var.c2 = true;
                                            xf3Var.d2 = 0.0f;
                                            pqb.u1.O(true, 0.0f);
                                            pqb.u1.start();
                                            xf3Var.invalidate();
                                        }
                                    }
                                }
                                gl.e3(new Runnable() { // from class: ak3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        bk3 bk3Var2 = bk3Var;
                                        switch (b5) {
                                            case 0:
                                                bk3Var2.i.T4(false, true);
                                                break;
                                            default:
                                                bk3Var2.i.T4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = ce7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || kha.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView v3 = dk3Var.v3();
                            if (v3 != null) {
                                v3.l(dialog.id, r6 != 0 ? 2 : 3, null, new ig7((Object) bk3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (dk3Var.Y2 != 0 && dk3Var.T1.isEmpty()) {
                            ck3Var.a.setEmptyView(null);
                            ck3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                b74 b74Var = ((w64) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                b74Var.q1(surface);
                b74Var.U = surface;
                b74Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                ho5 ho5Var = ((rn5) obj2).b;
                if (i2 != 1) {
                    ho5Var.s.c(new ln5(ho5Var, str, b2));
                }
                ep7.f(i3).k(ep7.Z1, str, Integer.valueOf(i2));
                break;
            case 7:
                ce7 ce7Var = (ce7) obj2;
                ce7Var.i1.clear();
                ce7Var.p1.clear();
                rg7 messagesStorage = ce7Var.getMessagesStorage();
                messagesStorage.I();
                ce7Var.A4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ce7Var.O1().p();
                break;
            case 8:
                ld7 ld7Var = (ld7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                ld7Var.h.j4(photos_photos.users, false);
                ld7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                ld7 ld7Var2 = (ld7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ce7 ce7Var2 = ld7Var2.h;
                ce7Var2.j4(messages_messages.users, false);
                ce7Var2.c4(messages_messages.chats, false);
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
                ld7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                rg7 rg7Var = (rg7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = rg7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    rg7Var.p(e, true);
                    return;
                }
            default:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.l((Object[]) obj, i2, false);
                ep7Var.q.remove(i3);
                break;
        }
    }

    public /* synthetic */ cq1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ cq1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ cq1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
