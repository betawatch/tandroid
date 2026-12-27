// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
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
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db2 implements sv9, gs7, ve, bae, n8, u29, dv2, OnFailureListener, qha, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, en9, al6, zk6, ig3, of4, pz5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ db2(nl nlVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = nlVar;
        this.c = obj;
    }

    @Override // ig3
    public final int a(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.b;
        kq2 kq2Var = (kq2) this.c;
        kq2Var.getClass();
        if (ja4.h(mediaCodecInfo, str, kq2Var)) {
            return 0;
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // n8
    public final void b() {
        vh2 vh2Var = (vh2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (vh2Var.c != null) {
            vh2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            vh2Var.a();
        }
    }

    @Override // sv9
    public final w66 c(jw9 jw9Var) {
        ea7 ea7Var = (ea7) this.b;
        bqd bqdVar = (bqd) this.c;
        hb2 hb2Var = (hb2) ea7Var.c;
        w66 w66Var = new w66(hb2Var, bqdVar, jw9Var, false, false, true);
        hb2Var.W = w66Var;
        return w66Var;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).z0((Context) obj, view, i, f);
                break;
            default:
                ((yp3) obj2).W3((xp3) obj, view, i);
                break;
        }
    }

    @Override // bae
    public final void e(w2c w2cVar) {
        ((th2) this.b).n0(w2cVar, (TwoStepVerificationActivity) this.c);
    }

    @Override // pz5
    public final void f(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        h5a h5aVar = (h5a) this.b;
        ImageReceiver imageReceiver = (ImageReceiver) this.c;
        h5aVar.a(canvas, bitmap, bitmapShader, imageReceiver.O0, imageReceiver.P0, imageReceiver.Q0, f, i2, i3);
    }

    @Override // al6
    public final void g(Object obj, zs4 zs4Var) {
        ol olVar = (ol) obj;
        olVar.x((sd4) this.c, new rl2(zs4Var, ((ef3) this.b).e));
    }

    @Override // of4
    public final lf4[] h(Uri uri, Map map) {
        uh3 uh3Var = (uh3) this.b;
        bx4 bx4Var = (bx4) this.c;
        return new lf4[]{uh3Var.c.t(bx4Var) ? new ixb(uh3Var.c.X(bx4Var), null) : new th3(bx4Var)};
    }

    @Override // u29
    public final void i(ts4 ts4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                an.h3(new cr1(spannableString, ts4Var, (zi2) obj, (byte) 23));
                break;
            default:
                an.h3(new cr1(spannableString, ts4Var, (jt2) obj, (byte) 24));
                break;
        }
    }

    @Override // zk6
    public final void invoke(Object obj) {
        byte b = this.a;
        nl nlVar = (nl) this.b;
        switch (b) {
            case 20:
                ((ol) obj).t(nlVar, (b67) this.c);
                break;
            default:
                ((ol) obj).onRenderedFirstFrame(nlVar);
                break;
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                pd2 pd2Var = (pd2) obj2;
                tyc tycVar = new tyc();
                tycVar.channel = wp7.k1((TLRPC.Chat) obj);
                tycVar.username = "";
                pd2Var.getConnectionsManager().sendRequest(tycVar, new cd2(pd2Var, b2), 64);
                break;
            case 10:
                sy2 sy2Var = (sy2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                sy2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                sy2Var.finishFragment();
                break;
            case 11:
                ((ContactsActivity) obj2).r0((String) obj);
                break;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                bz2 bz2Var = contactsActivity.Y;
                if (bz2Var != null) {
                    bz2Var.b(user2);
                    contactsActivity.Y = null;
                    break;
                }
                break;
            case 25:
                ((hm3) obj2).w0((TLRPC.User) obj);
                break;
            case 26:
                c57 mediaDataController = ((yp3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((l8c) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        d0d d0dVar = new d0d();
                        d0dVar.category = m8c.a;
                        d0dVar.peer = mediaDataController.getMessagesController().n1(j);
                        mediaDataController.getConnectionsManager().sendRequest(d0dVar, new bj2(b2));
                        mediaDataController.getMessagesStorage().a.b(new u37(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        break;
                    }
                }
                break;
            default:
                cp7 cp7Var = (cp7) obj;
                xad xadVar = new xad();
                xadVar.id = cp7Var.a;
                yp3 yp3Var = ((pp3) obj2).b;
                yp3Var.getConnectionsManager().sendRequest(xadVar, null);
                yp3Var.getMessagesController().z4(cp7Var);
                ms7 messagesStorage = yp3Var.getMessagesStorage();
                messagesStorage.a.b(new qq7(messagesStorage, cp7Var, (byte) 7));
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        q45 n45Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                g73 g73Var = (g73) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof aq) && i73.b.contains(Integer.valueOf(((aq) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        n45Var = new n45(str2);
                    }
                    n45Var = new p45(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        n45Var = new t18(str2);
                    }
                    n45Var = new p45(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        n45Var = new r45(str2);
                    }
                    n45Var = new p45(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (v73.a(cancellationSignal)) {
                    return;
                }
                g73Var.f().execute(new f73(g73Var, n45Var, b2));
                return;
            default:
                n73 n73Var = (n73) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof aq) && i73.b.contains(Integer.valueOf(((aq) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                m53 k53Var = str3.equals("CREATE_CANCELED") ? new k53(str4) : str3.equals("CREATE_INTERRUPTED") ? new o53(str4) : new l53(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (v73.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = n73Var.g;
                if (executor != null) {
                    executor.execute(new m73(n73Var, k53Var, b2));
                    return;
                } else {
                    g46.f("executor");
                    throw null;
                }
        }
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // gs7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                bd2 bd2Var = (bd2) obj2;
                bd2Var.getClass();
                ((df) obj).dismiss();
                bd2Var.S0 = false;
                if (j != 0) {
                    bd2Var.A0 = j;
                    TLRPC.Chat O0 = bd2Var.getMessagesController().O0(Long.valueOf(j));
                    bd2Var.B0 = O0;
                    TLRPC.ChatFull chatFull = bd2Var.C0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    boolean z = O0.forum_tabs != bd2Var.L0;
                    boolean z2 = O0.forum_sidebar != bd2Var.M0;
                    bd2Var.getMessagesController().v5(bd2Var.A0, bd2Var.J0, bd2Var.L0, bd2Var.M0);
                    TLRPC.Chat chat = bd2Var.B0;
                    chat.forum = bd2Var.J0;
                    chat.forum_tabs = bd2Var.L0;
                    chat.forum_sidebar = bd2Var.M0;
                    if (z || z2) {
                        bd2Var.D0(z);
                        break;
                    }
                }
                break;
            case 2:
            default:
                ge2 ge2Var = (ge2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    ke2 ke2Var = ge2Var.y.d;
                    if (ke2Var.s) {
                        ke2Var.w.set(0, ke2Var.getMessagesController().O0(Long.valueOf(j)));
                    } else {
                        ke2Var.I = j;
                        ke2Var.f = ke2Var.getMessagesController().O0(Long.valueOf(j));
                    }
                    runnable.run();
                    break;
                }
                break;
            case 3:
                ke2 ke2Var2 = (ke2) obj2;
                yo5 yo5Var = (yo5) obj;
                if (j != 0) {
                    ke2Var2.getMessagesController().w5(j, false);
                    ke2Var2.l0(ke2Var2.getMessagesController().O0(Long.valueOf(j)), yo5Var);
                    break;
                }
                break;
        }
    }

    @Override // en9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        String str = (String) this.b;
        pu2 pu2Var = (pu2) this.c;
        try {
            Trace.beginSection(str);
            return pu2Var.f.x(iq2Var);
        } finally {
            Trace.endSection();
        }
    }

    public /* synthetic */ db2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ db2(ContactsActivity contactsActivity, TLRPC.User user, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = user;
    }

    private final void j(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        ((DataChannel) this.b).lambda$registerObserver$0((DataChannel.Observer) this.c);
    }
}
