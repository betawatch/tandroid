// default package

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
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
import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gz5 extends c6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gz5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:304:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x05ab  */
    @Override // c6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        long j;
        boolean z;
        boolean z2;
        o2c o2cVar;
        boolean z3;
        boolean z4;
        tc6 tc6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        byte b = 2;
        int i2 = 0;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = true;
        switch (this.a) {
            case 0:
                if (i == -1) {
                    ((mz5) this.b).finishFragment();
                    break;
                }
                break;
            case 1:
                if (i == -1) {
                    ((LanguageSelectActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 2:
                final wc6 wc6Var = (wc6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = wc6Var.b;
                        ArrayList arrayList = wc6Var.U;
                        ArrayList arrayList2 = wc6Var.S;
                        if (!wc6Var.Y) {
                            int selectedIndex = wc6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                nm.E3(wc6Var.x);
                                Vibrator vibrator = (Vibrator) wc6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                tie tieVar = wc6Var.n;
                                if (tieVar != null && tieVar.e.h) {
                                    try {
                                        j = Long.parseLong(wc6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                    }
                                    z = wc6Var.a;
                                    if (z) {
                                        ze zeVar = wc6Var.X;
                                        if (zeVar != null) {
                                            zeVar.dismiss();
                                        }
                                        wc6Var.Y = true;
                                        ze zeVar2 = new ze(3, null, wc6Var.getParentActivity());
                                        wc6Var.X = zeVar2;
                                        zeVar2.r(500L);
                                        zzd zzdVar = new zzd();
                                        zzdVar.peer = wc6Var.getMessagesController().n1(-j2);
                                        zzdVar.legacy_revoke_permanent = false;
                                        int selectedIndex2 = wc6Var.d.getSelectedIndex();
                                        zzdVar.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            zzdVar.expire_date = wc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            zzdVar.expire_date = 0;
                                        }
                                        int selectedIndex3 = wc6Var.c.getSelectedIndex();
                                        zzdVar.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            zzdVar.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            zzdVar.usage_limit = 0;
                                        }
                                        tc6 tc6Var2 = wc6Var.f;
                                        boolean z9 = tc6Var2 != null && tc6Var2.e.h;
                                        zzdVar.request_needed = z9;
                                        if (z9) {
                                            zzdVar.usage_limit = 0;
                                        }
                                        String obj2 = wc6Var.O.getText().toString();
                                        if (!TextUtils.isEmpty(obj2)) {
                                            zzdVar.title = obj2;
                                        }
                                        if (j > 0) {
                                            zzdVar.flags |= 32;
                                            jtc jtcVar = new jtc();
                                            zzdVar.subscription_pricing = jtcVar;
                                            jtcVar.period = wc6Var.getConnectionsManager().isTestBackend() ? ex7.W4 : 2592000;
                                            zzdVar.subscription_pricing.amount = j;
                                        }
                                        ConnectionsManager connectionsManager = wc6Var.getConnectionsManager();
                                        final boolean z10 = z6 ? 1 : 0;
                                        connectionsManager.sendRequest(zzdVar, new RequestDelegate() { // from class: nc6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b2 = z10;
                                                final wc6 wc6Var2 = wc6Var;
                                                switch (b2) {
                                                    case 0:
                                                        final byte b3 = 0;
                                                        nm.h3(new Runnable() { // from class: oc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b4 = b3;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                wc6 wc6Var3 = wc6Var2;
                                                                switch (b4) {
                                                                    case 0:
                                                                        wc6Var3.Y = false;
                                                                        ze zeVar3 = wc6Var3.X;
                                                                        if (zeVar3 != null) {
                                                                            zeVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            qk.r0(wc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            vc6 vc6Var = wc6Var3.W;
                                                                            if (vc6Var != null) {
                                                                                vc6Var.i1(tLObject2);
                                                                            }
                                                                            wc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        wc6Var3.Y = false;
                                                                        ze zeVar4 = wc6Var3.X;
                                                                        if (zeVar4 != null) {
                                                                            zeVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            qk.r0(wc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof led) {
                                                                                wc6Var3.e = ((led) tLObject2).invite;
                                                                            }
                                                                            vc6 vc6Var2 = wc6Var3.W;
                                                                            if (vc6Var2 != null) {
                                                                                vc6Var2.V(wc6Var3.e, tLObject2);
                                                                            }
                                                                            wc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b4 = 1;
                                                        nm.h3(new Runnable() { // from class: oc6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b42 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                wc6 wc6Var3 = wc6Var2;
                                                                switch (b42) {
                                                                    case 0:
                                                                        wc6Var3.Y = false;
                                                                        ze zeVar3 = wc6Var3.X;
                                                                        if (zeVar3 != null) {
                                                                            zeVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            qk.r0(wc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            vc6 vc6Var = wc6Var3.W;
                                                                            if (vc6Var != null) {
                                                                                vc6Var.i1(tLObject2);
                                                                            }
                                                                            wc6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        wc6Var3.Y = false;
                                                                        ze zeVar4 = wc6Var3.X;
                                                                        if (zeVar4 != null) {
                                                                            zeVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            qk.r0(wc6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof led) {
                                                                                wc6Var3.e = ((led) tLObject2).invite;
                                                                            }
                                                                            vc6 vc6Var2 = wc6Var3.W;
                                                                            if (vc6Var2 != null) {
                                                                                vc6Var2.V(wc6Var3.e, tLObject2);
                                                                            }
                                                                            wc6Var3.finishFragment();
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
                                        ze zeVar3 = wc6Var.X;
                                        if (zeVar3 != null) {
                                            zeVar3.dismiss();
                                        }
                                        uzd uzdVar = new uzd();
                                        uzdVar.link = wc6Var.e.link;
                                        uzdVar.revoked = false;
                                        uzdVar.peer = wc6Var.getMessagesController().n1(-j2);
                                        int selectedIndex4 = wc6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i3 = wc6Var.Z;
                                        if (selectedIndex4 < size) {
                                            if (i3 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                uzdVar.flags |= 1;
                                                uzdVar.expire_date = wc6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i3 != 0) {
                                                uzdVar.flags |= 1;
                                                uzdVar.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = wc6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            o2cVar = wc6Var.e;
                                            z3 = z2;
                                            if (o2cVar.usage_limit != intValue) {
                                                uzdVar.flags |= 2;
                                                uzdVar.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = o2cVar.request_needed;
                                            tc6Var = wc6Var.f;
                                            if (z4 != (tc6Var == null && tc6Var.e.h)) {
                                                int i4 = uzdVar.flags;
                                                uzdVar.flags = i4 | 8;
                                                boolean z11 = tc6Var != null && tc6Var.e.h;
                                                uzdVar.request_needed = z11;
                                                if (z11) {
                                                    uzdVar.flags = i4 | 10;
                                                    uzdVar.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = wc6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(wc6Var.e.title, obj)) {
                                                uzdVar.title = obj;
                                                uzdVar.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                wc6Var.Y = true;
                                                ze zeVar4 = new ze(3, null, wc6Var.getParentActivity());
                                                wc6Var.X = zeVar4;
                                                zeVar4.r(500L);
                                                ConnectionsManager connectionsManager2 = wc6Var.getConnectionsManager();
                                                final boolean z12 = z8 ? 1 : 0;
                                                connectionsManager2.sendRequest(uzdVar, new RequestDelegate() { // from class: nc6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b2 = z12;
                                                        final wc6 wc6Var2 = wc6Var;
                                                        switch (b2) {
                                                            case 0:
                                                                final byte b3 = 0;
                                                                nm.h3(new Runnable() { // from class: oc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b3;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        wc6 wc6Var3 = wc6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                wc6Var3.Y = false;
                                                                                ze zeVar32 = wc6Var3.X;
                                                                                if (zeVar32 != null) {
                                                                                    zeVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    qk.r0(wc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    vc6 vc6Var = wc6Var3.W;
                                                                                    if (vc6Var != null) {
                                                                                        vc6Var.i1(tLObject2);
                                                                                    }
                                                                                    wc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                wc6Var3.Y = false;
                                                                                ze zeVar42 = wc6Var3.X;
                                                                                if (zeVar42 != null) {
                                                                                    zeVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    qk.r0(wc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof led) {
                                                                                        wc6Var3.e = ((led) tLObject2).invite;
                                                                                    }
                                                                                    vc6 vc6Var2 = wc6Var3.W;
                                                                                    if (vc6Var2 != null) {
                                                                                        vc6Var2.V(wc6Var3.e, tLObject2);
                                                                                    }
                                                                                    wc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b4 = 1;
                                                                nm.h3(new Runnable() { // from class: oc6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b42 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        wc6 wc6Var3 = wc6Var2;
                                                                        switch (b42) {
                                                                            case 0:
                                                                                wc6Var3.Y = false;
                                                                                ze zeVar32 = wc6Var3.X;
                                                                                if (zeVar32 != null) {
                                                                                    zeVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    qk.r0(wc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    vc6 vc6Var = wc6Var3.W;
                                                                                    if (vc6Var != null) {
                                                                                        vc6Var.i1(tLObject2);
                                                                                    }
                                                                                    wc6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                wc6Var3.Y = false;
                                                                                ze zeVar42 = wc6Var3.X;
                                                                                if (zeVar42 != null) {
                                                                                    zeVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    qk.r0(wc6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof led) {
                                                                                        wc6Var3.e = ((led) tLObject2).invite;
                                                                                    }
                                                                                    vc6 vc6Var2 = wc6Var3.W;
                                                                                    if (vc6Var2 != null) {
                                                                                        vc6Var2.V(wc6Var3.e, tLObject2);
                                                                                    }
                                                                                    wc6Var3.finishFragment();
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
                                                wc6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            o2cVar = wc6Var.e;
                                            z3 = z2;
                                            if (o2cVar.usage_limit != 0) {
                                                uzdVar.flags |= 2;
                                                uzdVar.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = o2cVar.request_needed;
                                            tc6Var = wc6Var.f;
                                            if (z4 != (tc6Var == null && tc6Var.e.h)) {
                                            }
                                            obj = wc6Var.O.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(wc6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = wc6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    wc6Var.finishFragment();
                    nm.x1(wc6Var.J);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((of6) this.b).finishFragment();
                    break;
                }
                break;
            case 4:
                kk6 kk6Var = (kk6) this.b;
                if (i != -1) {
                    if (i == 1) {
                        kk6Var.j0();
                        break;
                    }
                } else if (kk6Var.onBackPressed(true)) {
                    kk6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                kp6 kp6Var = (kp6) this.b;
                if (i != 1) {
                    if (i == -1 && kp6Var.onBackPressed(true)) {
                        kp6Var.finishFragment();
                        break;
                    }
                } else {
                    kp6Var.T1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((np6) this.b).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((sr6) this.b).finishFragment();
                    break;
                }
                break;
            case 8:
                gu6 gu6Var = (gu6) this.b;
                if (i != -1) {
                    if (i == 10) {
                        fu6 fu6Var = gu6Var.V;
                        fu6Var.u1(fu6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!gu6Var.V.E(true)) {
                    gu6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((hw0) this.b).finishFragment();
                    break;
                }
                break;
            case 10:
                je7 je7Var = (je7) this.b;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", je7Var.b);
                        je7Var.presentFragment(new sbb(bundle));
                        break;
                    }
                } else {
                    je7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                xu7 xu7Var = (xu7) this.b;
                if (i != 1) {
                    if (i == -1) {
                        xu7Var.presentFragment(new yv7(new v87(xu7Var, b)));
                        break;
                    }
                } else {
                    xu7Var.W1(!xu7Var.X, false);
                    break;
                }
                break;
            case 12:
                if (i == -1) {
                    ((NotificationsCustomSettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 13:
                if (i == -1) {
                    ((NotificationsSettingsActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 14:
                if (i != -1) {
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 2) {
                                if (i >= 10) {
                                    Object[][] objArr = g18.r;
                                    if (i < 18) {
                                        Object[] objArr2 = objArr[i - 10];
                                        ((g18) this.b).a.e(((Double) objArr2[1]).doubleValue(), ((Double) objArr2[2]).doubleValue(), ((Float) objArr2[3]).floatValue());
                                        break;
                                    }
                                }
                            } else {
                                ((g18) this.b).i0();
                                break;
                            }
                        } else {
                            g18 g18Var = (g18) this.b;
                            if (g18Var.c != null) {
                                g18Var.e = "preview benchmark...";
                                Utilities.e.b(new f18((Object) g18Var, g18Var.d, (byte) (z7 ? 1 : 0)));
                                break;
                            }
                        }
                    } else {
                        g18 g18Var2 = (g18) this.b;
                        g18Var2.d = !g18Var2.d;
                        g18Var2.h0();
                        break;
                    }
                } else {
                    ((g18) this.b).finishFragment();
                    break;
                }
                break;
            case 15:
                h48 h48Var = (h48) this.b;
                if (i != -1) {
                    if (i == 1) {
                        h48Var.q0();
                        break;
                    }
                } else if (h48Var.onBackPressed(true)) {
                    h48Var.finishFragment();
                    break;
                }
                break;
            case 16:
                if (i == -1) {
                    ((j48) this.b).finishFragment();
                    break;
                }
                break;
            case 17:
                if (i == -1) {
                    ((PasscodeActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 18:
                if (i == -1) {
                    ((PasskeysActivity) this.b).finishFragment();
                    break;
                }
                break;
            case 19:
                m mVar = (m) this.b;
                if (i != -1) {
                    if (i == 1 && !mVar.T0) {
                        if (mVar.y0 != 3) {
                            nm.x1(mVar.getParentActivity().getCurrentFocus());
                        }
                        byte b2 = mVar.y0;
                        if (b2 == 0) {
                            mVar.R0(true);
                            mVar.N0();
                            break;
                        } else if (b2 == 1) {
                            while (true) {
                                pc9[] pc9VarArr = mVar.h;
                                if (i2 < pc9VarArr.length) {
                                    if (pc9VarArr[i2].b.f) {
                                        mVar.K0 = mVar.I0.shipping_options.get(i2);
                                    } else {
                                        i2++;
                                    }
                                }
                            }
                            mVar.q0();
                            break;
                        } else if (b2 == 2) {
                            mVar.L0();
                            break;
                        } else if (b2 == 3) {
                            mVar.i0();
                            break;
                        } else if (b2 == 6) {
                            mVar.O0(false);
                            break;
                        }
                    }
                } else if (!mVar.T0) {
                    mVar.finishFragment();
                    break;
                }
                break;
            case 20:
                if (i == -1) {
                    ((rh8) this.b).dismiss();
                    break;
                }
                break;
            case 21:
                wh8 wh8Var = (wh8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            wh8Var.h0(null);
                            break;
                        }
                    } else if (wh8Var.b0 != null) {
                        wh8Var.finishFragment(false);
                        wh8Var.b0.t0();
                        break;
                    }
                } else {
                    wh8Var.finishFragment();
                    break;
                }
                break;
            case 22:
                hi8 hi8Var = (hi8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        if (hi8Var.c != null && !hi8Var.f) {
                            gi8 gi8Var = hi8Var.d;
                            float f = gi8Var.f - gi8Var.y;
                            float f2 = gi8Var.w;
                            float f3 = f / f2;
                            float f4 = (gi8Var.h - gi8Var.H) / gi8Var.x;
                            float f5 = gi8Var.d / f2;
                            float f6 = gi8Var.e / f2;
                            hi8 hi8Var2 = gi8Var.L;
                            int width = (int) (f3 * hi8Var2.a.getWidth());
                            int height = (int) (f4 * hi8Var2.a.getHeight());
                            int width2 = (int) (f5 * hi8Var2.a.getWidth());
                            int width3 = (int) (f6 * hi8Var2.a.getWidth());
                            int i5 = width < 0 ? 0 : width;
                            int i6 = height < 0 ? 0 : height;
                            if (i5 + width2 > hi8Var2.a.getWidth()) {
                                width2 = hi8Var2.a.getWidth() - i5;
                            }
                            int i7 = width2;
                            if (i6 + width3 > hi8Var2.a.getHeight()) {
                                width3 = hi8Var2.a.getHeight() - i6;
                            }
                            int i8 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(hi8Var2.a, i5, i6, i7, i8, (Matrix) null, false);
                            } catch (Throwable th) {
                                ug4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(hi8Var2.a, i5, i6, i7, i8, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    ug4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == hi8Var.a) {
                                hi8Var.e = true;
                            }
                            hi8Var.c.r(false, bitmap, null);
                            hi8Var.f = true;
                        }
                        hi8Var.finishFragment();
                        break;
                    }
                } else {
                    hi8Var.finishFragment();
                    break;
                }
                break;
            case 23:
                kj8 kj8Var = (kj8) this.b;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ij8 ij8Var = kj8Var.w0;
                            if (ij8Var != null) {
                                ij8Var.j();
                            }
                            kj8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z13 = kj8Var.c0;
                        kj8Var.c0 = !z13;
                        ch9 ch9Var = kj8Var.O;
                        if (z13) {
                            ch9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(50.0f));
                        } else {
                            ch9Var.setPadding(0, 0, 0, nm.M(48.0f));
                        }
                        kj8Var.O.I0();
                        kj8Var.Q.g1(0, 0);
                        kj8Var.P.f();
                        break;
                    }
                } else {
                    kj8Var.finishFragment();
                    break;
                }
                break;
            case 24:
                if (i == -1) {
                    ((sj8) this.b).finishFragment();
                    break;
                }
                break;
            case 25:
                if (i == -1 && (runnable = ((mn8) this.b).r) != null) {
                    nm.h3(runnable);
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((at8) this.b).dismiss();
                    break;
                }
                break;
            case 27:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) this.b;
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
            case 28:
                nt8 nt8Var = (nt8) this.b;
                if (i != -1) {
                    if (i == 1) {
                        nt8Var.l0();
                        break;
                    }
                } else if (nt8Var.onBackPressed(true)) {
                    nt8Var.finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((dv8) this.b).dismiss();
                    break;
                }
                break;
        }
    }
}
