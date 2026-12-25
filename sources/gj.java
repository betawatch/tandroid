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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class gj implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gj(int i, ti0 ti0Var, e eVar, TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = ti0Var;
        this.e = eVar;
        this.d = tLMethod_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x011b, code lost:
    
        if (r2.restricted == false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0149, code lost:
    
        if (r2.restricted == false) goto L38;
     */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        String str2;
        long j;
        boolean z;
        long j2;
        long j3;
        String str3;
        byte b = this.a;
        byte b2 = 13;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                ef efVar = (ef) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    cn.g3(new ge(efVar, (byte) 3));
                    break;
                } else {
                    cn.g3(new pk7((Object) sharedPreferences, tLObject, (Object) efVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                cn.g3(new pg(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                cn.g3(new pg(obj3, (Object) tLObject, this.b, obj2, obj, (Object) tL_error, (byte) 3));
                break;
            case 3:
                cn.g3(new pk7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.I1;
                cn.h3(new pk7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                i57 i57Var = (i57) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    cn.g3(new x27(i57Var, str6, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str5)) {
                        i57Var.getMessagesStorage().a.b(new x27(i57Var, str6, (byte) 1));
                        break;
                    } else {
                        i57Var.getMessagesStorage().a.b(new vt6((Object) i57Var, (Object) tL_emojiKeywordsDifference, (Object) str6, b2));
                        cn.g3(new i27(i57Var, (byte) 10));
                        break;
                    }
                }
                break;
            case 6:
                cq7 cq7Var = (cq7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = cq7Var.u2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxyDialogAddress";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        cq7Var.r2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        cn.g3(new ml7(cq7Var, b2));
                        z = true;
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str3 = "proxyDialogAddress";
                            z = false;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = peer.user_id;
                            if (j3 == 0) {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (i4 < tL_help_promoData.chats.size()) {
                                        TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                        str3 = str9;
                                        if (chat.id == tL_help_promoData.peer.chat_id) {
                                            if (!chat.kicked) {
                                                break;
                                            }
                                            z = true;
                                        } else {
                                            i4++;
                                            str9 = str3;
                                        }
                                    }
                                } else {
                                    str3 = "proxyDialogAddress";
                                    j3 = -peer.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < tL_help_promoData.chats.size()) {
                                            TLRPC.Chat chat2 = tL_help_promoData.chats.get(i5);
                                            if (chat2.id != tL_help_promoData.peer.channel_id) {
                                                i5++;
                                            } else if (!chat2.kicked) {
                                                break;
                                            }
                                        }
                                    }
                                    z = false;
                                }
                            }
                            str3 = str9;
                            z = false;
                        }
                        cq7Var.x2 = j3;
                        if (tL_help_promoData.proxy) {
                            cq7Var.y2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            cq7Var.y2 = 2;
                        } else {
                            cq7Var.y2 = 1;
                            cq7Var.A2 = tL_help_promoData.psa_type;
                        }
                        cq7Var.B2 = pl4.q(str7, str8);
                        cq7Var.z2 = tL_help_promoData.psa_message;
                        cq7Var.r2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = cq7.g1().edit();
                        edit.putLong("proxy_dialog", cq7Var.x2);
                        str = str3;
                        edit.putString(str, cq7Var.B2);
                        edit.putInt("promo_dialog_type", cq7Var.y2);
                        String str10 = cq7Var.z2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = cq7Var.A2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", cq7Var.r2);
                        edit.commit();
                        cn.g3(new td7(cq7Var, tL_help_promoData, (byte) 12));
                        str2 = "proxy_dialog";
                        if (z) {
                            j = j2;
                        } else {
                            j = j2;
                            cn.g3(new vk7((Object) cq7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                    } else {
                        str = "proxyDialogAddress";
                        str2 = "proxy_dialog";
                        j = 0;
                        cq7Var.r2 = cq7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        cq7Var.x2 = j;
                        cq7.g1().edit().putLong(str2, cq7Var.x2).remove(str).putInt("nextPromoInfoCheckTime", cq7Var.r2).commit();
                        cq7Var.t2 = 0;
                        cq7Var.s2 = false;
                        cn.g3(new on7(cq7Var, (byte) 18));
                        break;
                    }
                }
                break;
            case 7:
                ti0 ti0Var = (ti0) obj3;
                e eVar2 = (e) obj;
                TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = (TLMethod_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        cn.g3(new bh6(i, tL_error, eVar2, tLMethod_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    cq7.w1(i).e4((TLRPC.Updates) tLObject, false);
                    cn.g3(ti0Var);
                    break;
                }
                break;
            case 8:
                cn.g3(new pk7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                a1b a1bVar = (a1b) obj3;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) obj;
                cn.g3(new sk0((ef[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    cn.g3(new qwa((Object) a1bVar, i6, (Object) tL_error, (Object) tLMethod_messages_editMessage, (byte) 1));
                    break;
                } else {
                    cq7.w1(i6).e4((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) obj2;
                zw0 zw0Var = (zw0) obj;
                if (tL_error != null && ol4.r(tL_error.text) && obj3 != null) {
                    ol4.n(i).u(new Object[]{tLMethod_messages_getAttachedStickers, zw0Var}, obj3);
                    break;
                } else {
                    zw0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ gj(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ gj(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ gj(LaunchActivity launchActivity, Uri uri, int i, ef efVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = efVar;
    }
}
