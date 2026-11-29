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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j4b {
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
        ye7.t1(aec.t0).j4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final TLRPC.ChatFull chatFull, final q4b q4bVar, final ie[] ieVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        ye7.t1(aec.t0).j4(this.a, false, false);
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
                if (j == aec.h(aec.t0).n && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
            }
        }
        b10.s("StatisticOpenProfile", 2131744521, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(nd6.M0(2131744519, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (ieVarArr[0] == null) {
                    ie ieVar = new ie(3, null, q4bVar.getFragmentView().getContext());
                    ieVarArr[0] = ieVar;
                    ieVar.q(300L);
                }
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = ye7.t1(aec.t0).i1(chatFull.id);
                tL_channels_getParticipant.participant = ye7.o1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(aec.t0).sendRequest(tL_channels_getParticipant, new RequestDelegate(this) { // from class: e4b
                    public final /* synthetic */ j4b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b2 = 0;
                                final j4b j4bVar = this.b;
                                final q4b q4bVar2 = q4bVar;
                                final ie[] ieVarArr2 = ieVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                hm.c3(new Runnable() { // from class: g4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.ChatFull chatFull3 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ie[] ieVarArr3 = ieVarArr2;
                                        q4b q4bVar3 = q4bVar2;
                                        j4b j4bVar2 = j4bVar;
                                        switch (b3) {
                                            case 0:
                                                if (!q4bVar3.isFinishing() && q4bVar3.getFragmentView() != null && ieVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        j4bVar2.c(chatFull3, q4bVar3, ieVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = j4bVar2.a.id;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        j4bVar2.c(chatFull3, q4bVar3, ieVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!q4bVar3.isFinishing() && q4bVar3.getFragmentView() != null && ieVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        j4bVar2.c(chatFull3, q4bVar3, ieVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = aec.h(aec.t0).n;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        j4bVar2.c(chatFull3, q4bVar3, ieVarArr3, true);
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
                                final j4b j4bVar2 = this.b;
                                final q4b q4bVar3 = q4bVar;
                                final ie[] ieVarArr3 = ieVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                hm.c3(new Runnable() { // from class: g4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ie[] ieVarArr32 = ieVarArr3;
                                        q4b q4bVar32 = q4bVar3;
                                        j4b j4bVar22 = j4bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!q4bVar32.isFinishing() && q4bVar32.getFragmentView() != null && ieVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = j4bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!q4bVar32.isFinishing() && q4bVar32.getFragmentView() != null && ieVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = aec.h(aec.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, true);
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
                if (ieVarArr[0] == null) {
                    ie ieVar2 = new ie(3, null, q4bVar.getFragmentView().getContext());
                    ieVarArr[0] = ieVar2;
                    ieVar2.q(300L);
                }
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant2.channel = ye7.t1(aec.t0).i1(chatFull.id);
                tL_channels_getParticipant2.participant = ye7.t1(aec.t0).k1(aec.h(aec.t0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(aec.t0).sendRequest(tL_channels_getParticipant2, new RequestDelegate(this) { // from class: e4b
                    public final /* synthetic */ j4b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 0;
                                final j4b j4bVar = this.b;
                                final q4b q4bVar2 = q4bVar;
                                final ie[] ieVarArr2 = ieVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                hm.c3(new Runnable() { // from class: g4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        TLRPC.ChatFull chatFull32 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ie[] ieVarArr32 = ieVarArr2;
                                        q4b q4bVar32 = q4bVar2;
                                        j4b j4bVar22 = j4bVar;
                                        switch (b32) {
                                            case 0:
                                                if (!q4bVar32.isFinishing() && q4bVar32.getFragmentView() != null && ieVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = j4bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!q4bVar32.isFinishing() && q4bVar32.getFragmentView() != null && ieVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = aec.h(aec.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, true);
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
                                final j4b j4bVar2 = this.b;
                                final q4b q4bVar3 = q4bVar;
                                final ie[] ieVarArr3 = ieVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                hm.c3(new Runnable() { // from class: g4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ie[] ieVarArr32 = ieVarArr3;
                                        q4b q4bVar32 = q4bVar3;
                                        j4b j4bVar22 = j4bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!q4bVar32.isFinishing() && q4bVar32.getFragmentView() != null && ieVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = j4bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!q4bVar32.isFinishing() && q4bVar32.getFragmentView() != null && ieVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = aec.h(aec.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        j4bVar22.c(chatFull32, q4bVar32, ieVarArr32, true);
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
        ie ieVar3 = ieVarArr[0];
        if (ieVar3 != null) {
            ieVar3.dismiss();
            ieVarArr[0] = null;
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
                    i = 2131745243;
                } else {
                    str = "EditAdminRights";
                    i = 2131751237;
                }
                arrayList2.add(nd6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q4bVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = hm.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: f4b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        j4b j4bVar = j4b.this;
                        TLRPC.ChatFull chatFull2 = chatFull;
                        q4b q4bVar2 = q4bVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                j4bVar.b(q4bVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatFull2.id);
                            bundle.putLong("search_from_user_id", j4bVar.a.id);
                            q4bVar2.presentFragment(new zv1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = j4bVar.a.id;
                        long j3 = chatFull2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        h4b h4bVar = new h4b(j4bVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, q4bVar2);
                        h4bVar.Y0 = new i4b(tL_chatChannelParticipant4, z5, zArr);
                        q4bVar2.presentFragment(h4bVar);
                    }
                };
                ie ieVar4 = alertDialog$Builder.a;
                ieVar4.Q = charSequenceArr;
                ieVar4.R = iArr;
                ieVar4.N = onClickListener;
                q4bVar.showDialog(ieVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(q4bVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = hm.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: f4b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                j4b j4bVar = j4b.this;
                TLRPC.ChatFull chatFull2 = chatFull;
                q4b q4bVar2 = q4bVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        j4bVar.b(q4bVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chatFull2.id);
                    bundle.putLong("search_from_user_id", j4bVar.a.id);
                    q4bVar2.presentFragment(new zv1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = j4bVar.a.id;
                long j3 = chatFull2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                h4b h4bVar = new h4b(j4bVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, q4bVar2);
                h4bVar.Y0 = new i4b(tL_chatChannelParticipant4, z5, zArr);
                q4bVar2.presentFragment(h4bVar);
            }
        };
        ie ieVar42 = alertDialog$Builder2.a;
        ieVar42.Q = charSequenceArr2;
        ieVar42.R = iArr2;
        ieVar42.N = onClickListener2;
        q4bVar.showDialog(ieVar42);
    }
}
