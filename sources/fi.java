// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class fi implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fi(int i, hh0 hh0Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = hh0Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0118, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015a  */
    @Override // org.telegram.tgnet.RequestDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        String str;
        lj7 lj7Var;
        long j;
        long j2;
        String str2;
        boolean z;
        long j3;
        String str3;
        String str4;
        byte b = this.a;
        byte b2 = 10;
        byte b3 = 9;
        boolean z2 = true;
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
                    bm.f3(new fd(deVar, (byte) 3));
                    break;
                } else {
                    bm.f3(new ae7((Object) sharedPreferences, tLObject, (Object) deVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                bm.f3(new of(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                bm.f3(new of((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                bm.f3(new ae7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str5 = LaunchActivity.D1;
                bm.g3(new ae7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                py6 py6Var = (py6) obj3;
                String str6 = (String) obj2;
                String str7 = (String) obj;
                if (tLObject == null) {
                    bm.f3(new fw6(py6Var, str7, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str6)) {
                        py6Var.getMessagesStorage().a.b(new fw6(py6Var, str7, (byte) 1));
                        break;
                    } else {
                        py6Var.getMessagesStorage().a.b(new tn6(py6Var, tL_emojiKeywordsDifference, str7, b3));
                        bm.f3(new ov6(py6Var, b2));
                        break;
                    }
                }
                break;
            case 6:
                lj7 lj7Var2 = (lj7) obj3;
                String str8 = (String) obj2;
                String str9 = (String) obj;
                int i2 = lj7Var2.r2;
                int i3 = this.b;
                if (i3 == i2) {
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        lj7Var2.o2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        bm.f3(new xe7(lj7Var2, b2));
                        str = "nextPromoInfoCheckTime";
                        lj7Var = lj7Var2;
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            j2 = 0;
                        } else {
                            j2 = peer.user_id;
                            if (j2 == 0) {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j2 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= tL_help_promoData.chats.size()) {
                                            break;
                                        } else {
                                            TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                            if (chat.id != tL_help_promoData.peer.chat_id) {
                                                i4++;
                                            } else if (chat.kicked || chat.restricted) {
                                                z = true;
                                            }
                                        }
                                    }
                                    z3 = z;
                                } else {
                                    j2 = -peer.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 < tL_help_promoData.chats.size()) {
                                            TLRPC.Chat chat2 = tL_help_promoData.chats.get(i5);
                                            str2 = str9;
                                            if (chat2.id != tL_help_promoData.peer.channel_id) {
                                                i5++;
                                                str9 = str2;
                                            } else if (chat2.kicked || chat2.restricted) {
                                                z3 = true;
                                            }
                                        } else {
                                            str2 = str9;
                                        }
                                    }
                                    z3 = false;
                                    lj7Var2.u2 = j2;
                                    if (!tL_help_promoData.proxy) {
                                        lj7Var2.v2 = 0;
                                    } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                                        j3 = j2;
                                        lj7Var2.v2 = 2;
                                        lj7Var2.y2 = io4.o(str8, str2);
                                        lj7Var2.w2 = tL_help_promoData.psa_message;
                                        lj7Var2.o2 = tL_help_promoData.expires;
                                        SharedPreferences.Editor edit = lj7.e1().edit();
                                        edit.putLong("proxy_dialog", lj7Var2.u2);
                                        edit.putString("proxyDialogAddress", lj7Var2.y2);
                                        edit.putInt("promo_dialog_type", lj7Var2.v2);
                                        str3 = lj7Var2.w2;
                                        if (str3 != null) {
                                            edit.putString("promo_psa_message", str3);
                                        } else {
                                            edit.remove("promo_psa_message");
                                        }
                                        str4 = lj7Var2.x2;
                                        if (str4 != null) {
                                            edit.putString("promo_psa_type", str4);
                                        } else {
                                            edit.remove("promo_psa_type");
                                        }
                                        str = "nextPromoInfoCheckTime";
                                        edit.putInt(str, lj7Var2.o2);
                                        edit.commit();
                                        bm.f3(new af7(lj7Var2, tL_help_promoData, (byte) 0));
                                        if (z3) {
                                            lj7Var = lj7Var2;
                                            j = 0;
                                        } else {
                                            lj7Var = lj7Var2;
                                            j = 0;
                                            bm.f3(new ge7((Object) lj7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                                        }
                                        z2 = z3;
                                    } else {
                                        lj7Var2.v2 = 1;
                                        lj7Var2.x2 = tL_help_promoData.psa_type;
                                    }
                                    j3 = j2;
                                    lj7Var2.y2 = io4.o(str8, str2);
                                    lj7Var2.w2 = tL_help_promoData.psa_message;
                                    lj7Var2.o2 = tL_help_promoData.expires;
                                    SharedPreferences.Editor edit2 = lj7.e1().edit();
                                    edit2.putLong("proxy_dialog", lj7Var2.u2);
                                    edit2.putString("proxyDialogAddress", lj7Var2.y2);
                                    edit2.putInt("promo_dialog_type", lj7Var2.v2);
                                    str3 = lj7Var2.w2;
                                    if (str3 != null) {
                                    }
                                    str4 = lj7Var2.x2;
                                    if (str4 != null) {
                                    }
                                    str = "nextPromoInfoCheckTime";
                                    edit2.putInt(str, lj7Var2.o2);
                                    edit2.commit();
                                    bm.f3(new af7(lj7Var2, tL_help_promoData, (byte) 0));
                                    if (z3) {
                                    }
                                    z2 = z3;
                                }
                            }
                        }
                        str2 = str9;
                        lj7Var2.u2 = j2;
                        if (!tL_help_promoData.proxy) {
                        }
                        j3 = j2;
                        lj7Var2.y2 = io4.o(str8, str2);
                        lj7Var2.w2 = tL_help_promoData.psa_message;
                        lj7Var2.o2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit22 = lj7.e1().edit();
                        edit22.putLong("proxy_dialog", lj7Var2.u2);
                        edit22.putString("proxyDialogAddress", lj7Var2.y2);
                        edit22.putInt("promo_dialog_type", lj7Var2.v2);
                        str3 = lj7Var2.w2;
                        if (str3 != null) {
                        }
                        str4 = lj7Var2.x2;
                        if (str4 != null) {
                        }
                        str = "nextPromoInfoCheckTime";
                        edit22.putInt(str, lj7Var2.o2);
                        edit22.commit();
                        bm.f3(new af7(lj7Var2, tL_help_promoData, (byte) 0));
                        if (z3) {
                        }
                        z2 = z3;
                    } else {
                        str = "nextPromoInfoCheckTime";
                        lj7Var = lj7Var2;
                        j = 0;
                        lj7Var.o2 = lj7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z2 = true;
                    }
                    if (z2) {
                        lj7Var.u2 = j;
                        lj7.e1().edit().putLong("proxy_dialog", lj7Var.u2).remove("proxyDialogAddress").putInt(str, lj7Var.o2).commit();
                        lj7Var.q2 = 0;
                        lj7Var.p2 = false;
                        bm.f3(new xg7(lj7Var, (byte) 17));
                        break;
                    }
                }
                break;
            case 7:
                hh0 hh0Var = (hh0) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        bm.f3(new na6(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    lj7.s1(i).Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(hh0Var);
                    break;
                }
                break;
            case 8:
                bm.f3(new ae7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                qsa qsaVar = (qsa) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                bm.f3(new gj0((de[]) obj2, b3));
                int i6 = this.b;
                if (tL_error != null) {
                    bm.f3(new pla((Object) qsaVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 3));
                    break;
                } else {
                    lj7.s1(i6).Z3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                nv0 nv0Var = (nv0) obj;
                if (tL_error != null && xg4.r(tL_error.text) && obj3 != null) {
                    xg4.n(i).u(new Object[]{tL_messages_getAttachedStickers, nv0Var}, obj3);
                    break;
                } else {
                    nv0Var.run(tLObject, tL_error);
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
