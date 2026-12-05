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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hw5 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hw5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:256:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04ce  */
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
        ba6 ba6Var;
        String obj;
        boolean z5;
        Bitmap bitmap;
        Runnable runnable;
        byte b = this.a;
        final byte b2 = 0;
        boolean z6 = true;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    ((mw5) obj2).finishFragment();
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
                final ea6 ea6Var = (ea6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        long j2 = ea6Var.b;
                        ArrayList arrayList = ea6Var.R;
                        ArrayList arrayList2 = ea6Var.P;
                        if (!ea6Var.V) {
                            int selectedIndex = ea6Var.d.getSelectedIndex();
                            if (selectedIndex < arrayList2.size() && ((Integer) arrayList2.get(selectedIndex)).intValue() < 0) {
                                pl.B3(ea6Var.x);
                                Vibrator vibrator = (Vibrator) ea6Var.x.getContext().getSystemService("vibrator");
                                if (vibrator != null) {
                                    vibrator.vibrate(200L);
                                    break;
                                }
                            } else {
                                hsb hsbVar = ea6Var.n;
                                if (hsbVar != null && hsbVar.e.h) {
                                    try {
                                        j = Long.parseLong(ea6Var.r.d.getText().toString());
                                    } catch (Exception e) {
                                        ef4.g(e, true);
                                    }
                                    z = ea6Var.a;
                                    if (z) {
                                        qd qdVar = ea6Var.U;
                                        if (qdVar != null) {
                                            qdVar.dismiss();
                                        }
                                        ea6Var.V = true;
                                        qd qdVar2 = new qd(3, null, ea6Var.getParentActivity());
                                        ea6Var.U = qdVar2;
                                        qdVar2.q(500L);
                                        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
                                        tL_messages_exportChatInvite.peer = ea6Var.getMessagesController().j1(-j2);
                                        tL_messages_exportChatInvite.legacy_revoke_permanent = false;
                                        int selectedIndex2 = ea6Var.d.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 1;
                                        if (selectedIndex2 < arrayList2.size()) {
                                            tL_messages_exportChatInvite.expire_date = ea6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex2)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.expire_date = 0;
                                        }
                                        int selectedIndex3 = ea6Var.c.getSelectedIndex();
                                        tL_messages_exportChatInvite.flags |= 2;
                                        if (selectedIndex3 < arrayList.size()) {
                                            tL_messages_exportChatInvite.usage_limit = ((Integer) arrayList.get(selectedIndex3)).intValue();
                                        } else {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        ba6 ba6Var2 = ea6Var.f;
                                        boolean z7 = ba6Var2 != null && ba6Var2.e.h;
                                        tL_messages_exportChatInvite.request_needed = z7;
                                        if (z7) {
                                            tL_messages_exportChatInvite.usage_limit = 0;
                                        }
                                        String obj3 = ea6Var.L.getText().toString();
                                        tL_messages_exportChatInvite.title = obj3;
                                        if (!TextUtils.isEmpty(obj3)) {
                                            tL_messages_exportChatInvite.flags |= 16;
                                        }
                                        if (j > 0) {
                                            tL_messages_exportChatInvite.flags |= 32;
                                            TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing = new TL_stars.TL_starsSubscriptionPricing();
                                            tL_messages_exportChatInvite.subscription_pricing = tL_starsSubscriptionPricing;
                                            tL_starsSubscriptionPricing.period = ea6Var.getConnectionsManager().isTestBackend() ? rt7.W4 : 2592000;
                                            tL_messages_exportChatInvite.subscription_pricing.amount = j;
                                        }
                                        ea6Var.getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new RequestDelegate() { // from class: v96
                                            @Override // org.telegram.tgnet.RequestDelegate
                                            public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                byte b3 = b2;
                                                final ea6 ea6Var2 = ea6Var;
                                                switch (b3) {
                                                    case 0:
                                                        final byte b4 = 0;
                                                        pl.e3(new Runnable() { // from class: w96
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b5 = b4;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                ea6 ea6Var3 = ea6Var2;
                                                                switch (b5) {
                                                                    case 0:
                                                                        ea6Var3.V = false;
                                                                        qd qdVar3 = ea6Var3.U;
                                                                        if (qdVar3 != null) {
                                                                            qdVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            rj.r0(ea6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            da6 da6Var = ea6Var3.T;
                                                                            if (da6Var != null) {
                                                                                da6Var.c(tLObject2);
                                                                            }
                                                                            ea6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        ea6Var3.V = false;
                                                                        qd qdVar4 = ea6Var3.U;
                                                                        if (qdVar4 != null) {
                                                                            qdVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            rj.r0(ea6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                ea6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            da6 da6Var2 = ea6Var3.T;
                                                                            if (da6Var2 != null) {
                                                                                da6Var2.b(ea6Var3.e, tLObject2);
                                                                            }
                                                                            ea6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    default:
                                                        final byte b5 = 1;
                                                        pl.e3(new Runnable() { // from class: w96
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b52 = b5;
                                                                TLObject tLObject2 = tLObject;
                                                                TLRPC.TL_error tL_error2 = tL_error;
                                                                ea6 ea6Var3 = ea6Var2;
                                                                switch (b52) {
                                                                    case 0:
                                                                        ea6Var3.V = false;
                                                                        qd qdVar3 = ea6Var3.U;
                                                                        if (qdVar3 != null) {
                                                                            qdVar3.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            rj.r0(ea6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            da6 da6Var = ea6Var3.T;
                                                                            if (da6Var != null) {
                                                                                da6Var.c(tLObject2);
                                                                            }
                                                                            ea6Var3.finishFragment();
                                                                            break;
                                                                        }
                                                                    default:
                                                                        ea6Var3.V = false;
                                                                        qd qdVar4 = ea6Var3.U;
                                                                        if (qdVar4 != null) {
                                                                            qdVar4.dismiss();
                                                                        }
                                                                        if (tL_error2 != null) {
                                                                            rj.r0(ea6Var3, null, tL_error2.text, null);
                                                                            break;
                                                                        } else {
                                                                            if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                ea6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                            }
                                                                            da6 da6Var2 = ea6Var3.T;
                                                                            if (da6Var2 != null) {
                                                                                da6Var2.b(ea6Var3.e, tLObject2);
                                                                            }
                                                                            ea6Var3.finishFragment();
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
                                        qd qdVar3 = ea6Var.U;
                                        if (qdVar3 != null) {
                                            qdVar3.dismiss();
                                        }
                                        TLRPC.TL_messages_editExportedChatInvite tL_messages_editExportedChatInvite = new TLRPC.TL_messages_editExportedChatInvite();
                                        tL_messages_editExportedChatInvite.link = ea6Var.e.link;
                                        tL_messages_editExportedChatInvite.revoked = false;
                                        tL_messages_editExportedChatInvite.peer = ea6Var.getMessagesController().j1(-j2);
                                        int selectedIndex4 = ea6Var.d.getSelectedIndex();
                                        int size = arrayList2.size();
                                        int i2 = ea6Var.W;
                                        if (selectedIndex4 < size) {
                                            if (i2 != ((Integer) arrayList2.get(selectedIndex4)).intValue()) {
                                                tL_messages_editExportedChatInvite.flags |= 1;
                                                tL_messages_editExportedChatInvite.expire_date = ea6Var.getConnectionsManager().getCurrentTime() + ((Integer) arrayList2.get(selectedIndex4)).intValue();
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
                                        int selectedIndex5 = ea6Var.c.getSelectedIndex();
                                        if (selectedIndex5 < arrayList.size()) {
                                            int intValue = ((Integer) arrayList.get(selectedIndex5)).intValue();
                                            tL_chatInviteExported = ea6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != intValue) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = intValue;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            ba6Var = ea6Var.f;
                                            if (z4 != (ba6Var == null && ba6Var.e.h)) {
                                                int i3 = tL_messages_editExportedChatInvite.flags;
                                                tL_messages_editExportedChatInvite.flags = i3 | 8;
                                                boolean z8 = ba6Var != null && ba6Var.e.h;
                                                tL_messages_editExportedChatInvite.request_needed = z8;
                                                if (z8) {
                                                    tL_messages_editExportedChatInvite.flags = i3 | 10;
                                                    tL_messages_editExportedChatInvite.usage_limit = 0;
                                                }
                                                z3 = true;
                                            }
                                            obj = ea6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(ea6Var.e.title, obj)) {
                                                tL_messages_editExportedChatInvite.title = obj;
                                                tL_messages_editExportedChatInvite.flags |= 16;
                                                z5 = true;
                                            }
                                            if (!z5) {
                                                ea6Var.V = true;
                                                qd qdVar4 = new qd(3, null, ea6Var.getParentActivity());
                                                ea6Var.U = qdVar4;
                                                qdVar4.q(500L);
                                                ConnectionsManager connectionsManager = ea6Var.getConnectionsManager();
                                                final boolean z9 = z6 ? 1 : 0;
                                                connectionsManager.sendRequest(tL_messages_editExportedChatInvite, new RequestDelegate() { // from class: v96
                                                    @Override // org.telegram.tgnet.RequestDelegate
                                                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                                                        byte b3 = z9;
                                                        final ea6 ea6Var2 = ea6Var;
                                                        switch (b3) {
                                                            case 0:
                                                                final byte b4 = 0;
                                                                pl.e3(new Runnable() { // from class: w96
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b4;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        ea6 ea6Var3 = ea6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                ea6Var3.V = false;
                                                                                qd qdVar32 = ea6Var3.U;
                                                                                if (qdVar32 != null) {
                                                                                    qdVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    rj.r0(ea6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    da6 da6Var = ea6Var3.T;
                                                                                    if (da6Var != null) {
                                                                                        da6Var.c(tLObject2);
                                                                                    }
                                                                                    ea6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                ea6Var3.V = false;
                                                                                qd qdVar42 = ea6Var3.U;
                                                                                if (qdVar42 != null) {
                                                                                    qdVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    rj.r0(ea6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        ea6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    da6 da6Var2 = ea6Var3.T;
                                                                                    if (da6Var2 != null) {
                                                                                        da6Var2.b(ea6Var3.e, tLObject2);
                                                                                    }
                                                                                    ea6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                        }
                                                                    }
                                                                });
                                                                break;
                                                            default:
                                                                final byte b5 = 1;
                                                                pl.e3(new Runnable() { // from class: w96
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        byte b52 = b5;
                                                                        TLObject tLObject2 = tLObject;
                                                                        TLRPC.TL_error tL_error2 = tL_error;
                                                                        ea6 ea6Var3 = ea6Var2;
                                                                        switch (b52) {
                                                                            case 0:
                                                                                ea6Var3.V = false;
                                                                                qd qdVar32 = ea6Var3.U;
                                                                                if (qdVar32 != null) {
                                                                                    qdVar32.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    rj.r0(ea6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    da6 da6Var = ea6Var3.T;
                                                                                    if (da6Var != null) {
                                                                                        da6Var.c(tLObject2);
                                                                                    }
                                                                                    ea6Var3.finishFragment();
                                                                                    break;
                                                                                }
                                                                            default:
                                                                                ea6Var3.V = false;
                                                                                qd qdVar42 = ea6Var3.U;
                                                                                if (qdVar42 != null) {
                                                                                    qdVar42.dismiss();
                                                                                }
                                                                                if (tL_error2 != null) {
                                                                                    rj.r0(ea6Var3, null, tL_error2.text, null);
                                                                                    break;
                                                                                } else {
                                                                                    if (tLObject2 instanceof TLRPC.TL_messages_exportedChatInvite) {
                                                                                        ea6Var3.e = (TLRPC.TL_chatInviteExported) ((TLRPC.TL_messages_exportedChatInvite) tLObject2).invite;
                                                                                    }
                                                                                    da6 da6Var2 = ea6Var3.T;
                                                                                    if (da6Var2 != null) {
                                                                                        da6Var2.b(ea6Var3.e, tLObject2);
                                                                                    }
                                                                                    ea6Var3.finishFragment();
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
                                                ea6Var.finishFragment();
                                                break;
                                            }
                                        } else {
                                            tL_chatInviteExported = ea6Var.e;
                                            z3 = z2;
                                            if (tL_chatInviteExported.usage_limit != 0) {
                                                tL_messages_editExportedChatInvite.flags |= 2;
                                                tL_messages_editExportedChatInvite.usage_limit = 0;
                                                z3 = true;
                                            }
                                            z4 = tL_chatInviteExported.request_needed;
                                            ba6Var = ea6Var.f;
                                            if (z4 != (ba6Var == null && ba6Var.e.h)) {
                                            }
                                            obj = ea6Var.L.getText().toString();
                                            z5 = z3;
                                            if (!TextUtils.equals(ea6Var.e.title, obj)) {
                                            }
                                            if (!z5) {
                                            }
                                        }
                                    }
                                }
                                j = 0;
                                z = ea6Var.a;
                                if (z) {
                                }
                            }
                        }
                    }
                } else {
                    ea6Var.finishFragment();
                    pl.v1(ea6Var.G);
                    break;
                }
                break;
            case 3:
                if (i == -1) {
                    ((zc6) obj2).finishFragment();
                    break;
                }
                break;
            case 4:
                fh6 fh6Var = (fh6) obj2;
                if (i != -1) {
                    if (i == 1) {
                        fh6Var.b0();
                        break;
                    }
                } else if (fh6Var.onBackPressed(true)) {
                    fh6Var.finishFragment();
                    break;
                }
                break;
            case 5:
                dm6 dm6Var = (dm6) obj2;
                if (i != 1) {
                    if (i == -1 && dm6Var.onBackPressed(true)) {
                        dm6Var.finishFragment();
                        break;
                    }
                } else {
                    dm6Var.D1();
                    break;
                }
                break;
            case 6:
                if (i == -1) {
                    ((gm6) obj2).finishFragment();
                    break;
                }
                break;
            case 7:
                if (i == -1) {
                    ((no6) obj2).finishFragment();
                    break;
                }
                break;
            case 8:
                pq6 pq6Var = (pq6) obj2;
                if (i != -1) {
                    if (i == 10) {
                        oq6 oq6Var = pq6Var.S;
                        oq6Var.r1(oq6Var.getClosestTab(), false);
                        break;
                    }
                } else if (!pq6Var.S.F(true)) {
                    pq6Var.finishFragment();
                    break;
                }
                break;
            case 9:
                if (i == -1) {
                    ((pv0) obj2).finishFragment();
                    break;
                }
                break;
            case 10:
                nb7 nb7Var = (nb7) obj2;
                if (i != -1) {
                    if (i == 1) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", nb7Var.b);
                        nb7Var.presentFragment(new c9b(bundle));
                        break;
                    }
                } else {
                    nb7Var.finishFragment();
                    break;
                }
                break;
            case 11:
                lr7 lr7Var = (lr7) obj2;
                if (i != 1) {
                    if (i == -1) {
                        lr7Var.presentFragment(new ls7(new qj4((Object) lr7Var, (byte) 19)));
                        break;
                    }
                } else {
                    lr7Var.I1(!lr7Var.U, false);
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
                b08 b08Var = (b08) obj2;
                if (i != -1) {
                    if (i == 1) {
                        b08Var.i0();
                        break;
                    }
                } else if (b08Var.onBackPressed(true)) {
                    b08Var.finishFragment();
                    break;
                }
                break;
            case 15:
                if (i == -1) {
                    ((d08) obj2).finishFragment();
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
                ee8 ee8Var = (ee8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            ee8Var.Z(null);
                            break;
                        }
                    } else if (ee8Var.Y != null) {
                        ee8Var.finishFragment(false);
                        ee8Var.Y.G();
                        break;
                    }
                } else {
                    ee8Var.finishFragment();
                    break;
                }
                break;
            case 19:
                oe8 oe8Var = (oe8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        if (oe8Var.c != null && !oe8Var.f) {
                            ne8 ne8Var = oe8Var.d;
                            float f = ne8Var.f - ne8Var.y;
                            float f2 = ne8Var.w;
                            float f3 = f / f2;
                            float f4 = (ne8Var.h - ne8Var.E) / ne8Var.x;
                            float f5 = ne8Var.d / f2;
                            float f6 = ne8Var.e / f2;
                            oe8 oe8Var2 = ne8Var.I;
                            int width = (int) (f3 * oe8Var2.a.getWidth());
                            int height = (int) (f4 * oe8Var2.a.getHeight());
                            int width2 = (int) (f5 * oe8Var2.a.getWidth());
                            int width3 = (int) (f6 * oe8Var2.a.getWidth());
                            int i4 = width < 0 ? 0 : width;
                            int i5 = height < 0 ? 0 : height;
                            if (i4 + width2 > oe8Var2.a.getWidth()) {
                                width2 = oe8Var2.a.getWidth() - i4;
                            }
                            int i6 = width2;
                            if (i5 + width3 > oe8Var2.a.getHeight()) {
                                width3 = oe8Var2.a.getHeight() - i5;
                            }
                            int i7 = width3;
                            try {
                                bitmap = Bitmap.createBitmap(oe8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                            } catch (Throwable th) {
                                ef4.g(th, true);
                                System.gc();
                                try {
                                    bitmap = Bitmap.createBitmap(oe8Var2.a, i4, i5, i6, i7, (Matrix) null, false);
                                } catch (Throwable th2) {
                                    ef4.g(th2, true);
                                    bitmap = null;
                                }
                            }
                            if (bitmap == oe8Var.a) {
                                oe8Var.e = true;
                            }
                            oe8Var.c.r(false, bitmap, null);
                            oe8Var.f = true;
                        }
                        oe8Var.finishFragment();
                        break;
                    }
                } else {
                    oe8Var.finishFragment();
                    break;
                }
                break;
            case 20:
                sf8 sf8Var = (sf8) obj2;
                if (i != -1) {
                    if (i != 1) {
                        if (i == 2) {
                            qf8 qf8Var = sf8Var.t0;
                            if (qf8Var != null) {
                                qf8Var.p();
                            }
                            sf8Var.finishFragment();
                            break;
                        }
                    } else {
                        boolean z10 = sf8Var.Z;
                        sf8Var.Z = !z10;
                        td9 td9Var = sf8Var.L;
                        if (z10) {
                            td9Var.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(50.0f));
                        } else {
                            td9Var.setPadding(0, 0, 0, pl.M(48.0f));
                        }
                        sf8Var.L.G0();
                        sf8Var.N.g1(0, 0);
                        sf8Var.M.f();
                        break;
                    }
                } else {
                    sf8Var.finishFragment();
                    break;
                }
                break;
            case 21:
                if (i == -1) {
                    ((ag8) obj2).finishFragment();
                    break;
                }
                break;
            case 22:
                if (i == -1 && (runnable = ((wj8) obj2).r) != null) {
                    pl.e3(runnable);
                    break;
                }
                break;
            case 23:
                if (i == -1) {
                    ((jp8) obj2).dismiss();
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
                xp8 xp8Var = (xp8) obj2;
                if (i != -1) {
                    if (i == 1) {
                        xp8Var.d0();
                        break;
                    }
                } else if (xp8Var.onBackPressed(true)) {
                    xp8Var.finishFragment();
                    break;
                }
                break;
            case 26:
                if (i == -1) {
                    ((mr8) obj2).dismiss();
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
