// default package

import android.content.Context;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ hn3(yp3 yp3Var, df dfVar, TLObject tLObject, TLRPC.User user, TLRPC.Chat chat, long j, TLRPC.TL_error tL_error, i2d i2dVar) {
        this.a = (byte) 0;
        this.c = yp3Var;
        this.d = dfVar;
        this.e = tLObject;
        this.f = user;
        this.h = chat;
        this.b = j;
        this.n = tL_error;
        this.r = i2dVar;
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
                ((yp3) obj7).a4((df) obj6, (TLObject) obj5, (TLRPC.User) obj4, (TLRPC.Chat) obj3, this.b, (TLRPC.TL_error) obj2, (i2d) obj);
                break;
            case 1:
                Context context = (Context) obj6;
                bqd bqdVar = (bqd) obj5;
                as9 as9Var = new as9(context, bqdVar, this.b, (byte[]) obj4);
                as9Var.F0((lhc) obj7);
                as9Var.t1 = new vr9((Runnable) obj3, (w51) obj2, context, bqdVar, (Runnable) obj);
                as9Var.show();
                break;
            case 2:
                hdb hdbVar = (hdb) obj7;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                CharSequence charSequence = (CharSequence) obj;
                hdbVar.getClass();
                ((e31) obj4).c(false);
                ((df) obj6).dismiss();
                if (!(((TLObject) obj5) instanceof zmc)) {
                    if (tL_error != null) {
                        if (!"BALANCE_TOO_LOW".equalsIgnoreCase(tL_error.text)) {
                            hdbVar.j().g0(tL_error, false);
                            break;
                        } else {
                            new mhb(hdbVar.getContext(), hdbVar.K0, this.b, 16, null, new uab((Object) hdbVar, (Object) charSequence, (byte) 7), 0L).show();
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
                    TL_stars.SavedStarGift savedStarGift = hdbVar.C2;
                    hdbVar.o2(tL_starGiftUnique, savedStarGift != null ? savedStarGift.refunded : false, null, null);
                    an.h3(new uab((Object) hdbVar, (Object) tL_starGiftUnique, (byte) 6));
                    break;
                }
                break;
            case 3:
                z7e z7eVar = (z7e) obj7;
                hh7 hh7Var = (hh7) obj6;
                p41 p41Var = (p41) obj2;
                z7eVar.getClass();
                TLRPC.Message message = hh7Var.k;
                message.translatedToLanguage = (String) obj5;
                message.translatedText = o6e.I0((TLRPC.TL_textWithEntities) obj4, (TLRPC.TL_textWithEntities) obj3);
                z7eVar.getMessagesStorage().d2(p41Var.a, hh7Var.k);
                z7eVar.R.remove(p41Var);
                an.i3((gq8) obj, Math.max(0L, 400 - (System.currentTimeMillis() - this.b)));
                break;
            default:
                ((WalletEngine2) obj7).lambda$prepareSend$53((byte[]) obj6, (String) obj5, this.b, (byte[]) obj4, (byte[]) obj3, (String) obj2, (zfe) obj);
                break;
        }
    }

    public /* synthetic */ hn3(hdb hdbVar, e31 e31Var, df dfVar, TLObject tLObject, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.TL_error tL_error, long j, CharSequence charSequence) {
        this.a = (byte) 2;
        this.c = hdbVar;
        this.f = e31Var;
        this.d = dfVar;
        this.e = tLObject;
        this.h = tL_starGiftUnique;
        this.n = tL_error;
        this.b = j;
        this.r = charSequence;
    }

    public /* synthetic */ hn3(z7e z7eVar, hh7 hh7Var, String str, TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2, p41 p41Var, gq8 gq8Var, long j) {
        this.a = (byte) 3;
        this.c = z7eVar;
        this.d = hh7Var;
        this.e = str;
        this.f = tL_textWithEntities;
        this.h = tL_textWithEntities2;
        this.n = p41Var;
        this.r = gq8Var;
        this.b = j;
    }

    public /* synthetic */ hn3(Object obj, Object obj2, Object obj3, long j, byte[] bArr, Object obj4, Object obj5, Object obj6, byte b) {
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
