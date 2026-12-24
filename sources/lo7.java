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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_sendConfirmPhoneCode;
import org.telegram.tlgen.TLMethod_channels_convertToGigagroup;
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_migrateChat;
import org.telegram.tlgen.TLMethod_messages_sendEncrypted;
import org.telegram.tlgen.TLMethod_messages_sendEncryptedFile;
import org.telegram.tlgen.TLMethod_messages_sendEncryptedService;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.tlgen.TLMethod_payments_canPurchaseStore;
import org.telegram.tlgen.TLMethod_wallet_tonConnectSubmitConnectResult;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ lo7(ch8 ch8Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, dh8 dh8Var, TLRPC.TL_error tL_error, ct4 ct4Var) {
        this.a = (byte) 15;
        this.b = ch8Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = dh8Var;
        this.d = tL_error;
        this.n = ct4Var;
    }

    private final void a() {
        ygb ygbVar = (ygb) this.b;
        List list = (List) this.f;
        g55 g55Var = (g55) this.h;
        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) this.c;
        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) this.d;
        bl0 bl0Var = (bl0) this.e;
        Activity activity = (Activity) this.n;
        byte b = 0;
        if (list.isEmpty()) {
            cn.g3(new mfb(g55Var, b));
            return;
        }
        b69 b69Var = (b69) list.get(0);
        y59 a = b69Var.a();
        if (a == null) {
            cn.g3(new mfb(g55Var, (byte) 1));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, yk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(ygbVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new lq0(b69Var, bl0Var, (dyc) g55Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    private final void b() {
        ygb ygbVar = (ygb) this.b;
        TLObject tLObject = (TLObject) this.f;
        fi7 fi7Var = (fi7) this.h;
        TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.c;
        kyc kycVar = (kyc) this.e;
        d61 d61Var = (d61) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            ygbVar.Y(fi7Var, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, kycVar);
        } else {
            kycVar.a(Boolean.FALSE);
            d61Var.Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, tL_error != null ? tL_error.text : "FAILED_GETTING_FORM")).j();
        }
    }

    private final void c() {
        ujb ujbVar = (ujb) this.b;
        qm6[] qm6VarArr = (qm6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        qm9 qm9Var = (qm9) this.e;
        nm9 nm9Var = (nm9) this.n;
        if (!ujbVar.m1) {
            view.getLocationInWindow(iArr);
            rectF.set(cn.M(4.0f) + iArr[0] + qm9Var.b + nm9Var.w, ((nm9Var.A - cn.M(22.0f)) / 2.0f) + iArr[1] + qm9Var.c + nm9Var.x, cn.M(26.0f) + iArr[0] + qm9Var.b + nm9Var.w, ((cn.M(22.0f) + nm9Var.A) / 2.0f) + iArr[1] + qm9Var.c + nm9Var.x);
            return;
        }
        qm6 qm6Var = qm6VarArr[0];
        if (qm6Var == null) {
            qm6Var = ujbVar.I1.c(ujbVar.J1);
            qm6VarArr[0] = qm6Var;
        }
        if (qm6Var != null) {
            qm6Var.setDrawStar(false);
            qm6Var.getLocationInWindow(iArr);
            TextView textView = qm6Var.I;
            pr2[] pr2VarArr = qm6Var.K;
            if (pr2VarArr[0] != null && textView.getLayout() != null) {
                float x = textView.getX() + textView.getPaddingLeft() + pr2VarArr[0].r;
                float y = textView.getY() + textView.getPaddingTop() + pr2VarArr[0].s;
                rectF.set(x, y, r0.c.getBounds().width() + x, pr2VarArr[0].c.getBounds().height() + y);
            }
            rectF.offset(iArr[0], iArr[1]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0169 A[Catch: Exception -> 0x01cd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01cd, blocks: (B:76:0x00be, B:78:0x00c2, B:80:0x00d0, B:21:0x00de, B:24:0x00e4, B:25:0x00e6, B:27:0x00f3, B:28:0x00fd, B:30:0x0107, B:32:0x0124, B:35:0x0169, B:39:0x01a7, B:44:0x01c4, B:69:0x0115, B:71:0x011b, B:73:0x0121, B:81:0x00d6), top: B:75:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a7 A[Catch: Exception -> 0x01cd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01cd, blocks: (B:76:0x00be, B:78:0x00c2, B:80:0x00d0, B:21:0x00de, B:24:0x00e4, B:25:0x00e6, B:27:0x00f3, B:28:0x00fd, B:30:0x0107, B:32:0x0124, B:35:0x0169, B:39:0x01a7, B:44:0x01c4, B:69:0x0115, B:71:0x011b, B:73:0x0121, B:81:0x00d6), top: B:75:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c4 A[Catch: Exception -> 0x01cd, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x01cd, blocks: (B:76:0x00be, B:78:0x00c2, B:80:0x00d0, B:21:0x00de, B:24:0x00e4, B:25:0x00e6, B:27:0x00f3, B:28:0x00fd, B:30:0x0107, B:32:0x0124, B:35:0x0169, B:39:0x01a7, B:44:0x01c4, B:69:0x0115, B:71:0x011b, B:73:0x0121, B:81:0x00d6), top: B:75:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0245 A[Catch: Exception -> 0x02be, TryCatch #1 {Exception -> 0x02be, blocks: (B:16:0x008a, B:19:0x00da, B:33:0x0165, B:36:0x018c, B:42:0x01ae, B:50:0x01cf, B:53:0x01e2, B:56:0x01eb, B:58:0x0245, B:60:0x0249, B:61:0x02a3, B:64:0x0264, B:65:0x0283, B:74:0x015f), top: B:15:0x008a }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0283 A[Catch: Exception -> 0x02be, TryCatch #1 {Exception -> 0x02be, blocks: (B:16:0x008a, B:19:0x00da, B:33:0x0165, B:36:0x018c, B:42:0x01ae, B:50:0x01cf, B:53:0x01e2, B:56:0x01eb, B:58:0x0245, B:60:0x0249, B:61:0x02a3, B:64:0x0264, B:65:0x0283, B:74:0x015f), top: B:15:0x008a }] */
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
        bsb m;
        int i3;
        int i4;
        boolean z;
        int i5;
        int nextInt;
        TLMethod_messages_sendEncryptedFile tLMethod_messages_sendEncryptedFile;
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
                pq7 pq7Var = (pq7) obj7;
                Context context = (Context) obj5;
                ef efVar = (ef) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_migrateChat tLMethod_messages_migrateChat = (TLMethod_messages_migrateChat) obj;
                ((ys7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        efVar.dismiss();
                        i = 1;
                    } catch (Exception e) {
                        i = 1;
                        tk4.g(e, true);
                    }
                    int i7 = pq7Var.currentAccount;
                    Object[] objArr = new Object[i];
                    objArr[0] = Boolean.FALSE;
                    el.c0(i7, tL_error, eVar, tLMethod_messages_migrateChat, objArr);
                    break;
                }
                break;
            case 1:
                pq7 pq7Var2 = (pq7) obj7;
                Activity activity = (Activity) obj5;
                ef efVar2 = (ef) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = (TLMethod_channels_convertToGigagroup) obj;
                pq7Var2.getClass();
                ((vs7) obj6).p(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        efVar2.dismiss();
                        i2 = 1;
                    } catch (Exception e2) {
                        i2 = 1;
                        tk4.g(e2, true);
                    }
                    int i8 = pq7Var2.currentAccount;
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Boolean.FALSE;
                    el.c0(i8, tL_error2, eVar2, tLMethod_channels_convertToGigagroup, objArr2);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                sq0 sq0Var = (sq0) obj6;
                TLObject tLObject = (TLObject) obj5;
                pq7 pq7Var3 = (pq7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                sq0 sq0Var2 = (sq0) obj;
                if (tL_error3 != null) {
                    sq0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        pq7Var3.o4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.d1 = new n(sq0Var2, sq0Var, b2);
                        LaunchActivity.R().showAsSheet(pVar, new wi0());
                        break;
                    } else {
                        sq0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                kyc kycVar = (kyc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                pq7 pq7Var4 = (pq7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                kyc kycVar2 = (kyc) obj;
                if (tL_error4 != null) {
                    kycVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        pq7Var4.o4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.d1 = new n(kycVar2, kycVar, (byte) 22);
                        LaunchActivity.R().showAsSheet(pVar2, new wi0());
                        break;
                    } else {
                        kycVar.a(null);
                        break;
                    }
                }
            case 4:
                my0 my0Var = (my0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                ef efVar3 = (ef) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i9 = iArr[1];
                    int i10 = iArr[2];
                    int b1 = i9 > cn.b1(false) ? cn.b1(false) : i9;
                    int b12 = i10 > cn.b1(false) ? cn.b1(false) : i10;
                    File w = bsb.w(hwc.w0, "jpg");
                    ho hoVar = new ho(file, true, 0L, 0, null, null, null, 0L, hwc.w0, true, b1, b12, null, 0, true);
                    Bitmap p = hoVar.p();
                    hoVar.u();
                    if (p != null) {
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e3) {
                            tk4.g(e3, true);
                            w = null;
                        }
                    }
                    m = bsb.o(file, w == null ? null : w.getAbsolutePath(), iArr[4]);
                    m.k0 = i9;
                    m.l0 = i10;
                    m.z();
                } else {
                    m = bsb.m(file, ((Integer) cn.N0(file).first).intValue());
                }
                if (m.k0 <= 0 || m.l0 <= 0) {
                    efVar3.b(500L);
                    break;
                } else {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && hwc.h(my0Var.Q).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        l0d l0dVar = new l0d();
                        l0dVar.a = (byte) 7;
                        l0dVar.b = (byte) -1;
                        l0dVar.l = -1;
                        mj6 mj6Var = new mj6();
                        l0dVar.a0 = mj6Var;
                        mj6Var.c = str2;
                        if (str3 != null) {
                            mj6Var.a |= 2;
                            mj6Var.b = str3;
                        }
                        m.T0.add(l0dVar);
                    }
                    svb.D(my0Var.d0, hwc.w0).U(null, m);
                    efVar3.b(500L);
                    break;
                }
                break;
            case 5:
                yx1 yx1Var = (yx1) obj7;
                fi7 fi7Var = (fi7) obj5;
                eg2 eg2Var = (eg2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                qca qcaVar = (qca) obj;
                ((g76) obj6).G0 = true;
                if (!TextUtils.isEmpty(fi7Var.z)) {
                    str4 = eg2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(fi7Var.v)) {
                    str4 = eg2Var.getMessageObject().v.toString();
                }
                cn.G(yx1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                qcaVar.dismiss();
                break;
            case 6:
                yx1 yx1Var2 = (yx1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                qp1 qp1Var = (qp1) obj4;
                String str5 = (String) obj2;
                ct1 ct1Var = (ct1) obj;
                boolean z5 = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    qp1Var.a(tLObject3, Boolean.valueOf(z5));
                    break;
                } else {
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    tLMethod_contacts_resolveUsername.username = str5;
                    ct1Var.b = new wo1(yx1Var2, yx1Var2.getConnectionsManager().sendRequest(tLMethod_contacts_resolveUsername, new zl1((Object) yx1Var2, (Object) ct1Var, (Object) qp1Var, z5, (byte) 1)), (byte) 9);
                    ct1Var.d();
                    break;
                }
                break;
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                fi7 fi7Var2 = (fi7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                yx1 yx1Var3 = ((ix1) obj7).a;
                ((ef) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    yx1Var3.getMessagesController().o4(groupcall.users, false);
                    yx1Var3.getMessagesController().h4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        yx1Var3.showDialog(new j63(yx1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = yx1Var3.getParentActivity();
                        i3 = ((e) yx1Var3).currentAccount;
                        d8d.g(parentActivity, i3, tL_inputGroupCallInviteMessage, fi7Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        yx1Var3.showDialog(new j63(yx1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        d61.b0(yx1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                fh5 fh5Var = (fh5) obj7;
                ye5 ye5Var = (ye5) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                ah5 ah5Var = (ah5) obj2;
                je5 je5Var = (je5) obj;
                fh5Var.getClass();
                try {
                    cn.g3(new mq0((Object) fh5Var, (Object) ah5Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) fh5.r(ye5Var, tonconnectsession, str6, bArr, ah5Var.a, ah5Var.b, ah5Var.d, null, fh5Var.f.getCurrentTime()), (Object) je5Var, (Object) ye5Var, (byte) 3));
                    break;
                } catch (Exception e4) {
                    cn.g3(new dg5(je5Var, fh5.h("prepare connect", e4), z3 ? 1 : 0));
                    return;
                }
            case 9:
                fh5 fh5Var2 = (fh5) obj7;
                ah5 ah5Var2 = (ah5) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                ch5 ch5Var = (ch5) obj2;
                byte[] bArr2 = ch5Var.b;
                je5 je5Var2 = (je5) obj;
                if (fh5Var2.c(ah5Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TLMethod_wallet_tonConnectSubmitConnectResult tLMethod_wallet_tonConnectSubmitConnectResult = new TLMethod_wallet_tonConnectSubmitConnectResult();
                    tLMethod_wallet_tonConnectSubmitConnectResult.session_id = tonconnectsession2.id;
                    tLMethod_wallet_tonConnectSubmitConnectResult.challenge_answer = bArr2;
                    tLMethod_wallet_tonConnectSubmitConnectResult.body = ch5Var.c;
                    tLMethod_wallet_tonConnectSubmitConnectResult.trace_id = ah5Var2.c;
                    fh5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectSubmitConnectResult, new oc(z4 ? 1 : 0), new o((Object) fh5Var2, (Object) ch5Var, (Object) je5Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    je5Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                fh5 fh5Var3 = (fh5) obj7;
                ye5 ye5Var2 = (ye5) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                je5 je5Var3 = (je5) obj;
                fh5Var3.getClass();
                try {
                    cn.g3(new gm7((Object) fh5Var3, str7, (Object) bArr3, (Object) je5Var3, (Object) tonconnectsession3, (Object) fh5.t(ye5Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 13));
                    break;
                } catch (Exception e5) {
                    je5Var3.a(fh5.h("prepare disconnect", e5));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                sh5 sh5Var = (sh5) obj5;
                xy7 xy7Var = sh5Var.a;
                qh5 qh5Var = sh5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    d61.c0(str8);
                    sh5Var.d = false;
                    if (!sh5Var.f) {
                        sh5Var.f = true;
                        qh5Var.a();
                    }
                    if (!sh5Var.e) {
                        xy7Var.dismiss();
                        break;
                    }
                } else {
                    TLRPC.TL_widgetQueryTypeSignData tL_widgetQueryTypeSignData = new TLRPC.TL_widgetQueryTypeSignData();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str9;
                    tL_userWallet.balance = cVar.C();
                    if (bArr5 != null) {
                        tL_userWallet.public_key = bArr4;
                        tL_userWallet.state_init = bArr5;
                    }
                    tL_widgetQueryTypeSignData.wallet = tL_userWallet;
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_widgetQueryTypeSignData.sign_data = tL_dataJSON;
                    tL_dataJSON.data = jSONObject.toString();
                    sh5Var.d = false;
                    if (!sh5Var.f) {
                        sh5Var.f = true;
                        qh5Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!sh5Var.e) {
                        xy7Var.dismiss();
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
                TLMethod_account_sendConfirmPhoneCode tLMethod_account_sendConfirmPhoneCode = (TLMethod_account_sendConfirmPhoneCode) obj;
                String str11 = LaunchActivity.J1;
                ((ef) obj4).dismiss();
                if (tL_error7 == null) {
                    ev6 ev6Var = new ev6();
                    ev6Var.K = str10;
                    ev6Var.L = bundle;
                    ev6Var.M = (TLRPC.TL_auth_sentCode) tLObject6;
                    ev6Var.J = (byte) 1;
                    launchActivity.u0(ev6Var);
                    break;
                } else {
                    el.c0(launchActivity.S, tL_error7, launchActivity.O().getLastFragment(), tLMethod_account_sendConfirmPhoneCode, new Object[0]);
                    break;
                }
            case 13:
                nu6 nu6Var = (nu6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj2;
                xi5 xi5Var = (xi5) obj;
                if (((bl0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = new TLMethod_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tLMethod_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tLMethod_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            nu6Var.w.getConnectionsManager().sendRequest(tLMethod_payments_assignPlayMarketTransaction, new hq0((Object) nu6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tLMethod_payments_canPurchaseStore, (Object) xi5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                xi5Var.run();
                break;
            case 14:
                x57 x57Var = (x57) obj7;
                x57Var.getMessagesController().o4((ArrayList) obj6, true);
                x57Var.getMessagesController().h4((ArrayList) obj5, true);
                x57Var.r1 = false;
                x57Var.q1 = true;
                x57Var.m1 = (ArrayList) obj4;
                x57Var.n1 = (ArrayList) obj3;
                x57Var.o1 = (ArrayList) obj2;
                x57Var.p1 = (ArrayList) obj;
                x57Var.p();
                x57Var.getNotificationCenter().k(84, new Object[0]);
                x57Var.getNotificationCenter().k(85, new Object[0]);
                x57Var.getNotificationCenter().k(86, new Object[0]);
                x57Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(x57Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z6 = g41.a;
                    break;
                } else {
                    x57Var.Q0(false);
                    break;
                }
            case 15:
                TLObject tLObject7 = (TLObject) obj6;
                String str13 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                dh8 dh8Var = (dh8) obj2;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                ct4 ct4Var = (ct4) obj;
                wh8 wh8Var = ((ch8) obj7).p.d;
                if (tLObject7 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject7;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str13);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    wh8 wh8Var2 = new wh8(6, wh8Var.H, wh8Var.N, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) wh8Var).currentAccount;
                    ((e) wh8Var2).currentAccount = i4;
                    wh8Var2.X0 = sentemailcode.length;
                    wh8Var2.i1 = wh8Var.i1;
                    wh8Var2.g1 = wh8Var.g1;
                    wh8Var2.F1 = dh8Var;
                    wh8Var.presentFragment(wh8Var2, true);
                    break;
                } else {
                    wh8Var.X1(xo6.M0(2131747137, null), tL_error8.text);
                    if (ct4Var != null) {
                        ct4Var.g0(tL_error8.text, str13);
                        break;
                    }
                }
                break;
            case 16:
                bga bgaVar = (bga) obj7;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj6;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj5;
                TLRPC.Message message = (TLRPC.Message) obj4;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) obj3;
                fi7 fi7Var3 = (fi7) obj2;
                String str14 = (String) obj;
                try {
                    TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
                    int i11 = encryptedChat.layer;
                    Typeface typeface = cn.a;
                    tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i11 & 65535), Math.max(46, cn.Z0(encryptedChat.layer)));
                    tL_decryptedMessageLayer.message = decryptedMessage;
                    byte[] bArr6 = new byte[15];
                    tL_decryptedMessageLayer.random_bytes = bArr6;
                    SecureRandom secureRandom = Utilities.b;
                    secureRandom.nextBytes(bArr6);
                    int i12 = encryptedChat.seq_in;
                    if (i12 == 0) {
                        try {
                            if (encryptedChat.seq_out == 0) {
                                if (encryptedChat.admin_id == bgaVar.getUserConfig().e()) {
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
                                        i14 = bgaVar.getConnectionsManager().getCurrentTime();
                                        encryptedChat.key_create_date = i14;
                                    }
                                    short s = (short) (encryptedChat.key_use_count_out + 1);
                                    encryptedChat.key_use_count_out = s;
                                    if ((s >= 100 || i14 < bgaVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                                        bgaVar.o(encryptedChat);
                                    }
                                    et7 messagesStorage = bgaVar.getMessagesStorage();
                                    messagesStorage.a.b(new f57((Object) messagesStorage, (Object) encryptedChat, z2, (byte) 5));
                                    message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                                    message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                                    et7 messagesStorage2 = bgaVar.getMessagesStorage();
                                    messagesStorage2.a.b(new yp2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                                }
                                if (g41.a) {
                                    tk4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
                                boolean z7 = encryptedChat.admin_id == bgaVar.getUserConfig().e();
                                byte[] bArr9 = encryptedChat.auth_key;
                                int i15 = !z7 ? 8 : 0;
                                ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
                                System.arraycopy(Utilities.p(bArr9, 88 + i15, byteBuffer, 0, byteBuffer.limit()), 8, bArr8, 0, 16);
                                nativeByteBuffer.reuse();
                                aj4 m2 = aj4.m(2, z7, encryptedChat.auth_key, bArr8);
                                Utilities.c(nativeByteBuffer2.buffer, (byte[]) m2.b, (byte[]) m2.c, true, false, 0, nativeByteBuffer2.limit());
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
                                nativeByteBuffer2.position(0);
                                nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
                                nativeByteBuffer3.writeBytes(bArr8);
                                nativeByteBuffer3.writeBytes(nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                nativeByteBuffer3.position(0);
                                if (inputEncryptedFile == null) {
                                    TLMethod_messages_sendEncryptedFile tLMethod_messages_sendEncryptedFile2 = new TLMethod_messages_sendEncryptedFile();
                                    tLMethod_messages_sendEncryptedFile2.silent = message.silent;
                                    tLMethod_messages_sendEncryptedFile2.data = nativeByteBuffer3;
                                    tLMethod_messages_sendEncryptedFile2.random_id = decryptedMessage.random_id;
                                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat = new TLRPC.TL_inputEncryptedChat();
                                    tLMethod_messages_sendEncryptedFile2.peer = tL_inputEncryptedChat;
                                    tL_inputEncryptedChat.chat_id = encryptedChat.id;
                                    tL_inputEncryptedChat.access_hash = encryptedChat.access_hash;
                                    tLMethod_messages_sendEncryptedFile2.file = inputEncryptedFile;
                                    tLMethod_messages_sendEncryptedFile = tLMethod_messages_sendEncryptedFile2;
                                } else if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                                    TLMethod_messages_sendEncryptedService tLMethod_messages_sendEncryptedService = new TLMethod_messages_sendEncryptedService();
                                    tLMethod_messages_sendEncryptedService.data = nativeByteBuffer3;
                                    tLMethod_messages_sendEncryptedService.random_id = decryptedMessage.random_id;
                                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat2 = new TLRPC.TL_inputEncryptedChat();
                                    tLMethod_messages_sendEncryptedService.peer = tL_inputEncryptedChat2;
                                    tL_inputEncryptedChat2.chat_id = encryptedChat.id;
                                    tL_inputEncryptedChat2.access_hash = encryptedChat.access_hash;
                                    tLMethod_messages_sendEncryptedFile = tLMethod_messages_sendEncryptedService;
                                } else {
                                    TLMethod_messages_sendEncrypted tLMethod_messages_sendEncrypted = new TLMethod_messages_sendEncrypted();
                                    tLMethod_messages_sendEncrypted.silent = message.silent;
                                    tLMethod_messages_sendEncrypted.data = nativeByteBuffer3;
                                    tLMethod_messages_sendEncrypted.random_id = decryptedMessage.random_id;
                                    TLRPC.TL_inputEncryptedChat tL_inputEncryptedChat3 = new TLRPC.TL_inputEncryptedChat();
                                    tLMethod_messages_sendEncrypted.peer = tL_inputEncryptedChat3;
                                    tL_inputEncryptedChat3.chat_id = encryptedChat.id;
                                    tL_inputEncryptedChat3.access_hash = encryptedChat.access_hash;
                                    tLMethod_messages_sendEncryptedFile = tLMethod_messages_sendEncrypted;
                                }
                                bgaVar.getConnectionsManager().sendRequest(tLMethod_messages_sendEncryptedFile, new hq0(bgaVar, decryptedMessage, encryptedChat, message, fi7Var3, str14), 64);
                                break;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            z = true;
                            tk4.g(e, z);
                            return;
                        }
                    }
                    i6 = i12;
                    i5 = message.seq_in;
                    if (i5 == 0) {
                    }
                    tL_decryptedMessageLayer.in_seq_no = i5;
                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
                    if (g41.a) {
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
                    if (encryptedChat.admin_id == bgaVar.getUserConfig().e()) {
                    }
                    byte[] bArr92 = encryptedChat.auth_key;
                    if (!z7) {
                    }
                    ByteBuffer byteBuffer2 = nativeByteBuffer22.buffer;
                    System.arraycopy(Utilities.p(bArr92, 88 + i15, byteBuffer2, 0, byteBuffer2.limit()), 8, bArr82, 0, 16);
                    nativeByteBuffer4.reuse();
                    aj4 m22 = aj4.m(2, z7, encryptedChat.auth_key, bArr82);
                    Utilities.c(nativeByteBuffer22.buffer, (byte[]) m22.b, (byte[]) m22.c, true, false, 0, nativeByteBuffer22.limit());
                    NativeByteBuffer nativeByteBuffer32 = new NativeByteBuffer(24 + nativeByteBuffer22.length());
                    nativeByteBuffer22.position(0);
                    nativeByteBuffer32.writeInt64(encryptedChat.key_fingerprint);
                    nativeByteBuffer32.writeBytes(bArr82);
                    nativeByteBuffer32.writeBytes(nativeByteBuffer22);
                    nativeByteBuffer22.reuse();
                    nativeByteBuffer32.position(0);
                    if (inputEncryptedFile == null) {
                    }
                    bgaVar.getConnectionsManager().sendRequest(tLMethod_messages_sendEncryptedFile, new hq0(bgaVar, decryptedMessage, encryptedChat, message, fi7Var3, str14), 64);
                } catch (Exception e7) {
                    e = e7;
                    z = true;
                }
                break;
            case 17:
                ((boolean[]) obj6)[0] = true;
                ((ygb) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new cfb((boolean[]) obj3, (dyc) obj2, (kyc) obj));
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
                hqc hqcVar = (hqc) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                hqcVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = voc.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                hqcVar.getMessagesController().R1().k.h(storyItem.dialogId, storyItem);
                hqcVar.O.remove((fqc) obj2);
                ((jv) obj).run();
                break;
        }
    }

    public /* synthetic */ lo7(yx1 yx1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, qp1 qp1Var, String str, ct1 ct1Var) {
        this.a = (byte) 6;
        this.b = yx1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = qp1Var;
        this.e = str;
        this.n = ct1Var;
    }

    public /* synthetic */ lo7(ix1 ix1Var, ef efVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, fi7 fi7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = ix1Var;
        this.c = efVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = fi7Var;
        this.d = tL_error;
    }

    public /* synthetic */ lo7(ygb ygbVar, TLObject tLObject, fi7 fi7Var, TLRPC.InputInvoice inputInvoice, kyc kycVar, d61 d61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = ygbVar;
        this.f = tLObject;
        this.h = fi7Var;
        this.c = inputInvoice;
        this.e = kycVar;
        this.n = d61Var;
        this.d = tL_error;
    }

    public /* synthetic */ lo7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ lo7(TLRPC.TL_error tL_error, kyc kycVar, TLObject tLObject, pq7 pq7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, kyc kycVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = kycVar;
        this.h = tLObject;
        this.b = pq7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = kycVar2;
    }

    public /* synthetic */ lo7(LaunchActivity launchActivity, ef efVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TLMethod_account_sendConfirmPhoneCode tLMethod_account_sendConfirmPhoneCode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = efVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = tLMethod_account_sendConfirmPhoneCode;
    }
}
