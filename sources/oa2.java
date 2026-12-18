// default package

import android.content.Context;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Trace;
import android.text.SpannableString;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oa2 implements gv9, mr7, wd, cqc, n8, m29, ju2, OnFailureListener, iha, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, qm9, zj6, yj6, nf3, se4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oa2(pk pkVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = pkVar;
        this.c = obj;
    }

    @Override // qm9
    public final boolean J(View view) {
        byte b = this.a;
        return false;
    }

    @Override // nf3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.b;
        rp2 rp2Var = (rp2) this.c;
        rp2Var.getClass();
        if (j94.h(mediaCodecInfo, str, rp2Var)) {
            return 0;
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // n8
    public final void b() {
        ch2 ch2Var = (ch2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (ch2Var.c != null) {
            ch2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            ch2Var.a();
        }
    }

    @Override // gv9
    public final y56 c(yv9 yv9Var) {
        yk2 yk2Var = (yk2) this.b;
        f6c f6cVar = (f6c) this.c;
        ta2 ta2Var = (ta2) yk2Var.c;
        y56 y56Var = new y56(ta2Var, f6cVar, yv9Var, false, false, true);
        ta2Var.W = y56Var;
        return y56Var;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override // zj6
    public final void d(Object obj, bs4 bs4Var) {
        je3 je3Var = (je3) this.b;
        vc4 vc4Var = (vc4) this.c;
        qk qkVar = (qk) obj;
        SparseArray sparseArray = je3Var.e;
        o97 o97Var = new o97();
        o97Var.a = bs4Var;
        SparseBooleanArray sparseBooleanArray = bs4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = bs4Var.a(i);
            pk pkVar = (pk) sparseArray.get(a);
            pkVar.getClass();
            sparseArray2.append(a, pkVar);
        }
        o97Var.b = sparseArray2;
        qkVar.k(vc4Var, o97Var);
    }

    @Override // se4
    public final pe4[] e(Uri uri, Map map) {
        zg3 zg3Var = (zg3) this.b;
        ew4 ew4Var = (ew4) this.c;
        return new pe4[]{zg3Var.c.s(ew4Var) ? new twb(zg3Var.c.M(ew4Var), null) : new yg3(ew4Var)};
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).y0((Context) obj, view, i, f);
                break;
            default:
                ((bp3) obj2).W3((ap3) obj, view, i);
                break;
        }
    }

    @Override // m29
    public final void g(lu4 lu4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                cm.f3(new hq1(spannableString, lu4Var, (fi2) obj, (byte) 22));
                break;
            default:
                cm.f3(new hq1(spannableString, lu4Var, (ps2) obj, (byte) 23));
                break;
        }
    }

    @Override // cqc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((ah2) this.b).m0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // yj6
    public final void invoke(Object obj) {
        byte b = this.a;
        pk pkVar = (pk) this.b;
        switch (b) {
            case 20:
                ((qk) obj).v(pkVar, (k57) this.c);
                break;
            default:
                ((qk) obj).onRenderedFirstFrame(pkVar);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        s35 p35Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                m63 m63Var = (m63) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof cp) && o63.b.contains(Integer.valueOf(((cp) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        p35Var = new p35(str2);
                    }
                    p35Var = new r35(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        p35Var = new y08(str2);
                    }
                    p35Var = new r35(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        p35Var = new t35(str2);
                    }
                    p35Var = new r35(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (b73.a(cancellationSignal)) {
                    return;
                }
                m63Var.f().execute(new l63(m63Var, p35Var, b2));
                return;
            default:
                t63 t63Var = (t63) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof cp) && o63.b.contains(Integer.valueOf(((cp) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                t43 r43Var = str3.equals("CREATE_CANCELED") ? new r43(str4) : str3.equals("CREATE_INTERRUPTED") ? new v43(str4) : new s43(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (b73.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = t63Var.g;
                if (executor != null) {
                    executor.execute(new s63(t63Var, r43Var, b2));
                    return;
                } else {
                    j36.e("executor");
                    throw null;
                }
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                xc2 xc2Var = (xc2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = ep7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                xc2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new jc2(xc2Var, b2), 64);
                break;
            case 10:
                yx2 yx2Var = (yx2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                yx2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                yx2Var.finishFragment();
                break;
            case 11:
                ((ContactsActivity) obj2).q0((String) obj);
                break;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                hy2 hy2Var = contactsActivity.Y;
                if (hy2Var != null) {
                    hy2Var.b(user2);
                    contactsActivity.Y = null;
                    break;
                }
                break;
            case 24:
                ((ll3) obj2).v0((TLRPC.User) obj);
                break;
            case 25:
                l47 mediaDataController = ((bp3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new hi2(b2));
                        mediaDataController.getMessagesStorage().a.b(new f37(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        break;
                    }
                }
                break;
            case 28:
                ko7 ko7Var = (ko7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = ko7Var.a;
                bp3 bp3Var = ((so3) obj2).b;
                bp3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                bp3Var.getMessagesController().t4(ko7Var);
                sr7 messagesStorage = bp3Var.getMessagesStorage();
                messagesStorage.a.b(new dq7(messagesStorage, ko7Var, (byte) 6));
                break;
            default:
                ((kz3) obj2).a(((uu0) obj).getText().toString().trim());
                break;
        }
    }

    @Override // mr7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                ic2 ic2Var = (ic2) obj2;
                ic2Var.getClass();
                ((ee) obj).dismiss();
                ic2Var.R0 = false;
                if (j != 0) {
                    ic2Var.z0 = j;
                    TLRPC.Chat M0 = ic2Var.getMessagesController().M0(Long.valueOf(j));
                    ic2Var.A0 = M0;
                    TLRPC.ChatFull chatFull = ic2Var.B0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    boolean z = M0.forum_tabs != ic2Var.K0;
                    boolean z2 = M0.forum_sidebar != ic2Var.L0;
                    ic2Var.getMessagesController().p5(ic2Var.z0, ic2Var.I0, ic2Var.K0, ic2Var.L0);
                    TLRPC.Chat chat = ic2Var.A0;
                    chat.forum = ic2Var.I0;
                    chat.forum_tabs = ic2Var.K0;
                    chat.forum_sidebar = ic2Var.L0;
                    if (z || z2) {
                        ic2Var.D0(z);
                        break;
                    }
                }
                break;
            case 2:
            default:
                od2 od2Var = (od2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    sd2 sd2Var = od2Var.y.d;
                    if (sd2Var.s) {
                        sd2Var.w.set(0, sd2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        sd2Var.I = j;
                        sd2Var.f = sd2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    break;
                }
                break;
            case 3:
                sd2 sd2Var2 = (sd2) obj2;
                co5 co5Var = (co5) obj;
                if (j != 0) {
                    sd2Var2.getMessagesController().q5(j, false);
                    sd2Var2.k0(sd2Var2.getMessagesController().M0(Long.valueOf(j)), co5Var);
                    break;
                }
                break;
        }
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        String str = (String) this.b;
        vt2 vt2Var = (vt2) this.c;
        try {
            Trace.beginSection(str);
            return vt2Var.f.x(pp2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
        byte b = this.a;
    }

    public /* synthetic */ oa2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ oa2(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
