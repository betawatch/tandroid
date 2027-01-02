// default package

import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class er8 implements xjf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ fq7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ er8(d1a d1aVar, boolean z, LinkedHashSet linkedHashSet, String str, HashMap hashMap, ArrayList arrayList) {
        this.d = d1aVar;
        this.b = z;
        this.e = linkedHashSet;
        this.c = str;
        this.f = hashMap;
        this.g = arrayList;
    }

    @Override // xjf
    public final void a(Object obj) {
        ArrayList<dsb> arrayList;
        ArrayList<dsb> arrayList2;
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        fq7 fq7Var = this.d;
        switch (b) {
            case 0:
                ProfileActivity profileActivity = (ProfileActivity) fq7Var;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) obj5;
                w8d w8dVar = (w8d) obj4;
                qnb qnbVar = (qnb) obj3;
                String str = (String) obj2;
                Integer num = (Integer) obj;
                RectF rectF = ProfileActivity.o7;
                boolean z = this.b;
                if (channelParticipant != null) {
                    profileActivity.B3(num.intValue(), w8dVar, qnbVar, channelParticipant.admin_rights, channelParticipant.banned_rights, channelParticipant.rank, z);
                    break;
                } else {
                    profileActivity.B3(num.intValue(), w8dVar, qnbVar, null, null, str, z);
                    break;
                }
            case 1:
                d1a d1aVar = (d1a) fq7Var;
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj5;
                String str2 = (String) obj2;
                HashMap hashMap = (HashMap) obj4;
                ArrayList arrayList3 = (ArrayList) obj3;
                Runnable runnable = (Runnable) obj;
                int i = d1aVar.c0;
                if (this.b) {
                    ArrayList u0 = ut6.e0(i).u0(5);
                    for (int i2 = 0; i2 < u0.size(); i2++) {
                        if (((jpd) u0.get(i2)).documents != null && (arrayList2 = ((jpd) u0.get(i2)).documents) != null) {
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                String W = n57.W(arrayList2.get(i3), null, null);
                                long j = arrayList2.get(i3).id;
                                if (W != null && !linkedHashSet.contains(Long.valueOf(j)) && str2.contains(W.toLowerCase())) {
                                    linkedHashSet.add(Long.valueOf(j));
                                }
                            }
                        }
                    }
                    ArrayList arrayList4 = ut6.e0(i).w0[1];
                    for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                        if ((arrayList4.get(i4) instanceof xzc) && ((xzc) arrayList4.get(i4)).keywords != null && (arrayList = ((xzc) arrayList4.get(i4)).documents) != null) {
                            for (int i5 = 0; i5 < arrayList.size(); i5++) {
                                String W2 = n57.W(arrayList.get(i5), null, null);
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
                    ut6.e0(i).Y(d1a.f2, str2, false, new ti(d1aVar, linkedHashSet, hashMap, arrayList3, runnable), true, d1aVar.d0 == 3, false, false, 30);
                    break;
                }
                break;
            default:
                ((u6a) fq7Var).O((TLMethod) obj, (ArrayList) obj5, (ArrayList) obj4, (ArrayList) obj3, (k6a) obj2, this.b);
                break;
        }
    }

    public /* synthetic */ er8(u6a u6aVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, k6a k6aVar, boolean z) {
        this.d = u6aVar;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.c = k6aVar;
        this.b = z;
    }

    public /* synthetic */ er8(ProfileActivity profileActivity, TLRPC.ChannelParticipant channelParticipant, w8d w8dVar, qnb qnbVar, boolean z, String str) {
        this.d = profileActivity;
        this.e = channelParticipant;
        this.f = w8dVar;
        this.g = qnbVar;
        this.b = z;
        this.c = str;
    }
}
