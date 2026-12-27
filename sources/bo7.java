// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.android.billingclient.api.Purchase;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ bo7(xg8 xg8Var, TLObject tLObject, String str, e8c e8cVar, yg8 yg8Var, TLRPC.TL_error tL_error, us4 us4Var) {
        this.a = (byte) 15;
        this.b = xg8Var;
        this.f = tLObject;
        this.h = str;
        this.c = e8cVar;
        this.e = yg8Var;
        this.d = tL_error;
        this.n = us4Var;
    }

    private final void a() {
        sgb sgbVar = (sgb) this.b;
        List list = (List) this.f;
        b55 b55Var = (b55) this.h;
        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) this.c;
        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) this.d;
        yk0 yk0Var = (yk0) this.e;
        Activity activity = (Activity) this.n;
        byte b = 0;
        if (list.isEmpty()) {
            an.h3(new gfb(b55Var, b));
            return;
        }
        w59 w59Var = (w59) list.get(0);
        t59 a = w59Var.a();
        if (a == null) {
            an.h3(new gfb(b55Var, (byte) 1));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        tcd tcdVar = new tcd();
        tcdVar.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(sgbVar.a).sendRequest(tcdVar, new hq0(w59Var, yk0Var, (jhe) b55Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    private final void b() {
        sgb sgbVar = (sgb) this.b;
        TLObject tLObject = (TLObject) this.f;
        vh7 vh7Var = (vh7) this.h;
        TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.c;
        qhe qheVar = (qhe) this.e;
        x51 x51Var = (x51) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            sgbVar.Y(vh7Var, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, qheVar);
        } else {
            qheVar.a(Boolean.FALSE);
            x51Var.Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, tL_error != null ? tL_error.text : "FAILED_GETTING_FORM")).j();
        }
    }

    private final void c() {
        njb njbVar = (njb) this.b;
        jm6[] jm6VarArr = (jm6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        km9 km9Var = (km9) this.e;
        hm9 hm9Var = (hm9) this.n;
        if (!njbVar.m1) {
            view.getLocationInWindow(iArr);
            rectF.set(an.M(4.0f) + iArr[0] + km9Var.b + hm9Var.w, ((hm9Var.A - an.M(22.0f)) / 2.0f) + iArr[1] + km9Var.c + hm9Var.x, an.M(26.0f) + iArr[0] + km9Var.b + hm9Var.w, ((an.M(22.0f) + hm9Var.A) / 2.0f) + iArr[1] + km9Var.c + hm9Var.x);
            return;
        }
        jm6 jm6Var = jm6VarArr[0];
        if (jm6Var == null) {
            jm6Var = njbVar.I1.c(njbVar.J1);
            jm6VarArr[0] = jm6Var;
        }
        if (jm6Var != null) {
            jm6Var.setDrawStar(false);
            jm6Var.getLocationInWindow(iArr);
            TextView textView = jm6Var.I;
            hr2[] hr2VarArr = jm6Var.K;
            if (hr2VarArr[0] != null && textView.getLayout() != null) {
                float x = textView.getX() + textView.getPaddingLeft() + hr2VarArr[0].r;
                float y = textView.getY() + textView.getPaddingTop() + hr2VarArr[0].s;
                rectF.set(x, y, r0.c.getBounds().width() + x, hr2VarArr[0].c.getBounds().height() + y);
            }
            rectF.offset(iArr[0], iArr[1]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0169 A[Catch: Exception -> 0x01cd, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01cd, blocks: (B:76:0x00be, B:78:0x00c2, B:80:0x00d0, B:21:0x00de, B:24:0x00e4, B:25:0x00e6, B:27:0x00f3, B:28:0x00fd, B:30:0x0107, B:32:0x0124, B:35:0x0169, B:39:0x01a7, B:44:0x01c4, B:69:0x0115, B:71:0x011b, B:73:0x0121, B:81:0x00d6), top: B:75:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a7 A[Catch: Exception -> 0x01cd, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01cd, blocks: (B:76:0x00be, B:78:0x00c2, B:80:0x00d0, B:21:0x00de, B:24:0x00e4, B:25:0x00e6, B:27:0x00f3, B:28:0x00fd, B:30:0x0107, B:32:0x0124, B:35:0x0169, B:39:0x01a7, B:44:0x01c4, B:69:0x0115, B:71:0x011b, B:73:0x0121, B:81:0x00d6), top: B:75:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c4 A[Catch: Exception -> 0x01cd, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01cd, blocks: (B:76:0x00be, B:78:0x00c2, B:80:0x00d0, B:21:0x00de, B:24:0x00e4, B:25:0x00e6, B:27:0x00f3, B:28:0x00fd, B:30:0x0107, B:32:0x0124, B:35:0x0169, B:39:0x01a7, B:44:0x01c4, B:69:0x0115, B:71:0x011b, B:73:0x0121, B:81:0x00d6), top: B:75:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0245 A[Catch: Exception -> 0x02be, TryCatch #2 {Exception -> 0x02be, blocks: (B:16:0x008a, B:19:0x00da, B:33:0x0165, B:36:0x018c, B:42:0x01ae, B:50:0x01cf, B:53:0x01e2, B:56:0x01eb, B:58:0x0245, B:60:0x0249, B:61:0x02a3, B:64:0x0264, B:65:0x0283, B:74:0x015f), top: B:15:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0283 A[Catch: Exception -> 0x02be, TryCatch #2 {Exception -> 0x02be, blocks: (B:16:0x008a, B:19:0x00da, B:33:0x0165, B:36:0x018c, B:42:0x01ae, B:50:0x01cf, B:53:0x01e2, B:56:0x01eb, B:58:0x0245, B:60:0x0249, B:61:0x02a3, B:64:0x0264, B:65:0x0283, B:74:0x015f), top: B:15:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ac  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        p pVar;
        p pVar2;
        urb m;
        int i3;
        int i4;
        boolean z;
        int i5;
        int nextInt;
        xad xadVar;
        byte b = this.a;
        byte b2 = 21;
        int i6 = -1;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        Object obj = this.n;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        Object obj5 = this.h;
        Object obj6 = this.f;
        Object obj7 = this.b;
        switch (b) {
            case 0:
                kq7 kq7Var = (kq7) obj7;
                Context context = (Context) obj5;
                df dfVar = (df) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                c9d c9dVar = (c9d) obj;
                ((us7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        dfVar.dismiss();
                        i = 1;
                    } catch (Exception e) {
                        i = 1;
                        mk4.g(e, true);
                    }
                    int i7 = kq7Var.currentAccount;
                    Object[] objArr = new Object[i];
                    objArr[0] = Boolean.FALSE;
                    dl.c0(i7, tL_error, eVar, c9dVar, objArr);
                    break;
                }
                break;
            case 1:
                kq7 kq7Var2 = (kq7) obj7;
                Activity activity = (Activity) obj5;
                df dfVar2 = (df) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                zxc zxcVar = (zxc) obj;
                kq7Var2.getClass();
                ((rs7) obj6).p(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        dfVar2.dismiss();
                        i2 = 1;
                    } catch (Exception e2) {
                        i2 = 1;
                        mk4.g(e2, true);
                    }
                    int i8 = kq7Var2.currentAccount;
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Boolean.FALSE;
                    dl.c0(i8, tL_error2, eVar2, zxcVar, objArr2);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                oq0 oq0Var = (oq0) obj6;
                TLObject tLObject = (TLObject) obj5;
                kq7 kq7Var3 = (kq7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                oq0 oq0Var2 = (oq0) obj;
                if (tL_error3 != null) {
                    oq0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        kq7Var3.q4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof doc ? new p((doc) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.d1 = new n(oq0Var2, oq0Var, b2);
                        LaunchActivity.R().showAsSheet(pVar, new ti0());
                        break;
                    } else {
                        oq0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                qhe qheVar = (qhe) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                kq7 kq7Var4 = (kq7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                qhe qheVar2 = (qhe) obj;
                if (tL_error4 != null) {
                    qheVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        kq7Var4.q4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof doc ? new p((doc) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.d1 = new n(qheVar2, qheVar, (byte) 22);
                        LaunchActivity.R().showAsSheet(pVar2, new ti0());
                        break;
                    } else {
                        qheVar.a(null);
                        break;
                    }
                }
            case 4:
                hy0 hy0Var = (hy0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                df dfVar3 = (df) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i9 = iArr[1];
                    int i10 = iArr[2];
                    int b1 = i9 > an.b1(false) ? an.b1(false) : i9;
                    int b12 = i10 > an.b1(false) ? an.b1(false) : i10;
                    File w = urb.w(mfe.w0, "jpg");
                    fo foVar = new fo(file, true, 0L, 0, null, null, null, 0L, mfe.w0, true, b1, b12, null, 0, true);
                    Bitmap p = foVar.p();
                    foVar.u();
                    if (p != null) {
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e3) {
                            mk4.g(e3, true);
                            w = null;
                        }
                    }
                    m = urb.o(file, w == null ? null : w.getAbsolutePath(), iArr[4]);
                    m.k0 = i9;
                    m.l0 = i10;
                    m.z();
                } else {
                    m = urb.m(file, ((Integer) an.N0(file).first).intValue());
                }
                if (m.k0 <= 0 || m.l0 <= 0) {
                    dfVar3.b(500L);
                    break;
                } else {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && mfe.h(hy0Var.Q).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        qje qjeVar = new qje();
                        qjeVar.a = (byte) 7;
                        qjeVar.b = (byte) -1;
                        qjeVar.l = -1;
                        gj6 gj6Var = new gj6();
                        qjeVar.a0 = gj6Var;
                        gj6Var.c = str2;
                        if (str3 != null) {
                            gj6Var.a |= 2;
                            gj6Var.b = str3;
                        }
                        m.T0.add(qjeVar);
                    }
                    lvb.D(hy0Var.d0, mfe.w0).U(null, m);
                    dfVar3.b(500L);
                    break;
                }
                break;
            case 5:
                rx1 rx1Var = (rx1) obj7;
                vh7 vh7Var = (vh7) obj5;
                wf2 wf2Var = (wf2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                ica icaVar = (ica) obj;
                ((y66) obj6).J0 = true;
                if (!TextUtils.isEmpty(vh7Var.z)) {
                    str4 = wf2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(vh7Var.v)) {
                    str4 = wf2Var.getMessageObject().v.toString();
                }
                an.G(rx1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                icaVar.dismiss();
                break;
            case 6:
                rx1 rx1Var2 = (rx1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                kp1 kp1Var = (kp1) obj4;
                String str5 = (String) obj2;
                ws1 ws1Var = (ws1) obj;
                boolean z5 = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    kp1Var.a(tLObject3, Boolean.valueOf(z5));
                    break;
                } else {
                    n1d n1dVar = new n1d();
                    n1dVar.username = str5;
                    ws1Var.b = new qo1(rx1Var2, rx1Var2.getConnectionsManager().sendRequest(n1dVar, new tl1((Object) rx1Var2, (Object) ws1Var, (Object) kp1Var, z5, (byte) 1)), (byte) 9);
                    ws1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                vh7 vh7Var2 = (vh7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                rx1 rx1Var3 = ((bx1) obj7).a;
                ((df) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    rx1Var3.getMessagesController().q4(groupcall.users, false);
                    rx1Var3.getMessagesController().j4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        rx1Var3.showDialog(new b63(rx1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = rx1Var3.getParentActivity();
                        i3 = ((e) rx1Var3).currentAccount;
                        lre.g(parentActivity, i3, tL_inputGroupCallInviteMessage, vh7Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        rx1Var3.showDialog(new b63(rx1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        x51.b0(rx1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                wg5 wg5Var = (wg5) obj7;
                re5 re5Var = (re5) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                sg5 sg5Var = (sg5) obj2;
                ee5 ee5Var = (ee5) obj;
                wg5Var.getClass();
                try {
                    an.h3(new iq0((Object) wg5Var, (Object) sg5Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) wg5.r(re5Var, tonconnectsession, str6, bArr, sg5Var.a, sg5Var.b, sg5Var.d, null, wg5Var.f.getCurrentTime()), (Object) ee5Var, (Object) re5Var, (byte) 3));
                    break;
                } catch (Exception e4) {
                    an.h3(new wf5(ee5Var, wg5.h("prepare connect", e4), z3 ? 1 : 0));
                    return;
                }
            case 9:
                wg5 wg5Var2 = (wg5) obj7;
                re5 re5Var2 = (re5) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr2 = (byte[]) obj3;
                s9c s9cVar = (s9c) obj2;
                ee5 ee5Var2 = (ee5) obj;
                wg5Var2.getClass();
                try {
                    an.h3(new ul7((Object) wg5Var2, str7, (Object) bArr2, (Object) ee5Var2, (Object) tonconnectsession2, (Object) wg5.t(re5Var2, tonconnectsession2, str7, bArr2, s9cVar.event_id), (byte) 13));
                    break;
                } catch (Exception e5) {
                    ee5Var2.a(wg5.h("prepare disconnect", e5));
                    return;
                }
            case 10:
                wg5 wg5Var3 = (wg5) obj7;
                sg5 sg5Var2 = (sg5) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                ira iraVar = (ira) obj2;
                byte[] bArr3 = (byte[]) iraVar.c;
                ee5 ee5Var3 = (ee5) obj;
                if (wg5Var3.c(sg5Var2, tonconnectsession3, (String) obj4, (byte[]) obj3)) {
                    vkd vkdVar = new vkd();
                    vkdVar.session_id = tonconnectsession3.id;
                    vkdVar.challenge_answer = bArr3;
                    vkdVar.body = (byte[]) iraVar.d;
                    vkdVar.trace_id = sg5Var2.c;
                    wg5Var3.f.sendRequestTyped(vkdVar, new oc(z4 ? 1 : 0), new o((Object) wg5Var3, (Object) iraVar, (Object) ee5Var3, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr3, (byte) 0);
                    ee5Var3.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                jh5 jh5Var = (jh5) obj5;
                uy7 uy7Var = jh5Var.a;
                hh5 hh5Var = jh5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    x51.c0(str8);
                    jh5Var.d = false;
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        hh5Var.a();
                    }
                    if (!jh5Var.e) {
                        uy7Var.dismiss();
                        break;
                    }
                } else {
                    tgc tgcVar = new tgc();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str9;
                    tL_userWallet.balance = cVar.C();
                    if (bArr5 != null) {
                        tL_userWallet.public_key = bArr4;
                        tL_userWallet.state_init = bArr5;
                    }
                    tgcVar.wallet = tL_userWallet;
                    l2c l2cVar = new l2c();
                    tgcVar.sign_data = l2cVar;
                    l2cVar.data = jSONObject.toString();
                    jh5Var.d = false;
                    if (!jh5Var.f) {
                        jh5Var.f = true;
                        hh5Var.d(tgcVar);
                    }
                    if (!jh5Var.e) {
                        uy7Var.dismiss();
                        break;
                    }
                }
                break;
            case 12:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) obj3;
                String str10 = (String) obj6;
                Bundle bundle = (Bundle) obj5;
                TLObject tLObject6 = (TLObject) obj2;
                cuc cucVar = (cuc) obj;
                String str11 = LaunchActivity.I1;
                ((df) obj4).dismiss();
                if (tL_error7 == null) {
                    xu6 xu6Var = new xu6();
                    xu6Var.K = str10;
                    xu6Var.L = bundle;
                    xu6Var.M = (TLRPC.TL_auth_sentCode) tLObject6;
                    xu6Var.J = (byte) 1;
                    launchActivity.u0(xu6Var);
                    break;
                } else {
                    dl.c0(launchActivity.S, tL_error7, launchActivity.O().getLastFragment(), cucVar, new Object[0]);
                    break;
                }
            case 13:
                hu6 hu6Var = (hu6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                tcd tcdVar = (tcd) obj2;
                oi5 oi5Var = (oi5) obj;
                if (((yk0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            rcd rcdVar = new rcd();
                            l2c l2cVar2 = new l2c();
                            rcdVar.receipt = l2cVar2;
                            l2cVar2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            rcdVar.purpose = tL_inputStorePaymentAuthCode;
                            hu6Var.w.getConnectionsManager().sendRequest(rcdVar, new dq0((Object) hu6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tcdVar, (Object) oi5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                oi5Var.run();
                break;
            case 14:
                q57 q57Var = (q57) obj7;
                q57Var.getMessagesController().q4((ArrayList) obj6, true);
                q57Var.getMessagesController().j4((ArrayList) obj5, true);
                q57Var.r1 = false;
                q57Var.q1 = true;
                q57Var.m1 = (ArrayList) obj4;
                q57Var.n1 = (ArrayList) obj3;
                q57Var.o1 = (ArrayList) obj2;
                q57Var.p1 = (ArrayList) obj;
                q57Var.p();
                q57Var.getNotificationCenter().k(84, new Object[0]);
                q57Var.getNotificationCenter().k(85, new Object[0]);
                q57Var.getNotificationCenter().k(86, new Object[0]);
                q57Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(q57Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z6 = a41.a;
                    break;
                } else {
                    q57Var.Q0(false);
                    break;
                }
            case 15:
                TLObject tLObject7 = (TLObject) obj6;
                String str13 = (String) obj5;
                e8c e8cVar = (e8c) obj4;
                yg8 yg8Var = (yg8) obj2;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                us4 us4Var = (us4) obj;
                rh8 rh8Var = ((xg8) obj7).p.d;
                if (tLObject7 != null) {
                    rhc rhcVar = (rhc) tLObject7;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str13);
                    hashMap.put("pattern", rhcVar.email_pattern);
                    rh8 rh8Var2 = new rh8(6, rh8Var.H, rh8Var.N, e8cVar, (TLRPC.TL_secureValue) null, (e8c) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) rh8Var).currentAccount;
                    ((e) rh8Var2).currentAccount = i4;
                    rh8Var2.X0 = rhcVar.length;
                    rh8Var2.i1 = rh8Var.i1;
                    rh8Var2.g1 = rh8Var.g1;
                    rh8Var2.F1 = yg8Var;
                    rh8Var.presentFragment(rh8Var2, true);
                    break;
                } else {
                    rh8Var.X1(qo6.M0(2131747140, null), tL_error8.text);
                    if (us4Var != null) {
                        us4Var.X(tL_error8.text, str13);
                        break;
                    }
                }
                break;
            case 16:
                tfa tfaVar = (tfa) obj7;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj6;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj5;
                TLRPC.Message message = (TLRPC.Message) obj4;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) obj3;
                vh7 vh7Var3 = (vh7) obj2;
                String str14 = (String) obj;
                try {
                    TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
                    int i11 = encryptedChat.layer;
                    Typeface typeface = an.a;
                    tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i11 & 65535), Math.max(46, an.Z0(encryptedChat.layer)));
                    tL_decryptedMessageLayer.message = decryptedMessage;
                    byte[] bArr6 = new byte[15];
                    tL_decryptedMessageLayer.random_bytes = bArr6;
                    SecureRandom secureRandom = Utilities.b;
                    secureRandom.nextBytes(bArr6);
                    int i12 = encryptedChat.seq_in;
                    if (i12 == 0) {
                        try {
                            if (encryptedChat.seq_out == 0) {
                                if (encryptedChat.admin_id == tfaVar.getUserConfig().e()) {
                                    encryptedChat.seq_out = 1;
                                    i6 = -2;
                                    encryptedChat.seq_in = -2;
                                } else {
                                    encryptedChat.seq_in = -1;
                                }
                                i5 = message.seq_in;
                                if (i5 == 0 || message.seq_out != 0) {
                                    tL_decryptedMessageLayer.in_seq_no = i5;
                                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
                                } else {
                                    if (i6 <= 0) {
                                        i6 += 2;
                                    }
                                    tL_decryptedMessageLayer.in_seq_no = i6;
                                    int i13 = encryptedChat.seq_out;
                                    tL_decryptedMessageLayer.out_seq_no = i13;
                                    encryptedChat.seq_out = i13 + 2;
                                    int i14 = encryptedChat.key_create_date;
                                    if (i14 == 0) {
                                        i14 = tfaVar.getConnectionsManager().getCurrentTime();
                                        encryptedChat.key_create_date = i14;
                                    }
                                    short s = (short) (encryptedChat.key_use_count_out + 1);
                                    encryptedChat.key_use_count_out = s;
                                    if ((s >= 100 || i14 < tfaVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                                        tfaVar.o(encryptedChat);
                                    }
                                    at7 messagesStorage = tfaVar.getMessagesStorage();
                                    messagesStorage.a.b(new y47((Object) messagesStorage, (Object) encryptedChat, z2, (byte) 5));
                                    message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                                    message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                                    at7 messagesStorage2 = tfaVar.getMessagesStorage();
                                    messagesStorage2.a.b(new qp2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                                }
                                if (a41.a) {
                                    mk4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
                                }
                                int objectSize = tL_decryptedMessageLayer.getObjectSize();
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(objectSize + 4);
                                nativeByteBuffer.writeInt32(objectSize);
                                tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer);
                                int length = nativeByteBuffer.length();
                                nextInt = (length % 16 == 0 ? 16 - (length % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(length + nextInt);
                                nativeByteBuffer.position(0);
                                nativeByteBuffer2.writeBytes(nativeByteBuffer);
                                if (nextInt != 0) {
                                    byte[] bArr7 = new byte[nextInt];
                                    secureRandom.nextBytes(bArr7);
                                    nativeByteBuffer2.writeBytes(bArr7);
                                }
                                byte[] bArr8 = new byte[16];
                                boolean z7 = encryptedChat.admin_id == tfaVar.getUserConfig().e();
                                byte[] bArr9 = encryptedChat.auth_key;
                                int i15 = !z7 ? 8 : 0;
                                ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
                                System.arraycopy(Utilities.p(bArr9, 88 + i15, byteBuffer, 0, byteBuffer.limit()), 8, bArr8, 0, 16);
                                nativeByteBuffer.reuse();
                                ti4 l = ti4.l(2, z7, encryptedChat.auth_key, bArr8);
                                Utilities.c(nativeByteBuffer2.buffer, (byte[]) l.b, (byte[]) l.c, true, false, 0, nativeByteBuffer2.limit());
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
                                nativeByteBuffer2.position(0);
                                nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
                                nativeByteBuffer3.writeBytes(bArr8);
                                nativeByteBuffer3.writeBytes(nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                nativeByteBuffer3.position(0);
                                if (inputEncryptedFile == null) {
                                    xad xadVar2 = new xad();
                                    xadVar2.silent = message.silent;
                                    xadVar2.data = nativeByteBuffer3;
                                    xadVar2.random_id = decryptedMessage.random_id;
                                    l4c l4cVar = new l4c();
                                    xadVar2.peer = l4cVar;
                                    l4cVar.chat_id = encryptedChat.id;
                                    l4cVar.access_hash = encryptedChat.access_hash;
                                    xadVar2.file = inputEncryptedFile;
                                    xadVar = xadVar2;
                                } else if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                                    yad yadVar = new yad();
                                    yadVar.data = nativeByteBuffer3;
                                    yadVar.random_id = decryptedMessage.random_id;
                                    l4c l4cVar2 = new l4c();
                                    yadVar.peer = l4cVar2;
                                    l4cVar2.chat_id = encryptedChat.id;
                                    l4cVar2.access_hash = encryptedChat.access_hash;
                                    xadVar = yadVar;
                                } else {
                                    wad wadVar = new wad();
                                    wadVar.silent = message.silent;
                                    wadVar.data = nativeByteBuffer3;
                                    wadVar.random_id = decryptedMessage.random_id;
                                    l4c l4cVar3 = new l4c();
                                    wadVar.peer = l4cVar3;
                                    l4cVar3.chat_id = encryptedChat.id;
                                    l4cVar3.access_hash = encryptedChat.access_hash;
                                    xadVar = wadVar;
                                }
                                tfaVar.getConnectionsManager().sendRequest(xadVar, new dq0(tfaVar, decryptedMessage, encryptedChat, message, vh7Var3, str14), 64);
                                break;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            z = true;
                            mk4.g(e, z);
                            return;
                        }
                    }
                    i6 = i12;
                    i5 = message.seq_in;
                    if (i5 == 0) {
                    }
                    tL_decryptedMessageLayer.in_seq_no = i5;
                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
                    if (a41.a) {
                    }
                    int objectSize2 = tL_decryptedMessageLayer.getObjectSize();
                    NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(objectSize2 + 4);
                    nativeByteBuffer4.writeInt32(objectSize2);
                    tL_decryptedMessageLayer.serializeToStream(nativeByteBuffer4);
                    int length2 = nativeByteBuffer4.length();
                    nextInt = (length2 % 16 == 0 ? 16 - (length2 % 16) : 0) + ((secureRandom.nextInt(3) + 2) << 4);
                    NativeByteBuffer nativeByteBuffer22 = new NativeByteBuffer(length2 + nextInt);
                    nativeByteBuffer4.position(0);
                    nativeByteBuffer22.writeBytes(nativeByteBuffer4);
                    if (nextInt != 0) {
                    }
                    byte[] bArr82 = new byte[16];
                    if (encryptedChat.admin_id == tfaVar.getUserConfig().e()) {
                    }
                    byte[] bArr92 = encryptedChat.auth_key;
                    if (!z7) {
                    }
                    ByteBuffer byteBuffer2 = nativeByteBuffer22.buffer;
                    System.arraycopy(Utilities.p(bArr92, 88 + i15, byteBuffer2, 0, byteBuffer2.limit()), 8, bArr82, 0, 16);
                    nativeByteBuffer4.reuse();
                    ti4 l2 = ti4.l(2, z7, encryptedChat.auth_key, bArr82);
                    Utilities.c(nativeByteBuffer22.buffer, (byte[]) l2.b, (byte[]) l2.c, true, false, 0, nativeByteBuffer22.limit());
                    NativeByteBuffer nativeByteBuffer32 = new NativeByteBuffer(24 + nativeByteBuffer22.length());
                    nativeByteBuffer22.position(0);
                    nativeByteBuffer32.writeInt64(encryptedChat.key_fingerprint);
                    nativeByteBuffer32.writeBytes(bArr82);
                    nativeByteBuffer32.writeBytes(nativeByteBuffer22);
                    nativeByteBuffer22.reuse();
                    nativeByteBuffer32.position(0);
                    if (inputEncryptedFile == null) {
                    }
                    tfaVar.getConnectionsManager().sendRequest(xadVar, new dq0(tfaVar, decryptedMessage, encryptedChat, message, vh7Var3, str14), 64);
                } catch (Exception e7) {
                    e = e7;
                    z = true;
                }
                break;
            case 17:
                ((boolean[]) obj6)[0] = true;
                ((sgb) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new web((boolean[]) obj3, (jhe) obj2, (qhe) obj));
                break;
            case 18:
                a();
                break;
            case 19:
                b();
                break;
            case 20:
                c();
                break;
            default:
                l9e l9eVar = (l9e) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                l9eVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = a8e.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                l9eVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
                l9eVar.P.remove((j9e) obj2);
                ((hv) obj).run();
                break;
        }
    }

    public /* synthetic */ bo7(rx1 rx1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, kp1 kp1Var, String str, ws1 ws1Var) {
        this.a = (byte) 6;
        this.b = rx1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = kp1Var;
        this.e = str;
        this.n = ws1Var;
    }

    public /* synthetic */ bo7(bx1 bx1Var, df dfVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, vh7 vh7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = bx1Var;
        this.c = dfVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = vh7Var;
        this.d = tL_error;
    }

    public /* synthetic */ bo7(sgb sgbVar, TLObject tLObject, vh7 vh7Var, TLRPC.InputInvoice inputInvoice, qhe qheVar, x51 x51Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = sgbVar;
        this.f = tLObject;
        this.h = vh7Var;
        this.c = inputInvoice;
        this.e = qheVar;
        this.n = x51Var;
        this.d = tL_error;
    }

    public /* synthetic */ bo7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ bo7(TLRPC.TL_error tL_error, qhe qheVar, TLObject tLObject, kq7 kq7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, qhe qheVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = qheVar;
        this.h = tLObject;
        this.b = kq7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = qheVar2;
    }

    public /* synthetic */ bo7(LaunchActivity launchActivity, df dfVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, cuc cucVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = dfVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = cucVar;
    }
}
