// default package

import android.graphics.Point;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tz6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l9a l9aVar;
        byte b = this.a;
        byte b2 = 3;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ResultReceiver resultReceiver = (ResultReceiver) obj;
                try {
                    l9aVar = (l9a) ((np5) obj2).a;
                    d7i.l(l9aVar, "SessionResult must not be null");
                } catch (InterruptedException e) {
                    e = e;
                    dog.h("MediaSessionLegacyStub", "Custom command failed", e);
                    l9aVar = new l9a(-1);
                } catch (CancellationException e2) {
                    dog.h("MediaSessionLegacyStub", "Custom command cancelled", e2);
                    l9aVar = new l9a(1);
                } catch (ExecutionException e3) {
                    e = e3;
                    dog.h("MediaSessionLegacyStub", "Custom command failed", e);
                    l9aVar = new l9a(-1);
                }
                resultReceiver.send(l9aVar.a, l9aVar.b);
                break;
            case 1:
                ((ct2) obj2).accept((g17) obj);
                break;
            case 2:
                n7 n7Var = (n7) obj;
                ((bz1) obj2).s0(true);
                n7Var.requestFocus();
                pm.h3(new pu5(n7Var, b2));
                break;
            case 3:
                a27 a27Var = (a27) obj2;
                z17 z17Var = (z17) obj;
                int i = a27Var.k;
                e eVar = a27Var.g;
                inb importer = z17Var.getImporter();
                a27Var.r = importer;
                LongSparseArray longSparseArray = a27Var.d;
                w8d w8dVar = (w8d) longSparseArray.get(importer.user_id);
                if (w8dVar != null) {
                    eVar.getMessagesController().n4(w8dVar, false, false);
                    Point point = pm.q;
                    boolean z = point.x > point.y;
                    if (w8dVar.photo != null && !z) {
                        if (a27Var.s == null) {
                            j27 j27Var = new j27(a27Var, eVar.getParentActivity(), (a89) z17Var.getParent(), eVar.getResourceProvider(), a27Var.a);
                            a27Var.s = j27Var;
                            inb inbVar = a27Var.r;
                            vf0 avatarImageView = z17Var.getAvatarImageView();
                            j27Var.r = inbVar;
                            j27Var.w = avatarImageView;
                            w8d b22 = rd7.w1(i).b2(Long.valueOf(inbVar.user_id));
                            vo5 m = vo5.m(i, 0, b22);
                            vo5 m2 = vo5.m(i, 1, b22);
                            if (rd7.w1(i).c2(inbVar.user_id) == null) {
                                rd7.w1(i).r3(0, b22, false);
                            }
                            wu8 wu8Var = j27Var.h;
                            wu8Var.setParentAvatarImage(avatarImageView);
                            wu8Var.M(inbVar.user_id, true);
                            wu8Var.H(null, m, m2, true);
                            j27Var.d.setText(hif.r((w8d) longSparseArray.get(inbVar.user_id)));
                            String str = inbVar.about;
                            TextView textView = j27Var.e;
                            textView.setText(str);
                            textView.setVisibility(TextUtils.isEmpty(inbVar.about) ? (byte) 8 : (byte) 0);
                            j27Var.H.requestLayout();
                            a27Var.s.setOnDismissListener(new n1(a27Var, (byte) 27));
                            a27Var.s.show();
                            break;
                        }
                    } else {
                        a27Var.b = true;
                        eVar.dismissCurrentDialog();
                        Bundle bundle = new Bundle();
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        bundle.putLong("user_id", w8dVar.id);
                        bundle.putBoolean("removeFragmentOnChatOpen", false);
                        eVar.presentFragment(profileActivity);
                        break;
                    }
                }
                break;
            case 4:
                n57 n57Var = (n57) obj2;
                n57Var.n = (dsb) obj;
                jq7.f(n57Var.K1).k(jq7.D1, n57Var);
                break;
            case 5:
                o77 o77Var = (o77) obj2;
                mzc mzcVar = (mzc) obj;
                if (o77Var.getParentActivity() != null) {
                    Toast.makeText(o77Var.getParentActivity(), mzcVar.error, 1).show();
                    break;
                }
                break;
            case 6:
                rd7 rd7Var = (rd7) obj2;
                ztd ztdVar = (ztd) obj;
                rd7Var.n1.clear();
                rd7Var.u1.clear();
                rd7Var.o4(ztdVar.users, false);
                rd7Var.h4(ztdVar.chats, false);
                break;
            case 7:
                rd7 rd7Var2 = (rd7) obj2;
                z4d z4dVar = (z4d) obj;
                long[] h2 = rd7Var2.getMessagesStorage().h2(z4dVar.random_id, 0L, null, z4dVar.id, 0, -1, 0);
                if (h2 != null) {
                    pm.h3(new yh6(rd7Var2, h2, z4dVar, (byte) 24));
                    break;
                }
                break;
            case 8:
                g7d g7dVar = (g7d) obj;
                ((rd7) obj2).getNotificationCenter().k(78, 2, g7dVar.message, g7dVar.type);
                break;
            case 9:
                q4d q4dVar = (q4d) obj;
                ((rd7) obj2).getNotificationCenter().k(jq7.I2, Long.valueOf(q4dVar.call.id), q4dVar, Boolean.FALSE);
                break;
            case 10:
                n3d n3dVar = (n3d) obj;
                ((rd7) obj2).getNotificationCenter().k(jq7.I2, Long.valueOf(n3dVar.call.id), n3dVar, Boolean.FALSE);
                break;
            case 11:
                b8d b8dVar = (b8d) obj;
                ((rd7) obj2).getNotificationCenter().k(jq7.c5, Long.valueOf(b8dVar.user_id), b8dVar.action);
                break;
            case 12:
                h3d h3dVar = (h3d) obj;
                ((rd7) obj2).getNotificationCenter().k(jq7.c5, Long.valueOf(-h3dVar.chat_id), h3dVar.action);
                break;
            case 13:
                rd7 rd7Var3 = (rd7) obj2;
                vtd vtdVar = (vtd) obj;
                rd7Var3.o4(vtdVar.users, false);
                rd7Var3.h4(vtdVar.chats, false);
                break;
            case 14:
                nkd nkdVar = (nkd) obj;
                ((rd7) obj2).q(nkdVar.pending_suggestions, nkdVar.dismissed_suggestions, nkdVar.custom_pending_suggestion);
                break;
            case 15:
                ((rd7) obj2).Y2((mjd) obj);
                break;
            case 16:
                ((rd7) obj2).getNotificationCenter().k(78, 4, ((ukd) obj).terms_of_service);
                break;
            case 17:
                rd7 rd7Var4 = (rd7) obj2;
                c55 c55Var = (c55) obj;
                if (c55Var != null) {
                    c55Var.run();
                }
                rd7Var4.getNotificationCenter().k(2, 2);
                rd7Var4.getNotificationCenter().k(42, new Object[0]);
                break;
            case 18:
                rd7 rd7Var5 = (rd7) obj2;
                rd7Var5.getClass();
                rd7Var5.L0(((q2d) obj).channel_id, 1, 0L, null);
                break;
            case 19:
                rd7 rd7Var6 = (rd7) obj2;
                jhd jhdVar = (jhd) obj;
                rd7Var6.o4(jhdVar.users, false);
                rd7Var6.h4(jhdVar.chats, false);
                break;
            case 20:
                n57 n57Var2 = (n57) obj;
                long E0 = n57.E0(n57Var2.k);
                int j1 = n57Var2.j1();
                xj6 xj6Var = ((rd7) obj2).F0;
                ArrayList arrayList = (ArrayList) xj6Var.f(E0);
                if (arrayList == null) {
                    arrayList = tm6.t(xj6Var, E0);
                }
                if (!arrayList.contains(Integer.valueOf(j1))) {
                    arrayList.add(Integer.valueOf(j1));
                    break;
                }
                break;
            case 21:
                xjf xjfVar = (xjf) obj2;
                Runnable runnable = (Runnable) obj;
                if (xjfVar != null) {
                    xjfVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 22:
                rd7 rd7Var7 = (rd7) obj2;
                ohd ohdVar = (ohd) obj;
                rd7Var7.o4(ohdVar.users, false);
                rd7Var7.h4(ohdVar.chats, false);
                break;
            case 23:
                rd7 rd7Var8 = (rd7) obj2;
                k8d k8dVar = (k8d) obj;
                rd7Var8.o4(k8dVar.users, false);
                rd7Var8.h4(k8dVar.chats, false);
                ArrayList<jlb> arrayList2 = k8dVar.chats;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    rd7Var8.getNotificationCenter().k(31, Long.valueOf(k8dVar.chats.get(0).id));
                    break;
                } else {
                    rd7Var8.getNotificationCenter().k(32, new Object[0]);
                    break;
                }
                break;
            case 24:
                rd7 rd7Var9 = (rd7) obj2;
                fpd fpdVar = (fpd) obj;
                rd7Var9.getClass();
                rd7Var9.o4(fpdVar.users, false);
                rd7Var9.h4(fpdVar.chats, false);
                break;
            case 25:
                rd7 rd7Var10 = (rd7) obj2;
                ((w57) obj).a(rd7Var10.V4);
                rd7Var10.U4 = false;
                break;
            case 26:
                dt2 dt2Var = (dt2) obj2;
                w8d w8dVar2 = (w8d) obj;
                if (dt2Var != null) {
                    dt2Var.accept(w8dVar2);
                    break;
                }
                break;
            case 27:
                h82 h82Var = (h82) obj2;
                bvb bvbVar = (bvb) obj;
                if (h82Var != null) {
                    h82Var.a(bvbVar);
                    break;
                }
                break;
            case 28:
                ((bo2) obj2).a(0, (bvb) obj);
                break;
            default:
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                connectionsManager.sendRequest((jwd) obj, new df5(connectionsManager, r6));
                break;
        }
    }
}
