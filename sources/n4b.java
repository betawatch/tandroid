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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class n4b {
    public s8d a;
    public String b;

    public static s8d a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            s8d s8dVar = (s8d) obj;
            if (s8dVar.id == j) {
                return s8dVar;
            }
        }
        return null;
    }

    public final void b(e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a.id);
        gg7.w1(zhf.w0).n4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final lqb lqbVar, final t4b t4bVar, final bf[] bfVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<ksb> arrayList;
        gg7.w1(zhf.w0).n4(this.a, false, false);
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!z || (arrayList = lqbVar.participants.participants) == null) {
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
        } else {
            int size2 = arrayList.size();
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
            for (int i2 = 0; i2 < size2; i2++) {
                ksb ksbVar = lqbVar.participants.participants.get(i2);
                long j = ksbVar.user_id;
                if (j == this.a.id && (ksbVar instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) ksbVar;
                }
                if (j == zhf.h(zhf.w0).n && (ksbVar instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) ksbVar;
                }
            }
        }
        c50.t("StatisticOpenProfile", 2131744314, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(rf6.M0(2131744312, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (bfVarArr[0] == null) {
                    bf bfVar = new bf(3, null, t4bVar.getFragmentView().getContext());
                    bfVarArr[0] = bfVar;
                    bfVar.r(300L);
                }
                v2e v2eVar = new v2e();
                v2eVar.channel = gg7.w1(zhf.w0).j1(lqbVar.id);
                v2eVar.participant = gg7.q1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(zhf.w0).sendRequest(v2eVar, new RequestDelegate(this) { // from class: i4b
                    public final /* synthetic */ n4b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (b) {
                            case 0:
                                final byte b2 = 1;
                                final n4b n4bVar = this.b;
                                final t4b t4bVar2 = t4bVar;
                                final bf[] bfVarArr2 = bfVarArr;
                                final lqb lqbVar2 = lqbVar;
                                pm.h3(new Runnable() { // from class: k4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        lqb lqbVar3 = lqbVar2;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        bf[] bfVarArr3 = bfVarArr2;
                                        t4b t4bVar3 = t4bVar2;
                                        n4b n4bVar2 = n4bVar;
                                        switch (b3) {
                                            case 0:
                                                if (!t4bVar3.isFinishing() && t4bVar3.getFragmentView() != null && bfVarArr3[0] != null) {
                                                    if (jxbVar2 != null) {
                                                        n4bVar2.c(lqbVar3, t4bVar3, bfVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((ghd) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = zhf.h(zhf.w0).n;
                                                        lqbVar3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        n4bVar2.c(lqbVar3, t4bVar3, bfVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!t4bVar3.isFinishing() && t4bVar3.getFragmentView() != null && bfVarArr3[0] != null) {
                                                    if (jxbVar2 != null) {
                                                        n4bVar2.c(lqbVar3, t4bVar3, bfVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((ghd) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = n4bVar2.a.id;
                                                        lqbVar3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        n4bVar2.c(lqbVar3, t4bVar3, bfVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b3 = 0;
                                final n4b n4bVar2 = this.b;
                                final t4b t4bVar3 = t4bVar;
                                final bf[] bfVarArr3 = bfVarArr;
                                final lqb lqbVar3 = lqbVar;
                                pm.h3(new Runnable() { // from class: k4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        lqb lqbVar32 = lqbVar3;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        bf[] bfVarArr32 = bfVarArr3;
                                        t4b t4bVar32 = t4bVar3;
                                        n4b n4bVar22 = n4bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!t4bVar32.isFinishing() && t4bVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (jxbVar2 != null) {
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((ghd) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = zhf.h(zhf.w0).n;
                                                        lqbVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!t4bVar32.isFinishing() && t4bVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (jxbVar2 != null) {
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((ghd) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = n4bVar22.a.id;
                                                        lqbVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, true);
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
                if (bfVarArr[0] == null) {
                    bf bfVar2 = new bf(3, null, t4bVar.getFragmentView().getContext());
                    bfVarArr[0] = bfVar2;
                    bfVar2.r(300L);
                }
                v2e v2eVar2 = new v2e();
                v2eVar2.channel = gg7.w1(zhf.w0).j1(lqbVar.id);
                v2eVar2.participant = gg7.w1(zhf.w0).n1(zhf.h(zhf.w0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(zhf.w0).sendRequest(v2eVar2, new RequestDelegate(this) { // from class: i4b
                    public final /* synthetic */ n4b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final jxb jxbVar) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 1;
                                final n4b n4bVar = this.b;
                                final t4b t4bVar2 = t4bVar;
                                final bf[] bfVarArr2 = bfVarArr;
                                final lqb lqbVar2 = lqbVar;
                                pm.h3(new Runnable() { // from class: k4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        lqb lqbVar32 = lqbVar2;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        bf[] bfVarArr32 = bfVarArr2;
                                        t4b t4bVar32 = t4bVar2;
                                        n4b n4bVar22 = n4bVar;
                                        switch (b32) {
                                            case 0:
                                                if (!t4bVar32.isFinishing() && t4bVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (jxbVar2 != null) {
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((ghd) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = zhf.h(zhf.w0).n;
                                                        lqbVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!t4bVar32.isFinishing() && t4bVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (jxbVar2 != null) {
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((ghd) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = n4bVar22.a.id;
                                                        lqbVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                        }
                                    }
                                });
                                break;
                            default:
                                final byte b3 = 0;
                                final n4b n4bVar2 = this.b;
                                final t4b t4bVar3 = t4bVar;
                                final bf[] bfVarArr3 = bfVarArr;
                                final lqb lqbVar3 = lqbVar;
                                pm.h3(new Runnable() { // from class: k4b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        lqb lqbVar32 = lqbVar3;
                                        TLObject tLObject2 = tLObject;
                                        jxb jxbVar2 = jxbVar;
                                        bf[] bfVarArr32 = bfVarArr3;
                                        t4b t4bVar32 = t4bVar3;
                                        n4b n4bVar22 = n4bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!t4bVar32.isFinishing() && t4bVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (jxbVar2 != null) {
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((ghd) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = zhf.h(zhf.w0).n;
                                                        lqbVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!t4bVar32.isFinishing() && t4bVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (jxbVar2 != null) {
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((ghd) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = n4bVar22.a.id;
                                                        lqbVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        n4bVar22.c(lqbVar32, t4bVar32, bfVarArr32, true);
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
        bf bfVar3 = bfVarArr[0];
        if (bfVar3 != null) {
            bfVar3.dismiss();
            bfVarArr[0] = null;
        }
        if (tL_chatChannelParticipant2 != null && tL_chatChannelParticipant != null && tL_chatChannelParticipant2.user_id != tL_chatChannelParticipant.user_id) {
            TLRPC.ChannelParticipant channelParticipant = tL_chatChannelParticipant.channelParticipant;
            jqb jqbVar = tL_chatChannelParticipant2.channelParticipant.admin_rights;
            boolean z3 = jqbVar != null && jqbVar.add_admins;
            if (z3 && ((channelParticipant instanceof TLRPC.TL_channelParticipantCreator) || ((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !channelParticipant.can_edit))) {
                z3 = false;
            }
            if (z3) {
                z2 = channelParticipant.admin_rights == null;
                if (z2) {
                    str = "SetAsAdmin";
                    i = 2131745070;
                } else {
                    str = "EditAdminRights";
                    i = 2131751227;
                }
                arrayList2.add(rf6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(t4bVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = pm.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: j4b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        n4b n4bVar = n4b.this;
                        lqb lqbVar2 = lqbVar;
                        t4b t4bVar2 = t4bVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                n4bVar.b(t4bVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", lqbVar2.id);
                            bundle.putLong("search_from_user_id", n4bVar.a.id);
                            t4bVar2.presentFragment(new wu1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = n4bVar.a.id;
                        long j3 = lqbVar2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        jqb jqbVar2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        l4b l4bVar = new l4b(n4bVar, j2, j3, jqbVar2, tL_chatBannedRights, str2, z5, zArr, t4bVar2);
                        l4bVar.b1 = new m4b(tL_chatChannelParticipant4, z5, zArr);
                        t4bVar2.presentFragment(l4bVar);
                    }
                };
                bf bfVar4 = alertDialog$Builder.a;
                bfVar4.T = charSequenceArr;
                bfVar4.U = iArr;
                bfVar4.Q = onClickListener;
                t4bVar.showDialog(bfVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(t4bVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = pm.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: j4b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                n4b n4bVar = n4b.this;
                lqb lqbVar2 = lqbVar;
                t4b t4bVar2 = t4bVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        n4bVar.b(t4bVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", lqbVar2.id);
                    bundle.putLong("search_from_user_id", n4bVar.a.id);
                    t4bVar2.presentFragment(new wu1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = n4bVar.a.id;
                long j3 = lqbVar2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                jqb jqbVar2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                l4b l4bVar = new l4b(n4bVar, j2, j3, jqbVar2, tL_chatBannedRights, str2, z5, zArr, t4bVar2);
                l4bVar.b1 = new m4b(tL_chatChannelParticipant4, z5, zArr);
                t4bVar2.presentFragment(l4bVar);
            }
        };
        bf bfVar42 = alertDialog$Builder2.a;
        bfVar42.T = charSequenceArr2;
        bfVar42.U = iArr2;
        bfVar42.Q = onClickListener2;
        t4bVar.showDialog(bfVar42);
    }
}
