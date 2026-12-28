// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bm6 b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ yod d;

    public /* synthetic */ sl6(bm6 bm6Var, Bundle bundle, yod yodVar, byte b) {
        this.a = b;
        this.b = bm6Var;
        this.c = bundle;
        this.d = yodVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final byte b = 0;
                final bm6 bm6Var = this.b;
                final Bundle bundle = this.c;
                final yod yodVar = this.d;
                nm.h3(new Runnable() { // from class: wl6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b2 = b;
                        yod yodVar2 = yodVar;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        bm6 bm6Var2 = bm6Var;
                        switch (b2) {
                            case 0:
                                po6 po6Var = bm6Var2.d0;
                                if (po6Var.getParentActivity() != null) {
                                    bm6Var2.c0 = false;
                                    if (!(tLObject2 instanceof e6d)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) po6Var).currentAccount;
                                                    qk.c0(i, tL_error2, po6Var, yodVar2, new Object[0]);
                                                    break;
                                                } else {
                                                    po6Var.a2(0, true, null, true);
                                                    po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bm6Var2.getContext());
                                                String M0 = ki6.M0(2131748368, null);
                                                ze zeVar = alertDialog$Builder.a;
                                                zeVar.V = M0;
                                                zeVar.X = nm.X2(ki6.a0(null, null, 2131748369, ki6.a(sf8.g().f("+" + bm6Var2.P))));
                                                h50.v(null, 2131747396, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        po6Var.F1(bundle2, (e6d) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                po6 po6Var2 = bm6Var2.d0;
                                if (!(tLObject2 instanceof e6d)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) po6Var2).currentAccount;
                                            qk.c0(i2, tL_error2, po6Var2, yodVar2, new Object[0]);
                                            break;
                                        } else {
                                            po6Var2.a2(0, true, null, true);
                                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    e6d e6dVar = (e6d) tLObject2;
                                    s5d s5dVar = e6dVar.type;
                                    if (s5dVar instanceof v5d) {
                                        s5dVar.email_pattern = bm6Var2.H.getString("emailPattern");
                                        bm6Var2.y = true;
                                    }
                                    po6Var2.F1(bundle2, e6dVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
            default:
                final byte b2 = 1;
                final bm6 bm6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final yod yodVar2 = this.d;
                nm.h3(new Runnable() { // from class: wl6
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b22 = b2;
                        yod yodVar22 = yodVar2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        bm6 bm6Var22 = bm6Var2;
                        switch (b22) {
                            case 0:
                                po6 po6Var = bm6Var22.d0;
                                if (po6Var.getParentActivity() != null) {
                                    bm6Var22.c0 = false;
                                    if (!(tLObject2 instanceof e6d)) {
                                        if (tL_error2 != null && (str = tL_error2.text) != null) {
                                            if (!str.contains("TASK_ALREADY_EXISTS")) {
                                                if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                                    i = ((e) po6Var).currentAccount;
                                                    qk.c0(i, tL_error2, po6Var, yodVar22, new Object[0]);
                                                    break;
                                                } else {
                                                    po6Var.a2(0, true, null, true);
                                                    po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                                                    break;
                                                }
                                            } else {
                                                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bm6Var22.getContext());
                                                String M0 = ki6.M0(2131748368, null);
                                                ze zeVar = alertDialog$Builder.a;
                                                zeVar.V = M0;
                                                zeVar.X = nm.X2(ki6.a0(null, null, 2131748369, ki6.a(sf8.g().f("+" + bm6Var22.P))));
                                                h50.v(null, 2131747396, alertDialog$Builder, null);
                                                break;
                                            }
                                        }
                                    } else {
                                        po6Var.F1(bundle22, (e6d) tLObject2, true);
                                        break;
                                    }
                                }
                                break;
                            default:
                                po6 po6Var2 = bm6Var22.d0;
                                if (!(tLObject2 instanceof e6d)) {
                                    if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                        if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                            i2 = ((e) po6Var2).currentAccount;
                                            qk.c0(i2, tL_error2, po6Var2, yodVar22, new Object[0]);
                                            break;
                                        } else {
                                            po6Var2.a2(0, true, null, true);
                                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, "CodeExpired"));
                                            break;
                                        }
                                    }
                                } else {
                                    e6d e6dVar = (e6d) tLObject2;
                                    s5d s5dVar = e6dVar.type;
                                    if (s5dVar instanceof v5d) {
                                        s5dVar.email_pattern = bm6Var22.H.getString("emailPattern");
                                        bm6Var22.y = true;
                                    }
                                    po6Var2.F1(bundle22, e6dVar, true);
                                    break;
                                }
                                break;
                        }
                    }
                });
                break;
        }
    }
}
