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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ mn7(xf8 xf8Var, TLObject tLObject, String str, w6c w6cVar, yf8 yf8Var, TLRPC.TL_error tL_error, ts4 ts4Var) {
        this.a = (byte) 15;
        this.b = xf8Var;
        this.f = tLObject;
        this.h = str;
        this.c = w6cVar;
        this.e = yf8Var;
        this.d = tL_error;
        this.n = ts4Var;
    }

    private final void a() {
        tfb tfbVar = (tfb) this.b;
        List list = (List) this.f;
        a55 a55Var = (a55) this.h;
        TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) this.c;
        TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) this.d;
        yk0 yk0Var = (yk0) this.e;
        Activity activity = (Activity) this.n;
        byte b = 0;
        if (list.isEmpty()) {
            an.h3(new heb(a55Var, b));
            return;
        }
        x49 x49Var = (x49) list.get(0);
        u49 a = x49Var.a();
        if (a == null) {
            an.h3(new heb(a55Var, (byte) 1));
            return;
        }
        tL_inputStorePaymentStarsGift.currency = a.c;
        tL_inputStorePaymentStarsGift.amount = (long) (Math.pow(10.0d, vk0.h().g(tL_starsGiftOption.currency)) * (a.b / 1000000.0d));
        jbd jbdVar = new jbd();
        jbdVar.purpose = tL_inputStorePaymentStarsGift;
        ConnectionsManager.getInstance(tfbVar.a).sendRequest(jbdVar, new hq0(x49Var, yk0Var, (xfe) a55Var, activity, (TLRPC.InputStorePaymentPurpose) tL_inputStorePaymentStarsGift, list, (byte) 5));
    }

    private final void b() {
        tfb tfbVar = (tfb) this.b;
        TLObject tLObject = (TLObject) this.f;
        hh7 hh7Var = (hh7) this.h;
        TLRPC.InputInvoice inputInvoice = (TLRPC.InputInvoice) this.c;
        ege egeVar = (ege) this.e;
        w51 w51Var = (w51) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof TLRPC.TL_payments_paymentFormStars) {
            tfbVar.Y(hh7Var, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, egeVar);
        } else {
            egeVar.a(Boolean.FALSE);
            w51Var.Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, tL_error != null ? tL_error.text : "FAILED_GETTING_FORM")).j();
        }
    }

    private final void c() {
        oib oibVar = (oib) this.b;
        hm6[] hm6VarArr = (hm6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        ll9 ll9Var = (ll9) this.e;
        il9 il9Var = (il9) this.n;
        if (!oibVar.m1) {
            view.getLocationInWindow(iArr);
            rectF.set(an.M(4.0f) + iArr[0] + ll9Var.b + il9Var.w, ((il9Var.A - an.M(22.0f)) / 2.0f) + iArr[1] + ll9Var.c + il9Var.x, an.M(26.0f) + iArr[0] + ll9Var.b + il9Var.w, ((an.M(22.0f) + il9Var.A) / 2.0f) + iArr[1] + ll9Var.c + il9Var.x);
            return;
        }
        hm6 hm6Var = hm6VarArr[0];
        if (hm6Var == null) {
            hm6Var = oibVar.I1.c(oibVar.J1);
            hm6VarArr[0] = hm6Var;
        }
        if (hm6Var != null) {
            hm6Var.setDrawStar(false);
            hm6Var.getLocationInWindow(iArr);
            TextView textView = hm6Var.I;
            gr2[] gr2VarArr = hm6Var.K;
            if (gr2VarArr[0] != null && textView.getLayout() != null) {
                float x = textView.getX() + textView.getPaddingLeft() + gr2VarArr[0].r;
                float y = textView.getY() + textView.getPaddingTop() + gr2VarArr[0].s;
                rectF.set(x, y, r0.c.getBounds().width() + x, gr2VarArr[0].c.getBounds().height() + y);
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
        vqb m;
        int i3;
        int i4;
        boolean z;
        int i5;
        int nextInt;
        n9d n9dVar;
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
                wp7 wp7Var = (wp7) obj7;
                Context context = (Context) obj5;
                df dfVar = (df) obj4;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                e eVar = (e) obj2;
                s7d s7dVar = (s7d) obj;
                ((gs7) obj6).run(0L);
                if (context != null && !((Activity) context).isFinishing()) {
                    try {
                        dfVar.dismiss();
                        i = 1;
                    } catch (Exception e) {
                        i = 1;
                        lk4.g(e, true);
                    }
                    int i7 = wp7Var.currentAccount;
                    Object[] objArr = new Object[i];
                    objArr[0] = Boolean.FALSE;
                    dl.c0(i7, tL_error, eVar, s7dVar, objArr);
                    break;
                }
                break;
            case 1:
                wp7 wp7Var2 = (wp7) obj7;
                Activity activity = (Activity) obj5;
                df dfVar2 = (df) obj4;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj3;
                e eVar2 = (e) obj2;
                rwc rwcVar = (rwc) obj;
                wp7Var2.getClass();
                ((ds7) obj6).p(false);
                if (activity != null && !activity.isFinishing()) {
                    try {
                        dfVar2.dismiss();
                        i2 = 1;
                    } catch (Exception e2) {
                        i2 = 1;
                        lk4.g(e2, true);
                    }
                    int i8 = wp7Var2.currentAccount;
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Boolean.FALSE;
                    dl.c0(i8, tL_error2, eVar2, rwcVar, objArr2);
                    break;
                }
                break;
            case 2:
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj3;
                oq0 oq0Var = (oq0) obj6;
                TLObject tLObject = (TLObject) obj5;
                wp7 wp7Var3 = (wp7) obj7;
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
                        wp7Var3.q4(paymentForm.users, false);
                        pVar = new p(paymentForm, tL_inputInvoicePremiumGiftCode, eVar3);
                    } else {
                        pVar = tLObject instanceof vmc ? new p((vmc) tLObject) : null;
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
                ege egeVar = (ege) obj6;
                TLObject tLObject2 = (TLObject) obj5;
                wp7 wp7Var4 = (wp7) obj7;
                TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode2 = (TLRPC.TL_inputInvoicePremiumGiftCode) obj4;
                e eVar4 = (e) obj2;
                ege egeVar2 = (ege) obj;
                if (tL_error4 != null) {
                    egeVar.a(tL_error4);
                    break;
                } else {
                    if (tLObject2 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                        paymentForm2.invoice.recurring = true;
                        wp7Var4.q4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoicePremiumGiftCode2, eVar4);
                    } else {
                        pVar2 = tLObject2 instanceof vmc ? new p((vmc) tLObject2) : null;
                    }
                    if (pVar2 != null) {
                        pVar2.d1 = new n(egeVar2, egeVar, (byte) 22);
                        LaunchActivity.R().showAsSheet(pVar2, new ti0());
                        break;
                    } else {
                        egeVar.a(null);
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
                    File w = vqb.w(aee.w0, "jpg");
                    fo foVar = new fo(file, true, 0L, 0, null, null, null, 0L, aee.w0, true, b1, b12, null, 0, true);
                    Bitmap p = foVar.p();
                    foVar.u();
                    if (p != null) {
                        try {
                            p.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(w));
                        } catch (Exception e3) {
                            lk4.g(e3, true);
                            w = null;
                        }
                    }
                    m = vqb.o(file, w == null ? null : w.getAbsolutePath(), iArr[4]);
                    m.k0 = i9;
                    m.l0 = i10;
                    m.z();
                } else {
                    m = vqb.m(file, ((Integer) an.N0(file).first).intValue());
                }
                if (m.k0 <= 0 || m.l0 <= 0) {
                    dfVar3.b(500L);
                    break;
                } else {
                    if (str != null) {
                        m.C0 = str;
                    }
                    if (!TextUtils.isEmpty(str2) && aee.h(hy0Var.Q).p()) {
                        if (m.T0 == null) {
                            m.T0 = new ArrayList();
                        }
                        bie bieVar = new bie();
                        bieVar.a = (byte) 7;
                        bieVar.b = (byte) -1;
                        bieVar.l = -1;
                        ej6 ej6Var = new ej6();
                        bieVar.a0 = ej6Var;
                        ej6Var.c = str2;
                        if (str3 != null) {
                            ej6Var.a |= 2;
                            ej6Var.b = str3;
                        }
                        m.T0.add(bieVar);
                    }
                    nub.D(hy0Var.d0, aee.w0).U(null, m);
                    dfVar3.b(500L);
                    break;
                }
                break;
            case 5:
                qx1 qx1Var = (qx1) obj7;
                hh7 hh7Var = (hh7) obj5;
                vf2 vf2Var = (vf2) obj4;
                String str4 = (String) obj3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = (TLRPC.TL_messageEntityFormattedDate) obj2;
                jba jbaVar = (jba) obj;
                ((w66) obj6).J0 = true;
                if (!TextUtils.isEmpty(hh7Var.z)) {
                    str4 = vf2Var.getMessageObject().z.toString();
                } else if (!TextUtils.isEmpty(hh7Var.v)) {
                    str4 = vf2Var.getMessageObject().v.toString();
                }
                an.G(qx1Var.getParentActivity(), tL_messageEntityFormattedDate.date * 1000, str4.length() > 21 ? str4.substring(0, 21).concat("...") : str4, str4, (tL_messageEntityFormattedDate.long_time || tL_messageEntityFormattedDate.short_time) ? false : true);
                jbaVar.dismiss();
                break;
            case 6:
                qx1 qx1Var2 = (qx1) obj7;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj3;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                jp1 jp1Var = (jp1) obj4;
                String str5 = (String) obj2;
                vs1 vs1Var = (vs1) obj;
                boolean z5 = tL_error5 != null && "USERNAME_PURCHASE_AVAILABLE".equals(tL_error5.text);
                if (tLObject3 != null || (tL_error5 == null && (tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    jp1Var.a(tLObject3, Boolean.valueOf(z5));
                    break;
                } else {
                    f0d f0dVar = new f0d();
                    f0dVar.username = str5;
                    vs1Var.b = new po1(qx1Var2, qx1Var2.getConnectionsManager().sendRequest(f0dVar, new sl1((Object) qx1Var2, (Object) vs1Var, (Object) jp1Var, z5, (byte) 1)), (byte) 9);
                    vs1Var.d();
                    break;
                }
            case 7:
                TLObject tLObject5 = (TLObject) obj6;
                HashSet hashSet = (HashSet) obj5;
                TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage = (TLRPC.TL_inputGroupCallInviteMessage) obj2;
                hh7 hh7Var2 = (hh7) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj3;
                qx1 qx1Var3 = ((ax1) obj7).a;
                ((df) obj4).dismiss();
                if (tLObject5 instanceof TL_phone.groupCall) {
                    TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject5;
                    qx1Var3.getMessagesController().q4(groupcall.users, false);
                    qx1Var3.getMessagesController().j4(groupcall.chats, false);
                    if (groupcall.participants.isEmpty()) {
                        qx1Var3.showDialog(new a63(qx1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        Activity parentActivity = qx1Var3.getParentActivity();
                        i3 = ((e) qx1Var3).currentAccount;
                        wpe.g(parentActivity, i3, tL_inputGroupCallInviteMessage, hh7Var2.k.action.video, groupcall.call, null);
                        break;
                    }
                } else if (tL_error6 != null) {
                    if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error6.text)) {
                        qx1Var3.showDialog(new a63(qx1Var3.getParentActivity(), hashSet));
                        break;
                    } else {
                        w51.b0(qx1Var3).g0(tL_error6, false);
                        break;
                    }
                }
                break;
            case 8:
                ug5 ug5Var = (ug5) obj7;
                qe5 qe5Var = (qe5) obj6;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj5;
                String str6 = (String) obj4;
                byte[] bArr = (byte[]) obj3;
                qg5 qg5Var = (qg5) obj2;
                de5 de5Var = (de5) obj;
                ug5Var.getClass();
                try {
                    an.h3(new iq0((Object) ug5Var, (Object) qg5Var, (Object) tonconnectsession, (Object) str6, (Object) bArr, (Object) ug5.r(qe5Var, tonconnectsession, str6, bArr, qg5Var.a, qg5Var.b, qg5Var.d, null, ug5Var.f.getCurrentTime()), (Object) de5Var, (Object) qe5Var, (byte) 3));
                    break;
                } catch (Exception e4) {
                    an.h3(new uf5(de5Var, ug5.h("prepare connect", e4), z3 ? 1 : 0));
                    return;
                }
            case 9:
                ug5 ug5Var2 = (ug5) obj7;
                qe5 qe5Var2 = (qe5) obj6;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj5;
                String str7 = (String) obj4;
                byte[] bArr2 = (byte[]) obj3;
                k8c k8cVar = (k8c) obj2;
                de5 de5Var2 = (de5) obj;
                ug5Var2.getClass();
                try {
                    an.h3(new fl7((Object) ug5Var2, str7, (Object) bArr2, (Object) de5Var2, (Object) tonconnectsession2, (Object) ug5.t(qe5Var2, tonconnectsession2, str7, bArr2, k8cVar.event_id), (byte) 13));
                    break;
                } catch (Exception e5) {
                    de5Var2.a(ug5.h("prepare disconnect", e5));
                    return;
                }
            case 10:
                ug5 ug5Var3 = (ug5) obj7;
                qg5 qg5Var2 = (qg5) obj6;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj5;
                jqa jqaVar = (jqa) obj2;
                byte[] bArr3 = (byte[]) jqaVar.c;
                de5 de5Var3 = (de5) obj;
                if (ug5Var3.c(qg5Var2, tonconnectsession3, (String) obj4, (byte[]) obj3)) {
                    ljd ljdVar = new ljd();
                    ljdVar.session_id = tonconnectsession3.id;
                    ljdVar.challenge_answer = bArr3;
                    ljdVar.body = (byte[]) jqaVar.d;
                    ljdVar.trace_id = qg5Var2.c;
                    ug5Var3.f.sendRequestTyped(ljdVar, new oc(z4 ? 1 : 0), new o((Object) ug5Var3, (Object) jqaVar, (Object) de5Var3, (byte) 20));
                    break;
                } else {
                    Arrays.fill(bArr3, (byte) 0);
                    de5Var3.a("Wallet or TON Connect session changed. Open the request again.");
                    break;
                }
            case 11:
                JSONObject jSONObject = (JSONObject) obj7;
                String str8 = (String) obj6;
                hh5 hh5Var = (hh5) obj5;
                gy7 gy7Var = hh5Var.a;
                fh5 fh5Var = hh5Var.b;
                c cVar = (c) obj4;
                String str9 = (String) obj3;
                byte[] bArr4 = (byte[]) obj2;
                byte[] bArr5 = (byte[]) obj;
                if (jSONObject == null) {
                    w51.c0(str8);
                    hh5Var.d = false;
                    if (!hh5Var.f) {
                        hh5Var.f = true;
                        fh5Var.a();
                    }
                    if (!hh5Var.e) {
                        gy7Var.dismiss();
                        break;
                    }
                } else {
                    lfc lfcVar = new lfc();
                    TLRPC.TL_userWallet tL_userWallet = new TLRPC.TL_userWallet();
                    tL_userWallet.address = str9;
                    tL_userWallet.balance = cVar.C();
                    if (bArr5 != null) {
                        tL_userWallet.public_key = bArr4;
                        tL_userWallet.state_init = bArr5;
                    }
                    lfcVar.wallet = tL_userWallet;
                    e1c e1cVar = new e1c();
                    lfcVar.sign_data = e1cVar;
                    e1cVar.data = jSONObject.toString();
                    hh5Var.d = false;
                    if (!hh5Var.f) {
                        hh5Var.f = true;
                        fh5Var.d(lfcVar);
                    }
                    if (!hh5Var.e) {
                        gy7Var.dismiss();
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
                usc uscVar = (usc) obj;
                String str11 = LaunchActivity.I1;
                ((df) obj4).dismiss();
                if (tL_error7 == null) {
                    vu6 vu6Var = new vu6();
                    vu6Var.K = str10;
                    vu6Var.L = bundle;
                    vu6Var.M = (TLRPC.TL_auth_sentCode) tLObject6;
                    vu6Var.J = (byte) 1;
                    launchActivity.u0(vu6Var);
                    break;
                } else {
                    dl.c0(launchActivity.S, tL_error7, launchActivity.O().getLastFragment(), uscVar, new Object[0]);
                    break;
                }
            case 13:
                fu6 fu6Var = (fu6) obj7;
                List<Purchase> list = (List) obj5;
                String str12 = (String) obj4;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) obj3;
                jbd jbdVar = (jbd) obj2;
                mi5 mi5Var = (mi5) obj;
                if (((yk0) obj6).a == 0 && list != null && !list.isEmpty()) {
                    for (Purchase purchase : list) {
                        if (purchase.c().contains(str12)) {
                            hbd hbdVar = new hbd();
                            e1c e1cVar2 = new e1c();
                            hbdVar.receipt = e1cVar2;
                            e1cVar2.data = purchase.a;
                            tL_inputStorePaymentAuthCode.restore = true;
                            hbdVar.purpose = tL_inputStorePaymentAuthCode;
                            fu6Var.w.getConnectionsManager().sendRequest(hbdVar, new dq0((Object) fu6Var, (Object) tL_inputStorePaymentAuthCode, (Object) purchase, (Object) jbdVar, (Object) mi5Var, (byte) 7), 74);
                            break;
                        }
                    }
                }
                mi5Var.run();
                break;
            case 14:
                c57 c57Var = (c57) obj7;
                c57Var.getMessagesController().q4((ArrayList) obj6, true);
                c57Var.getMessagesController().j4((ArrayList) obj5, true);
                c57Var.r1 = false;
                c57Var.q1 = true;
                c57Var.m1 = (ArrayList) obj4;
                c57Var.n1 = (ArrayList) obj3;
                c57Var.o1 = (ArrayList) obj2;
                c57Var.p1 = (ArrayList) obj;
                c57Var.p();
                c57Var.getNotificationCenter().k(84, new Object[0]);
                c57Var.getNotificationCenter().k(85, new Object[0]);
                c57Var.getNotificationCenter().k(86, new Object[0]);
                c57Var.getNotificationCenter().k(87, new Object[0]);
                if (Math.abs(c57Var.getUserConfig().s - ((int) (System.currentTimeMillis() / 1000))) < 86400) {
                    boolean z6 = z31.a;
                    break;
                } else {
                    c57Var.Q0(false);
                    break;
                }
            case 15:
                TLObject tLObject7 = (TLObject) obj6;
                String str13 = (String) obj5;
                w6c w6cVar = (w6c) obj4;
                yf8 yf8Var = (yf8) obj2;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) obj3;
                ts4 ts4Var = (ts4) obj;
                rg8 rg8Var = ((xf8) obj7).p.d;
                if (tLObject7 != null) {
                    jgc jgcVar = (jgc) tLObject7;
                    HashMap hashMap = new HashMap();
                    hashMap.put("email", str13);
                    hashMap.put("pattern", jgcVar.email_pattern);
                    rg8 rg8Var2 = new rg8(6, rg8Var.H, rg8Var.N, w6cVar, (TLRPC.TL_secureValue) null, (w6c) null, (TLRPC.TL_secureValue) null, hashMap, (HashMap) null);
                    i4 = ((e) rg8Var).currentAccount;
                    ((e) rg8Var2).currentAccount = i4;
                    rg8Var2.X0 = jgcVar.length;
                    rg8Var2.i1 = rg8Var.i1;
                    rg8Var2.g1 = rg8Var.g1;
                    rg8Var2.F1 = yf8Var;
                    rg8Var.presentFragment(rg8Var2, true);
                    break;
                } else {
                    rg8Var.X1(oo6.M0(2131747140, null), tL_error8.text);
                    if (ts4Var != null) {
                        ts4Var.Y(tL_error8.text, str13);
                        break;
                    }
                }
                break;
            case 16:
                uea ueaVar = (uea) obj7;
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) obj6;
                TLRPC.DecryptedMessage decryptedMessage = (TLRPC.DecryptedMessage) obj5;
                TLRPC.Message message = (TLRPC.Message) obj4;
                TLRPC.InputEncryptedFile inputEncryptedFile = (TLRPC.InputEncryptedFile) obj3;
                hh7 hh7Var3 = (hh7) obj2;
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
                                if (encryptedChat.admin_id == ueaVar.getUserConfig().e()) {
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
                                        i14 = ueaVar.getConnectionsManager().getCurrentTime();
                                        encryptedChat.key_create_date = i14;
                                    }
                                    short s = (short) (encryptedChat.key_use_count_out + 1);
                                    encryptedChat.key_use_count_out = s;
                                    if ((s >= 100 || i14 < ueaVar.getConnectionsManager().getCurrentTime() - 604800) && encryptedChat.exchange_id == 0 && encryptedChat.future_key_fingerprint == 0) {
                                        ueaVar.o(encryptedChat);
                                    }
                                    ms7 messagesStorage = ueaVar.getMessagesStorage();
                                    messagesStorage.a.b(new k47((Object) messagesStorage, (Object) encryptedChat, z2, (byte) 5));
                                    message.seq_in = tL_decryptedMessageLayer.in_seq_no;
                                    message.seq_out = tL_decryptedMessageLayer.out_seq_no;
                                    ms7 messagesStorage2 = ueaVar.getMessagesStorage();
                                    messagesStorage2.a.b(new pp2(messagesStorage2, message.id, message.seq_in, message.seq_out, (byte) 1));
                                }
                                if (z31.a) {
                                    lk4.b(decryptedMessage + " send message with in_seq = " + tL_decryptedMessageLayer.in_seq_no + " out_seq = " + tL_decryptedMessageLayer.out_seq_no);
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
                                boolean z7 = encryptedChat.admin_id == ueaVar.getUserConfig().e();
                                byte[] bArr9 = encryptedChat.auth_key;
                                int i15 = !z7 ? 8 : 0;
                                ByteBuffer byteBuffer = nativeByteBuffer2.buffer;
                                System.arraycopy(Utilities.p(bArr9, 88 + i15, byteBuffer, 0, byteBuffer.limit()), 8, bArr8, 0, 16);
                                nativeByteBuffer.reuse();
                                si4 l = si4.l(2, z7, encryptedChat.auth_key, bArr8);
                                Utilities.c(nativeByteBuffer2.buffer, (byte[]) l.b, (byte[]) l.c, true, false, 0, nativeByteBuffer2.limit());
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(24 + nativeByteBuffer2.length());
                                nativeByteBuffer2.position(0);
                                nativeByteBuffer3.writeInt64(encryptedChat.key_fingerprint);
                                nativeByteBuffer3.writeBytes(bArr8);
                                nativeByteBuffer3.writeBytes(nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                nativeByteBuffer3.position(0);
                                if (inputEncryptedFile == null) {
                                    n9d n9dVar2 = new n9d();
                                    n9dVar2.silent = message.silent;
                                    n9dVar2.data = nativeByteBuffer3;
                                    n9dVar2.random_id = decryptedMessage.random_id;
                                    e3c e3cVar = new e3c();
                                    n9dVar2.peer = e3cVar;
                                    e3cVar.chat_id = encryptedChat.id;
                                    e3cVar.access_hash = encryptedChat.access_hash;
                                    n9dVar2.file = inputEncryptedFile;
                                    n9dVar = n9dVar2;
                                } else if (decryptedMessage instanceof TLRPC.TL_decryptedMessageService) {
                                    o9d o9dVar = new o9d();
                                    o9dVar.data = nativeByteBuffer3;
                                    o9dVar.random_id = decryptedMessage.random_id;
                                    e3c e3cVar2 = new e3c();
                                    o9dVar.peer = e3cVar2;
                                    e3cVar2.chat_id = encryptedChat.id;
                                    e3cVar2.access_hash = encryptedChat.access_hash;
                                    n9dVar = o9dVar;
                                } else {
                                    m9d m9dVar = new m9d();
                                    m9dVar.silent = message.silent;
                                    m9dVar.data = nativeByteBuffer3;
                                    m9dVar.random_id = decryptedMessage.random_id;
                                    e3c e3cVar3 = new e3c();
                                    m9dVar.peer = e3cVar3;
                                    e3cVar3.chat_id = encryptedChat.id;
                                    e3cVar3.access_hash = encryptedChat.access_hash;
                                    n9dVar = m9dVar;
                                }
                                ueaVar.getConnectionsManager().sendRequest(n9dVar, new dq0(ueaVar, decryptedMessage, encryptedChat, message, hh7Var3, str14), 64);
                                break;
                            }
                        } catch (Exception e6) {
                            e = e6;
                            z = true;
                            lk4.g(e, z);
                            return;
                        }
                    }
                    i6 = i12;
                    i5 = message.seq_in;
                    if (i5 == 0) {
                    }
                    tL_decryptedMessageLayer.in_seq_no = i5;
                    tL_decryptedMessageLayer.out_seq_no = message.seq_out;
                    if (z31.a) {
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
                    if (encryptedChat.admin_id == ueaVar.getUserConfig().e()) {
                    }
                    byte[] bArr92 = encryptedChat.auth_key;
                    if (!z7) {
                    }
                    ByteBuffer byteBuffer2 = nativeByteBuffer22.buffer;
                    System.arraycopy(Utilities.p(bArr92, 88 + i15, byteBuffer2, 0, byteBuffer2.limit()), 8, bArr82, 0, 16);
                    nativeByteBuffer4.reuse();
                    si4 l2 = si4.l(2, z7, encryptedChat.auth_key, bArr82);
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
                    ueaVar.getConnectionsManager().sendRequest(n9dVar, new dq0(ueaVar, decryptedMessage, encryptedChat, message, hh7Var3, str14), 64);
                } catch (Exception e7) {
                    e = e7;
                    z = true;
                }
                break;
            case 17:
                ((boolean[]) obj6)[0] = true;
                ((tfb) obj7).Z((String) obj5, (TLRPC.ChatInvite) obj4, new xdb((boolean[]) obj3, (xfe) obj2, (ege) obj));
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
                z7e z7eVar = (z7e) obj7;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj6;
                z7eVar.getClass();
                storyItem.translatedLng = (String) obj5;
                storyItem.translatedText = o6e.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                z7eVar.getMessagesController().S1().k.h(storyItem.dialogId, storyItem);
                z7eVar.P.remove((x7e) obj2);
                ((hv) obj).run();
                break;
        }
    }

    public /* synthetic */ mn7(qx1 qx1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, jp1 jp1Var, String str, vs1 vs1Var) {
        this.a = (byte) 6;
        this.b = qx1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = jp1Var;
        this.e = str;
        this.n = vs1Var;
    }

    public /* synthetic */ mn7(ax1 ax1Var, df dfVar, TLObject tLObject, HashSet hashSet, TLRPC.TL_inputGroupCallInviteMessage tL_inputGroupCallInviteMessage, hh7 hh7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = ax1Var;
        this.c = dfVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = tL_inputGroupCallInviteMessage;
        this.n = hh7Var;
        this.d = tL_error;
    }

    public /* synthetic */ mn7(tfb tfbVar, TLObject tLObject, hh7 hh7Var, TLRPC.InputInvoice inputInvoice, ege egeVar, w51 w51Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = tfbVar;
        this.f = tLObject;
        this.h = hh7Var;
        this.c = inputInvoice;
        this.e = egeVar;
        this.n = w51Var;
        this.d = tL_error;
    }

    public /* synthetic */ mn7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public /* synthetic */ mn7(TLRPC.TL_error tL_error, ege egeVar, TLObject tLObject, wp7 wp7Var, TLRPC.TL_inputInvoicePremiumGiftCode tL_inputInvoicePremiumGiftCode, e eVar, ege egeVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = egeVar;
        this.h = tLObject;
        this.b = wp7Var;
        this.c = tL_inputInvoicePremiumGiftCode;
        this.e = eVar;
        this.n = egeVar2;
    }

    public /* synthetic */ mn7(LaunchActivity launchActivity, df dfVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, usc uscVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = dfVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = uscVar;
    }
}
