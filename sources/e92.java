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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e92 implements wk9, jj7, md, bdc, l8, as8, js2, OnFailureListener, y5a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, bc9, ac6, zb6, ia4, cc9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e92(bk bkVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = bkVar;
        this.c = obj;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        String str = (String) this.b;
        vr2 vr2Var = (vr2) this.c;
        try {
            Trace.beginSection(str);
            return vr2Var.f.X(rn2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override // as8
    public final void a(tp4 tp4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                ol.d3(new po1(spannableString, tp4Var, (lg2) obj, (byte) 24));
                break;
            default:
                ol.d3(new po1(spannableString, tp4Var, (pq2) obj, (byte) 25));
                break;
        }
    }

    @Override // ac6
    public final void b(Object obj, dn4 dn4Var) {
        ck ckVar = (ck) obj;
        ckVar.k((t84) this.c, new n17(dn4Var, ((dc3) this.b).e));
    }

    @Override // cc9
    public final boolean c(int i, View view) {
        om omVar;
        o04 o04Var = (o04) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof h04) || (omVar = ((h04) view).c) == null) {
            return false;
        }
        a8 a8Var = new a8(o04Var.getContext(), true, true);
        a8Var.setItemHeight(48);
        a8Var.setPadding(ol.M(26.0f), 0, ol.M(26.0f), 0);
        a8Var.setText(pf6.M0(2131751724, null));
        a8Var.getTextView().setTextSize(1, 14.4f);
        a8Var.getTextView().setTypeface(ol.o());
        a8Var.setOnClickListener(new ig3(o04Var, omVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = o04Var.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
        vub.x(linearLayout, mutate, xtb.G8, o04Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(a8Var);
        m8 m8Var = new m8(linearLayout, -2, -2);
        o04Var.w1 = m8Var;
        m8Var.setClippingEnabled(true);
        o04Var.w1.g();
        o04Var.w1.setInputMethodMode(2);
        o04Var.w1.setSoftInputMode(0);
        o04Var.w1.setOutsideTouchable(true);
        o04Var.w1.setAnimationStyle(R.style.PopupAnimation);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        o04Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - ol.M(49.0f)), iArr[1] - ol.M(52.0f));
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
        if2 if2Var = (if2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (if2Var.c != null) {
            if2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            if2Var.a();
        }
    }

    @Override // wk9
    public final cy5 e(nl9 nl9Var) {
        n17 n17Var = (n17) this.b;
        stb stbVar = (stb) this.c;
        j92 j92Var = (j92) n17Var.c;
        cy5 cy5Var = new cy5(j92Var, stbVar, nl9Var, false, false, true);
        j92Var.T = cy5Var;
        return cy5Var;
    }

    @Override // ia4
    public final fa4[] f(Uri uri, Map map) {
        ie3 ie3Var = (ie3) this.b;
        dr4 dr4Var = (dr4) this.c;
        return new fa4[]{ie3Var.c.k(dr4Var) ? new jkb(ie3Var.c.w(dr4Var), null) : new he3(dr4Var)};
    }

    @Override // bc9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // bdc
    public final void g(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((gf2) this.b).f0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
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
                ((rl3) obj2).O3((ql3) obj, view, i);
                break;
        }
    }

    @Override // zb6
    public final void invoke(Object obj) {
        byte b = this.a;
        bk bkVar = (bk) this.b;
        switch (b) {
            case 20:
                ((ck) obj).w(bkVar, (gx6) this.c);
                break;
            default:
                ((ck) obj).onRenderedFirstFrame(bkVar);
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                jb2 jb2Var = (jb2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = zg7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                jb2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new va2(jb2Var, b2), 64);
                break;
            case 10:
                yv2 yv2Var = (yv2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                yv2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                yv2Var.finishFragment();
                break;
            case 11:
                ((ContactsActivity) obj2).k0((String) obj);
                break;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                iw2 iw2Var = contactsActivity.V;
                if (iw2Var != null) {
                    iw2Var.b(user2);
                    contactsActivity.V = null;
                    break;
                }
                break;
            case 23:
                ((zh3) obj2).o0((TLRPC.User) obj);
                break;
            case 24:
                hw6 mediaDataController = ((rl3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new ng2(b2));
                        mediaDataController.getMessagesStorage().a.c(new cv6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(85, new Object[0]);
                        break;
                    }
                }
                break;
            case 27:
                fg7 fg7Var = (fg7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = fg7Var.a;
                rl3 rl3Var = ((il3) obj2).b;
                rl3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                rl3Var.getMessagesController().r4(fg7Var);
                pj7 messagesStorage = rl3Var.getMessagesStorage();
                messagesStorage.a.c(new wc7(messagesStorage, fg7Var, (byte) 20));
                break;
            default:
                ((yv3) obj2).a(((vt0) obj).getText().toString().trim());
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        hy4 ey4Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                m43 m43Var = (m43) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof no) && o43.b.contains(Integer.valueOf(((no) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        ey4Var = new ey4(str2);
                    }
                    ey4Var = new gy4(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        ey4Var = new jr7(str2);
                    }
                    ey4Var = new gy4(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        ey4Var = new iy4(str2);
                    }
                    ey4Var = new gy4(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (c53.a(cancellationSignal)) {
                    return;
                }
                m43Var.f().execute(new l43(m43Var, ey4Var, b2));
                return;
            default:
                t43 t43Var = (t43) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof no) && o43.b.contains(Integer.valueOf(((no) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                s23 q23Var = str3.equals("CREATE_CANCELED") ? new q23(str4) : str3.equals("CREATE_INTERRUPTED") ? new u23(str4) : new r23(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (c53.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = t43Var.g;
                if (executor != null) {
                    executor.execute(new s43(t43Var, q23Var, b2));
                    return;
                } else {
                    pv5.e("executor");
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
                ua2 ua2Var = (ua2) obj2;
                ua2Var.getClass();
                ((pd) obj).dismiss();
                ua2Var.O0 = false;
                if (j != 0) {
                    ua2Var.w0 = j;
                    TLRPC.Chat M0 = ua2Var.getMessagesController().M0(Long.valueOf(j));
                    ua2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = ua2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    boolean z = M0.forum_tabs != ua2Var.H0;
                    boolean z2 = M0.forum_sidebar != ua2Var.I0;
                    ua2Var.getMessagesController().n5(ua2Var.w0, ua2Var.F0, ua2Var.H0, ua2Var.I0);
                    TLRPC.Chat chat = ua2Var.x0;
                    chat.forum = ua2Var.F0;
                    chat.forum_tabs = ua2Var.H0;
                    chat.forum_sidebar = ua2Var.I0;
                    if (z || z2) {
                        ua2Var.v0(z);
                        break;
                    }
                }
                break;
            case 2:
            default:
                yb2 yb2Var = (yb2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    cc2 cc2Var = yb2Var.y.d;
                    if (cc2Var.s) {
                        cc2Var.w.set(0, cc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        cc2Var.F = j;
                        cc2Var.f = cc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    break;
                }
                break;
            case 3:
                cc2 cc2Var2 = (cc2) obj2;
                sg5 sg5Var = (sg5) obj;
                if (j != 0) {
                    cc2Var2.getMessagesController().o5(j, false);
                    cc2Var2.d0(cc2Var2.getMessagesController().M0(Long.valueOf(j)), sg5Var);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ e92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ e92(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
