// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ ak3(om3 om3Var, de deVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = om3Var;
        this.d = deVar;
        this.e = tLObject;
        this.f = user;
        this.h = chat;
        this.b = j;
        this.n = tL_error;
        this.r = tL_messages_checkHistoryImportPeer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                ((om3) obj7).T3((de) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                yxb yxbVar = (yxb) obj5;
                ok9 ok9Var = new ok9(context, yxbVar, this.b, (byte[]) obj4);
                ok9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                ok9Var.q1 = new ik9((Runnable) obj3, (m41) obj2, context, yxbVar, (Runnable) obj);
                ok9Var.show();
                break;
            case 2:
                s4b s4bVar = (s4b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                s4bVar.getClass();
                ((u11) obj4).c(false);
                ((de) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            s4bVar.j().g0(tL_error, false);
                            break;
                        } else {
                            new y8b(s4bVar.getContext(), s4bVar.H0, this.b, 16, null, new ara((Object) s4bVar, (Object) charSequence, (byte) 11), 0L).show();
                            break;
                        }
                    }
                } else {
                    int i = 0;
                    while (i < tL_starGiftUnique.attributes.size()) {
                        if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                            tL_starGiftUnique.attributes.remove(i);
                            i--;
                        }
                        i++;
                    }
                    TL_stars.SavedStarGift savedStarGift = s4bVar.z2;
                    s4bVar.k2(tL_starGiftUnique, savedStarGift != null ? savedStarGift.refunded : false, null, null);
                    bm.f3(new ara((Object) s4bVar, (Object) tL_starGiftUnique, (byte) 7));
                    break;
                }
                break;
            case 3:
                hfc hfcVar = (hfc) obj7;
                ab7 ab7Var = (ab7) obj6;
                e31 e31Var = (e31) obj2;
                hfcVar.getClass();
                TLRPC.Message message = ab7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = xdc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                hfcVar.getMessagesStorage().c2(e31Var.a, ab7Var.k);
                hfcVar.N.remove(e31Var);
                bm.g3((ej8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (smc) obj);
                break;
        }
    }

    public /* synthetic */ ak3(s4b s4bVar, u11 u11Var, de deVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = s4bVar;
        this.f = u11Var;
        this.d = deVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ ak3(hfc hfcVar, ab7 ab7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, e31 e31Var, ej8 ej8Var, long j) {
        this.a = (byte) 3;
        this.c = hfcVar;
        this.d = ab7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = e31Var;
        this.r = ej8Var;
        this.b = j;
    }

    public /* synthetic */ ak3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
        this.f = bArr;
        this.h = obj4;
        this.n = obj5;
        this.r = obj6;
    }
}
