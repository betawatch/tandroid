// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nm3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ nm3(bp3 bp3Var, ee eeVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = bp3Var;
        this.d = eeVar;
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
                ((bp3) obj7).a4((ee) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                f6c f6cVar = (f6c) obj5;
                or9 or9Var = new or9(context, f6cVar, this.b, (byte[]) obj4);
                or9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                or9Var.t1 = new ir9((Runnable) obj3, (d51) obj2, context, f6cVar, (Runnable) obj);
                or9Var.show();
                break;
            case 2:
                pcb pcbVar = (pcb) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                pcbVar.getClass();
                ((k21) obj4).c(false);
                ((ee) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            pcbVar.j().g0(tL_error, false);
                            break;
                        } else {
                            new ugb(pcbVar.getContext(), pcbVar.K0, this.b, 16, null, new gab((Object) pcbVar, (Object) charSequence, (byte) 4), 0L).show();
                            break;
                        }
                    }
                } else {
                    int i = 0;
                    while (true) {
                        byte b2 = 1;
                        if (i >= tL_starGiftUnique.attributes.size()) {
                            TL_stars.SavedStarGift savedStarGift = pcbVar.C2;
                            pcbVar.l2(tL_starGiftUnique, savedStarGift != null ? savedStarGift.refunded : false, null, null);
                            cm.f3(new gab(pcbVar, tL_starGiftUnique, b2));
                            break;
                        } else {
                            if (tL_starGiftUnique.attributes.get(i) instanceof TL_stars.starGiftAttributeOriginalDetails) {
                                tL_starGiftUnique.attributes.remove(i);
                                i--;
                            }
                            i++;
                        }
                    }
                }
                break;
            case 3:
                boc bocVar = (boc) obj7;
                ug7 ug7Var = (ug7) obj6;
                w31 w31Var = (w31) obj2;
                bocVar.getClass();
                TLRPC.Message message = ug7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = rmc.H0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                bocVar.getMessagesStorage().c2(w31Var.a, ug7Var.k);
                bocVar.Q.remove(w31Var);
                cm.g3((xp8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (tvc) obj);
                break;
        }
    }

    public /* synthetic */ nm3(pcb pcbVar, k21 k21Var, ee eeVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = pcbVar;
        this.f = k21Var;
        this.d = eeVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ nm3(boc bocVar, ug7 ug7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, w31 w31Var, xp8 xp8Var, long j) {
        this.a = (byte) 3;
        this.c = bocVar;
        this.d = ug7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = w31Var;
        this.r = xp8Var;
        this.b = j;
    }

    public /* synthetic */ nm3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
