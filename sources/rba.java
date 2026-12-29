// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class rba implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uba b;

    public /* synthetic */ rba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                f8f f8fVar = (f8f) obj2;
                uba ubaVar = this.b;
                hk7 hk7Var = ubaVar.Y1;
                f8fVar.J = true;
                int M = nm.M(64.0f);
                arrayList.add(v6f.F(nm.M(64.0f)));
                if (ubaVar.T1 || ubaVar.b2) {
                    M += ubaVar.U0(true, arrayList, fj6.M0(2131753859, null), ubaVar.V1, false, false, -1);
                }
                if (!ubaVar.T1) {
                    if (TextUtils.isEmpty(ubaVar.k2) && !ubaVar.b2) {
                        f8fVar.V();
                        v6f c = v6f.c(1, R.drawable.msg2_folder, fj6.M0(2131744025, null));
                        c.r = true;
                        arrayList.add(c);
                        f8fVar.U();
                        M += nm.M(50.0f);
                    }
                    if (!ubaVar.b2 && hk7Var != null) {
                        M += ubaVar.U0(true, arrayList, fj6.M0(2131753858, null), hk7Var.c, hk7Var.f, !hk7Var.e, 2);
                    }
                    M = M + ubaVar.U0(false, arrayList, fj6.M0(2131753861, null), ubaVar.W1, ubaVar.o2 || ubaVar.n2, ubaVar.m2, 3) + ubaVar.U0(false, arrayList, fj6.M0(2131753860, null), ubaVar.X1, ubaVar.v2 || ubaVar.u2, ubaVar.t2, 4);
                }
                if (arrayList.size() <= ((ubaVar.T1 || !TextUtils.isEmpty(ubaVar.k2) || ubaVar.b2) ? 1 : 2)) {
                    if (TextUtils.isEmpty(ubaVar.k2)) {
                        arrayList.add(e32.i(fj6.M0(2131747780, null), fj6.M0(2131747779, null)));
                    } else {
                        arrayList.add(e32.i(nm.X2(fj6.a0(null, null, ubaVar.k2.length() >= 3 ? 2131747777 : 2131747778, ubaVar.k2)), fj6.M0(2131747779, null)));
                    }
                }
                arrayList.add(v6f.E(null));
                arrayList.add(v6f.F(Math.max(0, nm.M(24.0f) + (((nm.q.y - (nm.M(12.0f) + M)) - nm.m) - a.getCurrentActionBarHeight()))));
                break;
            default:
                edd eddVar = (edd) obj;
                uba ubaVar2 = this.b;
                ArrayList arrayList2 = ubaVar2.X1;
                ubaVar2.u2 = false;
                ubaVar2.v2 = false;
                if (eddVar == null) {
                    ubaVar2.i2.O(true);
                    break;
                } else {
                    mk7.w1(ubaVar2.a).o4(eddVar.users, false);
                    ArrayList<ntb> arrayList3 = eddVar.results;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        ntb ntbVar = arrayList3.get(i);
                        i++;
                        ntb ntbVar2 = ntbVar;
                        if (ntbVar2 instanceof otb) {
                            otb otbVar = (otb) ntbVar2;
                            if (otbVar.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i2 = ubaVar2.B2;
                                ubaVar2.B2 = i2 - 1;
                                tL_message.id = i2;
                                tL_message.peer_id = new llc();
                                llc llcVar = new llc();
                                tL_message.from_id = llcVar;
                                ukc ukcVar = tL_message.peer_id;
                                long e = t9f.h(ubaVar2.a).e();
                                llcVar.user_id = e;
                                ukcVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = otbVar.document;
                                tL_message.flags |= 768;
                                arrayList2.add(new dc7(ubaVar2.a, tL_message, false, true));
                            }
                        }
                    }
                    ubaVar2.s2 = eddVar.next_offset;
                    if (!arrayList2.isEmpty() && !TextUtils.isEmpty(ubaVar2.s2)) {
                        z = true;
                    }
                    ubaVar2.t2 = z;
                    ubaVar2.i2.O(true);
                    break;
                }
                break;
        }
    }
}
