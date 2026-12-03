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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class br1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ br1(es7 es7Var, int i, Object[] objArr, int i2) {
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
                ((bw1) obj2).didReceivedNotification(i2, i3, (Object[]) obj);
                break;
            case 1:
                t87 messageObject = ((em1) obj).getMessageObject();
                bw1 bw1Var = ((fu1) obj2).a.R;
                bw1Var.tb(this.b, messageObject.e1(), true, t87.B0(messageObject.k) == bw1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                ld2 ld2Var = (ld2) obj;
                bw1 bw1Var2 = ((lv1) obj2).a;
                if (bw1Var2.P1 != null) {
                    ld2Var.getLocationInWindow(new int[2]);
                    bw1Var2.P1.setTranslationY(z00.A(520.0f, r1[1] - r3.getTop(), i2));
                    bw1Var2.P1.p(0.0f, (-ol.M(16.0f)) + r1[0] + i3);
                    bw1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final pl3 pl3Var = (pl3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                ql3 ql3Var = pl3Var.h;
                rl3 rl3Var = pl3Var.i;
                ArrayList arrayList = rl3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    rl3Var.Y0 = null;
                    ql3Var.a.invalidate();
                    int M0 = ql3Var.c.M0();
                    if (M0 == i2 - 1) {
                        ql3Var.c.m(M0).requestLayout();
                    }
                    if (rl3Var.getMessagesController().F2(dialog.id, false)) {
                        rl3Var.getMessagesController().g2();
                        ql3Var.y.D();
                        ql3Var.b(true);
                        break;
                    } else {
                        int b4 = rl3Var.getMessagesController().b(rl3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            ql3Var.y.D();
                            ql3Var.b(true);
                        }
                        if (rl3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = mka.l1;
                                if (z) {
                                    mka.l1 = !z;
                                    SharedPreferences.Editor edit = zg7.e1().edit();
                                    edit.putBoolean("archiveHidden", mka.l1);
                                    edit.apply();
                                }
                                ql3Var.y.D();
                                if (i3 == 0) {
                                    rl3Var.U4(true, true);
                                    ql3Var.b(true);
                                    rl3Var.I2();
                                } else {
                                    ql3Var.b(true);
                                    if (!mka.l1 && ql3Var.c.K0() == 0) {
                                        rl3Var.g2 = true;
                                        ql3Var.a.A0(0, -ol.M(mka.k1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) rl3Var).currentAccount;
                                rl3Var.T1.add(0, (TLRPC.Dialog) rl3Var.o3(i, ql3Var.s, rl3Var.Y2, false).get(0));
                                ql3Var.b(true);
                                ol.e3(new Runnable() { // from class: ol3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        pl3 pl3Var2 = pl3Var;
                                        switch (b5) {
                                            case 0:
                                                pl3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                pl3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                pd9 L = ql3Var.a.L(0);
                                if (L != null) {
                                    View view = L.a;
                                    if (view instanceof mh3) {
                                        mh3 mh3Var = (mh3) view;
                                        if (mh3Var.b2.n == 2) {
                                            mh3Var.c2 = true;
                                            mh3Var.d2 = 0.0f;
                                            xtb.u1.O(true, 0.0f);
                                            xtb.u1.start();
                                            mh3Var.invalidate();
                                        }
                                    }
                                }
                                ol.e3(new Runnable() { // from class: ol3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        pl3 pl3Var2 = pl3Var;
                                        switch (b5) {
                                            case 0:
                                                pl3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                pl3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = zg7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || mka.l1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView w3 = rl3Var.w3();
                            if (w3 != null) {
                                w3.l(dialog.id, r6 != 0 ? 2 : 3, null, new fj7((Object) pl3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (rl3Var.Y2 != 0 && rl3Var.T1.isEmpty()) {
                            ql3Var.a.setEmptyView(null);
                            ql3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                t84 t84Var = ((o84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                t84Var.q1(surface);
                t84Var.U = surface;
                t84Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                cr5 cr5Var = ((mq5) obj2).b;
                if (i2 != 1) {
                    cr5Var.s.c(new gq5(cr5Var, str, b2));
                }
                es7.f(i3).k(es7.Z1, str, Integer.valueOf(i2));
                break;
            case 7:
                zg7 zg7Var = (zg7) obj2;
                zg7Var.i1.clear();
                zg7Var.p1.clear();
                pj7 messagesStorage = zg7Var.getMessagesStorage();
                messagesStorage.I();
                zg7Var.z4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                zg7Var.O1().p();
                break;
            case 8:
                ig7 ig7Var = (ig7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                ig7Var.h.i4(photos_photos.users, false);
                ig7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                ig7 ig7Var2 = (ig7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                zg7 zg7Var2 = ig7Var2.h;
                zg7Var2.i4(messages_messages.users, false);
                zg7Var2.b4(messages_messages.chats, false);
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
                ig7Var2.d(i2, i3, tL_photos_photos);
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

    public /* synthetic */ br1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ br1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ br1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
