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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mr1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mr1(dv7 dv7Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = dv7Var;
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
                ((kw1) obj2).didReceivedNotification(i2, i3, (Object[]) obj);
                break;
            case 1:
                pa7 messageObject = ((pm1) obj).getMessageObject();
                kw1 kw1Var = ((ou1) obj2).a.R;
                kw1Var.tb(this.b, messageObject.f1(), true, pa7.B0(messageObject.k) == kw1Var.d7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                vd2 vd2Var = (vd2) obj;
                kw1 kw1Var2 = ((uv1) obj2).a;
                if (kw1Var2.P1 != null) {
                    vd2Var.getLocationInWindow(new int[2]);
                    kw1Var2.P1.setTranslationY(k10.A(520.0f, r1[1] - r3.getTop(), i2));
                    kw1Var2.P1.p(0.0f, (-bm.M(16.0f)) + r1[0] + i3);
                    kw1Var2.P1.w();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final zl3 zl3Var = (zl3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                am3 am3Var = zl3Var.h;
                bm3 bm3Var = zl3Var.i;
                ArrayList arrayList = bm3Var.T1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    bm3Var.Y0 = null;
                    am3Var.a.invalidate();
                    int M0 = am3Var.c.M0();
                    if (M0 == i2 - 1) {
                        am3Var.c.m(M0).requestLayout();
                    }
                    if (bm3Var.getMessagesController().G2(dialog.id, false)) {
                        bm3Var.getMessagesController().g2();
                        am3Var.y.D();
                        am3Var.b(true);
                        break;
                    } else {
                        int b4 = bm3Var.getMessagesController().b(bm3Var.Y2 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            am3Var.y.D();
                            am3Var.b(true);
                        }
                        if (bm3Var.Y2 == 0) {
                            if (b4 == 2) {
                                boolean z = bna.l1;
                                if (z) {
                                    bna.l1 = !z;
                                    SharedPreferences.Editor edit = xi7.e1().edit();
                                    edit.putBoolean("archiveHidden", bna.l1);
                                    edit.apply();
                                }
                                am3Var.y.D();
                                if (i3 == 0) {
                                    bm3Var.U4(true, true);
                                    am3Var.b(true);
                                    bm3Var.H2();
                                } else {
                                    am3Var.b(true);
                                    if (!bna.l1 && am3Var.c.K0() == 0) {
                                        bm3Var.g2 = true;
                                        am3Var.a.A0(0, -bm.M(bna.k1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) bm3Var).currentAccount;
                                bm3Var.T1.add(0, (TLRPC.Dialog) bm3Var.n3(i, am3Var.s, bm3Var.Y2, false).get(0));
                                am3Var.b(true);
                                bm.g3(new Runnable() { // from class: yl3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        zl3 zl3Var2 = zl3Var;
                                        switch (b5) {
                                            case 0:
                                                zl3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                zl3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                ig9 L = am3Var.a.L(0);
                                if (L != null) {
                                    View view = L.a;
                                    if (view instanceof yh3) {
                                        yh3 yh3Var = (yh3) view;
                                        if (yh3Var.a2.n == 2) {
                                            yh3Var.b2 = true;
                                            yh3Var.c2 = 0.0f;
                                            nwb.u1.P(true, 0.0f);
                                            nwb.u1.start();
                                            yh3Var.invalidate();
                                        }
                                    }
                                }
                                bm.g3(new Runnable() { // from class: yl3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        zl3 zl3Var2 = zl3Var;
                                        switch (b5) {
                                            case 0:
                                                zl3Var2.i.U4(false, true);
                                                break;
                                            default:
                                                zl3Var2.i.U4(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = xi7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || bna.l1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView v3 = bm3Var.v3();
                            if (v3 != null) {
                                v3.l(dialog.id, r6 != 0 ? 2 : 3, null, new cl7((Object) zl3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (bm3Var.Y2 != 0 && bm3Var.T1.isEmpty()) {
                            am3Var.a.setEmptyView(null);
                            am3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                b94 b94Var = ((w84) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                b94Var.q1(surface);
                b94Var.U = surface;
                b94Var.f1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                vs5 vs5Var = ((fs5) obj2).b;
                if (i2 != 1) {
                    vs5Var.s.b(new zr5(vs5Var, str, b2));
                }
                dv7.f(i3).k(dv7.b2, str, Integer.valueOf(i2));
                break;
            case 7:
                xi7 xi7Var = (xi7) obj2;
                xi7Var.k1.clear();
                xi7Var.r1.clear();
                ml7 messagesStorage = xi7Var.getMessagesStorage();
                messagesStorage.I();
                xi7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                xi7Var.O1().p();
                break;
            case 8:
                gi7 gi7Var = (gi7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                gi7Var.h.k4(photos_photos.users, false);
                gi7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                gi7 gi7Var2 = (gi7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                xi7 xi7Var2 = gi7Var2.h;
                xi7Var2.k4(messages_messages.users, false);
                xi7Var2.d4(messages_messages.chats, false);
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
                gi7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                ml7 ml7Var = (ml7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = ml7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    ml7Var.p(e, true);
                    return;
                }
            default:
                dv7 dv7Var = (dv7) obj2;
                dv7Var.l((Object[]) obj, i2, false);
                dv7Var.q.remove(i3);
                break;
        }
    }

    public /* synthetic */ mr1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ mr1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ mr1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
