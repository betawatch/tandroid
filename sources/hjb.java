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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class hjb {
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
        ep7.s1(ztc.w0).j4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final TLRPC.ChatFull chatFull, final njb njbVar, final ee[] eeVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        ep7.s1(ztc.w0).j4(this.a, false, false);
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
                if (j == ztc.h(ztc.w0).n && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
            }
        }
        y40.t("StatisticOpenProfile", 2131744420, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(on6.M0(2131744418, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (eeVarArr[0] == null) {
                    ee eeVar = new ee(3, null, njbVar.getFragmentView().getContext());
                    eeVarArr[0] = eeVar;
                    eeVar.r(300L);
                }
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = ep7.s1(ztc.w0).h1(chatFull.id);
                tL_channels_getParticipant.participant = ep7.n1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_channels_getParticipant, new RequestDelegate(this) { // from class: cjb
                    public final /* synthetic */ hjb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b2 = 0;
                                final hjb hjbVar = this.b;
                                final njb njbVar2 = njbVar;
                                final ee[] eeVarArr2 = eeVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                cm.f3(new Runnable() { // from class: ejb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.ChatFull chatFull3 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ee[] eeVarArr3 = eeVarArr2;
                                        njb njbVar3 = njbVar2;
                                        hjb hjbVar2 = hjbVar;
                                        switch (b3) {
                                            case 0:
                                                if (!njbVar3.isFinishing() && njbVar3.getFragmentView() != null && eeVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        hjbVar2.c(chatFull3, njbVar3, eeVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = hjbVar2.a.id;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        hjbVar2.c(chatFull3, njbVar3, eeVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!njbVar3.isFinishing() && njbVar3.getFragmentView() != null && eeVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        hjbVar2.c(chatFull3, njbVar3, eeVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = ztc.h(ztc.w0).n;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        hjbVar2.c(chatFull3, njbVar3, eeVarArr3, true);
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
                                final hjb hjbVar2 = this.b;
                                final njb njbVar3 = njbVar;
                                final ee[] eeVarArr3 = eeVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                cm.f3(new Runnable() { // from class: ejb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ee[] eeVarArr32 = eeVarArr3;
                                        njb njbVar32 = njbVar3;
                                        hjb hjbVar22 = hjbVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!njbVar32.isFinishing() && njbVar32.getFragmentView() != null && eeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = hjbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!njbVar32.isFinishing() && njbVar32.getFragmentView() != null && eeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = ztc.h(ztc.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, true);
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
                if (eeVarArr[0] == null) {
                    ee eeVar2 = new ee(3, null, njbVar.getFragmentView().getContext());
                    eeVarArr[0] = eeVar2;
                    eeVar2.r(300L);
                }
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant2.channel = ep7.s1(ztc.w0).h1(chatFull.id);
                tL_channels_getParticipant2.participant = ep7.s1(ztc.w0).j1(ztc.h(ztc.w0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(ztc.w0).sendRequest(tL_channels_getParticipant2, new RequestDelegate(this) { // from class: cjb
                    public final /* synthetic */ hjb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 0;
                                final hjb hjbVar = this.b;
                                final njb njbVar2 = njbVar;
                                final ee[] eeVarArr2 = eeVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                cm.f3(new Runnable() { // from class: ejb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        TLRPC.ChatFull chatFull32 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ee[] eeVarArr32 = eeVarArr2;
                                        njb njbVar32 = njbVar2;
                                        hjb hjbVar22 = hjbVar;
                                        switch (b32) {
                                            case 0:
                                                if (!njbVar32.isFinishing() && njbVar32.getFragmentView() != null && eeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = hjbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!njbVar32.isFinishing() && njbVar32.getFragmentView() != null && eeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = ztc.h(ztc.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, true);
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
                                final hjb hjbVar2 = this.b;
                                final njb njbVar3 = njbVar;
                                final ee[] eeVarArr3 = eeVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                cm.f3(new Runnable() { // from class: ejb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ee[] eeVarArr32 = eeVarArr3;
                                        njb njbVar32 = njbVar3;
                                        hjb hjbVar22 = hjbVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!njbVar32.isFinishing() && njbVar32.getFragmentView() != null && eeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = hjbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!njbVar32.isFinishing() && njbVar32.getFragmentView() != null && eeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = ztc.h(ztc.w0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        hjbVar22.c(chatFull32, njbVar32, eeVarArr32, true);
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
        ee eeVar3 = eeVarArr[0];
        if (eeVar3 != null) {
            eeVar3.dismiss();
            eeVarArr[0] = null;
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
                    i = 2131745145;
                } else {
                    str = "EditAdminRights";
                    i = 2131751263;
                }
                arrayList2.add(on6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(njbVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = cm.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: djb
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        hjb hjbVar = hjb.this;
                        TLRPC.ChatFull chatFull2 = chatFull;
                        njb njbVar2 = njbVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                hjbVar.b(njbVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatFull2.id);
                            bundle.putLong("search_from_user_id", hjbVar.a.id);
                            njbVar2.presentFragment(new zw1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = hjbVar.a.id;
                        long j3 = chatFull2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        fjb fjbVar = new fjb(hjbVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, njbVar2);
                        fjbVar.b1 = new gjb(tL_chatChannelParticipant4, z5, zArr);
                        njbVar2.presentFragment(fjbVar);
                    }
                };
                ee eeVar4 = alertDialog$Builder.a;
                eeVar4.T = charSequenceArr;
                eeVar4.U = iArr;
                eeVar4.Q = onClickListener;
                njbVar.showDialog(eeVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(njbVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = cm.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: djb
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                hjb hjbVar = hjb.this;
                TLRPC.ChatFull chatFull2 = chatFull;
                njb njbVar2 = njbVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        hjbVar.b(njbVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chatFull2.id);
                    bundle.putLong("search_from_user_id", hjbVar.a.id);
                    njbVar2.presentFragment(new zw1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = hjbVar.a.id;
                long j3 = chatFull2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                fjb fjbVar = new fjb(hjbVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, njbVar2);
                fjbVar.b1 = new gjb(tL_chatChannelParticipant4, z5, zArr);
                njbVar2.presentFragment(fjbVar);
            }
        };
        ee eeVar42 = alertDialog$Builder2.a;
        eeVar42.T = charSequenceArr2;
        eeVar42.U = iArr2;
        eeVar42.Q = onClickListener2;
        njbVar.showDialog(eeVar42);
    }
}
