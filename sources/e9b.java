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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class e9b {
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
        qh7.s1(uic.t0).j4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final TLRPC.ChatFull chatFull, final l9b l9bVar, final wd[] wdVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        qh7.s1(uic.t0).j4(this.a, false, false);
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
                if (j == uic.h(uic.t0).n && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
            }
        }
        f10.s("StatisticOpenProfile", 2131744495, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(fg6.M0(2131744493, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (wdVarArr[0] == null) {
                    wd wdVar = new wd(3, null, l9bVar.getFragmentView().getContext());
                    wdVarArr[0] = wdVar;
                    wdVar.t(300L);
                }
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant.channel = qh7.s1(uic.t0).h1(chatFull.id);
                tL_channels_getParticipant.participant = qh7.n1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(uic.t0).sendRequest(tL_channels_getParticipant, new RequestDelegate(this) { // from class: z8b
                    public final /* synthetic */ e9b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b2 = 0;
                                final e9b e9bVar = this.b;
                                final l9b l9bVar2 = l9bVar;
                                final wd[] wdVarArr2 = wdVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                ul.e3(new Runnable() { // from class: b9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        TLRPC.ChatFull chatFull3 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        wd[] wdVarArr3 = wdVarArr2;
                                        l9b l9bVar3 = l9bVar2;
                                        e9b e9bVar2 = e9bVar;
                                        switch (b3) {
                                            case 0:
                                                if (!l9bVar3.isFinishing() && l9bVar3.getFragmentView() != null && wdVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        e9bVar2.c(chatFull3, l9bVar3, wdVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = e9bVar2.a.id;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        e9bVar2.c(chatFull3, l9bVar3, wdVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!l9bVar3.isFinishing() && l9bVar3.getFragmentView() != null && wdVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        e9bVar2.c(chatFull3, l9bVar3, wdVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = uic.h(uic.t0).n;
                                                        chatFull3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        e9bVar2.c(chatFull3, l9bVar3, wdVarArr3, true);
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
                                final e9b e9bVar2 = this.b;
                                final l9b l9bVar3 = l9bVar;
                                final wd[] wdVarArr3 = wdVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                ul.e3(new Runnable() { // from class: b9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        wd[] wdVarArr32 = wdVarArr3;
                                        l9b l9bVar32 = l9bVar3;
                                        e9b e9bVar22 = e9bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!l9bVar32.isFinishing() && l9bVar32.getFragmentView() != null && wdVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = e9bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!l9bVar32.isFinishing() && l9bVar32.getFragmentView() != null && wdVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = uic.h(uic.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, true);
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
                if (wdVarArr[0] == null) {
                    wd wdVar2 = new wd(3, null, l9bVar.getFragmentView().getContext());
                    wdVarArr[0] = wdVar2;
                    wdVar2.t(300L);
                }
                TLRPC.TL_channels_getParticipant tL_channels_getParticipant2 = new TLRPC.TL_channels_getParticipant();
                tL_channels_getParticipant2.channel = qh7.s1(uic.t0).h1(chatFull.id);
                tL_channels_getParticipant2.participant = qh7.s1(uic.t0).j1(uic.h(uic.t0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(uic.t0).sendRequest(tL_channels_getParticipant2, new RequestDelegate(this) { // from class: z8b
                    public final /* synthetic */ e9b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 0;
                                final e9b e9bVar = this.b;
                                final l9b l9bVar2 = l9bVar;
                                final wd[] wdVarArr2 = wdVarArr;
                                final TLRPC.ChatFull chatFull2 = chatFull;
                                ul.e3(new Runnable() { // from class: b9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        TLRPC.ChatFull chatFull32 = chatFull2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        wd[] wdVarArr32 = wdVarArr2;
                                        l9b l9bVar32 = l9bVar2;
                                        e9b e9bVar22 = e9bVar;
                                        switch (b32) {
                                            case 0:
                                                if (!l9bVar32.isFinishing() && l9bVar32.getFragmentView() != null && wdVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = e9bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!l9bVar32.isFinishing() && l9bVar32.getFragmentView() != null && wdVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = uic.h(uic.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, true);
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
                                final e9b e9bVar2 = this.b;
                                final l9b l9bVar3 = l9bVar;
                                final wd[] wdVarArr3 = wdVarArr;
                                final TLRPC.ChatFull chatFull3 = chatFull;
                                ul.e3(new Runnable() { // from class: b9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        TLRPC.ChatFull chatFull32 = chatFull3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        wd[] wdVarArr32 = wdVarArr3;
                                        l9b l9bVar32 = l9bVar3;
                                        e9b e9bVar22 = e9bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!l9bVar32.isFinishing() && l9bVar32.getFragmentView() != null && wdVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = e9bVar22.a.id;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!l9bVar32.isFinishing() && l9bVar32.getFragmentView() != null && wdVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((TLRPC.TL_channels_channelParticipant) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = uic.h(uic.t0).n;
                                                        chatFull32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        e9bVar22.c(chatFull32, l9bVar32, wdVarArr32, true);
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
        wd wdVar3 = wdVarArr[0];
        if (wdVar3 != null) {
            wdVar3.dismiss();
            wdVarArr[0] = null;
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
                    i = 2131745220;
                } else {
                    str = "EditAdminRights";
                    i = 2131751262;
                }
                arrayList2.add(fg6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(l9bVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = ul.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: a9b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        e9b e9bVar = e9b.this;
                        TLRPC.ChatFull chatFull2 = chatFull;
                        l9b l9bVar2 = l9bVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                e9bVar.b(l9bVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", chatFull2.id);
                            bundle.putLong("search_from_user_id", e9bVar.a.id);
                            l9bVar2.presentFragment(new gw1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = e9bVar.a.id;
                        long j3 = chatFull2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        c9b c9bVar = new c9b(e9bVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, l9bVar2);
                        c9bVar.Y0 = new d9b(tL_chatChannelParticipant4, z5, zArr);
                        l9bVar2.presentFragment(c9bVar);
                    }
                };
                wd wdVar4 = alertDialog$Builder.a;
                wdVar4.Q = charSequenceArr;
                wdVar4.R = iArr;
                wdVar4.N = onClickListener;
                l9bVar.showDialog(wdVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(l9bVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = ul.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: a9b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                e9b e9bVar = e9b.this;
                TLRPC.ChatFull chatFull2 = chatFull;
                l9b l9bVar2 = l9bVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        e9bVar.b(l9bVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chatFull2.id);
                    bundle.putLong("search_from_user_id", e9bVar.a.id);
                    l9bVar2.presentFragment(new gw1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = e9bVar.a.id;
                long j3 = chatFull2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                c9b c9bVar = new c9b(e9bVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, l9bVar2);
                c9bVar.Y0 = new d9b(tL_chatChannelParticipant4, z5, zArr);
                l9bVar2.presentFragment(c9bVar);
            }
        };
        wd wdVar42 = alertDialog$Builder2.a;
        wdVar42.Q = charSequenceArr2;
        wdVar42.R = iArr2;
        wdVar42.N = onClickListener2;
        l9bVar.showDialog(wdVar42);
    }
}
