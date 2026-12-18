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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cs1(v18 v18Var, int i, Object[] objArr, int i2) {
        this.a = (byte) 11;
        this.d = v18Var;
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
                ((zw1) obj2).didReceivedNotification(i2, i3, (Object[]) obj);
                break;
            case 1:
                ug7 messageObject = ((hn1) obj).getMessageObject();
                zw1 zw1Var = ((cv1) obj2).a.U;
                zw1Var.xb(this.b, messageObject.f1(), true, ug7.B0(messageObject.k) == zw1Var.g7 ? 1 : 0, true, 0, Integer.valueOf(i3), null, null);
                break;
            case 2:
                bf2 bf2Var = (bf2) obj;
                zw1 zw1Var2 = ((jw1) obj2).a;
                if (zw1Var2.S1 != null) {
                    bf2Var.getLocationInWindow(new int[2]);
                    zw1Var2.S1.setTranslationY(fr1.h(520.0f, r1[1] - r3.getTop(), i2));
                    zw1Var2.S1.q(0.0f, (-cm.M(16.0f)) + r1[0] + i3);
                    zw1Var2.S1.x();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(i2, (String) obj2, (String) obj, i3);
                break;
            case 4:
                final zo3 zo3Var = (zo3) obj2;
                TLRPC.Dialog dialog = (TLRPC.Dialog) obj;
                ap3 ap3Var = zo3Var.h;
                bp3 bp3Var = zo3Var.i;
                ArrayList arrayList = bp3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i4 = dialog.pinnedNum;
                    bp3Var.b1 = null;
                    ap3Var.a.invalidate();
                    int M0 = ap3Var.c.M0();
                    if (M0 == i2 - 1) {
                        ap3Var.c.m(M0).requestLayout();
                    }
                    if (bp3Var.getMessagesController().G2(dialog.id, false)) {
                        bp3Var.getMessagesController().g2();
                        ap3Var.y.D();
                        ap3Var.b(true);
                        break;
                    } else {
                        int b4 = bp3Var.getMessagesController().b(bp3Var.b3 == 0 ? 1 : 0, -1, dialog.id);
                        if (b4 != 2 || i3 != 0) {
                            ap3Var.y.D();
                            ap3Var.b(true);
                        }
                        if (bp3Var.b3 == 0) {
                            if (b4 == 2) {
                                boolean z = hwa.m1;
                                if (z) {
                                    hwa.m1 = !z;
                                    SharedPreferences.Editor edit = ep7.e1().edit();
                                    edit.putBoolean("archiveHidden", hwa.m1);
                                    edit.apply();
                                }
                                ap3Var.y.D();
                                if (i3 == 0) {
                                    bp3Var.c5(true, true);
                                    ap3Var.b(true);
                                    bp3Var.P2();
                                } else {
                                    ap3Var.b(true);
                                    if (!hwa.m1 && ap3Var.c.K0() == 0) {
                                        bp3Var.j2 = true;
                                        ap3Var.a.C0(0, -cm.M(hwa.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) bp3Var).currentAccount;
                                bp3Var.W1.add(0, (TLRPC.Dialog) bp3Var.v3(i, ap3Var.s, bp3Var.b3, false).get(0));
                                ap3Var.b(true);
                                cm.g3(new Runnable() { // from class: yo3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = r2;
                                        zo3 zo3Var2 = zo3Var;
                                        switch (b5) {
                                            case 0:
                                                zo3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                zo3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b4 == 1) {
                                co9 N = ap3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof yk3) {
                                        yk3 yk3Var = (yk3) view;
                                        if (yk3Var.d2.n == 2) {
                                            yk3Var.e2 = true;
                                            yk3Var.f2 = 0.0f;
                                            j6c.s1.P(true, 0.0f);
                                            j6c.s1.start();
                                            yk3Var.invalidate();
                                        }
                                    }
                                }
                                cm.g3(new Runnable() { // from class: yo3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b5 = b3;
                                        zo3 zo3Var2 = zo3Var;
                                        switch (b5) {
                                            case 0:
                                                zo3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                zo3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences e1 = ep7.e1();
                            r6 = (e1.getBoolean("archivehint_l", false) || hwa.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                e1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = bp3Var.D3();
                            if (D3 != null) {
                                D3.l(dialog.id, r6 != 0 ? 2 : 3, null, new ir7((Object) zo3Var, (Object) dialog, i4, (byte) 19));
                            }
                        }
                        if (bp3Var.b3 != 0 && bp3Var.W1.isEmpty()) {
                            ap3Var.a.setEmptyView(null);
                            ap3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                vc4 vc4Var = ((pc4) obj2).a;
                Surface surface = new Surface((SurfaceTexture) obj);
                vc4Var.t1(surface);
                vc4Var.U = surface;
                vc4Var.g1(i2, i3);
                break;
            case 6:
                String str = (String) obj;
                py5 py5Var = ((zx5) obj2).b;
                if (i2 != 1) {
                    py5Var.s.b(new tx5(py5Var, str, b2));
                }
                v18.f(i3).k(v18.b2, str, Integer.valueOf(i2));
                break;
            case 7:
                ep7 ep7Var = (ep7) obj2;
                ep7Var.n1.clear();
                ep7Var.u1.clear();
                sr7 messagesStorage = ep7Var.getMessagesStorage();
                messagesStorage.I();
                ep7Var.B4(true, messagesStorage.w, ((TLRPC.updates_Difference) obj).pts, this.b, this.c);
                ep7Var.O1().p();
                break;
            case 8:
                no7 no7Var = (no7) obj2;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) obj;
                no7Var.h.k4(photos_photos.users, false);
                no7Var.d(i2, i3, photos_photos);
                break;
            case 9:
                no7 no7Var2 = (no7) obj2;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                ep7 ep7Var2 = no7Var2.h;
                ep7Var2.k4(messages_messages.users, false);
                ep7Var2.d4(messages_messages.chats, false);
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
                no7Var2.d(i2, i3, tL_photos_photos);
                break;
            case 10:
                sr7 sr7Var = (sr7) obj2;
                byte[] bArr = (byte[]) obj;
                try {
                    SQLitePreparedStatement executeFast = sr7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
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
                    sr7Var.p(e, true);
                    return;
                }
            default:
                v18 v18Var = (v18) obj2;
                v18Var.l((Object[]) obj, i2, false);
                v18Var.q.remove(i3);
                break;
        }
    }

    public /* synthetic */ cs1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    public /* synthetic */ cs1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ cs1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}
