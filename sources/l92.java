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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l92 implements go9, tl7, vd, jhc, n8, qv8, et2, OnFailureListener, l9a, NativeLifecycleLock.NativeRunnable, NativeLifecycleLock.NativeCallable, sf9, se6, re6, eb4, tf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l92(ok okVar, Object obj, long j) {
        this.a = (byte) 21;
        this.b = okVar;
        this.c = obj;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        String str = (String) this.b;
        qs2 qs2Var = (qs2) this.c;
        try {
            Trace.beginSection(str);
            return qs2Var.f.H(mo2Var);
        } finally {
            Trace.endSection();
        }
    }

    @Override // qv8
    public final void a(xt4 xt4Var) {
        byte b = this.a;
        Object obj = this.c;
        SpannableString spannableString = (SpannableString) this.b;
        switch (b) {
            case 7:
                bm.f3(new ip1(spannableString, xt4Var, (ch2) obj, (byte) 22));
                break;
            default:
                bm.f3(new ip1(spannableString, xt4Var, (kr2) obj, (byte) 23));
                break;
        }
    }

    @Override // n8
    public final void b() {
        zf2 zf2Var = (zf2) this.b;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.c;
        if (zf2Var.c != null) {
            zf2Var.h = actionBarPopupWindow$ActionBarPopupWindowLayout.getVisibleHeight() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
            zf2Var.a();
        }
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        bn bnVar;
        l14 l14Var = (l14) this.b;
        Context context = (Context) this.c;
        if (!(view instanceof e14) || (bnVar = ((e14) view).c) == null) {
            return false;
        }
        c8 c8Var = new c8(l14Var.getContext(), true, true);
        c8Var.setItemHeight(48);
        c8Var.setPadding(bm.M(26.0f), 0, bm.M(26.0f), 0);
        c8Var.setText(hi6.M0(2131751726, null));
        c8Var.getTextView().setTextSize(1, 14.4f);
        c8Var.getTextView().setTypeface(bm.o());
        c8Var.setOnClickListener(new eh3(l14Var, bnVar, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(context);
        Drawable mutate = l14Var.getContext().getDrawable(R.drawable.popup_fixed_alert).mutate();
        ezb.x(linearLayout, mutate, cyb.A8, l14Var.H0, PorterDuff.Mode.MULTIPLY);
        linearLayout.setBackground(mutate);
        linearLayout.addView(c8Var);
        o8 o8Var = new o8(linearLayout, -2, -2);
        l14Var.w1 = o8Var;
        o8Var.setClippingEnabled(true);
        l14Var.w1.g();
        l14Var.w1.setInputMethodMode(2);
        l14Var.w1.setSoftInputMode(0);
        l14Var.w1.setOutsideTouchable(true);
        l14Var.w1.setAnimationStyle(R.style.PopupAnimation);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        l14Var.w1.showAtLocation(view, 51, (view.getMeasuredWidth() / 2) + (iArr[0] - bm.M(49.0f)), iArr[1] - bm.M(52.0f));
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

    @Override // go9
    public final s06 d(yo9 yo9Var) {
        u37 u37Var = (u37) this.b;
        yxb yxbVar = (yxb) this.c;
        q92 q92Var = (q92) u37Var.c;
        s06 s06Var = new s06(q92Var, yxbVar, yo9Var, false, false, true);
        q92Var.T = s06Var;
        return s06Var;
    }

    @Override // se6
    public final void e(Object obj, ho4 ho4Var) {
        pk pkVar = (pk) obj;
        pkVar.k((q94) this.c, new u37(ho4Var, ((zc3) this.b).e));
    }

    @Override // eb4
    public final bb4[] f(Uri uri, Map map) {
        ff3 ff3Var = (ff3) this.b;
        hs4 hs4Var = (hs4) this.c;
        return new bb4[]{ff3Var.c.g(hs4Var) ? new oob(ff3Var.c.p(hs4Var), null) : new ef3(hs4Var)};
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 18:
                ((DataSettingsActivity) obj2).s0((Context) obj, view, i, f);
                break;
            default:
                ((om3) obj2).P3((nm3) obj, view, i);
                break;
        }
    }

    @Override // jhc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        ((xf2) this.b).g0(tL_inputCheckPasswordSRP, (TwoStepVerificationActivity) this.c);
    }

    @Override // re6
    public final void invoke(Object obj) {
        byte b = this.a;
        ok okVar = (ok) this.b;
        switch (b) {
            case 20:
                ((pk) obj).w(okVar, (oz6) this.c);
                break;
            default:
                ((pk) obj).onRenderedFirstFrame(okVar);
                break;
        }
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 2:
                ub2 ub2Var = (ub2) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = lj7.i1((TLRPC.Chat) obj);
                tL_channels_updateUsername.username = "";
                ub2Var.getConnectionsManager().sendRequest(tL_channels_updateUsername, new gb2(ub2Var, b2), 64);
                break;
            case 10:
                tw2 tw2Var = (tw2) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList = new ArrayList();
                arrayList.add(user);
                tw2Var.getContactsController().i(arrayList, true);
                user.contact = false;
                tw2Var.finishFragment();
                break;
            case 11:
                ((ContactsActivity) obj2).k0((String) obj);
                break;
            case 12:
                ContactsActivity contactsActivity = (ContactsActivity) obj2;
                TLRPC.User user2 = (TLRPC.User) obj;
                dx2 dx2Var = contactsActivity.V;
                if (dx2Var != null) {
                    dx2Var.b(user2);
                    contactsActivity.V = null;
                    break;
                }
                break;
            case 23:
                ((xi3) obj2).p0((TLRPC.User) obj);
                break;
            case 24:
                py6 mediaDataController = ((om3) obj2).getMediaDataController();
                long j = ((TLRPC.User) obj).id;
                for (int i2 = 0; i2 < mediaDataController.m1.size(); i2++) {
                    if (((TLRPC.TL_topPeer) mediaDataController.m1.get(i2)).peer.user_id == j) {
                        mediaDataController.m1.remove(i2);
                        TLRPC.TL_contacts_resetTopPeerRating tL_contacts_resetTopPeerRating = new TLRPC.TL_contacts_resetTopPeerRating();
                        tL_contacts_resetTopPeerRating.category = new TLRPC.TL_topPeerCategoryBotsApp();
                        tL_contacts_resetTopPeerRating.peer = mediaDataController.getMessagesController().j1(j);
                        mediaDataController.getConnectionsManager().sendRequest(tL_contacts_resetTopPeerRating, new eh2(b2));
                        mediaDataController.getMessagesStorage().a.b(new kx6(mediaDataController, j, 2));
                        mediaDataController.getNotificationCenter().k(87, new Object[0]);
                        break;
                    }
                }
                break;
            case 27:
                qi7 qi7Var = (qi7) obj;
                TLRPC.TL_messages_updateDialogFilter tL_messages_updateDialogFilter = new TLRPC.TL_messages_updateDialogFilter();
                tL_messages_updateDialogFilter.id = qi7Var.a;
                om3 om3Var = ((fm3) obj2).b;
                om3Var.getConnectionsManager().sendRequest(tL_messages_updateDialogFilter, null);
                om3Var.getMessagesController().t4(qi7Var);
                zl7 messagesStorage = om3Var.getMessagesStorage();
                messagesStorage.a.b(new af7(messagesStorage, qi7Var, (byte) 27));
                break;
            default:
                ((ww3) obj2).a(((gu0) obj).getText().toString().trim());
                break;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        oz4 lz4Var;
        byte b = this.a;
        byte b2 = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                i53 i53Var = (i53) obj2;
                CancellationSignal cancellationSignal = (CancellationSignal) obj;
                exc.getClass();
                String str = ((exc instanceof bp) && k53.b.contains(Integer.valueOf(((bp) exc).getStatusCode()))) ? "GET_INTERRUPTED" : "GET_NO_CREDENTIALS";
                String str2 = "During begin sign in, failure response from one tap: " + exc.getMessage();
                int hashCode = str.hashCode();
                if (hashCode == -1567968963) {
                    if (str.equals("GET_CANCELED_TAG")) {
                        lz4Var = new lz4(str2);
                    }
                    lz4Var = new nz4(str2, (byte) 2);
                } else if (hashCode != -154594663) {
                    if (hashCode == 1996705159 && str.equals("GET_NO_CREDENTIALS")) {
                        lz4Var = new vu7(str2);
                    }
                    lz4Var = new nz4(str2, (byte) 2);
                } else {
                    if (str.equals("GET_INTERRUPTED")) {
                        lz4Var = new pz4(str2);
                    }
                    lz4Var = new nz4(str2, (byte) 2);
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (y53.a(cancellationSignal)) {
                    return;
                }
                i53Var.f().execute(new h53(i53Var, lz4Var, b2));
                return;
            default:
                p53 p53Var = (p53) obj2;
                CancellationSignal cancellationSignal2 = (CancellationSignal) obj;
                exc.getClass();
                String str3 = ((exc instanceof bp) && k53.b.contains(Integer.valueOf(((bp) exc).getStatusCode()))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
                String str4 = "During create public key credential, fido registration failure: " + exc.getMessage();
                o33 m33Var = str3.equals("CREATE_CANCELED") ? new m33(str4) : str3.equals("CREATE_INTERRUPTED") ? new q33(str4) : new n33(str4, (byte) 2);
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (y53.a(cancellationSignal2)) {
                    return;
                }
                Executor executor = p53Var.g;
                if (executor != null) {
                    executor.execute(new o53(p53Var, m33Var, b2));
                    return;
                } else {
                    dy5.e("executor");
                    throw null;
                }
        }
    }

    @Override // tl7
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 1:
                fb2 fb2Var = (fb2) obj2;
                fb2Var.getClass();
                ((de) obj).dismiss();
                fb2Var.O0 = false;
                if (j != 0) {
                    fb2Var.w0 = j;
                    TLRPC.Chat M0 = fb2Var.getMessagesController().M0(Long.valueOf(j));
                    fb2Var.x0 = M0;
                    TLRPC.ChatFull chatFull = fb2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    boolean z = M0.forum_tabs != fb2Var.H0;
                    boolean z2 = M0.forum_sidebar != fb2Var.I0;
                    fb2Var.getMessagesController().p5(fb2Var.w0, fb2Var.F0, fb2Var.H0, fb2Var.I0);
                    TLRPC.Chat chat = fb2Var.x0;
                    chat.forum = fb2Var.F0;
                    chat.forum_tabs = fb2Var.H0;
                    chat.forum_sidebar = fb2Var.I0;
                    if (z || z2) {
                        fb2Var.w0(z);
                        break;
                    }
                }
                break;
            case 2:
            default:
                lc2 lc2Var = (lc2) obj2;
                Runnable runnable = (Runnable) obj;
                if (j != 0) {
                    pc2 pc2Var = lc2Var.y.d;
                    if (pc2Var.s) {
                        pc2Var.w.set(0, pc2Var.getMessagesController().M0(Long.valueOf(j)));
                    } else {
                        pc2Var.F = j;
                        pc2Var.f = pc2Var.getMessagesController().M0(Long.valueOf(j));
                    }
                    runnable.run();
                    break;
                }
                break;
            case 3:
                pc2 pc2Var2 = (pc2) obj2;
                gj5 gj5Var = (gj5) obj;
                if (j != 0) {
                    pc2Var2.getMessagesController().q5(j, false);
                    pc2Var2.e0(pc2Var2.getMessagesController().M0(Long.valueOf(j)), gj5Var);
                    break;
                }
                break;
        }
    }

    @Override // sf9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ l92(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ l92(ContactsActivity contactsActivity, TLRPC.User user, String str) {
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
