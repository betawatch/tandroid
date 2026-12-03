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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class sh implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sh(int i, ax1 ax1Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = ax1Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x011f, code lost:
    
        if (r2.restricted == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015d, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0156, code lost:
    
        if (r2.restricted == false) goto L63;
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
        byte b = this.a;
        int i = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                pd pdVar = (pd) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    ol.d3(new bd(pdVar, (byte) 2));
                    break;
                } else {
                    ol.d3(new nb7((Object) sharedPreferences, tLObject, (Object) pdVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                ol.d3(new af(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                ol.d3(new af((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                ol.d3(new nb7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.C1;
                ol.e3(new nb7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                gw6 gw6Var = (gw6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    ol.d3(new wt6(gw6Var, str6, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str5)) {
                        gw6Var.getMessagesStorage().a.c(new wt6(gw6Var, str6, (byte) 1));
                        break;
                    } else {
                        gw6Var.getMessagesStorage().a.c(new il6((Object) gw6Var, (Object) tL_emojiKeywordsDifference, (Object) str6, (byte) 7));
                        ol.d3(new ft6(gw6Var, (byte) 10));
                        break;
                    }
                }
            case 6:
                yg7 yg7Var = (yg7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = yg7Var.p2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxy_dialog";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        yg7Var.m2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        ol.d3(new nc7(yg7Var, (byte) 20));
                        z = true;
                        str = "proxy_dialog";
                        j = 0;
                    } else if (tLObject instanceof TLRPC.TL_help_promoData) {
                        TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) tLObject;
                        TLRPC.Peer peer = tL_help_promoData.peer;
                        if (peer == null) {
                            str2 = "proxy_dialog";
                            z = false;
                            str3 = str8;
                            j3 = 0;
                            j2 = 0;
                        } else {
                            j2 = 0;
                            j3 = peer.user_id;
                            if (j3 != 0) {
                                str2 = "proxy_dialog";
                                z = false;
                                str3 = str8;
                            } else {
                                long j4 = peer.chat_id;
                                if (j4 != 0) {
                                    j3 = -j4;
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= tL_help_promoData.chats.size()) {
                                            str2 = str9;
                                            str3 = str8;
                                            break;
                                        } else {
                                            TLRPC.Chat chat = tL_help_promoData.chats.get(i4);
                                            str3 = str8;
                                            str2 = str9;
                                            if (chat.id != tL_help_promoData.peer.chat_id) {
                                                i4++;
                                                str9 = str2;
                                                str8 = str3;
                                            } else if (!chat.kicked) {
                                                break;
                                            }
                                        }
                                    }
                                    z = true;
                                } else {
                                    str2 = "proxy_dialog";
                                    str3 = str8;
                                    j3 = -peer.channel_id;
                                    int i5 = 0;
                                    while (true) {
                                        if (i5 >= tL_help_promoData.chats.size()) {
                                            break;
                                        } else {
                                            TLRPC.Chat chat2 = tL_help_promoData.chats.get(i5);
                                            if (chat2.id != tL_help_promoData.peer.channel_id) {
                                                i5++;
                                            } else if (!chat2.kicked) {
                                                break;
                                            }
                                        }
                                    }
                                    z = true;
                                }
                            }
                        }
                        yg7Var.s2 = j3;
                        if (tL_help_promoData.proxy) {
                            yg7Var.t2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            yg7Var.t2 = 2;
                        } else {
                            yg7Var.t2 = 1;
                            yg7Var.v2 = tL_help_promoData.psa_type;
                        }
                        yg7Var.w2 = ig4.o(str7, str3);
                        yg7Var.u2 = tL_help_promoData.psa_message;
                        yg7Var.m2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = yg7.e1().edit();
                        str = str2;
                        edit.putLong(str, yg7Var.s2);
                        edit.putString("proxyDialogAddress", yg7Var.w2);
                        edit.putInt("promo_dialog_type", yg7Var.t2);
                        String str10 = yg7Var.u2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = yg7Var.v2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", yg7Var.m2);
                        edit.commit();
                        ol.d3(new vc7(yg7Var, tL_help_promoData, (byte) 2));
                        if (z) {
                            j = j2;
                        } else {
                            j = j2;
                            ol.d3(new tb7((Object) yg7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        yg7Var.m2 = yg7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        yg7Var.s2 = j;
                        yg7.e1().edit().putLong(str, yg7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", yg7Var.m2).commit();
                        yg7Var.o2 = 0;
                        yg7Var.n2 = false;
                        ol.d3(new se7(yg7Var, (byte) 16));
                        break;
                    }
                }
                break;
            case 7:
                ax1 ax1Var = (ax1) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        ol.d3(new u76(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    yg7.s1(i).X3((TLRPC.Updates) tLObject, false);
                    ol.d3(ax1Var);
                    break;
                }
                break;
            case 8:
                ol.d3(new nb7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                toa toaVar = (toa) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                ol.d3(new ui0((pd[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    ol.d3(new ska((Object) toaVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 0));
                    break;
                } else {
                    yg7.s1(i6).X3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                cv0 cv0Var = (cv0) obj;
                if (tL_error != null && pf4.r(tL_error.text) && obj3 != null) {
                    pf4.n(i).u(new Object[]{tL_messages_getAttachedStickers, cv0Var}, obj3);
                    break;
                } else {
                    cv0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ sh(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ sh(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ sh(LaunchActivity launchActivity, Uri uri, int i, pd pdVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = pdVar;
    }
}
