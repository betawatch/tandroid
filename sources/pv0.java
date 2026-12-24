// default package

import android.app.Activity;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv0 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ pv0(wv0 wv0Var, TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        this.d = wv0Var;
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
                ((wv0) this.d).B0((TLRPC.TL_error) this.e, (TwoStepVerificationActivity) this.f, (Activity) this.h, this.b, this.c, (TLObject) this.n);
                return;
            case 1:
                boolean z = true;
                x57 x57Var = (x57) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                boolean z2 = this.b;
                ArrayList arrayList7 = (ArrayList) this.f;
                ArrayList arrayList8 = (ArrayList) this.h;
                mv6 mv6Var = (mv6) this.n;
                long j = this.c;
                x57Var.getMessagesController().o4(arrayList6, z2);
                x57Var.getMessagesController().h4(arrayList7, z2);
                int size = arrayList8.size();
                int i = 0;
                boolean z3 = false;
                while (i < size) {
                    fi7 fi7Var = (fi7) arrayList8.get(i);
                    SparseArray sparseArray = (SparseArray) mv6Var.f(fi7.E0(fi7Var.k));
                    if (sparseArray != null && (arrayList = (ArrayList) sparseArray.get(fi7Var.i1())) != null) {
                        int i2 = 0;
                        while (i2 < arrayList.size()) {
                            fi7 fi7Var2 = (fi7) arrayList.get(i2);
                            fi7Var2.C = fi7Var;
                            fi7Var2.m();
                            TLRPC.MessageAction messageAction = fi7Var2.k.action;
                            if (messageAction instanceof TLRPC.TL_messageActionPinMessage) {
                                fi7Var2.r0(null, null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionGameScore) {
                                fi7Var2.n0(null);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSent) {
                                fi7Var2.q0(null, false);
                            } else if (messageAction instanceof TLRPC.TL_messageActionPaymentSentMe) {
                                fi7Var2.q0(null, z);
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
                    x57Var.getNotificationCenter().k(58, Long.valueOf(j), arrayList8, mv6Var);
                    return;
                }
                return;
            case 2:
                ge7 ge7Var = (ge7) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.n;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z4 = this.b;
                long j2 = this.c;
                ie7 ie7Var = (ie7) this.h;
                ge7Var.getClass();
                if (tL_error == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject;
                    if (tL_chatInviteImporter == null && z4) {
                        ge7Var.a.put(j2, tL_messages_chatInviteImporters);
                    }
                }
                ie7Var.run(tLObject, tL_error);
                return;
            case 3:
                ygb ygbVar = (ygb) this.d;
                dyc dycVar = (dyc) this.e;
                TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift = (TLRPC.TL_payments_paymentFormStarGift) this.f;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.h;
                long j3 = this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.n;
                boolean z5 = this.b;
                if (ygbVar.e) {
                    ygbVar.f(tL_payments_paymentFormStarGift, starGift, j3, tL_textWithEntities, z5, dycVar);
                    return;
                } else {
                    ygb.c("NO_BALANCE");
                    dycVar.a(Boolean.FALSE, null);
                    return;
                }
            default:
                hqc hqcVar = (hqc) this.d;
                dqc dqcVar = (dqc) this.f;
                TLObject tLObject2 = (TLObject) this.n;
                boolean z6 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.c;
                HashSet hashSet = (HashSet) this.h;
                synchronized (hqcVar) {
                    arrayList2 = dqcVar.b;
                    arrayList3 = dqcVar.d;
                    arrayList4 = dqcVar.c;
                    str = dqcVar.e;
                }
                if (tLObject2 instanceof TLRPC.TL_messages_translateResult) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList9 = ((TLRPC.TL_messages_translateResult) tLObject2).result;
                    int min = Math.min(arrayList3.size(), arrayList9.size());
                    for (int i3 = 0; i3 < min; i3++) {
                        ((hyc) arrayList3.get(i3)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i3), voc.I0((TLRPC.TL_textWithEntities) arrayList4.get(i3), arrayList9.get(i3)), str);
                    }
                } else {
                    if (tL_error2 == null) {
                        arrayList5 = arrayList3;
                    } else if ("TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error2.text)) {
                        int i4 = 0;
                        while (i4 < arrayList2.size()) {
                            int intValue = ((Integer) arrayList2.get(i4)).intValue();
                            hyc hycVar = (hyc) arrayList3.get(i4);
                            ArrayList arrayList10 = arrayList3;
                            String str2 = str;
                            voc.z0(((TLRPC.TL_textWithEntities) arrayList4.get(i4)).text, null, str2, new tpc(hqcVar, hycVar, z6, intValue, str2, j4, (byte) 1));
                            i4++;
                            arrayList3 = arrayList10;
                            str = str2;
                            arrayList4 = arrayList4;
                        }
                    } else {
                        arrayList5 = arrayList3;
                        if ("TO_LANG_INVALID".equals(tL_error2.text)) {
                            hqcVar.L(j4, false);
                            j38.e().k(j38.Y4, 1, xo6.M0(2131743392, null));
                        } else if ("QUOTA_EXCEEDED".equals(tL_error2.text)) {
                            j38.e().k(j38.Y4, 1, xo6.M0(2131743393, null));
                        }
                    }
                    for (int i5 = 0; i5 < arrayList5.size(); i5++) {
                        ((hyc) arrayList5.get(i5)).a(Boolean.valueOf(z6), (Integer) arrayList2.get(i5), null, dqcVar.e);
                    }
                }
                synchronized (hqcVar) {
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        hashSet.remove(arrayList2.get(i6));
                    }
                }
                return;
        }
    }

    public /* synthetic */ pv0(x57 x57Var, ArrayList arrayList, boolean z, ArrayList arrayList2, ArrayList arrayList3, mv6 mv6Var, long j) {
        this.d = x57Var;
        this.e = arrayList;
        this.b = z;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = mv6Var;
        this.c = j;
    }

    public /* synthetic */ pv0(ge7 ge7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, long j, ie7 ie7Var) {
        this.d = ge7Var;
        this.e = tL_error;
        this.n = tLObject;
        this.f = tL_chatInviteImporter;
        this.b = z;
        this.c = j;
        this.h = ie7Var;
    }

    public /* synthetic */ pv0(ygb ygbVar, dyc dycVar, TLRPC.TL_payments_paymentFormStarGift tL_payments_paymentFormStarGift, TL_stars.StarGift starGift, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        this.d = ygbVar;
        this.e = dycVar;
        this.f = tL_payments_paymentFormStarGift;
        this.h = starGift;
        this.c = j;
        this.n = tL_textWithEntities;
        this.b = z;
    }

    public /* synthetic */ pv0(hqc hqcVar, dqc dqcVar, TLObject tLObject, boolean z, TLRPC.TL_error tL_error, long j, HashSet hashSet) {
        this.d = hqcVar;
        this.f = dqcVar;
        this.n = tLObject;
        this.b = z;
        this.e = tL_error;
        this.c = j;
        this.h = hashSet;
    }
}
