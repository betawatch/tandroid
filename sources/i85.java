// default package

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i85 implements iic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ i85(r85 r85Var, byte[] bArr, n85 n85Var, t65 t65Var, boolean z, l65 l65Var) {
        this.d = r85Var;
        this.c = bArr;
        this.e = n85Var;
        this.f = t65Var;
        this.b = z;
        this.g = l65Var;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                r85 r85Var = (r85) this.d;
                byte[] bArr = this.c;
                n85 n85Var = (n85) this.e;
                t65 t65Var = (t65) this.f;
                boolean z = this.b;
                l65 l65Var = (l65) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        n85Var.o = true;
                        if (!z && n85Var.l < 0) {
                            if (!"disconnect".equals(n85Var.e)) {
                                if (!"signData".equals(n85Var.e)) {
                                    if (!"signMessage".equals(n85Var.e)) {
                                        r85Var.B(n85Var, l65Var, t65Var);
                                        break;
                                    } else {
                                        WalletEngine2 walletEngine2 = r85Var.b.b;
                                        if (walletEngine2 != null && r85Var.A(n85Var) && !r85Var.i(n85Var)) {
                                            walletEngine2.signMessage(l65Var, n85Var.f, "ton-connect:" + n85Var.a.id + ":" + n85Var.b, new lv0((Object) r85Var, (Object) n85Var, (Object) l65Var, (Object) t65Var, (byte) 8));
                                            break;
                                        } else {
                                            r85Var.y(n85Var, l65Var, null, 0, "Wallet unavailable or request expired", t65Var);
                                            break;
                                        }
                                    }
                                } else if (r85Var.A(n85Var) && !r85Var.i(n85Var)) {
                                    Utilities.e.c(new cp1(r85Var, l65Var, n85Var, t65Var, (byte) 26));
                                    break;
                                } else {
                                    r85Var.y(n85Var, l65Var, null, 0, "Request expired or wallet changed", t65Var);
                                    break;
                                }
                            } else {
                                r85Var.y(n85Var, l65Var, new JSONObject(), -1, null, t65Var);
                                break;
                            }
                        } else {
                            if (z) {
                                i = ds7.W4;
                                str = "User declined the request";
                            } else {
                                i = n85Var.l;
                                str = n85Var.j;
                            }
                            r85Var.y(n85Var, l65Var, null, i, str, t65Var);
                            break;
                        }
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    n85Var.n = true;
                }
                t65Var.a(r85.z(tL_error, "claimRequest"));
                break;
            default:
                boolean z2 = this.b;
                x6d x6dVar = (x6d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                xn3 xn3Var = (xn3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    b7d.k[x6dVar.b] = true;
                    b7d.z(x6dVar, widgetQueryType, bArr2, iArr, xn3Var);
                    break;
                } else {
                    xn3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                    break;
                }
        }
    }

    public /* synthetic */ i85(boolean z, x6d x6dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, xn3 xn3Var) {
        this.b = z;
        this.d = x6dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = xn3Var;
    }
}
