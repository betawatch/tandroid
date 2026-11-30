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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ lh(int i, bw1 bw1Var, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = bw1Var;
        this.e = eVar;
        this.d = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0120, code lost:
    
        if (r2.restricted == false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015e, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0157, code lost:
    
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
                id idVar = (id) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    hl.d3(new uc(idVar, (byte) 2));
                    break;
                } else {
                    hl.d3(new u97((Object) sharedPreferences, tLObject, (Object) idVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                hl.d3(new te(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                hl.d3(new te((KeyEvent.Callback) obj3, (Object) tLObject, this.b, obj2, obj, (TLObject) tL_error, (byte) 3));
                break;
            case 3:
                hl.d3(new u97(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.C1;
                hl.e3(new u97(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                qu6 qu6Var = (qu6) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    hl.d3(new gs6(qu6Var, str6, (byte) 2));
                    break;
                } else {
                    TLRPC.TL_emojiKeywordsDifference tL_emojiKeywordsDifference = (TLRPC.TL_emojiKeywordsDifference) tLObject;
                    if (i != -1 && !tL_emojiKeywordsDifference.lang_code.equals(str5)) {
                        qu6Var.getMessagesStorage().a.c(new gs6(qu6Var, str6, (byte) 1));
                        break;
                    } else {
                        qu6Var.getMessagesStorage().a.c(new ij6(qu6Var, tL_emojiKeywordsDifference, str6, (byte) 8));
                        hl.d3(new pr6(qu6Var, (byte) 10));
                        break;
                    }
                }
            case 6:
                ef7 ef7Var = (ef7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = ef7Var.p2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxy_dialog";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        ef7Var.m2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        hl.d3(new ua7(ef7Var, (byte) 20));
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
                        ef7Var.s2 = j3;
                        if (tL_help_promoData.proxy) {
                            ef7Var.t2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            ef7Var.t2 = 2;
                        } else {
                            ef7Var.t2 = 1;
                            ef7Var.v2 = tL_help_promoData.psa_type;
                        }
                        ef7Var.w2 = se4.p(str7, str3);
                        ef7Var.u2 = tL_help_promoData.psa_message;
                        ef7Var.m2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = ef7.e1().edit();
                        str = str2;
                        edit.putLong(str, ef7Var.s2);
                        edit.putString("proxyDialogAddress", ef7Var.w2);
                        edit.putInt("promo_dialog_type", ef7Var.t2);
                        String str10 = ef7Var.u2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = ef7Var.v2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", ef7Var.m2);
                        edit.commit();
                        hl.d3(new ya7(ef7Var, tL_help_promoData, (byte) 3));
                        if (z) {
                            j = j2;
                        } else {
                            j = j2;
                            hl.d3(new aa7((Object) ef7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        ef7Var.m2 = ef7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        ef7Var.s2 = j;
                        ef7.e1().edit().putLong(str, ef7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", ef7Var.m2).commit();
                        ef7Var.o2 = 0;
                        ef7Var.n2 = false;
                        hl.d3(new zc7(ef7Var, (byte) 16));
                        break;
                    }
                }
                break;
            case 7:
                bw1 bw1Var = (bw1) obj3;
                e eVar2 = (e) obj;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        hl.d3(new d66(i, tL_error, eVar2, tL_payments_assignPlayMarketTransaction));
                        break;
                    }
                } else {
                    ef7.s1(i).Y3((TLRPC.Updates) tLObject, false);
                    hl.d3(bw1Var);
                    break;
                }
                break;
            case 8:
                hl.d3(new u97((Object) tLObject, obj3, obj2, this.b, obj, (byte) 25));
                break;
            case 9:
                yma ymaVar = (yma) obj3;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) obj;
                hl.d3(new xh0((id[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    hl.d3(new d66((Object) ymaVar, i6, (Object) tL_error, (Object) tL_messages_editMessage, (byte) 29));
                    break;
                } else {
                    ef7.s1(i6).Y3((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) obj2;
                eu0 eu0Var = (eu0) obj;
                if (tL_error != null && zd4.r(tL_error.text) && obj3 != null) {
                    zd4.n(i).u(new Object[]{tL_messages_getAttachedStickers, eu0Var}, obj3);
                    break;
                } else {
                    eu0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ lh(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ lh(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ lh(LaunchActivity launchActivity, Uri uri, int i, id idVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = idVar;
    }
}
