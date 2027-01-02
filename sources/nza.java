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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nza {
    public w8d a;
    public String b;

    public static w8d a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            w8d w8dVar = (w8d) obj;
            if (w8dVar.id == j) {
                return w8dVar;
            }
        }
        return null;
    }

    public final void b(e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a.id);
        rd7.w1(yhf.w0).n4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final nlb nlbVar, final tza tzaVar, final bf[] bfVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<qnb> arrayList;
        rd7.w1(yhf.w0).n4(this.a, false, false);
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!z || (arrayList = nlbVar.participants.participants) == null) {
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
        } else {
            int size2 = arrayList.size();
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
            for (int i2 = 0; i2 < size2; i2++) {
                qnb qnbVar = nlbVar.participants.participants.get(i2);
                long j = qnbVar.user_id;
                if (j == this.a.id && (qnbVar instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) qnbVar;
                }
                if (j == yhf.h(yhf.w0).n && (qnbVar instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) qnbVar;
                }
            }
        }
        b50.t("StatisticOpenProfile", 2131744304, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(md6.M0(2131744302, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (bfVarArr[0] == null) {
                    bf bfVar = new bf(3, null, tzaVar.getFragmentView().getContext());
                    bfVarArr[0] = bfVar;
                    bfVar.r(300L);
                }
                a3e a3eVar = new a3e();
                a3eVar.channel = rd7.w1(yhf.w0).j1(nlbVar.id);
                a3eVar.participant = rd7.q1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(yhf.w0).sendRequest(a3eVar, new RequestDelegate(this) { // from class: jza
                    public final /* synthetic */ nza b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final bvb bvbVar) {
                        switch (b) {
                            case 0:
                                final byte b2 = 1;
                                final nza nzaVar = this.b;
                                final tza tzaVar2 = tzaVar;
                                final bf[] bfVarArr2 = bfVarArr;
                                final nlb nlbVar2 = nlbVar;
                                pm.h3(new Runnable() { // from class: lza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        nlb nlbVar3 = nlbVar2;
                                        TLObject tLObject2 = tLObject;
                                        bvb bvbVar2 = bvbVar;
                                        bf[] bfVarArr3 = bfVarArr2;
                                        tza tzaVar3 = tzaVar2;
                                        nza nzaVar2 = nzaVar;
                                        switch (b3) {
                                            case 0:
                                                if (!tzaVar3.isFinishing() && tzaVar3.getFragmentView() != null && bfVarArr3[0] != null) {
                                                    if (bvbVar2 != null) {
                                                        nzaVar2.c(nlbVar3, tzaVar3, bfVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((jhd) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = yhf.h(yhf.w0).n;
                                                        nlbVar3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        nzaVar2.c(nlbVar3, tzaVar3, bfVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!tzaVar3.isFinishing() && tzaVar3.getFragmentView() != null && bfVarArr3[0] != null) {
                                                    if (bvbVar2 != null) {
                                                        nzaVar2.c(nlbVar3, tzaVar3, bfVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((jhd) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = nzaVar2.a.id;
                                                        nlbVar3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        nzaVar2.c(nlbVar3, tzaVar3, bfVarArr3, true);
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
                                final nza nzaVar2 = this.b;
                                final tza tzaVar3 = tzaVar;
                                final bf[] bfVarArr3 = bfVarArr;
                                final nlb nlbVar3 = nlbVar;
                                pm.h3(new Runnable() { // from class: lza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        nlb nlbVar32 = nlbVar3;
                                        TLObject tLObject2 = tLObject;
                                        bvb bvbVar2 = bvbVar;
                                        bf[] bfVarArr32 = bfVarArr3;
                                        tza tzaVar32 = tzaVar3;
                                        nza nzaVar22 = nzaVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!tzaVar32.isFinishing() && tzaVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (bvbVar2 != null) {
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((jhd) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = yhf.h(yhf.w0).n;
                                                        nlbVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!tzaVar32.isFinishing() && tzaVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (bvbVar2 != null) {
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((jhd) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = nzaVar22.a.id;
                                                        nlbVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, true);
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
                    bf bfVar2 = new bf(3, null, tzaVar.getFragmentView().getContext());
                    bfVarArr[0] = bfVar2;
                    bfVar2.r(300L);
                }
                a3e a3eVar2 = new a3e();
                a3eVar2.channel = rd7.w1(yhf.w0).j1(nlbVar.id);
                a3eVar2.participant = rd7.w1(yhf.w0).n1(yhf.h(yhf.w0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(yhf.w0).sendRequest(a3eVar2, new RequestDelegate(this) { // from class: jza
                    public final /* synthetic */ nza b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final bvb bvbVar) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 1;
                                final nza nzaVar = this.b;
                                final tza tzaVar2 = tzaVar;
                                final bf[] bfVarArr2 = bfVarArr;
                                final nlb nlbVar2 = nlbVar;
                                pm.h3(new Runnable() { // from class: lza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        nlb nlbVar32 = nlbVar2;
                                        TLObject tLObject2 = tLObject;
                                        bvb bvbVar2 = bvbVar;
                                        bf[] bfVarArr32 = bfVarArr2;
                                        tza tzaVar32 = tzaVar2;
                                        nza nzaVar22 = nzaVar;
                                        switch (b32) {
                                            case 0:
                                                if (!tzaVar32.isFinishing() && tzaVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (bvbVar2 != null) {
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((jhd) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = yhf.h(yhf.w0).n;
                                                        nlbVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!tzaVar32.isFinishing() && tzaVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (bvbVar2 != null) {
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((jhd) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = nzaVar22.a.id;
                                                        nlbVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, true);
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
                                final nza nzaVar2 = this.b;
                                final tza tzaVar3 = tzaVar;
                                final bf[] bfVarArr3 = bfVarArr;
                                final nlb nlbVar3 = nlbVar;
                                pm.h3(new Runnable() { // from class: lza
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        nlb nlbVar32 = nlbVar3;
                                        TLObject tLObject2 = tLObject;
                                        bvb bvbVar2 = bvbVar;
                                        bf[] bfVarArr32 = bfVarArr3;
                                        tza tzaVar32 = tzaVar3;
                                        nza nzaVar22 = nzaVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!tzaVar32.isFinishing() && tzaVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (bvbVar2 != null) {
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((jhd) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = yhf.h(yhf.w0).n;
                                                        nlbVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!tzaVar32.isFinishing() && tzaVar32.getFragmentView() != null && bfVarArr32[0] != null) {
                                                    if (bvbVar2 != null) {
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((jhd) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = nzaVar22.a.id;
                                                        nlbVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        nzaVar22.c(nlbVar32, tzaVar32, bfVarArr32, true);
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
            klb klbVar = tL_chatChannelParticipant2.channelParticipant.admin_rights;
            boolean z3 = klbVar != null && klbVar.add_admins;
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
                arrayList2.add(md6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tzaVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = pm.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: kza
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        nza nzaVar = nza.this;
                        nlb nlbVar2 = nlbVar;
                        tza tzaVar2 = tzaVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                nzaVar.b(tzaVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", nlbVar2.id);
                            bundle.putLong("search_from_user_id", nzaVar.a.id);
                            tzaVar2.presentFragment(new ku1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = nzaVar.a.id;
                        long j3 = nlbVar2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        klb klbVar2 = channelParticipant2.admin_rights;
                        mlb mlbVar = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        qs8 qs8Var = new qs8(nzaVar, j2, j3, klbVar2, mlbVar, str2, z5, zArr, tzaVar2);
                        qs8Var.b1 = new mza(tL_chatChannelParticipant4, z5, zArr);
                        tzaVar2.presentFragment(qs8Var);
                    }
                };
                bf bfVar4 = alertDialog$Builder.a;
                bfVar4.T = charSequenceArr;
                bfVar4.U = iArr;
                bfVar4.Q = onClickListener;
                tzaVar.showDialog(bfVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(tzaVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = pm.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: kza
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                nza nzaVar = nza.this;
                nlb nlbVar2 = nlbVar;
                tza tzaVar2 = tzaVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        nzaVar.b(tzaVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", nlbVar2.id);
                    bundle.putLong("search_from_user_id", nzaVar.a.id);
                    tzaVar2.presentFragment(new ku1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = nzaVar.a.id;
                long j3 = nlbVar2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                klb klbVar2 = channelParticipant2.admin_rights;
                mlb mlbVar = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                qs8 qs8Var = new qs8(nzaVar, j2, j3, klbVar2, mlbVar, str2, z5, zArr, tzaVar2);
                qs8Var.b1 = new mza(tL_chatChannelParticipant4, z5, zArr);
                tzaVar2.presentFragment(qs8Var);
            }
        };
        bf bfVar42 = alertDialog$Builder2.a;
        bfVar42.T = charSequenceArr2;
        bfVar42.U = iArr2;
        bfVar42.Q = onClickListener2;
        tzaVar.showDialog(bfVar42);
    }
}
