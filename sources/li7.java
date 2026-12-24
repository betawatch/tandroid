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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class li7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ li7(pa8 pa8Var, TLObject tLObject, String str, TLRPC.TL_secureRequiredType tL_secureRequiredType, qa8 qa8Var, TLRPC.TL_error tL_error, xq4 xq4Var) {
        this.a = (byte) 15;
        this.b = pa8Var;
        this.f = tLObject;
        this.h = str;
        this.c = tL_secureRequiredType;
        this.e = qa8Var;
        this.d = tL_error;
        this.n = xq4Var;
    }

    private final void a() {
        a9b a9bVar = (a9b) this.b;
        List list = (List) this.f;
        f05 f05Var = (f05) this.h;
        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) this.c;
        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) this.d;
        pj0 pj0Var = (pj0) this.e;
        Activity activity = (Activity) this.n;
        byte b = 0;
        if (list.isEmpty()) {
            bm.g3(new p7b(f05Var, b));
            return;
        }
        jz8 jz8Var = (jz8) list.get(0);
        gz8 a = jz8Var.a();
        if (a == null) {
            bm.g3(new p7b(f05Var, (byte) 1));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = new TLMethod_payments_canPurchaseStore();
        tLMethod_payments_canPurchaseStore.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(a9bVar.a).sendRequest(tLMethod_payments_canPurchaseStore, new to0(jz8Var, pj0Var, (vpc) f05Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    private final void b() {
        a9b a9bVar = (a9b) this.b;
        TLObject tLObject = (TLObject) this.f;
        fc7 fc7Var = (fc7) this.h;
        TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.c;
        cqc cqcVar = (cqc) this.e;
        j41 j41Var = (j41) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            a9bVar.Y(fc7Var, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, cqcVar);
        } else {
            cqcVar.a(Boolean.FALSE);
            j41Var.Q(R.raw.error, 36, wi6.a0(null, null, 2131743355, tL_error != null ? tL_error.text : "FAILED_GETTING_FORM")).j();
        }
    }

    private final void c() {
        wbb wbbVar = (wbb) this.b;
        pg6[] pg6VarArr = (pg6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        wf9 wf9Var = (wf9) this.e;
        tf9 tf9Var = (tf9) this.n;
        if (!wbbVar.j1) {
            view.getLocationInWindow(iArr);
            rectF.set(bm.M(4.0f) + iArr[0] + wf9Var.b + tf9Var.w, ((tf9Var.A - bm.M(22.0f)) / 2.0f) + iArr[1] + wf9Var.c + tf9Var.x, bm.M(26.0f) + iArr[0] + wf9Var.b + tf9Var.w, ((bm.M(22.0f) + tf9Var.A) / 2.0f) + iArr[1] + wf9Var.c + tf9Var.x);
            return;
        }
        pg6 pg6Var = pg6VarArr[0];
        if (pg6Var == null) {
            pg6Var = wbbVar.F1.c(wbbVar.G1);
            pg6VarArr[0] = pg6Var;
        }
        if (pg6Var != null) {
            pg6Var.setDrawStar(false);
            pg6Var.getLocationInWindow(iArr);
            TextView textView = pg6Var.F;
            gp2[] gp2VarArr = pg6Var.H;
            if (gp2VarArr[0] != null && textView.getLayout() != null) {
                float x = textView.getX() + textView.getPaddingLeft() + gp2VarArr[0].r;
                float y = textView.getY() + textView.getPaddingTop() + gp2VarArr[0].s;
                rectF.set(x, y, r0.c.getBounds().width() + x, gp2VarArr[0].c.getBounds().height() + y);
            }
            rectF.offset(iArr[0], iArr[1]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:228:0x074e  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0167 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01a5 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c1 A[Catch: Exception -> 0x01ca, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x01ca, blocks: (B:76:0x00bd, B:78:0x00c1, B:80:0x00cf, B:21:0x00dd, B:24:0x00e3, B:25:0x00e5, B:27:0x00f2, B:28:0x00fc, B:30:0x0106, B:32:0x0123, B:35:0x0167, B:39:0x01a5, B:44:0x01c1, B:69:0x0114, B:71:0x011a, B:73:0x0120, B:81:0x00d5), top: B:75:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0242 A[Catch: Exception -> 0x02bb, TryCatch #2 {Exception -> 0x02bb, blocks: (B:16:0x0089, B:19:0x00d9, B:33:0x0163, B:36:0x018a, B:42:0x01ac, B:50:0x01cc, B:53:0x01df, B:56:0x01e8, B:58:0x0242, B:60:0x0246, B:61:0x02a0, B:64:0x0261, B:65:0x0280, B:74:0x015d), top: B:15:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0280 A[Catch: Exception -> 0x02bb, TryCatch #2 {Exception -> 0x02bb, blocks: (B:16:0x0089, B:19:0x00d9, B:33:0x0163, B:36:0x018a, B:42:0x01ac, B:50:0x01cc, B:53:0x01df, B:56:0x01e8, B:58:0x0242, B:60:0x0246, B:61:0x02a0, B:64:0x0261, B:65:0x0280, B:74:0x015d), top: B:15:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01aa  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        p pVar;
        p pVar2;
        hkb m;
        char c;
        char c2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int nextInt;
        TLMethod_messages_sendEncryptedFile tLMethod_messages_sendEncryptedFile;
        byte b = this.a;
        byte b2 = 21;
        int i6 = -1;
        byte b3 = 4;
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
                pk7 pk7Var = (pk7) obj7;
                Context context = (Context) obj5;
                de deVar = (de) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                TLMethod_messages_migrateChat tLMethod_messages_migrateChat = (TLMethod_messages_migrateChat) obj;
                ((ym7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        deVar.dismiss();
                        i = 1;
                    } catch (Exception e) {
                        i = 1;
                        zf4.g(e, true);
                    }
                    int i7 = pk7Var.currentAccount;
                    Object[] objArr = new Object[i];
                    objArr[0] = Boolean.FALSE;
                    dk.c0(i7, tL_error, eVar, tLMethod_messages_migrateChat, objArr);
                    break;
                }
                break;
            case 1:
                pk7 pk7Var2 = (pk7) obj7;
                Activity activity = (Activity) obj5;
                de deVar2 = (de) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                TLMethod_channels_convertToGigagroup tLMethod_channels_convertToGigagroup = (TLMethod_channels_convertToGigagroup) obj;
                pk7Var2.getClass();
                ((vm7) obj6).p(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        deVar2.dismiss();
                        i2 = 1;
                    } catch (Exception e2) {
                        i2 = 1;
                        zf4.g(e2, true);
                    }
                    int i8 = pk7Var2.currentAccount;
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Boolean.FALSE;
                    dk.c0(i8, tL_error2, eVar2, tLMethod_channels_convertToGigagroup, objArr2);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                ap0 ap0Var = (ap0) obj6;
                TLObject tLObject = (TLObject) obj5;
                pk7 pk7Var3 = (pk7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar3 = (e) obj2;
                ap0 ap0Var2 = (ap0) obj;
                if (tL_error3 != null) {
                    ap0Var.a(tL_error3);
                    break;
                } else {
                    if (tLObject instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
                        paymentForm.invoice.recurring = true;
                        pk7Var3.m4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject) : null;
                    }
                    if (pVar != null) {
                        pVar.a1 = new o(ap0Var2, ap0Var, b2);
                        LaunchActivity.R().showAsSheet(pVar, new kh0());
                        break;
                    } else {
                        ap0Var.a(null);
                        break;
                    }
                }
            case 3:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj3;
                cqc cqcVar = (cqc) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                pk7 pk7Var4 = (pk7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                cqc cqcVar2 = (cqc) obj;
                if (tL_error4 != null) {
                    cqcVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        pk7Var4.m4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new o(cqcVar2, cqcVar, (byte) 22);
                        LaunchActivity.R().showAsSheet(pVar2, new kh0());
                        break;
                    } else {
                        cqcVar.a(null);
                        break;
                    }
                }
            case 4:
                vw0 vw0Var = (vw0) obj7;
                int[] iArr = (int[]) obj6;
                File file = (File) obj5;
                de deVar3 = (de) obj4;
                String str = (String) obj3;
                String str2 = (String) obj2;
                String str3 = (String) obj;
                if (iArr[4] > 0) {
                    int i9 = iArr[1];
                    int i10 = iArr[2];
                    int b1 = i9 > bm.b1(false) ? bm.b1(false) : i9;
                    int b12 = i10 > bm.b1(false) ? bm.b1(false) : i10;
                    File w = hkb.w(znc.t0, "jpg");
                    fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, znc.t0, true, b1, b12, null, 0, true);
                    Bitmap p = fnVar.p();
                    fnVar.u();
                    if (p != null) {
                        try {
                            c = 4;
                            try {
                                p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                                c2 = c;
                            } catch (Exception e3) {
                                e = e3;
                                zf4.g(e, true);
                                w = null;
                                c2 = c;
                                m = hkb.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                                m.k0 = i9;
                                m.l0 = i10;
                                m.z();
                                if (m.k0 <= 0) {
                                }
                                deVar3.b(500L);
                                return;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            c = 4;
                        }
                    } else {
                        c2 = 4;
                    }
                    m = hkb.o(file, w != null ? null : w.getAbsolutePath(), iArr[c2]);
                    m.k0 = i9;
                    m.l0 = i10;
                    m.z();
                } else {
                    m = hkb.m(file, ((Integer) bm.N0(file).first).intValue());
                }
                if (m.k0 <= 0 && m.l0 > 0) {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && znc.h(vw0Var.N).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        dsc dscVar = new dsc();
                        dscVar.a = (byte) 7;
                        dscVar.b = (byte) -1;
                        dscVar.l = -1;
                        ld6 ld6Var = new ld6();
                        dscVar.a0 = ld6Var;
                        ld6Var.c = str2;
                        if (str3 != null) {
                            ld6Var.a |= 2;
                            ld6Var.b = str3;
                        }
                        m.T0.add(dscVar);
                    }
                    xnb.D(vw0Var.a0, znc.t0).U(null, m);
                    deVar3.b(500L);
                    break;
                } else {
                    deVar3.b(500L);
                }
                break;
            case 5:
                zv1 zv1Var = (zv1) obj7;
                fc7 fc7Var = (fc7) obj5;
                yd2 yd2Var = (yd2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                g5a g5aVar = (g5a) obj;
                ((g16) obj6).G0 = true;
                if (!TextUtils.isEmpty(fc7Var.z)) {
                    str4 = yd2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(fc7Var.v)) {
                    str4 = yd2Var.getMessageObject().v.toString();
                }
                bm.G(zv1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                g5aVar.dismiss();
                break;
            case 6:
                zv1 zv1Var2 = (zv1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                tn1 tn1Var = (tn1) obj4;
                String str5 = (String) obj2;
                er1 er1Var = (er1) obj;
                boolean z5 = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    tn1Var.a(tLObject3, Boolean.valueOf(z5));
                    break;
                } else {
                    TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
                    tLMethod_contacts_resolveUsername.username = str5;
                    er1Var.b = new zm1(zv1Var2, zv1Var2.getConnectionsManager().sendRequest(tLMethod_contacts_resolveUsername, new bk1((Object) zv1Var2, (Object) er1Var, (Object) tn1Var, z5, (byte) 1)), (byte) 9);
                    er1Var.d();
                    break;
                }
                break;
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                fc7 fc7Var2 = (fc7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                zv1 zv1Var3 = ((jv1) obj7).a;
                ((de) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    zv1Var3.getMessagesController().m4(groupcall.users, false);
                    zv1Var3.getMessagesController().f4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        zv1Var3.showDialog(new y33(zv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = zv1Var3.getParentActivity();
                        i3 = ((e) zv1Var3).currentAccount;
                        syc.g(parentActivity, i3, tL_inputGroupCallInviteMessage, fc7Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        zv1Var3.showDialog(new y33(zv1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        j41.b0(zv1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                pb5 pb5Var = (pb5) obj7;
                j95 j95Var = (j95) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                kb5 kb5Var = (kb5) obj2;
                w85 w85Var = (w85) obj;
                pb5Var.getClass();
                try {
                    bm.g3(new uo0((Object) pb5Var, (Object) kb5Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) pb5.r(j95Var, tonconnectsession, str6, bArr, kb5Var.a, kb5Var.b, kb5Var.d, null, pb5Var.f.getCurrentTime()), (Object) w85Var, (Object) j95Var, (byte) 3));
                    break;
                } catch (Exception e5) {
                    bm.g3(new ma5(w85Var, pb5.h("prepare connect", e5), z3 ? 1 : 0));
                    return;
                }
            case 9:
                pb5 pb5Var2 = (pb5) obj7;
                kb5 kb5Var2 = (kb5) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                mb5 mb5Var = (mb5) obj2;
                byte[] bArr2 = mb5Var.b;
                w85 w85Var2 = (w85) obj;
                if (pb5Var2.c(kb5Var2, tonconnectsession2, (String) obj4, (byte[]) obj3)) {
                    TLMethod_wallet_tonConnectSubmitConnectResult tLMethod_wallet_tonConnectSubmitConnectResult = new TLMethod_wallet_tonConnectSubmitConnectResult();
                    tLMethod_wallet_tonConnectSubmitConnectResult.session_id = tonconnectsession2.id;
                    tLMethod_wallet_tonConnectSubmitConnectResult.challenge_answer = bArr2;
                    tLMethod_wallet_tonConnectSubmitConnectResult.body = mb5Var.c;
                    tLMethod_wallet_tonConnectSubmitConnectResult.trace_id = kb5Var2.c;
                    pb5Var2.f.sendRequestTyped(tLMethod_wallet_tonConnectSubmitConnectResult, new tc(z4 ? 1 : 0), new p((Object) pb5Var2, (Object) mb5Var, (Object) w85Var2, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr2, (byte) 0);
                    w85Var2.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 10:
                pb5 pb5Var3 = (pb5) obj7;
                j95 j95Var2 = (j95) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr3 = (byte[]) obj3;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj2;
                w85 w85Var3 = (w85) obj;
                pb5Var3.getClass();
                try {
                    bm.g3(new gg7((Object) pb5Var3, str7, (Object) bArr3, (Object) w85Var3, (Object) tonconnectsession3, (Object) pb5.t(j95Var2, tonconnectsession3, str7, bArr3, tonconnectnexteventid.event_id), (byte) 13));
                    break;
                } catch (Exception e6) {
                    w85Var3.a(pb5.h("prepare disconnect", e6));
                    return;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                cc5 cc5Var = (cc5) obj5;
                ls7 ls7Var = cc5Var.a;
                ac5 ac5Var = cc5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    j41.c0(str8);
                    cc5Var.d = false;
                    if (!cc5Var.f) {
                        cc5Var.f = true;
                        ac5Var.a();
                    }
                    if (!cc5Var.e) {
                        ls7Var.dismiss();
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
                    cc5Var.d = false;
                    if (!cc5Var.f) {
                        cc5Var.f = true;
                        ac5Var.d(tL_widgetQueryTypeSignData);
                    }
                    if (!cc5Var.e) {
                        ls7Var.dismiss();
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
                String str11 = LaunchActivity.G1;
                ((de) obj4).dismiss();
                if (tL_error7 == null) {
                    cp6 cp6Var = new cp6();
                    cp6Var.H = str10;
                    cp6Var.I = bundle;
                    cp6Var.J = (TLRPC.TL_auth_sentCode) tLObject6;
                    cp6Var.G = (byte) 1;
                    launchActivity.u0(cp6Var);
                    break;
                } else {
                    dk.c0(launchActivity.P, tL_error7, launchActivity.O().getLastFragment(), tLMethod_account_sendConfirmPhoneCode, new Object[0]);
                    break;
                }
            case 13:
                ko6 ko6Var = (ko6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                TLMethod_payments_canPurchaseStore tLMethod_payments_canPurchaseStore = (TLMethod_payments_canPurchaseStore) obj2;
                hd5 hd5Var = (hd5) obj;
                if (((pj0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = new TLMethod_payments_assignPlayMarketTransaction();
                            TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                            tLMethod_payments_assignPlayMarketTransaction.receipt = tL_dataJSON2;
                            tL_dataJSON2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            tLMethod_payments_assignPlayMarketTransaction.purpose = tL_inputStorePaymentAuthCode;
                            ko6Var.w.getConnectionsManager().sendRequest(tLMethod_payments_assignPlayMarketTransaction, new po0((Object) ko6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) tLMethod_payments_canPurchaseStore, (Object) hd5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                hd5Var.run();
                break;
            case 14:
                uz6 uz6Var = (uz6) obj7;
                uz6Var.getMessagesController().m4((ArrayList) obj6, true);
                uz6Var.getMessagesController().f4((ArrayList) obj5, true);
                uz6Var.o1 = false;
                uz6Var.n1 = true;
                uz6Var.j1 = (ArrayList) obj4;
                uz6Var.k1 = (ArrayList) obj3;
                uz6Var.l1 = (ArrayList) obj2;
                uz6Var.m1 = (ArrayList) obj;
                uz6Var.p();
                uz6Var.getNotificationCenter().k(84, new Object[0]);
                uz6Var.getNotificationCenter().k(85, new Object[0]);
                uz6Var.getNotificationCenter().k(86, new Object[0]);
                uz6Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(uz6Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z6 = l21.a;
                    break;
                } else {
                    uz6Var.Q0(false);
                    break;
                }
            case 15:
                TLObject tLObject7 = (TLObject) obj6;
                String str13 = (String) obj5;
                TLRPC.TL_secureRequiredType tL_secureRequiredType = (TLRPC.TL_secureRequiredType) obj4;
                qa8 qa8Var = (qa8) obj2;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                xq4 xq4Var = (xq4) obj;
                jb8 jb8Var = ((pa8) obj7).p.d;
                if (tLObject7 != null) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject7;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str13);
                    hashMap.put("pattern", sentemailcode.email_pattern);
                    jb8 jb8Var2 = new jb8(6, jb8Var.E, jb8Var.K, tL_secureRequiredType, (TLRPC.TL_secureValue) null, (TLRPC.TL_secureRequiredType) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) jb8Var).currentAccount;
                    ((e) jb8Var2).currentAccount = i4;
                    jb8Var2.U0 = sentemailcode.length;
                    jb8Var2.f1 = jb8Var.f1;
                    jb8Var2.d1 = jb8Var.d1;
                    jb8Var2.C1 = qa8Var;
                    jb8Var.presentFragment(jb8Var2, true);
                    break;
                } else {
                    jb8Var.Q1(wi6.M0(2131747168, null), tL_error8.text);
                    if (xq4Var != null) {
                        xq4Var.j0(tL_error8.text, str13);
                        break;
                    }
                }
                break;
            case 16:
                q8a q8aVar = (q8a) obj7;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj6;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj5;
                TLRPC.Message message = (TLRPC.Message) obj4;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) obj3;
                fc7 fc7Var3 = (fc7) obj2;
                String str14 = (String) obj;
                try {
                    TLRPC.TL_decryptedMessageLayer tL_decryptedMessageLayer = new TLRPC.TL_decryptedMessageLayer();
                    int i11 = encryptedChat.layer;
                    Typeface typeface = bm.a;
                    tL_decryptedMessageLayer.layer = Math.min(Math.max(46, i11 & 65535), Math.max(46, bm.Z0(encryptedChat.layer)));
                    tL_decryptedMessageLayer.message = decryptedMessage;
                    byte[] bArr6 = new byte[15];
                    tL_decryptedMessageLayer.random_bytes = bArr6;
                    SecureRandom secureRandom = Utilities.b;
                    secureRandom.nextBytes(bArr6);
                    int i12 = encryptedChat.seq_in;
                    if (i12 == 0) {
                        try {
                            if (encryptedChat.seq_out == 0) {
                                if (encryptedChat.admin_id == q8aVar.getUserConfig().e()) {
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
                                        i14 = q8aVar.getConnectionsManager().getCurrentTime();
                                        encryptedChat.key_create_date = i14;
                                    }
                                    short s = (short) (encryptedChat.key_use_count_out + 1);
                                    encryptedChat.key_use_count_out = s;
                                    if ((s >= 100 || i14 < q8aVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                                        q8aVar.o(encryptedChat);
                                    }
                                    en7 messagesStorage = q8aVar.getMessagesStorage();
                                    messagesStorage.a.b(new kz6(messagesStorage, encryptedChat, z2, b3));
                                    message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                                    message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                                    en7 messagesStorage2 = q8aVar.getMessagesStorage();
                                    messagesStorage2.a.b(new rn2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                                }
                                if (l21.a) {
                                    zf4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
                                boolean z7 = encryptedChat.admin_id == q8aVar.getUserConfig().e();
                                byte[] bArr9 = encryptedChat.auth_key;
                                int i15 = !z7 ? 8 : 0;
                                ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
                                System.arraycopy(Utilities.p(bArr9, 88 + i15, byteBuffer, 0, byteBuffer.limit()), 8, bArr8, 0, 16);
                                nativeByteBuffer.reuse();
                                xq4 d0 = xq4.d0(2, z7, encryptedChat.auth_key, bArr8);
                                Utilities.c(nativeByteBuffer2.buffer, (byte[]) d0.b, (byte[]) d0.c, true, false, 0, nativeByteBuffer2.limit());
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
                                q8aVar.getConnectionsManager().sendRequest(tLMethod_messages_sendEncryptedFile, new po0(q8aVar, decryptedMessage, encryptedChat, message, fc7Var3, str14), 64);
                                break;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            z = true;
                            zf4.g(e, z);
                            return;
                        }
                    }
                    i6 = i12;
                    i5 = message.seq_in;
                    if (i5 == 0) {
                    }
                    tL_decryptedMessageLayer.in_seq_no = i5;
                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
                    if (l21.a) {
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
                    if (encryptedChat.admin_id == q8aVar.getUserConfig().e()) {
                    }
                    byte[] bArr92 = encryptedChat.auth_key;
                    if (!z7) {
                    }
                    ByteBuffer byteBuffer2 = nativeByteBuffer22.buffer;
                    System.arraycopy(Utilities.p(bArr92, 88 + i15, byteBuffer2, 0, byteBuffer2.limit()), 8, bArr82, 0, 16);
                    nativeByteBuffer4.reuse();
                    xq4 d02 = xq4.d0(2, z7, encryptedChat.auth_key, bArr82);
                    Utilities.c(nativeByteBuffer22.buffer, (byte[]) d02.b, (byte[]) d02.c, true, false, 0, nativeByteBuffer22.limit());
                    NativeByteBuffer nativeByteBuffer32 = new NativeByteBuffer(24 + nativeByteBuffer22.length());
                    nativeByteBuffer22.position(0);
                    nativeByteBuffer32.writeInt64(encryptedChat.key_fingerprint);
                    nativeByteBuffer32.writeBytes(bArr82);
                    nativeByteBuffer32.writeBytes(nativeByteBuffer22);
                    nativeByteBuffer22.reuse();
                    nativeByteBuffer32.position(0);
                    if (inputEncryptedFile == null) {
                    }
                    q8aVar.getConnectionsManager().sendRequest(tLMethod_messages_sendEncryptedFile, new po0(q8aVar, decryptedMessage, encryptedChat, message, fc7Var3, str14), 64);
                } catch (Exception e8) {
                    e = e8;
                    z = true;
                }
                break;
            case 17:
                ((boolean[]) obj6)[0] = true;
                ((a9b) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new f7b((boolean[]) obj3, (vpc) obj2, (cqc) obj));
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
                bic bicVar = (bic) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                bicVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = qgc.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                bicVar.getMessagesController().Q1().k.h(storyItem.dialogId, storyItem);
                bicVar.L.remove((zhc) obj2);
                ((hu) obj).run();
                break;
        }
    }

    public /* synthetic */ li7(zv1 zv1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, tn1 tn1Var, String str, er1 er1Var) {
        this.a = (byte) 6;
        this.b = zv1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = tn1Var;
        this.e = str;
        this.n = er1Var;
    }

    public /* synthetic */ li7(jv1 jv1Var, de deVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, fc7 fc7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = jv1Var;
        this.c = deVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = fc7Var;
        this.d = tL_error;
    }

    public /* synthetic */ li7(a9b a9bVar, TLObject tLObject, fc7 fc7Var, TLRPC.InputInvoice inputInvoice, cqc cqcVar, j41 j41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = a9bVar;
        this.f = tLObject;
        this.h = fc7Var;
        this.c = inputInvoice;
        this.e = cqcVar;
        this.n = j41Var;
        this.d = tL_error;
    }

    public /* synthetic */ li7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ li7(TLRPC.TL_error tL_error, cqc cqcVar, TLObject tLObject, pk7 pk7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, cqc cqcVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = cqcVar;
        this.h = tLObject;
        this.b = pk7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = cqcVar2;
    }

    public /* synthetic */ li7(LaunchActivity launchActivity, de deVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, TLMethod_account_sendConfirmPhoneCode tLMethod_account_sendConfirmPhoneCode) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = deVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = tLMethod_account_sendConfirmPhoneCode;
    }
}
