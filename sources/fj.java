// default package

import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fj implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fj(int i, qi0 qi0Var, e eVar, rcd rcdVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = qi0Var;
        this.e = eVar;
        this.d = rcdVar;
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
                    an.h3(new tk7((Object) sharedPreferences, tLObject, (Object) dfVar, this.b, (Object) eVar, (byte) 2));
                    break;
                }
            case 1:
                an.h3(new og(obj3, obj2, (Object) tL_error, (Object) tLObject, this.b, obj, (byte) 1));
                break;
            case 2:
                an.h3(new og(obj3, (Object) tLObject, this.b, obj2, obj, (Object) tL_error, (byte) 3));
                break;
            case 3:
                an.h3(new tk7(obj3, (Object) tLObject, obj2, this.b, obj, (byte) 11));
                break;
            case 4:
                String str4 = LaunchActivity.I1;
                an.i3(new tk7(obj3, (Object) tLObject, obj, this.b, obj2, (byte) 17), 2L);
                break;
            case 5:
                q57 q57Var = (q57) obj3;
                String str5 = (String) obj2;
                String str6 = (String) obj;
                if (tLObject == null) {
                    an.h3(new e37(q57Var, str6, (byte) 2));
                    break;
                } else {
                    y2c y2cVar = (y2c) tLObject;
                    if (i != -1 && !y2cVar.lang_code.equals(str5)) {
                        q57Var.getMessagesStorage().a.b(new e37(q57Var, str6, (byte) 1));
                        break;
                    } else {
                        q57Var.getMessagesStorage().a.b(new rt6((Object) q57Var, (Object) y2cVar, (Object) str6, (byte) 13));
                        an.h3(new p27(q57Var, (byte) 10));
                        break;
                    }
                }
                break;
            case 6:
                kq7 kq7Var = (kq7) obj3;
                String str7 = (String) obj2;
                String str8 = (String) obj;
                int i2 = kq7Var.u2;
                int i3 = this.b;
                if (i3 == i2) {
                    String str9 = "proxy_dialog";
                    if (tLObject instanceof TLRPC.TL_help_promoDataEmpty) {
                        kq7Var.r2 = ((TLRPC.TL_help_promoDataEmpty) tLObject).expires;
                        an.h3(new sl7(kq7Var, (byte) 14));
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
                        kq7Var.x2 = j3;
                        if (tL_help_promoData.proxy) {
                            kq7Var.y2 = 0;
                        } else if (TextUtils.isEmpty(tL_help_promoData.psa_type)) {
                            kq7Var.y2 = 2;
                        } else {
                            kq7Var.y2 = 1;
                            kq7Var.A2 = tL_help_promoData.psa_type;
                        }
                        kq7Var.B2 = kl4.q(str7, str3);
                        kq7Var.z2 = tL_help_promoData.psa_message;
                        kq7Var.r2 = tL_help_promoData.expires;
                        SharedPreferences.Editor edit = kq7.g1().edit();
                        str = str2;
                        edit.putLong(str, kq7Var.x2);
                        edit.putString("proxyDialogAddress", kq7Var.B2);
                        edit.putInt("promo_dialog_type", kq7Var.y2);
                        String str10 = kq7Var.z2;
                        if (str10 != null) {
                            edit.putString("promo_psa_message", str10);
                        } else {
                            edit.remove("promo_psa_message");
                        }
                        String str11 = kq7Var.A2;
                        if (str11 != null) {
                            edit.putString("promo_psa_type", str11);
                        } else {
                            edit.remove("promo_psa_type");
                        }
                        edit.putInt("nextPromoInfoCheckTime", kq7Var.r2);
                        edit.commit();
                        an.h3(new xd7(kq7Var, tL_help_promoData, (byte) 12));
                        if (z3) {
                            j = j2;
                        } else {
                            j = j2;
                            an.h3(new zk7((Object) kq7Var, j3, (Object) tL_help_promoData, i3, (byte) 9));
                        }
                        z = z3;
                    } else {
                        str = "proxy_dialog";
                        j = 0;
                        kq7Var.r2 = kq7Var.getConnectionsManager().getCurrentTime() + 3600;
                        z = true;
                    }
                    if (z) {
                        kq7Var.x2 = j;
                        kq7.g1().edit().putLong(str, kq7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", kq7Var.r2).commit();
                        kq7Var.t2 = 0;
                        kq7Var.s2 = false;
                        an.h3(new xn7(kq7Var, (byte) 18));
                        break;
                    }
                }
                break;
            case 7:
                qi0 qi0Var = (qi0) obj3;
                e eVar2 = (e) obj;
                rcd rcdVar = (rcd) obj2;
                if (!(tLObject instanceof TLRPC.Updates)) {
                    if (tL_error != null) {
                        an.h3(new wg6(i, tL_error, eVar2, rcdVar));
                        break;
                    }
                } else {
                    kq7.w1(i).f4((TLRPC.Updates) tLObject, false);
                    an.h3(qi0Var);
                    break;
                }
                break;
            case 8:
                an.h3(new tk7((Object) tLObject, obj3, obj2, this.b, obj, (byte) 26));
                break;
            case 9:
                s1b s1bVar = (s1b) obj3;
                a5d a5dVar = (a5d) obj;
                an.h3(new pk0((df[]) obj2, (byte) 9));
                int i6 = this.b;
                if (tL_error != null) {
                    an.h3(new ixa((Object) s1bVar, i6, (Object) tL_error, (Object) a5dVar, (byte) 1));
                    break;
                } else {
                    kq7.w1(i6).f4((TLRPC.Updates) tLObject, false);
                    break;
                }
            default:
                l5d l5dVar = (l5d) obj2;
                vw0 vw0Var = (vw0) obj;
                if (tL_error != null && jl4.r(tL_error.text) && obj3 != null) {
                    jl4.n(i).u(new Object[]{l5dVar, vw0Var}, obj3);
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
