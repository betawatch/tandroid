// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pz8 implements cqc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ tw7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ pz8(jca jcaVar, boolean z, LinkedHashSet linkedHashSet, String str, HashMap hashMap, ArrayList arrayList) {
        this.d = jcaVar;
        this.b = z;
        this.e = linkedHashSet;
        this.c = str;
        this.f = hashMap;
        this.g = arrayList;
    }

    @Override // cqc
    public final void a(Object obj) {
        ArrayList<TLRPC.Document> arrayList;
        ArrayList<TLRPC.Document> arrayList2;
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        tw7 tw7Var = this.d;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) tw7Var;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                TLRPC.User user = (TLRPC.User) obj4;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) obj3;
                String str = (String) obj2;
                Integer num = (Integer) obj;
                RectF rectF = ProfileActivity.g7;
                boolean z = this.b;
                if (channelParticipant != null) {
                    profileActivity.r3(num.intValue(), user, chatParticipant, channelParticipant.admin_rights, channelParticipant.banned_rights, channelParticipant.rank, z);
                    break;
                } else {
                    profileActivity.r3(num.intValue(), user, chatParticipant, null, null, str, z);
                    break;
                }
            case 1:
                jca jcaVar = (jca) tw7Var;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj5;
                String str2 = (String) obj2;
                HashMap hashMap = (HashMap) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                Runnable runnable = (Runnable) obj;
                int i = jcaVar.W;
                if (this.b) {
                    ArrayList u0 = uz6.e0(i).u0(5);
                    for (int i2 = 0; i2 < u0.size(); i2++) {
                        if (((TLRPC.TL_messages_stickerSet) u0.get(i2)).documents != null && (arrayList2 = ((TLRPC.TL_messages_stickerSet) u0.get(i2)).documents) != null) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                String W = fc7.W(arrayList2.get(i3), null, null);
                                long j = arrayList2.get(i3).id;
                                if (W != null && !linkedHashSet.contains(Long.valueOf(j)) && str2.contains(W.toLowerCase())) {
                                    linkedHashSet.add(Long.valueOf(j));
                                }
                            }
                        }
                    }
                    ArrayList arrayList4 = uz6.e0(i).t0[1];
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        if ((arrayList4.get(i4) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList4.get(i4)).keywords != null && (arrayList = ((TLRPC.TL_stickerSetFullCovered) arrayList4.get(i4)).documents) != null) {
                            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                String W2 = fc7.W(arrayList.get(i5), null, null);
                                long j2 = arrayList.get(i5).id;
                                if (W2 != null && !linkedHashSet.contains(Long.valueOf(j2)) && str2.contains(W2)) {
                                    linkedHashSet.add(Long.valueOf(j2));
                                }
                            }
                        }
                    }
                    runnable.run();
                    break;
                } else {
                    uz6.e0(i).Y(jca.c2, str2, false, new rh(jcaVar, linkedHashSet, hashMap, arrayList3, runnable), true, jcaVar.a0 == 3, false, false, 30);
                    break;
                }
                break;
            default:
                ((pia) tw7Var).O((TLMethod) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (bia) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ pz8(pia piaVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, bia biaVar, boolean z) {
        this.d = piaVar;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.c = biaVar;
        this.b = z;
    }

    public /* synthetic */ pz8(ProfileActivity profileActivity, TLRPC.ChannelParticipant channelParticipant, TLRPC.User user, TLRPC.ChatParticipant chatParticipant, boolean z, String str) {
        this.d = profileActivity;
        this.e = channelParticipant;
        this.f = user;
        this.g = chatParticipant;
        this.b = z;
        this.c = str;
    }
}
