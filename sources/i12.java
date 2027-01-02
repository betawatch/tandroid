// default package

import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class i12 implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p12 b;
    public final /* synthetic */ rd7 c;
    public final /* synthetic */ int d;

    public /* synthetic */ i12(p12 p12Var, rd7 rd7Var, int i, byte b) {
        this.a = b;
        this.b = p12Var;
        this.c = rd7Var;
        this.d = i;
    }

    @Override // qjf
    public final void a(Object obj, Object obj2) {
        gsb gsbVar;
        gsb gsbVar2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        rd7 rd7Var = this.c;
        p12 p12Var = this.b;
        switch (b) {
            case 0:
                old oldVar = (old) obj;
                p12Var.s0 = -1;
                p12Var.B0 = false;
                if (oldVar != null) {
                    rd7Var.o4(oldVar.users, false);
                    ArrayList<ghb> arrayList = oldVar.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        ghb ghbVar = arrayList.get(i2);
                        i2++;
                        ghb ghbVar2 = ghbVar;
                        if (ghbVar2 instanceof hhb) {
                            hhb hhbVar = (hhb) ghbVar2;
                            if (hhbVar.document != null) {
                                lgc lgcVar = new lgc();
                                lgcVar.out = true;
                                int i3 = p12Var.A0;
                                p12Var.A0 = i3 - 1;
                                lgcVar.id = i3;
                                lgcVar.peer_id = new umc();
                                umc umcVar = new umc();
                                lgcVar.from_id = umcVar;
                                ylc ylcVar = lgcVar.peer_id;
                                long e = yhf.h(i).e();
                                umcVar.user_id = e;
                                ylcVar.user_id = e;
                                lgcVar.date = (int) (System.currentTimeMillis() / 1000);
                                lgcVar.message = "";
                                kec kecVar = new kec();
                                lgcVar.media = kecVar;
                                kecVar.flags |= 3;
                                kecVar.document = hhbVar.document;
                                lgcVar.flags |= 768;
                                np6 np6Var = new np6();
                                n57 n57Var = new n57(i, lgcVar, false, true);
                                np6Var.e = n57Var;
                                dsb I0 = n57Var.I0();
                                if (I0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 >= I0.attributes.size()) {
                                            gsbVar = null;
                                        } else if (I0.attributes.get(i4) instanceof gsb) {
                                            gsbVar = (gsb) I0.attributes.get(i4);
                                        } else {
                                            i4++;
                                        }
                                    }
                                    if (gsbVar != null) {
                                        np6Var.a = gsbVar.performer;
                                        np6Var.b = gsbVar.title;
                                        np6Var.c = (int) gsbVar.duration;
                                        p12Var.e0.add(np6Var);
                                    }
                                }
                            }
                        }
                    }
                    p12Var.z0 = oldVar.next_offset;
                    p12Var.v0 = !TextUtils.isEmpty(r13);
                    p12Var.h0();
                    break;
                }
                break;
            default:
                und undVar = (und) obj;
                ArrayList arrayList2 = p12Var.d0;
                p12Var.m0 = -1;
                p12Var.o0 = false;
                if (undVar != null) {
                    rd7Var.o4(undVar.users, false);
                    rd7Var.h4(undVar.chats, false);
                    ArrayList<a9c> arrayList3 = undVar.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        a9c a9cVar = arrayList3.get(i5);
                        i5++;
                        np6 np6Var2 = new np6();
                        n57 n57Var2 = new n57(i, a9cVar, false, true);
                        np6Var2.e = n57Var2;
                        dsb I02 = n57Var2.I0();
                        if (I02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 >= I02.attributes.size()) {
                                    gsbVar2 = null;
                                } else if (I02.attributes.get(i6) instanceof gsb) {
                                    gsbVar2 = (gsb) I02.attributes.get(i6);
                                } else {
                                    i6++;
                                }
                            }
                            if (gsbVar2 != null) {
                                np6Var2.a = gsbVar2.performer;
                                np6Var2.b = gsbVar2.title;
                                np6Var2.c = (int) gsbVar2.duration;
                                arrayList2.add(np6Var2);
                            }
                        }
                    }
                    int i7 = undVar.next_rate;
                    p12Var.q0 = i7;
                    if (i7 != 0 || (undVar.count > 0 && arrayList2.size() < undVar.count)) {
                        z = true;
                    }
                    p12Var.r0 = z;
                    p12Var.h0();
                    break;
                }
                break;
        }
    }
}
