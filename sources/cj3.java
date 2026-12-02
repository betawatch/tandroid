// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ cj3(rl3 rl3Var, pd pdVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, TLRPC.TL_messages_checkHistoryImportPeer tL_messages_checkHistoryImportPeer) {
        this.a = (byte) 0;
        this.c = rl3Var;
        this.d = pdVar;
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
                ((rl3) obj7).S3((pd) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (TLRPC.TL_messages_checkHistoryImportPeer) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                stb stbVar = (stb) obj5;
                yg9 yg9Var = new yg9(context, stbVar, this.b, (byte[]) obj4);
                yg9Var.D0((TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) obj7);
                yg9Var.q1 = new sg9((Runnable) obj3, (b41) obj2, context, stbVar, (Runnable) obj);
                yg9Var.show();
                break;
            case 2:
                q0b q0bVar = (q0b) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                q0bVar.getClass();
                ((j11) obj4).c(false);
                ((pd) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            q0bVar.j().g0(tL_error, false);
                            break;
                        } else {
                            new v4b(q0bVar.getContext(), q0bVar.H0, this.b, 16, null, new kca((Object) q0bVar, (Object) charSequence, (byte) 25), 0L).show();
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
                    TL_stars.SavedStarGift savedStarGift = q0bVar.w2;
                    q0bVar.j2(tL_starGiftUnique, savedStarGift != null ? savedStarGift.refunded : false, null, null);
                    ol.d3(new kca((Object) q0bVar, (Object) tL_starGiftUnique, (byte) 24));
                    break;
                }
                break;
            case 3:
                zac zacVar = (zac) obj7;
                t87 t87Var = (t87) obj6;
                t21 t21Var = (t21) obj2;
                zacVar.getClass();
                TLRPC.Message message = t87Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = p9c.G0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                zacVar.getMessagesStorage().Z1(t21Var.a, t87Var.k);
                zacVar.M.remove(t21Var);
                ol.e3((pf8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (lic) obj);
                break;
        }
    }

    public /* synthetic */ cj3(q0b q0bVar, j11 j11Var, pd pdVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = q0bVar;
        this.f = j11Var;
        this.d = pdVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ cj3(zac zacVar, t87 t87Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, t21 t21Var, pf8 pf8Var, long j) {
        this.a = (byte) 3;
        this.c = zacVar;
        this.d = t87Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = t21Var;
        this.r = pf8Var;
        this.b = j;
    }

    public /* synthetic */ cj3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
