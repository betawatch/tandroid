// default package

import android.os.Bundle;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0b implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ h3b b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ TLRPC.TL_error f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ m0b(h3b h3bVar, de deVar, TLObject tLObject, long j, long j2, long j3, TLRPC.TL_error tL_error) {
        this.b = h3bVar;
        this.n = deVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.h = j3;
        this.f = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                h3b h3bVar = this.b;
                de deVar = (de) this.n;
                TLObject tLObject = this.c;
                long j = this.d;
                long j2 = this.e;
                long j3 = this.h;
                TLRPC.TL_error tL_error = this.f;
                h3bVar.getClass();
                deVar.b(400L);
                e S = LaunchActivity.S();
                if (S != null) {
                    if (!(tLObject instanceof TLRPC.TL_boolTrue)) {
                        if (tL_error == null) {
                            h3bVar.j().t(kh6.M0(2131743467, null), null).k(false);
                            break;
                        } else {
                            h3bVar.j().t(m41.W(tL_error.text), null).k(false);
                            break;
                        }
                    } else {
                        h3bVar.dismiss();
                        s5b.v(h3bVar.a, false).M(j);
                        if (j < 0) {
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", -j);
                            bundle.putBoolean("start_from_monetization", true);
                            hab habVar = new hab(bundle);
                            tu0.g(h3bVar.a).h(j, true);
                            tu0.g(h3bVar.a).l(j);
                            habVar.whenFullyVisible(new zya(habVar, j3, (byte) 2));
                            S.presentFragment(habVar);
                            break;
                        } else {
                            TLRPC.UserFull Y1 = xi7.s1(h3bVar.a).Y1(j2);
                            if (Y1 != null) {
                                int max = Math.max(0, Y1.stargifts_count - 1);
                                Y1.stargifts_count = max;
                                if (max <= 0) {
                                    Y1.flags2 &= -257;
                                }
                            }
                            s5b.v(h3bVar.a, false).L();
                            s5b.v(h3bVar.a, false).Q(true);
                            if (!(S instanceof y7b)) {
                                y7b y7bVar = new y7b();
                                y7bVar.whenFullyVisible(new zya(y7bVar, j3, (byte) 1));
                                S.presentFragment(y7bVar);
                                break;
                            } else {
                                m41.b0(S).I(R.raw.stars_topup, kh6.M0(2131750173, null), kh6.H(',', "Gift2Converted", (int) j3)).k(true);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                h3b h3bVar2 = this.b;
                TLObject tLObject2 = this.c;
                long j4 = this.d;
                long j5 = this.e;
                glc glcVar = (glc) this.n;
                TLRPC.TL_error tL_error2 = this.f;
                long j6 = this.h;
                if (!(tLObject2 instanceof TLRPC.TL_payments_paymentResult)) {
                    if (tL_error2 != null && "BALANCE_TOO_LOW".equals(tL_error2.text)) {
                        if (!xi7.s1(h3bVar2.a).j5()) {
                            h3bVar2.b2.setLoading(false);
                            s5b.d0(h3bVar2.getContext(), h3bVar2.H0);
                            break;
                        } else {
                            s5b v = s5b.v(h3bVar2.a, false);
                            v40 v40Var = new v40(h3bVar2, j6, j4, glcVar, (byte) 15);
                            v.e = false;
                            v.n(v40Var, false, true);
                            v.e = true;
                            break;
                        }
                    } else {
                        glcVar.a(tL_error2);
                        h3bVar2.j().g0(tL_error2, false);
                        break;
                    }
                } else {
                    TLRPC.TL_payments_paymentResult tL_payments_paymentResult = (TLRPC.TL_payments_paymentResult) tLObject2;
                    xi7.s1(h3bVar2.a).k4(tL_payments_paymentResult.updates.users, false);
                    xi7.s1(h3bVar2.a).d4(tL_payments_paymentResult.updates.chats, false);
                    s5b.v(h3bVar2.a, false).Q(false);
                    s5b.v(h3bVar2.a, false).M(j4);
                    s5b.v(h3bVar2.a, false).M(j5);
                    s5b.v(h3bVar2.a, false).L();
                    glcVar.a(null);
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        if (j4 < 0 || j5 < 0) {
                            e41 I = m41.b0(S2).I(R.raw.forward, kh6.M0(2131749837, null), bm.V2(kh6.a0(null, null, 2131749838, h3bVar2.n1(), gi3.s(j4))));
                            I.u = true;
                            I.j();
                        } else {
                            kw1 ga = kw1.ga(j4);
                            ga.whenFullyVisible(new w0b(h3bVar2, ga, j4, (byte) 1));
                            S2.presentFragment(ga);
                        }
                    }
                    Utilities.d.b(new b1b(h3bVar2, tL_payments_paymentResult, b));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m0b(h3b h3bVar, TLObject tLObject, long j, long j2, glc glcVar, TLRPC.TL_error tL_error, long j3) {
        this.b = h3bVar;
        this.c = tLObject;
        this.d = j;
        this.e = j2;
        this.n = glcVar;
        this.f = tL_error;
        this.h = j3;
    }
}
