// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fj(int i, qi0 qi0Var, e eVar, hbd hbdVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = qi0Var;
        this.e = eVar;
        this.d = hbdVar;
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
                df dfVar = (df) obj2;
                e eVar = (e) obj;
                if (tL_error != null) {
                    an.h3(new ge(dfVar, (byte) 3));
                    break;
                } else {
                    an.h3(new ek7((Object) sharedPreferences, tLObject, (Object) dfVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                an.h3(new og(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                an.h3(new og(obj3, (Object) tLObject, this.b, obj2, obj, (Object) tL_error, (byte) 3));
                break;
            case 3:
                an.h3(new ek7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.I1;
                an.i3(new ek7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                c57 c57Var = (c57) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    an.h3(new q27(c57Var, str6, (byte) 2));
                    break;
                } else {
                    r1c r1cVar = (r1c) tLObject;
                    if (i != -1 && !r1cVar.lang_code.equals(str5)) {
                        c57Var.getMessagesStorage().a.b(new q27(c57Var, str6, (byte) 1));
                        break;
                    } else {
                        c57Var.getMessagesStorage().a.b(new pt6((Object) c57Var, (Object) r1cVar, (Object) str6, (byte) 13));
                        an.h3(new b27(c57Var, (byte) 10));
                        break;
                    }
                }
                break;
            case 6:
                wp7 wp7Var = (wp7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = wp7Var.u2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxy_dialog";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        wp7Var.r2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        an.h3(new dl7(wp7Var, (byte) 14));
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
                        wp7Var.x2 = j3;
                        if (tL_help_promoData.proxy) {
                            wp7Var.y2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            wp7Var.y2 = 2;
                        } else {
                            wp7Var.y2 = 1;
                            wp7Var.A2 = tL_help_promoData.psa_type;
                        }
                        wp7Var.B2 = jl4.q(str7, str3);
                        wp7Var.z2 = tL_help_promoData.psa_message;
                        wp7Var.r2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = wp7.g1().edit();
                        str = str2;
                        edit.putLong(str, wp7Var.x2);
                        edit.putString("proxyDialogAddress", wp7Var.B2);
                        edit.putInt("promo_dialog_type", wp7Var.y2);
                        String str10 = wp7Var.z2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = wp7Var.A2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", wp7Var.r2);
                        edit.commit();
                        an.h3(new md7(wp7Var, tL_help_promoData, (byte) 11));
                        if (z3) {
                            j = j2;
                        } else {
                            j = j2;
                            an.h3(new kk7((Object) wp7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                        z = z3;
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        wp7Var.r2 = wp7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        wp7Var.x2 = j;
                        wp7.g1().edit().putLong(str, wp7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", wp7Var.r2).commit();
                        wp7Var.t2 = 0;
                        wp7Var.s2 = false;
                        an.h3(new in7(wp7Var, (byte) 18));
                        break;
                    }
                }
                break;
            case 7:
                qi0 qi0Var = (qi0) obj3;
                e eVar2 = (e) obj;
                hbd hbdVar = (hbd) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        an.h3(new ug6(i, tL_error, eVar2, hbdVar));
                        break;
                    }
                } else {
                    wp7.w1(i).f4((TLRPC.Updates) tLObject, false);
                    an.h3(qi0Var);
                    break;
                }
                break;
            case 8:
                an.h3(new ek7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                t0b t0bVar = (t0b) obj3;
                s3d s3dVar = (s3d) obj;
                an.h3(new pk0((df[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    an.h3(new iwa((Object) t0bVar, i6, (Object) tL_error, (Object) s3dVar, (byte) 1));
                    break;
                } else {
                    wp7.w1(i6).f4((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                d4d d4dVar = (d4d) obj2;
                vw0 vw0Var = (vw0) obj;
                if (tL_error != null && il4.r(tL_error.text) && obj3 != null) {
                    il4.n(i).u(new Object[]{d4dVar, vw0Var}, obj3);
                    break;
                } else {
                    vw0Var.run(tLObject, tL_error);
                    break;
                }
        }
    }

    public /* synthetic */ fj(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ fj(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ fj(LaunchActivity launchActivity, Uri uri, int i, df dfVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = dfVar;
    }
}
