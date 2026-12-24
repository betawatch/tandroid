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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class idb {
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
        pk7.u1(znc.t0).l4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final TLRPC.ChatFull chatFull, final pdb pdbVar, final de[] deVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        pk7.u1(znc.t0).l4(this.a, false, false);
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
                if (j == znc.h(znc.t0).n && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
            }
        }
        o40.t("StatisticOpenProfile", 2131744377, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(wi6.M0(2131744375, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (deVarArr[0] == null) {
                    de deVar = new de(3, null, pdbVar.getFragmentView().getContext());
                    deVarArr[0] = deVar;
                    deVar.r(300L);
                }
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant.channel = pk7.u1(znc.t0).h1(chatFull.id);
                tLMethod_channels_getParticipant.participant = pk7.p1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_channels_getParticipant, new RequestDelegate(this) { // from class: ddb
                    public final /* synthetic */ idb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b2 = 0;
                                final idb idbVar = this.b;
                                final pdb pdbVar2 = pdbVar;
                                final de[] deVarArr2 = deVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                bm.g3(new Runnable() { // from class: fdb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.ChatFull chatFull3 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        de[] deVarArr3 = deVarArr2;
                                        pdb pdbVar3 = pdbVar2;
                                        idb idbVar2 = idbVar;
                                        switch (b3) {
                                            case 0:
                                                if (!pdbVar3.isFinishing() && pdbVar3.getFragmentView() != null && deVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        idbVar2.c(chatFull3, pdbVar3, deVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = idbVar2.a.id;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        idbVar2.c(chatFull3, pdbVar3, deVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!pdbVar3.isFinishing() && pdbVar3.getFragmentView() != null && deVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        idbVar2.c(chatFull3, pdbVar3, deVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = znc.h(znc.t0).n;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        idbVar2.c(chatFull3, pdbVar3, deVarArr3, true);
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
                                final idb idbVar2 = this.b;
                                final pdb pdbVar3 = pdbVar;
                                final de[] deVarArr3 = deVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                bm.g3(new Runnable() { // from class: fdb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        de[] deVarArr32 = deVarArr3;
                                        pdb pdbVar32 = pdbVar3;
                                        idb idbVar22 = idbVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!pdbVar32.isFinishing() && pdbVar32.getFragmentView() != null && deVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = idbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!pdbVar32.isFinishing() && pdbVar32.getFragmentView() != null && deVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = znc.h(znc.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, true);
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
                if (deVarArr[0] == null) {
                    de deVar2 = new de(3, null, pdbVar.getFragmentView().getContext());
                    deVarArr[0] = deVar2;
                    deVar2.r(300L);
                }
                TLMethod_channels_getParticipant tLMethod_channels_getParticipant2 = new TLMethod_channels_getParticipant();
                tLMethod_channels_getParticipant2.channel = pk7.u1(znc.t0).h1(chatFull.id);
                tLMethod_channels_getParticipant2.participant = pk7.u1(znc.t0).l1(znc.h(znc.t0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_channels_getParticipant2, new RequestDelegate(this) { // from class: ddb
                    public final /* synthetic */ idb b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 0;
                                final idb idbVar = this.b;
                                final pdb pdbVar2 = pdbVar;
                                final de[] deVarArr2 = deVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                bm.g3(new Runnable() { // from class: fdb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        TLRPC.ChatFull chatFull32 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        de[] deVarArr32 = deVarArr2;
                                        pdb pdbVar32 = pdbVar2;
                                        idb idbVar22 = idbVar;
                                        switch (b32) {
                                            case 0:
                                                if (!pdbVar32.isFinishing() && pdbVar32.getFragmentView() != null && deVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = idbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!pdbVar32.isFinishing() && pdbVar32.getFragmentView() != null && deVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = znc.h(znc.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, true);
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
                                final idb idbVar2 = this.b;
                                final pdb pdbVar3 = pdbVar;
                                final de[] deVarArr3 = deVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                bm.g3(new Runnable() { // from class: fdb
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        de[] deVarArr32 = deVarArr3;
                                        pdb pdbVar32 = pdbVar3;
                                        idb idbVar22 = idbVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!pdbVar32.isFinishing() && pdbVar32.getFragmentView() != null && deVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = idbVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!pdbVar32.isFinishing() && pdbVar32.getFragmentView() != null && deVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = znc.h(znc.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        idbVar22.c(chatFull32, pdbVar32, deVarArr32, true);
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
        de deVar3 = deVarArr[0];
        if (deVar3 != null) {
            deVar3.dismiss();
            deVarArr[0] = null;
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
                    i = 2131745131;
                } else {
                    str = "EditAdminRights";
                    i = 2131751260;
                }
                arrayList2.add(wi6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdbVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = bm.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: edb
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        idb idbVar = idb.this;
                        TLRPC.ChatFull chatFull2 = chatFull;
                        pdb pdbVar2 = pdbVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                idbVar.b(pdbVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatFull2.id);
                            bundle.putLong("search_from_user_id", idbVar.a.id);
                            pdbVar2.presentFragment(new zv1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = idbVar.a.id;
                        long j3 = chatFull2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        gdb gdbVar = new gdb(idbVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, pdbVar2);
                        gdbVar.Y0 = new hdb(tL_chatChannelParticipant4, z5, zArr);
                        pdbVar2.presentFragment(gdbVar);
                    }
                };
                de deVar4 = alertDialog$Builder.a;
                deVar4.Q = charSequenceArr;
                deVar4.R = iArr;
                deVar4.N = onClickListener;
                pdbVar.showDialog(deVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(pdbVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = bm.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: edb
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                idb idbVar = idb.this;
                TLRPC.ChatFull chatFull2 = chatFull;
                pdb pdbVar2 = pdbVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        idbVar.b(pdbVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chatFull2.id);
                    bundle.putLong("search_from_user_id", idbVar.a.id);
                    pdbVar2.presentFragment(new zv1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = idbVar.a.id;
                long j3 = chatFull2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                gdb gdbVar = new gdb(idbVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, pdbVar2);
                gdbVar.Y0 = new hdb(tL_chatChannelParticipant4, z5, zArr);
                pdbVar2.presentFragment(gdbVar);
            }
        };
        de deVar42 = alertDialog$Builder2.a;
        deVar42.Q = charSequenceArr2;
        deVar42.R = iArr2;
        deVar42.N = onClickListener2;
        pdbVar.showDialog(deVar42);
    }
}
