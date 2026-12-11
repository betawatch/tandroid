// default package

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ca5 implements qkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ca5(la5 la5Var, byte[] bArr, ha5 ha5Var, t75 t75Var, boolean z, g85 g85Var) {
        this.d = la5Var;
        this.c = bArr;
        this.e = ha5Var;
        this.f = t75Var;
        this.b = z;
        this.g = g85Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                la5 la5Var = (la5) this.d;
                byte[] bArr = this.c;
                ha5 ha5Var = (ha5) this.e;
                t75 t75Var = (t75) this.f;
                boolean z = this.b;
                g85 g85Var = (g85) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        ha5Var.o = true;
                        if (!z && ha5Var.l < 0) {
                            if (!"disconnect".equals(ha5Var.e)) {
                                if (!"signData".equals(ha5Var.e)) {
                                    if (!"signMessage".equals(ha5Var.e)) {
                                        la5Var.B(ha5Var, g85Var, t75Var);
                                        break;
                                    } else {
                                        WalletEngine2 walletEngine2 = la5Var.b.b;
                                        if (walletEngine2 != null && la5Var.A(ha5Var) && !la5Var.i(ha5Var)) {
                                            walletEngine2.signMessage(g85Var, ha5Var.f, "ton-connect:" + ha5Var.a.id + ":" + ha5Var.b, new wv0((Object) la5Var, (Object) ha5Var, (Object) g85Var, (Object) t75Var, (byte) 8));
                                            break;
                                        } else {
                                            la5Var.y(ha5Var, g85Var, null, 0, "Wallet unavailable or request expired", t75Var);
                                            break;
                                        }
                                    }
                                } else if (la5Var.A(ha5Var) && !la5Var.i(ha5Var)) {
                                    Utilities.e.b(new lp1(la5Var, g85Var, ha5Var, t75Var, (byte) 26));
                                    break;
                                } else {
                                    la5Var.y(ha5Var, g85Var, null, 0, "Request expired or wallet changed", t75Var);
                                    break;
                                }
                            } else {
                                la5Var.y(ha5Var, g85Var, new JSONObject(), -1, null, t75Var);
                                break;
                            }
                        } else {
                            if (z) {
                                i = ru7.W4;
                                str = "User declined the request";
                            } else {
                                i = ha5Var.l;
                                str = ha5Var.j;
                            }
                            la5Var.y(ha5Var, g85Var, null, i, str, t75Var);
                            break;
                        }
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    ha5Var.n = true;
                }
                t75Var.a(la5.z(tL_error, "claimRequest"));
                break;
            default:
                boolean z2 = this.b;
                g9d g9dVar = (g9d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                fo3 fo3Var = (fo3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    j9d.k[g9dVar.b] = true;
                    j9d.z(g9dVar, widgetQueryType, bArr2, iArr, fo3Var);
                    break;
                } else {
                    fo3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                    break;
                }
        }
    }

    public /* synthetic */ ca5(boolean z, g9d g9dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, fo3 fo3Var) {
        this.b = z;
        this.d = g9dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = fo3Var;
    }
}
