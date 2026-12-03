// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Trace;
import android.text.SpannableString;
import android.view.View;
import android.widget.LinearLayout;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.Executor;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ContactsActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.webrtc.DataChannel;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f92 implements wk9, jj7, nd, bdc, l8, as8, ks2, OnFailureListener, y5a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, bc9, bc6, ac6, ia4, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f92(ck ckVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = ckVar;
        this.c = obj;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ks2
    public final Object X(sn2 sn2Var) {
        String str = (String) this.b;
        wr2 wr2Var = (wr2) this.c;
        try {
            Trace.beginSection(str);
            return wr2Var.f.X(sn2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override // as8
    public final void a(up4 up4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                pl.e3(new ko1((Object) spannableString, (Object) up4Var, obj, (byte) 24));
                break;
            default:
                pl.e3(new ko1((Object) spannableString, (Object) up4Var, obj, (byte) 25));
                break;
        }
    }

    @Override // bc6
    public final void b(Object obj, dn4 dn4Var) {
        dk dkVar = (dk) obj;
        dkVar.k((u84) this.c, new o17(dn4Var, ((ec3) this.b).e));
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        pm pmVar;
        p04 p04Var = (p04) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof i04) || (pmVar = ((i04) view).c) == null) {
            return false;
        }
        a8 a8Var = new a8(p04Var.getContext(), true, true);
        a8Var.setItemHeight(48);
        a8Var.setPadding(pl.M(26.0f), 0, pl.M(26.0f), 0);
        a8Var.setText(qf6.M0(2131751724, null));
        a8Var.getTextView().setTextSize(1, 14.4f);
        a8Var.getTextView().setTypeface(pl.o());
        a8Var.setOnClickListener(new jg3(p04Var, pmVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = p04Var.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
        uub.x(linearLayout, mutate, wtb.G8, p04Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(a8Var);
        m8 m8Var = new m8(linearLayout, -2, -2);
        p04Var.w1 = m8Var;
        m8Var.setClippingEnabled(true);
        p04Var.w1.g();
        p04Var.w1.setInputMethodMode(2);
        p04Var.w1.setSoftInputMode(0);
        p04Var.w1.setOutsideTouchable(true);
        p04Var.w1.setAnimationStyle(R.style.PopupAnimation);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        p04Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - pl.M(49.0f)), iArr[1] - pl.M(52.0f));
        try {
            view.performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$send$7;
        lambda$send$7 = ((DataChannel) this.b).lambda$send$7((DataChannel.Buffer) this.c);
        return lambda$send$7;
    }

    @Override // l8
    public final void d() {
        jf2 jf2Var = (jf2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (jf2Var.c != null) {
            jf2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            jf2Var.a();
        }
    }

    @Override // wk9
    public final dy5 e(nl9 nl9Var) {
        o17 o17Var = (o17) this.b;
        stb stbVar = (stb) this.c;
        k92 k92Var = (k92) o17Var.c;
        dy5 dy5Var = new dy5(k92Var, stbVar, nl9Var, false, false, true);
        k92Var.T = dy5Var;
        return dy5Var;
    }

    @Override // ia4
    public final fa4[] f(Uri uri, Map map) {
        je3 je3Var = (je3) this.b;
        er4 er4Var = (er4) this.c;
        return new fa4[]{je3Var.c.k(er4Var) ? new jkb(je3Var.c.w(er4Var), null) : new ie3(er4Var)};
    }

    @Override // bc9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // bdc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((hf2) this.b).f0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).r0((Context) obj, view, i, f);
                break;
            default:
                ((sl3) obj2).O3((rl3) obj, view, i);
                break;
        }
    }

    @Override // ac6
    public final void invoke(Object obj) {
        byte b = this.a;
        ck ckVar = (ck) this.b;
        switch (b) {
            case 20:
                ((dk) obj).w(ckVar, (hx6) this.c);
                break;
            default:
                ((dk) obj).onRenderedFirstFrame(ckVar);
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                kb2 kb2Var = (kb2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = ah7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                kb2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new wa2(kb2Var, b2), 64);
                break;
            case 10:
                zv2 zv2Var = (zv2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                zv2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                zv2Var.finishFragment();
                break;
            case 11:
                ((ContactsActivity) obj2).k0((String) obj);
                break;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                jw2 jw2Var = contactsActivity.V;
                if (jw2Var != null) {
                    jw2Var.b(user2);
                    contactsActivity.V = null;
                    break;
                }
                break;
            case 23:
                ((ai3) obj2).o0((TLRPC.User) obj);
                break;
            case 24:
                iw6 mediaDataController = ((sl3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new og2(b2));
                        mediaDataController.getMessagesStorage().a.b(new dv6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(85, new Object[0]);
                        break;
                    }
                }
                break;
            case 27:
                gg7 gg7Var = (gg7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = gg7Var.a;
                sl3 sl3Var = ((jl3) obj2).b;
                sl3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                sl3Var.getMessagesController().t4(gg7Var);
                pj7 messagesStorage = sl3Var.getMessagesStorage();
                messagesStorage.a.b(new hd7(messagesStorage, gg7Var, (byte) 21));
                break;
            default:
                ((zv3) obj2).a(((wt0) obj).getText().toString().trim());
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        iy4 fy4Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                n43 n43Var = (n43) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof oo) && p43.b.contains(Integer.valueOf(((oo) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        fy4Var = new fy4(str2);
                    }
                    fy4Var = new hy4(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        fy4Var = new jr7(str2);
                    }
                    fy4Var = new hy4(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        fy4Var = new jy4(str2);
                    }
                    fy4Var = new hy4(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (d53.a(cancellationSignal)) {
                    return;
                }
                n43Var.f().execute(new m43(n43Var, fy4Var, b2));
                return;
            default:
                u43 u43Var = (u43) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof oo) && p43.b.contains(Integer.valueOf(((oo) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                t23 r23Var = str3.equals("CREATE_CANCELED") ? new r23(str4) : str3.equals("CREATE_INTERRUPTED") ? new v23(str4) : new s23(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (d53.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = u43Var.g;
                if (executor != null) {
                    executor.execute(new t43(u43Var, r23Var, b2));
                    return;
                } else {
                    qv5.e("executor");
                    throw null;
                }
        }
    }

    @Override // jj7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                va2 va2Var = (va2) obj2;
                va2Var.getClass();
                ((qd) obj).dismiss();
                va2Var.O0 = false;
                if (j != 0) {
                    va2Var.w0 = j;
                    TLRPC.Chat M0 = va2Var.getMessagesController().M0(Long.valueOf(j));
                    va2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = va2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    boolean z = M0.forum_tabs != va2Var.H0;
                    boolean z2 = M0.forum_sidebar != va2Var.I0;
                    va2Var.getMessagesController().p5(va2Var.w0, va2Var.F0, va2Var.H0, va2Var.I0);
                    TLRPC.Chat chat = va2Var.x0;
                    chat.forum = va2Var.F0;
                    chat.forum_tabs = va2Var.H0;
                    chat.forum_sidebar = va2Var.I0;
                    if (z || z2) {
                        va2Var.v0(z);
                        break;
                    }
                }
                break;
            case 2:
            default:
                zb2 zb2Var = (zb2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    dc2 dc2Var = zb2Var.y.d;
                    if (dc2Var.s) {
                        dc2Var.w.set(0, dc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        dc2Var.F = j;
                        dc2Var.f = dc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    break;
                }
                break;
            case 3:
                dc2 dc2Var2 = (dc2) obj2;
                tg5 tg5Var = (tg5) obj;
                if (j != 0) {
                    dc2Var2.getMessagesController().q5(j, false);
                    dc2Var2.d0(dc2Var2.getMessagesController().M0(Long.valueOf(j)), tg5Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ f92(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
