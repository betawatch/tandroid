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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class t9b {
    public qzc a;
    public String b;

    public static qzc a(ArrayList arrayList, long j) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qzc qzcVar = (qzc) obj;
            if (qzcVar.id == j) {
                return qzcVar;
            }
        }
        return null;
    }

    public final void b(e eVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a.id);
        gj7.w1(b6f.w0).p4(this.a, false, false);
        eVar.presentFragment(new ProfileActivity(bundle, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x01be A[LOOP:1: B:70:0x01bc->B:71:0x01be, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(final vub vubVar, final z9b z9bVar, final ze[] zeVarArr, boolean z) {
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant;
        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant2;
        boolean z2;
        int size;
        String str;
        int i;
        ArrayList<TLRPC.ChatParticipant> arrayList;
        gj7.w1(b6f.w0).p4(this.a, false, false);
        ArrayList arrayList2 = new ArrayList();
        final ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (!z || (arrayList = vubVar.participants.participants) == null) {
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
        } else {
            int size2 = arrayList.size();
            tL_chatChannelParticipant = null;
            tL_chatChannelParticipant2 = null;
            for (int i2 = 0; i2 < size2; i2++) {
                TLRPC.ChatParticipant chatParticipant = vubVar.participants.participants.get(i2);
                long j = chatParticipant.user_id;
                if (j == this.a.id && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
                if (j == b6f.h(b6f.w0).n && (chatParticipant instanceof TLRPC.TL_chatChannelParticipant)) {
                    tL_chatChannelParticipant2 = (TLRPC.TL_chatChannelParticipant) chatParticipant;
                }
            }
        }
        h50.t("StatisticOpenProfile", 2131744349, arrayList2, R.drawable.msg_openprofile, arrayList4);
        arrayList3.add(2);
        arrayList2.add(ki6.M0(2131744347, "StatisticSearchUserHistory"));
        arrayList4.add(Integer.valueOf(R.drawable.msg_msgbubble3));
        arrayList3.add(1);
        if (z) {
            if (tL_chatChannelParticipant == null) {
                if (zeVarArr[0] == null) {
                    ze zeVar = new ze(3, null, z9bVar.getFragmentView().getContext());
                    zeVarArr[0] = zeVar;
                    zeVar.r(300L);
                }
                yqd yqdVar = new yqd();
                yqdVar.channel = gj7.w1(b6f.w0).j1(vubVar.id);
                yqdVar.participant = gj7.q1(this.a);
                final byte b = 0;
                ConnectionsManager.getInstance(b6f.w0).sendRequest(yqdVar, new RequestDelegate(this) { // from class: o9b
                    public final /* synthetic */ t9b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b) {
                            case 0:
                                final byte b2 = 1;
                                final t9b t9bVar = this.b;
                                final z9b z9bVar2 = z9bVar;
                                final ze[] zeVarArr2 = zeVarArr;
                                final vub vubVar2 = vubVar;
                                nm.h3(new Runnable() { // from class: q9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b3 = b2;
                                        vub vubVar3 = vubVar2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ze[] zeVarArr3 = zeVarArr2;
                                        z9b z9bVar3 = z9bVar2;
                                        t9b t9bVar2 = t9bVar;
                                        switch (b3) {
                                            case 0:
                                                if (!z9bVar3.isFinishing() && z9bVar3.getFragmentView() != null && zeVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        t9bVar2.c(vubVar3, z9bVar3, zeVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((k6d) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = b6f.h(b6f.w0).n;
                                                        vubVar3.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        t9bVar2.c(vubVar3, z9bVar3, zeVarArr3, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!z9bVar3.isFinishing() && z9bVar3.getFragmentView() != null && zeVarArr3[0] != null) {
                                                    if (tL_error2 != null) {
                                                        t9bVar2.c(vubVar3, z9bVar3, zeVarArr3, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((k6d) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = t9bVar2.a.id;
                                                        vubVar3.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        t9bVar2.c(vubVar3, z9bVar3, zeVarArr3, true);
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
                                final t9b t9bVar2 = this.b;
                                final z9b z9bVar3 = z9bVar;
                                final ze[] zeVarArr3 = zeVarArr;
                                final vub vubVar3 = vubVar;
                                nm.h3(new Runnable() { // from class: q9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        vub vubVar32 = vubVar3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ze[] zeVarArr32 = zeVarArr3;
                                        z9b z9bVar32 = z9bVar3;
                                        t9b t9bVar22 = t9bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!z9bVar32.isFinishing() && z9bVar32.getFragmentView() != null && zeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((k6d) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = b6f.h(b6f.w0).n;
                                                        vubVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!z9bVar32.isFinishing() && z9bVar32.getFragmentView() != null && zeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((k6d) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = t9bVar22.a.id;
                                                        vubVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, true);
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
                if (zeVarArr[0] == null) {
                    ze zeVar2 = new ze(3, null, z9bVar.getFragmentView().getContext());
                    zeVarArr[0] = zeVar2;
                    zeVar2.r(300L);
                }
                yqd yqdVar2 = new yqd();
                yqdVar2.channel = gj7.w1(b6f.w0).j1(vubVar.id);
                yqdVar2.participant = gj7.w1(b6f.w0).n1(b6f.h(b6f.w0).n);
                final byte b2 = 1;
                ConnectionsManager.getInstance(b6f.w0).sendRequest(yqdVar2, new RequestDelegate(this) { // from class: o9b
                    public final /* synthetic */ t9b b;

                    {
                        this.b = this;
                    }

                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
                        switch (b2) {
                            case 0:
                                final byte b22 = 1;
                                final t9b t9bVar = this.b;
                                final z9b z9bVar2 = z9bVar;
                                final ze[] zeVarArr2 = zeVarArr;
                                final vub vubVar2 = vubVar;
                                nm.h3(new Runnable() { // from class: q9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b22;
                                        vub vubVar32 = vubVar2;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ze[] zeVarArr32 = zeVarArr2;
                                        z9b z9bVar32 = z9bVar2;
                                        t9b t9bVar22 = t9bVar;
                                        switch (b32) {
                                            case 0:
                                                if (!z9bVar32.isFinishing() && z9bVar32.getFragmentView() != null && zeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((k6d) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = b6f.h(b6f.w0).n;
                                                        vubVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!z9bVar32.isFinishing() && z9bVar32.getFragmentView() != null && zeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((k6d) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = t9bVar22.a.id;
                                                        vubVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, true);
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
                                final t9b t9bVar2 = this.b;
                                final z9b z9bVar3 = z9bVar;
                                final ze[] zeVarArr3 = zeVarArr;
                                final vub vubVar3 = vubVar;
                                nm.h3(new Runnable() { // from class: q9b
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b32 = b3;
                                        vub vubVar32 = vubVar3;
                                        TLObject tLObject2 = tLObject;
                                        TLRPC.TL_error tL_error2 = tL_error;
                                        ze[] zeVarArr32 = zeVarArr3;
                                        z9b z9bVar32 = z9bVar3;
                                        t9b t9bVar22 = t9bVar2;
                                        switch (b32) {
                                            case 0:
                                                if (!z9bVar32.isFinishing() && z9bVar32.getFragmentView() != null && zeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant3.channelParticipant = ((k6d) tLObject2).participant;
                                                        tL_chatChannelParticipant3.user_id = b6f.h(b6f.w0).n;
                                                        vubVar32.participants.participants.add(0, tL_chatChannelParticipant3);
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, true);
                                                        break;
                                                    }
                                                }
                                                break;
                                            default:
                                                if (!z9bVar32.isFinishing() && z9bVar32.getFragmentView() != null && zeVarArr32[0] != null) {
                                                    if (tL_error2 != null) {
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, false);
                                                        break;
                                                    } else {
                                                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = new TLRPC.TL_chatChannelParticipant();
                                                        tL_chatChannelParticipant4.channelParticipant = ((k6d) tLObject2).participant;
                                                        tL_chatChannelParticipant4.user_id = t9bVar22.a.id;
                                                        vubVar32.participants.participants.add(0, tL_chatChannelParticipant4);
                                                        t9bVar22.c(vubVar32, z9bVar32, zeVarArr32, true);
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
        ze zeVar3 = zeVarArr[0];
        if (zeVar3 != null) {
            zeVar3.dismiss();
            zeVarArr[0] = null;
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
                arrayList2.add(ki6.M0(i, str));
                arrayList4.add(Integer.valueOf(z2 ? R.drawable.msg_admins : R.drawable.msg_permissions));
                arrayList3.add(0);
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(z9bVar.getParentActivity());
                CharSequence[] charSequenceArr = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
                Typeface typeface = nm.a;
                size = arrayList4.size();
                int[] iArr = new int[size];
                for (int i3 = 0; i3 < size; i3++) {
                    iArr[i3] = ((Integer) arrayList4.get(i3)).intValue();
                }
                final boolean z4 = z2;
                final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant3 = tL_chatChannelParticipant;
                DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: p9b
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i4) {
                        ArrayList arrayList5 = arrayList3;
                        int intValue = ((Integer) arrayList5.get(i4)).intValue();
                        t9b t9bVar = t9b.this;
                        vub vubVar2 = vubVar;
                        z9b z9bVar2 = z9bVar;
                        if (intValue != 0) {
                            if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                                t9bVar.b(z9bVar2);
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putLong("chat_id", vubVar2.id);
                            bundle.putLong("search_from_user_id", t9bVar.a.id);
                            z9bVar2.presentFragment(new yv1(bundle));
                            return;
                        }
                        boolean[] zArr = new boolean[1];
                        long j2 = t9bVar.a.id;
                        long j3 = vubVar2.id;
                        TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant3;
                        TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                        TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                        String str2 = channelParticipant2.rank;
                        boolean z5 = z4;
                        r9b r9bVar = new r9b(t9bVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, z9bVar2);
                        r9bVar.b1 = new s9b(tL_chatChannelParticipant4, z5, zArr);
                        z9bVar2.presentFragment(r9bVar);
                    }
                };
                ze zeVar4 = alertDialog$Builder.a;
                zeVar4.T = charSequenceArr;
                zeVar4.U = iArr;
                zeVar4.Q = onClickListener;
                z9bVar.showDialog(zeVar4);
            }
        }
        z2 = false;
        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(z9bVar.getParentActivity());
        CharSequence[] charSequenceArr2 = (CharSequence[]) arrayList2.toArray(new CharSequence[arrayList3.size()]);
        Typeface typeface2 = nm.a;
        size = arrayList4.size();
        int[] iArr2 = new int[size];
        while (i3 < size) {
        }
        final boolean z42 = z2;
        final TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant32 = tL_chatChannelParticipant;
        DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: p9b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i4) {
                ArrayList arrayList5 = arrayList3;
                int intValue = ((Integer) arrayList5.get(i4)).intValue();
                t9b t9bVar = t9b.this;
                vub vubVar2 = vubVar;
                z9b z9bVar2 = z9bVar;
                if (intValue != 0) {
                    if (((Integer) arrayList5.get(i4)).intValue() == 2) {
                        t9bVar.b(z9bVar2);
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", vubVar2.id);
                    bundle.putLong("search_from_user_id", t9bVar.a.id);
                    z9bVar2.presentFragment(new yv1(bundle));
                    return;
                }
                boolean[] zArr = new boolean[1];
                long j2 = t9bVar.a.id;
                long j3 = vubVar2.id;
                TLRPC.TL_chatChannelParticipant tL_chatChannelParticipant4 = tL_chatChannelParticipant32;
                TLRPC.ChannelParticipant channelParticipant2 = tL_chatChannelParticipant4.channelParticipant;
                TLRPC.TL_chatAdminRights tL_chatAdminRights2 = channelParticipant2.admin_rights;
                TLRPC.TL_chatBannedRights tL_chatBannedRights = channelParticipant2.banned_rights;
                String str2 = channelParticipant2.rank;
                boolean z5 = z42;
                r9b r9bVar = new r9b(t9bVar, j2, j3, tL_chatAdminRights2, tL_chatBannedRights, str2, z5, zArr, z9bVar2);
                r9bVar.b1 = new s9b(tL_chatChannelParticipant4, z5, zArr);
                z9bVar2.presentFragment(r9bVar);
            }
        };
        ze zeVar42 = alertDialog$Builder2.a;
        zeVar42.T = charSequenceArr2;
        zeVar42.U = iArr2;
        zeVar42.Q = onClickListener2;
        z9bVar.showDialog(zeVar42);
    }
}
