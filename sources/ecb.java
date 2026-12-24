// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ecb implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ meb b;

    public /* synthetic */ ecb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int i;
        TLRPC.Message message;
        TLRPC.Message message2;
        byte b = this.a;
        int i2 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                if (!mebVar.A2()) {
                    if (view.getAlpha() >= 0.99f) {
                        if (mebVar.g3 != null || !mebVar.B2(mebVar.A1())) {
                            mebVar.a2();
                            break;
                        } else {
                            mebVar.f2();
                            break;
                        }
                    } else {
                        mebVar.h1();
                        break;
                    }
                }
                break;
            case 1:
                mebVar.S1();
                break;
            case 2:
                mebVar.N1();
                break;
            case 3:
                TL_stars.TL_starGiftUnique A1 = mebVar.A1();
                if (z98.B(A1)) {
                    if (!mebVar.f1()) {
                        z98.v(mebVar.getContext(), mebVar.a, mebVar.K0, mebVar.j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
                        break;
                    } else if (!z98.p(A1)) {
                        mebVar.W1();
                        break;
                    } else {
                        mebVar.X1();
                        break;
                    }
                } else if (view.getAlpha() < 0.99f) {
                    mebVar.h1();
                    break;
                } else {
                    TL_stars.TL_starGiftUnique A12 = mebVar.A1();
                    if (A12 != null) {
                        if (A12.resell_amount != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                            String a0 = xo6.a0(null, null, 2131749753, mebVar.r1());
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = a0;
                            efVar.X = xo6.M0(2131749754, null);
                            alertDialog$Builder.j(xo6.M0(2131750313, null), new hcb(mebVar, A12, objArr2 == true ? 1 : 0));
                            alertDialog$Builder.g(xo6.M0(2131752532, null), new vga((byte) 8));
                            alertDialog$Builder.o();
                            break;
                        } else {
                            fi7 fi7Var = mebVar.E2;
                            if (fi7Var != null && (message2 = fi7Var.k) != null) {
                                TLRPC.MessageAction messageAction = message2.action;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                    i = ((TLRPC.TL_messageActionStarGiftUnique) messageAction).can_resell_at;
                                    if (i > ConnectionsManager.getInstance(mebVar.a).getCurrentTime()) {
                                        djb.r1(mebVar.getContext(), mebVar.a, null, new icb(mebVar, A12, objArr == true ? 1 : 0), mebVar.K0);
                                        break;
                                    } else {
                                        Context context = mebVar.getContext();
                                        fi7 fi7Var2 = mebVar.E2;
                                        if (fi7Var2 != null && (message = fi7Var2.k) != null) {
                                            TLRPC.MessageAction messageAction2 = message.action;
                                            if (messageAction2 instanceof TLRPC.TL_messageActionStarGiftUnique) {
                                                i2 = ((TLRPC.TL_messageActionStarGiftUnique) messageAction2).can_resell_at;
                                                mebVar.z2(i2 - ConnectionsManager.getInstance(mebVar.a).getCurrentTime(), context, true);
                                                break;
                                            }
                                        }
                                        TL_stars.SavedStarGift savedStarGift = mebVar.C2;
                                        if (savedStarGift != null) {
                                            i2 = savedStarGift.can_resell_at;
                                        }
                                        mebVar.z2(i2 - ConnectionsManager.getInstance(mebVar.a).getCurrentTime(), context, true);
                                    }
                                }
                            }
                            TL_stars.SavedStarGift savedStarGift2 = mebVar.C2;
                            i = savedStarGift2 != null ? savedStarGift2.can_resell_at : 0;
                            if (i > ConnectionsManager.getInstance(mebVar.a).getCurrentTime()) {
                            }
                        }
                    }
                }
                break;
            case 4:
                mebVar.Q1();
                break;
            case 5:
                mebVar.d2();
                break;
            case 6:
                mebVar.d2();
                break;
            case 7:
                mebVar.onBackPressed();
                break;
            default:
                mebVar.T1(false);
                break;
        }
    }
}
