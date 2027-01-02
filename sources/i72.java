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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i72 implements wf9, bg7, te, cef, n8, zo8, eq2, OnFailureListener, e0a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, p79, k96, j96, ta3, h84, yo5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i72(cl clVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = clVar;
        this.c = obj;
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        String str = (String) this.b;
        qp2 qp2Var = (qp2) this.c;
        try {
            Trace.beginSection(str);
            return qp2Var.f.G(ll2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override // p79
    public final boolean H(View view) {
        byte b = this.a;
        return false;
    }

    @Override // zo8
    public final void a(u38 u38Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                pm.h3(new jo1((Object) spannableString, (Object) u38Var, obj, (byte) 24));
                break;
            default:
                pm.h3(new jo1((Object) spannableString, (Object) u38Var, obj, (byte) 25));
                break;
        }
    }

    @Override // ta3
    public final int b(MediaCodecInfo mediaCodecInfo) {
        String str = (String) this.b;
        nl2 nl2Var = (nl2) this.c;
        nl2Var.getClass();
        if (f34.h(mediaCodecInfo, str, nl2Var)) {
            return 0;
        }
        return ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    @Override // n8
    public final void c() {
        jd2 jd2Var = (jd2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (jd2Var.c != null) {
            jd2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            jd2Var.a();
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override // wf9
    public final uv5 d(kg9 kg9Var) {
        xy6 xy6Var = (xy6) this.b;
        ave aveVar = (ave) this.c;
        k72 k72Var = (k72) xy6Var.c;
        uv5 uv5Var = new uv5(k72Var, aveVar, kg9Var, false, false, true);
        k72Var.W = uv5Var;
        return uv5Var;
    }

    @Override // cef
    public final void e(yyb yybVar) {
        ((hd2) this.b).l0(yybVar, (TwoStepVerificationActivity) this.c);
    }

    @Override // yo5
    public final void f(Canvas canvas, Bitmap bitmap, BitmapShader bitmapShader, int i, float f, int i2, int i3) {
        ko9 ko9Var = (ko9) this.b;
        ImageReceiver imageReceiver = (ImageReceiver) this.c;
        ko9Var.a(canvas, bitmap, bitmapShader, imageReceiver.O0, imageReceiver.P0, imageReceiver.Q0, f, i2, i3);
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).z0((Context) obj, view, i, f);
                break;
            default:
                ((dk3) obj2).W3((ck3) obj, view, i);
                break;
        }
    }

    @Override // k96
    public final void h(Object obj, xk4 xk4Var) {
        dl dlVar = (dl) obj;
        dlVar.y((m64) this.c, new yg2(xk4Var, ((p93) this.b).e));
    }

    @Override // h84
    public final e84[] i(Uri uri, Map map) {
        gc3 gc3Var = (gc3) this.b;
        wo4 wo4Var = (wo4) this.c;
        return new e84[]{gc3Var.c.i(wo4Var) ? new hcb(gc3Var.c.r(wo4Var), null) : new fc3(wo4Var)};
    }

    @Override // j96
    public final void invoke(Object obj) {
        byte b = this.a;
        cl clVar = (cl) this.b;
        switch (b) {
            case 20:
                ((dl) obj).u(clVar, (tu6) this.c);
                break;
            default:
                ((dl) obj).onRenderedFirstFrame(clVar);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        hw4 ew4Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                t13 t13Var = (t13) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof pp) && v13.b.contains(Integer.valueOf(((pp) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        ew4Var = new ew4(str2);
                    }
                    ew4Var = new gw4(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        ew4Var = new mp7(str2);
                    }
                    ew4Var = new gw4(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        ew4Var = new iw4(str2);
                    }
                    ew4Var = new gw4(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (j23.a(cancellationSignal)) {
                    return;
                }
                t13Var.f().execute(new s13(t13Var, ew4Var, b2));
                return;
            default:
                a23 a23Var = (a23) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof pp) && v13.b.contains(Integer.valueOf(((pp) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                c03 a03Var = str3.equals("CREATE_CANCELED") ? new a03(str4) : str3.equals("CREATE_INTERRUPTED") ? new e03(str4) : new b03(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (j23.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = a23Var.g;
                if (executor != null) {
                    executor.execute(new z13(a23Var, a03Var, b2));
                    return;
                } else {
                    mt5.e("executor");
                    throw null;
                }
        }
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                m92 m92Var = (m92) obj2;
                g4e g4eVar = new g4e();
                g4eVar.channel = rd7.k1((jlb) obj);
                g4eVar.username = "";
                m92Var.getConnectionsManager().sendRequest(g4eVar, new c92(m92Var, b2), 64);
                break;
            case 10:
                pt2 pt2Var = (pt2) obj2;
                w8d w8dVar = (w8d) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(w8dVar);
                pt2Var.getContactsController().i(arrayList, true);
                w8dVar.contact = false;
                pt2Var.finishFragment();
                break;
            case 11:
                ((ContactsActivity) obj2).r0((String) obj);
                break;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                w8d w8dVar2 = (w8d) obj;
                xt2 xt2Var = contactsActivity.Y;
                if (xt2Var != null) {
                    xt2Var.b(w8dVar2);
                    contactsActivity.Y = null;
                    break;
                }
                break;
            case 25:
                ((rg3) obj2).w0((w8d) obj);
                break;
            case 26:
                ut6 mediaDataController = ((dk3) obj2).getMediaDataController();
                long j = ((w8d) obj).id;
                for (int i2 = 0; i2 < mediaDataController.p1.size(); i2++) {
                    if (((z1d) mediaDataController.p1.get(i2)).peer.user_id == j) {
                        mediaDataController.p1.remove(i2);
                        q5e q5eVar = new q5e();
                        q5eVar.category = a2d.a;
                        q5eVar.peer = mediaDataController.getMessagesController().n1(j);
                        byte b3 = 2;
                        mediaDataController.getConnectionsManager().sendRequest(q5eVar, new gf1(b3));
                        mediaDataController.getMessagesStorage().a.b(new os6(mediaDataController, j, b3));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        break;
                    }
                }
                break;
            default:
                xc7 xc7Var = (xc7) obj;
                lge lgeVar = new lge();
                lgeVar.id = xc7Var.a;
                dk3 dk3Var = (dk3) ((nf3) obj2).c;
                dk3Var.getConnectionsManager().sendRequest(lgeVar, null);
                dk3Var.getMessagesController().x4(xc7Var);
                hg7 messagesStorage = dk3Var.getMessagesStorage();
                messagesStorage.a.b(new kd7(messagesStorage, xc7Var, (byte) 11));
                break;
        }
    }

    @Override // bg7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                b92 b92Var = (b92) obj2;
                b92Var.getClass();
                ((bf) obj).dismiss();
                b92Var.S0 = false;
                if (j != 0) {
                    b92Var.A0 = j;
                    jlb O0 = b92Var.getMessagesController().O0(Long.valueOf(j));
                    b92Var.B0 = O0;
                    nlb nlbVar = b92Var.C0;
                    if (nlbVar != null) {
                        nlbVar.hidden_prehistory = true;
                    }
                    boolean z = O0.forum_tabs != b92Var.L0;
                    boolean z2 = O0.forum_sidebar != b92Var.M0;
                    b92Var.getMessagesController().t5(b92Var.A0, b92Var.J0, b92Var.L0, b92Var.M0);
                    jlb jlbVar = b92Var.B0;
                    jlbVar.forum = b92Var.J0;
                    jlbVar.forum_tabs = b92Var.L0;
                    jlbVar.forum_sidebar = b92Var.M0;
                    if (z || z2) {
                        b92Var.D0(z);
                        break;
                    }
                }
                break;
            case 2:
            default:
                k92 k92Var = (k92) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    ba2 ba2Var = (ba2) ((st) k92Var.H).e;
                    if (ba2Var.s) {
                        ba2Var.w.set(0, ba2Var.getMessagesController().O0(Long.valueOf(j)));
                    } else {
                        ba2Var.I = j;
                        ba2Var.f = ba2Var.getMessagesController().O0(Long.valueOf(j));
                    }
                    runnable.run();
                    break;
                }
                break;
            case 3:
                ba2 ba2Var2 = (ba2) obj2;
                ue5 ue5Var = (ue5) obj;
                if (j != 0) {
                    ba2Var2.getMessagesController().u5(j, false);
                    ba2Var2.j0(ba2Var2.getMessagesController().O0(Long.valueOf(j)), ue5Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ i72(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ i72(ContactsActivity contactsActivity, w8d w8dVar, String str) {
        this.a = (byte) 12;
        this.b = contactsActivity;
        this.c = w8dVar;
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
