// default package

import android.content.Context;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Trace;
import android.text.SpannableString;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_contacts_resetTopPeerRating;
import org.telegram.tlgen.TLMethod_messages_updateDialogFilter;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb2 implements yv9, ks7, we, arc, n8, z29, kv2, OnFailureListener, xha, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, jn9, gl6, fl6, pg3, uf4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jb2(pl plVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = plVar;
        this.c = obj;
    }

    @Override // jn9
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override // pg3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.b;
        rq2 rq2Var = (rq2) this.c;
        rq2Var.getClass();
        if (oa4.h(mediaCodecInfo, str, rq2Var)) {
            return 0;
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // n8
    public final void b() {
        di2 di2Var = (di2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (di2Var.c != null) {
            di2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            di2Var.a();
        }
    }

    @Override // yv9
    public final d76 c(pw9 pw9Var) {
        la7 la7Var = (la7) this.b;
        z6c z6cVar = (z6c) this.c;
        ob2 ob2Var = (ob2) la7Var.c;
        d76 d76Var = new d76(ob2Var, z6cVar, pw9Var, false, false, true);
        ob2Var.W = d76Var;
        return d76Var;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override // gl6
    public final void d(Object obj, ft4 ft4Var) {
        ql qlVar = (ql) obj;
        qlVar.x((yd4) this.c, new zl2(ft4Var, ((lf3) this.b).e));
    }

    @Override // uf4
    public final rf4[] e(Uri uri, Map map) {
        bi3 bi3Var = (bi3) this.b;
        gx4 gx4Var = (gx4) this.c;
        return new rf4[]{bi3Var.c.t(gx4Var) ? new pxb(bi3Var.c.M(gx4Var), null) : new ai3(gx4Var)};
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).z0((Context) obj, view, i, f);
                break;
            default:
                ((eq3) obj2).W3((dq3) obj, view, i);
                break;
        }
    }

    @Override // z29
    public final void g(at4 at4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                cn.g3(new hr1(spannableString, at4Var, (hj2) obj, (byte) 23));
                break;
            default:
                cn.g3(new hr1(spannableString, at4Var, (qt2) obj, (byte) 24));
                break;
        }
    }

    @Override // arc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((bi2) this.b).m0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // fl6
    public final void invoke(Object obj) {
        byte b = this.a;
        pl plVar = (pl) this.b;
        switch (b) {
            case 20:
                ((ql) obj).t(plVar, (h67) this.c);
                break;
            default:
                ((ql) obj).onRenderedFirstFrame(plVar);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        u45 r45Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                o73 o73Var = (o73) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof cq) && q73.b.contains(Integer.valueOf(((cq) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        r45Var = new r45(str2);
                    }
                    r45Var = new t45(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        r45Var = new z18(str2);
                    }
                    r45Var = new t45(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        r45Var = new v45(str2);
                    }
                    r45Var = new t45(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (d83.a(cancellationSignal)) {
                    return;
                }
                o73Var.f().execute(new n73(o73Var, r45Var, b2));
                return;
            default:
                v73 v73Var = (v73) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof cq) && q73.b.contains(Integer.valueOf(((cq) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                t53 r53Var = str3.equals("CREATE_CANCELED") ? new r53(str4) : str3.equals("CREATE_INTERRUPTED") ? new v53(str4) : new s53(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (d83.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = v73Var.g;
                if (executor != null) {
                    executor.execute(new u73(v73Var, r53Var, b2));
                    return;
                } else {
                    n46.e("executor");
                    throw null;
                }
        }
    }

    @Override // ks7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                id2 id2Var = (id2) obj2;
                id2Var.getClass();
                ((ef) obj).dismiss();
                id2Var.S0 = false;
                if (j != 0) {
                    id2Var.A0 = j;
                    TLRPC.Chat O0 = id2Var.getMessagesController().O0(Long.valueOf(j));
                    id2Var.B0 = O0;
                    TLRPC.ChatFull chatFull = id2Var.C0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    boolean z = O0.forum_tabs != id2Var.L0;
                    boolean z2 = O0.forum_sidebar != id2Var.M0;
                    id2Var.getMessagesController().u5(id2Var.A0, id2Var.J0, id2Var.L0, id2Var.M0);
                    TLRPC.Chat chat = id2Var.B0;
                    chat.forum = id2Var.J0;
                    chat.forum_tabs = id2Var.L0;
                    chat.forum_sidebar = id2Var.M0;
                    if (z || z2) {
                        id2Var.D0(z);
                        break;
                    }
                }
                break;
            case 2:
            default:
                oe2 oe2Var = (oe2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    se2 se2Var = oe2Var.y.d;
                    if (se2Var.s) {
                        se2Var.w.set(0, se2Var.getMessagesController().O0(Long.valueOf(j)));
                    } else {
                        se2Var.I = j;
                        se2Var.f = se2Var.getMessagesController().O0(Long.valueOf(j));
                    }
                    runnable.run();
                    break;
                }
                break;
            case 3:
                se2 se2Var2 = (se2) obj2;
                fp5 fp5Var = (fp5) obj;
                if (j != 0) {
                    se2Var2.getMessagesController().v5(j, false);
                    se2Var2.k0(se2Var2.getMessagesController().O0(Long.valueOf(j)), fp5Var);
                    break;
                }
                break;
        }
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        String str = (String) this.b;
        wu2 wu2Var = (wu2) this.c;
        try {
            Trace.beginSection(str);
            return wu2Var.f.w(pq2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                xd2 xd2Var = (xd2) obj2;
                TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                tLMethod_channels_updateUsername.channel = cq7.k1((TLRPC.Chat) obj);
                tLMethod_channels_updateUsername.username = "";
                xd2Var.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new jd2(xd2Var, b2), 64);
                break;
            case 10:
                zy2 zy2Var = (zy2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                zy2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                zy2Var.finishFragment();
                break;
            case 11:
                ((ContactsActivity) obj2).q0((String) obj);
                break;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                iz2 iz2Var = contactsActivity.Y;
                if (iz2Var != null) {
                    iz2Var.b(user2);
                    contactsActivity.Y = null;
                    break;
                }
                break;
            case 24:
                ((nm3) obj2).w0((TLRPC.User) obj);
                break;
            case 25:
                i57 mediaDataController = ((eq3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        TLMethod_contacts_resetTopPeerRating tLMethod_contacts_resetTopPeerRating = new TLMethod_contacts_resetTopPeerRating();
                        tLMethod_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tLMethod_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().n1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tLMethod_contacts_resetTopPeerRating, new jj2(b2));
                        mediaDataController.getMessagesStorage().a.b(new b47(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        break;
                    }
                }
                break;
            case 28:
                ip7 ip7Var = (ip7) obj;
                TLMethod_messages_updateDialogFilter tLMethod_messages_updateDialogFilter = new TLMethod_messages_updateDialogFilter();
                tLMethod_messages_updateDialogFilter.id = ip7Var.a;
                eq3 eq3Var = ((vp3) obj2).b;
                eq3Var.getConnectionsManager().sendRequest(tLMethod_messages_updateDialogFilter, null);
                eq3Var.getMessagesController().y4(ip7Var);
                qs7 messagesStorage = eq3Var.getMessagesStorage();
                messagesStorage.a.b(new wq7(messagesStorage, ip7Var, (byte) 7));
                break;
            default:
                ((q04) obj2).a(((ad) obj).getText().toString().trim());
                break;
        }
    }

    public /* synthetic */ jb2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ jb2(ContactsActivity contactsActivity, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = user;
    }

    private final void i(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        ((DataChannel) this.b).lambda$registerObserver$0((DataChannel.Observer) this.c);
    }
}
