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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cq1(lq7 lq7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = lq7Var;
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
                a77 messageObject = ((fl1) obj).getMessageObject();
                cv1 cv1Var = ((gt1) obj2).a.R;
                cv1Var.sb(this.b, messageObject.e1(), true, a77.B0(messageObject.k) == cv1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                fc2 fc2Var = (fc2) obj;
                cv1 cv1Var2 = ((mu1) obj2).a;
                if (cv1Var2.P1 != null) {
                    fc2Var.getLocationInWindow(new int[2]);
                    cv1Var2.P1.setTranslationY(b00.A(520.0f, r1[1] - r3.getTop(), i2));
                    cv1Var2.P1.p(0.0f, (-hl.M(16.0f)) + r1[0] + i3);
                    cv1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final ek3 ek3Var = (ek3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                fk3 fk3Var = ek3Var.h;
                gk3 gk3Var = ek3Var.i;
                ArrayList arrayList = gk3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    gk3Var.Y0 = null;
                    fk3Var.a.invalidate();
                    int M0 = fk3Var.c.M0();
                    if (M0 == i2 - 1) {
                        fk3Var.c.m(M0).requestLayout();
                    }
                    if (gk3Var.getMessagesController().G2(dialog.id, false)) {
                        gk3Var.getMessagesController().g2();
                        fk3Var.y.D();
                        fk3Var.b(true);
                        break;
                    } else {
                        int b4 = gk3Var.getMessagesController().b(gk3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            fk3Var.y.D();
                            fk3Var.b(true);
                        }
                        if (gk3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = qia.m1;
                                if (z) {
                                    qia.m1 = !z;
                                    SharedPreferences.Editor edit = ef7.e1().edit();
                                    edit.putBoolean("archiveHidden", qia.m1);
                                    edit.apply();
                                }
                                fk3Var.y.D();
                                if (i3 == 0) {
                                    gk3Var.T4(true, true);
                                    fk3Var.b(true);
                                    gk3Var.H2();
                                } else {
                                    fk3Var.b(true);
                                    if (!qia.m1 && fk3Var.c.K0() == 0) {
                                        gk3Var.g2 = true;
                                        fk3Var.a.z0(0, -hl.M(qia.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) gk3Var).currentAccount;
                                gk3Var.T1.add(0, (TLRPC.Dialog) gk3Var.n3(i, fk3Var.s, gk3Var.Y2, false).get(0));
                                fk3Var.b(true);
                                hl.e3(new Runnable() { // from class: dk3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        ek3 ek3Var2 = ek3Var;
                                        switch (b5) {
                                            case 0:
                                                ek3Var2.i.T4(false, true);
                                                break;
                                            default:
                                                ek3Var2.i.T4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                ub9 L = fk3Var.a.L(0);
                                if (L != null) {
                                    View view = L.a;
                                    if (view instanceof ag3) {
                                        ag3 ag3Var = (ag3) view;
                                        if (ag3Var.b2.n == 2) {
                                            ag3Var.c2 = true;
                                            ag3Var.d2 = 0.0f;
                                            xrb.u1.O(true, 0.0f);
                                            xrb.u1.start();
                                            ag3Var.invalidate();
                                        }
                                    }
                                }
                                hl.e3(new Runnable() { // from class: dk3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        ek3 ek3Var2 = ek3Var;
                                        switch (b5) {
                                            case 0:
                                                ek3Var2.i.T4(false, true);
                                                break;
                                            default:
                                                ek3Var2.i.T4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = ef7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || qia.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView v3 = gk3Var.v3();
                            if (v3 != null) {
                                v3.l(dialog.id, r6 != 0 ? 2 : 3, null, new lh7((Object) ek3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (gk3Var.Y2 != 0 && gk3Var.T1.isEmpty()) {
                            fk3Var.a.setEmptyView(null);
                            fk3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                d74 d74Var = ((y64) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                d74Var.q1(surface);
                d74Var.U = surface;
                d74Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                lp5 lp5Var = ((vo5) obj2).b;
                if (i2 != 1) {
                    lp5Var.s.c(new po5(lp5Var, str, b2));
                }
                lq7.f(i3).k(lq7.Z1, str, Integer.valueOf(i2));
                break;
            case 7:
                ef7 ef7Var = (ef7) obj2;
                ef7Var.i1.clear();
                ef7Var.p1.clear();
                uh7 messagesStorage = ef7Var.getMessagesStorage();
                messagesStorage.I();
                ef7Var.A4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ef7Var.O1().p();
                break;
            case 8:
                ne7 ne7Var = (ne7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                ne7Var.h.j4(photos_photos.users, false);
                ne7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                ne7 ne7Var2 = (ne7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ef7 ef7Var2 = ne7Var2.h;
                ef7Var2.j4(messages_messages.users, false);
                ef7Var2.c4(messages_messages.chats, false);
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
                ne7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                uh7 uh7Var = (uh7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = uh7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    uh7Var.p(e, true);
                    return;
                }
            default:
                lq7 lq7Var = (lq7) obj2;
                lq7Var.l((Object[]) obj, i2, false);
                lq7Var.q.remove(i3);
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
