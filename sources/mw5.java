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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mw5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mw5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04d8  */
    @Override // d6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i) {
        long j;
        boolean z;
        boolean z2;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        boolean z3;
        boolean z4;
        ga6 ga6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        byte b = this.a;
        byte b2 = 16;
        final byte b3 = 0;
        boolean z6 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((rw5) obj2).finishFragment();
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
                final ja6 ja6Var = (ja6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = ja6Var.b;
                        ArrayList arrayList = ja6Var.R;
                        ArrayList arrayList2 = ja6Var.P;
                        if (!ja6Var.V) {
                            int selectedIndex = ja6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                ul.B3(ja6Var.x);
                                Vibrator vibrator = (Vibrator) ja6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                osb osbVar = ja6Var.n;
                                if (osbVar != null && osbVar.e.h) {
                                    try {
                                        j = Long.parseLong(ja6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                    }
                                    z = ja6Var.a;
                                    if (z) {
                                        wd wdVar = ja6Var.U;
                                        if (wdVar != null) {
                                            wdVar.dismiss();
                                        }
                                        ja6Var.V = true;
                                        wd wdVar2 = new wd(3, null, ja6Var.getParentActivity());
                                        ja6Var.U = wdVar2;
                                        wdVar2.t(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = ja6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = ja6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = ja6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = ja6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        ga6 ga6Var2 = ja6Var.f;
                                        boolean z7 = ga6Var2 != null && ga6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = ja6Var.L.getText().toString();
                                        tL_messages_exportChatInvite.title = obj3;
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = ja6Var.getConnectionsManager().isTestBackend() ? yt7.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        ja6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: aa6
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b4 = b3;
                                                final ja6 ja6Var2 = ja6Var;
                                                switch (b4) {
                                                    case 0:
                                                        final byte b5 = 0;
                                                        ul.e3(new Runnable() { // from class: ba6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b6 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                ja6 ja6Var3 = ja6Var2;
                                                                switch (b6) {
                                                                    case 0:
                                                                        ja6Var3.V = false;
                                                                        wd wdVar3 = ja6Var3.U;
                                                                        if (wdVar3 != null) {
                                                                            wdVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            xj.r0(ja6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ia6 ia6Var = ja6Var3.T;
                                                                            if (ia6Var != null) {
                                                                                ia6Var.c(tLObject2);
                                                                            }
                                                                            ja6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        ja6Var3.V = false;
                                                                        wd wdVar4 = ja6Var3.U;
                                                                        if (wdVar4 != null) {
                                                                            wdVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            xj.r0(ja6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                ja6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            ia6 ia6Var2 = ja6Var3.T;
                                                                            if (ia6Var2 != null) {
                                                                                ia6Var2.b(ja6Var3.e, tLObject2);
                                                                            }
                                                                            ja6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b6 = 1;
                                                        ul.e3(new Runnable() { // from class: ba6
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b62 = b6;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                ja6 ja6Var3 = ja6Var2;
                                                                switch (b62) {
                                                                    case 0:
                                                                        ja6Var3.V = false;
                                                                        wd wdVar3 = ja6Var3.U;
                                                                        if (wdVar3 != null) {
                                                                            wdVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            xj.r0(ja6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            ia6 ia6Var = ja6Var3.T;
                                                                            if (ia6Var != null) {
                                                                                ia6Var.c(tLObject2);
                                                                            }
                                                                            ja6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        ja6Var3.V = false;
                                                                        wd wdVar4 = ja6Var3.U;
                                                                        if (wdVar4 != null) {
                                                                            wdVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            xj.r0(ja6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                ja6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            ia6 ia6Var2 = ja6Var3.T;
                                                                            if (ia6Var2 != null) {
                                                                                ia6Var2.b(ja6Var3.e, tLObject2);
                                                                            }
                                                                            ja6Var3.finishFragment();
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
                                        wd wdVar3 = ja6Var.U;
                                        if (wdVar3 != null) {
                                            wdVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = ja6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = ja6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = ja6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = ja6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = ja6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
                                                z2 = true;
                                            }
                                            z2 = false;
                                        } else {
                                            if (i2 != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = 0;
                                                z2 = true;
                                            }
                                            z2 = false;
                                        }
                                        int selectedIndex5 = ja6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = ja6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            ga6Var = ja6Var.f;
                                            if (z4 != (ga6Var == null && ga6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = ga6Var != null && ga6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = ja6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(ja6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                ja6Var.V = true;
                                                wd wdVar4 = new wd(3, null, ja6Var.getParentActivity());
                                                ja6Var.U = wdVar4;
                                                wdVar4.t(500L);
                                                ConnectionsManager connectionsManager = ja6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: aa6
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b4 = z9;
                                                        final ja6 ja6Var2 = ja6Var;
                                                        switch (b4) {
                                                            case 0:
                                                                final byte b5 = 0;
                                                                ul.e3(new Runnable() { // from class: ba6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b62 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        ja6 ja6Var3 = ja6Var2;
                                                                        switch (b62) {
                                                                            case 0:
                                                                                ja6Var3.V = false;
                                                                                wd wdVar32 = ja6Var3.U;
                                                                                if (wdVar32 != null) {
                                                                                    wdVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    xj.r0(ja6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ia6 ia6Var = ja6Var3.T;
                                                                                    if (ia6Var != null) {
                                                                                        ia6Var.c(tLObject2);
                                                                                    }
                                                                                    ja6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                ja6Var3.V = false;
                                                                                wd wdVar42 = ja6Var3.U;
                                                                                if (wdVar42 != null) {
                                                                                    wdVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    xj.r0(ja6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        ja6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    ia6 ia6Var2 = ja6Var3.T;
                                                                                    if (ia6Var2 != null) {
                                                                                        ia6Var2.b(ja6Var3.e, tLObject2);
                                                                                    }
                                                                                    ja6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b6 = 1;
                                                                ul.e3(new Runnable() { // from class: ba6
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b62 = b6;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        ja6 ja6Var3 = ja6Var2;
                                                                        switch (b62) {
                                                                            case 0:
                                                                                ja6Var3.V = false;
                                                                                wd wdVar32 = ja6Var3.U;
                                                                                if (wdVar32 != null) {
                                                                                    wdVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    xj.r0(ja6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    ia6 ia6Var = ja6Var3.T;
                                                                                    if (ia6Var != null) {
                                                                                        ia6Var.c(tLObject2);
                                                                                    }
                                                                                    ja6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                ja6Var3.V = false;
                                                                                wd wdVar42 = ja6Var3.U;
                                                                                if (wdVar42 != null) {
                                                                                    wdVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    xj.r0(ja6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        ja6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    ia6 ia6Var2 = ja6Var3.T;
                                                                                    if (ia6Var2 != null) {
                                                                                        ia6Var2.b(ja6Var3.e, tLObject2);
                                                                                    }
                                                                                    ja6Var3.finishFragment();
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
                                                ja6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = ja6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            ga6Var = ja6Var.f;
                                            if (z4 != (ga6Var == null && ga6Var.e.h)) {
                                            }
                                            obj = ja6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(ja6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = ja6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    ja6Var.finishFragment();
                    ul.v1(ja6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((ed6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                kh6 kh6Var = (kh6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        kh6Var.b0();
                        break;
                    }
                } else if (kh6Var.onBackPressed(true)) {
                    kh6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                im6 im6Var = (im6) obj2;
                if (i != 1) {
                    if (i == -1 && im6Var.onBackPressed(true)) {
                        im6Var.finishFragment();
                        break;
                    }
                } else {
                    im6Var.D1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((lm6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((to6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                vq6 vq6Var = (vq6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        uq6 uq6Var = vq6Var.S;
                        uq6Var.r1(uq6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!vq6Var.S.F(true)) {
                    vq6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((uv0) obj2).finishFragment();
                    break;
                }
                break;
            case 10:
                tb7 tb7Var = (tb7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", tb7Var.b);
                        tb7Var.presentFragment(new l9b(bundle));
                        break;
                    }
                } else {
                    tb7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                rr7 rr7Var = (rr7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        rr7Var.presentFragment(new ss7(new xu4(rr7Var, b2)));
                        break;
                    }
                } else {
                    rr7Var.L1(!rr7Var.U, false);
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
                i08 i08Var = (i08) obj2;
                if (i != -1) {
                    if (i == 1) {
                        i08Var.i0();
                        break;
                    }
                } else if (i08Var.onBackPressed(true)) {
                    i08Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((k08) obj2).finishFragment();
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
                le8 le8Var = (le8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            le8Var.Z(null);
                            break;
                        }
                    } else if (le8Var.Y != null) {
                        le8Var.finishFragment(false);
                        le8Var.Y.F();
                        break;
                    }
                } else {
                    le8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                ve8 ve8Var = (ve8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (ve8Var.c != null && !ve8Var.f) {
                            ue8 ue8Var = ve8Var.d;
                            float f = ue8Var.f - ue8Var.y;
                            float f2 = ue8Var.w;
                            float f3 = f / f2;
                            float f4 = (ue8Var.h - ue8Var.E) / ue8Var.x;
                            float f5 = ue8Var.d / f2;
                            float f6 = ue8Var.e / f2;
                            ve8 ve8Var2 = ue8Var.I;
                            int width = (int) (f3 * ve8Var2.a.getWidth());
                            int height = (int) (f4 * ve8Var2.a.getHeight());
                            int width2 = (int) (f5 * ve8Var2.a.getWidth());
                            int width3 = (int) (f6 * ve8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > ve8Var2.a.getWidth()) {
                                width2 = ve8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > ve8Var2.a.getHeight()) {
                                width3 = ve8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(ve8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                if4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(ve8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    if4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == ve8Var.a) {
                                ve8Var.e = true;
                            }
                            ve8Var.c.r(false, bitmap, null);
                            ve8Var.f = true;
                        }
                        ve8Var.finishFragment();
                        break;
                    }
                } else {
                    ve8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                zf8 zf8Var = (zf8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            xf8 xf8Var = zf8Var.t0;
                            if (xf8Var != null) {
                                xf8Var.o();
                            }
                            zf8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = zf8Var.Z;
                        zf8Var.Z = !z10;
                        ce9 ce9Var = zf8Var.L;
                        if (z10) {
                            ce9Var.setPadding(ul.M(2.0f), ul.M(2.0f), ul.M(2.0f), ul.M(50.0f));
                        } else {
                            ce9Var.setPadding(0, 0, 0, ul.M(48.0f));
                        }
                        zf8Var.L.G0();
                        zf8Var.N.g1(0, 0);
                        zf8Var.M.f();
                        break;
                    }
                } else {
                    zf8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((hg8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((ek8) obj2).r) != null) {
                    ul.e3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((rp8) obj2).dismiss();
                    break;
                }
                break;
            case 24:
                PopupNotificationActivity popupNotificationActivity = (PopupNotificationActivity) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            int i8 = PopupNotificationActivity.c0;
                            popupNotificationActivity.p();
                            break;
                        }
                    } else {
                        int i9 = PopupNotificationActivity.c0;
                        popupNotificationActivity.k();
                        break;
                    }
                } else {
                    popupNotificationActivity.i();
                    popupNotificationActivity.finish();
                    break;
                }
                break;
            case 25:
                eq8 eq8Var = (eq8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        eq8Var.d0();
                        break;
                    }
                } else if (eq8Var.onBackPressed(true)) {
                    eq8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((tr8) obj2).dismiss();
                    break;
                }
                break;
            case 27:
                if (i == -1) {
                    ((PremiumPreviewFragment) obj2).finishFragment();
                    break;
                }
                break;
            case 28:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj2;
                if (i != -1) {
                    if (i == 1) {
                        privacyControlActivity.J0();
                        break;
                    }
                } else if (privacyControlActivity.z0(true)) {
                    privacyControlActivity.finishFragment();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    ((PrivacySettingsActivity) obj2).finishFragment();
                    break;
                }
                break;
        }
    }
}
