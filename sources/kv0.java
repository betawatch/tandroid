// default package

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kv0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ kv0(rv0 rv0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = rv0Var;
        this.e = tL_error;
        this.f = twoStepVerificationActivity;
        this.h = activity;
        this.b = z;
        this.c = j;
        this.n = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        ArrayList arrayList5;
        switch (this.a) {
            case 0:
                ((rv0) this.d).B0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                c57 c57Var = (c57) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z2 = this.b;
                ArrayList arrayList7 = (ArrayList) this.f;
                ArrayList arrayList8 = (ArrayList) this.h;
                dv6 dv6Var = (dv6) this.n;
                long j = this.c;
                c57Var.getMessagesController().q4(arrayList6, z2);
                c57Var.getMessagesController().j4(arrayList7, z2);
                int size = arrayList8.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    hh7 hh7Var = (hh7) arrayList8.get(i);
                    SparseArray sparseArray = (SparseArray) dv6Var.f(hh7.E0(hh7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(hh7Var.i1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            hh7 hh7Var2 = (hh7) arrayList.get(i2);
                            hh7Var2.C = hh7Var;
                            hh7Var2.m();
                            TLRPC.MessageAction messageAction = hh7Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                hh7Var2.r0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                hh7Var2.n0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                hh7Var2.q0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                hh7Var2.q0(null, z);
                            }
                            i2++;
                            z = true;
                        }
                        z3 = true;
                    }
                    i++;
                    z = true;
                }
                if (z3) {
                    c57Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList8, dv6Var);
                    return;
                }
                return;
            case 2:
                jd7 jd7Var = (jd7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                ld7 ld7Var = (ld7) this.h;
                jd7Var.getClass();
                if (tL_error == null) {
                    ujc ujcVar = (ujc) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        jd7Var.a.put(j2, ujcVar);
                    }
                }
                ld7Var.run(tLObject, tL_error);
                return;
            case 3:
                tfb tfbVar = (tfb) this.d;
                xfe xfeVar = (xfe) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (tfbVar.e) {
                    tfbVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, xfeVar);
                    return;
                } else {
                    tfb.c("NO_BALANCE");
                    xfeVar.a(Boolean.FALSE, null);
                    return;
                }
            default:
                z7e z7eVar = (z7e) this.d;
                v7e v7eVar = (v7e) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (z7eVar) {
                    arrayList2 = v7eVar.b;
                    arrayList3 = v7eVar.d;
                    arrayList4 = v7eVar.c;
                    str = v7eVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList9 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList9.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((bge) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), o6e.I0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList9.get(i3)), str);
                    }
                } else {
                    if (tL_error2 == null) {
                        arrayList5 = arrayList3;
                    } else if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                        int i4 = 0;
                        while (i4 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList2.get(i4)).intValue();
                            bge bgeVar = (bge) arrayList3.get(i4);
                            ArrayList arrayList10 = arrayList3;
                            String str2 = str;
                            o6e.z0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new l7e(z7eVar, bgeVar, z6, intValue, str2, j4, (byte) 1));
                            i4++;
                            arrayList3 = arrayList10;
                            str = str2;
                            arrayList4 = arrayList4;
                        }
                    } else {
                        arrayList5 = arrayList3;
                        if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                            z7eVar.M(j4, false);
                            q28.e().k(q28.Y4, 1, oo6.M0(2131743395, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                            q28.e().k(q28.Y4, 1, oo6.M0(2131743396, null));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((bge) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, v7eVar.e);
                    }
                }
                synchronized (z7eVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public /* synthetic */ kv0(c57 c57Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, dv6 dv6Var, long j) {
        this.d = c57Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = dv6Var;
        this.c = j;
    }

    public /* synthetic */ kv0(jd7 jd7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, ld7 ld7Var) {
        this.d = jd7Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = ld7Var;
    }

    public /* synthetic */ kv0(tfb tfbVar, xfe xfeVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = tfbVar;
        this.e = xfeVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public /* synthetic */ kv0(z7e z7eVar, v7e v7eVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = z7eVar;
        this.f = v7eVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
