// default package

import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d77(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0077, code lost:
    
        if (r7 == null) goto L32;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        byte b2 = 1;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                k77 k77Var = (k77) obj2;
                y67 y67Var = (y67) obj;
                int i = k77Var.k;
                e eVar = k77Var.g;
                ewb importer = y67Var.getImporter();
                k77Var.r = importer;
                LongSparseArray longSparseArray = k77Var.d;
                qzc qzcVar = (qzc) longSparseArray.get(importer.user_id);
                if (qzcVar != null) {
                    eVar.getMessagesController().p4(qzcVar, false, false);
                    Point point = nm.q;
                    boolean z = point.x > point.y;
                    if (qzcVar.photo == null || z) {
                        k77Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", qzcVar.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        return;
                    }
                    if (k77Var.s == null) {
                        j77 j77Var = new j77(k77Var, eVar.getParentActivity(), (kf9) y67Var.getParent(), eVar.getResourceProvider(), k77Var.a);
                        k77Var.s = j77Var;
                        ewb ewbVar = k77Var.r;
                        cg0 avatarImageView = y67Var.getAvatarImageView();
                        j77Var.r = ewbVar;
                        j77Var.w = avatarImageView;
                        qzc b22 = gj7.w1(i).b2(Long.valueOf(ewbVar.user_id));
                        yt5 m = yt5.m(i, 0, b22);
                        yt5 m2 = yt5.m(i, 1, b22);
                        if (gj7.w1(i).c2(ewbVar.user_id) == null) {
                            gj7.w1(i).t3(0, b22, false);
                        }
                        s19 s19Var = j77Var.h;
                        s19Var.setParentAvatarImage(avatarImageView);
                        s19Var.M(ewbVar.user_id, true);
                        s19Var.H(null, m, m2, true);
                        j77Var.d.setText(n6f.r((qzc) longSparseArray.get(ewbVar.user_id)));
                        String str = ewbVar.about;
                        TextView textView = j77Var.e;
                        textView.setText(str);
                        textView.setVisibility(TextUtils.isEmpty(ewbVar.about) ? (byte) 8 : (byte) 0);
                        j77Var.H.requestLayout();
                        k77Var.s.setOnDismissListener(new n1(k77Var, (byte) 27));
                        k77Var.s.show();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                xa7 xa7Var = (xa7) obj2;
                xa7Var.n = (TLRPC.Document) obj;
                yv7.f(xa7Var.K1).k(yv7.D1, xa7Var);
                return;
            case 2:
                dd7 dd7Var = (dd7) obj2;
                jrc jrcVar = (jrc) obj;
                if (dd7Var.getParentActivity() != null) {
                    Toast.makeText(dd7Var.getParentActivity(), jrcVar.error, 1).show();
                    return;
                }
                return;
            case 3:
                gj7 gj7Var = (gj7) obj2;
                fid fidVar = (fid) obj;
                gj7Var.n1.clear();
                gj7Var.u1.clear();
                gj7Var.q4(fidVar.users, false);
                gj7Var.j4(fidVar.chats, false);
                return;
            case 4:
                gj7 gj7Var2 = (gj7) obj2;
                uvc uvcVar = (uvc) obj;
                long[] g2 = gj7Var2.getMessagesStorage().g2(uvcVar.random_id, 0L, null, uvcVar.id, 0, -1, 0);
                if (g2 != null) {
                    nm.h3(new in6((Object) gj7Var2, (Object) g2, (Object) uvcVar, (byte) 23));
                    return;
                }
                return;
            case 5:
                byc bycVar = (byc) obj;
                ((gj7) obj2).getNotificationCenter().k(78, 2, bycVar.message, bycVar.type);
                return;
            case 6:
                lvc lvcVar = (lvc) obj;
                ((gj7) obj2).getNotificationCenter().k(yv7.I2, Long.valueOf(lvcVar.call.id), lvcVar, Boolean.FALSE);
                return;
            case 7:
                iuc iucVar = (iuc) obj;
                ((gj7) obj2).getNotificationCenter().k(yv7.I2, Long.valueOf(iucVar.call.id), iucVar, Boolean.FALSE);
                return;
            case 8:
                vyc vycVar = (vyc) obj;
                ((gj7) obj2).getNotificationCenter().k(yv7.c5, Long.valueOf(vycVar.user_id), vycVar.action);
                return;
            case 9:
                cuc cucVar = (cuc) obj;
                ((gj7) obj2).getNotificationCenter().k(yv7.c5, Long.valueOf(-cucVar.chat_id), cucVar.action);
                return;
            case 10:
                gj7 gj7Var3 = (gj7) obj2;
                k6d k6dVar = (k6d) obj;
                gj7Var3.q4(k6dVar.users, false);
                gj7Var3.j4(k6dVar.chats, false);
                return;
            case 11:
                ((gj7) obj2).getNotificationCenter().k(78, 4, ((q9d) obj).terms_of_service);
                return;
            case 12:
                k9d k9dVar = (k9d) obj;
                ((gj7) obj2).q(k9dVar.pending_suggestions, k9dVar.dismissed_suggestions, k9dVar.custom_pending_suggestion);
                return;
            case 13:
                ((gj7) obj2).a3((l8d) obj);
                return;
            case 14:
                gj7 gj7Var4 = (gj7) obj2;
                bid bidVar = (bid) obj;
                gj7Var4.q4(bidVar.users, false);
                gj7Var4.j4(bidVar.chats, false);
                return;
            case 15:
                gj7 gj7Var5 = (gj7) obj2;
                r45 r45Var = (r45) obj;
                if (r45Var != null) {
                    r45Var.run();
                }
                gj7Var5.getNotificationCenter().k(2, 2);
                gj7Var5.getNotificationCenter().k(42, new Object[0]);
                return;
            case 16:
                gj7 gj7Var6 = (gj7) obj2;
                gj7Var6.getClass();
                gj7Var6.L0(((ltc) obj).channel_id, 1, 0L, null);
                return;
            case 17:
                xa7 xa7Var2 = (xa7) obj;
                long E0 = xa7.E0(xa7Var2.k);
                int j1 = xa7Var2.j1();
                xo6 xo6Var = ((gj7) obj2).F0;
                ArrayList arrayList = (ArrayList) xo6Var.f(E0);
                if (arrayList == null) {
                    arrayList = ss6.s(xo6Var, E0);
                }
                if (arrayList.contains(Integer.valueOf(j1))) {
                    return;
                }
                arrayList.add(Integer.valueOf(j1));
                return;
            case 18:
                gj7 gj7Var7 = (gj7) obj2;
                ezc ezcVar = (ezc) obj;
                gj7Var7.q4(ezcVar.users, false);
                gj7Var7.j4(ezcVar.chats, false);
                ArrayList<tub> arrayList2 = ezcVar.chats;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    gj7Var7.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    gj7Var7.getNotificationCenter().k(31, Long.valueOf(ezcVar.chats.get(0).id));
                    return;
                }
            case 19:
                gj7 gj7Var8 = (gj7) obj2;
                o6d o6dVar = (o6d) obj;
                gj7Var8.q4(o6dVar.users, false);
                gj7Var8.j4(o6dVar.chats, false);
                return;
            case 20:
                gj7 gj7Var9 = (gj7) obj2;
                wdd wddVar = (wdd) obj;
                gj7Var9.getClass();
                gj7Var9.q4(wddVar.users, false);
                gj7Var9.j4(wddVar.chats, false);
                return;
            case 21:
                d8f d8fVar = (d8f) obj2;
                Runnable runnable = (Runnable) obj;
                if (d8fVar != null) {
                    d8fVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 22:
                gj7 gj7Var10 = (gj7) obj2;
                ((gb7) obj).a(gj7Var10.V4);
                gj7Var10.U4 = false;
                return;
            case 23:
                ea2 ea2Var = (ea2) obj2;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj;
                if (ea2Var != null) {
                    ea2Var.a(tL_error);
                    return;
                }
                return;
            case 24:
                ov2 ov2Var = (ov2) obj2;
                qzc qzcVar2 = (qzc) obj;
                if (ov2Var != null) {
                    ov2Var.accept(qzcVar2);
                    return;
                }
                return;
            case 25:
                ((lq2) obj2).a(0, (TLRPC.TL_error) obj);
                return;
            case 26:
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                connectionsManager.sendRequest((hkd) obj, new wj5(connectionsManager, r5));
                return;
            case 27:
                aj7 aj7Var = (aj7) obj2;
                TLObject tLObject = (TLObject) obj;
                aj7Var.c = false;
                aj7Var.d = true;
                if (tLObject instanceof b4d) {
                    aj7Var.b.addAll(((b4d) tLObject).ids);
                }
                yv7.f(aj7Var.a).k(yv7.b4, new Object[0]);
                return;
            case 28:
                xl7 xl7Var = (xl7) obj2;
                mg2 mg2Var = (mg2) obj;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        SQLiteCursor queryFinalized = xl7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    uwb a = uwb.a(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    byteBufferValue.reuse();
                                    if (a instanceof wwb) {
                                        arrayList3.add((wwb) a);
                                    }
                                }
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteCursor = queryFinalized;
                                xl7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = queryFinalized;
                                tg4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                nm.h3(new av6(mg2Var, (byte) 14));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        nm.h3(new yj7(mg2Var, arrayList3, b2));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                } catch (Exception e4) {
                    e = e4;
                }
            default:
                ((ng7) obj2).a(((int[]) obj)[0]);
                return;
        }
    }
}
