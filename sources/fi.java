// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fi(int i, hh0 hh0Var, e eVar, TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = hh0Var;
        this.e = eVar;
        this.d = tLMethod_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0129, code lost:
    
        r0 = false;
     */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        long j;
        boolean z;
        long j2;
        long j3;
        String str2;
        String str3;
        boolean z2;
        byte b = this.a;
        int i = this.b;
        boolean z3 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                de deVar = (de) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    bm.g3(new fd(deVar, (byte) 3));
                    break;
                } else {
                    bm.g3(new ef7((Object) sharedPreferences, tLObject, (Object) deVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                bm.g3(new of(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                bm.g3(new of(obj3, (Object) tLObject, this.b, obj2, obj, (Object) tL_error, (byte) 3));
                break;
            case 3:
                bm.g3(new ef7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.G1;
                bm.h3(new ef7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 19), 2L);
                break;
            case 5:
                uz6 uz6Var = (uz6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    bm.g3(new ix6(uz6Var, str6, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str5)) {
                        uz6Var.getMessagesStorage().a.b(new ix6(uz6Var, str6, (byte) 1));
                        break;
                    } else {
                        uz6Var.getMessagesStorage().a.b(new vn6(uz6Var, tL_emojiKeywordsDifference, str6, (byte) 12));
                        bm.g3(new tw6(uz6Var, (byte) 10));
                        break;
                    }
                }
                break;
            case 6:
                pk7 pk7Var = (pk7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = pk7Var.r2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxy_dialog";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        pk7Var.o2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        bm.g3(new cg7(pk7Var, (byte) 13));
                        z = true;
                        str = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str2 = "proxy_dialog";
                            str3 = str8;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = peer.user_id;
                            if (j3 != 0) {
                                str2 = "proxy_dialog";
                            } else {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= tL_help_promoData.chats.size()) {
                                            str2 = str9;
                                            break;
                                        } else {
                                            TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                            str2 = str9;
                                            if (chat.id != tL_help_promoData.peer.chat_id) {
                                                i4++;
                                                str9 = str2;
                                            } else if (chat.kicked || chat.restricted) {
                                                z2 = true;
                                            }
                                        }
                                    }
                                    z3 = z2;
                                } else {
                                    str2 = "proxy_dialog";
                                    j3 = -peer.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < tL_help_promoData.chats.size()) {
                                            TLRPC.Chat chat2 = tL_help_promoData.chats.get(i5);
                                            str3 = str8;
                                            if (chat2.id != tL_help_promoData.peer.channel_id) {
                                                i5++;
                                                str8 = str3;
                                            } else if (chat2.kicked || chat2.restricted) {
                                                z3 = true;
                                            }
                                        } else {
                                            str3 = str8;
                                        }
                                    }
                                    z3 = false;
                                }
                            }
                            str3 = str8;
                        }
                        pk7Var.u2 = j3;
                        if (tL_help_promoData.proxy) {
                            pk7Var.v2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            pk7Var.v2 = 2;
                        } else {
                            pk7Var.v2 = 1;
                            pk7Var.x2 = tL_help_promoData.psa_type;
                        }
                        pk7Var.y2 = ho4.o(str7, str3);
                        pk7Var.w2 = tL_help_promoData.psa_message;
                        pk7Var.o2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = pk7.e1().edit();
                        str = str2;
                        edit.putLong(str, pk7Var.u2);
                        edit.putString("proxyDialogAddress", pk7Var.y2);
                        edit.putInt("promo_dialog_type", pk7Var.v2);
                        String str10 = pk7Var.w2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = pk7Var.x2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", pk7Var.o2);
                        edit.commit();
                        bm.g3(new uf7(pk7Var, tL_help_promoData, (byte) 4));
                        if (z3) {
                            j = j2;
                        } else {
                            j = j2;
                            bm.g3(new kf7((Object) pk7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                        z = z3;
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        pk7Var.o2 = pk7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        pk7Var.u2 = j;
                        pk7.e1().edit().putLong(str, pk7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", pk7Var.o2).commit();
                        pk7Var.q2 = 0;
                        pk7Var.p2 = false;
                        bm.g3(new ai7(pk7Var, (byte) 18));
                        break;
                    }
                }
                break;
            case 7:
                hh0 hh0Var = (hh0) obj3;
                e eVar2 = (e) obj;
                TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = (TLMethod_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        bm.g3(new cb6(i, tL_error, eVar2, tLMethod_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    pk7.u1(i).b4((TLRPC.Updates) tLObject, false);
                    bm.g3(hh0Var);
                    break;
                }
                break;
            case 8:
                bm.g3(new ef7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                kua kuaVar = (kua) obj3;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                bm.g3(new gj0((de[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    bm.g3(new aqa((Object) kuaVar, i6, (Object) tL_error, (Object) tLMethod_messages_editMessage, (byte) 1));
                    break;
                } else {
                    pk7.u1(i6).b4((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) obj2;
                jv0 jv0Var = (jv0) obj;
                if (tL_error != null && vg4.r(tL_error.text) && obj3 != null) {
                    vg4.n(i).u(new Object[]{tLMethod_messages_getAttachedStickers, jv0Var}, obj3);
                    break;
                } else {
                    jv0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ fi(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ fi(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ fi(LaunchActivity launchActivity, Uri uri, int i, de deVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = deVar;
    }
}
