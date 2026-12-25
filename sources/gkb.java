// default package

import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getParticipant;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class gkb {
    public TLRPC.User a;
    public String b;

    public static TLRPC.User a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TLRPC.User user = (TLRPC.User) obj;
            if (user.id == j) {
                return user;
            }
        }
        return null;
    }

    public final void b(e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a.id);
        cq7.w1(yuc.w0).o4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final TLRPC.ChatFull chatFull, final mkb mkbVar, final ef[] efVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        cq7.w1(yuc.w0).o4(this.a, false, false);
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!z || (arrayList = chatFull.participants.participants) == null) {
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
        } else {
            int size2 = arrayList.size();
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
            for (int i2 = 0; i2 < size2; i2++) {
                TLRPC.ChatParticipant chatParticipant = chatFull.participants.participants.get(i2);
                long j = chatParticipant.user_id;
                if (j == this.a.id && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
                if (j == yuc.h(yuc.w0).n && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
            }
        }
        y50.t("StatisticOpenProfile", 2131744349, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(uo6.M0(2131744347, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (efVarArr[0] == null) {
                    ef efVar = new ef(3, null, mkbVar.getFragmentView().getContext());
                    efVarArr[0] = efVar;
                    efVar.r(300L);
                }
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant.channel = cq7.w1(yuc.w0).j1(chatFull.id);
                tLMethod_channels_getParticipant.participant = cq7.r1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_channels_getParticipant, new RequestDelegate(this) { // from class: bkb
                    public final /* synthetic */ gkb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b2 = 0;
                                final gkb gkbVar = this.b;
                                final mkb mkbVar2 = mkbVar;
                                final ef[] efVarArr2 = efVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                cn.g3(new Runnable() { // from class: dkb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.ChatFull chatFull3 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ef[] efVarArr3 = efVarArr2;
                                        mkb mkbVar3 = mkbVar2;
                                        gkb gkbVar2 = gkbVar;
                                        switch (b3) {
                                            case 0:
                                                if (!mkbVar3.isFinishing() && mkbVar3.getFragmentView() != null && efVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        gkbVar2.c(chatFull3, mkbVar3, efVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = gkbVar2.a.id;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        gkbVar2.c(chatFull3, mkbVar3, efVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!mkbVar3.isFinishing() && mkbVar3.getFragmentView() != null && efVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        gkbVar2.c(chatFull3, mkbVar3, efVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = yuc.h(yuc.w0).n;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        gkbVar2.c(chatFull3, mkbVar3, efVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b3 = 1;
                                final gkb gkbVar2 = this.b;
                                final mkb mkbVar3 = mkbVar;
                                final ef[] efVarArr3 = efVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                cn.g3(new Runnable() { // from class: dkb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ef[] efVarArr32 = efVarArr3;
                                        mkb mkbVar32 = mkbVar3;
                                        gkb gkbVar22 = gkbVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!mkbVar32.isFinishing() && mkbVar32.getFragmentView() != null && efVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = gkbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!mkbVar32.isFinishing() && mkbVar32.getFragmentView() != null && efVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = yuc.h(yuc.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
            if (tL_chatChannelParticipant2 == null) {
                if (efVarArr[0] == null) {
                    ef efVar2 = new ef(3, null, mkbVar.getFragmentView().getContext());
                    efVarArr[0] = efVar2;
                    efVar2.r(300L);
                }
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant2 = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant2.channel = cq7.w1(yuc.w0).j1(chatFull.id);
                tLMethod_channels_getParticipant2.participant = cq7.w1(yuc.w0).n1(yuc.h(yuc.w0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_channels_getParticipant2, new RequestDelegate(this) { // from class: bkb
                    public final /* synthetic */ gkb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 0;
                                final gkb gkbVar = this.b;
                                final mkb mkbVar2 = mkbVar;
                                final ef[] efVarArr2 = efVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                cn.g3(new Runnable() { // from class: dkb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        TLRPC.ChatFull chatFull32 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ef[] efVarArr32 = efVarArr2;
                                        mkb mkbVar32 = mkbVar2;
                                        gkb gkbVar22 = gkbVar;
                                        switch (b32) {
                                            case 0:
                                                if (!mkbVar32.isFinishing() && mkbVar32.getFragmentView() != null && efVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = gkbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!mkbVar32.isFinishing() && mkbVar32.getFragmentView() != null && efVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = yuc.h(yuc.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b3 = 1;
                                final gkb gkbVar2 = this.b;
                                final mkb mkbVar3 = mkbVar;
                                final ef[] efVarArr3 = efVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                cn.g3(new Runnable() { // from class: dkb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ef[] efVarArr32 = efVarArr3;
                                        mkb mkbVar32 = mkbVar3;
                                        gkb gkbVar22 = gkbVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!mkbVar32.isFinishing() && mkbVar32.getFragmentView() != null && efVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = gkbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!mkbVar32.isFinishing() && mkbVar32.getFragmentView() != null && efVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = yuc.h(yuc.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        gkbVar22.c(chatFull32, mkbVar32, efVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                        }
                    }
                });
                return;
            }
        }
        ef efVar3 = efVarArr[0];
        if (efVar3 != null) {
            efVar3.dismiss();
            efVarArr[0] = null;
        }
        if (tL_chatChannelParticipant2 != null && tL_chatChannelParticipant != null && tL_chatChannelParticipant2.user_id != tL_chatChannelParticipant.user_id) {
            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
            TLRPC.TL_chatAdminRights tL_chatAdminRights = tL_chatChannelParticipant2.channelParticipant.admin_rights;
            boolean z3 = tL_chatAdminRights != null && tL_chatAdminRights.add_admins;
            if (z3 && ((channelParticipant instanceof TLRPC.TL_channelParticipantCreator) || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit))) {
                z3 = false;
            }
            if (z3) {
                z2 = channelParticipant.admin_rights == null;
                if (z2) {
                    str = "SetAsAdmin";
                    i = 2131745103;
                } else {
                    str = "EditAdminRights";
                    i = 2131751227;
                }
                arrayList2.add(uo6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mkbVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = cn.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: ckb
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        gkb gkbVar = gkb.this;
                        TLRPC.ChatFull chatFull2 = chatFull;
                        mkb mkbVar2 = mkbVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                gkbVar.b(mkbVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatFull2.id);
                            bundle.putLong("search_from_user_id", gkbVar.a.id);
                            mkbVar2.presentFragment(new wx1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = gkbVar.a.id;
                        long j3 = chatFull2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        ekb ekbVar = new ekb(gkbVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, mkbVar2);
                        ekbVar.b1 = new fkb(tL_chatChannelParticipant4, z5, zArr);
                        mkbVar2.presentFragment(ekbVar);
                    }
                };
                ef efVar4 = alertDialog$Builder.a;
                efVar4.T = charSequenceArr;
                efVar4.U = iArr;
                efVar4.Q = onClickListener;
                mkbVar.showDialog(efVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(mkbVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = cn.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: ckb
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                gkb gkbVar = gkb.this;
                TLRPC.ChatFull chatFull2 = chatFull;
                mkb mkbVar2 = mkbVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        gkbVar.b(mkbVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chatFull2.id);
                    bundle.putLong("search_from_user_id", gkbVar.a.id);
                    mkbVar2.presentFragment(new wx1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = gkbVar.a.id;
                long j3 = chatFull2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                ekb ekbVar = new ekb(gkbVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, mkbVar2);
                ekbVar.b1 = new fkb(tL_chatChannelParticipant4, z5, zArr);
                mkbVar2.presentFragment(ekbVar);
            }
        };
        ef efVar42 = alertDialog$Builder2.a;
        efVar42.T = charSequenceArr2;
        efVar42.U = iArr2;
        efVar42.Q = onClickListener2;
        mkbVar.showDialog(efVar42);
    }
}
