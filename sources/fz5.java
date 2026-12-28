// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fz5 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fz5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x04f7  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0514  */
    @Override // c6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        long j;
        boolean z;
        boolean z2;
        xzb xzbVar;
        boolean z3;
        boolean z4;
        pc6 pc6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        byte b = this.a;
        byte b2 = 2;
        int i2 = 0;
        boolean z6 = false;
        boolean z7 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((kz5) obj2).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((LanguageSelectActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 2:
                final sc6 sc6Var = (sc6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = sc6Var.b;
                        ArrayList arrayList = sc6Var.U;
                        ArrayList arrayList2 = sc6Var.S;
                        if (!sc6Var.Y) {
                            int selectedIndex = sc6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                nm.E3(sc6Var.x);
                                Vibrator vibrator = (Vibrator) sc6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                xfe xfeVar = sc6Var.n;
                                if (xfeVar != null && xfeVar.e.h) {
                                    try {
                                        j = Long.parseLong(sc6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        tg4.g(e, true);
                                    }
                                    z = sc6Var.a;
                                    if (z) {
                                        ze zeVar = sc6Var.X;
                                        if (zeVar != null) {
                                            zeVar.dismiss();
                                        }
                                        sc6Var.Y = true;
                                        ze zeVar2 = new ze(3, null, sc6Var.getParentActivity());
                                        sc6Var.X = zeVar2;
                                        zeVar2.r(500L);
                                        exd exdVar = new exd();
                                        exdVar.peer = sc6Var.getMessagesController().n1(-j2);
                                        exdVar.legacy_revoke_permanent = false;
                                        int selectedIndex2 = sc6Var.d.getSelectedIndex();
                                        exdVar.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            exdVar.expire_date = sc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            exdVar.expire_date = 0;
                                        }
                                        int selectedIndex3 = sc6Var.c.getSelectedIndex();
                                        exdVar.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            exdVar.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            exdVar.usage_limit = 0;
                                        }
                                        pc6 pc6Var2 = sc6Var.f;
                                        boolean z8 = pc6Var2 != null && pc6Var2.e.h;
                                        exdVar.request_needed = z8;
                                        if (z8) {
                                            exdVar.usage_limit = 0;
                                        }
                                        String obj3 = sc6Var.O.getText().toString();
                                        if (!TextUtils.isEmpty(obj3)) {
                                            exdVar.title = obj3;
                                        }
                                        if (j > 0) {
                                            exdVar.flags |= 32;
                                            rqc rqcVar = new rqc();
                                            exdVar.subscription_pricing = rqcVar;
                                            rqcVar.period = sc6Var.getConnectionsManager().isTestBackend() ? yv7.W4 : 2592000;
                                            exdVar.subscription_pricing.amount = j;
                                        }
                                        ConnectionsManager connectionsManager = sc6Var.getConnectionsManager();
                                        final boolean z9 = z6 ? 1 : 0;
                                        connectionsManager.sendRequest(exdVar, new RequestDelegate() { // from class: jc6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = z9;
                                                final sc6 sc6Var2 = sc6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        nm.h3(new Runnable() { // from class: kc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                sc6 sc6Var3 = sc6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        sc6Var3.Y = false;
                                                                        ze zeVar3 = sc6Var3.X;
                                                                        if (zeVar3 != null) {
                                                                            zeVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            qk.r0(sc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            rc6 rc6Var = sc6Var3.W;
                                                                            if (rc6Var != null) {
                                                                                rc6Var.h1(tLObject2);
                                                                            }
                                                                            sc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        sc6Var3.Y = false;
                                                                        ze zeVar4 = sc6Var3.X;
                                                                        if (zeVar4 != null) {
                                                                            zeVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            qk.r0(sc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof rbd) {
                                                                                sc6Var3.e = ((rbd) tLObject2).invite;
                                                                            }
                                                                            rc6 rc6Var2 = sc6Var3.W;
                                                                            if (rc6Var2 != null) {
                                                                                rc6Var2.n0(sc6Var3.e, tLObject2);
                                                                            }
                                                                            sc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        nm.h3(new Runnable() { // from class: kc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                sc6 sc6Var3 = sc6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        sc6Var3.Y = false;
                                                                        ze zeVar3 = sc6Var3.X;
                                                                        if (zeVar3 != null) {
                                                                            zeVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            qk.r0(sc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            rc6 rc6Var = sc6Var3.W;
                                                                            if (rc6Var != null) {
                                                                                rc6Var.h1(tLObject2);
                                                                            }
                                                                            sc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        sc6Var3.Y = false;
                                                                        ze zeVar4 = sc6Var3.X;
                                                                        if (zeVar4 != null) {
                                                                            zeVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            qk.r0(sc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof rbd) {
                                                                                sc6Var3.e = ((rbd) tLObject2).invite;
                                                                            }
                                                                            rc6 rc6Var2 = sc6Var3.W;
                                                                            if (rc6Var2 != null) {
                                                                                rc6Var2.n0(sc6Var3.e, tLObject2);
                                                                            }
                                                                            sc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    } else if (z) {
                                        ze zeVar3 = sc6Var.X;
                                        if (zeVar3 != null) {
                                            zeVar3.dismiss();
                                        }
                                        zwd zwdVar = new zwd();
                                        zwdVar.link = sc6Var.e.link;
                                        zwdVar.revoked = false;
                                        zwdVar.peer = sc6Var.getMessagesController().n1(-j2);
                                        int selectedIndex4 = sc6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i3 = sc6Var.Z;
                                        if (selectedIndex4 < size) {
                                            if (i3 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                zwdVar.flags |= 1;
                                                zwdVar.expire_date = sc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i3 != 0) {
                                                zwdVar.flags |= 1;
                                                zwdVar.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = sc6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            xzbVar = sc6Var.e;
                                            z3 = z2;
                                            if (xzbVar.usage_limit != intValue) {
                                                zwdVar.flags |= 2;
                                                zwdVar.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = xzbVar.request_needed;
                                            pc6Var = sc6Var.f;
                                            if (z4 != (pc6Var == null && pc6Var.e.h)) {
                                                int i4 = zwdVar.flags;
                                                zwdVar.flags = i4 | 8;
                                                boolean z10 = pc6Var != null && pc6Var.e.h;
                                                zwdVar.request_needed = z10;
                                                if (z10) {
                                                    zwdVar.flags = i4 | 10;
                                                    zwdVar.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = sc6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(sc6Var.e.title, obj)) {
                                                zwdVar.title = obj;
                                                zwdVar.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                sc6Var.Y = true;
                                                ze zeVar4 = new ze(3, null, sc6Var.getParentActivity());
                                                sc6Var.X = zeVar4;
                                                zeVar4.r(500L);
                                                ConnectionsManager connectionsManager2 = sc6Var.getConnectionsManager();
                                                final boolean z11 = z7 ? 1 : 0;
                                                connectionsManager2.sendRequest(zwdVar, new RequestDelegate() { // from class: jc6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z11;
                                                        final sc6 sc6Var2 = sc6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                nm.h3(new Runnable() { // from class: kc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        sc6 sc6Var3 = sc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                sc6Var3.Y = false;
                                                                                ze zeVar32 = sc6Var3.X;
                                                                                if (zeVar32 != null) {
                                                                                    zeVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    qk.r0(sc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    rc6 rc6Var = sc6Var3.W;
                                                                                    if (rc6Var != null) {
                                                                                        rc6Var.h1(tLObject2);
                                                                                    }
                                                                                    sc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                sc6Var3.Y = false;
                                                                                ze zeVar42 = sc6Var3.X;
                                                                                if (zeVar42 != null) {
                                                                                    zeVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    qk.r0(sc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof rbd) {
                                                                                        sc6Var3.e = ((rbd) tLObject2).invite;
                                                                                    }
                                                                                    rc6 rc6Var2 = sc6Var3.W;
                                                                                    if (rc6Var2 != null) {
                                                                                        rc6Var2.n0(sc6Var3.e, tLObject2);
                                                                                    }
                                                                                    sc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                nm.h3(new Runnable() { // from class: kc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        sc6 sc6Var3 = sc6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                sc6Var3.Y = false;
                                                                                ze zeVar32 = sc6Var3.X;
                                                                                if (zeVar32 != null) {
                                                                                    zeVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    qk.r0(sc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    rc6 rc6Var = sc6Var3.W;
                                                                                    if (rc6Var != null) {
                                                                                        rc6Var.h1(tLObject2);
                                                                                    }
                                                                                    sc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                sc6Var3.Y = false;
                                                                                ze zeVar42 = sc6Var3.X;
                                                                                if (zeVar42 != null) {
                                                                                    zeVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    qk.r0(sc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof rbd) {
                                                                                        sc6Var3.e = ((rbd) tLObject2).invite;
                                                                                    }
                                                                                    rc6 rc6Var2 = sc6Var3.W;
                                                                                    if (rc6Var2 != null) {
                                                                                        rc6Var2.n0(sc6Var3.e, tLObject2);
                                                                                    }
                                                                                    sc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            } else {
                                                sc6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            xzbVar = sc6Var.e;
                                            z3 = z2;
                                            if (xzbVar.usage_limit != 0) {
                                                zwdVar.flags |= 2;
                                                zwdVar.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = xzbVar.request_needed;
                                            pc6Var = sc6Var.f;
                                            if (z4 != (pc6Var == null && pc6Var.e.h)) {
                                            }
                                            obj = sc6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(sc6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = sc6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    sc6Var.finishFragment();
                    nm.x1(sc6Var.J);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((kf6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                pj6 pj6Var = (pj6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        pj6Var.j0();
                        break;
                    }
                } else if (pj6Var.onBackPressed(true)) {
                    pj6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                po6 po6Var = (po6) obj2;
                if (i != 1) {
                    if (i == -1 && po6Var.onBackPressed(true)) {
                        po6Var.finishFragment();
                        break;
                    }
                } else {
                    po6Var.T1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((so6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((xq6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                zs6 zs6Var = (zs6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        ys6 ys6Var = zs6Var.V;
                        ys6Var.u1(ys6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!zs6Var.V.E(true)) {
                    zs6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((hw0) obj2).finishFragment();
                    break;
                }
                break;
            case 10:
                dd7 dd7Var = (dd7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", dd7Var.b);
                        dd7Var.presentFragment(new z9b(bundle));
                        break;
                    }
                } else {
                    dd7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                st7 st7Var = (st7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        st7Var.presentFragment(new qu7(new p77(st7Var, b2)));
                        break;
                    }
                } else {
                    st7Var.W1(!st7Var.X, false);
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((NotificationsCustomSettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((NotificationsSettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 14:
                q28 q28Var = (q28) obj2;
                if (i != -1) {
                    if (i == 1) {
                        q28Var.q0();
                        break;
                    }
                } else if (q28Var.onBackPressed(true)) {
                    q28Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((s28) obj2).finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((PasscodeActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((PasskeysActivity) obj2).finishFragment();
                    break;
                }
                break;
            case 18:
                m mVar = (m) obj2;
                if (i != -1) {
                    if (i == 1 && !mVar.T0) {
                        if (mVar.y0 != 3) {
                            nm.x1(mVar.getParentActivity().getCurrentFocus());
                        }
                        byte b3 = mVar.y0;
                        if (b3 == 0) {
                            mVar.R0(true);
                            mVar.N0();
                            break;
                        } else if (b3 == 1) {
                            while (true) {
                                wa9[] wa9VarArr = mVar.h;
                                if (i2 < wa9VarArr.length) {
                                    if (wa9VarArr[i2].b.f) {
                                        mVar.K0 = mVar.I0.shipping_options.get(i2);
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            mVar.q0();
                            break;
                        } else if (b3 == 2) {
                            mVar.L0();
                            break;
                        } else if (b3 == 3) {
                            mVar.i0();
                            break;
                        } else if (b3 == 6) {
                            mVar.O0(false);
                            break;
                        }
                    }
                } else if (!mVar.T0) {
                    mVar.finishFragment();
                    break;
                }
                break;
            case 19:
                if (i == -1) {
                    ((zf8) obj2).dismiss();
                    break;
                }
                break;
            case 20:
                eg8 eg8Var = (eg8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            eg8Var.h0(null);
                            break;
                        }
                    } else if (eg8Var.b0 != null) {
                        eg8Var.finishFragment(false);
                        eg8Var.b0.r0();
                        break;
                    }
                } else {
                    eg8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                og8 og8Var = (og8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (og8Var.c != null && !og8Var.f) {
                            ng8 ng8Var = og8Var.d;
                            float f = ng8Var.f - ng8Var.y;
                            float f2 = ng8Var.w;
                            float f3 = f / f2;
                            float f4 = (ng8Var.h - ng8Var.H) / ng8Var.x;
                            float f5 = ng8Var.d / f2;
                            float f6 = ng8Var.e / f2;
                            og8 og8Var2 = ng8Var.L;
                            int width = (int) (f3 * og8Var2.a.getWidth());
                            int height = (int) (f4 * og8Var2.a.getHeight());
                            int width2 = (int) (f5 * og8Var2.a.getWidth());
                            int width3 = (int) (f6 * og8Var2.a.getWidth());
                            int i5 = width < 0 ? 0 : width;
                            int i6 = height < 0 ? 0 : height;
                            if (i5 + width2 > og8Var2.a.getWidth()) {
                                width2 = og8Var2.a.getWidth() - i5;
                            }
                            int i7 = width2;
                            if (i6 + width3 > og8Var2.a.getHeight()) {
                                width3 = og8Var2.a.getHeight() - i6;
                            }
                            int i8 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(og8Var2.a, i5, i6, i7, i8, (Matrix) null, false);
                            } catch (Throwable th) {
                                tg4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(og8Var2.a, i5, i6, i7, i8, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    tg4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == og8Var.a) {
                                og8Var.e = true;
                            }
                            og8Var.c.r(false, bitmap, null);
                            og8Var.f = true;
                        }
                        og8Var.finishFragment();
                        break;
                    }
                } else {
                    og8Var.finishFragment();
                    break;
                }
                break;
            case 22:
                sh8 sh8Var = (sh8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            qh8 qh8Var = sh8Var.w0;
                            if (qh8Var != null) {
                                qh8Var.j();
                            }
                            sh8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z12 = sh8Var.c0;
                        sh8Var.c0 = !z12;
                        kf9 kf9Var = sh8Var.O;
                        if (z12) {
                            kf9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(50.0f));
                        } else {
                            kf9Var.setPadding(0, 0, 0, nm.M(48.0f));
                        }
                        sh8Var.O.I0();
                        sh8Var.Q.g1(0, 0);
                        sh8Var.P.f();
                        break;
                    }
                } else {
                    sh8Var.finishFragment();
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((ai8) obj2).finishFragment();
                    break;
                }
                break;
            case 24:
                if (i == -1 && (runnable = ((ul8) obj2).r) != null) {
                    nm.h3(runnable);
                    break;
                }
                break;
            case 25:
                if (i == -1) {
                    ((ir8) obj2).dismiss();
                    break;
                }
                break;
            case 26:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            int i9 = PopupNotificationActivity.f0;
                            popupNotificationActivity.p();
                            break;
                        }
                    } else {
                        int i10 = PopupNotificationActivity.f0;
                        popupNotificationActivity.k();
                        break;
                    }
                } else {
                    popupNotificationActivity.i();
                    popupNotificationActivity.finish();
                    break;
                }
                break;
            case 27:
                vr8 vr8Var = (vr8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        vr8Var.l0();
                        break;
                    }
                } else if (vr8Var.onBackPressed(true)) {
                    vr8Var.finishFragment();
                    break;
                }
                break;
            case 28:
                if (i == -1) {
                    ((lt8) obj2).dismiss();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((PremiumPreviewFragment) obj2).finishFragment();
                    break;
                }
                break;
        }
    }
}
