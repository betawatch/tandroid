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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cr1(es7 es7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = es7Var;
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
                ((cw1) obj2).didReceivedNotification(i2, i3, (Object[]) obj);
                break;
            case 1:
                u87 messageObject = ((fm1) obj).getMessageObject();
                cw1 cw1Var = ((gu1) obj2).a.R;
                cw1Var.tb(this.b, messageObject.f1(), true, u87.B0(messageObject.k) == cw1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                md2 md2Var = (md2) obj;
                cw1 cw1Var2 = ((mv1) obj2).a;
                if (cw1Var2.P1 != null) {
                    md2Var.getLocationInWindow(new int[2]);
                    cw1Var2.P1.setTranslationY(a10.A(520.0f, r1[1] - r3.getTop(), i2));
                    cw1Var2.P1.p(0.0f, (-pl.M(16.0f)) + r1[0] + i3);
                    cw1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final ql3 ql3Var = (ql3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                rl3 rl3Var = ql3Var.h;
                sl3 sl3Var = ql3Var.i;
                ArrayList arrayList = sl3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    sl3Var.Y0 = null;
                    rl3Var.a.invalidate();
                    int M0 = rl3Var.c.M0();
                    if (M0 == i2 - 1) {
                        rl3Var.c.m(M0).requestLayout();
                    }
                    if (sl3Var.getMessagesController().G2(dialog.id, false)) {
                        sl3Var.getMessagesController().g2();
                        rl3Var.y.D();
                        rl3Var.b(true);
                        break;
                    } else {
                        int b4 = sl3Var.getMessagesController().b(sl3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            rl3Var.y.D();
                            rl3Var.b(true);
                        }
                        if (sl3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = mka.l1;
                                if (z) {
                                    mka.l1 = !z;
                                    SharedPreferences.Editor edit = ah7.e1().edit();
                                    edit.putBoolean("archiveHidden", mka.l1);
                                    edit.apply();
                                }
                                rl3Var.y.D();
                                if (i3 == 0) {
                                    sl3Var.U4(true, true);
                                    rl3Var.b(true);
                                    sl3Var.I2();
                                } else {
                                    rl3Var.b(true);
                                    if (!mka.l1 && rl3Var.c.K0() == 0) {
                                        sl3Var.g2 = true;
                                        rl3Var.a.A0(0, -pl.M(mka.k1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) sl3Var).currentAccount;
                                sl3Var.T1.add(0, (TLRPC.Dialog) sl3Var.o3(i, rl3Var.s, sl3Var.Y2, false).get(0));
                                rl3Var.b(true);
                                pl.f3(new Runnable() { // from class: pl3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        ql3 ql3Var2 = ql3Var;
                                        switch (b5) {
                                            case 0:
                                                ql3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                ql3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                pd9 L = rl3Var.a.L(0);
                                if (L != null) {
                                    View view = L.a;
                                    if (view instanceof nh3) {
                                        nh3 nh3Var = (nh3) view;
                                        if (nh3Var.b2.n == 2) {
                                            nh3Var.c2 = true;
                                            nh3Var.d2 = 0.0f;
                                            wtb.u1.P(true, 0.0f);
                                            wtb.u1.start();
                                            nh3Var.invalidate();
                                        }
                                    }
                                }
                                pl.f3(new Runnable() { // from class: pl3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        ql3 ql3Var2 = ql3Var;
                                        switch (b5) {
                                            case 0:
                                                ql3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                ql3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = ah7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || mka.l1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView w3 = sl3Var.w3();
                            if (w3 != null) {
                                w3.l(dialog.id, r6 != 0 ? 2 : 3, null, new fj7((Object) ql3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (sl3Var.Y2 != 0 && sl3Var.T1.isEmpty()) {
                            rl3Var.a.setEmptyView(null);
                            rl3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                u84 u84Var = ((p84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                u84Var.q1(surface);
                u84Var.U = surface;
                u84Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                dr5 dr5Var = ((nq5) obj2).b;
                if (i2 != 1) {
                    dr5Var.s.b(new hq5(dr5Var, str, b2));
                }
                es7.f(i3).k(es7.Z1, str, Integer.valueOf(i2));
                break;
            case 7:
                ah7 ah7Var = (ah7) obj2;
                ah7Var.k1.clear();
                ah7Var.r1.clear();
                pj7 messagesStorage = ah7Var.getMessagesStorage();
                messagesStorage.I();
                ah7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ah7Var.O1().p();
                break;
            case 8:
                jg7 jg7Var = (jg7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                jg7Var.h.k4(photos_photos.users, false);
                jg7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                jg7 jg7Var2 = (jg7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ah7 ah7Var2 = jg7Var2.h;
                ah7Var2.k4(messages_messages.users, false);
                ah7Var2.d4(messages_messages.chats, false);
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
                jg7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                pj7 pj7Var = (pj7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = pj7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    pj7Var.p(e, true);
                    return;
                }
            default:
                es7 es7Var = (es7) obj2;
                es7Var.l((Object[]) obj, i2, false);
                es7Var.q.remove(i3);
                break;
        }
    }

    public /* synthetic */ cr1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ cr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ cr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
