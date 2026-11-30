// default package

import java.util.Arrays;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r65 implements ggc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ r65(a75 a75Var, byte[] bArr, w65 w65Var, c55 c55Var, boolean z, u45 u45Var) {
        this.d = a75Var;
        this.c = bArr;
        this.e = w65Var;
        this.f = c55Var;
        this.b = z;
        this.g = u45Var;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        int i;
        String str;
        String str2;
        switch (this.a) {
            case 0:
                a75 a75Var = (a75) this.d;
                byte[] bArr = this.c;
                w65 w65Var = (w65) this.e;
                c55 c55Var = (c55) this.f;
                boolean z = this.b;
                u45 u45Var = (u45) this.g;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (bArr != null) {
                    Arrays.fill(bArr, (byte) 0);
                }
                if (tL_error == null) {
                    if (bool instanceof TLRPC.TL_boolTrue) {
                        w65Var.o = true;
                        if (!z && w65Var.l < 0) {
                            if (!"disconnect".equals(w65Var.e)) {
                                if (!"signData".equals(w65Var.e)) {
                                    if (!"signMessage".equals(w65Var.e)) {
                                        a75Var.B(w65Var, u45Var, c55Var);
                                        break;
                                    } else {
                                        WalletEngine2 walletEngine2 = a75Var.b.b;
                                        if (walletEngine2 != null && a75Var.A(w65Var) && !a75Var.i(w65Var)) {
                                            walletEngine2.signMessage(u45Var, w65Var.f, "ton-connect:" + w65Var.a.id + ":" + w65Var.b, new nu0((Object) a75Var, (Object) w65Var, (Object) u45Var, (Object) c55Var, (byte) 8));
                                            break;
                                        } else {
                                            a75Var.y(w65Var, u45Var, null, 0, "Wallet unavailable or request expired", c55Var);
                                            break;
                                        }
                                    }
                                } else if (a75Var.A(w65Var) && !a75Var.i(w65Var)) {
                                    Utilities.e.c(new co1(a75Var, u45Var, w65Var, c55Var, (byte) 26));
                                    break;
                                } else {
                                    a75Var.y(w65Var, u45Var, null, 0, "Request expired or wallet changed", c55Var);
                                    break;
                                }
                            } else {
                                a75Var.y(w65Var, u45Var, new JSONObject(), -1, null, c55Var);
                                break;
                            }
                        } else {
                            if (z) {
                                i = lq7.W4;
                                str = "User declined the request";
                            } else {
                                i = w65Var.l;
                                str = w65Var.j;
                            }
                            a75Var.y(w65Var, u45Var, null, i, str, c55Var);
                            break;
                        }
                    }
                } else if ("TONCONNECT_REQUEST_ALREADY_CLAIMED".equals(tL_error.text) || "TONCONNECT_REQUEST_EXPIRED".equals(tL_error.text) || "TONCONNECT_REQUEST_NOT_FOUND".equals(tL_error.text)) {
                    w65Var.n = true;
                }
                c55Var.a(a75.z(tL_error, "claimRequest"));
                break;
            default:
                boolean z2 = this.b;
                w4d w4dVar = (w4d) this.d;
                TLRPC.WidgetQueryType widgetQueryType = (TLRPC.WidgetQueryType) this.e;
                byte[] bArr2 = this.c;
                int[] iArr = (int[]) this.f;
                mm3 mm3Var = (mm3) this.g;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (!z2 && tL_error2 != null && (str2 = tL_error2.text) != null && (str2.startsWith("INPUT_METHOD_INVALID") || tL_error2.text.startsWith("INPUT_CONSTRUCTOR_INVALID"))) {
                    z4d.k[w4dVar.b] = true;
                    z4d.z(w4dVar, widgetQueryType, bArr2, iArr, mm3Var);
                    break;
                } else {
                    mm3Var.a(tL_messages_botWidgetQueryAnswer, tL_error2);
                    break;
                }
        }
    }

    public /* synthetic */ r65(boolean z, w4d w4dVar, TLRPC.WidgetQueryType widgetQueryType, byte[] bArr, int[] iArr, mm3 mm3Var) {
        this.b = z;
        this.d = w4dVar;
        this.e = widgetQueryType;
        this.c = bArr;
        this.f = iArr;
        this.g = mm3Var;
    }
}
